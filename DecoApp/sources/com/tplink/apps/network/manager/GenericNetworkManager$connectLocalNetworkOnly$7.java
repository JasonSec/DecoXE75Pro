package com.tplink.apps.network.manager;

import com.tplink.apps.network.manager.exception.NetworkConnectException;
import com.tplink.tmp.transport.ssh2.SSH2TransportLayerException;
import com.tplink.tmp.transport.tls.TlsTransportLayerException;
import gm.l;
import io.reactivex.a;
import io.reactivex.g;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "t", "Lio/reactivex/g;", "kotlin.jvm.PlatformType", "a", "(Ljava/lang/Throwable;)Lio/reactivex/g;"}, k = 3, mv = {1, 7, 1})
final class GenericNetworkManager$connectLocalNetworkOnly$7 extends Lambda implements l<Throwable, g> {
    final /* synthetic */ Object $loginErrTag;
    final /* synthetic */ GenericNetworkManager this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    GenericNetworkManager$connectLocalNetworkOnly$7(GenericNetworkManager genericNetworkManager, Object obj) {
        super(1);
        this.this$0 = genericNetworkManager;
        this.$loginErrTag = obj;
    }

    /* renamed from: a */
    public final g invoke(@NotNull Throwable th2) {
        NetworkConnectException networkConnectException;
        NetworkConnectException networkConnectException2;
        f0.p(th2, "t");
        if (th2 instanceof NetworkConnectException) {
            networkConnectException = (NetworkConnectException) th2;
        } else {
            if (!(th2 instanceof SSH2TransportLayerException) || ((SSH2TransportLayerException) th2).getErrCode() != -1420) {
                boolean z10 = th2 instanceof TlsTransportLayerException;
                if (!z10 || !this.this$0.k4()) {
                    if (z10) {
                        TlsTransportLayerException tlsTransportLayerException = (TlsTransportLayerException) th2;
                        if (tlsTransportLayerException.getErrCode() == -1613 || tlsTransportLayerException.getErrCode() == -1617 || tlsTransportLayerException.getErrCode() == -1619 || tlsTransportLayerException.getErrCode() == -1620 || tlsTransportLayerException.getErrCode() == -1621 || tlsTransportLayerException.getErrCode() == -1622) {
                            networkConnectException2 = new NetworkConnectException(6, (Object) th2);
                        }
                    }
                    networkConnectException = new NetworkConnectException(6, this.$loginErrTag);
                } else {
                    networkConnectException2 = new NetworkConnectException(6, NetworkConnectException.LOCAL_CONNECTION_UN_SUPPORT_TDP_VERSION, th2);
                }
            } else {
                networkConnectException2 = new NetworkConnectException(6, th2.getMessage(), (Object) null, 4, (u) null);
            }
            networkConnectException = networkConnectException2;
        }
        return a.T(networkConnectException);
    }
}
