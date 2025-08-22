package com.tplink.lib.networktoolsbox.ui.vpn.view;

import android.os.Bundle;
import android.view.View;
import com.google.android.material.card.MaterialCardView;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.common.utils.extend.ExtensionKt;
import com.tplink.lib.networktoolsbox.ui.vpn.viewModel.VPNViewModel;
import ic.q0;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\u001a\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\u0012\u0010\n\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016R\u0016\u0010\u000e\u001a\u00020\u000b8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\f\u0010\rR\u001b\u0010\u0014\u001a\u00020\u000f8BX\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0017"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/vpn/view/VPNPurchaseFragment;", "Lcom/tplink/design/bottomsheet/TPModalBottomSheet;", "Lkotlin/d1;", "J2", "L2", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "L1", "onCreate", "Lic/q0;", "X", "Lic/q0;", "mBinding", "Lcom/tplink/lib/networktoolsbox/ui/vpn/viewModel/VPNViewModel;", "Y", "Lkotlin/p;", "I2", "()Lcom/tplink/lib/networktoolsbox/ui/vpn/viewModel/VPNViewModel;", "mViewModel", "<init>", "()V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class VPNPurchaseFragment extends TPModalBottomSheet {
    private q0 X;
    @NotNull
    private final p Y = r.a(new VPNPurchaseFragment$mViewModel$2(this));

    /* access modifiers changed from: private */
    public final VPNViewModel I2() {
        return (VPNViewModel) this.Y.getValue();
    }

    private final void J2() {
        Y1(TPModalBottomSheet.ScreenType.AUTO_HEIGHT_SCREEN);
        X1(true);
        Z1(Integer.valueOf(c.s.ThemeOverlay_NetworkTools_BottomSheetDialog));
        S1(Integer.valueOf(c.l.tools_fragment_vpn_purchase));
        u2(Integer.valueOf(c.h.tools_bitmap_icon_about));
        k2(Integer.valueOf(c.h.tools_close_black_normal));
        V1(new b(this));
    }

    /* access modifiers changed from: private */
    public static final void K2(VPNPurchaseFragment vPNPurchaseFragment, TPModalBottomSheet tPModalBottomSheet) {
        f0.p(vPNPurchaseFragment, "this$0");
        f0.p(tPModalBottomSheet, "it");
        vPNPurchaseFragment.dismiss();
    }

    private final void L2() {
        q0 q0Var = this.X;
        if (q0Var == null) {
            f0.S("mBinding");
            q0Var = null;
        }
        MaterialCardView materialCardView = q0Var.f66696c;
        f0.o(materialCardView, "mBinding.vpn1Card");
        ExtensionKt.W(materialCardView, new VPNPurchaseFragment$initView$1(this, (kotlin.coroutines.c<? super VPNPurchaseFragment$initView$1>) null));
        q0 q0Var2 = this.X;
        if (q0Var2 == null) {
            f0.S("mBinding");
            q0Var2 = null;
        }
        MaterialCardView materialCardView2 = q0Var2.f66698e;
        f0.o(materialCardView2, "mBinding.vpn2Card");
        ExtensionKt.W(materialCardView2, new VPNPurchaseFragment$initView$2(this, (kotlin.coroutines.c<? super VPNPurchaseFragment$initView$2>) null));
    }

    public void L1(@NotNull View view, @Nullable Bundle bundle) {
        f0.p(view, "view");
        super.L1(view, bundle);
        q0 a10 = q0.a(view);
        f0.o(a10, "bind(view)");
        this.X = a10;
        L2();
    }

    public void onCreate(@Nullable Bundle bundle) {
        J2();
        super.onCreate(bundle);
    }
}
