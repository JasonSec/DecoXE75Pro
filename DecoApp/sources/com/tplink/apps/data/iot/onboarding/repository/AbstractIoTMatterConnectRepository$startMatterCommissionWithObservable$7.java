package com.tplink.apps.data.iot.onboarding.repository;

import gm.l;
import io.reactivex.a;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "status", "Lkotlin/d1;", "a", "(Ljava/lang/Integer;)V"}, k = 3, mv = {1, 7, 1})
final class AbstractIoTMatterConnectRepository$startMatterCommissionWithObservable$7 extends Lambda implements l<Integer, d1> {
    final /* synthetic */ AbstractIoTMatterConnectRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AbstractIoTMatterConnectRepository$startMatterCommissionWithObservable$7(AbstractIoTMatterConnectRepository abstractIoTMatterConnectRepository) {
        super(1);
        this.this$0 = abstractIoTMatterConnectRepository;
    }

    public final void a(Integer num) {
        a b10;
        String T = AbstractIoTMatterConnectRepository.f28467n;
        td.a.e(T, "startCommission:do next: " + num);
        if (num != null && num.intValue() == 1002) {
            b10 = this.this$0.f();
        } else if (num != null && num.intValue() == 1001) {
            b10 = this.this$0.b();
        } else {
            return;
        }
        b10.J0();
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Integer) obj);
        return d1.f92397a;
    }
}
