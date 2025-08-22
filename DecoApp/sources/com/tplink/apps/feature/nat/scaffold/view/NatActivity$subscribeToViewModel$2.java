package com.tplink.apps.feature.nat.scaffold.view;

import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Lkotlin/d1;", "a", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 7, 1})
final class NatActivity$subscribeToViewModel$2 extends Lambda implements l<Boolean, d1> {
    final /* synthetic */ NatActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    NatActivity$subscribeToViewModel$2(NatActivity natActivity) {
        super(1);
        this.this$0 = natActivity;
    }

    public final void a(@Nullable Boolean bool) {
        if (f0.g(bool, Boolean.TRUE)) {
            NatActivity.n2(this.this$0).f35317b.getActionSwitch().setStateLoading(false);
        } else if (f0.g(bool, Boolean.FALSE)) {
            NatActivity.n2(this.this$0).f35317b.getActionSwitch().setStateLoading(false);
            NatActivity.n2(this.this$0).f35317b.getActionSwitch().toggle();
            this.this$0.x2();
        } else {
            NatActivity.n2(this.this$0).f35317b.getActionSwitch().setStateLoading(true);
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Boolean) obj);
        return d1.f92397a;
    }
}
