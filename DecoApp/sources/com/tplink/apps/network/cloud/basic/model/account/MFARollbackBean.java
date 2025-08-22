package com.tplink.apps.network.cloud.basic.model.account;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\b"}, d2 = {"Lcom/tplink/apps/network/cloud/basic/model/account/MFARollbackBean;", "", "mfaEntranceStatus", "", "(Ljava/lang/String;)V", "getMfaEntranceStatus", "()Ljava/lang/String;", "setMfaEntranceStatus", "cloud_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@Keep
public final class MFARollbackBean {
    @SerializedName("2fa_entrance_status")
    @Nullable
    private String mfaEntranceStatus;

    @JvmOverloads
    public MFARollbackBean() {
        this((String) null, 1, (u) null);
    }

    @JvmOverloads
    public MFARollbackBean(@Nullable String str) {
        this.mfaEntranceStatus = str;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MFARollbackBean(String str, int i10, u uVar) {
        this((i10 & 1) != 0 ? null : str);
    }

    @Nullable
    public final String getMfaEntranceStatus() {
        return this.mfaEntranceStatus;
    }

    public final void setMfaEntranceStatus(@Nullable String str) {
        this.mfaEntranceStatus = str;
    }
}
