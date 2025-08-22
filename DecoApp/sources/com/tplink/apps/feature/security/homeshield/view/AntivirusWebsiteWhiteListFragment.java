package com.tplink.apps.feature.security.homeshield.view;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.c;
import androidx.lifecycle.w0;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.security.homeshield.adapter.v;
import com.tplink.apps.feature.security.homeshield.c;
import com.tplink.apps.feature.security.homeshield.viewmodel.AntivirusSecurityViewModel;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.snackbar.TPSnackBar;
import com.tplink.design.topbar.TPTopBar;
import com.tplink.libtputility.platform.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import o8.w;
import pb.b;
import sb.d;
import x2.b;

public class AntivirusWebsiteWhiteListFragment extends BaseMvvmModalSheet<w> {

    /* renamed from: y2  reason: collision with root package name */
    private static final String f39292y2 = "antivirus_website_white_list";
    private final List<String> V1 = new ArrayList();

    /* renamed from: b2  reason: collision with root package name */
    private v f39293b2;

    /* renamed from: i2  reason: collision with root package name */
    private AntivirusSecurityViewModel f39294i2;

    /* renamed from: v2  reason: collision with root package name */
    private boolean f39295v2;

    /* renamed from: w2  reason: collision with root package name */
    private c f39296w2;

    /* renamed from: x2  reason: collision with root package name */
    private sb.c f39297x2;

    private void F3() {
        h2(Boolean.valueOf(I3()));
    }

    private void G3() {
        ArrayList<String> stringArrayList;
        if (getArguments() != null && (stringArrayList = getArguments().getStringArrayList(f39292y2)) != null) {
            this.V1.addAll(stringArrayList);
        }
    }

    private void H3() {
        Z3();
        ((w) this.Y).f49454c.setBlankActionClickListener(new c4(this));
        ((w) this.Y).f49453b.setOnClickListener(new d4(this));
        v vVar = new v();
        this.f39293b2 = vVar;
        vVar.q(new e4(this));
        ((w) this.Y).f49457f.setAdapter(this.f39293b2);
        this.f39293b2.s(new ArrayList(this.V1));
    }

    private boolean I3() {
        ArrayList arrayList = new ArrayList(this.V1);
        ArrayList arrayList2 = new ArrayList(this.f39293b2.j());
        Collections.sort(arrayList);
        Collections.sort(arrayList2);
        return !arrayList.equals(arrayList2);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J3(TPModalBottomSheet tPModalBottomSheet) {
        if (I3()) {
            X3();
        } else {
            dismiss();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K3(TPModalBottomSheet tPModalBottomSheet) {
        V3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L3(View view) {
        if (this.f39297x2 == null) {
            this.f39297x2 = new sb.c();
        }
        if (!this.f39297x2.b(d.b("com/tplink/apps/feature/security/homeshield/view/AntivirusWebsiteWhiteListFragment", "lambda$initView$5", new Object[]{view}))) {
            W3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M3(View view) {
        if (this.f39297x2 == null) {
            this.f39297x2 = new sb.c();
        }
        if (!this.f39297x2.b(d.b("com/tplink/apps/feature/security/homeshield/view/AntivirusWebsiteWhiteListFragment", "lambda$initView$6", new Object[]{view}))) {
            W3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N3(String str) {
        this.f39293b2.i(str);
        ((w) this.Y).f49454c.setVisibility(8);
        ((w) this.Y).f49455d.setVisibility(0);
        V3();
        F3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O3(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
        dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P3(String str, DialogInterface dialogInterface, int i10) {
        this.f39293b2.j().remove(str);
        this.f39293b2.notifyDataSetChanged();
        if (this.f39293b2.j().isEmpty()) {
            ((w) this.Y).f49454c.setVisibility(0);
            ((w) this.Y).f49455d.setVisibility(8);
        }
        F3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q3(String str, DialogInterface dialogInterface, int i10) {
        a.p(requireContext(), String.format("https://www.google.com/search?q=%s&ie=utf-8&oe=utf-8", new Object[]{str}));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R3(List list) {
        this.V1.clear();
        this.V1.addAll(list);
        Z3();
        this.f39293b2.s(new ArrayList(this.V1));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T3(Boolean bool) {
        if (bool == null) {
            U3(true);
            return;
        }
        boolean booleanValue = bool.booleanValue();
        U3(false);
        if (booleanValue) {
            h2(Boolean.FALSE);
            this.V1.clear();
            this.V1.addAll(this.f39293b2.j());
            F3();
            if (this.f39295v2) {
                dismiss();
            }
            c cVar = this.f39296w2;
            if (cVar != null && this.f39295v2) {
                cVar.dismiss();
                return;
            }
            return;
        }
        Window window = requireDialog().getWindow();
        Objects.requireNonNull(window);
        TPSnackBar.p(window.getDecorView(), getString(c.k.common_failed_to_save_changes, getString(c.f.security_approved_websites)), new y3());
    }

    private void U3(boolean z10) {
        TPTopBar W0 = W0();
        if (W0 != null) {
            W0.setEndOptionLoadingIndicatorVisible(z10);
        }
    }

    private void V3() {
        this.f39295v2 = true;
        this.f39294i2.c1(this.f39293b2.j());
    }

    private void W3() {
        CommonAddWebsiteFragment F3 = CommonAddWebsiteFragment.F3((ArrayList) this.f39293b2.j(), this.f39294i2.T());
        F3.G3(new x3(this));
        F3.show(getChildFragmentManager(), "showAddWebsiteDlg");
    }

    private void X3() {
        new b(requireContext(), c.l.ThemeOverlay_MP_Dialog_Error_Negative).m(c.f.security_discard_change_message).r(c.f.security_discard, new z3(this)).B(c.f.security_keep_editing, (DialogInterface.OnClickListener) null).O();
    }

    /* access modifiers changed from: private */
    public void Y3(View view) {
        if (this.f39297x2 == null) {
            this.f39297x2 = new sb.c();
        }
        if (!this.f39297x2.b(d.b("com/tplink/apps/feature/security/homeshield/view/AntivirusWebsiteWhiteListFragment", "showRemoveDlg", new Object[]{view}))) {
            String str = (String) view.getTag();
            androidx.appcompat.app.c a10 = new b(requireContext(), b.p.ThemeOverlay_TPDesign_Dialog_Error).n(str).B(c.k.common_remove, new t3(this, str)).r(c.f.kid_shield_web_filter_allowed_websites_visit, new w3(this, str)).a();
            this.f39296w2 = a10;
            a10.show();
        }
    }

    private void Z3() {
        if (this.Y != null) {
            if (this.V1.isEmpty()) {
                ((w) this.Y).f49454c.setVisibility(0);
                ((w) this.Y).f49455d.setVisibility(8);
                return;
            }
            ((w) this.Y).f49454c.setVisibility(8);
            ((w) this.Y).f49455d.setVisibility(0);
        }
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: E3 */
    public w G2(@NonNull View view, @Nullable Bundle bundle) {
        G3();
        return w.a(view);
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        u2(Integer.valueOf(c.f.mp_svg_nav_cross));
        q2(Integer.valueOf(c.k.common_close));
        o2(Integer.valueOf(c.k.common_save));
        C2(Integer.valueOf(c.f.security_approved_websites));
        Boolean bool = Boolean.FALSE;
        U1(bool);
        S1(Integer.valueOf(c.d.sheet_security_allowed_websites));
        h2(bool);
        b2(new a4(this));
        V1(new b4(this));
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        AntivirusSecurityViewModel antivirusSecurityViewModel = (AntivirusSecurityViewModel) new w0(requireActivity()).a(AntivirusSecurityViewModel.class);
        this.f39294i2 = antivirusSecurityViewModel;
        antivirusSecurityViewModel.j0().j(this, new u3(this));
        this.f39294i2.k0().j(this, new v3(this));
        H3();
    }
}
