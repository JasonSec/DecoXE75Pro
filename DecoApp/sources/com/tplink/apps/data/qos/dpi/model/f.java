package com.tplink.apps.data.qos.dpi.model;

import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0019\b\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\f\u001a\u00020\u0006\u0012\b\b\u0002\u0010\r\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b(\u0010)J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0007\u001a\u00020\u0006HÆ\u0003J\t\u0010\b\u001a\u00020\u0006HÆ\u0003J\t\u0010\t\u001a\u00020\u0006HÆ\u0003J;\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\u00042\b\b\u0002\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\u00062\b\b\u0002\u0010\u000e\u001a\u00020\u0006HÆ\u0001J\t\u0010\u0010\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0011HÖ\u0001J\u0013\u0010\u0014\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\"\u0010\n\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\"\u0010\u000b\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010\f\u001a\u00020\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010\r\u001a\u00020\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u001f\u001a\u0004\b$\u0010!\"\u0004\b%\u0010#R\"\u0010\u000e\u001a\u00020\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u001f\u001a\u0004\b&\u0010!\"\u0004\b'\u0010#¨\u0006*"}, d2 = {"Lcom/tplink/apps/data/qos/dpi/model/f;", "", "", "a", "", "b", "", "c", "d", "e", "speedTestStatus", "isEverTested", "downloadSpeed", "uploadSpeed", "lastSpeedTestTime", "f", "toString", "", "hashCode", "other", "equals", "Ljava/lang/String;", "j", "()Ljava/lang/String;", "p", "(Ljava/lang/String;)V", "Z", "l", "()Z", "n", "(Z)V", "J", "h", "()J", "m", "(J)V", "k", "q", "i", "o", "<init>", "(Ljava/lang/String;ZJJJ)V", "dpi_release"}, k = 1, mv = {1, 7, 1})
public final class f {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private String f28967a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f28968b;

    /* renamed from: c  reason: collision with root package name */
    private long f28969c;

    /* renamed from: d  reason: collision with root package name */
    private long f28970d;

    /* renamed from: e  reason: collision with root package name */
    private long f28971e;

    public f(@NotNull String str, boolean z10, long j10, long j11, long j12) {
        f0.p(str, "speedTestStatus");
        this.f28967a = str;
        this.f28968b = z10;
        this.f28969c = j10;
        this.f28970d = j11;
        this.f28971e = j12;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f(String str, boolean z10, long j10, long j11, long j12, int i10, u uVar) {
        this(str, z10, (i10 & 4) != 0 ? 0 : j10, (i10 & 8) != 0 ? 0 : j11, (i10 & 16) != 0 ? 0 : j12);
    }

    public static /* synthetic */ f g(f fVar, String str, boolean z10, long j10, long j11, long j12, int i10, Object obj) {
        f fVar2 = fVar;
        return fVar.f((i10 & 1) != 0 ? fVar2.f28967a : str, (i10 & 2) != 0 ? fVar2.f28968b : z10, (i10 & 4) != 0 ? fVar2.f28969c : j10, (i10 & 8) != 0 ? fVar2.f28970d : j11, (i10 & 16) != 0 ? fVar2.f28971e : j12);
    }

    @NotNull
    public final String a() {
        return this.f28967a;
    }

    public final boolean b() {
        return this.f28968b;
    }

    public final long c() {
        return this.f28969c;
    }

    public final long d() {
        return this.f28970d;
    }

    public final long e() {
        return this.f28971e;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return f0.g(this.f28967a, fVar.f28967a) && this.f28968b == fVar.f28968b && this.f28969c == fVar.f28969c && this.f28970d == fVar.f28970d && this.f28971e == fVar.f28971e;
    }

    @NotNull
    public final f f(@NotNull String str, boolean z10, long j10, long j11, long j12) {
        f0.p(str, "speedTestStatus");
        return new f(str, z10, j10, j11, j12);
    }

    public final long h() {
        return this.f28969c;
    }

    public int hashCode() {
        int hashCode = this.f28967a.hashCode() * 31;
        boolean z10 = this.f28968b;
        if (z10) {
            z10 = true;
        }
        return ((((((hashCode + (z10 ? 1 : 0)) * 31) + Long.hashCode(this.f28969c)) * 31) + Long.hashCode(this.f28970d)) * 31) + Long.hashCode(this.f28971e);
    }

    public final long i() {
        return this.f28971e;
    }

    @NotNull
    public final String j() {
        return this.f28967a;
    }

    public final long k() {
        return this.f28970d;
    }

    public final boolean l() {
        return this.f28968b;
    }

    public final void m(long j10) {
        this.f28969c = j10;
    }

    public final void n(boolean z10) {
        this.f28968b = z10;
    }

    public final void o(long j10) {
        this.f28971e = j10;
    }

    public final void p(@NotNull String str) {
        f0.p(str, "<set-?>");
        this.f28967a = str;
    }

    public final void q(long j10) {
        this.f28970d = j10;
    }

    @NotNull
    public String toString() {
        return "DpiSpeedTestBean(speedTestStatus=" + this.f28967a + ", isEverTested=" + this.f28968b + ", downloadSpeed=" + this.f28969c + ", uploadSpeed=" + this.f28970d + ", lastSpeedTestTime=" + this.f28971e + ')';
    }
}
