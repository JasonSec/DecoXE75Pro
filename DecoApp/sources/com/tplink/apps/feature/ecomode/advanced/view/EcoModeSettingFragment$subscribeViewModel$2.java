package com.tplink.apps.feature.ecomode.advanced.view;

import android.content.Context;
import com.tplink.apps.design.c;
import com.tplink.design.dialog.b;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "b", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 7, 1})
final class EcoModeSettingFragment$subscribeViewModel$2 extends Lambda implements l<Boolean, d1> {
    final /* synthetic */ EcoModeSettingFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    EcoModeSettingFragment$subscribeViewModel$2(EcoModeSettingFragment ecoModeSettingFragment) {
        super(1);
        this.this$0 = ecoModeSettingFragment;
    }

    /* access modifiers changed from: private */
    public static final void c(EcoModeSettingFragment ecoModeSettingFragment) {
        f0.p(ecoModeSettingFragment, "this$0");
        ecoModeSettingFragment.requireActivity().finish();
    }

    public final void b(Boolean bool) {
        f0.o(bool, "it");
        if (bool.booleanValue()) {
            EcoModeSettingFragment.N1(this.this$0).f33540l.w();
            EcoModeSettingFragment.N1(this.this$0).f33549u.setVisibility(8);
            if (!this.this$0.Y1().N2()) {
                b.a aVar = b.f46261a;
                Context requireContext = this.this$0.requireContext();
                f0.o(requireContext, "requireContext()");
                b.a.v(aVar, requireContext, Integer.valueOf(c.k.common_failed), (CharSequence) null, 4, (Object) null);
                this.this$0.J0().postDelayed(new u6(this.this$0), 1000);
            }
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        b((Boolean) obj);
        return d1.f92397a;
    }
}
