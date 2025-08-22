package com.tplink.apps.network.tapo.transport.klap;

import com.tplink.apps.network.tapo.bean.common.IoTDataWrapper;
import gm.l;
import io.reactivex.disposables.b;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import td.a;

@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "Lio/reactivex/disposables/b;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "invoke", "(Lio/reactivex/disposables/b;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class IotKLAPTransport$klapRequest$1 extends Lambda implements l<b, d1> {
    final /* synthetic */ IotKLAPTransport this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    IotKLAPTransport$klapRequest$1(IotKLAPTransport iotKLAPTransport) {
        super(1);
        this.this$0 = iotKLAPTransport;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((b) obj);
        return d1.f92397a;
    }

    public final void invoke(b bVar) {
        if (this.this$0.needHandshake()) {
            Object access$getLockObject$p = this.this$0.lockObject;
            IotKLAPTransport iotKLAPTransport = this.this$0;
            synchronized (access$getLockObject$p) {
                if (!iotKLAPTransport.isHandShakeExecuted && iotKLAPTransport.needHandshake()) {
                    a.e(IotKLAPTransport.TAG, "handshake start");
                    iotKLAPTransport.startHandshake();
                    a.e(IotKLAPTransport.TAG, "handshake end");
                } else if (!iotKLAPTransport.needHandshake()) {
                    iotKLAPTransport.subject.onNext(new IoTDataWrapper(Integer.valueOf(iotKLAPTransport.mSeq.incrementAndGet())));
                }
                d1 d1Var = d1.f92397a;
            }
            return;
        }
        this.this$0.subject.onNext(new IoTDataWrapper(Integer.valueOf(this.this$0.mSeq.incrementAndGet())));
    }
}
