package com.tplink.tpm5.component.parentalcontrol.tm.view.insight;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.google.android.material.appbar.AppBarLayout;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.button.TPIndeterminateProgressButton;
import com.tplink.design.dialog.b;
import com.tplink.design.extentions.f;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.text.TPTextView;
import com.tplink.design.util.accessibility.g;
import com.tplink.libtputility.platform.a;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.bean.ParentalControlInsightAnalysisBean;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.parentalcontrol.tm.adapter.x;
import com.tplink.tpm5.component.parentalcontrol.tm.bean.d;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.InsightBean;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerBean;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.result.OwnerObtainInsightResult;
import com.tplink.tpm5.component.parentalcontrol.tm.view.ParentControlTMProfileInfoActivity;
import com.tplink.tpm5.component.parentalcontrol.tm.view.ParentControlTMProfileSettingFragment;
import com.tplink.tpm5.component.parentalcontrol.tm.view.base.ParentControlTMBaseActivity;
import com.tplink.tpm5.component.parentalcontrol.tm.viewmodel.o;
import com.tplink.tpm5.widget.AppBarStateChangeListener;
import gk.c5;
import gk.ng;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.TimeZone;
import org.jetbrains.annotations.Nullable;
import sb.c;

public class ParentControlTMInsightsActivity extends ParentControlTMBaseActivity {
    private String V1 = "";
    /* access modifiers changed from: private */
    public c5 X;
    private o Y;
    private OwnerObtainInsightResult Z;

    /* renamed from: b1  reason: collision with root package name */
    private x f76024b1;

    /* renamed from: b2  reason: collision with root package name */
    private c f76025b2;

    /* renamed from: i1  reason: collision with root package name */
    private final List<d> f76026i1 = new ArrayList();

    /* renamed from: v1  reason: collision with root package name */
    private boolean f76027v1 = false;

    /* renamed from: x1  reason: collision with root package name */
    private ParentalControlInsightAnalysisBean f76028x1;

    /* renamed from: y1  reason: collision with root package name */
    private long f76029y1;

    /* access modifiers changed from: private */
    public /* synthetic */ void A3(View view) {
        if (this.f76025b2 == null) {
            this.f76025b2 = new c();
        }
        if (!this.f76025b2.b(sb.d.b("com/tplink/tpm5/component/parentalcontrol/tm/view/insight/ParentControlTMInsightsActivity", "lambda$initDateView$17", new Object[]{view}))) {
            h4(4);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B3(View view) {
        if (this.f76025b2 == null) {
            this.f76025b2 = new c();
        }
        if (!this.f76025b2.b(sb.d.b("com/tplink/tpm5/component/parentalcontrol/tm/view/insight/ParentControlTMInsightsActivity", "lambda$initDateView$18", new Object[]{view}))) {
            h4(3);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C3(View view) {
        if (this.f76025b2 == null) {
            this.f76025b2 = new c();
        }
        if (!this.f76025b2.b(sb.d.b("com/tplink/tpm5/component/parentalcontrol/tm/view/insight/ParentControlTMInsightsActivity", "lambda$initDateView$19", new Object[]{view}))) {
            h4(2);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D3(View view) {
        if (this.f76025b2 == null) {
            this.f76025b2 = new c();
        }
        if (!this.f76025b2.b(sb.d.b("com/tplink/tpm5/component/parentalcontrol/tm/view/insight/ParentControlTMInsightsActivity", "lambda$initDateView$20", new Object[]{view}))) {
            h4(1);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E3(View view) {
        if (this.f76025b2 == null) {
            this.f76025b2 = new c();
        }
        if (!this.f76025b2.b(sb.d.b("com/tplink/tpm5/component/parentalcontrol/tm/view/insight/ParentControlTMInsightsActivity", "lambda$initDateView$21", new Object[]{view}))) {
            h4(0);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F3(View view) {
        if (this.f76025b2 == null) {
            this.f76025b2 = new c();
        }
        if (!this.f76025b2.b(sb.d.b("com/tplink/tpm5/component/parentalcontrol/tm/view/insight/ParentControlTMInsightsActivity", "lambda$initDateView$8", new Object[]{view}))) {
            h4(6);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G3(View view) {
        if (this.f76025b2 == null) {
            this.f76025b2 = new c();
        }
        if (!this.f76025b2.b(sb.d.b("com/tplink/tpm5/component/parentalcontrol/tm/view/insight/ParentControlTMInsightsActivity", "lambda$initDateView$9", new Object[]{view}))) {
            h4(5);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I3(Boolean bool) {
        if (bool != null && !bool.booleanValue()) {
            this.f76027v1 = true;
            this.X.f80947v.setTitleText(getString(R.string.parent_control_top_visit, new Object[]{getString(R.string.parent_control_filter_website)}));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J3(OwnerObtainInsightResult ownerObtainInsightResult) {
        if (ownerObtainInsightResult != null && !TextUtils.isEmpty(this.W.getOwnerId()) && this.W.getOwnerId().equals(ownerObtainInsightResult.getOwnerId())) {
            this.Z = ownerObtainInsightResult;
            h4(0);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K3(Boolean bool) {
        if (bool == null) {
            return;
        }
        if (bool.booleanValue()) {
            this.X.f80930e.O();
            g4();
            return;
        }
        com.tplink.apps.feature.parentalcontrols.athome.utils.d.w(getString(R.string.common_failed), this.X.getRoot());
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x00b5, code lost:
        if (r9.f76027v1 != false) goto L_0x00be;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x00ba, code lost:
        if (r9.f76027v1 != false) goto L_0x00be;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ void L3(java.lang.Integer r10) {
        /*
            r9 = this;
            r0 = 2131958635(0x7f131b6b, float:1.9553888E38)
            java.lang.String r1 = r9.getString(r0)
            r2 = 2131958636(0x7f131b6c, float:1.955389E38)
            java.lang.String r3 = r9.getString(r2)
            com.tplink.design.dialog.b.d()
            r4 = 2131958413(0x7f131a8d, float:1.9553437E38)
            r5 = 2131958408(0x7f131a88, float:1.9553427E38)
            if (r10 == 0) goto L_0x00b8
            int r6 = r10.intValue()
            r7 = 0
            r8 = 1
            if (r6 != 0) goto L_0x003b
            java.lang.Object[] r10 = new java.lang.Object[r8]
            boolean r0 = r9.f76027v1
            if (r0 == 0) goto L_0x0028
            goto L_0x0029
        L_0x0028:
            r1 = r3
        L_0x0029:
            r10[r7] = r1
            r0 = 2131958414(0x7f131a8e, float:1.955344E38)
            java.lang.String r10 = r9.getString(r0, r10)
            r0 = 0
            com.tplink.design.dialog.b.u(r9, r0, r10)
            r9.e4()
            goto L_0x00cb
        L_0x003b:
            int r1 = r10.intValue()
            r3 = -3401(0xfffffffffffff2b7, float:NaN)
            if (r1 != r3) goto L_0x0091
            r10 = 2131958646(0x7f131b76, float:1.955391E38)
            java.lang.String r10 = r9.getString(r10)
            r0 = 2131958638(0x7f131b6e, float:1.9553894E38)
            java.lang.String r0 = r9.getString(r0)
            r1 = 2
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = ""
            r2.append(r3)
            com.tplink.tpm5.component.parentalcontrol.tm.viewmodel.o r3 = r9.Y
            int r3 = r3.w()
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1[r7] = r2
            boolean r2 = r9.f76027v1
            if (r2 == 0) goto L_0x0072
            goto L_0x0073
        L_0x0072:
            r10 = r0
        L_0x0073:
            r1[r8] = r10
            r10 = 2131958415(0x7f131a8f, float:1.9553442E38)
            java.lang.String r10 = r9.getString(r10, r1)
        L_0x007c:
            gk.c5 r0 = r9.X
            androidx.coordinatorlayout.widget.CoordinatorLayout r0 = r0.getRoot()
            com.tplink.apps.feature.parentalcontrols.athome.utils.d.w(r10, r0)
            com.tplink.tpm5.component.parentalcontrol.tm.viewmodel.o r10 = r9.Y
            com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerBean r0 = r9.W
            java.lang.String r0 = r0.getOwnerId()
            r10.J(r0)
            goto L_0x00cb
        L_0x0091:
            int r10 = r10.intValue()
            r1 = -3403(0xfffffffffffff2b5, float:NaN)
            if (r10 != r1) goto L_0x00b3
            java.lang.String r10 = r9.getString(r0)
            java.lang.String r0 = r9.getString(r2)
            java.lang.Object[] r1 = new java.lang.Object[r8]
            boolean r2 = r9.f76027v1
            if (r2 == 0) goto L_0x00a8
            goto L_0x00a9
        L_0x00a8:
            r10 = r0
        L_0x00a9:
            r1[r7] = r10
            r10 = 2131958412(0x7f131a8c, float:1.9553435E38)
            java.lang.String r10 = r9.getString(r10, r1)
            goto L_0x007c
        L_0x00b3:
            boolean r10 = r9.f76027v1
            if (r10 == 0) goto L_0x00bd
            goto L_0x00be
        L_0x00b8:
            boolean r10 = r9.f76027v1
            if (r10 == 0) goto L_0x00bd
            goto L_0x00be
        L_0x00bd:
            r4 = r5
        L_0x00be:
            java.lang.String r10 = r9.getString(r4)
            gk.c5 r0 = r9.X
            androidx.coordinatorlayout.widget.CoordinatorLayout r0 = r0.getRoot()
            com.tplink.apps.feature.parentalcontrols.athome.utils.d.w(r10, r0)
        L_0x00cb:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.parentalcontrol.tm.view.insight.ParentControlTMInsightsActivity.L3(java.lang.Integer):void");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M3(Boolean bool) {
        String string = getString(R.string.parent_control_website);
        String string2 = getString(R.string.parent_control_website_app);
        b.d();
        if (bool == null || !bool.booleanValue()) {
            Object[] objArr = new Object[1];
            if (!this.f76027v1) {
                string = string2;
            }
            objArr[0] = string;
            com.tplink.apps.feature.parentalcontrols.athome.utils.d.w(getString(R.string.parent_control_failed_to_unblock, objArr), this.X.getRoot());
            return;
        }
        Object[] objArr2 = new Object[1];
        if (!this.f76027v1) {
            string = string2;
        }
        objArr2[0] = string;
        b.u(this, (Integer) null, getString(R.string.parent_control_unblock_website_success, objArr2));
        e4();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N3(OwnerBean ownerBean) {
        if (ownerBean != null && !TextUtils.isEmpty(ownerBean.getOwnerId()) && ownerBean.getOwnerId().equals(this.W.getOwnerId())) {
            this.W = ownerBean;
            g4();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O3(DialogInterface dialogInterface, int i10) {
        g3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P3(DialogInterface dialogInterface, int i10) {
        this.X.f80930e.O();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q3(DialogInterface dialogInterface) {
        this.X.f80930e.O();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R3(String str, androidx.appcompat.app.c cVar, View view) {
        if (this.f76025b2 == null) {
            this.f76025b2 = new c();
        }
        if (!this.f76025b2.b(sb.d.b("com/tplink/tpm5/component/parentalcontrol/tm/view/insight/ParentControlTMInsightsActivity", "lambda$showEditUrlDialog$31", new Object[]{view}))) {
            a.p(this, String.format("https://www.google.com/search?q=%s&ie=utf-8&oe=utf-8", new Object[]{str}));
            cVar.dismiss();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S3(String str, androidx.appcompat.app.c cVar, View view) {
        if (this.f76025b2 == null) {
            this.f76025b2 = new c();
        }
        if (!this.f76025b2.b(sb.d.b("com/tplink/tpm5/component/parentalcontrol/tm/view/insight/ParentControlTMInsightsActivity", "lambda$showEditUrlDialog$32", new Object[]{view}))) {
            if (this.Y.x(this.W, str)) {
                this.Y.M(this.W.getOwnerId(), str);
            } else if (!TextUtils.isEmpty(this.W.getOwnerId()) && !TextUtils.isEmpty(str)) {
                this.Y.L(this.W.getOwnerId(), str);
            }
            b.n(this, (Integer) null, (CharSequence) null);
            cVar.dismiss();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T3(String str, androidx.appcompat.app.c cVar) {
        TextView textView = (TextView) cVar.findViewById(R.id.dlg_take_photo);
        TextView textView2 = (TextView) cVar.findViewById(R.id.dlg_chose_album);
        if (textView != null && textView2 != null) {
            textView.setText(getString(R.string.m6_monthly_report_search_title));
            textView2.setText(R.string.common_block);
            if (this.Y.x(this.W, str)) {
                textView2.setText(R.string.unblock);
                textView2.setVisibility(this.Y.y() ? 0 : 8);
            }
            textView.setOnClickListener(new t(this, str, cVar));
            textView2.setOnClickListener(new u(this, str, cVar));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String U3() {
        return g.s(getString(R.string.parent_control_detail_spend_online), this.V1);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V3(View view) {
        if (this.f76025b2 == null) {
            this.f76025b2 = new c();
        }
        if (!this.f76025b2.b(sb.d.b("com/tplink/tpm5/component/parentalcontrol/tm/view/insight/ParentControlTMInsightsActivity", "lambda$updateWebsitesView$30", new Object[]{view}))) {
            a4((String) view.getTag());
        }
    }

    private void W3(int i10) {
        int i11 = 0;
        while (true) {
            boolean z10 = true;
            if (i11 < this.f76026i1.size()) {
                d dVar = this.f76026i1.get(i11);
                if (i11 != i10) {
                    z10 = false;
                }
                dVar.j(z10);
                i11++;
            } else {
                Y3(this.X.f80932g.f86917b, this.f76026i1.get(0));
                Y3(this.X.f80932g.f86918c, this.f76026i1.get(1));
                Y3(this.X.f80932g.f86919d, this.f76026i1.get(2));
                Y3(this.X.f80932g.f86920e, this.f76026i1.get(3));
                Y3(this.X.f80932g.f86921f, this.f76026i1.get(4));
                Y3(this.X.f80932g.f86922g, this.f76026i1.get(5));
                Y3(this.X.f80932g.f86923h, this.f76026i1.get(6));
                return;
            }
        }
    }

    private void X3(boolean z10) {
        TPTextView tPTextView = this.X.f80945t;
        int i10 = R.color.tpds_text_color_secondary;
        tPTextView.setTextColor(z10 ? e.a.a(this, R.color.parent_control_blocked_text_color) : e.a.a(this, R.color.tpds_text_color_secondary));
        TPTextView tPTextView2 = this.X.f80945t;
        if (z10) {
            i10 = R.color.security_protect_days_enable_high_contrast;
        }
        tPTextView2.setTextColorResourceHighContrast(e.a.a(this, i10));
        this.X.f80945t.setBackground(e.a.b(this, z10 ? R.drawable.shape_rect_rounded_color_on_background_orange_16 : R.drawable.shape_rect_rounded_color_on_background_alpha_10));
    }

    private void Y3(ng ngVar, d dVar) {
        boolean z10;
        CheckBox checkBox;
        ngVar.f83917d.setText(dVar.e());
        ngVar.f83916c.setText(dVar.c());
        ngVar.f83915b.setText(dVar.a());
        if (dVar.f()) {
            ngVar.f83916c.setVisibility(4);
            checkBox = ngVar.f83915b;
            z10 = true;
        } else {
            z10 = false;
            ngVar.f83916c.setVisibility(0);
            checkBox = ngVar.f83915b;
        }
        checkBox.setChecked(z10);
        com.tplink.design.util.accessibility.d g10 = g.g(ngVar.getRoot()).g();
        CheckBox checkBox2 = ngVar.f83915b;
        Objects.requireNonNull(checkBox2);
        g10.f(new w(checkBox2)).r(new c0(dVar));
    }

    private void Z3() {
        new x2.b(this).J(R.string.parent_control_block_internet_access).n(getString(R.string.parent_control_block_internet_message, new Object[]{this.W.getName() == null ? "" : this.W.getName()})).B(R.string.common_block, new e0(this)).r(R.string.common_cancel, new f0(this)).x(new g0(this)).O();
    }

    private void a4(String str) {
        f.o(new x2.b(this).n(str).d(true).L(R.layout.mp_dialog_avatar_change), new d0(this, str));
    }

    private void b4(boolean z10) {
        int i10 = 8;
        this.X.f80937l.setVisibility(z10 ? 8 : 0);
        this.X.f80949x.setVisibility(z10 ? 8 : 0);
        TPBlankView tPBlankView = this.X.f80929d;
        if (z10) {
            i10 = 0;
        }
        tPBlankView.setVisibility(i10);
        this.X.f80929d.setLoading(false);
    }

    /* JADX WARNING: Removed duplicated region for block: B:30:0x010f  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void c4() {
        /*
            r5 = this;
            com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerBean r0 = r5.W
            java.lang.String r0 = r0.getOwnerId()
            com.tplink.tpm5.component.parentalcontrol.tm.viewmodel.f0 r1 = r5.S
            java.lang.String r1 = r1.x(r0)
            if (r1 == 0) goto L_0x0070
            java.lang.String r2 = "custom"
            boolean r2 = r2.equals(r1)
            java.lang.String r3 = "default"
            r4 = 1111490560(0x42400000, float:48.0)
            if (r2 != 0) goto L_0x0049
            boolean r2 = r3.equals(r1)
            if (r2 == 0) goto L_0x0021
            goto L_0x0049
        L_0x0021:
            com.bumptech.glide.l r0 = com.bumptech.glide.c.H(r5)
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.utils.a.i(r1)
        L_0x0029:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            com.bumptech.glide.k r0 = r0.p(r1)
        L_0x0031:
            int r1 = com.tplink.libtputility.platform.a.b(r5, r4)
            com.bumptech.glide.request.a r0 = r0.z0(r1)
            com.bumptech.glide.k r0 = (com.bumptech.glide.k) r0
            com.bumptech.glide.request.a r0 = r0.k()
            com.bumptech.glide.k r0 = (com.bumptech.glide.k) r0
            gk.c5 r1 = r5.X
            com.google.android.material.imageview.ShapeableImageView r1 = r1.f80942q
            r0.u1(r1)
            goto L_0x0070
        L_0x0049:
            com.tplink.tpm5.component.parentalcontrol.tm.viewmodel.f0 r1 = r5.S
            java.lang.String r0 = r1.C(r0)
            if (r0 == 0) goto L_0x005b
            java.io.File r1 = new java.io.File
            r1.<init>(r0)
            android.graphics.Bitmap r0 = f7.a.c(r5, r1)
            goto L_0x005c
        L_0x005b:
            r0 = 0
        L_0x005c:
            if (r0 == 0) goto L_0x0067
            com.bumptech.glide.l r1 = com.bumptech.glide.c.H(r5)
            com.bumptech.glide.k r0 = r1.l(r0)
            goto L_0x0031
        L_0x0067:
            com.bumptech.glide.l r0 = com.bumptech.glide.c.H(r5)
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.utils.a.i(r3)
            goto L_0x0029
        L_0x0070:
            gk.c5 r0 = r5.X
            android.widget.TextView r0 = r0.f80936k
            com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerBean r1 = r5.W
            java.lang.String r1 = r1.getName()
            r0.setText(r1)
            com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerBean r0 = r5.W
            boolean r0 = r0.isInternetBlock()
            r5.X3(r0)
            com.tplink.tpm5.component.parentalcontrol.tm.viewmodel.o r0 = r5.Y
            com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerBean r1 = r5.W
            java.lang.String r1 = r1.getOwnerId()
            int r0 = r0.u(r1)
            com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerBean r1 = r5.W
            boolean r1 = r1.isInternetBlock()
            r2 = 0
            if (r1 == 0) goto L_0x00b0
            gk.c5 r0 = r5.X
            com.tplink.design.text.TPTextView r0 = r0.f80945t
            r1 = 2131953888(0x7f1308e0, float:1.954426E38)
            r0.setText(r1)
            gk.c5 r0 = r5.X
            android.widget.ImageView r0 = r0.f80944s
            r1 = 2131233788(0x7f080bfc, float:1.8083723E38)
        L_0x00ac:
            r0.setImageResource(r1)
            goto L_0x0100
        L_0x00b0:
            com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerBean r1 = r5.W
            java.util.List r1 = r1.getClientBean()
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L_0x00ee
            if (r0 != 0) goto L_0x00bf
            goto L_0x00ee
        L_0x00bf:
            gk.c5 r1 = r5.X
            android.widget.ImageView r1 = r1.f80944s
            r3 = 2131233815(0x7f080c17, float:1.8083778E38)
            r1.setImageResource(r3)
            r1 = 1
            if (r0 != r1) goto L_0x00d7
            gk.c5 r0 = r5.X
            com.tplink.design.text.TPTextView r0 = r0.f80945t
            r1 = 2131953878(0x7f1308d6, float:1.954424E38)
            r0.setText(r1)
            goto L_0x0100
        L_0x00d7:
            gk.c5 r3 = r5.X
            com.tplink.design.text.TPTextView r3 = r3.f80945t
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1[r2] = r0
            r0 = 2131953879(0x7f1308d7, float:1.9544241E38)
            java.lang.String r0 = r5.getString(r0, r1)
            r3.setText(r0)
            goto L_0x0100
        L_0x00ee:
            gk.c5 r0 = r5.X
            com.tplink.design.text.TPTextView r0 = r0.f80945t
            r1 = 2131953197(0x7f13062d, float:1.9542858E38)
            r0.setText(r1)
            gk.c5 r0 = r5.X
            android.widget.ImageView r0 = r0.f80944s
            r1 = 2131233814(0x7f080c16, float:1.8083776E38)
            goto L_0x00ac
        L_0x0100:
            gk.c5 r0 = r5.X
            android.widget.ImageView r0 = r0.f80943r
            com.tplink.tpm5.component.parentalcontrol.tm.viewmodel.f0 r1 = r5.S
            com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerBean r3 = r5.W
            boolean r1 = r1.Z(r3)
            if (r1 == 0) goto L_0x010f
            goto L_0x0111
        L_0x010f:
            r2 = 8
        L_0x0111:
            r0.setVisibility(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.parentalcontrol.tm.view.insight.ParentControlTMInsightsActivity.c4():void");
    }

    private void d4() {
        int i10;
        int i11;
        TPIndeterminateProgressButton tPIndeterminateProgressButton;
        if (this.W.isInternetBlock()) {
            tPIndeterminateProgressButton = this.X.f80930e;
            i11 = R.drawable.svg_unblocked;
            i10 = R.string.unblock;
        } else {
            tPIndeterminateProgressButton = this.X.f80930e;
            i11 = R.drawable.svg_block;
            i10 = R.string.common_block;
        }
        tPIndeterminateProgressButton.setDefaultText((CharSequence) h3(this, i10, i11));
        this.X.f80930e.setContentDescription(getString(i10));
    }

    private void e4() {
        OwnerBean ownerBean = this.W;
        if (ownerBean != null && ownerBean.getFilterLevelDetailBean() != null && this.W.getFilterLevelDetailBean().getWebsiteList() != null && this.f76024b1 != null) {
            this.f76024b1.l(this.W.getFilterLevelDetailBean().getWebsiteList());
        }
    }

    private void f4(boolean z10) {
        if (this.f76028x1 == null) {
            this.f76028x1 = new ParentalControlInsightAnalysisBean();
        }
        this.f76028x1.setHasData(new ParentalControlInsightAnalysisBean.InsightData(z10));
    }

    private void g3() {
        this.X.f80930e.setInProgress(true);
        this.Y.l(this.W.getOwnerId(), true ^ this.W.isInternetBlock());
    }

    private void g4() {
        c4();
        d4();
    }

    private SpannableStringBuilder h3(Context context, int i10, int i11) {
        return com.tplink.tpm5.util.spannable.d.H().x(context, context.getString(i10), i11, nk.b.h(this), true);
    }

    private void h4(int i10) {
        W3(6 - i10);
        OwnerObtainInsightResult ownerObtainInsightResult = this.Z;
        boolean z10 = true;
        if (ownerObtainInsightResult == null || ownerObtainInsightResult.getInsightBeans() == null) {
            b4(true);
            return;
        }
        InsightBean insightBean = this.Z.getInsightBeans().get(i10);
        if (insightBean != null && !insightBean.getTopTenWebsiteList().isEmpty()) {
            this.X.f80938m.setText(jk.a.a0(this, insightBean.getTotalOnlineTime()));
            this.V1 = jk.a.b0(this, insightBean.getTotalOnlineTime());
            g.g(this.X.f80937l).r(new a(this));
            x xVar = new x();
            this.f76024b1 = xVar;
            this.X.f80948w.setAdapter(xVar);
            this.f76024b1.n(uj.a.b(insightBean.getTopTenWebsiteList()), false);
            this.f76024b1.m(new l(this));
        }
        b4(insightBean == null || insightBean.getTopTenWebsiteList().isEmpty());
        if (insightBean != null && !insightBean.getTopTenWebsiteList().isEmpty()) {
            z10 = false;
        }
        f4(z10);
        e4();
    }

    private void i3() {
        OwnerBean ownerBean = this.W;
        if (ownerBean != null && ownerBean.getOwnerId() != null) {
            this.Y.n(this.W.getOwnerId());
        }
    }

    private void i4() {
        ParentalControlInsightAnalysisBean parentalControlInsightAnalysisBean = this.f76028x1;
        if (parentalControlInsightAnalysisBean != null) {
            parentalControlInsightAnalysisBean.setTime((System.currentTimeMillis() / 1000) - this.f76029y1);
            this.f76028x1.setVersion(this.S.N());
            sk.c.k().v("CategoryParentalControl", "ActionMemberDetail", this.f76028x1.toString());
        }
    }

    private void j3() {
        Intent intent = new Intent(this, ParentControlTMInsightsHistoryActivity.class);
        intent.putExtra(ParentControlTMProfileSettingFragment.M4, this.W);
        startActivity(intent);
    }

    private void k3() {
        Intent intent = new Intent(this, ParentControlTMProfileInfoActivity.class);
        intent.putExtra(ParentControlTMProfileSettingFragment.M4, this.W);
        startActivity(intent);
    }

    private void l3() {
        View.OnClickListener onClickListener;
        View view;
        this.f76026i1.clear();
        Calendar instance = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
        int S = jk.a.S(new Date());
        Locale locale = getResources().getConfiguration().locale;
        for (int i10 = 0; i10 <= 6; i10++) {
            long timeInMillis = jk.a.J(instance, -(6 - i10)).getTimeInMillis();
            int i11 = S + i10;
            this.f76026i1.add(new d(uj.a.e(this, i11), jk.a.R(new Date(timeInMillis)) == 1 ? new SimpleDateFormat("MMM", locale).format(Long.valueOf(timeInMillis)) : "", new SimpleDateFormat("dd", locale).format(Long.valueOf(timeInMillis)), uj.a.c(this, i11), new SimpleDateFormat("MMMM", locale).format(Long.valueOf(timeInMillis))));
        }
        W3(6);
        if (g.q(this)) {
            this.X.f80932g.f86917b.getRoot().setOnClickListener(new e(this));
            this.X.f80932g.f86918c.getRoot().setOnClickListener(new j(this));
            this.X.f80932g.f86919d.getRoot().setOnClickListener(new k(this));
            this.X.f80932g.f86920e.getRoot().setOnClickListener(new m(this));
            this.X.f80932g.f86921f.getRoot().setOnClickListener(new n(this));
            this.X.f80932g.f86922g.getRoot().setOnClickListener(new o(this));
            view = this.X.f80932g.f86923h.getRoot();
            onClickListener = new p(this);
        } else {
            this.X.f80932g.f86917b.f83915b.setOnClickListener(new q(this));
            this.X.f80932g.f86918c.f83915b.setOnClickListener(new r(this));
            this.X.f80932g.f86919d.f83915b.setOnClickListener(new s(this));
            this.X.f80932g.f86920e.f83915b.setOnClickListener(new f(this));
            this.X.f80932g.f86921f.f83915b.setOnClickListener(new g(this));
            this.X.f80932g.f86922g.f83915b.setOnClickListener(new h(this));
            view = this.X.f80932g.f86923h.f83915b;
            onClickListener = new i(this);
        }
        view.setOnClickListener(onClickListener);
        this.f76029y1 = System.currentTimeMillis() / 1000;
    }

    private void m3() {
        this.X.f80927b.e(new AppBarStateChangeListener() {
            public void onStateChanged(AppBarLayout appBarLayout, AppBarStateChangeListener.State state, int i10) {
                float abs = ((float) Math.abs(i10)) / ((float) appBarLayout.getTotalScrollRange());
                ParentControlTMInsightsActivity.this.X.f80935j.setAlpha(1.0f - abs);
                if (abs != 0.0f && abs >= 1.0f) {
                    ParentControlTMInsightsActivity.this.X.f80946u.setTitle(ParentControlTMInsightsActivity.this.W.getName());
                } else {
                    ParentControlTMInsightsActivity.this.X.f80946u.setTitle("");
                }
            }
        });
    }

    private boolean n3() {
        if (this.S.G() != null && !this.S.G().isEmpty()) {
            for (OwnerBean ownerId : this.S.G()) {
                if (ownerId.getOwnerId().equals(this.W.getOwnerId())) {
                    return false;
                }
            }
        }
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o3(View view) {
        if (this.f76025b2 == null) {
            this.f76025b2 = new c();
        }
        if (!this.f76025b2.b(sb.d.b("com/tplink/tpm5/component/parentalcontrol/tm/view/insight/ParentControlTMInsightsActivity", "lambda$initContentView$0", new Object[]{view}))) {
            k3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p3(View view) {
        if (this.f76025b2 == null) {
            this.f76025b2 = new c();
        }
        if (!this.f76025b2.b(sb.d.b("com/tplink/tpm5/component/parentalcontrol/tm/view/insight/ParentControlTMInsightsActivity", "lambda$initContentView$1", new Object[]{view}))) {
            k3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q3(View view) {
        if (this.f76025b2 == null) {
            this.f76025b2 = new c();
        }
        if (!this.f76025b2.b(sb.d.b("com/tplink/tpm5/component/parentalcontrol/tm/view/insight/ParentControlTMInsightsActivity", "lambda$initContentView$2", new Object[]{view}))) {
            if (this.W.isInternetBlock()) {
                g3();
            } else {
                Z3();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String r3() {
        return getString(R.string.mp_hs_parent_control_insights_edit_profile_hint);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String s3() {
        return g.s(this.X.f80936k.getText().toString(), this.X.f80945t.getText().toString());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t3(View view) {
        if (this.f76025b2 == null) {
            this.f76025b2 = new c();
        }
        if (!this.f76025b2.b(sb.d.b("com/tplink/tpm5/component/parentalcontrol/tm/view/insight/ParentControlTMInsightsActivity", "lambda$initDateView$10", new Object[]{view}))) {
            h4(4);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u3(View view) {
        if (this.f76025b2 == null) {
            this.f76025b2 = new c();
        }
        if (!this.f76025b2.b(sb.d.b("com/tplink/tpm5/component/parentalcontrol/tm/view/insight/ParentControlTMInsightsActivity", "lambda$initDateView$11", new Object[]{view}))) {
            h4(3);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v3(View view) {
        if (this.f76025b2 == null) {
            this.f76025b2 = new c();
        }
        if (!this.f76025b2.b(sb.d.b("com/tplink/tpm5/component/parentalcontrol/tm/view/insight/ParentControlTMInsightsActivity", "lambda$initDateView$12", new Object[]{view}))) {
            h4(2);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w3(View view) {
        if (this.f76025b2 == null) {
            this.f76025b2 = new c();
        }
        if (!this.f76025b2.b(sb.d.b("com/tplink/tpm5/component/parentalcontrol/tm/view/insight/ParentControlTMInsightsActivity", "lambda$initDateView$13", new Object[]{view}))) {
            h4(1);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x3(View view) {
        if (this.f76025b2 == null) {
            this.f76025b2 = new c();
        }
        if (!this.f76025b2.b(sb.d.b("com/tplink/tpm5/component/parentalcontrol/tm/view/insight/ParentControlTMInsightsActivity", "lambda$initDateView$14", new Object[]{view}))) {
            h4(0);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y3(View view) {
        if (this.f76025b2 == null) {
            this.f76025b2 = new c();
        }
        if (!this.f76025b2.b(sb.d.b("com/tplink/tpm5/component/parentalcontrol/tm/view/insight/ParentControlTMInsightsActivity", "lambda$initDateView$15", new Object[]{view}))) {
            h4(6);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z3(View view) {
        if (this.f76025b2 == null) {
            this.f76025b2 = new c();
        }
        if (!this.f76025b2.b(sb.d.b("com/tplink/tpm5/component/parentalcontrol/tm/view/insight/ParentControlTMInsightsActivity", "lambda$initDateView$16", new Object[]{view}))) {
            h4(5);
        }
    }

    /* access modifiers changed from: protected */
    public void o2(View view) {
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.mp_menu_log, menu);
        return super.onCreateOptionsMenu(menu);
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        i4();
        super.onDestroy();
    }

    /* access modifiers changed from: protected */
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        q2();
        t2();
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.common_log) {
            j3();
        } else {
            finish();
        }
        return super.onOptionsItemSelected(menuItem);
    }

    /* access modifiers changed from: protected */
    public void onResume() {
        super.onResume();
        if (n3()) {
            finish();
            return;
        }
        i3();
        g4();
    }

    /* access modifiers changed from: protected */
    public int p2() {
        return 0;
    }

    /* access modifiers changed from: protected */
    public int r2() {
        return 0;
    }

    /* access modifiers changed from: protected */
    public void t2() {
        i3();
        m3();
        g4();
        l3();
        TPSingleLineItemView tPSingleLineItemView = this.X.f80947v;
        Object[] objArr = new Object[1];
        objArr[0] = getString(this.f76027v1 ? R.string.parent_control_filter_website : R.string.parent_control_websites_apps);
        tPSingleLineItemView.setTitleText(getString(R.string.parent_control_top_visit, objArr));
        this.X.f80941p.setOnClickListener(new h0(this));
        if (!g.q(this)) {
            this.X.f80933h.setOnClickListener(new i0(this));
        }
        this.X.f80930e.setOnClickListener(new b(this));
        b4(true);
        this.X.f80929d.setLoading(true);
        g.g(this.X.f80941p).g().h(new c(this)).r(new d(this));
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        c5 c10 = c5.c(getLayoutInflater());
        this.X = c10;
        setContentView((View) c10.getRoot());
    }

    /* access modifiers changed from: protected */
    public void v2() {
        o oVar = (o) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(o.class);
        this.Y = oVar;
        oVar.m().j(this, new v(this));
        this.Y.r().j(this, new x(this));
        this.Y.v().j(this, new y(this));
        this.Y.o().j(this, new z(this));
        this.Y.t().j(this, new a0(this));
        this.S.M().j(this, new b0(this));
    }
}
