package com.tplink.tpm5.component.appwidget;

import android.content.Context;
import com.tplink.tpm5.component.appwidget.speed.a;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class g {

    /* renamed from: e  reason: collision with root package name */
    private static final g f60112e = new g();

    /* renamed from: f  reason: collision with root package name */
    private static final int f60113f = 2000;

    /* renamed from: g  reason: collision with root package name */
    private static final String f60114g = "WidgetTaskExecutor";

    /* renamed from: a  reason: collision with root package name */
    private final ThreadFactory f60115a;

    /* renamed from: b  reason: collision with root package name */
    private final ThreadFactory f60116b;

    /* renamed from: c  reason: collision with root package name */
    private final ExecutorService f60117c;

    /* renamed from: d  reason: collision with root package name */
    private ScheduledExecutorService f60118d;

    private g() {
        f fVar = new f("widget-fresh-thread-pool");
        this.f60115a = fVar;
        f fVar2 = new f("widget-freshDelay-thread-pool");
        this.f60116b = fVar2;
        this.f60117c = new ThreadPoolExecutor(Runtime.getRuntime().availableProcessors() * 2, Integer.MAX_VALUE, 30, TimeUnit.SECONDS, new SynchronousQueue(), fVar, new ThreadPoolExecutor.CallerRunsPolicy());
        this.f60118d = new ScheduledThreadPoolExecutor(5, fVar2);
    }

    public static g b() {
        return f60112e;
    }

    private a<?> c(Context context, Integer num, Boolean bool, int i10) {
        a aVar;
        if (i10 != 0) {
            if (i10 == 1) {
                return new com.tplink.tpm5.component.appwidget.guest.a(context, num.intValue(), bool.booleanValue());
            }
            if (i10 == 2) {
                return new com.tplink.tpm5.component.appwidget.topology.a(context, bool.booleanValue());
            }
            if (i10 == 3) {
                return new com.tplink.tpm5.component.appwidget.parentcontrol.normal.a(context, bool.booleanValue());
            }
            if (i10 == 4) {
                return new com.tplink.tpm5.component.appwidget.parentcontrol.small.a(context, bool.booleanValue());
            }
            if (i10 != 5) {
                return null;
            }
            return new com.tplink.tpm5.component.appwidget.vpn.a(context, num.intValue(), bool.booleanValue());
        } else if (bool == null) {
            return aVar;
        } else {
            aVar = new a(context, bool.booleanValue());
            return aVar;
        }
    }

    public void a() {
        ScheduledExecutorService scheduledExecutorService = this.f60118d;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdownNow();
        }
        this.f60118d = null;
    }

    public void d(Context context, Integer num, Boolean bool, int i10) {
        if (this.f60118d == null) {
            this.f60118d = new ScheduledThreadPoolExecutor(2, this.f60116b);
        }
        int n10 = i.n(this.f60118d);
        int o10 = i.o(this.f60118d);
        String str = "并发数：队列中（" + n10 + "），执行中（" + o10 + "），已经执行过的数量（" + i.p(this.f60118d) + "），线程数（" + i.m(this.f60118d) + "）";
        if (n10 > 2 || (o10 >= 1 && n10 != 0)) {
            td.a.B(f60114g, str);
            return;
        }
        a<?> c10 = c(context, num, bool, i10);
        if (c10 != null) {
            td.a.e(f60114g, str);
            try {
                this.f60118d.scheduleAtFixedRate(c10, 100, 2000, TimeUnit.MILLISECONDS);
            } catch (Exception e10) {
                td.a.d(f60114g, e10);
            }
        }
    }

    public void e(Context context, Integer num, Boolean bool, int i10) {
        int n10 = i.n(this.f60117c);
        int o10 = i.o(this.f60117c);
        String str = "并发数：队列中（" + n10 + "），执行中（" + o10 + "），已经执行过的数量（" + i.p(this.f60117c) + "），线程数（" + i.m(this.f60117c) + "）";
        if (n10 > 10 || (o10 > 10 && n10 != 0)) {
            td.a.B(f60114g, str);
            return;
        }
        a<?> c10 = c(context, num, bool, i10);
        if (c10 != null) {
            td.a.e(f60114g, str);
            this.f60117c.execute(c10);
        }
    }
}
