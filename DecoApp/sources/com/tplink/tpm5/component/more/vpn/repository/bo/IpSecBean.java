package com.tplink.tpm5.component.more.vpn.repository.bo;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.JsonAdapter;
import com.tplink.libtpnetwork.mesh.repository.bo.Base64TypeAdapter;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\b\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b \u0010!J\t\u0010\u0004\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\t\u0010\n\u001a\u00020\u0005HÖ\u0001J\t\u0010\f\u001a\u00020\u000bHÖ\u0001J\u0013\u0010\u000f\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u0010\u001a\u00020\u000bHÖ\u0001J\u0019\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u000bHÖ\u0001R\"\u0010\u0007\u001a\u00020\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR$\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006\""}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/repository/bo/IpSecBean;", "Landroid/os/Parcelable;", "Ljava/io/Serializable;", "", "component1", "", "component2", "encryption", "psk", "copy", "toString", "", "hashCode", "", "other", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "Lkotlin/d1;", "writeToParcel", "Z", "getEncryption", "()Z", "setEncryption", "(Z)V", "Ljava/lang/String;", "getPsk", "()Ljava/lang/String;", "setPsk", "(Ljava/lang/String;)V", "<init>", "(ZLjava/lang/String;)V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
@Parcelize
public final class IpSecBean implements Parcelable, Serializable {
    @NotNull
    public static final Parcelable.Creator<IpSecBean> CREATOR = new Creator();
    private boolean encryption;
    @JsonAdapter(Base64TypeAdapter.class)
    @Nullable
    private String psk;

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class Creator implements Parcelable.Creator<IpSecBean> {
        @NotNull
        public final IpSecBean createFromParcel(@NotNull Parcel parcel) {
            f0.p(parcel, "parcel");
            return new IpSecBean(parcel.readInt() != 0, parcel.readString());
        }

        @NotNull
        public final IpSecBean[] newArray(int i10) {
            return new IpSecBean[i10];
        }
    }

    public IpSecBean(boolean z10, @Nullable String str) {
        this.encryption = z10;
        this.psk = str;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ IpSecBean(boolean z10, String str, int i10, u uVar) {
        this(z10, (i10 & 2) != 0 ? null : str);
    }

    public static /* synthetic */ IpSecBean copy$default(IpSecBean ipSecBean, boolean z10, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = ipSecBean.encryption;
        }
        if ((i10 & 2) != 0) {
            str = ipSecBean.psk;
        }
        return ipSecBean.copy(z10, str);
    }

    public final boolean component1() {
        return this.encryption;
    }

    @Nullable
    public final String component2() {
        return this.psk;
    }

    @NotNull
    public final IpSecBean copy(boolean z10, @Nullable String str) {
        return new IpSecBean(z10, str);
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IpSecBean)) {
            return false;
        }
        IpSecBean ipSecBean = (IpSecBean) obj;
        return this.encryption == ipSecBean.encryption && f0.g(this.psk, ipSecBean.psk);
    }

    public final boolean getEncryption() {
        return this.encryption;
    }

    @Nullable
    public final String getPsk() {
        return this.psk;
    }

    public int hashCode() {
        boolean z10 = this.encryption;
        if (z10) {
            z10 = true;
        }
        int i10 = (z10 ? 1 : 0) * true;
        String str = this.psk;
        return i10 + (str == null ? 0 : str.hashCode());
    }

    public final void setEncryption(boolean z10) {
        this.encryption = z10;
    }

    public final void setPsk(@Nullable String str) {
        this.psk = str;
    }

    @NotNull
    public String toString() {
        return "IpSecBean(encryption=" + this.encryption + ", psk=" + this.psk + ')';
    }

    public void writeToParcel(@NotNull Parcel parcel, int i10) {
        f0.p(parcel, "out");
        parcel.writeInt(this.encryption ? 1 : 0);
        parcel.writeString(this.psk);
    }
}
