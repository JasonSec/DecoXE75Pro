package com.tplink.lib.networktoolsbox.common.utils;

import com.tplink.lib.networktoolsbox.common.model.TpToolsErrorCode;
import java.net.ConnectException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import javax.net.ssl.SSLException;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import retrofit2.HttpException;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\b"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/utils/d;", "", "", "e", "Lcom/tplink/lib/networktoolsbox/common/model/TpToolsErrorCode;", "a", "<init>", "()V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class d {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final d f54053a = new d();

    private d() {
    }

    @NotNull
    public final TpToolsErrorCode a(@NotNull Throwable th2) {
        f0.p(th2, "e");
        if (!(th2 instanceof HttpException) && !(th2 instanceof ConnectException) && !(th2 instanceof SSLException)) {
            if ((th2 instanceof SocketTimeoutException) || (th2 instanceof UnknownHostException)) {
                return TpToolsErrorCode.NETWORK_TIMEOUT;
            }
            if (th2 instanceof TpToolsErrMsg) {
                return ((TpToolsErrMsg) th2).getCode();
            }
            if (th2 instanceof TypeCastException) {
                return TpToolsErrorCode.TYPE_CAST_EXCEPTION_NULL_TO_NONE_NULL;
            }
        }
        return TpToolsErrorCode.CONNECT_FAIL;
    }
}
