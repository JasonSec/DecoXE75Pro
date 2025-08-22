package com.tplink.apps.feature.lan.ip.lanip.view;

import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import androidx.fragment.app.FragmentViewModelLazyKt;
import com.tplink.apps.design.c;
import com.tplink.apps.extensions.talkback.d;
import com.tplink.apps.feature.ip.c;
import com.tplink.apps.feature.lan.ip.lanip.adapter.c;
import com.tplink.apps.feature.lan.ip.lanip.viewmodel.LanSettingsViewModel;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.text.TPTextField;
import dagger.hilt.android.AndroidEntryPoint;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import s7.r;

@AndroidEntryPoint
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0007\u0018\u0000 -2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001.B\u0007¢\u0006\u0004\b+\u0010,J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0003H\u0002J\b\u0010\b\u001a\u00020\u0003H\u0002J$\u0010\u000f\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0014J\u0012\u0010\u0010\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0014J\u0018\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\u0013H\u0016J\u0010\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0016J\b\u0010\u0019\u001a\u00020\u0017H\u0014R\u001b\u0010\u001f\u001a\u00020\u001a8BX\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0018\u0010#\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010'\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010*\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006/"}, d2 = {"Lcom/tplink/apps/feature/lan/ip/lanip/view/LanSettingSubnetMaskFragment;", "Lcom/tplink/apps/architecture/BaseMvvmFragment;", "Ls7/r;", "Lkotlin/d1;", "y1", "C1", "D1", "z1", "A1", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "x1", "l1", "Landroid/view/Menu;", "menu", "Landroid/view/MenuInflater;", "onCreateOptionsMenu", "Landroid/view/MenuItem;", "item", "", "onOptionsItemSelected", "Q0", "Lcom/tplink/apps/feature/lan/ip/lanip/viewmodel/LanSettingsViewModel;", "o", "Lkotlin/p;", "B1", "()Lcom/tplink/apps/feature/lan/ip/lanip/viewmodel/LanSettingsViewModel;", "lanSettingsViewModel", "Lcom/tplink/apps/feature/lan/ip/lanip/adapter/c;", "p", "Lcom/tplink/apps/feature/lan/ip/lanip/adapter/c;", "adapter", "", "q", "Ljava/lang/String;", "subnetMask", "r", "Landroid/view/MenuItem;", "doneMenu", "<init>", "()V", "s", "a", "ip_release"}, k = 1, mv = {1, 7, 1})
public final class LanSettingSubnetMaskFragment extends Hilt_LanSettingSubnetMaskFragment<r> {
    @NotNull

    /* renamed from: s  reason: collision with root package name */
    public static final a f32138s = new a((u) null);
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final p f32139o = FragmentViewModelLazyKt.h(this, n0.d(LanSettingsViewModel.class), new LanSettingSubnetMaskFragment$special$$inlined$activityViewModels$default$1(this), new LanSettingSubnetMaskFragment$special$$inlined$activityViewModels$default$2((gm.a) null, this), new LanSettingSubnetMaskFragment$special$$inlined$activityViewModels$default$3(this));
    @Nullable

    /* renamed from: p  reason: collision with root package name */
    private com.tplink.apps.feature.lan.ip.lanip.adapter.c f32140p;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: q  reason: collision with root package name */
    public String f32141q;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: r  reason: collision with root package name */
    public MenuItem f32142r;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\u0006"}, d2 = {"Lcom/tplink/apps/feature/lan/ip/lanip/view/LanSettingSubnetMaskFragment$a;", "", "Lcom/tplink/apps/feature/lan/ip/lanip/view/LanSettingSubnetMaskFragment;", "a", "<init>", "()V", "ip_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final LanSettingSubnetMaskFragment a() {
            return new LanSettingSubnetMaskFragment();
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¨\u0006\u0007"}, d2 = {"com/tplink/apps/feature/lan/ip/lanip/view/LanSettingSubnetMaskFragment$b", "Lcom/tplink/apps/feature/lan/ip/lanip/adapter/c$a;", "Lkotlin/d1;", "b", "", "mask", "a", "ip_release"}, k = 1, mv = {1, 7, 1})
    public static final class b implements c.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ LanSettingSubnetMaskFragment f32143a;

        b(LanSettingSubnetMaskFragment lanSettingSubnetMaskFragment) {
            this.f32143a = lanSettingSubnetMaskFragment;
        }

        public void a(@NotNull String str) {
            f0.p(str, "mask");
            this.f32143a.f32141q = str;
            TPConstraintCardView tPConstraintCardView = LanSettingSubnetMaskFragment.v1(this.f32143a).f34951b;
            f0.o(tPConstraintCardView, "viewBinding.cvEdit");
            tPConstraintCardView.setVisibility(8);
            MenuItem t12 = this.f32143a.f32142r;
            if (t12 != null) {
                t12.setEnabled(this.f32143a.B1().s(str));
            }
        }

        public void b() {
            TPConstraintCardView tPConstraintCardView = LanSettingSubnetMaskFragment.v1(this.f32143a).f34951b;
            f0.o(tPConstraintCardView, "viewBinding.cvEdit");
            tPConstraintCardView.setVisibility(0);
            MenuItem t12 = this.f32143a.f32142r;
            if (t12 != null) {
                t12.setEnabled(this.f32143a.B1().s(LanSettingSubnetMaskFragment.v1(this.f32143a).f34953d.getText()));
            }
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\n\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/apps/feature/lan/ip/lanip/view/LanSettingSubnetMaskFragment$c", "Landroid/text/TextWatcher;", "", "p0", "", "p1", "p2", "p3", "Lkotlin/d1;", "beforeTextChanged", "onTextChanged", "Landroid/text/Editable;", "mask", "afterTextChanged", "ip_release"}, k = 1, mv = {1, 7, 1})
    public static final class c implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ LanSettingSubnetMaskFragment f32144a;

        c(LanSettingSubnetMaskFragment lanSettingSubnetMaskFragment) {
            this.f32144a = lanSettingSubnetMaskFragment;
        }

        public void afterTextChanged(@Nullable Editable editable) {
            MenuItem t12 = this.f32144a.f32142r;
            if (t12 != null) {
                t12.setEnabled(true ^ (editable == null || editable.length() == 0));
            }
            this.f32144a.f32141q = String.valueOf(editable);
        }

        public void beforeTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    private final void A1() {
        com.tplink.apps.extensions.inputmethod.a.c(requireContext(), requireView().getWindowToken());
        ((r) N0()).f34953d.clearFocus();
    }

    /* access modifiers changed from: private */
    public final LanSettingsViewModel B1() {
        return (LanSettingsViewModel) this.f32139o.getValue();
    }

    private final void C1() {
        this.f32141q = B1().H();
    }

    private final void D1() {
        ((r) N0()).f34954e.f22378b.setTitle(getString(c.e.mp_wl_lan_subnet_mask));
        setHasOptionsMenu(true);
        j1(((r) N0()).f34954e.f22378b);
        Context requireContext = requireContext();
        f0.o(requireContext, "requireContext()");
        com.tplink.apps.feature.lan.ip.lanip.adapter.c cVar = new com.tplink.apps.feature.lan.ip.lanip.adapter.c(requireContext, new b(this));
        this.f32140p = cVar;
        cVar.m(B1().H());
        TPConstraintCardView tPConstraintCardView = ((r) N0()).f34951b;
        f0.o(tPConstraintCardView, "viewBinding.cvEdit");
        tPConstraintCardView.setVisibility(B1().m() ? 0 : 8);
        ((r) N0()).f34952c.setAdapter(this.f32140p);
        if (B1().m()) {
            ((r) N0()).f34953d.setText(B1().H());
        }
        ((r) N0()).f34953d.addTextChangedListener(new c(this));
        EditText editText = ((r) N0()).f34953d.getEditText();
        if (editText != null) {
            editText.setOnFocusChangeListener(new n0(this, editText));
        }
    }

    /* access modifiers changed from: private */
    public static final void E1(LanSettingSubnetMaskFragment lanSettingSubnetMaskFragment, EditText editText, View view, boolean z10) {
        f0.p(lanSettingSubnetMaskFragment, "this$0");
        f0.p(editText, "$it");
        String text = ((r) lanSettingSubnetMaskFragment.N0()).f34953d.getText();
        if (z10) {
            editText.setSelection(text.length());
            ((r) lanSettingSubnetMaskFragment.N0()).f34953d.setError((CharSequence) null);
            return;
        }
        lanSettingSubnetMaskFragment.z1();
    }

    public static final /* synthetic */ r v1(LanSettingSubnetMaskFragment lanSettingSubnetMaskFragment) {
        return (r) lanSettingSubnetMaskFragment.N0();
    }

    private final void y1() {
        A1();
        MenuItem menuItem = this.f32142r;
        if (menuItem != null) {
            menuItem.setEnabled(B1().s(this.f32141q));
        }
        MenuItem menuItem2 = this.f32142r;
        boolean z10 = false;
        if (menuItem2 != null && menuItem2.isEnabled()) {
            z10 = true;
        }
        if (z10) {
            B1().Q(this.f32141q);
            getParentFragmentManager().r1();
        }
    }

    private final void z1() {
        TPTextField tPTextField;
        int i10;
        r rVar = (r) N0();
        String text = rVar.f34953d.getText();
        Context requireContext = requireContext();
        f0.o(requireContext, "requireContext()");
        String e10 = d.e(requireContext, text);
        if (e10 != null) {
            tPTextField = rVar.f34953d;
        } else {
            if (B1().n(text)) {
                tPTextField = rVar.f34953d;
                i10 = c.e.mp_wl_lan_setting_wan_lan_should_not_be_in_the_same_network_segment;
            } else if (B1().O(text)) {
                tPTextField = rVar.f34953d;
                i10 = c.e.mp_wl_subnetmask_single_host_error;
            } else {
                rVar.f34953d.setError((CharSequence) null);
                return;
            }
            e10 = getString(i10);
        }
        tPTextField.setError((CharSequence) e10);
        rVar.f34953d.requestFocus();
    }

    /* access modifiers changed from: protected */
    public boolean Q0() {
        return !f0.g(this.f32141q, B1().H());
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        C1();
        D1();
    }

    public void onCreateOptionsMenu(@NotNull Menu menu, @NotNull MenuInflater menuInflater) {
        f0.p(menu, "menu");
        f0.p(menuInflater, "inflater");
        super.onCreateOptionsMenu(menu, menuInflater);
        menuInflater.inflate(c.i.mp_menu_done, menu);
        MenuItem findItem = menu.findItem(c.g.common_done);
        this.f32142r = findItem;
        if (findItem != null) {
            findItem.setEnabled(false);
        }
    }

    public boolean onOptionsItemSelected(@NotNull MenuItem menuItem) {
        f0.p(menuItem, "item");
        if (menuItem.getItemId() != c.g.common_done) {
            return true;
        }
        y1();
        return true;
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: x1 */
    public r q0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        r c10 = r.c(layoutInflater);
        f0.o(c10, "inflate(inflater)");
        return c10;
    }
}
