package org.scilab.forge.jlatexmath.core;

import java.util.HashMap;
import java.util.regex.Matcher;

public class NewCommandMacro {
    protected static HashMap<String, String> macrocode = new HashMap<>();
    protected static HashMap<String, String> macroreplacement = new HashMap<>();

    public static void addNewCommand(String str, String str2, int i) throws ParseException {
        macrocode.put(str, str2);
        MacroInfo.Commands.put(str, new MacroInfo("org.scilab.forge.jlatexmath.core.NewCommandMacro", "executeMacro", i));
    }

    public static void addNewCommand(String str, String str2, int i, String str3) throws ParseException {
        if (macrocode.get(str) == null) {
            macrocode.put(str, str2);
            macroreplacement.put(str, str3);
            MacroInfo.Commands.put(str, new MacroInfo("org.scilab.forge.jlatexmath.core.NewCommandMacro", "executeMacro", i, 1.0f));
        } else {
            throw new ParseException("Command " + str + " already exists ! Use renewcommand instead ...");
        }
    }

    public static void addReNewCommand(String str, String str2, int i) {
        if (macrocode.get(str) != null) {
            macrocode.put(str, str2);
            MacroInfo.Commands.put(str, new MacroInfo("org.scilab.forge.jlatexmath.core.NewCommandMacro", "executeMacro", i));
        } else {
            throw new ParseException("Command " + str + " is not defined ! Use newcommand instead ...");
        }
    }

    public static boolean isMacro(String str) {
        return macrocode.containsKey(str);
    }

    public String executeMacro(TeXParser teXParser, String[] strArr) {
        int i = 0;
        String strReplaceAll = macrocode.get(strArr[0]);
        int length = strArr.length - 11;
        int i2 = length + 1;
        if (strArr[i2] == null) {
            if (macroreplacement.get(strArr[0]) != null) {
                strReplaceAll = strReplaceAll.replaceAll("#1", Matcher.quoteReplacement(macroreplacement.get(strArr[0])));
            }
            for (int i3 = 1; i3 <= length; i3++) {
                strReplaceAll = strReplaceAll.replaceAll("#" + (i3 + i), Matcher.quoteReplacement(strArr[i3]));
            }
            return strReplaceAll;
        }
        strReplaceAll = strReplaceAll.replaceAll("#1", Matcher.quoteReplacement(strArr[i2]));
        i = 1;
        while (i3 <= length) {
        }
        return strReplaceAll;
    }
}
