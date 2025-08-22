package rp;

import kotlin.Metadata;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.koin.core.Koin;
import org.koin.core.scope.Scope;
import tp.a;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\f\u0012\u0016\b\u0002\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0011j\u0004\u0018\u0001`\u0012¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0005\u0010\t\u001a\u0004\b\u0003\u0010\nR\u0019\u0010\u0010\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000fR\"\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0011j\u0004\u0018\u0001`\u00128\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0018"}, d2 = {"Lrp/c;", "", "Ltp/a;", "a", "Ltp/a;", "b", "()Ltp/a;", "parameters", "Lorg/koin/core/Koin;", "Lorg/koin/core/Koin;", "()Lorg/koin/core/Koin;", "koin", "Lorg/koin/core/scope/Scope;", "c", "Lorg/koin/core/scope/Scope;", "()Lorg/koin/core/scope/Scope;", "scope", "Lkotlin/Function0;", "Lorg/koin/core/parameter/ParametersDefinition;", "d", "Lgm/a;", "_parameters", "<init>", "(Lorg/koin/core/Koin;Lorg/koin/core/scope/Scope;Lgm/a;)V", "koin-core"}, k = 1, mv = {1, 4, 0})
public final class c {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final a f103894a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final Koin f103895b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private final Scope f103896c;

    /* renamed from: d  reason: collision with root package name */
    private final gm.a<a> f103897d;

    public c() {
        this((Koin) null, (Scope) null, (gm.a) null, 7, (u) null);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000b, code lost:
        r1 = r3.invoke();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public c(@org.jetbrains.annotations.Nullable org.koin.core.Koin r1, @org.jetbrains.annotations.Nullable org.koin.core.scope.Scope r2, @org.jetbrains.annotations.Nullable gm.a<tp.a> r3) {
        /*
            r0 = this;
            r0.<init>()
            r0.f103895b = r1
            r0.f103896c = r2
            r0.f103897d = r3
            if (r3 == 0) goto L_0x0014
            java.lang.Object r1 = r3.invoke()
            tp.a r1 = (tp.a) r1
            if (r1 == 0) goto L_0x0014
            goto L_0x0018
        L_0x0014:
            tp.a r1 = tp.b.a()
        L_0x0018:
            r0.f103894a = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: rp.c.<init>(org.koin.core.Koin, org.koin.core.scope.Scope, gm.a):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ c(org.koin.core.Koin r2, org.koin.core.scope.Scope r3, gm.a r4, int r5, kotlin.jvm.internal.u r6) {
        /*
            r1 = this;
            r6 = r5 & 1
            r0 = 0
            if (r6 == 0) goto L_0x0006
            r2 = r0
        L_0x0006:
            r6 = r5 & 2
            if (r6 == 0) goto L_0x0012
            if (r2 == 0) goto L_0x0011
            org.koin.core.scope.Scope r3 = r2.y()
            goto L_0x0012
        L_0x0011:
            r3 = r0
        L_0x0012:
            r5 = r5 & 4
            if (r5 == 0) goto L_0x0017
            r4 = r0
        L_0x0017:
            r1.<init>(r2, r3, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: rp.c.<init>(org.koin.core.Koin, org.koin.core.scope.Scope, gm.a, int, kotlin.jvm.internal.u):void");
    }

    @Nullable
    public final Koin a() {
        return this.f103895b;
    }

    @NotNull
    public final a b() {
        return this.f103894a;
    }

    @Nullable
    public final Scope c() {
        return this.f103896c;
    }
}
