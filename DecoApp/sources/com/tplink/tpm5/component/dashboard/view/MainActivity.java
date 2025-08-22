package com.tplink.tpm5.component.dashboard.view;

import android.annotation.SuppressLint;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.g;
import androidx.core.content.ContextCompat;
import androidx.core.util.n;
import androidx.core.view.d0;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.f0;
import androidx.lifecycle.a1;
import androidx.lifecycle.g0;
import androidx.lifecycle.w0;
import b.b;
import com.bumptech.glide.k;
import com.google.android.material.imageview.ShapeableImageView;
import com.google.android.material.internal.NavigationMenuView;
import com.google.android.material.navigation.NavigationView;
import com.tplink.apps.network.manager.context.NetworkManageMode;
import com.tplink.apps.network.manager.model.GenericNetwork;
import com.tplink.apps.network.notification.model.CloudMessageBean;
import com.tplink.cloud.bean.update.result.AppVersionResult;
import com.tplink.cloud.context.TCAccountBean;
import com.tplink.design.extentions.f;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.toast.TPToast;
import com.tplink.libtpinappmessaging.core.h;
import com.tplink.libtpnetwork.utils.j;
import com.tplink.nbu.bean.billing.ProductGroupInfoBean;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.account.about.view.AppSettingsActivity;
import com.tplink.tpm5.component.account.about.view.DiscoverActivity;
import com.tplink.tpm5.component.account.about.view.UEIPPolicyUpdateFragment;
import com.tplink.tpm5.component.account.about.viewmodel.l;
import com.tplink.tpm5.component.account.cooperation.view.WebEmbedSelectActivity;
import com.tplink.tpm5.component.account.detail.view.AccountActivity;
import com.tplink.tpm5.component.account.feedback.view.FeedBackWebActivity;
import com.tplink.tpm5.component.account.iac.bean.IAMPageId;
import com.tplink.tpm5.component.account.login.view.LoginActivity;
import com.tplink.tpm5.component.account.security.bean.OperationType;
import com.tplink.tpm5.component.account.security.view.VerifyAccountFragment;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.analysis.bean.AppLaunchTrace;
import com.tplink.tpm5.component.analysis.bean.ConfigBackupAnalysisBean;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.appwidget.i;
import com.tplink.tpm5.component.dashboard.bean.AppLinkPage;
import com.tplink.tpm5.component.dashboard.viewmodel.d1;
import com.tplink.tpm5.component.more.vpn.view.client.VPNClientActivity;
import com.tplink.tpm5.component.more.vpn.view.client.thirdparty.web.ThirdPartySubscribeActivity;
import com.tplink.tpm5.component.quicksetup.repository.bo.result.QsMasterResult;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import dagger.hilt.android.AndroidEntryPoint;
import gk.dj;
import gk.x1;
import java.text.NumberFormat;
import java.util.Map;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;
import x2.b;
import yf.e;

@AndroidEntryPoint
public class MainActivity extends u0<x1> {
    private static final String V1 = "dialog_account_subscription";

    /* renamed from: b2  reason: collision with root package name */
    private static final String f60729b2 = "dialog_account_login_invalid";

    /* renamed from: i2  reason: collision with root package name */
    private static final String f60730i2 = "dialog_flag_account_risk";

    /* renamed from: v2  reason: collision with root package name */
    private static c f60731v2 = null;

    /* renamed from: y1  reason: collision with root package name */
    private static final String f60732y1 = "dialog_app_upgrade";
    private dj S;
    private Fragment W = null;
    private d1 X;
    private boolean Y = false;
    private String Z = null;

    /* renamed from: b1  reason: collision with root package name */
    private final g0<xf.a> f60733b1 = new j2();

    /* renamed from: i1  reason: collision with root package name */
    private final Map<String, androidx.appcompat.app.c> f60734i1 = new androidx.collection.a(2);

    /* renamed from: v1  reason: collision with root package name */
    private g<Intent> f60735v1 = null;

    /* renamed from: x1  reason: collision with root package name */
    private c f60736x1;

    class a extends DrawerLayout.g {
        a() {
        }

        public void a(View view) {
            super.a(view);
            MainActivity.this.getWindow().addFlags(8192);
        }

        public void b(View view) {
            super.b(view);
            MainActivity.this.getWindow().clearFlags(8192);
        }
    }

    private void A3(g<Intent> gVar, boolean z10) {
        z1().postDelayed(new v2(this), 100);
        if (!(this.W instanceof ForcedOfflineFragment)) {
            sk.c.k().v(a.b.Z0, "ActionClick", a.c.R3);
            Intent intent = new Intent(this, NetworkListActivity.class);
            intent.putExtra(ConfigBackupAnalysisBean.ConfigBackupEntry.DELETE_NETWORK, z10);
            gVar.b(intent);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A4() {
        this.X.u2();
    }

    private void B3() {
        sk.c.k().v(a.b.Z0, "ActionClick", a.c.Z3);
        z1().postDelayed(new n2(this), 100);
        K1(WebEmbedSelectActivity.class);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void B4(String str) {
    }

    private void C3(AppVersionResult appVersionResult) {
        if (appVersionResult == null) {
            androidx.appcompat.app.c remove = this.f60734i1.remove(f60732y1);
            if (remove != null) {
                remove.dismiss();
                return;
            }
            return;
        }
        androidx.appcompat.app.c cVar = this.f60734i1.get(f60732y1);
        boolean z10 = appVersionResult.getAppUpdateType() >= 4;
        if (cVar == null) {
            b w02 = new b(this).L(R.layout.layout_update_app_dialog).d(false).y(new o2(this, appVersionResult)).B(R.string.update, new p2(this, appVersionResult));
            if (!z10) {
                w02.r(R.string.btn_later, new q2(this, appVersionResult));
            }
            cVar = f.o(w02, new r2(this, appVersionResult, z10));
            this.f60734i1.put(f60732y1, cVar);
        }
        if (!cVar.isShowing()) {
            cVar.show();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C4(Boolean bool) {
        this.X.X0(bool);
    }

    /* access modifiers changed from: private */
    public void D3(xf.a aVar) {
        if (aVar != null) {
            V4(aVar.b(), aVar.b(), aVar.c() || this.Y);
            this.Y = false;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D4(Boolean bool) {
        J4();
        this.S.f81346f.setVisibility(Boolean.TRUE.equals(bool) ? 0 : 8);
    }

    private void E3() {
        if (!this.X.L()) {
            A3(this.f60735v1, true);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E4(Pair pair) {
        a5(((Long) pair.first).longValue(), ((Integer) pair.second).intValue());
    }

    /* access modifiers changed from: private */
    public void F3(Boolean bool) {
        if (bool == null) {
            com.tplink.design.dialog.b.n(this, Integer.valueOf(R.string.dashboard_network_reacquiring_network), (CharSequence) null);
        } else {
            com.tplink.design.dialog.b.d();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ kotlin.d1 F4(TPToast.a aVar) {
        aVar.m(getString(R.string.common_succeeded));
        return null;
    }

    /* access modifiers changed from: private */
    public void G3(Integer num) {
        if (num != null && num.intValue() != Integer.MIN_VALUE && num.intValue() != Integer.MAX_VALUE) {
            if (j.h(num.intValue())) {
                P4(Boolean.TRUE);
            } else if (!(num.intValue() == 0 || num.intValue() == 5)) {
                nk.b.D(getString(R.string.dashboard_network_reacquire_network_failed), ((x1) this.J).getRoot());
            }
            if (num.intValue() == 0) {
                i.d(this);
                s3();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G4(boolean z10) {
        if (z10) {
            TPToast.r(this, new i1(this));
        }
    }

    /* access modifiers changed from: private */
    public void H3(String str) {
        if (str != null) {
            if (str.isEmpty()) {
                z1().postDelayed(new g1(this), 5);
            } else {
                V4(str, str, true);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H4(boolean z10, boolean z11, long j10, int i10) {
        this.X.h2(z10);
        this.X.o2(i10);
        boolean z12 = z10 && z11;
        this.X.l2(z12);
        if (z12) {
            this.X.n2(j10);
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* renamed from: I3 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void d4(java.lang.String r2, androidx.activity.result.g<android.content.Intent> r3) {
        /*
            r1 = this;
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 == 0) goto L_0x0007
            return
        L_0x0007:
            int r0 = r2.hashCode()
            switch(r0) {
                case -1459095668: goto L_0x002d;
                case -120548160: goto L_0x0023;
                case 97791401: goto L_0x0019;
                case 1289802644: goto L_0x000f;
                default: goto L_0x000e;
            }
        L_0x000e:
            goto L_0x0037
        L_0x000f:
            java.lang.String r0 = "deco_pageid_homeshield_security"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L_0x0037
            r0 = 1
            goto L_0x0038
        L_0x0019:
            java.lang.String r0 = "deco_pageid_homeshield_center"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L_0x0037
            r0 = 3
            goto L_0x0038
        L_0x0023:
            java.lang.String r0 = "deco_pageid_third_party_vpn"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L_0x0037
            r0 = 0
            goto L_0x0038
        L_0x002d:
            java.lang.String r0 = "deco_pageid_homeshield_parental_controls"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L_0x0037
            r0 = 2
            goto L_0x0038
        L_0x0037:
            r0 = -1
        L_0x0038:
            if (r0 == 0) goto L_0x003e
            r1.J3(r2)
            goto L_0x0049
        L_0x003e:
            com.tplink.tpm5.component.dashboard.viewmodel.d1 r2 = r1.X
            boolean r2 = r2.x1()
            if (r2 == 0) goto L_0x0049
            r1.K3(r3)
        L_0x0049:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.dashboard.view.MainActivity.d4(java.lang.String, androidx.activity.result.g):void");
    }

    private void I4() {
        dj djVar = this.S;
        if (djVar != null) {
            djVar.f81355o.setVisibility(this.X.n1() ? 0 : 8);
        }
        ((x1) this.J).f86327c.K(d0.f9814b);
    }

    private void J3(String str) {
        J4();
        if (this.S.f81348h.getVisibility() == 0) {
            String U0 = this.X.U0(str);
            if (!TextUtils.isEmpty(U0)) {
                n<String, Bundle> b10 = rf.a.b(U0, "iac", this.X.I0(str), this.X.D0(str));
                sk.c.k().v("CategoryNetwork", "ActionClick", a.c.S3);
                R1((String) b10.f9452a, (Bundle) b10.f9453b);
            }
        }
    }

    /* access modifiers changed from: private */
    public void J4() {
        if (this.S == null) {
            dj d10 = dj.d(getLayoutInflater(), ((x1) this.J).f86328d, true);
            this.S = d10;
            d10.f81342b.setOnClickListener(new n1(this));
            this.S.f81356p.setOnClickListener(new p1(this));
            this.S.f81354n.setOnClickListener(new q1(this));
            this.S.f81353m.setOnClickListener(new s1(this));
            this.S.f81352l.setOnClickListener(new t1(this));
            this.S.f81348h.setOnClickListener(new u1(this));
            this.S.f81349i.setOnClickListener(new v1(this));
            this.S.f81347g.setOnClickListener(new w1(this));
            this.S.f81343c.setOnClickListener(new x1(this));
            this.S.f81346f.setOnClickListener(new y1(this));
            h.b0().H(IAMPageId.PAGE_SIDEBAR, this.S.f81344d);
            com.tplink.design.util.accessibility.g.g(this.S.f81353m).g();
            com.tplink.design.util.accessibility.g.g(this.S.f81352l).h(new o1(this));
            ViewGroup u32 = u3(((x1) this.J).f86328d);
            if (u32 != null) {
                u32.setImportantForAccessibility(2);
            }
        }
    }

    private void K3(g<Intent> gVar) {
        if (gVar != null) {
            Intent intent = new Intent(this, ThirdPartySubscribeActivity.class);
            intent.putExtra("entry", "iac");
            gVar.b(intent);
        }
    }

    /* access modifiers changed from: private */
    public void K4(TCAccountBean tCAccountBean) {
        String str;
        TextView textView;
        int lastIndexOf;
        J4();
        int i10 = 0;
        if (tCAccountBean != null) {
            String nickName = tCAccountBean.getNickName();
            if (TextUtils.isEmpty(nickName)) {
                nickName = tCAccountBean.getUserName();
            }
            if (TextUtils.isEmpty(nickName)) {
                nickName = tCAccountBean.getCloudUserName();
            }
            if (!TextUtils.isEmpty(nickName) && TextUtils.isEmpty(tCAccountBean.getNickName()) && (lastIndexOf = nickName.lastIndexOf(64)) != -1) {
                nickName = nickName.substring(0, lastIndexOf);
            }
            this.S.f81356p.setText(nickName);
            if (!TextUtils.isEmpty(tCAccountBean.getEmail())) {
                textView = this.S.f81354n;
                str = tCAccountBean.getEmail();
            } else {
                textView = this.S.f81354n;
                str = tCAccountBean.getCloudUserName();
            }
            textView.setText(str);
        }
        TextView textView2 = this.S.f81355o;
        if (!this.X.n1()) {
            i10 = 8;
        }
        textView2.setVisibility(i10);
    }

    private void L3() {
        this.X.A0();
    }

    private void L4(Boolean bool) {
        if (Boolean.TRUE.equals(bool)) {
            androidx.appcompat.app.c cVar = this.f60734i1.get("dialog_flag_account_risk");
            if (cVar == null) {
                cVar = new b(this).d(false).J(R.string.mfa_unusual_sign_in_title).m(R.string.mfa_unusual_sign_in_description).B(R.string.mfa_turn_on, new s2(this)).r(R.string.check_wifi_no_password_button_text, new t2(this)).y(new u2(this)).a();
                this.f60734i1.put("dialog_flag_account_risk", cVar);
            }
            if (!cVar.isShowing()) {
                cVar.show();
            }
            this.X.y2();
        }
    }

    private void M3() {
        Fragment s02 = B0().s0(UEIPPolicyUpdateFragment.class.getSimpleName());
        if (s02 == null || !s02.isAdded()) {
            ((l) new w0((a1) this, (w0.b) new com.tplink.tpm5.component.core.b((FragmentActivity) this)).a(l.class)).i();
        }
    }

    private void M4(Boolean bool) {
        if (Boolean.TRUE.equals(bool)) {
            androidx.appcompat.app.c cVar = this.f60734i1.get(V1);
            if (cVar == null) {
                cVar = f.o(new b(this).L(R.layout.layout_account_subscription_dialog).y(new e2(this)).d(false), new f2(this));
                this.f60734i1.put(V1, cVar);
            }
            if (!cVar.isShowing()) {
                cVar.show();
            }
        }
    }

    private void N3() {
        this.f60735v1 = registerForActivityResult(new b.n(), new j1(this));
        g registerForActivityResult = registerForActivityResult(new b.n(), new k1(this));
        ((x1) this.J).f86327c.a(new a());
        z1().post(new l1(this));
        h.b0().f(new m1(this, registerForActivityResult));
    }

    /* access modifiers changed from: private */
    public void N4(ProductGroupInfoBean productGroupInfoBean) {
        ShapeableImageView shapeableImageView;
        String str;
        J4();
        this.S.f81348h.setTitleText(ik.b.g(this, R.string.billing_title));
        int i10 = 8;
        int i11 = 0;
        Drawable drawable = null;
        if (this.X.u1()) {
            this.S.f81348h.setVisibility(this.X.k1() ? 0 : 8);
            this.S.f81348h.setContentText((String) null);
            this.S.f81348h.setEndIcon((Drawable) null);
            ShapeableImageView shapeableImageView2 = this.S.f81345e;
            if (this.X.j1()) {
                i10 = 0;
            }
            shapeableImageView2.setVisibility(i10);
            return;
        }
        if (productGroupInfoBean == null) {
            this.S.f81348h.setVisibility(8);
            this.S.f81348h.setContentText((String) null);
            this.S.f81348h.setEndIcon((Drawable) null);
            this.S.f81345e.setVisibility(8);
        } else {
            if (!this.X.q1()) {
                this.S.f81348h.getContent().setSingleLine(false);
                if (productGroupInfoBean.getState() == 1) {
                    this.S.f81348h.setVisibility(0);
                    this.S.f81348h.setContentText((int) R.string.common_subscribed);
                    TPTwoLineItemView tPTwoLineItemView = this.S.f81348h;
                    if (this.X.r2(productGroupInfoBean)) {
                        drawable = ContextCompat.getDrawable(this, R.drawable.shape_circle_network_error);
                    }
                    tPTwoLineItemView.setEndIcon(drawable);
                    this.S.f81345e.setVisibility(0);
                } else {
                    TPTwoLineItemView tPTwoLineItemView2 = this.S.f81348h;
                    if (!productGroupInfoBean.isHasSupportedDevices()) {
                        i11 = 8;
                    }
                    tPTwoLineItemView2.setVisibility(i11);
                    this.S.f81348h.setEndIcon((Drawable) null);
                    this.S.f81345e.setVisibility(8);
                    if (productGroupInfoBean.getState() == 0) {
                        this.S.f81348h.setContentText((int) R.string.subscribe_free_trial);
                    }
                }
            } else if (productGroupInfoBean.getState() == 1) {
                this.S.f81348h.setVisibility(0);
                this.S.f81348h.setEndIcon(this.X.r2(productGroupInfoBean) ? ContextCompat.getDrawable(this, R.drawable.shape_circle_network_error) : null);
                this.S.f81345e.setVisibility(0);
            } else {
                TPTwoLineItemView tPTwoLineItemView3 = this.S.f81348h;
                if (!productGroupInfoBean.isHasSupportedDevices()) {
                    i11 = 8;
                }
                tPTwoLineItemView3.setVisibility(i11);
                this.S.f81348h.setEndIcon((Drawable) null);
                this.S.f81345e.setVisibility(8);
            }
            this.S.f81348h.setContentText((String) null);
        }
        if (this.S.f81345e.getVisibility() == 0) {
            shapeableImageView = this.S.f81342b;
            str = getString(R.string.common_account) + ", " + getString(R.string.common_subscribed) + ", " + getString(R.string.talkback_image);
        } else {
            shapeableImageView = this.S.f81342b;
            str = getString(R.string.common_account) + ", " + getString(R.string.talkback_image);
        }
        shapeableImageView.setContentDescription(str);
        q3();
    }

    private void O3(Intent intent) {
        if (this.X.t0() != null && !NetworkManageMode.NONE.equals(this.X.t0())) {
            i.q(this, intent, false);
        }
    }

    /* access modifiers changed from: private */
    public void O4(Boolean bool) {
        String str;
        J4();
        if (bool == null || !bool.booleanValue()) {
            this.S.f81346f.setLabelText((String) null);
            return;
        }
        int Q0 = this.X.Q0();
        TPTwoLineItemView tPTwoLineItemView = this.S.f81346f;
        if (Q0 > 1) {
            str = getString(R.string.common_updates_with_placeholders, new Object[]{Integer.valueOf(Q0)});
        } else {
            str = getString(R.string.common_one_update);
        }
        tPTwoLineItemView.setLabelText(str);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P3() {
        ((x1) this.J).f86327c.d(d0.f9814b);
    }

    /* access modifiers changed from: private */
    public void P4(Boolean bool) {
        if (Boolean.TRUE.equals(bool)) {
            androidx.appcompat.app.c cVar = this.f60734i1.get(f60729b2);
            if (cVar == null) {
                cVar = new x2.b(this).m(R.string.login_cloud_v2_expired).B(R.string.common_ok, new g2(this)).y(new h2(this)).d(false).a();
                this.f60734i1.put(f60729b2, cVar);
            }
            if (!cVar.isShowing()) {
                cVar.show();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q3() {
        ((x1) this.J).f86327c.d(d0.f9814b);
    }

    private void Q4() {
        new x2.b(this).d(false).m(R.string.mfa_maybe_later_dialog).B(R.string.common_ok, new i2(this)).O();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R3() {
        ((x1) this.J).f86327c.d(d0.f9814b);
    }

    /* access modifiers changed from: private */
    public void R4(GenericNetwork genericNetwork) {
        TPTwoLineItemView tPTwoLineItemView;
        int i10;
        N4(this.X.g0().f());
        if (genericNetwork == null) {
            this.S.f81352l.setVisibility(8);
            return;
        }
        this.S.f81352l.setVisibility(0);
        this.S.f81352l.getTitle().setText(genericNetwork.L());
        if (genericNetwork.V()) {
            tPTwoLineItemView = this.S.f81352l;
            i10 = R.string.common_owner;
        } else {
            tPTwoLineItemView = this.S.f81352l;
            i10 = R.string.common_admin;
        }
        tPTwoLineItemView.setContentText(i10);
        M3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S3() {
        ((x1) this.J).f86327c.d(d0.f9814b);
    }

    /* access modifiers changed from: private */
    public void S4(Boolean bool) {
        if (Boolean.TRUE.equals(bool)) {
            nk.b.D(getString(R.string.request_limit_note), ((x1) this.J).getRoot());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T3() {
        ((x1) this.J).f86327c.d(d0.f9814b);
    }

    private void T4(Boolean bool) {
        if (Boolean.TRUE.equals(bool)) {
            Class<UEIPPolicyUpdateFragment> cls = UEIPPolicyUpdateFragment.class;
            if (B0().s0(cls.getSimpleName()) == null) {
                UEIPPolicyUpdateFragment uEIPPolicyUpdateFragment = new UEIPPolicyUpdateFragment();
                uEIPPolicyUpdateFragment.U3(new l2(this));
                uEIPPolicyUpdateFragment.show(B0(), cls.getSimpleName());
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U3() {
        ((x1) this.J).f86327c.d(d0.f9814b);
    }

    private void U4() {
        this.X.u0().k(this.f60733b1);
        this.X.u0().j(this, new w2(this));
        this.X.e0().j(this, new y0(this));
        this.X.g0().j(this, new z0(this));
        this.X.r0().j(this, new a1(this));
        this.X.P0().j(this, new b1(this));
        this.X.N0().j(this, new c1(this));
        this.X.O0().j(this, new d1(this));
        this.X.S0().j(this, new e1(this));
        this.X.k0().j(this, new f1(this));
        this.X.d0().j(this, new h1(this));
        this.X.W0().j(this, new x2());
        this.X.f0().j(this, new y2(this));
        this.X.z0().j(this, new z2(this));
        this.X.y0().j(this, new a3(this));
        this.X.B0().j(this, new w0(this));
        this.X.V0().j(this, new x0(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V3() {
        ((x1) this.J).f86327c.d(d0.f9814b);
    }

    private void V4(String str, String str2, boolean z10) {
        Fragment fragment;
        if (z10 || (fragment = this.W) == null || !fragment.getClass().getName().equals(str)) {
            Fragment fragment2 = this.W;
            if (fragment2 instanceof DashboardFragment) {
                fragment2.onPause();
            }
            f0 u10 = B0().u();
            Fragment a10 = B0().G0().a(getClassLoader(), str);
            if (this.W == null && getIntent().getExtras() != null) {
                a10.setArguments(getIntent().getExtras());
            }
            u10.D(R.id.dashboard_content, a10, str2);
            u10.r();
            this.W = a10;
            M3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W3(AppVersionResult appVersionResult, DialogInterface dialogInterface) {
        this.X.s2(appVersionResult);
        this.f60734i1.remove(f60732y1);
    }

    private void W4() {
        p.t().o("dashboard");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X3(AppVersionResult appVersionResult, DialogInterface dialogInterface, int i10) {
        ExtensionsKt.w(this);
        if (appVersionResult.getAppUpdateType() < 4) {
            this.X.q2(appVersionResult);
            dialogInterface.dismiss();
        }
    }

    private void X4() {
        if (p.t().v(AppLaunchTrace.EVENT_NETWORK_LIST)) {
            W4();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y3(AppVersionResult appVersionResult, DialogInterface dialogInterface, int i10) {
        this.X.q2(appVersionResult);
        dialogInterface.dismiss();
    }

    private void Y4() {
        p.t().o(AppLaunchTrace.EVENT_NETWORK_LIST);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z3(AppVersionResult appVersionResult, boolean z10, androidx.appcompat.app.c cVar) {
        String str;
        TextView textView = (TextView) cVar.findViewById(R.id.tv_title);
        TextView textView2 = (TextView) cVar.findViewById(R.id.app_version);
        TextView textView3 = (TextView) cVar.findViewById(R.id.tv_update_info);
        if (textView != null && textView2 != null && textView3 != null) {
            String versionLog = appVersionResult.getVersionLog();
            String versionName = appVersionResult.getVersionName();
            try {
                double parseInt = (double) (((float) Integer.parseInt(appVersionResult.getSize())) / 1048576.0f);
                NumberFormat instance = NumberFormat.getInstance();
                instance.setMinimumFractionDigits(2);
                str = getString(R.string.update_app_tip_detail_format, new Object[]{versionName, instance.format(parseInt)});
            } catch (NumberFormatException unused) {
                str = appVersionResult.getVersionName();
            }
            String string = getString(R.string.about_app_version, new Object[]{str});
            textView.setText(z10 ? R.string.update_app_required : R.string.update_app_available);
            textView2.setText(string);
            textView3.setText(versionLog);
        }
    }

    /* access modifiers changed from: private */
    public void Z4(String str) {
        J4();
        ((k) ((k) ((k) com.bumptech.glide.c.H(this).r(str).B0(R.drawable.svg_user_icon_default)).j1((k) com.bumptech.glide.c.H(this).p(Integer.valueOf(R.drawable.svg_user_icon_default)).A0(this.S.f81342b.getWidth(), this.S.f81342b.getHeight())).A0(this.S.f81342b.getWidth(), this.S.f81342b.getHeight())).k()).u1(this.S.f81342b);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a4() {
        nk.b.D(getString(R.string.dashboard_network_switch_network_failed), ((x1) this.J).getRoot());
    }

    private void a5(long j10, int i10) {
        com.tplink.tpm5.component.account.iac.g.v(i10);
        com.tplink.tpm5.component.account.iac.g.x(new r1(this), j10, i10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b4(ActivityResult activityResult) {
        if (activityResult.c() == -1 && activityResult.b() != null) {
            this.X.w2(activityResult.b().getStringExtra("switch_network_key"));
            X4();
        }
    }

    private void b5(Intent intent) {
        boolean z10;
        boolean z11;
        CloudMessageBean cloudMessageBean;
        String str;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        boolean z18;
        boolean z19;
        boolean z20;
        int i10;
        String str2;
        int i11;
        String str3;
        this.Y = false;
        if (intent != null) {
            Bundle extras = intent.getExtras();
            String str4 = "";
            if (extras != null) {
                z19 = extras.getBoolean("is_go_to_network_list", false);
                z18 = extras.getBoolean("is_delete_network", false);
                z17 = extras.getBoolean("is_user_abandon", false);
                z16 = extras.getBoolean(com.tplink.tpm5.component.quicksetup.view.common.c.f77931i, false);
                z15 = extras.getBoolean(com.tplink.tpm5.component.quicksetup.view.common.c.f77928f, false);
                z14 = extras.getBoolean(com.tplink.tpm5.component.quicksetup.view.common.c.f77929g, false);
                z13 = extras.getBoolean("is_lan_ip_setup", false);
                QsMasterResult qsMasterResult = (QsMasterResult) extras.getSerializable(com.tplink.tpm5.component.quicksetup.view.common.c.f77930h);
                CloudMessageBean cloudMessageBean2 = (CloudMessageBean) extras.getSerializable(com.tplink.apps.network.notification.h.f44658b);
                String masterDeviceId = (qsMasterResult == null || qsMasterResult.getMasterDeviceId() == null) ? str4 : qsMasterResult.getMasterDeviceId();
                boolean z21 = qsMasterResult == null ? extras.getBoolean("is_master_device", false) : false;
                if (qsMasterResult != null || z21) {
                    z12 = false;
                } else {
                    z12 = extras.getBoolean("is_set_gateway", false);
                    masterDeviceId = extras.getString("new_gateway_id", str4);
                }
                boolean z22 = z21;
                boolean z23 = extras.getBoolean("is_working_mode_reboot", false);
                if (z13) {
                    masterDeviceId = extras.getString("reconnect_device_id", str4);
                }
                z11 = z23;
                int i12 = extras.getInt("auto_reconnect_result", 0);
                boolean containsKey = extras.containsKey("subscription_connect_result");
                if (containsKey) {
                    z10 = containsKey;
                    str4 = extras.getString("subscription_device_id", (String) null);
                    i11 = i12;
                    str3 = extras.getString("subscription_product_group", (String) null);
                } else {
                    z10 = containsKey;
                    i11 = i12;
                    str3 = str4;
                    str4 = masterDeviceId;
                }
                if (z14 && TextUtils.isEmpty(str4) && this.X.q0() != null) {
                    str4 = this.X.q0().u();
                }
                str2 = str3;
                cloudMessageBean = cloudMessageBean2;
                z20 = z22;
                str = com.tplink.apps.network.notification.h.f44658b;
                i10 = i11;
            } else {
                cloudMessageBean = null;
                str = com.tplink.apps.network.notification.h.f44658b;
                str2 = str4;
                i10 = 0;
                z20 = false;
                z19 = false;
                z18 = false;
                z17 = false;
                z16 = false;
                z15 = false;
                z14 = false;
                z13 = false;
                z12 = false;
                z11 = false;
                z10 = false;
            }
            getIntent().putExtra(com.tplink.tpm5.component.quicksetup.view.common.c.f77928f, z15);
            getIntent().putExtra(com.tplink.tpm5.component.quicksetup.view.common.c.f77929g, z14);
            if (!z19 || this.f60735v1 == null) {
                if (!z18) {
                    if (z15 || z14 || z16 || z20 || z12 || z17) {
                        this.Y = z15;
                        if (z15 || z14 || z12 || z16) {
                            this.X.a0(str4, z12, z15);
                        } else if (!z20) {
                            this.X.f2(str4, false);
                        }
                    } else if (z11) {
                        this.X.i2(false);
                    } else if (z13) {
                        this.X.f2(str4, false);
                    } else if (i10 != 2) {
                        if (z10) {
                            this.X.Q(str4, str2);
                        } else if (cloudMessageBean != null) {
                            this.X.g2(cloudMessageBean.getDeviceId(), cloudMessageBean.getMessageType());
                            getIntent().putExtra(str, cloudMessageBean);
                        } else {
                            O3(intent);
                        }
                    }
                }
                E3();
            } else {
                this.f60735v1.b(new Intent(this, NetworkListActivity.class));
                Y4();
            }
            if (intent.getData() != null) {
                this.Z = intent.getData().getQueryParameter("page");
            }
            q3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c4(ActivityResult activityResult) {
        String stringExtra;
        if (activityResult.c() == -1 && activityResult.b() != null && (stringExtra = activityResult.b().getStringExtra(ThirdPartySubscribeActivity.f69807x1)) != null) {
            Intent intent = new Intent(this, VPNClientActivity.class);
            intent.putExtra(ThirdPartySubscribeActivity.f69807x1, stringExtra);
            intent.putExtra(ThirdPartySubscribeActivity.f69808y1, activityResult.b().getStringExtra(ThirdPartySubscribeActivity.f69808y1));
            startActivity(intent);
        }
    }

    /* access modifiers changed from: private */
    public void c5(yf.a<?> aVar) {
        if (aVar != null && aVar.b() != null) {
            String b10 = aVar.b();
            b10.hashCode();
            char c10 = 65535;
            switch (b10.hashCode()) {
                case 526346258:
                    if (b10.equals(e.f68384j)) {
                        c10 = 0;
                        break;
                    }
                    break;
                case 670166037:
                    if (b10.equals(e.L)) {
                        c10 = 1;
                        break;
                    }
                    break;
                case 1179053149:
                    if (b10.equals("dialog_flag_account_risk")) {
                        c10 = 2;
                        break;
                    }
                    break;
                case 1891827710:
                    if (b10.equals(e.f68392n)) {
                        c10 = 3;
                        break;
                    }
                    break;
                case 1934388395:
                    if (b10.equals(e.f68382i)) {
                        c10 = 4;
                        break;
                    }
                    break;
            }
            switch (c10) {
                case 0:
                case 3:
                    C3((AppVersionResult) aVar.a());
                    return;
                case 1:
                    T4((Boolean) aVar.a());
                    return;
                case 2:
                    L4((Boolean) aVar.a());
                    return;
                case 4:
                    M4((Boolean) aVar.a());
                    return;
                default:
                    return;
            }
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void e4(xf.a aVar) {
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f4(View view) {
        if (this.f60736x1 == null) {
            this.f60736x1 = new c();
        }
        if (!this.f60736x1.b(d.b("com/tplink/tpm5/component/dashboard/view/MainActivity", "lambda$requireSidebarMenuView$34", new Object[]{view}))) {
            v3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g4(View view) {
        if (this.f60736x1 == null) {
            this.f60736x1 = new c();
        }
        if (!this.f60736x1.b(d.b("com/tplink/tpm5/component/dashboard/view/MainActivity", "lambda$requireSidebarMenuView$35", new Object[]{view}))) {
            v3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h4(View view) {
        if (this.f60736x1 == null) {
            this.f60736x1 = new c();
        }
        if (!this.f60736x1.b(d.b("com/tplink/tpm5/component/dashboard/view/MainActivity", "lambda$requireSidebarMenuView$36", new Object[]{view}))) {
            v3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i4(View view) {
        if (this.f60736x1 == null) {
            this.f60736x1 = new c();
        }
        if (!this.f60736x1.b(d.b("com/tplink/tpm5/component/dashboard/view/MainActivity", "lambda$requireSidebarMenuView$37", new Object[]{view}))) {
            v3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j4(View view) {
        if (this.f60736x1 == null) {
            this.f60736x1 = new c();
        }
        if (!this.f60736x1.b(d.b("com/tplink/tpm5/component/dashboard/view/MainActivity", "lambda$requireSidebarMenuView$38", new Object[]{view}))) {
            A3(this.f60735v1, false);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k4(View view) {
        if (this.f60736x1 == null) {
            this.f60736x1 = new c();
        }
        if (!this.f60736x1.b(d.b("com/tplink/tpm5/component/dashboard/view/MainActivity", "lambda$requireSidebarMenuView$39", new Object[]{view}))) {
            x3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l4(View view) {
        if (this.f60736x1 == null) {
            this.f60736x1 = new c();
        }
        if (!this.f60736x1.b(d.b("com/tplink/tpm5/component/dashboard/view/MainActivity", "lambda$requireSidebarMenuView$40", new Object[]{view}))) {
            B3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m4(View view) {
        if (this.f60736x1 == null) {
            this.f60736x1 = new c();
        }
        if (!this.f60736x1.b(d.b("com/tplink/tpm5/component/dashboard/view/MainActivity", "lambda$requireSidebarMenuView$41", new Object[]{view}))) {
            z3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n4(View view) {
        if (this.f60736x1 == null) {
            this.f60736x1 = new c();
        }
        if (!this.f60736x1.b(d.b("com/tplink/tpm5/component/dashboard/view/MainActivity", "lambda$requireSidebarMenuView$42", new Object[]{view}))) {
            w3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o4(View view) {
        if (this.f60736x1 == null) {
            this.f60736x1 = new c();
        }
        if (!this.f60736x1.b(d.b("com/tplink/tpm5/component/dashboard/view/MainActivity", "lambda$requireSidebarMenuView$43", new Object[]{view}))) {
            y3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String p4() {
        return getString(R.string.dashboard_activate_to_change_network);
    }

    private void q3() {
        String str = this.Z;
        if (str == null || (!AppLinkPage.HOMESHIELD_CENTER.equals(str) && !AppLinkPage.HOMESHIELD_SECURITY.equals(this.Z) && !AppLinkPage.HOMESHIELD_PARENTAL_CONTROLS.equals(this.Z))) {
            this.Z = null;
            return;
        }
        J4();
        if (this.S.f81348h.getVisibility() == 0) {
            n<String, Bundle> b10 = rf.a.b(this.X.j0(this.Z), a.c.f59480z, this.X.i0(this.Z), this.X.h0(this.Z));
            R1((String) b10.f9452a, (Bundle) b10.f9453b);
            this.Z = null;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q4(DialogInterface dialogInterface, int i10) {
        VerifyAccountFragment.Z3(OperationType.TURN_ON_2FA).show(B0(), VerifyAccountFragment.class.getName());
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r4(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
        Q4();
    }

    private void s3() {
        if (getIntent() != null) {
            boolean booleanExtra = getIntent().getBooleanExtra(com.tplink.tpm5.component.quicksetup.view.common.c.f77928f, false);
            boolean booleanExtra2 = getIntent().getBooleanExtra(com.tplink.tpm5.component.quicksetup.view.common.c.f77929g, false);
            if (booleanExtra || booleanExtra2) {
                p.t().p(booleanExtra ? a.c.f59437r4 : a.c.f59443s4);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s4(DialogInterface dialogInterface) {
        this.f60734i1.remove("dialog_flag_account_risk");
        this.X.c2();
    }

    private void t3() {
        for (Map.Entry next : this.f60734i1.entrySet()) {
            if (next.getValue() != null) {
                ((androidx.appcompat.app.c) next.getValue()).dismiss();
            }
        }
        this.f60734i1.clear();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t4(DialogInterface dialogInterface) {
        this.f60734i1.remove(V1);
        this.X.u2();
    }

    @SuppressLint({"RestrictedApi"})
    private ViewGroup u3(NavigationView navigationView) {
        for (int i10 = 0; i10 < navigationView.getChildCount(); i10++) {
            View childAt = navigationView.getChildAt(i10);
            if (childAt instanceof NavigationMenuView) {
                return (ViewGroup) childAt;
            }
        }
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u4(androidx.appcompat.app.c cVar, View view) {
        if (this.f60736x1 == null) {
            this.f60736x1 = new c();
        }
        if (!this.f60736x1.b(d.b("com/tplink/tpm5/component/dashboard/view/MainActivity", "lambda$showAccountSubscriptionDialog$23", new Object[]{view}))) {
            this.X.Y();
            cVar.dismiss();
        }
    }

    private void v3() {
        sk.c.k().v(a.b.Z0, "ActionClick", a.c.Y3);
        z1().postDelayed(new k2(this), 100);
        K1(AccountActivity.class);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void v4(androidx.appcompat.app.c cVar, View view) {
        if (f60731v2 == null) {
            f60731v2 = new c();
        }
        if (!f60731v2.b(d.b("com/tplink/tpm5/component/dashboard/view/MainActivity", "lambda$showAccountSubscriptionDialog$24", new Object[]{view}))) {
            cVar.dismiss();
        }
    }

    private void w3() {
        sk.c.k().v(a.b.Z0, "ActionClick", a.c.f59347c4);
        z1().postDelayed(new z1(this), 100);
        K1(AppSettingsActivity.class);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w4(androidx.appcompat.app.c cVar) {
        View findViewById = cVar.findViewById(R.id.btn_positive);
        View findViewById2 = cVar.findViewById(R.id.btn_negative);
        if (findViewById != null) {
            findViewById.setOnClickListener(new a2(this, cVar));
        }
        if (findViewById2 != null) {
            findViewById2.setOnClickListener(new b2(cVar));
        }
    }

    private void x3() {
        z1().postDelayed(new m2(this), 100);
        n<String, Bundle> a10 = rf.a.a(this.X.j1() ? "homepage" : "pkgmgr", a.c.f59474y, this.X.j1() ? a.c.M3 : a.c.L3);
        R1((String) a10.f9452a, (Bundle) a10.f9453b);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x4(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
        Intent intent = new Intent(this, LoginActivity.class);
        intent.addFlags(32768);
        startActivity(intent);
        p.t().o0(a.d.f59564n);
    }

    private void y3() {
        z1().postDelayed(new v0(this), 100);
        if (this.X.i1()) {
            this.X.m2();
            this.X.l2(false);
        }
        sk.c.k().v(a.b.Z0, "ActionClick", "discover");
        K1(DiscoverActivity.class);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y4(DialogInterface dialogInterface) {
        this.f60734i1.remove(f60729b2);
        this.X.u2();
    }

    private void z3() {
        sk.c.k().v(a.b.Z0, "ActionClick", a.c.f59340b4);
        z1().postDelayed(new c2(this), 100);
        K1(FeedBackWebActivity.class);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z4(DialogInterface dialogInterface, int i10) {
        this.X.u2();
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        N3();
        this.X = (d1) new w0((a1) this, (w0.b) new com.tplink.tpm5.component.core.b((FragmentActivity) this)).a(d1.class);
        L3();
        U4();
        b5(getIntent());
        sk.c.k().u(a.b.A0, a.C0470a.U3);
        W4();
        com.tplink.tpm5.component.account.iac.g.A(this.X.j1(), this.X.w0(), new d2(this));
    }

    public void onBackPressed() {
        T t10 = this.J;
        if (t10 != null && ((x1) t10).f86327c.C(d0.f9814b)) {
            ((x1) this.J).f86327c.d(d0.f9814b);
        } else if (!com.tplink.apps.architecture.f.c(this)) {
            moveTaskToBack(true);
        }
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        t3();
        d1 d1Var = this.X;
        if (d1Var != null) {
            d1Var.u0().o(this.f60733b1);
        }
        super.onDestroy();
    }

    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        return i10 == 82 || super.onKeyDown(i10, keyEvent);
    }

    /* access modifiers changed from: protected */
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        b5(intent);
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        I4();
        return false;
    }

    /* access modifiers changed from: protected */
    @androidx.annotation.Nullable
    /* renamed from: r3 */
    public x1 t1(@androidx.annotation.Nullable Bundle bundle) {
        return x1.c(getLayoutInflater());
    }
}
