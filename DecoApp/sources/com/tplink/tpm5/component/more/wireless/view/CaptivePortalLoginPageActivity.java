package com.tplink.tpm5.component.more.wireless.view;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.TranslateAnimation;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.n;
import androidx.core.view.p0;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.g;
import com.bumptech.glide.request.h;
import com.bumptech.glide.request.target.p;
import com.bumptech.glide.signature.e;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.wireless.bean.CaptivePortalPreviewBean;
import com.tplink.tpm5.component.more.wireless.repository.bo.CaptivePortalBean;
import com.tplink.tpm5.component.more.wireless.viewmodel.a0;
import com.tplink.tpm5.util.glide.f;
import com.tplink.tpm5.util.spannable.d;
import gk.r0;
import nk.b;
import sb.c;

public class CaptivePortalLoginPageActivity extends BaseActivity {

    /* renamed from: y1  reason: collision with root package name */
    public static final String f71087y1 = "login_page_bean";
    private r0 Q;
    private a0 S;
    private MenuItem W = null;
    private Integer X = null;
    private Long Y = null;
    private Bitmap Z = null;

    /* renamed from: b1  reason: collision with root package name */
    private n<Long, Bitmap> f71088b1 = null;

    /* renamed from: i1  reason: collision with root package name */
    private boolean f71089i1 = true;

    /* renamed from: v1  reason: collision with root package name */
    private boolean f71090v1 = true;

    /* renamed from: x1  reason: collision with root package name */
    private c f71091x1;

    class a implements g<Drawable> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ImageView f71092a;

        a(ImageView imageView) {
            this.f71092a = imageView;
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void d() {
            CaptivePortalLoginPageActivity.this.K2(false);
        }

        public boolean b(@Nullable GlideException glideException, Object obj, p pVar, boolean z10) {
            return false;
        }

        /* renamed from: e */
        public boolean c(Drawable drawable, Object obj, p<Drawable> pVar, DataSource dataSource, boolean z10) {
            this.f71092a.post(new s1(this));
            return false;
        }
    }

    private void A3(CaptivePortalBean.LoginPageBean loginPageBean) {
        if (loginPageBean != null && loginPageBean.getButton() != null) {
            this.Q.f84893i.setText(loginPageBean.getButton().getText());
            if (loginPageBean.getButton().getBgColor() != null) {
                this.Q.f84893i.setBackgroundTintList(ColorStateList.valueOf(this.S.w(loginPageBean.getButton().getBgColor())));
            }
        }
    }

    private void B3(CaptivePortalBean.LoginPageBean loginPageBean) {
        if (loginPageBean != null && loginPageBean.getLogo() != null) {
            this.Q.f84899o.setSelected(!loginPageBean.getLogo().isSupported());
            this.Q.f84899o.setEnabled(loginPageBean.getLogo().isSupported());
            if ("custom".equals(loginPageBean.getLogo().getType()) && loginPageBean.getLogoCustomImage() != null) {
                n3(loginPageBean.getLogoCustomImage(), this.Q.f84899o);
            } else if ("default".equals(loginPageBean.getLogo().getType())) {
                this.Q.f84899o.setImageResource(R.mipmap.ic_tp_link_logo);
            }
        }
    }

    /* access modifiers changed from: private */
    public void C3(CaptivePortalBean.LoginPageBean loginPageBean) {
        B3(loginPageBean);
        F3(loginPageBean);
        A3(loginPageBean);
        E3(loginPageBean);
        z3(loginPageBean);
        D3(O1());
    }

    private void D3(boolean z10) {
        MenuItem menuItem = this.W;
        if (menuItem != null) {
            p0.q(menuItem, e.a.a(this, z10 ? R.color.tpds_color_text_color_primary : R.color.tpds_color_text_color_secondary));
            this.W.setEnabled(z10);
        }
    }

    private void E3(CaptivePortalBean.LoginPageBean loginPageBean) {
        if (loginPageBean != null && loginPageBean.getTerms() != null) {
            if (loginPageBean.getTerms().isEnable()) {
                this.Q.f84900p.setVisibility(0);
                this.Q.f84888d.setVisibility(8);
                return;
            }
            this.Q.f84900p.setVisibility(8);
            this.Q.f84888d.setVisibility(0);
        }
    }

    private void F3(CaptivePortalBean.LoginPageBean loginPageBean) {
        if (loginPageBean != null && loginPageBean.getTitle() != null) {
            this.Q.f84898n.setText(loginPageBean.getTitle().getText());
            if (loginPageBean.getTitle().getColor() != null) {
                this.Q.f84898n.setTextColor(this.S.w(loginPageBean.getTitle().getColor()));
            }
        }
    }

    private void L2() {
        if (this.S.K()) {
            n<Long, Bitmap> nVar = this.f71088b1;
            if (nVar == null || ((Long) nVar.f9452a).longValue() < this.Y.longValue()) {
                K2(true);
            } else {
                M2();
            }
        }
    }

    private void M2() {
        CaptivePortalPreviewBean n10 = this.S.n();
        n10.setAllPageDetailBitmap((Bitmap) this.f71088b1.f9453b);
        ij.a aVar = new ij.a();
        aVar.i(n10);
        Bundle bundle = new Bundle();
        bundle.putBinder(CaptivePortalPreviewActivity.f71116v1, aVar);
        Intent intent = new Intent(this, CaptivePortalPreviewActivity.class);
        intent.putExtras(bundle);
        startActivity(intent);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0075  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x00cc  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void N2(androidx.core.util.n<java.lang.String, java.lang.Integer> r10) {
        /*
            r9 = this;
            if (r10 == 0) goto L_0x00e0
            F r0 = r10.f9452a
            if (r0 == 0) goto L_0x00e0
            S r1 = r10.f9453b
            if (r1 != 0) goto L_0x000c
            goto L_0x00e0
        L_0x000c:
            java.lang.String r0 = (java.lang.String) r0
            r0.hashCode()
            int r1 = r0.hashCode()
            java.lang.String r2 = "title"
            java.lang.String r3 = "terms"
            java.lang.String r4 = "button"
            r5 = -1
            r6 = 2
            r7 = 0
            r8 = 1
            switch(r1) {
                case -1377687758: goto L_0x0036;
                case 110250375: goto L_0x002d;
                case 110371416: goto L_0x0024;
                default: goto L_0x0022;
            }
        L_0x0022:
            r0 = r5
            goto L_0x003e
        L_0x0024:
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L_0x002b
            goto L_0x0022
        L_0x002b:
            r0 = r6
            goto L_0x003e
        L_0x002d:
            boolean r0 = r0.equals(r3)
            if (r0 != 0) goto L_0x0034
            goto L_0x0022
        L_0x0034:
            r0 = r8
            goto L_0x003e
        L_0x0036:
            boolean r0 = r0.equals(r4)
            if (r0 != 0) goto L_0x003d
            goto L_0x0022
        L_0x003d:
            r0 = r7
        L_0x003e:
            switch(r0) {
                case 0: goto L_0x0066;
                case 1: goto L_0x0052;
                case 2: goto L_0x0042;
                default: goto L_0x0041;
            }
        L_0x0041:
            goto L_0x006b
        L_0x0042:
            gk.r0 r0 = r9.Q
            android.widget.TextView r0 = r0.f84898n
        L_0x0046:
            S r1 = r10.f9453b
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            r9.l3(r0, r1)
            goto L_0x006b
        L_0x0052:
            gk.r0 r0 = r9.Q
            com.tplink.design.list.TPSingleLineItemView r0 = r0.f84900p
            int r0 = r0.getVisibility()
            if (r0 != 0) goto L_0x0061
            gk.r0 r0 = r9.Q
            com.tplink.design.list.TPSingleLineItemView r0 = r0.f84900p
            goto L_0x0046
        L_0x0061:
            gk.r0 r0 = r9.Q
            android.widget.Button r0 = r0.f84886b
            goto L_0x0046
        L_0x0066:
            gk.r0 r0 = r9.Q
            android.widget.Button r0 = r0.f84893i
            goto L_0x0046
        L_0x006b:
            S r0 = r10.f9453b
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            if (r0 <= 0) goto L_0x00cc
            r9.q3(r7)
            F r10 = r10.f9452a
            java.lang.String r10 = (java.lang.String) r10
            int r0 = r10.hashCode()
            r1 = 3
            switch(r0) {
                case -1377687758: goto L_0x00a9;
                case -1332194002: goto L_0x009f;
                case 3327403: goto L_0x0095;
                case 110250375: goto L_0x008d;
                case 110371416: goto L_0x0085;
                default: goto L_0x0084;
            }
        L_0x0084:
            goto L_0x00b0
        L_0x0085:
            boolean r10 = r10.equals(r2)
            if (r10 == 0) goto L_0x00b0
            r5 = r8
            goto L_0x00b0
        L_0x008d:
            boolean r10 = r10.equals(r3)
            if (r10 == 0) goto L_0x00b0
            r5 = r1
            goto L_0x00b0
        L_0x0095:
            java.lang.String r0 = "logo"
            boolean r10 = r10.equals(r0)
            if (r10 == 0) goto L_0x00b0
            r5 = r7
            goto L_0x00b0
        L_0x009f:
            java.lang.String r0 = "background"
            boolean r10 = r10.equals(r0)
            if (r10 == 0) goto L_0x00b0
            r5 = 4
            goto L_0x00b0
        L_0x00a9:
            boolean r10 = r10.equals(r4)
            if (r10 == 0) goto L_0x00b0
            r5 = r6
        L_0x00b0:
            if (r5 == 0) goto L_0x00c8
            if (r5 == r8) goto L_0x00c4
            if (r5 == r6) goto L_0x00c0
            if (r5 == r1) goto L_0x00b9
            goto L_0x00e0
        L_0x00b9:
            r9.o3(r8)
            r9.x3(r8)
            goto L_0x00e0
        L_0x00c0:
            r9.p3(r8)
            goto L_0x00e0
        L_0x00c4:
            r9.y3(r8)
            goto L_0x00e0
        L_0x00c8:
            r9.w3(r8)
            goto L_0x00e0
        L_0x00cc:
            boolean r10 = r9.f71089i1
            if (r10 == 0) goto L_0x00dd
            gk.r0 r10 = r9.Q
            androidx.constraintlayout.widget.ConstraintLayout r10 = r10.f84892h
            com.tplink.tpm5.component.more.wireless.view.j1 r0 = new com.tplink.tpm5.component.more.wireless.view.j1
            r0.<init>(r9)
            r10.post(r0)
            goto L_0x00e0
        L_0x00dd:
            r9.q3(r8)
        L_0x00e0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.wireless.view.CaptivePortalLoginPageActivity.N2(androidx.core.util.n):void");
    }

    /* access modifiers changed from: private */
    public void O2(n<String, CaptivePortalBean.LoginPageBean> nVar) {
        F f10;
        if (nVar != null && (f10 = nVar.f9452a) != null && nVar.f9453b != null) {
            String str = (String) f10;
            str.hashCode();
            char c10 = 65535;
            switch (str.hashCode()) {
                case -1377687758:
                    if (str.equals(a0.B)) {
                        c10 = 0;
                        break;
                    }
                    break;
                case -1332194002:
                    if (str.equals("background")) {
                        c10 = 1;
                        break;
                    }
                    break;
                case 3327403:
                    if (str.equals(a0.f71687z)) {
                        c10 = 2;
                        break;
                    }
                    break;
                case 110250375:
                    if (str.equals(a0.C)) {
                        c10 = 3;
                        break;
                    }
                    break;
                case 110371416:
                    if (str.equals("title")) {
                        c10 = 4;
                        break;
                    }
                    break;
            }
            switch (c10) {
                case 0:
                    A3((CaptivePortalBean.LoginPageBean) nVar.f9453b);
                    break;
                case 1:
                    z3((CaptivePortalBean.LoginPageBean) nVar.f9453b);
                    break;
                case 2:
                    B3((CaptivePortalBean.LoginPageBean) nVar.f9453b);
                    break;
                case 3:
                    E3((CaptivePortalBean.LoginPageBean) nVar.f9453b);
                    break;
                case 4:
                    F3((CaptivePortalBean.LoginPageBean) nVar.f9453b);
                    break;
            }
            this.f71089i1 = true;
            D3(O1());
        }
    }

    private void P2() {
        ij.a aVar = (ij.a) getIntent().getExtras().getBinder("login_page_bean");
        this.f71090v1 = aVar.e() == null || aVar.e().booleanValue();
        this.S.E(aVar.c());
    }

    private void Q2() {
        l2(R.string.captive_portal_login_page);
        this.Q.f84897m.setTitleText("••••••••");
        this.Q.f84897m.getTitle().setImportantForAccessibility(2);
        this.Q.f84897m.setVisibility(this.f71090v1 ? 0 : 8);
        this.Q.f84900p.getActionRadio().setClickable(false);
        this.Q.f84900p.getTitle().setMaxLines(Integer.MAX_VALUE);
        this.Q.f84900p.setTitleText((CharSequence) d.H().p(this, R.string.captive_portal_login_page_terms_privacy, getString(R.string.about_item_title_terms), true, b.r(this), b.u(this), new v0()));
        this.Q.f84899o.setOnClickListener(new w0(this));
        com.tplink.design.util.accessibility.g.g(this.Q.f84899o).g().r(new x0(this)).h(new y0(this));
        this.Q.f84898n.setOnClickListener(new z0(this));
        com.tplink.design.util.accessibility.g.g(this.Q.f84898n).g().r(new a1(this)).h(new b1(this));
        this.Q.f84893i.setOnClickListener(new c1(this));
        com.tplink.design.util.accessibility.g.g(this.Q.f84893i).g().r(new d1(this)).h(new e1(this));
        this.Q.f84886b.setOnClickListener(new g1(this));
        com.tplink.design.util.accessibility.g.g(this.Q.f84886b).g().r(new k1(this)).h(new l1(this));
        this.Q.f84900p.setOnClickListener(new m1(this));
        com.tplink.design.util.accessibility.g.g(this.Q.f84900p).g().r(new n1(this)).h(new o1(this));
        this.Q.f84891g.setOnClickListener(new p1(this));
        com.tplink.design.util.accessibility.g.g(this.Q.f84891g).g().r(new q1(this)).h(new r1(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R2() {
        K2(false);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void S2(View view) {
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T2(View view) {
        if (this.f71091x1 == null) {
            this.f71091x1 = new c();
        }
        if (!this.f71091x1.b(sb.d.b("com/tplink/tpm5/component/more/wireless/view/CaptivePortalLoginPageActivity", "lambda$initView$1", new Object[]{view}))) {
            u3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U2(View view) {
        if (this.f71091x1 == null) {
            this.f71091x1 = new c();
        }
        if (!this.f71091x1.b(sb.d.b("com/tplink/tpm5/component/more/wireless/view/CaptivePortalLoginPageActivity", "lambda$initView$10", new Object[]{view}))) {
            v3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String V2() {
        return com.tplink.design.util.accessibility.g.s(getString(R.string.about_item_title_terms), getString(R.string.common_disabled));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String W2() {
        return getString(R.string.mp_qos_dpi_activate_to_edit);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X2(View view) {
        if (this.f71091x1 == null) {
            this.f71091x1 = new c();
        }
        if (!this.f71091x1.b(sb.d.b("com/tplink/tpm5/component/more/wireless/view/CaptivePortalLoginPageActivity", "lambda$initView$13", new Object[]{view}))) {
            v3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String Y2() {
        return com.tplink.design.util.accessibility.g.s(getString(R.string.about_item_title_terms), getString(R.string.common_enabled));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String Z2() {
        return getString(R.string.mp_qos_dpi_activate_to_edit);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a3(View view) {
        if (this.f71091x1 == null) {
            this.f71091x1 = new c();
        }
        if (!this.f71091x1.b(sb.d.b("com/tplink/tpm5/component/more/wireless/view/CaptivePortalLoginPageActivity", "lambda$initView$16", new Object[]{view}))) {
            r3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String b3() {
        return com.tplink.design.util.accessibility.g.s(getString(R.string.captive_portal_background_label), getString(R.string.common_enabled));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String c3() {
        return getString(R.string.mp_qos_dpi_activate_to_edit);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String d3() {
        return getString(R.string.captive_portal_logo_label);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String e3() {
        return getString(R.string.mp_qos_dpi_activate_to_edit);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f3(View view) {
        if (this.f71091x1 == null) {
            this.f71091x1 = new c();
        }
        if (!this.f71091x1.b(sb.d.b("com/tplink/tpm5/component/more/wireless/view/CaptivePortalLoginPageActivity", "lambda$initView$4", new Object[]{view}))) {
            t3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String g3() {
        return com.tplink.design.util.accessibility.g.s(getString(R.string.captive_portal_title_label), this.Q.f84898n.getText().toString());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String h3() {
        return getString(R.string.mp_qos_dpi_activate_to_edit);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i3(View view) {
        if (this.f71091x1 == null) {
            this.f71091x1 = new c();
        }
        if (!this.f71091x1.b(sb.d.b("com/tplink/tpm5/component/more/wireless/view/CaptivePortalLoginPageActivity", "lambda$initView$7", new Object[]{view}))) {
            s3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String j3() {
        return com.tplink.design.util.accessibility.g.s(getString(R.string.common_button), this.Q.f84893i.getText().toString());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String k3() {
        return getString(R.string.mp_qos_dpi_activate_to_edit);
    }

    private void l3(View view, int i10) {
        if (i10 > 0) {
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            int i11 = (int) (getResources().getDisplayMetrics().density * 16.0f);
            Integer valueOf = Integer.valueOf((((iArr[1] + view.getHeight()) + i10) - com.tplink.libtputility.platform.a.f(this)) + i11);
            this.X = valueOf;
            if (valueOf.intValue() >= i11) {
                m3(this.X.intValue());
                return;
            }
        } else {
            Integer num = this.X;
            if (num != null) {
                m3(-num.intValue());
            } else {
                return;
            }
        }
        this.X = null;
    }

    private void n3(CaptivePortalBean.CustomImageBean customImageBean, ImageView imageView) {
        com.tplink.tpm5.util.glide.c<Drawable> q02;
        h hVar = (h) ((h) new h().z0(Integer.MIN_VALUE)).K0(new e(customImageBean.getImageMd5()));
        a aVar = new a(imageView);
        String D = this.S.D(customImageBean.getImage());
        if (!TextUtils.isEmpty(D)) {
            q02 = com.tplink.tpm5.util.glide.a.m(this).l(f7.a.e(D));
        } else if (customImageBean.getImageUrl() != null) {
            q02 = com.tplink.tpm5.util.glide.a.m(this).o(new f(customImageBean.getImageUrl()));
        } else {
            return;
        }
        q02.a(hVar).x1(aVar).u1(imageView);
    }

    private void o3(boolean z10) {
        this.Q.f84887c.setSelected(!z10);
    }

    private void p3(boolean z10) {
        this.Q.f84894j.setSelected(!z10);
    }

    private void q3(boolean z10) {
        w3(z10);
        y3(z10);
        p3(z10);
        o3(z10);
        x3(z10);
    }

    private void r3() {
        CaptivePortalLoginPageSettingFragment.F3("background").show(B0(), "LoginPageBackgroundFragment");
    }

    private void s3() {
        CaptivePortalLoginPageSettingFragment.F3(a0.B).show(B0(), "LoginPageButtonFragment");
    }

    private void t3() {
        CaptivePortalLoginPageSettingFragment.F3("title").show(B0(), "LoginPageLogoContentFragment");
    }

    private void u3() {
        new CaptivePortalLoginPageLogoSettingFragment().show(B0(), "LoginPageLogoFragment");
    }

    private void v3() {
        new CaptivePortalLoginPageTermsSettingFragment().show(B0(), "LoginPageTermsFragment");
    }

    private void w3(boolean z10) {
        if (this.S.L()) {
            this.Q.f84899o.setSelected(!z10);
        }
    }

    private void x3(boolean z10) {
        this.Q.f84900p.setSelected(!z10);
    }

    private void y3(boolean z10) {
        int paddingLeft = this.Q.f84898n.getPaddingLeft();
        int paddingRight = this.Q.f84898n.getPaddingRight();
        int paddingTop = this.Q.f84898n.getPaddingTop();
        int paddingBottom = this.Q.f84898n.getPaddingBottom();
        this.Q.f84898n.setSelected(!z10);
        this.Q.f84898n.setPadding(paddingLeft, paddingTop, paddingRight, paddingBottom);
    }

    private void z3(CaptivePortalBean.LoginPageBean loginPageBean) {
        if (loginPageBean != null && loginPageBean.getBackground() != null) {
            if (!loginPageBean.getBackground().isSupportImage() || !CaptivePortalBean.BackgroundType.IMAGE.equals(loginPageBean.getBackground().getType())) {
                if (loginPageBean.getBackground().getBgColor() != null) {
                    this.Q.f84890f.setImageDrawable((Drawable) null);
                    this.Q.f84890f.setBackgroundColor(this.S.w(loginPageBean.getBackground().getBgColor()));
                }
            } else if (loginPageBean.getBackgroundCustomImage() != null) {
                n3(loginPageBean.getBackgroundCustomImage(), this.Q.f84890f);
            }
        }
    }

    public void K2(boolean z10) {
        this.Y = Long.valueOf(System.currentTimeMillis());
        Bitmap bitmap = this.Z;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.Z.recycle();
            this.Z = null;
        }
        this.Z = Bitmap.createBitmap(this.Q.f84892h.getWidth(), this.Q.f84892h.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(this.Z);
        canvas.drawColor(0);
        q3(false);
        this.Q.f84892h.draw(canvas);
        this.f71088b1 = new n<>(Long.valueOf(System.currentTimeMillis()), this.Z);
        this.f71089i1 = false;
        q3(true);
        if (z10) {
            M2();
        }
    }

    /* access modifiers changed from: protected */
    public boolean O1() {
        return this.S.I();
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.S = (a0) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(a0.class);
        if (bundle == null || !bundle.getBoolean("mCacheBeanSaveState", false)) {
            P2();
        } else {
            this.f71090v1 = bundle.getBoolean("isShowPassword", true);
            bundle.putBoolean("mCacheBeanSaveState", false);
        }
        this.S.A().j(this, new f1(this));
        this.S.z().j(this, new h1(this));
        this.S.s().j(this, new i1(this));
        Q2();
    }

    public void m3(int i10) {
        TranslateAnimation translateAnimation;
        if (i10 != 0) {
            if (i10 > 0) {
                float f10 = (float) (-i10);
            } else {
                translateAnimation = new TranslateAnimation(0.0f, 0.0f, (float) i10, 0.0f);
            }
            translateAnimation.setDuration(500);
            translateAnimation.setFillEnabled(true);
            translateAnimation.setFillAfter(true);
            translateAnimation.setInterpolator(new AccelerateDecelerateInterpolator());
            this.Q.f84901q.startAnimation(translateAnimation);
        }
    }

    public void onBackPressed() {
        if (O1()) {
            Z1();
            return;
        }
        ij.a aVar = new ij.a();
        aVar.h(this.S.y());
        Bundle bundle = new Bundle();
        bundle.putBinder("login_page_bean", aVar);
        Intent intent = new Intent();
        intent.putExtras(bundle);
        setResult(-1, intent);
        finish();
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_captive_portal_login_page, menu);
        this.W = menu.findItem(R.id.menu_save);
        D3(O1());
        return true;
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        Bitmap bitmap = this.Z;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.Z.recycle();
            this.Z = null;
        }
        super.onDestroy();
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        com.tplink.libtputility.platform.a.m(this);
        if (menuItem.getItemId() == 16908332) {
            onBackPressed();
            return true;
        } else if (menuItem.getItemId() == R.id.menu_save) {
            this.S.f0();
            D3(O1());
            return true;
        } else if (menuItem.getItemId() != R.id.menu_display) {
            return super.onOptionsItemSelected(menuItem);
        } else {
            L2();
            return true;
        }
    }

    /* access modifiers changed from: protected */
    public void onSaveInstanceState(@NonNull Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("mCacheBeanSaveState", true);
        bundle.putBoolean("isShowPassword", this.f71090v1);
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable Bundle bundle) {
        r0 c10 = r0.c(getLayoutInflater());
        this.Q = c10;
        setContentView((View) c10.getRoot());
    }
}
