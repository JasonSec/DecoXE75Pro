package com.tplink.tpm5.component.more.vpn.repository.bo;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.JsonAdapter;
import com.tplink.libtpnetwork.mesh.repository.bo.Base64TypeAdapter;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\b\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0019\u0010\u0018J\t\u0010\u0004\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u0006\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\t\u0010\u0007\u001a\u00020\u0003HÖ\u0001J\t\u0010\t\u001a\u00020\bHÖ\u0001J\u0013\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003J\t\u0010\u000e\u001a\u00020\bHÖ\u0001J\u0019\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\bHÖ\u0001R\"\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/repository/bo/ClientIpSecBean;", "Landroid/os/Parcelable;", "Ljava/io/Serializable;", "", "component1", "psk", "copy", "toString", "", "hashCode", "", "other", "", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "Lkotlin/d1;", "writeToParcel", "Ljava/lang/String;", "getPsk", "()Ljava/lang/String;", "setPsk", "(Ljava/lang/String;)V", "<init>", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
@Parcelize
public final class ClientIpSecBean implements Parcelable, Serializable {
    @NotNull
    public static final Parcelable.Creator<ClientIpSecBean> CREATOR = new Creator();
    @NotNull
    @JsonAdapter(Base64TypeAdapter.class)
    private String psk;

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class Creator implements Parcelable.Creator<ClientIpSecBean> {
        @NotNull
        public final ClientIpSecBean createFromParcel(@NotNull Parcel parcel) {
            f0.p(parcel, "parcel");
            return new ClientIpSecBean(parcel.readString());
        }

        @NotNull
        public final ClientIpSecBean[] newArray(int i10) {
            return new ClientIpSecBean[i10];
        }
    }

    public ClientIpSecBean(@NotNull String str) {
        f0.p(str, "psk");
        this.psk = str;
    }

    public static /* synthetic */ ClientIpSecBean copy$default(ClientIpSecBean clientIpSecBean, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = clientIpSecBean.psk;
        }
        return clientIpSecBean.copy(str);
    }

    @NotNull
    public final String component1() {
        return this.psk;
    }

    @NotNull
    public final ClientIpSecBean copy(@NotNull String str) {
        f0.p(str, "psk");
        return new ClientIpSecBean(str);
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ClientIpSecBean) && f0.g(this.psk, ((ClientIpSecBean) obj).psk);
    }

    @NotNull
    public final String getPsk() {
        return this.psk;
    }

    public int hashCode() {
        return this.psk.hashCode();
    }

    public final void setPsk(@NotNull String str) {
        f0.p(str, "<set-?>");
        this.psk = str;
    }

    @NotNull
    public String toString() {
        return "ClientIpSecBean(psk=" + this.psk + ')';
    }

    public void writeToParcel(@NotNull Parcel parcel, int i10) {
        f0.p(parcel, "out");
        parcel.writeString(this.psk);
    }
}
