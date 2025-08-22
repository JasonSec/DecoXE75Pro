package com.tplink.apps.feature.lan.ip.lanip.view;

import android.content.Context;
import android.content.DialogInterface;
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
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.x;
import com.tplink.apps.design.c;
import com.tplink.apps.extensions.livedata.SingleLiveEvent;
import com.tplink.apps.extensions.livedata.SingleLiveEvent2;
import com.tplink.apps.extensions.talkback.d;
import com.tplink.apps.feature.ip.c;
import com.tplink.apps.feature.lan.ip.lanip.viewmodel.LanSettingsViewModel;
import com.tplink.design.indicator.TPLoadingIndicator;
import com.tplink.design.snackbar.TPSnackBar;
import com.tplink.design.text.TPTextField;
import dagger.hilt.android.AndroidEntryPoint;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;
import s7.k;
import sb.c;

@AndroidEntryPoint
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000 .2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001/B\u0007¢\u0006\u0004\b,\u0010-J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0003H\u0002J\b\u0010\b\u001a\u00020\u0003H\u0002J\b\u0010\t\u001a\u00020\u0003H\u0002J\b\u0010\n\u001a\u00020\u0003H\u0002J\b\u0010\u000b\u001a\u00020\u0003H\u0002J\b\u0010\f\u001a\u00020\u0003H\u0002J\b\u0010\r\u001a\u00020\u0003H\u0002J\f\u0010\u000f\u001a\u00020\u0003*\u00020\u000eH\u0002J\f\u0010\u0010\u001a\u00020\u0003*\u00020\u000eH\u0002J\b\u0010\u0011\u001a\u00020\u0003H\u0002J$\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0014J\u0012\u0010\u0019\u001a\u00020\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0014J\b\u0010\u001a\u001a\u00020\u0003H\u0014J\u0018\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0013\u001a\u00020\u001dH\u0016J\u0010\u0010!\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\u000eH\u0016J\b\u0010\"\u001a\u00020 H\u0014R\u001b\u0010(\u001a\u00020#8BX\u0002¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0018\u0010+\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b)\u0010*¨\u00060"}, d2 = {"Lcom/tplink/apps/feature/lan/ip/lanip/view/LanSettingsFragment;", "Lcom/tplink/apps/architecture/BaseMvvmFragment;", "Ls7/k;", "Lkotlin/d1;", "c2", "Y1", "Z1", "R1", "X1", "h2", "T1", "O1", "P1", "M1", "Landroid/view/MenuItem;", "a2", "b2", "Q1", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "L1", "l1", "g1", "Landroid/view/Menu;", "menu", "Landroid/view/MenuInflater;", "onCreateOptionsMenu", "item", "", "onOptionsItemSelected", "Q0", "Lcom/tplink/apps/feature/lan/ip/lanip/viewmodel/LanSettingsViewModel;", "o", "Lkotlin/p;", "S1", "()Lcom/tplink/apps/feature/lan/ip/lanip/viewmodel/LanSettingsViewModel;", "lanSettingsViewModel", "p", "Landroid/view/MenuItem;", "saveMenu", "<init>", "()V", "q", "a", "ip_release"}, k = 1, mv = {1, 7, 1})
public final class LanSettingsFragment extends Hilt_LanSettingsFragment<k> {
    @NotNull

    /* renamed from: q  reason: collision with root package name */
    public static final a f32161q = new a((u) null);

    /* renamed from: r  reason: collision with root package name */
    private static final long f32162r = 2000;

    /* renamed from: s  reason: collision with root package name */
    private static c f32163s;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final p f32164o = FragmentViewModelLazyKt.h(this, n0.d(LanSettingsViewModel.class), new LanSettingsFragment$special$$inlined$activityViewModels$default$1(this), new LanSettingsFragment$special$$inlined$activityViewModels$default$2((gm.a) null, this), new LanSettingsFragment$special$$inlined$activityViewModels$default$3(this));
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: p  reason: collision with root package name */
    public MenuItem f32165p;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\u0005\u001a\u00020\u00048\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/tplink/apps/feature/lan/ip/lanip/view/LanSettingsFragment$a;", "", "Lcom/tplink/apps/feature/lan/ip/lanip/view/LanSettingsFragment;", "a", "", "DELAY_MILLIS", "J", "<init>", "()V", "ip_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final LanSettingsFragment a() {
            return new LanSettingsFragment();
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\n\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/apps/feature/lan/ip/lanip/view/LanSettingsFragment$b", "Landroid/text/TextWatcher;", "", "p0", "", "p1", "p2", "p3", "Lkotlin/d1;", "beforeTextChanged", "onTextChanged", "Landroid/text/Editable;", "ip", "afterTextChanged", "ip_release"}, k = 1, mv = {1, 7, 1})
    public static final class b implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ LanSettingsFragment f32166a;

        b(LanSettingsFragment lanSettingsFragment) {
            this.f32166a = lanSettingsFragment;
        }

        public void afterTextChanged(@Nullable Editable editable) {
            this.f32166a.S1().R(LanSettingsFragment.F1(this.f32166a).f34920h.getText());
            this.f32166a.P1();
        }

        public void beforeTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    public static final /* synthetic */ k F1(LanSettingsFragment lanSettingsFragment) {
        return (k) lanSettingsFragment.N0();
    }

    private final void M1() {
        Q1();
        MenuItem menuItem = this.f32165p;
        boolean z10 = false;
        if (menuItem != null && menuItem.isEnabled()) {
            z10 = true;
        }
        if (z10) {
            new x2.b(requireContext()).n(getString(c.e.mp_wl_reboot_network_note)).B(c.k.common_continue, new c1(this)).r(c.k.common_cancel, (DialogInterface.OnClickListener) null).O();
        }
    }

    /* access modifiers changed from: private */
    public static final void N1(LanSettingsFragment lanSettingsFragment, DialogInterface dialogInterface, int i10) {
        f0.p(lanSettingsFragment, "this$0");
        lanSettingsFragment.S1().S();
    }

    /* access modifiers changed from: private */
    public final void O1() {
        TPTextField tPTextField;
        String text = ((k) N0()).f34920h.getText();
        Context requireContext = requireContext();
        f0.o(requireContext, "requireContext()");
        String c10 = d.c(requireContext, text);
        if (c10 != null) {
            tPTextField = ((k) N0()).f34920h;
        } else if (S1().n(text)) {
            tPTextField = ((k) N0()).f34920h;
            c10 = getString(c.e.mp_wl_lan_setting_wan_lan_should_not_be_in_the_same_network_segment);
        } else {
            ((k) N0()).f34920h.setError((CharSequence) null);
            return;
        }
        tPTextField.setError((CharSequence) c10);
        ((k) N0()).f34920h.requestFocus();
    }

    /* access modifiers changed from: private */
    public final void P1() {
        MenuItem menuItem = this.f32165p;
        if (menuItem != null) {
            menuItem.setEnabled(S1().r());
        }
    }

    private final void Q1() {
        EditText editText = ((k) N0()).f34920h.getEditText();
        if (editText != null) {
            FragmentActivity requireActivity = requireActivity();
            f0.o(requireActivity, "requireActivity()");
            com.tplink.apps.extensions.inputmethod.a.d(requireActivity, editText);
        }
        ((k) N0()).f34920h.clearFocus();
    }

    /* access modifiers changed from: private */
    public final void R1() {
        requireActivity().finish();
    }

    /* access modifiers changed from: private */
    public final LanSettingsViewModel S1() {
        return (LanSettingsViewModel) this.f32164o.getValue();
    }

    private final void T1() {
        ((k) N0()).f34921i.f22378b.setTitle(getString(c.e.mp_wl_lan_settings));
        setHasOptionsMenu(true);
        k kVar = (k) N0();
        kVar.f34918f.setOnClickListener(new d1(this));
        kVar.f34916d.setOnClickListener(new e1(this));
        kVar.f34920h.setEnabled(!S1().N());
        kVar.f34918f.setEnabled(!S1().N());
        kVar.f34918f.getEndIcon().setVisibility(true ^ S1().N() ? 0 : 8);
        EditText editText = kVar.f34920h.getEditText();
        if (editText != null) {
            editText.setOnFocusChangeListener(new f1(kVar, this));
        }
        kVar.f34920h.addTextChangedListener(new b(this));
    }

    /* access modifiers changed from: private */
    public static final void U1(LanSettingsFragment lanSettingsFragment, View view) {
        if (f32163s == null) {
            f32163s = new sb.c();
        }
        if (!f32163s.b(sb.d.b("com/tplink/apps/feature/lan/ip/lanip/view/LanSettingsFragment", "initView$lambda$8$lambda$5", new Object[]{view}))) {
            f0.p(lanSettingsFragment, "this$0");
            lanSettingsFragment.S1().u().n(LanSettingsViewModel.f32286v);
        }
    }

    /* access modifiers changed from: private */
    public static final void V1(LanSettingsFragment lanSettingsFragment, View view) {
        if (f32163s == null) {
            f32163s = new sb.c();
        }
        if (!f32163s.b(sb.d.b("com/tplink/apps/feature/lan/ip/lanip/view/LanSettingsFragment", "initView$lambda$8$lambda$6", new Object[]{view}))) {
            f0.p(lanSettingsFragment, "this$0");
            lanSettingsFragment.S1().u().n(LanSettingsViewModel.f32284t);
        }
    }

    /* access modifiers changed from: private */
    public static final void W1(k kVar, LanSettingsFragment lanSettingsFragment, View view, boolean z10) {
        f0.p(kVar, "$this_apply");
        f0.p(lanSettingsFragment, "this$0");
        String text = kVar.f34920h.getText();
        if (z10) {
            EditText editText = kVar.f34920h.getEditText();
            if (editText != null) {
                editText.setSelection(text.length());
            }
            kVar.f34920h.setError((CharSequence) null);
            return;
        }
        lanSettingsFragment.O1();
    }

    /* access modifiers changed from: private */
    public final void X1() {
        TPLoadingIndicator tPLoadingIndicator = ((k) N0()).f34919g;
        f0.o(tPLoadingIndicator, "viewBinding.loadingIndicator");
        tPLoadingIndicator.setVisibility(8);
        Group group = ((k) N0()).f34915c;
        f0.o(group, "viewBinding.groupMain");
        group.setVisibility(0);
        h2();
    }

    /* access modifiers changed from: private */
    public final void Y1() {
        TPSnackBar.Companion companion = TPSnackBar.f46707y;
        ConstraintLayout b10 = ((k) N0()).getRoot();
        f0.o(b10, "viewBinding.root");
        String string = getString(c.k.common_failed);
        f0.o(string, "getString(com.tplink.app…n.R.string.common_failed)");
        companion.b(b10, string, LanSettingsFragment$showFail$1.f32167a);
        J0().postDelayed(new b1(this), f32162r);
    }

    /* access modifiers changed from: private */
    public final void Z1() {
        TPSnackBar.Companion companion = TPSnackBar.f46707y;
        ConstraintLayout b10 = ((k) N0()).getRoot();
        f0.o(b10, "viewBinding.root");
        String string = getString(c.k.save_fail_note, getString(c.e.mp_wl_lan_settings));
        f0.o(string, "getString(com.tplink.app…ring.mp_wl_lan_settings))");
        companion.b(b10, string, LanSettingsFragment$showSaveFail$1.f32168a);
    }

    /* access modifiers changed from: private */
    public final void a2(MenuItem menuItem) {
        MenuItem menuItem2 = this.f32165p;
        if (menuItem2 != null) {
            menuItem2.setActionView(b.k.tpds_menu_action_view_toolbar_loading);
        }
    }

    /* access modifiers changed from: private */
    public final void b2(MenuItem menuItem) {
        MenuItem menuItem2 = this.f32165p;
        if (menuItem2 != null) {
            menuItem2.setActionView((View) null);
        }
    }

    private final void c2() {
        S1().z().j(getViewLifecycleOwner(), new g1(new LanSettingsFragment$subscribeToViewModel$1(this)));
        S1().y().j(getViewLifecycleOwner(), new h1(new LanSettingsFragment$subscribeToViewModel$2(this)));
        SingleLiveEvent2<Boolean> F = S1().F();
        x viewLifecycleOwner = getViewLifecycleOwner();
        f0.o(viewLifecycleOwner, "viewLifecycleOwner");
        F.j(viewLifecycleOwner, new i1(new LanSettingsFragment$subscribeToViewModel$3(this)));
        SingleLiveEvent<Integer> v10 = S1().v();
        x viewLifecycleOwner2 = getViewLifecycleOwner();
        f0.o(viewLifecycleOwner2, "viewLifecycleOwner");
        v10.j(viewLifecycleOwner2, new j1(new LanSettingsFragment$subscribeToViewModel$4(this)));
    }

    /* access modifiers changed from: private */
    public static final void d2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void e2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void f2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void g2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final void h2() {
        k kVar = (k) N0();
        kVar.f34917e.setContentText(S1().B());
        kVar.f34920h.setText(S1().x());
        kVar.f34918f.setContentText(S1().H());
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: L1 */
    public k q0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        k c10 = k.c(layoutInflater);
        f0.o(c10, "inflate(inflater)");
        return c10;
    }

    /* access modifiers changed from: protected */
    public boolean Q0() {
        MenuItem menuItem = this.f32165p;
        return menuItem != null && menuItem.isEnabled();
    }

    /* access modifiers changed from: protected */
    public void g1() {
        super.g1();
        j1(((k) N0()).f34921i.f22378b);
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        T1();
        c2();
    }

    public void onCreateOptionsMenu(@NotNull Menu menu, @NotNull MenuInflater menuInflater) {
        f0.p(menu, "menu");
        f0.p(menuInflater, "inflater");
        super.onCreateOptionsMenu(menu, menuInflater);
        menuInflater.inflate(c.i.mp_menu_save, menu);
        MenuItem findItem = menu.findItem(c.g.common_save);
        this.f32165p = findItem;
        if (findItem != null) {
            findItem.setVisible(!S1().N());
        }
        P1();
    }

    public boolean onOptionsItemSelected(@NotNull MenuItem menuItem) {
        f0.p(menuItem, "item");
        if (menuItem.getItemId() != c.g.common_save) {
            return true;
        }
        M1();
        return true;
    }
}
