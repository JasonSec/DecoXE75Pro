package com.tplink.libtpnetwork.vpn.bean.ipvanish;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u001b\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0002\u0010\u0006J\u000f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0004HÆ\u0003J#\u0010\r\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0004HÖ\u0001R\u0016\u0010\u0005\u001a\u00020\u00048\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/tplink/libtpnetwork/vpn/bean/ipvanish/IPVanishWireGuardConfigInterfaceBean;", "", "dns", "", "", "address", "(Ljava/util/List;Ljava/lang/String;)V", "getAddress", "()Ljava/lang/String;", "getDns", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "libtpnetwork_distRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class IPVanishWireGuardConfigInterfaceBean {
    @SerializedName("Address")
    @NotNull
    private final String address;
    @SerializedName("DNS")
    @NotNull
    private final List<String> dns;

    public IPVanishWireGuardConfigInterfaceBean(@NotNull List<String> list, @NotNull String str) {
        f0.p(list, "dns");
        f0.p(str, "address");
        this.dns = list;
        this.address = str;
    }

    public static /* synthetic */ IPVanishWireGuardConfigInterfaceBean copy$default(IPVanishWireGuardConfigInterfaceBean iPVanishWireGuardConfigInterfaceBean, List<String> list, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = iPVanishWireGuardConfigInterfaceBean.dns;
        }
        if ((i10 & 2) != 0) {
            str = iPVanishWireGuardConfigInterfaceBean.address;
        }
        return iPVanishWireGuardConfigInterfaceBean.copy(list, str);
    }

    @NotNull
    public final List<String> component1() {
        return this.dns;
    }

    @NotNull
    public final String component2() {
        return this.address;
    }

    @NotNull
    public final IPVanishWireGuardConfigInterfaceBean copy(@NotNull List<String> list, @NotNull String str) {
        f0.p(list, "dns");
        f0.p(str, "address");
        return new IPVanishWireGuardConfigInterfaceBean(list, str);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IPVanishWireGuardConfigInterfaceBean)) {
            return false;
        }
        IPVanishWireGuardConfigInterfaceBean iPVanishWireGuardConfigInterfaceBean = (IPVanishWireGuardConfigInterfaceBean) obj;
        return f0.g(this.dns, iPVanishWireGuardConfigInterfaceBean.dns) && f0.g(this.address, iPVanishWireGuardConfigInterfaceBean.address);
    }

    @NotNull
    public final String getAddress() {
        return this.address;
    }

    @NotNull
    public final List<String> getDns() {
        return this.dns;
    }

    public int hashCode() {
        return (this.dns.hashCode() * 31) + this.address.hashCode();
    }

    @NotNull
    public String toString() {
        return "IPVanishWireGuardConfigInterfaceBean(dns=" + this.dns + ", address=" + this.address + ')';
    }
}
