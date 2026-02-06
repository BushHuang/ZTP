package org.scilab.forge.jlatexmath.core;

import android.graphics.Typeface;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.lang.Character;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DefaultTeXFont implements TeXFont {
    protected static final int BOT = 3;
    protected static final int CAPITALS = 1;
    protected static final int DEPTH = 2;
    protected static final int HEIGHT = 1;
    protected static final int IT = 3;
    protected static final int MID = 1;
    protected static final int NONE = -1;
    protected static final int NUMBERS = 0;
    private static final int NUMBER_OF_FONT_IDS = 256;
    protected static final int REP = 2;
    protected static final int SMALL = 2;
    protected static final int TOP = 0;
    protected static final int UNICODE = 3;
    protected static final int WIDTH = 0;
    private static String[] defaultTextStyleMappings = null;
    private static FontInfo[] fontInfo = null;
    private static Map<String, Number> generalSettings = null;
    private static boolean magnificationEnable = true;
    private static Map<String, Float> parameters;
    private static Map<String, CharFont> symbolMappings;
    private static Map<String, CharFont[]> textStyleMappings;
    protected float factor;
    public boolean isBold;
    public boolean isIt;
    public boolean isRoman;
    public boolean isSs;
    public boolean isTt;
    private final float mPixelSize;
    private final float mPointSize;
    public static List<Character.UnicodeBlock> loadedAlphabets = new ArrayList();
    public static Map<Character.UnicodeBlock, AlphabetRegistration> registeredAlphabets = new HashMap();

    static {
        fontInfo = new FontInfo[0];
        try {
            DefaultTeXFontParser defaultTeXFontParser = new DefaultTeXFontParser();
            loadedAlphabets.add(Character.UnicodeBlock.of('a'));
            fontInfo = defaultTeXFontParser.parseFontDescriptions(fontInfo);
            parameters = defaultTeXFontParser.parseParameters();
            textStyleMappings = defaultTeXFontParser.parseTextStyleMappings();
            defaultTextStyleMappings = defaultTeXFontParser.parseDefaultTextStyleMappings();
            symbolMappings = defaultTeXFontParser.parseSymbolMappings();
            Map<String, Number> generalSettings2 = defaultTeXFontParser.parseGeneralSettings();
            generalSettings = generalSettings2;
            generalSettings2.put("textfactor", 1);
        } catch (Exception e) {
            e.printStackTrace();
        }
        int iIntValue = generalSettings.get("mufontid").intValue();
        if (iIntValue >= 0) {
            FontInfo[] fontInfoArr = fontInfo;
            if (iIntValue < fontInfoArr.length && fontInfoArr[iIntValue] != null) {
                return;
            }
        }
        throw new XMLResourceParseException("DefaultTeXFont.xml", "GeneralSettings", "mufontid", "contains an unknown font id!");
    }

    public DefaultTeXFont(float f, float f2) {
        this.factor = 1.0f;
        this.isBold = false;
        this.isRoman = false;
        this.isSs = false;
        this.isTt = false;
        this.isIt = false;
        this.mPointSize = f;
        this.mPixelSize = f2;
    }

    public DefaultTeXFont(float f, float f2, float f3, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.factor = 1.0f;
        this.isBold = false;
        this.isRoman = false;
        this.isSs = false;
        this.isTt = false;
        this.isIt = false;
        this.mPointSize = f;
        this.mPixelSize = f2;
        this.factor = f3;
        this.isBold = z;
        this.isRoman = z2;
        this.isSs = z3;
        this.isTt = z4;
        this.isIt = z5;
    }

    public static void addAlphabet(Character.UnicodeBlock unicodeBlock, InputStream inputStream, String str, InputStream inputStream2, String str2, InputStream inputStream3, String str3) throws IOException, ResourceParseException {
        if (loadedAlphabets.contains(unicodeBlock)) {
            return;
        }
        addTeXFontDescription(inputStream, str);
        SymbolAtom.addSymbolAtom(inputStream2, str2);
        TeXFormula.addSymbolMappings(inputStream3, str3);
        loadedAlphabets.add(unicodeBlock);
    }

    public static void addAlphabet(Character.UnicodeBlock unicodeBlock, String str) throws IOException, ResourceParseException {
        String str2 = "fonts/" + str + "/language_" + str + ".xml";
        String str3 = "fonts/" + str + "/symbols_" + str + ".xml";
        String str4 = "fonts/" + str + "/mappings_" + str + ".xml";
        try {
            addAlphabet(unicodeBlock, AjLatexMath.getAssetManager().open(str2), str2, TeXFormula.class.getResourceAsStream(str3), str3, TeXFormula.class.getResourceAsStream(str4), str4);
        } catch (FontAlreadyLoadedException unused) {
        }
    }

    private static void addAlphabet(Object obj, Character.UnicodeBlock[] unicodeBlockArr, String str) throws ResourceParseException, IOException {
        boolean z = false;
        for (int i = 0; !z && i < unicodeBlockArr.length; i++) {
            z = loadedAlphabets.contains(unicodeBlockArr[i]) || z;
        }
        if (z) {
            return;
        }
        TeXParser.isLoading = true;
        addTeXFontDescription(obj, AjLatexMath.getAssetManager().open(str), str);
        for (Character.UnicodeBlock unicodeBlock : unicodeBlockArr) {
            loadedAlphabets.add(unicodeBlock);
        }
        TeXParser.isLoading = false;
    }

    public static void addAlphabet(AlphabetRegistration alphabetRegistration) throws ResourceParseException, IOException {
        if (alphabetRegistration != null) {
            try {
                addAlphabet(alphabetRegistration.getPackage(), alphabetRegistration.getUnicodeBlock(), alphabetRegistration.getTeXFontFileName());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private static void addTeXFontDescription(InputStream inputStream, String str) throws IOException, ResourceParseException {
        DefaultTeXFontParser defaultTeXFontParser = new DefaultTeXFontParser(inputStream, str);
        fontInfo = defaultTeXFontParser.parseFontDescriptions(fontInfo);
        textStyleMappings.putAll(defaultTeXFontParser.parseTextStyleMappings());
        symbolMappings.putAll(defaultTeXFontParser.parseSymbolMappings());
        inputStream.close();
    }

    private static void addTeXFontDescription(Object obj, InputStream inputStream, String str) throws ResourceParseException, IOException {
        DefaultTeXFontParser defaultTeXFontParser = new DefaultTeXFontParser(obj, inputStream, str);
        fontInfo = defaultTeXFontParser.parseFontDescriptions(fontInfo);
        defaultTeXFontParser.parseExtraPath();
        textStyleMappings.putAll(defaultTeXFontParser.parseTextStyleMappings());
        symbolMappings.putAll(defaultTeXFontParser.parseSymbolMappings());
        inputStream.close();
    }

    public static void addTeXFontDescription(String str) throws IOException, ResourceParseException {
        try {
            addTeXFontDescription(new FileInputStream(str), str);
        } catch (FileNotFoundException e) {
            throw new ResourceParseException(str, e);
        }
    }

    public static void enableMagnification(boolean z) {
        magnificationEnable = z;
    }

    private Char getChar(char c, CharFont[] charFontArr, int i) {
        char c2;
        int i2;
        if (c >= '0' && c <= '9') {
            c2 = 0;
            i2 = c - '0';
        } else if (c >= 'a' && c <= 'z') {
            c2 = 2;
            i2 = c - 'a';
        } else if (c < 'A' || c > 'Z') {
            c2 = 3;
            i2 = c;
        } else {
            c2 = 1;
            i2 = c - 'A';
        }
        return charFontArr[c2] == null ? getDefaultChar(c, i) : getChar(new CharFont((char) (charFontArr[c2].c + i2), charFontArr[c2].fontId), i);
    }

    private Metrics getMetrics(CharFont charFont, float f) {
        float[] metrics = fontInfo[charFont.fontId].getMetrics(charFont.c);
        return new Metrics(metrics[0], metrics[1], metrics[2], metrics[3], f * TeXFormula.PIXELS_PER_POINT, f);
    }

    private static float getParameter(String str) {
        Float f = parameters.get(str);
        if (f == null) {
            return 0.0f;
        }
        return f.floatValue();
    }

    public static float getSizeFactor(int i) {
        if (i < 2) {
            return 1.0f;
        }
        return i < 4 ? generalSettings.get("textfactor").floatValue() : i < 6 ? generalSettings.get("scriptfactor").floatValue() : generalSettings.get("scriptscriptfactor").floatValue();
    }

    public static void registerAlphabet(AlphabetRegistration alphabetRegistration) {
        for (Character.UnicodeBlock unicodeBlock : alphabetRegistration.getUnicodeBlock()) {
            registeredAlphabets.put(unicodeBlock, alphabetRegistration);
        }
    }

    public static void setMagnification(float f) {
        if (magnificationEnable) {
            TeXIcon.magFactor = f / 1000.0f;
        }
    }

    public static void setMathSizes(float f, float f2, float f3, float f4) {
        if (magnificationEnable) {
            generalSettings.put("scriptfactor", Float.valueOf(Math.abs(f3 / f)));
            generalSettings.put("scriptscriptfactor", Float.valueOf(Math.abs(f4 / f)));
            generalSettings.put("textfactor", Float.valueOf(Math.abs(f2 / f)));
            TeXIcon.defaultSize = Math.abs(f);
        }
    }

    @Override
    public TeXFont copy() {
        return new DefaultTeXFont(this.mPointSize, this.mPixelSize, this.factor, this.isBold, this.isRoman, this.isSs, this.isTt, this.isIt);
    }

    @Override
    public TeXFont deriveFont(float f) {
        return new DefaultTeXFont(f, this.mPixelSize, this.factor, this.isBold, this.isRoman, this.isSs, this.isTt, this.isIt);
    }

    @Override
    public float getAxisHeight(int i) {
        return getParameter("axisheight") * getSizeFactor(i) * TeXFormula.PIXELS_PER_POINT;
    }

    @Override
    public float getBigOpSpacing1(int i) {
        return getParameter("bigopspacing1") * getSizeFactor(i) * TeXFormula.PIXELS_PER_POINT;
    }

    @Override
    public float getBigOpSpacing2(int i) {
        return getParameter("bigopspacing2") * getSizeFactor(i) * TeXFormula.PIXELS_PER_POINT;
    }

    @Override
    public float getBigOpSpacing3(int i) {
        return getParameter("bigopspacing3") * getSizeFactor(i) * TeXFormula.PIXELS_PER_POINT;
    }

    @Override
    public float getBigOpSpacing4(int i) {
        return getParameter("bigopspacing4") * getSizeFactor(i) * TeXFormula.PIXELS_PER_POINT;
    }

    @Override
    public float getBigOpSpacing5(int i) {
        return getParameter("bigopspacing5") * getSizeFactor(i) * TeXFormula.PIXELS_PER_POINT;
    }

    @Override
    public boolean getBold() {
        return this.isBold;
    }

    @Override
    public Char getChar(char c, String str, int i) throws TextStyleMappingNotFoundException {
        CharFont[] charFontArr = textStyleMappings.get(str);
        if (charFontArr != null) {
            return getChar(c, charFontArr, i);
        }
        throw new TextStyleMappingNotFoundException(str);
    }

    @Override
    public Char getChar(String str, int i) throws SymbolMappingNotFoundException {
        CharFont charFont = symbolMappings.get(str);
        if (charFont != null) {
            return getChar(charFont, i);
        }
        throw new SymbolMappingNotFoundException(str);
    }

    @Override
    public Char getChar(CharFont charFont, int i) {
        float sizeFactor = getSizeFactor(i);
        int itId = this.isBold ? charFont.boldFontId : charFont.fontId;
        FontInfo fontInfo2 = fontInfo[itId];
        if (this.isBold && charFont.fontId == charFont.boldFontId) {
            itId = fontInfo2.getBoldId();
            fontInfo2 = fontInfo[itId];
            charFont = new CharFont(charFont.c, itId, i);
        }
        if (this.isRoman) {
            itId = fontInfo2.getRomanId();
            fontInfo2 = fontInfo[itId];
            charFont = new CharFont(charFont.c, itId, i);
        }
        if (this.isSs) {
            itId = fontInfo2.getSsId();
            fontInfo2 = fontInfo[itId];
            charFont = new CharFont(charFont.c, itId, i);
        }
        if (this.isTt) {
            itId = fontInfo2.getTtId();
            fontInfo2 = fontInfo[itId];
            charFont = new CharFont(charFont.c, itId, i);
        }
        if (this.isIt) {
            itId = fontInfo2.getItId();
            fontInfo2 = fontInfo[itId];
            charFont = new CharFont(charFont.c, itId, i);
        }
        return new Char(charFont.c, fontInfo2.getFont(), itId, getMetrics(charFont, this.factor * sizeFactor));
    }

    @Override
    public Char getDefaultChar(char c, int i) {
        return (c < '0' || c > '9') ? (c < 'a' || c > 'z') ? getChar(c, defaultTextStyleMappings[1], i) : getChar(c, defaultTextStyleMappings[2], i) : getChar(c, defaultTextStyleMappings[0], i);
    }

    @Override
    public float getDefaultRuleThickness(int i) {
        return getParameter("defaultrulethickness") * getSizeFactor(i) * TeXFormula.PIXELS_PER_POINT;
    }

    @Override
    public float getDenom1(int i) {
        return getParameter("denom1") * getSizeFactor(i) * TeXFormula.PIXELS_PER_POINT;
    }

    @Override
    public float getDenom2(int i) {
        return getParameter("denom2") * getSizeFactor(i) * TeXFormula.PIXELS_PER_POINT;
    }

    @Override
    public float getEM(int i) {
        return getSizeFactor(i) * TeXFormula.PIXELS_PER_POINT;
    }

    @Override
    public Extension getExtension(Char r10, int i) {
        Typeface font = r10.getFont();
        int fontCode = r10.getFontCode();
        float sizeFactor = getSizeFactor(i);
        int[] extension = fontInfo[fontCode].getExtension(r10.getChar());
        Char[] charArr = new Char[extension.length];
        for (int i2 = 0; i2 < extension.length; i2++) {
            if (extension[i2] == -1) {
                charArr[i2] = null;
            } else {
                charArr[i2] = new Char((char) extension[i2], font, fontCode, getMetrics(new CharFont((char) extension[i2], fontCode), sizeFactor));
            }
        }
        return new Extension(charArr[0], charArr[1], charArr[2], charArr[3]);
    }

    @Override
    public boolean getIt() {
        return this.isIt;
    }

    @Override
    public float getKern(CharFont charFont, CharFont charFont2, int i) {
        if (charFont.fontId == charFont2.fontId) {
            return fontInfo[charFont.fontId].getKern(charFont.c, charFont2.c, getSizeFactor(i) * TeXFormula.PIXELS_PER_POINT);
        }
        return 0.0f;
    }

    @Override
    public CharFont getLigature(CharFont charFont, CharFont charFont2) {
        if (charFont.fontId == charFont2.fontId) {
            return fontInfo[charFont.fontId].getLigature(charFont.c, charFont2.c);
        }
        return null;
    }

    @Override
    public int getMuFontId() {
        return generalSettings.get("mufontid").intValue();
    }

    @Override
    public Char getNextLarger(Char r5, int i) {
        CharFont nextLarger = fontInfo[r5.getFontCode()].getNextLarger(r5.getChar());
        return new Char(nextLarger.c, fontInfo[nextLarger.fontId].getFont(), nextLarger.fontId, getMetrics(nextLarger, getSizeFactor(i)));
    }

    @Override
    public float getNum1(int i) {
        return getParameter("num1") * getSizeFactor(i) * TeXFormula.PIXELS_PER_POINT;
    }

    @Override
    public float getNum2(int i) {
        return getParameter("num2") * getSizeFactor(i) * TeXFormula.PIXELS_PER_POINT;
    }

    @Override
    public float getNum3(int i) {
        return getParameter("num3") * getSizeFactor(i) * TeXFormula.PIXELS_PER_POINT;
    }

    public float getPixelSize() {
        return this.mPixelSize;
    }

    @Override
    public float getQuad(int i, int i2) {
        return fontInfo[i2].getQuad(getSizeFactor(i) * TeXFormula.PIXELS_PER_POINT);
    }

    @Override
    public boolean getRoman() {
        return this.isRoman;
    }

    @Override
    public float getScaleFactor() {
        return this.factor;
    }

    @Override
    public float getSize() {
        return this.mPointSize;
    }

    @Override
    public float getSkew(CharFont charFont, int i) {
        char skewChar = fontInfo[charFont.fontId].getSkewChar();
        if (skewChar == 65535) {
            return 0.0f;
        }
        return getKern(charFont, new CharFont(skewChar, charFont.fontId), i);
    }

    @Override
    public float getSpace(int i) {
        return fontInfo[generalSettings.get("spacefontid").intValue()].getSpace(getSizeFactor(i) * TeXFormula.PIXELS_PER_POINT);
    }

    @Override
    public boolean getSs() {
        return this.isSs;
    }

    @Override
    public float getSub1(int i) {
        return getParameter("sub1") * getSizeFactor(i) * TeXFormula.PIXELS_PER_POINT;
    }

    @Override
    public float getSub2(int i) {
        return getParameter("sub2") * getSizeFactor(i) * TeXFormula.PIXELS_PER_POINT;
    }

    @Override
    public float getSubDrop(int i) {
        return getParameter("subdrop") * getSizeFactor(i) * TeXFormula.PIXELS_PER_POINT;
    }

    @Override
    public float getSup1(int i) {
        return getParameter("sup1") * getSizeFactor(i) * TeXFormula.PIXELS_PER_POINT;
    }

    @Override
    public float getSup2(int i) {
        return getParameter("sup2") * getSizeFactor(i) * TeXFormula.PIXELS_PER_POINT;
    }

    @Override
    public float getSup3(int i) {
        return getParameter("sup3") * getSizeFactor(i) * TeXFormula.PIXELS_PER_POINT;
    }

    @Override
    public float getSupDrop(int i) {
        return getParameter("supdrop") * getSizeFactor(i) * TeXFormula.PIXELS_PER_POINT;
    }

    @Override
    public boolean getTt() {
        return this.isTt;
    }

    @Override
    public float getXHeight(int i, int i2) {
        return fontInfo[i2].getXHeight(getSizeFactor(i) * TeXFormula.PIXELS_PER_POINT);
    }

    @Override
    public boolean hasNextLarger(Char r3) {
        return fontInfo[r3.getFontCode()].getNextLarger(r3.getChar()) != null;
    }

    @Override
    public boolean hasSpace(int i) {
        return fontInfo[i].hasSpace();
    }

    @Override
    public boolean isExtensionChar(Char r3) {
        return fontInfo[r3.getFontCode()].getExtension(r3.getChar()) != null;
    }

    @Override
    public TeXFont scaleFont(float f) {
        return new DefaultTeXFont(this.mPointSize, this.mPixelSize, f, this.isBold, this.isRoman, this.isSs, this.isTt, this.isIt);
    }

    @Override
    public void setBold(boolean z) {
        this.isBold = z;
    }

    @Override
    public void setIt(boolean z) {
        this.isIt = z;
    }

    @Override
    public void setRoman(boolean z) {
        this.isRoman = z;
    }

    @Override
    public void setSs(boolean z) {
        this.isSs = z;
    }

    @Override
    public void setTt(boolean z) {
        this.isTt = z;
    }
}
