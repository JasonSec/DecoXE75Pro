package com.tplink.tpm5.component.more.vpn.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.analysis.bean.CaptivePortalAnalysisBean;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rd.b;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\b\u0018\u00002\u00020\u00012\u00020\u0002B'\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003¢\u0006\u0004\b \u0010!J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\t\u0010\u0005\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0006\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J1\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u0003HÆ\u0001J\t\u0010\u000f\u001a\u00020\u000eHÖ\u0001J\u0013\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0014\u001a\u00020\u000eHÖ\u0001J\u0019\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u000eHÖ\u0001R\u0017\u0010\t\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\t\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\n\u001a\u00020\u00038\u0006X\u0004¢\u0006\f\n\u0004\b\n\u0010\u001a\u001a\u0004\b\u001d\u0010\u001cR\u0017\u0010\u000b\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u001a\u001a\u0004\b\u001e\u0010\u001cR\u0017\u0010\f\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\f\u0010\u001a\u001a\u0004\b\u001f\u0010\u001c¨\u0006\""}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/bean/PureVpnTokenBean;", "Ljava/io/Serializable;", "Landroid/os/Parcelable;", "", "toString", "component1", "component2", "component3", "component4", "token", "username", "password", "accountCode", "copy", "", "hashCode", "", "other", "", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "Lkotlin/d1;", "writeToParcel", "Ljava/lang/String;", "getToken", "()Ljava/lang/String;", "getUsername", "getPassword", "getAccountCode", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
@Parcelize
public final class PureVpnTokenBean implements Serializable, Parcelable {
    @NotNull
    public static final Parcelable.Creator<PureVpnTokenBean> CREATOR = new a();
    @NotNull
    private final String accountCode;
    @NotNull
    private final String password;
    @NotNull
    private final String token;
    @SerializedName("vpnusername")
    @NotNull
    private final String username;

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class a implements Parcelable.Creator<PureVpnTokenBean> {
        @NotNull
        /* renamed from: a */
        public final PureVpnTokenBean createFromParcel(@NotNull Parcel parcel) {
            f0.p(parcel, "parcel");
            return new PureVpnTokenBean(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        @NotNull
        /* renamed from: b */
        public final PureVpnTokenBean[] newArray(int i10) {
            return new PureVpnTokenBean[i10];
        }
    }

    public PureVpnTokenBean(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
        f0.p(str, "token");
        f0.p(str2, "username");
        f0.p(str3, CaptivePortalAnalysisBean.AuthenticationType.PASSWORD);
        f0.p(str4, "accountCode");
        this.token = str;
        this.username = str2;
        this.password = str3;
        this.accountCode = str4;
    }

    public static /* synthetic */ PureVpnTokenBean copy$default(PureVpnTokenBean pureVpnTokenBean, String str, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = pureVpnTokenBean.token;
        }
        if ((i10 & 2) != 0) {
            str2 = pureVpnTokenBean.username;
        }
        if ((i10 & 4) != 0) {
            str3 = pureVpnTokenBean.password;
        }
        if ((i10 & 8) != 0) {
            str4 = pureVpnTokenBean.accountCode;
        }
        return pureVpnTokenBean.copy(str, str2, str3, str4);
    }

    @NotNull
    public final String component1() {
        return this.token;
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
    public final String component4() {
        return this.accountCode;
    }

    @NotNull
    public final PureVpnTokenBean copy(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
        f0.p(str, "token");
        f0.p(str2, "username");
        f0.p(str3, CaptivePortalAnalysisBean.AuthenticationType.PASSWORD);
        f0.p(str4, "accountCode");
        return new PureVpnTokenBean(str, str2, str3, str4);
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PureVpnTokenBean)) {
            return false;
        }
        PureVpnTokenBean pureVpnTokenBean = (PureVpnTokenBean) obj;
        return f0.g(this.token, pureVpnTokenBean.token) && f0.g(this.username, pureVpnTokenBean.username) && f0.g(this.password, pureVpnTokenBean.password) && f0.g(this.accountCode, pureVpnTokenBean.accountCode);
    }

    @NotNull
    public final String getAccountCode() {
        return this.accountCode;
    }

    @NotNull
    public final String getPassword() {
        return this.password;
    }

    @NotNull
    public final String getToken() {
        return this.token;
    }

    @NotNull
    public final String getUsername() {
        return this.username;
    }

    public int hashCode() {
        return (((((this.token.hashCode() * 31) + this.username.hashCode()) * 31) + this.password.hashCode()) * 31) + this.accountCode.hashCode();
    }

    @NotNull
    public String toString() {
        String z10 = b.a().z(this);
        f0.o(z10, "getUnifiedGson().toJson(this)");
        return z10;
    }

    public void writeToParcel(@NotNull Parcel parcel, int i10) {
        f0.p(parcel, "out");
        parcel.writeString(this.token);
        parcel.writeString(this.username);
        parcel.writeString(this.password);
        parcel.writeString(this.accountCode);
    }
}
