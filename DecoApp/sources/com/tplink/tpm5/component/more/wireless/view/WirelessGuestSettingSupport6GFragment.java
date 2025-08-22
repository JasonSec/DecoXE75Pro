package com.tplink.tpm5.component.more.wireless.view;

import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.g;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import b.b;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseFragment;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.appwidget.guest.NetworkGuestProvider;
import com.tplink.tpm5.component.appwidget.i;
import com.tplink.tpm5.component.more.wireless.bean.WirelessSettingAdvancedBean;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessGuestBean;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessInfoBean;
import com.tplink.tpm5.component.more.wireless.viewmodel.r1;
import com.tplink.tpm5.component.network.client.view.q7;
import com.tplink.tpm5.component.network.scaffold.view.ShareQRCFragment;
import gk.fu;
import gk.he;
import kl.a;
import sb.c;
import sb.d;

public class WirelessGuestSettingSupport6GFragment extends BaseFragment<he> {

    /* renamed from: w  reason: collision with root package name */
    private static c f71178w;

    /* renamed from: l  reason: collision with root package name */
    private r1 f71179l = null;

    /* renamed from: m  reason: collision with root package name */
    private String f71180m = null;

    /* renamed from: n  reason: collision with root package name */
    private String f71181n = null;

    /* renamed from: o  reason: collision with root package name */
    private String f71182o = null;

    /* renamed from: p  reason: collision with root package name */
    private String f71183p = null;

    /* renamed from: q  reason: collision with root package name */
    private Integer f71184q = null;

    /* renamed from: r  reason: collision with root package name */
    private boolean f71185r = false;

    /* renamed from: s  reason: collision with root package name */
    private boolean f71186s = false;

    /* renamed from: t  reason: collision with root package name */
    private final WirelessSettingAdvancedBean f71187t = new WirelessSettingAdvancedBean();

    /* renamed from: u  reason: collision with root package name */
    private g<Intent> f71188u;

    /* renamed from: v  reason: collision with root package name */
    private c f71189v;

    /* access modifiers changed from: private */
    public /* synthetic */ void A2(View view) {
        if (this.f71189v == null) {
            this.f71189v = new c();
        }
        if (!this.f71189v.b(d.b("com/tplink/tpm5/component/more/wireless/view/WirelessGuestSettingSupport6GFragment", "lambda$showEcoLv3Mode$22", new Object[]{view}))) {
            X2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B2(View view) {
        if (this.f71189v == null) {
            this.f71189v = new c();
        }
        if (!this.f71189v.b(d.b("com/tplink/tpm5/component/more/wireless/view/WirelessGuestSettingSupport6GFragment", "lambda$showEcoLv3Mode$23", new Object[]{view}))) {
            U2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C2(View view) {
        if (this.f71189v == null) {
            this.f71189v = new c();
        }
        if (!this.f71189v.b(d.b("com/tplink/tpm5/component/more/wireless/view/WirelessGuestSettingSupport6GFragment", "lambda$showEcoOffMode$24", new Object[]{view}))) {
            a3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D2(View view) {
        if (this.f71189v == null) {
            this.f71189v = new c();
        }
        if (!this.f71189v.b(d.b("com/tplink/tpm5/component/more/wireless/view/WirelessGuestSettingSupport6GFragment", "lambda$showEcoOffMode$25", new Object[]{view}))) {
            W2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E2(DialogInterface dialogInterface, int i10) {
        W2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G2(DialogInterface dialogInterface, int i10) {
        a3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I2(TPModalBottomSheet tPModalBottomSheet, View view) {
        if (this.f71189v == null) {
            this.f71189v = new c();
        }
        if (!this.f71189v.b(d.b("com/tplink/tpm5/component/more/wireless/view/WirelessGuestSettingSupport6GFragment", "lambda$showGuestNetworkHelpDialog$31", new Object[]{view}))) {
            b2();
            tPModalBottomSheet.dismiss();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J2(TPModalBottomSheet tPModalBottomSheet, View view) {
        fu.a(view).f81979c.setOnClickListener(new z9(this, tPModalBottomSheet));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K2(View view) {
        if (this.f71189v == null) {
            this.f71189v = new c();
        }
        if (!this.f71189v.b(d.b("com/tplink/tpm5/component/more/wireless/view/WirelessGuestSettingSupport6GFragment", "lambda$updateGuest6GNetworkInfo$18", new Object[]{view}))) {
            boolean z10 = !this.f71186s;
            this.f71186s = z10;
            O2(z10, ((he) this.f21616j).f82430o);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String L2(Integer num) {
        return ((he) this.f21616j).f82431p.getTitle().getText() + a.f87086c + q7.k(getContext(), num.intValue() / 60);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M2(View view) {
        if (this.f71189v == null) {
            this.f71189v = new c();
        }
        if (!this.f71189v.b(d.b("com/tplink/tpm5/component/more/wireless/view/WirelessGuestSettingSupport6GFragment", "lambda$updateGuestNetworkInfo$17", new Object[]{view}))) {
            boolean z10 = !this.f71185r;
            this.f71185r = z10;
            O2(z10, ((he) this.f21616j).f82429n);
        }
    }

    private g<Intent> N2() {
        return registerForActivityResult(new b.n(), new s8(this));
    }

    private void O2(boolean z10, TPTwoLineItemView tPTwoLineItemView) {
        TransformationMethod transformationMethod;
        TextView textView;
        if (z10) {
            tPTwoLineItemView.setEndIcon((int) R.drawable.svg_design_ic_visibility);
            textView = tPTwoLineItemView.getContent();
            transformationMethod = HideReturnsTransformationMethod.getInstance();
        } else {
            tPTwoLineItemView.setEndIcon((int) R.drawable.svg_design_ic_visibility_off);
            textView = tPTwoLineItemView.getContent();
            transformationMethod = PasswordTransformationMethod.getInstance();
        }
        textView.setTransformationMethod(transformationMethod);
    }

    private void P2(boolean z10) {
        ((he) this.f21616j).f82421f.setEnabled(z10);
        ((he) this.f21616j).f82425j.getTitle().setEnabled(z10);
        ((he) this.f21616j).f82433r.setEnabled(z10);
        ((he) this.f21616j).f82431p.getTitle().setEnabled(z10);
        ((he) this.f21616j).f82420e.setEnabled(z10);
        ((he) this.f21616j).f82426k.getTitle().setEnabled(z10);
        ((he) this.f21616j).f82434s.setEnabled(z10);
        ((he) this.f21616j).f82424i.setEnabled(z10);
        ((he) this.f21616j).f82423h.getTitle().setEnabled(z10);
        ((he) this.f21616j).f82419d.setEnabled(z10);
        int i10 = 0;
        ((he) this.f21616j).f82417b.setVisibility(this.f71179l.j0() ? 0 : 8);
        TextView textView = ((he) this.f21616j).f82418c;
        if (!this.f71179l.j0()) {
            i10 = 8;
        }
        textView.setVisibility(i10);
    }

    private void Q2() {
        ((he) this.f21616j).f82432q.setOnClickListener(new r9(this));
        ((he) this.f21616j).f82428m.setOnClickListener(new s9(this));
        ((he) this.f21616j).f82425j.getEndIcon().setVisibility(0);
        ((he) this.f21616j).f82426k.getEndIcon().setVisibility(8);
        ((he) this.f21616j).f82433r.getActionSwitch().setVisibility(0);
        ((he) this.f21616j).f82434s.getActionSwitch().setVisibility(8);
        ((he) this.f21616j).f82421f.setEnabled(true);
        ((he) this.f21616j).f82425j.getTitle().setEnabled(true);
        ((he) this.f21616j).f82420e.setEnabled(false);
        ((he) this.f21616j).f82426k.getTitle().setEnabled(false);
        ((he) this.f21616j).f82424i.setEnabled(true);
        ((he) this.f21616j).f82423h.getTitle().setEnabled(true);
        ((he) this.f21616j).f82417b.setVisibility(0);
        ((he) this.f21616j).f82418c.setVisibility(0);
    }

    private void R2() {
        ((he) this.f21616j).f82432q.setOnClickListener(new l9(this));
        ((he) this.f21616j).f82428m.setOnClickListener(new t9(this));
        ((he) this.f21616j).f82425j.getEndIcon().setVisibility(8);
        ((he) this.f21616j).f82426k.getEndIcon().setVisibility(8);
        ((he) this.f21616j).f82433r.getActionSwitch().setVisibility(8);
        ((he) this.f21616j).f82434s.getActionSwitch().setVisibility(8);
        ((he) this.f21616j).f82421f.setEnabled(false);
        ((he) this.f21616j).f82425j.getTitle().setEnabled(false);
        ((he) this.f21616j).f82420e.setEnabled(false);
        ((he) this.f21616j).f82426k.getTitle().setEnabled(false);
        ((he) this.f21616j).f82424i.setEnabled(false);
        ((he) this.f21616j).f82423h.getTitle().setEnabled(false);
        ((he) this.f21616j).f82418c.setVisibility(0);
        ((he) this.f21616j).f82417b.setVisibility(0);
        ((he) this.f21616j).f82419d.setVisibility(8);
    }

    private void S2() {
        ((he) this.f21616j).f82432q.setOnClickListener(new p9(this));
        ((he) this.f21616j).f82428m.setOnClickListener(new q9(this));
        ((he) this.f21616j).f82425j.getEndIcon().setVisibility(0);
        ((he) this.f21616j).f82426k.getEndIcon().setVisibility(0);
        ((he) this.f21616j).f82433r.getActionSwitch().setVisibility(0);
        ((he) this.f21616j).f82434s.getActionSwitch().setVisibility(0);
        ((he) this.f21616j).f82421f.setEnabled(true);
        ((he) this.f21616j).f82425j.getTitle().setEnabled(true);
        ((he) this.f21616j).f82420e.setEnabled(true);
        ((he) this.f21616j).f82426k.getTitle().setEnabled(true);
        ((he) this.f21616j).f82424i.setEnabled(true);
        ((he) this.f21616j).f82423h.getTitle().setEnabled(true);
        ((he) this.f21616j).f82417b.setVisibility(8);
        ((he) this.f21616j).f82418c.setVisibility(8);
    }

    private void T2() {
        ((he) this.f21616j).f82420e.setVisibility(0);
        ((he) this.f21616j).f82434s.setContentText((int) R.string.common_off);
        ((he) this.f21616j).f82420e.setEnabled(false);
        ((he) this.f21616j).f82426k.getTitle().setEnabled(false);
    }

    private void U2() {
        new x2.b(requireContext()).n(getString(R.string.eco_mode_v2_confirm_share, getString(R.string.wireless_band_6))).B(R.string.common_share, new q8(this)).r(R.string.common_cancel, new r8()).O();
    }

    private void W2() {
        sk.c.k().u(a.b.L, "ActionBand6Share");
        ShareQRCFragment.H3(((he) this.f21616j).f82434s.getContent().getText().toString(), this.f71181n, getString(R.string.wireless_share_guest_network), this.f71183p).show(getParentFragmentManager(), ShareQRCFragment.class.getName());
    }

    private void X2() {
        new x2.b(requireContext()).n(getString(R.string.eco_mode_v2_confirm_share, getString(R.string.wireless_band_5))).B(R.string.common_share, new t8(this)).r(R.string.common_cancel, new u8()).O();
    }

    private void Y1() {
        Intent intent = new Intent(requireContext().getPackageName() + ".apps.intent.action.VIEW", Uri.parse(this.f71179l.Q() ? "tplink://modular.platform/feature/more/ecomode" : "tplink://modular.platform/feature/more/ecomode/general"));
        intent.setPackage(requireContext().getPackageName());
        intent.putExtra("entry", a.c.f59419o4);
        this.f71188u.b(intent);
    }

    private void Y2() {
        if (this.f71179l.T()) {
            e1(((he) this.f21616j).getRoot());
        } else {
            new TPModalBottomSheet.Builder().u(TPModalBottomSheet.ScreenType.HALF_SCREEN).A(R.drawable.svg_info_ring_highlight).z(false).h(false).m(R.drawable.mp_svg_cross_circle_surface).j(R.string.talkback_close).s(new m9()).f(R.layout.sheet_wireless_guest_vlan_guide).g(new n9(this)).L(getParentFragmentManager(), "guest_vlan_guide");
        }
    }

    private void Z1() {
        sk.c.k().u(a.b.L, a.C0470a.f59139i2);
        Intent intent = new Intent(getContext(), WirelessAdvancedSettingActivity.class);
        intent.putExtra(WirelessAdvancedSettingActivity.f71132y1, this.f71187t);
        startActivity(intent);
    }

    private void a2(int i10) {
        if (i10 == 2) {
            sk.c.k().u(a.b.L, "ActionBand2&5Entry");
        }
        Intent intent = new Intent(getContext(), WirelessGuestSettingActivity.class);
        intent.putExtra("mode", i10);
        startActivity(intent);
    }

    private void a3() {
        sk.c.k().u(a.b.L, "ActionBand2&5Share");
        ShareQRCFragment.H3(((he) this.f21616j).f82433r.getContent().getText().toString(), this.f71180m, getString(R.string.wireless_share_guest_network), this.f71182o).show(getParentFragmentManager(), ShareQRCFragment.class.getName());
    }

    private void b2() {
        Intent intent = new Intent(getContext(), WirelessDetailSettingActivity.class);
        intent.putExtra("mode", 5);
        intent.putExtra(WirelessDetailSettingActivity.O2, this.f71187t);
        startActivity(intent);
    }

    private void b3() {
        if (!this.f71179l.Q() || !this.f71179l.o0()) {
            ((he) this.f21616j).f82420e.setVisibility(8);
            ((he) this.f21616j).f82424i.setVisibility(8);
            return;
        }
        ((he) this.f21616j).f82426k.getTitle().setText(R.string.wireless_band_6_network);
        if (this.f71179l.M()) {
            T2();
            return;
        }
        ((he) this.f21616j).f82420e.setVisibility(0);
        ((he) this.f21616j).f82419d.setVisibility(8);
        ((he) this.f21616j).f82420e.setEnabled(false);
        ((he) this.f21616j).f82426k.getTitle().setEnabled(false);
        ((he) this.f21616j).f82434s.setContentText((int) R.string.common_off);
    }

    /* access modifiers changed from: private */
    public void c2(Boolean bool) {
        if (bool != null) {
            if (((he) this.f21616j).f82433r.getActionSwitch().r()) {
                ((he) this.f21616j).f82433r.getActionSwitch().setStateLoading(false);
                ((he) this.f21616j).f82433r.getActionSwitch().setClickable(false);
            }
            if (((he) this.f21616j).f82434s.getActionSwitch().r()) {
                ((he) this.f21616j).f82434s.getActionSwitch().setStateLoading(false);
                ((he) this.f21616j).f82434s.getActionSwitch().setClickable(false);
            }
            if (!bool.booleanValue()) {
                nk.b.D(getString(R.string.common_save_failed), getView());
            }
        }
    }

    private void c3() {
        this.f71179l.D().j(getViewLifecycleOwner(), new d9(this));
        this.f71179l.F1().j(getViewLifecycleOwner(), new e9(this));
        if (this.f71179l.Q()) {
            this.f71179l.r().j(getViewLifecycleOwner(), new f9(this));
        }
    }

    private void d2() {
        com.tplink.design.util.accessibility.g.g(((he) this.f21616j).f82425j).g().r(new v9(this)).h(new w9(this));
        com.tplink.design.util.accessibility.g.g(((he) this.f21616j).f82426k).g().r(new x9(this)).h(new y9(this));
        T t10 = this.f21616j;
        f2(((he) t10).f82433r, ((he) t10).f82429n, false);
        T t11 = this.f21616j;
        f2(((he) t11).f82434s, ((he) t11).f82430o, true);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0048, code lost:
        if ("super_low_power".equals(r1.getType()) != false) goto L_0x001f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0027, code lost:
        if (r4.isEcoAutoLevel2() != false) goto L_0x0029;
     */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x007a  */
    /* JADX WARNING: Removed duplicated region for block: B:33:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void d3(com.tplink.tpm5.component.more.ecomode.advanced.repository.bo.EcoModeAdvancedBean r4) {
        /*
            r3 = this;
            if (r4 != 0) goto L_0x0003
            return
        L_0x0003:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            java.lang.Boolean r1 = r4.getActive()
            boolean r0 = r0.equals(r1)
            com.tplink.tpm5.component.more.ecomode.advanced.repository.bo.PowerModeAdvancedBean r1 = r4.getPowerModeBean()
            com.tplink.tpm5.component.more.wireless.viewmodel.r1 r2 = r3.f71179l
            boolean r2 = r2.R()
            if (r2 == 0) goto L_0x002d
            boolean r0 = r4.isEcoAutoLevel3()
            if (r0 == 0) goto L_0x0023
        L_0x001f:
            r3.R2()
            goto L_0x004e
        L_0x0023:
            boolean r4 = r4.isEcoAutoLevel2()
            if (r4 == 0) goto L_0x004b
        L_0x0029:
            r3.Q2()
            goto L_0x004e
        L_0x002d:
            if (r0 == 0) goto L_0x004b
            if (r1 == 0) goto L_0x004b
            java.lang.String r4 = "low_power"
            java.lang.String r0 = r1.getType()
            boolean r4 = r4.equals(r0)
            if (r4 == 0) goto L_0x003e
            goto L_0x0029
        L_0x003e:
            java.lang.String r4 = "super_low_power"
            java.lang.String r0 = r1.getType()
            boolean r4 = r4.equals(r0)
            if (r4 == 0) goto L_0x004b
            goto L_0x001f
        L_0x004b:
            r3.S2()
        L_0x004e:
            com.tplink.tpm5.component.more.wireless.viewmodel.r1 r4 = r3.f71179l
            boolean r4 = r4.o0()
            if (r4 == 0) goto L_0x007d
            com.tplink.tpm5.component.more.wireless.viewmodel.r1 r4 = r3.f71179l
            boolean r4 = r4.n0()
            if (r4 == 0) goto L_0x007d
            com.tplink.tpm5.component.more.wireless.viewmodel.r1 r4 = r3.f71179l
            boolean r4 = r4.M()
            if (r4 == 0) goto L_0x007d
            com.tplink.tpm5.component.more.wireless.viewmodel.r1 r4 = r3.f71179l
            androidx.lifecycle.LiveData r4 = r4.D()
            java.lang.Object r4 = r4.f()
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessInfoBean r4 = (com.tplink.tpm5.component.more.wireless.repository.bo.WirelessInfoBean) r4
            if (r4 == 0) goto L_0x007d
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r4 = r4.getBandOn6G()
            if (r4 != 0) goto L_0x007d
            r3.T2()
        L_0x007d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.wireless.view.WirelessGuestSettingSupport6GFragment.d3(com.tplink.tpm5.component.more.ecomode.advanced.repository.bo.EcoModeAdvancedBean):void");
    }

    private void e2() {
        if (this.f71179l.T()) {
            ((he) this.f28066b).f82422g.getRoot().setVisibility(0);
        }
        ((he) this.f21616j).f82433r.setActionCheckedChangeListener(new p8(this));
        ((he) this.f21616j).f82434s.setActionCheckedChangeListener(new a9(this));
        d2();
    }

    private void f2(TPTwoLineItemView tPTwoLineItemView, TPTwoLineItemView tPTwoLineItemView2, boolean z10) {
        com.tplink.design.util.accessibility.g.g(tPTwoLineItemView).g().r(new h9(this, tPTwoLineItemView));
        tPTwoLineItemView2.getEndIcon().setImportantForAccessibility(2);
        com.tplink.design.util.accessibility.g.g(tPTwoLineItemView2).r(new i9(this, z10, tPTwoLineItemView2)).h(new j9(this, z10));
    }

    private void f3(WirelessGuestBean wirelessGuestBean) {
        TPTwoLineItemView tPTwoLineItemView;
        int i10;
        this.f71184q = wirelessGuestBean.getAccessDuration();
        Integer remainTime = wirelessGuestBean.getRemainTime() == null ? this.f71184q : wirelessGuestBean.getRemainTime();
        if (remainTime == null || remainTime.intValue() <= 0) {
            tPTwoLineItemView = ((he) this.f21616j).f82431p;
            i10 = 8;
        } else {
            ((he) this.f21616j).f82431p.setContentText(q7.i(getContext(), remainTime.intValue() / 60));
            com.tplink.design.util.accessibility.g.g(((he) this.f21616j).f82431p).r(new o9(this, remainTime));
            tPTwoLineItemView = ((he) this.f21616j).f82431p;
            i10 = 0;
        }
        tPTwoLineItemView.setVisibility(i10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g2(View view) {
        if (this.f71189v == null) {
            this.f71189v = new c();
        }
        if (!this.f71189v.b(d.b("com/tplink/tpm5/component/more/wireless/view/WirelessGuestSettingSupport6GFragment", "lambda$bindView$0", new Object[]{view}))) {
            a2(2);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h2(View view) {
        if (this.f71189v == null) {
            this.f71189v = new c();
        }
        if (!this.f71189v.b(d.b("com/tplink/tpm5/component/more/wireless/view/WirelessGuestSettingSupport6GFragment", "lambda$bindView$1", new Object[]{view}))) {
            a2(4);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i2(View view) {
        if (this.f71189v == null) {
            this.f71189v = new c();
        }
        if (!this.f71189v.b(d.b("com/tplink/tpm5/component/more/wireless/view/WirelessGuestSettingSupport6GFragment", "lambda$bindView$2", new Object[]{view}))) {
            a3();
        }
    }

    private void i3(WirelessInfoBean wirelessInfoBean) {
        TPSingleLineItemView tPSingleLineItemView;
        int i10;
        boolean isWirelessGuestBand2G4Enable = wirelessInfoBean.isWirelessGuestBand2G4Enable();
        boolean isWirelessGuestBand5GEnable = wirelessInfoBean.isWirelessGuestBand5GEnable();
        if ((!isWirelessGuestBand2G4Enable || !isWirelessGuestBand5GEnable) && (isWirelessGuestBand2G4Enable || isWirelessGuestBand5GEnable)) {
            tPSingleLineItemView = ((he) this.f21616j).f82425j;
            i10 = isWirelessGuestBand2G4Enable ? R.string.wireless_band_2_4_network : R.string.wireless_band_5_network;
        } else {
            tPSingleLineItemView = ((he) this.f21616j).f82425j;
            i10 = R.string.wireless_band_2_4_band_5_title;
        }
        tPSingleLineItemView.setTitleText(i10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j2(View view) {
        if (this.f71189v == null) {
            this.f71189v = new c();
        }
        if (!this.f71189v.b(d.b("com/tplink/tpm5/component/more/wireless/view/WirelessGuestSettingSupport6GFragment", "lambda$bindView$3", new Object[]{view}))) {
            W2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k2(View view) {
        if (this.f71189v == null) {
            this.f71189v = new c();
        }
        if (!this.f71189v.b(d.b("com/tplink/tpm5/component/more/wireless/view/WirelessGuestSettingSupport6GFragment", "lambda$bindView$4", new Object[]{view}))) {
            Z1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l2(View view) {
        if (this.f71189v == null) {
            this.f71189v = new c();
        }
        if (!this.f71189v.b(d.b("com/tplink/tpm5/component/more/wireless/view/WirelessGuestSettingSupport6GFragment", "lambda$bindView$5", new Object[]{view}))) {
            Y2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m2(View view) {
        if (this.f71189v == null) {
            this.f71189v = new c();
        }
        if (!this.f71189v.b(d.b("com/tplink/tpm5/component/more/wireless/view/WirelessGuestSettingSupport6GFragment", "lambda$bindView$6", new Object[]{view}))) {
            Y1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String n2() {
        return getString(R.string.guest_network_title_hint);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String o2() {
        return q7.s(requireContext(), ((he) this.f21616j).f82426k.getTitle().getText().toString());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String p2() {
        return getString(R.string.guest_network_title_hint);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String q2() {
        return q7.s(requireContext(), ((he) this.f21616j).f82425j.getTitle().getText().toString());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (z11) {
            if (this.f71179l.T()) {
                ((he) this.f21616j).f82433r.getActionSwitch().toggle();
                e1(((he) this.f21616j).getRoot());
                ((he) this.f21616j).f82433r.F(false);
                ((he) this.f21616j).f82433r.getActionSwitch().setClickable(false);
                return;
            }
            if (com.tplink.design.util.accessibility.g.q(requireContext())) {
                ((he) this.f21616j).getRoot().announceForAccessibility(getString(z10 ? R.string.wireless_network_turn_on_label : R.string.wireless_network_turn_off_label));
            }
            ((he) this.f21616j).f82433r.getActionSwitch().setStateLoading(true);
            ((he) this.f21616j).f82433r.getActionSwitch().setClickable(false);
            this.f71179l.m1(z10);
        }
        Z2(z10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (z11) {
            if (this.f71179l.T()) {
                ((he) this.f21616j).f82434s.getActionSwitch().toggle();
                e1(((he) this.f21616j).getRoot());
                ((he) this.f21616j).f82434s.F(false);
                ((he) this.f21616j).f82434s.getActionSwitch().setClickable(false);
                return;
            }
            ((he) this.f21616j).f82434s.getActionSwitch().setStateLoading(true);
            ((he) this.f21616j).f82434s.getActionSwitch().setClickable(false);
            this.f71179l.n1(z10);
            if (z10) {
                sk.c.k().u(a.b.L, a.C0470a.f59160l2);
            }
        }
        V2(z10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String t2(TPTwoLineItemView tPTwoLineItemView) {
        if (tPTwoLineItemView.I()) {
            return com.tplink.design.util.accessibility.g.s(getString(R.string.wireless_main_network_ssid), tPTwoLineItemView.getContent().getText().toString(), getString(tPTwoLineItemView.getActionLoading().getVisibility() == 0 ? R.string.wireless_network_turn_on_label : R.string.common_on));
        }
        return getString(tPTwoLineItemView.getActionLoading().getVisibility() == 0 ? R.string.wireless_network_turn_off_label : R.string.wireless_network_off_label);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void u2(TPTwoLineItemView tPTwoLineItemView, View view) {
        if (f71178w == null) {
            f71178w = new c();
        }
        if (!f71178w.b(d.b("com/tplink/tpm5/component/more/wireless/view/WirelessGuestSettingSupport6GFragment", "lambda$initWirelessInfoAccessibility$14", new Object[]{view}))) {
            tPTwoLineItemView.getEndIcon().performClick();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String v2(boolean z10, TPTwoLineItemView tPTwoLineItemView) {
        String str = z10 ? this.f71181n : this.f71180m;
        boolean z11 = z10 ? this.f71186s : this.f71185r;
        if (TextUtils.isEmpty(str)) {
            if (com.tplink.design.util.accessibility.g.q(requireContext())) {
                tPTwoLineItemView.setOnClickListener((View.OnClickListener) null);
                tPTwoLineItemView.setClickable(false);
            }
            return getString(R.string.iot_network_encryption_option_no_passwd);
        }
        if (com.tplink.design.util.accessibility.g.q(requireContext())) {
            tPTwoLineItemView.setOnClickListener(new u9(tPTwoLineItemView));
        }
        return com.tplink.design.util.accessibility.g.s(getString(R.string.common_password), z11 ? tPTwoLineItemView.getContent().getText().toString() : getString(R.string.wireless_hidden_network_new));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String w2(boolean z10) {
        String str = z10 ? this.f71181n : this.f71180m;
        boolean z11 = z10 ? this.f71186s : this.f71185r;
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return getString(z11 ? R.string.wireless_network_password_hide_hint : R.string.wireless_network_password_show_hint);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x2(ActivityResult activityResult) {
        if (activityResult.c() == -1) {
            this.f71179l.E();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y2(View view) {
        if (this.f71189v == null) {
            this.f71189v = new c();
        }
        if (!this.f71189v.b(d.b("com/tplink/tpm5/component/more/wireless/view/WirelessGuestSettingSupport6GFragment", "lambda$showEcoLv2Mode$20", new Object[]{view}))) {
            a3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z2(View view) {
        if (this.f71189v == null) {
            this.f71189v = new c();
        }
        if (!this.f71189v.b(d.b("com/tplink/tpm5/component/more/wireless/view/WirelessGuestSettingSupport6GFragment", "lambda$showEcoLv2Mode$21", new Object[]{view}))) {
            U2();
        }
    }

    public void V2(boolean z10) {
        TextView textView;
        int i10;
        Resources.Theme theme;
        Context context;
        int i11;
        if (z10) {
            ((he) this.f21616j).f82434s.setTitleText((int) R.string.wireless_network_name);
            i11 = 0;
            ((he) this.f21616j).f82434s.getTitle().setVisibility(0);
            textView = ((he) this.f21616j).f82434s.getContent();
            context = requireContext();
            theme = requireContext().getTheme();
            i10 = 16842806;
        } else {
            i11 = 8;
            ((he) this.f21616j).f82434s.getTitle().setVisibility(8);
            ((he) this.f21616j).f82434s.setContentText((int) R.string.common_off);
            textView = ((he) this.f21616j).f82434s.getContent();
            context = requireContext();
            theme = requireContext().getTheme();
            i10 = 16842808;
        }
        textView.setTextColor(ContextCompat.getColor(context, nk.b.c(theme, i10)));
        ((he) this.f21616j).f82430o.setVisibility(i11);
        ((he) this.f21616j).f82428m.setVisibility(i11);
    }

    /* access modifiers changed from: protected */
    /* renamed from: X1 */
    public he q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        he d10 = he.d(layoutInflater, viewGroup, false);
        d10.f82421f.setOnClickListener(new v8(this));
        d10.f82420e.setOnClickListener(new w8(this));
        d10.f82432q.setOnClickListener(new x8(this));
        d10.f82428m.setOnClickListener(new y8(this));
        d10.f82424i.setOnClickListener(new z8(this));
        d10.f82419d.setOnClickListener(new b9(this));
        d10.f82417b.setOnClickListener(new c9(this));
        return d10;
    }

    public void Z2(boolean z10) {
        TPTwoLineItemView tPTwoLineItemView;
        Integer num;
        int i10 = 8;
        if (z10) {
            ((he) this.f21616j).f82433r.setTitleText((int) R.string.wireless_network_name);
            ((he) this.f21616j).f82433r.getTitle().setVisibility(0);
            ((he) this.f21616j).f82433r.getContent().setTextColor(ContextCompat.getColor(requireContext(), nk.b.c(requireContext().getTheme(), 16842806)));
            ((he) this.f21616j).f82429n.setVisibility(0);
            ((he) this.f21616j).f82432q.setVisibility(0);
            tPTwoLineItemView = ((he) this.f21616j).f82431p;
            if (this.f71179l.X1() && (num = this.f71184q) != null && num.intValue() > 0) {
                i10 = 0;
            }
        } else {
            ((he) this.f21616j).f82433r.getTitle().setVisibility(8);
            ((he) this.f21616j).f82433r.setContentText((int) R.string.common_off);
            ((he) this.f21616j).f82433r.getContent().setTextColor(ContextCompat.getColor(requireContext(), nk.b.c(requireContext().getTheme(), 16842808)));
            ((he) this.f21616j).f82429n.setVisibility(8);
            ((he) this.f21616j).f82432q.setVisibility(8);
            tPTwoLineItemView = ((he) this.f21616j).f82431p;
        }
        tPTwoLineItemView.setVisibility(i10);
    }

    public void e3(WirelessGuestBean wirelessGuestBean) {
        if (wirelessGuestBean != null) {
            this.f71181n = wirelessGuestBean.getPassword();
            this.f71183p = wirelessGuestBean.getEncryptionMode();
            if (((he) this.f21616j).f82434s.getActionSwitch().isChecked()) {
                ((he) this.f21616j).f82434s.setContentText(wirelessGuestBean.getSsid());
            }
            if (TextUtils.isEmpty(this.f71181n)) {
                ((he) this.f21616j).f82430o.setTitleText((int) R.string.iot_network_encryption_option_no_passwd);
                ((he) this.f21616j).f82430o.getContent().setVisibility(8);
                ((he) this.f21616j).f82430o.setEndIcon((Drawable) null);
                ((he) this.f21616j).f82430o.getContent().setTransformationMethod(HideReturnsTransformationMethod.getInstance());
                return;
            }
            ((he) this.f21616j).f82430o.getContent().setVisibility(0);
            ((he) this.f21616j).f82430o.setTitleText((int) R.string.common_password);
            ((he) this.f21616j).f82430o.setContentText(this.f71181n);
            O2(this.f71186s, ((he) this.f21616j).f82430o);
            ((he) this.f21616j).f82430o.getEndIcon().setOnClickListener(new g9(this));
            return;
        }
        this.f71181n = null;
    }

    public void g3(WirelessGuestBean wirelessGuestBean) {
        if (wirelessGuestBean != null) {
            this.f71180m = wirelessGuestBean.getPassword();
            this.f71182o = wirelessGuestBean.getEncryptionMode();
            if (((he) this.f21616j).f82433r.getActionSwitch().isChecked()) {
                ((he) this.f21616j).f82433r.setContentText(wirelessGuestBean.getSsid());
            }
            if (TextUtils.isEmpty(this.f71180m)) {
                ((he) this.f21616j).f82429n.setTitleText((int) R.string.iot_network_encryption_option_no_passwd);
                ((he) this.f21616j).f82429n.getContent().setVisibility(8);
                ((he) this.f21616j).f82429n.setEndIcon((Drawable) null);
                ((he) this.f21616j).f82429n.getContent().setTransformationMethod(HideReturnsTransformationMethod.getInstance());
            } else {
                ((he) this.f21616j).f82429n.getContent().setVisibility(0);
                ((he) this.f21616j).f82429n.setTitleText((int) R.string.common_password);
                ((he) this.f21616j).f82429n.setContentText(this.f71180m);
                O2(this.f71185r, ((he) this.f21616j).f82429n);
                ((he) this.f21616j).f82429n.getEndIcon().setOnClickListener(new k9(this));
            }
            if (this.f71179l.X1() && ((he) this.f21616j).f82433r.getActionSwitch().isChecked()) {
                f3(wirelessGuestBean);
            }
            if (!this.f71179l.Z1() || !wirelessGuestBean.isNeedSetVlan()) {
                ((he) this.f21616j).f82419d.setVisibility(8);
            } else {
                this.f71187t.setVlanID(wirelessGuestBean.getVlanId());
                ((he) this.f21616j).f82419d.setVisibility(0);
            }
            if (this.f71179l.Y1()) {
                this.f71187t.setIsolation(Boolean.valueOf(wirelessGuestBean.isHostIsolation()));
            }
            this.f71187t.setBandwidthLimit(wirelessGuestBean.getBandwidthLimit());
            this.f71187t.setGuestNetwork(Boolean.TRUE);
            return;
        }
        this.f71180m = null;
        this.f71184q = null;
    }

    public void h3(WirelessInfoBean wirelessInfoBean) {
        TPConstraintCardView tPConstraintCardView;
        i.e(requireActivity(), new ComponentName(requireActivity().getApplicationContext(), NetworkGuestProvider.class));
        int i10 = 0;
        if (wirelessInfoBean == null) {
            ((he) this.f21616j).f82433r.setActionChecked(false);
            ((he) this.f21616j).f82434s.setActionChecked(false);
            g3((WirelessGuestBean) null);
            e3((WirelessGuestBean) null);
            return;
        }
        ((he) this.f21616j).f82433r.setActionChecked(wirelessInfoBean.isWirelessGuestBandEnable());
        Z2(wirelessInfoBean.isWirelessGuestBandEnable());
        ((he) this.f21616j).f82434s.setActionChecked(wirelessInfoBean.isWirelessGuestBand6GEnable());
        V2(wirelessInfoBean.isWirelessGuestBand6GEnable());
        g3(wirelessInfoBean.getAnyWirelessGuest());
        i3(wirelessInfoBean);
        if (!this.f71179l.o0() || !wirelessInfoBean.isWirelessHostBand6GEnable()) {
            tPConstraintCardView = ((he) this.f21616j).f82420e;
            i10 = 8;
        } else {
            e3(wirelessInfoBean.getWirelessGuest6G());
            this.f71187t.setCombineAdvance(Boolean.TRUE);
            tPConstraintCardView = ((he) this.f21616j).f82420e;
        }
        tPConstraintCardView.setVisibility(i10);
        ((he) this.f21616j).f82424i.setVisibility(i10);
    }

    /* access modifiers changed from: protected */
    public void l1(@org.jetbrains.annotations.Nullable @Nullable Bundle bundle) {
        this.f71179l = (r1) new w0((a1) requireActivity(), (w0.b) new com.tplink.tpm5.component.core.i(requireActivity())).a(r1.class);
        this.f71188u = N2();
        e2();
        c3();
    }
}
