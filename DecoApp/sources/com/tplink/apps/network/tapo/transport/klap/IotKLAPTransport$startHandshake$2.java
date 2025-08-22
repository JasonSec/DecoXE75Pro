package com.tplink.apps.network.tapo.transport.klap;

import android.text.TextUtils;
import com.tplink.apps.network.tapo.b;
import com.tplink.apps.network.tapo.bean.common.IoTDataWrapper;
import com.tplink.apps.network.tapo.exception.IoTTransportException;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import okhttp3.e0;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lokhttp3/e0;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "invoke", "(Lokhttp3/e0;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class IotKLAPTransport$startHandshake$2 extends Lambda implements l<e0, d1> {
    final /* synthetic */ IotKLAPTransport this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    IotKLAPTransport$startHandshake$2(IotKLAPTransport iotKLAPTransport) {
        super(1);
        this.this$0 = iotKLAPTransport;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((e0) obj);
        return d1.f92397a;
    }

    public final void invoke(e0 e0Var) {
        try {
            byte[] c10 = e0Var.c();
            IotKLAPTransport iotKLAPTransport = this.this$0;
            f0.o(c10, "content");
            iotKLAPTransport.mDevNonce = ArraysKt___ArraysKt.yu(c10, u.n2(0, 16));
            this.this$0.mDevConfirm = ArraysKt___ArraysKt.yu(c10, u.n2(16, c10.length));
            IotKLAPTransport iotKLAPTransport2 = this.this$0;
            if (TextUtils.equals(iotKLAPTransport2.getSHA256String(iotKLAPTransport2.mergeByte(iotKLAPTransport2.mAppNonce, this.this$0.mDevNonce, this.this$0.mLMK)), KLAPUtils.encodeHexString(this.this$0.mDevConfirm))) {
                IotKLAPTransport iotKLAPTransport3 = this.this$0;
                byte[] decodeHex = KLAPUtils.decodeHex(iotKLAPTransport3.getSHA256String(iotKLAPTransport3.mergeByte(iotKLAPTransport3.mDevNonce, this.this$0.mAppNonce, this.this$0.mLMK)));
                f0.o(decodeHex, "decodeHex(getSHA256Strin…Nonce, mAppNonce, mLMK)))");
                iotKLAPTransport3.mAppConfirm = decodeHex;
                this.this$0.handshake2();
                return;
            }
            this.this$0.isHandShakeExecuted = false;
            this.this$0.resetSessionInfo();
            this.this$0.subject.onNext(new IoTDataWrapper(-1));
        } catch (Exception e10) {
            throw new IoTTransportException(b.a.f44713k, "resolve handshake1 response failed", e10);
        }
    }
}
