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
final class DpiQosClientInitFragment$subscribeViewModel$1 extends Lambda implements l<Boolean, d1> {
    final /* synthetic */ DpiQosClientInitFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DpiQosClientInitFragment$subscribeViewModel$1(DpiQosClientInitFragment dpiQosClientInitFragment) {
        super(1);
        this.this$0 = dpiQosClientInitFragment;
    }

    public final void a(@Nullable Boolean bool) {
        Boolean bool2 = Boolean.TRUE;
        if (f0.g(bool, bool2)) {
            if (this.this$0.f38450p) {
                this.this$0.M1().c0().n(bool2);
            } else {
                DpiQosClientInitFragment.F1(this.this$0).f48439b.setInProgress(false);
            }
            this.this$0.M1().a0().n(bool2);
            this.this$0.t1().O();
        } else if (f0.g(bool, Boolean.FALSE)) {
            if (this.this$0.f38450p) {
                this.this$0.M1().c0().n(bool2);
            } else {
                DpiQosClientInitFragment.F1(this.this$0).f48439b.setInProgress(false);
            }
            if (this.this$0.M1().V()) {
                b.a aVar = b.f46261a;
                Context requireContext = this.this$0.requireContext();
                f0.o(requireContext, "requireContext()");
                b.a.v(aVar, requireContext, (Integer) null, (CharSequence) null, 6, (Object) null);
            }
        } else if (this.this$0.f38450p) {
            this.this$0.M1().c0().n(null);
        } else {
            DpiQosClientInitFragment.F1(this.this$0).f48439b.setInProgress(true);
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Boolean) obj);
        return d1.f92397a;
    }
}
