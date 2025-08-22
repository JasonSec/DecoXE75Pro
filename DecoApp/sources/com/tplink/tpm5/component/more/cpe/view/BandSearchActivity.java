package com.tplink.tpm5.component.more.cpe.view;

import android.content.DialogInterface;
import android.os.Bundle;
import android.util.Pair;
import android.view.View;
import android.widget.CompoundButton;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.cpe.adapter.b;
import com.tplink.tpm5.component.more.cpe.repository.bo.BandBean;
import com.tplink.tpm5.component.more.cpe.repository.bo.CpeInternetInfoBean;
import com.tplink.tpm5.component.more.cpe.viewmodel.m;
import gk.f0;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

public class BandSearchActivity extends BaseActivity {
    private final List<String> Q = new ArrayList();
    private b S;
    private m W;
    private f0 X;
    private c Y;

    private void A2() {
        BandBean bandBean = new BandBean();
        bandBean.setAuto(Boolean.TRUE);
        this.W.G(bandBean);
        this.X.f81759d.getActionSwitch().setStateLoading(true);
    }

    private void C2() {
        this.W.r().j(this, new d(this));
        this.W.t().j(this, new e(this));
    }

    private void D2() {
        this.X.f81759d.getActionSwitch().setChecked(true);
        this.X.f81763h.setText(R.string.advanced_internet_band_auto_signal_tips);
        this.X.f81759d.setEnabled(true);
        this.X.f81762g.setVisibility(8);
        this.X.f81757b.setVisibility(8);
        this.X.f81763h.setVisibility(0);
    }

    private void E2() {
        this.X.f81759d.getActionSwitch().setChecked(false);
        this.S.j(this.Q);
        this.X.f81759d.setEnabled(true);
        if (!this.Q.isEmpty()) {
            this.X.f81762g.setVisibility(0);
            this.X.f81757b.setVisibility(0);
        } else {
            this.X.f81762g.setVisibility(8);
            this.X.f81757b.setVisibility(8);
        }
        this.X.f81763h.setVisibility(8);
    }

    private void F2(CpeInternetInfoBean cpeInternetInfoBean) {
        if (v2(cpeInternetInfoBean)) {
            D2();
            return;
        }
        this.Q.clear();
        if (!(cpeInternetInfoBean == null || cpeInternetInfoBean.getBandSelection() == null)) {
            this.Q.addAll(cpeInternetInfoBean.getBandSelection().getSelectedList());
        }
        E2();
    }

    /* access modifiers changed from: private */
    public void t2(Pair<Integer, Integer> pair) {
        if (pair == null) {
            this.X.f81759d.getActionSwitch().setStateLoading(true);
        } else if (((Integer) pair.first).intValue() == 1) {
            this.X.f81759d.getActionSwitch().setStateLoading(false);
            nk.b.D(getString(R.string.common_failed), this.X.getRoot());
        } else if (((Integer) pair.first).intValue() == 0) {
            this.X.f81759d.getActionSwitch().setStateLoading(false);
        }
    }

    private void u2() {
        l2(R.string.common_band);
        b bVar = new b();
        this.S = bVar;
        bVar.setHasStableIds(true);
        this.X.f81761f.setAdapter(this.S);
        this.X.f81759d.getActionSwitch().setOnUserCheckedChangeListener(new b(this));
        this.X.f81758c.setOnClickListener(new c(this));
        g.g(this.X.f81758c).g();
    }

    private boolean v2(CpeInternetInfoBean cpeInternetInfoBean) {
        return (cpeInternetInfoBean == null || cpeInternetInfoBean.getBandSelection() == null || cpeInternetInfoBean.getBandSelection().getAuto() == null || !cpeInternetInfoBean.getBandSelection().getAuto().booleanValue()) ? false : true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (z11) {
            this.X.f81759d.getActionSwitch().setChecked(!z10);
            if (z10) {
                A2();
            } else {
                B2();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x2(View view) {
        if (this.Y == null) {
            this.Y = new c();
        }
        if (!this.Y.b(d.b("com/tplink/tpm5/component/more/cpe/view/BandSearchActivity", "lambda$initView$1", new Object[]{view}))) {
            B2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y2(DialogInterface dialogInterface) {
        this.X.f81759d.getActionSwitch().setStateLoading(false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z2(k kVar) {
        if (kVar != null) {
            F2((CpeInternetInfoBean) kVar.c());
        }
    }

    /* access modifiers changed from: protected */
    public void B2() {
        BandSearchFragment bandSearchFragment = new BandSearchFragment();
        bandSearchFragment.Q3(new a(this));
        bandSearchFragment.show(B0(), BandSearchFragment.class.getName());
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        this.W = (m) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(s2());
        C2();
    }

    /* access modifiers changed from: protected */
    public Class<? extends m> s2() {
        return m.class;
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        f0 c10 = f0.c(getLayoutInflater());
        this.X = c10;
        setContentView((View) c10.getRoot());
        u2();
    }
}
