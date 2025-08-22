package com.tplink.apps.network.cloud.basic.repo.device.bo;

import androidx.annotation.Keep;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.analysis.a;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/tplink/apps/network/cloud/basic/repo/device/bo/DeviceFeatureTMPDataBean;", "", "operationMode", "", "componentNegotiation", "Lcom/tplink/apps/network/cloud/basic/repo/device/bo/DeviceFeatureComponentBean;", "(Ljava/lang/String;Lcom/tplink/apps/network/cloud/basic/repo/device/bo/DeviceFeatureComponentBean;)V", "getComponentNegotiation", "()Lcom/tplink/apps/network/cloud/basic/repo/device/bo/DeviceFeatureComponentBean;", "getOperationMode", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "cloud_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@Keep
public final class DeviceFeatureTMPDataBean {
    @SerializedName("component_nego")
    @JsonAdapter(DeviceFeatureComponentDeserializer.class)
    @Nullable
    private final DeviceFeatureComponentBean componentNegotiation;
    @SerializedName("operation_mode")
    @NotNull
    private final String operationMode;

    @JvmOverloads
    public DeviceFeatureTMPDataBean() {
        this((String) null, (DeviceFeatureComponentBean) null, 3, (u) null);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DeviceFeatureTMPDataBean(@NotNull String str) {
        this(str, (DeviceFeatureComponentBean) null, 2, (u) null);
        f0.p(str, a.c.f59355e0);
    }

    @JvmOverloads
    public DeviceFeatureTMPDataBean(@NotNull String str, @Nullable DeviceFeatureComponentBean deviceFeatureComponentBean) {
        f0.p(str, a.c.f59355e0);
        this.operationMode = str;
        this.componentNegotiation = deviceFeatureComponentBean;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ DeviceFeatureTMPDataBean(String str, DeviceFeatureComponentBean deviceFeatureComponentBean, int i10, u uVar) {
        this((i10 & 1) != 0 ? "Router" : str, (i10 & 2) != 0 ? null : deviceFeatureComponentBean);
    }

    public static /* synthetic */ DeviceFeatureTMPDataBean copy$default(DeviceFeatureTMPDataBean deviceFeatureTMPDataBean, String str, DeviceFeatureComponentBean deviceFeatureComponentBean, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = deviceFeatureTMPDataBean.operationMode;
        }
        if ((i10 & 2) != 0) {
            deviceFeatureComponentBean = deviceFeatureTMPDataBean.componentNegotiation;
        }
        return deviceFeatureTMPDataBean.copy(str, deviceFeatureComponentBean);
    }

    @NotNull
    public final String component1() {
        return this.operationMode;
    }

    @Nullable
    public final DeviceFeatureComponentBean component2() {
        return this.componentNegotiation;
    }

    @NotNull
    public final DeviceFeatureTMPDataBean copy(@NotNull String str, @Nullable DeviceFeatureComponentBean deviceFeatureComponentBean) {
        f0.p(str, a.c.f59355e0);
        return new DeviceFeatureTMPDataBean(str, deviceFeatureComponentBean);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DeviceFeatureTMPDataBean)) {
            return false;
        }
        DeviceFeatureTMPDataBean deviceFeatureTMPDataBean = (DeviceFeatureTMPDataBean) obj;
        return f0.g(this.operationMode, deviceFeatureTMPDataBean.operationMode) && f0.g(this.componentNegotiation, deviceFeatureTMPDataBean.componentNegotiation);
    }

    @Nullable
    public final DeviceFeatureComponentBean getComponentNegotiation() {
        return this.componentNegotiation;
    }

    @NotNull
    public final String getOperationMode() {
        return this.operationMode;
    }

    public int hashCode() {
        int hashCode = this.operationMode.hashCode() * 31;
        DeviceFeatureComponentBean deviceFeatureComponentBean = this.componentNegotiation;
        return hashCode + (deviceFeatureComponentBean == null ? 0 : deviceFeatureComponentBean.hashCode());
    }

    @NotNull
    public String toString() {
        return "DeviceFeatureTMPDataBean(operationMode=" + this.operationMode + ", componentNegotiation=" + this.componentNegotiation + ')';
    }
}
