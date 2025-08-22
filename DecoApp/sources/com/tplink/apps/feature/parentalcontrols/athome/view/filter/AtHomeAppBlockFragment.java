package com.tplink.apps.feature.parentalcontrols.athome.view.filter;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileAppMetadata;
import com.tplink.apps.data.parentalcontrols.athome.model.b;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.parentalcontrols.athome.adapter.l2;
import com.tplink.apps.feature.parentalcontrols.athome.adapter.y0;
import com.tplink.apps.feature.parentalcontrols.athome.bean.CategoryAndAppBean;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.apps.feature.parentalcontrols.athome.view.base.AtHomeBaseActivity;
import com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel;
import com.tplink.design.searchview.internal.TPMaterialSearchView;
import dagger.hilt.android.AndroidEntryPoint;
import g8.j;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sb.c;
import sb.d;

@AndroidEntryPoint
public class AtHomeAppBlockFragment extends i0<j, AtHomeProfileDetailViewModel> {

    /* renamed from: t  reason: collision with root package name */
    private y0 f36613t;

    /* renamed from: u  reason: collision with root package name */
    private l2 f36614u;

    /* renamed from: v  reason: collision with root package name */
    private final List<ProfileAppMetadata> f36615v = new ArrayList();

    /* renamed from: w  reason: collision with root package name */
    private b f36616w;

    /* renamed from: x  reason: collision with root package name */
    private c f36617x;

    class a implements TPMaterialSearchView.f {
        a() {
        }

        public boolean onQueryTextChange(String str) {
            return false;
        }

        public boolean onQueryTextSubmit(String str) {
            return true;
        }
    }

    private void T1(String str, String str2) {
        boolean z10;
        CategoryAndAppBean k22 = ((AtHomeProfileDetailViewModel) this.f36480l).k2(str);
        if (k22 != null) {
            List f10 = this.f36616w.f();
            List e10 = this.f36616w.e();
            if (f10 == null) {
                f10 = new ArrayList();
                this.f36616w.h(f10);
            }
            if (e10 == null) {
                e10 = new ArrayList();
                this.f36616w.g(e10);
            }
            if (f10.contains(str)) {
                f10.remove(str);
                e10.addAll(k22.getAppIdList());
            } else if (!e10.contains(str2)) {
                e10.add(str2);
                Iterator<String> it2 = k22.getAppIdList().iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (!e10.contains(it2.next())) {
                            z10 = false;
                            break;
                        }
                    } else {
                        z10 = true;
                        break;
                    }
                }
                if (z10) {
                    f10.add(str);
                    e10.removeAll(k22.getAppIdList());
                }
                this.f36613t.t(this.f36616w);
                this.f36614u.p(this.f36616w);
            }
            e10.remove(str2);
            this.f36613t.t(this.f36616w);
            this.f36614u.p(this.f36616w);
        }
    }

    private void U1(CategoryAndAppBean categoryAndAppBean) {
        if (categoryAndAppBean != null) {
            T1(categoryAndAppBean.getCategoryId(), categoryAndAppBean.getAppId());
        }
    }

    private void V1(String str) {
        if (this.f36616w == null) {
            this.f36616w = new b(new ArrayList(), new ArrayList());
        }
        if (this.f36616w.f() == null || !this.f36616w.f().contains(str)) {
            CategoryAndAppBean k22 = ((AtHomeProfileDetailViewModel) this.f36480l).k2(str);
            ArrayList arrayList = new ArrayList();
            if (k22 != null) {
                arrayList.addAll(k22.getAppIdList());
            }
            if (this.f36616w.e() != null) {
                arrayList.retainAll(this.f36616w.e());
                if (!arrayList.isEmpty()) {
                    this.f36616w.e().removeAll(arrayList);
                }
            }
            if (this.f36616w.f() == null) {
                this.f36616w.h(new ArrayList());
            }
            this.f36616w.f().add(str);
        } else {
            this.f36616w.f().remove(str);
        }
        this.f36613t.t(this.f36616w);
        this.f36614u.p(this.f36616w);
    }

    private void W1(ProfileAppMetadata profileAppMetadata) {
        if (profileAppMetadata != null) {
            T1(profileAppMetadata.getCategoryId(), profileAppMetadata.getAppId());
        }
    }

    /* access modifiers changed from: private */
    public void X1(String str) {
        List arrayList;
        l2 l2Var;
        if (TextUtils.isEmpty(str)) {
            l2Var = this.f36614u;
            arrayList = this.f36615v;
        } else {
            arrayList = new ArrayList();
            for (ProfileAppMetadata next : this.f36615v) {
                if (next.getLocalizeAppName() != null && next.getLocalizeAppName().toLowerCase().contains(str.toLowerCase())) {
                    arrayList.add(next);
                }
            }
            l2Var = this.f36614u;
        }
        l2Var.q(arrayList);
    }

    private boolean Y1(List<String> list, List<String> list2) {
        if (this.f36479k.I() == null) {
            return Z1((List<String>) null, list) || Z1((List<String>) null, list2);
        }
        b I = this.f36479k.I();
        List<String> f10 = I.f();
        List<String> e10 = I.e();
        if (f10 != null) {
            Collections.sort(f10);
        }
        if (e10 != null) {
            Collections.sort(e10);
        }
        return Z1(f10, list) || Z1(e10, list2);
    }

    private boolean Z1(List<String> list, List<String> list2) {
        if (list == null && list2 == null) {
            return false;
        }
        if (list == null || list2 == null) {
            return true;
        }
        return !list.equals(list2);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a2(View view) {
        if (this.f36617x == null) {
            this.f36617x = new c();
        }
        if (!this.f36617x.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/filter/AtHomeAppBlockFragment", "lambda$initView$0", new Object[]{view}))) {
            V1((String) view.getTag());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b2(View view) {
        if (this.f36617x == null) {
            this.f36617x = new c();
        }
        if (!this.f36617x.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/filter/AtHomeAppBlockFragment", "lambda$initView$1", new Object[]{view}))) {
            U1((CategoryAndAppBean) view.getTag());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c2(View view) {
        if (this.f36617x == null) {
            this.f36617x = new c();
        }
        if (!this.f36617x.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/filter/AtHomeAppBlockFragment", "lambda$initView$2", new Object[]{view}))) {
            W1((ProfileAppMetadata) view.getTag());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d2(Boolean bool) {
        if (bool != null) {
            com.tplink.design.dialog.b.d();
            if (bool.booleanValue()) {
                r1();
                return;
            }
            com.tplink.apps.feature.parentalcontrols.athome.utils.d.w(getString(c.k.common_failed_to_save_changes, getString(c.h.parent_control_blocked_apps)), ((j) this.f28066b).getRoot());
        }
    }

    public static AtHomeAppBlockFragment e2(String str) {
        Bundle bundle = new Bundle();
        bundle.putString(AtHomeBaseActivity.S, str);
        AtHomeAppBlockFragment atHomeAppBlockFragment = new AtHomeAppBlockFragment();
        atHomeAppBlockFragment.setArguments(bundle);
        return atHomeAppBlockFragment;
    }

    /* access modifiers changed from: private */
    public void f2(Map<String, CategoryAndAppBean> map) {
        this.f36615v.clear();
        ArrayList arrayList = new ArrayList();
        for (CategoryAndAppBean next : map.values()) {
            if (next.isCategory()) {
                this.f36615v.addAll(next.getAppList());
            }
            arrayList.add(new CategoryAndAppBean(next));
        }
        Collections.sort(this.f36615v);
        this.f36613t.u(arrayList);
        this.f36614u.q(this.f36615v);
    }

    /* access modifiers changed from: protected */
    public void A1() {
        if (((AtHomeProfileDetailViewModel) this.f36480l).m()) {
            b bVar = new b();
            List<String> f10 = this.f36616w.f();
            List<String> e10 = this.f36616w.e();
            if (f10 != null) {
                Collections.sort(f10);
            }
            if (e10 != null) {
                Collections.sort(e10);
            }
            bVar.h(f10);
            bVar.g(e10);
            if (Y1(f10, e10)) {
                com.tplink.design.dialog.b.n(requireContext(), (Integer) null, (CharSequence) null);
                com.tplink.apps.data.parentalcontrols.athome.model.a aVar = new com.tplink.apps.data.parentalcontrols.athome.model.a(this.f36478j);
                aVar.K0(bVar);
                ((AtHomeProfileDetailViewModel) this.f36480l).n(aVar);
                return;
            }
            r1();
            return;
        }
        x1("");
    }

    /* access modifiers changed from: protected */
    public void C1() {
        ((j) this.f28066b).f47336e.f22382d.setTitle(c.h.parent_control_blocked_apps);
        ((j) this.f28066b).f47336e.f22382d.setNavigationIcon(c.f.mp_svg_nav_arrow_start);
        j1(((j) this.f28066b).f47336e.f22382d);
        y0 y0Var = new y0(this.f36616w);
        this.f36613t = y0Var;
        ((j) this.f28066b).f47333b.setAdapter(y0Var);
        this.f36613t.s(new c(this));
        this.f36613t.r(new d(this));
        this.f36614u = new l2(this.f36615v, this.f36616w);
        ((j) this.f28066b).f47335d.setManager(getChildFragmentManager());
        ((j) this.f28066b).f47335d.setSearchViewAdapter(this.f36614u);
        ((j) this.f28066b).f47335d.setPreSearchViewText(getString(c.h.parent_control_search_for_app));
        ((j) this.f28066b).f47335d.setTextChangeListener(new e(this));
        ((j) this.f28066b).f47335d.setOnQueryTextListener(new a());
        this.f36614u.o(new f(this));
    }

    /* access modifiers changed from: protected */
    public void G1() {
        ((AtHomeProfileDetailViewModel) this.f36480l).f2().j(this, new a(this));
        ((AtHomeProfileDetailViewModel) this.f36480l).a0().j(this, new b(this));
    }

    /* access modifiers changed from: protected */
    /* renamed from: S1 */
    public j q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        setHasOptionsMenu(true);
        return j.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public void p1() {
        MenuItem menuItem = this.f36481m;
        if (menuItem != null) {
            menuItem.setEnabled(true);
        }
    }

    /* access modifiers changed from: protected */
    public void s1() {
        super.s1();
        b I = this.f36479k.I();
        this.f36616w = new b(new ArrayList(), new ArrayList());
        if (I != null) {
            if (!(I.f() == null || this.f36616w.f() == null)) {
                this.f36616w.f().addAll(I.f());
            }
            if (I.e() != null && this.f36616w.e() != null) {
                this.f36616w.e().addAll(I.e());
            }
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
