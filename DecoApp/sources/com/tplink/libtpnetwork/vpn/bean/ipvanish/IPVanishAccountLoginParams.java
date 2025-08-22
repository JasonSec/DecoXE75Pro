package com.tplink.libtpnetwork.vpn.bean.ipvanish;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.analysis.bean.CaptivePortalAnalysisBean;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/tplink/libtpnetwork/vpn/bean/ipvanish/IPVanishAccountLoginParams;", "", "apiKey", "", "username", "password", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getApiKey", "()Ljava/lang/String;", "getPassword", "getUsername", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "libtpnetwork_distRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class IPVanishAccountLoginParams {
    @SerializedName("api_key")
    @NotNull
    private final String apiKey;
    @NotNull
    private final String password;
    @NotNull
    private final String username;

    public IPVanishAccountLoginParams(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        f0.p(str, "apiKey");
        f0.p(str2, "username");
        f0.p(str3, CaptivePortalAnalysisBean.AuthenticationType.PASSWORD);
        this.apiKey = str;
        this.username = str2;
        this.password = str3;
    }

    public static /* synthetic */ IPVanishAccountLoginParams copy$default(IPVanishAccountLoginParams iPVanishAccountLoginParams, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = iPVanishAccountLoginParams.apiKey;
        }
        if ((i10 & 2) != 0) {
            str2 = iPVanishAccountLoginParams.username;
        }
        if ((i10 & 4) != 0) {
            str3 = iPVanishAccountLoginParams.password;
        }
        return iPVanishAccountLoginParams.copy(str, str2, str3);
    }

    @NotNull
    public final String component1() {
        return this.apiKey;
    }

    @NotNull
    public final String component2() {
        return this.username;
    }

    @NotNull
    public final String component3() {
        return this.password;
    }

    @NotNull
    public final IPVanishAccountLoginParams copy(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        f0.p(str, "apiKey");
        f0.p(str2, "username");
        f0.p(str3, CaptivePortalAnalysisBean.AuthenticationType.PASSWORD);
        return new IPVanishAccountLoginParams(str, str2, str3);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IPVanishAccountLoginParams)) {
            return false;
        }
        IPVanishAccountLoginParams iPVanishAccountLoginParams = (IPVanishAccountLoginParams) obj;
        return f0.g(this.apiKey, iPVanishAccountLoginParams.apiKey) && f0.g(this.username, iPVanishAccountLoginParams.username) && f0.g(this.password, iPVanishAccountLoginParams.password);
    }

    @NotNull
    public final String getApiKey() {
        return this.apiKey;
    }

    @NotNull
    public final String getPassword() {
        return this.password;
    }

    @NotNull
    public final String getUsername() {
        return this.username;
    }

    public int hashCode() {
        return (((this.apiKey.hashCode() * 31) + this.username.hashCode()) * 31) + this.password.hashCode();
    }

    @NotNull
    public String toString() {
        return "IPVanishAccountLoginParams(apiKey=" + this.apiKey + ", username=" + this.username + ", password=" + this.password + ')';
    }
}
