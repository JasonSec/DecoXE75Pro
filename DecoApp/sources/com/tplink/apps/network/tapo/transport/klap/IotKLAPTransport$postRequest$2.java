package com.tplink.apps.network.tapo.transport.klap;

import com.tplink.apps.network.tapo.TPIoTRequest;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import retrofit2.HttpException;
import td.a;

@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "invoke", "(Ljava/lang/Throwable;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class IotKLAPTransport$postRequest$2 extends Lambda implements l<Throwable, d1> {
    final /* synthetic */ TPIoTRequest<T> $request;
    final /* synthetic */ IotKLAPTransport this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    IotKLAPTransport$postRequest$2(IotKLAPTransport iotKLAPTransport, TPIoTRequest<T> tPIoTRequest) {
        super(1);
        this.this$0 = iotKLAPTransport;
        this.$request = tPIoTRequest;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Throwable) obj);
        return d1.f92397a;
    }

    public final void invoke(Throwable th2) {
        this.this$0.resetSessionInfo();
        int i10 = 0;
        if (this.this$0.isTransportNotAvailableException(th2)) {
            this.this$0.setAvailable(false);
        }
        if ((th2 instanceof HttpException) && ((HttpException) th2).code() == 403) {
            TPIoTRequest<T> tPIoTRequest = this.$request;
            if (tPIoTRequest != null) {
                i10 = tPIoTRequest.hashCode();
            }
            a.g(IotKLAPTransport.TAG, "forbidden: request@[" + i10 + ']');
        }
    }
}
