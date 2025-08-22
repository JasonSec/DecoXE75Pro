package com.tplink.base.util;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import com.tplink.cloud.bean.ota.AppPlatform;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

public class y {

    /* renamed from: a  reason: collision with root package name */
    public static final int f45907a = 0;

    /* renamed from: b  reason: collision with root package name */
    public static final int f45908b = 1;

    /* renamed from: c  reason: collision with root package name */
    public static final int f45909c = 3;

    public static int a(Context context) {
        int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", AppPlatform.ANDROID);
        if (identifier > 0) {
            return context.getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    public static boolean b(Activity activity, boolean z10) {
        View decorView = activity.getWindow().getDecorView();
        if (decorView == null) {
            return false;
        }
        int systemUiVisibility = decorView.getSystemUiVisibility();
        int i10 = z10 ? systemUiVisibility | 8192 : systemUiVisibility & -8193;
        if (decorView.getSystemUiVisibility() == i10) {
            return true;
        }
        decorView.setSystemUiVisibility(i10);
        return true;
    }

    public static boolean c(Activity activity, boolean z10) {
        Class<WindowManager.LayoutParams> cls = WindowManager.LayoutParams.class;
        try {
            Window window = activity.getWindow();
            WindowManager.LayoutParams attributes = window.getAttributes();
            Field declaredField = cls.getDeclaredField("MEIZU_FLAG_DARK_STATUS_BAR_ICON");
            Field declaredField2 = cls.getDeclaredField("meizuFlags");
            declaredField.setAccessible(true);
            declaredField2.setAccessible(true);
            int i10 = declaredField.getInt((Object) null);
            int i11 = declaredField2.getInt(attributes);
            declaredField2.setInt(attributes, z10 ? i11 | i10 : (~i10) & i11);
            window.setAttributes(attributes);
            return true;
        } catch (Exception e10) {
            e10.printStackTrace();
            return false;
        }
    }

    public static boolean d(Activity activity, boolean z10) {
        try {
            Window window = activity.getWindow();
            Class<?> cls = activity.getWindow().getClass();
            Class<?> cls2 = Class.forName("android.view.MiuiWindowManager$LayoutParams");
            int i10 = cls2.getField("EXTRA_FLAG_STATUS_BAR_DARK_MODE").getInt(cls2);
            Class cls3 = Integer.TYPE;
            Method declaredMethod = cls.getDeclaredMethod("setExtraFlags", new Class[]{cls3, cls3});
            declaredMethod.setAccessible(true);
            if (z10) {
                declaredMethod.invoke(window, new Object[]{Integer.valueOf(i10), Integer.valueOf(i10)});
            } else {
                declaredMethod.invoke(window, new Object[]{0, Integer.valueOf(i10)});
            }
            return true;
        } catch (Exception e10) {
            e10.printStackTrace();
            return false;
        }
    }

    public static void e(Activity activity, boolean z10) {
        ViewGroup viewGroup;
        ViewGroup viewGroup2 = (ViewGroup) activity.findViewById(16908290);
        if (viewGroup2.getChildCount() > 0 && (viewGroup = (ViewGroup) viewGroup2.getChildAt(0)) != null) {
            viewGroup.setFitsSystemWindows(z10);
        }
    }

    public static void f(Activity activity, int i10) {
        activity.getWindow().setStatusBarColor(i10);
    }

    public static boolean g(Activity activity, boolean z10) {
        h(activity, 3, z10);
        return true;
    }

    public static boolean h(Activity activity, int i10, boolean z10) {
        return i10 != 0 ? i10 != 1 ? b(activity, z10) : c(activity, z10) : d(activity, z10);
    }

    public static void i(Activity activity) {
        Window window = activity.getWindow();
        window.getDecorView().setSystemUiVisibility(1280);
        window.addFlags(Integer.MIN_VALUE);
        window.setStatusBarColor(0);
    }
}
