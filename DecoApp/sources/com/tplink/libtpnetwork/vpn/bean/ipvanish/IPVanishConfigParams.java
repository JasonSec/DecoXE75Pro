package com.tplink.libtpnetwork.vpn.bean.ipvanish;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/tplink/libtpnetwork/vpn/bean/ipvanish/IPVanishConfigParams;", "", "publicKey", "", "server", "uuid", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPublicKey", "()Ljava/lang/String;", "getServer", "getUuid", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "libtpnetwork_distRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class IPVanishConfigParams {
    @SerializedName("publickey")
    @NotNull
    private final String publicKey;
    @NotNull
    private final String server;
    @SerializedName("UUID")
    @NotNull
    private final String uuid;

    public IPVanishConfigParams(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        f0.p(str, "publicKey");
        f0.p(str2, "server");
        f0.p(str3, "uuid");
        this.publicKey = str;
        this.server = str2;
        this.uuid = str3;
    }

    public static /* synthetic */ IPVanishConfigParams copy$default(IPVanishConfigParams iPVanishConfigParams, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = iPVanishConfigParams.publicKey;
        }
        if ((i10 & 2) != 0) {
            str2 = iPVanishConfigParams.server;
        }
        if ((i10 & 4) != 0) {
            str3 = iPVanishConfigParams.uuid;
        }
        return iPVanishConfigParams.copy(str, str2, str3);
    }

    @NotNull
    public final String component1() {
        return this.publicKey;
    }

    @NotNull
    public final String component2() {
        return this.server;
    }

    @NotNull
    public final String component3() {
        return this.uuid;
    }

    @NotNull
    public final IPVanishConfigParams copy(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        f0.p(str, "publicKey");
        f0.p(str2, "server");
        f0.p(str3, "uuid");
        return new IPVanishConfigParams(str, str2, str3);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IPVanishConfigParams)) {
            return false;
        }
        IPVanishConfigParams iPVanishConfigParams = (IPVanishConfigParams) obj;
        return f0.g(this.publicKey, iPVanishConfigParams.publicKey) && f0.g(this.server, iPVanishConfigParams.server) && f0.g(this.uuid, iPVanishConfigParams.uuid);
    }

    @NotNull
    public final String getPublicKey() {
        return this.publicKey;
    }

    @NotNull
    public final String getServer() {
        return this.server;
    }

    @NotNull
    public final String getUuid() {
        return this.uuid;
    }

    public int hashCode() {
        return (((this.publicKey.hashCode() * 31) + this.server.hashCode()) * 31) + this.uuid.hashCode();
    }

    @NotNull
    public String toString() {
        return "IPVanishConfigParams(publicKey=" + this.publicKey + ", server=" + this.server + ", uuid=" + this.uuid + ')';
    }
}
