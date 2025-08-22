package com.tplink.tpm5.component.quicksetup.view.re.step.discover;

import android.os.Bundle;
import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.account.feedback.view.FeedBackWebActivity;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingNetBaseFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.re.k0;
import com.tplink.tpm5.util.spannable.d;
import gk.ab;
import nk.b;
import sb.c;

public class MeshDisconnectionErrorFragment extends MeshOnboardingNetBaseFragment<ab, k0> {

    /* renamed from: t  reason: collision with root package name */
    private c f78312t;

    private SpannableString T2() {
        return d.H().p(requireContext(), R.string.onboarding_no_connect_wifi_tip_1, getString(R.string.quicksetup_failed_to_connect_wifi_settings), true, b.s(requireContext()), b.v(requireContext()), new c(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U2(View view) {
        a2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V2(View view) {
        if (this.f78312t == null) {
            this.f78312t = new c();
        }
        if (!this.f78312t.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/re/step/discover/MeshDisconnectionErrorFragment", "lambda$initView$0", new Object[]{view}))) {
            h();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W2(View view) {
        if (this.f78312t == null) {
            this.f78312t = new c();
        }
        if (!this.f78312t.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/re/step/discover/MeshDisconnectionErrorFragment", "lambda$initView$1", new Object[]{view}))) {
            h();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X2(View view) {
        if (this.f78312t == null) {
            this.f78312t = new c();
        }
        if (!this.f78312t.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/re/step/discover/MeshDisconnectionErrorFragment", "lambda$initView$2", new Object[]{view}))) {
            FeedBackWebActivity.g4(requireActivity());
        }
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: S2 */
    public ab q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return ab.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public Class<k0> r1() {
        return k0.class;
    }

    /* access modifiers changed from: protected */
    public void t1() {
    }

    /* access modifiers changed from: protected */
    public void u1() {
        j1(((ab) this.f21616j).f80485i.f22378b);
        ((ab) this.f21616j).f80485i.f22378b.setNavigationIcon((int) R.drawable.mp_svg_nav_cross);
        ((ab) this.f21616j).f80485i.f22378b.setNavigationContentDescription((int) R.string.talkback_close);
        String y10 = ((k0) this.f77872l).y();
        ((ab) this.f21616j).f80482f.setText(getString(R.string.quicksetup_failed_to_connect_wifi_title, y10));
        ((ab) this.f21616j).f80480d.setText(T2());
        ((ab) this.f21616j).f80480d.setMovementMethod(d.H().I());
        ((ab) this.f21616j).f80487k.setContentText(y10);
        ((ab) this.f21616j).f80488l.setContentText(((k0) this.f77872l).x());
        ((ab) this.f21616j).f80484h.setOnClickListener(new d(this));
        ((ab) this.f21616j).f80478b.setOnClickListener(new e(this));
        ((ab) this.f21616j).f80483g.setOnClickListener(new f(this));
        T t10 = this.f21616j;
        g.x(((ab) t10).f80485i.f22378b, ((ab) t10).f80482f);
    }

    /* access modifiers changed from: protected */
    public void z1() {
    }
}
