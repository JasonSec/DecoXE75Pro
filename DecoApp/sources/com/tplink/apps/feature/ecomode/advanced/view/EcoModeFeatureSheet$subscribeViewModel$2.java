package com.tplink.apps.feature.ecomode.advanced.view;

import android.content.Context;
import com.tplink.apps.design.c;
import com.tplink.design.dialog.b;
import com.tplink.design.topbar.TPTopBar;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Lkotlin/d1;", "a", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 7, 1})
final class EcoModeFeatureSheet$subscribeViewModel$2 extends Lambda implements l<Boolean, d1> {
    final /* synthetic */ EcoModeFeatureSheet this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    EcoModeFeatureSheet$subscribeViewModel$2(EcoModeFeatureSheet ecoModeFeatureSheet) {
        super(1);
        this.this$0 = ecoModeFeatureSheet;
    }

    public final void a(@Nullable Boolean bool) {
        if (bool == null) {
            TPTopBar T3 = this.this$0.W0();
            if (T3 != null) {
                T3.setEndOptionLoadingIndicatorVisible(true);
                return;
            }
            return;
        }
        TPTopBar T32 = this.this$0.W0();
        if (T32 != null) {
            T32.setEndOptionLoadingIndicatorVisible(false);
        }
        if (f0.g(bool, Boolean.TRUE)) {
            this.this$0.dismiss();
        } else if (f0.g(bool, Boolean.FALSE)) {
            b.a aVar = b.f46261a;
            Context requireContext = this.this$0.requireContext();
            f0.o(requireContext, "requireContext()");
            b.a.v(aVar, requireContext, Integer.valueOf(c.k.common_failed), (CharSequence) null, 4, (Object) null);
            TPTopBar T33 = this.this$0.W0();
            if (T33 != null) {
                T33.setEndOptionLoadingIndicatorVisible(false);
            }
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Boolean) obj);
        return d1.f92397a;
    }
}
