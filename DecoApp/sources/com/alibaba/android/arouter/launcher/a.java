package com.alibaba.android.arouter.launcher;

import android.app.Application;
import android.content.Context;
import android.net.Uri;
import com.alibaba.android.arouter.exception.InitException;
import com.alibaba.android.arouter.facade.Postcard;
import com.alibaba.android.arouter.facade.callback.NavigationCallback;
import com.alibaba.android.arouter.facade.template.ILogger;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import java.util.concurrent.ThreadPoolExecutor;

public final class a {

    /* renamed from: a  reason: collision with root package name */
    public static final String f17282a = "NTeRQWvye18AkPd6G";

    /* renamed from: b  reason: collision with root package name */
    public static final String f17283b = "wmHzgD4lOj5o4241";

    /* renamed from: c  reason: collision with root package name */
    private static volatile a f17284c = null;

    /* renamed from: d  reason: collision with root package name */
    private static volatile boolean f17285d = false;

    /* renamed from: e  reason: collision with root package name */
    public static ILogger f17286e;

    private a() {
    }

    @Deprecated
    public static void b() {
        b.g();
    }

    @Deprecated
    public static boolean f() {
        return b.k();
    }

    public static boolean g() {
        return b.l();
    }

    @Deprecated
    public static synchronized void i() {
        synchronized (a.class) {
            b.n();
        }
    }

    public static a j() {
        if (f17285d) {
            if (f17284c == null) {
                synchronized (a.class) {
                    if (f17284c == null) {
                        f17284c = new a();
                    }
                }
            }
            return f17284c;
        }
        throw new InitException("ARouter::Init::Invoke init(context) first!");
    }

    public static void k(Application application) {
        if (!f17285d) {
            ILogger iLogger = b.f17287a;
            f17286e = iLogger;
            iLogger.info("ARouter::", "ARouter init start.");
            f17285d = b.q(application);
            if (f17285d) {
                b.f();
            }
            b.f17287a.info("ARouter::", "ARouter init over.");
        }
    }

    public static boolean m() {
        return b.s();
    }

    public static synchronized void n() {
        synchronized (a.class) {
            b.t();
        }
    }

    public static synchronized void q() {
        synchronized (a.class) {
            b.w();
        }
    }

    public static synchronized void r() {
        synchronized (a.class) {
            b.x();
        }
    }

    public static synchronized void s() {
        synchronized (a.class) {
            b.y();
        }
    }

    public static synchronized void t(ThreadPoolExecutor threadPoolExecutor) {
        synchronized (a.class) {
            b.A(threadPoolExecutor);
        }
    }

    public static void u(ILogger iLogger) {
        b.B(iLogger);
    }

    public boolean a(IRouteGroup iRouteGroup) {
        return b.p().e(iRouteGroup);
    }

    public Postcard c(Uri uri) {
        return b.p().h(uri);
    }

    public Postcard d(String str) {
        return b.p().i(str);
    }

    @Deprecated
    public Postcard e(String str, String str2) {
        return b.p().j(str, str2, Boolean.FALSE);
    }

    public synchronized void h() {
        b.m();
        f17285d = false;
    }

    public void l(Object obj) {
        b.r(obj);
    }

    public Object o(Context context, Postcard postcard, int i10, NavigationCallback navigationCallback) {
        return b.p().u(context, postcard, i10, navigationCallback);
    }

    public <T> T p(Class<? extends T> cls) {
        return b.p().v(cls);
    }
}
