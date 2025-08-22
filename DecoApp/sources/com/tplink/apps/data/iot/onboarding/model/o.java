package com.tplink.apps.data.iot.onboarding.model;

import com.tplink.apps.network.kasa.base.common.DeviceContext;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\r\b\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\u0018\u0010\u0019J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0006\u001a\u00020\u0004HÆ\u0003J'\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u0004HÆ\u0001J\t\u0010\f\u001a\u00020\u000bHÖ\u0001J\t\u0010\u000e\u001a\u00020\rHÖ\u0001J\u0013\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016¨\u0006\u001a"}, d2 = {"Lcom/tplink/apps/data/iot/onboarding/model/o;", "", "Lcom/tplink/apps/network/kasa/base/common/DeviceContext;", "a", "", "b", "c", "deviceContext", "isDimmerDevice", "isSmartBulb", "d", "", "toString", "", "hashCode", "other", "equals", "Lcom/tplink/apps/network/kasa/base/common/DeviceContext;", "f", "()Lcom/tplink/apps/network/kasa/base/common/DeviceContext;", "Z", "g", "()Z", "h", "<init>", "(Lcom/tplink/apps/network/kasa/base/common/DeviceContext;ZZ)V", "onboarding_release"}, k = 1, mv = {1, 7, 1})
public final class o {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final DeviceContext f28463a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f28464b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f28465c;

    public o(@NotNull DeviceContext deviceContext, boolean z10, boolean z11) {
        f0.p(deviceContext, "deviceContext");
        this.f28463a = deviceContext;
        this.f28464b = z10;
        this.f28465c = z11;
    }

    public static /* synthetic */ o e(o oVar, DeviceContext deviceContext, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            deviceContext = oVar.f28463a;
        }
        if ((i10 & 2) != 0) {
            z10 = oVar.f28464b;
        }
        if ((i10 & 4) != 0) {
            z11 = oVar.f28465c;
        }
        return oVar.d(deviceContext, z10, z11);
    }

    @NotNull
    public final DeviceContext a() {
        return this.f28463a;
    }

    public final boolean b() {
        return this.f28464b;
    }

    public final boolean c() {
        return this.f28465c;
    }

    @NotNull
    public final o d(@NotNull DeviceContext deviceContext, boolean z10, boolean z11) {
        f0.p(deviceContext, "deviceContext");
        return new o(deviceContext, z10, z11);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return f0.g(this.f28463a, oVar.f28463a) && this.f28464b == oVar.f28464b && this.f28465c == oVar.f28465c;
    }

    @NotNull
    public final DeviceContext f() {
        return this.f28463a;
    }

    public final boolean g() {
        return this.f28464b;
    }

    public final boolean h() {
        return this.f28465c;
    }

    public int hashCode() {
        int hashCode = this.f28463a.hashCode() * 31;
        boolean z10 = this.f28464b;
        boolean z11 = true;
        if (z10) {
            z10 = true;
        }
        int i10 = (hashCode + (z10 ? 1 : 0)) * 31;
        boolean z12 = this.f28465c;
        if (!z12) {
            z11 = z12;
        }
        return i10 + (z11 ? 1 : 0);
    }

    @NotNull
    public String toString() {
        return "UnbindKasaDeviceRequest(deviceContext=" + this.f28463a + ", isDimmerDevice=" + this.f28464b + ", isSmartBulb=" + this.f28465c + ')';
    }
}
