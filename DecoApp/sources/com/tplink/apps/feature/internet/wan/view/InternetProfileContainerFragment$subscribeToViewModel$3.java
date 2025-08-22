package com.tplink.apps.feature.internet.wan.view;

import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Ljava/lang/Integer;)V"}, k = 3, mv = {1, 7, 1})
final class InternetProfileContainerFragment$subscribeToViewModel$3 extends Lambda implements l<Integer, d1> {
    final /* synthetic */ InternetProfileContainerFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    InternetProfileContainerFragment$subscribeToViewModel$3(InternetProfileContainerFragment internetProfileContainerFragment) {
        super(1);
        this.this$0 = internetProfileContainerFragment;
    }

    public final void a(Integer num) {
        if (num != null && num.intValue() == 8848) {
            InternetProfileContainerFragment internetProfileContainerFragment = this.this$0;
            f0.o(num, "it");
            internetProfileContainerFragment.R3(num.intValue());
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Integer) obj);
        return d1.f92397a;
    }
}
