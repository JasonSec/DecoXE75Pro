package com.tplink.apps.feature.lan.ip.lanip.view;

import android.content.Context;
import android.view.MenuItem;
import com.tplink.design.dialog.b;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Lkotlin/d1;", "a", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 7, 1})
final class LanFlowControlFragment$subscribeToViewModel$2 extends Lambda implements l<Boolean, d1> {
    final /* synthetic */ LanFlowControlFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    LanFlowControlFragment$subscribeToViewModel$2(LanFlowControlFragment lanFlowControlFragment) {
        super(1);
        this.this$0 = lanFlowControlFragment;
    }

    public final void a(@Nullable Boolean bool) {
        if (bool == null) {
            MenuItem x12 = this.this$0.f32104o;
            if (x12 != null) {
                this.this$0.N1(x12);
            }
            b.a aVar = b.f46261a;
            Context requireContext = this.this$0.requireContext();
            f0.o(requireContext, "requireContext()");
            b.a.A(aVar, requireContext, (Integer) null, (CharSequence) null, (Integer) null, 14, (Object) null);
        } else if (f0.g(bool, Boolean.TRUE)) {
            MenuItem x13 = this.this$0.f32104o;
            if (x13 != null) {
                this.this$0.O1(x13);
            }
            b.f46261a.d();
            this.this$0.z0();
        } else if (f0.g(bool, Boolean.FALSE)) {
            b.f46261a.d();
            MenuItem x14 = this.this$0.f32104o;
            if (x14 != null) {
                this.this$0.O1(x14);
            }
            this.this$0.M1();
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Boolean) obj);
        return d1.f92397a;
    }
}
