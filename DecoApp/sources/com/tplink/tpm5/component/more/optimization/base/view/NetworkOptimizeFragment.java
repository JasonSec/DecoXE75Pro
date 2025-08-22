package com.tplink.tpm5.component.more.optimization.base.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.feature.ecomode.advanced.widget.a;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseFragment;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.optimization.avira.view.NetworkOptimizationArivaActivity;
import com.tplink.tpm5.component.more.optimization.avira.viewmodel.h;
import com.tplink.tpm5.component.more.optimization.base.viewmodel.f;
import com.tplink.tpm5.component.more.optimization.tm.viewmodel.j;
import gk.xc;
import sb.c;
import sb.d;

public class NetworkOptimizeFragment extends BaseFragment<xc> {

    /* renamed from: l  reason: collision with root package name */
    private f f64055l;

    /* renamed from: m  reason: collision with root package name */
    private c f64056m;

    private void q1() {
        if (this.f64055l.r()) {
            ((xc) this.f21616j).f86416d.setText(String.format(a.f31077a, new Object[]{getString(R.string.network_optimization_need_optimize), getString(R.string.wireless_channel_optimize_tip)}));
        } else {
            ((xc) this.f21616j).f86416d.setText(R.string.network_optimization_need_optimize);
        }
        ((xc) this.f21616j).f86414b.setOnClickListener(new m(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r1(View view) {
        if (this.f64056m == null) {
            this.f64056m = new c();
        }
        if (!this.f64056m.b(d.b("com/tplink/tpm5/component/more/optimization/base/view/NetworkOptimizeFragment", "lambda$initView$0", new Object[]{view}))) {
            this.f64055l.C(4);
        }
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        w0 w0Var;
        Class cls;
        if (requireActivity() instanceof NetworkOptimizationArivaActivity) {
            w0Var = new w0((a1) requireActivity(), (w0.b) new i(requireActivity()));
            cls = h.class;
        } else {
            w0Var = new w0((a1) requireActivity(), (w0.b) new i(requireActivity()));
            cls = j.class;
        }
        this.f64055l = (f) w0Var.a(cls);
        j1(((xc) this.f21616j).f86417e);
        q1();
    }

    /* access modifiers changed from: protected */
    /* renamed from: p1 */
    public xc q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return xc.d(getLayoutInflater(), viewGroup, false);
    }
}
