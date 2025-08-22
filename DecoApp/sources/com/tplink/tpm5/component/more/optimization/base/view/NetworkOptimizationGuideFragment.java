package com.tplink.tpm5.component.more.optimization.base.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.TextViewCompat;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseFragment;
import com.tplink.tpm5.component.account.accessibility.AccessibilityManager;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.optimization.avira.view.NetworkOptimizationArivaActivity;
import com.tplink.tpm5.component.more.optimization.avira.viewmodel.h;
import com.tplink.tpm5.component.more.optimization.base.viewmodel.f;
import com.tplink.tpm5.component.more.optimization.tm.viewmodel.j;
import gk.wc;
import sb.c;
import sb.d;

public class NetworkOptimizationGuideFragment extends BaseFragment<wc> {

    /* renamed from: l  reason: collision with root package name */
    private f f64053l;

    /* renamed from: m  reason: collision with root package name */
    private c f64054m;

    private void q1() {
        ((wc) this.f21616j).f86149b.getRoot().setVisibility(this.f64053l.s() ? 0 : 8);
        ((wc) this.f21616j).f86149b.f81672b.setText(R.string.manager_permission_note_tip);
        ((wc) this.f21616j).f86149b.f81672b.setGravity(1);
        TextViewCompat.E(((wc) this.f21616j).f86149b.f81672b, 2132018665);
        ((wc) this.f21616j).f86150c.setOnClickListener(new l(this));
        if (AccessibilityManager.f58274a.l() && !this.f64053l.t()) {
            ((wc) this.f21616j).f86153f.getBackground().setTint(E0(R.color.colorful_card_bg_first_high_contrast));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r1(View view) {
        if (this.f64054m == null) {
            this.f64054m = new c();
        }
        if (!this.f64054m.b(d.b("com/tplink/tpm5/component/more/optimization/base/view/NetworkOptimizationGuideFragment", "lambda$initView$0", new Object[]{view}))) {
            if (this.f64053l.s()) {
                e1(((wc) this.f21616j).getRoot());
                return;
            }
            this.f64053l.C(2);
            this.f64053l.B(false);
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
        this.f64053l = (f) w0Var.a(cls);
        j1(((wc) this.f21616j).f86154g);
        q1();
    }

    /* access modifiers changed from: protected */
    /* renamed from: p1 */
    public wc q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return wc.d(getLayoutInflater(), viewGroup, false);
    }
}
