package com.tplink.lib.networktoolsbox.ui.wireless_examine.view;

import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 7, 1})
final class ExamHistoryDetailShareFragment$subscribeToViewModel$1 extends Lambda implements l<Boolean, d1> {
    final /* synthetic */ ExamHistoryDetailShareFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ExamHistoryDetailShareFragment$subscribeToViewModel$1(ExamHistoryDetailShareFragment examHistoryDetailShareFragment) {
        super(1);
        this.this$0 = examHistoryDetailShareFragment;
    }

    public final void a(Boolean bool) {
        f0.o(bool, "it");
        if (bool.booleanValue()) {
            ExamHistoryDetailShareFragment.R0(this.this$0).D.setVisibility(0);
            ExamHistoryDetailShareFragment.R0(this.this$0).E.setVisibility(0);
            ExamHistoryDetailShareFragment.R0(this.this$0).f66360z.setVisibility(0);
            ExamHistoryDetailShareFragment.R0(this.this$0).A.setVisibility(0);
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Boolean) obj);
        return d1.f92397a;
    }
}
