package com.tplink.libtpnetwork.vpn.bean.purevpn;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/tplink/libtpnetwork/vpn/bean/purevpn/PureVpnProtocolBean;", "", "number", "", "protocol", "", "dns", "", "Lcom/tplink/libtpnetwork/vpn/bean/purevpn/PureVpnProtocolDnsBean;", "(ILjava/lang/String;Ljava/util/List;)V", "getDns", "()Ljava/util/List;", "getNumber", "()I", "getProtocol", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "libtpnetwork_distRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class PureVpnProtocolBean {
    @NotNull
    private final List<PureVpnProtocolDnsBean> dns;
    private final int number;
    @NotNull
    private final String protocol;

    public PureVpnProtocolBean(int i10, @NotNull String str, @NotNull List<PureVpnProtocolDnsBean> list) {
        f0.p(str, "protocol");
        f0.p(list, "dns");
        this.number = i10;
        this.protocol = str;
        this.dns = list;
    }

    public static /* synthetic */ PureVpnProtocolBean copy$default(PureVpnProtocolBean pureVpnProtocolBean, int i10, String str, List<PureVpnProtocolDnsBean> list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = pureVpnProtocolBean.number;
        }
        if ((i11 & 2) != 0) {
            str = pureVpnProtocolBean.protocol;
        }
        if ((i11 & 4) != 0) {
            list = pureVpnProtocolBean.dns;
        }
        return pureVpnProtocolBean.copy(i10, str, list);
    }

    public final int component1() {
        return this.number;
    }

    @NotNull
    public final String component2() {
        return this.protocol;
    }

    @NotNull
    public final List<PureVpnProtocolDnsBean> component3() {
        return this.dns;
    }

    @NotNull
    public final PureVpnProtocolBean copy(int i10, @NotNull String str, @NotNull List<PureVpnProtocolDnsBean> list) {
        f0.p(str, "protocol");
        f0.p(list, "dns");
        return new PureVpnProtocolBean(i10, str, list);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PureVpnProtocolBean)) {
            return false;
        }
        PureVpnProtocolBean pureVpnProtocolBean = (PureVpnProtocolBean) obj;
        return this.number == pureVpnProtocolBean.number && f0.g(this.protocol, pureVpnProtocolBean.protocol) && f0.g(this.dns, pureVpnProtocolBean.dns);
    }

    @NotNull
    public final List<PureVpnProtocolDnsBean> getDns() {
        return this.dns;
    }

    public final int getNumber() {
        return this.number;
    }

    @NotNull
    public final String getProtocol() {
        return this.protocol;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.number) * 31) + this.protocol.hashCode()) * 31) + this.dns.hashCode();
    }

    @NotNull
    public String toString() {
        return "PureVpnProtocolBean(number=" + this.number + ", protocol=" + this.protocol + ", dns=" + this.dns + ')';
    }
}
