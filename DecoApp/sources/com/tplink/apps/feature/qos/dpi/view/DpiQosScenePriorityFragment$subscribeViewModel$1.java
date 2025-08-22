package com.tplink.apps.feature.qos.dpi.view;

import android.content.Context;
import com.tplink.design.dialog.b;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Lkotlin/d1;", "a", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 7, 1})
final class DpiQosScenePriorityFragment$subscribeViewModel$1 extends Lambda implements l<Boolean, d1> {
    final /* synthetic */ DpiQosScenePriorityFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DpiQosScenePriorityFragment$subscribeViewModel$1(DpiQosScenePriorityFragment dpiQosScenePriorityFragment) {
        super(1);
        this.this$0 = dpiQosScenePriorityFragment;
    }

    public final void a(@Nullable Boolean bool) {
        if (f0.g(bool, Boolean.TRUE)) {
            DpiQosScenePriorityFragment.B1(this.this$0).f48530b.setInProgress(false);
            this.this$0.D1().a0().n(Boolean.valueOf(!this.this$0.D1().V()));
            this.this$0.t1().O();
        } else if (f0.g(bool, Boolean.FALSE)) {
            DpiQosScenePriorityFragment.B1(this.this$0).f48530b.setInProgress(false);
            if (this.this$0.D1().V()) {
                b.a aVar = b.f46261a;
                Context requireContext = this.this$0.requireContext();
                f0.o(requireContext, "requireContext()");
                b.a.v(aVar, requireContext, (Integer) null, (CharSequence) null, 6, (Object) null);
            }
        } else {
            DpiQosScenePriorityFragment.B1(this.this$0).f48530b.setInProgress(!this.this$0.D1().V());
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Boolean) obj);
        return d1.f92397a;
    }
}
