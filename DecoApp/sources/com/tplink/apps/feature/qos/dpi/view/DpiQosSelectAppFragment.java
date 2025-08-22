package com.tplink.apps.feature.qos.dpi.view;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.helper.widget.Layer;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.x;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.actions.SearchIntents;
import com.tplink.apps.data.qos.dpi.model.SceneAppMetadata;
import com.tplink.apps.design.c;
import com.tplink.apps.extensions.livedata.SingleLiveEvent;
import com.tplink.apps.feature.qos.dpi.adapter.q;
import com.tplink.apps.feature.qos.dpi.bean.CategoryAndAppBean;
import com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosAppViewModel;
import com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosCreateViewModel;
import com.tplink.design.list.TPListSectionView;
import com.tplink.design.searchview.TPSearchBar;
import com.tplink.design.searchview.internal.TPMaterialSearchView;
import com.tplink.design.util.accessibility.g;
import gm.l;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import k8.m;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.t0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.d;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\b\u0018\u0000 N2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001OB\u0007¢\u0006\u0004\bL\u0010MJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\b\u001a\u00020\u0003H\u0002J\b\u0010\t\u001a\u00020\u0003H\u0002J\b\u0010\n\u001a\u00020\u0003H\u0002J\b\u0010\u000b\u001a\u00020\u0003H\u0002J\u0012\u0010\u000e\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\fH\u0002J\b\u0010\u0010\u001a\u00020\u0003H\u0002J\b\u0010\u0011\u001a\u00020\u0005H\u0002J\u0010\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0012H\u0002J\u0012\u0010\u0015\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002J\u0012\u0010\u0016\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002J\b\u0010\u0017\u001a\u00020\u0003H\u0002J\b\u0010\u0018\u001a\u00020\u0003H\u0002J\b\u0010\u0019\u001a\u00020\u0003H\u0002J$\u0010 \u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0014J\u0012\u0010!\u001a\u00020\u00032\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0014R\u0016\u0010%\u001a\u00020\"8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b#\u0010$R\u001b\u0010+\u001a\u00020&8BX\u0002¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u001b\u00100\u001a\u00020,8BX\u0002¢\u0006\f\n\u0004\b-\u0010(\u001a\u0004\b.\u0010/R\u001a\u00104\u001a\b\u0012\u0004\u0012\u00020\u0012018\u0002X\u0004¢\u0006\u0006\n\u0004\b2\u00103R$\u00108\u001a\u0012\u0012\u0004\u0012\u00020\u001205j\b\u0012\u0004\u0012\u00020\u0012`68\u0002X\u0004¢\u0006\u0006\n\u0004\b\r\u00107R\u0018\u0010<\u001a\u0004\u0018\u0001098\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0018\u0010@\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010C\u001a\u00020\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u001b\u0010G\u001a\u00020\u00058BX\u0002¢\u0006\f\n\u0004\bD\u0010(\u001a\u0004\bE\u0010FR\u0014\u0010K\u001a\u00020H8BX\u0004¢\u0006\u0006\u001a\u0004\bI\u0010J¨\u0006P"}, d2 = {"Lcom/tplink/apps/feature/qos/dpi/view/DpiQosSelectAppFragment;", "Lcom/tplink/apps/feature/qos/dpi/view/DpiQosBaseFragment;", "Lk8/m;", "Lkotlin/d1;", "X1", "", "showBlankView", "h2", "W1", "S1", "k2", "j2", "", "s", "i2", "R1", "l2", "e2", "Lcom/tplink/apps/data/qos/dpi/model/SceneAppMetadata;", "commonBean", "L1", "Q1", "P1", "O1", "M1", "N1", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "K1", "l1", "Lcom/tplink/apps/feature/qos/dpi/bean/CategoryAndAppBean;", "o", "Lcom/tplink/apps/feature/qos/dpi/bean/CategoryAndAppBean;", "mCategoryAndAppBean", "Lcom/tplink/apps/feature/qos/dpi/viewmodel/DpiQosCreateViewModel;", "p", "Lkotlin/p;", "U1", "()Lcom/tplink/apps/feature/qos/dpi/viewmodel/DpiQosCreateViewModel;", "mCreateViewModel", "Lcom/tplink/apps/feature/qos/dpi/viewmodel/DpiQosAppViewModel;", "q", "T1", "()Lcom/tplink/apps/feature/qos/dpi/viewmodel/DpiQosAppViewModel;", "mAppViewModel", "", "r", "Ljava/util/List;", "mSortedList", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "mAppBlockSelectedList", "Lcom/tplink/apps/feature/qos/dpi/adapter/p;", "t", "Lcom/tplink/apps/feature/qos/dpi/adapter/p;", "mDpiSelectAppAdapter", "Lcom/tplink/apps/feature/qos/dpi/adapter/q;", "u", "Lcom/tplink/apps/feature/qos/dpi/adapter/q;", "mDpiSearchedListAdapter", "v", "Z", "filterSelectStatus", "w", "f2", "()Z", "isDefaultSceneModify", "", "V1", "()I", "selectedAppNum", "<init>", "()V", "x", "a", "dpi_release"}, k = 1, mv = {1, 7, 1})
public final class DpiQosSelectAppFragment extends DpiQosBaseFragment<m> {
    @NotNull

    /* renamed from: x  reason: collision with root package name */
    public static final a f38537x = new a((u) null);
    @NotNull

    /* renamed from: y  reason: collision with root package name */
    public static final String f38538y = "DpiCategoryAndAppBean";

    /* renamed from: z  reason: collision with root package name */
    private static sb.c f38539z;

    /* renamed from: o  reason: collision with root package name */
    private CategoryAndAppBean f38540o;
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    private final p f38541p = r.a(new DpiQosSelectAppFragment$mCreateViewModel$2(this));
    @NotNull

    /* renamed from: q  reason: collision with root package name */
    private final p f38542q = FragmentViewModelLazyKt.h(this, n0.d(DpiQosAppViewModel.class), new DpiQosSelectAppFragment$special$$inlined$activityViewModels$default$1(this), new DpiQosSelectAppFragment$special$$inlined$activityViewModels$default$2((gm.a) null, this), new DpiQosSelectAppFragment$special$$inlined$activityViewModels$default$3(this));
    @NotNull

    /* renamed from: r  reason: collision with root package name */
    private final List<SceneAppMetadata> f38543r = new ArrayList();
    @NotNull

    /* renamed from: s  reason: collision with root package name */
    private final ArrayList<SceneAppMetadata> f38544s = new ArrayList<>();
    @Nullable

    /* renamed from: t  reason: collision with root package name */
    private com.tplink.apps.feature.qos.dpi.adapter.p f38545t;
    @Nullable

    /* renamed from: u  reason: collision with root package name */
    private q f38546u;
    /* access modifiers changed from: private */

    /* renamed from: v  reason: collision with root package name */
    public boolean f38547v;
    @NotNull

    /* renamed from: w  reason: collision with root package name */
    private final p f38548w = r.a(new DpiQosSelectAppFragment$isDefaultSceneModify$2(this));

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/tplink/apps/feature/qos/dpi/view/DpiQosSelectAppFragment$a;", "", "", "DPI_CATEGORY_AND_APP_BEAN", "Ljava/lang/String;", "<init>", "()V", "dpi_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"com/tplink/apps/feature/qos/dpi/view/DpiQosSelectAppFragment$b", "Lcom/tplink/design/searchview/internal/TPMaterialSearchView$f;", "", "query", "", "onQueryTextSubmit", "newText", "onQueryTextChange", "dpi_release"}, k = 1, mv = {1, 7, 1})
    public static final class b implements TPMaterialSearchView.f {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ DpiQosSelectAppFragment f38549a;

        b(DpiQosSelectAppFragment dpiQosSelectAppFragment) {
            this.f38549a = dpiQosSelectAppFragment;
        }

        public boolean onQueryTextChange(@NotNull String str) {
            f0.p(str, "newText");
            return false;
        }

        public boolean onQueryTextSubmit(@NotNull String str) {
            f0.p(str, SearchIntents.EXTRA_QUERY);
            List<Fragment> I0 = this.f38549a.getChildFragmentManager().I0();
            f0.o(I0, "childFragmentManager.fragments");
            if ((!I0.isEmpty()) && I0.get(0) != null) {
                Fragment fragment = I0.get(0);
                f0.m(fragment);
                if (fragment.getView() != null) {
                    Context requireContext = this.f38549a.requireContext();
                    View view = I0.get(0).getView();
                    com.tplink.apps.extensions.inputmethod.a.c(requireContext, view != null ? view.getWindowToken() : null);
                }
            }
            return true;
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\u0005"}, d2 = {"com/tplink/apps/feature/qos/dpi/view/DpiQosSelectAppFragment$c", "Lcom/tplink/design/searchview/internal/TPMaterialSearchView$g;", "Lkotlin/d1;", "b", "a", "dpi_release"}, k = 1, mv = {1, 7, 1})
    public static final class c implements TPMaterialSearchView.g {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ DpiQosSelectAppFragment f38550a;

        c(DpiQosSelectAppFragment dpiQosSelectAppFragment) {
            this.f38550a = dpiQosSelectAppFragment;
        }

        public void a() {
            if (this.f38550a.f38547v) {
                this.f38550a.M1();
            }
            DpiQosCreateViewModel I1 = this.f38550a.U1();
            TPSearchBar tPSearchBar = DpiQosSelectAppFragment.J1(this.f38550a).f48554l;
            f0.o(tPSearchBar, "viewBinding.searchBar");
            I1.o0(tPSearchBar);
        }

        public void b() {
        }
    }

    public static final /* synthetic */ m J1(DpiQosSelectAppFragment dpiQosSelectAppFragment) {
        return (m) dpiQosSelectAppFragment.N0();
    }

    private final void L1(SceneAppMetadata sceneAppMetadata) {
        boolean z10;
        String categoryId = sceneAppMetadata.getCategoryId();
        String appId = sceneAppMetadata.getAppId();
        CategoryAndAppBean categoryAndAppBean = null;
        if (T1().Q().contains(categoryId)) {
            T1().Q().remove(categoryId);
            ArrayList<String> P = T1().P();
            CategoryAndAppBean categoryAndAppBean2 = this.f38540o;
            if (categoryAndAppBean2 == null) {
                f0.S("mCategoryAndAppBean");
            } else {
                categoryAndAppBean = categoryAndAppBean2;
            }
            P.addAll(categoryAndAppBean.getAppIdList());
        } else if (!T1().P().contains(appId)) {
            T1().P().add(appId);
            CategoryAndAppBean categoryAndAppBean3 = this.f38540o;
            if (categoryAndAppBean3 == null) {
                f0.S("mCategoryAndAppBean");
                categoryAndAppBean3 = null;
            }
            Iterator<String> it2 = categoryAndAppBean3.getAppIdList().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z10 = true;
                    break;
                }
                if (!T1().P().contains(it2.next())) {
                    z10 = false;
                    break;
                }
            }
            if (z10) {
                CategoryAndAppBean categoryAndAppBean4 = this.f38540o;
                if (categoryAndAppBean4 == null) {
                    f0.S("mCategoryAndAppBean");
                    categoryAndAppBean4 = null;
                }
                if (f0.g(categoryAndAppBean4.getCategoryId(), sceneAppMetadata.getCategoryId())) {
                    T1().Q().add(categoryId);
                    ArrayList<String> P2 = T1().P();
                    CategoryAndAppBean categoryAndAppBean5 = this.f38540o;
                    if (categoryAndAppBean5 == null) {
                        f0.S("mCategoryAndAppBean");
                    } else {
                        categoryAndAppBean = categoryAndAppBean5;
                    }
                    P2.removeAll(CollectionsKt___CollectionsKt.V5(categoryAndAppBean.getAppIdList()));
                    return;
                }
                return;
            }
            return;
        }
        T1().P().remove(appId);
    }

    /* access modifiers changed from: private */
    public final void M1() {
        this.f38547v = !this.f38547v;
        l2();
        com.tplink.apps.feature.qos.dpi.adapter.p pVar = this.f38545t;
        if (pVar != null) {
            pVar.m(this.f38543r);
        }
        j2();
        int i10 = 0;
        ((m) N0()).f48551i.setVisibility(this.f38543r.isEmpty() ? 0 : 8);
        TPListSectionView tPListSectionView = ((m) N0()).f48555m;
        if (this.f38543r.isEmpty()) {
            i10 = 8;
        }
        tPListSectionView.setVisibility(i10);
    }

    private final void N1() {
        if (((m) N0()).f48552j.getVisibility() == 0) {
            ((m) N0()).f48549g.setFocusable(true);
            ((m) N0()).f48549g.setFocusableInTouchMode(true);
            ((m) N0()).f48549g.setImportantForAccessibility(1);
            ((m) N0()).f48547e.setFocusable(false);
            ((m) N0()).f48547e.setFocusableInTouchMode(false);
            ((m) N0()).f48547e.setImportantForAccessibility(2);
            Layer layer = ((m) N0()).f48549g;
            f0.o(layer, "viewBinding.clFilter");
            g.g(layer).r(new DpiQosSelectAppFragment$changeLayerAccessibility$1(this));
            return;
        }
        ((m) N0()).f48547e.setFocusable(true);
        ((m) N0()).f48547e.setFocusableInTouchMode(true);
        ((m) N0()).f48547e.setImportantForAccessibility(1);
        ((m) N0()).f48549g.setFocusable(false);
        ((m) N0()).f48549g.setFocusableInTouchMode(false);
        ((m) N0()).f48549g.setImportantForAccessibility(2);
    }

    private final void O1() {
        boolean z10;
        if (V1() == this.f38543r.size()) {
            if (this.f38543r.size() > 0) {
                ArrayList<String> Q = T1().Q();
                CategoryAndAppBean categoryAndAppBean = this.f38540o;
                if (categoryAndAppBean == null) {
                    f0.S("mCategoryAndAppBean");
                    categoryAndAppBean = null;
                }
                if (CollectionsKt___CollectionsKt.R1(Q, categoryAndAppBean.getCategoryId())) {
                    ArrayList<String> Q2 = T1().Q();
                    CategoryAndAppBean categoryAndAppBean2 = this.f38540o;
                    if (categoryAndAppBean2 == null) {
                        f0.S("mCategoryAndAppBean");
                        categoryAndAppBean2 = null;
                    }
                    t0.a(Q2).remove(categoryAndAppBean2.getCategoryId());
                    ArrayList<String> P = T1().P();
                    CategoryAndAppBean categoryAndAppBean3 = this.f38540o;
                    if (categoryAndAppBean3 == null) {
                        f0.S("mCategoryAndAppBean");
                        categoryAndAppBean3 = null;
                    }
                    P.addAll(categoryAndAppBean3.getAppIdList());
                }
            }
            for (SceneAppMetadata component3 : this.f38543r) {
                T1().P().remove(component3.component3());
            }
        } else {
            for (SceneAppMetadata component32 : this.f38543r) {
                String component33 = component32.component3();
                if (!T1().P().contains(component33)) {
                    T1().P().add(component33);
                }
            }
            CategoryAndAppBean categoryAndAppBean4 = this.f38540o;
            if (categoryAndAppBean4 == null) {
                f0.S("mCategoryAndAppBean");
                categoryAndAppBean4 = null;
            }
            Iterator<String> it2 = categoryAndAppBean4.getAppIdList().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z10 = true;
                    break;
                }
                if (!T1().P().contains(it2.next())) {
                    z10 = false;
                    break;
                }
            }
            if (z10 && !f2()) {
                ArrayList<String> Q3 = T1().Q();
                CategoryAndAppBean categoryAndAppBean5 = this.f38540o;
                if (categoryAndAppBean5 == null) {
                    f0.S("mCategoryAndAppBean");
                    categoryAndAppBean5 = null;
                }
                String categoryId = categoryAndAppBean5.getCategoryId();
                if (categoryId == null) {
                    categoryId = "";
                }
                Q3.add(categoryId);
                ArrayList<String> P2 = T1().P();
                CategoryAndAppBean categoryAndAppBean6 = this.f38540o;
                if (categoryAndAppBean6 == null) {
                    f0.S("mCategoryAndAppBean");
                    categoryAndAppBean6 = null;
                }
                P2.removeAll(CollectionsKt___CollectionsKt.V5(categoryAndAppBean6.getAppIdList()));
            }
        }
        com.tplink.apps.feature.qos.dpi.adapter.p pVar = this.f38545t;
        if (pVar != null) {
            pVar.n(T1().Q(), T1().P());
        }
        j2();
        i2((String) null);
        k2();
        q qVar = this.f38546u;
        if (qVar != null) {
            qVar.r(this.f38544s, T1().Q(), T1().P());
        }
    }

    private final void P1(SceneAppMetadata sceneAppMetadata) {
        if (sceneAppMetadata != null) {
            L1(sceneAppMetadata);
            int i10 = 0;
            this.f38547v = false;
            l2();
            q qVar = this.f38546u;
            if (qVar != null) {
                qVar.t(T1().Q(), T1().P());
            }
            com.tplink.apps.feature.qos.dpi.adapter.p pVar = this.f38545t;
            if (pVar != null) {
                pVar.l(this.f38543r, T1().Q(), T1().P());
            }
            j2();
            ((m) N0()).f48551i.setVisibility(this.f38543r.isEmpty() ? 0 : 8);
            TPListSectionView tPListSectionView = ((m) N0()).f48555m;
            if (this.f38543r.isEmpty()) {
                i10 = 8;
            }
            tPListSectionView.setVisibility(i10);
            k2();
        }
    }

    private final void Q1(SceneAppMetadata sceneAppMetadata) {
        if (sceneAppMetadata != null) {
            L1(sceneAppMetadata);
            com.tplink.apps.feature.qos.dpi.adapter.p pVar = this.f38545t;
            if (pVar != null) {
                pVar.n(T1().Q(), T1().P());
            }
            j2();
            i2((String) null);
            q qVar = this.f38546u;
            if (qVar != null) {
                qVar.r(this.f38544s, T1().Q(), T1().P());
            }
            k2();
        }
    }

    private final void R1(String str) {
        i2(str);
        q qVar = this.f38546u;
        if (qVar != null) {
            qVar.s(this.f38544s);
        }
    }

    private final void S1() {
        Serializable serializable = requireArguments().getSerializable(f38538y);
        f0.n(serializable, "null cannot be cast to non-null type com.tplink.apps.feature.qos.dpi.bean.CategoryAndAppBean");
        this.f38540o = (CategoryAndAppBean) serializable;
        this.f38547v = false;
        l2();
        i2((String) null);
    }

    private final DpiQosAppViewModel T1() {
        return (DpiQosAppViewModel) this.f38542q.getValue();
    }

    /* access modifiers changed from: private */
    public final DpiQosCreateViewModel U1() {
        return (DpiQosCreateViewModel) this.f38541p.getValue();
    }

    private final int V1() {
        List arrayList;
        ArrayList<String> Q = T1().Q();
        CategoryAndAppBean categoryAndAppBean = this.f38540o;
        CategoryAndAppBean categoryAndAppBean2 = null;
        if (categoryAndAppBean == null) {
            f0.S("mCategoryAndAppBean");
            categoryAndAppBean = null;
        }
        if (CollectionsKt___CollectionsKt.R1(Q, categoryAndAppBean.getCategoryId())) {
            CategoryAndAppBean categoryAndAppBean3 = this.f38540o;
            if (categoryAndAppBean3 == null) {
                f0.S("mCategoryAndAppBean");
            } else {
                categoryAndAppBean2 = categoryAndAppBean3;
            }
            arrayList = categoryAndAppBean2.getAppList();
        } else {
            arrayList = new ArrayList();
            arrayList.addAll(T1().P());
            CategoryAndAppBean categoryAndAppBean4 = this.f38540o;
            if (categoryAndAppBean4 == null) {
                f0.S("mCategoryAndAppBean");
            } else {
                categoryAndAppBean2 = categoryAndAppBean4;
            }
            Iterable<SceneAppMetadata> appList = categoryAndAppBean2.getAppList();
            ArrayList arrayList2 = new ArrayList(v.Z(appList, 10));
            for (SceneAppMetadata appId : appList) {
                arrayList2.add(appId.getAppId());
            }
            arrayList.retainAll(arrayList2);
        }
        return arrayList.size();
    }

    private final void W1() {
        this.f38545t = new com.tplink.apps.feature.qos.dpi.adapter.p(this.f38543r, T1().Q(), T1().P());
        this.f38546u = new q(this.f38544s, T1().Q(), T1().P(), false);
    }

    private final void X1() {
        W1();
        h2(this.f38543r.isEmpty());
        com.tplink.apps.feature.qos.dpi.adapter.p pVar = this.f38545t;
        if (pVar != null) {
            pVar.setHasStableIds(true);
        }
        ((m) N0()).f48548f.setAdapter(this.f38545t);
        CategoryAndAppBean categoryAndAppBean = null;
        ((m) N0()).f48548f.setItemAnimator((RecyclerView.ItemAnimator) null);
        com.tplink.apps.feature.qos.dpi.adapter.p pVar2 = this.f38545t;
        if (pVar2 != null) {
            pVar2.i(new d2(this));
        }
        j2();
        ((m) N0()).f48555m.setActionListener(new e2(this));
        ((m) N0()).f48553k.setOnClickListener(new f2(this));
        TPSearchBar tPSearchBar = ((m) N0()).f48554l;
        FragmentManager childFragmentManager = getChildFragmentManager();
        f0.o(childFragmentManager, "childFragmentManager");
        tPSearchBar.setManager(childFragmentManager);
        TPSearchBar tPSearchBar2 = ((m) N0()).f48554l;
        int i10 = c.k.kid_shield_search_in_category;
        Object[] objArr = new Object[1];
        CategoryAndAppBean categoryAndAppBean2 = this.f38540o;
        if (categoryAndAppBean2 == null) {
            f0.S("mCategoryAndAppBean");
        } else {
            categoryAndAppBean = categoryAndAppBean2;
        }
        Context requireContext = requireContext();
        f0.o(requireContext, "requireContext()");
        objArr[0] = categoryAndAppBean.getCategoryName(requireContext);
        String string = getString(i10, objArr);
        f0.o(string, "getString(\n             …eContext())\n            )");
        tPSearchBar2.setPreSearchViewText(string);
        TPSearchBar tPSearchBar3 = ((m) N0()).f48554l;
        q qVar = this.f38546u;
        f0.m(qVar);
        tPSearchBar3.setSearchViewAdapter(qVar);
        ((m) N0()).f48554l.setTextChangeListener(new g2(this));
        ((m) N0()).f48554l.setOnQueryTextListener(new b(this));
        ((m) N0()).f48554l.setSearchViewListener(new c(this));
        ((m) N0()).f48554l.setEmptyActionBtnClickListener(new h2(this));
        q qVar2 = this.f38546u;
        if (qVar2 != null) {
            qVar2.o(new i2(this));
        }
        k2();
        ((m) N0()).f48554l.L(true);
    }

    /* access modifiers changed from: private */
    public static final void Y1(DpiQosSelectAppFragment dpiQosSelectAppFragment, View view) {
        if (f38539z == null) {
            f38539z = new sb.c();
        }
        if (!f38539z.b(d.b("com/tplink/apps/feature/qos/dpi/view/DpiQosSelectAppFragment", "initView$lambda$2", new Object[]{view}))) {
            f0.p(dpiQosSelectAppFragment, "this$0");
            f0.p(view, "v");
            Object tag = view.getTag();
            f0.n(tag, "null cannot be cast to non-null type com.tplink.apps.data.qos.dpi.model.SceneAppMetadata");
            dpiQosSelectAppFragment.Q1((SceneAppMetadata) tag);
        }
    }

    /* access modifiers changed from: private */
    public static final void Z1(DpiQosSelectAppFragment dpiQosSelectAppFragment, View view) {
        if (f38539z == null) {
            f38539z = new sb.c();
        }
        if (!f38539z.b(d.b("com/tplink/apps/feature/qos/dpi/view/DpiQosSelectAppFragment", "initView$lambda$3", new Object[]{view}))) {
            f0.p(dpiQosSelectAppFragment, "this$0");
            dpiQosSelectAppFragment.O1();
        }
    }

    /* access modifiers changed from: private */
    public static final void a2(DpiQosSelectAppFragment dpiQosSelectAppFragment, View view) {
        if (f38539z == null) {
            f38539z = new sb.c();
        }
        if (!f38539z.b(d.b("com/tplink/apps/feature/qos/dpi/view/DpiQosSelectAppFragment", "initView$lambda$4", new Object[]{view}))) {
            f0.p(dpiQosSelectAppFragment, "this$0");
            dpiQosSelectAppFragment.M1();
        }
    }

    /* access modifiers changed from: private */
    public static final void b2(DpiQosSelectAppFragment dpiQosSelectAppFragment, String str) {
        f0.p(dpiQosSelectAppFragment, "this$0");
        f0.p(str, "s");
        dpiQosSelectAppFragment.R1(str);
    }

    /* access modifiers changed from: private */
    public static final void c2(DpiQosSelectAppFragment dpiQosSelectAppFragment, View view) {
        if (f38539z == null) {
            f38539z = new sb.c();
        }
        if (!f38539z.b(d.b("com/tplink/apps/feature/qos/dpi/view/DpiQosSelectAppFragment", "initView$lambda$6", new Object[]{view}))) {
            f0.p(dpiQosSelectAppFragment, "this$0");
            com.tplink.libtputility.platform.a.p(dpiQosSelectAppFragment.requireContext(), dpiQosSelectAppFragment.T1().I());
        }
    }

    /* access modifiers changed from: private */
    public static final void d2(DpiQosSelectAppFragment dpiQosSelectAppFragment, View view) {
        if (f38539z == null) {
            f38539z = new sb.c();
        }
        if (!f38539z.b(d.b("com/tplink/apps/feature/qos/dpi/view/DpiQosSelectAppFragment", "initView$lambda$7", new Object[]{view}))) {
            f0.p(dpiQosSelectAppFragment, "this$0");
            f0.p(view, "v");
            Object tag = view.getTag();
            f0.n(tag, "null cannot be cast to non-null type com.tplink.apps.data.qos.dpi.model.SceneAppMetadata");
            dpiQosSelectAppFragment.P1((SceneAppMetadata) tag);
        }
    }

    private final boolean e2() {
        ArrayList<String> Q = T1().Q();
        CategoryAndAppBean categoryAndAppBean = this.f38540o;
        if (categoryAndAppBean == null) {
            f0.S("mCategoryAndAppBean");
            categoryAndAppBean = null;
        }
        return CollectionsKt___CollectionsKt.R1(Q, categoryAndAppBean.getCategoryId());
    }

    private final boolean f2() {
        return ((Boolean) this.f38548w.getValue()).booleanValue();
    }

    /* access modifiers changed from: private */
    public static final void g2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final void h2(boolean z10) {
        if (z10) {
            ((m) N0()).f48546d.setVisibility(0);
            ((m) N0()).f48554l.setVisibility(8);
            ((m) N0()).f48544b.setVisibility(8);
            ((m) N0()).f48552j.setVisibility(8);
            N1();
            ((m) N0()).f48548f.setVisibility(8);
            return;
        }
        ((m) N0()).f48546d.setVisibility(8);
        ((m) N0()).f48554l.setVisibility(0);
        ((m) N0()).f48544b.setVisibility(0);
        ((m) N0()).f48552j.setVisibility(0);
        N1();
        ((m) N0()).f48548f.setVisibility(0);
    }

    private final void i2(String str) {
        this.f38544s.clear();
        ArrayList arrayList = new ArrayList();
        CategoryAndAppBean categoryAndAppBean = this.f38540o;
        if (categoryAndAppBean == null) {
            f0.S("mCategoryAndAppBean");
            categoryAndAppBean = null;
        }
        for (SceneAppMetadata next : categoryAndAppBean.getAppList()) {
            if (!(str == null || next.getLocalizeAppName() == null)) {
                String localizeAppName = next.getLocalizeAppName();
                f0.m(localizeAppName);
                Locale locale = Locale.getDefault();
                f0.o(locale, "getDefault()");
                String lowerCase = localizeAppName.toLowerCase(locale);
                f0.o(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                Locale locale2 = Locale.getDefault();
                f0.o(locale2, "getDefault()");
                String lowerCase2 = str.toLowerCase(locale2);
                f0.o(lowerCase2, "this as java.lang.String).toLowerCase(locale)");
                if (!StringsKt__StringsKt.V2(lowerCase, lowerCase2, false, 2, (Object) null)) {
                }
            }
            if (next.isAppSelect(T1().Q(), T1().P())) {
                this.f38544s.add(next);
            } else {
                arrayList.add(next);
            }
        }
        this.f38544s.addAll(arrayList);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0117, code lost:
        if (r0 == r1.getAppList().size()) goto L_0x0056;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0054, code lost:
        if (V1() == r9.f38543r.size()) goto L_0x0056;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0061, code lost:
        r0 = ((k8.m) N0()).f48555m;
        r1 = com.tplink.apps.design.c.k.m6_automation_add_new_task_trigger_select_all;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void j2() {
        /*
            r9 = this;
            boolean r0 = r9.f38547v
            java.lang.String r1 = "viewBinding.filteredSelectIv"
            r2 = 0
            if (r0 == 0) goto L_0x0070
            t1.c r0 = r9.N0()
            k8.m r0 = (k8.m) r0
            android.widget.TextView r0 = r0.f48552j
            r0.setVisibility(r2)
            r9.N1()
            t1.c r0 = r9.N0()
            k8.m r0 = (k8.m) r0
            android.widget.ImageView r0 = r0.f48553k
            int r2 = com.tplink.apps.design.c.f.mp_svg_app_filtered_select_highlight
            r0.setImageResource(r2)
            t1.c r0 = r9.N0()
            k8.m r0 = (k8.m) r0
            android.widget.ImageView r0 = r0.f48553k
            kotlin.jvm.internal.f0.o(r0, r1)
            com.tplink.design.util.accessibility.d r0 = com.tplink.design.util.accessibility.g.g(r0)
            com.tplink.apps.feature.qos.dpi.view.DpiQosSelectAppFragment$updateBlockView$1 r1 = new com.tplink.apps.feature.qos.dpi.view.DpiQosSelectAppFragment$updateBlockView$1
            r1.<init>(r9)
            com.tplink.design.util.accessibility.d r0 = r0.r(r1)
            r0.g()
            t1.c r0 = r9.N0()
            k8.m r0 = (k8.m) r0
            android.widget.TextView r0 = r0.f48547e
            int r1 = com.tplink.apps.design.c.k.parent_control_selected
            r0.setText(r1)
            int r0 = r9.V1()
            java.util.List<com.tplink.apps.data.qos.dpi.model.SceneAppMetadata> r1 = r9.f38543r
            int r1 = r1.size()
            if (r0 != r1) goto L_0x0061
        L_0x0056:
            t1.c r0 = r9.N0()
            k8.m r0 = (k8.m) r0
            com.tplink.design.list.TPListSectionView r0 = r0.f48555m
            int r1 = com.tplink.apps.design.c.k.m6_automation_add_new_task_trigger_deselect_all
            goto L_0x006b
        L_0x0061:
            t1.c r0 = r9.N0()
            k8.m r0 = (k8.m) r0
            com.tplink.design.list.TPListSectionView r0 = r0.f48555m
            int r1 = com.tplink.apps.design.c.k.m6_automation_add_new_task_trigger_select_all
        L_0x006b:
            r0.setActionText((int) r1)
            goto L_0x011b
        L_0x0070:
            t1.c r0 = r9.N0()
            k8.m r0 = (k8.m) r0
            android.widget.TextView r0 = r0.f48552j
            r3 = 8
            r0.setVisibility(r3)
            r9.N1()
            t1.c r0 = r9.N0()
            k8.m r0 = (k8.m) r0
            android.widget.ImageView r0 = r0.f48553k
            int r3 = com.tplink.apps.design.c.f.mp_svg_app_filtered_select
            r0.setImageResource(r3)
            t1.c r0 = r9.N0()
            k8.m r0 = (k8.m) r0
            android.widget.ImageView r0 = r0.f48553k
            kotlin.jvm.internal.f0.o(r0, r1)
            com.tplink.design.util.accessibility.d r0 = com.tplink.design.util.accessibility.g.g(r0)
            com.tplink.apps.feature.qos.dpi.view.DpiQosSelectAppFragment$updateBlockView$2 r1 = new com.tplink.apps.feature.qos.dpi.view.DpiQosSelectAppFragment$updateBlockView$2
            r1.<init>(r9)
            com.tplink.design.util.accessibility.d r0 = r0.r(r1)
            r0.g()
            com.tplink.apps.feature.qos.dpi.bean.CategoryAndAppBean r0 = r9.f38540o
            r1 = 0
            java.lang.String r3 = "mCategoryAndAppBean"
            if (r0 != 0) goto L_0x00b3
            kotlin.jvm.internal.f0.S(r3)
            r0 = r1
        L_0x00b3:
            java.util.List r0 = r0.getAppList()
            int r0 = r0.size()
            r4 = 1
            if (r0 != r4) goto L_0x00d5
            android.content.Context r0 = r9.requireContext()
            int r5 = com.tplink.apps.design.c.k.parent_control_part_of_app_selected
            java.lang.Object[] r4 = new java.lang.Object[r4]
            int r6 = r9.V1()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r4[r2] = r6
            java.lang.String r0 = r0.getString(r5, r4)
            goto L_0x00f2
        L_0x00d5:
            android.content.Context r5 = r9.requireContext()
            int r6 = com.tplink.apps.design.c.k.parent_control_part_of_apps_selected
            r7 = 2
            java.lang.Object[] r7 = new java.lang.Object[r7]
            int r8 = r9.V1()
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            r7[r2] = r8
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r7[r4] = r0
            java.lang.String r0 = r5.getString(r6, r7)
        L_0x00f2:
            java.lang.String r2 = "if (appNum == 1) {\n     …          )\n            }"
            kotlin.jvm.internal.f0.o(r0, r2)
            t1.c r2 = r9.N0()
            k8.m r2 = (k8.m) r2
            android.widget.TextView r2 = r2.f48547e
            r2.setText(r0)
            int r0 = r9.V1()
            com.tplink.apps.feature.qos.dpi.bean.CategoryAndAppBean r2 = r9.f38540o
            if (r2 != 0) goto L_0x010e
            kotlin.jvm.internal.f0.S(r3)
            goto L_0x010f
        L_0x010e:
            r1 = r2
        L_0x010f:
            java.util.List r1 = r1.getAppList()
            int r1 = r1.size()
            if (r0 != r1) goto L_0x0061
            goto L_0x0056
        L_0x011b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.qos.dpi.view.DpiQosSelectAppFragment.j2():void");
    }

    private final void k2() {
        if (f2()) {
            U1().x0(V1() > 0);
            U1().y0(getString(c.k.block_list_add, String.valueOf(V1())));
        }
    }

    private final void l2() {
        this.f38543r.clear();
        CategoryAndAppBean categoryAndAppBean = null;
        if (e2()) {
            List<SceneAppMetadata> list = this.f38543r;
            CategoryAndAppBean categoryAndAppBean2 = this.f38540o;
            if (categoryAndAppBean2 == null) {
                f0.S("mCategoryAndAppBean");
            } else {
                categoryAndAppBean = categoryAndAppBean2;
            }
            list.addAll(categoryAndAppBean.getAppList());
            return;
        }
        ArrayList arrayList = new ArrayList();
        CategoryAndAppBean categoryAndAppBean3 = this.f38540o;
        if (categoryAndAppBean3 == null) {
            f0.S("mCategoryAndAppBean");
        } else {
            categoryAndAppBean = categoryAndAppBean3;
        }
        for (SceneAppMetadata next : categoryAndAppBean.getAppList()) {
            if (T1().P().contains(next.getAppId())) {
                this.f38543r.add(next);
            } else {
                arrayList.add(next);
            }
        }
        if (!this.f38547v) {
            this.f38543r.addAll(arrayList);
        }
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: K1 */
    public m q0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        S1();
        m d10 = m.d(layoutInflater, viewGroup, false);
        f0.o(d10, "inflate(inflater, container, false)");
        return d10;
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        U1().z0(Integer.valueOf(c.f.mp_svg_nav_arrow_start));
        DpiQosCreateViewModel U1 = U1();
        CategoryAndAppBean categoryAndAppBean = this.f38540o;
        if (categoryAndAppBean == null) {
            f0.S("mCategoryAndAppBean");
            categoryAndAppBean = null;
        }
        Context requireContext = requireContext();
        f0.o(requireContext, "requireContext()");
        U1.A0(categoryAndAppBean.getCategoryName(requireContext));
        U1().y0((String) null);
        SingleLiveEvent<Boolean> b02 = U1().b0();
        x viewLifecycleOwner = getViewLifecycleOwner();
        f0.o(viewLifecycleOwner, "viewLifecycleOwner");
        b02.j(viewLifecycleOwner, new c2(new DpiQosSelectAppFragment$subscribeViewModel$1(this)));
        X1();
    }
}
