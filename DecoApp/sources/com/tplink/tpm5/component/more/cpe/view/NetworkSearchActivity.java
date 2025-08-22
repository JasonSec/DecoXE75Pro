package com.tplink.tpm5.component.more.cpe.view;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.CompoundButton;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.cpe.adapter.j;
import com.tplink.tpm5.component.more.cpe.repository.bo.CpeInternetInfoBean;
import com.tplink.tpm5.component.more.cpe.repository.bo.NetworkSelection;
import com.tplink.tpm5.component.more.cpe.repository.bo.OperatorBean;
import com.tplink.tpm5.component.more.cpe.viewmodel.j1;
import gk.p4;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;
import x2.b;

public class NetworkSearchActivity extends BaseActivity {
    private OperatorBean Q;
    private j S;
    private j1 W;
    private p4 X;
    private boolean Y = false;
    private c Z;

    private void A2() {
        NetworkSelection networkSelection = new NetworkSelection();
        networkSelection.setAuto(true);
        this.W.A(networkSelection);
        this.X.f84348d.getActionSwitch().setStateLoading(true);
    }

    private void C2() {
        if (this.Y) {
            B2();
            return;
        }
        new b(this).m(R.string.advanced_internet_network_search_manual_tips).r(R.string.common_cancel, new q1(this)).B(R.string.common_turn_off, new r1(this)).d(false).O();
        this.Y = true;
    }

    /* access modifiers changed from: private */
    public void D2(CpeInternetInfoBean cpeInternetInfoBean) {
        if (cpeInternetInfoBean != null) {
            this.X.f84348d.getActionSwitch().setStateLoading(false);
            if (cpeInternetInfoBean.getNetworkSelection() == null || cpeInternetInfoBean.getNetworkSelection().isAuto()) {
                E2();
                return;
            }
            this.Q = cpeInternetInfoBean.getNetworkSelection().getOperator();
            F2();
        }
    }

    private void E2() {
        this.X.f84348d.getActionSwitch().setChecked(true);
        this.X.f84352h.setVisibility(0);
        this.X.f84346b.setVisibility(8);
        this.X.f84351g.setVisibility(8);
    }

    private void F2() {
        this.X.f84348d.getActionSwitch().setChecked(false);
        this.X.f84352h.setVisibility(8);
        this.S.l(this.Q);
        if (this.Q != null) {
            this.X.f84346b.setVisibility(0);
            this.X.f84351g.setVisibility(0);
            return;
        }
        this.X.f84346b.setVisibility(8);
        this.X.f84351g.setVisibility(8);
    }

    private void u2() {
        l2(R.string.cpe_profile_carrier);
        j jVar = new j();
        this.S = jVar;
        jVar.setHasStableIds(true);
        this.X.f84350f.setAdapter(this.S);
        this.X.f84348d.getActionSwitch().setOnUserCheckedChangeListener(new s1(this));
        this.X.f84347c.setOnClickListener(new t1(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (z11) {
            this.X.f84348d.getActionSwitch().setChecked(!z10);
            if (z10) {
                A2();
            } else {
                C2();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w2(View view) {
        if (this.Z == null) {
            this.Z = new c();
        }
        if (!this.Z.b(d.b("com/tplink/tpm5/component/more/cpe/view/NetworkSearchActivity", "lambda$initView$1", new Object[]{view}))) {
            B2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x2(DialogInterface dialogInterface) {
        this.X.f84348d.getActionSwitch().setStateLoading(false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y2(DialogInterface dialogInterface, int i10) {
        D2(this.W.l());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z2(DialogInterface dialogInterface, int i10) {
        B2();
    }

    /* access modifiers changed from: protected */
    public void B2() {
        NetworkSearchFragment networkSearchFragment = new NetworkSearchFragment();
        networkSearchFragment.O3(new v1(this));
        networkSearchFragment.show(B0(), NetworkSearchFragment.class.getName());
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        j1 j1Var = (j1) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(t2());
        this.W = j1Var;
        j1Var.m().j(this, new u1(this));
    }

    /* access modifiers changed from: protected */
    public Class<? extends j1> t2() {
        return j1.class;
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        p4 c10 = p4.c(getLayoutInflater());
        this.X = c10;
        setContentView((View) c10.getRoot());
        u2();
    }
}
