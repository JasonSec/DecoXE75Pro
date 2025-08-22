package com.tplink.apps.network.cloud.basic.model.account;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\u0010"}, d2 = {"Lcom/tplink/apps/network/cloud/basic/model/account/MFADetailBean;", "", "mfaEntranceStatus", "", "(Ljava/lang/String;)V", "getMfaEntranceStatus", "()Ljava/lang/String;", "setMfaEntranceStatus", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "cloud_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@Keep
public final class MFADetailBean {
    @SerializedName("2fa_entrance_status")
    @Nullable
    private String mfaEntranceStatus;

    @JvmOverloads
    public MFADetailBean() {
        this((String) null, 1, (u) null);
    }

    @JvmOverloads
    public MFADetailBean(@Nullable String str) {
        this.mfaEntranceStatus = str;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MFADetailBean(String str, int i10, u uVar) {
        this((i10 & 1) != 0 ? null : str);
    }

    public static /* synthetic */ MFADetailBean copy$default(MFADetailBean mFADetailBean, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = mFADetailBean.mfaEntranceStatus;
        }
        return mFADetailBean.copy(str);
    }

    @Nullable
    public final String component1() {
        return this.mfaEntranceStatus;
    }

    @NotNull
    public final MFADetailBean copy(@Nullable String str) {
        return new MFADetailBean(str);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MFADetailBean) && f0.g(this.mfaEntranceStatus, ((MFADetailBean) obj).mfaEntranceStatus);
    }

    @Nullable
    public final String getMfaEntranceStatus() {
        return this.mfaEntranceStatus;
    }

    public int hashCode() {
        String str = this.mfaEntranceStatus;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final void setMfaEntranceStatus(@Nullable String str) {
        this.mfaEntranceStatus = str;
    }

    @NotNull
    public String toString() {
        return "MFADetailBean(mfaEntranceStatus=" + this.mfaEntranceStatus + ')';
    }
}
