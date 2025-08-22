package com.tplink.base.ndt7;

import com.google.gson.Gson;
import com.tplink.base.ndt7.NDTTest;
import gb.c;
import gb.h;
import gm.l;
import gm.q;
import hb.a;
import hb.d;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Semaphore;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import okhttp3.d0;
import okhttp3.g0;
import okhttp3.h0;
import okhttp3.z;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\"\u001a\u00020\u001f\u0012\u0006\u0010%\u001a\u00020#\u0012\u0006\u0010(\u001a\u00020&¢\u0006\u0004\b8\u00109J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0018\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0018\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\f\u001a\u00020\u0004H\u0002J\u0018\u0010\u0010\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000eH\u0016J \u0010\u0014\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u000eH\u0016J\"\u0010\u0019\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016J\u0018\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u000e2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bJ\u0006\u0010\u001e\u001a\u00020\u0004R\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010%\u001a\u00020#8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010$R\u0014\u0010(\u001a\u00020&8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010'R\u0016\u0010+\u001a\u00020)8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010*R\u0016\u0010-\u001a\u00020)8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b,\u0010*R\u0016\u00100\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u00103\u001a\u0002018\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001d\u00102R\u0018\u0010\r\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001e\u00104R\u0016\u00107\u001a\u0002058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0005\u00106¨\u0006:"}, d2 = {"Lcom/tplink/base/ndt7/e;", "Lokhttp3/h0;", "Lokhttp3/g0;", "ws", "Lkotlin/d1;", "i", "Lokio/ByteString;", "data", "k", "", "total", "l", "j", "webSocket", "", "text", "d", "", "code", "reason", "b", "", "t", "Lokhttp3/d0;", "response", "c", "url", "Lokhttp3/z;", "httpClient", "g", "h", "Lgb/c;", "a", "Lgb/c;", "cbRegistry", "Ljava/util/concurrent/ExecutorService;", "Ljava/util/concurrent/ExecutorService;", "executorService", "Ljava/util/concurrent/Semaphore;", "Ljava/util/concurrent/Semaphore;", "speedtestLock", "", "J", "startTime", "e", "previous", "f", "D", "totalBytesSent", "Lcom/google/gson/Gson;", "Lcom/google/gson/Gson;", "gson", "Lokhttp3/g0;", "", "Z", "isCanceled", "<init>", "(Lgb/c;Ljava/util/concurrent/ExecutorService;Ljava/util/concurrent/Semaphore;)V", "libNTC_release"}, k = 1, mv = {1, 7, 1})
public final class e extends h0 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final c f45293a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final ExecutorService f45294b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final Semaphore f45295c;

    /* renamed from: d  reason: collision with root package name */
    private long f45296d;

    /* renamed from: e  reason: collision with root package name */
    private long f45297e;

    /* renamed from: f  reason: collision with root package name */
    private double f45298f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final Gson f45299g = new Gson();
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    private g0 f45300h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f45301i;

    public e(@NotNull c cVar, @NotNull ExecutorService executorService, @NotNull Semaphore semaphore) {
        f0.p(cVar, "cbRegistry");
        f0.p(executorService, "executorService");
        f0.p(semaphore, "speedtestLock");
        this.f45293a = cVar;
        this.f45294b = executorService;
        this.f45295c = semaphore;
    }

    private final void i(g0 g0Var) {
        a aVar = a.f47960a;
        long c10 = aVar.c();
        ByteString of2 = ByteString.of(new byte[8192]);
        for (long c11 = aVar.c() - c10; c11 < hb.c.f47962a.a() && !this.f45301i; c11 = a.f47960a.c() - c10) {
            d dVar = d.f47969a;
            f0.o(of2, "bytes");
            of2 = dVar.a(of2, g0Var.f(), this.f45298f);
            f0.o(of2, "bytes");
            k(of2, g0Var);
        }
    }

    private final void j() {
        this.f45295c.release();
        this.f45294b.shutdown();
    }

    private final void k(ByteString byteString, g0 g0Var) {
        while (g0Var.f() + ((long) byteString.size()) < 16777216) {
            g0Var.a(byteString);
            this.f45298f += (double) byteString.size();
        }
        l(this.f45298f, g0Var);
    }

    private final void l(double d10, g0 g0Var) {
        long c10 = a.f47960a.c();
        if (c10 - this.f45297e > hb.c.f47962a.b()) {
            this.f45297e = c10;
            ((l) this.f45293a.h()).invoke(a.d(this.f45296d, d10 - ((double) g0Var.f()), NDTTest.TestType.UPLOAD));
        }
    }

    public void b(@NotNull g0 g0Var, int i10, @NotNull String str) {
        f0.p(g0Var, "webSocket");
        f0.p(str, "reason");
        long j10 = this.f45296d;
        double f10 = this.f45298f - ((double) g0Var.f());
        NDTTest.TestType testType = NDTTest.TestType.UPLOAD;
        gb.d d10 = a.d(j10, f10, testType);
        if (i10 == 1000) {
            ((q) this.f45293a.g()).invoke(d10, null, testType);
        } else {
            ((q) this.f45293a.g()).invoke(d10, new Error(str), testType);
        }
        this.f45301i = true;
        j();
        g0Var.h(1000, (String) null);
    }

    public void c(@NotNull g0 g0Var, @NotNull Throwable th2, @Nullable d0 d0Var) {
        f0.p(g0Var, "webSocket");
        f0.p(th2, "t");
        long j10 = this.f45296d;
        double f10 = this.f45298f - ((double) g0Var.f());
        NDTTest.TestType testType = NDTTest.TestType.UPLOAD;
        ((q) this.f45293a.g()).invoke(a.d(j10, f10, testType), th2, testType);
        this.f45301i = true;
        j();
        g0Var.h(1001, (String) null);
    }

    public void d(@NotNull g0 g0Var, @NotNull String str) {
        f0.p(g0Var, "webSocket");
        f0.p(str, org.bouncycastle.i18n.e.f16351i);
        try {
            h hVar = (h) this.f45299g.n(str, h.class);
            f0.o(hVar, "measurement");
            ((l) this.f45293a.f()).invoke(hVar);
        } catch (Exception unused) {
        }
    }

    public final void g(@NotNull String str, @Nullable z zVar) {
        f0.p(str, "url");
        this.f45300h = hb.e.f47970a.a(str, zVar, this);
        long c10 = a.f47960a.c();
        this.f45296d = c10;
        this.f45297e = c10;
        this.f45301i = false;
        g0 g0Var = this.f45300h;
        f0.m(g0Var);
        i(g0Var);
    }

    public final void h() {
        g0 g0Var = this.f45300h;
        if (g0Var != null) {
            g0Var.cancel();
        }
        this.f45301i = true;
        j();
    }
}
