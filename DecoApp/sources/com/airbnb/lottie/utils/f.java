package com.airbnb.lottie.utils;

import com.airbnb.lottie.j;

public class f {

    /* renamed from: a  reason: collision with root package name */
    private static j f17206a = new e();

    public static void a(String str) {
        f17206a.debug(str);
    }

    public static void b(String str, Throwable th2) {
        f17206a.debug(str, th2);
    }

    public static void c(String str, Throwable th2) {
        f17206a.error(str, th2);
    }

    public static void d(j jVar) {
        f17206a = jVar;
    }

    public static void e(String str) {
        f17206a.a(str);
    }

    public static void f(String str, Throwable th2) {
        f17206a.b(str, th2);
    }
}
