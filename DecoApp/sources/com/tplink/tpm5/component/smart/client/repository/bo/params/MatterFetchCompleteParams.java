package com.tplink.tpm5.component.smart.client.repository.bo.params;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0013"}, d2 = {"Lcom/tplink/tpm5/component/smart/client/repository/bo/params/MatterFetchCompleteParams;", "", "matterIotNodeId", "", "replaceIotProtocol", "", "(Ljava/lang/String;Z)V", "getMatterIotNodeId", "()Ljava/lang/String;", "getReplaceIotProtocol", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class MatterFetchCompleteParams {
    @SerializedName("matter_iot_node_id")
    @NotNull
    private final String matterIotNodeId;
    @SerializedName("replace_iot_protocol")
    private final boolean replaceIotProtocol;

    public MatterFetchCompleteParams(@NotNull String str, boolean z10) {
        f0.p(str, "matterIotNodeId");
        this.matterIotNodeId = str;
        this.replaceIotProtocol = z10;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MatterFetchCompleteParams(String str, boolean z10, int i10, u uVar) {
        this(str, (i10 & 2) != 0 ? false : z10);
    }

    public static /* synthetic */ MatterFetchCompleteParams copy$default(MatterFetchCompleteParams matterFetchCompleteParams, String str, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = matterFetchCompleteParams.matterIotNodeId;
        }
        if ((i10 & 2) != 0) {
            z10 = matterFetchCompleteParams.replaceIotProtocol;
        }
        return matterFetchCompleteParams.copy(str, z10);
    }

    @NotNull
    public final String component1() {
        return this.matterIotNodeId;
    }

    public final boolean component2() {
        return this.replaceIotProtocol;
    }

    @NotNull
    public final MatterFetchCompleteParams copy(@NotNull String str, boolean z10) {
        f0.p(str, "matterIotNodeId");
        return new MatterFetchCompleteParams(str, z10);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MatterFetchCompleteParams)) {
            return false;
        }
        MatterFetchCompleteParams matterFetchCompleteParams = (MatterFetchCompleteParams) obj;
        return f0.g(this.matterIotNodeId, matterFetchCompleteParams.matterIotNodeId) && this.replaceIotProtocol == matterFetchCompleteParams.replaceIotProtocol;
    }

    @NotNull
    public final String getMatterIotNodeId() {
        return this.matterIotNodeId;
    }

    public final boolean getReplaceIotProtocol() {
        return this.replaceIotProtocol;
    }

    public int hashCode() {
        int hashCode = this.matterIotNodeId.hashCode() * 31;
        boolean z10 = this.replaceIotProtocol;
        if (z10) {
            z10 = true;
        }
        return hashCode + (z10 ? 1 : 0);
    }

    @NotNull
    public String toString() {
        return "MatterFetchCompleteParams(matterIotNodeId=" + this.matterIotNodeId + ", replaceIotProtocol=" + this.replaceIotProtocol + ')';
    }
}
