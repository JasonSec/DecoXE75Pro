package com.tplink.apps.feature.parentalcontrols.athome.view;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.util.accessibility.g;
import dagger.hilt.android.AndroidEntryPoint;
import g8.a2;
import sb.c;
import sb.d;

@AndroidEntryPoint
public class ParentControlRandomMacGuideFragment extends d0<a2> {

    /* renamed from: x2  reason: collision with root package name */
    private DialogInterface.OnDismissListener f36251x2;

    /* renamed from: y2  reason: collision with root package name */
    private c f36252y2;

    private void C3() {
        ((a2) this.Y).f47135c.setOnClickListener(new h1(this));
        ((a2) this.Y).f47138f.setOnClickListener(new i1(this));
        g.g(((a2) this.Y).f47135c).g().r(new j1(this));
        g.x(W0(), ((a2) this.Y).f47141i);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void D3(TPModalBottomSheet tPModalBottomSheet) {
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E3(TPModalBottomSheet tPModalBottomSheet) {
        dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F3(View view) {
        if (this.f36252y2 == null) {
            this.f36252y2 = new c();
        }
        if (!this.f36252y2.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/ParentControlRandomMacGuideFragment", "lambda$initView$2", new Object[]{view}))) {
            J3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G3(View view) {
        if (this.f36252y2 == null) {
            this.f36252y2 = new c();
        }
        if (!this.f36252y2.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/ParentControlRandomMacGuideFragment", "lambda$initView$3", new Object[]{view}))) {
            dismiss();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String H3() {
        return ((a2) this.Y).f47134b.getText().toString();
    }

    private void J3() {
        startActivity(new Intent(requireContext(), ParentControlRandomMacActivity.class));
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: B3 */
    public a2 G2(@NonNull View view, @Nullable Bundle bundle) {
        return a2.a(view);
    }

    public void I3(DialogInterface.OnDismissListener onDismissListener) {
        this.f36251x2 = onDismissListener;
    }

    /* access modifiers changed from: protected */
    public void K3() {
        DialogInterface.OnDismissListener onDismissListener = this.f36251x2;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(getDialog());
        }
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        u2(Integer.valueOf(c.C0330c.svg_info_ring));
        z2(true);
        Boolean bool = Boolean.FALSE;
        r2(bool);
        k2(Integer.valueOf(c.f.mp_svg_cross_circle));
        g2(Integer.valueOf(c.k.common_close));
        S1(Integer.valueOf(c.e.sheet_parent_control_random_mac_guide));
        U1(bool);
        b2(new f1());
        V1(new g1(this));
    }

    public void onDismiss(@NonNull DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        K3();
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        C3();
    }
}
