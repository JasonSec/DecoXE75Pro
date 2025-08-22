package com.tplink.tpm5.component.network.scaffold.view;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.n;
import androidx.fragment.app.f0;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.network.scaffold.viewmodel.h;
import gk.g8;
import rf.a;
import sb.c;
import sb.d;
import x2.b;

public class ABTestTrialCardFragment extends CardViewFragment<g8> {

    /* renamed from: m  reason: collision with root package name */
    private h f74765m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f74766n = false;

    /* renamed from: o  reason: collision with root package name */
    private c f74767o;

    private void v1() {
        ((g8) this.f74768l).getRoot().setOnClickListener(new a(this));
        ((g8) this.f74768l).f82047c.setOnClickListener(new b(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w1(View view) {
        if (this.f74767o == null) {
            this.f74767o = new c();
        }
        if (!this.f74767o.b(d.b("com/tplink/tpm5/component/network/scaffold/view/ABTestTrialCardFragment", "lambda$initView$0", new Object[]{view}))) {
            n<String, Bundle> c10 = a.c("trial", a.c.Y4, "security", "network");
            U0((String) c10.f9452a, (Bundle) c10.f9453b);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x1(DialogInterface dialogInterface, int i10) {
        this.f74765m.w();
        z1();
        if (this.f74766n) {
            this.f74765m.x();
        }
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y1(View view) {
        if (this.f74767o == null) {
            this.f74767o = new c();
        }
        if (!this.f74767o.b(d.b("com/tplink/tpm5/component/network/scaffold/view/ABTestTrialCardFragment", "lambda$initView$2", new Object[]{view}))) {
            new b(requireContext()).m(R.string.ab_test_trial_card_close_tip).C(getString(R.string.common_ok), new c(this)).a().show();
        }
    }

    private void z1() {
        if (isAdded()) {
            f0 u10 = getParentFragmentManager().u();
            u10.B(this);
            u10.r();
        }
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        this.f74765m = (h) new w0((a1) requireParentFragment(), (w0.b) new i(requireParentFragment())).a(h.class);
        v1();
    }

    /* access modifiers changed from: protected */
    public void q1() {
    }

    /* access modifiers changed from: protected */
    /* renamed from: u1 */
    public g8 o1(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return g8.d(layoutInflater, viewGroup, true);
    }
}
