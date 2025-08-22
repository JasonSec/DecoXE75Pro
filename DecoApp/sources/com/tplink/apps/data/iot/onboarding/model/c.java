package com.tplink.apps.data.iot.onboarding.model;

import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\r\b\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\u0017\u0010\u0018J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0006\u001a\u00020\u0004HÆ\u0003J'\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u0004HÆ\u0001J\t\u0010\u000b\u001a\u00020\u0004HÖ\u0001J\t\u0010\r\u001a\u00020\fHÖ\u0001J\u0013\u0010\u000f\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015¨\u0006\u0019"}, d2 = {"Lcom/tplink/apps/data/iot/onboarding/model/c;", "", "", "a", "", "b", "c", "isBoundToCloud", "boundEmail", "kasaWirelessKeyType", "d", "toString", "", "hashCode", "other", "equals", "Z", "h", "()Z", "Ljava/lang/String;", "f", "()Ljava/lang/String;", "g", "<init>", "(ZLjava/lang/String;Ljava/lang/String;)V", "onboarding_release"}, k = 1, mv = {1, 7, 1})
public final class c {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f28421a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f28422b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final String f28423c;

    public c(boolean z10, @NotNull String str, @NotNull String str2) {
        f0.p(str, "boundEmail");
        f0.p(str2, "kasaWirelessKeyType");
        this.f28421a = z10;
        this.f28422b = str;
        this.f28423c = str2;
    }

    public static /* synthetic */ c e(c cVar, boolean z10, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = cVar.f28421a;
        }
        if ((i10 & 2) != 0) {
            str = cVar.f28422b;
        }
        if ((i10 & 4) != 0) {
            str2 = cVar.f28423c;
        }
        return cVar.d(z10, str, str2);
    }

    public final boolean a() {
        return this.f28421a;
    }

    @NotNull
    public final String b() {
        return this.f28422b;
    }

    @NotNull
    public final String c() {
        return this.f28423c;
    }

    @NotNull
    public final c d(boolean z10, @NotNull String str, @NotNull String str2) {
        f0.p(str, "boundEmail");
        f0.p(str2, "kasaWirelessKeyType");
        return new c(z10, str, str2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f28421a == cVar.f28421a && f0.g(this.f28422b, cVar.f28422b) && f0.g(this.f28423c, cVar.f28423c);
    }

    @NotNull
    public final String f() {
        return this.f28422b;
    }

    @NotNull
    public final String g() {
        return this.f28423c;
    }

    public final boolean h() {
        return this.f28421a;
    }

    public int hashCode() {
        boolean z10 = this.f28421a;
        if (z10) {
            z10 = true;
        }
        return ((((z10 ? 1 : 0) * true) + this.f28422b.hashCode()) * 31) + this.f28423c.hashCode();
    }

    @NotNull
    public String toString() {
        return "KasaDeviceInfo(isBoundToCloud=" + this.f28421a + ", boundEmail=" + this.f28422b + ", kasaWirelessKeyType=" + this.f28423c + ')';
    }
}
