package com.tplink.tpm5.component.onboarding.template;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.widget.ViewPager2;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseFragment;
import com.tplink.tpm5.component.onboarding.template.navigation.data.PageNavigationData;
import com.tplink.tpm5.component.onboarding.template.page.PagerPageFragment;
import com.tplink.tpm5.component.onboarding.template.page.PagerPageViewModel;
import com.tplink.tpm5.component.onboarding.template.page.ParcelableViewModel;
import org.jetbrains.annotations.NotNull;
import t1.c;

public abstract class AbstractPagerContainerFragment<P extends PagerPageViewModel<Q>, Q extends ParcelableViewModel> extends BaseFragment implements e<P, Q>, g {

    /* renamed from: q  reason: collision with root package name */
    public static final String f75300q = "AbstractPagerContainerFragment";

    /* renamed from: l  reason: collision with root package name */
    protected c<P, Q> f75301l;
    @Nullable

    /* renamed from: m  reason: collision with root package name */
    protected d f75302m;

    /* renamed from: n  reason: collision with root package name */
    protected ViewPager2 f75303n;

    /* renamed from: o  reason: collision with root package name */
    private sj.a<P, Q> f75304o;

    /* renamed from: p  reason: collision with root package name */
    private com.tplink.tpm5.component.onboarding.template.navigation.a f75305p;

    class a extends ViewPager2.OnPageChangeCallback {
        a() {
        }

        public void onPageSelected(int i10) {
            super.onPageSelected(i10);
            PagerPageFragment o12 = AbstractPagerContainerFragment.this.p1();
            if (o12 != null) {
                o12.a(i10);
            }
        }
    }

    /* access modifiers changed from: private */
    @Nullable
    public PagerPageFragment<Q> p1() {
        try {
            return (PagerPageFragment) this.f75304o.y(this.f75303n.getCurrentItem());
        } catch (ClassCastException e10) {
            td.a.h(f75300q, e10, "", new Object[0]);
            return null;
        }
    }

    public void U(PageNavigationData pageNavigationData) {
        if (pageNavigationData != null) {
            int d10 = pageNavigationData.d();
            int currentItem = this.f75303n.getCurrentItem();
            while (currentItem > d10) {
                currentItem = this.f75305p.b(currentItem) ? this.f75305p.c(currentItem) : d10;
            }
            if (currentItem < d10 && pageNavigationData.f()) {
                this.f75305p.d(d10, currentItem);
            }
            this.f75303n.setCurrentItem(d10, false);
        }
    }

    public void f() {
        int currentItem = this.f75303n.getCurrentItem() + 1;
        if (currentItem >= this.f75304o.getItemCount()) {
            j((View) null);
        } else {
            this.f75303n.setCurrentItem(currentItem, false);
        }
    }

    public void h() {
        d dVar = this.f75302m;
        if (dVar != null) {
            dVar.t();
        } else {
            m();
        }
    }

    public void i() {
        int r12 = r1();
        if (r12 < 0) {
            d dVar = this.f75302m;
            if (dVar != null) {
                dVar.e();
            }
            this.f75305p.a();
            h();
            return;
        }
        this.f75303n.setCurrentItem(r12, false);
    }

    public void j(View view) {
        d dVar = this.f75302m;
        if (dVar != null) {
            dVar.l();
        } else {
            z0();
        }
    }

    public void k(String str) {
        Fragment c10 = this.f75301l.c(getContext(), str);
        if (c10 != null) {
            s1(c10, str);
        }
    }

    public void k0(d dVar) {
        this.f75302m = dVar;
    }

    /* access modifiers changed from: protected */
    public void l1(@org.jetbrains.annotations.Nullable @Nullable Bundle bundle) {
    }

    public boolean m() {
        if (this.f75303n.getCurrentItem() <= 0 && getParentFragmentManager().B0() > 1) {
            return false;
        }
        PagerPageFragment p12 = p1();
        if (p12 == null || !p12.m()) {
            int r12 = r1();
            if (r12 >= 0) {
                this.f75303n.setCurrentItem(r12, false);
                return true;
            }
            this.f75305p.a();
            return super.m();
        }
        td.a.e(f75300q, "onBackPressed handled by page");
        return true;
    }

    public int n() {
        return R.layout.fragment_view_pager_container;
    }

    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(n(), viewGroup, false);
    }

    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f75301l = r();
        this.f75305p = new com.tplink.tpm5.component.onboarding.template.navigation.a();
        this.f75304o = this.f75301l.e(this, getChildFragmentManager(), this);
        ViewPager2 viewPager2 = (ViewPager2) view.findViewById(R.id.view_pager);
        this.f75303n = viewPager2;
        viewPager2.setUserInputEnabled(false);
        q();
    }

    public void p() {
        d dVar = this.f75302m;
        if (dVar != null) {
            dVar.s();
        } else {
            z0();
        }
    }

    public void q() {
        this.f75303n.setAdapter(this.f75304o);
        this.f75303n.registerOnPageChangeCallback(new a());
    }

    /* access modifiers changed from: protected */
    public c q0(@NotNull @NonNull LayoutInflater layoutInflater, @org.jetbrains.annotations.Nullable @Nullable ViewGroup viewGroup, @org.jetbrains.annotations.Nullable @Nullable Bundle bundle) {
        return null;
    }

    /* access modifiers changed from: protected */
    public int q1() {
        ViewPager2 viewPager2 = this.f75303n;
        if (viewPager2 == null) {
            return 0;
        }
        return viewPager2.getCurrentItem();
    }

    /* access modifiers changed from: protected */
    public int r1() {
        int currentItem = this.f75303n.getCurrentItem();
        return this.f75305p.b(currentItem) ? this.f75305p.c(currentItem) : currentItem - 1;
    }

    /* access modifiers changed from: protected */
    public void s1(Fragment fragment, String str) {
        d dVar = this.f75302m;
        if (dVar != null) {
            if (fragment instanceof f) {
                ((f) fragment).k0(dVar);
            }
            this.f75302m.g(fragment, str);
        }
    }
}
