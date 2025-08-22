package com.tplink.tpm5.component.more.wireless.view;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableString;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.g;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentContainerView;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.f0;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import b.b;
import com.tplink.apps.design.view.CommonWebActivity;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.wireless.repository.e;
import com.tplink.tpm5.component.more.wireless.viewmodel.q;
import com.tplink.tpm5.component.network.client.view.q7;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import com.tplink.tpm5.util.spannable.d;
import gk.t7;
import nk.b;
import org.jetbrains.annotations.Nullable;
import sb.c;

public class BandwidthSwitchSettingActivity extends BaseActivity {

    /* renamed from: v1  reason: collision with root package name */
    public static final String f71068v1 = "is_channel_width_reduce";

    /* renamed from: x1  reason: collision with root package name */
    private static c f71069x1;
    private t7 Q;
    private q S;
    private MenuItem W;
    private int X = 80;
    private int Y = 80;
    private boolean Z;

    /* renamed from: b1  reason: collision with root package name */
    private g<Intent> f71070b1;

    /* renamed from: i1  reason: collision with root package name */
    private c f71071i1;

    private void H2() {
        MenuItem menuItem = this.W;
        if (menuItem != null) {
            menuItem.setEnabled(this.S.J(this.X));
        }
    }

    private SpannableString I2(String str) {
        String string = getString(R.string.common_str_with_parenthesis, new Object[]{getString(R.string.common_recommended)});
        return d.H().s(str + " %s", string, "sans-serif", e7.c.d(this, 14), ContextCompat.getColor(this, b.q(this)));
    }

    private void J2(g<Intent> gVar, Integer num) {
        Intent intent = new Intent(this, BandwidthSwitchCountDownActivity.class);
        intent.putExtra("time", num);
        intent.putExtra(f71068v1, this.X < this.Y);
        gVar.b(intent);
    }

    /* access modifiers changed from: private */
    public void K2(Boolean bool) {
        if (bool == null) {
            com.tplink.design.dialog.b.n(this, Integer.valueOf(R.string.common_waiting), (CharSequence) null);
            return;
        }
        boolean booleanValue = bool.booleanValue();
        com.tplink.design.dialog.b.d();
        b.D(getString(booleanValue ? R.string.channel_width_disable_auto_success : R.string.common_save_failed), this.Q.getRoot());
    }

    /* access modifiers changed from: private */
    public void L2(Integer num) {
        if (num == null) {
            com.tplink.design.dialog.b.n(this, Integer.valueOf(R.string.common_waiting), (CharSequence) null);
        } else if (num.intValue() == 0) {
            com.tplink.design.dialog.b.d();
            finish();
        } else {
            int intValue = num.intValue();
            com.tplink.design.dialog.b.d();
            if (intValue == -1) {
                b.D(getString(R.string.common_save_failed), this.Q.getRoot());
            } else {
                J2(this.f71070b1, num);
            }
        }
    }

    private void M2() {
        l2(R.string.channel_width_for_5g_title);
        int i10 = this.S.K() ? 0 : 8;
        this.Q.f85445e.getTitle().setText(getString(R.string.common_unit_mhz, new Object[]{240}));
        this.Q.f85445e.getContent().setText(R.string.channel_width_onz_240_mhz_tip);
        this.Q.f85445e.getContent().setVisibility(i10);
        this.Q.f85445e.getContent().setSingleLine(false);
        this.Q.f85445e.setOnClickListener(new z(this));
        this.Q.f85445e.getActionRadio().setClickable(false);
        this.Q.f85442b.getTitle().setText(getString(R.string.common_unit_mhz, new Object[]{160}));
        this.Q.f85442b.getContent().setText(this.S.K() ? R.string.channel_width_onz_160_mhz_tip : R.string.channel_width_160_item_tips);
        this.Q.f85442b.getContent().setSingleLine(false);
        this.Q.f85442b.getActionRadio().setClickable(false);
        this.Q.f85442b.setOnClickListener(new h(this));
        this.Q.f85447g.getTitle().setText(getString(R.string.common_unit_mhz, new Object[]{80}));
        this.Q.f85447g.getContent().setText(R.string.channel_width_onz_80_mhz_tip);
        this.Q.f85447g.getContent().setVisibility(i10);
        this.Q.f85447g.getContent().setSingleLine(false);
        this.Q.f85447g.getActionRadio().setClickable(false);
        this.Q.f85447g.setOnClickListener(new i(this));
        this.f71070b1 = registerForActivityResult(new b.n(), new j(this));
        com.tplink.design.util.accessibility.g.g(this.Q.f85447g).g().f(new k(this)).r(new l(this));
        com.tplink.design.util.accessibility.g.g(this.Q.f85442b).g().f(new m(this)).r(new n(this));
        com.tplink.design.util.accessibility.g.g(this.Q.f85445e).g().f(new o(this)).r(new p(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String N2() {
        String str;
        if (this.Q.f85447g.getContent().getVisibility() == 0) {
            str = com.tplink.design.util.accessibility.g.s(this.Q.f85447g.getTitle().getText().toString(), this.Q.f85447g.getContent().getText().toString());
        } else {
            str = this.Q.f85447g.getTitle().getText().toString();
        }
        return q7.s(this, str);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean O2() {
        return Boolean.valueOf(this.Q.f85442b.I());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String P2() {
        String str;
        if (this.Q.f85442b.getContent().getVisibility() == 0) {
            str = com.tplink.design.util.accessibility.g.s(this.Q.f85442b.getTitle().getText().toString(), this.Q.f85442b.getContent().getText().toString());
        } else {
            str = this.Q.f85442b.getTitle().getText().toString();
        }
        return q7.s(this, str);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean Q2() {
        return Boolean.valueOf(this.Q.f85445e.I());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String R2() {
        String str;
        if (this.Q.f85445e.getContent().getVisibility() == 0) {
            str = com.tplink.design.util.accessibility.g.s(this.Q.f85445e.getTitle().getText().toString(), this.Q.f85445e.getContent().getText().toString());
        } else {
            str = this.Q.f85445e.getTitle().getText().toString();
        }
        return q7.s(this, str);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S2(View view) {
        if (this.f71071i1 == null) {
            this.f71071i1 = new c();
        }
        if (!this.f71071i1.b(sb.d.b("com/tplink/tpm5/component/more/wireless/view/BandwidthSwitchSettingActivity", "lambda$initView$5", new Object[]{view}))) {
            e3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T2(View view) {
        if (this.f71071i1 == null) {
            this.f71071i1 = new c();
        }
        if (!this.f71071i1.b(sb.d.b("com/tplink/tpm5/component/more/wireless/view/BandwidthSwitchSettingActivity", "lambda$initView$6", new Object[]{view}))) {
            this.Z = true;
            this.Q.f85451k.setVisibility(8);
            this.Q.f85442b.setActionChecked(true);
            this.Q.f85445e.setActionChecked(false);
            this.Q.f85447g.setActionChecked(false);
            this.X = 160;
            H2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U2(View view) {
        if (this.f71071i1 == null) {
            this.f71071i1 = new c();
        }
        if (!this.f71071i1.b(sb.d.b("com/tplink/tpm5/component/more/wireless/view/BandwidthSwitchSettingActivity", "lambda$initView$7", new Object[]{view}))) {
            this.Z = true;
            this.Q.f85451k.setVisibility(8);
            this.Q.f85447g.setActionChecked(true);
            this.Q.f85445e.setActionChecked(false);
            this.Q.f85442b.setActionChecked(false);
            this.X = 80;
            H2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V2(ActivityResult activityResult) {
        boolean z10 = false;
        if (activityResult.c() == 11) {
            TPTwoLineItemView tPTwoLineItemView = this.Q.f85447g;
            if (this.X == 80) {
                z10 = true;
            }
            tPTwoLineItemView.setActionChecked(z10);
            nk.b.D(getString(R.string.channel_width_save_fail), this.Q.getRoot());
            return;
        }
        MenuItem menuItem = this.W;
        if (menuItem != null) {
            menuItem.setEnabled(false);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean W2() {
        return Boolean.valueOf(this.Q.f85447g.I());
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void X2(TPModalBottomSheet tPModalBottomSheet, View view) {
        if (f71069x1 == null) {
            f71069x1 = new c();
        }
        if (!f71069x1.b(sb.d.b("com/tplink/tpm5/component/more/wireless/view/BandwidthSwitchSettingActivity", "lambda$showBandwidth240Dialog$15", new Object[]{view}))) {
            tPModalBottomSheet.dismiss();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z2(DialogInterface dialogInterface, int i10) {
        this.S.f0(this.X);
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a3(DialogInterface dialogInterface, int i10) {
        this.S.f0(this.X);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c3(View view) {
        this.S.t();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d3(View view) {
        Intent intent = new Intent(this, CommonWebActivity.class);
        intent.putExtra("url", e.f70985d);
        startActivity(intent);
    }

    private void e3() {
        this.Z = true;
        if (240 != this.X) {
            f3();
        }
        this.X = 240;
        this.Q.f85451k.setVisibility(0);
        this.Q.f85445e.setActionChecked(true);
        this.Q.f85442b.setActionChecked(false);
        this.Q.f85447g.setActionChecked(false);
        H2();
    }

    private void f3() {
        new TPModalBottomSheet.Builder().u(TPModalBottomSheet.ScreenType.AUTO_HEIGHT_SCREEN).h(false).A(R.drawable.svg_switch_secondary).z(false).m(R.drawable.mp_svg_cross_circle_surface).j(R.string.talkback_close).f(R.layout.layout_bandwidth_240).g(new t()).L(B0(), "TPModalBottomSheet");
    }

    private void g3() {
        String string = getString(R.string.common_unit_mhz, new Object[]{Integer.valueOf(this.X)});
        ExtensionsKt.p0(new x2.b(this, 2132017853).K(getString(R.string.wireless_bandwidth_switch_ca_dialog_title, new Object[]{string})).n(getString(R.string.wireless_bandwidth_switch_ca_dialog_message, new Object[]{string, getString(R.string.wireless_common_5g_backhaul)})).B(R.string.common_continue_anyway, new q(this)).r(R.string.common_cancel, (DialogInterface.OnClickListener) null).O(), -1);
    }

    private void h3(boolean z10) {
        FragmentContainerView fragmentContainerView;
        int i10;
        FragmentManager B0 = B0();
        f0 u10 = B0.u();
        Class<BandwidthSwitchFailedCardFragment> cls = BandwidthSwitchFailedCardFragment.class;
        Fragment s02 = B0.s0(cls.getName());
        if (z10) {
            if (s02 == null || !s02.isAdded()) {
                u10.g(R.id.status_fcv, new BandwidthSwitchFailedCardFragment(), cls.getName());
            } else {
                u10.T(s02);
            }
            fragmentContainerView = this.Q.f85450j;
            i10 = 0;
        } else {
            if (s02 != null) {
                u10.B(s02);
            }
            fragmentContainerView = this.Q.f85450j;
            i10 = 8;
        }
        fragmentContainerView.setVisibility(i10);
        u10.r();
    }

    private void i3() {
        String str;
        int i10;
        int i11 = this.X;
        if (i11 == 160 && this.Y == 240) {
            i10 = R.string.channel_width_switch_from_240_to_160;
        } else if (i11 == 80) {
            i10 = R.string.channel_width_switch_to_80;
        } else {
            str = getString(R.string.channel_width_switch_to_high, new Object[]{Integer.valueOf(i11)});
            new x2.b(this).n(str).B(R.string.common_switch_anyway, new x(this)).r(R.string.common_cancel, new y()).O();
        }
        str = getString(i10);
        new x2.b(this).n(str).B(R.string.common_switch_anyway, new x(this)).r(R.string.common_cancel, new y()).O();
    }

    private void j3() {
        this.S.x().j(this, new g(this));
        this.S.D().j(this, new r(this));
        this.S.u().j(this, new s(this));
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0094  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x00b4  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x012c  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x012e  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x0140  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x0142  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x016e  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x019f  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x01c1  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void k3(com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandwidthSwitchBean r17) {
        /*
            r16 = this;
            r9 = r16
            if (r17 == 0) goto L_0x01d6
            boolean r0 = r9.Z
            if (r0 != 0) goto L_0x01d6
            java.lang.Integer r0 = r17.getBandwidth()
            int r0 = r0.intValue()
            r9.X = r0
            r9.Y = r0
            java.lang.Integer r0 = r17.getRecommendBandwidth()
            r10 = 80
            r11 = 160(0xa0, float:2.24E-43)
            if (r0 != 0) goto L_0x002d
            com.tplink.tpm5.component.more.wireless.viewmodel.q r0 = r9.S
            boolean r0 = r0.K()
            if (r0 == 0) goto L_0x0028
            r0 = r10
            goto L_0x0029
        L_0x0028:
            r0 = r11
        L_0x0029:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L_0x002d:
            int r1 = r0.intValue()
            r12 = 240(0xf0, float:3.36E-43)
            r2 = 2131953326(0x7f1306ae, float:1.954312E38)
            r13 = 1
            r14 = 0
            if (r10 != r1) goto L_0x0056
            gk.t7 r0 = r9.Q
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f85447g
            android.widget.TextView r0 = r0.getTitle()
            java.lang.Object[] r1 = new java.lang.Object[r13]
            java.lang.Integer r3 = java.lang.Integer.valueOf(r10)
            r1[r14] = r3
            java.lang.String r1 = r9.getString(r2, r1)
        L_0x004e:
            android.text.SpannableString r1 = r9.I2(r1)
            r0.setText(r1)
            goto L_0x008c
        L_0x0056:
            int r1 = r0.intValue()
            if (r11 != r1) goto L_0x0071
            gk.t7 r0 = r9.Q
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f85442b
            android.widget.TextView r0 = r0.getTitle()
            java.lang.Object[] r1 = new java.lang.Object[r13]
            java.lang.Integer r3 = java.lang.Integer.valueOf(r11)
            r1[r14] = r3
            java.lang.String r1 = r9.getString(r2, r1)
            goto L_0x004e
        L_0x0071:
            int r0 = r0.intValue()
            if (r12 != r0) goto L_0x008c
            gk.t7 r0 = r9.Q
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f85445e
            android.widget.TextView r0 = r0.getTitle()
            java.lang.Object[] r1 = new java.lang.Object[r13]
            java.lang.Integer r3 = java.lang.Integer.valueOf(r12)
            r1[r14] = r3
            java.lang.String r1 = r9.getString(r2, r1)
            goto L_0x004e
        L_0x008c:
            boolean r0 = r17.isBandwidthUnselectableAdjustNotice()
            r15 = 8
            if (r0 == 0) goto L_0x00b4
            gk.t7 r0 = r9.Q
            android.widget.TextView r0 = r0.f85448h
            r0.setVisibility(r14)
            gk.t7 r0 = r9.Q
            android.widget.TextView r0 = r0.f85448h
            java.lang.Object[] r1 = new java.lang.Object[r13]
            int r2 = r9.X
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r1[r14] = r2
            r2 = 2131961125(0x7f132525, float:1.9558938E38)
            java.lang.String r1 = r9.getString(r2, r1)
            r0.setText(r1)
            goto L_0x0112
        L_0x00b4:
            boolean r0 = r17.isShowAutoSwitch()
            if (r0 == 0) goto L_0x010b
            gk.t7 r0 = r9.Q
            android.widget.TextView r0 = r0.f85448h
            r0.setVisibility(r14)
            com.tplink.tpm5.util.spannable.d r0 = com.tplink.tpm5.util.spannable.d.H()
            r2 = 2131952623(0x7f1303ef, float:1.9541694E38)
            java.lang.Integer r1 = r17.getConfiguredBandwidth()
            if (r1 == 0) goto L_0x00d8
            java.lang.Integer r1 = r17.getConfiguredBandwidth()
            int r1 = r1.intValue()
            r3 = r1
            goto L_0x00d9
        L_0x00d8:
            r3 = r11
        L_0x00d9:
            r1 = 2131952626(0x7f1303f2, float:1.95417E38)
            java.lang.String r4 = r9.getString(r1)
            r5 = 1
            int r6 = nk.b.r(r16)
            int r7 = nk.b.u(r16)
            com.tplink.tpm5.component.more.wireless.view.v r8 = new com.tplink.tpm5.component.more.wireless.view.v
            r8.<init>(r9)
            r1 = r16
            android.text.SpannableString r0 = r0.i(r1, r2, r3, r4, r5, r6, r7, r8)
            gk.t7 r1 = r9.Q
            android.widget.TextView r1 = r1.f85448h
            r1.setText(r0)
            gk.t7 r0 = r9.Q
            android.widget.TextView r0 = r0.f85448h
            com.tplink.tpm5.util.spannable.d r1 = com.tplink.tpm5.util.spannable.d.H()
            android.text.method.LinkMovementMethod r1 = r1.I()
            r0.setMovementMethod(r1)
            goto L_0x0112
        L_0x010b:
            gk.t7 r0 = r9.Q
            android.widget.TextView r0 = r0.f85448h
            r0.setVisibility(r15)
        L_0x0112:
            gk.t7 r0 = r9.Q
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f85445e
            java.lang.Boolean r1 = r17.getSwitchLimit()
            if (r1 == 0) goto L_0x0126
            java.lang.Boolean r1 = r17.getSwitchLimit()
            boolean r1 = r1.booleanValue()
            if (r1 != 0) goto L_0x012c
        L_0x0126:
            java.lang.String r1 = r17.getBandwidth240Status()
            if (r1 != 0) goto L_0x012e
        L_0x012c:
            r1 = r15
            goto L_0x012f
        L_0x012e:
            r1 = r14
        L_0x012f:
            r0.setVisibility(r1)
            gk.t7 r0 = r9.Q
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f85442b
            android.widget.TextView r0 = r0.getContent()
            java.lang.String r1 = r17.getBandwidth240Status()
            if (r1 != 0) goto L_0x0142
            r1 = r14
            goto L_0x0143
        L_0x0142:
            r1 = r15
        L_0x0143:
            r0.setVisibility(r1)
            gk.t7 r0 = r9.Q
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f85445e
            java.lang.String r1 = r17.getBandwidth240Status()
            java.lang.String r2 = "selectable"
            boolean r1 = r2.equals(r1)
            r0.setEnabled(r1)
            gk.t7 r0 = r9.Q
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f85445e
            com.tplink.design.radio.TPRadioButton r0 = r0.getActionRadio()
            java.lang.String r1 = r17.getBandwidth240Status()
            boolean r1 = r2.equals(r1)
            r0.setEnabled(r1)
            int r0 = r9.X
            if (r0 == r10) goto L_0x019f
            if (r0 == r11) goto L_0x0190
            if (r0 == r12) goto L_0x0173
            goto L_0x01bb
        L_0x0173:
            gk.t7 r0 = r9.Q
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f85447g
            r0.setActionChecked(r14)
            gk.t7 r0 = r9.Q
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f85442b
            r0.setActionChecked(r14)
            gk.t7 r0 = r9.Q
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f85445e
            r0.setActionChecked(r13)
            gk.t7 r0 = r9.Q
            androidx.constraintlayout.widget.Group r0 = r0.f85451k
            r0.setVisibility(r14)
            goto L_0x01bb
        L_0x0190:
            gk.t7 r0 = r9.Q
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f85447g
            r0.setActionChecked(r14)
            gk.t7 r0 = r9.Q
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f85442b
            r0.setActionChecked(r13)
            goto L_0x01ad
        L_0x019f:
            gk.t7 r0 = r9.Q
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f85447g
            r0.setActionChecked(r13)
            gk.t7 r0 = r9.Q
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f85442b
            r0.setActionChecked(r14)
        L_0x01ad:
            gk.t7 r0 = r9.Q
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f85445e
            r0.setActionChecked(r14)
            gk.t7 r0 = r9.Q
            androidx.constraintlayout.widget.Group r0 = r0.f85451k
            r0.setVisibility(r15)
        L_0x01bb:
            java.lang.Boolean r0 = r17.getSwitchLimit()
            if (r0 == 0) goto L_0x01d3
            gk.t7 r0 = r9.Q
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f85442b
            java.lang.Boolean r1 = r17.getSwitchLimit()
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L_0x01d0
            r14 = r15
        L_0x01d0:
            r0.setVisibility(r14)
        L_0x01d3:
            r16.l3()
        L_0x01d6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.wireless.view.BandwidthSwitchSettingActivity.k3(com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandwidthSwitchBean):void");
    }

    private void l3() {
        if (this.S.i0()) {
            this.Q.f85445e.setTitleText(getString(R.string.common_unit_mhz, new Object[]{240}));
            this.Q.f85445e.setContentText((String) null);
            this.Q.f85442b.setTitleText(getString(R.string.common_unit_mhz, new Object[]{160}));
            this.Q.f85442b.setContentText((String) null);
            this.Q.f85447g.setTitleText(getString(R.string.common_unit_mhz, new Object[]{80}));
            this.Q.f85447g.setContentText((String) null);
            if (this.S.F()) {
                h3(true);
                this.S.e0();
            } else {
                h3(false);
                this.Q.f85449i.setVisibility(0);
                this.Q.f85449i.setMovementMethod(d.H().I());
                this.Q.f85449i.setText(d.H().p(this, R.string.wireless_bandwidth_switch_ca_bandwidth_guide, getString(R.string.ddns_enable_learn_more), true, nk.b.r(this), nk.b.u(this), new w(this)));
                return;
            }
        } else {
            h3(false);
        }
        this.Q.f85449i.setVisibility(8);
    }

    /* access modifiers changed from: protected */
    public boolean O1() {
        return this.S.J(this.X);
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        q qVar = (q) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(q.class);
        this.S = qVar;
        if (qVar.G()) {
            this.S.w();
        }
        M2();
        j3();
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.mp_menu_apply, menu);
        this.W = menu.findItem(R.id.common_apply);
        H2();
        return super.onCreateOptionsMenu(menu);
    }

    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        if (menuItem.getItemId() != R.id.common_apply) {
            return super.onOptionsItemSelected(menuItem);
        }
        if (this.S.h0(Integer.valueOf(this.X), (Integer) null)) {
            g3();
            return true;
        }
        i3();
        return true;
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        t7 c10 = t7.c(getLayoutInflater());
        this.Q = c10;
        setContentView((View) c10.getRoot());
    }
}
