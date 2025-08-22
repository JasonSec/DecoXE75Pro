package com.tplink.tpm5.component.more.speedtest.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseFragment;
import com.tplink.tpm5.component.account.accessibility.AccessibilityManager;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.speedtest.repository.bo.EnumTMPSpeedTestStatus;
import com.tplink.tpm5.component.more.speedtest.repository.bo.SpeedTestBean;
import com.tplink.tpm5.component.more.speedtest.viewmodel.q;
import gk.td;
import sb.c;
import sb.d;

public class SpeedTestAnimFragment extends BaseFragment<td> {

    /* renamed from: q  reason: collision with root package name */
    private static final String f65286q = "IS_FROM_QOS";

    /* renamed from: l  reason: collision with root package name */
    private td f65287l;

    /* renamed from: m  reason: collision with root package name */
    private q f65288m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f65289n = true;

    /* renamed from: o  reason: collision with root package name */
    private boolean f65290o = false;

    /* renamed from: p  reason: collision with root package name */
    private c f65291p;

    public interface a {
        void onDismiss();
    }

    private void s1() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f65290o = arguments.getBoolean(f65286q, false);
        }
        this.f65287l.f85493b.setOnBackClickListener(new c0(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t1(View view) {
        if (this.f65291p == null) {
            this.f65291p = new c();
        }
        if (!this.f65291p.b(d.b("com/tplink/tpm5/component/more/speedtest/view/SpeedTestAnimFragment", "lambda$initView$0", new Object[]{view}))) {
            this.f65288m.k0();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u1(Integer num) {
        if (num != null && num.intValue() == 0) {
            this.f65288m.m0();
            this.f65288m.G();
        }
        if (!this.f65290o || num == null || num.intValue() != 3 || this.f65288m.O()) {
            boolean z10 = true;
            this.f65289n = true;
            SpeedTestView speedTestView = this.f65287l.f85493b;
            if (num == null || num.intValue() != 0) {
                z10 = false;
            }
            speedTestView.setSpeedResult(z10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v1(SpeedTestBean speedTestBean) {
        if (speedTestBean == null) {
            return;
        }
        if (speedTestBean.getStatus() != EnumTMPSpeedTestStatus.IDLE) {
            boolean z10 = false;
            this.f65289n = false;
            SpeedTestView speedTestView = this.f65287l.f85493b;
            if (speedTestBean.getStatus() == EnumTMPSpeedTestStatus.UPLOAD) {
                z10 = true;
            }
            speedTestView.setSpeedTestMode(Boolean.valueOf(z10));
        } else if (this.f65289n) {
            this.f65287l.f85493b.setSpeedTestMode((Boolean) null);
        }
    }

    public static SpeedTestAnimFragment w1(Boolean bool) {
        Bundle bundle = new Bundle();
        bundle.putBoolean(f65286q, bool.booleanValue());
        SpeedTestAnimFragment speedTestAnimFragment = new SpeedTestAnimFragment();
        speedTestAnimFragment.setArguments(bundle);
        return speedTestAnimFragment;
    }

    private void x1() {
        this.f65288m.C().j(getViewLifecycleOwner(), new a0(this));
        this.f65288m.F().j(getViewLifecycleOwner(), new b0(this));
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        this.f65288m = (q) new w0((a1) requireActivity(), (w0.b) new i(requireActivity())).a(q.class);
        s1();
        this.f65287l.f85493b.setConnectivityCheckSupport(this.f65288m.N());
        x1();
        if (AccessibilityManager.f58274a.l() && !this.f65288m.Q()) {
            this.f65287l.f85493b.setBackgroundResource(R.color.tpds_green_2c7a80);
        }
    }

    public boolean m() {
        q qVar = this.f65288m;
        if (qVar == null) {
            return true;
        }
        qVar.k0();
        return true;
    }

    /* access modifiers changed from: protected */
    /* renamed from: r1 */
    public td q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        td d10 = td.d(layoutInflater, viewGroup, false);
        this.f65287l = d10;
        return d10;
    }
}
