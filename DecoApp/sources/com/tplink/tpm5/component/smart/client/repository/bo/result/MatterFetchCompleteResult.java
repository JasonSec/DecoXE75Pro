package com.tplink.tpm5.component.smart.client.repository.bo.result;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\bHÆ\u0003J5\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/tplink/tpm5/component/smart/client/repository/bo/result/MatterFetchCompleteResult;", "", "matterIotNodeId", "", "state", "innerErrorCode", "", "iotClient", "Lcom/tplink/tpm5/component/smart/client/repository/bo/result/MatterCompleteBean;", "(Ljava/lang/String;Ljava/lang/String;ILcom/tplink/tpm5/component/smart/client/repository/bo/result/MatterCompleteBean;)V", "getInnerErrorCode", "()I", "getIotClient", "()Lcom/tplink/tpm5/component/smart/client/repository/bo/result/MatterCompleteBean;", "getMatterIotNodeId", "()Ljava/lang/String;", "getState", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class MatterFetchCompleteResult {
    @SerializedName("inner_error_code")
    private final int innerErrorCode;
    @SerializedName("iot_client")
    @Nullable
    private final MatterCompleteBean iotClient;
    @SerializedName("matter_iot_node_id")
    @NotNull
    private final String matterIotNodeId;
    @SerializedName("state")
    @Nullable
    private final String state;

    public MatterFetchCompleteResult(@NotNull String str, @Nullable String str2, int i10, @Nullable MatterCompleteBean matterCompleteBean) {
        f0.p(str, "matterIotNodeId");
        this.matterIotNodeId = str;
        this.state = str2;
        this.innerErrorCode = i10;
        this.iotClient = matterCompleteBean;
    }

    public static /* synthetic */ MatterFetchCompleteResult copy$default(MatterFetchCompleteResult matterFetchCompleteResult, String str, String str2, int i10, MatterCompleteBean matterCompleteBean, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = matterFetchCompleteResult.matterIotNodeId;
        }
        if ((i11 & 2) != 0) {
            str2 = matterFetchCompleteResult.state;
        }
        if ((i11 & 4) != 0) {
            i10 = matterFetchCompleteResult.innerErrorCode;
        }
        if ((i11 & 8) != 0) {
            matterCompleteBean = matterFetchCompleteResult.iotClient;
        }
        return matterFetchCompleteResult.copy(str, str2, i10, matterCompleteBean);
    }

    @NotNull
    public final String component1() {
        return this.matterIotNodeId;
    }

    @Nullable
    public final String component2() {
        return this.state;
    }

    public final int component3() {
        return this.innerErrorCode;
    }

    @Nullable
    public final MatterCompleteBean component4() {
        return this.iotClient;
    }

    @NotNull
    public final MatterFetchCompleteResult copy(@NotNull String str, @Nullable String str2, int i10, @Nullable MatterCompleteBean matterCompleteBean) {
        f0.p(str, "matterIotNodeId");
        return new MatterFetchCompleteResult(str, str2, i10, matterCompleteBean);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MatterFetchCompleteResult)) {
            return false;
        }
        MatterFetchCompleteResult matterFetchCompleteResult = (MatterFetchCompleteResult) obj;
        return f0.g(this.matterIotNodeId, matterFetchCompleteResult.matterIotNodeId) && f0.g(this.state, matterFetchCompleteResult.state) && this.innerErrorCode == matterFetchCompleteResult.innerErrorCode && f0.g(this.iotClient, matterFetchCompleteResult.iotClient);
    }

    public final int getInnerErrorCode() {
        return this.innerErrorCode;
    }

    @Nullable
    public final MatterCompleteBean getIotClient() {
        return this.iotClient;
    }

    @NotNull
    public final String getMatterIotNodeId() {
        return this.matterIotNodeId;
    }

    @Nullable
    public final String getState() {
        return this.state;
    }

    public int hashCode() {
        int hashCode = this.matterIotNodeId.hashCode() * 31;
        String str = this.state;
        int i10 = 0;
        int hashCode2 = (((hashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.innerErrorCode)) * 31;
        MatterCompleteBean matterCompleteBean = this.iotClient;
        if (matterCompleteBean != null) {
            i10 = matterCompleteBean.hashCode();
        }
        return hashCode2 + i10;
    }

    @NotNull
    public String toString() {
        return "MatterFetchCompleteResult(matterIotNodeId=" + this.matterIotNodeId + ", state=" + this.state + ", innerErrorCode=" + this.innerErrorCode + ", iotClient=" + this.iotClient + ')';
    }
}
