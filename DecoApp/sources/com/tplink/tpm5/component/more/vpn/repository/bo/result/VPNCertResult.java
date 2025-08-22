package com.tplink.tpm5.component.more.vpn.repository.bo.result;

import androidx.core.app.NotificationCompat;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.tplink.libtpnetwork.mesh.repository.bo.Base64TypeAdapter;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J+\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\nR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\b¨\u0006\u0018"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/repository/bo/result/VPNCertResult;", "", "status", "", "cert", "md5", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCert", "()Ljava/lang/String;", "setCert", "(Ljava/lang/String;)V", "getMd5", "setMd5", "getStatus", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class VPNCertResult {
    @JsonAdapter(Base64TypeAdapter.class)
    @Nullable
    private String cert;
    @Nullable
    private String md5;
    @SerializedName("cert_status")
    @NotNull
    private final String status;

    public VPNCertResult(@NotNull String str, @Nullable String str2, @Nullable String str3) {
        f0.p(str, NotificationCompat.F0);
        this.status = str;
        this.cert = str2;
        this.md5 = str3;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ VPNCertResult(String str, String str2, String str3, int i10, u uVar) {
        this(str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3);
    }

    public static /* synthetic */ VPNCertResult copy$default(VPNCertResult vPNCertResult, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = vPNCertResult.status;
        }
        if ((i10 & 2) != 0) {
            str2 = vPNCertResult.cert;
        }
        if ((i10 & 4) != 0) {
            str3 = vPNCertResult.md5;
        }
        return vPNCertResult.copy(str, str2, str3);
    }

    @NotNull
    public final String component1() {
        return this.status;
    }

    @Nullable
    public final String component2() {
        return this.cert;
    }

    @Nullable
    public final String component3() {
        return this.md5;
    }

    @NotNull
    public final VPNCertResult copy(@NotNull String str, @Nullable String str2, @Nullable String str3) {
        f0.p(str, NotificationCompat.F0);
        return new VPNCertResult(str, str2, str3);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VPNCertResult)) {
            return false;
        }
        VPNCertResult vPNCertResult = (VPNCertResult) obj;
        return f0.g(this.status, vPNCertResult.status) && f0.g(this.cert, vPNCertResult.cert) && f0.g(this.md5, vPNCertResult.md5);
    }

    @Nullable
    public final String getCert() {
        return this.cert;
    }

    @Nullable
    public final String getMd5() {
        return this.md5;
    }

    @NotNull
    public final String getStatus() {
        return this.status;
    }

    public int hashCode() {
        int hashCode = this.status.hashCode() * 31;
        String str = this.cert;
        int i10 = 0;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.md5;
        if (str2 != null) {
            i10 = str2.hashCode();
        }
        return hashCode2 + i10;
    }

    public final void setCert(@Nullable String str) {
        this.cert = str;
    }

    public final void setMd5(@Nullable String str) {
        this.md5 = str;
    }

    @NotNull
    public String toString() {
        return "VPNCertResult(status=" + this.status + ", cert=" + this.cert + ", md5=" + this.md5 + ')';
    }
}
