package com.tplink.apps.extensions.rx;

import io.reactivex.e0;
import io.reactivex.h0;
import io.reactivex.z;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import ol.o;
import ol.r;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u001c\u0012\u000e\u0012\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00020\u0004\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0003B/\b\u0007\u0012\u0006\u0010\u000b\u001a\u00020\b\u0012\u0006\u0010\u000e\u001a\u00020\f\u0012\n\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u0004\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0012¢\u0006\u0004\b\u0018\u0010\u0019J\u001c\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u00052\u000e\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u0004H\u0016R\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000e\u001a\u00020\f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\rR\u0018\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0017\u001a\u00020\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/tplink/apps/extensions/rx/d;", "Lol/r;", "", "Lol/o;", "Lio/reactivex/z;", "Lio/reactivex/e0;", "observable", "b", "", "a", "I", "maxRetries", "", "J", "retryDelayMillis", "c", "Lio/reactivex/z;", "retryObservable", "Lio/reactivex/h0;", "d", "Lio/reactivex/h0;", "scheduler", "e", "retryCount", "<init>", "(IJLio/reactivex/z;Lio/reactivex/h0;)V", "extensions_release"}, k = 1, mv = {1, 7, 1})
public abstract class d implements r<Throwable>, o<z<? extends Throwable>, e0<?>> {

    /* renamed from: a  reason: collision with root package name */
    private final int f29767a;

    /* renamed from: b  reason: collision with root package name */
    private final long f29768b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final z<?> f29769c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final h0 f29770d;

    /* renamed from: e  reason: collision with root package name */
    private int f29771e;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public d(int i10, long j10, @NotNull z<?> zVar) {
        this(i10, j10, zVar, (h0) null, 8, (u) null);
        f0.p(zVar, "retryObservable");
    }

    @JvmOverloads
    public d(int i10, long j10, @NotNull z<?> zVar, @NotNull h0 h0Var) {
        f0.p(zVar, "retryObservable");
        f0.p(h0Var, "scheduler");
        this.f29767a = i10;
        this.f29768b = j10;
        this.f29769c = zVar;
        this.f29770d = h0Var;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ d(int r7, long r8, io.reactivex.z r10, io.reactivex.h0 r11, int r12, kotlin.jvm.internal.u r13) {
        /*
            r6 = this;
            r12 = r12 & 8
            if (r12 == 0) goto L_0x000d
            io.reactivex.h0 r11 = io.reactivex.schedulers.b.a()
            java.lang.String r12 = "computation()"
            kotlin.jvm.internal.f0.o(r11, r12)
        L_0x000d:
            r5 = r11
            r0 = r6
            r1 = r7
            r2 = r8
            r4 = r10
            r0.<init>(r1, r2, r4, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.extensions.rx.d.<init>(int, long, io.reactivex.z, io.reactivex.h0, int, kotlin.jvm.internal.u):void");
    }

    /* access modifiers changed from: private */
    public static final e0 c(d dVar, Throwable th2) {
        f0.p(dVar, "this$0");
        f0.p(th2, "throwable");
        int i10 = dVar.f29771e + 1;
        dVar.f29771e = i10;
        return (i10 > dVar.f29767a || !dVar.test(th2)) ? z.error(th2) : dVar.f29769c.delay(dVar.f29768b, TimeUnit.MILLISECONDS, dVar.f29770d);
    }

    @NotNull
    /* renamed from: b */
    public e0<?> apply(@NotNull z<? extends Throwable> zVar) throws Exception {
        f0.p(zVar, "observable");
        z<R> flatMap = zVar.flatMap(new c(this));
        f0.o(flatMap, "observable.flatMap(Funct…y?>(throwable)\n        })");
        return flatMap;
    }
}
