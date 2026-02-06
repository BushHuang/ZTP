package com.xh.response.libcommon.avatar;

import com.xh.response.libcommon.R;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¨\u0006\u0007"}, d2 = {"Lcom/xh/response/libcommon/avatar/LibUserAvatarHelper;", "", "()V", "getResByTitle", "", "title", "", "libcommon_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class LibUserAvatarHelper {
    public static final LibUserAvatarHelper INSTANCE = new LibUserAvatarHelper();

    private LibUserAvatarHelper() {
    }

    public final int getResByTitle(String title) {
        if (title != null) {
            switch (title.hashCode()) {
                case 695456:
                    if (title.equals("哥哥")) {
                        return R.mipmap.libcommon_avatar_brother;
                    }
                    break;
                case 727830:
                    if (title.equals("外公")) {
                        return R.mipmap.libcommon_avatar_grandpa;
                    }
                    break;
                case 730096:
                    if (title.equals("外婆")) {
                        return R.mipmap.libcommon_avatar_grandma;
                    }
                    break;
                case 732864:
                    if (title.equals("奶奶")) {
                        return R.mipmap.libcommon_avatar_grandmother;
                    }
                    break;
                case 733440:
                    if (title.equals("妈妈")) {
                        return R.mipmap.libcommon_avatar_mom;
                    }
                    break;
                case 735744:
                    if (title.equals("姐姐")) {
                        return R.mipmap.libcommon_avatar_sister;
                    }
                    break;
                case 935648:
                    if (title.equals("爷爷")) {
                        return R.mipmap.libcommon_avatar_grandfather;
                    }
                    break;
                case 935680:
                    if (title.equals("爸爸")) {
                        return R.mipmap.libcommon_avatar_dad;
                    }
                    break;
            }
        }
        return R.mipmap.libcommon_avatar_custom;
    }
}
