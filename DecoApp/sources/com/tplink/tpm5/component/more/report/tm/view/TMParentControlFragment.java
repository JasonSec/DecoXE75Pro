package com.tplink.tpm5.component.more.report.tm.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import androidx.core.view.d0;
import androidx.lifecycle.w0;
import ci.u;
import com.google.android.material.tabs.TabLayout;
import com.tplink.design.dialog.b;
import com.tplink.design.menu.TPListPopupWindow;
import com.tplink.design.menu.TPSimplePopupAdapter;
import com.tplink.design.menu.TPSimplePopupMenuItem;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseFragment;
import com.tplink.tpm5.component.more.report.tm.adapter.h;
import com.tplink.tpm5.component.more.report.tm.repository.bo.AppWebsiteBean;
import com.tplink.tpm5.component.more.report.tm.repository.bo.ForbiddenAppWebsiteBean;
import com.tplink.tpm5.component.more.report.tm.repository.bo.OwnerInfoBean;
import com.tplink.tpm5.component.more.report.tm.repository.bo.ParentalControlBean;
import gk.zd;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.d1;
import sb.c;
import sb.d;

public class TMParentControlFragment extends BaseFragment<zd> {

    /* renamed from: s  reason: collision with root package name */
    public static final String f64539s = "parental_control_data";

    /* renamed from: l  reason: collision with root package name */
    private OwnerInfoBean f64540l;

    /* renamed from: m  reason: collision with root package name */
    private ParentalControlBean f64541m;

    /* renamed from: n  reason: collision with root package name */
    private u f64542n;

    /* renamed from: o  reason: collision with root package name */
    private h f64543o;

    /* renamed from: p  reason: collision with root package name */
    private h f64544p;

    /* renamed from: q  reason: collision with root package name */
    private boolean f64545q = false;

    /* renamed from: r  reason: collision with root package name */
    private c f64546r;

    class a implements TabLayout.d {
        a() {
        }

        public void C(TabLayout.g gVar) {
        }

        public void N(TabLayout.g gVar) {
        }

        public void q(TabLayout.g gVar) {
            TMParentControlFragment.this.V1(gVar.k());
        }
    }

    private List<AppWebsiteBean> C1(List<AppWebsiteBean> list) {
        ArrayList arrayList = new ArrayList();
        for (AppWebsiteBean next : list) {
            if (!uj.a.f(next.getUrl())) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    private List<ForbiddenAppWebsiteBean> D1(List<ForbiddenAppWebsiteBean> list) {
        ArrayList arrayList = new ArrayList();
        for (ForbiddenAppWebsiteBean next : list) {
            if (!uj.a.f(next.getUrl())) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    private void E1() {
        if (getArguments() != null && getArguments().getSerializable(f64539s) != null) {
            this.f64541m = (ParentalControlBean) getArguments().getSerializable(f64539s);
        }
    }

    private void F1() {
        List<OwnerInfoBean> owners = this.f64541m.getOwners();
        g.g(((zd) this.f21616j).f86900b.f48802o).h(new b0(this)).r(new c0(this, owners)).s().j(new d0(this, owners)).c(new e0(this, owners));
        g.g(((zd) this.f21616j).f86900b.f48801n).t().r(new f0(this));
    }

    private void G1() {
        String str;
        TabLayout.g gVar;
        List owners = this.f64541m.getOwners();
        if (owners == null) {
            owners = new ArrayList();
        }
        boolean isEmpty = owners.isEmpty();
        ((zd) this.f21616j).f86900b.f48807t.L();
        ((zd) this.f21616j).f86900b.f48807t.setVisibility(isEmpty ? 8 : 0);
        if (!isEmpty) {
            for (int i10 = 0; i10 < owners.size(); i10++) {
                TabLayout.g I = ((zd) this.f21616j).f86900b.f48807t.I();
                I.u(R.layout.layout_tab_homecare_avira_report_owner);
                ImageView imageView = (ImageView) I.g().findViewById(R.id.iv_avatar);
                TextView textView = (TextView) I.g().findViewById(R.id.tv_name);
                Bitmap p10 = this.f64542n.p(((OwnerInfoBean) owners.get(i10)).getOwnerId());
                if (p10 != null) {
                    imageView.setImageBitmap(p10);
                }
                if (TextUtils.isEmpty(((OwnerInfoBean) owners.get(i10)).getName())) {
                    textView.setContentDescription(getString(R.string.mp_report_member));
                }
                textView.setText(((OwnerInfoBean) owners.get(i10)).getName());
                ((zd) this.f21616j).f86900b.f48807t.i(I);
                if (((zd) this.f21616j).f86900b.f48807t.D(i10) != null) {
                    if (TextUtils.isEmpty(((OwnerInfoBean) owners.get(i10)).getName())) {
                        gVar = ((zd) this.f21616j).f86900b.f48807t.D(i10);
                        str = getString(R.string.mp_report_member);
                    } else {
                        gVar = ((zd) this.f21616j).f86900b.f48807t.D(i10);
                        str = ((OwnerInfoBean) owners.get(i10)).getName();
                    }
                    gVar.D(str);
                    T t10 = this.f21616j;
                    ((zd) t10).f86900b.f48807t.a0(((zd) t10).f86900b.f48807t.D(i10));
                }
                if (i10 == 0) {
                    I.r();
                    V1(0);
                    this.f64540l = this.f64541m.getOwners().get(0);
                }
            }
            int b10 = com.tplink.libtputility.platform.a.b(requireContext(), 0.0f);
            LinearLayout linearLayout = (LinearLayout) ((zd) this.f21616j).f86900b.f48807t.getChildAt(0);
            for (int i11 = 0; i11 < linearLayout.getChildCount(); i11++) {
                View childAt = linearLayout.getChildAt(i11);
                childAt.setPadding(0, 0, 0, 0);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
                layoutParams.setMarginStart(b10);
                if (i11 == linearLayout.getChildCount() - 1) {
                    layoutParams.setMarginEnd(b10);
                }
                childAt.setLayoutParams(layoutParams);
                childAt.invalidate();
            }
            ((zd) this.f21616j).f86900b.f48807t.h(new a());
            return;
        }
        V1(-1);
    }

    private void H1() {
        U1();
        ((zd) this.f21616j).f86900b.f48799l.setVisibility(8);
        ((zd) this.f21616j).f86900b.f48800m.setVisibility(8);
        ((zd) this.f21616j).f86900b.f48794g.setVisibility(8);
        this.f64543o = new h(false);
        this.f64544p = new h(true);
        ((zd) this.f21616j).f86900b.f48806s.setAdapter(this.f64543o);
        ((zd) this.f21616j).f86900b.f48804q.setAdapter(this.f64544p);
        this.f64543o.l(new v(this));
        this.f64544p.l(new w(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ d1 I1(List list) {
        int selectedTabPosition = ((zd) this.f21616j).f86900b.f48807t.getSelectedTabPosition();
        if (selectedTabPosition <= 0) {
            return null;
        }
        T t10 = this.f21616j;
        ((zd) t10).f86900b.f48807t.R(((zd) t10).f86900b.f48807t.D(selectedTabPosition - 1));
        T t11 = this.f21616j;
        ((zd) t11).f86900b.f48807t.announceForAccessibility(((OwnerInfoBean) list.get(((zd) t11).f86900b.f48807t.getSelectedTabPosition())).getName());
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String J1() {
        if (((zd) this.f21616j).f86900b.f48810w.getVisibility() == 8) {
            return getString(R.string.report_online_behavior);
        }
        return g.s(getString(R.string.report_online_behavior), getString(R.string.homecare_example));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String K1() {
        return getString(R.string.mp_report_swipe_up_or_down_to_select_profile);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String L1(List list) {
        return g.s(getString(R.string.mp_report_profile_selector), ((OwnerInfoBean) list.get(((zd) this.f21616j).f86900b.f48807t.getSelectedTabPosition())).getName());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ d1 M1(List list) {
        int selectedTabPosition = ((zd) this.f21616j).f86900b.f48807t.getSelectedTabPosition();
        if (selectedTabPosition >= ((zd) this.f21616j).f86900b.f48807t.getTabCount() - 1) {
            return null;
        }
        T t10 = this.f21616j;
        ((zd) t10).f86900b.f48807t.R(((zd) t10).f86900b.f48807t.D(selectedTabPosition + 1));
        T t11 = this.f21616j;
        ((zd) t11).f86900b.f48807t.announceForAccessibility(((OwnerInfoBean) list.get(((zd) t11).f86900b.f48807t.getSelectedTabPosition())).getName());
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N1(View view) {
        if (this.f64546r == null) {
            this.f64546r = new c();
        }
        if (!this.f64546r.b(d.b("com/tplink/tpm5/component/more/report/tm/view/TMParentControlFragment", "lambda$initView$3", new Object[]{view}))) {
            W1(view, ((AppWebsiteBean) view.getTag()).getUrl(), this.f64540l);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O1(View view) {
        if (this.f64546r == null) {
            this.f64546r = new c();
        }
        if (!this.f64546r.b(d.b("com/tplink/tpm5/component/more/report/tm/view/TMParentControlFragment", "lambda$initView$4", new Object[]{view}))) {
            X1(view, (String) view.getTag());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P1(boolean z10, String str, OwnerInfoBean ownerInfoBean, AdapterView adapterView, View view, int i10, long j10) {
        String str2;
        Context context;
        if (z10) {
            if (i10 == 0) {
                context = getContext();
                str2 = String.format("https://www.google.com/search?q=%s&ie=utf-8&oe=utf-8", new Object[]{str});
            } else {
                b.l(requireContext());
                this.f64542n.m0(ownerInfoBean.getOwnerId(), str);
                return;
            }
        } else if (i10 == 0) {
            context = getContext();
            str2 = String.format("https://www.google.com/search?q=%s&ie=utf-8&oe=utf-8", new Object[]{str});
        } else {
            b.l(requireContext());
            this.f64542n.l0(ownerInfoBean.getOwnerId(), str);
            return;
        }
        com.tplink.libtputility.platform.a.p(context, str2);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q1(String str, AdapterView adapterView, View view, int i10, long j10) {
        if (i10 == 0) {
            com.tplink.libtputility.platform.a.p(getContext(), String.format("https://www.google.com/search?q=%s&ie=utf-8&oe=utf-8", new Object[]{str}));
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x00bd, code lost:
        if (r9.f64545q != false) goto L_0x00c6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x00c2, code lost:
        if (r9.f64545q != false) goto L_0x00c6;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ void R1(java.lang.Integer r10) {
        /*
            r9 = this;
            r0 = 2131958635(0x7f131b6b, float:1.9553888E38)
            java.lang.String r1 = r9.getString(r0)
            r2 = 2131958636(0x7f131b6c, float:1.955389E38)
            java.lang.String r3 = r9.getString(r2)
            com.tplink.design.dialog.b.d()
            r4 = 2131958413(0x7f131a8d, float:1.9553437E38)
            r5 = 2131958408(0x7f131a88, float:1.9553427E38)
            if (r10 == 0) goto L_0x00c0
            int r6 = r10.intValue()
            r7 = 0
            r8 = 1
            if (r6 != 0) goto L_0x0041
            android.content.Context r10 = r9.requireContext()
            java.lang.Object[] r0 = new java.lang.Object[r8]
            boolean r2 = r9.f64545q
            if (r2 == 0) goto L_0x002c
            goto L_0x002d
        L_0x002c:
            r1 = r3
        L_0x002d:
            r0[r7] = r1
            r1 = 2131958414(0x7f131a8e, float:1.955344E38)
            java.lang.String r0 = r9.getString(r1, r0)
            r1 = 0
            com.tplink.design.dialog.b.u(r10, r1, r0)
            ci.u r10 = r9.f64542n
            r10.i0()
            goto L_0x00d5
        L_0x0041:
            int r1 = r10.intValue()
            r3 = -3401(0xfffffffffffff2b7, float:NaN)
            if (r1 != r3) goto L_0x0099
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
            ci.u r3 = r9.f64542n
            int r3 = r3.I()
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1[r7] = r2
            boolean r2 = r9.f64545q
            if (r2 == 0) goto L_0x0078
            goto L_0x0079
        L_0x0078:
            r10 = r0
        L_0x0079:
            r1[r8] = r10
            r10 = 2131958415(0x7f131a8f, float:1.9553442E38)
            java.lang.String r10 = r9.getString(r10, r1)
        L_0x0082:
            T r0 = r9.f21616j
            gk.zd r0 = (gk.zd) r0
            android.widget.LinearLayout r0 = r0.getRoot()
            nk.b.D(r10, r0)
            ci.u r10 = r9.f64542n
            com.tplink.tpm5.component.more.report.tm.repository.bo.OwnerInfoBean r0 = r9.f64540l
            java.lang.String r0 = r0.getOwnerId()
            r10.h0(r0)
            goto L_0x00d5
        L_0x0099:
            int r10 = r10.intValue()
            r1 = -3403(0xfffffffffffff2b5, float:NaN)
            if (r10 != r1) goto L_0x00bb
            java.lang.String r10 = r9.getString(r0)
            java.lang.String r0 = r9.getString(r2)
            java.lang.Object[] r1 = new java.lang.Object[r8]
            boolean r2 = r9.f64545q
            if (r2 == 0) goto L_0x00b0
            goto L_0x00b1
        L_0x00b0:
            r10 = r0
        L_0x00b1:
            r1[r7] = r10
            r10 = 2131958412(0x7f131a8c, float:1.9553435E38)
            java.lang.String r10 = r9.getString(r10, r1)
            goto L_0x0082
        L_0x00bb:
            boolean r10 = r9.f64545q
            if (r10 == 0) goto L_0x00c5
            goto L_0x00c6
        L_0x00c0:
            boolean r10 = r9.f64545q
            if (r10 == 0) goto L_0x00c5
            goto L_0x00c6
        L_0x00c5:
            r4 = r5
        L_0x00c6:
            java.lang.String r10 = r9.getString(r4)
            T r0 = r9.f21616j
            gk.zd r0 = (gk.zd) r0
            android.widget.LinearLayout r0 = r0.getRoot()
            nk.b.D(r10, r0)
        L_0x00d5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.report.tm.view.TMParentControlFragment.R1(java.lang.Integer):void");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S1(Boolean bool) {
        String string = getString(R.string.parent_control_website);
        String string2 = getString(R.string.parent_control_website_app);
        b.d();
        if (bool == null || !bool.booleanValue()) {
            Object[] objArr = new Object[1];
            if (!this.f64545q) {
                string = string2;
            }
            objArr[0] = string;
            nk.b.D(getString(R.string.parent_control_failed_to_unblock, objArr), ((zd) this.f21616j).getRoot());
            return;
        }
        Context requireContext = requireContext();
        Object[] objArr2 = new Object[1];
        if (!this.f64545q) {
            string = string2;
        }
        objArr2[0] = string;
        b.u(requireContext, (Integer) null, getString(R.string.parent_control_unblock_website_success, objArr2));
        this.f64542n.h0(this.f64540l.getOwnerId());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T1(Boolean bool) {
        if (bool != null && !bool.booleanValue()) {
            this.f64545q = true;
            U1();
        }
    }

    private void U1() {
        TextView textView = ((zd) this.f21616j).f86900b.B;
        Object[] objArr = new Object[1];
        boolean z10 = this.f64545q;
        int i10 = R.string.parent_control_filter_website;
        objArr[0] = getString(z10 ? R.string.parent_control_filter_website : R.string.parent_control_websites_apps);
        textView.setText(getString(R.string.monthly_report_visit_title, objArr));
        TextView textView2 = ((zd) this.f21616j).f86900b.f48813z;
        Object[] objArr2 = new Object[1];
        if (!this.f64545q) {
            i10 = R.string.parent_control_websites_apps;
        }
        objArr2[0] = getString(i10);
        textView2.setText(getString(R.string.monthly_report_block_title, objArr2));
    }

    /* access modifiers changed from: private */
    public void V1(int i10) {
        if (i10 >= 0) {
            this.f64540l = this.f64541m.getOwners().get(i10);
            this.f64543o.k(C1(this.f64541m.getOwners().get(i10).getAppWebList()), (List<ForbiddenAppWebsiteBean>) null);
            this.f64544p.k((List<AppWebsiteBean>) null, D1(this.f64541m.getOwners().get(i10).getForbiddenAppWebList()));
            return;
        }
        this.f64543o.k((List<AppWebsiteBean>) null, (List<ForbiddenAppWebsiteBean>) null);
        this.f64544p.k((List<AppWebsiteBean>) null, (List<ForbiddenAppWebsiteBean>) null);
    }

    private void W1(View view, String str, OwnerInfoBean ownerInfoBean) {
        TPSimplePopupMenuItem tPSimplePopupMenuItem;
        boolean L = this.f64542n.L(ownerInfoBean, str);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new TPSimplePopupMenuItem((int) R.string.m6_monthly_report_search_title, 0));
        if (!L) {
            tPSimplePopupMenuItem = new TPSimplePopupMenuItem((int) R.string.common_block, 0);
        }
        arrayList.add(tPSimplePopupMenuItem);
        new TPListPopupWindow(requireContext(), view).k(new TPSimplePopupAdapter(requireContext(), arrayList)).o(new z(this, L, str, ownerInfoBean)).l(d0.f9815c).s();
    }

    private void X1(View view, String str) {
        new TPListPopupWindow(requireContext(), view).k(new TPSimplePopupAdapter(requireContext(), new ArrayList(Collections.singleton(new TPSimplePopupMenuItem((int) R.string.m6_monthly_report_search_title, 0))))).o(new a0(this, str)).l(d0.f9815c).s();
    }

    private void Y1() {
        this.f64542n.s().j(getViewLifecycleOwner(), new u(this));
        this.f64542n.H().j(getViewLifecycleOwner(), new x(this));
        this.f64542n.v().j(getViewLifecycleOwner(), new y(this));
    }

    /* access modifiers changed from: protected */
    /* renamed from: B1 */
    public zd q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f21616j = zd.d(layoutInflater, viewGroup, false);
        E1();
        H1();
        return (zd) this.f21616j;
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        this.f64542n = (u) new w0(requireActivity()).a(u.class);
        Y1();
        G1();
        F1();
    }

    public void onStart() {
        super.onStart();
        ViewParent parent = ((zd) this.f28066b).getRoot().getParent();
        if (parent instanceof ViewGroup) {
            ViewCompat.R1((View) parent, 2);
        }
    }
}
