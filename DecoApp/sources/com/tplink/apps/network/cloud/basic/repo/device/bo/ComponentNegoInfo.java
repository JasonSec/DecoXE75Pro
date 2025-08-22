package com.tplink.apps.network.cloud.basic.repo.device.bo;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B+\b\u0007\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006J\u0011\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\f\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u001e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/tplink/apps/network/cloud/basic/repo/device/bo/ComponentNegoInfo;", "", "ownerList", "", "Lcom/tplink/apps/network/cloud/basic/repo/device/bo/ComponentBean;", "userList", "(Ljava/util/List;Ljava/util/List;)V", "getOwnerList", "()Ljava/util/List;", "getUserList", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "cloud_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ComponentNegoInfo {
    @SerializedName("owner")
    @Nullable
    private final List<ComponentBean> ownerList;
    @SerializedName("user")
    @Nullable
    private final List<ComponentBean> userList;

    @JvmOverloads
    public ComponentNegoInfo() {
        this((List) null, (List) null, 3, (u) null);
    }

    @JvmOverloads
    public ComponentNegoInfo(@Nullable List<ComponentBean> list) {
        this(list, (List) null, 2, (u) null);
    }

    @JvmOverloads
    public ComponentNegoInfo(@Nullable List<ComponentBean> list, @Nullable List<ComponentBean> list2) {
        this.ownerList = list;
        this.userList = list2;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ComponentNegoInfo(List list, List list2, int i10, u uVar) {
        this((i10 & 1) != 0 ? null : list, (i10 & 2) != 0 ? null : list2);
    }

    public static /* synthetic */ ComponentNegoInfo copy$default(ComponentNegoInfo componentNegoInfo, List<ComponentBean> list, List<ComponentBean> list2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = componentNegoInfo.ownerList;
        }
        if ((i10 & 2) != 0) {
            list2 = componentNegoInfo.userList;
        }
        return componentNegoInfo.copy(list, list2);
    }

    @Nullable
    public final List<ComponentBean> component1() {
        return this.ownerList;
    }

    @Nullable
    public final List<ComponentBean> component2() {
        return this.userList;
    }

    @NotNull
    public final ComponentNegoInfo copy(@Nullable List<ComponentBean> list, @Nullable List<ComponentBean> list2) {
        return new ComponentNegoInfo(list, list2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ComponentNegoInfo)) {
            return false;
        }
        ComponentNegoInfo componentNegoInfo = (ComponentNegoInfo) obj;
        return f0.g(this.ownerList, componentNegoInfo.ownerList) && f0.g(this.userList, componentNegoInfo.userList);
    }

    @Nullable
    public final List<ComponentBean> getOwnerList() {
        return this.ownerList;
    }

    @Nullable
    public final List<ComponentBean> getUserList() {
        return this.userList;
    }

    public int hashCode() {
        List<ComponentBean> list = this.ownerList;
        int i10 = 0;
        int hashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<ComponentBean> list2 = this.userList;
        if (list2 != null) {
            i10 = list2.hashCode();
        }
        return hashCode + i10;
    }

    @NotNull
    public String toString() {
        return "ComponentNegoInfo(ownerList=" + this.ownerList + ", userList=" + this.userList + ')';
    }
}
