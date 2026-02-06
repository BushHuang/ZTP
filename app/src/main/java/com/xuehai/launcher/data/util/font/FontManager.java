package com.xuehai.launcher.data.util.font;

import com.google.gson.reflect.TypeToken;
import com.xuehai.launcher.common.constants.FilePath;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.provider.core.font.FontEntity;
import com.zaze.utils.JsonUtil;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.io.FilesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0007J\u0016\u0010\u000f\u001a\u00020\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0011H\u0007J\u0010\u0010\u0012\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0007J\u0010\u0010\u0013\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0007J\u000e\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0011H\u0007J\u0010\u0010\u0015\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u000eH\u0007J\u0016\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00112\u0006\u0010\u0017\u001a\u00020\u0004H\u0003J\u000e\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0011H\u0007J\u0016\u0010\u0019\u001a\u00020\f2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001bH\u0007J\u0016\u0010\u001c\u001a\u00020\f2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001bH\u0007J\u001e\u0010\u001d\u001a\u00020\f2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001b2\u0006\u0010\u0017\u001a\u00020\u0004H\u0003J\u0016\u0010\u001e\u001a\u00020\f2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001bH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/xuehai/launcher/data/util/font/FontManager;", "", "()V", "CURRENT_CONFIG_PATH", "", "FONT_PATH", "LATEST_CONFIG_PATH", "OPERATION_ADD", "", "OPERATION_REPLACE", "OPERATION_UPDATE", "addOrUpdateFont", "", "font", "Lcom/xuehai/provider/core/font/FontEntity;", "batchDeleteFonts", "fonts", "", "deleteFont", "downloadFont", "getCurrentFontConfig", "getFontPath", "getFontsConfigByPath", "path", "getLatestFontConfig", "refreshFontConfig", "list", "", "setCurrentFontConfig", "setFontsByPath", "setLatestFontConfig", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class FontManager {
    private static final int OPERATION_ADD = 1;
    private static final int OPERATION_REPLACE = 3;
    private static final int OPERATION_UPDATE = 2;
    public static final FontManager INSTANCE = new FontManager();
    private static final String FONT_PATH = FilePath.KEEP_DIR + "/font/";
    private static final String CURRENT_CONFIG_PATH = FONT_PATH + "current_config.ini";
    private static final String LATEST_CONFIG_PATH = FONT_PATH + "latest_config.ini";

    private FontManager() {
    }

    @JvmStatic
    public static final void addOrUpdateFont(FontEntity font) throws IOException {
        Intrinsics.checkNotNullParameter(font, "font");
        List<FontEntity> currentFontConfig = getCurrentFontConfig();
        FontEntity fontEntity = null;
        for (FontEntity fontEntity2 : currentFontConfig) {
            if (Intrinsics.areEqual(fontEntity2.getFontCode(), font.getFontCode())) {
                fontEntity = fontEntity2;
            }
        }
        if (Intrinsics.areEqual(fontEntity, font)) {
            return;
        }
        if (fontEntity != null) {
            currentFontConfig.remove(fontEntity);
            File file = new File(getFontPath(fontEntity));
            if (file.exists()) {
                MyLog.i("[Lc]::Debug", "移除旧字体" + fontEntity.getFontType());
                file.delete();
            }
        }
        currentFontConfig.add(font);
        setCurrentFontConfig(currentFontConfig);
    }

    @JvmStatic
    public static final void batchDeleteFonts(List<FontEntity> fonts) throws IOException {
        Intrinsics.checkNotNullParameter(fonts, "fonts");
        Iterator<T> it = fonts.iterator();
        while (it.hasNext()) {
            File file = new File(getFontPath((FontEntity) it.next()));
            if (file.exists()) {
                file.delete();
            }
        }
        List<FontEntity> currentFontConfig = getCurrentFontConfig();
        currentFontConfig.removeAll(fonts);
        setCurrentFontConfig(currentFontConfig);
    }

    @JvmStatic
    public static final void deleteFont(FontEntity font) throws IOException {
        Intrinsics.checkNotNullParameter(font, "font");
        File file = new File(getFontPath(font));
        if (file.exists()) {
            file.delete();
        }
        List<FontEntity> currentFontConfig = getCurrentFontConfig();
        currentFontConfig.remove(font);
        setCurrentFontConfig(currentFontConfig);
    }

    @JvmStatic
    public static final void downloadFont(FontEntity font) {
        Intrinsics.checkNotNullParameter(font, "font");
        FontDownloadManager.addFontDownloadTask(font);
    }

    @JvmStatic
    public static final List<FontEntity> getCurrentFontConfig() {
        return getFontsConfigByPath(CURRENT_CONFIG_PATH);
    }

    @JvmStatic
    public static final String getFontPath(FontEntity font) {
        Intrinsics.checkNotNullParameter(font, "font");
        return FONT_PATH + font.getMd5();
    }

    @JvmStatic
    private static final List<FontEntity> getFontsConfigByPath(String path) {
        List<FontEntity> jsonToList;
        File file = new File(path);
        return (!file.exists() || (jsonToList = JsonUtil.parseJsonToList(FilesKt.readText$default(file, null, 1, null), new TypeToken<List<? extends FontEntity>>() {
        }.getType())) == null) ? new ArrayList() : jsonToList;
    }

    @JvmStatic
    public static final List<FontEntity> getLatestFontConfig() {
        return getFontsConfigByPath(LATEST_CONFIG_PATH);
    }

    @JvmStatic
    public static final void refreshFontConfig(List<? extends FontEntity> list) throws IOException {
        Intrinsics.checkNotNullParameter(list, "list");
        setLatestFontConfig(list);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        List<? extends FontEntity> list2 = list;
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList2.add(((FontEntity) it.next()).getFontCode());
        }
        List<FontEntity> currentFontConfig = getCurrentFontConfig();
        for (FontEntity fontEntity : currentFontConfig) {
            for (FontEntity fontEntity2 : list2) {
                if (Intrinsics.areEqual(fontEntity2.getFontCode(), fontEntity.getFontCode()) && !Intrinsics.areEqual(fontEntity2, fontEntity) && fontEntity2.getOperationType() == 3) {
                    arrayList.add(fontEntity);
                }
            }
        }
        for (FontEntity fontEntity3 : currentFontConfig) {
            if (!arrayList2.contains(fontEntity3.getFontCode())) {
                arrayList.add(fontEntity3);
            }
        }
        if (!arrayList.isEmpty()) {
            batchDeleteFonts(arrayList);
        }
    }

    @JvmStatic
    public static final void setCurrentFontConfig(List<? extends FontEntity> list) throws IOException {
        Intrinsics.checkNotNullParameter(list, "list");
        setFontsByPath(list, CURRENT_CONFIG_PATH);
    }

    @JvmStatic
    private static final void setFontsByPath(List<? extends FontEntity> list, String path) throws IOException {
        try {
            String strObjToJson = JsonUtil.objToJson(list);
            File file = new File(path);
            if (!file.exists()) {
                if (!file.getParentFile().exists()) {
                    file.getParentFile().mkdirs();
                }
                file.createNewFile();
            }
            Intrinsics.checkNotNullExpressionValue(strObjToJson, "json");
            FilesKt.writeText$default(file, strObjToJson, null, 2, null);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @JvmStatic
    public static final void setLatestFontConfig(List<? extends FontEntity> list) throws IOException {
        Intrinsics.checkNotNullParameter(list, "list");
        setFontsByPath(list, LATEST_CONFIG_PATH);
    }
}
