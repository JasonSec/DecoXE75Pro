package com.tplink.apps.feature.voip.viewmodel;

import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "invoke", "(Ljava/lang/Throwable;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class VoIPProfileListViewModel$setVoIPMultiWanInfo$3 extends Lambda implements l<Throwable, d1> {
    final /* synthetic */ VoIPProfileListViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    VoIPProfileListViewModel$setVoIPMultiWanInfo$3(VoIPProfileListViewModel voIPProfileListViewModel) {
        super(1);
        this.this$0 = voIPProfileListViewModel;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Throwable) obj);
        return d1.f92397a;
    }

    public final void invoke(Throwable th2) {
        VoIPProfileListViewModel voIPProfileListViewModel = this.this$0;
        voIPProfileListViewModel.f43597i = voIPProfileListViewModel.f43591c.g(th2);
        VoIPProfileListViewModel voIPProfileListViewModel2 = this.this$0;
        voIPProfileListViewModel2.f43598j = voIPProfileListViewModel2.f43591c.f(th2);
        this.this$0.f43593e.n(Boolean.FALSE);
    }
}
