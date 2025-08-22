package com.tplink.lib.networktoolsbox.ui.port_checker.model;

import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/port_checker/model/PortInfoItem;", "", "type", "Lcom/tplink/lib/networktoolsbox/ui/port_checker/model/PortItemViewType;", "portName", "", "portDesc", "(Lcom/tplink/lib/networktoolsbox/ui/port_checker/model/PortItemViewType;Ljava/lang/String;Ljava/lang/String;)V", "getPortDesc", "()Ljava/lang/String;", "getPortName", "getType", "()Lcom/tplink/lib/networktoolsbox/ui/port_checker/model/PortItemViewType;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class PortInfoItem {
    @NotNull
    private final String portDesc;
    @NotNull
    private final String portName;
    @NotNull
    private final PortItemViewType type;

    public PortInfoItem(@NotNull PortItemViewType portItemViewType, @NotNull String str, @NotNull String str2) {
        f0.p(portItemViewType, "type");
        f0.p(str, "portName");
        f0.p(str2, "portDesc");
        this.type = portItemViewType;
        this.portName = str;
        this.portDesc = str2;
    }

    public static /* synthetic */ PortInfoItem copy$default(PortInfoItem portInfoItem, PortItemViewType portItemViewType, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            portItemViewType = portInfoItem.type;
        }
        if ((i10 & 2) != 0) {
            str = portInfoItem.portName;
        }
        if ((i10 & 4) != 0) {
            str2 = portInfoItem.portDesc;
        }
        return portInfoItem.copy(portItemViewType, str, str2);
    }

    @NotNull
    public final PortItemViewType component1() {
        return this.type;
    }

    @NotNull
    public final String component2() {
        return this.portName;
    }

    @NotNull
    public final String component3() {
        return this.portDesc;
    }

    @NotNull
    public final PortInfoItem copy(@NotNull PortItemViewType portItemViewType, @NotNull String str, @NotNull String str2) {
        f0.p(portItemViewType, "type");
        f0.p(str, "portName");
        f0.p(str2, "portDesc");
        return new PortInfoItem(portItemViewType, str, str2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PortInfoItem)) {
            return false;
        }
        PortInfoItem portInfoItem = (PortInfoItem) obj;
        return this.type == portInfoItem.type && f0.g(this.portName, portInfoItem.portName) && f0.g(this.portDesc, portInfoItem.portDesc);
    }

    @NotNull
    public final String getPortDesc() {
        return this.portDesc;
    }

    @NotNull
    public final String getPortName() {
        return this.portName;
    }

    @NotNull
    public final PortItemViewType getType() {
        return this.type;
    }

    public int hashCode() {
        return (((this.type.hashCode() * 31) + this.portName.hashCode()) * 31) + this.portDesc.hashCode();
    }

    @NotNull
    public String toString() {
        return "PortInfoItem(type=" + this.type + ", portName=" + this.portName + ", portDesc=" + this.portDesc + ')';
    }
}
