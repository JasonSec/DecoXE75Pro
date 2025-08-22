package com.tplink.apps.network.tapo.transport.klap;

import com.tplink.apps.network.tapo.TPIoTResponse;
import com.tplink.apps.network.tapo.b;
import com.tplink.apps.network.tapo.bean.common.IoTResult;
import com.tplink.apps.network.tapo.exception.IoTTransportException;
import com.tplink.apps.network.tapo.transport.klap.IotKLAPTransport;
import gm.l;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import kotlin.text.d;
import okhttp3.e0;
import org.jetbrains.annotations.NotNull;
import rd.b;

@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\t\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005\"\u0004\b\u0000\u0010\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"T", "Lkotlin/Pair;", "Lokhttp3/e0;", "Lcom/tplink/apps/network/tapo/transport/klap/IotKLAPTransport$SessionInfo;", "responsePair", "Lcom/tplink/apps/network/tapo/TPIoTResponse;", "kotlin.jvm.PlatformType", "invoke", "(Lkotlin/Pair;)Lcom/tplink/apps/network/tapo/TPIoTResponse;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class IotKLAPTransport$postRequest$3 extends Lambda implements l<Pair<? extends e0, ? extends IotKLAPTransport.SessionInfo>, TPIoTResponse> {
    final /* synthetic */ IotKLAPTransport this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    IotKLAPTransport$postRequest$3(IotKLAPTransport iotKLAPTransport) {
        super(1);
        this.this$0 = iotKLAPTransport;
    }

    public final TPIoTResponse invoke(@NotNull Pair<? extends e0, IotKLAPTransport.SessionInfo> pair) {
        f0.p(pair, "responsePair");
        TPIoTResponse tPIoTResponse = new TPIoTResponse();
        String str = null;
        try {
            String decryptContent = this.this$0.decryptContent(((e0) pair.getFirst()).c(), pair.getSecond());
            if (decryptContent != null) {
                byte[] decodeHex = KLAPUtils.decodeHex(decryptContent);
                f0.o(decodeHex, "decodeHex(decryptContent)");
                str = new String(decodeHex, d.f92868b);
            }
            KLAPRequestResponse kLAPRequestResponse = (KLAPRequestResponse) b.a().n(str, KLAPRequestResponse.class);
            IoTResult ioTResult = new IoTResult();
            ioTResult.setErrCode(kLAPRequestResponse.getErrorCode());
            ioTResult.setMsg(kLAPRequestResponse.getErrMsg());
            ioTResult.setResult(kLAPRequestResponse.getResult());
            tPIoTResponse.setErrorCode(kLAPRequestResponse.getErrorCode());
            tPIoTResponse.setErrorMsg(kLAPRequestResponse.getErrMsg());
            tPIoTResponse.setResult(b.a().z(ioTResult));
            return tPIoTResponse;
        } catch (Exception unused) {
            throw new IoTTransportException(b.a.f44713k, "failed to decode TPIotResponse : " + null);
        }
    }
}
