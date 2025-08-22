package com.tplink.apps.data.security.homeshield.model;

import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\b\u0018\u00002\u00020\u0001B'\b\u0007\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\u0018\u0010\u0019J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0006\u001a\u00020\u0004HÆ\u0003J'\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u0004HÆ\u0001J\t\u0010\f\u001a\u00020\u000bHÖ\u0001J\t\u0010\r\u001a\u00020\u0002HÖ\u0001J\u0013\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016¨\u0006\u001a"}, d2 = {"Lcom/tplink/apps/data/security/homeshield/model/m;", "", "", "a", "", "b", "c", "countInYear", "currentTime", "lastYearTime", "d", "", "toString", "hashCode", "other", "", "equals", "I", "f", "()I", "J", "g", "()J", "h", "<init>", "(IJJ)V", "homeshield_release"}, k = 1, mv = {1, 7, 1})
public final class m {

    /* renamed from: a  reason: collision with root package name */
    private final int f29089a;

    /* renamed from: b  reason: collision with root package name */
    private final long f29090b;

    /* renamed from: c  reason: collision with root package name */
    private final long f29091c;

    @JvmOverloads
    public m() {
        this(0, 0, 0, 7, (u) null);
    }

    @JvmOverloads
    public m(int i10) {
        this(i10, 0, 0, 6, (u) null);
    }

    @JvmOverloads
    public m(int i10, long j10) {
        this(i10, j10, 0, 4, (u) null);
    }

    @JvmOverloads
    public m(int i10, long j10, long j11) {
        this.f29089a = i10;
        this.f29090b = j10;
        this.f29091c = j11;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ m(int r5, long r6, long r8, int r10, kotlin.jvm.internal.u r11) {
        /*
            r4 = this;
            r11 = r10 & 1
            if (r11 == 0) goto L_0x0005
            r5 = 0
        L_0x0005:
            r11 = r10 & 2
            r0 = 0
            if (r11 == 0) goto L_0x000d
            r2 = r0
            goto L_0x000e
        L_0x000d:
            r2 = r6
        L_0x000e:
            r6 = r10 & 4
            if (r6 == 0) goto L_0x0014
            r10 = r0
            goto L_0x0015
        L_0x0014:
            r10 = r8
        L_0x0015:
            r6 = r4
            r7 = r5
            r8 = r2
            r6.<init>(r7, r8, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.data.security.homeshield.model.m.<init>(int, long, long, int, kotlin.jvm.internal.u):void");
    }

    public static /* synthetic */ m e(m mVar, int i10, long j10, long j11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = mVar.f29089a;
        }
        if ((i11 & 2) != 0) {
            j10 = mVar.f29090b;
        }
        long j12 = j10;
        if ((i11 & 4) != 0) {
            j11 = mVar.f29091c;
        }
        return mVar.d(i10, j12, j11);
    }

    public final int a() {
        return this.f29089a;
    }

    public final long b() {
        return this.f29090b;
    }

    public final long c() {
        return this.f29091c;
    }

    @NotNull
    public final m d(int i10, long j10, long j11) {
        return new m(i10, j10, j11);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return this.f29089a == mVar.f29089a && this.f29090b == mVar.f29090b && this.f29091c == mVar.f29091c;
    }

    public final int f() {
        return this.f29089a;
    }

    public final long g() {
        return this.f29090b;
    }

    public final long h() {
        return this.f29091c;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.f29089a) * 31) + Long.hashCode(this.f29090b)) * 31) + Long.hashCode(this.f29091c);
    }

    @NotNull
    public String toString() {
        return "SecurityEventsCount(countInYear=" + this.f29089a + ", currentTime=" + this.f29090b + ", lastYearTime=" + this.f29091c + ')';
    }
}
