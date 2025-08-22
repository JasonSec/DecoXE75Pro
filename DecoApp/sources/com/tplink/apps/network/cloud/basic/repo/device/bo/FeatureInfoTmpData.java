package com.tplink.apps.network.cloud.basic.repo.device.bo;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/tplink/apps/network/cloud/basic/repo/device/bo/FeatureInfoTmpData;", "", "componentInfo", "Lcom/tplink/apps/network/cloud/basic/repo/device/bo/ComponentNegoInfo;", "(Lcom/tplink/apps/network/cloud/basic/repo/device/bo/ComponentNegoInfo;)V", "getComponentInfo", "()Lcom/tplink/apps/network/cloud/basic/repo/device/bo/ComponentNegoInfo;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "cloud_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class FeatureInfoTmpData {
    @SerializedName("component_nego")
    @Nullable
    private final ComponentNegoInfo componentInfo;

    @JvmOverloads
    public FeatureInfoTmpData() {
        this((ComponentNegoInfo) null, 1, (u) null);
    }

    @JvmOverloads
    public FeatureInfoTmpData(@Nullable ComponentNegoInfo componentNegoInfo) {
        this.componentInfo = componentNegoInfo;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ FeatureInfoTmpData(ComponentNegoInfo componentNegoInfo, int i10, u uVar) {
        this((i10 & 1) != 0 ? null : componentNegoInfo);
    }

    public static /* synthetic */ FeatureInfoTmpData copy$default(FeatureInfoTmpData featureInfoTmpData, ComponentNegoInfo componentNegoInfo, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            componentNegoInfo = featureInfoTmpData.componentInfo;
        }
        return featureInfoTmpData.copy(componentNegoInfo);
    }

    @Nullable
    public final ComponentNegoInfo component1() {
        return this.componentInfo;
    }

    @NotNull
    public final FeatureInfoTmpData copy(@Nullable ComponentNegoInfo componentNegoInfo) {
        return new FeatureInfoTmpData(componentNegoInfo);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FeatureInfoTmpData) && f0.g(this.componentInfo, ((FeatureInfoTmpData) obj).componentInfo);
    }

    @Nullable
    public final ComponentNegoInfo getComponentInfo() {
        return this.componentInfo;
    }

    public int hashCode() {
        ComponentNegoInfo componentNegoInfo = this.componentInfo;
        if (componentNegoInfo == null) {
            return 0;
        }
        return componentNegoInfo.hashCode();
    }

    @NotNull
    public String toString() {
        return "FeatureInfoTmpData(componentInfo=" + this.componentInfo + ')';
    }
}
