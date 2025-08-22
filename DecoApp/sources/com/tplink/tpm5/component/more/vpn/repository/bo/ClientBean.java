package com.tplink.tpm5.component.more.vpn.repository.bo;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.tplink.lib.networktoolsbox.common.constant.ModuleType;
import com.tplink.libtpnetwork.mesh.repository.bo.Base64TypeAdapter;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b\b\u0018\u00002\u00020\u00012\u00020\u0002B+\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b%\u0010&J\t\u0010\u0004\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0006\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0003J3\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\t\u0010\r\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000f\u001a\u00020\u000eHÖ\u0001J\u0013\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0014\u001a\u00020\u000eHÖ\u0001J\u0019\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u000eHÖ\u0001R\"\u0010\b\u001a\u00020\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010\t\u001a\u00020\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u001a\u001a\u0004\b\u001f\u0010\u001c\"\u0004\b \u0010\u001eR\"\u0010\n\u001a\u00020\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u001a\u001a\u0004\b!\u0010\u001c\"\u0004\b\"\u0010\u001eR$\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u001a\u001a\u0004\b#\u0010\u001c\"\u0004\b$\u0010\u001e¨\u0006'"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/repository/bo/ClientBean;", "Landroid/os/Parcelable;", "Ljava/io/Serializable;", "", "component1", "component2", "component3", "component4", "remoteIP", "ip", "connectedId", "account", "copy", "toString", "", "hashCode", "", "other", "", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "Lkotlin/d1;", "writeToParcel", "Ljava/lang/String;", "getRemoteIP", "()Ljava/lang/String;", "setRemoteIP", "(Ljava/lang/String;)V", "getIp", "setIp", "getConnectedId", "setConnectedId", "getAccount", "setAccount", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
@Parcelize
public final class ClientBean implements Parcelable, Serializable {
    @NotNull
    public static final Parcelable.Creator<ClientBean> CREATOR = new Creator();
    @JsonAdapter(Base64TypeAdapter.class)
    @Nullable
    private String account;
    @SerializedName("conn_id")
    @NotNull
    private String connectedId;
    @NotNull

    /* renamed from: ip  reason: collision with root package name */
    private String f69450ip;
    @SerializedName("remote_ip")
    @NotNull
    private String remoteIP;

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class Creator implements Parcelable.Creator<ClientBean> {
        @NotNull
        public final ClientBean createFromParcel(@NotNull Parcel parcel) {
            f0.p(parcel, "parcel");
            return new ClientBean(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        @NotNull
        public final ClientBean[] newArray(int i10) {
            return new ClientBean[i10];
        }
    }

    public ClientBean(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4) {
        f0.p(str, "remoteIP");
        f0.p(str2, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str3, "connectedId");
        this.remoteIP = str;
        this.f69450ip = str2;
        this.connectedId = str3;
        this.account = str4;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ClientBean(String str, String str2, String str3, String str4, int i10, u uVar) {
        this(str, str2, str3, (i10 & 8) != 0 ? null : str4);
    }

    public static /* synthetic */ ClientBean copy$default(ClientBean clientBean, String str, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = clientBean.remoteIP;
        }
        if ((i10 & 2) != 0) {
            str2 = clientBean.f69450ip;
        }
        if ((i10 & 4) != 0) {
            str3 = clientBean.connectedId;
        }
        if ((i10 & 8) != 0) {
            str4 = clientBean.account;
        }
        return clientBean.copy(str, str2, str3, str4);
    }

    @NotNull
    public final String component1() {
        return this.remoteIP;
    }

    @NotNull
    public final String component2() {
        return this.f69450ip;
    }

    @NotNull
    public final String component3() {
        return this.connectedId;
    }

    @Nullable
    public final String component4() {
        return this.account;
    }

    @NotNull
    public final ClientBean copy(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4) {
        f0.p(str, "remoteIP");
        f0.p(str2, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str3, "connectedId");
        return new ClientBean(str, str2, str3, str4);
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ClientBean)) {
            return false;
        }
        ClientBean clientBean = (ClientBean) obj;
        return f0.g(this.remoteIP, clientBean.remoteIP) && f0.g(this.f69450ip, clientBean.f69450ip) && f0.g(this.connectedId, clientBean.connectedId) && f0.g(this.account, clientBean.account);
    }

    @Nullable
    public final String getAccount() {
        return this.account;
    }

    @NotNull
    public final String getConnectedId() {
        return this.connectedId;
    }

    @NotNull
    public final String getIp() {
        return this.f69450ip;
    }

    @NotNull
    public final String getRemoteIP() {
        return this.remoteIP;
    }

    public int hashCode() {
        int hashCode = ((((this.remoteIP.hashCode() * 31) + this.f69450ip.hashCode()) * 31) + this.connectedId.hashCode()) * 31;
        String str = this.account;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    public final void setAccount(@Nullable String str) {
        this.account = str;
    }

    public final void setConnectedId(@NotNull String str) {
        f0.p(str, "<set-?>");
        this.connectedId = str;
    }

    public final void setIp(@NotNull String str) {
        f0.p(str, "<set-?>");
        this.f69450ip = str;
    }

    public final void setRemoteIP(@NotNull String str) {
        f0.p(str, "<set-?>");
        this.remoteIP = str;
    }

    @NotNull
    public String toString() {
        return "ClientBean(remoteIP=" + this.remoteIP + ", ip=" + this.f69450ip + ", connectedId=" + this.connectedId + ", account=" + this.account + ')';
    }

    public void writeToParcel(@NotNull Parcel parcel, int i10) {
        f0.p(parcel, "out");
        parcel.writeString(this.remoteIP);
        parcel.writeString(this.f69450ip);
        parcel.writeString(this.connectedId);
        parcel.writeString(this.account);
    }
}
