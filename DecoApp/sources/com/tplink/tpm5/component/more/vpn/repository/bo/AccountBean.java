package com.tplink.tpm5.component.more.vpn.repository.bo;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.tplink.libtpnetwork.mesh.repository.bo.Base64TypeAdapter;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\b\b\u0018\u00002\u00020\u00012\u00020\u0002BW\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b5\u00106J\u000b\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJb\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0017HÖ\u0001J\u0013\u0010\u001b\u001a\u00020\n2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001c\u001a\u00020\u0017HÖ\u0001J\u0019\u0010!\u001a\u00020 2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u0017HÖ\u0001R$\u0010\r\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\r\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010\u000e\u001a\u00020\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\"\u001a\u0004\b'\u0010$\"\u0004\b(\u0010&R$\u0010\u000f\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\"\u001a\u0004\b)\u0010$\"\u0004\b*\u0010&R$\u0010\u0010\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\"\u001a\u0004\b+\u0010$\"\u0004\b,\u0010&R$\u0010\u0011\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\"\u001a\u0004\b-\u0010$\"\u0004\b.\u0010&R$\u0010\u0012\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\"\u001a\u0004\b/\u0010$\"\u0004\b0\u0010&R$\u0010\u0013\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0013\u00101\u001a\u0004\b2\u0010\f\"\u0004\b3\u00104¨\u00067"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/repository/bo/AccountBean;", "Landroid/os/Parcelable;", "Ljava/io/Serializable;", "", "component1", "component2", "component3", "component4", "component5", "component6", "", "component7", "()Ljava/lang/Boolean;", "id", "username", "password", "clientAddress", "allowedServerIPs", "allowedClientIPs", "pskEnabled", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/tplink/tpm5/component/more/vpn/repository/bo/AccountBean;", "toString", "", "hashCode", "", "other", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "Lkotlin/d1;", "writeToParcel", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "getUsername", "setUsername", "getPassword", "setPassword", "getClientAddress", "setClientAddress", "getAllowedServerIPs", "setAllowedServerIPs", "getAllowedClientIPs", "setAllowedClientIPs", "Ljava/lang/Boolean;", "getPskEnabled", "setPskEnabled", "(Ljava/lang/Boolean;)V", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
@Parcelize
public final class AccountBean implements Parcelable, Serializable {
    @NotNull
    public static final Parcelable.Creator<AccountBean> CREATOR = new Creator();
    @SerializedName("allowed_client_ips")
    @Nullable
    private String allowedClientIPs;
    @SerializedName("allowed_server_ips")
    @Nullable
    private String allowedServerIPs;
    @SerializedName("client_address")
    @Nullable
    private String clientAddress;
    @Nullable

    /* renamed from: id  reason: collision with root package name */
    private String f69449id;
    @JsonAdapter(Base64TypeAdapter.class)
    @Nullable
    private String password;
    @SerializedName("psk_enabled")
    @Nullable
    private Boolean pskEnabled;
    @NotNull
    @JsonAdapter(Base64TypeAdapter.class)
    private String username;

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class Creator implements Parcelable.Creator<AccountBean> {
        @NotNull
        public final AccountBean createFromParcel(@NotNull Parcel parcel) {
            Boolean valueOf;
            f0.p(parcel, "parcel");
            String readString = parcel.readString();
            String readString2 = parcel.readString();
            String readString3 = parcel.readString();
            String readString4 = parcel.readString();
            String readString5 = parcel.readString();
            String readString6 = parcel.readString();
            if (parcel.readInt() == 0) {
                valueOf = null;
            } else {
                valueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new AccountBean(readString, readString2, readString3, readString4, readString5, readString6, valueOf);
        }

        @NotNull
        public final AccountBean[] newArray(int i10) {
            return new AccountBean[i10];
        }
    }

    public AccountBean(@Nullable String str, @NotNull String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable Boolean bool) {
        f0.p(str2, "username");
        this.f69449id = str;
        this.username = str2;
        this.password = str3;
        this.clientAddress = str4;
        this.allowedServerIPs = str5;
        this.allowedClientIPs = str6;
        this.pskEnabled = bool;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ AccountBean(String str, String str2, String str3, String str4, String str5, String str6, Boolean bool, int i10, u uVar) {
        this((i10 & 1) != 0 ? null : str, str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : str6, (i10 & 64) != 0 ? null : bool);
    }

    public static /* synthetic */ AccountBean copy$default(AccountBean accountBean, String str, String str2, String str3, String str4, String str5, String str6, Boolean bool, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = accountBean.f69449id;
        }
        if ((i10 & 2) != 0) {
            str2 = accountBean.username;
        }
        String str7 = str2;
        if ((i10 & 4) != 0) {
            str3 = accountBean.password;
        }
        String str8 = str3;
        if ((i10 & 8) != 0) {
            str4 = accountBean.clientAddress;
        }
        String str9 = str4;
        if ((i10 & 16) != 0) {
            str5 = accountBean.allowedServerIPs;
        }
        String str10 = str5;
        if ((i10 & 32) != 0) {
            str6 = accountBean.allowedClientIPs;
        }
        String str11 = str6;
        if ((i10 & 64) != 0) {
            bool = accountBean.pskEnabled;
        }
        return accountBean.copy(str, str7, str8, str9, str10, str11, bool);
    }

    @Nullable
    public final String component1() {
        return this.f69449id;
    }

    @NotNull
    public final String component2() {
        return this.username;
    }

    @Nullable
    public final String component3() {
        return this.password;
    }

    @Nullable
    public final String component4() {
        return this.clientAddress;
    }

    @Nullable
    public final String component5() {
        return this.allowedServerIPs;
    }

    @Nullable
    public final String component6() {
        return this.allowedClientIPs;
    }

    @Nullable
    public final Boolean component7() {
        return this.pskEnabled;
    }

    @NotNull
    public final AccountBean copy(@Nullable String str, @NotNull String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable Boolean bool) {
        f0.p(str2, "username");
        return new AccountBean(str, str2, str3, str4, str5, str6, bool);
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AccountBean)) {
            return false;
        }
        AccountBean accountBean = (AccountBean) obj;
        return f0.g(this.f69449id, accountBean.f69449id) && f0.g(this.username, accountBean.username) && f0.g(this.password, accountBean.password) && f0.g(this.clientAddress, accountBean.clientAddress) && f0.g(this.allowedServerIPs, accountBean.allowedServerIPs) && f0.g(this.allowedClientIPs, accountBean.allowedClientIPs) && f0.g(this.pskEnabled, accountBean.pskEnabled);
    }

    @Nullable
    public final String getAllowedClientIPs() {
        return this.allowedClientIPs;
    }

    @Nullable
    public final String getAllowedServerIPs() {
        return this.allowedServerIPs;
    }

    @Nullable
    public final String getClientAddress() {
        return this.clientAddress;
    }

    @Nullable
    public final String getId() {
        return this.f69449id;
    }

    @Nullable
    public final String getPassword() {
        return this.password;
    }

    @Nullable
    public final Boolean getPskEnabled() {
        return this.pskEnabled;
    }

    @NotNull
    public final String getUsername() {
        return this.username;
    }

    public int hashCode() {
        String str = this.f69449id;
        int i10 = 0;
        int hashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.username.hashCode()) * 31;
        String str2 = this.password;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.clientAddress;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.allowedServerIPs;
        int hashCode4 = (hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.allowedClientIPs;
        int hashCode5 = (hashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Boolean bool = this.pskEnabled;
        if (bool != null) {
            i10 = bool.hashCode();
        }
        return hashCode5 + i10;
    }

    public final void setAllowedClientIPs(@Nullable String str) {
        this.allowedClientIPs = str;
    }

    public final void setAllowedServerIPs(@Nullable String str) {
        this.allowedServerIPs = str;
    }

    public final void setClientAddress(@Nullable String str) {
        this.clientAddress = str;
    }

    public final void setId(@Nullable String str) {
        this.f69449id = str;
    }

    public final void setPassword(@Nullable String str) {
        this.password = str;
    }

    public final void setPskEnabled(@Nullable Boolean bool) {
        this.pskEnabled = bool;
    }

    public final void setUsername(@NotNull String str) {
        f0.p(str, "<set-?>");
        this.username = str;
    }

    @NotNull
    public String toString() {
        return "AccountBean(id=" + this.f69449id + ", username=" + this.username + ", password=" + this.password + ", clientAddress=" + this.clientAddress + ", allowedServerIPs=" + this.allowedServerIPs + ", allowedClientIPs=" + this.allowedClientIPs + ", pskEnabled=" + this.pskEnabled + ')';
    }

    public void writeToParcel(@NotNull Parcel parcel, int i10) {
        boolean booleanValue;
        f0.p(parcel, "out");
        parcel.writeString(this.f69449id);
        parcel.writeString(this.username);
        parcel.writeString(this.password);
        parcel.writeString(this.clientAddress);
        parcel.writeString(this.allowedServerIPs);
        parcel.writeString(this.allowedClientIPs);
        Boolean bool = this.pskEnabled;
        if (bool == null) {
            booleanValue = false;
        } else {
            parcel.writeInt(1);
            booleanValue = bool.booleanValue();
        }
        parcel.writeInt(booleanValue ? 1 : 0);
    }
}
