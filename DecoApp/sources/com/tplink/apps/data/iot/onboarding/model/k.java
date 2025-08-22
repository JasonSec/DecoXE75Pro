package com.tplink.apps.data.iot.onboarding.model;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0004\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0002HÆ\u0003J'\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u0002HÆ\u0001J\t\u0010\u000b\u001a\u00020\nHÖ\u0001J\t\u0010\r\u001a\u00020\fHÖ\u0001J\u0013\u0010\u000f\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0013\u0010\u0012R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0014\u0010\u0012¨\u0006\u0017"}, d2 = {"Lcom/tplink/apps/data/iot/onboarding/model/k;", "", "", "a", "b", "c", "isNeedGetInherit", "isSupportSunriseSunset", "isKlapSupport", "d", "", "toString", "", "hashCode", "other", "equals", "Z", "g", "()Z", "h", "f", "<init>", "(ZZZ)V", "onboarding_release"}, k = 1, mv = {1, 7, 1})
public final class k {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f28448a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f28449b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f28450c;

    public k(boolean z10, boolean z11, boolean z12) {
        this.f28448a = z10;
        this.f28449b = z11;
        this.f28450c = z12;
    }

    public static /* synthetic */ k e(k kVar, boolean z10, boolean z11, boolean z12, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = kVar.f28448a;
        }
        if ((i10 & 2) != 0) {
            z11 = kVar.f28449b;
        }
        if ((i10 & 4) != 0) {
            z12 = kVar.f28450c;
        }
        return kVar.d(z10, z11, z12);
    }

    public final boolean a() {
        return this.f28448a;
    }

    public final boolean b() {
        return this.f28449b;
    }

    public final boolean c() {
        return this.f28450c;
    }

    @NotNull
    public final k d(boolean z10, boolean z11, boolean z12) {
        return new k(z10, z11, z12);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return this.f28448a == kVar.f28448a && this.f28449b == kVar.f28449b && this.f28450c == kVar.f28450c;
    }

    public final boolean f() {
        return this.f28450c;
    }

    public final boolean g() {
        return this.f28448a;
    }

    public final boolean h() {
        return this.f28449b;
    }

    public int hashCode() {
        boolean z10 = this.f28448a;
        boolean z11 = true;
        if (z10) {
            z10 = true;
        }
        int i10 = (z10 ? 1 : 0) * true;
        boolean z12 = this.f28449b;
        if (z12) {
            z12 = true;
        }
        int i11 = (i10 + (z12 ? 1 : 0)) * 31;
        boolean z13 = this.f28450c;
        if (!z13) {
            z11 = z13;
        }
        return i11 + (z11 ? 1 : 0);
    }

    @NotNull
    public String toString() {
        return "TapoDeviceSimpleComponent(isNeedGetInherit=" + this.f28448a + ", isSupportSunriseSunset=" + this.f28449b + ", isKlapSupport=" + this.f28450c + ')';
    }
}
