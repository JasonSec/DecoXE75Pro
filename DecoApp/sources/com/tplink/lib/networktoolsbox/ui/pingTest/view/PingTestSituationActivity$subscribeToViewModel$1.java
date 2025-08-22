package com.tplink.lib.networktoolsbox.ui.pingTest.view;

import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 7, 1})
final class PingTestSituationActivity$subscribeToViewModel$1 extends Lambda implements l<Boolean, d1> {
    final /* synthetic */ PingTestSituationActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PingTestSituationActivity$subscribeToViewModel$1(PingTestSituationActivity pingTestSituationActivity) {
        super(1);
        this.this$0 = pingTestSituationActivity;
    }

    public final void a(Boolean bool) {
        if (bool == null) {
            PingTestSituationActivity.a3(this.this$0).f66518j.setVisibility(0);
        } else if (bool.booleanValue()) {
            PingTestSituationActivity.a3(this.this$0).f66518j.setVisibility(8);
        } else {
            PingTestSituationActivity.a3(this.this$0).f66518j.setVisibility(0);
            PingTestSituationActivity.a3(this.this$0).f66522n.setVisibility(8);
            return;
        }
        PingTestSituationActivity.a3(this.this$0).f66522n.setVisibility(0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Boolean) obj);
        return d1.f92397a;
    }
}
