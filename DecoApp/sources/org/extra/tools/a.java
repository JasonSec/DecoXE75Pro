package org.extra.tools;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import java.io.File;
import org.extra.relinker.c;

public abstract class a {

    /* renamed from: a  reason: collision with root package name */
    public static final String f102629a = "a";

    /* renamed from: b  reason: collision with root package name */
    private static Context f102630b;

    public static Context a() {
        return f102630b;
    }

    private static boolean b(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            System.load((context.getApplicationInfo().dataDir + "/lib") + File.separator + "lib" + str + ".so");
            return true;
        } catch (Throwable th2) {
            Log.i(f102629a, "load  fail! Error: " + th2.getMessage());
            return false;
        }
    }

    private static boolean c(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            System.loadLibrary(str);
            return true;
        } catch (Throwable th2) {
            String str2 = f102629a;
            Log.i(str2, "loadLibrary " + str + " fail! Error: " + th2.getMessage());
            return false;
        }
    }

    private static void d(Context context, String str) {
        if (!c(str) && !b(context, str)) {
            f(context, str);
        }
    }

    public static void e(String str) {
        try {
            f102630b = ((Application) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke((Object) null, (Object[]) null)).getApplicationContext();
        } catch (Exception unused) {
        }
        d(f102630b, str);
    }

    private static boolean f(Context context, String str) {
        if (context != null && !TextUtils.isEmpty(str)) {
            try {
                c.a(context, str);
                return true;
            } catch (Throwable unused) {
            }
        }
        return false;
    }
}
