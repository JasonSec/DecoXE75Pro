package com.tplink.libtpnetwork.vpn.bean.purevpn;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.analysis.bean.CaptivePortalAnalysisBean;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\tJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003JK\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R \u0010\b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR \u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000bR \u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000b\"\u0004\b\u0012\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000b¨\u0006\""}, d2 = {"Lcom/tplink/libtpnetwork/vpn/bean/purevpn/PureVpnServerParams;", "", "uuid", "", "username", "password", "countrySlug", "protocolSlug1", "clientPublicKey", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getClientPublicKey", "()Ljava/lang/String;", "setClientPublicKey", "(Ljava/lang/String;)V", "getCountrySlug", "setCountrySlug", "getPassword", "getProtocolSlug1", "setProtocolSlug1", "getUsername", "getUuid", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "libtpnetwork_distRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class PureVpnServerParams {
    @SerializedName("client_public_key")
    @Nullable
    private String clientPublicKey;
    @SerializedName("country_slug")
    @Nullable
    private String countrySlug;
    @NotNull
    private final String password;
    @SerializedName("protocol_slug1")
    @Nullable
    private String protocolSlug1;
    @NotNull
    private final String username;
    @NotNull
    private final String uuid;

    public PureVpnServerParams(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6) {
        f0.p(str, "uuid");
        f0.p(str2, "username");
        f0.p(str3, CaptivePortalAnalysisBean.AuthenticationType.PASSWORD);
        this.uuid = str;
        this.username = str2;
        this.password = str3;
        this.countrySlug = str4;
        this.protocolSlug1 = str5;
        this.clientPublicKey = str6;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ PureVpnServerParams(String str, String str2, String str3, String str4, String str5, String str6, int i10, u uVar) {
        this(str, str2, str3, (i10 & 8) != 0 ? "" : str4, (i10 & 16) != 0 ? "" : str5, (i10 & 32) != 0 ? "" : str6);
    }

    public static /* synthetic */ PureVpnServerParams copy$default(PureVpnServerParams pureVpnServerParams, String str, String str2, String str3, String str4, String str5, String str6, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = pureVpnServerParams.uuid;
        }
        if ((i10 & 2) != 0) {
            str2 = pureVpnServerParams.username;
        }
        String str7 = str2;
        if ((i10 & 4) != 0) {
            str3 = pureVpnServerParams.password;
        }
        String str8 = str3;
        if ((i10 & 8) != 0) {
            str4 = pureVpnServerParams.countrySlug;
        }
        String str9 = str4;
        if ((i10 & 16) != 0) {
            str5 = pureVpnServerParams.protocolSlug1;
        }
        String str10 = str5;
        if ((i10 & 32) != 0) {
            str6 = pureVpnServerParams.clientPublicKey;
        }
        return pureVpnServerParams.copy(str, str7, str8, str9, str10, str6);
    }

    @NotNull
    public final String component1() {
        return this.uuid;
    }

    @NotNull
    public final String component2() {
        return this.username;
    }

    @NotNull
    public final String component3() {
        return this.password;
    }

    @Nullable
    public final String component4() {
        return this.countrySlug;
    }

    @Nullable
    public final String component5() {
        return this.protocolSlug1;
    }

    @Nullable
    public final String component6() {
        return this.clientPublicKey;
    }

    @NotNull
    public final PureVpnServerParams copy(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6) {
        f0.p(str, "uuid");
        f0.p(str2, "username");
        f0.p(str3, CaptivePortalAnalysisBean.AuthenticationType.PASSWORD);
        return new PureVpnServerParams(str, str2, str3, str4, str5, str6);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PureVpnServerParams)) {
            return false;
        }
        PureVpnServerParams pureVpnServerParams = (PureVpnServerParams) obj;
        return f0.g(this.uuid, pureVpnServerParams.uuid) && f0.g(this.username, pureVpnServerParams.username) && f0.g(this.password, pureVpnServerParams.password) && f0.g(this.countrySlug, pureVpnServerParams.countrySlug) && f0.g(this.protocolSlug1, pureVpnServerParams.protocolSlug1) && f0.g(this.clientPublicKey, pureVpnServerParams.clientPublicKey);
    }

    @Nullable
    public final String getClientPublicKey() {
        return this.clientPublicKey;
    }

    @Nullable
    public final String getCountrySlug() {
        return this.countrySlug;
    }

    @NotNull
    public final String getPassword() {
        return this.password;
    }

    @Nullable
    public final String getProtocolSlug1() {
        return this.protocolSlug1;
    }

    @NotNull
    public final String getUsername() {
        return this.username;
    }

    @NotNull
    public final String getUuid() {
        return this.uuid;
    }

    public int hashCode() {
        int hashCode = ((((this.uuid.hashCode() * 31) + this.username.hashCode()) * 31) + this.password.hashCode()) * 31;
        String str = this.countrySlug;
        int i10 = 0;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.protocolSlug1;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.clientPublicKey;
        if (str3 != null) {
            i10 = str3.hashCode();
        }
        return hashCode3 + i10;
    }

    public final void setClientPublicKey(@Nullable String str) {
        this.clientPublicKey = str;
    }

    public final void setCountrySlug(@Nullable String str) {
        this.countrySlug = str;
    }

    public final void setProtocolSlug1(@Nullable String str) {
        this.protocolSlug1 = str;
    }

    @NotNull
    public String toString() {
        return "PureVpnServerParams(uuid=" + this.uuid + ", username=" + this.username + ", password=" + this.password + ", countrySlug=" + this.countrySlug + ", protocolSlug1=" + this.protocolSlug1 + ", clientPublicKey=" + this.clientPublicKey + ')';
    }
}
