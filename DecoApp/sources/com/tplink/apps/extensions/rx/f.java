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

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u001a\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u0004\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0003B-\b\u0007\u0012\u0006\u0010\u000b\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\b\u0012\b\b\u0002\u0010\u0010\u001a\u00020\r\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b\u0015\u0010\u0016J\u001c\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u00052\u000e\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u0004H\u0016R\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\nR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0017"}, d2 = {"Lcom/tplink/apps/extensions/rx/f;", "Lol/r;", "", "Lol/o;", "Lio/reactivex/z;", "Lio/reactivex/e0;", "observable", "b", "", "a", "I", "maxRetriesMillis", "retryDelayMillis", "", "c", "J", "startTimeMillis", "Lio/reactivex/h0;", "d", "Lio/reactivex/h0;", "scheduler", "<init>", "(IIJLio/reactivex/h0;)V", "extensions_release"}, k = 1, mv = {1, 7, 1})
public abstract class f implements r<Throwable>, o<z<? extends Throwable>, e0<?>> {

    /* renamed from: a  reason: collision with root package name */
    private final int f29773a;

    /* renamed from: b  reason: collision with root package name */
    private final int f29774b;

    /* renamed from: c  reason: collision with root package name */
    private final long f29775c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final h0 f29776d;

    @JvmOverloads
    public f(int i10, int i11) {
        this(i10, i11, 0, (h0) null, 12, (u) null);
    }

    @JvmOverloads
    public f(int i10, int i11, long j10) {
        this(i10, i11, j10, (h0) null, 8, (u) null);
    }

    @JvmOverloads
    public f(int i10, int i11, long j10, @NotNull h0 h0Var) {
        f0.p(h0Var, "scheduler");
        this.f29773a = i10;
        this.f29774b = i11;
        this.f29775c = j10;
        this.f29776d = h0Var;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ f(int r7, int r8, long r9, io.reactivex.h0 r11, int r12, kotlin.jvm.internal.u r13) {
        /*
            r6 = this;
            r13 = r12 & 4
            if (r13 == 0) goto L_0x0008
            long r9 = java.lang.System.currentTimeMillis()
        L_0x0008:
            r3 = r9
            r9 = r12 & 8
            if (r9 == 0) goto L_0x0016
            io.reactivex.h0 r11 = io.reactivex.schedulers.b.a()
            java.lang.String r9 = "computation()"
            kotlin.jvm.internal.f0.o(r11, r9)
        L_0x0016:
            r5 = r11
            r0 = r6
            r1 = r7
            r2 = r8
            r0.<init>(r1, r2, r3, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.extensions.rx.f.<init>(int, int, long, io.reactivex.h0, int, kotlin.jvm.internal.u):void");
    }

    /* access modifiers changed from: private */
    public static final e0 c(f fVar, Throwable th2) {
        f0.p(fVar, "this$0");
        f0.p(th2, "throwable");
        return (System.currentTimeMillis() - fVar.f29775c > ((long) fVar.f29773a) || !fVar.test(th2)) ? z.error(th2) : z.timer((long) fVar.f29774b, TimeUnit.MILLISECONDS, fVar.f29776d);
    }

    @NotNull
    /* renamed from: b */
    public e0<?> apply(@NotNull z<? extends Throwable> zVar) throws Exception {
        f0.p(zVar, "observable");
        z<R> flatMap = zVar.flatMap(new e(this));
        f0.o(flatMap, "observable.flatMap(Funct…ny>(throwable)\n        })");
        return flatMap;
    }
}
