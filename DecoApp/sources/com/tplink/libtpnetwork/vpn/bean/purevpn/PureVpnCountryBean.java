package com.tplink.libtpnetwork.vpn.bean.purevpn;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J-\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/tplink/libtpnetwork/vpn/bean/purevpn/PureVpnCountryBean;", "", "name", "", "isoCode", "protocols", "", "Lcom/tplink/libtpnetwork/vpn/bean/purevpn/PureVpnProtocolBean;", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getIsoCode", "()Ljava/lang/String;", "getName", "getProtocols", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "libtpnetwork_distRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class PureVpnCountryBean {
    @SerializedName("iso_code")
    @NotNull
    private final String isoCode;
    @NotNull
    private final String name;
    @NotNull
    private final List<PureVpnProtocolBean> protocols;

    public PureVpnCountryBean(@NotNull String str, @NotNull String str2, @NotNull List<PureVpnProtocolBean> list) {
        f0.p(str, "name");
        f0.p(str2, "isoCode");
        f0.p(list, "protocols");
        this.name = str;
        this.isoCode = str2;
        this.protocols = list;
    }

    public static /* synthetic */ PureVpnCountryBean copy$default(PureVpnCountryBean pureVpnCountryBean, String str, String str2, List<PureVpnProtocolBean> list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = pureVpnCountryBean.name;
        }
        if ((i10 & 2) != 0) {
            str2 = pureVpnCountryBean.isoCode;
        }
        if ((i10 & 4) != 0) {
            list = pureVpnCountryBean.protocols;
        }
        return pureVpnCountryBean.copy(str, str2, list);
    }

    @NotNull
    public final String component1() {
        return this.name;
    }

    @NotNull
    public final String component2() {
        return this.isoCode;
    }

    @NotNull
    public final List<PureVpnProtocolBean> component3() {
        return this.protocols;
    }

    @NotNull
    public final PureVpnCountryBean copy(@NotNull String str, @NotNull String str2, @NotNull List<PureVpnProtocolBean> list) {
        f0.p(str, "name");
        f0.p(str2, "isoCode");
        f0.p(list, "protocols");
        return new PureVpnCountryBean(str, str2, list);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PureVpnCountryBean)) {
            return false;
        }
        PureVpnCountryBean pureVpnCountryBean = (PureVpnCountryBean) obj;
        return f0.g(this.name, pureVpnCountryBean.name) && f0.g(this.isoCode, pureVpnCountryBean.isoCode) && f0.g(this.protocols, pureVpnCountryBean.protocols);
    }

    @NotNull
    public final String getIsoCode() {
        return this.isoCode;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final List<PureVpnProtocolBean> getProtocols() {
        return this.protocols;
    }

    public int hashCode() {
        return (((this.name.hashCode() * 31) + this.isoCode.hashCode()) * 31) + this.protocols.hashCode();
    }

    @NotNull
    public String toString() {
        return "PureVpnCountryBean(name=" + this.name + ", isoCode=" + this.isoCode + ", protocols=" + this.protocols + ')';
    }
}
