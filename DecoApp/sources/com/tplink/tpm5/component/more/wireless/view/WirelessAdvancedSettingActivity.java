package com.tplink.tpm5.component.more.wireless.view;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.g;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import b.b;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.apps.extensions.resource.k;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.afc.repository.bo.AfcSettingBean;
import com.tplink.tpm5.component.more.wireless.bean.WirelessMloBandType;
import com.tplink.tpm5.component.more.wireless.bean.WirelessSettingAdvancedBean;
import com.tplink.tpm5.component.more.wireless.repository.bo.CaptivePortalBean;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandwidthSwitchBean;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessChannelLimitsBean;
import com.tplink.tpm5.component.more.wireless.viewmodel.a0;
import com.tplink.tpm5.component.more.wireless.viewmodel.c0;
import com.tplink.tpm5.component.more.wireless.viewmodel.g0;
import com.tplink.tpm5.component.more.wireless.viewmodel.q;
import com.tplink.tpm5.component.more.wireless.viewmodel.r1;
import gk.q7;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import kotlin.d1;
import nk.b;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

public class WirelessAdvancedSettingActivity extends BaseActivity {
    private static final int V1 = 1000;

    /* renamed from: y1  reason: collision with root package name */
    public static final String f71132y1 = "wireless_advanced_bean";
    private WirelessSettingAdvancedBean Q;
    private q7 S;
    private c0 W;
    private q X;
    private g0 Y;
    private r1 Z;

    /* renamed from: b1  reason: collision with root package name */
    private a0 f71133b1;

    /* renamed from: i1  reason: collision with root package name */
    private g<Intent> f71134i1;

    /* renamed from: v1  reason: collision with root package name */
    private g<Intent> f71135v1;

    /* renamed from: x1  reason: collision with root package name */
    private c f71136x1;

    private boolean A3() {
        return this.Q.getCurrentNetworkMode() == 3 || this.Q.getCurrentNetworkMode() == 6;
    }

    private boolean B3() {
        WirelessSettingAdvancedBean wirelessSettingAdvancedBean = this.Q;
        return (wirelessSettingAdvancedBean == null || wirelessSettingAdvancedBean.getBand() == null || this.Q.getBandList() == null) ? false : true;
    }

    private void B4() {
        WirelessSettingAdvancedBean wirelessSettingAdvancedBean = this.Q;
        if (wirelessSettingAdvancedBean == null || wirelessSettingAdvancedBean.getIsolation() == null) {
            this.S.J.setVisibility(8);
            this.S.f84657d.setVisibility(8);
            return;
        }
        this.S.K.setActionChecked(!this.Q.getIsolation().booleanValue());
        this.S.J.setVisibility(0);
        this.S.f84657d.setVisibility(0);
        this.S.K.getActionSwitch().setLoadingEnable(this.Q.isCombineAdvance());
        this.S.K.getActionSwitch().setClickable(false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C3(WirelessSettingAdvancedBean wirelessSettingAdvancedBean) {
        this.S.f84678v1.getActionSwitch().setStateLoading(false);
        this.S.f84678v1.getActionSwitch().setClickable(false);
        if (wirelessSettingAdvancedBean != null && wirelessSettingAdvancedBean.getBandwidthLimit() != null && wirelessSettingAdvancedBean.getBandwidthLimit().getDownstreamBandwidth() > 0 && wirelessSettingAdvancedBean.getBandwidthLimit().getUpstreamBandwidth() > 0) {
            this.Q = wirelessSettingAdvancedBean;
        } else if (this.Q.getBandwidthLimit() != null) {
            this.Q.getBandwidthLimit().setEnable(false);
        }
        z4();
    }

    /* access modifiers changed from: private */
    public void C4(Integer num) {
        if (num == null) {
            this.S.f84678v1.getActionSwitch().setStateLoading(true);
            this.S.f84678v1.getActionSwitch().setClickable(false);
            return;
        }
        this.S.f84678v1.getActionSwitch().setStateLoading(false);
        this.S.f84678v1.getActionSwitch().setClickable(false);
        if (num.intValue() == 0) {
            z4();
        } else {
            b.D(getString(R.string.common_save_failed), this.S.getRoot());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D3(View view) {
        if (this.f71136x1 == null) {
            this.f71136x1 = new c();
        }
        if (!this.f71136x1.b(d.b("com/tplink/tpm5/component/more/wireless/view/WirelessAdvancedSettingActivity", "lambda$initLimitWidthAccessibility$24", new Object[]{view}))) {
            this.S.f84678v1.performClick();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String E3() {
        if (com.tplink.design.util.accessibility.g.q(this)) {
            this.S.f84682x1.setOnClickListener(new r5(this));
        } else {
            this.S.f84682x1.setOnClickListener((View.OnClickListener) null);
            this.S.f84682x1.setClickable(false);
        }
        return com.tplink.design.util.accessibility.g.s(getString(R.string.wireless_guest_network_bandwidth_control), getString(R.string.common_on), getString(R.string.guest_network_bandwidth_download_label, new Object[]{this.S.V1.getTag()}), getString(R.string.guest_network_bandwidth_upload_label, new Object[]{this.S.f84664i2.getTag()}));
    }

    private void E4() {
        if (A3() && this.W.e()) {
            this.W.c().j(this, new t5(this));
        }
        if (this.X.G()) {
            this.X.D().j(this, new u5(this));
        }
        if (this.Y.k()) {
            this.Y.j().j(this, new v5(this));
        }
        if (this.Z.Y1()) {
            this.Z.y1().j(this, new w5(this));
        }
        if (this.f71133b1.N()) {
            this.f71133b1.v().j(this, new x5(this));
        }
        if (this.Z.L() && this.Q.isHostNetwork()) {
            q4();
        }
        this.Z.z().j(this, new z5(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ d1 F3() {
        this.S.f84655b2.performClick();
        return null;
    }

    /* access modifiers changed from: private */
    public void F4(AfcSettingBean afcSettingBean) {
        TPTwoLineItemView tPTwoLineItemView;
        int i10;
        if (afcSettingBean != null) {
            if (Boolean.TRUE.equals(Boolean.valueOf(afcSettingBean.isEnable()))) {
                tPTwoLineItemView = this.S.X;
                i10 = R.string.common_on;
            } else {
                tPTwoLineItemView = this.S.X;
                i10 = R.string.common_off;
            }
            tPTwoLineItemView.setContentText(i10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G3(View view) {
        if (this.f71136x1 == null) {
            this.f71136x1 = new c();
        }
        if (!this.f71136x1.b(d.b("com/tplink/tpm5/component/more/wireless/view/WirelessAdvancedSettingActivity", "lambda$initLimitWidthAccessibility$27", new Object[]{view}))) {
            this.S.f84678v1.performClick();
        }
    }

    /* access modifiers changed from: private */
    public void G4(WirelessBandwidthSwitchBean wirelessBandwidthSwitchBean) {
        if (wirelessBandwidthSwitchBean != null) {
            if (this.X.H()) {
                if (wirelessBandwidthSwitchBean.getChannelWidth2G4() != null) {
                    this.S.f84662i.setText(d3(wirelessBandwidthSwitchBean.getChannelWidth2G4()));
                    this.S.f84659f.setText(j3(wirelessBandwidthSwitchBean.getChannelWidth2G4()));
                    String string = getString(R.string.wireless_network_channel_width_setting_desc, new Object[]{getString(R.string.wireless_band_2_4)});
                    String str = "";
                    String string2 = Boolean.TRUE.equals(wirelessBandwidthSwitchBean.getChannelWidth2G4().getAutoBandwidth()) ? getString(R.string.wireless_network_channel_width_auto_desc) : str;
                    if (!(wirelessBandwidthSwitchBean.getChannelWidth2G4() == null || wirelessBandwidthSwitchBean.getChannelWidth2G4().getBandwidth() == null)) {
                        str = getString(R.string.wireless_network_channel_width_desc, new Object[]{String.valueOf(wirelessBandwidthSwitchBean.getChannelWidth2G4().getBandwidth())});
                    }
                    this.S.M.setTag(com.tplink.design.util.accessibility.g.s(string, string2, str, i3(wirelessBandwidthSwitchBean.getChannelWidth2G4())));
                }
                if (wirelessBandwidthSwitchBean.getChannelWidth5G() != null) {
                    J4(2, wirelessBandwidthSwitchBean.getChannelWidth5G());
                }
                if (wirelessBandwidthSwitchBean.getChannelWidth5G2() != null) {
                    J4(3, wirelessBandwidthSwitchBean.getChannelWidth5G2());
                }
                if (wirelessBandwidthSwitchBean.getChannelWidth6G() != null) {
                    J4(4, wirelessBandwidthSwitchBean.getChannelWidth6G());
                }
                if (wirelessBandwidthSwitchBean.getChannelWidth6G2() != null) {
                    J4(5, wirelessBandwidthSwitchBean.getChannelWidth6G2());
                }
            } else if (wirelessBandwidthSwitchBean.getBandwidth() != null) {
                this.S.H.setContentText(getString(R.string.common_unit_mhz, new Object[]{wirelessBandwidthSwitchBean.getBandwidth()}));
            }
            w4();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String H3() {
        if (com.tplink.design.util.accessibility.g.q(this)) {
            this.S.f84682x1.setOnClickListener(new s5(this));
        } else {
            this.S.f84682x1.setOnClickListener((View.OnClickListener) null);
            this.S.f84682x1.setClickable(false);
        }
        return com.tplink.design.util.accessibility.g.s(getString(R.string.wireless_guest_network_bandwidth_control), getString(R.string.common_off));
    }

    /* access modifiers changed from: private */
    public void H4(CaptivePortalBean captivePortalBean) {
        if (captivePortalBean != null && captivePortalBean.getEnable() != null) {
            this.S.f84656c.setContentText(getString(captivePortalBean.isEnable() ? R.string.common_on : R.string.common_off));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I3(g gVar, View view) {
        if (this.f71136x1 == null) {
            this.f71136x1 = new c();
        }
        if (!this.f71136x1.b(d.b("com/tplink/tpm5/component/more/wireless/view/WirelessAdvancedSettingActivity", "lambda$initView$1", new Object[]{view}))) {
            if (z3()) {
                onPageReadOnly(this.S.getRoot());
            } else {
                p3(gVar);
            }
        }
    }

    /* access modifiers changed from: private */
    public void I4(k<WirelessChannelLimitsBean> kVar) {
        if (kVar != null && kVar.c() != null) {
            this.S.G.setContentText(getString(kVar.c().isEnable() ? R.string.common_enabled : R.string.common_disabled));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J3(View view) {
        if (this.f71136x1 == null) {
            this.f71136x1 = new c();
        }
        if (!this.f71136x1.b(d.b("com/tplink/tpm5/component/more/wireless/view/WirelessAdvancedSettingActivity", "lambda$initView$10", new Object[]{view}))) {
            if (z3()) {
                onPageReadOnly(this.S.getRoot());
            } else {
                K1(WirelessChannelLimitsSettingActivity.class);
            }
        }
    }

    private void J4(int i10, WirelessBandwidthSwitchBean wirelessBandwidthSwitchBean) {
        TPConstraintCardView tPConstraintCardView;
        String s10;
        String string = wirelessBandwidthSwitchBean.getBandwidth() == null ? null : getString(R.string.common_unit_mhz, new Object[]{wirelessBandwidthSwitchBean.getBandwidth()});
        String j32 = j3(wirelessBandwidthSwitchBean);
        String string2 = string == null ? "" : getString(R.string.wireless_network_channel_width_desc, new Object[]{String.valueOf(wirelessBandwidthSwitchBean.getBandwidth())});
        String i32 = i3(wirelessBandwidthSwitchBean);
        if (i10 == 1) {
            String string3 = getString(R.string.wireless_network_channel_width_setting_desc, new Object[]{getString(R.string.wireless_band_2_4)});
            this.S.f84662i.setText(string);
            this.S.f84659f.setText(j32);
            tPConstraintCardView = this.S.M;
            s10 = com.tplink.design.util.accessibility.g.s(string3, string2, i32);
        } else if (i10 == 2) {
            Object[] objArr = new Object[1];
            objArr[0] = getString(this.Q.getEnable5G2() == null ? R.string.wireless_band_5 : R.string.wireless_band_5_1);
            String string4 = getString(R.string.wireless_network_channel_width_setting_desc, objArr);
            this.S.f84674s.setText(string);
            this.S.f84671p.setText(j32);
            tPConstraintCardView = this.S.Q;
            s10 = com.tplink.design.util.accessibility.g.s(string4, string2, i32);
        } else if (i10 == 3) {
            String string5 = getString(R.string.wireless_network_channel_width_setting_desc, new Object[]{getString(R.string.wireless_band_5_2)});
            this.S.f84669n.setText(string);
            this.S.f84666k.setText(j32);
            tPConstraintCardView = this.S.P;
            s10 = com.tplink.design.util.accessibility.g.s(string5, string2, i32);
        } else if (i10 == 4) {
            Object[] objArr2 = new Object[1];
            objArr2[0] = getString(this.Q.getEnable6G2() == null ? R.string.wireless_band_6 : R.string.wireless_band_6_1);
            String string6 = getString(R.string.wireless_network_channel_width_setting_desc, objArr2);
            this.S.C.setText(string);
            this.S.f84685z.setText(j32);
            tPConstraintCardView = this.S.W;
            s10 = com.tplink.design.util.accessibility.g.s(string6, string2, i32);
        } else if (i10 == 5) {
            String string7 = getString(R.string.wireless_network_channel_width_setting_desc, new Object[]{getString(R.string.wireless_band_6_2)});
            this.S.f84681x.setText(string);
            this.S.f84676u.setText(j32);
            tPConstraintCardView = this.S.S;
            s10 = com.tplink.design.util.accessibility.g.s(string7, string2, i32);
        } else {
            return;
        }
        tPConstraintCardView.setTag(s10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String K3() {
        return com.tplink.tpm5.component.network.client.view.q7.s(this, (String) this.S.M.getTag());
    }

    private void K4(int i10, Integer num, Integer num2, Boolean bool) {
        WirelessBandwidthSwitchBean wirelessBandwidthSwitchBean = new WirelessBandwidthSwitchBean();
        wirelessBandwidthSwitchBean.setBandwidth(num);
        wirelessBandwidthSwitchBean.setChannel(num2);
        wirelessBandwidthSwitchBean.setAutoChannel(bool);
        wirelessBandwidthSwitchBean.setSupportBandwidth(this.X.B(i10));
        J4(i10, wirelessBandwidthSwitchBean);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String L3() {
        return com.tplink.tpm5.component.network.client.view.q7.s(this, (String) this.S.Q.getTag());
    }

    private void L4(String str) {
        if (EnumConnectionType.BAND2_4.getConnectionType().equals(str)) {
            this.Q.setEnable2G4(Boolean.TRUE);
        } else if (EnumConnectionType.BAND5_1.getConnectionType().equals(str)) {
            this.Q.setEnable5G1(Boolean.TRUE);
        } else if (EnumConnectionType.BAND5_2.getConnectionType().equals(str)) {
            this.Q.setEnable5G2(Boolean.TRUE);
        } else if (EnumConnectionType.BAND6.getConnectionType().equals(str)) {
            this.Q.setEnable6G1(Boolean.TRUE);
        } else if (EnumConnectionType.BAND6_2.getConnectionType().equals(str)) {
            this.Q.setEnable6G2(Boolean.TRUE);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String M3() {
        return com.tplink.tpm5.component.network.client.view.q7.s(this, (String) this.S.P.getTag());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String N3() {
        return com.tplink.tpm5.component.network.client.view.q7.s(this, (String) this.S.W.getTag());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String O3() {
        return com.tplink.tpm5.component.network.client.view.q7.s(this, (String) this.S.S.getTag());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P3(g gVar, View view) {
        if (this.f71136x1 == null) {
            this.f71136x1 = new c();
        }
        if (!this.f71136x1.b(d.b("com/tplink/tpm5/component/more/wireless/view/WirelessAdvancedSettingActivity", "lambda$initView$16", new Object[]{view}))) {
            if (z3()) {
                onPageReadOnly(this.S.getRoot());
            } else {
                q3(gVar);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q3(View view) {
        if (this.f71136x1 == null) {
            this.f71136x1 = new c();
        }
        if (!this.f71136x1.b(d.b("com/tplink/tpm5/component/more/wireless/view/WirelessAdvancedSettingActivity", "lambda$initView$17", new Object[]{view}))) {
            o3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R3(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (!z11) {
            return;
        }
        if (z3()) {
            this.S.Z.getActionSwitch().toggle();
            onPageReadOnly(this.S.getRoot());
            return;
        }
        sk.c.k().v("CategoryButtonClicks", a.C0470a.f59200r0, a.c.J2);
        this.Q.setHideSSID(z10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S3(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (!z11) {
            return;
        }
        if (z3()) {
            this.S.K.getActionSwitch().toggle();
            onPageReadOnly(this.S.getRoot());
            return;
        }
        sk.c.k().v("CategoryButtonClicks", a.C0470a.f59200r0, a.c.J2);
        if (this.Q.isCombineAdvance()) {
            this.S.K.getActionSwitch().setStateLoading(true);
            this.S.K.getActionSwitch().setClickable(false);
            this.Z.a2(!z10);
            return;
        }
        this.Q.setIsolation(Boolean.valueOf(!z10));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T3(ActivityResult activityResult) {
        Intent b10 = activityResult.b();
        if (activityResult.c() == -1 && b10 != null) {
            t3(b10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U3(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (!z11) {
            return;
        }
        if (z3()) {
            this.S.f84678v1.getActionSwitch().setLoadingEnable(false);
            this.S.f84678v1.getActionSwitch().setClickable(false);
            this.S.f84678v1.getActionSwitch().toggle();
            onPageReadOnly(this.S.getRoot());
            return;
        }
        v3();
        this.Q.getBandwidthLimit().setEnable(z10);
        if (z10 && this.Q.getBandwidthLimit().getDownstreamBandwidth() == -1 && this.Q.getBandwidthLimit().getUpstreamBandwidth() == -1) {
            n3();
        } else if (this.Q.isCombineAdvance()) {
            this.Z.P2(this.Q.getBandwidthLimit());
            this.S.f84684y1.setVisibility(8);
        } else {
            z4();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String V3() {
        String charSequence = this.S.I.getContent().getText().toString();
        return com.tplink.design.util.accessibility.g.s(this.S.I.getTitle().getText().toString(), charSequence.replace(com.tplink.tpm5.component.more.wan.b.K, MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + getString(R.string.m6_automation_add_new_task_trigger_complete_or) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String W3() {
        return com.tplink.design.util.accessibility.g.s(this.S.F.getTitle().getText().toString(), com.tplink.tpm5.component.network.client.view.q7.s(this, this.S.F.getContent().getText().toString()));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String X3() {
        return com.tplink.tpm5.component.network.client.view.q7.s(this, com.tplink.design.util.accessibility.g.s(this.S.H.getTitle().getText().toString(), this.S.H.getContent().getText().toString()));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y3(g gVar, View view) {
        if (this.f71136x1 == null) {
            this.f71136x1 = new c();
        }
        if (!this.f71136x1.b(d.b("com/tplink/tpm5/component/more/wireless/view/WirelessAdvancedSettingActivity", "lambda$initView$3", new Object[]{view}))) {
            if (z3()) {
                onPageReadOnly(this.S.getRoot());
            } else {
                m3(gVar);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z3(View view) {
        if (this.f71136x1 == null) {
            this.f71136x1 = new c();
        }
        if (!this.f71136x1.b(d.b("com/tplink/tpm5/component/more/wireless/view/WirelessAdvancedSettingActivity", "lambda$initView$4", new Object[]{view}))) {
            K1(BandwidthSwitchSettingActivity.class);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a4(g gVar, View view) {
        if (this.f71136x1 == null) {
            this.f71136x1 = new c();
        }
        if (!this.f71136x1.b(d.b("com/tplink/tpm5/component/more/wireless/view/WirelessAdvancedSettingActivity", "lambda$initView$5", new Object[]{view}))) {
            if (z3()) {
                onPageReadOnly(this.S.getRoot());
            } else {
                l3(gVar, 1);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b4(g gVar, View view) {
        if (this.f71136x1 == null) {
            this.f71136x1 = new c();
        }
        if (!this.f71136x1.b(d.b("com/tplink/tpm5/component/more/wireless/view/WirelessAdvancedSettingActivity", "lambda$initView$6", new Object[]{view}))) {
            if (z3()) {
                onPageReadOnly(this.S.getRoot());
            } else {
                l3(gVar, 2);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c4(g gVar, View view) {
        if (this.f71136x1 == null) {
            this.f71136x1 = new c();
        }
        if (!this.f71136x1.b(d.b("com/tplink/tpm5/component/more/wireless/view/WirelessAdvancedSettingActivity", "lambda$initView$7", new Object[]{view}))) {
            if (z3()) {
                onPageReadOnly(this.S.getRoot());
            } else {
                l3(gVar, 3);
            }
        }
    }

    private String d3(WirelessBandwidthSwitchBean wirelessBandwidthSwitchBean) {
        if (!Boolean.TRUE.equals(wirelessBandwidthSwitchBean.getAutoBandwidth())) {
            return getString(R.string.common_unit_mhz, new Object[]{wirelessBandwidthSwitchBean.getBandwidth()});
        } else if (wirelessBandwidthSwitchBean.getBandwidth() == null) {
            return getString(R.string.advanced_ipv6_address_type_auto);
        } else {
            return String.format("%s%s", new Object[]{getString(R.string.advanced_ipv6_address_type_auto), getString(R.string.common_str_with_parenthesis, new Object[]{getString(R.string.common_unit_mhz, new Object[]{wirelessBandwidthSwitchBean.getBandwidth()})})});
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d4(g gVar, View view) {
        if (this.f71136x1 == null) {
            this.f71136x1 = new c();
        }
        if (!this.f71136x1.b(d.b("com/tplink/tpm5/component/more/wireless/view/WirelessAdvancedSettingActivity", "lambda$initView$8", new Object[]{view}))) {
            if (z3()) {
                onPageReadOnly(this.S.getRoot());
            } else {
                l3(gVar, 4);
            }
        }
    }

    private List<Integer> e3(Integer num, @NonNull List<WirelessBandwidthSwitchBean.SupportChannelWidthBean> list) {
        for (WirelessBandwidthSwitchBean.SupportChannelWidthBean next : list) {
            if (Objects.equals(num, next.getBandwidth()) && next.getAfcChannel() != null) {
                return next.getAfcChannel();
            }
        }
        return new ArrayList();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e4(g gVar, View view) {
        if (this.f71136x1 == null) {
            this.f71136x1 = new c();
        }
        if (!this.f71136x1.b(d.b("com/tplink/tpm5/component/more/wireless/view/WirelessAdvancedSettingActivity", "lambda$initView$9", new Object[]{view}))) {
            if (z3()) {
                onPageReadOnly(this.S.getRoot());
            } else {
                l3(gVar, 5);
            }
        }
    }

    @NonNull
    private String f3(Integer num, boolean z10) {
        if (!z10) {
            return String.valueOf(num);
        }
        return String.format(Locale.getDefault(), "%d (%s)", new Object[]{num, getString(R.string.mp_ad_afc_title)});
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f4(ActivityResult activityResult) {
        Intent b10 = activityResult.b();
        if (activityResult.c() == -1 && b10 != null) {
            this.Q = (WirelessSettingAdvancedBean) b10.getSerializableExtra(WirelessDetailSettingActivity.O2);
            t4();
            w4();
        }
    }

    private String g3(Boolean bool, Boolean bool2, Boolean bool3) {
        int i10;
        Boolean bool4 = Boolean.TRUE;
        boolean z10 = bool4.equals(bool2) && bool4.equals(bool3);
        if (bool4.equals(bool)) {
            if (z10) {
                i10 = R.string.wireless_band_2_51_52_content;
            } else if (bool4.equals(bool2)) {
                return getString(bool3 == null ? R.string.wireless_band_2_5_content : R.string.wireless_band_2_51_content);
            } else {
                i10 = bool4.equals(bool3) ? R.string.wireless_band_2_52_content : R.string.wireless_select_band_2_4;
            }
        } else if (z10) {
            i10 = R.string.wireless_band_51_52_content;
        } else if (bool4.equals(bool2)) {
            return getString(bool3 == null ? R.string.wireless_select_band_5 : R.string.wireless_band_51_content);
        } else if (!bool4.equals(bool3)) {
            return null;
        } else {
            i10 = R.string.wireless_band_52_content;
        }
        return getString(i10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g4(ActivityResult activityResult) {
        Intent b10 = activityResult.b();
        if (activityResult.c() == -1 && b10 != null) {
            K4(b10.getIntExtra(ChannelWidthSwitchActivity.O2, 1), Integer.valueOf(b10.getIntExtra(ChannelWidthSwitchActivity.V2, -1)), Integer.valueOf(b10.getIntExtra("channel", -1)), Boolean.valueOf(b10.getBooleanExtra(ChannelWidthSwitchActivity.E3, false)));
        }
    }

    private String h3(Boolean bool, Boolean bool2) {
        int i10;
        Boolean bool3 = Boolean.TRUE;
        if (bool3.equals(bool) && bool3.equals(bool2)) {
            i10 = R.string.wireless_band_61_62_content;
        } else if (bool3.equals(bool)) {
            return getString(bool2 == null ? R.string.wireless_band_6_content : R.string.wireless_band_61_content);
        } else if (!bool3.equals(bool2)) {
            return null;
        } else {
            i10 = R.string.wireless_band_62_content;
        }
        return getString(i10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h4(ActivityResult activityResult) {
        Intent b10 = activityResult.b();
        if (activityResult.c() == -1 && b10 != null) {
            String stringExtra = b10.getStringExtra(WirelessDetailSettingActivity.O2);
            if (stringExtra == null) {
                stringExtra = "wpa2";
            }
            this.Q.setEncryptionMode(stringExtra);
            y4();
        }
    }

    private String i3(@NonNull WirelessBandwidthSwitchBean wirelessBandwidthSwitchBean) {
        Integer channel = wirelessBandwidthSwitchBean.getChannel();
        if (!Boolean.TRUE.equals(wirelessBandwidthSwitchBean.getAutoChannel())) {
            return getString(R.string.wireless_network_channel_desc, new Object[]{String.valueOf(channel)});
        } else if (channel == null || channel.intValue() == -1) {
            return getString(R.string.wireless_network_channel_auto_desc);
        } else {
            return getString(R.string.wireless_network_channel_auto_desc_full, new Object[]{String.valueOf(channel)});
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i4(ActivityResult activityResult) {
        Intent b10 = activityResult.b();
        if (activityResult.c() == -1 && b10 != null) {
            this.Q = (WirelessSettingAdvancedBean) b10.getSerializableExtra(WirelessDetailSettingActivity.O2);
            D4();
        }
    }

    private String j3(@NonNull WirelessBandwidthSwitchBean wirelessBandwidthSwitchBean) {
        Integer channel = wirelessBandwidthSwitchBean.getChannel();
        boolean x32 = x3(wirelessBandwidthSwitchBean);
        if (!Boolean.TRUE.equals(wirelessBandwidthSwitchBean.getAutoChannel())) {
            return f3(channel, x32);
        }
        if (channel == null || channel.intValue() == -1) {
            return getString(R.string.advanced_ipv6_address_type_auto);
        }
        return String.format("%s%s", new Object[]{getString(R.string.advanced_ipv6_address_type_auto), getString(R.string.common_str_with_parenthesis, new Object[]{f3(channel, x32)})});
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j4(View view) {
        if (this.f71136x1 == null) {
            this.f71136x1 = new c();
        }
        if (!this.f71136x1.b(d.b("com/tplink/tpm5/component/more/wireless/view/WirelessAdvancedSettingActivity", "lambda$showAfcView$30", new Object[]{view})) && this.f71135v1 != null) {
            this.f71135v1.b(v1("tplink://modular.platform/feature/more/afc", (Bundle) null, (Integer) null));
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0058, code lost:
        if (r1 != false) goto L_0x005a;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private java.util.List<java.lang.String> k3() {
        /*
            r6 = this;
            com.tplink.tpm5.component.more.wireless.viewmodel.r1 r0 = r6.Z
            boolean r1 = r6.B3()
            r2 = 0
            r3 = 3
            r4 = 1
            if (r1 != 0) goto L_0x0016
            com.tplink.tpm5.component.more.wireless.bean.WirelessSettingAdvancedBean r1 = r6.Q
            int r1 = r1.getCurrentNetworkMode()
            if (r1 != r3) goto L_0x0014
            goto L_0x0016
        L_0x0014:
            r1 = r2
            goto L_0x0017
        L_0x0016:
            r1 = r4
        L_0x0017:
            java.util.List r0 = r0.s(r1)
            com.tplink.tpm5.component.more.wireless.viewmodel.r1 r1 = r6.Z
            boolean r1 = r1.H()
            if (r1 == 0) goto L_0x005a
            boolean r1 = r6.B3()
            if (r1 == 0) goto L_0x0030
            com.tplink.tpm5.component.more.wireless.viewmodel.r1 r1 = r6.Z
            android.util.Pair r1 = r1.y()
            goto L_0x003f
        L_0x0030:
            com.tplink.tpm5.component.more.wireless.viewmodel.r1 r1 = r6.Z
            com.tplink.tpm5.component.more.wireless.bean.WirelessSettingAdvancedBean r5 = r6.Q
            int r5 = r5.getCurrentNetworkMode()
            if (r5 != r3) goto L_0x003b
            r2 = r4
        L_0x003b:
            android.util.Pair r1 = r1.x(r2)
        L_0x003f:
            java.lang.Object r1 = r1.second
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r2 = "none"
            boolean r3 = r2.equals(r1)
            java.lang.String r4 = "owe"
            if (r3 == 0) goto L_0x0051
        L_0x004d:
            r0.remove(r4)
            goto L_0x005a
        L_0x0051:
            boolean r1 = r4.equals(r1)
            r0.remove(r2)
            if (r1 == 0) goto L_0x004d
        L_0x005a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.wireless.view.WirelessAdvancedSettingActivity.k3():java.util.List");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k4(View view) {
        if (this.f71136x1 == null) {
            this.f71136x1 = new c();
        }
        if (!this.f71136x1.b(d.b("com/tplink/tpm5/component/more/wireless/view/WirelessAdvancedSettingActivity", "lambda$showGuestLimitWidth$29", new Object[]{view}))) {
            n3();
        }
    }

    private void l3(g<Intent> gVar, int i10) {
        Intent intent = new Intent(this, ChannelWidthSwitchActivity.class);
        intent.putExtra(ChannelWidthSwitchActivity.O2, i10);
        gVar.b(intent);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l4(ActivityResult activityResult) {
        if (this.Q.getCurrentNetworkMode() == 3 && this.W.f()) {
            setResult(1004);
            finish();
        }
    }

    private void m3(g<Intent> gVar) {
        if (B3()) {
            s3(gVar, 7);
        } else {
            r3();
        }
    }

    private g<Intent> m4() {
        return registerForActivityResult(new b.n(), new k5(this));
    }

    private void n3() {
        if (z3()) {
            onPageReadOnly(this.S.getRoot());
            return;
        }
        WirelessSettingAdvancedBean wirelessSettingAdvancedBean = this.Q;
        if (wirelessSettingAdvancedBean != null && wirelessSettingAdvancedBean.getBandwidthLimit() != null) {
            WirelessGuestBandwidthFragment O3 = WirelessGuestBandwidthFragment.O3(this.Q);
            O3.P3(new a6(this));
            O3.show(B0(), WirelessGuestBandwidthFragment.class.getName());
        }
    }

    private g<Intent> n4() {
        return registerForActivityResult(new b.n(), new j5(this));
    }

    private void o3() {
        startActivity(new Intent(this, CaptivePortalActivity.class));
    }

    private g<Intent> o4() {
        return registerForActivityResult(new b.n(), new r4(this));
    }

    private void p3(@NonNull g<Intent> gVar) {
        List<String> k32 = k3();
        Intent intent = new Intent(this, WirelessDetailSettingActivity.class);
        intent.putExtra("mode", 2);
        intent.putExtra(WirelessDetailSettingActivity.O2, this.Q.getEncryptionMode());
        intent.putStringArrayListExtra(WirelessDetailSettingActivity.V2, (ArrayList) k32);
        gVar.b(intent);
    }

    private g<Intent> p4() {
        return registerForActivityResult(new b.n(), new c5(this));
    }

    private void q3(g<Intent> gVar) {
        s3(gVar, 5);
    }

    private void q4() {
        this.S.I.setEnabled(false);
        this.S.I.getTitle().setEnabled(false);
        this.S.F.setEnabled(false);
        this.S.F.getTitle().setEnabled(false);
        this.S.M.setEnabled(false);
        this.S.f84661h.setEnabled(false);
        this.S.f84661h.getTitle().setEnabled(false);
        this.S.Q.setEnabled(false);
        this.S.f84673r.setEnabled(false);
        this.S.f84673r.getTitle().setEnabled(false);
        this.S.W.setEnabled(false);
        this.S.B.setEnabled(false);
        this.S.B.getTitle().setEnabled(false);
        this.S.H.setEnabled(false);
        this.S.H.getTitle().setEnabled(false);
        this.S.G.setEnabled(false);
        this.S.G.getTitle().setEnabled(false);
        this.S.f84678v1.setEnabled(false);
        this.S.f84678v1.getTitle().setEnabled(false);
        this.S.Z.setEnabled(false);
        this.S.Z.setEnabled(false);
        this.S.Z.getTitle().setEnabled(false);
        this.S.f84654b1.setEnabled(false);
    }

    private void r3() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Boolean enable2G4 = this.Q.getEnable2G4();
        Boolean enable5G1 = this.Q.getEnable5G1();
        Boolean enable5G2 = this.Q.getEnable5G2();
        Boolean enable6G1 = this.Q.getEnable6G1();
        Boolean enable6G2 = this.Q.getEnable6G2();
        if (enable2G4 != null) {
            EnumConnectionType enumConnectionType = EnumConnectionType.BAND2_4;
            arrayList.add(enumConnectionType.getConnectionType());
            if (enable2G4.booleanValue()) {
                arrayList2.add(enumConnectionType.getConnectionType());
            }
        }
        if (enable5G1 != null) {
            EnumConnectionType enumConnectionType2 = EnumConnectionType.BAND5_1;
            arrayList.add(enumConnectionType2.getConnectionType());
            if (enable5G1.booleanValue()) {
                arrayList2.add(enumConnectionType2.getConnectionType());
            }
        }
        if (enable5G2 != null) {
            EnumConnectionType enumConnectionType3 = EnumConnectionType.BAND5_2;
            arrayList.add(enumConnectionType3.getConnectionType());
            if (enable5G2.booleanValue()) {
                arrayList2.add(enumConnectionType3.getConnectionType());
            }
        }
        if (enable6G1 != null) {
            EnumConnectionType enumConnectionType4 = EnumConnectionType.BAND6;
            arrayList.add(enumConnectionType4.getConnectionType());
            if (enable6G1.booleanValue()) {
                arrayList2.add(enumConnectionType4.getConnectionType());
            }
        }
        if (enable6G2 != null) {
            EnumConnectionType enumConnectionType5 = EnumConnectionType.BAND6_2;
            arrayList.add(enumConnectionType5.getConnectionType());
            if (enable6G2.booleanValue()) {
                arrayList2.add(enumConnectionType5.getConnectionType());
            }
        }
        Intent intent = new Intent(this, WirelessBandsActivity.class);
        intent.putStringArrayListExtra(WirelessBandsActivity.Y, new ArrayList(arrayList));
        intent.putStringArrayListExtra(WirelessBandsActivity.Z, new ArrayList(arrayList2));
        intent.putExtra(WirelessBandsActivity.X, WirelessBandsActivity.W);
        this.f71134i1.b(intent);
    }

    private void r4() {
        Intent intent = new Intent();
        intent.putExtra(f71132y1, this.Q);
        setResult(-1, intent);
    }

    private void s3(g<Intent> gVar, int i10) {
        Intent intent = new Intent(this, WirelessDetailSettingActivity.class);
        intent.putExtra("mode", i10);
        intent.putExtra(WirelessDetailSettingActivity.O2, this.Q);
        gVar.b(intent);
    }

    private void s4() {
        if (!A3() || !this.W.e()) {
            this.S.Y.setVisibility(8);
            return;
        }
        this.S.Y.setVisibility(0);
        this.S.Y.setOnClickListener(new l5(this));
    }

    private void t3(@NonNull Intent intent) {
        ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra(WirelessBandsActivity.Z);
        if (stringArrayListExtra != null && !stringArrayListExtra.isEmpty()) {
            if (this.Q.getEnable2G4() != null) {
                this.Q.setEnable2G4(Boolean.FALSE);
            }
            if (this.Q.getEnable5G1() != null) {
                this.Q.setEnable5G1(Boolean.FALSE);
            }
            if (this.Q.getEnable5G2() != null) {
                this.Q.setEnable5G2(Boolean.FALSE);
            }
            if (this.Q.getEnable6G1() != null) {
                this.Q.setEnable6G1(Boolean.FALSE);
            }
            if (this.Q.getEnable6G2() != null) {
                this.Q.setEnable6G2(Boolean.FALSE);
            }
            for (String L4 : stringArrayListExtra) {
                L4(L4);
            }
            t4();
            w4();
        }
    }

    private void t4() {
        Boolean enable2G4 = this.Q.getEnable2G4();
        Boolean enable5G1 = this.Q.getEnable5G1();
        Boolean enable5G2 = this.Q.getEnable5G2();
        Boolean enable6G1 = this.Q.getEnable6G1();
        Boolean enable6G2 = this.Q.getEnable6G2();
        if (B3()) {
            int bandToString = WirelessMloBandType.bandToString(this.Q.getBand());
            this.S.F.setContentText(bandToString == -1 ? "" : getString(bandToString));
            return;
        }
        if (this.Q.isHostNetwork() && this.X.M()) {
            if (enable6G2 != null) {
                this.S.F.setContentText(h3(enable6G1, enable6G2));
                return;
            } else if (!(enable2G4 == null && enable5G1 == null && enable5G2 == null)) {
                this.S.F.setContentText(g3(enable2G4, enable5G1, enable5G2));
                return;
            }
        }
        this.S.F.setVisibility(8);
        this.S.I.K(y3());
    }

    /* access modifiers changed from: private */
    public void u3(Boolean bool) {
        if (bool != null) {
            if (this.S.K.getActionSwitch().r()) {
                this.S.K.getActionSwitch().setStateLoading(false);
                this.S.K.getActionSwitch().setClickable(false);
            }
            if (!bool.booleanValue()) {
                nk.b.D(getString(R.string.common_save_failed), this.S.getRoot());
            }
        }
    }

    private void u4() {
        int i10;
        TPConstraintCardView tPConstraintCardView;
        WirelessSettingAdvancedBean wirelessSettingAdvancedBean = this.Q;
        if (wirelessSettingAdvancedBean == null || !wirelessSettingAdvancedBean.isGuestNetwork() || !this.f71133b1.N()) {
            tPConstraintCardView = this.S.f84653b;
            i10 = 8;
        } else {
            tPConstraintCardView = this.S.f84653b;
            i10 = 0;
        }
        tPConstraintCardView.setVisibility(i10);
    }

    private void v3() {
        if (this.S.f84678v1.I()) {
            com.tplink.design.util.accessibility.g.g(this.S.f84682x1).g().r(new m5(this)).q(R.string.common_edit, getString(R.string.common_edit), new o5(this));
        } else {
            com.tplink.design.util.accessibility.g.g(this.S.f84682x1).g().r(new p5(this)).e(Collections.singletonList(Integer.valueOf(R.string.common_edit)));
        }
    }

    private void v4() {
        int i10;
        TPTwoLineItemView tPTwoLineItemView;
        if (!this.Y.k() || !this.Q.isHostNetwork()) {
            tPTwoLineItemView = this.S.G;
            i10 = 8;
        } else {
            tPTwoLineItemView = this.S.G;
            i10 = 0;
        }
        tPTwoLineItemView.setVisibility(i10);
    }

    private void w3() {
        l2(R.string.advanced_title);
        this.S.D.getRoot().setVisibility(z3() ? 0 : 8);
        this.S.I.setOnClickListener(new y5(this, o4()));
        g<Intent> m42 = m4();
        this.f71134i1 = registerForActivityResult(new b.n(), new w4(this));
        this.S.F.setOnClickListener(new a5(this, m42));
        this.S.H.setOnClickListener(new b5(this));
        g<Intent> n42 = n4();
        this.S.M.setOnClickListener(new d5(this, n42));
        this.S.Q.setOnClickListener(new e5(this, n42));
        this.S.P.setOnClickListener(new f5(this, n42));
        this.S.W.setOnClickListener(new g5(this, n42));
        this.S.S.setOnClickListener(new h5(this, n42));
        this.S.G.setOnClickListener(new i5(this));
        com.tplink.design.util.accessibility.g.g(this.S.M).g().r(new b6(this));
        com.tplink.design.util.accessibility.g.g(this.S.Q).g().r(new c6(this));
        com.tplink.design.util.accessibility.g.g(this.S.P).g().r(new d6(this));
        com.tplink.design.util.accessibility.g.g(this.S.W).g().r(new e6(this));
        com.tplink.design.util.accessibility.g.g(this.S.S).g().r(new f6(this));
        this.S.L.setOnClickListener(new g6(this, p4()));
        this.S.f84656c.setOnClickListener(new s4(this));
        this.S.Z.setActionCheckedChangeListener(new t4(this));
        this.S.K.setActionCheckedChangeListener(new u4(this));
        if (!this.Q.isCombineAdvance()) {
            this.S.f84678v1.getActionSwitch().setLoadingEnable(false);
        }
        this.S.f84678v1.getActionSwitch().setClickable(false);
        this.S.f84678v1.setActionCheckedChangeListener(new v4(this));
        y4();
        t4();
        w4();
        v4();
        z4();
        D4();
        s4();
        A4();
        B4();
        u4();
        this.S.E.setVisibility(0);
        if (this.S.G.getVisibility() == 0) {
            this.S.G.K(false);
            this.S.H.K(true);
        } else if (this.S.H.getVisibility() == 0) {
            this.S.H.K(false);
        } else if (this.S.F.getVisibility() == 0) {
            this.S.F.K(false);
            this.S.I.K(true);
            v3();
            com.tplink.design.util.accessibility.g.g(this.S.I).r(new x4(this));
            com.tplink.design.util.accessibility.g.g(this.S.F).r(new y4(this));
            com.tplink.design.util.accessibility.g.g(this.S.H).r(new z4(this));
        } else {
            if (this.S.I.getVisibility() == 0) {
                this.S.I.K(false);
            } else {
                this.S.E.setVisibility(8);
            }
            v3();
            com.tplink.design.util.accessibility.g.g(this.S.I).r(new x4(this));
            com.tplink.design.util.accessibility.g.g(this.S.F).r(new y4(this));
            com.tplink.design.util.accessibility.g.g(this.S.H).r(new z4(this));
        }
        this.S.F.K(true);
        this.S.I.K(true);
        v3();
        com.tplink.design.util.accessibility.g.g(this.S.I).r(new x4(this));
        com.tplink.design.util.accessibility.g.g(this.S.F).r(new y4(this));
        com.tplink.design.util.accessibility.g.g(this.S.H).r(new z4(this));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0026, code lost:
        r0 = e3(r4.getBandwidth(), r4.getSupportBandwidth());
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean x3(@androidx.annotation.NonNull com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandwidthSwitchBean r4) {
        /*
            r3 = this;
            com.tplink.tpm5.component.more.wireless.viewmodel.q r0 = r3.X
            boolean r0 = r0.E()
            r1 = 0
            if (r0 == 0) goto L_0x003f
            java.lang.Integer r0 = r4.getBandwidth()
            if (r0 == 0) goto L_0x003f
            java.lang.Integer r0 = r4.getChannel()
            if (r0 == 0) goto L_0x003f
            java.util.List r0 = r4.getSupportBandwidth()
            if (r0 == 0) goto L_0x003f
            java.util.List r0 = r4.getSupportBandwidth()
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L_0x0026
            goto L_0x003f
        L_0x0026:
            java.lang.Integer r0 = r4.getBandwidth()
            java.util.List r2 = r4.getSupportBandwidth()
            java.util.List r0 = r3.e3(r0, r2)
            if (r0 == 0) goto L_0x003f
            java.lang.Integer r4 = r4.getChannel()
            boolean r4 = r0.contains(r4)
            if (r4 == 0) goto L_0x003f
            r1 = 1
        L_0x003f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.wireless.view.WirelessAdvancedSettingActivity.x3(com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandwidthSwitchBean):boolean");
    }

    private void x4() {
        Boolean enable2G4 = this.Q.getEnable2G4();
        Boolean enable5G1 = this.Q.getEnable5G1();
        Boolean enable5G2 = this.Q.getEnable5G2();
        Boolean enable6G1 = this.Q.getEnable6G1();
        Boolean enable6G2 = this.Q.getEnable6G2();
        WirelessBandwidthSwitchBean C = this.X.C();
        Boolean bool = Boolean.TRUE;
        boolean z10 = true;
        int i10 = 0;
        boolean z11 = (!bool.equals(enable2G4) || C == null || C.getChannelWidth2G4() == null) ? false : true;
        boolean z12 = (!bool.equals(enable5G1) || C == null || C.getChannelWidth5G() == null) ? false : true;
        boolean z13 = (!bool.equals(enable5G2) || C == null || C.getChannelWidth5G2() == null) ? false : true;
        boolean z14 = (!bool.equals(enable6G1) || C == null || C.getChannelWidth6G() == null) ? false : true;
        if (!bool.equals(enable6G2) || C == null || C.getChannelWidth6G2() == null) {
            z10 = false;
        }
        this.S.M.setVisibility(z11 ? 0 : 8);
        this.S.Q.setVisibility(z12 ? 0 : 8);
        this.S.P.setVisibility(z13 ? 0 : 8);
        this.S.W.setVisibility(z14 ? 0 : 8);
        TPConstraintCardView tPConstraintCardView = this.S.S;
        if (!z10) {
            i10 = 8;
        }
        tPConstraintCardView.setVisibility(i10);
        if (z12) {
            this.S.f84673r.setTitleText(enable5G2 == null ? R.string.wireless_band_5_network : R.string.wireless_band_5_1_network);
        }
        if (z14) {
            this.S.B.setTitleText(enable6G2 == null ? R.string.wireless_band_6_network : R.string.wireless_band_61_network);
        }
    }

    private boolean y3() {
        if (!this.X.G() || !this.Q.isHostNetwork()) {
            return false;
        }
        return this.X.H() ? this.Q.isEnable2G4() || this.Q.isEnable5G1() || this.Q.isEnable5G2() || this.Q.isEnable6G1() || this.Q.isEnable6G2() : this.Q.getEnable5G1() != null;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void y4() {
        /*
            r9 = this;
            com.tplink.tpm5.component.more.wireless.viewmodel.r1 r0 = r9.Z
            boolean r0 = r0.e0()
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L_0x00a0
            com.tplink.tpm5.component.more.wireless.bean.WirelessSettingAdvancedBean r0 = r9.Q
            boolean r0 = r0.isGuestNetwork()
            if (r0 != 0) goto L_0x00a0
            com.tplink.tpm5.component.more.wireless.bean.WirelessSettingAdvancedBean r0 = r9.Q
            java.lang.String r0 = r0.getEncryptionMode()
            java.lang.String r3 = "wpa2"
            if (r0 != 0) goto L_0x001d
            r0 = r3
        L_0x001d:
            int r4 = r0.hashCode()
            r5 = 5
            r6 = 4
            r7 = 3
            r8 = 2
            switch(r4) {
                case -1020489334: goto L_0x0063;
                case 110461: goto L_0x0059;
                case 3387192: goto L_0x004f;
                case 3655818: goto L_0x0047;
                case 3655819: goto L_0x003d;
                case 381799463: goto L_0x0033;
                case 1655064936: goto L_0x0029;
                default: goto L_0x0028;
            }
        L_0x0028:
            goto L_0x006d
        L_0x0029:
            java.lang.String r3 = "wpa3_switch"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x006d
            r0 = r1
            goto L_0x006e
        L_0x0033:
            java.lang.String r3 = "wpa2+wpa"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x006d
            r0 = r8
            goto L_0x006e
        L_0x003d:
            java.lang.String r3 = "wpa3"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x006d
            r0 = r2
            goto L_0x006e
        L_0x0047:
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x006d
            r0 = 6
            goto L_0x006e
        L_0x004f:
            java.lang.String r3 = "none"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x006d
            r0 = r5
            goto L_0x006e
        L_0x0059:
            java.lang.String r3 = "owe"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x006d
            r0 = r6
            goto L_0x006e
        L_0x0063:
            java.lang.String r3 = "wpa3+wpa2"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x006d
            r0 = r7
            goto L_0x006e
        L_0x006d:
            r0 = -1
        L_0x006e:
            if (r0 == 0) goto L_0x008e
            if (r0 == r2) goto L_0x008e
            if (r0 == r8) goto L_0x008a
            if (r0 == r7) goto L_0x0086
            if (r0 == r6) goto L_0x0082
            if (r0 == r5) goto L_0x007e
            r0 = 2131961171(0x7f132553, float:1.9559031E38)
            goto L_0x0091
        L_0x007e:
            r0 = 2131961166(0x7f13254e, float:1.9559021E38)
            goto L_0x0091
        L_0x0082:
            r0 = 2131961170(0x7f132552, float:1.955903E38)
            goto L_0x0091
        L_0x0086:
            r0 = 2131961174(0x7f132556, float:1.9559037E38)
            goto L_0x0091
        L_0x008a:
            r0 = 2131961172(0x7f132554, float:1.9559033E38)
            goto L_0x0091
        L_0x008e:
            r0 = 2131961173(0x7f132555, float:1.9559035E38)
        L_0x0091:
            gk.q7 r3 = r9.S
            com.tplink.design.list.TPTwoLineItemView r3 = r3.I
            r3.setContentText((int) r0)
            gk.q7 r0 = r9.S
            com.tplink.design.list.TPTwoLineItemView r0 = r0.I
            r0.setVisibility(r1)
            goto L_0x00a9
        L_0x00a0:
            gk.q7 r0 = r9.S
            com.tplink.design.list.TPTwoLineItemView r0 = r0.I
            r3 = 8
            r0.setVisibility(r3)
        L_0x00a9:
            java.util.List r0 = r9.k3()
            int r0 = r0.size()
            if (r0 <= r2) goto L_0x00b4
            r1 = r2
        L_0x00b4:
            gk.q7 r0 = r9.S
            com.tplink.design.list.TPTwoLineItemView r0 = r0.I
            r0.setEnabled(r1)
            gk.q7 r0 = r9.S
            com.tplink.design.list.TPTwoLineItemView r0 = r0.I
            android.widget.TextView r0 = r0.getTitle()
            r0.setEnabled(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.wireless.view.WirelessAdvancedSettingActivity.y4():void");
    }

    private boolean z3() {
        if (this.Q.isHostNetwork() || B3()) {
            return this.Z.U();
        }
        if (this.Q.isGuestNetwork()) {
            return this.Z.T();
        }
        return false;
    }

    private void z4() {
        WirelessSettingAdvancedBean wirelessSettingAdvancedBean = this.Q;
        if (wirelessSettingAdvancedBean == null || wirelessSettingAdvancedBean.getBandwidthLimit() == null || !this.X.N()) {
            this.S.f84678v1.setVisibility(8);
        } else {
            this.S.f84678v1.setVisibility(0);
            this.S.f84678v1.setActionChecked(this.Q.getBandwidthLimit().isEnable());
            if (this.Q.getBandwidthLimit().isEnable()) {
                this.S.f84684y1.setVisibility(0);
                String valueOf = String.valueOf(this.Q.getBandwidthLimit().getDownstreamBandwidth() / 1000);
                String valueOf2 = String.valueOf(this.Q.getBandwidthLimit().getUpstreamBandwidth() / 1000);
                this.S.V1.setText(getString(R.string.wireless_bandwidth_limit_card_download, new Object[]{valueOf}));
                this.S.V1.setTag(valueOf);
                this.S.f84664i2.setText(getString(R.string.wireless_bandwidth_limit_card_upload, new Object[]{valueOf2}));
                this.S.f84664i2.setTag(valueOf2);
                this.S.f84655b2.setOnClickListener(new q5(this));
                return;
            }
        }
        this.S.f84684y1.setVisibility(8);
    }

    public void A4() {
        TextView textView;
        WirelessSettingAdvancedBean wirelessSettingAdvancedBean = this.Q;
        int i10 = 8;
        if (wirelessSettingAdvancedBean == null || wirelessSettingAdvancedBean.getHideSSID() == null) {
            this.S.f84654b1.setVisibility(8);
            textView = this.S.f84663i1;
        } else {
            this.S.Z.setActionChecked(this.Q.isHideSSID());
            this.S.f84654b1.setVisibility(0);
            textView = this.S.f84663i1;
            if (this.X.L()) {
                i10 = 0;
            }
        }
        textView.setVisibility(i10);
    }

    /* access modifiers changed from: protected */
    public String B1() {
        return a.d.f59630y;
    }

    public void D4() {
        WirelessSettingAdvancedBean wirelessSettingAdvancedBean = this.Q;
        if (wirelessSettingAdvancedBean == null || wirelessSettingAdvancedBean.getVlanID() == null) {
            this.S.L.setVisibility(8);
            return;
        }
        this.S.L.setVisibility(0);
        this.S.f84679v2.setContentText(String.valueOf(this.Q.getVlanID()));
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        this.W = (c0) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(c0.class);
        if (A3() && this.W.e()) {
            this.W.d();
            this.f71135v1 = registerForActivityResult(new b.n(), new n5(this));
        }
        this.X = (q) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(q.class);
        g0 g0Var = (g0) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(g0.class);
        this.Y = g0Var;
        if (g0Var.k()) {
            this.Y.f();
        }
        this.Z = (r1) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(r1.class);
        a0 a0Var = (a0) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(a0.class);
        this.f71133b1 = a0Var;
        if (a0Var.N()) {
            this.f71133b1.u();
        }
        w3();
        E4();
    }

    public void onBackPressed() {
        r4();
        super.onBackPressed();
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == 16908332) {
            onBackPressed();
        }
        return super.onOptionsItemSelected(menuItem);
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        q7 c10 = q7.c(getLayoutInflater());
        this.S = c10;
        setContentView((View) c10.getRoot());
        this.Q = (WirelessSettingAdvancedBean) getIntent().getSerializableExtra(f71132y1);
    }

    public void w4() {
        View view;
        int i10 = 8;
        if (!this.X.G() || !this.Q.isHostNetwork()) {
            this.S.H.setVisibility(8);
            this.S.M.setVisibility(8);
            this.S.Q.setVisibility(8);
            this.S.P.setVisibility(8);
            this.S.W.setVisibility(8);
            view = this.S.S;
        } else if (this.X.H()) {
            this.S.H.setVisibility(8);
            x4();
            return;
        } else {
            view = this.S.H;
            if ((this.Q.isEnable5G1() || this.Q.isEnable5G2()) && !this.Z.L()) {
                i10 = 0;
            }
        }
        view.setVisibility(i10);
    }
}
