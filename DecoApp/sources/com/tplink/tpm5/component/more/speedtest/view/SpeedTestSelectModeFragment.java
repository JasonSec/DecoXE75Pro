package com.tplink.tpm5.component.more.speedtest.view;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseFragment;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.speedtest.repository.bo.SpeedTestModeType;
import com.tplink.tpm5.component.more.speedtest.repository.bo.SpeedTestServerBean;
import com.tplink.tpm5.component.more.speedtest.repository.bo.results.SpeedTestServerResult;
import com.tplink.tpm5.component.more.speedtest.viewmodel.b;
import gk.ud;
import kotlin.d1;
import sb.c;
import sb.d;

public class SpeedTestSelectModeFragment extends BaseFragment<ud> {

    /* renamed from: n  reason: collision with root package name */
    private static c f65294n;

    /* renamed from: l  reason: collision with root package name */
    private b f65295l;

    /* renamed from: m  reason: collision with root package name */
    private c f65296m;

    private boolean A1(SpeedTestServerResult speedTestServerResult) {
        return SpeedTestModeType.MULTIPLE.equals(speedTestServerResult.getModeType()) ? speedTestServerResult.getSelectServerIdList().size() != 1 : speedTestServerResult.isAutoSelect() || speedTestServerResult.getSelectServerIdList().size() == 0;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B1(View view) {
        if (this.f65296m == null) {
            this.f65296m = new c();
        }
        if (!this.f65296m.b(d.b("com/tplink/tpm5/component/more/speedtest/view/SpeedTestSelectModeFragment", "lambda$initView$2", new Object[]{view}))) {
            K1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C1(View view) {
        if (this.f65296m == null) {
            this.f65296m = new c();
        }
        if (!this.f65296m.b(d.b("com/tplink/tpm5/component/more/speedtest/view/SpeedTestSelectModeFragment", "lambda$initView$3", new Object[]{view}))) {
            J1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D1(View view) {
        if (this.f65296m == null) {
            this.f65296m = new c();
        }
        if (!this.f65296m.b(d.b("com/tplink/tpm5/component/more/speedtest/view/SpeedTestSelectModeFragment", "lambda$initView$4", new Object[]{view}))) {
            y1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E1(View view) {
        L1();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void F1(TPModalBottomSheet tPModalBottomSheet, View view) {
        if (f65294n == null) {
            f65294n = new c();
        }
        if (!f65294n.b(d.b("com/tplink/tpm5/component/more/speedtest/view/SpeedTestSelectModeFragment", "lambda$showMultiServerHelpFragment$6", new Object[]{view}))) {
            tPModalBottomSheet.dismiss();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H1(Boolean bool) {
        if (bool.booleanValue()) {
            M1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ d1 I1() {
        y1();
        return null;
    }

    private void J1() {
        this.f65295l.e().setModeType(SpeedTestModeType.MULTIPLE);
        this.f65295l.e().setAutoSelect(Boolean.TRUE);
        ((ud) this.f21616j).f85713d.getActionRadio().setChecked(false);
        ((ud) this.f21616j).f85712c.getActionRadio().setChecked(true);
    }

    private void K1() {
        this.f65295l.e().setModeType("single");
        this.f65295l.e().setAutoSelect(Boolean.valueOf(this.f65295l.e().getSelectServerIdList().size() != 1));
        ((ud) this.f21616j).f85713d.getActionRadio().setChecked(true);
        ((ud) this.f21616j).f85712c.getActionRadio().setChecked(false);
    }

    private void L1() {
        new TPModalBottomSheet.Builder().u(TPModalBottomSheet.ScreenType.AUTO_HEIGHT_SCREEN).h(false).A(R.drawable.mp_svg_nav_info).z(false).m(R.drawable.mp_svg_cross_circle_surface).j(R.string.talkback_close).f(R.layout.sheet_speed_test_multi_server_help).g(new h0()).L(getChildFragmentManager(), "TPModalBottomSheet");
    }

    private void M1() {
        ((ud) this.f21616j).f85713d.getActionRadio().setChecked(!SpeedTestModeType.MULTIPLE.equals(this.f65295l.e().getModeType()));
        ((ud) this.f21616j).f85712c.getActionRadio().setChecked(SpeedTestModeType.MULTIPLE.equals(this.f65295l.e().getModeType()));
        ((ud) this.f21616j).f85713d.setContentText(A1(this.f65295l.e()) ? getString(R.string.advanced_ipv6_address_type_auto) : x1(this.f65295l.e().getSelectServerIdList().get(0)));
    }

    private String x1(String str) {
        for (SpeedTestServerBean next : this.f65295l.e().getSingleServerList()) {
            if (TextUtils.equals(next.getServerId(), str)) {
                return next.getHostName();
            }
        }
        return getString(R.string.advanced_ipv6_address_type_auto);
    }

    private void y1() {
        this.f65295l.i(1);
    }

    private void z1() {
        ((ud) this.f21616j).f85713d.getActionRadio().setClickable(false);
        ((ud) this.f21616j).f85712c.getActionRadio().setClickable(false);
        ((ud) this.f21616j).f85713d.setOnClickListener(new k0(this));
        ((ud) this.f21616j).f85712c.setOnClickListener(new l0(this));
        if (!g.q(requireContext())) {
            ((ud) this.f21616j).f85713d.getEndIcon().setOnClickListener(new m0(this));
        }
        ((ud) this.f21616j).f85711b.setText(new com.tplink.tpm5.util.spannable.d().p(requireActivity(), R.string.speed_test_select_server_hint, getString(R.string.common_learn_more), true, nk.b.r(requireActivity()), nk.b.u(requireActivity()), new n0(this)));
        ((ud) this.f21616j).f85711b.setMovementMethod(com.tplink.tpm5.util.spannable.d.H().I());
        if (this.f65295l.e().getModeType() == null) {
            this.f65295l.e().setModeType("single");
        }
        M1();
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        this.f65295l = (b) new w0((a1) requireParentFragment(), (w0.b) new i(requireParentFragment())).a(b.class);
        z1();
        this.f65295l.f().j(getViewLifecycleOwner(), new i0(this));
        g.g(((ud) this.f21616j).f85713d).q(R.string.speed_test_change_server, getString(R.string.speed_test_change_server), new j0(this));
    }

    /* access modifiers changed from: protected */
    /* renamed from: w1 */
    public ud q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return ud.d(layoutInflater, viewGroup, false);
    }
}
