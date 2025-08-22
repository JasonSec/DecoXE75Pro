package com.tplink.tpm5.component.more.vpn.repository.bo.result;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0007\"\u0004\b\u000b\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/repository/bo/result/WireGuardKeyResult;", "", "privateKey", "", "publicKey", "(Ljava/lang/String;Ljava/lang/String;)V", "getPrivateKey", "()Ljava/lang/String;", "setPrivateKey", "(Ljava/lang/String;)V", "getPublicKey", "setPublicKey", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class WireGuardKeyResult {
    @SerializedName("private_key")
    @NotNull
    private String privateKey;
    @SerializedName("public_key")
    @NotNull
    private String publicKey;

    public WireGuardKeyResult(@NotNull String str, @NotNull String str2) {
        f0.p(str, "privateKey");
        f0.p(str2, "publicKey");
        this.privateKey = str;
        this.publicKey = str2;
    }

    public static /* synthetic */ WireGuardKeyResult copy$default(WireGuardKeyResult wireGuardKeyResult, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = wireGuardKeyResult.privateKey;
        }
        if ((i10 & 2) != 0) {
            str2 = wireGuardKeyResult.publicKey;
        }
        return wireGuardKeyResult.copy(str, str2);
    }

    @NotNull
    public final String component1() {
        return this.privateKey;
    }

    @NotNull
    public final String component2() {
        return this.publicKey;
    }

    @NotNull
    public final WireGuardKeyResult copy(@NotNull String str, @NotNull String str2) {
        f0.p(str, "privateKey");
        f0.p(str2, "publicKey");
        return new WireGuardKeyResult(str, str2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WireGuardKeyResult)) {
            return false;
        }
        WireGuardKeyResult wireGuardKeyResult = (WireGuardKeyResult) obj;
        return f0.g(this.privateKey, wireGuardKeyResult.privateKey) && f0.g(this.publicKey, wireGuardKeyResult.publicKey);
    }

    @NotNull
    public final String getPrivateKey() {
        return this.privateKey;
    }

    @NotNull
    public final String getPublicKey() {
        return this.publicKey;
    }

    public int hashCode() {
        return (this.privateKey.hashCode() * 31) + this.publicKey.hashCode();
    }

    public final void setPrivateKey(@NotNull String str) {
        f0.p(str, "<set-?>");
        this.privateKey = str;
    }

    public final void setPublicKey(@NotNull String str) {
        f0.p(str, "<set-?>");
        this.publicKey = str;
    }

    @NotNull
    public String toString() {
        return "WireGuardKeyResult(privateKey=" + this.privateKey + ", publicKey=" + this.publicKey + ')';
    }
}
