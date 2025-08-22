package com.tplink.tpm5.component.network.scaffold.view.tips;

import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableString;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.account.feedback.view.CommonWebActivity;
import com.tplink.tpm5.component.account.feedback.view.FeedBackWebActivity;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.dashboard.viewmodel.d1;
import com.tplink.tpm5.util.spannable.d;
import gk.co;
import nk.b;
import sb.c;

public class DashboardErrorTipFragment extends BaseMvvmModalSheet<co> {
    protected d1 V1 = null;

    /* renamed from: b2  reason: collision with root package name */
    private a f74972b2;

    /* renamed from: i2  reason: collision with root package name */
    private c f74973i2;

    public interface a {
        void a();

        void b();
    }

    @Nullable
    private SpannableString A3() {
        if (getContext() != null) {
            return d.H().p(requireContext(), R.string.network_unreachable_problem_tip_4, getString(R.string.trouble_shooting_contact_us), true, b.t(this), b.w(this), new c(this));
        }
        return null;
    }

    @Nullable
    private SpannableString B3() {
        if (getContext() == null) {
            return null;
        }
        String string = getString(R.string.common_reconnect);
        String str = getString(R.string.dashboard_unable_connect_deco_tip2) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + string;
        return d.H().q(requireContext(), str, str.indexOf(string), str.indexOf(string) + string.length(), true, b.t(this), b.w(this), new b(this));
    }

    @Nullable
    private SpannableString C3() {
        if (getContext() != null) {
            return d.H().p(requireContext(), R.string.network_unreachable_problem_tip_3, getString(R.string.network_unreachable_faq), true, b.t(this), b.w(this), new d(this));
        }
        return null;
    }

    private void D3() {
        Boolean bool = Boolean.FALSE;
        U1(bool);
        Y1(TPModalBottomSheet.ScreenType.AUTO_HEIGHT_SCREEN);
        u2(Integer.valueOf(R.drawable.mp_svg_nav_help));
        r2(bool);
        k2(Integer.valueOf(R.drawable.mp_svg_cross_circle_surface));
        g2(Integer.valueOf(R.string.talkback_close));
        S1(Integer.valueOf(R.layout.sheet_dashboard_error_tip));
    }

    private void E3() {
        ((co) this.Y).f81101b.setOnClickListener(new a(this));
        ((co) this.Y).f81103d.setText(B3());
        ((co) this.Y).f81103d.setMovementMethod(d.H().I());
        ((co) this.Y).f81104e.setText(C3());
        ((co) this.Y).f81104e.setMovementMethod(d.H().I());
        ((co) this.Y).f81105f.setText(A3());
        ((co) this.Y).f81105f.setMovementMethod(d.H().I());
        ((co) this.Y).f81106g.setText(z3());
        ((co) this.Y).f81106g.setMovementMethod(d.H().I());
        g.g(((co) this.Y).f81108i).t();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F3(View view) {
        dismiss();
        a aVar = this.f74972b2;
        if (aVar != null) {
            aVar.a();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G3(View view) {
        dismiss();
        a aVar = this.f74972b2;
        if (aVar != null) {
            aVar.a();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H3(View view) {
        FeedBackWebActivity.g4(requireActivity());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I3(View view) {
        dismiss();
        a aVar = this.f74972b2;
        if (aVar != null) {
            aVar.b();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J3(View view) {
        Intent intent = new Intent(requireActivity(), CommonWebActivity.class);
        intent.putExtra("url", "https://www.tp-link.com/en/support/faq/3430/?app=deco");
        startActivity(intent);
        sk.c.k().u(a.b.f59283h, a.C0470a.I);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K3(View view) {
        if (this.f74973i2 == null) {
            this.f74973i2 = new c();
        }
        if (!this.f74973i2.b(sb.d.b("com/tplink/tpm5/component/network/scaffold/view/tips/DashboardErrorTipFragment", "lambda$initView$0", new Object[]{view}))) {
            dismiss();
        }
    }

    @Nullable
    private SpannableString z3() {
        if (getContext() == null) {
            return null;
        }
        if (this.V1.r1()) {
            return d.H().p(requireContext(), R.string.network_unreachable_problem_tip_5, getString(R.string.network_unreachable_delete), true, b.t(this), b.w(this), new e(this));
        }
        return d.H().p(requireContext(), R.string.dashboard_unable_find_main_deco_tip4_manager, getString(R.string.network_unreachable_delete), true, b.t(this), b.w(this), new f(this));
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        D3();
    }

    public void L3(a aVar) {
        this.f74972b2 = aVar;
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.V1 = (d1) new w0((a1) requireActivity(), (w0.b) new com.tplink.tpm5.component.core.b(requireActivity())).a(d1.class);
        E3();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: y3 */
    public co G2(@NonNull View view, @Nullable Bundle bundle) {
        return co.a(view);
    }
}
