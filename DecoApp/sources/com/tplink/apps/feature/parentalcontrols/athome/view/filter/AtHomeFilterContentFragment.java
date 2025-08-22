package com.tplink.apps.feature.parentalcontrols.athome.view.filter;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.CallSuper;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.data.parentalcontrols.athome.model.a;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.parentalcontrols.athome.adapter.p1;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.apps.feature.parentalcontrols.athome.view.base.AtHomeBaseActivity;
import com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel;
import dagger.hilt.android.AndroidEntryPoint;
import g8.q;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import pb.b;
import sb.c;
import sb.d;

@AndroidEntryPoint
public class AtHomeFilterContentFragment extends k0<q, AtHomeProfileDetailViewModel> {

    /* renamed from: t  reason: collision with root package name */
    private p1 f36625t;

    /* renamed from: u  reason: collision with root package name */
    protected final List<String> f36626u = new ArrayList();

    /* renamed from: v  reason: collision with root package name */
    private c f36627v;

    /* access modifiers changed from: private */
    public /* synthetic */ void S1(View view) {
        if (this.f36627v == null) {
            this.f36627v = new c();
        }
        if (!this.f36627v.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/filter/AtHomeFilterContentFragment", "lambda$initView$0", new Object[]{view}))) {
            String str = (String) view.getTag();
            if (this.f36626u.contains(str)) {
                this.f36626u.remove(str);
            } else {
                this.f36626u.add(str);
            }
            this.f36625t.s(this.f36626u);
            MenuItem menuItem = this.f36481m;
            if (menuItem != null) {
                menuItem.setEnabled(Q0());
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T1(View view) {
        if (this.f36627v == null) {
            this.f36627v = new c();
        }
        if (!this.f36627v.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/filter/AtHomeFilterContentFragment", "lambda$initView$1", new Object[]{view}))) {
            X1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U1(Boolean bool) {
        if (bool != null) {
            W1(false);
            if (bool.booleanValue()) {
                r1();
                return;
            }
            com.tplink.apps.feature.parentalcontrols.athome.utils.d.w(getString(c.k.common_failed_to_save_changes, getString(Q1())), ((q) this.f28066b).getRoot());
        }
    }

    public static AtHomeFilterContentFragment V1(String str) {
        Bundle bundle = new Bundle();
        bundle.putString(AtHomeBaseActivity.S, str);
        AtHomeFilterContentFragment atHomeFilterContentFragment = new AtHomeFilterContentFragment();
        atHomeFilterContentFragment.setArguments(bundle);
        return atHomeFilterContentFragment;
    }

    private void X1() {
        getParentFragmentManager().u().y(this).f(c.d.parental_control_container, AtHomeWhiteListFragment.X1(this.f36478j)).o((String) null).r();
    }

    /* access modifiers changed from: protected */
    public void A1() {
        if (Q0()) {
            W1(true);
            a aVar = new a(this.f36478j);
            aVar.N0(this.f36626u);
            ((AtHomeProfileDetailViewModel) this.f36480l).n(aVar);
            return;
        }
        r1();
    }

    /* access modifiers changed from: protected */
    public void B1() {
        this.f36625t.s(this.f36626u);
    }

    /* access modifiers changed from: protected */
    public void C1() {
        p1 p1Var = new p1(getContext(), R1());
        this.f36625t = p1Var;
        p1Var.r(new q(this));
        this.f36625t.setHasStableIds(true);
        ((q) this.f28066b).f47510d.setAdapter(this.f36625t);
        ((q) this.f28066b).f47510d.setItemAnimator((RecyclerView.ItemAnimator) null);
        ((q) this.f28066b).f47513g.setVisibility((this.f36479k.z0() == null || this.f36479k.z0().isEmpty()) ? 8 : 0);
        ((q) this.f28066b).f47511e.setOnClickListener(new r(this));
    }

    /* access modifiers changed from: protected */
    public void G1() {
        ((AtHomeProfileDetailViewModel) this.f36480l).a0().j(this, new p(this));
    }

    /* access modifiers changed from: protected */
    /* renamed from: P1 */
    public q q0(@NotNull @NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        q d10 = q.d(layoutInflater, viewGroup, false);
        d10.f47512f.f22378b.setTitle(Q1());
        d10.f47512f.f22378b.setNavigationIcon(c.f.mp_svg_nav_arrow_start);
        setHasOptionsMenu(true);
        j1(d10.f47512f.f22378b);
        return d10;
    }

    /* access modifiers changed from: protected */
    public boolean Q0() {
        MenuItem menuItem = this.f36481m;
        if (menuItem == null || menuItem.getActionView() == null) {
            return com.tplink.apps.feature.parentalcontrols.athome.utils.d.p(this.f36479k.O(), this.f36626u);
        }
        return false;
    }

    /* access modifiers changed from: protected */
    public int Q1() {
        return c.h.parent_control_filtered_content_title;
    }

    /* access modifiers changed from: protected */
    public boolean R1() {
        return false;
    }

    /* access modifiers changed from: protected */
    public void W1(boolean z10) {
        MenuItem menuItem = this.f36481m;
        if (menuItem != null) {
            if (z10) {
                menuItem.setActionView(b.k.tpds_menu_action_view_toolbar_loading);
            } else {
                menuItem.setActionView((View) null);
            }
        }
        this.f36625t.q(z10);
        ((q) this.f28066b).f47513g.setClickable(!z10);
    }

    /* access modifiers changed from: protected */
    public void g1() {
        super.g1();
        j1(((q) this.f28066b).f47512f.f22378b);
        B1();
    }

    public /* bridge */ /* synthetic */ Context getContext() {
        return super.getContext();
    }

    @CallSuper
    @MainThread
    public /* bridge */ /* synthetic */ void onAttach(Activity activity) {
        super.onAttach(activity);
    }

    @CallSuper
    public /* bridge */ /* synthetic */ void onAttach(Context context) {
        super.onAttach(context);
    }

    public /* bridge */ /* synthetic */ LayoutInflater onGetLayoutInflater(Bundle bundle) {
        return super.onGetLayoutInflater(bundle);
    }

    /* access modifiers changed from: protected */
    public void p1() {
        MenuItem menuItem = this.f36481m;
        if (menuItem != null) {
            menuItem.setEnabled(Q0());
        }
    }

    /* access modifiers changed from: protected */
    public void s1() {
        super.s1();
        this.f36626u.clear();
        if (this.f36479k.O() != null) {
            this.f36626u.addAll(this.f36479k.O());
        } else {
            this.f36479k.N0(new ArrayList());
        }
    }

    /* access modifiers changed from: protected */
    public int t1() {
        return c.i.mp_menu_save;
    }

    /* access modifiers changed from: protected */
    public int u1() {
        return c.g.common_save;
    }

    /* access modifiers changed from: protected */
    public Class<AtHomeProfileDetailViewModel> v1() {
        return AtHomeProfileDetailViewModel.class;
    }
}
