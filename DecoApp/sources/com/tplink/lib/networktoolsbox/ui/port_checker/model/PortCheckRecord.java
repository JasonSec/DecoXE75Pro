package com.tplink.lib.networktoolsbox.ui.port_checker.model;

import com.tplink.base.entity.operator.PortScanResult;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0016\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007¢\u0006\u0002\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0019\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0018\b\u0002\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR!\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/port_checker/model/PortCheckRecord;", "", "hostName", "", "openPortList", "Ljava/util/ArrayList;", "Lcom/tplink/base/entity/operator/PortScanResult;", "Lkotlin/collections/ArrayList;", "(Ljava/lang/String;Ljava/util/ArrayList;)V", "getHostName", "()Ljava/lang/String;", "getOpenPortList", "()Ljava/util/ArrayList;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class PortCheckRecord {
    @NotNull
    private final String hostName;
    @NotNull
    private final ArrayList<PortScanResult> openPortList;

    public PortCheckRecord(@NotNull String str, @NotNull ArrayList<PortScanResult> arrayList) {
        f0.p(str, "hostName");
        f0.p(arrayList, "openPortList");
        this.hostName = str;
        this.openPortList = arrayList;
    }

    public static /* synthetic */ PortCheckRecord copy$default(PortCheckRecord portCheckRecord, String str, ArrayList<PortScanResult> arrayList, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = portCheckRecord.hostName;
        }
        if ((i10 & 2) != 0) {
            arrayList = portCheckRecord.openPortList;
        }
        return portCheckRecord.copy(str, arrayList);
    }

    @NotNull
    public final String component1() {
        return this.hostName;
    }

    @NotNull
    public final ArrayList<PortScanResult> component2() {
        return this.openPortList;
    }

    @NotNull
    public final PortCheckRecord copy(@NotNull String str, @NotNull ArrayList<PortScanResult> arrayList) {
        f0.p(str, "hostName");
        f0.p(arrayList, "openPortList");
        return new PortCheckRecord(str, arrayList);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PortCheckRecord)) {
            return false;
        }
        PortCheckRecord portCheckRecord = (PortCheckRecord) obj;
        return f0.g(this.hostName, portCheckRecord.hostName) && f0.g(this.openPortList, portCheckRecord.openPortList);
    }

    @NotNull
    public final String getHostName() {
        return this.hostName;
    }

    @NotNull
    public final ArrayList<PortScanResult> getOpenPortList() {
        return this.openPortList;
    }

    public int hashCode() {
        return (this.hostName.hashCode() * 31) + this.openPortList.hashCode();
    }

    @NotNull
    public String toString() {
        return "PortCheckRecord(hostName=" + this.hostName + ", openPortList=" + this.openPortList + ')';
    }
}
