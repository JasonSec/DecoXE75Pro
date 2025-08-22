package com.tplink.libtpnetwork.vpn.bean.ipvanish;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0002\u0010\u0007J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0004HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0004HÆ\u0003J-\u0010\u0010\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0004HÖ\u0001R\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0005\u001a\u00020\u00048\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0006\u001a\u00020\u00048\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/tplink/libtpnetwork/vpn/bean/ipvanish/IPVanishWireGuardConfigPeerBean;", "", "allowedIps", "", "", "endPoint", "publicKey", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "getAllowedIps", "()Ljava/util/List;", "getEndPoint", "()Ljava/lang/String;", "getPublicKey", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "libtpnetwork_distRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class IPVanishWireGuardConfigPeerBean {
    @SerializedName("AllowedIPs")
    @NotNull
    private final List<String> allowedIps;
    @SerializedName("Endpoint")
    @NotNull
    private final String endPoint;
    @SerializedName("PublicKey")
    @NotNull
    private final String publicKey;

    public IPVanishWireGuardConfigPeerBean(@NotNull List<String> list, @NotNull String str, @NotNull String str2) {
        f0.p(list, "allowedIps");
        f0.p(str, "endPoint");
        f0.p(str2, "publicKey");
        this.allowedIps = list;
        this.endPoint = str;
        this.publicKey = str2;
    }

    public static /* synthetic */ IPVanishWireGuardConfigPeerBean copy$default(IPVanishWireGuardConfigPeerBean iPVanishWireGuardConfigPeerBean, List<String> list, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = iPVanishWireGuardConfigPeerBean.allowedIps;
        }
        if ((i10 & 2) != 0) {
            str = iPVanishWireGuardConfigPeerBean.endPoint;
        }
        if ((i10 & 4) != 0) {
            str2 = iPVanishWireGuardConfigPeerBean.publicKey;
        }
        return iPVanishWireGuardConfigPeerBean.copy(list, str, str2);
    }

    @NotNull
    public final List<String> component1() {
        return this.allowedIps;
    }

    @NotNull
    public final String component2() {
        return this.endPoint;
    }

    @NotNull
    public final String component3() {
        return this.publicKey;
    }

    @NotNull
    public final IPVanishWireGuardConfigPeerBean copy(@NotNull List<String> list, @NotNull String str, @NotNull String str2) {
        f0.p(list, "allowedIps");
        f0.p(str, "endPoint");
        f0.p(str2, "publicKey");
        return new IPVanishWireGuardConfigPeerBean(list, str, str2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IPVanishWireGuardConfigPeerBean)) {
            return false;
        }
        IPVanishWireGuardConfigPeerBean iPVanishWireGuardConfigPeerBean = (IPVanishWireGuardConfigPeerBean) obj;
        return f0.g(this.allowedIps, iPVanishWireGuardConfigPeerBean.allowedIps) && f0.g(this.endPoint, iPVanishWireGuardConfigPeerBean.endPoint) && f0.g(this.publicKey, iPVanishWireGuardConfigPeerBean.publicKey);
    }

    @NotNull
    public final List<String> getAllowedIps() {
        return this.allowedIps;
    }

    @NotNull
    public final String getEndPoint() {
        return this.endPoint;
    }

    @NotNull
    public final String getPublicKey() {
        return this.publicKey;
    }

    public int hashCode() {
        return (((this.allowedIps.hashCode() * 31) + this.endPoint.hashCode()) * 31) + this.publicKey.hashCode();
    }

    @NotNull
    public String toString() {
        return "IPVanishWireGuardConfigPeerBean(allowedIps=" + this.allowedIps + ", endPoint=" + this.endPoint + ", publicKey=" + this.publicKey + ')';
    }
}
