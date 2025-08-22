package com.tplink.apps.network.cloud.basic.model.device;

import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\b\b\b\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J)\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\u0014J\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060\u0014J\t\u0010\u0016\u001a\u00020\u0006HÖ\u0001J\u000e\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0006J\u000e\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u0006J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/tplink/apps/network/cloud/basic/model/device/NegotiationComponent;", "Ljava/io/Serializable;", "componentId", "", "versionDetails", "", "", "(Ljava/lang/String;Ljava/util/Map;)V", "getComponentId", "()Ljava/lang/String;", "getVersionDetails", "()Ljava/util/Map;", "component1", "component2", "copy", "equals", "", "other", "", "getLockFlagList", "", "getVerCodeList", "hashCode", "isComponentLock", "lockFlag", "isVerCodeSupport", "verCode", "toString", "cloud_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class NegotiationComponent implements Serializable {
    @NotNull
    private final String componentId;
    @NotNull
    private final Map<Integer, Integer> versionDetails;

    public NegotiationComponent(@NotNull String str, @NotNull Map<Integer, Integer> map) {
        f0.p(str, "componentId");
        f0.p(map, "versionDetails");
        this.componentId = str;
        this.versionDetails = map;
    }

    public static /* synthetic */ NegotiationComponent copy$default(NegotiationComponent negotiationComponent, String str, Map<Integer, Integer> map, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = negotiationComponent.componentId;
        }
        if ((i10 & 2) != 0) {
            map = negotiationComponent.versionDetails;
        }
        return negotiationComponent.copy(str, map);
    }

    @NotNull
    public final String component1() {
        return this.componentId;
    }

    @NotNull
    public final Map<Integer, Integer> component2() {
        return this.versionDetails;
    }

    @NotNull
    public final NegotiationComponent copy(@NotNull String str, @NotNull Map<Integer, Integer> map) {
        f0.p(str, "componentId");
        f0.p(map, "versionDetails");
        return new NegotiationComponent(str, map);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NegotiationComponent)) {
            return false;
        }
        NegotiationComponent negotiationComponent = (NegotiationComponent) obj;
        return f0.g(this.componentId, negotiationComponent.componentId) && f0.g(this.versionDetails, negotiationComponent.versionDetails);
    }

    @NotNull
    public final String getComponentId() {
        return this.componentId;
    }

    @NotNull
    public final List<Integer> getLockFlagList() {
        return CollectionsKt___CollectionsKt.Q5(this.versionDetails.values());
    }

    @NotNull
    public final List<Integer> getVerCodeList() {
        return CollectionsKt___CollectionsKt.l5(CollectionsKt___CollectionsKt.Q5(this.versionDetails.keySet()));
    }

    @NotNull
    public final Map<Integer, Integer> getVersionDetails() {
        return this.versionDetails;
    }

    public int hashCode() {
        return (this.componentId.hashCode() * 31) + this.versionDetails.hashCode();
    }

    public final boolean isComponentLock(int i10) {
        for (Integer intValue : getLockFlagList()) {
            if ((intValue.intValue() & i10) > 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean isVerCodeSupport(int i10) {
        return this.versionDetails.containsKey(Integer.valueOf(i10));
    }

    @NotNull
    public String toString() {
        return "NegotiationComponent(componentId=" + this.componentId + ", versionDetails=" + this.versionDetails + ')';
    }
}
