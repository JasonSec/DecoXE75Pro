package com.tplink.apps.feature.iptv.multiwan.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.d;
import com.tplink.apps.data.internet.wan.model.e;
import com.tplink.apps.feature.internet.c;
import com.tplink.apps.feature.iptv.c;
import com.tplink.apps.feature.iptv.multiwan.viewmodel.IPTVMultiWanViewModel;
import com.tplink.design.extentions.b;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.tpm5.component.more.wireless.viewmodel.a0;
import dagger.hilt.android.AndroidEntryPoint;
import gm.l;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import t7.f;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b!\u0010\"J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0012\u0010\n\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002J$\u0010\u0011\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0014J\u0012\u0010\u0012\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0014R\u001b\u0010\u0018\u001a\u00020\u00138BX\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001d\u001a\u00020\u00198BX\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001b\u0010\u001cR\u0016\u0010 \u001a\u00020\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006#"}, d2 = {"Lcom/tplink/apps/feature/iptv/multiwan/view/IPTVMultiWanConnectionFragment;", "Lcom/tplink/apps/architecture/BaseMvvmFragment;", "Lt7/f;", "Lkotlin/d1;", "E1", "", "enable", "D1", "Lcom/tplink/apps/data/internet/wan/model/e;", "info", "J1", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "A1", "l1", "Lcom/tplink/apps/feature/iptv/multiwan/viewmodel/IPTVMultiWanViewModel;", "o", "Lkotlin/p;", "C1", "()Lcom/tplink/apps/feature/iptv/multiwan/viewmodel/IPTVMultiWanViewModel;", "mViewModel", "Lu7/a;", "p", "B1", "()Lu7/a;", "mAdapter", "q", "Z", "mShowTabLayout", "<init>", "()V", "iptv_release"}, k = 1, mv = {1, 7, 1})
@AndroidEntryPoint
public final class IPTVMultiWanConnectionFragment extends Hilt_IPTVMultiWanConnectionFragment<f> {
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final p f31723o;
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    private final p f31724p = r.a(new IPTVMultiWanConnectionFragment$mAdapter$2(this));
    /* access modifiers changed from: private */

    /* renamed from: q  reason: collision with root package name */
    public boolean f31725q;

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¨\u0006\t"}, d2 = {"com/tplink/apps/feature/iptv/multiwan/view/IPTVMultiWanConnectionFragment$a", "Lcom/tplink/design/extentions/b;", "Landroid/widget/CompoundButton;", "button", "", "isChecked", "fromUser", "Lkotlin/d1;", "j", "iptv_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ IPTVMultiWanConnectionFragment f31726a;

        a(IPTVMultiWanConnectionFragment iPTVMultiWanConnectionFragment) {
            this.f31726a = iPTVMultiWanConnectionFragment;
        }

        public void j(@NotNull CompoundButton compoundButton, boolean z10, boolean z11) {
            f0.p(compoundButton, a0.B);
            IPTVMultiWanConnectionFragment iPTVMultiWanConnectionFragment = this.f31726a;
            if (z11) {
                iPTVMultiWanConnectionFragment.D1(z10);
                return;
            }
            int i10 = 0;
            IPTVMultiWanConnectionFragment.x1(iPTVMultiWanConnectionFragment).f35029e.getActionSwitch().setStateLoading(false);
            TabLayout tabLayout = IPTVMultiWanConnectionFragment.x1(this.f31726a).f35026b;
            f0.o(tabLayout, "viewBinding.iptvConnectionTabLayout");
            tabLayout.setVisibility(z10 && this.f31726a.f31725q ? 0 : 8);
            ViewPager2 viewPager2 = IPTVMultiWanConnectionFragment.x1(this.f31726a).f35027c;
            f0.o(viewPager2, "viewBinding.iptvConnectionViewpager");
            if (!z10) {
                i10 = 8;
            }
            viewPager2.setVisibility(i10);
        }
    }

    public IPTVMultiWanConnectionFragment() {
        p c10 = r.c(LazyThreadSafetyMode.NONE, new IPTVMultiWanConnectionFragment$special$$inlined$viewModels$default$2(new IPTVMultiWanConnectionFragment$special$$inlined$viewModels$default$1(this)));
        this.f31723o = FragmentViewModelLazyKt.h(this, n0.d(IPTVMultiWanViewModel.class), new IPTVMultiWanConnectionFragment$special$$inlined$viewModels$default$3(c10), new IPTVMultiWanConnectionFragment$special$$inlined$viewModels$default$4((gm.a) null, c10), new IPTVMultiWanConnectionFragment$special$$inlined$viewModels$default$5(this, c10));
    }

    private final u7.a B1() {
        return (u7.a) this.f31724p.getValue();
    }

    private final IPTVMultiWanViewModel C1() {
        return (IPTVMultiWanViewModel) this.f31723o.getValue();
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x001a, code lost:
        r6 = (r6 = r6.n()).getProfileInfo();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void D1(boolean r6) {
        /*
            r5 = this;
            java.lang.String r0 = "viewBinding.iptvConnectionViewpager"
            java.lang.String r1 = "viewBinding.iptvConnectionTabLayout"
            r2 = 0
            r3 = 8
            r4 = 0
            if (r6 == 0) goto L_0x009e
            com.tplink.apps.feature.iptv.multiwan.viewmodel.IPTVMultiWanViewModel r6 = r5.C1()
            com.tplink.apps.data.internet.wan.model.e r6 = r6.C()
            if (r6 == 0) goto L_0x0025
            com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile r6 = r6.n()
            if (r6 == 0) goto L_0x0025
            com.tplink.apps.data.internet.wan.model.ProfileInfo r6 = r6.getProfileInfo()
            if (r6 == 0) goto L_0x0025
            java.lang.String r6 = r6.getProfileId()
            goto L_0x0026
        L_0x0025:
            r6 = r4
        L_0x0026:
            if (r6 == 0) goto L_0x007a
            t1.c r6 = r5.N0()
            t7.f r6 = (t7.f) r6
            com.google.android.material.tabs.TabLayout r6 = r6.f35026b
            kotlin.jvm.internal.f0.o(r6, r1)
            boolean r1 = r5.f31725q
            if (r1 == 0) goto L_0x0038
            r3 = r2
        L_0x0038:
            r6.setVisibility(r3)
            t1.c r6 = r5.N0()
            t7.f r6 = (t7.f) r6
            androidx.viewpager2.widget.ViewPager2 r6 = r6.f35027c
            kotlin.jvm.internal.f0.o(r6, r0)
            r6.setVisibility(r2)
            com.tplink.apps.feature.iptv.multiwan.viewmodel.IPTVMultiWanViewModel r6 = r5.C1()
            com.tplink.apps.feature.iptv.multiwan.viewmodel.IPTVMultiWanViewModel r0 = r5.C1()
            com.tplink.apps.data.internet.wan.model.e r0 = r0.C()
            if (r0 == 0) goto L_0x005c
            com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile r0 = r0.n()
            goto L_0x005d
        L_0x005c:
            r0 = r4
        L_0x005d:
            com.tplink.apps.feature.iptv.multiwan.viewmodel.IPTVMultiWanViewModel r1 = r5.C1()
            androidx.lifecycle.LiveData r1 = r1.D()
            java.lang.Object r1 = r1.f()
            com.tplink.apps.data.iptv.model.b r1 = (com.tplink.apps.data.iptv.model.b) r1
            if (r1 == 0) goto L_0x0075
            com.tplink.apps.feature.iptv.multiwan.viewmodel.IPTVMultiWanViewModel r2 = r5.C1()
            java.util.List r4 = r2.H(r1)
        L_0x0075:
            r1 = 1
            r6.W(r1, r0, r4)
            goto L_0x00c1
        L_0x007a:
            com.tplink.apps.feature.iptv.multiwan.view.IPTVMultiWanInitialSheet r6 = new com.tplink.apps.feature.iptv.multiwan.view.IPTVMultiWanInitialSheet
            r6.<init>()
            com.tplink.apps.feature.iptv.multiwan.view.IPTVMultiWanConnectionFragment$handleEnableIPTV$2 r0 = new com.tplink.apps.feature.iptv.multiwan.view.IPTVMultiWanConnectionFragment$handleEnableIPTV$2
            r0.<init>(r5)
            r6.G3(r0)
            androidx.fragment.app.FragmentManager r0 = r5.getChildFragmentManager()
            java.lang.String r1 = "childFragmentManager"
            kotlin.jvm.internal.f0.o(r0, r1)
            java.lang.Class<com.tplink.apps.feature.iptv.multiwan.view.IPTVMultiWanInitialSheet> r1 = com.tplink.apps.feature.iptv.multiwan.view.IPTVMultiWanInitialSheet.class
            kotlin.reflect.d r1 = kotlin.jvm.internal.n0.d(r1)
            java.lang.String r1 = r1.t()
            r6.show(r0, r1)
            goto L_0x00c1
        L_0x009e:
            t1.c r6 = r5.N0()
            t7.f r6 = (t7.f) r6
            com.google.android.material.tabs.TabLayout r6 = r6.f35026b
            kotlin.jvm.internal.f0.o(r6, r1)
            r6.setVisibility(r3)
            t1.c r6 = r5.N0()
            t7.f r6 = (t7.f) r6
            androidx.viewpager2.widget.ViewPager2 r6 = r6.f35027c
            kotlin.jvm.internal.f0.o(r6, r0)
            r6.setVisibility(r3)
            com.tplink.apps.feature.iptv.multiwan.viewmodel.IPTVMultiWanViewModel r6 = r5.C1()
            r6.W(r2, r4, r4)
        L_0x00c1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.iptv.multiwan.view.IPTVMultiWanConnectionFragment.D1(boolean):void");
    }

    private final void E1() {
        ((f) N0()).f35032h.f22378b.setTitle(c.C0298c.mp_wl_common_iptv);
        j1(((f) N0()).f35032h.f22378b);
        ((f) N0()).f35029e.getActionSwitch().setOnUserCheckedChangeListener(new a(this));
        ((f) N0()).f35027c.setAdapter(B1());
        new d(((f) N0()).f35026b, ((f) N0()).f35027c, new l()).a();
        ((f) N0()).f35029e.getActionSwitch().setEnabled(!C1().U());
        ((f) N0()).f35031g.P(new m(this));
    }

    /* access modifiers changed from: private */
    public static final void F1(TabLayout.g gVar, int i10) {
        f0.p(gVar, "tab");
        gVar.C((i10 == 0 || i10 != 1) ? c.d.mp_wl_common_ipv4 : c.d.mp_wl_common_ipv6);
    }

    /* access modifiers changed from: private */
    public static final void G1(IPTVMultiWanConnectionFragment iPTVMultiWanConnectionFragment, z3.f fVar) {
        f0.p(iPTVMultiWanConnectionFragment, "this$0");
        f0.p(fVar, "it");
        iPTVMultiWanConnectionFragment.C1().J();
    }

    /* access modifiers changed from: private */
    public static final void H1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void I1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final void J1(e eVar) {
        ArrayList arrayList = new ArrayList();
        List<String> list = null;
        Collection k10 = eVar != null ? eVar.k() : null;
        boolean z10 = false;
        if (!(k10 == null || k10.isEmpty())) {
            arrayList.add(1L);
        }
        if (eVar != null) {
            list = eVar.l();
        }
        Collection collection = list;
        if (!(collection == null || collection.isEmpty())) {
            arrayList.add(2L);
        }
        B1().y(arrayList);
        this.f31725q = arrayList.size() >= 2;
        TabLayout tabLayout = ((f) N0()).f35026b;
        f0.o(tabLayout, "viewBinding.iptvConnectionTabLayout");
        tabLayout.setVisibility((eVar != null && eVar.i()) && this.f31725q ? 0 : 8);
        TPSingleLineItemView tPSingleLineItemView = ((f) N0()).f35029e;
        if (eVar != null && eVar.i()) {
            z10 = true;
        }
        tPSingleLineItemView.setActionChecked(z10);
        ((f) N0()).f35029e.getActionSwitch().setEnabled(!C1().U());
        ((f) N0()).f35031g.w();
    }

    public static final /* synthetic */ f x1(IPTVMultiWanConnectionFragment iPTVMultiWanConnectionFragment) {
        return (f) iPTVMultiWanConnectionFragment.N0();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: A1 */
    public f q0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        f d10 = f.d(layoutInflater, viewGroup, false);
        f0.o(d10, "inflate(inflater, container, false)");
        return d10;
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        E1();
        C1().J();
        C1().A().j(getViewLifecycleOwner(), new n(new IPTVMultiWanConnectionFragment$subscribeViewModel$1(this)));
        C1().B().j(getViewLifecycleOwner(), new o(new IPTVMultiWanConnectionFragment$subscribeViewModel$2(this)));
    }
}
