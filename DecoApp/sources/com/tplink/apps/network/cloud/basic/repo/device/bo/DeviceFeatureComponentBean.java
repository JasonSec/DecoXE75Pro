package com.tplink.apps.network.cloud.basic.repo.device.bo;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0006J\u000f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J)\u0010\f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001c\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/tplink/apps/network/cloud/basic/repo/device/bo/DeviceFeatureComponentBean;", "", "ownerComponentList", "", "Lcom/tplink/apps/network/cloud/basic/repo/device/bo/NegotiationComponentBean;", "userComponentList", "(Ljava/util/List;Ljava/util/List;)V", "getOwnerComponentList", "()Ljava/util/List;", "getUserComponentList", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "cloud_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@Keep
public final class DeviceFeatureComponentBean {
    @SerializedName("owner")
    @NotNull
    private final List<NegotiationComponentBean> ownerComponentList;
    @SerializedName("user")
    @NotNull
    private final List<NegotiationComponentBean> userComponentList;

    @JvmOverloads
    public DeviceFeatureComponentBean() {
        this((List) null, (List) null, 3, (u) null);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DeviceFeatureComponentBean(@NotNull List<NegotiationComponentBean> list) {
        this(list, (List) null, 2, (u) null);
        f0.p(list, "ownerComponentList");
    }

    @JvmOverloads
    public DeviceFeatureComponentBean(@NotNull List<NegotiationComponentBean> list, @NotNull List<NegotiationComponentBean> list2) {
        f0.p(list, "ownerComponentList");
        f0.p(list2, "userComponentList");
        this.ownerComponentList = list;
        this.userComponentList = list2;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ DeviceFeatureComponentBean(List list, List list2, int i10, u uVar) {
        this((i10 & 1) != 0 ? new ArrayList() : list, (i10 & 2) != 0 ? new ArrayList() : list2);
    }

    public static /* synthetic */ DeviceFeatureComponentBean copy$default(DeviceFeatureComponentBean deviceFeatureComponentBean, List<NegotiationComponentBean> list, List<NegotiationComponentBean> list2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = deviceFeatureComponentBean.ownerComponentList;
        }
        if ((i10 & 2) != 0) {
            list2 = deviceFeatureComponentBean.userComponentList;
        }
        return deviceFeatureComponentBean.copy(list, list2);
    }

    @NotNull
    public final List<NegotiationComponentBean> component1() {
        return this.ownerComponentList;
    }

    @NotNull
    public final List<NegotiationComponentBean> component2() {
        return this.userComponentList;
    }

    @NotNull
    public final DeviceFeatureComponentBean copy(@NotNull List<NegotiationComponentBean> list, @NotNull List<NegotiationComponentBean> list2) {
        f0.p(list, "ownerComponentList");
        f0.p(list2, "userComponentList");
        return new DeviceFeatureComponentBean(list, list2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DeviceFeatureComponentBean)) {
            return false;
        }
        DeviceFeatureComponentBean deviceFeatureComponentBean = (DeviceFeatureComponentBean) obj;
        return f0.g(this.ownerComponentList, deviceFeatureComponentBean.ownerComponentList) && f0.g(this.userComponentList, deviceFeatureComponentBean.userComponentList);
    }

    @NotNull
    public final List<NegotiationComponentBean> getOwnerComponentList() {
        return this.ownerComponentList;
    }

    @NotNull
    public final List<NegotiationComponentBean> getUserComponentList() {
        return this.userComponentList;
    }

    public int hashCode() {
        return (this.ownerComponentList.hashCode() * 31) + this.userComponentList.hashCode();
    }

    @NotNull
    public String toString() {
        return "DeviceFeatureComponentBean(ownerComponentList=" + this.ownerComponentList + ", userComponentList=" + this.userComponentList + ')';
    }
}
