package com.tplink.apps.network.cloud.basic.repo.device.bo;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B+\b\u0007\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0006HÆ\u0003J-\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/tplink/apps/network/cloud/basic/repo/device/bo/IspDeviceFeatureTmpDataBean;", "", "operationMode", "", "meshMode", "componentNego", "Lcom/tplink/apps/network/cloud/basic/repo/device/bo/IspFeatureComponentNego;", "(Ljava/lang/String;Ljava/lang/String;Lcom/tplink/apps/network/cloud/basic/repo/device/bo/IspFeatureComponentNego;)V", "getComponentNego", "()Lcom/tplink/apps/network/cloud/basic/repo/device/bo/IspFeatureComponentNego;", "getMeshMode", "()Ljava/lang/String;", "getOperationMode", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "cloud_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class IspDeviceFeatureTmpDataBean {
    @SerializedName("component_nego")
    @Nullable
    private final IspFeatureComponentNego componentNego;
    @SerializedName("mesh_mode")
    @Nullable
    private final String meshMode;
    @SerializedName("operation_mode")
    @Nullable
    private final String operationMode;

    @JvmOverloads
    public IspDeviceFeatureTmpDataBean() {
        this((String) null, (String) null, (IspFeatureComponentNego) null, 7, (u) null);
    }

    @JvmOverloads
    public IspDeviceFeatureTmpDataBean(@Nullable String str) {
        this(str, (String) null, (IspFeatureComponentNego) null, 6, (u) null);
    }

    @JvmOverloads
    public IspDeviceFeatureTmpDataBean(@Nullable String str, @Nullable String str2) {
        this(str, str2, (IspFeatureComponentNego) null, 4, (u) null);
    }

    @JvmOverloads
    public IspDeviceFeatureTmpDataBean(@Nullable String str, @Nullable String str2, @Nullable IspFeatureComponentNego ispFeatureComponentNego) {
        this.operationMode = str;
        this.meshMode = str2;
        this.componentNego = ispFeatureComponentNego;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ IspDeviceFeatureTmpDataBean(String str, String str2, IspFeatureComponentNego ispFeatureComponentNego, int i10, u uVar) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : ispFeatureComponentNego);
    }

    public static /* synthetic */ IspDeviceFeatureTmpDataBean copy$default(IspDeviceFeatureTmpDataBean ispDeviceFeatureTmpDataBean, String str, String str2, IspFeatureComponentNego ispFeatureComponentNego, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = ispDeviceFeatureTmpDataBean.operationMode;
        }
        if ((i10 & 2) != 0) {
            str2 = ispDeviceFeatureTmpDataBean.meshMode;
        }
        if ((i10 & 4) != 0) {
            ispFeatureComponentNego = ispDeviceFeatureTmpDataBean.componentNego;
        }
        return ispDeviceFeatureTmpDataBean.copy(str, str2, ispFeatureComponentNego);
    }

    @Nullable
    public final String component1() {
        return this.operationMode;
    }

    @Nullable
    public final String component2() {
        return this.meshMode;
    }

    @Nullable
    public final IspFeatureComponentNego component3() {
        return this.componentNego;
    }

    @NotNull
    public final IspDeviceFeatureTmpDataBean copy(@Nullable String str, @Nullable String str2, @Nullable IspFeatureComponentNego ispFeatureComponentNego) {
        return new IspDeviceFeatureTmpDataBean(str, str2, ispFeatureComponentNego);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IspDeviceFeatureTmpDataBean)) {
            return false;
        }
        IspDeviceFeatureTmpDataBean ispDeviceFeatureTmpDataBean = (IspDeviceFeatureTmpDataBean) obj;
        return f0.g(this.operationMode, ispDeviceFeatureTmpDataBean.operationMode) && f0.g(this.meshMode, ispDeviceFeatureTmpDataBean.meshMode) && f0.g(this.componentNego, ispDeviceFeatureTmpDataBean.componentNego);
    }

    @Nullable
    public final IspFeatureComponentNego getComponentNego() {
        return this.componentNego;
    }

    @Nullable
    public final String getMeshMode() {
        return this.meshMode;
    }

    @Nullable
    public final String getOperationMode() {
        return this.operationMode;
    }

    public int hashCode() {
        String str = this.operationMode;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.meshMode;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        IspFeatureComponentNego ispFeatureComponentNego = this.componentNego;
        if (ispFeatureComponentNego != null) {
            i10 = ispFeatureComponentNego.hashCode();
        }
        return hashCode2 + i10;
    }

    @NotNull
    public String toString() {
        return "IspDeviceFeatureTmpDataBean(operationMode=" + this.operationMode + ", meshMode=" + this.meshMode + ", componentNego=" + this.componentNego + ')';
    }
}
