package com.tplink.tpm5.component.quicksetup.view.re.step.communication;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseFragment;
import com.tplink.tpm5.component.account.feedback.view.FeedBackWebActivity;
import com.tplink.tpm5.util.spannable.d;
import gk.gc;
import nk.b;

public class MeshSignalPlcFirstFragment extends BaseFragment<gc> {
    private void q1() {
        ((gc) this.f21616j).f82092b.setText(d.H().p(requireContext(), R.string.quicksetup_signal_plc_contact, getString(R.string.common_technical_support), false, b.t(this), b.w(this), new m(this)));
        ((gc) this.f21616j).f82092b.setMovementMethod(d.H().I());
        g.g(((gc) this.f21616j).f82097g).t();
        g.b(((gc) this.f21616j).f82097g);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r1(View view) {
        O0(FeedBackWebActivity.class);
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        q1();
    }

    /* access modifiers changed from: protected */
    /* renamed from: p1 */
    public gc q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return gc.d(layoutInflater, viewGroup, false);
    }
}
