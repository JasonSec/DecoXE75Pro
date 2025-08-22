package com.tplink.libtpnetwork.vpn.bean.ipvanish;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/tplink/libtpnetwork/vpn/bean/ipvanish/IPVanishAccountLoginResult;", "", "email", "", "accessToken", "(Ljava/lang/String;Ljava/lang/String;)V", "getAccessToken", "()Ljava/lang/String;", "getEmail", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "libtpnetwork_distRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class IPVanishAccountLoginResult {
    @SerializedName("access_token")
    @Nullable
    private final String accessToken;
    @NotNull
    private final String email;

    public IPVanishAccountLoginResult(@NotNull String str, @Nullable String str2) {
        f0.p(str, "email");
        this.email = str;
        this.accessToken = str2;
    }

    public static /* synthetic */ IPVanishAccountLoginResult copy$default(IPVanishAccountLoginResult iPVanishAccountLoginResult, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = iPVanishAccountLoginResult.email;
        }
        if ((i10 & 2) != 0) {
            str2 = iPVanishAccountLoginResult.accessToken;
        }
        return iPVanishAccountLoginResult.copy(str, str2);
    }

    @NotNull
    public final String component1() {
        return this.email;
    }

    @Nullable
    public final String component2() {
        return this.accessToken;
    }

    @NotNull
    public final IPVanishAccountLoginResult copy(@NotNull String str, @Nullable String str2) {
        f0.p(str, "email");
        return new IPVanishAccountLoginResult(str, str2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IPVanishAccountLoginResult)) {
            return false;
        }
        IPVanishAccountLoginResult iPVanishAccountLoginResult = (IPVanishAccountLoginResult) obj;
        return f0.g(this.email, iPVanishAccountLoginResult.email) && f0.g(this.accessToken, iPVanishAccountLoginResult.accessToken);
    }

    @Nullable
    public final String getAccessToken() {
        return this.accessToken;
    }

    @NotNull
    public final String getEmail() {
        return this.email;
    }

    public int hashCode() {
        int hashCode = this.email.hashCode() * 31;
        String str = this.accessToken;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "IPVanishAccountLoginResult(email=" + this.email + ", accessToken=" + this.accessToken + ')';
    }
}
