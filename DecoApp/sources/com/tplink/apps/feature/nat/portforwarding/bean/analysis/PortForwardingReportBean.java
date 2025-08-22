package com.tplink.apps.feature.nat.portforwarding.bean.analysis;

import com.google.gson.annotations.SerializedName;
import com.tplink.apps.data.nat.portforwarding.model.PortForwardingInfo;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B/\u0012\u001c\b\u0002\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u001d\u0010\u0012\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u0005HÆ\u0003J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u000eJ8\u0010\u0014\u001a\u00020\u00002\u001c\b\u0002\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R2\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u00058\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\"\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u0010\u0011\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/tplink/apps/feature/nat/portforwarding/bean/analysis/PortForwardingReportBean;", "", "portForwardingList", "Ljava/util/ArrayList;", "Lcom/tplink/apps/data/nat/portforwarding/model/PortForwardingInfo;", "Lkotlin/collections/ArrayList;", "portForwardingListCount", "", "(Ljava/util/ArrayList;Ljava/lang/Integer;)V", "getPortForwardingList", "()Ljava/util/ArrayList;", "setPortForwardingList", "(Ljava/util/ArrayList;)V", "getPortForwardingListCount", "()Ljava/lang/Integer;", "setPortForwardingListCount", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "component1", "component2", "copy", "(Ljava/util/ArrayList;Ljava/lang/Integer;)Lcom/tplink/apps/feature/nat/portforwarding/bean/analysis/PortForwardingReportBean;", "equals", "", "other", "hashCode", "toString", "", "nat_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class PortForwardingReportBean {
    @SerializedName("port_forwarding_list")
    @Nullable
    private ArrayList<PortForwardingInfo> portForwardingList;
    @SerializedName("port_forwarding_list_count")
    @Nullable
    private Integer portForwardingListCount;

    public PortForwardingReportBean() {
        this((ArrayList) null, (Integer) null, 3, (u) null);
    }

    public PortForwardingReportBean(@Nullable ArrayList<PortForwardingInfo> arrayList, @Nullable Integer num) {
        this.portForwardingList = arrayList;
        this.portForwardingListCount = num;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ PortForwardingReportBean(ArrayList arrayList, Integer num, int i10, u uVar) {
        this((i10 & 1) != 0 ? null : arrayList, (i10 & 2) != 0 ? null : num);
    }

    public static /* synthetic */ PortForwardingReportBean copy$default(PortForwardingReportBean portForwardingReportBean, ArrayList<PortForwardingInfo> arrayList, Integer num, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            arrayList = portForwardingReportBean.portForwardingList;
        }
        if ((i10 & 2) != 0) {
            num = portForwardingReportBean.portForwardingListCount;
        }
        return portForwardingReportBean.copy(arrayList, num);
    }

    @Nullable
    public final ArrayList<PortForwardingInfo> component1() {
        return this.portForwardingList;
    }

    @Nullable
    public final Integer component2() {
        return this.portForwardingListCount;
    }

    @NotNull
    public final PortForwardingReportBean copy(@Nullable ArrayList<PortForwardingInfo> arrayList, @Nullable Integer num) {
        return new PortForwardingReportBean(arrayList, num);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PortForwardingReportBean)) {
            return false;
        }
        PortForwardingReportBean portForwardingReportBean = (PortForwardingReportBean) obj;
        return f0.g(this.portForwardingList, portForwardingReportBean.portForwardingList) && f0.g(this.portForwardingListCount, portForwardingReportBean.portForwardingListCount);
    }

    @Nullable
    public final ArrayList<PortForwardingInfo> getPortForwardingList() {
        return this.portForwardingList;
    }

    @Nullable
    public final Integer getPortForwardingListCount() {
        return this.portForwardingListCount;
    }

    public int hashCode() {
        ArrayList<PortForwardingInfo> arrayList = this.portForwardingList;
        int i10 = 0;
        int hashCode = (arrayList == null ? 0 : arrayList.hashCode()) * 31;
        Integer num = this.portForwardingListCount;
        if (num != null) {
            i10 = num.hashCode();
        }
        return hashCode + i10;
    }

    public final void setPortForwardingList(@Nullable ArrayList<PortForwardingInfo> arrayList) {
        this.portForwardingList = arrayList;
    }

    public final void setPortForwardingListCount(@Nullable Integer num) {
        this.portForwardingListCount = num;
    }

    @NotNull
    public String toString() {
        return "PortForwardingReportBean(portForwardingList=" + this.portForwardingList + ", portForwardingListCount=" + this.portForwardingListCount + ')';
    }
}
