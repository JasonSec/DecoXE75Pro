package com.tplink.tpm5.component.network.device.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseFragment;
import com.tplink.tpm5.component.analysis.a;
import gk.f9;
import sb.c;
import sb.d;

public class DiagnoseFragment extends BaseFragment<f9> {

    /* renamed from: m  reason: collision with root package name */
    private static final String f73520m = "EXTRA_IS_GATEWAY";

    /* renamed from: l  reason: collision with root package name */
    private c f73521l;

    /* access modifiers changed from: private */
    public /* synthetic */ void q1(boolean z10, View view) {
        if (this.f73521l == null) {
            this.f73521l = new c();
        }
        if (!this.f73521l.b(d.b("com/tplink/tpm5/component/network/device/view/DiagnoseFragment", "lambda$bindView$0", new Object[]{view}))) {
            WanCableLowTipFragment.I2(z10).show(getParentFragmentManager(), WanCableLowTipFragment.class.getName());
            if (!z10) {
                sk.c.k().u(a.b.f59309q0, a.C0470a.f59168m3);
            }
        }
    }

    public static DiagnoseFragment r1(boolean z10) {
        Bundle bundle = new Bundle();
        bundle.putBoolean(f73520m, z10);
        DiagnoseFragment diagnoseFragment = new DiagnoseFragment();
        diagnoseFragment.setArguments(bundle);
        return diagnoseFragment;
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
    }

    /* access modifiers changed from: protected */
    /* renamed from: p1 */
    public f9 q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        boolean z10 = false;
        f9 d10 = f9.d(layoutInflater, viewGroup, false);
        if (getArguments() == null || getArguments().getBoolean(f73520m, true)) {
            z10 = true;
        }
        d10.f81844c.setText(z10 ? R.string.network_speed_check_tip : R.string.ethernet_backhaul_speed_low_tip);
        d10.f81843b.setOnClickListener(new j6(this, z10));
        return d10;
    }
}
