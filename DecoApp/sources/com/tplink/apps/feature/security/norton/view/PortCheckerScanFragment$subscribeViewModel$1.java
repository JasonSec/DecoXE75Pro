package com.tplink.apps.feature.security.norton.view;

import android.content.Context;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.security.norton.c;
import com.tplink.design.dialog.b;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Lkotlin/d1;", "a", "(Ljava/lang/Integer;)V"}, k = 3, mv = {1, 7, 1})
final class PortCheckerScanFragment$subscribeViewModel$1 extends Lambda implements l<Integer, d1> {
    final /* synthetic */ PortCheckerScanFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PortCheckerScanFragment$subscribeViewModel$1(PortCheckerScanFragment portCheckerScanFragment) {
        super(1);
        this.this$0 = portCheckerScanFragment;
    }

    public final void a(@Nullable Integer num) {
        b.a aVar;
        Context requireContext;
        int i10;
        if (num != null && num.intValue() == -1111) {
            aVar = b.f46261a;
            requireContext = this.this$0.requireContext();
            f0.o(requireContext, "requireContext()");
            i10 = c.g.mp_hs_security_norton_target_host_unreachable;
        } else if (num != null && num.intValue() == -1) {
            aVar = b.f46261a;
            requireContext = this.this$0.requireContext();
            f0.o(requireContext, "requireContext()");
            i10 = c.g.mp_hs_security_norton_target_host_invalid;
        } else {
            aVar = b.f46261a;
            requireContext = this.this$0.requireContext();
            f0.o(requireContext, "requireContext()");
            i10 = c.k.common_failed;
        }
        aVar.u(requireContext, Integer.valueOf(i10), (CharSequence) null);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Integer) obj);
        return d1.f92397a;
    }
}
