package com.tplink.base.util.wireless;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import java.io.File;

public class i {

    /* renamed from: a  reason: collision with root package name */
    private static final String f45677a = "application/pdf";

    private static void a(Context context, File file, String str) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.addFlags(268435456);
        intent.addCategory("android.intent.category.DEFAULT");
        e(context, intent, str, file);
        context.startActivity(intent);
    }

    private static Uri b(Context context, File file) {
        return c(context, file);
    }

    private static Uri c(Context context, File file) {
        return null;
    }

    public static void d(Context context, File file) {
        if (file != null && file.exists()) {
            a(context, file, f45677a);
        }
    }

    private static void e(Context context, Intent intent, String str, File file) {
        intent.setDataAndType(b(context, file), str);
        intent.addFlags(1);
        intent.addFlags(2);
    }
}
