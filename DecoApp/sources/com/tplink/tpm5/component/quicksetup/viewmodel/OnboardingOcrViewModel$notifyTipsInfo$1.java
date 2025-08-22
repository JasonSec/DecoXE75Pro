package com.tplink.tpm5.component.quicksetup.viewmodel;

import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 7, 1})
final class OnboardingOcrViewModel$notifyTipsInfo$1 extends Lambda implements l<Long, d1> {
    final /* synthetic */ boolean $notifyType;
    final /* synthetic */ OnboardingOcrViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    OnboardingOcrViewModel$notifyTipsInfo$1(OnboardingOcrViewModel onboardingOcrViewModel, boolean z10) {
        super(1);
        this.this$0 = onboardingOcrViewModel;
        this.$notifyType = z10;
    }

    public final void a(Long l10) {
        this.this$0.r().n(Boolean.valueOf(this.$notifyType));
        this.this$0.E = false;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Long) obj);
        return d1.f92397a;
    }
}
