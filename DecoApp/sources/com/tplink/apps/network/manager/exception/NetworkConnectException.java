package com.tplink.apps.network.manager.exception;

import com.tplink.cloud.define.CloudException;
import com.tplink.tmp.transport.tls.TlsTransportLayerException;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u0000 \u00122\u00020\u0001:\u0001\u0013B+\b\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\r\u0010\u000eB\u001b\b\u0016\u0012\u0006\u0010\u000f\u001a\u00020\u0001\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\r\u0010\u0010B\u001b\b\u0016\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\r\u0010\u0011J\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/tplink/apps/network/manager/exception/NetworkConnectException;", "Lcom/tplink/cloud/define/CloudException;", "Lcom/tplink/apps/network/manager/exception/LoginErrResult;", "getLoginErrResult", "", "tag", "Ljava/lang/Object;", "getTag", "()Ljava/lang/Object;", "", "errCode", "", "msg", "<init>", "(ILjava/lang/String;Ljava/lang/Object;)V", "exception", "(Lcom/tplink/cloud/define/CloudException;Ljava/lang/Object;)V", "(ILjava/lang/Object;)V", "Companion", "a", "manager_release"}, k = 1, mv = {1, 7, 1})
public final class NetworkConnectException extends CloudException {
    @NotNull
    public static final a Companion = new a((u) null);
    public static final int ERR_CLOUD_CONNECT_UNAVAILABLE = 13;
    public static final int ERR_CLOUD_UNAVAILABLE = 3;
    public static final int ERR_GET_NO_DEVICE = 5;
    public static final int ERR_GET_TOO_MORE_DEVICE = 4;
    public static final int ERR_INVALID_CREDENTIALS = 6;
    public static final int ERR_TARGET_NETWORK_DELETED = 8;
    public static final int ERR_TARGET_NETWORK_GATEWAY_DISCONNECTED = 9;
    @NotNull
    public static final String LOCAL_CONNECTION_UN_SUPPORT_TDP_VERSION = "LOCAL_CONNECTION_UN_SUPPORT_TDP_VERSION";
    @Nullable
    private final transient Object tag;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\t\u0010\u0004R\u0014\u0010\n\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\n\u0010\u0004R\u0014\u0010\f\u001a\u00020\u000b8\u0006XT¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/tplink/apps/network/manager/exception/NetworkConnectException$a;", "", "", "ERR_CLOUD_CONNECT_UNAVAILABLE", "I", "ERR_CLOUD_UNAVAILABLE", "ERR_GET_NO_DEVICE", "ERR_GET_TOO_MORE_DEVICE", "ERR_INVALID_CREDENTIALS", "ERR_TARGET_NETWORK_DELETED", "ERR_TARGET_NETWORK_GATEWAY_DISCONNECTED", "", "LOCAL_CONNECTION_UN_SUPPORT_TDP_VERSION", "Ljava/lang/String;", "<init>", "()V", "manager_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    @JvmOverloads
    public NetworkConnectException() {
        this(0, (String) null, (Object) null, 7, (u) null);
    }

    @JvmOverloads
    public NetworkConnectException(int i10) {
        this(i10, (String) null, (Object) null, 6, (u) null);
    }

    public NetworkConnectException(int i10, @Nullable Object obj) {
        this(i10, (String) null, obj);
    }

    @JvmOverloads
    public NetworkConnectException(int i10, @Nullable String str) {
        this(i10, str, (Object) null, 4, (u) null);
    }

    @JvmOverloads
    public NetworkConnectException(int i10, @Nullable String str, @Nullable Object obj) {
        super(i10, str);
        this.tag = obj;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ NetworkConnectException(int i10, String str, Object obj, int i11, u uVar) {
        this((i11 & 1) != 0 ? 0 : i10, (i11 & 2) != 0 ? null : str, (i11 & 4) != 0 ? null : obj);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public NetworkConnectException(@NotNull CloudException cloudException, @Nullable Object obj) {
        this(cloudException.getErrCode(), cloudException.getMsg(), obj);
        f0.p(cloudException, "exception");
    }

    @Nullable
    public final LoginErrResult getLoginErrResult() {
        Object obj = this.tag;
        if (obj instanceof TlsTransportLayerException) {
            return ta.a.c((TlsTransportLayerException) obj);
        }
        if (obj instanceof String) {
            return ta.a.d((String) obj);
        }
        return null;
    }

    @Nullable
    public final Object getTag() {
        return this.tag;
    }
}
