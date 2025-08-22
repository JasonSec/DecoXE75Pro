package com.tplink.apps.feature.ecomode.advanced.view;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentManager;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.advanced.ecomode.c;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.util.accessibility.g;
import j7.i0;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\f\u0010\rJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u001a\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014J\u0012\u0010\n\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014J\u0012\u0010\u000b\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¨\u0006\u000e"}, d2 = {"Lcom/tplink/apps/feature/ecomode/advanced/view/EcoModeAdvancedHelpSmartFragment;", "Lcom/tplink/apps/architecture/BaseMvvmModalSheet;", "Lj7/i0;", "Lkotlin/d1;", "u3", "Landroid/view/View;", "container", "Landroid/os/Bundle;", "savedInstanceState", "t3", "q3", "L2", "<init>", "()V", "ecomode_release"}, k = 1, mv = {1, 7, 1})
public final class EcoModeAdvancedHelpSmartFragment extends BaseMvvmModalSheet<i0> {
    private static c V1;

    private final void u3() {
        ((i0) Y2()).f33378c.setOnClickListener(new a3(this));
        TPUnderlineButton tPUnderlineButton = ((i0) Y2()).f33378c;
        f0.o(tPUnderlineButton, "viewBinding.ecoV2HelpLearnAboutManualModeTv");
        g.g(tPUnderlineButton).g();
    }

    /* access modifiers changed from: private */
    public static final void v3(EcoModeAdvancedHelpSmartFragment ecoModeAdvancedHelpSmartFragment, View view) {
        if (V1 == null) {
            V1 = new c();
        }
        if (!V1.b(d.b("com/tplink/apps/feature/ecomode/advanced/view/EcoModeAdvancedHelpSmartFragment", "initView$lambda$0", new Object[]{view}))) {
            f0.p(ecoModeAdvancedHelpSmartFragment, "this$0");
            EcoModeAdvancedHelpFragment ecoModeAdvancedHelpFragment = new EcoModeAdvancedHelpFragment();
            FragmentManager childFragmentManager = ecoModeAdvancedHelpSmartFragment.getChildFragmentManager();
            f0.o(childFragmentManager, "childFragmentManager");
            ecoModeAdvancedHelpFragment.show(childFragmentManager, EcoModeAdvancedHelpFragment.class.getName());
        }
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        u2(Integer.valueOf(c.f.mp_svg_nav_cross));
        q2(Integer.valueOf(c.k.common_close));
        S1(Integer.valueOf(c.f.mp_ad_sheet_eco_mode_advanced_help_smart));
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        u3();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: t3 */
    public i0 G2(@NotNull View view, @Nullable Bundle bundle) {
        f0.p(view, "container");
        i0 a10 = i0.a(view);
        f0.o(a10, "bind(container)");
        return a10;
    }
}
