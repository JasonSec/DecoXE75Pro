package com.tplink.apps.network.cloud.basic.repo.device.bo;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B+\b\u0007\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J2\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000e¨\u0006\u001b"}, d2 = {"Lcom/tplink/apps/network/cloud/basic/repo/device/bo/IspDeviceFeatureBean;", "", "version", "", "ispDeviceFeatureDataBean", "Lcom/tplink/apps/network/cloud/basic/repo/device/bo/IspDeviceFeatureDataBean;", "ispDeviceFeatureTmpDataBean", "Lcom/tplink/apps/network/cloud/basic/repo/device/bo/IspDeviceFeatureTmpDataBean;", "(Ljava/lang/Integer;Lcom/tplink/apps/network/cloud/basic/repo/device/bo/IspDeviceFeatureDataBean;Lcom/tplink/apps/network/cloud/basic/repo/device/bo/IspDeviceFeatureTmpDataBean;)V", "getIspDeviceFeatureDataBean", "()Lcom/tplink/apps/network/cloud/basic/repo/device/bo/IspDeviceFeatureDataBean;", "getIspDeviceFeatureTmpDataBean", "()Lcom/tplink/apps/network/cloud/basic/repo/device/bo/IspDeviceFeatureTmpDataBean;", "getVersion", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "copy", "(Ljava/lang/Integer;Lcom/tplink/apps/network/cloud/basic/repo/device/bo/IspDeviceFeatureDataBean;Lcom/tplink/apps/network/cloud/basic/repo/device/bo/IspDeviceFeatureTmpDataBean;)Lcom/tplink/apps/network/cloud/basic/repo/device/bo/IspDeviceFeatureBean;", "equals", "", "other", "hashCode", "toString", "", "cloud_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class IspDeviceFeatureBean {
    @SerializedName("data")
    @Nullable
    private final IspDeviceFeatureDataBean ispDeviceFeatureDataBean;
    @SerializedName("tmp_data")
    @Nullable
    private final IspDeviceFeatureTmpDataBean ispDeviceFeatureTmpDataBean;
    @Nullable
    private final Integer version;

    @JvmOverloads
    public IspDeviceFeatureBean() {
        this((Integer) null, (IspDeviceFeatureDataBean) null, (IspDeviceFeatureTmpDataBean) null, 7, (u) null);
    }

    @JvmOverloads
    public IspDeviceFeatureBean(@Nullable Integer num) {
        this(num, (IspDeviceFeatureDataBean) null, (IspDeviceFeatureTmpDataBean) null, 6, (u) null);
    }

    @JvmOverloads
    public IspDeviceFeatureBean(@Nullable Integer num, @Nullable IspDeviceFeatureDataBean ispDeviceFeatureDataBean2) {
        this(num, ispDeviceFeatureDataBean2, (IspDeviceFeatureTmpDataBean) null, 4, (u) null);
    }

    @JvmOverloads
    public IspDeviceFeatureBean(@Nullable Integer num, @Nullable IspDeviceFeatureDataBean ispDeviceFeatureDataBean2, @Nullable IspDeviceFeatureTmpDataBean ispDeviceFeatureTmpDataBean2) {
        this.version = num;
        this.ispDeviceFeatureDataBean = ispDeviceFeatureDataBean2;
        this.ispDeviceFeatureTmpDataBean = ispDeviceFeatureTmpDataBean2;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ IspDeviceFeatureBean(Integer num, IspDeviceFeatureDataBean ispDeviceFeatureDataBean2, IspDeviceFeatureTmpDataBean ispDeviceFeatureTmpDataBean2, int i10, u uVar) {
        this((i10 & 1) != 0 ? null : num, (i10 & 2) != 0 ? null : ispDeviceFeatureDataBean2, (i10 & 4) != 0 ? null : ispDeviceFeatureTmpDataBean2);
    }

    public static /* synthetic */ IspDeviceFeatureBean copy$default(IspDeviceFeatureBean ispDeviceFeatureBean, Integer num, IspDeviceFeatureDataBean ispDeviceFeatureDataBean2, IspDeviceFeatureTmpDataBean ispDeviceFeatureTmpDataBean2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = ispDeviceFeatureBean.version;
        }
        if ((i10 & 2) != 0) {
            ispDeviceFeatureDataBean2 = ispDeviceFeatureBean.ispDeviceFeatureDataBean;
        }
        if ((i10 & 4) != 0) {
            ispDeviceFeatureTmpDataBean2 = ispDeviceFeatureBean.ispDeviceFeatureTmpDataBean;
        }
        return ispDeviceFeatureBean.copy(num, ispDeviceFeatureDataBean2, ispDeviceFeatureTmpDataBean2);
    }

    @Nullable
    public final Integer component1() {
        return this.version;
    }

    @Nullable
    public final IspDeviceFeatureDataBean component2() {
        return this.ispDeviceFeatureDataBean;
    }

    @Nullable
    public final IspDeviceFeatureTmpDataBean component3() {
        return this.ispDeviceFeatureTmpDataBean;
    }

    @NotNull
    public final IspDeviceFeatureBean copy(@Nullable Integer num, @Nullable IspDeviceFeatureDataBean ispDeviceFeatureDataBean2, @Nullable IspDeviceFeatureTmpDataBean ispDeviceFeatureTmpDataBean2) {
        return new IspDeviceFeatureBean(num, ispDeviceFeatureDataBean2, ispDeviceFeatureTmpDataBean2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IspDeviceFeatureBean)) {
            return false;
        }
        IspDeviceFeatureBean ispDeviceFeatureBean = (IspDeviceFeatureBean) obj;
        return f0.g(this.version, ispDeviceFeatureBean.version) && f0.g(this.ispDeviceFeatureDataBean, ispDeviceFeatureBean.ispDeviceFeatureDataBean) && f0.g(this.ispDeviceFeatureTmpDataBean, ispDeviceFeatureBean.ispDeviceFeatureTmpDataBean);
    }

    @Nullable
    public final IspDeviceFeatureDataBean getIspDeviceFeatureDataBean() {
        return this.ispDeviceFeatureDataBean;
    }

    @Nullable
    public final IspDeviceFeatureTmpDataBean getIspDeviceFeatureTmpDataBean() {
        return this.ispDeviceFeatureTmpDataBean;
    }

    @Nullable
    public final Integer getVersion() {
        return this.version;
    }

    public int hashCode() {
        Integer num = this.version;
        int i10 = 0;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        IspDeviceFeatureDataBean ispDeviceFeatureDataBean2 = this.ispDeviceFeatureDataBean;
        int hashCode2 = (hashCode + (ispDeviceFeatureDataBean2 == null ? 0 : ispDeviceFeatureDataBean2.hashCode())) * 31;
        IspDeviceFeatureTmpDataBean ispDeviceFeatureTmpDataBean2 = this.ispDeviceFeatureTmpDataBean;
        if (ispDeviceFeatureTmpDataBean2 != null) {
            i10 = ispDeviceFeatureTmpDataBean2.hashCode();
        }
        return hashCode2 + i10;
    }

    @NotNull
    public String toString() {
        return "IspDeviceFeatureBean(version=" + this.version + ", ispDeviceFeatureDataBean=" + this.ispDeviceFeatureDataBean + ", ispDeviceFeatureTmpDataBean=" + this.ispDeviceFeatureTmpDataBean + ')';
    }
}
