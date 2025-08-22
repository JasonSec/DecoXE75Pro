package com.tplink.apps.feature.qos.dpi.view;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.navigation.fragment.f;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.data.qos.dpi.model.SceneAppMetadata;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.qos.dpi.adapter.DpiQosAppCategoryAdapter;
import com.tplink.apps.feature.qos.dpi.adapter.DpiQosFrequentlyAppAdapter;
import com.tplink.apps.feature.qos.dpi.adapter.q;
import com.tplink.apps.feature.qos.dpi.bean.CategoryAndAppBean;
import com.tplink.apps.feature.qos.dpi.c;
import com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosAppViewModel;
import com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosCreateViewModel;
import com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosModifyViewModel;
import com.tplink.design.list.TPListSectionView;
import com.tplink.design.searchview.TPSearchBar;
import com.tplink.design.searchview.internal.TPMaterialSearchView;
import com.tplink.design.util.accessibility.g;
import dagger.hilt.android.AndroidEntryPoint;
import gm.l;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import k8.n;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.t0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.d;

@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b<\u0010=J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\tH\u0002J\u0012\u0010\f\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002J\b\u0010\r\u001a\u00020\u0003H\u0002J\b\u0010\u000e\u001a\u00020\u0003H\u0002J\u0012\u0010\u0011\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002J\u0012\u0010\u0014\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002J$\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0014J\u0012\u0010\u001c\u001a\u00020\u00032\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0014R\u001b\u0010\"\u001a\u00020\u001d8BX\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001b\u0010'\u001a\u00020#8BX\u0002¢\u0006\f\n\u0004\b$\u0010\u001f\u001a\u0004\b%\u0010&R\u001b\u0010,\u001a\u00020(8BX\u0002¢\u0006\f\n\u0004\b)\u0010\u001f\u001a\u0004\b*\u0010+R\u001b\u00101\u001a\u00020-8BX\u0002¢\u0006\f\n\u0004\b.\u0010\u001f\u001a\u0004\b/\u00100R\u001b\u00106\u001a\u0002028BX\u0002¢\u0006\f\n\u0004\b3\u0010\u001f\u001a\u0004\b4\u00105R$\u0010;\u001a\u0012\u0012\u0004\u0012\u00020\u001207j\b\u0012\u0004\u0012\u00020\u0012`88\u0002X\u0004¢\u0006\u0006\n\u0004\b9\u0010:¨\u0006>"}, d2 = {"Lcom/tplink/apps/feature/qos/dpi/view/DpiQosSelectCategoryFragment;", "Lcom/tplink/apps/feature/qos/dpi/view/DpiQosBaseFragment;", "Lk8/n;", "Lkotlin/d1;", "g2", "e2", "", "showBlankView", "m2", "", "s", "Y1", "n2", "o2", "U1", "Lcom/tplink/apps/feature/qos/dpi/bean/CategoryAndAppBean;", "categoryAndAppBean", "W1", "Lcom/tplink/apps/data/qos/dpi/model/SceneAppMetadata;", "metadata", "X1", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "V1", "l1", "Lcom/tplink/apps/feature/qos/dpi/viewmodel/DpiQosCreateViewModel;", "t", "Lkotlin/p;", "b2", "()Lcom/tplink/apps/feature/qos/dpi/viewmodel/DpiQosCreateViewModel;", "mCreateViewModel", "Lcom/tplink/apps/feature/qos/dpi/viewmodel/DpiQosAppViewModel;", "u", "Z1", "()Lcom/tplink/apps/feature/qos/dpi/viewmodel/DpiQosAppViewModel;", "mAppViewModel", "Lcom/tplink/apps/feature/qos/dpi/viewmodel/DpiQosModifyViewModel;", "v", "c2", "()Lcom/tplink/apps/feature/qos/dpi/viewmodel/DpiQosModifyViewModel;", "mModifyViewModel", "Lcom/tplink/apps/feature/qos/dpi/adapter/DpiQosAppCategoryAdapter;", "w", "a2", "()Lcom/tplink/apps/feature/qos/dpi/adapter/DpiQosAppCategoryAdapter;", "mCategoryAdapter", "Lcom/tplink/apps/feature/qos/dpi/adapter/q;", "x", "d2", "()Lcom/tplink/apps/feature/qos/dpi/adapter/q;", "mSearchAdapter", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "y", "Ljava/util/ArrayList;", "mAppBlockSelectedList", "<init>", "()V", "dpi_release"}, k = 1, mv = {1, 7, 1})
@AndroidEntryPoint
public final class DpiQosSelectCategoryFragment extends Hilt_DpiQosSelectCategoryFragment<n> {

    /* renamed from: z  reason: collision with root package name */
    private static sb.c f38551z;
    @NotNull

    /* renamed from: t  reason: collision with root package name */
    private final p f38552t = r.a(new DpiQosSelectCategoryFragment$mCreateViewModel$2(this));
    @NotNull

    /* renamed from: u  reason: collision with root package name */
    private final p f38553u = FragmentViewModelLazyKt.h(this, n0.d(DpiQosAppViewModel.class), new DpiQosSelectCategoryFragment$special$$inlined$activityViewModels$default$1(this), new DpiQosSelectCategoryFragment$special$$inlined$activityViewModels$default$2((gm.a) null, this), new DpiQosSelectCategoryFragment$special$$inlined$activityViewModels$default$3(this));
    @NotNull

    /* renamed from: v  reason: collision with root package name */
    private final p f38554v = FragmentViewModelLazyKt.h(this, n0.d(DpiQosModifyViewModel.class), new DpiQosSelectCategoryFragment$special$$inlined$activityViewModels$default$4(this), new DpiQosSelectCategoryFragment$special$$inlined$activityViewModels$default$5((gm.a) null, this), new DpiQosSelectCategoryFragment$special$$inlined$activityViewModels$default$6(this));
    @NotNull

    /* renamed from: w  reason: collision with root package name */
    private final p f38555w = r.a(DpiQosSelectCategoryFragment$mCategoryAdapter$2.f38561a);
    @NotNull

    /* renamed from: x  reason: collision with root package name */
    private final p f38556x = r.a(DpiQosSelectCategoryFragment$mSearchAdapter$2.f38562a);
    @NotNull

    /* renamed from: y  reason: collision with root package name */
    private final ArrayList<SceneAppMetadata> f38557y = new ArrayList<>();

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/apps/feature/qos/dpi/view/DpiQosSelectCategoryFragment$a", "Lcom/tplink/apps/feature/qos/dpi/adapter/DpiQosAppCategoryAdapter$a;", "Landroid/view/View;", "v", "Lkotlin/d1;", "a", "dpi_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements DpiQosAppCategoryAdapter.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ DpiQosSelectCategoryFragment f38558a;

        a(DpiQosSelectCategoryFragment dpiQosSelectCategoryFragment) {
            this.f38558a = dpiQosSelectCategoryFragment;
        }

        public void a(@NotNull View view) {
            f0.p(view, "v");
            Bundle bundle = new Bundle();
            bundle.putSerializable(DpiQosSelectAppFragment.f38538y, (Serializable) view.getTag());
            f.a(this.f38558a).W(c.C0337c.action_fragmentAppCategory_to_fragmentSelectApp, bundle);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u0007\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\b"}, d2 = {"com/tplink/apps/feature/qos/dpi/view/DpiQosSelectCategoryFragment$b", "Lcom/tplink/design/searchview/internal/TPMaterialSearchView$f;", "", "query", "", "onQueryTextSubmit", "newText", "onQueryTextChange", "dpi_release"}, k = 1, mv = {1, 7, 1})
    public static final class b implements TPMaterialSearchView.f {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ DpiQosSelectCategoryFragment f38559a;

        b(DpiQosSelectCategoryFragment dpiQosSelectCategoryFragment) {
            this.f38559a = dpiQosSelectCategoryFragment;
        }

        public boolean onQueryTextChange(@Nullable String str) {
            return false;
        }

        public boolean onQueryTextSubmit(@Nullable String str) {
            List<Fragment> I0 = this.f38559a.getChildFragmentManager().I0();
            f0.o(I0, "childFragmentManager.fragments");
            if (I0.get(0) == null) {
                return true;
            }
            com.tplink.apps.extensions.inputmethod.a.c(this.f38559a.requireContext(), I0.get(0).requireView().getWindowToken());
            return true;
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\u0005"}, d2 = {"com/tplink/apps/feature/qos/dpi/view/DpiQosSelectCategoryFragment$c", "Lcom/tplink/design/searchview/internal/TPMaterialSearchView$g;", "Lkotlin/d1;", "b", "a", "dpi_release"}, k = 1, mv = {1, 7, 1})
    public static final class c implements TPMaterialSearchView.g {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ DpiQosSelectCategoryFragment f38560a;

        c(DpiQosSelectCategoryFragment dpiQosSelectCategoryFragment) {
            this.f38560a = dpiQosSelectCategoryFragment;
        }

        public void a() {
            DpiQosCreateViewModel O1 = this.f38560a.b2();
            TPSearchBar tPSearchBar = DpiQosSelectCategoryFragment.Q1(this.f38560a).f48567j;
            f0.o(tPSearchBar, "viewBinding.searchBar");
            O1.o0(tPSearchBar);
        }

        public void b() {
        }
    }

    public static final /* synthetic */ n Q1(DpiQosSelectCategoryFragment dpiQosSelectCategoryFragment) {
        return (n) dpiQosSelectCategoryFragment.N0();
    }

    /* access modifiers changed from: private */
    public final void U1() {
        String str;
        int k10 = a2().k();
        View view = ((n) N0()).f48559b;
        if (k10 == 1) {
            str = getString(c.g.qos_app_selected);
        } else {
            str = getString(c.g.qos_apps_selected, Integer.valueOf(k10));
        }
        view.announceForAccessibility(str);
    }

    private final void W1(CategoryAndAppBean categoryAndAppBean) {
        String categoryId = categoryAndAppBean != null ? categoryAndAppBean.getCategoryId() : null;
        if (CollectionsKt___CollectionsKt.R1(Z1().Q(), categoryId)) {
            t0.a(Z1().Q()).remove(categoryId);
        } else {
            CategoryAndAppBean K = Z1().K(categoryId);
            ArrayList arrayList = new ArrayList();
            if (K != null) {
                arrayList.addAll(K.getAppIdList());
            }
            arrayList.retainAll(Z1().P());
            if (!arrayList.isEmpty()) {
                Z1().P().removeAll(CollectionsKt___CollectionsKt.V5(arrayList));
            } else if (categoryId != null) {
                Z1().Q().add(categoryId);
            }
        }
        a2().t(Z1().Q(), Z1().P());
        n2((String) null);
        d2().r(this.f38557y, Z1().Q(), Z1().P());
        o2();
        if (categoryAndAppBean != null) {
            U1();
        }
        e2();
    }

    private final void X1(SceneAppMetadata sceneAppMetadata) {
        List list;
        boolean z10;
        List<String> appIdList;
        List<String> appIdList2;
        if (sceneAppMetadata != null) {
            String categoryId = sceneAppMetadata.getCategoryId();
            String appId = sceneAppMetadata.getAppId();
            CategoryAndAppBean K = Z1().K(categoryId);
            if (Z1().Q().contains(categoryId)) {
                Z1().Q().remove(categoryId);
                if (!(K == null || (appIdList2 = K.getAppIdList()) == null)) {
                    Z1().P().addAll(appIdList2);
                }
                a2().t(Z1().Q(), Z1().P());
                d2().t(Z1().Q(), Z1().P());
                o2();
                U1();
                e2();
            } else if (!Z1().P().contains(appId)) {
                Z1().P().add(appId);
                if (K == null || (list = K.getAppIdList()) == null) {
                    list = new ArrayList();
                }
                Iterator it2 = list.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        z10 = true;
                        break;
                    }
                    if (Z1().P().contains((String) it2.next())) {
                        z10 = false;
                        break;
                    }
                }
                if (z10) {
                    Z1().Q().add(categoryId);
                    if (!(K == null || (appIdList = K.getAppIdList()) == null)) {
                        Z1().P().removeAll(CollectionsKt___CollectionsKt.V5(appIdList));
                    }
                }
                a2().t(Z1().Q(), Z1().P());
                d2().t(Z1().Q(), Z1().P());
                o2();
                U1();
                e2();
            }
            Z1().P().remove(appId);
            a2().t(Z1().Q(), Z1().P());
            d2().t(Z1().Q(), Z1().P());
            o2();
            U1();
            e2();
        }
    }

    /* access modifiers changed from: private */
    public final void Y1(String str) {
        n2(str);
        d2().s(this.f38557y);
    }

    /* access modifiers changed from: private */
    public final DpiQosAppViewModel Z1() {
        return (DpiQosAppViewModel) this.f38553u.getValue();
    }

    /* access modifiers changed from: private */
    public final DpiQosAppCategoryAdapter a2() {
        return (DpiQosAppCategoryAdapter) this.f38555w.getValue();
    }

    /* access modifiers changed from: private */
    public final DpiQosCreateViewModel b2() {
        return (DpiQosCreateViewModel) this.f38552t.getValue();
    }

    /* access modifiers changed from: private */
    public final DpiQosModifyViewModel c2() {
        return (DpiQosModifyViewModel) this.f38554v.getValue();
    }

    private final q d2() {
        return (q) this.f38556x.getValue();
    }

    /* access modifiers changed from: private */
    public final void e2() {
        Iterable L = Z1().L();
        DpiQosAppViewModel Z1 = Z1();
        com.tplink.apps.data.qos.dpi.model.c w10 = c2().w();
        List<String> v10 = w10 != null ? w10.v() : null;
        com.tplink.apps.data.qos.dpi.model.c w11 = c2().w();
        List T5 = CollectionsKt___CollectionsKt.T5(CollectionsKt___CollectionsKt.d3(CollectionsKt___CollectionsKt.q5(L, CollectionsKt___CollectionsKt.V5(Z1.H(v10, w11 != null ? w11.u() : null))), CollectionsKt___CollectionsKt.V5(Z1().S())));
        ((n) N0()).f48562e.setBlankLabelVisibility(true);
        ((n) N0()).f48562e.setVisibility(T5.isEmpty() ? 0 : 8);
        ((n) N0()).f48562e.setBlankActionTextVisibility(false);
        ((n) N0()).f48562e.setBlankLabel(c.g.qos_frequently_app_empty_tip);
        ((n) N0()).f48565h.getAction().setVisibility(8);
        ((n) N0()).f48565h.getTitle().setText(getString(c.g.qos_frequently_app_subtitle, Integer.valueOf(T5.size())));
        DpiQosFrequentlyAppAdapter dpiQosFrequentlyAppAdapter = new DpiQosFrequentlyAppAdapter(T5, false, 2, (u) null);
        dpiQosFrequentlyAppAdapter.setHasStableIds(true);
        dpiQosFrequentlyAppAdapter.i(new q2(this, T5));
        ((n) N0()).f48564g.setAdapter(dpiQosFrequentlyAppAdapter);
        ((n) N0()).f48564g.setItemAnimator((RecyclerView.ItemAnimator) null);
    }

    /* access modifiers changed from: private */
    public static final void f2(DpiQosSelectCategoryFragment dpiQosSelectCategoryFragment, List list, View view) {
        if (f38551z == null) {
            f38551z = new sb.c();
        }
        if (!f38551z.b(d.b("com/tplink/apps/feature/qos/dpi/view/DpiQosSelectCategoryFragment", "initFrequentlyAppFragment$lambda$6", new Object[]{view}))) {
            f0.p(dpiQosSelectCategoryFragment, "this$0");
            f0.p(list, "$frequentlyAppList");
            ((n) dpiQosSelectCategoryFragment.N0()).f48562e.setVisibility(list.isEmpty() ? 0 : 8);
            ((n) dpiQosSelectCategoryFragment.N0()).f48565h.getTitle().setText(dpiQosSelectCategoryFragment.getString(c.g.qos_frequently_app_subtitle, Integer.valueOf(list.size())));
            Object tag = view.getTag();
            f0.n(tag, "null cannot be cast to non-null type com.tplink.apps.data.qos.dpi.model.SceneAppMetadata");
            dpiQosSelectCategoryFragment.X1((SceneAppMetadata) tag);
        }
    }

    private final void g2() {
        TPListSectionView tPListSectionView = ((n) N0()).f48565h;
        f0.o(tPListSectionView, "viewBinding.frequentlyAppSubtitle");
        g.g(tPListSectionView).t();
        TPListSectionView tPListSectionView2 = ((n) N0()).f48566i;
        f0.o(tPListSectionView2, "viewBinding.moreAppSubtitle");
        g.g(tPListSectionView2).t();
        e2();
        a2().r(new l2(this));
        a2().o(new a(this));
        a2().q(new m2(this));
        ((n) N0()).f48561d.setAdapter(a2());
        a2().t(Z1().Q(), Z1().P());
        o2();
        b2().A0(getString(c.g.qos_select_apps));
        d2().o(new n2(this));
        TPSearchBar tPSearchBar = ((n) N0()).f48567j;
        FragmentManager childFragmentManager = getChildFragmentManager();
        f0.o(childFragmentManager, "childFragmentManager");
        tPSearchBar.setManager(childFragmentManager);
        ((n) N0()).f48567j.setSearchViewAdapter(d2());
        ((n) N0()).f48567j.setTextChangeListener(new o2(this));
        ((n) N0()).f48567j.setOnQueryTextListener(new b(this));
        ((n) N0()).f48567j.setEmptyActionBtnClickListener(new p2(this));
        ((n) N0()).f48567j.setSearchViewListener(new c(this));
        W1((CategoryAndAppBean) null);
        ((n) N0()).f48567j.L(true);
    }

    /* access modifiers changed from: private */
    public static final void h2(DpiQosSelectCategoryFragment dpiQosSelectCategoryFragment, View view) {
        if (f38551z == null) {
            f38551z = new sb.c();
        }
        if (!f38551z.b(d.b("com/tplink/apps/feature/qos/dpi/view/DpiQosSelectCategoryFragment", "initView$lambda$2", new Object[]{view}))) {
            f0.p(dpiQosSelectCategoryFragment, "this$0");
            Bundle bundle = new Bundle();
            bundle.putSerializable(DpiQosSelectAppFragment.f38538y, (Serializable) view.getTag());
            f.a(dpiQosSelectCategoryFragment).W(c.C0337c.action_fragmentAppCategory_to_fragmentSelectApp, bundle);
        }
    }

    /* access modifiers changed from: private */
    public static final void i2(DpiQosSelectCategoryFragment dpiQosSelectCategoryFragment, View view) {
        if (f38551z == null) {
            f38551z = new sb.c();
        }
        if (!f38551z.b(d.b("com/tplink/apps/feature/qos/dpi/view/DpiQosSelectCategoryFragment", "initView$lambda$3", new Object[]{view}))) {
            f0.p(dpiQosSelectCategoryFragment, "this$0");
            Object tag = view.getTag();
            f0.n(tag, "null cannot be cast to non-null type com.tplink.apps.feature.qos.dpi.bean.CategoryAndAppBean");
            dpiQosSelectCategoryFragment.W1((CategoryAndAppBean) tag);
        }
    }

    /* access modifiers changed from: private */
    public static final void j2(DpiQosSelectCategoryFragment dpiQosSelectCategoryFragment, View view) {
        if (f38551z == null) {
            f38551z = new sb.c();
        }
        if (!f38551z.b(d.b("com/tplink/apps/feature/qos/dpi/view/DpiQosSelectCategoryFragment", "initView$lambda$4", new Object[]{view}))) {
            f0.p(dpiQosSelectCategoryFragment, "this$0");
            dpiQosSelectCategoryFragment.X1((SceneAppMetadata) view.getTag());
        }
    }

    /* access modifiers changed from: private */
    public static final void k2(DpiQosSelectCategoryFragment dpiQosSelectCategoryFragment, View view) {
        if (f38551z == null) {
            f38551z = new sb.c();
        }
        if (!f38551z.b(d.b("com/tplink/apps/feature/qos/dpi/view/DpiQosSelectCategoryFragment", "initView$lambda$5", new Object[]{view}))) {
            f0.p(dpiQosSelectCategoryFragment, "this$0");
            com.tplink.libtputility.platform.a.p(dpiQosSelectCategoryFragment.requireContext(), dpiQosSelectCategoryFragment.Z1().I());
        }
    }

    /* access modifiers changed from: private */
    public static final void l2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final void m2(boolean z10) {
        if (z10) {
            ((n) N0()).f48560c.setVisibility(0);
            ((n) N0()).f48567j.setVisibility(8);
            ((n) N0()).f48565h.setVisibility(8);
            ((n) N0()).f48563f.setVisibility(8);
            ((n) N0()).f48566i.setVisibility(8);
            ((n) N0()).f48561d.setVisibility(8);
            return;
        }
        ((n) N0()).f48560c.setVisibility(8);
        ((n) N0()).f48567j.setVisibility(0);
        ((n) N0()).f48565h.setVisibility(0);
        ((n) N0()).f48563f.setVisibility(0);
        ((n) N0()).f48566i.setVisibility(0);
        ((n) N0()).f48561d.setVisibility(0);
    }

    private final void n2(String str) {
        this.f38557y.clear();
        ArrayList<SceneAppMetadata> arrayList = this.f38557y;
        DpiQosAppViewModel Z1 = Z1();
        com.tplink.apps.data.qos.dpi.model.c w10 = c2().w();
        String x10 = w10 != null ? w10.x() : null;
        if (x10 == null) {
            x10 = "";
        }
        ArrayList<String> Q = Z1().Q();
        ArrayList<String> P = Z1().P();
        Context requireContext = requireContext();
        f0.o(requireContext, "requireContext()");
        arrayList.addAll(Z1.B(x10, Q, P, str, requireContext));
    }

    /* access modifiers changed from: private */
    public final void o2() {
        int k10 = a2().k();
        b2().x0(k10 > 0);
        b2().y0(getString(c.k.block_list_add, String.valueOf(k10)));
    }

    /* access modifiers changed from: private */
    public static final void y1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: V1 */
    public n q0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        n d10 = n.d(layoutInflater, viewGroup, false);
        f0.o(d10, "inflate(inflater, container, false)");
        return d10;
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        b2().z0(Integer.valueOf(c.f.mp_svg_nav_arrow_start));
        b2().b0().j(this, new j2(new DpiQosSelectCategoryFragment$subscribeViewModel$1(this)));
        Z1().N().j(getViewLifecycleOwner(), new k2(new DpiQosSelectCategoryFragment$subscribeViewModel$2(this)));
        g2();
    }
}
