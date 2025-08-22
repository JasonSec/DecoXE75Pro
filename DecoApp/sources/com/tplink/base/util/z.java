package com.tplink.base.util;

import android.content.Context;
import bb.e;
import com.tplink.base.entity.storage.StorageCommandMessage;
import com.tplink.base.entity.storage.StorageImageMessage;
import com.tplink.base.entity.storage.StorageRecordMessage;
import com.tplink.base.entity.storage.database.DrawEntity;
import com.tplink.base.entity.storage.database.PointEntity;
import java.io.File;
import java.util.List;

public class z {
    public static long A(e eVar, String str) {
        return w.c(eVar).e(str);
    }

    public static <T> T B(e eVar, String str, Class<T> cls) {
        return w.c(eVar).f(str, cls);
    }

    public static String C(e eVar, String str) {
        return w.c(eVar).g(str);
    }

    public static String D(Context context, String str) {
        return f.K(context, str);
    }

    public static String E(Context context, Long l10) {
        return f.L(context, l10);
    }

    public static void F(Context context, String str, String str2) {
        f.Q(context, str, str2);
    }

    public static boolean G(Context context, String str) {
        String str2 = n.n(context) + File.separator + "macSearchResult.txt";
        if (new File(str2).exists()) {
            n.h(new File(str2), false);
        }
        n.g(n.n(context), "macSearchResult.txt");
        return n.y(str2, str, "utf-8");
    }

    public static void H(Context context, String str, String str2, String str3, String str4) {
        f.R(context, str, str2, str3, str4);
    }

    public static void I(e eVar, String str, boolean z10) {
        w.c(eVar).h(str, z10);
    }

    public static void J(e eVar, String str, int i10) {
        w.c(eVar).i(str, i10);
    }

    public static void K(e eVar, String str, long j10) {
        w.c(eVar).j(str, Long.valueOf(j10));
    }

    public static void L(e eVar, String str, String str2) {
        w.c(eVar).k(str, str2);
    }

    public static void M(Context context, Long l10, String str) {
        f.S(context, l10, str);
    }

    public static void N(Context context, Long l10, String str) {
        f.T(context, l10, str);
    }

    public static void O(Context context, Long l10, String str) {
        f.U(context, l10, str);
    }

    public static void P(Context context, Long l10, String str) {
        f.V(context, l10, str);
    }

    public static void Q(Context context, Long l10, Float f10, Float f11) {
        f.W(context, l10, f10, f11);
    }

    public static void R(Context context, Long l10, String str) {
        f.X(context, l10, str);
    }

    public static void S(Context context, Long l10, String str) {
        f.Y(context, l10, str);
    }

    public static boolean a(Context context, String str, String str2) {
        return f.d(context, str, str2);
    }

    public static void b(Context context, String str, String str2, String str3, Long l10) {
        f.e(context, str, str2, str3, l10);
    }

    public static Long c(Context context, Long l10, Integer num, String str, String str2, Float f10, Float f11) {
        return f.f(context, l10, num, str, str2, f10, f11);
    }

    public static void d(Context context) {
        for (DrawEntity imgSrc : f.t(context)) {
            File file = new File(imgSrc.getImgSrc());
            if (file.exists()) {
                n.h(file, false);
            }
        }
        f.g(context);
    }

    public static void e(Context context) {
        f.h(context);
    }

    public static void f(Context context, Long l10) {
        for (DrawEntity imgSrc : f.z(context, l10)) {
            File file = new File(imgSrc.getImgSrc());
            if (file.exists()) {
                n.h(file, false);
            }
        }
        f.j(context, l10);
    }

    public static void g(Context context, Long[] lArr) {
        f.k(context, lArr);
    }

    public static void h(Context context, Long l10) {
        f.l(context, l10);
    }

    public static void i(Context context, String str, String str2, String str3) {
        f.n(context, str, str2, str3);
    }

    public static void j(Context context, Long l10) {
        File file = new File(f.I(context, l10).getImgSrc());
        if (file.exists()) {
            n.h(file, false);
        }
        f.o(context, l10);
    }

    public static void k(Context context, Long l10) {
        f.p(context, l10);
    }

    public static void l(Context context, Long l10) {
        f.i(context, l10);
    }

    public static void m(Context context, Long l10) {
        f.q(context, l10);
    }

    public static void n(Context context, Long l10) {
        f.m(context, l10);
    }

    public static boolean o(Context context, Long l10, String str, String str2) {
        return f.r(context, l10, str, str2);
    }

    public static List<DrawEntity> p(Context context) {
        return f.t(context);
    }

    public static List<StorageImageMessage> q(Context context) {
        return f.u(context);
    }

    public static List<PointEntity> r(Context context) {
        return f.v(context);
    }

    public static List<StorageCommandMessage> s(Context context) {
        return f.s(context);
    }

    public static List<DrawEntity> t(Context context, Long l10) {
        return f.z(context, l10);
    }

    public static String u(Context context) {
        return n.w(n.n(context) + File.separator + "macSearchResult.txt", "utf-8");
    }

    public static List<PointEntity> v(Context context, Long l10) {
        return f.C(context, l10);
    }

    public static List<StorageRecordMessage> w(Context context, String str, String str2, String str3) {
        return f.G(context, str, str2, str3);
    }

    public static boolean x(e eVar, String str) {
        return w.c(eVar).a(str);
    }

    public static boolean y(e eVar, String str, boolean z10) {
        return w.c(eVar).b(str, z10);
    }

    public static int z(e eVar, String str) {
        return w.c(eVar).d(str);
    }
}
