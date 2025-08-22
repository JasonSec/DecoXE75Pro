package com.tplink.tpm5.component.parentalcontrol.tm.view.insight;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.dialog.b;
import com.tplink.design.extentions.f;
import com.tplink.design.util.accessibility.g;
import com.tplink.libtputility.platform.PlatformUtils;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.parentalcontrol.tm.adapter.t;
import com.tplink.tpm5.component.parentalcontrol.tm.bean.d;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerBean;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.WebsiteViewMoment;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.result.OwnerObtainInsightHistoryResult;
import com.tplink.tpm5.component.parentalcontrol.tm.view.ParentControlTMProfileSettingFragment;
import com.tplink.tpm5.component.parentalcontrol.tm.viewmodel.f0;
import com.tplink.tpm5.component.parentalcontrol.tm.viewmodel.o;
import gk.ng;
import gk.z4;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.TimeZone;
import org.jetbrains.annotations.Nullable;
import sb.c;
import td.a;

public class ParentControlTMInsightsHistoryActivity extends BaseActivity {
    private z4 Q;
    private o S;
    private OwnerObtainInsightHistoryResult W;
    private OwnerBean X;
    private MenuItem Y;
    private boolean Z = false;

    /* renamed from: b1  reason: collision with root package name */
    private final List<d> f76031b1 = new ArrayList();

    /* renamed from: i1  reason: collision with root package name */
    private t f76032i1;

    /* renamed from: v1  reason: collision with root package name */
    private boolean f76033v1 = false;

    /* renamed from: x1  reason: collision with root package name */
    protected f0 f76034x1;

    /* renamed from: y1  reason: collision with root package name */
    private c f76035y1;

    private void N2() {
        MenuItem menuItem;
        if (this.S.z() && this.Y != null) {
            OwnerObtainInsightHistoryResult ownerObtainInsightHistoryResult = this.W;
            boolean z10 = false;
            if (ownerObtainInsightHistoryResult == null || ownerObtainInsightHistoryResult.getHistoryList() == null) {
                menuItem = this.Y;
            } else {
                menuItem = this.Y;
                if (this.W.getHistoryList().size() > 0) {
                    z10 = true;
                }
            }
            menuItem.setEnabled(z10);
        }
    }

    private void O2() {
        if (!TextUtils.isEmpty(this.X.getOwnerId())) {
            this.S.K(this.X.getOwnerId());
            b.n(this, (Integer) null, (CharSequence) null);
            return;
        }
        a.k("owner id empty");
    }

    private com.tplink.tpm5.component.parentalcontrol.tm.bean.c P2(int i10, List<WebsiteViewMoment> list) {
        boolean z10;
        boolean z11;
        String str;
        WebsiteViewMoment websiteViewMoment = list.get(i10);
        Timestamp timestamp = new Timestamp(websiteViewMoment.getTimestampWhenAccess() * 1000);
        int size = list.size();
        if (i10 == 0) {
            if (size == 1) {
                z11 = true;
                z10 = true;
            } else {
                z10 = !jk.a.h0(new Timestamp(list.get(i10 + 1).getTimestampWhenAccess() * 1000), timestamp);
                z11 = true;
            }
        } else if (i10 == size - 1) {
            list.size();
            z11 = !jk.a.h0(timestamp, new Timestamp(list.get(i10 - 1).getTimestampWhenAccess() * 1000));
            z10 = true;
        } else {
            Timestamp timestamp2 = new Timestamp(list.get(i10 - 1).getTimestampWhenAccess() * 1000);
            Timestamp timestamp3 = new Timestamp(list.get(i10 + 1).getTimestampWhenAccess() * 1000);
            z11 = !jk.a.h0(timestamp, timestamp2);
            z10 = !jk.a.h0(timestamp3, timestamp);
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("HH:mm");
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("hh:mm");
        if (this.Z) {
            str = simpleDateFormat.format(timestamp);
        } else if (jk.a.Q(timestamp) < 12) {
            str = String.format(com.tplink.apps.feature.ecomode.advanced.widget.a.f31077a, new Object[]{simpleDateFormat2.format(timestamp), getString(R.string.common_unit_am)});
        } else {
            str = String.format(com.tplink.apps.feature.ecomode.advanced.widget.a.f31077a, new Object[]{simpleDateFormat2.format(timestamp), getString(R.string.common_unit_pm)});
        }
        return new com.tplink.tpm5.component.parentalcontrol.tm.bean.c(str, websiteViewMoment.getWebsite(), timestamp, z11, z10);
    }

    private void Q2() {
        Bundle extras;
        Intent intent = getIntent();
        if (!(intent == null || (extras = intent.getExtras()) == null)) {
            this.X = (OwnerBean) extras.getSerializable(ParentControlTMProfileSettingFragment.M4);
        }
        OwnerBean ownerBean = this.X;
        if (ownerBean == null || ownerBean.getOwnerId() == null) {
            finish();
        } else {
            this.S.p(this.X.getOwnerId());
        }
        this.Z = PlatformUtils.h(this);
    }

    private void R2() {
        View.OnClickListener onClickListener;
        View view;
        this.f76031b1.clear();
        t tVar = new t();
        this.f76032i1 = tVar;
        this.Q.f86836f.setAdapter(tVar);
        this.Q.f86836f.setVisibility(8);
        this.Q.f86833c.setVisibility(0);
        this.Q.f86833c.setLoading(true);
        Calendar instance = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
        int S2 = jk.a.S(new Date());
        Locale locale = getResources().getConfiguration().locale;
        for (int i10 = 0; i10 <= 6; i10++) {
            long timeInMillis = jk.a.J(instance, -(6 - i10)).getTimeInMillis();
            int i11 = S2 + i10;
            this.f76031b1.add(new d(uj.a.e(this, i11), jk.a.R(new Date(timeInMillis)) == 1 ? new SimpleDateFormat("MMM", locale).format(Long.valueOf(timeInMillis)) : "", new SimpleDateFormat("dd", locale).format(Long.valueOf(timeInMillis)), uj.a.c(this, i11), new SimpleDateFormat("MMMM", locale).format(Long.valueOf(timeInMillis))));
        }
        s3(6);
        if (g.q(this)) {
            this.Q.f86834d.f86917b.getRoot().setOnClickListener(new i1(this));
            this.Q.f86834d.f86918c.getRoot().setOnClickListener(new p0(this));
            this.Q.f86834d.f86919d.getRoot().setOnClickListener(new q0(this));
            this.Q.f86834d.f86920e.getRoot().setOnClickListener(new r0(this));
            this.Q.f86834d.f86921f.getRoot().setOnClickListener(new s0(this));
            this.Q.f86834d.f86922g.getRoot().setOnClickListener(new t0(this));
            view = this.Q.f86834d.f86923h.getRoot();
            onClickListener = new v0(this);
        } else {
            this.Q.f86834d.f86917b.f83915b.setOnClickListener(new w0(this));
            this.Q.f86834d.f86918c.f83915b.setOnClickListener(new x0(this));
            this.Q.f86834d.f86919d.f83915b.setOnClickListener(new y0(this));
            this.Q.f86834d.f86920e.f83915b.setOnClickListener(new k0(this));
            this.Q.f86834d.f86921f.f83915b.setOnClickListener(new l0(this));
            this.Q.f86834d.f86922g.f83915b.setOnClickListener(new m0(this));
            view = this.Q.f86834d.f86923h.f83915b;
            onClickListener = new n0(this);
        }
        view.setOnClickListener(onClickListener);
        this.f76032i1.k(new o0(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S2(View view) {
        if (this.f76035y1 == null) {
            this.f76035y1 = new c();
        }
        if (!this.f76035y1.b(sb.d.b("com/tplink/tpm5/component/parentalcontrol/tm/view/insight/ParentControlTMInsightsHistoryActivity", "lambda$initView$0", new Object[]{view}))) {
            y3(6);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T2(View view) {
        if (this.f76035y1 == null) {
            this.f76035y1 = new c();
        }
        if (!this.f76035y1.b(sb.d.b("com/tplink/tpm5/component/parentalcontrol/tm/view/insight/ParentControlTMInsightsHistoryActivity", "lambda$initView$1", new Object[]{view}))) {
            y3(5);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U2(View view) {
        if (this.f76035y1 == null) {
            this.f76035y1 = new c();
        }
        if (!this.f76035y1.b(sb.d.b("com/tplink/tpm5/component/parentalcontrol/tm/view/insight/ParentControlTMInsightsHistoryActivity", "lambda$initView$10", new Object[]{view}))) {
            y3(3);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V2(View view) {
        if (this.f76035y1 == null) {
            this.f76035y1 = new c();
        }
        if (!this.f76035y1.b(sb.d.b("com/tplink/tpm5/component/parentalcontrol/tm/view/insight/ParentControlTMInsightsHistoryActivity", "lambda$initView$11", new Object[]{view}))) {
            y3(2);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W2(View view) {
        if (this.f76035y1 == null) {
            this.f76035y1 = new c();
        }
        if (!this.f76035y1.b(sb.d.b("com/tplink/tpm5/component/parentalcontrol/tm/view/insight/ParentControlTMInsightsHistoryActivity", "lambda$initView$12", new Object[]{view}))) {
            y3(1);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X2(View view) {
        if (this.f76035y1 == null) {
            this.f76035y1 = new c();
        }
        if (!this.f76035y1.b(sb.d.b("com/tplink/tpm5/component/parentalcontrol/tm/view/insight/ParentControlTMInsightsHistoryActivity", "lambda$initView$13", new Object[]{view}))) {
            y3(0);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y2(View view) {
        if (this.f76035y1 == null) {
            this.f76035y1 = new c();
        }
        if (!this.f76035y1.b(sb.d.b("com/tplink/tpm5/component/parentalcontrol/tm/view/insight/ParentControlTMInsightsHistoryActivity", "lambda$initView$14", new Object[]{view}))) {
            w3((String) view.getTag());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z2(View view) {
        if (this.f76035y1 == null) {
            this.f76035y1 = new c();
        }
        if (!this.f76035y1.b(sb.d.b("com/tplink/tpm5/component/parentalcontrol/tm/view/insight/ParentControlTMInsightsHistoryActivity", "lambda$initView$2", new Object[]{view}))) {
            y3(4);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a3(View view) {
        if (this.f76035y1 == null) {
            this.f76035y1 = new c();
        }
        if (!this.f76035y1.b(sb.d.b("com/tplink/tpm5/component/parentalcontrol/tm/view/insight/ParentControlTMInsightsHistoryActivity", "lambda$initView$3", new Object[]{view}))) {
            y3(3);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b3(View view) {
        if (this.f76035y1 == null) {
            this.f76035y1 = new c();
        }
        if (!this.f76035y1.b(sb.d.b("com/tplink/tpm5/component/parentalcontrol/tm/view/insight/ParentControlTMInsightsHistoryActivity", "lambda$initView$4", new Object[]{view}))) {
            y3(2);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c3(View view) {
        if (this.f76035y1 == null) {
            this.f76035y1 = new c();
        }
        if (!this.f76035y1.b(sb.d.b("com/tplink/tpm5/component/parentalcontrol/tm/view/insight/ParentControlTMInsightsHistoryActivity", "lambda$initView$5", new Object[]{view}))) {
            y3(1);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d3(View view) {
        if (this.f76035y1 == null) {
            this.f76035y1 = new c();
        }
        if (!this.f76035y1.b(sb.d.b("com/tplink/tpm5/component/parentalcontrol/tm/view/insight/ParentControlTMInsightsHistoryActivity", "lambda$initView$6", new Object[]{view}))) {
            y3(0);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e3(View view) {
        if (this.f76035y1 == null) {
            this.f76035y1 = new c();
        }
        if (!this.f76035y1.b(sb.d.b("com/tplink/tpm5/component/parentalcontrol/tm/view/insight/ParentControlTMInsightsHistoryActivity", "lambda$initView$7", new Object[]{view}))) {
            y3(6);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f3(View view) {
        if (this.f76035y1 == null) {
            this.f76035y1 = new c();
        }
        if (!this.f76035y1.b(sb.d.b("com/tplink/tpm5/component/parentalcontrol/tm/view/insight/ParentControlTMInsightsHistoryActivity", "lambda$initView$8", new Object[]{view}))) {
            y3(5);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g3(View view) {
        if (this.f76035y1 == null) {
            this.f76035y1 = new c();
        }
        if (!this.f76035y1.b(sb.d.b("com/tplink/tpm5/component/parentalcontrol/tm/view/insight/ParentControlTMInsightsHistoryActivity", "lambda$initView$9", new Object[]{view}))) {
            y3(4);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i3(OwnerObtainInsightHistoryResult ownerObtainInsightHistoryResult) {
        if (ownerObtainInsightHistoryResult != null && !TextUtils.isEmpty(this.X.getOwnerId()) && this.X.getOwnerId().equals(ownerObtainInsightHistoryResult.getOwnerId())) {
            this.W = ownerObtainInsightHistoryResult;
            N2();
            y3(0);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j3(Boolean bool) {
        if (bool != null) {
            b.d();
            if (bool.booleanValue()) {
                this.S.n(this.X.getOwnerId());
            } else {
                com.tplink.apps.feature.parentalcontrols.athome.utils.d.w(getString(R.string.common_failed), this.Q.getRoot());
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k3(Boolean bool) {
        if (bool != null && !bool.booleanValue()) {
            this.f76033v1 = true;
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x00b5, code lost:
        if (r9.f76033v1 != false) goto L_0x00be;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x00ba, code lost:
        if (r9.f76033v1 != false) goto L_0x00be;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ void l3(java.lang.Integer r10) {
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
            boolean r0 = r9.f76033v1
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
            r9.x3()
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
            com.tplink.tpm5.component.parentalcontrol.tm.viewmodel.o r3 = r9.S
            int r3 = r3.w()
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1[r7] = r2
            boolean r2 = r9.f76033v1
            if (r2 == 0) goto L_0x0072
            goto L_0x0073
        L_0x0072:
            r10 = r0
        L_0x0073:
            r1[r8] = r10
            r10 = 2131958415(0x7f131a8f, float:1.9553442E38)
            java.lang.String r10 = r9.getString(r10, r1)
        L_0x007c:
            gk.z4 r0 = r9.Q
            androidx.coordinatorlayout.widget.CoordinatorLayout r0 = r0.getRoot()
            com.tplink.apps.feature.parentalcontrols.athome.utils.d.w(r10, r0)
            com.tplink.tpm5.component.parentalcontrol.tm.viewmodel.o r10 = r9.S
            com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerBean r0 = r9.X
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
            boolean r2 = r9.f76033v1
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
            boolean r10 = r9.f76033v1
            if (r10 == 0) goto L_0x00bd
            goto L_0x00be
        L_0x00b8:
            boolean r10 = r9.f76033v1
            if (r10 == 0) goto L_0x00bd
            goto L_0x00be
        L_0x00bd:
            r4 = r5
        L_0x00be:
            java.lang.String r10 = r9.getString(r4)
            gk.z4 r0 = r9.Q
            androidx.coordinatorlayout.widget.CoordinatorLayout r0 = r0.getRoot()
            com.tplink.apps.feature.parentalcontrols.athome.utils.d.w(r10, r0)
        L_0x00cb:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.parentalcontrol.tm.view.insight.ParentControlTMInsightsHistoryActivity.l3(java.lang.Integer):void");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m3(Boolean bool) {
        String string = getString(R.string.parent_control_website);
        String string2 = getString(R.string.parent_control_website_app);
        b.d();
        if (bool == null || !bool.booleanValue()) {
            Object[] objArr = new Object[1];
            if (!this.f76033v1) {
                string = string2;
            }
            objArr[0] = string;
            com.tplink.apps.feature.parentalcontrols.athome.utils.d.w(getString(R.string.parent_control_failed_to_unblock, objArr), this.Q.getRoot());
            return;
        }
        Object[] objArr2 = new Object[1];
        if (!this.f76033v1) {
            string = string2;
        }
        objArr2[0] = string;
        b.u(this, (Integer) null, getString(R.string.parent_control_unblock_website_success, objArr2));
        x3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n3(OwnerBean ownerBean) {
        if (ownerBean != null && !TextUtils.isEmpty(ownerBean.getOwnerId()) && ownerBean.getOwnerId().equals(this.X.getOwnerId())) {
            this.X = ownerBean;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o3(DialogInterface dialogInterface, int i10) {
        O2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p3(String str, androidx.appcompat.app.c cVar, View view) {
        if (this.f76035y1 == null) {
            this.f76035y1 = new c();
        }
        if (!this.f76035y1.b(sb.d.b("com/tplink/tpm5/component/parentalcontrol/tm/view/insight/ParentControlTMInsightsHistoryActivity", "lambda$showEditUrlDialog$15", new Object[]{view}))) {
            com.tplink.libtputility.platform.a.p(this, String.format("https://www.google.com/search?q=%s&ie=utf-8&oe=utf-8", new Object[]{str}));
            cVar.dismiss();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q3(String str, androidx.appcompat.app.c cVar, View view) {
        if (this.f76035y1 == null) {
            this.f76035y1 = new c();
        }
        if (!this.f76035y1.b(sb.d.b("com/tplink/tpm5/component/parentalcontrol/tm/view/insight/ParentControlTMInsightsHistoryActivity", "lambda$showEditUrlDialog$16", new Object[]{view}))) {
            if (this.S.x(this.X, str)) {
                this.S.M(this.X.getOwnerId(), str);
            } else if (!TextUtils.isEmpty(this.X.getOwnerId()) && !TextUtils.isEmpty(str)) {
                this.S.L(this.X.getOwnerId(), str);
            }
            b.n(this, (Integer) null, (CharSequence) null);
            cVar.dismiss();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r3(String str, androidx.appcompat.app.c cVar) {
        TextView textView = (TextView) cVar.findViewById(R.id.dlg_take_photo);
        TextView textView2 = (TextView) cVar.findViewById(R.id.dlg_chose_album);
        if (textView != null && textView2 != null) {
            textView.setText(getString(R.string.m6_monthly_report_search_title));
            textView2.setText(R.string.common_block);
            if (this.S.x(this.X, str)) {
                textView2.setText(R.string.unblock);
                textView2.setVisibility(this.S.y() ? 0 : 8);
            }
            textView.setOnClickListener(new z0(this, str, cVar));
            textView2.setOnClickListener(new a1(this, str, cVar));
        }
    }

    private void s3(int i10) {
        int i11 = 0;
        while (true) {
            boolean z10 = true;
            if (i11 < this.f76031b1.size()) {
                d dVar = this.f76031b1.get(i11);
                if (i11 != i10) {
                    z10 = false;
                }
                dVar.j(z10);
                i11++;
            } else {
                t3(this.Q.f86834d.f86917b, this.f76031b1.get(0));
                t3(this.Q.f86834d.f86918c, this.f76031b1.get(1));
                t3(this.Q.f86834d.f86919d, this.f76031b1.get(2));
                t3(this.Q.f86834d.f86920e, this.f76031b1.get(3));
                t3(this.Q.f86834d.f86921f, this.f76031b1.get(4));
                t3(this.Q.f86834d.f86922g, this.f76031b1.get(5));
                t3(this.Q.f86834d.f86923h, this.f76031b1.get(6));
                return;
            }
        }
    }

    private void t3(ng ngVar, d dVar) {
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
        g10.f(new w(checkBox2)).r(new j0(dVar));
    }

    private void u3() {
        this.S.q().j(this, new b1(this));
        this.S.s().j(this, new c1(this));
        this.S.m().j(this, new d1(this));
        this.S.o().j(this, new e1(this));
        this.S.t().j(this, new f1(this));
        this.f76034x1.M().j(this, new g1(this));
    }

    private void v3() {
        new x2.b(this, 2132017987).m(R.string.parent_control_clear_all_insight).B(R.string.common_clear_all, new u0(this)).r(R.string.common_cancel, (DialogInterface.OnClickListener) null).O();
    }

    private void w3(String str) {
        f.o(new x2.b(this).n(str).d(true).L(R.layout.mp_dialog_avatar_change), new h1(this, str));
    }

    private void x3() {
        OwnerBean ownerBean = this.X;
        if (ownerBean != null && ownerBean.getFilterLevelDetailBean() != null && this.X.getFilterLevelDetailBean().getWebsiteList() != null && this.f76032i1 != null) {
            this.f76032i1.j(this.X.getFilterLevelDetailBean().getWebsiteList());
        }
    }

    private void y3(int i10) {
        int i11 = 0;
        this.Q.f86833c.setLoading(false);
        int i12 = 6 - i10;
        s3(i12);
        OwnerObtainInsightHistoryResult ownerObtainInsightHistoryResult = this.W;
        if (ownerObtainInsightHistoryResult == null) {
            this.Q.f86836f.setVisibility(8);
            this.Q.f86833c.setVisibility(0);
            return;
        }
        List<WebsiteViewMoment> a10 = uj.a.a(ownerObtainInsightHistoryResult.getHistoryList());
        HashMap hashMap = new HashMap(7);
        if (!(a10 == null || a10.size() == 0)) {
            ArrayList arrayList = new ArrayList();
            for (int i13 = 0; i13 < a10.size(); i13++) {
                com.tplink.tpm5.component.parentalcontrol.tm.bean.c P2 = P2(i13, a10);
                if (P2.e()) {
                    arrayList.clear();
                    arrayList.add(P2);
                } else {
                    boolean d10 = P2.d();
                    arrayList.add(P2);
                    if (d10) {
                        hashMap.put(new SimpleDateFormat("dd", Locale.getDefault()).format(Long.valueOf(P2.b().getTime())), new ArrayList(arrayList));
                    }
                }
            }
        }
        List list = (List) hashMap.get(this.f76031b1.get(i12).a());
        if (list == null) {
            list = new ArrayList();
        }
        this.f76032i1.l(list);
        this.Q.f86836f.setVisibility(list.isEmpty() ? 8 : 0);
        TPBlankView tPBlankView = this.Q.f86833c;
        if (!list.isEmpty()) {
            i11 = 8;
        }
        tPBlankView.setVisibility(i11);
        x3();
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        this.S = (o) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(o.class);
        this.f76034x1 = (f0) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(f0.class);
        Q2();
        R2();
        u3();
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.common_clear_all, menu);
        MenuItem findItem = menu.findItem(R.id.common_clear_all);
        this.Y = findItem;
        findItem.setVisible(this.S.z());
        N2();
        return super.onCreateOptionsMenu(menu);
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.common_clear_all) {
            v3();
        } else {
            finish();
        }
        return super.onOptionsItemSelected(menuItem);
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        this.Q = z4.c(getLayoutInflater());
        setTitle(R.string.common_history);
        setContentView((View) this.Q.getRoot());
    }
}
