package com.tplink.apps.network.tapo.transport.klap;

import com.tplink.apps.network.tapo.TPIoTRequest;
import com.tplink.apps.network.tapo.b;
import com.tplink.apps.network.tapo.bean.common.IoTDataWrapper;
import com.tplink.apps.network.tapo.exception.IoTTransportException;
import com.tplink.apps.network.tapo.transport.klap.IotKLAPTransport;
import gm.l;
import io.netty.handler.codec.rtsp.RtspHeaders;
import io.reactivex.e0;
import io.reactivex.z;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import okhttp3.c0;
import okhttp3.x;
import org.jetbrains.annotations.NotNull;
import rd.b;

@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u000b\u001aZ\u0012&\b\u0001\u0012\"\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007 \b*\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00050\u0005 \b*,\u0012&\b\u0001\u0012\"\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007 \b*\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00050\u0005\u0018\u00010\u00040\u0004\"\u0004\b\u0000\u0010\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0004\b\t\u0010\n"}, d2 = {"T", "Lcom/tplink/apps/network/tapo/bean/common/IoTDataWrapper;", "", "seq", "Lio/reactivex/e0;", "Lkotlin/Pair;", "Lokhttp3/e0;", "Lcom/tplink/apps/network/tapo/transport/klap/IotKLAPTransport$SessionInfo;", "kotlin.jvm.PlatformType", "invoke", "(Lcom/tplink/apps/network/tapo/bean/common/IoTDataWrapper;)Lio/reactivex/e0;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class IotKLAPTransport$klapRequest$2 extends Lambda implements l<IoTDataWrapper<Integer>, e0<? extends Pair<? extends okhttp3.e0, ? extends IotKLAPTransport.SessionInfo>>> {
    final /* synthetic */ TPIoTRequest<T> $request;
    final /* synthetic */ IotKLAPTransport this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    IotKLAPTransport$klapRequest$2(IotKLAPTransport iotKLAPTransport, TPIoTRequest<T> tPIoTRequest) {
        super(1);
        this.this$0 = iotKLAPTransport;
        this.$request = tPIoTRequest;
    }

    /* access modifiers changed from: private */
    public static final Pair invoke$lambda$1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (Pair) lVar.invoke(obj);
    }

    public final e0<? extends Pair<okhttp3.e0, IotKLAPTransport.SessionInfo>> invoke(@NotNull IoTDataWrapper<Integer> ioTDataWrapper) {
        f0.p(ioTDataWrapper, RtspHeaders.Values.SEQ);
        if (ioTDataWrapper.getThrowable() != null) {
            return z.error(ioTDataWrapper.getThrowable());
        }
        if (ioTDataWrapper.getData() == null) {
            return z.error((Throwable) new IoTTransportException(-1001, "klap handshake unknown error"));
        }
        Integer data = ioTDataWrapper.getData();
        if (data != null && data.intValue() == -1) {
            return z.error((Throwable) new IoTTransportException(1100, "klap handshake1 failed"));
        }
        byte[] lsk = this.this$0.mSessionInfo.getLsk();
        byte[] copyOf = Arrays.copyOf(lsk, lsk.length);
        f0.o(copyOf, "copyOf(this, size)");
        byte[] ldk = this.this$0.mSessionInfo.getLdk();
        byte[] copyOf2 = Arrays.copyOf(ldk, ldk.length);
        f0.o(copyOf2, "copyOf(this, size)");
        byte[] ivb = this.this$0.mSessionInfo.getIvb();
        byte[] copyOf3 = Arrays.copyOf(ivb, ivb.length);
        f0.o(copyOf3, "copyOf(this, size)");
        f0.o(data, "seqNum");
        final IotKLAPTransport.SessionInfo sessionInfo = new IotKLAPTransport.SessionInfo(copyOf, copyOf2, copyOf3, data.intValue(), false, 16, (u) null);
        try {
            TPIoTRequest<T> tPIoTRequest = this.$request;
            if (tPIoTRequest != null) {
                this.this$0.printRequestLog(tPIoTRequest, data.intValue());
            }
            x d10 = x.d("text/plain");
            IotKLAPTransport iotKLAPTransport = this.this$0;
            String z10 = b.a().z(this.$request);
            f0.o(z10, "getUnifiedGson().toJson(request)");
            c0 f10 = c0.f(d10, iotKLAPTransport.buildRequest(z10, sessionInfo));
            f0.o(f10, "create(MediaType.parse(\"…n(request), sessionInfo))");
            return this.this$0.ioTHttpApi.klapRequest(data.intValue(), f10).map(new k(new l<okhttp3.e0, Pair<? extends okhttp3.e0, ? extends IotKLAPTransport.SessionInfo>>() {
                public final Pair<okhttp3.e0, IotKLAPTransport.SessionInfo> invoke(@NotNull okhttp3.e0 e0Var) {
                    f0.p(e0Var, "it");
                    return new Pair<>(e0Var, sessionInfo);
                }
            }));
        } catch (Exception e10) {
            return z.error((Throwable) new IoTTransportException(b.a.f44713k, "build request failed", e10));
        }
    }
}
