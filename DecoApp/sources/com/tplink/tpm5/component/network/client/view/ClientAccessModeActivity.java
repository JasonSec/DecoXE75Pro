package com.tplink.tpm5.component.network.client.view;

import android.content.DialogInterface;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.TextViewCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.w0;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.dialog.b;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.snackbar.TPSnackBar;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.wireless.view.m9;
import com.tplink.tpm5.component.network.client.repository.bo.AccessControlModeBean;
import com.tplink.tpm5.component.network.client.viewmodel.b0;
import gk.a1;
import gk.cn;
import java.util.Objects;
import kotlin.d1;
import sb.c;
import sb.d;

public class ClientAccessModeActivity extends BaseActivity {
    private b0 Q;
    private a1 S;
    private AccessControlModeBean W = new AccessControlModeBean();
    private c X;

    private void A2() {
        l2(R.string.m6_automation_add_new_task_action_complete_thermostat_mode);
        this.S.f80394d.setOnClickListener(new m0(this));
        this.S.f80403m.setOnClickListener(new n0(this));
        this.S.f80405o.setActionCheckedChangeListener(new o0(this));
        this.S.f80409s.setActionCheckedChangeListener(new p0(this));
        this.M.post(new q0(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B2(View view) {
        AccessControlModeBean accessControlModeBean;
        if (this.X == null) {
            this.X = new c();
        }
        if (this.X.b(d.b("com/tplink/tpm5/component/network/client/view/ClientAccessModeActivity", "lambda$initView$0", new Object[]{view})) || (accessControlModeBean = this.W) == null || AccessControlModeBean.Mode.WHITE_LIST.equals(accessControlModeBean.getAccessControlMode())) {
            return;
        }
        if (this.Q.d0()) {
            Q2();
        } else {
            M2(true);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C2(View view) {
        AccessControlModeBean accessControlModeBean;
        if (this.X == null) {
            this.X = new c();
        }
        if (!this.X.b(d.b("com/tplink/tpm5/component/network/client/view/ClientAccessModeActivity", "lambda$initView$1", new Object[]{view})) && (accessControlModeBean = this.W) != null && !AccessControlModeBean.Mode.BLOCK_LIST.equals(accessControlModeBean.getAccessControlMode())) {
            M2(false);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (z11) {
            this.S.f80405o.getActionSwitch().setStateLoading(true);
            this.S.f80405o.getActionSwitch().setClickable(false);
            N2(true, z10, this.S.f80409s.I());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (z11) {
            this.S.f80409s.getActionSwitch().setStateLoading(true);
            this.S.f80409s.getActionSwitch().setClickable(false);
            N2(true, this.S.f80405o.I(), z10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G2(boolean z10, DialogInterface dialogInterface, int i10) {
        if (!z10) {
            b.l(this);
            N2(false, false, true);
        } else if (this.Q.b0()) {
            P2();
        } else {
            b.l(this);
            N2(true, this.S.f80405o.I(), this.S.f80409s.I());
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ d1 H2(TPSnackBar.a aVar) {
        aVar.U(true);
        aVar.L(true);
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I2(Boolean bool) {
        if (bool != null) {
            b.d();
            this.S.f80409s.getActionSwitch().setStateLoading(false);
            this.S.f80405o.getActionSwitch().setStateLoading(false);
            L2();
            if (bool.booleanValue()) {
                this.Q.J0();
                return;
            }
            ConstraintLayout b10 = this.S.getRoot();
            AccessControlModeBean accessControlModeBean = this.W;
            TPSnackBar.p(b10, getString((accessControlModeBean == null || !AccessControlModeBean.Mode.WHITE_LIST.equals(accessControlModeBean.getAccessControlMode())) ? R.string.switch_to_block_list_mode_failed : R.string.switch_to_allow_list_mode_failed), new g0());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J2(TPModalBottomSheet tPModalBottomSheet, View view) {
        if (this.X == null) {
            this.X = new c();
        }
        if (!this.X.b(d.b("com/tplink/tpm5/component/network/client/view/ClientAccessModeActivity", "lambda$showSwitchAllowListModeFragment$6", new Object[]{view}))) {
            ClientWhiteListSelectGuideFragment Z3 = ClientWhiteListSelectGuideFragment.Z3();
            Z3.setCancelable(false);
            Z3.show(B0(), ClientWhiteListSelectGuideFragment.class.getName());
            Objects.requireNonNull(tPModalBottomSheet);
            Z3.d4(new l0(tPModalBottomSheet));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K2(TPModalBottomSheet tPModalBottomSheet, View view) {
        cn.a(view).f81096c.setOnClickListener(new h0(this, tPModalBottomSheet));
    }

    private void L2() {
        if (g.q(this)) {
            this.S.f80405o.getActionSwitch().setClickable(false);
            this.S.f80409s.getActionSwitch().setClickable(false);
        }
    }

    private void M2(boolean z10) {
        new x2.b(this).J(z10 ? R.string.switch_to_allow_list_mode : R.string.switch_to_block_list_mode_dialog_title).m(z10 ? R.string.switch_to_allow_list_mode_tip1 : R.string.switch_to_block_list_mode_dialog_tip).r(R.string.common_cancel, new j0()).B(R.string.iot_lights_device_not_compatible_continue_text, new k0(this, z10)).O();
    }

    private void N2(boolean z10, boolean z11, boolean z12) {
        if (this.W == null) {
            this.W = new AccessControlModeBean();
        }
        if (z10) {
            this.W.setAccessControlMode(AccessControlModeBean.Mode.WHITE_LIST);
            this.W.setGuestNetworkAccess(Boolean.valueOf(z11));
            this.W.setNewDeviceNotify(Boolean.valueOf(z12));
        } else {
            this.W.setAccessControlMode(AccessControlModeBean.Mode.BLOCK_LIST);
        }
        this.Q.G0(this.W);
    }

    private void P2() {
        ClientWhiteListSelectGuideFragment Z3 = ClientWhiteListSelectGuideFragment.Z3();
        Z3.setCancelable(false);
        Z3.show(B0(), ClientWhiteListSelectGuideFragment.class.getName());
    }

    private void Q2() {
        new TPModalBottomSheet.Builder().u(TPModalBottomSheet.ScreenType.FULL_SCREEN).h(false).m(R.drawable.mp_svg_nav_cross).j(R.string.talkback_close).s(new m9()).f(R.layout.sheet_client_allow_list_mode_guide).g(new f0(this)).L(B0(), "sheet_client_allow_list_mode_guide");
    }

    /* access modifiers changed from: private */
    public void R2(AccessControlModeBean accessControlModeBean) {
        if (accessControlModeBean != null) {
            this.W = accessControlModeBean;
            T2(AccessControlModeBean.Mode.WHITE_LIST.equals(accessControlModeBean.getAccessControlMode()));
            boolean z10 = true;
            this.S.f80405o.setActionChecked(accessControlModeBean.getGuestNetworkAccess() != null && accessControlModeBean.getGuestNetworkAccess().booleanValue());
            TPSingleLineItemView tPSingleLineItemView = this.S.f80409s;
            if (accessControlModeBean.getNewDeviceNotify() == null || !accessControlModeBean.getNewDeviceNotify().booleanValue()) {
                z10 = false;
            }
            tPSingleLineItemView.setActionChecked(z10);
        }
    }

    private void S2(boolean z10) {
        this.S.f80394d.setSelected(z10);
        this.S.f80403m.setSelected(!z10);
    }

    private void T2(boolean z10) {
        int i10 = 2132018654;
        int i11 = 2132018650;
        TextView textView = this.S.f80401k;
        if (z10) {
            TextViewCompat.E(textView, 2132018650);
            TextViewCompat.E(this.S.f80400j, 2132018654);
            TextViewCompat.E(this.S.f80397g, 2132018665);
            TextViewCompat.E(this.S.f80396f, 2132018662);
        } else {
            TextViewCompat.E(textView, 2132018665);
            TextViewCompat.E(this.S.f80400j, 2132018662);
            TextViewCompat.E(this.S.f80397g, 2132018650);
            TextViewCompat.E(this.S.f80396f, 2132018654);
        }
        S2(z10);
        this.S.f80393c.setVisibility(z10 ? 0 : 8);
        this.S.f80403m.setSelected(!z10);
        this.S.f80394d.setSelected(z10);
        ImageView imageView = this.S.f80402l;
        int i12 = R.drawable.svg_radio_unselected;
        imageView.setImageResource(z10 ? R.drawable.svg_radio_unselected : R.drawable.svg_checkbox_unselected);
        ImageView imageView2 = this.S.f80398h;
        if (z10) {
            i12 = R.drawable.svg_checkbox_unselected;
        }
        imageView2.setImageResource(i12);
        this.S.f80399i.setImageResource(z10 ? R.drawable.svg_block_list_mode_unselected : R.drawable.svg_block_list_mode_selected);
        this.S.f80395e.setImageResource(z10 ? R.drawable.svg_allow_list_mode_selected : R.drawable.svg_allow_list_mode_unselected);
        TextViewCompat.E(this.S.f80401k, z10 ? 2132018650 : 2132018665);
        TextView textView2 = this.S.f80397g;
        if (z10) {
            i11 = 2132018665;
        }
        TextViewCompat.E(textView2, i11);
        TextViewCompat.E(this.S.f80400j, z10 ? 2132018654 : 2132018662);
        TextView textView3 = this.S.f80396f;
        if (z10) {
            i10 = 2132018662;
        }
        TextViewCompat.E(textView3, i10);
    }

    /* access modifiers changed from: private */
    public void z2() {
        TPConstraintCardView tPConstraintCardView;
        int height = this.S.f80403m.getHeight();
        int height2 = this.S.f80394d.getHeight();
        if (height > height2) {
            ViewGroup.LayoutParams layoutParams = this.S.f80394d.getLayoutParams();
            layoutParams.height = height;
            this.S.f80394d.setLayoutParams(layoutParams);
            tPConstraintCardView = this.S.f80394d;
        } else if (height < height2) {
            ViewGroup.LayoutParams layoutParams2 = this.S.f80403m.getLayoutParams();
            layoutParams2.height = height2;
            this.S.f80403m.setLayoutParams(layoutParams2);
            tPConstraintCardView = this.S.f80403m;
        } else {
            return;
        }
        tPConstraintCardView.invalidate();
    }

    public void O2() {
        this.Q.F().j(this, new d0(this));
        this.Q.Z().j(this, new i0(this));
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.Q = (b0) new w0((androidx.lifecycle.a1) this, (w0.b) new i((FragmentActivity) this)).a(b0.class);
        A2();
        this.Q.U();
        O2();
        com.tplink.design.util.accessibility.d g10 = g.g(this.S.f80403m).g();
        TPConstraintCardView tPConstraintCardView = this.S.f80403m;
        Objects.requireNonNull(tPConstraintCardView);
        g10.f(new e0(tPConstraintCardView));
        com.tplink.design.util.accessibility.d g11 = g.g(this.S.f80394d).g();
        TPConstraintCardView tPConstraintCardView2 = this.S.f80394d;
        Objects.requireNonNull(tPConstraintCardView2);
        g11.f(new e0(tPConstraintCardView2));
    }

    public void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        z2();
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable Bundle bundle) {
        a1 c10 = a1.c(getLayoutInflater());
        this.S = c10;
        setContentView((View) c10.getRoot());
    }
}
