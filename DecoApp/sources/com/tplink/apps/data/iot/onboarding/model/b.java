package com.tplink.apps.data.iot.onboarding.model;

import com.tplink.apps.network.kasa.base.common.DeviceContext;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\b\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0015\u0010\u0016J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\u000b\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u001f\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\t\u0010\t\u001a\u00020\u0002HÖ\u0001J\t\u0010\u000b\u001a\u00020\nHÖ\u0001J\u0013\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, d2 = {"Lcom/tplink/apps/data/iot/onboarding/model/b;", "", "", "a", "Lcom/tplink/apps/network/kasa/base/common/DeviceContext;", "b", "mac", "deviceContext", "c", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/String;", "f", "()Ljava/lang/String;", "Lcom/tplink/apps/network/kasa/base/common/DeviceContext;", "e", "()Lcom/tplink/apps/network/kasa/base/common/DeviceContext;", "<init>", "(Ljava/lang/String;Lcom/tplink/apps/network/kasa/base/common/DeviceContext;)V", "onboarding_release"}, k = 1, mv = {1, 7, 1})
public final class b {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f28419a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final DeviceContext f28420b;

    public b(@NotNull String str, @Nullable DeviceContext deviceContext) {
        f0.p(str, "mac");
        this.f28419a = str;
        this.f28420b = deviceContext;
    }

    public static /* synthetic */ b d(b bVar, String str, DeviceContext deviceContext, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = bVar.f28419a;
        }
        if ((i10 & 2) != 0) {
            deviceContext = bVar.f28420b;
        }
        return bVar.c(str, deviceContext);
    }

    @NotNull
    public final String a() {
        return this.f28419a;
    }

    @Nullable
    public final DeviceContext b() {
        return this.f28420b;
    }

    @NotNull
    public final b c(@NotNull String str, @Nullable DeviceContext deviceContext) {
        f0.p(str, "mac");
        return new b(str, deviceContext);
    }

    @Nullable
    public final DeviceContext e() {
        return this.f28420b;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return f0.g(this.f28419a, bVar.f28419a) && f0.g(this.f28420b, bVar.f28420b);
    }

    @NotNull
    public final String f() {
        return this.f28419a;
    }

    public int hashCode() {
        int hashCode = this.f28419a.hashCode() * 31;
        DeviceContext deviceContext = this.f28420b;
        return hashCode + (deviceContext == null ? 0 : deviceContext.hashCode());
    }

    @NotNull
    public String toString() {
        return "IoTFindResultBean(mac=" + this.f28419a + ", deviceContext=" + this.f28420b + ')';
    }
}
