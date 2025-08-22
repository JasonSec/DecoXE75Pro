package com.tplink.libtpnetwork.vpn.bean.purevpn;

import androidx.core.app.NotificationCompat;
import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.analysis.bean.CaptivePortalAnalysisBean;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J1\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0018"}, d2 = {"Lcom/tplink/libtpnetwork/vpn/bean/purevpn/PureVpnUserAccountInfoBean;", "", "username", "", "password", "status", "expiry", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getExpiry", "()Ljava/lang/String;", "getPassword", "getStatus", "getUsername", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "libtpnetwork_distRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class PureVpnUserAccountInfoBean {
    @NotNull
    private final String expiry;
    @NotNull
    private final String password;
    @NotNull
    private final String status;
    @SerializedName("vpnusername")
    @NotNull
    private final String username;

    public PureVpnUserAccountInfoBean(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
        f0.p(str, "username");
        f0.p(str2, CaptivePortalAnalysisBean.AuthenticationType.PASSWORD);
        f0.p(str3, NotificationCompat.F0);
        f0.p(str4, "expiry");
        this.username = str;
        this.password = str2;
        this.status = str3;
        this.expiry = str4;
    }

    public static /* synthetic */ PureVpnUserAccountInfoBean copy$default(PureVpnUserAccountInfoBean pureVpnUserAccountInfoBean, String str, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = pureVpnUserAccountInfoBean.username;
        }
        if ((i10 & 2) != 0) {
            str2 = pureVpnUserAccountInfoBean.password;
        }
        if ((i10 & 4) != 0) {
            str3 = pureVpnUserAccountInfoBean.status;
        }
        if ((i10 & 8) != 0) {
            str4 = pureVpnUserAccountInfoBean.expiry;
        }
        return pureVpnUserAccountInfoBean.copy(str, str2, str3, str4);
    }

    @NotNull
    public final String component1() {
        return this.username;
    }

    @NotNull
    public final String component2() {
        return this.password;
    }

    @NotNull
    public final String component3() {
        return this.status;
    }

    @NotNull
    public final String component4() {
        return this.expiry;
    }

    @NotNull
    public final PureVpnUserAccountInfoBean copy(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
        f0.p(str, "username");
        f0.p(str2, CaptivePortalAnalysisBean.AuthenticationType.PASSWORD);
        f0.p(str3, NotificationCompat.F0);
        f0.p(str4, "expiry");
        return new PureVpnUserAccountInfoBean(str, str2, str3, str4);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PureVpnUserAccountInfoBean)) {
            return false;
        }
        PureVpnUserAccountInfoBean pureVpnUserAccountInfoBean = (PureVpnUserAccountInfoBean) obj;
        return f0.g(this.username, pureVpnUserAccountInfoBean.username) && f0.g(this.password, pureVpnUserAccountInfoBean.password) && f0.g(this.status, pureVpnUserAccountInfoBean.status) && f0.g(this.expiry, pureVpnUserAccountInfoBean.expiry);
    }

    @NotNull
    public final String getExpiry() {
        return this.expiry;
    }

    @NotNull
    public final String getPassword() {
        return this.password;
    }

    @NotNull
    public final String getStatus() {
        return this.status;
    }

    @NotNull
    public final String getUsername() {
        return this.username;
    }

    public int hashCode() {
        return (((((this.username.hashCode() * 31) + this.password.hashCode()) * 31) + this.status.hashCode()) * 31) + this.expiry.hashCode();
    }

    @NotNull
    public String toString() {
        return "PureVpnUserAccountInfoBean(username=" + this.username + ", password=" + this.password + ", status=" + this.status + ", expiry=" + this.expiry + ')';
    }
}
