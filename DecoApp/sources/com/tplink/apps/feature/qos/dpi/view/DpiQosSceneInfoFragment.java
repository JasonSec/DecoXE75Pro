package com.tplink.apps.feature.qos.dpi.view;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.qos.dpi.adapter.DpiSceneIconAdapter;
import com.tplink.apps.feature.qos.dpi.adapter.t;
import com.tplink.apps.feature.qos.dpi.c;
import com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosAppViewModel;
import com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosCreateViewModel;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPListSectionView;
import com.tplink.design.text.TPTextField;
import com.tplink.design.util.accessibility.g;
import gm.l;
import k8.k;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b \u0010!J\b\u0010\u0004\u001a\u00020\u0003H\u0002J$\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014J\u0012\u0010\f\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014R\u001b\u0010\u0012\u001a\u00020\r8BX\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0017\u001a\u00020\u00138BX\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u001b\u001a\u00020\u00188\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001f\u001a\u00020\u001c8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006\""}, d2 = {"Lcom/tplink/apps/feature/qos/dpi/view/DpiQosSceneInfoFragment;", "Lcom/tplink/apps/feature/qos/dpi/view/DpiQosBaseFragment;", "Lk8/k;", "Lkotlin/d1;", "J1", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "G1", "l1", "Lcom/tplink/apps/feature/qos/dpi/viewmodel/DpiQosCreateViewModel;", "o", "Lkotlin/p;", "I1", "()Lcom/tplink/apps/feature/qos/dpi/viewmodel/DpiQosCreateViewModel;", "mCreateViewModel", "Lcom/tplink/apps/feature/qos/dpi/viewmodel/DpiQosAppViewModel;", "p", "H1", "()Lcom/tplink/apps/feature/qos/dpi/viewmodel/DpiQosAppViewModel;", "mAppViewModel", "Lcom/tplink/apps/feature/qos/dpi/adapter/DpiSceneIconAdapter;", "q", "Lcom/tplink/apps/feature/qos/dpi/adapter/DpiSceneIconAdapter;", "mIconAdapter", "", "r", "Z", "isModify", "<init>", "()V", "dpi_release"}, k = 1, mv = {1, 7, 1})
public final class DpiQosSceneInfoFragment extends DpiQosBaseFragment<k> {
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final p f38507o = r.a(new DpiQosSceneInfoFragment$mCreateViewModel$2(this));
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    private final p f38508p = FragmentViewModelLazyKt.h(this, n0.d(DpiQosAppViewModel.class), new DpiQosSceneInfoFragment$special$$inlined$activityViewModels$default$1(this), new DpiQosSceneInfoFragment$special$$inlined$activityViewModels$default$2((gm.a) null, this), new DpiQosSceneInfoFragment$special$$inlined$activityViewModels$default$3(this));
    /* access modifiers changed from: private */

    /* renamed from: q  reason: collision with root package name */
    public DpiSceneIconAdapter f38509q;
    /* access modifiers changed from: private */

    /* renamed from: r  reason: collision with root package name */
    public boolean f38510r;

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/apps/feature/qos/dpi/view/DpiQosSceneInfoFragment$a", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lkotlin/d1;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "dpi_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ DpiQosSceneInfoFragment f38511a;

        a(DpiQosSceneInfoFragment dpiQosSceneInfoFragment) {
            this.f38511a = dpiQosSceneInfoFragment;
        }

        public void afterTextChanged(@Nullable Editable editable) {
            this.f38511a.I1().x0(!(editable == null || editable.length() == 0));
        }

        public void beforeTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    public static final /* synthetic */ k E1(DpiQosSceneInfoFragment dpiQosSceneInfoFragment) {
        return (k) dpiQosSceneInfoFragment.N0();
    }

    /* access modifiers changed from: private */
    public final DpiQosAppViewModel H1() {
        return (DpiQosAppViewModel) this.f38508p.getValue();
    }

    /* access modifiers changed from: private */
    public final DpiQosCreateViewModel I1() {
        return (DpiQosCreateViewModel) this.f38507o.getValue();
    }

    private final void J1() {
        ((k) N0()).f48526h.addTextChangedListener(new a(this));
        EditText editText = ((k) N0()).f48526h.getEditText();
        if (editText != null) {
            editText.setOnEditorActionListener(new v1(this));
        }
        RecyclerView recyclerView = ((k) N0()).f48524f;
        DpiSceneIconAdapter dpiSceneIconAdapter = this.f38509q;
        if (dpiSceneIconAdapter == null) {
            f0.S("mIconAdapter");
            dpiSceneIconAdapter = null;
        }
        recyclerView.setAdapter(dpiSceneIconAdapter);
        ((k) N0()).f48524f.setItemAnimator((RecyclerView.ItemAnimator) null);
        ((k) N0()).f48522d.getTitle().setText(getString(c.g.qos_select_app_count, Integer.valueOf(H1().R())));
        ((k) N0()).f48521c.setLayoutManager(new GridLayoutManager(getContext(), 6));
        ((k) N0()).f48521c.setAdapter(new t(H1().S()));
    }

    /* access modifiers changed from: private */
    public static final boolean K1(DpiQosSceneInfoFragment dpiQosSceneInfoFragment, TextView textView, int i10, KeyEvent keyEvent) {
        f0.p(dpiQosSceneInfoFragment, "this$0");
        if (6 != i10) {
            return false;
        }
        DpiQosCreateViewModel I1 = dpiQosSceneInfoFragment.I1();
        TPTextField tPTextField = ((k) dpiQosSceneInfoFragment.N0()).f48526h;
        f0.o(tPTextField, "viewBinding.sceneNameInput");
        I1.o0(tPTextField);
        return false;
    }

    /* access modifiers changed from: private */
    public static final void y1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: G1 */
    public k q0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        k d10 = k.d(layoutInflater, viewGroup, false);
        f0.o(d10, "inflate(inflater, container, false)");
        return d10;
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        I1().z0(Integer.valueOf(c.f.mp_svg_nav_arrow_start));
        I1().A0(getString(c.g.qos_scene_information));
        I1().y0(getString(c.k.common_done));
        I1().x0(false);
        if (this.f38510r) {
            I1().w0();
        }
        DpiSceneIconAdapter dpiSceneIconAdapter = new DpiSceneIconAdapter("game", false, 2, (u) null);
        this.f38509q = dpiSceneIconAdapter;
        dpiSceneIconAdapter.setHasStableIds(true);
        I1().b0().j(this, new u1(new DpiQosSceneInfoFragment$subscribeViewModel$1(this)));
        J1();
        TPListSectionView tPListSectionView = ((k) N0()).f48525g;
        f0.o(tPListSectionView, "viewBinding.sceneIconSubtitle");
        g.g(tPListSectionView).t();
        TPListSectionView tPListSectionView2 = ((k) N0()).f48522d;
        f0.o(tPListSectionView2, "viewBinding.appSubtitle");
        g.g(tPListSectionView2).t();
        TPConstraintCardView tPConstraintCardView = ((k) N0()).f48520b;
        f0.o(tPConstraintCardView, "viewBinding.appCard");
        g.g(tPConstraintCardView).r(new DpiQosSceneInfoFragment$subscribeViewModel$2(this));
    }
}
