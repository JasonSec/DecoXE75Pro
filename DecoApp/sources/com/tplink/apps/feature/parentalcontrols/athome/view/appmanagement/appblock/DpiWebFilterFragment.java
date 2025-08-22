package com.tplink.apps.feature.parentalcontrols.athome.view.appmanagement.appblock;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.app.c;
import com.tplink.apps.data.parentalcontrols.athome.model.a;
import com.tplink.apps.data.parentalcontrols.athome.model.m;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.parentalcontrols.athome.adapter.k3;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.apps.feature.parentalcontrols.athome.view.base.AtHomeBaseActivity;
import com.tplink.apps.feature.parentalcontrols.athome.view.filter.CommonAddWebsiteFragment;
import com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.topbar.TPTopBar;
import dagger.hilt.android.AndroidEntryPoint;
import g8.n1;
import g8.q;
import java.util.ArrayList;
import java.util.List;
import pb.b;
import sb.d;
import x2.b;

@AndroidEntryPoint
public class DpiWebFilterFragment extends h0 {
    private TPModalBottomSheet.Builder A;
    private TPModalBottomSheet B;
    private n1 C;
    private TPTopBar D;
    private final List<String> E = new ArrayList();
    private boolean F;
    private c G;
    private sb.c H;

    /* renamed from: z  reason: collision with root package name */
    private k3 f36334z;

    public static DpiWebFilterFragment A2(String str) {
        Bundle bundle = new Bundle();
        bundle.putString(AtHomeBaseActivity.S, str);
        DpiWebFilterFragment dpiWebFilterFragment = new DpiWebFilterFragment();
        dpiWebFilterFragment.setArguments(bundle);
        return dpiWebFilterFragment;
    }

    private void B2(boolean z10) {
        this.f36334z.m(z10);
        n1 n1Var = this.C;
        if (n1Var != null) {
            n1Var.f47452b.setClickable(!z10);
            this.C.f47453c.setClickable(!z10);
        }
    }

    private void C2() {
        CommonAddWebsiteFragment F3 = CommonAddWebsiteFragment.F3((ArrayList) this.f36334z.h(), ((AtHomeProfileDetailViewModel) this.f36480l).i());
        F3.G3(new u(this));
        F3.show(getChildFragmentManager(), "showAddWebsiteDlg");
    }

    private void D2() {
        TPModalBottomSheet.Builder g10 = new TPModalBottomSheet.Builder().u(TPModalBottomSheet.ScreenType.FULL_SCREEN).A(c.f.mp_svg_nav_cross).x(c.k.common_close).p(c.k.common_save).G(c.h.kid_shield_web_filter_allowed_websites_title).h(false).f(c.e.sheet_dpi_allowed_websites).l(false).t(new a0(this)).s(new b0(this)).g(new c0(this));
        this.A = g10;
        this.B = (TPModalBottomSheet) g10.L(getChildFragmentManager(), "");
    }

    private void E2() {
        new b(requireContext(), c.l.ThemeOverlay_MP_Dialog_Error_Negative).m(c.h.parent_control_discard_change_message).r(c.h.parent_control_discard, new s(this)).B(c.h.parent_control_keep_editing, (DialogInterface.OnClickListener) null).O();
    }

    private void F2(String str) {
        new b(requireContext()).J(c.h.kid_shield_allowed_website_conflict_title).m(c.h.kid_shield_allowed_website_conflict_message).B(c.h.kid_shield_add_anyway, new t(this, str)).r(c.k.common_cancel, (DialogInterface.OnClickListener) null).O();
    }

    /* access modifiers changed from: private */
    public void G2(View view) {
        if (this.H == null) {
            this.H = new sb.c();
        }
        if (!this.H.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/appmanagement/appblock/DpiWebFilterFragment", "showRemoveDlg", new Object[]{view}))) {
            String str = (String) view.getTag();
            androidx.appcompat.app.c a10 = new b(requireContext(), b.p.ThemeOverlay_TPDesign_Dialog_Error).n(str).B(c.k.common_remove, new d0(this, str)).r(c.h.kid_shield_web_filter_allowed_websites_visit, new e0(this, str)).a();
            this.G = a10;
            a10.show();
        }
    }

    private void H2() {
        if (this.C != null) {
            if (this.f36479k.z0() == null || this.f36479k.z0().isEmpty()) {
                this.C.f47453c.setVisibility(0);
                this.C.f47454d.setVisibility(8);
                return;
            }
            this.C.f47453c.setVisibility(8);
            this.C.f47454d.setVisibility(0);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S1(View view) {
        if (this.H == null) {
            this.H = new sb.c();
        }
        if (!this.H.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/appmanagement/appblock/DpiWebFilterFragment", "lambda$initView$0", new Object[]{view}))) {
            D2();
        }
    }

    private void l2() {
        this.F = true;
        a aVar = new a();
        aVar.W0(this.f36478j);
        aVar.e1(this.f36334z.h());
        aVar.c1(this.E);
        ((AtHomeProfileDetailViewModel) this.f36480l).K3(aVar);
        B2(true);
    }

    private void m2() {
        TPModalBottomSheet.Builder builder = this.A;
        if (builder != null) {
            builder.l(o2());
        }
    }

    private boolean n2(String str) {
        return this.E.contains(str);
    }

    private boolean o2() {
        return com.tplink.apps.feature.parentalcontrols.athome.utils.d.p(this.f36479k.z0(), this.f36334z.h());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p2(Boolean bool) {
        TPTopBar tPTopBar = this.D;
        if (tPTopBar != null) {
            tPTopBar.setEndOptionLoadingIndicatorVisible(bool == null);
            m2();
        }
        if (bool != null) {
            B2(false);
            if (!bool.booleanValue()) {
                com.tplink.apps.feature.parentalcontrols.athome.utils.d.w(getString(c.k.common_failed_to_save_changes, getString(c.h.kid_shield_web_filter_title)), ((q) this.f28066b).getRoot());
            } else if (this.B == null || !this.F) {
                H2();
                ArrayList arrayList = new ArrayList();
                if (this.f36479k.z0() != null) {
                    arrayList.addAll(this.f36479k.z0());
                }
                this.f36334z.o(arrayList);
                m2();
            } else {
                if (this.f36479k.z0() == null) {
                    this.f36479k.e1(new ArrayList());
                }
                this.f36479k.z0().clear();
                this.f36479k.z0().addAll(this.f36334z.h());
                this.B.dismiss();
                androidx.appcompat.app.c cVar = this.G;
                if (cVar != null) {
                    cVar.dismiss();
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q2(String str) {
        if (n2(str)) {
            F2(str);
            return;
        }
        this.f36334z.g(str);
        this.C.f47453c.setVisibility(8);
        this.C.f47454d.setVisibility(0);
        m2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r2(TPModalBottomSheet tPModalBottomSheet) {
        this.F = false;
        if (!o2() || ((AtHomeProfileDetailViewModel) this.f36480l).c2().f() == null) {
            tPModalBottomSheet.dismiss();
        } else {
            E2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s2(TPModalBottomSheet tPModalBottomSheet) {
        l2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t2(View view) {
        if (this.H == null) {
            this.H = new sb.c();
        }
        if (!this.H.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/appmanagement/appblock/DpiWebFilterFragment", "lambda$showAllowedWebsitesDialog$4", new Object[]{view}))) {
            C2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u2(View view) {
        if (this.H == null) {
            this.H = new sb.c();
        }
        if (!this.H.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/appmanagement/appblock/DpiWebFilterFragment", "lambda$showAllowedWebsitesDialog$5", new Object[]{view}))) {
            C2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v2(TPModalBottomSheet tPModalBottomSheet, View view) {
        this.C = n1.a(view);
        this.D = (TPTopBar) view.getRootView().findViewById(b.h.bottom_sheet_topbar);
        H2();
        this.C.f47453c.setBlankActionClickListener(new y(this));
        this.C.f47452b.setOnClickListener(new z(this));
        this.C.f47456f.setAdapter(this.f36334z);
        ArrayList arrayList = new ArrayList();
        if (this.f36479k.z0() != null) {
            arrayList.addAll(this.f36479k.z0());
        }
        this.f36334z.o(arrayList);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w2(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
        TPModalBottomSheet tPModalBottomSheet = this.B;
        if (tPModalBottomSheet != null) {
            tPModalBottomSheet.dismiss();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x2(String str, DialogInterface dialogInterface, int i10) {
        this.E.remove(str);
        this.f36334z.g(str);
        this.C.f47453c.setVisibility(8);
        this.C.f47454d.setVisibility(0);
        m2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y2(String str, DialogInterface dialogInterface, int i10) {
        com.tplink.libtputility.platform.a.p(requireContext(), String.format("https://www.google.com/search?q=%s&ie=utf-8&oe=utf-8", new Object[]{str}));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z2(String str, DialogInterface dialogInterface, int i10) {
        this.f36334z.h().remove(str);
        this.f36334z.notifyDataSetChanged();
        if (this.f36334z.h().isEmpty()) {
            this.C.f47453c.setVisibility(0);
            this.C.f47454d.setVisibility(8);
        }
        m2();
    }

    /* access modifiers changed from: protected */
    public void A1() {
        if (Q0()) {
            W1(true);
            n1 n1Var = this.C;
            if (n1Var != null) {
                n1Var.f47452b.setClickable(false);
                this.C.f47453c.setClickable(false);
            }
            a aVar = new a(this.f36478j);
            m mVar = new m();
            mVar.e(this.f36626u);
            aVar.b1(mVar);
            ((AtHomeProfileDetailViewModel) this.f36480l).n(aVar);
            return;
        }
        r1();
    }

    /* access modifiers changed from: protected */
    public void C1() {
        super.C1();
        ((q) this.f28066b).f47509c.setText(c.h.parent_control_dpi_content_filter_tip);
        ((q) this.f28066b).f47511e.setTitleText(c.h.parent_control_manage_allow_list);
        ((q) this.f28066b).f47513g.setVisibility(0);
        ((q) this.f28066b).f47511e.setOnClickListener(new w(this));
        k3 k3Var = new k3();
        this.f36334z = k3Var;
        k3Var.n(new x(this));
    }

    /* access modifiers changed from: protected */
    public void G1() {
        super.G1();
        ((AtHomeProfileDetailViewModel) this.f36480l).c2().j(this, new v(this));
    }

    /* access modifiers changed from: protected */
    public boolean Q0() {
        MenuItem menuItem = this.f36481m;
        if (menuItem != null && menuItem.getActionView() != null) {
            return false;
        }
        return com.tplink.apps.feature.parentalcontrols.athome.utils.d.p(this.f36479k.w0() == null ? null : this.f36479k.w0().d(), this.f36626u);
    }

    /* access modifiers changed from: protected */
    public int Q1() {
        return c.h.kid_shield_web_filter_title;
    }

    /* access modifiers changed from: protected */
    public boolean R1() {
        return true;
    }

    /* access modifiers changed from: protected */
    public void s1() {
        super.s1();
        this.f36626u.clear();
        if (this.f36479k.w0() == null || this.f36479k.w0().d() == null) {
            m mVar = new m();
            mVar.e(new ArrayList());
            this.f36479k.b1(mVar);
        } else {
            this.f36626u.addAll(this.f36479k.w0().d());
        }
        if (this.f36479k.x0() != null) {
            this.E.addAll(this.f36479k.x0());
        }
    }
}
