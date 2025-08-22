package com.tplink.apps.design.view.flow.template;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.widget.ViewPager2;
import com.tplink.apps.architecture.BaseMvvmFragment;
import com.tplink.apps.design.c;
import com.tplink.apps.design.view.flow.template.navigation.data.PageNavigationData;
import com.tplink.apps.design.view.flow.template.page.PagerPageFragment;
import com.tplink.apps.design.view.flow.template.page.PagerPageViewModel;
import com.tplink.apps.design.view.flow.template.page.ParcelableViewModel;
import com.tplink.design.util.accessibility.g;
import org.jetbrains.annotations.NotNull;
import sb.c;
import sb.d;

public abstract class AbstractPagerContainerFragment<P extends PagerPageViewModel<Q>, Q extends ParcelableViewModel> extends BaseMvvmFragment implements f<P, Q>, h {

    /* renamed from: p  reason: collision with root package name */
    public static final String f29642p = "AbstractPagerContainerFragment";

    /* renamed from: j  reason: collision with root package name */
    protected d<P, Q> f29643j;
    @Nullable

    /* renamed from: k  reason: collision with root package name */
    protected e f29644k;

    /* renamed from: l  reason: collision with root package name */
    protected ViewPager2 f29645l;

    /* renamed from: m  reason: collision with root package name */
    private d7.a<P, Q> f29646m;

    /* renamed from: n  reason: collision with root package name */
    private com.tplink.apps.design.view.flow.template.navigation.a f29647n;

    /* renamed from: o  reason: collision with root package name */
    private c f29648o;

    class a extends ViewPager2.OnPageChangeCallback {
        a() {
        }

        public void onPageSelected(int i10) {
            super.onPageSelected(i10);
            PagerPageFragment p12 = AbstractPagerContainerFragment.this.q1();
            if (p12 != null) {
                p12.a(i10);
            }
        }
    }

    /* access modifiers changed from: private */
    @Nullable
    public PagerPageFragment<Q> q1() {
        try {
            return (PagerPageFragment) this.f29646m.y(this.f29645l.getCurrentItem());
        } catch (ClassCastException e10) {
            td.a.h(f29642p, e10, "", new Object[0]);
            return null;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u1(View view) {
        if (this.f29648o == null) {
            this.f29648o = new c();
        }
        if (!this.f29648o.b(d.b("com/tplink/apps/design/view/flow/template/AbstractPagerContainerFragment", "lambda$onViewCreated$0", new Object[]{view}))) {
            i();
        }
    }

    public void A(PageNavigationData pageNavigationData) {
        int d10 = pageNavigationData.d();
        int currentItem = this.f29645l.getCurrentItem();
        while (currentItem > d10) {
            currentItem = this.f29647n.b(currentItem) ? this.f29647n.c(currentItem) : d10;
        }
        if (currentItem < d10 && pageNavigationData.f()) {
            this.f29647n.d(d10, currentItem);
        }
        this.f29645l.setCurrentItem(d10, false);
    }

    public void F(e eVar) {
        this.f29644k = eVar;
    }

    public void f() {
        int currentItem = this.f29645l.getCurrentItem() + 1;
        if (currentItem >= this.f29646m.getItemCount()) {
            j((View) null);
        } else {
            this.f29645l.setCurrentItem(currentItem, false);
        }
    }

    public void h() {
        e eVar = this.f29644k;
        if (eVar != null) {
            eVar.t();
        } else {
            m();
        }
    }

    public void i() {
        int s12 = s1();
        if (s12 < 0) {
            e eVar = this.f29644k;
            if (eVar != null) {
                eVar.e();
            }
            this.f29647n.a();
            h();
            return;
        }
        this.f29645l.setCurrentItem(s12, false);
    }

    public void j(View view) {
        e eVar = this.f29644k;
        if (eVar != null) {
            eVar.l();
        } else {
            z0();
        }
    }

    public void k(String str) {
        Fragment c10 = this.f29643j.c(getContext(), str);
        if (c10 != null) {
            v1(c10, str);
        }
    }

    /* access modifiers changed from: protected */
    public void l1(@org.jetbrains.annotations.Nullable @Nullable Bundle bundle) {
    }

    public boolean m() {
        if (this.f29645l.getCurrentItem() <= 0 && getParentFragmentManager().B0() > 1) {
            return false;
        }
        PagerPageFragment q12 = q1();
        if (q12 == null || !q12.m()) {
            int s12 = s1();
            if (s12 >= 0) {
                this.f29645l.setCurrentItem(s12, false);
                return true;
            }
            this.f29647n.a();
            return super.m();
        }
        td.a.e(f29642p, "onBackPressed handled by page");
        return true;
    }

    public int n() {
        return c.h.mp_fragment_view_pager_container;
    }

    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.f29643j = r();
        this.f29647n = new com.tplink.apps.design.view.flow.template.navigation.a();
        this.f29646m = this.f29643j.d(this, getChildFragmentManager(), this);
    }

    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(n(), viewGroup, false);
    }

    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        ViewPager2 viewPager2 = (ViewPager2) view.findViewById(c.g.view_pager);
        this.f29645l = viewPager2;
        viewPager2.setUserInputEnabled(false);
        q();
        ImageView imageView = (ImageView) view.findViewById(c.g.back_action_iv);
        g.g(imageView).g();
        if (t1()) {
            imageView.setVisibility(0);
            imageView.setOnClickListener(new a(this));
            return;
        }
        imageView.setVisibility(8);
    }

    public void p() {
        e eVar = this.f29644k;
        if (eVar != null) {
            eVar.s();
        } else {
            z0();
        }
    }

    public void q() {
        this.f29645l.setAdapter(this.f29646m);
        this.f29645l.registerOnPageChangeCallback(new a());
    }

    /* access modifiers changed from: protected */
    public t1.c q0(@NotNull @NonNull LayoutInflater layoutInflater, @org.jetbrains.annotations.Nullable @Nullable ViewGroup viewGroup, @org.jetbrains.annotations.Nullable @Nullable Bundle bundle) {
        return null;
    }

    /* access modifiers changed from: protected */
    public int r1() {
        ViewPager2 viewPager2 = this.f29645l;
        if (viewPager2 == null) {
            return 0;
        }
        return viewPager2.getCurrentItem();
    }

    /* access modifiers changed from: protected */
    public int s1() {
        int currentItem = this.f29645l.getCurrentItem();
        return this.f29647n.b(currentItem) ? this.f29647n.c(currentItem) : currentItem - 1;
    }

    /* access modifiers changed from: protected */
    public boolean t1() {
        return true;
    }

    /* access modifiers changed from: protected */
    public void v1(Fragment fragment, String str) {
        e eVar = this.f29644k;
        if (eVar != null) {
            if (fragment instanceof g) {
                ((g) fragment).F(eVar);
            }
            this.f29644k.g(fragment, str);
        }
    }

    /* access modifiers changed from: protected */
    public void w1(int i10) {
        d7.a<P, Q> d10 = this.f29643j.d(this, getChildFragmentManager(), this);
        this.f29646m = d10;
        this.f29645l.setAdapter(d10);
        this.f29645l.setCurrentItem(i10, false);
    }
}
