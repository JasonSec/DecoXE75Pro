package com.tplink.tpm5.component.network.qos.view;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.dialog.b;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.network.qos.adpater.i;
import com.tplink.tpm5.component.network.qos.viewmodel.y;
import gk.sr;
import sb.c;
import sb.d;

public class QosAviraModeFragment extends BaseMvvmModalSheet<sr> {
    private y V1;

    /* renamed from: b2  reason: collision with root package name */
    private i f74396b2;

    /* renamed from: i2  reason: collision with root package name */
    private c f74397i2;

    private void w3() {
        i iVar = new i();
        this.f74396b2 = iVar;
        iVar.j(new j2(this));
        ((sr) this.Y).f85340b.setAdapter(this.f74396b2);
        ((sr) this.Y).f85341c.setOnClickListener(new k2(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x3(View view) {
        if (this.f74397i2 == null) {
            this.f74397i2 = new c();
        }
        if (!this.f74397i2.b(d.b("com/tplink/tpm5/component/network/qos/view/QosAviraModeFragment", "lambda$initView$1", new Object[]{view}))) {
            ((sr) this.Y).f85341c.setEnabled(true ^ this.f74396b2.f().isEmpty());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y3(View view) {
        if (this.f74397i2 == null) {
            this.f74397i2 = new c();
        }
        if (!this.f74397i2.b(d.b("com/tplink/tpm5/component/network/qos/view/QosAviraModeFragment", "lambda$initView$2", new Object[]{view}))) {
            QosBandwidthFragment.S4(requireContext(), getChildFragmentManager(), true, this.f74396b2.f().contains("network"), this.f74396b2.f().contains("client"));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z3(Boolean bool) {
        b.d();
        dismiss();
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        X1(true);
        i2(Boolean.TRUE);
        u2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
        U1(Boolean.FALSE);
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        S1(Integer.valueOf(R.layout.sheet_qos_avira_mode));
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.V1 = (y) new w0((a1) this, (w0.b) new com.tplink.tpm5.component.core.i((Fragment) this)).a(y.class);
        w3();
        this.V1.l().j(this, new i2(this));
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: v3 */
    public sr G2(@NonNull View view, @Nullable Bundle bundle) {
        return sr.a(view);
    }
}
