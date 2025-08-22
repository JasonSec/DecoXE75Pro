package com.tplink.tpm5.component.more.optimization.base.view;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.f0;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.optimization.base.viewmodel.f;
import gk.n4;

public abstract class NetworkOptimizationActivity<VM extends f> extends BaseActivity {
    private static final String X = "NetworkOptimizeFragment";
    private static final String Y = "NetworkOptimizationDetailFragment";
    private final Fragment Q = new NetworkOptimizeFragment();
    protected n4 S;
    protected VM W;

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        VM vm2 = (f) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(o2());
        this.W = vm2;
        vm2.m();
        this.W.i().j(this, new a(this));
    }

    /* access modifiers changed from: protected */
    public abstract Fragment n2(Integer num);

    /* access modifiers changed from: protected */
    public abstract Class<VM> o2();

    /* access modifiers changed from: protected */
    public void p2(Integer num) {
        f0 f0Var;
        if (num != null) {
            if (num.intValue() == 3) {
                FragmentManager B0 = B0();
                f0Var = B0.u();
                f0Var.M(R.anim.bottom_to_up_quick_in, R.anim.up_to_bottom_quick_out);
                if (!this.Q.isAdded() || B0.s0(X) == null) {
                    f0Var.g(R.id.network_performance_container, this.Q, X);
                } else {
                    f0Var.T(this.Q);
                }
            } else if (num.intValue() != 4) {
                Fragment n22 = n2(num);
                if (n22 != null) {
                    f0Var = B0().u();
                    f0Var.D(R.id.network_performance_container, n22, Y);
                } else {
                    return;
                }
            } else if (B0().s0(X) != null && this.Q.isAdded() && this.Q.isVisible()) {
                B0().u().M(R.anim.bottom_to_up_quick_in, R.anim.up_to_bottom_quick_out).B(this.Q).r();
                this.W.D(true);
                return;
            } else {
                return;
            }
            f0Var.r();
        }
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable Bundle bundle) {
        n4 c10 = n4.c(getLayoutInflater());
        this.S = c10;
        setContentView((View) c10.getRoot());
    }
}
