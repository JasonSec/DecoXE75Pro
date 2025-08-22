package com.tplink.lib.networktoolsbox.ui.port_checker.model;

import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/port_checker/model/PortCheckHistoryItem;", "", "hostName", "", "openPortsStr", "(Ljava/lang/String;Ljava/lang/String;)V", "getHostName", "()Ljava/lang/String;", "getOpenPortsStr", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class PortCheckHistoryItem {
    @NotNull
    private final String hostName;
    @NotNull
    private final String openPortsStr;

    public PortCheckHistoryItem(@NotNull String str, @NotNull String str2) {
        f0.p(str, "hostName");
        f0.p(str2, "openPortsStr");
        this.hostName = str;
        this.openPortsStr = str2;
    }

    public static /* synthetic */ PortCheckHistoryItem copy$default(PortCheckHistoryItem portCheckHistoryItem, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = portCheckHistoryItem.hostName;
        }
        if ((i10 & 2) != 0) {
            str2 = portCheckHistoryItem.openPortsStr;
        }
        return portCheckHistoryItem.copy(str, str2);
    }

    @NotNull
    public final String component1() {
        return this.hostName;
    }

    @NotNull
    public final String component2() {
        return this.openPortsStr;
    }

    @NotNull
    public final PortCheckHistoryItem copy(@NotNull String str, @NotNull String str2) {
        f0.p(str, "hostName");
        f0.p(str2, "openPortsStr");
        return new PortCheckHistoryItem(str, str2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PortCheckHistoryItem)) {
            return false;
        }
        PortCheckHistoryItem portCheckHistoryItem = (PortCheckHistoryItem) obj;
        return f0.g(this.hostName, portCheckHistoryItem.hostName) && f0.g(this.openPortsStr, portCheckHistoryItem.openPortsStr);
    }

    @NotNull
    public final String getHostName() {
        return this.hostName;
    }

    @NotNull
    public final String getOpenPortsStr() {
        return this.openPortsStr;
    }

    public int hashCode() {
        return (this.hostName.hashCode() * 31) + this.openPortsStr.hashCode();
    }

    @NotNull
    public String toString() {
        return "PortCheckHistoryItem(hostName=" + this.hostName + ", openPortsStr=" + this.openPortsStr + ')';
    }
}
