package com.tplink.apps.feature.qos.dpi.view;

import android.content.Context;
import com.tplink.apps.feature.qos.dpi.adapter.DpiQosSceneAccelerationAdapter;
import com.tplink.design.dialog.b;
import gm.l;
import java.util.List;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Lkotlin/d1;", "a", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 7, 1})
final class DpiQosSceneAccelerationFragment$subscribeViewModel$2 extends Lambda implements l<Boolean, d1> {
    final /* synthetic */ DpiQosSceneAccelerationFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DpiQosSceneAccelerationFragment$subscribeViewModel$2(DpiQosSceneAccelerationFragment dpiQosSceneAccelerationFragment) {
        super(1);
        this.this$0 = dpiQosSceneAccelerationFragment;
    }

    public final void a(@Nullable Boolean bool) {
        List I1 = this.this$0.O1();
        if (f0.g(bool, Boolean.TRUE)) {
            b.f46261a.d();
            this.this$0.Y1(I1.size());
            DpiQosSceneAccelerationAdapter H1 = this.this$0.f38500q;
            if (H1 != null) {
                H1.j(I1);
            }
        } else if (f0.g(bool, Boolean.FALSE)) {
            b.f46261a.d();
            this.this$0.x1();
        } else if (bool == null) {
            b.a aVar = b.f46261a;
            Context requireContext = this.this$0.requireContext();
            f0.o(requireContext, "requireContext()");
            b.a.A(aVar, requireContext, (Integer) null, (CharSequence) null, (Integer) null, 14, (Object) null);
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Boolean) obj);
        return d1.f92397a;
    }
}
