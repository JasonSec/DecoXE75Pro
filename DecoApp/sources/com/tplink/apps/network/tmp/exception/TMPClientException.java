package com.tplink.apps.network.tmp.exception;

import com.tplink.tmp.exception.TPGeneralNetworkException;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007R\u0011\u0010\b\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\b\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/tplink/apps/network/tmp/exception/TMPClientException;", "Lcom/tplink/tmp/exception/TPGeneralNetworkException;", "transportType", "", "errCode", "", "errMsg", "(Ljava/lang/String;ILjava/lang/String;)V", "isCloudAgentForcedOffline", "", "()Z", "getTransportType", "()Ljava/lang/String;", "tmp_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class TMPClientException extends TPGeneralNetworkException {
    @NotNull
    private final String transportType;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TMPClientException(@NotNull String str, int i10, @Nullable String str2) {
        super(i10, str2);
        f0.p(str, "transportType");
        this.transportType = str;
    }

    @NotNull
    public final String getTransportType() {
        return this.transportType;
    }

    public final boolean isCloudAgentForcedOffline() {
        return getErrCode() == -1315;
    }
}
