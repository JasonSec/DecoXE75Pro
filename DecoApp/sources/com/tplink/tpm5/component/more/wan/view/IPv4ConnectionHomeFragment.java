package com.tplink.tpm5.component.more.wan.view;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.extentions.f;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseFragment;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.cpe.view.InternetSettingActivity;
import com.tplink.tpm5.component.more.wan.repository.bo.base.IPv4WanBean;
import com.tplink.tpm5.component.more.wan.viewmodel.v;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import gk.h8;
import nk.b;
import sb.c;
import sb.d;

public class IPv4ConnectionHomeFragment extends BaseFragment<h8> {

    /* renamed from: l  reason: collision with root package name */
    private v f70566l;

    /* renamed from: m  reason: collision with root package name */
    private h8 f70567m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f70568n = false;

    /* renamed from: o  reason: collision with root package name */
    private String f70569o = null;

    /* renamed from: p  reason: collision with root package name */
    private c f70570p;

    private String D1(String str) {
        return TextUtils.isEmpty(str) ? getString(R.string.common_no_info) : str;
    }

    private void E1() {
        if (!this.f70566l.l() || !CellularHomeFragment.f70505r.equals(this.f70569o)) {
            this.f70566l.l0();
        } else {
            startActivity(new Intent(requireActivity(), InternetSettingActivity.class));
        }
    }

    /* access modifiers changed from: private */
    public void F1(IPv4WanBean iPv4WanBean) {
        if (iPv4WanBean != null) {
            W1(iPv4WanBean);
            if (this.f70566l.l()) {
                this.f70567m.F.getActionLoading().setVisibility(0);
            }
            this.f70568n = true;
            this.f70566l.c0();
        }
    }

    /* access modifiers changed from: private */
    public void G1(Boolean bool) {
        if (bool == null || !bool.booleanValue()) {
            this.f70567m.f82361h.getActionLoading().setVisibility(8);
            this.f70567m.f82361h.getActionSwitch().setVisibility(0);
            b.D(getString(R.string.common_save_failed), getView());
            return;
        }
        this.f70567m.f82361h.getActionLoading().setVisibility(8);
        this.f70567m.f82361h.getActionSwitch().setVisibility(0);
    }

    private void H1() {
        g.g(this.f70567m.G).g().r(new p0(this));
        g.g(this.f70567m.M).g().r(new q0(this));
        g.g(this.f70567m.K).g().r(new r0(this));
        g.g(this.f70567m.F).m(true);
    }

    private void I1() {
        int i10;
        TextView textView;
        int i11 = 8;
        if (this.f70566l.l()) {
            this.f70567m.f82363j.setVisibility(0);
            boolean equals = CellularHomeFragment.f70504q.equals(this.f70569o);
            this.f70567m.L.setText(equals ? R.string.cpe_ethernet_wan_setting_title : R.string.cpe_cellular_wan_setting_title);
            this.f70567m.K.setVisibility(0);
            this.f70567m.K.setOnClickListener(new l0(this));
            this.f70567m.f82360g.setVisibility(equals ? 0 : 8);
            this.f70567m.f82371r.setVisibility(this.f70566l.p() ? 0 : 8);
        } else {
            this.f70567m.Q.setVisibility(0);
            this.f70567m.f82360g.setVisibility(0);
            this.f70567m.E.setVisibility(this.f70566l.p() ? 0 : 8);
            this.f70567m.M.setVisibility(this.f70566l.m0() ? 8 : 0);
            this.f70567m.M.setOnClickListener(new m0(this));
        }
        this.f70567m.f82361h.setActionCheckedChangeListener(new n0(this));
        TPConstraintCardView tPConstraintCardView = this.f70567m.G;
        if (this.f70566l.k()) {
            i11 = 0;
        }
        tPConstraintCardView.setVisibility(i11);
        if (this.f70566l.t() || this.f70566l.x()) {
            textView = this.f70567m.J;
            i10 = R.string.internet_backup_title;
        } else if (this.f70566l.q()) {
            textView = this.f70567m.J;
            i10 = R.string.internet_backup_hybrid_backup_title;
        } else if (this.f70566l.y()) {
            textView = this.f70567m.J;
            i10 = R.string.working_mode_backup_5g;
        } else {
            if (this.f70566l.m()) {
                textView = this.f70567m.J;
                i10 = R.string.working_mode_backup_lte;
            }
            this.f70567m.G.setOnClickListener(new o0(this));
            H1();
        }
        textView.setText(i10);
        this.f70567m.G.setOnClickListener(new o0(this));
        H1();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String J1() {
        CharSequence a10 = f.a(this.f70567m.J.getText(), this.f70567m.I.getText(), ", ");
        return a10 == null ? "" : a10.toString();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String K1() {
        return this.f70567m.P.getText().toString();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String L1() {
        return this.f70567m.L.getText().toString();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M1(View view) {
        if (this.f70570p == null) {
            this.f70570p = new c();
        }
        if (!this.f70570p.b(d.b("com/tplink/tpm5/component/more/wan/view/IPv4ConnectionHomeFragment", "lambda$initView$2", new Object[]{view}))) {
            E1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N1(View view) {
        if (this.f70570p == null) {
            this.f70570p = new c();
        }
        if (!this.f70570p.b(d.b("com/tplink/tpm5/component/more/wan/view/IPv4ConnectionHomeFragment", "lambda$initView$3", new Object[]{view}))) {
            E1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O1(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (!z11) {
            return;
        }
        if (this.f70566l.n0()) {
            e1(this.f70567m.getRoot());
            this.f70567m.f82361h.getActionSwitch().toggle();
            this.f70567m.f82361h.F(false);
            this.f70567m.f82361h.getActionSwitch().setClickable(false);
            return;
        }
        T1(z10);
        this.f70567m.f82361h.getActionLoading().setVisibility(0);
        this.f70567m.f82361h.getActionSwitch().setVisibility(8);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x005f  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0062  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ void P1(android.view.View r4) {
        /*
            r3 = this;
            sb.c r0 = r3.f70570p
            if (r0 != 0) goto L_0x000b
            sb.c r0 = new sb.c
            r0.<init>()
            r3.f70570p = r0
        L_0x000b:
            r0 = 1
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r1 = 0
            r0[r1] = r4
            java.lang.String r4 = "com/tplink/tpm5/component/more/wan/view/IPv4ConnectionHomeFragment"
            java.lang.String r1 = "lambda$initView$5"
            sb.d r4 = sb.d.b(r4, r1, r0)
            sb.c r0 = r3.f70570p
            boolean r4 = r0.b(r4)
            if (r4 == 0) goto L_0x0022
            return
        L_0x0022:
            com.tplink.tpm5.component.more.wan.viewmodel.v r4 = r3.f70566l
            boolean r4 = r4.x()
            if (r4 == 0) goto L_0x0030
            java.lang.Class<com.tplink.tpm5.component.more.internetbackup.view.InternetBackupModeActivity> r4 = com.tplink.tpm5.component.more.internetbackup.view.InternetBackupModeActivity.class
        L_0x002c:
            r3.O0(r4)
            goto L_0x0051
        L_0x0030:
            com.tplink.tpm5.component.more.wan.viewmodel.v r4 = r3.f70566l
            boolean r4 = r4.t()
            if (r4 == 0) goto L_0x003b
            java.lang.Class<com.tplink.tpm5.component.more.internetbackup.view.InternetBackupActivity> r4 = com.tplink.tpm5.component.more.internetbackup.view.InternetBackupActivity.class
            goto L_0x002c
        L_0x003b:
            com.tplink.tpm5.component.more.wan.viewmodel.v r4 = r3.f70566l
            boolean r4 = r4.q()
            if (r4 == 0) goto L_0x0046
            java.lang.Class<com.tplink.tpm5.component.more.hybridmesh.view.HybridMeshActivity> r4 = com.tplink.tpm5.component.more.hybridmesh.view.HybridMeshActivity.class
            goto L_0x002c
        L_0x0046:
            com.tplink.tpm5.component.more.wan.viewmodel.v r4 = r3.f70566l
            boolean r4 = r4.m()
            if (r4 == 0) goto L_0x0051
            java.lang.Class<com.tplink.tpm5.component.more.workingmode.view.BackupActivity> r4 = com.tplink.tpm5.component.more.workingmode.view.BackupActivity.class
            goto L_0x002c
        L_0x0051:
            sk.c r4 = sk.c.k()
            com.tplink.tpm5.component.analysis.bean.InternetBackupAnalysisBean r0 = new com.tplink.tpm5.component.analysis.bean.InternetBackupAnalysisBean
            com.tplink.tpm5.component.more.wan.viewmodel.v r1 = r3.f70566l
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
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.wan.view.IPv4ConnectionHomeFragment.P1(android.view.View):void");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q1(Boolean bool) {
        a2(bool != null && bool.booleanValue());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R1(Boolean bool) {
        if (Boolean.TRUE.equals(bool)) {
            this.f70566l.Z(CellularHomeFragment.f70504q.equals(this.f70569o));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S1(View view) {
        ExtensionsKt.w(requireActivity());
    }

    private void T1(boolean z10) {
        this.f70566l.G0(z10);
    }

    private void U1() {
        v vVar = this.f70566l;
        if (vVar != null && !this.f70568n) {
            vVar.I0();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:25:0x0102  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x010a  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x013a  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x0142  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x015b  */
    /* JADX WARNING: Removed duplicated region for block: B:42:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void V1(com.tplink.tpm5.component.more.wan.repository.bo.base.IPv4WanBean r9) {
        /*
            r8 = this;
            if (r9 != 0) goto L_0x0003
            return
        L_0x0003:
            gk.h8 r0 = r8.f70567m
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f82355b
            android.content.Context r1 = r8.requireContext()
            com.tplink.tpm5.component.more.wan.viewmodel.v r2 = r8.f70566l
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r3 = r9.getWanConnectType()
            java.lang.String r4 = r9.getAftrType()
            java.lang.String r5 = r9.getDsliteType()
            java.lang.Integer r6 = r9.getCarrier()
            com.tplink.tpm5.component.more.wan.viewmodel.v r7 = r8.f70566l
            java.lang.String r7 = r7.i()
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r2 = r2.g(r3, r4, r5, r6, r7)
            java.lang.String r1 = com.tplink.tpm5.component.more.wan.b.f(r1, r2)
            r0.setContentText((java.lang.String) r1)
            com.tplink.tpm5.component.more.wan.repository.bo.base.IPInfoBean r0 = r9.getIpInfoBean()
            if (r0 == 0) goto L_0x0093
            gk.h8 r0 = r8.f70567m
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f82359f
            com.tplink.tpm5.component.more.wan.repository.bo.base.IPInfoBean r1 = r9.getIpInfoBean()
            java.lang.String r1 = r1.getIp()
            java.lang.String r1 = r8.D1(r1)
            r0.setContentText((java.lang.String) r1)
            gk.h8 r0 = r8.f70567m
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f82365l
            com.tplink.tpm5.component.more.wan.repository.bo.base.IPInfoBean r1 = r9.getIpInfoBean()
            java.lang.String r1 = r1.getMask()
            java.lang.String r1 = r8.D1(r1)
            r0.setContentText((java.lang.String) r1)
            gk.h8 r0 = r8.f70567m
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f82356c
            com.tplink.tpm5.component.more.wan.repository.bo.base.IPInfoBean r1 = r9.getIpInfoBean()
            java.lang.String r1 = r1.getGateway()
            java.lang.String r1 = r8.D1(r1)
            r0.setContentText((java.lang.String) r1)
            gk.h8 r0 = r8.f70567m
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f82358e
            com.tplink.tpm5.component.more.wan.repository.bo.base.IPInfoBean r1 = r9.getIpInfoBean()
            java.lang.String r1 = r1.getPrimaryDNS()
            java.lang.String r1 = r8.D1(r1)
            r0.setContentText((java.lang.String) r1)
            gk.h8 r0 = r8.f70567m
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f82362i
            com.tplink.tpm5.component.more.wan.repository.bo.base.IPInfoBean r1 = r9.getIpInfoBean()
            java.lang.String r1 = r1.getSecondaryDNS()
            java.lang.String r1 = r8.D1(r1)
            r0.setContentText((java.lang.String) r1)
        L_0x0093:
            java.lang.Boolean r0 = r9.getEnablePing()
            r1 = 8
            r2 = 0
            if (r0 != 0) goto L_0x00a4
            gk.h8 r0 = r8.f70567m
            com.tplink.design.card.TPConstraintCardView r0 = r0.f82360g
            r0.setVisibility(r1)
            goto L_0x00ba
        L_0x00a4:
            gk.h8 r0 = r8.f70567m
            com.tplink.design.card.TPConstraintCardView r0 = r0.f82360g
            r0.setVisibility(r2)
            gk.h8 r0 = r8.f70567m
            com.tplink.design.list.TPSingleLineItemView r0 = r0.f82361h
            java.lang.Boolean r3 = r9.getEnablePing()
            boolean r3 = r3.booleanValue()
            r0.setActionChecked(r3)
        L_0x00ba:
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r0 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.PPPOE_V4
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r3 = r9.getWanConnectType()
            if (r0 == r3) goto L_0x00d3
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r0 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.PPPOA
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r3 = r9.getWanConnectType()
            if (r0 != r3) goto L_0x00cb
            goto L_0x00d3
        L_0x00cb:
            gk.h8 r0 = r8.f70567m
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f82365l
            r0.setVisibility(r2)
            goto L_0x00f1
        L_0x00d3:
            com.tplink.tpm5.component.more.wan.repository.bo.base.IPInfoBean r0 = r9.getIpInfoBean()
            if (r0 != 0) goto L_0x00dc
            java.lang.String r0 = ""
            goto L_0x00e4
        L_0x00dc:
            com.tplink.tpm5.component.more.wan.repository.bo.base.IPInfoBean r0 = r9.getIpInfoBean()
            java.lang.String r0 = r0.getMask()
        L_0x00e4:
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L_0x00cb
            gk.h8 r0 = r8.f70567m
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f82365l
            r0.setVisibility(r1)
        L_0x00f1:
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r0 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.L2TP
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r3 = r9.getWanConnectType()
            if (r0 == r3) goto L_0x010a
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r0 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.PPTP
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r3 = r9.getWanConnectType()
            if (r0 != r3) goto L_0x0102
            goto L_0x010a
        L_0x0102:
            gk.h8 r0 = r8.f70567m
            androidx.constraintlayout.widget.Group r0 = r0.f82369p
            r0.setVisibility(r1)
            goto L_0x0114
        L_0x010a:
            gk.h8 r0 = r8.f70567m
            androidx.constraintlayout.widget.Group r0 = r0.f82369p
            r0.setVisibility(r2)
            r8.X1(r9)
        L_0x0114:
            com.tplink.tpm5.component.more.wan.viewmodel.v r0 = r8.f70566l
            boolean r0 = r0.p()
            if (r0 == 0) goto L_0x0155
            com.tplink.tpm5.component.more.wan.viewmodel.v r0 = r8.f70566l
            com.tplink.tpm5.component.more.wan.repository.bo.WanIspResult r0 = r0.j0()
            if (r0 == 0) goto L_0x0155
            com.tplink.tpm5.component.quicksetup.repository.bo.QsIspBean r1 = r0.getIsp()
            if (r1 == 0) goto L_0x0155
            com.tplink.tpm5.component.quicksetup.repository.bo.QsIspBean r1 = r0.getIsp()
            java.lang.String r1 = r1.getType()
            java.lang.String r2 = "custom"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L_0x0142
            r0 = 2131954719(0x7f130c1f, float:1.9545945E38)
            java.lang.String r0 = r8.getString(r0)
            goto L_0x014a
        L_0x0142:
            com.tplink.tpm5.component.quicksetup.repository.bo.QsIspBean r0 = r0.getIsp()
            java.lang.String r0 = r0.getName()
        L_0x014a:
            gk.h8 r1 = r8.f70567m
            com.tplink.design.list.TPTwoLineItemView r1 = r1.f82371r
            java.lang.String r0 = r8.D1(r0)
            r1.setContentText((java.lang.String) r0)
        L_0x0155:
            java.lang.Long r0 = r9.getSessionUpTime()
            if (r0 == 0) goto L_0x0176
            gk.h8 r0 = r8.f70567m
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f82364k
            android.content.Context r1 = r8.requireContext()
            java.lang.Long r9 = r9.getSessionUpTime()
            long r2 = r9.longValue()
            java.lang.String r9 = jk.a.E(r1, r2)
            java.lang.String r9 = r8.D1(r9)
            r0.setContentText((java.lang.String) r9)
        L_0x0176:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.wan.view.IPv4ConnectionHomeFragment.V1(com.tplink.tpm5.component.more.wan.repository.bo.base.IPv4WanBean):void");
    }

    /* access modifiers changed from: private */
    public void W1(IPv4WanBean iPv4WanBean) {
        if (iPv4WanBean != null) {
            if (this.f70566l.l()) {
                V1(iPv4WanBean);
            } else {
                Z1(iPv4WanBean);
            }
        }
    }

    private void X1(IPv4WanBean iPv4WanBean) {
        TPTwoLineItemView tPTwoLineItemView;
        if (this.f70566l.l()) {
            if (iPv4WanBean.getIpInfoBean1() != null) {
                this.f70567m.f82367n.setContentText(D1(iPv4WanBean.getIpInfoBean1().getIp()));
                this.f70567m.f82366m.setContentText(D1(iPv4WanBean.getIpInfoBean1().getDns()));
            }
            if (iPv4WanBean.getUserInfoBean() != null) {
                this.f70567m.f82370q.setContentText(D1(iPv4WanBean.getUserInfoBean().getVpnServer()));
            }
            if (iPv4WanBean.getIpInfoBean2() != null) {
                this.f70567m.f82359f.setContentText(D1(iPv4WanBean.getIpInfoBean2().getIp()));
                this.f70567m.f82365l.setContentText(D1(iPv4WanBean.getIpInfoBean2().getMask()));
                this.f70567m.f82356c.setContentText(D1(iPv4WanBean.getIpInfoBean2().getGateway()));
                this.f70567m.f82358e.setContentText(D1(iPv4WanBean.getIpInfoBean2().getPrimaryDNS()));
                this.f70567m.f82362i.setContentText(D1(iPv4WanBean.getIpInfoBean2().getSecondaryDNS()));
            }
            tPTwoLineItemView = this.f70567m.f82368o;
        } else {
            if (iPv4WanBean.getIpInfoBean1() != null) {
                this.f70567m.A.setContentText(D1(iPv4WanBean.getIpInfoBean1().getIp()));
                this.f70567m.f82379z.setContentText(D1(iPv4WanBean.getIpInfoBean1().getDns()));
            }
            if (iPv4WanBean.getUserInfoBean() != null) {
                this.f70567m.D.setContentText(D1(iPv4WanBean.getUserInfoBean().getVpnServer()));
            }
            if (iPv4WanBean.getIpInfoBean2() != null) {
                this.f70567m.f82375v.setContentText(D1(iPv4WanBean.getIpInfoBean2().getIp()));
                this.f70567m.f82378y.setContentText(D1(iPv4WanBean.getIpInfoBean2().getMask()));
                this.f70567m.f82373t.setContentText(D1(iPv4WanBean.getIpInfoBean2().getGateway()));
                this.f70567m.f82374u.setContentText(D1(iPv4WanBean.getIpInfoBean2().getPrimaryDNS()));
                this.f70567m.f82376w.setContentText(D1(iPv4WanBean.getIpInfoBean2().getSecondaryDNS()));
            }
            tPTwoLineItemView = this.f70567m.B;
        }
        tPTwoLineItemView.setContentText(D1(com.tplink.tpm5.component.more.wan.b.f(requireContext(), iPv4WanBean.getSecondaryConnection())));
    }

    /* access modifiers changed from: private */
    public void Y1(Boolean bool) {
        this.f70567m.F.getActionLoading().setVisibility(0);
        this.f70568n = false;
        if (R0()) {
            this.f70566l.I0();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:25:0x0102  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x010a  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x012a  */
    /* JADX WARNING: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void Z1(com.tplink.tpm5.component.more.wan.repository.bo.base.IPv4WanBean r9) {
        /*
            r8 = this;
            if (r9 != 0) goto L_0x0003
            return
        L_0x0003:
            gk.h8 r0 = r8.f70567m
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f82372s
            android.content.Context r1 = r8.requireContext()
            com.tplink.tpm5.component.more.wan.viewmodel.v r2 = r8.f70566l
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r3 = r9.getWanConnectType()
            java.lang.String r4 = r9.getAftrType()
            java.lang.String r5 = r9.getDsliteType()
            java.lang.Integer r6 = r9.getCarrier()
            com.tplink.tpm5.component.more.wan.viewmodel.v r7 = r8.f70566l
            java.lang.String r7 = r7.i()
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r2 = r2.g(r3, r4, r5, r6, r7)
            java.lang.String r1 = com.tplink.tpm5.component.more.wan.b.f(r1, r2)
            r0.setContentText((java.lang.String) r1)
            com.tplink.tpm5.component.more.wan.repository.bo.base.IPInfoBean r0 = r9.getIpInfoBean()
            if (r0 == 0) goto L_0x0093
            gk.h8 r0 = r8.f70567m
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f82375v
            com.tplink.tpm5.component.more.wan.repository.bo.base.IPInfoBean r1 = r9.getIpInfoBean()
            java.lang.String r1 = r1.getIp()
            java.lang.String r1 = r8.D1(r1)
            r0.setContentText((java.lang.String) r1)
            gk.h8 r0 = r8.f70567m
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f82378y
            com.tplink.tpm5.component.more.wan.repository.bo.base.IPInfoBean r1 = r9.getIpInfoBean()
            java.lang.String r1 = r1.getMask()
            java.lang.String r1 = r8.D1(r1)
            r0.setContentText((java.lang.String) r1)
            gk.h8 r0 = r8.f70567m
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f82373t
            com.tplink.tpm5.component.more.wan.repository.bo.base.IPInfoBean r1 = r9.getIpInfoBean()
            java.lang.String r1 = r1.getGateway()
            java.lang.String r1 = r8.D1(r1)
            r0.setContentText((java.lang.String) r1)
            gk.h8 r0 = r8.f70567m
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f82374u
            com.tplink.tpm5.component.more.wan.repository.bo.base.IPInfoBean r1 = r9.getIpInfoBean()
            java.lang.String r1 = r1.getPrimaryDNS()
            java.lang.String r1 = r8.D1(r1)
            r0.setContentText((java.lang.String) r1)
            gk.h8 r0 = r8.f70567m
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f82376w
            com.tplink.tpm5.component.more.wan.repository.bo.base.IPInfoBean r1 = r9.getIpInfoBean()
            java.lang.String r1 = r1.getSecondaryDNS()
            java.lang.String r1 = r8.D1(r1)
            r0.setContentText((java.lang.String) r1)
        L_0x0093:
            java.lang.Boolean r0 = r9.getEnablePing()
            r1 = 8
            r2 = 0
            if (r0 != 0) goto L_0x00a4
            gk.h8 r0 = r8.f70567m
            com.tplink.design.card.TPConstraintCardView r0 = r0.f82360g
            r0.setVisibility(r1)
            goto L_0x00ba
        L_0x00a4:
            gk.h8 r0 = r8.f70567m
            com.tplink.design.card.TPConstraintCardView r0 = r0.f82360g
            r0.setVisibility(r2)
            gk.h8 r0 = r8.f70567m
            com.tplink.design.list.TPSingleLineItemView r0 = r0.f82361h
            java.lang.Boolean r3 = r9.getEnablePing()
            boolean r3 = r3.booleanValue()
            r0.setActionChecked(r3)
        L_0x00ba:
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r0 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.PPPOE_V4
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r3 = r9.getWanConnectType()
            if (r0 == r3) goto L_0x00d3
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r0 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.PPPOA
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r3 = r9.getWanConnectType()
            if (r0 != r3) goto L_0x00cb
            goto L_0x00d3
        L_0x00cb:
            gk.h8 r0 = r8.f70567m
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f82378y
            r0.setVisibility(r2)
            goto L_0x00f1
        L_0x00d3:
            com.tplink.tpm5.component.more.wan.repository.bo.base.IPInfoBean r0 = r9.getIpInfoBean()
            if (r0 != 0) goto L_0x00dc
            java.lang.String r0 = ""
            goto L_0x00e4
        L_0x00dc:
            com.tplink.tpm5.component.more.wan.repository.bo.base.IPInfoBean r0 = r9.getIpInfoBean()
            java.lang.String r0 = r0.getMask()
        L_0x00e4:
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L_0x00cb
            gk.h8 r0 = r8.f70567m
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f82378y
            r0.setVisibility(r1)
        L_0x00f1:
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r0 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.L2TP
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r3 = r9.getWanConnectType()
            if (r0 == r3) goto L_0x010a
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r0 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.PPTP
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r3 = r9.getWanConnectType()
            if (r0 != r3) goto L_0x0102
            goto L_0x010a
        L_0x0102:
            gk.h8 r9 = r8.f70567m
            androidx.constraintlayout.widget.Group r9 = r9.C
            r9.setVisibility(r1)
            goto L_0x0114
        L_0x010a:
            gk.h8 r0 = r8.f70567m
            androidx.constraintlayout.widget.Group r0 = r0.C
            r0.setVisibility(r2)
            r8.X1(r9)
        L_0x0114:
            com.tplink.tpm5.component.more.wan.viewmodel.v r9 = r8.f70566l
            boolean r9 = r9.p()
            if (r9 == 0) goto L_0x0155
            com.tplink.tpm5.component.more.wan.viewmodel.v r9 = r8.f70566l
            com.tplink.tpm5.component.more.wan.repository.bo.WanIspResult r9 = r9.j0()
            if (r9 == 0) goto L_0x0155
            com.tplink.tpm5.component.quicksetup.repository.bo.QsIspBean r0 = r9.getIsp()
            if (r0 == 0) goto L_0x0155
            com.tplink.tpm5.component.quicksetup.repository.bo.QsIspBean r0 = r9.getIsp()
            java.lang.String r0 = r0.getType()
            java.lang.String r1 = "custom"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L_0x0142
            r9 = 2131954719(0x7f130c1f, float:1.9545945E38)
            java.lang.String r9 = r8.getString(r9)
            goto L_0x014a
        L_0x0142:
            com.tplink.tpm5.component.quicksetup.repository.bo.QsIspBean r9 = r9.getIsp()
            java.lang.String r9 = r9.getName()
        L_0x014a:
            gk.h8 r0 = r8.f70567m
            com.tplink.design.list.TPTwoLineItemView r0 = r0.E
            java.lang.String r9 = r8.D1(r9)
            r0.setContentText((java.lang.String) r9)
        L_0x0155:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.wan.view.IPv4ConnectionHomeFragment.Z1(com.tplink.tpm5.component.more.wan.repository.bo.base.IPv4WanBean):void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:23:0x00c2  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00ee  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void a2(boolean r12) {
        /*
            r11 = this;
            com.tplink.tpm5.component.more.wan.viewmodel.v r0 = r11.f70566l
            boolean r0 = r0.n0()
            r1 = 0
            r2 = 8
            if (r0 == 0) goto L_0x001f
            gk.h8 r0 = r11.f70567m
            gk.ek r0 = r0.S
            android.widget.TextView r0 = r0.getRoot()
            r0.setVisibility(r1)
        L_0x0016:
            gk.h8 r0 = r11.f70567m
            android.widget.TextView r0 = r0.f82357d
            r0.setVisibility(r2)
            goto L_0x00c0
        L_0x001f:
            boolean r0 = r11.f70568n
            if (r0 != 0) goto L_0x00c0
            com.tplink.tpm5.component.more.wan.viewmodel.v r0 = r11.f70566l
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
            com.tplink.tpm5.component.more.wan.view.g0 r10 = new com.tplink.tpm5.component.more.wan.view.g0
            r10.<init>(r11)
            android.text.SpannableString r0 = r3.p(r4, r5, r6, r7, r8, r9, r10)
            gk.h8 r3 = r11.f70567m
            android.widget.TextView r3 = r3.f82357d
            r3.setText(r0)
            gk.h8 r0 = r11.f70567m
            android.widget.TextView r0 = r0.f82357d
            com.tplink.tpm5.util.spannable.d r3 = com.tplink.tpm5.util.spannable.d.H()
            android.text.method.LinkMovementMethod r3 = r3.I()
            r0.setMovementMethod(r3)
            goto L_0x0080
        L_0x0066:
            com.tplink.tpm5.component.more.wan.viewmodel.v r0 = r11.f70566l
            boolean r0 = r0.z()
            if (r0 == 0) goto L_0x0076
            gk.h8 r0 = r11.f70567m
            android.widget.TextView r0 = r0.f82357d
            r3 = 2131952005(0x7f130185, float:1.954044E38)
            goto L_0x007d
        L_0x0076:
            gk.h8 r0 = r11.f70567m
            android.widget.TextView r0 = r0.f82357d
            r3 = 2131952012(0x7f13018c, float:1.9540455E38)
        L_0x007d:
            r0.setText(r3)
        L_0x0080:
            com.tplink.tpm5.component.more.wan.viewmodel.v r0 = r11.f70566l
            boolean r0 = r0.r()
            if (r0 == 0) goto L_0x009f
            gk.h8 r0 = r11.f70567m
            com.tplink.design.card.TPConstraintCardView r0 = r0.f82363j
            r0.setEnabled(r1)
            gk.h8 r0 = r11.f70567m
            com.tplink.design.list.TPSingleLineItemView r0 = r0.f82361h
            r0.setEnabled(r1)
            gk.h8 r0 = r11.f70567m
            com.tplink.design.list.TPSingleLineItemView r0 = r0.f82361h
            r0.setClickable(r1)
            goto L_0x0016
        L_0x009f:
            gk.h8 r0 = r11.f70567m
            com.tplink.design.card.TPConstraintCardView r0 = r0.f82363j
            r0.setEnabled(r12)
            gk.h8 r0 = r11.f70567m
            com.tplink.design.list.TPSingleLineItemView r0 = r0.f82361h
            r0.setEnabled(r12)
            gk.h8 r0 = r11.f70567m
            com.tplink.design.list.TPSingleLineItemView r0 = r0.f82361h
            r0.setClickable(r12)
            gk.h8 r0 = r11.f70567m
            android.widget.TextView r0 = r0.f82357d
            if (r12 == 0) goto L_0x00bc
            r3 = r2
            goto L_0x00bd
        L_0x00bc:
            r3 = r1
        L_0x00bd:
            r0.setVisibility(r3)
        L_0x00c0:
            if (r12 == 0) goto L_0x00ee
            gk.h8 r12 = r11.f70567m
            com.tplink.design.card.TPConstraintCardView r12 = r12.K
            com.tplink.tpm5.component.more.wan.viewmodel.v r0 = r11.f70566l
            boolean r0 = r0.l()
            if (r0 == 0) goto L_0x00d0
            r0 = r1
            goto L_0x00d1
        L_0x00d0:
            r0 = r2
        L_0x00d1:
            r12.setVisibility(r0)
            com.tplink.tpm5.component.more.wan.viewmodel.v r12 = r11.f70566l
            boolean r12 = r12.l()
            if (r12 == 0) goto L_0x00dd
            goto L_0x00f5
        L_0x00dd:
            gk.h8 r12 = r11.f70567m
            com.tplink.design.card.TPConstraintCardView r12 = r12.M
            com.tplink.tpm5.component.more.wan.viewmodel.v r0 = r11.f70566l
            boolean r0 = r0.m0()
            if (r0 == 0) goto L_0x00ea
            r1 = r2
        L_0x00ea:
            r12.setVisibility(r1)
            goto L_0x00fc
        L_0x00ee:
            gk.h8 r12 = r11.f70567m
            com.tplink.design.card.TPConstraintCardView r12 = r12.K
            r12.setVisibility(r2)
        L_0x00f5:
            gk.h8 r12 = r11.f70567m
            com.tplink.design.card.TPConstraintCardView r12 = r12.M
            r12.setVisibility(r2)
        L_0x00fc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.wan.view.IPv4ConnectionHomeFragment.a2(boolean):void");
    }

    /* access modifiers changed from: protected */
    /* renamed from: C1 */
    public h8 q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f70567m = h8.d(layoutInflater, viewGroup, false);
        if (getArguments() != null && getArguments().containsKey(CellularHomeFragment.f70503p)) {
            this.f70569o = getArguments().getString(CellularHomeFragment.f70503p);
        }
        return this.f70567m;
    }

    /* access modifiers changed from: protected */
    public void f1() {
        super.f1();
        v vVar = this.f70566l;
        if (vVar != null) {
            vVar.J0();
            this.f70566l.K0();
        }
    }

    /* access modifiers changed from: protected */
    public void g1() {
        super.g1();
        U1();
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        v vVar = (v) new w0((a1) requireParentFragment(), (w0.b) new i(requireParentFragment())).a(v.class);
        this.f70566l = vVar;
        vVar.j().j(getViewLifecycleOwner(), new s0(this));
        this.f70566l.i0().j(getViewLifecycleOwner(), new t0(this));
        this.f70566l.e0().j(getViewLifecycleOwner(), new h0(this));
        this.f70566l.b0().j(getViewLifecycleOwner(), new i0(this));
        this.f70566l.h0().j(getViewLifecycleOwner(), new j0(this));
        if (this.f70566l.l()) {
            this.f70566l.a0().j(getViewLifecycleOwner(), new k0(this));
        }
        I1();
    }
}
