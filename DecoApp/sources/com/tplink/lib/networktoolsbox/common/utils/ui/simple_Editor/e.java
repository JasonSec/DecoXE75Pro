package com.tplink.lib.networktoolsbox.common.utils.ui.simple_Editor;

import android.content.Context;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.common.utils.ui.simple_Editor.InputCheckUtil;

public class e {

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f54225a;

        static {
            int[] iArr = new int[InputCheckUtil.CheckResultType.values().length];
            f54225a = iArr;
            try {
                iArr[InputCheckUtil.CheckResultType.INPUT_OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    private e() {
    }

    public static a d(Context context) {
        return new d(context);
    }

    public static a e(Context context) {
        return new b(context);
    }

    public static a f(Context context) {
        return new c(context);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String g(Context context, String str) {
        if (str != null) {
            str = str.trim();
        }
        if (a.f54225a[InputCheckUtil.a(str, 1, 100).ordinal()] == 1) {
            return null;
        }
        return String.format(context.getString(c.r.tools_channel_num), new Object[]{1, 100});
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String h(Context context, String str) {
        if (str != null) {
            str = str.trim();
        }
        if (a.f54225a[InputCheckUtil.a(str, -100, 50).ordinal()] == 1) {
            return null;
        }
        return String.format(context.getString(c.r.tools_channel_num), new Object[]{-100, 50});
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String i(Context context, String str) {
        if (str != null) {
            str = str.trim();
        }
        if (a.f54225a[InputCheckUtil.a(str, 1, 1000).ordinal()] == 1) {
            return null;
        }
        return String.format(context.getString(c.r.tools_channel_num), new Object[]{1, 1000});
    }
}
