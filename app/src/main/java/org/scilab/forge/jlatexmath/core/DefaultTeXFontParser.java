package org.scilab.forge.jlatexmath.core;

import android.graphics.Typeface;
import android.text.TextUtils;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import org.w3c.dom.Attr;
import org.w3c.dom.Element;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

public class DefaultTeXFontParser {
    public static final String GEN_SET_EL = "GeneralSettings";
    public static final String MUFONTID_ATTR = "mufontid";
    public static final String RESOURCE_NAME = "DefaultTeXFont.xml";
    public static final String SPACEFONTID_ATTR = "spacefontid";
    public static final String STYLE_MAPPING_EL = "TextStyleMapping";
    public static final String SYMBOL_MAPPING_EL = "SymbolMapping";
    private static boolean registerFontExceptionDisplayed = false;
    private static boolean shouldRegisterFonts = true;
    private Object base;
    private Map<String, CharFont[]> parsedTextStyles;
    private Element root;
    private static DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
    protected static ArrayList<String> Font_ID = new ArrayList<>();
    private static Map<String, Integer> rangeTypeMappings = new HashMap();
    private static Map<String, CharChildParser> charChildParsers = new HashMap();

    private interface CharChildParser {
        void parse(Element element, char c, FontInfo fontInfo) throws XMLResourceParseException;
    }

    private static class ExtensionParser implements CharChildParser {
        ExtensionParser() {
        }

        @Override
        public void parse(Element element, char c, FontInfo fontInfo) throws ResourceParseException {
            fontInfo.setExtension(c, new int[]{DefaultTeXFontParser.getOptionalInt("top", element, -1), DefaultTeXFontParser.getOptionalInt("mid", element, -1), DefaultTeXFontParser.getIntAndCheck("rep", element), DefaultTeXFontParser.getOptionalInt("bot", element, -1)});
        }
    }

    private static class KernParser implements CharChildParser {
        KernParser() {
        }

        @Override
        public void parse(Element element, char c, FontInfo fontInfo) throws ResourceParseException {
            fontInfo.addKern(c, (char) DefaultTeXFontParser.getIntAndCheck("code", element), DefaultTeXFontParser.getFloatAndCheck("val", element));
        }
    }

    private static class LigParser implements CharChildParser {
        LigParser() {
        }

        @Override
        public void parse(Element element, char c, FontInfo fontInfo) throws ResourceParseException {
            fontInfo.addLigature(c, (char) DefaultTeXFontParser.getIntAndCheck("code", element), (char) DefaultTeXFontParser.getIntAndCheck("ligCode", element));
        }
    }

    private static class NextLargerParser implements CharChildParser {
        NextLargerParser() {
        }

        @Override
        public void parse(Element element, char c, FontInfo fontInfo) throws ResourceParseException {
            fontInfo.setNextLarger(c, (char) DefaultTeXFontParser.getIntAndCheck("code", element), DefaultTeXFontParser.Font_ID.indexOf(DefaultTeXFontParser.getAttrValueAndCheckIfNotNull("fontId", element)));
        }
    }

    static {
        setRangeTypeMappings();
        setCharChildParsers();
    }

    public DefaultTeXFontParser() throws ResourceParseException, IOException {
        this(AjLatexMath.getAssetManager().open("DefaultTeXFont.xml"), "DefaultTeXFont.xml");
    }

    public DefaultTeXFontParser(InputStream inputStream, String str) throws IOException, ResourceParseException {
        this.base = null;
        factory.setIgnoringElementContentWhitespace(true);
        factory.setIgnoringComments(true);
        try {
            this.root = factory.newDocumentBuilder().parse(inputStream).getDocumentElement();
            inputStream.close();
        } catch (Exception e) {
            throw new XMLResourceParseException(str, e);
        }
    }

    public DefaultTeXFontParser(Object obj, InputStream inputStream, String str) throws IOException, ResourceParseException {
        this.base = null;
        this.base = obj;
        factory.setIgnoringElementContentWhitespace(true);
        factory.setIgnoringComments(true);
        try {
            this.root = factory.newDocumentBuilder().parse(inputStream).getDocumentElement();
            inputStream.close();
        } catch (Exception e) {
            throw new XMLResourceParseException(str, e);
        }
    }

    public static Typeface createFont(String str) throws ResourceParseException {
        return Typeface.createFromAsset(AjLatexMath.getAssetManager(), "fonts/" + str);
    }

    private static String getAttrValueAndCheckIfNotNull(String str, Element element) throws ResourceParseException {
        String attribute = element.getAttribute(str);
        if (TextUtils.isEmpty(attribute)) {
            throw new XMLResourceParseException("DefaultTeXFont.xml", element.getTagName(), str, null);
        }
        return attribute;
    }

    public static float getFloatAndCheck(String str, Element element) throws ResourceParseException {
        try {
            return (float) Double.parseDouble(getAttrValueAndCheckIfNotNull(str, element));
        } catch (NumberFormatException unused) {
            throw new XMLResourceParseException("DefaultTeXFont.xml", element.getTagName(), str, "has an invalid real value!");
        }
    }

    public static int getIntAndCheck(String str, Element element) throws ResourceParseException {
        try {
            return Integer.parseInt(getAttrValueAndCheckIfNotNull(str, element));
        } catch (NumberFormatException unused) {
            throw new XMLResourceParseException("DefaultTeXFont.xml", element.getTagName(), str, "has an invalid integer value!");
        }
    }

    public static float getOptionalFloat(String str, Element element, float f) throws ResourceParseException {
        String attribute = element.getAttribute(str);
        if (TextUtils.isEmpty(attribute)) {
            return f;
        }
        try {
            return (float) Double.parseDouble(attribute);
        } catch (NumberFormatException unused) {
            throw new XMLResourceParseException("DefaultTeXFont.xml", element.getTagName(), str, "has an invalid float value!");
        }
    }

    public static int getOptionalInt(String str, Element element, int i) throws ResourceParseException {
        String attribute = element.getAttribute(str);
        if (attribute.equals("")) {
            return i;
        }
        try {
            return Integer.parseInt(attribute);
        } catch (NumberFormatException unused) {
            throw new XMLResourceParseException("DefaultTeXFont.xml", element.getTagName(), str, "has an invalid integer value!");
        }
    }

    private Map<String, CharFont[]> parseStyleMappings() throws ResourceParseException {
        HashMap map = new HashMap();
        Element element = (Element) this.root.getElementsByTagName("TextStyleMappings").item(0);
        if (element == null) {
            return map;
        }
        NodeList elementsByTagName = element.getElementsByTagName("TextStyleMapping");
        for (int i = 0; i < elementsByTagName.getLength(); i++) {
            Element element2 = (Element) elementsByTagName.item(i);
            String attrValueAndCheckIfNotNull = getAttrValueAndCheckIfNotNull("name", element2);
            String attrValueAndCheckIfNotNull2 = null;
            try {
                attrValueAndCheckIfNotNull2 = getAttrValueAndCheckIfNotNull("bold", element2);
            } catch (ResourceParseException unused) {
            }
            NodeList elementsByTagName2 = element2.getElementsByTagName("MapRange");
            CharFont[] charFontArr = new CharFont[4];
            for (int i2 = 0; i2 < elementsByTagName2.getLength(); i2++) {
                Element element3 = (Element) elementsByTagName2.item(i2);
                String attrValueAndCheckIfNotNull3 = getAttrValueAndCheckIfNotNull("fontId", element3);
                int intAndCheck = getIntAndCheck("start", element3);
                String attrValueAndCheckIfNotNull4 = getAttrValueAndCheckIfNotNull("code", element3);
                Integer num = rangeTypeMappings.get(attrValueAndCheckIfNotNull4);
                if (num == null) {
                    throw new XMLResourceParseException("DefaultTeXFont.xml", "MapRange", "code", "contains an unknown \"range name\" '" + attrValueAndCheckIfNotNull4 + "'!");
                }
                if (attrValueAndCheckIfNotNull2 == null) {
                    charFontArr[num.intValue()] = new CharFont((char) intAndCheck, Font_ID.indexOf(attrValueAndCheckIfNotNull3));
                } else {
                    charFontArr[num.intValue()] = new CharFont((char) intAndCheck, Font_ID.indexOf(attrValueAndCheckIfNotNull3), Font_ID.indexOf(attrValueAndCheckIfNotNull2));
                }
            }
            map.put(attrValueAndCheckIfNotNull, charFontArr);
        }
        return map;
    }

    private static void processCharElement(Element element, FontInfo fontInfo) throws ResourceParseException {
        char intAndCheck = (char) getIntAndCheck("code", element);
        fontInfo.setMetrics(intAndCheck, new float[]{getOptionalFloat("width", element, 0.0f), getOptionalFloat("height", element, 0.0f), getOptionalFloat("depth", element, 0.0f), getOptionalFloat("italic", element, 0.0f)});
        NodeList childNodes = element.getChildNodes();
        for (int i = 0; i < childNodes.getLength(); i++) {
            Node nodeItem = childNodes.item(i);
            if (nodeItem.getNodeType() != 3) {
                Element element2 = (Element) nodeItem;
                CharChildParser charChildParser = charChildParsers.get(element2.getTagName());
                if (charChildParser == null) {
                    throw new XMLResourceParseException("DefaultTeXFont.xml: a <Char>-element has an unknown child element '" + element2.getTagName() + "'!");
                }
                charChildParser.parse(element2, intAndCheck, fontInfo);
            }
        }
    }

    public static void registerFonts(boolean z) {
        shouldRegisterFonts = z;
    }

    private static void setCharChildParsers() {
        charChildParsers.put("Kern", new KernParser());
        charChildParsers.put("Lig", new LigParser());
        charChildParsers.put("NextLarger", new NextLargerParser());
        charChildParsers.put("Extension", new ExtensionParser());
    }

    private static void setRangeTypeMappings() {
        rangeTypeMappings.put("numbers", 0);
        rangeTypeMappings.put("capitals", 1);
        rangeTypeMappings.put("small", 2);
        rangeTypeMappings.put("unicode", 3);
    }

    public String[] parseDefaultTextStyleMappings() throws ResourceParseException {
        String[] strArr = new String[4];
        Element element = (Element) this.root.getElementsByTagName("DefaultTextStyleMapping").item(0);
        if (element == null) {
            return strArr;
        }
        NodeList elementsByTagName = element.getElementsByTagName("MapStyle");
        for (int i = 0; i < elementsByTagName.getLength(); i++) {
            Element element2 = (Element) elementsByTagName.item(i);
            String attrValueAndCheckIfNotNull = getAttrValueAndCheckIfNotNull("code", element2);
            Integer num = rangeTypeMappings.get(attrValueAndCheckIfNotNull);
            if (num == null) {
                throw new XMLResourceParseException("DefaultTeXFont.xml", "MapStyle", "code", "contains an unknown \"range name\" '" + attrValueAndCheckIfNotNull + "'!");
            }
            String attrValueAndCheckIfNotNull2 = getAttrValueAndCheckIfNotNull("textStyle", element2);
            if (this.parsedTextStyles.get(attrValueAndCheckIfNotNull2) == null) {
                throw new XMLResourceParseException("DefaultTeXFont.xml", "MapStyle", "textStyle", "contains an unknown text style '" + attrValueAndCheckIfNotNull2 + "'!");
            }
            CharFont[] charFontArr = this.parsedTextStyles.get(attrValueAndCheckIfNotNull2);
            int iIntValue = num.intValue();
            if (charFontArr[iIntValue] == null) {
                throw new XMLResourceParseException("DefaultTeXFont.xml: the default text style mapping '" + attrValueAndCheckIfNotNull2 + "' for the range '" + attrValueAndCheckIfNotNull + "' contains no mapping for that range!");
            }
            strArr[iIntValue] = attrValueAndCheckIfNotNull2;
        }
        return strArr;
    }

    protected void parseExtraPath() throws ResourceParseException, IOException {
        Element element = (Element) this.root.getElementsByTagName("TeXSymbols").item(0);
        if (element != null) {
            String attrValueAndCheckIfNotNull = getAttrValueAndCheckIfNotNull("include", element);
            SymbolAtom.addSymbolAtom(AjLatexMath.getAssetManager().open(attrValueAndCheckIfNotNull), attrValueAndCheckIfNotNull);
        }
        Element element2 = (Element) this.root.getElementsByTagName("FormulaSettings").item(0);
        if (element2 != null) {
            String attrValueAndCheckIfNotNull2 = getAttrValueAndCheckIfNotNull("include", element2);
            TeXFormula.addSymbolMappings(AjLatexMath.getAssetManager().open(attrValueAndCheckIfNotNull2), attrValueAndCheckIfNotNull2);
        }
    }

    public FontInfo[] parseFontDescriptions(FontInfo[] fontInfoArr) throws ResourceParseException, IOException {
        Element element = (Element) this.root.getElementsByTagName("FontDescriptions").item(0);
        if (element != null) {
            NodeList elementsByTagName = element.getElementsByTagName("Metrics");
            for (int i = 0; i < elementsByTagName.getLength(); i++) {
                String attrValueAndCheckIfNotNull = getAttrValueAndCheckIfNotNull("include", (Element) elementsByTagName.item(i));
                InputStream inputStreamOpen = AjLatexMath.getAssetManager().open(attrValueAndCheckIfNotNull);
                fontInfoArr = parseFontDescriptions(fontInfoArr, inputStreamOpen, attrValueAndCheckIfNotNull);
                inputStreamOpen.close();
            }
        }
        return fontInfoArr;
    }

    public FontInfo[] parseFontDescriptions(FontInfo[] fontInfoArr, InputStream inputStream, String str) throws ResourceParseException {
        String attrValueAndCheckIfNotNull;
        String attrValueAndCheckIfNotNull2;
        String attrValueAndCheckIfNotNull3;
        String attrValueAndCheckIfNotNull4;
        if (inputStream == null) {
            return fontInfoArr;
        }
        ArrayList arrayList = new ArrayList(Arrays.asList(fontInfoArr));
        try {
            Element documentElement = factory.newDocumentBuilder().parse(inputStream).getDocumentElement();
            String attrValueAndCheckIfNotNull5 = getAttrValueAndCheckIfNotNull("name", documentElement);
            String attrValueAndCheckIfNotNull6 = getAttrValueAndCheckIfNotNull("id", documentElement);
            if (Font_ID.indexOf(attrValueAndCheckIfNotNull6) >= 0) {
                throw new FontAlreadyLoadedException("Font " + attrValueAndCheckIfNotNull6 + " is already loaded !");
            }
            Font_ID.add(attrValueAndCheckIfNotNull6);
            float floatAndCheck = getFloatAndCheck("space", documentElement);
            float floatAndCheck2 = getFloatAndCheck("xHeight", documentElement);
            float floatAndCheck3 = getFloatAndCheck("quad", documentElement);
            int optionalInt = getOptionalInt("skewChar", documentElement, -1);
            int optionalInt2 = getOptionalInt("unicode", documentElement, 0);
            String attrValueAndCheckIfNotNull7 = null;
            try {
                attrValueAndCheckIfNotNull = getAttrValueAndCheckIfNotNull("boldVersion", documentElement);
            } catch (ResourceParseException unused) {
                attrValueAndCheckIfNotNull = null;
            }
            try {
                attrValueAndCheckIfNotNull2 = getAttrValueAndCheckIfNotNull("romanVersion", documentElement);
            } catch (ResourceParseException unused2) {
                attrValueAndCheckIfNotNull2 = null;
            }
            try {
                attrValueAndCheckIfNotNull3 = getAttrValueAndCheckIfNotNull("ssVersion", documentElement);
            } catch (ResourceParseException unused3) {
                attrValueAndCheckIfNotNull3 = null;
            }
            try {
                attrValueAndCheckIfNotNull4 = getAttrValueAndCheckIfNotNull("ttVersion", documentElement);
            } catch (ResourceParseException unused4) {
                attrValueAndCheckIfNotNull4 = null;
            }
            try {
                attrValueAndCheckIfNotNull7 = getAttrValueAndCheckIfNotNull("itVersion", documentElement);
            } catch (ResourceParseException unused5) {
            }
            FontInfo fontInfo = new FontInfo(Font_ID.indexOf(attrValueAndCheckIfNotNull6), this.base, attrValueAndCheckIfNotNull5, optionalInt2, floatAndCheck2, floatAndCheck, floatAndCheck3, attrValueAndCheckIfNotNull, attrValueAndCheckIfNotNull2, attrValueAndCheckIfNotNull3, attrValueAndCheckIfNotNull4, attrValueAndCheckIfNotNull7);
            if (optionalInt != -1) {
                fontInfo.setSkewChar((char) optionalInt);
            }
            NodeList elementsByTagName = documentElement.getElementsByTagName("Char");
            for (int i = 0; i < elementsByTagName.getLength(); i++) {
                processCharElement((Element) elementsByTagName.item(i), fontInfo);
            }
            arrayList.add(fontInfo);
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                FontInfo fontInfo2 = (FontInfo) arrayList.get(i2);
                fontInfo2.setBoldId(Font_ID.indexOf(fontInfo2.boldVersion));
                fontInfo2.setRomanId(Font_ID.indexOf(fontInfo2.romanVersion));
                fontInfo2.setSsId(Font_ID.indexOf(fontInfo2.ssVersion));
                fontInfo2.setTtId(Font_ID.indexOf(fontInfo2.ttVersion));
                fontInfo2.setItId(Font_ID.indexOf(fontInfo2.itVersion));
            }
            this.parsedTextStyles = parseStyleMappings();
            return (FontInfo[]) arrayList.toArray(fontInfoArr);
        } catch (Exception e) {
            throw new XMLResourceParseException("Cannot find the file " + str + "!" + e.toString());
        }
    }

    public Map<String, Number> parseGeneralSettings() throws ResourceParseException {
        HashMap map = new HashMap();
        Element element = (Element) this.root.getElementsByTagName("GeneralSettings").item(0);
        if (element == null) {
            throw new XMLResourceParseException("DefaultTeXFont.xml", "GeneralSettings");
        }
        map.put("mufontid", Integer.valueOf(Font_ID.indexOf(getAttrValueAndCheckIfNotNull("mufontid", element))));
        map.put("spacefontid", Integer.valueOf(Font_ID.indexOf(getAttrValueAndCheckIfNotNull("spacefontid", element))));
        map.put("scriptfactor", Float.valueOf(getFloatAndCheck("scriptfactor", element)));
        map.put("scriptscriptfactor", Float.valueOf(getFloatAndCheck("scriptscriptfactor", element)));
        return map;
    }

    public Map<String, Float> parseParameters() throws ResourceParseException {
        HashMap map = new HashMap();
        Element element = (Element) this.root.getElementsByTagName("Parameters").item(0);
        if (element == null) {
            throw new XMLResourceParseException("DefaultTeXFont.xml", "Parameters");
        }
        NamedNodeMap attributes = element.getAttributes();
        for (int i = 0; i < attributes.getLength(); i++) {
            String name = ((Attr) attributes.item(i)).getName();
            map.put(name, new Float(getFloatAndCheck(name, element)));
        }
        return map;
    }

    public Map<String, CharFont> parseSymbolMappings() throws ParserConfigurationException, ResourceParseException, IOException {
        HashMap map = new HashMap();
        Element element = (Element) this.root.getElementsByTagName("SymbolMappings").item(0);
        if (element == null) {
            throw new XMLResourceParseException("DefaultTeXFont.xml", "SymbolMappings");
        }
        NodeList elementsByTagName = element.getElementsByTagName("Mapping");
        for (int i = 0; i < elementsByTagName.getLength(); i++) {
            String attrValueAndCheckIfNotNull = getAttrValueAndCheckIfNotNull("include", (Element) elementsByTagName.item(i));
            try {
                DocumentBuilder documentBuilderNewDocumentBuilder = factory.newDocumentBuilder();
                InputStream inputStreamOpen = AjLatexMath.getAssetManager().open(attrValueAndCheckIfNotNull);
                Element documentElement = documentBuilderNewDocumentBuilder.parse(inputStreamOpen).getDocumentElement();
                inputStreamOpen.close();
                NodeList elementsByTagName2 = documentElement.getElementsByTagName("SymbolMapping");
                for (int i2 = 0; i2 < elementsByTagName2.getLength(); i2++) {
                    Element element2 = (Element) elementsByTagName2.item(i2);
                    String attrValueAndCheckIfNotNull2 = getAttrValueAndCheckIfNotNull("name", element2);
                    int intAndCheck = getIntAndCheck("ch", element2);
                    String attrValueAndCheckIfNotNull3 = getAttrValueAndCheckIfNotNull("fontId", element2);
                    String attrValueAndCheckIfNotNull4 = null;
                    try {
                        attrValueAndCheckIfNotNull4 = getAttrValueAndCheckIfNotNull("boldId", element2);
                    } catch (ResourceParseException unused) {
                    }
                    if (attrValueAndCheckIfNotNull4 == null) {
                        map.put(attrValueAndCheckIfNotNull2, new CharFont((char) intAndCheck, Font_ID.indexOf(attrValueAndCheckIfNotNull3)));
                    } else {
                        map.put(attrValueAndCheckIfNotNull2, new CharFont((char) intAndCheck, Font_ID.indexOf(attrValueAndCheckIfNotNull3), Font_ID.indexOf(attrValueAndCheckIfNotNull4)));
                    }
                }
            } catch (Exception unused2) {
                throw new XMLResourceParseException("Cannot find the file " + attrValueAndCheckIfNotNull + "!");
            }
        }
        return map;
    }

    Map<String, CharFont[]> parseTextStyleMappings() {
        return this.parsedTextStyles;
    }
}
