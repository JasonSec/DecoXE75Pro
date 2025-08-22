package com.tplink.tpm5.component.smart.client.repository.bo.params;

import com.google.gson.annotations.SerializedName;
import java.lang.annotation.RetentionPolicy;
import kotlin.Metadata;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.Retention;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0003\b\b\u0018\u00002\u00020\u0001:\u0001\u0016B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0006HÆ\u0003J)\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/tplink/tpm5/component/smart/client/repository/bo/params/MatterNotifyCommissionParams;", "", "matterIotNodeId", "", "state", "appSkipCommissionComplete", "", "(Ljava/lang/String;Ljava/lang/String;Z)V", "getAppSkipCommissionComplete", "()Z", "getMatterIotNodeId", "()Ljava/lang/String;", "getState", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "Status", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class MatterNotifyCommissionParams {
    @SerializedName("app_skip_commission_complete")
    private final boolean appSkipCommissionComplete;
    @SerializedName("matter_iot_node_id")
    @NotNull
    private final String matterIotNodeId;
    @SerializedName("state")
    @Nullable
    private final String state;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\b\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002B\u0000¨\u0006\u0003"}, d2 = {"Lcom/tplink/tpm5/component/smart/client/repository/bo/params/MatterNotifyCommissionParams$Status;", "", "Companion", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    @Retention(AnnotationRetention.SOURCE)
    @java.lang.annotation.Retention(RetentionPolicy.SOURCE)
    public @interface Status {
        @NotNull
        public static final Companion Companion = Companion.$$INSTANCE;
        @NotNull
        public static final String STATE_FAIL = "fail";
        @NotNull
        public static final String STATE_SUCCESS = "success";
        @NotNull
        public static final String STATE_WAITING = "waiting";

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/tplink/tpm5/component/smart/client/repository/bo/params/MatterNotifyCommissionParams$Status$Companion;", "", "()V", "STATE_FAIL", "", "STATE_SUCCESS", "STATE_WAITING", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();
            @NotNull
            public static final String STATE_FAIL = "fail";
            @NotNull
            public static final String STATE_SUCCESS = "success";
            @NotNull
            public static final String STATE_WAITING = "waiting";

            private Companion() {
            }
        }
    }

    public MatterNotifyCommissionParams(@NotNull String str, @Nullable String str2, boolean z10) {
        f0.p(str, "matterIotNodeId");
        this.matterIotNodeId = str;
        this.state = str2;
        this.appSkipCommissionComplete = z10;
    }

    public static /* synthetic */ MatterNotifyCommissionParams copy$default(MatterNotifyCommissionParams matterNotifyCommissionParams, String str, String str2, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = matterNotifyCommissionParams.matterIotNodeId;
        }
        if ((i10 & 2) != 0) {
            str2 = matterNotifyCommissionParams.state;
        }
        if ((i10 & 4) != 0) {
            z10 = matterNotifyCommissionParams.appSkipCommissionComplete;
        }
        return matterNotifyCommissionParams.copy(str, str2, z10);
    }

    @NotNull
    public final String component1() {
        return this.matterIotNodeId;
    }

    @Nullable
    public final String component2() {
        return this.state;
    }

    public final boolean component3() {
        return this.appSkipCommissionComplete;
    }

    @NotNull
    public final MatterNotifyCommissionParams copy(@NotNull String str, @Nullable String str2, boolean z10) {
        f0.p(str, "matterIotNodeId");
        return new MatterNotifyCommissionParams(str, str2, z10);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MatterNotifyCommissionParams)) {
            return false;
        }
        MatterNotifyCommissionParams matterNotifyCommissionParams = (MatterNotifyCommissionParams) obj;
        return f0.g(this.matterIotNodeId, matterNotifyCommissionParams.matterIotNodeId) && f0.g(this.state, matterNotifyCommissionParams.state) && this.appSkipCommissionComplete == matterNotifyCommissionParams.appSkipCommissionComplete;
    }

    public final boolean getAppSkipCommissionComplete() {
        return this.appSkipCommissionComplete;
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
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        boolean z10 = this.appSkipCommissionComplete;
        if (z10) {
            z10 = true;
        }
        return hashCode2 + (z10 ? 1 : 0);
    }

    @NotNull
    public String toString() {
        return "MatterNotifyCommissionParams(matterIotNodeId=" + this.matterIotNodeId + ", state=" + this.state + ", appSkipCommissionComplete=" + this.appSkipCommissionComplete + ')';
    }
}
