package com.tplink.tpm5.component.more.vpn.repository.bo.params;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/repository/bo/params/VPNServerClientDisconnectParams;", "", "type", "", "connectedId", "(Ljava/lang/String;Ljava/lang/String;)V", "getConnectedId", "()Ljava/lang/String;", "getType", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class VPNServerClientDisconnectParams {
    @SerializedName("conn_id")
    @NotNull
    private final String connectedId;
    @NotNull
    private final String type;

    public VPNServerClientDisconnectParams(@NotNull String str, @NotNull String str2) {
        f0.p(str, "type");
        f0.p(str2, "connectedId");
        this.type = str;
        this.connectedId = str2;
    }

    public static /* synthetic */ VPNServerClientDisconnectParams copy$default(VPNServerClientDisconnectParams vPNServerClientDisconnectParams, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = vPNServerClientDisconnectParams.type;
        }
        if ((i10 & 2) != 0) {
            str2 = vPNServerClientDisconnectParams.connectedId;
        }
        return vPNServerClientDisconnectParams.copy(str, str2);
    }

    @NotNull
    public final String component1() {
        return this.type;
    }

    @NotNull
    public final String component2() {
        return this.connectedId;
    }

    @NotNull
    public final VPNServerClientDisconnectParams copy(@NotNull String str, @NotNull String str2) {
        f0.p(str, "type");
        f0.p(str2, "connectedId");
        return new VPNServerClientDisconnectParams(str, str2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VPNServerClientDisconnectParams)) {
            return false;
        }
        VPNServerClientDisconnectParams vPNServerClientDisconnectParams = (VPNServerClientDisconnectParams) obj;
        return f0.g(this.type, vPNServerClientDisconnectParams.type) && f0.g(this.connectedId, vPNServerClientDisconnectParams.connectedId);
    }

    @NotNull
    public final String getConnectedId() {
        return this.connectedId;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        return (this.type.hashCode() * 31) + this.connectedId.hashCode();
    }

    @NotNull
    public String toString() {
        return "VPNServerClientDisconnectParams(type=" + this.type + ", connectedId=" + this.connectedId + ')';
    }
}
