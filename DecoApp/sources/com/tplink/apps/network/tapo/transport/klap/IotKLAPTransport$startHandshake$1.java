package com.tplink.apps.network.tapo.transport.klap;

import com.tplink.apps.network.tapo.b;
import com.tplink.apps.network.tapo.exception.IoTTransportException;
import gm.l;
import io.reactivex.disposables.b;
import java.security.SecureRandom;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lio/reactivex/disposables/b;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "invoke", "(Lio/reactivex/disposables/b;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class IotKLAPTransport$startHandshake$1 extends Lambda implements l<b, d1> {
    final /* synthetic */ IotKLAPTransport this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    IotKLAPTransport$startHandshake$1(IotKLAPTransport iotKLAPTransport) {
        super(1);
        this.this$0 = iotKLAPTransport;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((b) obj);
        return d1.f92397a;
    }

    public final void invoke(b bVar) {
        try {
            this.this$0.generateLMK();
            new SecureRandom().nextBytes(this.this$0.mAppNonce);
            this.this$0.isHandShakeExecuted = true;
        } catch (Exception e10) {
            throw new IoTTransportException(b.a.f44713k, "generateLMK failed", e10);
        }
    }
}
