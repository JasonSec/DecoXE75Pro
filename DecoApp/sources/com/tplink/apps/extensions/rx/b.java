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

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u001a\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u0004\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0003B#\b\u0007\u0012\u0006\u0010\u000b\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\b\u0012\b\b\u0002\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0013\u0010\u0014J\u001c\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u00052\u000e\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u0004H\u0016R\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\nR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0012\u001a\u00020\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/tplink/apps/extensions/rx/b;", "Lol/r;", "", "Lol/o;", "Lio/reactivex/z;", "Lio/reactivex/e0;", "observable", "b", "", "a", "I", "maxRetries", "retryDelayMillis", "Lio/reactivex/h0;", "c", "Lio/reactivex/h0;", "scheduler", "d", "retryCount", "<init>", "(IILio/reactivex/h0;)V", "extensions_release"}, k = 1, mv = {1, 7, 1})
public abstract class b implements r<Throwable>, o<z<? extends Throwable>, e0<?>> {

    /* renamed from: a  reason: collision with root package name */
    private final int f29762a;

    /* renamed from: b  reason: collision with root package name */
    private final int f29763b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final h0 f29764c;

    /* renamed from: d  reason: collision with root package name */
    private int f29765d;

    @JvmOverloads
    public b(int i10, int i11) {
        this(i10, i11, (h0) null, 4, (u) null);
    }

    @JvmOverloads
    public b(int i10, int i11, @NotNull h0 h0Var) {
        f0.p(h0Var, "scheduler");
        this.f29762a = i10;
        this.f29763b = i11;
        this.f29764c = h0Var;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ b(int r1, int r2, io.reactivex.h0 r3, int r4, kotlin.jvm.internal.u r5) {
        /*
            r0 = this;
            r4 = r4 & 4
            if (r4 == 0) goto L_0x000d
            io.reactivex.h0 r3 = io.reactivex.schedulers.b.a()
            java.lang.String r4 = "computation()"
            kotlin.jvm.internal.f0.o(r3, r4)
        L_0x000d:
            r0.<init>(r1, r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.extensions.rx.b.<init>(int, int, io.reactivex.h0, int, kotlin.jvm.internal.u):void");
    }

    /* access modifiers changed from: private */
    public static final e0 c(b bVar, Throwable th2) {
        f0.p(bVar, "this$0");
        f0.p(th2, "throwable");
        int i10 = bVar.f29765d + 1;
        bVar.f29765d = i10;
        return (i10 > bVar.f29762a || !bVar.test(th2)) ? z.error(th2) : z.timer((long) bVar.f29763b, TimeUnit.MILLISECONDS, bVar.f29764c);
    }

    @NotNull
    /* renamed from: b */
    public e0<?> apply(@NotNull z<? extends Throwable> zVar) throws Exception {
        f0.p(zVar, "observable");
        z<R> flatMap = zVar.flatMap(new a(this));
        f0.o(flatMap, "observable.flatMap(Funct…ny>(throwable)\n        })");
        return flatMap;
    }
}
