package com.tplink.base.ndt7;

import com.google.gson.Gson;
import com.tplink.base.ndt7.NDTTest;
import gb.c;
import gb.d;
import gb.h;
import gm.l;
import gm.q;
import hb.a;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Semaphore;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import okhttp3.d0;
import okhttp3.g0;
import okhttp3.h0;
import okhttp3.z;
import okio.ByteString;
import org.bouncycastle.i18n.e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u001f\u001a\u00020\u001c\u0012\u0006\u0010\"\u001a\u00020 \u0012\u0006\u0010%\u001a\u00020#¢\u0006\u0004\b1\u00102J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\u0018\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0018\u0010\f\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\nH\u0016J\u0018\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\rH\u0016J \u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\nH\u0016J\"\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\u0018\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\n2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018J\u0006\u0010\u001b\u001a\u00020\u0002R\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\"\u001a\u00020 8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010!R\u0014\u0010%\u001a\u00020#8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010$R\u0016\u0010(\u001a\u00020&8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\f\u0010'R\u0016\u0010)\u001a\u00020&8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010'R\u0016\u0010,\u001a\u00020*8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\t\u0010+R\u0014\u0010/\u001a\u00020-8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010.R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001b\u00100¨\u00063"}, d2 = {"Lcom/tplink/base/ndt7/b;", "Lokhttp3/h0;", "Lkotlin/d1;", "j", "i", "Lokhttp3/g0;", "webSocket", "Lokhttp3/d0;", "response", "f", "", "text", "d", "Lokio/ByteString;", "bytes", "e", "", "code", "reason", "b", "", "t", "c", "url", "Lokhttp3/z;", "httpClient", "g", "h", "Lgb/c;", "a", "Lgb/c;", "cbRegistry", "Ljava/util/concurrent/ExecutorService;", "Ljava/util/concurrent/ExecutorService;", "executorService", "Ljava/util/concurrent/Semaphore;", "Ljava/util/concurrent/Semaphore;", "speedtestLock", "", "J", "startTime", "previous", "", "D", "numBytes", "Lcom/google/gson/Gson;", "Lcom/google/gson/Gson;", "gson", "Lokhttp3/g0;", "<init>", "(Lgb/c;Ljava/util/concurrent/ExecutorService;Ljava/util/concurrent/Semaphore;)V", "libNTC_release"}, k = 1, mv = {1, 7, 1})
public final class b extends h0 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final c f45279a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final ExecutorService f45280b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final Semaphore f45281c;

    /* renamed from: d  reason: collision with root package name */
    private long f45282d;

    /* renamed from: e  reason: collision with root package name */
    private long f45283e;

    /* renamed from: f  reason: collision with root package name */
    private double f45284f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final Gson f45285g = new Gson();
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    private g0 f45286h;

    public b(@NotNull c cVar, @NotNull ExecutorService executorService, @NotNull Semaphore semaphore) {
        f0.p(cVar, "cbRegistry");
        f0.p(executorService, "executorService");
        f0.p(semaphore, "speedtestLock");
        this.f45279a = cVar;
        this.f45280b = executorService;
        this.f45281c = semaphore;
    }

    private final void i() {
        this.f45281c.release();
        this.f45280b.shutdown();
    }

    private final void j() {
        long c10 = a.f47960a.c();
        if (c10 - this.f45283e > hb.c.f47962a.b()) {
            ((l) this.f45279a.h()).invoke(a.d(this.f45282d, this.f45284f, NDTTest.TestType.DOWNLOAD));
            this.f45283e = c10;
        }
    }

    public void b(@NotNull g0 g0Var, int i10, @NotNull String str) {
        f0.p(g0Var, "webSocket");
        f0.p(str, "reason");
        long j10 = this.f45282d;
        double d10 = this.f45284f;
        NDTTest.TestType testType = NDTTest.TestType.DOWNLOAD;
        d d11 = a.d(j10, d10, testType);
        if (i10 == 1000) {
            ((q) this.f45279a.g()).invoke(d11, null, testType);
        } else {
            ((q) this.f45279a.g()).invoke(d11, new Error(str), testType);
        }
        i();
        g0Var.h(1000, (String) null);
    }

    public void c(@NotNull g0 g0Var, @NotNull Throwable th2, @Nullable d0 d0Var) {
        f0.p(g0Var, "webSocket");
        f0.p(th2, "t");
        long j10 = this.f45282d;
        double d10 = this.f45284f;
        NDTTest.TestType testType = NDTTest.TestType.DOWNLOAD;
        ((q) this.f45279a.g()).invoke(a.d(j10, d10, testType), th2, testType);
        i();
        g0Var.h(1001, (String) null);
    }

    public void d(@NotNull g0 g0Var, @NotNull String str) {
        f0.p(g0Var, "webSocket");
        f0.p(str, e.f16351i);
        this.f45284f += (double) str.length();
        j();
        try {
            h hVar = (h) this.f45285g.n(str, h.class);
            f0.o(hVar, "measurement");
            ((l) this.f45279a.f()).invoke(hVar);
        } catch (Exception unused) {
        }
    }

    public void e(@NotNull g0 g0Var, @NotNull ByteString byteString) {
        f0.p(g0Var, "webSocket");
        f0.p(byteString, "bytes");
        this.f45284f += (double) byteString.size();
        j();
    }

    public void f(@NotNull g0 g0Var, @NotNull d0 d0Var) {
        f0.p(g0Var, "webSocket");
        f0.p(d0Var, "response");
        this.f45282d = a.f47960a.c();
    }

    public final void g(@NotNull String str, @Nullable z zVar) {
        f0.p(str, "url");
        this.f45286h = hb.e.f47970a.a(str, zVar, this);
    }

    public final void h() {
        g0 g0Var = this.f45286h;
        if (g0Var != null) {
            g0Var.cancel();
        }
        i();
    }
}
