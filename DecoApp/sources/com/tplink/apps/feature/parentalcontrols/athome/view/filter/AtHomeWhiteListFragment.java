package com.tplink.apps.feature.parentalcontrols.athome.view.filter;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.parentalcontrols.athome.adapter.k3;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.apps.feature.parentalcontrols.athome.view.base.AtHomeBaseActivity;
import com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.dialog.b;
import com.tplink.libtputility.platform.a;
import dagger.hilt.android.AndroidEntryPoint;
import g8.m;
import java.util.ArrayList;
import java.util.List;
import pb.b;
import sb.c;
import sb.d;

@AndroidEntryPoint
public class AtHomeWhiteListFragment extends m0<m, AtHomeProfileDetailViewModel> {

    /* renamed from: t  reason: collision with root package name */
    private m f36629t;

    /* renamed from: u  reason: collision with root package name */
    private k3 f36630u;

    /* renamed from: v  reason: collision with root package name */
    private String f36631v;

    /* renamed from: w  reason: collision with root package name */
    private final List<String> f36632w = new ArrayList();

    /* renamed from: x  reason: collision with root package name */
    private c f36633x;

    /* access modifiers changed from: private */
    public /* synthetic */ void S1(View view) {
        if (this.f36633x == null) {
            this.f36633x = new c();
        }
        if (!this.f36633x.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/filter/AtHomeWhiteListFragment", "lambda$initView$0", new Object[]{view}))) {
            String str = (String) view.getTag();
            this.f36631v = str;
            Y1(str);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T1(Boolean bool) {
        b.d();
        if (bool == null) {
            return;
        }
        if (bool.booleanValue()) {
            this.f36632w.remove(this.f36631v);
            B1();
            return;
        }
        com.tplink.apps.feature.parentalcontrols.athome.utils.d.w(getString(c.k.common_failed_to_save_changes, getString(c.h.parent_control_filter_content_allow_list)), ((m) this.f28066b).getRoot());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U1(String str, DialogInterface dialogInterface, int i10) {
        Z1(str);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V1(String str, DialogInterface dialogInterface, int i10) {
        a.p(getContext(), String.format("https://www.google.com/search?q=%s&ie=utf-8&oe=utf-8", new Object[]{str}));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W1(String str, DialogInterface dialogInterface, int i10) {
        b.n(requireContext(), (Integer) null, (CharSequence) null);
        ((AtHomeProfileDetailViewModel) this.f36480l).M3(this.f36479k.g0(), str);
    }

    public static AtHomeWhiteListFragment X1(String str) {
        Bundle bundle = new Bundle();
        bundle.putString(AtHomeBaseActivity.S, str);
        AtHomeWhiteListFragment atHomeWhiteListFragment = new AtHomeWhiteListFragment();
        atHomeWhiteListFragment.setArguments(bundle);
        return atHomeWhiteListFragment;
    }

    private void Y1(String str) {
        new x2.b(requireContext()).n(str).B(c.k.common_remove, new y(this, str)).r(c.h.m6_monthly_report_search_title, new z(this, str)).O();
    }

    private void Z1(String str) {
        new x2.b(requireContext(), b.p.ThemeOverlay_TPDesign_Dialog_Error).n(String.format(getString(c.h.parent_control_website_remove_message), new Object[]{str, this.f36479k.getName()})).B(c.k.common_remove, new b0(this, str)).r(c.k.common_cancel, (DialogInterface.OnClickListener) null).O();
    }

    /* access modifiers changed from: protected */
    public void B1() {
        int i10;
        TPBlankView tPBlankView;
        this.f36630u.o(this.f36632w);
        if (this.f36632w.isEmpty()) {
            tPBlankView = this.f36629t.f47407d;
            i10 = 0;
        } else {
            tPBlankView = this.f36629t.f47407d;
            i10 = 8;
        }
        tPBlankView.setVisibility(i10);
    }

    /* access modifiers changed from: protected */
    public void C1() {
        k3 k3Var = new k3();
        this.f36630u = k3Var;
        k3Var.n(new a0(this));
        this.f36629t.f47412i.setAdapter(this.f36630u);
        this.f36629t.f47411h.setVisibility(8);
    }

    /* access modifiers changed from: protected */
    public void G1() {
        ((AtHomeProfileDetailViewModel) this.f36480l).H2().j(this, new x(this));
    }

    /* access modifiers changed from: protected */
    /* renamed from: R1 */
    public m q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f36629t = m.d(layoutInflater, viewGroup, false);
        setHasOptionsMenu(true);
        j1(this.f36629t.f47409f.f22378b);
        this.f36629t.f47409f.f22378b.setTitle(c.h.parent_control_filter_content_allow_list);
        return this.f36629t;
    }

    public void onCreateOptionsMenu(@NonNull Menu menu, @NonNull MenuInflater menuInflater) {
        super.onCreateOptionsMenu(menu, menuInflater);
        menu.clear();
    }

    /* access modifiers changed from: protected */
    public void s1() {
        super.s1();
        this.f36632w.clear();
        if (this.f36479k.z0() != null) {
            this.f36632w.addAll(this.f36479k.z0());
        }
    }

    /* access modifiers changed from: protected */
    public Class<AtHomeProfileDetailViewModel> v1() {
        return AtHomeProfileDetailViewModel.class;
    }
}
