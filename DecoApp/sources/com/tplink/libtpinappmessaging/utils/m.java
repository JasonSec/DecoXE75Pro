package com.tplink.libtpinappmessaging.utils;

import com.tplink.libtpinappmessaging.model.f;
import io.reactivex.subjects.PublishSubject;
import io.reactivex.subjects.a;
import io.reactivex.subjects.c;

public class m {

    /* renamed from: a  reason: collision with root package name */
    private static final c<f> f55690a = a.l().j();

    /* renamed from: b  reason: collision with root package name */
    private static final c<f> f55691b = PublishSubject.l().j();

    /* renamed from: c  reason: collision with root package name */
    private static final c<f> f55692c = a.l().j();

    /* renamed from: d  reason: collision with root package name */
    private static final c<f> f55693d = a.l().j();

    /* renamed from: e  reason: collision with root package name */
    private static final c<f> f55694e = a.l().j();

    /* renamed from: f  reason: collision with root package name */
    private static final c<f> f55695f = a.l().j();

    public static c<f> a() {
        return f55692c;
    }

    public static c<f> b() {
        return f55694e;
    }

    public static c<f> c() {
        return f55693d;
    }

    public static c<f> d() {
        return f55691b;
    }

    public static c<f> e() {
        return f55695f;
    }

    public static c<f> f() {
        return f55690a;
    }

    public static void g(Throwable th2) {
        f55692c.onError(th2);
    }

    public static void h(f fVar) {
        f55692c.onNext(fVar);
    }

    public static void i(Throwable th2) {
        f55694e.onError(th2);
    }

    public static void j(f fVar) {
        f55694e.onNext(fVar);
    }

    public static void k(Throwable th2) {
        f55693d.onError(th2);
    }

    public static void l(f fVar) {
        f55693d.onNext(fVar);
    }

    public static void m(f fVar) {
        f55691b.onNext(fVar);
    }

    public static void n(f fVar) {
        f55695f.onNext(fVar);
    }

    public static void o(Throwable th2) {
        f55695f.onError(th2);
    }

    public static void p(Throwable th2) {
        f55690a.onError(th2);
    }

    public static void q(f fVar) {
        f55690a.onNext(fVar);
    }
}
