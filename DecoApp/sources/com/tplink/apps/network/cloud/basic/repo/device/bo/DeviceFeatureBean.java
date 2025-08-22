package com.tplink.apps.network.cloud.basic.repo.device.bo;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B)\b\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0007HÆ\u0003J+\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/tplink/apps/network/cloud/basic/repo/device/bo/DeviceFeatureBean;", "", "version", "", "data", "Lcom/tplink/apps/network/cloud/basic/repo/device/bo/DeviceFeatureDataBean;", "tmpData", "Lcom/tplink/apps/network/cloud/basic/repo/device/bo/DeviceFeatureTMPDataBean;", "(ILcom/tplink/apps/network/cloud/basic/repo/device/bo/DeviceFeatureDataBean;Lcom/tplink/apps/network/cloud/basic/repo/device/bo/DeviceFeatureTMPDataBean;)V", "getData", "()Lcom/tplink/apps/network/cloud/basic/repo/device/bo/DeviceFeatureDataBean;", "getTmpData", "()Lcom/tplink/apps/network/cloud/basic/repo/device/bo/DeviceFeatureTMPDataBean;", "getVersion", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "cloud_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@Keep
public final class DeviceFeatureBean {
    @Nullable
    private final DeviceFeatureDataBean data;
    @SerializedName("tmp_data")
    @Nullable
    private final DeviceFeatureTMPDataBean tmpData;
    private final int version;

    @JvmOverloads
    public DeviceFeatureBean() {
        this(0, (DeviceFeatureDataBean) null, (DeviceFeatureTMPDataBean) null, 7, (u) null);
    }

    @JvmOverloads
    public DeviceFeatureBean(int i10) {
        this(i10, (DeviceFeatureDataBean) null, (DeviceFeatureTMPDataBean) null, 6, (u) null);
    }

    @JvmOverloads
    public DeviceFeatureBean(int i10, @Nullable DeviceFeatureDataBean deviceFeatureDataBean) {
        this(i10, deviceFeatureDataBean, (DeviceFeatureTMPDataBean) null, 4, (u) null);
    }

    @JvmOverloads
    public DeviceFeatureBean(int i10, @Nullable DeviceFeatureDataBean deviceFeatureDataBean, @Nullable DeviceFeatureTMPDataBean deviceFeatureTMPDataBean) {
        this.version = i10;
        this.data = deviceFeatureDataBean;
        this.tmpData = deviceFeatureTMPDataBean;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ DeviceFeatureBean(int i10, DeviceFeatureDataBean deviceFeatureDataBean, DeviceFeatureTMPDataBean deviceFeatureTMPDataBean, int i11, u uVar) {
        this((i11 & 1) != 0 ? 0 : i10, (i11 & 2) != 0 ? null : deviceFeatureDataBean, (i11 & 4) != 0 ? null : deviceFeatureTMPDataBean);
    }

    public static /* synthetic */ DeviceFeatureBean copy$default(DeviceFeatureBean deviceFeatureBean, int i10, DeviceFeatureDataBean deviceFeatureDataBean, DeviceFeatureTMPDataBean deviceFeatureTMPDataBean, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = deviceFeatureBean.version;
        }
        if ((i11 & 2) != 0) {
            deviceFeatureDataBean = deviceFeatureBean.data;
        }
        if ((i11 & 4) != 0) {
            deviceFeatureTMPDataBean = deviceFeatureBean.tmpData;
        }
        return deviceFeatureBean.copy(i10, deviceFeatureDataBean, deviceFeatureTMPDataBean);
    }

    public final int component1() {
        return this.version;
    }

    @Nullable
    public final DeviceFeatureDataBean component2() {
        return this.data;
    }

    @Nullable
    public final DeviceFeatureTMPDataBean component3() {
        return this.tmpData;
    }

    @NotNull
    public final DeviceFeatureBean copy(int i10, @Nullable DeviceFeatureDataBean deviceFeatureDataBean, @Nullable DeviceFeatureTMPDataBean deviceFeatureTMPDataBean) {
        return new DeviceFeatureBean(i10, deviceFeatureDataBean, deviceFeatureTMPDataBean);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DeviceFeatureBean)) {
            return false;
        }
        DeviceFeatureBean deviceFeatureBean = (DeviceFeatureBean) obj;
        return this.version == deviceFeatureBean.version && f0.g(this.data, deviceFeatureBean.data) && f0.g(this.tmpData, deviceFeatureBean.tmpData);
    }

    @Nullable
    public final DeviceFeatureDataBean getData() {
        return this.data;
    }

    @Nullable
    public final DeviceFeatureTMPDataBean getTmpData() {
        return this.tmpData;
    }

    public final int getVersion() {
        return this.version;
    }

    public int hashCode() {
        int hashCode = Integer.hashCode(this.version) * 31;
        DeviceFeatureDataBean deviceFeatureDataBean = this.data;
        int i10 = 0;
        int hashCode2 = (hashCode + (deviceFeatureDataBean == null ? 0 : deviceFeatureDataBean.hashCode())) * 31;
        DeviceFeatureTMPDataBean deviceFeatureTMPDataBean = this.tmpData;
        if (deviceFeatureTMPDataBean != null) {
            i10 = deviceFeatureTMPDataBean.hashCode();
        }
        return hashCode2 + i10;
    }

    @NotNull
    public String toString() {
        return "DeviceFeatureBean(version=" + this.version + ", data=" + this.data + ", tmpData=" + this.tmpData + ')';
    }
}
