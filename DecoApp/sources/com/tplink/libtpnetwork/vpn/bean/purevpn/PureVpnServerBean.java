package com.tplink.libtpnetwork.vpn.bean.purevpn;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/tplink/libtpnetwork/vpn/bean/purevpn/PureVpnServerBean;", "", "configuration", "", "wireGuardConfiguration", "(Ljava/lang/String;Ljava/lang/String;)V", "getConfiguration", "()Ljava/lang/String;", "getWireGuardConfiguration", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "libtpnetwork_distRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class PureVpnServerBean {
    @NotNull
    private final String configuration;
    @SerializedName("wireguard_configuration")
    @NotNull
    private final String wireGuardConfiguration;

    public PureVpnServerBean(@NotNull String str, @NotNull String str2) {
        f0.p(str, "configuration");
        f0.p(str2, "wireGuardConfiguration");
        this.configuration = str;
        this.wireGuardConfiguration = str2;
    }

    public static /* synthetic */ PureVpnServerBean copy$default(PureVpnServerBean pureVpnServerBean, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = pureVpnServerBean.configuration;
        }
        if ((i10 & 2) != 0) {
            str2 = pureVpnServerBean.wireGuardConfiguration;
        }
        return pureVpnServerBean.copy(str, str2);
    }

    @NotNull
    public final String component1() {
        return this.configuration;
    }

    @NotNull
    public final String component2() {
        return this.wireGuardConfiguration;
    }

    @NotNull
    public final PureVpnServerBean copy(@NotNull String str, @NotNull String str2) {
        f0.p(str, "configuration");
        f0.p(str2, "wireGuardConfiguration");
        return new PureVpnServerBean(str, str2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PureVpnServerBean)) {
            return false;
        }
        PureVpnServerBean pureVpnServerBean = (PureVpnServerBean) obj;
        return f0.g(this.configuration, pureVpnServerBean.configuration) && f0.g(this.wireGuardConfiguration, pureVpnServerBean.wireGuardConfiguration);
    }

    @NotNull
    public final String getConfiguration() {
        return this.configuration;
    }

    @NotNull
    public final String getWireGuardConfiguration() {
        return this.wireGuardConfiguration;
    }

    public int hashCode() {
        return (this.configuration.hashCode() * 31) + this.wireGuardConfiguration.hashCode();
    }

    @NotNull
    public String toString() {
        return "PureVpnServerBean(configuration=" + this.configuration + ", wireGuardConfiguration=" + this.wireGuardConfiguration + ')';
    }
}
