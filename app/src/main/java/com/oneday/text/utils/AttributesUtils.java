package com.oneday.text.utils;

import android.text.TextUtils;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jsoup.nodes.Attributes;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b¨\u0006\t"}, d2 = {"Lcom/oneday/text/utils/AttributesUtils;", "", "()V", "analysisWidthHeight", "", "attributes", "Lorg/jsoup/nodes/Attributes;", "dimens", "", "power-text-core_release"}, k = 1, mv = {1, 1, 15})
public final class AttributesUtils {
    public static final AttributesUtils INSTANCE = new AttributesUtils();

    private AttributesUtils() {
    }

    public final void analysisWidthHeight(Attributes attributes, float[] dimens) {
        float fSizeToFloat;
        Intrinsics.checkParameterIsNotNull(attributes, "attributes");
        if (dimens == null || dimens.length != 2) {
            return;
        }
        String str = attributes.get("style");
        String str2 = str;
        float fSizeToFloat2 = -1.0f;
        if (TextUtils.isEmpty(str2)) {
            String str3 = attributes.get("width");
            String str4 = attributes.get("height");
            if (TextUtils.isEmpty(str3)) {
                fSizeToFloat = -1.0f;
            } else {
                SizeUtils sizeUtils = SizeUtils.INSTANCE;
                Intrinsics.checkExpressionValueIsNotNull(str3, "widthStr");
                fSizeToFloat = sizeUtils.sizeToFloat(str3);
            }
            if (!TextUtils.isEmpty(str4)) {
                SizeUtils sizeUtils2 = SizeUtils.INSTANCE;
                Intrinsics.checkExpressionValueIsNotNull(str4, "heightStr");
                fSizeToFloat2 = sizeUtils2.sizeToFloat(str4);
            }
        } else {
            Intrinsics.checkExpressionValueIsNotNull(str, "styleStr");
            Iterator<String> it = new Regex(";").split(str2, 0).iterator();
            float fSizeToFloat3 = -1.0f;
            while (it.hasNext()) {
                List<String> listSplit = new Regex(":").split(it.next(), 0);
                if (listSplit.size() == 2) {
                    String str5 = listSplit.get(0);
                    if (str5 == null) {
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
                    }
                    String string = StringsKt.trim((CharSequence) str5).toString();
                    int iHashCode = string.hashCode();
                    if (iHashCode != -1221029593) {
                        if (iHashCode == 113126854 && string.equals("width")) {
                            fSizeToFloat2 = SizeUtils.INSTANCE.sizeToFloat(listSplit.get(1));
                        }
                    } else if (string.equals("height")) {
                        fSizeToFloat3 = SizeUtils.INSTANCE.sizeToFloat(listSplit.get(1));
                    }
                }
            }
            float f = fSizeToFloat2;
            fSizeToFloat2 = fSizeToFloat3;
            fSizeToFloat = f;
        }
        dimens[0] = fSizeToFloat;
        dimens[1] = fSizeToFloat2;
    }
}
