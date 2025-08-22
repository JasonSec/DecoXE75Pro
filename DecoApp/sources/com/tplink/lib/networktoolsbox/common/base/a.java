package com.tplink.lib.networktoolsbox.common.base;

import android.app.Activity;
import android.content.Intent;
import com.tplink.lib.networktoolsbox.ui.guiding.view.GuideActivity;
import com.tplink.lib.networktoolsbox.ui.monitor.view.MonitorActivity;
import java.lang.ref.WeakReference;
import java.util.LinkedList;
import java.util.List;

public class a {

    /* renamed from: a  reason: collision with root package name */
    private static final List<Activity> f53983a = new LinkedList();

    public static void a(Activity activity) {
        f53983a.add(activity);
    }

    private static boolean b(Class<?> cls, Class<?>... clsArr) {
        for (Class<?> equals : clsArr) {
            if (cls.equals(equals)) {
                return true;
            }
        }
        return false;
    }

    public static Activity c() {
        List<Activity> list = f53983a;
        if (list == null || list.size() <= 0) {
            return null;
        }
        return list.get(list.size() - 1);
    }

    public static void d() {
        List<Activity> list = f53983a;
        if (!list.isEmpty()) {
            for (Activity finish : list) {
                try {
                    finish.finish();
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
            }
        }
        System.exit(0);
    }

    public static Activity e() {
        List<Activity> list = f53983a;
        WeakReference weakReference = list.size() > 0 ? new WeakReference(list.get(0)) : null;
        if (weakReference != null) {
            return (Activity) weakReference.get();
        }
        return null;
    }

    public static void f() {
        List<Activity> list = f53983a;
        if (list.size() == 1) {
            Activity activity = list.get(0);
            if (!(activity instanceof GuideActivity)) {
                Intent intent = new Intent(activity, GuideActivity.class);
                intent.addFlags(67108864);
                activity.startActivity(intent);
                activity.finish();
                return;
            }
            return;
        }
        for (int size = list.size() - 1; size > 0; size--) {
            f53983a.get(size).finish();
        }
    }

    public static boolean g() {
        return !f53983a.isEmpty();
    }

    public static boolean h() {
        return f53983a.size() == 1 && (e() instanceof MonitorActivity);
    }

    public static void i(Class<?>... clsArr) {
        while (true) {
            Activity c10 = c();
            if (c10 != null && !b(c10.getClass(), clsArr)) {
                k(c10);
            } else {
                return;
            }
        }
    }

    public static void j() {
        k(c());
    }

    public static void k(Activity activity) {
        if (activity != null) {
            activity.finish();
            f53983a.remove(activity);
        }
    }

    public static void l(Activity activity) {
        List<Activity> list = f53983a;
        if (list != null) {
            list.add(activity);
        }
    }

    public static void m(Activity activity) {
        f53983a.remove(activity);
    }
}
