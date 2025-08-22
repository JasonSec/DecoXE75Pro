package com.tplink.tpm5.component.smart.client.repository.bo.result;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J5\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/tplink/tpm5/component/smart/client/repository/bo/result/PairingCodeItem;", "", "matterIotNodeId", "", "pairingCode", "qrCode", "remaingTime", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "getMatterIotNodeId", "()Ljava/lang/String;", "getPairingCode", "getQrCode", "getRemaingTime", "()I", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class PairingCodeItem {
    @SerializedName("matter_iot_node_id")
    @NotNull
    private final String matterIotNodeId;
    @SerializedName("pairing_code")
    @Nullable
    private final String pairingCode;
    @SerializedName("qr_code")
    @Nullable
    private final String qrCode;
    @SerializedName("remaing_time")
    private final int remaingTime;

    public PairingCodeItem(@NotNull String str, @Nullable String str2, @Nullable String str3, int i10) {
        f0.p(str, "matterIotNodeId");
        this.matterIotNodeId = str;
        this.pairingCode = str2;
        this.qrCode = str3;
        this.remaingTime = i10;
    }

    public static /* synthetic */ PairingCodeItem copy$default(PairingCodeItem pairingCodeItem, String str, String str2, String str3, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = pairingCodeItem.matterIotNodeId;
        }
        if ((i11 & 2) != 0) {
            str2 = pairingCodeItem.pairingCode;
        }
        if ((i11 & 4) != 0) {
            str3 = pairingCodeItem.qrCode;
        }
        if ((i11 & 8) != 0) {
            i10 = pairingCodeItem.remaingTime;
        }
        return pairingCodeItem.copy(str, str2, str3, i10);
    }

    @NotNull
    public final String component1() {
        return this.matterIotNodeId;
    }

    @Nullable
    public final String component2() {
        return this.pairingCode;
    }

    @Nullable
    public final String component3() {
        return this.qrCode;
    }

    public final int component4() {
        return this.remaingTime;
    }

    @NotNull
    public final PairingCodeItem copy(@NotNull String str, @Nullable String str2, @Nullable String str3, int i10) {
        f0.p(str, "matterIotNodeId");
        return new PairingCodeItem(str, str2, str3, i10);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PairingCodeItem)) {
            return false;
        }
        PairingCodeItem pairingCodeItem = (PairingCodeItem) obj;
        return f0.g(this.matterIotNodeId, pairingCodeItem.matterIotNodeId) && f0.g(this.pairingCode, pairingCodeItem.pairingCode) && f0.g(this.qrCode, pairingCodeItem.qrCode) && this.remaingTime == pairingCodeItem.remaingTime;
    }

    @NotNull
    public final String getMatterIotNodeId() {
        return this.matterIotNodeId;
    }

    @Nullable
    public final String getPairingCode() {
        return this.pairingCode;
    }

    @Nullable
    public final String getQrCode() {
        return this.qrCode;
    }

    public final int getRemaingTime() {
        return this.remaingTime;
    }

    public int hashCode() {
        int hashCode = this.matterIotNodeId.hashCode() * 31;
        String str = this.pairingCode;
        int i10 = 0;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.qrCode;
        if (str2 != null) {
            i10 = str2.hashCode();
        }
        return ((hashCode2 + i10) * 31) + Integer.hashCode(this.remaingTime);
    }

    @NotNull
    public String toString() {
        return "PairingCodeItem(matterIotNodeId=" + this.matterIotNodeId + ", pairingCode=" + this.pairingCode + ", qrCode=" + this.qrCode + ", remaingTime=" + this.remaingTime + ')';
    }
}
