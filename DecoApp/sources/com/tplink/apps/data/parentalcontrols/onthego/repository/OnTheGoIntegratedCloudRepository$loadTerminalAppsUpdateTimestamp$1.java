package com.tplink.apps.data.parentalcontrols.onthego.repository;

import com.tplink.apps.extensions.livedata.SingleLiveEvent2;
import com.tplink.apps.extensions.resource.k;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 7, 1})
final class OnTheGoIntegratedCloudRepository$loadTerminalAppsUpdateTimestamp$1 extends Lambda implements l<Long, d1> {
    final /* synthetic */ OnTheGoIntegratedCloudRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    OnTheGoIntegratedCloudRepository$loadTerminalAppsUpdateTimestamp$1(OnTheGoIntegratedCloudRepository onTheGoIntegratedCloudRepository) {
        super(1);
        this.this$0 = onTheGoIntegratedCloudRepository;
    }

    public final void a(Long l10) {
        SingleLiveEvent2<k<Long>> t12 = this.this$0.t1();
        k.a aVar = k.f29754e;
        f0.o(l10, "it");
        t12.n(aVar.g(l10));
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Long) obj);
        return d1.f92397a;
    }
}
