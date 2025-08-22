package com.orhanobut.logger;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public final class j {

    /* renamed from: a  reason: collision with root package name */
    public static final int f27784a = 2;

    /* renamed from: b  reason: collision with root package name */
    public static final int f27785b = 3;

    /* renamed from: c  reason: collision with root package name */
    public static final int f27786c = 4;

    /* renamed from: d  reason: collision with root package name */
    public static final int f27787d = 5;

    /* renamed from: e  reason: collision with root package name */
    public static final int f27788e = 6;

    /* renamed from: f  reason: collision with root package name */
    public static final int f27789f = 7;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    private static m f27790g = new k();

    private j() {
    }

    public static void a(@NonNull g gVar) {
        f27790g.q((g) o.a(gVar));
    }

    public static void b() {
        f27790g.k();
    }

    public static void c(@Nullable Object obj) {
        f27790g.d(obj);
    }

    public static void d(@NonNull String str, @Nullable Object... objArr) {
        f27790g.m(str, objArr);
    }

    public static void e(@NonNull String str, @Nullable Object... objArr) {
        f27790g.h((Throwable) null, str, objArr);
    }

    public static void f(@Nullable Throwable th2, @NonNull String str, @Nullable Object... objArr) {
        f27790g.h(th2, str, objArr);
    }

    public static void g(@NonNull String str, @Nullable Object... objArr) {
        f27790g.l(str, objArr);
    }

    public static void h(@Nullable String str) {
        f27790g.c(str);
    }

    public static void i(int i10, @Nullable String str, @Nullable String str2, @Nullable Throwable th2) {
        f27790g.j(i10, str, str2, th2);
    }

    public static void j(@NonNull m mVar) {
        f27790g = (m) o.a(mVar);
    }

    public static m k(@Nullable String str) {
        return f27790g.n(str);
    }

    public static void l(@NonNull String str, @Nullable Object... objArr) {
        f27790g.o(str, objArr);
    }

    public static void m(@NonNull String str, @Nullable Object... objArr) {
        f27790g.r(str, objArr);
    }

    public static void n(@NonNull String str, @Nullable Object... objArr) {
        f27790g.i(str, objArr);
    }

    public static void o(@Nullable String str) {
        f27790g.f(str);
    }
}
