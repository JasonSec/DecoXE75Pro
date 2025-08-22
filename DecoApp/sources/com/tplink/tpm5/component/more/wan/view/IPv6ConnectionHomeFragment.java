package com.tplink.tpm5.component.more.wan.view;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.feature.ecomode.advanced.widget.a;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.extentions.f;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseFragment;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.cpe.view.InternetSettingActivity;
import com.tplink.tpm5.component.more.firewall_ipv6.view.FirewallRulesActivity;
import com.tplink.tpm5.component.more.wan.repository.bo.IPv6InfoBean;
import com.tplink.tpm5.component.more.wan.repository.bo.WanIspResult;
import com.tplink.tpm5.component.more.wan.repository.bo.base.IPv6WanBean;
import com.tplink.tpm5.component.more.wan.viewmodel.m0;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import gk.i8;
import nk.b;
import sb.c;
import sb.d;

public class IPv6ConnectionHomeFragment extends BaseFragment<i8> {

    /* renamed from: l  reason: collision with root package name */
    private m0 f70597l;

    /* renamed from: m  reason: collision with root package name */
    private i8 f70598m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f70599n = false;

    /* renamed from: o  reason: collision with root package name */
    private String f70600o = null;

    /* renamed from: p  reason: collision with root package name */
    private c f70601p;

    private String G1(String str) {
        return TextUtils.isEmpty(str) ? getString(R.string.common_no_info) : str;
    }

    private void H1() {
        if (!this.f70597l.l() || !CellularHomeFragment.f70505r.equals(this.f70600o)) {
            this.f70597l.k0();
        } else {
            startActivity(new Intent(requireActivity(), InternetSettingActivity.class));
        }
    }

    private void I1() {
        H1();
    }

    /* access modifiers changed from: private */
    public void J1(IPv6InfoBean iPv6InfoBean) {
        if (iPv6InfoBean != null) {
            l2(iPv6InfoBean);
            if (this.f70597l.l()) {
                this.f70598m.P.getActionLoading().setVisibility(0);
            }
            this.f70598m.f82614j.setEnabled(false);
            this.f70597l.c0();
            this.f70599n = true;
        }
    }

    private void K1(Boolean bool) {
        this.f70598m.f82614j.getActionSwitch().setVisibility(0);
        this.f70598m.f82614j.getActionLoading().setVisibility(8);
        if (Boolean.FALSE.equals(bool)) {
            b.D(getString(R.string.advanced_setting_failed), getView());
        }
    }

    private void L1() {
        g.g(this.f70598m.Q).g().r(new z1(this));
        g.g(this.f70598m.f82605b1).g().r(new a2(this));
        g.g(this.f70598m.Y).g().r(new b2(this));
        g.g(this.f70598m.f82627v1).m(true);
        g.g(this.f70598m.f82628w).m(true);
        g.g(this.f70598m.G).m(true);
    }

    private void M1() {
        if (this.f70597l.p()) {
            P1();
        } else {
            N1();
        }
    }

    private void N1() {
        this.f70598m.f82614j.setActionCheckedChangeListener(new r1(this));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x006f, code lost:
        if (r5.f70597l.p() != false) goto L_0x00bc;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x00ba, code lost:
        if (r5.f70597l.p() != false) goto L_0x00bc;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x00be, code lost:
        r3 = 8;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void O1() {
        /*
            r5 = this;
            com.tplink.tpm5.component.more.wan.viewmodel.m0 r0 = r5.f70597l
            boolean r0 = r0.l()
            r1 = 8
            r2 = 0
            if (r0 == 0) goto L_0x0072
            gk.i8 r0 = r5.f70598m
            com.tplink.design.card.TPConstraintCardView r0 = r0.f82622r
            r0.setVisibility(r2)
            gk.i8 r0 = r5.f70598m
            com.tplink.design.card.TPConstraintCardView r0 = r0.f82619o
            r0.setVisibility(r2)
            gk.i8 r0 = r5.f70598m
            android.widget.TextView r0 = r0.Z
            java.lang.String r3 = r5.f70600o
            java.lang.String r4 = "wan_type_ethernet"
            boolean r3 = r4.equals(r3)
            if (r3 == 0) goto L_0x002b
            r3 = 2131953435(0x7f13071b, float:1.954334E38)
            goto L_0x002e
        L_0x002b:
            r3 = 2131953426(0x7f130712, float:1.9543323E38)
        L_0x002e:
            r0.setText(r3)
            gk.i8 r0 = r5.f70598m
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f82621q
            r0.setVisibility(r2)
            gk.i8 r0 = r5.f70598m
            com.tplink.design.card.TPConstraintCardView r0 = r0.Y
            r0.setVisibility(r2)
            gk.i8 r0 = r5.f70598m
            com.tplink.design.card.TPConstraintCardView r0 = r0.Y
            com.tplink.tpm5.component.more.wan.view.v1 r3 = new com.tplink.tpm5.component.more.wan.view.v1
            r3.<init>(r5)
            r0.setOnClickListener(r3)
            gk.i8 r0 = r5.f70598m
            com.tplink.design.card.TPConstraintCardView r0 = r0.f82615k
            java.lang.String r3 = r5.f70600o
            boolean r3 = r4.equals(r3)
            if (r3 == 0) goto L_0x0061
            com.tplink.tpm5.component.more.wan.viewmodel.m0 r3 = r5.f70597l
            boolean r3 = r3.o()
            if (r3 == 0) goto L_0x0061
            r3 = r2
            goto L_0x0062
        L_0x0061:
            r3 = r1
        L_0x0062:
            r0.setVisibility(r3)
            gk.i8 r0 = r5.f70598m
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f82626v
            com.tplink.tpm5.component.more.wan.viewmodel.m0 r3 = r5.f70597l
            boolean r3 = r3.p()
            if (r3 == 0) goto L_0x00be
            goto L_0x00bc
        L_0x0072:
            gk.i8 r0 = r5.f70598m
            com.tplink.design.card.TPConstraintCardView r0 = r0.f82632y1
            r0.setVisibility(r2)
            gk.i8 r0 = r5.f70598m
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f82621q
            r0.setVisibility(r1)
            gk.i8 r0 = r5.f70598m
            com.tplink.design.card.TPConstraintCardView r0 = r0.f82605b1
            com.tplink.tpm5.component.more.wan.viewmodel.m0 r3 = r5.f70597l
            boolean r3 = r3.l0()
            if (r3 == 0) goto L_0x008e
            r3 = r1
            goto L_0x008f
        L_0x008e:
            r3 = r2
        L_0x008f:
            r0.setVisibility(r3)
            gk.i8 r0 = r5.f70598m
            com.tplink.design.card.TPConstraintCardView r0 = r0.f82605b1
            com.tplink.tpm5.component.more.wan.view.w1 r3 = new com.tplink.tpm5.component.more.wan.view.w1
            r3.<init>(r5)
            r0.setOnClickListener(r3)
            gk.i8 r0 = r5.f70598m
            com.tplink.design.card.TPConstraintCardView r0 = r0.f82615k
            com.tplink.tpm5.component.more.wan.viewmodel.m0 r3 = r5.f70597l
            boolean r3 = r3.o()
            if (r3 == 0) goto L_0x00ac
            r3 = r2
            goto L_0x00ad
        L_0x00ac:
            r3 = r1
        L_0x00ad:
            r0.setVisibility(r3)
            gk.i8 r0 = r5.f70598m
            com.tplink.design.list.TPTwoLineItemView r0 = r0.M
            com.tplink.tpm5.component.more.wan.viewmodel.m0 r3 = r5.f70597l
            boolean r3 = r3.p()
            if (r3 == 0) goto L_0x00be
        L_0x00bc:
            r3 = r2
            goto L_0x00bf
        L_0x00be:
            r3 = r1
        L_0x00bf:
            r0.setVisibility(r3)
            r5.M1()
            gk.i8 r0 = r5.f70598m
            com.tplink.design.list.TPSingleLineItemView r0 = r0.f82616l
            com.tplink.tpm5.component.more.wan.view.x1 r3 = new com.tplink.tpm5.component.more.wan.view.x1
            r3.<init>(r5)
            r0.setOnClickListener(r3)
            gk.i8 r0 = r5.f70598m
            com.tplink.design.card.TPConstraintCardView r0 = r0.Q
            com.tplink.tpm5.component.more.wan.viewmodel.m0 r3 = r5.f70597l
            boolean r3 = r3.k()
            if (r3 == 0) goto L_0x00de
            r1 = r2
        L_0x00de:
            r0.setVisibility(r1)
            com.tplink.tpm5.component.more.wan.viewmodel.m0 r0 = r5.f70597l
            boolean r0 = r0.t()
            if (r0 != 0) goto L_0x0122
            com.tplink.tpm5.component.more.wan.viewmodel.m0 r0 = r5.f70597l
            boolean r0 = r0.x()
            if (r0 == 0) goto L_0x00f2
            goto L_0x0122
        L_0x00f2:
            com.tplink.tpm5.component.more.wan.viewmodel.m0 r0 = r5.f70597l
            boolean r0 = r0.q()
            if (r0 == 0) goto L_0x0102
            gk.i8 r0 = r5.f70598m
            android.widget.TextView r0 = r0.X
            r1 = 2131954331(0x7f130a9b, float:1.9545158E38)
            goto L_0x0129
        L_0x0102:
            com.tplink.tpm5.component.more.wan.viewmodel.m0 r0 = r5.f70597l
            boolean r0 = r0.y()
            if (r0 == 0) goto L_0x0112
            gk.i8 r0 = r5.f70598m
            android.widget.TextView r0 = r0.X
            r1 = 2131961287(0x7f1325c7, float:1.9559267E38)
            goto L_0x0129
        L_0x0112:
            com.tplink.tpm5.component.more.wan.viewmodel.m0 r0 = r5.f70597l
            boolean r0 = r0.m()
            if (r0 == 0) goto L_0x012c
            gk.i8 r0 = r5.f70598m
            android.widget.TextView r0 = r0.X
            r1 = 2131961288(0x7f1325c8, float:1.9559269E38)
            goto L_0x0129
        L_0x0122:
            gk.i8 r0 = r5.f70598m
            android.widget.TextView r0 = r0.X
            r1 = 2131954361(0x7f130ab9, float:1.954522E38)
        L_0x0129:
            r0.setText(r1)
        L_0x012c:
            gk.i8 r0 = r5.f70598m
            com.tplink.design.card.TPConstraintCardView r0 = r0.Q
            com.tplink.tpm5.component.more.wan.view.y1 r1 = new com.tplink.tpm5.component.more.wan.view.y1
            r1.<init>(r5)
            r0.setOnClickListener(r1)
            r5.L1()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.wan.view.IPv6ConnectionHomeFragment.O1():void");
    }

    private void P1() {
        this.f70598m.f82614j.setStartIcon((int) R.drawable.svg_network_offline);
        this.f70598m.f82614j.setActionMode(0);
        this.f70598m.f82614j.setContentText((int) R.string.common_off);
        this.f70598m.f82612i.setVisibility(8);
        this.f70598m.f82612i.setOnClickListener(new h2(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String Q1() {
        CharSequence a10 = f.a(this.f70598m.X.getText(), this.f70598m.W.getText(), ", ");
        return a10 == null ? "" : a10.toString();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String R1() {
        return this.f70598m.f82613i1.getText().toString();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String S1() {
        return this.f70598m.Z.getText().toString();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T1(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (!z11) {
            return;
        }
        if (this.f70597l.m0()) {
            e1(this.f70598m.getRoot());
            this.f70598m.f82614j.getActionSwitch().toggle();
            this.f70598m.f82614j.F(false);
            this.f70598m.f82614j.getActionSwitch().setClickable(false);
            return;
        }
        this.f70597l.G0();
        this.f70597l.H0();
        this.f70597l.D0(z10);
        this.f70598m.f82614j.getActionSwitch().setVisibility(8);
        this.f70598m.f82614j.getActionLoading().setVisibility(0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U1(View view) {
        if (this.f70601p == null) {
            this.f70601p = new c();
        }
        if (!this.f70601p.b(d.b("com/tplink/tpm5/component/more/wan/view/IPv6ConnectionHomeFragment", "lambda$initView$6", new Object[]{view}))) {
            H1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V1(View view) {
        if (this.f70601p == null) {
            this.f70601p = new c();
        }
        if (!this.f70601p.b(d.b("com/tplink/tpm5/component/more/wan/view/IPv6ConnectionHomeFragment", "lambda$initView$7", new Object[]{view}))) {
            H1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W1(View view) {
        if (this.f70601p == null) {
            this.f70601p = new c();
        }
        if (!this.f70601p.b(d.b("com/tplink/tpm5/component/more/wan/view/IPv6ConnectionHomeFragment", "lambda$initView$8", new Object[]{view}))) {
            O0(FirewallRulesActivity.class);
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x005f  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0062  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ void X1(android.view.View r4) {
        /*
            r3 = this;
            sb.c r0 = r3.f70601p
            if (r0 != 0) goto L_0x000b
            sb.c r0 = new sb.c
            r0.<init>()
            r3.f70601p = r0
        L_0x000b:
            r0 = 1
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r1 = 0
            r0[r1] = r4
            java.lang.String r4 = "com/tplink/tpm5/component/more/wan/view/IPv6ConnectionHomeFragment"
            java.lang.String r1 = "lambda$initView$9"
            sb.d r4 = sb.d.b(r4, r1, r0)
            sb.c r0 = r3.f70601p
            boolean r4 = r0.b(r4)
            if (r4 == 0) goto L_0x0022
            return
        L_0x0022:
            com.tplink.tpm5.component.more.wan.viewmodel.m0 r4 = r3.f70597l
            boolean r4 = r4.x()
            if (r4 == 0) goto L_0x0030
            java.lang.Class<com.tplink.tpm5.component.more.internetbackup.view.InternetBackupModeActivity> r4 = com.tplink.tpm5.component.more.internetbackup.view.InternetBackupModeActivity.class
        L_0x002c:
            r3.O0(r4)
            goto L_0x0051
        L_0x0030:
            com.tplink.tpm5.component.more.wan.viewmodel.m0 r4 = r3.f70597l
            boolean r4 = r4.t()
            if (r4 == 0) goto L_0x003b
            java.lang.Class<com.tplink.tpm5.component.more.internetbackup.view.InternetBackupActivity> r4 = com.tplink.tpm5.component.more.internetbackup.view.InternetBackupActivity.class
            goto L_0x002c
        L_0x003b:
            com.tplink.tpm5.component.more.wan.viewmodel.m0 r4 = r3.f70597l
            boolean r4 = r4.q()
            if (r4 == 0) goto L_0x0046
            java.lang.Class<com.tplink.tpm5.component.more.hybridmesh.view.HybridMeshActivity> r4 = com.tplink.tpm5.component.more.hybridmesh.view.HybridMeshActivity.class
            goto L_0x002c
        L_0x0046:
            com.tplink.tpm5.component.more.wan.viewmodel.m0 r4 = r3.f70597l
            boolean r4 = r4.m()
            if (r4 == 0) goto L_0x0051
            java.lang.Class<com.tplink.tpm5.component.more.workingmode.view.BackupActivity> r4 = com.tplink.tpm5.component.more.workingmode.view.BackupActivity.class
            goto L_0x002c
        L_0x0051:
            sk.c r4 = sk.c.k()
            com.tplink.tpm5.component.analysis.bean.InternetBackupAnalysisBean r0 = new com.tplink.tpm5.component.analysis.bean.InternetBackupAnalysisBean
            com.tplink.tpm5.component.more.wan.viewmodel.m0 r1 = r3.f70597l
            boolean r1 = r1.l()
            if (r1 == 0) goto L_0x0062
            java.lang.String r1 = "internet_connection"
            goto L_0x0064
        L_0x0062:
            java.lang.String r1 = "internet_connection_v2"
        L_0x0064:
            r0.<init>((java.lang.String) r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "CategoryInternetBackup"
            java.lang.String r2 = "ActionClickEntrance"
            r4.v(r1, r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.wan.view.IPv6ConnectionHomeFragment.X1(android.view.View):void");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y1(View view) {
        if (this.f70601p == null) {
            this.f70601p = new c();
        }
        if (!this.f70601p.b(d.b("com/tplink/tpm5/component/more/wan/view/IPv6ConnectionHomeFragment", "lambda$initWanIspEnableCard$5", new Object[]{view}))) {
            I1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z1(Boolean bool) {
        K1(bool);
        this.f70597l.F0();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a2(Boolean bool) {
        if (bool != null && bool.booleanValue()) {
            e2();
        }
        this.f70597l.F0();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b2(Boolean bool) {
        p2(bool != null && bool.booleanValue());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c2(Boolean bool) {
        if (Boolean.TRUE.equals(bool)) {
            this.f70597l.X(CellularHomeFragment.f70504q.equals(this.f70600o));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d2(View view) {
        ExtensionsKt.w(requireActivity());
    }

    private void e2() {
        com.tplink.design.dialog.b.d();
        TPTwoLineItemView tPTwoLineItemView = this.f70598m.f82614j;
        tPTwoLineItemView.setActionChecked(!tPTwoLineItemView.I());
        i8 i8Var = this.f70598m;
        i8Var.f82630x1.setVisibility(i8Var.f82614j.I() ? 0 : 8);
    }

    private void f2() {
        this.f70597l.b0().j(getViewLifecycleOwner(), new s1(this));
        this.f70597l.h0().j(getViewLifecycleOwner(), new t1(this));
        this.f70597l.d0().j(getViewLifecycleOwner(), new u1(this));
    }

    private void g2() {
        m0 m0Var = this.f70597l;
        if (m0Var != null && !this.f70599n) {
            m0Var.F0();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x0097  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x009f  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x00ba  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0124  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x015b  */
    /* JADX WARNING: Removed duplicated region for block: B:35:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void h2(com.tplink.tpm5.component.more.wan.repository.bo.base.IPv6WanBean r7) {
        /*
            r6 = this;
            com.tplink.tpm5.component.more.wan.viewmodel.m0 r0 = r6.f70597l
            boolean r0 = r0.l()
            r1 = 2131953185(0x7f130621, float:1.9542834E38)
            if (r0 == 0) goto L_0x001d
            java.lang.String r0 = "wan_type_cellular"
            java.lang.String r2 = r6.f70600o
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L_0x001d
            gk.i8 r0 = r6.f70598m
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f82604b
            r0.setContentText((int) r1)
            goto L_0x0034
        L_0x001d:
            gk.i8 r0 = r6.f70598m
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f82604b
            android.content.Context r2 = r6.requireContext()
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r3 = r7.getWanConnectType()
            java.lang.String r2 = com.tplink.tpm5.component.more.wan.b.f(r2, r3)
            java.lang.String r2 = r6.G1(r2)
            r0.setContentText((java.lang.String) r2)
        L_0x0034:
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r0 = r7.getWanConnectType()
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r2 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.BRIDGE
            r3 = 0
            r4 = 8
            if (r0 != r2) goto L_0x0055
            gk.i8 r0 = r6.f70598m
            com.tplink.design.card.TPConstraintCardView r0 = r0.f82619o
            r0.setVisibility(r4)
            gk.i8 r0 = r6.f70598m
            androidx.constraintlayout.widget.Group r0 = r0.f82617m
            r0.setVisibility(r4)
        L_0x004d:
            gk.i8 r0 = r6.f70598m
            androidx.constraintlayout.widget.Group r0 = r0.f82607d
            r0.setVisibility(r4)
            goto L_0x007b
        L_0x0055:
            gk.i8 r0 = r6.f70598m
            com.tplink.design.card.TPConstraintCardView r0 = r0.f82619o
            r0.setVisibility(r3)
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r0 = r7.getWanConnectType()
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r2 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.IPV6TOIPV4
            if (r0 != r2) goto L_0x0073
            gk.i8 r0 = r6.f70598m
            androidx.constraintlayout.widget.Group r0 = r0.f82617m
            r0.setVisibility(r4)
            gk.i8 r0 = r6.f70598m
            androidx.constraintlayout.widget.Group r0 = r0.f82607d
            r0.setVisibility(r3)
            goto L_0x007b
        L_0x0073:
            gk.i8 r0 = r6.f70598m
            androidx.constraintlayout.widget.Group r0 = r0.f82617m
            r0.setVisibility(r3)
            goto L_0x004d
        L_0x007b:
            com.tplink.tpm5.component.more.wan.repository.bo.base.IPInfoBean r0 = r7.getIpInfoBean()
            com.tplink.tpm5.component.more.wan.viewmodel.m0 r2 = r6.f70597l
            boolean r2 = r2.B()
            if (r2 == 0) goto L_0x008f
            com.tplink.tpm5.component.more.wan.repository.bo.EnumIPv6AddressType r2 = com.tplink.tpm5.component.more.wan.repository.bo.EnumIPv6AddressType.NON_ADDRESS
            com.tplink.tpm5.component.more.wan.repository.bo.EnumIPv6AddressType r5 = r7.getAddressType()
            if (r2 == r5) goto L_0x0097
        L_0x008f:
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r2 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.IPV6TOIPV4
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r5 = r7.getWanConnectType()
            if (r2 != r5) goto L_0x009f
        L_0x0097:
            gk.i8 r2 = r6.f70598m
            com.tplink.design.list.TPTwoLineItemView r2 = r2.f82624t
        L_0x009b:
            r2.setVisibility(r4)
            goto L_0x00ad
        L_0x009f:
            gk.i8 r2 = r6.f70598m
            com.tplink.design.list.TPTwoLineItemView r2 = r2.f82624t
            if (r0 == 0) goto L_0x009b
            java.lang.String r5 = r0.getIp()
            if (r5 == 0) goto L_0x009b
            r4 = r3
            goto L_0x009b
        L_0x00ad:
            gk.i8 r2 = r6.f70598m
            com.tplink.design.list.TPTwoLineItemView r2 = r2.f82624t
            android.widget.TextView r2 = r2.getContent()
            r2.setSingleLine(r3)
            if (r0 == 0) goto L_0x0124
            gk.i8 r1 = r6.f70598m
            com.tplink.design.list.TPTwoLineItemView r1 = r1.f82624t
            java.lang.String r2 = r0.getIp()
            java.lang.String r2 = r6.G1(r2)
            r1.setContentText((java.lang.String) r2)
            gk.i8 r1 = r6.f70598m
            com.tplink.design.list.TPTwoLineItemView r1 = r1.f82623s
            java.lang.String r2 = r0.getPrimaryDNS()
            java.lang.String r2 = r6.G1(r2)
            r1.setContentText((java.lang.String) r2)
            gk.i8 r1 = r6.f70598m
            com.tplink.design.list.TPTwoLineItemView r1 = r1.f82625u
            java.lang.String r2 = r0.getSecondaryDNS()
            java.lang.String r2 = r6.G1(r2)
            r1.setContentText((java.lang.String) r2)
            gk.i8 r1 = r6.f70598m
            com.tplink.design.list.TPTwoLineItemView r1 = r1.f82608e
            java.lang.String r2 = r0.getIp()
            java.lang.String r2 = r6.G1(r2)
            r1.setContentText((java.lang.String) r2)
            gk.i8 r1 = r6.f70598m
            com.tplink.design.list.TPTwoLineItemView r1 = r1.f82609f
            java.lang.String r2 = r0.getMask()
            java.lang.String r2 = r6.G1(r2)
            r1.setContentText((java.lang.String) r2)
            gk.i8 r1 = r6.f70598m
            com.tplink.design.list.TPTwoLineItemView r1 = r1.f82606c
            java.lang.String r2 = r0.getGateway()
            java.lang.String r2 = r6.G1(r2)
            r1.setContentText((java.lang.String) r2)
            gk.i8 r1 = r6.f70598m
            com.tplink.design.list.TPTwoLineItemView r1 = r1.f82610g
            java.lang.String r0 = r0.getTunnelAddress()
            java.lang.String r0 = r6.G1(r0)
            r1.setContentText((java.lang.String) r0)
            goto L_0x0155
        L_0x0124:
            gk.i8 r0 = r6.f70598m
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f82624t
            r0.setContentText((int) r1)
            gk.i8 r0 = r6.f70598m
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f82623s
            r0.setContentText((int) r1)
            gk.i8 r0 = r6.f70598m
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f82625u
            r0.setContentText((int) r1)
            gk.i8 r0 = r6.f70598m
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f82608e
            r0.setContentText((int) r1)
            gk.i8 r0 = r6.f70598m
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f82609f
            r0.setContentText((int) r1)
            gk.i8 r0 = r6.f70598m
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f82606c
            r0.setContentText((int) r1)
            gk.i8 r0 = r6.f70598m
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f82610g
            r0.setContentText((int) r1)
        L_0x0155:
            java.lang.Long r0 = r7.getSessionUpTime()
            if (r0 == 0) goto L_0x0176
            gk.i8 r0 = r6.f70598m
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f82621q
            android.content.Context r1 = r6.requireContext()
            java.lang.Long r7 = r7.getSessionUpTime()
            long r2 = r7.longValue()
            java.lang.String r7 = jk.a.E(r1, r2)
            java.lang.String r7 = r6.G1(r7)
            r0.setContentText((java.lang.String) r7)
        L_0x0176:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.wan.view.IPv6ConnectionHomeFragment.h2(com.tplink.tpm5.component.more.wan.repository.bo.base.IPv6WanBean):void");
    }

    private void i2(boolean z10) {
        int i10 = 8;
        this.f70598m.f82612i.setVisibility(CellularHomeFragment.f70504q.equals(this.f70600o) ? 0 : 8);
        if (CellularHomeFragment.f70504q.equals(this.f70600o)) {
            o2(z10);
            TPConstraintCardView tPConstraintCardView = this.f70598m.Y;
            if (z10) {
                i10 = 0;
            }
            tPConstraintCardView.setVisibility(i10);
            return;
        }
        this.f70598m.f82630x1.setVisibility(0);
        this.f70598m.Y.setVisibility(0);
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x007a  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0082  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x00a1  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0107  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void j2(com.tplink.tpm5.component.more.wan.repository.bo.base.IPv6WanBean r6) {
        /*
            r5 = this;
            gk.i8 r0 = r5.f70598m
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f82629x
            android.content.Context r1 = r5.requireContext()
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r2 = r6.getWanConnectType()
            java.lang.String r1 = com.tplink.tpm5.component.more.wan.b.f(r1, r2)
            java.lang.String r1 = r5.G1(r1)
            r0.setContentText((java.lang.String) r1)
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r0 = r6.getWanConnectType()
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r1 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.BRIDGE
            r2 = 0
            r3 = 8
            if (r0 != r1) goto L_0x003f
            gk.i8 r0 = r5.f70598m
            android.widget.TextView r0 = r0.G
            r0.setVisibility(r3)
            gk.i8 r0 = r5.f70598m
            com.tplink.design.card.TPConstraintCardView r0 = r0.F
            r0.setVisibility(r3)
            gk.i8 r0 = r5.f70598m
            androidx.constraintlayout.widget.Group r0 = r0.D
            r0.setVisibility(r3)
        L_0x0037:
            gk.i8 r0 = r5.f70598m
            androidx.constraintlayout.widget.Group r0 = r0.f82633z
            r0.setVisibility(r3)
            goto L_0x005e
        L_0x003f:
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r0 = r6.getWanConnectType()
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r1 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.IPV6TOIPV4
            if (r0 != r1) goto L_0x0056
            gk.i8 r0 = r5.f70598m
            androidx.constraintlayout.widget.Group r0 = r0.D
            r0.setVisibility(r3)
            gk.i8 r0 = r5.f70598m
            androidx.constraintlayout.widget.Group r0 = r0.f82633z
            r0.setVisibility(r2)
            goto L_0x005e
        L_0x0056:
            gk.i8 r0 = r5.f70598m
            androidx.constraintlayout.widget.Group r0 = r0.D
            r0.setVisibility(r2)
            goto L_0x0037
        L_0x005e:
            com.tplink.tpm5.component.more.wan.repository.bo.base.IPInfoBean r0 = r6.getIpInfoBean()
            com.tplink.tpm5.component.more.wan.viewmodel.m0 r1 = r5.f70597l
            boolean r1 = r1.B()
            if (r1 == 0) goto L_0x0072
            com.tplink.tpm5.component.more.wan.repository.bo.EnumIPv6AddressType r1 = com.tplink.tpm5.component.more.wan.repository.bo.EnumIPv6AddressType.NON_ADDRESS
            com.tplink.tpm5.component.more.wan.repository.bo.EnumIPv6AddressType r4 = r6.getAddressType()
            if (r1 == r4) goto L_0x007a
        L_0x0072:
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r1 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.IPV6TOIPV4
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r6 = r6.getWanConnectType()
            if (r1 != r6) goto L_0x0082
        L_0x007a:
            gk.i8 r6 = r5.f70598m
            com.tplink.design.list.TPTwoLineItemView r6 = r6.K
        L_0x007e:
            r6.setVisibility(r3)
            goto L_0x0090
        L_0x0082:
            gk.i8 r6 = r5.f70598m
            com.tplink.design.list.TPTwoLineItemView r6 = r6.K
            if (r0 == 0) goto L_0x007e
            java.lang.String r1 = r0.getIp()
            if (r1 == 0) goto L_0x007e
            r3 = r2
            goto L_0x007e
        L_0x0090:
            gk.i8 r6 = r5.f70598m
            com.tplink.design.list.TPTwoLineItemView r6 = r6.K
            android.widget.TextView r6 = r6.getContent()
            r6.setSingleLine(r2)
            gk.i8 r6 = r5.f70598m
            com.tplink.design.list.TPTwoLineItemView r6 = r6.K
            if (r0 == 0) goto L_0x0107
            java.lang.String r1 = r0.getIp()
            java.lang.String r1 = r5.G1(r1)
            r6.setContentText((java.lang.String) r1)
            gk.i8 r6 = r5.f70598m
            com.tplink.design.list.TPTwoLineItemView r6 = r6.J
            java.lang.String r1 = r0.getPrimaryDNS()
            java.lang.String r1 = r5.G1(r1)
            r6.setContentText((java.lang.String) r1)
            gk.i8 r6 = r5.f70598m
            com.tplink.design.list.TPTwoLineItemView r6 = r6.L
            java.lang.String r1 = r0.getSecondaryDNS()
            java.lang.String r1 = r5.G1(r1)
            r6.setContentText((java.lang.String) r1)
            gk.i8 r6 = r5.f70598m
            com.tplink.design.list.TPTwoLineItemView r6 = r6.A
            java.lang.String r1 = r0.getIp()
            java.lang.String r1 = r5.G1(r1)
            r6.setContentText((java.lang.String) r1)
            gk.i8 r6 = r5.f70598m
            com.tplink.design.list.TPTwoLineItemView r6 = r6.B
            java.lang.String r1 = r0.getMask()
            java.lang.String r1 = r5.G1(r1)
            r6.setContentText((java.lang.String) r1)
            gk.i8 r6 = r5.f70598m
            com.tplink.design.list.TPTwoLineItemView r6 = r6.f82631y
            java.lang.String r1 = r0.getGateway()
            java.lang.String r1 = r5.G1(r1)
            r6.setContentText((java.lang.String) r1)
            gk.i8 r6 = r5.f70598m
            com.tplink.design.list.TPTwoLineItemView r6 = r6.C
            java.lang.String r0 = r0.getTunnelAddress()
            java.lang.String r0 = r5.G1(r0)
            r6.setContentText((java.lang.String) r0)
            goto L_0x0137
        L_0x0107:
            r0 = 2131953185(0x7f130621, float:1.9542834E38)
            r6.setContentText((int) r0)
            gk.i8 r6 = r5.f70598m
            com.tplink.design.list.TPTwoLineItemView r6 = r6.J
            r6.setContentText((int) r0)
            gk.i8 r6 = r5.f70598m
            com.tplink.design.list.TPTwoLineItemView r6 = r6.L
            r6.setContentText((int) r0)
            gk.i8 r6 = r5.f70598m
            com.tplink.design.list.TPTwoLineItemView r6 = r6.A
            r6.setContentText((int) r0)
            gk.i8 r6 = r5.f70598m
            com.tplink.design.list.TPTwoLineItemView r6 = r6.B
            r6.setContentText((int) r0)
            gk.i8 r6 = r5.f70598m
            com.tplink.design.list.TPTwoLineItemView r6 = r6.f82631y
            r6.setContentText((int) r0)
            gk.i8 r6 = r5.f70598m
            com.tplink.design.list.TPTwoLineItemView r6 = r6.C
            r6.setContentText((int) r0)
        L_0x0137:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.wan.view.IPv6ConnectionHomeFragment.j2(com.tplink.tpm5.component.more.wan.repository.bo.base.IPv6WanBean):void");
    }

    private void k2(boolean z10) {
        if (this.f70597l.l()) {
            i2(z10);
        } else {
            q2(z10);
        }
    }

    /* access modifiers changed from: private */
    public void l2(IPv6InfoBean iPv6InfoBean) {
        WanIspResult i02;
        TPTwoLineItemView tPTwoLineItemView;
        if (iPv6InfoBean != null) {
            k2(iPv6InfoBean.isEnable());
            if (iPv6InfoBean.getIPv6WanBean() != null) {
                m2(iPv6InfoBean.getIPv6WanBean());
            }
            if (iPv6InfoBean.getIPv6LanBean() != null) {
                if (this.f70597l.l()) {
                    this.f70598m.f82620p.setContentText(G1(iPv6InfoBean.getIPv6LanBean().getIp()));
                    this.f70598m.f82620p.getContent().setSingleLine(false);
                    tPTwoLineItemView = this.f70598m.f82618n;
                } else {
                    this.f70598m.H.setContentText(G1(iPv6InfoBean.getIPv6LanBean().getIp()));
                    this.f70598m.H.getContent().setSingleLine(false);
                    tPTwoLineItemView = this.f70598m.E;
                }
                tPTwoLineItemView.setContentText(G1(iPv6InfoBean.getIPv6LanBean().getPrefix()));
            }
        }
        if (this.f70597l.p() && (i02 = this.f70597l.i0()) != null && i02.getIsp() != null) {
            String string = "custom".equals(i02.getIsp().getType()) ? getString(R.string.location_custom) : i02.getIsp().getName();
            this.f70598m.f82626v.setContentText(G1(string));
            this.f70598m.M.setContentText(G1(string));
        }
    }

    private void m2(IPv6WanBean iPv6WanBean) {
        if (this.f70597l.l()) {
            h2(iPv6WanBean);
        } else {
            j2(iPv6WanBean);
        }
    }

    /* access modifiers changed from: private */
    public void n2(Boolean bool) {
        this.f70598m.P.getActionLoading().setVisibility(8);
        this.f70598m.f82614j.setEnabled(true);
        this.f70599n = false;
        this.f70597l.F0();
    }

    private void o2(boolean z10) {
        this.f70598m.f82614j.setActionChecked(z10);
        this.f70598m.f82630x1.setVisibility(z10 ? 0 : 8);
        this.f70598m.f82614j.getActionSwitch().setVisibility(0);
        this.f70598m.f82614j.getActionLoading().setVisibility(8);
    }

    /* JADX WARNING: Removed duplicated region for block: B:23:0x00c2  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00ee  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void p2(boolean r12) {
        /*
            r11 = this;
            com.tplink.tpm5.component.more.wan.viewmodel.m0 r0 = r11.f70597l
            boolean r0 = r0.m0()
            r1 = 0
            r2 = 8
            if (r0 == 0) goto L_0x001f
            gk.i8 r0 = r11.f70598m
            gk.ek r0 = r0.V1
            android.widget.TextView r0 = r0.getRoot()
            r0.setVisibility(r1)
        L_0x0016:
            gk.i8 r0 = r11.f70598m
            android.widget.TextView r0 = r0.f82611h
            r0.setVisibility(r2)
            goto L_0x00c0
        L_0x001f:
            boolean r0 = r11.f70599n
            if (r0 != 0) goto L_0x00c0
            com.tplink.tpm5.component.more.wan.viewmodel.m0 r0 = r11.f70597l
            boolean r0 = r0.w()
            if (r0 == 0) goto L_0x0066
            com.tplink.tpm5.util.spannable.d r3 = com.tplink.tpm5.util.spannable.d.H()
            android.content.Context r4 = r11.requireContext()
            r5 = 2131951946(0x7f13014a, float:1.954032E38)
            r0 = 2131953347(0x7f1306c3, float:1.9543162E38)
            java.lang.String r6 = r11.getString(r0)
            r7 = 1
            int r8 = nk.b.t(r11)
            int r9 = nk.b.w(r11)
            com.tplink.tpm5.component.more.wan.view.g2 r10 = new com.tplink.tpm5.component.more.wan.view.g2
            r10.<init>(r11)
            android.text.SpannableString r0 = r3.p(r4, r5, r6, r7, r8, r9, r10)
            gk.i8 r3 = r11.f70598m
            android.widget.TextView r3 = r3.f82611h
            r3.setText(r0)
            gk.i8 r0 = r11.f70598m
            android.widget.TextView r0 = r0.f82611h
            com.tplink.tpm5.util.spannable.d r3 = com.tplink.tpm5.util.spannable.d.H()
            android.text.method.LinkMovementMethod r3 = r3.I()
            r0.setMovementMethod(r3)
            goto L_0x0080
        L_0x0066:
            com.tplink.tpm5.component.more.wan.viewmodel.m0 r0 = r11.f70597l
            boolean r0 = r0.z()
            if (r0 == 0) goto L_0x0076
            gk.i8 r0 = r11.f70598m
            android.widget.TextView r0 = r0.f82611h
            r3 = 2131954364(0x7f130abc, float:1.9545225E38)
            goto L_0x007d
        L_0x0076:
            gk.i8 r0 = r11.f70598m
            android.widget.TextView r0 = r0.f82611h
            r3 = 2131954368(0x7f130ac0, float:1.9545233E38)
        L_0x007d:
            r0.setText(r3)
        L_0x0080:
            com.tplink.tpm5.component.more.wan.viewmodel.m0 r0 = r11.f70597l
            boolean r0 = r0.s()
            if (r0 == 0) goto L_0x009f
            gk.i8 r0 = r11.f70598m
            com.tplink.design.card.TPConstraintCardView r0 = r0.f82622r
            r0.setEnabled(r1)
            gk.i8 r0 = r11.f70598m
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f82614j
            r0.setEnabled(r1)
            gk.i8 r0 = r11.f70598m
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f82614j
            r0.setClickable(r1)
            goto L_0x0016
        L_0x009f:
            gk.i8 r0 = r11.f70598m
            com.tplink.design.card.TPConstraintCardView r0 = r0.f82622r
            r0.setEnabled(r12)
            gk.i8 r0 = r11.f70598m
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f82614j
            r0.setEnabled(r12)
            gk.i8 r0 = r11.f70598m
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f82614j
            r0.setClickable(r12)
            gk.i8 r0 = r11.f70598m
            android.widget.TextView r0 = r0.f82611h
            if (r12 == 0) goto L_0x00bc
            r3 = r2
            goto L_0x00bd
        L_0x00bc:
            r3 = r1
        L_0x00bd:
            r0.setVisibility(r3)
        L_0x00c0:
            if (r12 == 0) goto L_0x00ee
            gk.i8 r12 = r11.f70598m
            com.tplink.design.card.TPConstraintCardView r12 = r12.Y
            com.tplink.tpm5.component.more.wan.viewmodel.m0 r0 = r11.f70597l
            boolean r0 = r0.l()
            if (r0 == 0) goto L_0x00d0
            r0 = r1
            goto L_0x00d1
        L_0x00d0:
            r0 = r2
        L_0x00d1:
            r12.setVisibility(r0)
            com.tplink.tpm5.component.more.wan.viewmodel.m0 r12 = r11.f70597l
            boolean r12 = r12.l()
            if (r12 == 0) goto L_0x00dd
            goto L_0x00f5
        L_0x00dd:
            gk.i8 r12 = r11.f70598m
            com.tplink.design.card.TPConstraintCardView r12 = r12.f82605b1
            com.tplink.tpm5.component.more.wan.viewmodel.m0 r0 = r11.f70597l
            boolean r0 = r0.l0()
            if (r0 == 0) goto L_0x00ea
            r1 = r2
        L_0x00ea:
            r12.setVisibility(r1)
            goto L_0x00fc
        L_0x00ee:
            gk.i8 r12 = r11.f70598m
            com.tplink.design.card.TPConstraintCardView r12 = r12.Y
            r12.setVisibility(r2)
        L_0x00f5:
            gk.i8 r12 = r11.f70598m
            com.tplink.design.card.TPConstraintCardView r12 = r12.f82605b1
            r12.setVisibility(r2)
        L_0x00fc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.wan.view.IPv6ConnectionHomeFragment.p2(boolean):void");
    }

    private void q2(boolean z10) {
        this.f70598m.f82612i.setVisibility(8);
        this.f70598m.f82630x1.setVisibility(0);
        if (z10) {
            this.f70598m.I.setVisibility(0);
            this.f70598m.G.setVisibility(0);
            this.f70598m.F.setVisibility(0);
            this.f70598m.f82627v1.setVisibility(8);
            return;
        }
        this.f70598m.I.setVisibility(8);
        this.f70598m.G.setVisibility(8);
        this.f70598m.F.setVisibility(8);
        this.f70598m.f82627v1.setVisibility(0);
        this.f70598m.f82627v1.setTitleText(String.format(a.f31077a, new Object[]{getString(R.string.advanced_ipv6), getString(R.string.common_disabled)}));
        this.f70598m.f82627v1.setStartIcon((int) R.drawable.shape_circle_network_disable);
    }

    /* access modifiers changed from: protected */
    /* renamed from: F1 */
    public i8 q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f70598m = i8.d(layoutInflater, viewGroup, false);
        this.f70597l = (m0) new w0((a1) requireParentFragment(), (w0.b) new i(requireParentFragment())).a(m0.class);
        if (getArguments() != null && getArguments().containsKey(CellularHomeFragment.f70503p)) {
            this.f70600o = getArguments().getString(CellularHomeFragment.f70503p);
        }
        O1();
        return this.f70598m;
    }

    /* access modifiers changed from: protected */
    public void f1() {
        super.f1();
        m0 m0Var = this.f70597l;
        if (m0Var != null) {
            m0Var.G0();
            this.f70597l.H0();
        }
    }

    /* access modifiers changed from: protected */
    public void g1() {
        super.g1();
        if (this.f70597l.p()) {
            this.f70597l.j0();
        } else if (!this.f70597l.l()) {
            g2();
        }
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        this.f70597l.j().j(getViewLifecycleOwner(), new c2(this));
        this.f70597l.g0().j(getViewLifecycleOwner(), new d2(this));
        if (!this.f70597l.p()) {
            f2();
        }
        if (this.f70597l.l()) {
            this.f70597l.Y().j(getViewLifecycleOwner(), new e2(this));
        }
        this.f70597l.f0().j(getViewLifecycleOwner(), new f2(this));
    }
}
