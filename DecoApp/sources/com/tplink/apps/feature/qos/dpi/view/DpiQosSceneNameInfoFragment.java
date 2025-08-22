package com.tplink.apps.feature.qos.dpi.view;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.navigation.fragment.f;
import com.tplink.apps.data.qos.dpi.model.c;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.qos.dpi.c;
import com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosModifyViewModel;
import k8.r;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u0000 %2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001&B\u0007¢\u0006\u0004\b#\u0010$J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\u0012\u0010\b\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016J$\u0010\r\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014J\u0012\u0010\u000e\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014J\u0018\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u0011H\u0016J\u0010\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0016J\b\u0010\u0017\u001a\u00020\u0015H\u0014J\b\u0010\u0018\u001a\u00020\u0003H\u0014R\u001b\u0010\u001e\u001a\u00020\u00198BX\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0018\u0010\"\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b \u0010!¨\u0006'"}, d2 = {"Lcom/tplink/apps/feature/qos/dpi/view/DpiQosSceneNameInfoFragment;", "Lcom/tplink/apps/feature/qos/dpi/view/DpiQosBaseFragment;", "Lk8/r;", "Lkotlin/d1;", "A1", "C1", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "z1", "l1", "Landroid/view/Menu;", "menu", "Landroid/view/MenuInflater;", "onCreateOptionsMenu", "Landroid/view/MenuItem;", "item", "", "onOptionsItemSelected", "Q0", "f1", "Lcom/tplink/apps/feature/qos/dpi/viewmodel/DpiQosModifyViewModel;", "o", "Lkotlin/p;", "B1", "()Lcom/tplink/apps/feature/qos/dpi/viewmodel/DpiQosModifyViewModel;", "mModifyViewModel", "", "p", "Ljava/lang/String;", "mSceneName", "<init>", "()V", "q", "a", "dpi_release"}, k = 1, mv = {1, 7, 1})
public final class DpiQosSceneNameInfoFragment extends DpiQosBaseFragment<r> {
    @NotNull

    /* renamed from: q  reason: collision with root package name */
    public static final a f38512q = new a((u) null);
    @NotNull

    /* renamed from: r  reason: collision with root package name */
    public static final String f38513r = "tag_scene_name";
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final p f38514o = FragmentViewModelLazyKt.h(this, n0.d(DpiQosModifyViewModel.class), new DpiQosSceneNameInfoFragment$special$$inlined$activityViewModels$default$1(this), new DpiQosSceneNameInfoFragment$special$$inlined$activityViewModels$default$2((gm.a) null, this), new DpiQosSceneNameInfoFragment$special$$inlined$activityViewModels$default$3(this));
    @Nullable

    /* renamed from: p  reason: collision with root package name */
    private String f38515p;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/tplink/apps/feature/qos/dpi/view/DpiQosSceneNameInfoFragment$a;", "", "", "TAG_SCENE_NAME", "Ljava/lang/String;", "<init>", "()V", "dpi_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/apps/feature/qos/dpi/view/DpiQosSceneNameInfoFragment$b", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lkotlin/d1;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "dpi_release"}, k = 1, mv = {1, 7, 1})
    public static final class b implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ DpiQosSceneNameInfoFragment f38516a;

        b(DpiQosSceneNameInfoFragment dpiQosSceneNameInfoFragment) {
            this.f38516a = dpiQosSceneNameInfoFragment;
        }

        public void afterTextChanged(@Nullable Editable editable) {
            MenuItem s12 = this.f38516a.s1();
            if (s12 != null) {
                boolean z10 = false;
                if (!(editable == null || editable.length() == 0) && this.f38516a.Q0()) {
                    z10 = true;
                }
                s12.setEnabled(z10);
            }
        }

        public void beforeTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    private final void A1() {
        this.f38515p = requireArguments().getString(f38513r);
    }

    private final DpiQosModifyViewModel B1() {
        return (DpiQosModifyViewModel) this.f38514o.getValue();
    }

    private final void C1() {
        String name;
        c w10 = B1().w();
        if (!(w10 == null || (name = w10.getName()) == null)) {
            this.f38515p = name;
        }
        ((r) N0()).f48588b.setText(this.f38515p);
        ((r) N0()).f48588b.addTextChangedListener(new b(this));
        com.tplink.libtputility.platform.a.v(requireActivity());
    }

    /* access modifiers changed from: protected */
    public boolean Q0() {
        return !f0.g(((r) N0()).f48588b.getText(), this.f38515p);
    }

    /* access modifiers changed from: protected */
    public void f1() {
        com.tplink.libtputility.platform.a.m(requireActivity());
        super.f1();
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        super.l1(bundle);
        A1();
        C1();
    }

    public void onCreate(@Nullable Bundle bundle) {
        setHasOptionsMenu(true);
        super.onCreate(bundle);
    }

    public void onCreateOptionsMenu(@NotNull Menu menu, @NotNull MenuInflater menuInflater) {
        f0.p(menu, "menu");
        f0.p(menuInflater, "inflater");
        menuInflater.inflate(c.i.mp_menu_done, menu);
        v1(menu.findItem(c.g.common_done));
        MenuItem s12 = s1();
        if (s12 != null) {
            s12.setEnabled(false);
        }
        super.onCreateOptionsMenu(menu, menuInflater);
    }

    public boolean onOptionsItemSelected(@NotNull MenuItem menuItem) {
        f0.p(menuItem, "item");
        if (menuItem.getItemId() == c.g.common_done) {
            com.tplink.apps.data.qos.dpi.model.c w10 = B1().w();
            if (w10 != null) {
                w10.I(((r) N0()).f48588b.getText());
            }
            f.a(this).s0();
        }
        return super.onOptionsItemSelected(menuItem);
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: z1 */
    public r q0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        r d10 = r.d(layoutInflater, viewGroup, false);
        f0.o(d10, "inflate(inflater, container, false)");
        d10.f48589c.f22378b.setTitle(c.g.qos_scene_name);
        j1(d10.f48589c.f22378b);
        return d10;
    }
}
