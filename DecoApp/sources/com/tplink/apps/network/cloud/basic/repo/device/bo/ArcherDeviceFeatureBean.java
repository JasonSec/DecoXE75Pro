package com.tplink.apps.network.cloud.basic.repo.device.bo;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B+\b\u0007\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J2\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000e¨\u0006\u001b"}, d2 = {"Lcom/tplink/apps/network/cloud/basic/repo/device/bo/ArcherDeviceFeatureBean;", "", "version", "", "data", "Lcom/tplink/apps/network/cloud/basic/repo/device/bo/FeatureInfoData;", "tmpData", "Lcom/tplink/apps/network/cloud/basic/repo/device/bo/FeatureInfoTmpData;", "(Ljava/lang/Integer;Lcom/tplink/apps/network/cloud/basic/repo/device/bo/FeatureInfoData;Lcom/tplink/apps/network/cloud/basic/repo/device/bo/FeatureInfoTmpData;)V", "getData", "()Lcom/tplink/apps/network/cloud/basic/repo/device/bo/FeatureInfoData;", "getTmpData", "()Lcom/tplink/apps/network/cloud/basic/repo/device/bo/FeatureInfoTmpData;", "getVersion", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "copy", "(Ljava/lang/Integer;Lcom/tplink/apps/network/cloud/basic/repo/device/bo/FeatureInfoData;Lcom/tplink/apps/network/cloud/basic/repo/device/bo/FeatureInfoTmpData;)Lcom/tplink/apps/network/cloud/basic/repo/device/bo/ArcherDeviceFeatureBean;", "equals", "", "other", "hashCode", "toString", "", "cloud_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ArcherDeviceFeatureBean {
    @Nullable
    private final FeatureInfoData data;
    @SerializedName("tmp_data")
    @Nullable
    private final FeatureInfoTmpData tmpData;
    @Nullable
    private final Integer version;

    @JvmOverloads
    public ArcherDeviceFeatureBean() {
        this((Integer) null, (FeatureInfoData) null, (FeatureInfoTmpData) null, 7, (u) null);
    }

    @JvmOverloads
    public ArcherDeviceFeatureBean(@Nullable Integer num) {
        this(num, (FeatureInfoData) null, (FeatureInfoTmpData) null, 6, (u) null);
    }

    @JvmOverloads
    public ArcherDeviceFeatureBean(@Nullable Integer num, @Nullable FeatureInfoData featureInfoData) {
        this(num, featureInfoData, (FeatureInfoTmpData) null, 4, (u) null);
    }

    @JvmOverloads
    public ArcherDeviceFeatureBean(@Nullable Integer num, @Nullable FeatureInfoData featureInfoData, @Nullable FeatureInfoTmpData featureInfoTmpData) {
        this.version = num;
        this.data = featureInfoData;
        this.tmpData = featureInfoTmpData;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ArcherDeviceFeatureBean(Integer num, FeatureInfoData featureInfoData, FeatureInfoTmpData featureInfoTmpData, int i10, u uVar) {
        this((i10 & 1) != 0 ? null : num, (i10 & 2) != 0 ? null : featureInfoData, (i10 & 4) != 0 ? null : featureInfoTmpData);
    }

    public static /* synthetic */ ArcherDeviceFeatureBean copy$default(ArcherDeviceFeatureBean archerDeviceFeatureBean, Integer num, FeatureInfoData featureInfoData, FeatureInfoTmpData featureInfoTmpData, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = archerDeviceFeatureBean.version;
        }
        if ((i10 & 2) != 0) {
            featureInfoData = archerDeviceFeatureBean.data;
        }
        if ((i10 & 4) != 0) {
            featureInfoTmpData = archerDeviceFeatureBean.tmpData;
        }
        return archerDeviceFeatureBean.copy(num, featureInfoData, featureInfoTmpData);
    }

    @Nullable
    public final Integer component1() {
        return this.version;
    }

    @Nullable
    public final FeatureInfoData component2() {
        return this.data;
    }

    @Nullable
    public final FeatureInfoTmpData component3() {
        return this.tmpData;
    }

    @NotNull
    public final ArcherDeviceFeatureBean copy(@Nullable Integer num, @Nullable FeatureInfoData featureInfoData, @Nullable FeatureInfoTmpData featureInfoTmpData) {
        return new ArcherDeviceFeatureBean(num, featureInfoData, featureInfoTmpData);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ArcherDeviceFeatureBean)) {
            return false;
        }
        ArcherDeviceFeatureBean archerDeviceFeatureBean = (ArcherDeviceFeatureBean) obj;
        return f0.g(this.version, archerDeviceFeatureBean.version) && f0.g(this.data, archerDeviceFeatureBean.data) && f0.g(this.tmpData, archerDeviceFeatureBean.tmpData);
    }

    @Nullable
    public final FeatureInfoData getData() {
        return this.data;
    }

    @Nullable
    public final FeatureInfoTmpData getTmpData() {
        return this.tmpData;
    }

    @Nullable
    public final Integer getVersion() {
        return this.version;
    }

    public int hashCode() {
        Integer num = this.version;
        int i10 = 0;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        FeatureInfoData featureInfoData = this.data;
        int hashCode2 = (hashCode + (featureInfoData == null ? 0 : featureInfoData.hashCode())) * 31;
        FeatureInfoTmpData featureInfoTmpData = this.tmpData;
        if (featureInfoTmpData != null) {
            i10 = featureInfoTmpData.hashCode();
        }
        return hashCode2 + i10;
    }

    @NotNull
    public String toString() {
        return "ArcherDeviceFeatureBean(version=" + this.version + ", data=" + this.data + ", tmpData=" + this.tmpData + ')';
    }
}
