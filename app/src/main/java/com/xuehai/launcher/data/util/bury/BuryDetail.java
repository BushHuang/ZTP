package com.xuehai.launcher.data.util.bury;

import com.xh.xhcore.common.statistic.DataCollectionUtil;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\bv\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\r\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002Â\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010z\u001a\u00020{2\u0006\u0010|\u001a\u00020}J\u0011\u0010~\u001a\u00020{2\u0007\u0010\u007f\u001a\u00030\u0080\u0001H\u0007J&\u0010\u0081\u0001\u001a\u00020{2\u0007\u0010\u007f\u001a\u00030\u0080\u00012\b\u0010\u0082\u0001\u001a\u00030\u0080\u00012\b\u0010\u0083\u0001\u001a\u00030\u0080\u0001H\u0007J\u0012\u0010\u0084\u0001\u001a\u00020{2\u0007\u0010\u0085\u0001\u001a\u00020\u0004H\u0007J\u0012\u0010\u0086\u0001\u001a\u00020{2\u0007\u0010\u007f\u001a\u00030\u0080\u0001H\u0007J\u0012\u0010\u0087\u0001\u001a\u00020{2\u0007\u0010\u0085\u0001\u001a\u00020\u0004H\u0007J\u0012\u0010\u0088\u0001\u001a\u00020{2\u0007\u0010\u0085\u0001\u001a\u00020\u0004H\u0007J\u001a\u0010\u0089\u0001\u001a\u00020{2\b\u0010\u008a\u0001\u001a\u00030\u0080\u00012\u0007\u0010\u008b\u0001\u001a\u00020}J\u001b\u0010\u008c\u0001\u001a\u00020{2\u0007\u0010\u0085\u0001\u001a\u00020\u00042\u0007\u0010\u008d\u0001\u001a\u00020}H\u0007J\u0012\u0010\u008e\u0001\u001a\u00020{2\u0007\u0010\u0085\u0001\u001a\u00020\u0004H\u0007J\u0012\u0010\u008f\u0001\u001a\u00020{2\u0007\u0010\u0085\u0001\u001a\u00020\u0004H\u0007J0\u0010\u0090\u0001\u001a\u00020\u00042%\u0010\u0091\u0001\u001a \u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0092\u0001j\u000f\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001`\u0093\u0001H\u0003J\u0012\u0010\u0094\u0001\u001a\u00020{2\u0007\u0010\u0085\u0001\u001a\u00020\u0004H\u0007J\u0012\u0010\u0095\u0001\u001a\u00020{2\u0007\u0010\u0085\u0001\u001a\u00020\u0004H\u0007J\u0012\u0010\u0096\u0001\u001a\u00020{2\u0007\u0010\u0085\u0001\u001a\u00020\u0004H\u0007J\u0012\u0010\u0097\u0001\u001a\u00020{2\u0007\u0010\u0085\u0001\u001a\u00020\u0004H\u0007J'\u0010\u0098\u0001\u001a\u00020{2\b\u0010\u0082\u0001\u001a\u00030\u0080\u00012\b\u0010\u0099\u0001\u001a\u00030\u0080\u00012\b\u0010\u0083\u0001\u001a\u00030\u0080\u0001H\u0007J\u001c\u0010\u009a\u0001\u001a\u00020{2\b\u0010\u009b\u0001\u001a\u00030\u0080\u00012\u0007\u0010\u009c\u0001\u001a\u00020\u0004H\u0007J\u0013\u0010\u009d\u0001\u001a\u00020{2\b\u0010\u009e\u0001\u001a\u00030\u0080\u0001H\u0007J\u0012\u0010\u009f\u0001\u001a\u00020{2\u0007\u0010\u007f\u001a\u00030\u0080\u0001H\u0007J\u001b\u0010 \u0001\u001a\u00020{2\u0007\u0010¡\u0001\u001a\u00020}2\u0007\u0010¢\u0001\u001a\u00020}H\u0007J\u001d\u0010£\u0001\u001a\u00020{2\b\u0010¡\u0001\u001a\u00030\u0080\u00012\b\u0010¢\u0001\u001a\u00030\u0080\u0001H\u0007J\u0012\u0010¤\u0001\u001a\u00020{2\u0007\u0010\u009c\u0001\u001a\u00020\u0004H\u0007J\u001f\u0010¥\u0001\u001a\u00020{2\t\u0010¦\u0001\u001a\u0004\u0018\u00010\u00042\t\u0010§\u0001\u001a\u0004\u0018\u00010\u0004H\u0007J*\u0010¨\u0001\u001a\u00020{2\t\u0010¦\u0001\u001a\u0004\u0018\u00010\u00042\t\u0010§\u0001\u001a\u0004\u0018\u00010\u00042\t\u0010©\u0001\u001a\u0004\u0018\u00010\u0004H\u0007J\u0012\u0010ª\u0001\u001a\u00020{2\u0007\u0010§\u0001\u001a\u00020\u0004H\u0007J\u0014\u0010«\u0001\u001a\u00020{2\t\u0010¦\u0001\u001a\u0004\u0018\u00010\u0004H\u0007J\u001f\u0010¬\u0001\u001a\u00020{2\t\u0010\u00ad\u0001\u001a\u0004\u0018\u00010\u00042\t\u0010®\u0001\u001a\u0004\u0018\u00010\u0004H\u0007J\u001a\u0010¬\u0001\u001a\u00020{2\u000f\u0010¯\u0001\u001a\n\u0012\u0005\u0012\u00030±\u00010°\u0001H\u0007J*\u0010²\u0001\u001a\u00020{2\t\u0010¦\u0001\u001a\u0004\u0018\u00010\u00042\t\u0010§\u0001\u001a\u0004\u0018\u00010\u00042\t\u0010©\u0001\u001a\u0004\u0018\u00010\u0004H\u0007J%\u0010²\u0001\u001a\u00020{2\t\u0010¦\u0001\u001a\u0004\u0018\u00010\u00042\u000f\u0010¯\u0001\u001a\n\u0012\u0005\u0012\u00030±\u00010°\u0001H\u0007J\u001f\u0010³\u0001\u001a\u00020{2\t\u0010\u00ad\u0001\u001a\u0004\u0018\u00010\u00042\t\u0010®\u0001\u001a\u0004\u0018\u00010\u0004H\u0007J'\u0010´\u0001\u001a\u00020{2\b\u0010µ\u0001\u001a\u00030¶\u00012\b\u0010·\u0001\u001a\u00030\u0080\u00012\b\u0010¸\u0001\u001a\u00030¶\u0001H\u0007J\u001c\u0010¹\u0001\u001a\u00020{2\u0007\u0010\u007f\u001a\u00030\u0080\u00012\b\u0010\u0082\u0001\u001a\u00030\u0080\u0001H\u0007J\u0012\u0010º\u0001\u001a\u00020{2\u0007\u0010»\u0001\u001a\u00020}H\u0007J\u0013\u0010¼\u0001\u001a\u00020{2\b\u0010½\u0001\u001a\u00030\u0080\u0001H\u0007J\u0010\u0010¾\u0001\u001a\u00020{2\u0007\u0010¿\u0001\u001a\u00020}J\u0013\u0010À\u0001\u001a\u00020{2\b\u0010½\u0001\u001a\u00030\u0080\u0001H\u0007J\u0013\u0010Á\u0001\u001a\u00020{2\b\u0010½\u0001\u001a\u00030\u0080\u0001H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010I\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010J\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010K\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010L\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010M\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010N\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010O\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010P\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010Q\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010R\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010S\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010T\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010U\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010V\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010W\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010X\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010Y\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010Z\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010[\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\\\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010]\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010^\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010_\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010`\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010a\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010c\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010d\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010e\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010g\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010h\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010i\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010j\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010k\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010l\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010m\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010o\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010p\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010q\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010r\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010s\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010u\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010v\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010w\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010x\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010y\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006Ã\u0001"}, d2 = {"Lcom/xuehai/launcher/data/util/bury/BuryDetail;", "", "()V", "ANSWER_QUESTION_BACK", "", "ANSWER_QUESTION_INTO", "ANSWER_QUESTION_NEXT", "ANSWER_QUESTION_NEXT_RESULT", "APPLOCK_CHANGE_PASSWORD", "APPLOCK_CHANGE_PASSWORD_INPUT_PASSWORD_AGAIN", "APPLOCK_CHANGE_PASSWORD_INPUT_PASSWORD_AGAIN_QUIT", "APPLOCK_CLOSE", "APPLOCK_CLOSE_DIALOG_SURE", "APPLOCK_CLOSE_QUIT", "APPLOCK_FORGET_PASSWORD", "APPLOCK_FORGET_PASSWORD_SET_PASSWORD_ANGIN", "APPLOCK_FORGET_PASSWORD_SET_PASSWORD_ANGIN_QUIT", "APPLOCK_FORGET_PASSWORD_SET_PASSWORD_QUIT", "APPLOCK_IDENTITY_VERIFY", "APPLOCK_IDENTITY_VERIFY_QUIT", "APPLOCK_QUIT_AFTER_VERIFY_BEFORE_SET", "APPLOCK_QUIT_BEFORE_VERIFY", "APPLOCK_QUIT_PASSWORD_ANSWER", "APPLOCK_SET_PASSWORD_INPUT_AGAIN", "APPLOCK_SET_PASSWORD_INPUT_AGAIN_QUIT", "APPLOCK_SET_PASSWORD_QUIT", "APPLOCK_USER_FORGET_PASSWORD", "APPLOCK_USER_QUIT", "APPLOCK_USER_UNLOCK", "BAN_NOTIFICATION", "CHANGE_PASSWORD_BACK", "CHANGE_PASSWORD_CLICK", "CHANGE_PASSWORD_CLICK_FAIL", "CHANGE_PASSWORD_CLICK_SUCCESS", "CLEAR_DATA", "COMPLEMENTED_STUDENT_INFO_BACK", "COMPLEMENTED_STUDENT_INFO_INTO", "COMPLEMENTED_STUDENT_INFO_NEXT", "COMPLEMENTED_STUDENT_INFO_NEXT_FAIL", "COMPLEMENTED_STUDENT_INFO_NEXT_SUCCESS", "COMPLEMENTED_USER_INFO_BACK", "COMPLEMENTED_USER_INFO_DIALOG", "COMPLEMENTED_USER_INFO_DIALOG_CLICK", "COMPLEMENTED_USER_INFO_FINISH", "COMPLEMENTED_USER_INFO_FINISH_FAIL", "COMPLEMENTED_USER_INFO_FINISH_SUCCESS", "COMPLEMENTED_USER_INFO_GET_CAPTCHA", "COMPLEMENTED_USER_INFO_GET_CAPTCHA_FAIL", "COMPLEMENTED_USER_INFO_GET_CAPTCHA_SUCCESS", "COMPLEMENTED_USER_INFO_INTO", "COMPLEMENT_USER_INFO", "CONNECT_NET", "CONTROL_ADD_COURSE_CONTROL_TIME", "CONTROL_CHANGE_COURSE_CONTROL_TIME", "CONTROL_CHANGE_COURSE_CONTROL_TIME_SUCCESS", "CONTROL_COURSE_SWITCH_OFF", "CONTROL_COURSE_SWITCH_OFF_SUCCESS", "CONTROL_COURSE_SWITCH_ON", "CONTROL_DELETE_COURSE_CONTROL_TIME", "CONTROL_MAIN_SWITCH_OFF", "CONTROL_MAIN_SWITCH_ON", "CONTROL_SHOW_CHANGE_CLASS_DIALOG", "CONTROL_SHOW_CURFEW_DIALOG", "DEVICE_NOT_ALLOW", "FORGET_PASSWORD", "FORGET_PASSWORD_BACK", "FORGET_PASSWORD_NEXT", "FORGET_PASSWORD_NEXT_RESULT", "INSPECT_NET", "LOGIN_NOT_SELF", "LOGIN_OUT", "MODIFY_PASSWORD", "NOTIFICATION_SHOW", "NOT_ALLOW_OFFLINE_LOGIN", "OFFLINE_ACCOUNT_ERROR", "OFFLINE_CONNET_NET", "OFFLINE_DIALOG", "ONLINE_ACCOUNT_ERROR", "RESET_PASSWORD_BACK", "RESET_PASSWORD_FINISH", "RESET_PASSWORD_FINISH_RESULT_FAIL", "RESET_PASSWORD_FINISH_RESULT_SUCCESS", "RESET_PASSWORD_INTO", "SCAN_QR", "SETTINGS_MANAGER", "SET_FIND_PASSWORD_QUESTON_BACK", "SET_FIND_PASSWORD_QUESTON_FINISH", "SET_FIND_PASSWORD_QUESTON_FINISH_RESULT", "SET_FIND_PASSWORD_QUESTON_INTO", "SIGNATURE_CONTACT_INTO", "SIGNATURE_CONTACT_NEXT_PAGE", "SIGNATURE_DEVICE_INFO_INTO", "SIGNATURE_DEVICE_INFO_NEXT_PAGE", "SIGNATURE_FINISH_BUTTON_CLICK", "SIGNATURE_FITTINGS_INTO", "SIGNATURE_FITTINGS_NEXT_PAGE", "SIGNATURE_INTO", "SIGNATURE_PHONE_ERROR", "SIGNATURE_SUCCESS", "STUDENT_CONTROL", "USERCENTER_ABOUT_US", "USERCENTER_APPLICATION", "USERCENTER_ASSIST", "USERCENTER_DAYWORK", "USERCENTER_OUT_LOGIN", "USERCENTER_THEME", "USERCENTER_TRAFFIC", "USERCENTER_UPDATE_CONTENT", "USER_DEAL", "USER_NAME", "USER_NOTICE_INTO", "USER_NOTICE_ITEM_SHOW", "VERIFY_FIND_PASSWORD_INFO_BACK", "VERIFY_FIND_PASSWORD_INFO_GET_CAPTCHA", "VERIFY_FIND_PASSWORD_INFO_GET_CAPTCHA_RESULT_FAIL", "VERIFY_FIND_PASSWORD_INFO_GET_CAPTCHA_RESULT_SUCCESS", "VERIFY_FIND_PASSWORD_INFO_INTO", "VERIFY_FIND_PASSWORD_INFO_NEXT", "VERIFY_FIND_PASSWORD_INFO_RESULT", "VERIFY_PASSWORD", "VERIFY_PASSWORD_QUIT", "VERSION_NAME", "bannerNotificationTime", "", "isAutoClose", "", "changeAppLockPassword", "success", "", "changeAppLockPasswordResult", "consistent", "equal", "changePasswordError", "type", "closeAppLock", "complementedStudentInfoError", "complementedTeacherInfoError", "complementedUserInfoDialog", "count", "onlyShow", "complementedUserInfoError", "isStudent", "complementedUserInfoGetCaptchaFail", "complementedUserInfoSetQuestionResult", "creatData", "map", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "forgetPasswordAnswerQuestionError", "forgetPasswordGetCaptchaResultFail", "forgetPasswordPutVerifyInfoResult", "forgetPasswordResetPasswordResult", "forgetPasswordSetPassword", "set", "forgetpasswordVerifyAnswer", "validate", "text", "isNeedComplementedUserInfo", "complete", "lockApp", "loginOffline", "rememberPassword", "login", "loginOnline", "loginOnlineFailReason", "notificationDelete", "packageName", "id", "notificationReceiver", "title", "onClick", "readAllClick", "readMessage", "messageId", "messageTitle", "idList", "", "Lcom/xuehai/launcher/data/util/bury/BuryDetail$ReadMessageBuryDetailBean;", "readNotification", "receiverMessage", "resourceServiceIntervalChange", "oldInterval", "", "oldTimes", "newInterval", "setAppLockPassword", "signatureClickCommitButton", "isSignatureRight", "unlockResult", "pass", "userCenterClickComplementedUserInfo", "isFinish", "userVerify", "verifyPassword", "ReadMessageBuryDetailBean", "common_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class BuryDetail {
    public static final String ANSWER_QUESTION_BACK = "10207";
    public static final String ANSWER_QUESTION_INTO = "10204";
    public static final String ANSWER_QUESTION_NEXT = "10205";
    public static final String ANSWER_QUESTION_NEXT_RESULT = "10206";
    public static final String APPLOCK_CHANGE_PASSWORD = "10040";
    public static final String APPLOCK_CHANGE_PASSWORD_INPUT_PASSWORD_AGAIN = "10044";
    public static final String APPLOCK_CHANGE_PASSWORD_INPUT_PASSWORD_AGAIN_QUIT = "10045";
    public static final String APPLOCK_CLOSE = "10047";
    public static final String APPLOCK_CLOSE_DIALOG_SURE = "10048";
    public static final String APPLOCK_CLOSE_QUIT = "10050";
    public static final String APPLOCK_FORGET_PASSWORD = "10028";
    public static final String APPLOCK_FORGET_PASSWORD_SET_PASSWORD_ANGIN = "10032";
    public static final String APPLOCK_FORGET_PASSWORD_SET_PASSWORD_ANGIN_QUIT = "10033";
    public static final String APPLOCK_FORGET_PASSWORD_SET_PASSWORD_QUIT = "10031";
    public static final String APPLOCK_IDENTITY_VERIFY = "10055";
    public static final String APPLOCK_IDENTITY_VERIFY_QUIT = "10057";
    public static final String APPLOCK_QUIT_AFTER_VERIFY_BEFORE_SET = "10043";
    public static final String APPLOCK_QUIT_BEFORE_VERIFY = "10042";
    public static final String APPLOCK_QUIT_PASSWORD_ANSWER = "10029";
    public static final String APPLOCK_SET_PASSWORD_INPUT_AGAIN = "10060";
    public static final String APPLOCK_SET_PASSWORD_INPUT_AGAIN_QUIT = "10061";
    public static final String APPLOCK_SET_PASSWORD_QUIT = "10058";
    public static final String APPLOCK_USER_FORGET_PASSWORD = "10037";
    public static final String APPLOCK_USER_QUIT = "10036";
    public static final String APPLOCK_USER_UNLOCK = "10035";
    public static final String BAN_NOTIFICATION = "10199";
    public static final String CHANGE_PASSWORD_BACK = "10198";
    public static final String CHANGE_PASSWORD_CLICK = "10195";
    public static final String CHANGE_PASSWORD_CLICK_FAIL = "10197";
    public static final String CHANGE_PASSWORD_CLICK_SUCCESS = "10196";
    public static final String CLEAR_DATA = "10000";
    public static final String COMPLEMENTED_STUDENT_INFO_BACK = "10209";
    public static final String COMPLEMENTED_STUDENT_INFO_INTO = "10208";
    public static final String COMPLEMENTED_STUDENT_INFO_NEXT = "10210";
    public static final String COMPLEMENTED_STUDENT_INFO_NEXT_FAIL = "10212";
    public static final String COMPLEMENTED_STUDENT_INFO_NEXT_SUCCESS = "10211";
    public static final String COMPLEMENTED_USER_INFO_BACK = "10189";
    public static final String COMPLEMENTED_USER_INFO_DIALOG = "10186";
    public static final String COMPLEMENTED_USER_INFO_DIALOG_CLICK = "10187";
    public static final String COMPLEMENTED_USER_INFO_FINISH = "10190";
    public static final String COMPLEMENTED_USER_INFO_FINISH_FAIL = "10192";
    public static final String COMPLEMENTED_USER_INFO_FINISH_SUCCESS = "10191";
    public static final String COMPLEMENTED_USER_INFO_GET_CAPTCHA = "10193";
    public static final String COMPLEMENTED_USER_INFO_GET_CAPTCHA_FAIL = "10217";
    public static final String COMPLEMENTED_USER_INFO_GET_CAPTCHA_SUCCESS = "10194";
    public static final String COMPLEMENTED_USER_INFO_INTO = "10188";
    public static final String COMPLEMENT_USER_INFO = "10015";
    public static final String CONNECT_NET = "10001";
    public static final String CONTROL_ADD_COURSE_CONTROL_TIME = "10146";
    public static final String CONTROL_CHANGE_COURSE_CONTROL_TIME = "10147";
    public static final String CONTROL_CHANGE_COURSE_CONTROL_TIME_SUCCESS = "10150";
    public static final String CONTROL_COURSE_SWITCH_OFF = "10149";
    public static final String CONTROL_COURSE_SWITCH_OFF_SUCCESS = "10145";
    public static final String CONTROL_COURSE_SWITCH_ON = "10144";
    public static final String CONTROL_DELETE_COURSE_CONTROL_TIME = "10148";
    public static final String CONTROL_MAIN_SWITCH_OFF = "10142";
    public static final String CONTROL_MAIN_SWITCH_ON = "10143";
    public static final String CONTROL_SHOW_CHANGE_CLASS_DIALOG = "10141";
    public static final String CONTROL_SHOW_CURFEW_DIALOG = "10140";
    public static final String DEVICE_NOT_ALLOW = "10012";
    public static final String FORGET_PASSWORD = "10004";
    public static final String FORGET_PASSWORD_BACK = "10173";
    public static final String FORGET_PASSWORD_NEXT = "10174";
    public static final String FORGET_PASSWORD_NEXT_RESULT = "10203";
    public static final String INSPECT_NET = "10002";
    public static final BuryDetail INSTANCE = new BuryDetail();
    public static final String LOGIN_NOT_SELF = "10027";
    public static final String LOGIN_OUT = "10016";
    public static final String MODIFY_PASSWORD = "10018";
    public static final String NOTIFICATION_SHOW = "10200";
    public static final String NOT_ALLOW_OFFLINE_LOGIN = "10009";
    public static final String OFFLINE_ACCOUNT_ERROR = "10010";
    public static final String OFFLINE_CONNET_NET = "10007";
    public static final String OFFLINE_DIALOG = "10006";
    public static final String ONLINE_ACCOUNT_ERROR = "10011";
    public static final String RESET_PASSWORD_BACK = "10182";
    public static final String RESET_PASSWORD_FINISH = "10183";
    public static final String RESET_PASSWORD_FINISH_RESULT_FAIL = "10185";
    public static final String RESET_PASSWORD_FINISH_RESULT_SUCCESS = "10184";
    public static final String RESET_PASSWORD_INTO = "10181";
    public static final String SCAN_QR = "10003";
    public static final String SETTINGS_MANAGER = "10063";
    public static final String SET_FIND_PASSWORD_QUESTON_BACK = "10214";
    public static final String SET_FIND_PASSWORD_QUESTON_FINISH = "10215";
    public static final String SET_FIND_PASSWORD_QUESTON_FINISH_RESULT = "10216";
    public static final String SET_FIND_PASSWORD_QUESTON_INTO = "10213";
    public static final String SIGNATURE_CONTACT_INTO = "10127";
    public static final String SIGNATURE_CONTACT_NEXT_PAGE = "10128";
    public static final String SIGNATURE_DEVICE_INFO_INTO = "10123";
    public static final String SIGNATURE_DEVICE_INFO_NEXT_PAGE = "10124";
    public static final String SIGNATURE_FINISH_BUTTON_CLICK = "10133";
    public static final String SIGNATURE_FITTINGS_INTO = "10125";
    public static final String SIGNATURE_FITTINGS_NEXT_PAGE = "10126";
    public static final String SIGNATURE_INTO = "10129";
    public static final String SIGNATURE_PHONE_ERROR = "10132";
    public static final String SIGNATURE_SUCCESS = "10131";
    public static final String STUDENT_CONTROL = "10026";
    public static final String USERCENTER_ABOUT_US = "10020";
    public static final String USERCENTER_APPLICATION = "10019";
    public static final String USERCENTER_ASSIST = "10022";
    public static final String USERCENTER_DAYWORK = "10025";
    public static final String USERCENTER_OUT_LOGIN = "10021";
    public static final String USERCENTER_THEME = "10023";
    public static final String USERCENTER_TRAFFIC = "10024";
    public static final String USERCENTER_UPDATE_CONTENT = "10062";
    public static final String USER_DEAL = "10013";
    public static final String USER_NAME = "10017";
    public static final String USER_NOTICE_INTO = "10202";
    public static final String USER_NOTICE_ITEM_SHOW = "10201";
    public static final String VERIFY_FIND_PASSWORD_INFO_BACK = "10176";
    public static final String VERIFY_FIND_PASSWORD_INFO_GET_CAPTCHA = "10177";
    public static final String VERIFY_FIND_PASSWORD_INFO_GET_CAPTCHA_RESULT_FAIL = "10218";
    public static final String VERIFY_FIND_PASSWORD_INFO_GET_CAPTCHA_RESULT_SUCCESS = "10178";
    public static final String VERIFY_FIND_PASSWORD_INFO_INTO = "10175";
    public static final String VERIFY_FIND_PASSWORD_INFO_NEXT = "10179";
    public static final String VERIFY_FIND_PASSWORD_INFO_RESULT = "10180";
    public static final String VERIFY_PASSWORD = "10051";
    public static final String VERIFY_PASSWORD_QUIT = "10052";
    public static final String VERSION_NAME = "10014";

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0007\"\u0004\b\u000b\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/xuehai/launcher/data/util/bury/BuryDetail$ReadMessageBuryDetailBean;", "", "id", "", "title", "(Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "getTitle", "setTitle", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "common_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class ReadMessageBuryDetailBean {
        private String id;
        private String title;

        public ReadMessageBuryDetailBean(String str, String str2) {
            this.id = str;
            this.title = str2;
        }

        public static ReadMessageBuryDetailBean copy$default(ReadMessageBuryDetailBean readMessageBuryDetailBean, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = readMessageBuryDetailBean.id;
            }
            if ((i & 2) != 0) {
                str2 = readMessageBuryDetailBean.title;
            }
            return readMessageBuryDetailBean.copy(str, str2);
        }

        public final String getId() {
            return this.id;
        }

        public final String getTitle() {
            return this.title;
        }

        public final ReadMessageBuryDetailBean copy(String id, String title) {
            return new ReadMessageBuryDetailBean(id, title);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ReadMessageBuryDetailBean)) {
                return false;
            }
            ReadMessageBuryDetailBean readMessageBuryDetailBean = (ReadMessageBuryDetailBean) other;
            return Intrinsics.areEqual(this.id, readMessageBuryDetailBean.id) && Intrinsics.areEqual(this.title, readMessageBuryDetailBean.title);
        }

        public final String getId() {
            return this.id;
        }

        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            String str = this.id;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.title;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        public final void setId(String str) {
            this.id = str;
        }

        public final void setTitle(String str) {
            this.title = str;
        }

        public String toString() {
            return "ReadMessageBuryDetailBean(id=" + this.id + ", title=" + this.title + ')';
        }
    }

    private BuryDetail() {
    }

    @JvmStatic
    public static final void changeAppLockPassword(int success) {
        HashMap map = new HashMap();
        map.put("success", Integer.valueOf(success));
        DataCollectionUtil.setBury(2027, "10041", creatData(map));
    }

    @JvmStatic
    public static final void changeAppLockPasswordResult(int success, int consistent, int equal) {
        HashMap map = new HashMap();
        map.put("success", Integer.valueOf(success));
        map.put("consistent", Integer.valueOf(consistent));
        map.put("equal", Integer.valueOf(equal));
        DataCollectionUtil.setBury(2028, "10046", creatData(map));
    }

    @JvmStatic
    public static final void changePasswordError(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        HashMap map = new HashMap();
        map.put("type", type);
        DataCollectionUtil.setBury(1, "10197", creatData(map));
    }

    @JvmStatic
    public static final void closeAppLock(int success) {
        HashMap map = new HashMap();
        map.put("success", Integer.valueOf(success));
        DataCollectionUtil.setBury(2029, "10049", creatData(map));
    }

    @JvmStatic
    public static final void complementedStudentInfoError(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        HashMap map = new HashMap();
        map.put("type", type);
        DataCollectionUtil.setBury(1, "10212", creatData(map));
    }

    @JvmStatic
    public static final void complementedTeacherInfoError(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        HashMap map = new HashMap();
        map.put("type", type);
        DataCollectionUtil.setBury(1, "10192", creatData(map));
    }

    @JvmStatic
    public static final void complementedUserInfoError(String type, boolean isStudent) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (isStudent) {
            complementedStudentInfoError(type);
        } else {
            complementedTeacherInfoError(type);
        }
    }

    @JvmStatic
    public static final void complementedUserInfoGetCaptchaFail(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        HashMap map = new HashMap();
        map.put("type", type);
        DataCollectionUtil.setBury(1, "10217", creatData(map));
    }

    @JvmStatic
    public static final void complementedUserInfoSetQuestionResult(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        HashMap map = new HashMap();
        map.put("type", type);
        DataCollectionUtil.setBury(1, "10216", creatData(map));
    }

    @JvmStatic
    private static final String creatData(HashMap<String, Object> map) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
            String string = jSONObject.toString();
            Intrinsics.checkNotNullExpressionValue(string, "jsonObject.toString()");
            return string;
        } catch (Exception unused) {
            return "";
        }
    }

    @JvmStatic
    public static final void forgetPasswordAnswerQuestionError(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        HashMap map = new HashMap();
        map.put("type", type);
        DataCollectionUtil.setBury(1, "10206", creatData(map));
    }

    @JvmStatic
    public static final void forgetPasswordGetCaptchaResultFail(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        HashMap map = new HashMap();
        map.put("type", type);
        DataCollectionUtil.setBury(1, "10218", creatData(map));
    }

    @JvmStatic
    public static final void forgetPasswordPutVerifyInfoResult(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        HashMap map = new HashMap();
        map.put("type", type);
        DataCollectionUtil.setBury(1, "10180", creatData(map));
    }

    @JvmStatic
    public static final void forgetPasswordResetPasswordResult(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        HashMap map = new HashMap();
        map.put("type", type);
        DataCollectionUtil.setBury(1, "10185", creatData(map));
    }

    @JvmStatic
    public static final void forgetPasswordSetPassword(int consistent, int set, int equal) {
        HashMap map = new HashMap();
        map.put("consistent", Integer.valueOf(consistent));
        map.put("set", Integer.valueOf(set));
        map.put("equal", Integer.valueOf(equal));
        DataCollectionUtil.setBury(2024, "10034", creatData(map));
    }

    @JvmStatic
    public static final void forgetpasswordVerifyAnswer(int validate, String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        HashMap map = new HashMap();
        map.put("validate", Integer.valueOf(validate));
        map.put("text", text);
        DataCollectionUtil.setBury(2023, "10030", creatData(map));
    }

    @JvmStatic
    public static final void isNeedComplementedUserInfo(int complete) {
        HashMap map = new HashMap();
        map.put("complete", Integer.valueOf(complete));
        DataCollectionUtil.setBury(2031, "10054", creatData(map));
    }

    @JvmStatic
    public static final void lockApp(int success) {
        HashMap map = new HashMap();
        map.put("success", Integer.valueOf(success));
        DataCollectionUtil.setBury(2026, "10039", creatData(map));
    }

    @JvmStatic
    public static final void loginOffline(boolean rememberPassword, boolean login) {
        HashMap map = new HashMap();
        map.put("rememberPassword", Integer.valueOf(rememberPassword ? 1 : 0));
        map.put("login", Integer.valueOf(login ? 1 : 0));
        DataCollectionUtil.setBury(2022, "10008", creatData(map));
    }

    @JvmStatic
    public static final void loginOnline(int rememberPassword, int login) {
        HashMap map = new HashMap();
        map.put("rememberPassword", Integer.valueOf(rememberPassword));
        map.put("login", Integer.valueOf(login));
        DataCollectionUtil.setBury(2021, "10005", creatData(map));
    }

    @JvmStatic
    public static final void loginOnlineFailReason(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        HashMap map = new HashMap();
        map.put("text", text);
        DataCollectionUtil.setBury(2034, "10011", creatData(map));
    }

    @JvmStatic
    public static final void notificationDelete(String packageName, String id) {
        if (id == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("id", id);
        if (packageName == null) {
            packageName = "";
        }
        map.put("package_name", packageName);
        DataCollectionUtil.setBury(1, "10255", creatData(map));
    }

    @JvmStatic
    public static final void notificationReceiver(String packageName, String id, String title) {
        if (id == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("id", id);
        if (packageName == null) {
            packageName = "";
        }
        map.put("package_name", packageName);
        if (title == null) {
            title = "";
        }
        map.put("title", title);
        DataCollectionUtil.setBury(1, "10252", creatData(map));
    }

    @JvmStatic
    public static final void onClick(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        DataCollectionUtil.setBury(2020, id);
    }

    @JvmStatic
    public static final void readAllClick(String packageName) {
        HashMap map = new HashMap();
        if (packageName == null) {
            packageName = "";
        }
        map.put("package_name", packageName);
        DataCollectionUtil.setBury(1, "10254", creatData(map));
    }

    @JvmStatic
    public static final void readMessage(String messageId, String messageTitle) {
        if (messageId == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("id", messageId);
        if (messageTitle == null) {
            messageTitle = "";
        }
        map.put("title", messageTitle);
        DataCollectionUtil.setBury(1, "10139", creatData(map));
    }

    @JvmStatic
    public static final void readMessage(List<ReadMessageBuryDetailBean> idList) throws JSONException {
        Intrinsics.checkNotNullParameter(idList, "idList");
        if (idList.isEmpty()) {
            return;
        }
        HashMap map = new HashMap();
        List<ReadMessageBuryDetailBean> list = idList;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (ReadMessageBuryDetailBean readMessageBuryDetailBean : list) {
            JSONObject jSONObject = new JSONObject();
            String id = readMessageBuryDetailBean.getId();
            String str = "";
            if (id == null) {
                id = "";
            }
            JSONObject jSONObjectPut = jSONObject.put("id", id);
            String title = readMessageBuryDetailBean.getTitle();
            if (title != null) {
                str = title;
            }
            arrayList.add(jSONObjectPut.put("title", str));
        }
        map.put("idlist", new JSONArray((Collection) arrayList));
        DataCollectionUtil.setBury(1, "10139", creatData(map));
    }

    @JvmStatic
    public static final void readNotification(String packageName, String id, String title) throws JSONException {
        readNotification(packageName, CollectionsKt.listOf(new ReadMessageBuryDetailBean(id, title)));
    }

    @JvmStatic
    public static final void readNotification(String packageName, List<ReadMessageBuryDetailBean> idList) throws JSONException {
        Intrinsics.checkNotNullParameter(idList, "idList");
        if (packageName == null || idList.isEmpty()) {
            return;
        }
        HashMap map = new HashMap();
        List<ReadMessageBuryDetailBean> list = idList;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (ReadMessageBuryDetailBean readMessageBuryDetailBean : list) {
            JSONObject jSONObject = new JSONObject();
            String id = readMessageBuryDetailBean.getId();
            String str = "";
            if (id == null) {
                id = "";
            }
            JSONObject jSONObjectPut = jSONObject.put("id", id);
            String title = readMessageBuryDetailBean.getTitle();
            if (title != null) {
                str = title;
            }
            arrayList.add(jSONObjectPut.put("title", str));
        }
        map.put("idlist", new JSONArray((Collection) arrayList));
        map.put("package_name", packageName);
        DataCollectionUtil.setBury(1, "10253", creatData(map));
    }

    @JvmStatic
    public static final void receiverMessage(String messageId, String messageTitle) {
        if (messageId == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("id", messageId);
        if (messageTitle == null) {
            messageTitle = "";
        }
        map.put("title", messageTitle);
        DataCollectionUtil.setBury(1, "10138", creatData(map));
    }

    @JvmStatic
    public static final void resourceServiceIntervalChange(long oldInterval, int oldTimes, long newInterval) {
        HashMap map = new HashMap();
        map.put("oldInterval", Long.valueOf(oldInterval));
        map.put("oldTimes", Integer.valueOf(oldTimes));
        map.put("newInterval", Long.valueOf(newInterval));
        DataCollectionUtil.setBury(2000, "10025", creatData(map));
    }

    @JvmStatic
    public static final void setAppLockPassword(int success, int consistent) {
        HashMap map = new HashMap();
        map.put("success", Integer.valueOf(success));
        map.put("consistent", Integer.valueOf(consistent));
        DataCollectionUtil.setBury(2033, "10059", creatData(map));
    }

    @JvmStatic
    public static final void signatureClickCommitButton(boolean isSignatureRight) {
        HashMap map = new HashMap();
        map.put("type", Integer.valueOf(!isSignatureRight ? 1 : 0));
        DataCollectionUtil.setBury(2, "10130", creatData(map));
    }

    @JvmStatic
    public static final void unlockResult(int pass) {
        HashMap map = new HashMap();
        map.put("pass", Integer.valueOf(pass));
        DataCollectionUtil.setBury(2025, "10038", creatData(map));
    }

    @JvmStatic
    public static final void userVerify(int pass) {
        HashMap map = new HashMap();
        map.put("pass", Integer.valueOf(pass));
        DataCollectionUtil.setBury(2032, "10056", creatData(map));
    }

    @JvmStatic
    public static final void verifyPassword(int pass) {
        HashMap map = new HashMap();
        map.put("pass", Integer.valueOf(pass));
        DataCollectionUtil.setBury(2030, "10053", creatData(map));
    }

    public final void bannerNotificationTime(boolean isAutoClose) {
        HashMap map = new HashMap();
        map.put("type", isAutoClose ? "0" : "1");
        DataCollectionUtil.setBury(1, "10200", creatData(map));
    }

    public final void complementedUserInfoDialog(int count, boolean onlyShow) throws JSONException {
        HashMap map = new HashMap();
        map.put("type", String.valueOf(count));
        DataCollectionUtil.setBury(1, onlyShow ? "10186" : "10187", creatData(map));
    }

    public final void userCenterClickComplementedUserInfo(boolean isFinish) {
        HashMap map = new HashMap();
        map.put("type", isFinish ? "1" : "0");
        DataCollectionUtil.setBury(1, "10015", creatData(map));
    }
}
