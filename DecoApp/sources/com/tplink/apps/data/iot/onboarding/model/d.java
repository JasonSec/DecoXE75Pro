package com.tplink.apps.data.iot.onboarding.model;

import com.tplink.apps.network.kasa.base.devices.common.BindCloudRequest;
import com.tplink.apps.network.kasa.base.devices.common.SetWiFiInfoRequest;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\b\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0016\u0010\u0017J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0004HÆ\u0003J\u001d\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0004HÆ\u0001J\t\u0010\n\u001a\u00020\tHÖ\u0001J\t\u0010\f\u001a\u00020\u000bHÖ\u0001J\u0013\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0018"}, d2 = {"Lcom/tplink/apps/data/iot/onboarding/model/d;", "", "Lcom/tplink/apps/network/kasa/base/devices/common/BindCloudRequest;", "a", "Lcom/tplink/apps/network/kasa/base/devices/common/SetWiFiInfoRequest;", "b", "bindRequest", "deviceInfo", "c", "", "toString", "", "hashCode", "other", "", "equals", "Lcom/tplink/apps/network/kasa/base/devices/common/BindCloudRequest;", "e", "()Lcom/tplink/apps/network/kasa/base/devices/common/BindCloudRequest;", "Lcom/tplink/apps/network/kasa/base/devices/common/SetWiFiInfoRequest;", "f", "()Lcom/tplink/apps/network/kasa/base/devices/common/SetWiFiInfoRequest;", "<init>", "(Lcom/tplink/apps/network/kasa/base/devices/common/BindCloudRequest;Lcom/tplink/apps/network/kasa/base/devices/common/SetWiFiInfoRequest;)V", "onboarding_release"}, k = 1, mv = {1, 7, 1})
public final class d {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final BindCloudRequest f28424a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final SetWiFiInfoRequest f28425b;

    public d(@NotNull BindCloudRequest bindCloudRequest, @NotNull SetWiFiInfoRequest setWiFiInfoRequest) {
        f0.p(bindCloudRequest, "bindRequest");
        f0.p(setWiFiInfoRequest, "deviceInfo");
        this.f28424a = bindCloudRequest;
        this.f28425b = setWiFiInfoRequest;
    }

    public static /* synthetic */ d d(d dVar, BindCloudRequest bindCloudRequest, SetWiFiInfoRequest setWiFiInfoRequest, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bindCloudRequest = dVar.f28424a;
        }
        if ((i10 & 2) != 0) {
            setWiFiInfoRequest = dVar.f28425b;
        }
        return dVar.c(bindCloudRequest, setWiFiInfoRequest);
    }

    @NotNull
    public final BindCloudRequest a() {
        return this.f28424a;
    }

    @NotNull
    public final SetWiFiInfoRequest b() {
        return this.f28425b;
    }

    @NotNull
    public final d c(@NotNull BindCloudRequest bindCloudRequest, @NotNull SetWiFiInfoRequest setWiFiInfoRequest) {
        f0.p(bindCloudRequest, "bindRequest");
        f0.p(setWiFiInfoRequest, "deviceInfo");
        return new d(bindCloudRequest, setWiFiInfoRequest);
    }

    @NotNull
    public final BindCloudRequest e() {
        return this.f28424a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return f0.g(this.f28424a, dVar.f28424a) && f0.g(this.f28425b, dVar.f28425b);
    }

    @NotNull
    public final SetWiFiInfoRequest f() {
        return this.f28425b;
    }

    public int hashCode() {
        return (this.f28424a.hashCode() * 31) + this.f28425b.hashCode();
    }

    @NotNull
    public String toString() {
        return "KasaMultiInfoParam(bindRequest=" + this.f28424a + ", deviceInfo=" + this.f28425b + ')';
    }
}
