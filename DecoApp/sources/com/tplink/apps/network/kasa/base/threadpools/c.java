package com.tplink.apps.network.kasa.base.threadpools;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class c {

    /* renamed from: a  reason: collision with root package name */
    private String f44215a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f44216b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f44217c;

    /* renamed from: d  reason: collision with root package name */
    private int f44218d;

    /* renamed from: e  reason: collision with root package name */
    private long f44219e;

    /* renamed from: f  reason: collision with root package name */
    private int f44220f;

    /* renamed from: g  reason: collision with root package name */
    private long f44221g;

    /* renamed from: h  reason: collision with root package name */
    private int f44222h;

    /* renamed from: i  reason: collision with root package name */
    private int f44223i;

    /* renamed from: j  reason: collision with root package name */
    private long f44224j;

    /* renamed from: k  reason: collision with root package name */
    private String f44225k;

    /* renamed from: l  reason: collision with root package name */
    private int f44226l;

    c() {
    }

    public c(String str, ExecutorService executorService) {
        this.f44215a = str;
        if (executorService instanceof ThreadPoolExecutor) {
            ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) executorService;
            this.f44217c = threadPoolExecutor.isTerminated();
            this.f44216b = threadPoolExecutor.isShutdown();
            this.f44218d = threadPoolExecutor.getActiveCount();
            this.f44219e = threadPoolExecutor.getCompletedTaskCount();
            this.f44220f = threadPoolExecutor.getCorePoolSize();
            this.f44221g = threadPoolExecutor.getKeepAliveTime(TimeUnit.SECONDS);
            this.f44222h = threadPoolExecutor.getLargestPoolSize();
            this.f44223i = threadPoolExecutor.getMaximumPoolSize();
            this.f44224j = threadPoolExecutor.getTaskCount();
            this.f44225k = threadPoolExecutor.getClass().getCanonicalName();
            if (threadPoolExecutor.getQueue() != null) {
                this.f44226l = threadPoolExecutor.getQueue().size();
                return;
            }
            return;
        }
        this.f44225k = executorService.getClass().getCanonicalName();
    }

    public int a() {
        return this.f44218d;
    }

    public String b() {
        return this.f44225k;
    }

    public long c() {
        return this.f44219e;
    }

    public int d() {
        return this.f44220f;
    }

    public long e() {
        return this.f44221g;
    }

    public String f() {
        return this.f44215a;
    }

    public int g() {
        return this.f44222h;
    }

    public int h() {
        return this.f44223i;
    }

    public long i() {
        return this.f44224j;
    }

    public int j() {
        return this.f44226l;
    }

    /* access modifiers changed from: package-private */
    public void k(int i10) {
        this.f44218d += i10;
    }

    /* access modifiers changed from: package-private */
    public void l(long j10) {
        this.f44219e += j10;
    }

    /* access modifiers changed from: package-private */
    public void m(long j10) {
        this.f44224j = j10;
    }

    public boolean n() {
        return this.f44216b;
    }

    public boolean o() {
        return this.f44217c;
    }
}
