package com.tplink.tpm5.component.more.wireless.view;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.g;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.core.widget.TextViewCompat;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import b.b;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.apps.design.view.CommonWebActivity;
import com.tplink.apps.extensions.resource.k;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseFragment;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.afc.repository.bo.AfcSettingBean;
import com.tplink.tpm5.component.more.wireless.bean.WirelessMloBandType;
import com.tplink.tpm5.component.more.wireless.bean.WirelessSettingAdvancedBean;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessHostBean;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessInfoBean;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessMloInfoBean;
import com.tplink.tpm5.component.more.wireless.viewmodel.a3;
import com.tplink.tpm5.component.more.wireless.viewmodel.k2;
import com.tplink.tpm5.component.network.client.view.q7;
import com.tplink.tpm5.component.network.scaffold.view.ShareQRCFragment;
import com.tplink.tpm5.util.spannable.d;
import gk.je;
import sb.c;
import sb.d;
import x2.b;

public class WirelessSettingSupport6GFragment extends BaseFragment<je> {

    /* renamed from: y  reason: collision with root package name */
    private static c f71223y;

    /* renamed from: l  reason: collision with root package name */
    private a3 f71224l = null;

    /* renamed from: m  reason: collision with root package name */
    private k2 f71225m;

    /* renamed from: n  reason: collision with root package name */
    private String f71226n = null;

    /* renamed from: o  reason: collision with root package name */
    private String f71227o = null;

    /* renamed from: p  reason: collision with root package name */
    private String f71228p = null;

    /* renamed from: q  reason: collision with root package name */
    private boolean f71229q = false;

    /* renamed from: r  reason: collision with root package name */
    private boolean f71230r = false;

    /* renamed from: s  reason: collision with root package name */
    private boolean f71231s = false;

    /* renamed from: t  reason: collision with root package name */
    private String f71232t = null;

    /* renamed from: u  reason: collision with root package name */
    private String f71233u = null;

    /* renamed from: v  reason: collision with root package name */
    private String f71234v = null;

    /* renamed from: w  reason: collision with root package name */
    private g<Intent> f71235w;

    /* renamed from: x  reason: collision with root package name */
    private c f71236x;

    /* access modifiers changed from: private */
    public /* synthetic */ void A2(View view) {
        if (this.f71236x == null) {
            this.f71236x = new c();
        }
        if (!this.f71236x.b(d.b("com/tplink/tpm5/component/more/wireless/view/WirelessSettingSupport6GFragment", "lambda$bindView$3", new Object[]{view}))) {
            s2(1);
        }
    }

    private void A3() {
        new b(requireContext()).n(getString(R.string.eco_mode_v2_confirm_share, getString(R.string.client_sort_connection_type_mlo))).B(R.string.common_share, new pe(this)).r(R.string.common_cancel, new qe()).O();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B2(View view) {
        if (this.f71236x == null) {
            this.f71236x = new c();
        }
        if (!this.f71236x.b(d.b("com/tplink/tpm5/component/more/wireless/view/WirelessSettingSupport6GFragment", "lambda$bindView$4", new Object[]{view}))) {
            s2(3);
        }
    }

    private void B3() {
        sk.c.k().u(a.b.K, a.C0470a.f59088b2);
        ShareQRCFragment.H3(((je) this.f21616j).f82953u.getContent().getText().toString(), this.f71228p, getString(R.string.wireless_share_mlo_network), this.f71234v).show(getParentFragmentManager(), ShareQRCFragment.class.getName());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C2(View view) {
        if (this.f71236x == null) {
            this.f71236x = new c();
        }
        if (!this.f71236x.b(d.b("com/tplink/tpm5/component/more/wireless/view/WirelessSettingSupport6GFragment", "lambda$bindView$5", new Object[]{view}))) {
            r2();
        }
    }

    private void C3() {
        int i10 = 8;
        if (!this.f71224l.Q()) {
            ((je) this.f21616j).f82936d.setVisibility(8);
            ((je) this.f21616j).E.setVisibility(8);
        } else if (this.f71224l.M()) {
            u3();
        } else {
            ((je) this.f21616j).f82936d.setVisibility(0);
            ((je) this.f21616j).E.setVisibility(8);
            ((je) this.f21616j).f82946n.setVisibility(8);
            ((je) this.f21616j).f82936d.setEnabled(false);
            ((je) this.f21616j).f82944l.getTitle().setEnabled(false);
            boolean X = this.f71224l.X();
            ((je) this.f21616j).f82945m.setVisibility(X ? 8 : 0);
            TPSingleLineItemView tPSingleLineItemView = ((je) this.f21616j).f82943k;
            if (X) {
                i10 = 0;
            }
            tPSingleLineItemView.setVisibility(i10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D2(View view) {
        if (this.f71236x == null) {
            this.f71236x = new c();
        }
        if (!this.f71236x.b(d.b("com/tplink/tpm5/component/more/wireless/view/WirelessSettingSupport6GFragment", "lambda$bindView$6", new Object[]{view}))) {
            p2();
        }
    }

    private void D3() {
        if (getContext() != null) {
            View inflate = getLayoutInflater().inflate(R.layout.dialog_alert_custom_title, (ViewGroup) null);
            ((TextView) inflate.findViewById(R.id.title)).setText(R.string.wireless_afc_mlo_turn_on_title);
            new b(getContext()).B(R.string.common_turn_on, new we(this)).r(R.string.common_cancel, new xe()).f(inflate).O();
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void E2(TPTwoLineItemView tPTwoLineItemView, View view) {
        if (f71223y == null) {
            f71223y = new c();
        }
        if (!f71223y.b(d.b("com/tplink/tpm5/component/more/wireless/view/WirelessSettingSupport6GFragment", "lambda$getPasswordContentDescription$17", new Object[]{view}))) {
            tPTwoLineItemView.getEndIcon().performClick();
        }
    }

    private void E3(WirelessHostBean wirelessHostBean, Boolean bool, Boolean bool2) {
        if (getContext() != null) {
            View inflate = getLayoutInflater().inflate(R.layout.dialog_alert_custom_title, (ViewGroup) null);
            TextView textView = (TextView) inflate.findViewById(R.id.title);
            textView.setText(R.string.wireless_afc_retry_confirm_title);
            textView.setContentDescription(q7.s(requireContext(), textView.getText().toString()));
            new b(getContext()).f(inflate).m(R.string.wireless_afc_enable_wireless6g_message).B(R.string.wireless_6g_network_enable_title, new be(this, wirelessHostBean, bool, bool2)).r(R.string.common_cancel, new ce()).O();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String F2() {
        if (((je) this.f21616j).f82942j.getVisibility() != 8) {
            return q7.s(requireContext(), ((je) this.f21616j).f82944l.getTitle().getText().toString());
        }
        return com.tplink.design.util.accessibility.g.s(q7.s(requireContext(), ((je) this.f21616j).f82944l.getTitle().getText().toString()), getString(R.string.common_on));
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0048, code lost:
        if ("super_low_power".equals(r1.getType()) != false) goto L_0x001f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0027, code lost:
        if (r4.isEcoAutoLevel2() != false) goto L_0x0029;
     */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0072  */
    /* JADX WARNING: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void F3(com.tplink.tpm5.component.more.ecomode.advanced.repository.bo.EcoModeAdvancedBean r4) {
        /*
            r3 = this;
            if (r4 != 0) goto L_0x0003
            return
        L_0x0003:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            java.lang.Boolean r1 = r4.getActive()
            boolean r0 = r0.equals(r1)
            com.tplink.tpm5.component.more.ecomode.advanced.repository.bo.PowerModeAdvancedBean r1 = r4.getPowerModeBean()
            com.tplink.tpm5.component.more.wireless.viewmodel.a3 r2 = r3.f71224l
            boolean r2 = r2.R()
            if (r2 == 0) goto L_0x002d
            boolean r0 = r4.isEcoAutoLevel3()
            if (r0 == 0) goto L_0x0023
        L_0x001f:
            r3.s3()
            goto L_0x004e
        L_0x0023:
            boolean r4 = r4.isEcoAutoLevel2()
            if (r4 == 0) goto L_0x004b
        L_0x0029:
            r3.r3()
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
            r3.t3()
        L_0x004e:
            com.tplink.tpm5.component.more.wireless.viewmodel.a3 r4 = r3.f71224l
            boolean r4 = r4.W()
            if (r4 == 0) goto L_0x0075
            com.tplink.tpm5.component.more.wireless.viewmodel.a3 r4 = r3.f71224l
            boolean r4 = r4.M()
            if (r4 == 0) goto L_0x0075
            com.tplink.tpm5.component.more.wireless.viewmodel.a3 r4 = r3.f71224l
            androidx.lifecycle.LiveData r4 = r4.D()
            java.lang.Object r4 = r4.f()
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessInfoBean r4 = (com.tplink.tpm5.component.more.wireless.repository.bo.WirelessInfoBean) r4
            if (r4 == 0) goto L_0x0075
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r4 = r4.getBandOn6G()
            if (r4 != 0) goto L_0x0075
            r3.u3()
        L_0x0075:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.wireless.view.WirelessSettingSupport6GFragment.F3(com.tplink.tpm5.component.more.ecomode.advanced.repository.bo.EcoModeAdvancedBean):void");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String G2() {
        return getString(R.string.guest_network_title_hint);
    }

    /* access modifiers changed from: private */
    public void G3(AfcSettingBean afcSettingBean) {
        if (!this.f71224l.W() || !this.f71224l.n1() || !this.f71224l.p1()) {
            ((je) this.f21616j).f82944l.setTitleText((int) R.string.wireless_band_6_network);
            ((je) this.f21616j).f82944l.setEndIcon((int) R.drawable.mp_svg_arrow_end);
            ((je) this.f21616j).f82944l.setActionMode(0);
            ((je) this.f21616j).D.setVisibility(8);
            return;
        }
        L3(afcSettingBean);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String H2() {
        if (((je) this.f21616j).f82940h.getVisibility() != 8) {
            return q7.s(requireContext(), ((je) this.f21616j).B.getTitle().getText().toString());
        }
        return com.tplink.design.util.accessibility.g.s(q7.s(requireContext(), ((je) this.f21616j).B.getTitle().getText().toString()), getString(R.string.common_on));
    }

    /* JADX WARNING: Removed duplicated region for block: B:29:0x008b  */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x0220  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void H3(com.tplink.tpm5.component.more.wireless.repository.bo.WirelessInfoBean r10) {
        /*
            r9 = this;
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessHostBean r0 = r10.getWirelessHost6G1()
            r1 = 0
            if (r0 != 0) goto L_0x0009
            r0 = r1
            goto L_0x0015
        L_0x0009:
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessHostBean r0 = r10.getWirelessHost6G1()
            boolean r0 = r0.isEnable()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
        L_0x0015:
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessHostBean r2 = r10.getWirelessHost6G2()
            if (r2 != 0) goto L_0x001d
            r2 = r1
            goto L_0x0029
        L_0x001d:
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessHostBean r2 = r10.getWirelessHost6G2()
            boolean r2 = r2.isEnable()
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
        L_0x0029:
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            boolean r4 = r3.equals(r0)
            if (r4 == 0) goto L_0x0036
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessHostBean r3 = r10.getWirelessHost6G1()
            goto L_0x0042
        L_0x0036:
            boolean r3 = r3.equals(r2)
            if (r3 == 0) goto L_0x0041
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessHostBean r3 = r10.getWirelessHost6G2()
            goto L_0x0042
        L_0x0041:
            r3 = r1
        L_0x0042:
            if (r3 != 0) goto L_0x0048
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessHostBean r3 = r10.getWirelessHost6G()
        L_0x0048:
            r10 = 0
            r4 = 8
            if (r3 == 0) goto L_0x0077
            boolean r5 = r3.isEnable()
            if (r5 == 0) goto L_0x0077
            T r5 = r9.f21616j
            gk.je r5 = (gk.je) r5
            androidx.constraintlayout.widget.Group r5 = r5.f82946n
            r5.setVisibility(r10)
            com.tplink.tpm5.component.more.wireless.viewmodel.a3 r5 = r9.f71224l
            boolean r5 = r5.Q()
            if (r5 == 0) goto L_0x006d
            com.tplink.tpm5.component.more.wireless.viewmodel.a3 r5 = r9.f71224l
            boolean r5 = r5.M()
            if (r5 == 0) goto L_0x006d
            goto L_0x0080
        L_0x006d:
            T r5 = r9.f21616j
            gk.je r5 = (gk.je) r5
            android.widget.TextView r5 = r5.E
            r5.setVisibility(r10)
            goto L_0x0089
        L_0x0077:
            T r5 = r9.f21616j
            gk.je r5 = (gk.je) r5
            androidx.constraintlayout.widget.Group r5 = r5.f82946n
            r5.setVisibility(r4)
        L_0x0080:
            T r5 = r9.f21616j
            gk.je r5 = (gk.je) r5
            android.widget.TextView r5 = r5.E
            r5.setVisibility(r4)
        L_0x0089:
            if (r3 == 0) goto L_0x0220
            java.lang.String r5 = r3.getPassword()
            r9.f71227o = r5
            java.lang.String r5 = r3.getEncryptionMode()
            r9.f71233u = r5
            boolean r5 = r3.isEnableHideSSID()
            T r6 = r9.f21616j
            gk.je r6 = (gk.je) r6
            com.tplink.design.list.TPTwoLineItemView r6 = r6.f82957y
            java.lang.String r7 = r3.getSsid()
            r6.setContentText((java.lang.String) r7)
            T r6 = r9.f21616j
            gk.je r6 = (gk.je) r6
            androidx.constraintlayout.widget.Group r6 = r6.f82946n
            boolean r7 = r3.isEnable()
            if (r7 == 0) goto L_0x00b6
            r7 = r10
            goto L_0x00b7
        L_0x00b6:
            r7 = r4
        L_0x00b7:
            r6.setVisibility(r7)
            boolean r6 = r3.isEnable()
            if (r6 != 0) goto L_0x00ca
            com.tplink.tpm5.component.more.wireless.viewmodel.a3 r6 = r9.f71224l
            boolean r6 = r6.X()
            if (r6 == 0) goto L_0x00ca
            r6 = 1
            goto L_0x00cb
        L_0x00ca:
            r6 = r10
        L_0x00cb:
            T r7 = r9.f21616j
            gk.je r7 = (gk.je) r7
            com.tplink.design.list.TPTwoLineItemView r7 = r7.f82945m
            boolean r8 = r3.isEnable()
            if (r8 != 0) goto L_0x00dc
            if (r6 == 0) goto L_0x00da
            goto L_0x00dc
        L_0x00da:
            r8 = r10
            goto L_0x00dd
        L_0x00dc:
            r8 = r4
        L_0x00dd:
            r7.setVisibility(r8)
            T r7 = r9.f21616j
            gk.je r7 = (gk.je) r7
            com.tplink.design.list.TPSingleLineItemView r7 = r7.f82943k
            if (r6 == 0) goto L_0x00ea
            r8 = r10
            goto L_0x00eb
        L_0x00ea:
            r8 = r4
        L_0x00eb:
            r7.setVisibility(r8)
            com.tplink.tpm5.component.more.wireless.viewmodel.a3 r7 = r9.f71224l
            boolean r7 = r7.Q()
            if (r7 == 0) goto L_0x0108
            com.tplink.tpm5.component.more.wireless.viewmodel.a3 r7 = r9.f71224l
            boolean r7 = r7.M()
            if (r7 == 0) goto L_0x0108
            T r6 = r9.f21616j
            gk.je r6 = (gk.je) r6
            android.widget.TextView r6 = r6.f82942j
            r6.setVisibility(r4)
            goto L_0x0116
        L_0x0108:
            T r7 = r9.f21616j
            gk.je r7 = (gk.je) r7
            android.widget.TextView r7 = r7.f82942j
            if (r6 == 0) goto L_0x0112
            r6 = r10
            goto L_0x0113
        L_0x0112:
            r6 = r4
        L_0x0113:
            r7.setVisibility(r6)
        L_0x0116:
            java.lang.String r6 = r3.getSsid()
            boolean r6 = android.text.TextUtils.isEmpty(r6)
            if (r6 == 0) goto L_0x0124
            r6 = 2131961061(0x7f1324e5, float:1.9558808E38)
            goto L_0x0127
        L_0x0124:
            r6 = 2131961062(0x7f1324e6, float:1.955881E38)
        L_0x0127:
            java.lang.String r6 = r9.getString(r6)
            T r7 = r9.f21616j
            gk.je r7 = (gk.je) r7
            android.widget.TextView r7 = r7.E
            r7.setText(r6)
            T r7 = r9.f21616j
            gk.je r7 = (gk.je) r7
            android.widget.TextView r7 = r7.E
            android.content.Context r8 = r9.requireContext()
            java.lang.String r6 = com.tplink.tpm5.component.network.client.view.q7.s(r8, r6)
            r7.setContentDescription(r6)
            T r6 = r9.f21616j
            gk.je r6 = (gk.je) r6
            android.widget.TextView r6 = r6.f82942j
            com.tplink.tpm5.component.more.wireless.view.jd r7 = new com.tplink.tpm5.component.more.wireless.view.jd
            r7.<init>(r9, r3, r0, r2)
            r6.setOnClickListener(r7)
            java.lang.String r0 = r9.f71227o
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L_0x018f
            T r0 = r9.f21616j
            gk.je r0 = (gk.je) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f82955w
            r2 = 2131954436(0x7f130b04, float:1.9545371E38)
            r0.setTitleText((int) r2)
            T r0 = r9.f21616j
            gk.je r0 = (gk.je) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f82955w
            android.widget.TextView r0 = r0.getContent()
            r0.setVisibility(r4)
            T r0 = r9.f21616j
            gk.je r0 = (gk.je) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f82955w
            r0.setEndIcon((android.graphics.drawable.Drawable) r1)
            T r0 = r9.f21616j
            gk.je r0 = (gk.je) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f82955w
            android.widget.TextView r0 = r0.getContent()
            android.text.method.HideReturnsTransformationMethod r1 = android.text.method.HideReturnsTransformationMethod.getInstance()
            r0.setTransformationMethod(r1)
            goto L_0x01d0
        L_0x018f:
            T r0 = r9.f21616j
            gk.je r0 = (gk.je) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f82955w
            android.widget.TextView r0 = r0.getContent()
            r0.setVisibility(r10)
            T r0 = r9.f21616j
            gk.je r0 = (gk.je) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f82955w
            r1 = 2131953206(0x7f130636, float:1.9542876E38)
            r0.setTitleText((int) r1)
            T r0 = r9.f21616j
            gk.je r0 = (gk.je) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f82955w
            java.lang.String r1 = r9.f71227o
            r0.setContentText((java.lang.String) r1)
            boolean r0 = r9.f71230r
            T r1 = r9.f21616j
            gk.je r1 = (gk.je) r1
            com.tplink.design.list.TPTwoLineItemView r1 = r1.f82955w
            r9.p3(r0, r1)
            T r0 = r9.f21616j
            gk.je r0 = (gk.je) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f82955w
            android.widget.ImageView r0 = r0.getEndIcon()
            com.tplink.tpm5.component.more.wireless.view.kd r1 = new com.tplink.tpm5.component.more.wireless.view.kd
            r1.<init>(r9)
            r0.setOnClickListener(r1)
        L_0x01d0:
            if (r5 == 0) goto L_0x0212
            boolean r0 = r3.isEnable()
            if (r0 == 0) goto L_0x0212
            T r0 = r9.f21616j
            gk.je r0 = (gk.je) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f82957y
            android.widget.TextView r0 = r0.getLabel()
            r0.setVisibility(r10)
            T r10 = r9.f21616j
            gk.je r10 = (gk.je) r10
            com.tplink.design.list.TPTwoLineItemView r10 = r10.f82957y
            android.widget.TextView r10 = r10.getLabel()
            r0 = 2131233099(0x7f08094b, float:1.8082326E38)
            r10.setBackgroundResource(r0)
            T r10 = r9.f21616j
            gk.je r10 = (gk.je) r10
            com.tplink.design.list.TPTwoLineItemView r10 = r10.f82957y
            android.widget.TextView r10 = r10.getLabel()
            r0 = 2132018654(0x7f1405de, float:1.967562E38)
            androidx.core.widget.TextViewCompat.E(r10, r0)
            T r10 = r9.f21616j
            gk.je r10 = (gk.je) r10
            com.tplink.design.list.TPTwoLineItemView r10 = r10.f82957y
            r0 = 2131961199(0x7f13256f, float:1.9559088E38)
            r10.setLabelText((int) r0)
            goto L_0x0241
        L_0x0212:
            T r10 = r9.f21616j
            gk.je r10 = (gk.je) r10
            com.tplink.design.list.TPTwoLineItemView r10 = r10.f82957y
            android.widget.TextView r10 = r10.getLabel()
            r10.setVisibility(r4)
            goto L_0x0241
        L_0x0220:
            r9.f71227o = r1
            T r0 = r9.f21616j
            gk.je r0 = (gk.je) r0
            androidx.constraintlayout.widget.Group r0 = r0.f82946n
            r0.setVisibility(r4)
            T r0 = r9.f21616j
            gk.je r0 = (gk.je) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f82956x
            android.widget.TextView r0 = r0.getLabel()
            r0.setVisibility(r4)
            T r0 = r9.f21616j
            gk.je r0 = (gk.je) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f82945m
            r0.setVisibility(r10)
        L_0x0241:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.wireless.view.WirelessSettingSupport6GFragment.H3(com.tplink.tpm5.component.more.wireless.repository.bo.WirelessInfoBean):void");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String I2() {
        return getString(R.string.guest_network_title_hint);
    }

    private void I3(WirelessHostBean wirelessHostBean) {
        if (wirelessHostBean != null) {
            this.f71226n = wirelessHostBean.getPassword();
            this.f71232t = wirelessHostBean.getEncryptionMode();
            ((je) this.f21616j).f82956x.setContentText(wirelessHostBean.getSsid());
            boolean isEnableHideSSID = wirelessHostBean.isEnableHideSSID();
            if (TextUtils.isEmpty(this.f71226n)) {
                ((je) this.f21616j).f82954v.setTitleText((int) R.string.iot_network_encryption_option_no_passwd);
                ((je) this.f21616j).f82954v.getContent().setVisibility(8);
                ((je) this.f21616j).f82954v.setEndIcon((Drawable) null);
                ((je) this.f21616j).f82954v.getContent().setTransformationMethod(HideReturnsTransformationMethod.getInstance());
            } else {
                ((je) this.f21616j).f82954v.getContent().setVisibility(0);
                ((je) this.f21616j).f82954v.setTitleText((int) R.string.common_password);
                ((je) this.f21616j).f82954v.setContentText(this.f71226n);
                p3(this.f71229q, ((je) this.f21616j).f82954v);
                ((je) this.f21616j).f82954v.getEndIcon().setOnClickListener(new me(this));
            }
            if (isEnableHideSSID) {
                ((je) this.f21616j).f82956x.getLabel().setVisibility(0);
                ((je) this.f21616j).f82956x.getLabel().setBackgroundResource(R.drawable.shape_rect_bg_hidden_tag);
                TextViewCompat.E(((je) this.f21616j).f82956x.getLabel(), 2132018654);
                ((je) this.f21616j).f82956x.setLabelText((int) R.string.wireless_hidden_network_new);
                return;
            }
        } else {
            this.f71226n = null;
        }
        ((je) this.f21616j).f82956x.getLabel().setVisibility(8);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String J2() {
        return com.tplink.design.util.accessibility.g.s(q7.s(requireContext(), ((je) this.f21616j).f82941i.getTitle().getText().toString()), getString(R.string.common_on));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String K2() {
        return getString(R.string.guest_network_title_hint);
    }

    /* access modifiers changed from: private */
    public void K3(k<WirelessMloInfoBean> kVar) {
        String str;
        if (kVar == null || kVar.c() == null || kVar.c().getMlo() == null) {
            this.f71228p = null;
            ((je) this.f21616j).f82949q.setVisibility(0);
            ((je) this.f21616j).f82950r.setVisibility(8);
            return;
        }
        this.f71228p = kVar.c().getMlo().getPassword();
        this.f71234v = kVar.c().getMlo().getEncryptionMode();
        boolean z10 = this.f71224l.Q() && this.f71224l.M();
        if (!kVar.c().getMlo().isEnable() || z10) {
            ((je) this.f21616j).f82949q.setVisibility(0);
            ((je) this.f21616j).f82950r.setVisibility(8);
            ((je) this.f21616j).f82940h.setVisibility(0);
            ((je) this.f21616j).f82956x.getLabel().setVisibility(8);
            ((je) this.f21616j).B.setTitleText(getString(R.string.onboarding_mlo_network_title));
            ((je) this.f21616j).A.setVisibility(8);
            ((je) this.f21616j).f82958z.setVisibility(8);
            return;
        }
        boolean isEnableHideSsid = kVar.c().getMlo().isEnableHideSsid();
        ((je) this.f21616j).f82949q.setVisibility(8);
        ((je) this.f21616j).f82950r.setVisibility(0);
        int bandToStringSimple = WirelessMloBandType.bandToStringSimple(kVar.c().getMlo().getBand());
        if (bandToStringSimple == -1) {
            str = getString(R.string.onboarding_mlo_network_title);
        } else {
            str = getString(R.string.onboarding_mlo_network_title) + getString(R.string.common_place_holder, getString(bandToStringSimple));
        }
        ((je) this.f21616j).f82953u.setContentText(kVar.c().getMlo().getSsid());
        if ("owe".equals(kVar.c().getMlo().getEncryptionMode())) {
            ((je) this.f21616j).f82951s.setTitleText((int) R.string.iot_network_encryption_option_no_passwd);
            ((je) this.f21616j).f82951s.getContent().setVisibility(8);
            ((je) this.f21616j).f82951s.setEndIcon((Drawable) null);
            ((je) this.f21616j).f82951s.getContent().setTransformationMethod(HideReturnsTransformationMethod.getInstance());
        } else {
            ((je) this.f21616j).f82951s.getContent().setVisibility(0);
            ((je) this.f21616j).f82951s.setTitleText((int) R.string.common_password);
            ((je) this.f21616j).f82951s.setContentText(this.f71228p);
            p3(this.f71231s, ((je) this.f21616j).f82951s);
            ((je) this.f21616j).f82951s.getEndIcon().setOnClickListener(new ne(this));
        }
        ((je) this.f21616j).B.setTitleText(str);
        TextView label = ((je) this.f21616j).f82953u.getLabel();
        if (isEnableHideSsid) {
            label.setVisibility(0);
            ((je) this.f21616j).f82953u.getLabel().setBackgroundResource(R.drawable.shape_rect_bg_hidden_tag);
            TextViewCompat.E(((je) this.f21616j).f82953u.getLabel(), 2132018654);
            ((je) this.f21616j).f82953u.setLabelText((int) R.string.wireless_hidden_network_new);
        } else {
            label.setVisibility(8);
        }
        ((je) this.f21616j).A.setVisibility(0);
        ((je) this.f21616j).f82958z.setVisibility(0);
        ((je) this.f21616j).f82958z.setOnClickListener(new oe(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String L2(TPTwoLineItemView tPTwoLineItemView) {
        return com.tplink.design.util.accessibility.g.s(getString(R.string.wireless_main_network_ssid), tPTwoLineItemView.getContent().getText().toString());
    }

    private void L3(AfcSettingBean afcSettingBean) {
        TextView textView;
        Context context;
        int B0;
        if (afcSettingBean != null && afcSettingBean.isEnable() && afcSettingBean.isAfcLoading()) {
            ((je) this.f21616j).f82944l.setTitleText((int) R.string.wireless_band_6_network);
            ((je) this.f21616j).f82944l.setEndIcon(0);
            ((je) this.f21616j).f82944l.setActionMode(4);
            ((je) this.f21616j).D.setText(k2(true));
            T t10 = this.f21616j;
            textView = ((je) t10).D;
            context = ((je) t10).D.getContext();
            B0 = R.color.tpds_text_color_secondary;
        } else if (afcSettingBean == null || !afcSettingBean.isEnable() || !afcSettingBean.isAfcFailure()) {
            ((je) this.f21616j).f82944l.setTitleText((int) R.string.wireless_band_6_network);
            ((je) this.f21616j).f82944l.setEndIcon((int) R.drawable.mp_svg_arrow_end);
            ((je) this.f21616j).f82944l.setActionMode(0);
            ((je) this.f21616j).D.setVisibility(8);
            return;
        } else {
            ((je) this.f21616j).f82944l.setTitleText(l2());
            ((je) this.f21616j).f82944l.setEndIcon((int) R.drawable.mp_svg_arrow_end);
            ((je) this.f21616j).f82944l.setActionMode(0);
            ((je) this.f21616j).D.setText(k2(false));
            T t11 = this.f21616j;
            textView = ((je) t11).D;
            context = ((je) t11).D.getContext();
            B0 = B0(R.attr.colorSecondaryVariant);
        }
        textView.setTextColor(ContextCompat.getColorStateList(context, B0));
        ((je) this.f21616j).D.setVisibility(0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String N2(int i10) {
        String m22 = m2(i10);
        boolean n22 = n2(i10);
        if (TextUtils.isEmpty(m22)) {
            return "";
        }
        return getString(n22 ? R.string.wireless_network_password_hide_hint : R.string.wireless_network_password_show_hint);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O2(ActivityResult activityResult) {
        if (activityResult.c() == -1) {
            this.f71224l.E();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P2(View view) {
        if (this.f71236x == null) {
            this.f71236x = new c();
        }
        if (!this.f71236x.b(d.b("com/tplink/tpm5/component/more/wireless/view/WirelessSettingSupport6GFragment", "lambda$showEcoLv2Mode$25", new Object[]{view}))) {
            y3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q2(View view) {
        if (this.f71236x == null) {
            this.f71236x = new c();
        }
        if (!this.f71236x.b(d.b("com/tplink/tpm5/component/more/wireless/view/WirelessSettingSupport6GFragment", "lambda$showEcoLv2Mode$26", new Object[]{view}))) {
            v3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R2(View view) {
        if (this.f71236x == null) {
            this.f71236x = new c();
        }
        if (!this.f71236x.b(d.b("com/tplink/tpm5/component/more/wireless/view/WirelessSettingSupport6GFragment", "lambda$showEcoLv2Mode$27", new Object[]{view}))) {
            A3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S2(View view) {
        if (this.f71236x == null) {
            this.f71236x = new c();
        }
        if (!this.f71236x.b(d.b("com/tplink/tpm5/component/more/wireless/view/WirelessSettingSupport6GFragment", "lambda$showEcoLv3Mode$28", new Object[]{view}))) {
            x3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T2(View view) {
        if (this.f71236x == null) {
            this.f71236x = new c();
        }
        if (!this.f71236x.b(d.b("com/tplink/tpm5/component/more/wireless/view/WirelessSettingSupport6GFragment", "lambda$showEcoLv3Mode$29", new Object[]{view}))) {
            v3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U2(View view) {
        if (this.f71236x == null) {
            this.f71236x = new c();
        }
        if (!this.f71236x.b(d.b("com/tplink/tpm5/component/more/wireless/view/WirelessSettingSupport6GFragment", "lambda$showEcoLv3Mode$30", new Object[]{view}))) {
            A3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V2(View view) {
        if (this.f71236x == null) {
            this.f71236x = new c();
        }
        if (!this.f71236x.b(d.b("com/tplink/tpm5/component/more/wireless/view/WirelessSettingSupport6GFragment", "lambda$showEcoOffMode$31", new Object[]{view}))) {
            y3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W2(View view) {
        if (this.f71236x == null) {
            this.f71236x = new c();
        }
        if (!this.f71236x.b(d.b("com/tplink/tpm5/component/more/wireless/view/WirelessSettingSupport6GFragment", "lambda$showEcoOffMode$32", new Object[]{view}))) {
            w3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X2(View view) {
        if (this.f71236x == null) {
            this.f71236x = new c();
        }
        if (!this.f71236x.b(d.b("com/tplink/tpm5/component/more/wireless/view/WirelessSettingSupport6GFragment", "lambda$showEcoOffMode$33", new Object[]{view}))) {
            B3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y2(DialogInterface dialogInterface, int i10) {
        w3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a3(DialogInterface dialogInterface, int i10) {
        y3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c3(DialogInterface dialogInterface, int i10) {
        B3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e3(DialogInterface dialogInterface, int i10) {
        this.f71225m.H0(true);
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g3(WirelessHostBean wirelessHostBean, Boolean bool, Boolean bool2, DialogInterface dialogInterface, int i10) {
        u2(wirelessHostBean, bool, bool2);
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i3(View view) {
        if (this.f71236x == null) {
            this.f71236x = new c();
        }
        if (!this.f71236x.b(d.b("com/tplink/tpm5/component/more/wireless/view/WirelessSettingSupport6GFragment", "lambda$subscribeViewModel$7", new Object[]{view}))) {
            if (this.f71224l.U()) {
                e1(((je) this.f21616j).getRoot());
            } else if (this.f71225m.O0()) {
                D3();
            } else {
                this.f71225m.H0(true);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j3(WirelessHostBean wirelessHostBean, Boolean bool, Boolean bool2, View view) {
        if (this.f71236x == null) {
            this.f71236x = new c();
        }
        if (!this.f71236x.b(d.b("com/tplink/tpm5/component/more/wireless/view/WirelessSettingSupport6GFragment", "lambda$updateMainNetwork6GInfo$19", new Object[]{view}))) {
            if (this.f71224l.U()) {
                e1(((je) this.f21616j).getRoot());
            } else if (this.f71224l.p1()) {
                E3(wirelessHostBean, bool, bool2);
            } else {
                u2(wirelessHostBean, bool, bool2);
            }
        }
    }

    private CharSequence k2(boolean z10) {
        if (getContext() == null) {
            if (z10) {
                return getString(R.string.wireless_afc_totally_enabling_loading_tip);
            }
            return getString(R.string.wireless_afc_obtain_status_failed, "");
        } else if (z10) {
            return getString(R.string.wireless_afc_totally_enabling_loading_tip);
        } else {
            return com.tplink.tpm5.util.spannable.d.H().z(getContext(), getString(R.string.wireless_afc_obtain_status_failed, ""), R.drawable.svg_warning_circle, true, 16, 16, (d.s) null);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k3(View view) {
        if (this.f71236x == null) {
            this.f71236x = new c();
        }
        if (!this.f71236x.b(sb.d.b("com/tplink/tpm5/component/more/wireless/view/WirelessSettingSupport6GFragment", "lambda$updateMainNetwork6GInfo$20", new Object[]{view}))) {
            boolean z10 = !this.f71230r;
            this.f71230r = z10;
            p3(z10, ((je) this.f21616j).f82955w);
        }
    }

    private CharSequence l2() {
        String string = getString(R.string.wireless_band_6_network);
        return getContext() == null ? string : com.tplink.tpm5.util.spannable.d.H().z(getContext(), string, R.drawable.svg_warning_circle, false, 16, 16, (d.s) null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l3(View view) {
        if (this.f71236x == null) {
            this.f71236x = new c();
        }
        if (!this.f71236x.b(sb.d.b("com/tplink/tpm5/component/more/wireless/view/WirelessSettingSupport6GFragment", "lambda$updateMainNetworkInfo$18", new Object[]{view}))) {
            boolean z10 = !this.f71229q;
            this.f71229q = z10;
            p3(z10, ((je) this.f21616j).f82954v);
        }
    }

    private String m2(int i10) {
        return 1 == i10 ? this.f71226n : 3 == i10 ? this.f71227o : this.f71228p;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m3(View view) {
        if (this.f71236x == null) {
            this.f71236x = new c();
        }
        if (!this.f71236x.b(sb.d.b("com/tplink/tpm5/component/more/wireless/view/WirelessSettingSupport6GFragment", "lambda$updateMloNetworkInfo$23", new Object[]{view}))) {
            boolean z10 = !this.f71231s;
            this.f71231s = z10;
            p3(z10, ((je) this.f21616j).f82951s);
        }
    }

    private boolean n2(int i10) {
        return 1 == i10 ? this.f71229q : 3 == i10 ? this.f71230r : this.f71231s;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n3(View view) {
        if (this.f71236x == null) {
            this.f71236x = new c();
        }
        if (!this.f71236x.b(sb.d.b("com/tplink/tpm5/component/more/wireless/view/WirelessSettingSupport6GFragment", "lambda$updateMloNetworkInfo$24", new Object[]{view}))) {
            q2();
        }
    }

    /* access modifiers changed from: private */
    @NonNull
    /* renamed from: o2 */
    public String M2(TPTwoLineItemView tPTwoLineItemView, int i10) {
        String m22 = m2(i10);
        boolean n22 = n2(i10);
        if (TextUtils.isEmpty(m22)) {
            if (com.tplink.design.util.accessibility.g.q(requireContext())) {
                tPTwoLineItemView.setOnClickListener((View.OnClickListener) null);
                tPTwoLineItemView.setClickable(false);
            }
            return getString(R.string.iot_network_encryption_option_no_passwd);
        }
        if (com.tplink.design.util.accessibility.g.q(requireContext())) {
            tPTwoLineItemView.setOnClickListener(new te(tPTwoLineItemView));
        }
        return com.tplink.design.util.accessibility.g.s(getString(R.string.common_password), n22 ? tPTwoLineItemView.getContent().getText().toString() : getString(R.string.wireless_hidden_network_new));
    }

    private g<Intent> o3() {
        return registerForActivityResult(new b.n(), new ld(this));
    }

    private void p2() {
        Bundle bundle = new Bundle();
        bundle.putString("entry", a.c.f59419o4);
        this.f71235w.b(r0(this.f71224l.Q() ? "tplink://modular.platform/feature/more/ecomode" : "tplink://modular.platform/feature/more/ecomode/general", bundle, (Integer) null));
    }

    private void p3(boolean z10, TPTwoLineItemView tPTwoLineItemView) {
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

    private void q2() {
        Intent intent = new Intent(requireContext(), CommonWebActivity.class);
        intent.putExtra("url", "https://www.tp-link.com/support/faq/3911/?app=deco");
        startActivity(intent);
    }

    private void q3(boolean z10) {
        ((je) this.f21616j).f82937e.setEnabled(z10);
        ((je) this.f21616j).f82941i.getTitle().setEnabled(z10);
        ((je) this.f21616j).f82936d.setEnabled(z10);
        ((je) this.f21616j).f82944l.getTitle().setEnabled(z10);
        ((je) this.f21616j).f82945m.getTitle().setEnabled(z10);
        ((je) this.f21616j).f82938f.setEnabled(z10);
        ((je) this.f21616j).B.getTitle().setEnabled(z10);
    }

    private void r2() {
        sk.c.k().u(a.b.K, a.C0470a.Z1);
        startActivity(new Intent(requireContext(), WirelessMloSettingHomeActivity.class));
    }

    private void r3() {
        ((je) this.f21616j).f82948p.setOnClickListener(new le(this));
        ((je) this.f21616j).f82947o.setOnClickListener(new ue(this));
        ((je) this.f21616j).f82952t.setOnClickListener(new ve(this));
        ((je) this.f21616j).f82941i.getEndIcon().setVisibility(0);
        ((je) this.f21616j).f82944l.getEndIcon().setVisibility(8);
        ((je) this.f21616j).B.getEndIcon().setVisibility(8);
        ((je) this.f21616j).f82942j.setVisibility(8);
        ((je) this.f21616j).f82949q.setVisibility(0);
        ((je) this.f21616j).f82950r.setVisibility(8);
        ((je) this.f21616j).f82940h.setVisibility(8);
        ((je) this.f21616j).B.setTitleText((int) R.string.onboarding_mlo_network_title);
        ((je) this.f21616j).f82937e.setEnabled(true);
        ((je) this.f21616j).f82941i.getTitle().setEnabled(true);
        ((je) this.f21616j).f82936d.setEnabled(false);
        ((je) this.f21616j).f82944l.getTitle().setEnabled(false);
        ((je) this.f21616j).f82945m.getTitle().setEnabled(false);
        ((je) this.f21616j).f82938f.setEnabled(false);
        ((je) this.f21616j).B.getTitle().setEnabled(false);
        ((je) this.f21616j).f82935c.setVisibility(0);
        ((je) this.f21616j).f82934b.setVisibility(0);
        if (this.f71224l.W()) {
            ((je) this.f21616j).E.setVisibility(8);
        }
        if (this.f71224l.g0()) {
            ((je) this.f21616j).E.setVisibility(8);
        }
    }

    private void s2(int i10) {
        String str;
        sk.c cVar;
        if (i10 == 1) {
            cVar = sk.c.k();
            str = "ActionBand2&5Entry";
        } else {
            cVar = sk.c.k();
            str = a.C0470a.T1;
        }
        cVar.u(a.b.K, str);
        Intent intent = new Intent(requireContext(), WirelessSettingActivity.class);
        intent.putExtra("mode", i10);
        startActivity(intent);
    }

    private void s3() {
        ((je) this.f21616j).f82948p.setOnClickListener(new ed(this));
        ((je) this.f21616j).f82947o.setOnClickListener(new pd(this));
        ((je) this.f21616j).f82952t.setOnClickListener(new ae(this));
        ((je) this.f21616j).f82941i.getEndIcon().setVisibility(8);
        ((je) this.f21616j).f82944l.getEndIcon().setVisibility(8);
        ((je) this.f21616j).B.getEndIcon().setVisibility(8);
        ((je) this.f21616j).f82942j.setVisibility(8);
        ((je) this.f21616j).f82949q.setVisibility(0);
        ((je) this.f21616j).f82950r.setVisibility(8);
        ((je) this.f21616j).f82940h.setVisibility(8);
        ((je) this.f21616j).B.setTitleText((int) R.string.onboarding_mlo_network_title);
        ((je) this.f21616j).f82937e.setEnabled(false);
        ((je) this.f21616j).f82941i.getTitle().setEnabled(false);
        ((je) this.f21616j).f82936d.setEnabled(false);
        ((je) this.f21616j).f82944l.getTitle().setEnabled(false);
        ((je) this.f21616j).f82945m.getTitle().setEnabled(false);
        ((je) this.f21616j).f82938f.setEnabled(false);
        ((je) this.f21616j).B.getTitle().setEnabled(false);
        ((je) this.f21616j).E.setVisibility(8);
        ((je) this.f21616j).f82935c.setVisibility(0);
        ((je) this.f21616j).f82934b.setVisibility(0);
    }

    /* access modifiers changed from: private */
    public void t2(Integer num) {
        if (num == null) {
            com.tplink.design.dialog.b.n(requireContext(), (Integer) null, MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            if (com.tplink.design.util.accessibility.g.q(requireContext())) {
                ((je) this.f21616j).getRoot().announceForAccessibility(getString(R.string.wireless_network_turn_on_label));
                return;
            }
            return;
        }
        int intValue = num.intValue();
        com.tplink.design.dialog.b.d();
        if (intValue != 0) {
            nk.b.D(getString(R.string.common_save_failed), getView());
        }
    }

    private void t3() {
        ((je) this.f21616j).f82948p.setOnClickListener(new de(this));
        ((je) this.f21616j).f82947o.setOnClickListener(new ee(this));
        ((je) this.f21616j).f82952t.setOnClickListener(new fe(this));
        ((je) this.f21616j).f82941i.getEndIcon().setVisibility(0);
        ((je) this.f21616j).f82944l.getEndIcon().setVisibility(0);
        ((je) this.f21616j).B.getEndIcon().setVisibility(0);
        ((je) this.f21616j).f82937e.setEnabled(true);
        ((je) this.f21616j).f82941i.getTitle().setEnabled(true);
        ((je) this.f21616j).f82936d.setEnabled(true);
        ((je) this.f21616j).f82944l.getTitle().setEnabled(true);
        ((je) this.f21616j).f82945m.getTitle().setEnabled(true);
        ((je) this.f21616j).f82938f.setEnabled(true);
        ((je) this.f21616j).B.getTitle().setEnabled(true);
        ((je) this.f21616j).f82935c.setVisibility(8);
        ((je) this.f21616j).f82934b.setVisibility(8);
    }

    private void u2(@NonNull WirelessHostBean wirelessHostBean, Boolean bool, Boolean bool2) {
        WirelessSettingAdvancedBean wirelessSettingAdvancedBean = new WirelessSettingAdvancedBean();
        wirelessSettingAdvancedBean.setHideSSID(wirelessHostBean.getEnableHideSSID().booleanValue());
        if (bool != null) {
            wirelessSettingAdvancedBean.setEnable6G1(Boolean.TRUE);
        }
        if (bool2 != null) {
            wirelessSettingAdvancedBean.setEnable6G2(Boolean.TRUE);
        }
        this.f71224l.F1(true, true, wirelessHostBean.getSsid(), wirelessHostBean.getPassword(), wirelessSettingAdvancedBean, wirelessHostBean.getEncryptionMode());
    }

    private void u3() {
        ((je) this.f21616j).f82936d.setVisibility(0);
        ((je) this.f21616j).E.setVisibility(8);
        ((je) this.f21616j).f82946n.setVisibility(8);
        ((je) this.f21616j).f82945m.setVisibility(8);
        ((je) this.f21616j).f82943k.setVisibility(0);
        ((je) this.f21616j).f82936d.setEnabled(false);
        ((je) this.f21616j).f82944l.getTitle().setEnabled(false);
    }

    private void v2() {
        com.tplink.design.util.accessibility.g.g(((je) this.f21616j).f82941i).g().r(new ye(this)).h(new ze(this));
        com.tplink.design.util.accessibility.g.g(((je) this.f21616j).f82944l).g().r(new fd(this)).h(new gd(this));
        com.tplink.design.util.accessibility.g.g(((je) this.f21616j).B).g().r(new hd(this)).h(new id(this));
        com.tplink.design.util.accessibility.g.g(((je) this.f21616j).f82942j).g();
        com.tplink.design.util.accessibility.g.g(((je) this.f21616j).f82940h).g();
        com.tplink.design.util.accessibility.g.g(((je) this.f21616j).f82934b).g();
        T t10 = this.f21616j;
        w2(((je) t10).f82956x, ((je) t10).f82954v, 1);
        T t11 = this.f21616j;
        w2(((je) t11).f82957y, ((je) t11).f82955w, 3);
        T t12 = this.f21616j;
        w2(((je) t12).f82953u, ((je) t12).f82951s, 6);
    }

    private void v3() {
        new x2.b(requireContext()).n(getString(R.string.eco_mode_v2_confirm_share, getString(R.string.wireless_band_6))).B(R.string.common_share, new ge(this)).r(R.string.common_cancel, new he()).O();
    }

    private void w2(TPTwoLineItemView tPTwoLineItemView, @NonNull TPTwoLineItemView tPTwoLineItemView2, int i10) {
        com.tplink.design.util.accessibility.g.g(tPTwoLineItemView).n(View.class.getName()).r(new ie(this, tPTwoLineItemView));
        tPTwoLineItemView2.getEndIcon().setImportantForAccessibility(2);
        com.tplink.design.util.accessibility.g.g(tPTwoLineItemView2).r(new je(this, tPTwoLineItemView2, i10)).h(new ke(this, i10));
    }

    private void w3() {
        sk.c.k().u(a.b.K, "ActionBand6Share");
        ShareQRCFragment.H3(((je) this.f21616j).f82957y.getContent().getText().toString(), this.f71227o, getString(R.string.wireless_share_main_network), this.f71233u).show(getParentFragmentManager(), ShareQRCFragment.class.getName());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x2(View view) {
        if (this.f71236x == null) {
            this.f71236x = new c();
        }
        if (!this.f71236x.b(sb.d.b("com/tplink/tpm5/component/more/wireless/view/WirelessSettingSupport6GFragment", "lambda$bindView$0", new Object[]{view}))) {
            y3();
        }
    }

    private void x3() {
        new x2.b(requireContext()).n(getString(R.string.eco_mode_v2_confirm_share, getString(R.string.wireless_band_5))).B(R.string.common_share, new re(this)).r(R.string.common_cancel, new se()).O();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y2(View view) {
        if (this.f71236x == null) {
            this.f71236x = new c();
        }
        if (!this.f71236x.b(sb.d.b("com/tplink/tpm5/component/more/wireless/view/WirelessSettingSupport6GFragment", "lambda$bindView$1", new Object[]{view}))) {
            w3();
        }
    }

    private void y3() {
        sk.c.k().u(a.b.K, "ActionBand2&5Share");
        ShareQRCFragment.H3(((je) this.f21616j).f82956x.getContent().getText().toString(), this.f71226n, getString(R.string.wireless_share_main_network), this.f71232t).show(getParentFragmentManager(), ShareQRCFragment.class.getName());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z2(View view) {
        if (this.f71236x == null) {
            this.f71236x = new c();
        }
        if (!this.f71236x.b(sb.d.b("com/tplink/tpm5/component/more/wireless/view/WirelessSettingSupport6GFragment", "lambda$bindView$2", new Object[]{view}))) {
            B3();
        }
    }

    private void z3() {
        if (this.f71224l.U()) {
            ((je) this.f28066b).f82939g.getRoot().setVisibility(0);
        }
    }

    public void J3(WirelessInfoBean wirelessInfoBean) {
        int i10;
        TPSingleLineItemView tPSingleLineItemView;
        int i11;
        TPSingleLineItemView tPSingleLineItemView2;
        if (this.f71224l.d0()) {
            ((je) this.f21616j).F.setVisibility(8);
            ((je) this.f21616j).f82935c.setVisibility(0);
            ((je) this.f21616j).f82934b.setVisibility(0);
        } else {
            if (this.f71224l.V()) {
                ((je) this.f21616j).F.setText(R.string.bridge_mode_wireless_tip);
                ((je) this.f21616j).F.setVisibility(0);
            } else {
                ((je) this.f21616j).F.setVisibility(8);
            }
            ((je) this.f21616j).f82935c.setVisibility(8);
            ((je) this.f21616j).f82934b.setVisibility(8);
        }
        if (wirelessInfoBean != null) {
            boolean isWirelessHostBand2G4Enable = wirelessInfoBean.isWirelessHostBand2G4Enable();
            boolean isWirelessHostBand5GEnable = wirelessInfoBean.isWirelessHostBand5GEnable();
            if ((!isWirelessHostBand2G4Enable || !isWirelessHostBand5GEnable) && (isWirelessHostBand2G4Enable || isWirelessHostBand5GEnable)) {
                i10 = R.drawable.svg_wireless;
                if (isWirelessHostBand2G4Enable) {
                    tPSingleLineItemView2 = ((je) this.f21616j).f82941i;
                    i11 = R.string.wireless_band_2_4_network;
                } else {
                    tPSingleLineItemView2 = ((je) this.f21616j).f82941i;
                    i11 = R.string.wireless_band_5_network;
                }
                tPSingleLineItemView2.setTitleText(i11);
                tPSingleLineItemView = ((je) this.f21616j).f82941i;
            } else {
                ((je) this.f21616j).f82941i.setTitleText((int) R.string.wireless_band_2_4_band_5_title);
                tPSingleLineItemView = ((je) this.f21616j).f82941i;
                i10 = R.drawable.svg_mesh;
            }
            tPSingleLineItemView.setStartIcon(i10);
            I3(wirelessInfoBean.getAnyWirelessHost());
            if (this.f71224l.W()) {
                if (wirelessInfoBean.getBandOn6G() != null) {
                    ((je) this.f21616j).f82936d.setVisibility(0);
                    H3(wirelessInfoBean);
                } else {
                    C3();
                }
            }
            G3(this.f71224l.P0().f());
        }
    }

    /* access modifiers changed from: protected */
    public void f1() {
        super.f1();
        this.f71224l.J1();
    }

    /* access modifiers changed from: protected */
    public void g1() {
        super.g1();
        this.f71224l.I1();
    }

    /* access modifiers changed from: protected */
    /* renamed from: j2 */
    public je q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        je d10 = je.d(layoutInflater, viewGroup, false);
        d10.f82948p.setOnClickListener(new td(this));
        d10.f82947o.setOnClickListener(new ud(this));
        d10.f82952t.setOnClickListener(new vd(this));
        d10.f82937e.setOnClickListener(new wd(this));
        d10.f82936d.setOnClickListener(new xd(this));
        d10.f82938f.setOnClickListener(new yd(this));
        d10.f82934b.setOnClickListener(new zd(this));
        d10.D.setMovementMethod(com.tplink.tpm5.util.spannable.d.H().I());
        return d10;
    }

    /* access modifiers changed from: protected */
    public void l1(@org.jetbrains.annotations.Nullable @Nullable Bundle bundle) {
        this.f71224l = (a3) new w0((a1) requireActivity(), (w0.b) new i(requireActivity())).a(a3.class);
        this.f71225m = (k2) new w0((a1) requireActivity(), (w0.b) new i(requireActivity())).a(k2.class);
        this.f71235w = o3();
        z3();
        this.f71224l.D().j(getViewLifecycleOwner(), new md(this));
        if (this.f71224l.g0()) {
            this.f71224l.F().j(getViewLifecycleOwner(), new nd(this));
            ((je) this.f21616j).f82938f.setVisibility(0);
            ((je) this.f21616j).f82940h.setOnClickListener(new od(this));
            this.f71225m.K0().j(getViewLifecycleOwner(), new qd(this));
        } else {
            ((je) this.f21616j).f82938f.setVisibility(8);
        }
        if (this.f71224l.Q()) {
            this.f71224l.r().j(getViewLifecycleOwner(), new rd(this));
        }
        this.f71224l.Y0().j(getViewLifecycleOwner(), new qd(this));
        this.f71224l.P0().j(getViewLifecycleOwner(), new sd(this));
        v2();
    }
}
