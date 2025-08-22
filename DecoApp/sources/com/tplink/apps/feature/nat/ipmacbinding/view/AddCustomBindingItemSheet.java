package com.tplink.apps.feature.nat.ipmacbinding.view;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import com.tplink.apps.data.nat.ipmacbinding.model.IpMacBindingItem;
import com.tplink.apps.design.c;
import com.tplink.apps.extensions.talkback.d;
import com.tplink.apps.feature.nat.c;
import com.tplink.apps.feature.nat.ipmacbinding.viewmodel.IpMacBindingViewModel;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.snackbar.TPSnackBar;
import com.tplink.design.text.TPTextField;
import com.tplink.design.topbar.TPTopBar;
import dagger.hilt.android.AndroidEntryPoint;
import gm.l;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import y7.x;

@AndroidEntryPoint
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 !2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\"B\u0007¢\u0006\u0004\b\u001f\u0010 J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u0018\u0010\t\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002J\u0018\u0010\n\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002J\b\u0010\u000b\u001a\u00020\u0003H\u0002J\u0019\u0010\r\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\b\u0010\u000f\u001a\u00020\u0003H\u0002J\b\u0010\u0010\u001a\u00020\u0007H\u0002J\b\u0010\u0011\u001a\u00020\u0007H\u0002J\u001a\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0014J\u0012\u0010\u0017\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0014J\u0012\u0010\u0018\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0014R\u001b\u0010\u001e\u001a\u00020\u00198BX\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006#"}, d2 = {"Lcom/tplink/apps/feature/nat/ipmacbinding/view/AddCustomBindingItemSheet;", "Lcom/tplink/apps/architecture/BaseMvvmModalSheet;", "Ly7/x;", "Lkotlin/d1;", "G3", "Lcom/tplink/design/text/TPTextField;", "textField", "", "isMac", "L3", "J3", "M3", "result", "F3", "(Ljava/lang/Boolean;)V", "C3", "I3", "H3", "Landroid/view/View;", "container", "Landroid/os/Bundle;", "savedInstanceState", "B3", "L2", "q3", "Lcom/tplink/apps/feature/nat/ipmacbinding/viewmodel/IpMacBindingViewModel;", "x2", "Lkotlin/p;", "E3", "()Lcom/tplink/apps/feature/nat/ipmacbinding/viewmodel/IpMacBindingViewModel;", "viewModel", "<init>", "()V", "y2", "a", "nat_release"}, k = 1, mv = {1, 7, 1})
public final class AddCustomBindingItemSheet extends Hilt_AddCustomBindingItemSheet<x> {
    @NotNull

    /* renamed from: y2  reason: collision with root package name */
    public static final a f32599y2 = new a((u) null);
    @NotNull

    /* renamed from: x2  reason: collision with root package name */
    private final p f32600x2 = FragmentViewModelLazyKt.h(this, n0.d(IpMacBindingViewModel.class), new AddCustomBindingItemSheet$special$$inlined$activityViewModels$default$1(this), new AddCustomBindingItemSheet$special$$inlined$activityViewModels$default$2((gm.a) null, this), new AddCustomBindingItemSheet$special$$inlined$activityViewModels$default$3(this));

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\u0006"}, d2 = {"Lcom/tplink/apps/feature/nat/ipmacbinding/view/AddCustomBindingItemSheet$a;", "", "Lcom/tplink/apps/feature/nat/ipmacbinding/view/AddCustomBindingItemSheet;", "a", "<init>", "()V", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final AddCustomBindingItemSheet a() {
            return new AddCustomBindingItemSheet();
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/apps/feature/nat/ipmacbinding/view/AddCustomBindingItemSheet$b", "Lcom/tplink/apps/extensions/inputmethod/b;", "Landroid/text/Editable;", "s", "Lkotlin/d1;", "afterTextChanged", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class b extends com.tplink.apps.extensions.inputmethod.b {

        /* renamed from: k  reason: collision with root package name */
        final /* synthetic */ AddCustomBindingItemSheet f32601k;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(EditText editText, AddCustomBindingItemSheet addCustomBindingItemSheet) {
            super(editText);
            this.f32601k = addCustomBindingItemSheet;
            f0.o(editText, "it");
        }

        public void afterTextChanged(@NotNull Editable editable) {
            f0.p(editable, "s");
            super.afterTextChanged(editable);
            this.f32601k.C3();
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/apps/feature/nat/ipmacbinding/view/AddCustomBindingItemSheet$c", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lkotlin/d1;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class c implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ AddCustomBindingItemSheet f32602a;

        c(AddCustomBindingItemSheet addCustomBindingItemSheet) {
            this.f32602a = addCustomBindingItemSheet;
        }

        public void afterTextChanged(@Nullable Editable editable) {
            this.f32602a.C3();
        }

        public void beforeTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    /* access modifiers changed from: private */
    public final void C3() {
        h2(Boolean.valueOf(I3() && H3()));
    }

    /* access modifiers changed from: private */
    public static final void D3(AddCustomBindingItemSheet addCustomBindingItemSheet, TPModalBottomSheet tPModalBottomSheet) {
        View currentFocus;
        f0.p(addCustomBindingItemSheet, "this$0");
        f0.p(tPModalBottomSheet, "it");
        FragmentActivity requireActivity = addCustomBindingItemSheet.requireActivity();
        Dialog dialog = addCustomBindingItemSheet.getDialog();
        Dialog dialog2 = addCustomBindingItemSheet.getDialog();
        com.tplink.apps.extensions.inputmethod.a.a(requireActivity, dialog, dialog2 != null ? dialog2.getCurrentFocus() : null);
        Dialog dialog3 = addCustomBindingItemSheet.getDialog();
        if (!(dialog3 == null || (currentFocus = dialog3.getCurrentFocus()) == null)) {
            currentFocus.clearFocus();
        }
        if (!IpMacBindingViewModel.S(addCustomBindingItemSheet.E3(), ((x) addCustomBindingItemSheet.Y2()).f35485d.getText(), ((x) addCustomBindingItemSheet.Y2()).f35486e.getText(), (String) null, 4, (Object) null)) {
            addCustomBindingItemSheet.h2(Boolean.FALSE);
            return;
        }
        TPTopBar W0 = addCustomBindingItemSheet.W0();
        if (W0 != null) {
            W0.setEndOptionLoadingIndicatorVisible(true);
        }
        IpMacBindingViewModel E3 = addCustomBindingItemSheet.E3();
        String text = ((x) addCustomBindingItemSheet.Y2()).f35485d.getText();
        String upperCase = ((x) addCustomBindingItemSheet.Y2()).f35486e.getText().toUpperCase(Locale.ROOT);
        f0.o(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
        E3.v(CollectionsKt__CollectionsKt.s(new IpMacBindingItem(Boolean.TRUE, text, upperCase, (String) null, "other", 8, (u) null)));
    }

    private final IpMacBindingViewModel E3() {
        return (IpMacBindingViewModel) this.f32600x2.getValue();
    }

    /* access modifiers changed from: private */
    public final void F3(Boolean bool) {
        if (bool == null) {
            TPTopBar W0 = W0();
            if (W0 != null) {
                W0.setEndOptionLoadingIndicatorVisible(true);
            }
        } else if (f0.g(bool, Boolean.TRUE)) {
            TPTopBar W02 = W0();
            if (W02 != null) {
                W02.setEndOptionLoadingIndicatorVisible(false);
            }
            dismiss();
        } else {
            TPTopBar W03 = W0();
            if (W03 != null) {
                W03.setEndOptionLoadingIndicatorVisible(false);
            }
            TPSnackBar.Companion companion = TPSnackBar.f46707y;
            String string = getString(c.k.common_failed);
            f0.o(string, "getString(com.tplink.app…n.R.string.common_failed)");
            ConstraintLayout b10 = ((x) Y2()).getRoot();
            f0.o(b10, "viewBinding.root");
            companion.h(string, b10);
        }
    }

    private final void G3() {
        TPTextField tPTextField = ((x) Y2()).f35485d;
        f0.o(tPTextField, "viewBinding.ipTf");
        L3(tPTextField, false);
        TPTextField tPTextField2 = ((x) Y2()).f35485d;
        f0.o(tPTextField2, "viewBinding.ipTf");
        J3(tPTextField2, false);
        TPTextField tPTextField3 = ((x) Y2()).f35486e;
        f0.o(tPTextField3, "viewBinding.macTf");
        L3(tPTextField3, true);
        TPTextField tPTextField4 = ((x) Y2()).f35486e;
        f0.o(tPTextField4, "viewBinding.macTf");
        J3(tPTextField4, true);
    }

    private final boolean H3() {
        return ((x) Y2()).f35486e.getError() == null && ((x) Y2()).f35485d.getError() == null;
    }

    private final boolean I3() {
        if (((x) Y2()).f35486e.getText().length() > 0) {
            TPTextField tPTextField = ((x) Y2()).f35485d;
            f0.o(tPTextField, "viewBinding.ipTf");
            if (tPTextField.getChildCount() != 0) {
                return true;
            }
        }
        return false;
    }

    private final void J3(TPTextField tPTextField, boolean z10) {
        EditText editText = tPTextField.getEditText();
        if (editText != null) {
            editText.setOnFocusChangeListener(new f(this, tPTextField, z10));
        }
    }

    /* access modifiers changed from: private */
    public static final void K3(AddCustomBindingItemSheet addCustomBindingItemSheet, TPTextField tPTextField, boolean z10, View view, boolean z11) {
        String string;
        f0.p(addCustomBindingItemSheet, "this$0");
        f0.p(tPTextField, "$textField");
        if (z11) {
            InputMethodManager inputMethodManager = (InputMethodManager) addCustomBindingItemSheet.requireActivity().getSystemService("input_method");
            if (inputMethodManager != null) {
                inputMethodManager.showSoftInput(view, 1);
            }
        } else {
            if (z10) {
                String text = tPTextField.getText();
                Context requireContext = addCustomBindingItemSheet.requireContext();
                f0.o(requireContext, "requireContext()");
                string = d.d(requireContext, text);
            } else {
                String text2 = tPTextField.getText();
                Context requireContext2 = addCustomBindingItemSheet.requireContext();
                f0.o(requireContext2, "requireContext()");
                String c10 = d.c(requireContext2, text2);
                if (c10 != null) {
                    tPTextField.setError((CharSequence) c10);
                    return;
                } else if (!addCustomBindingItemSheet.E3().N(text2)) {
                    string = addCustomBindingItemSheet.getString(c.e.mp_wl_must_be_in_the_range, addCustomBindingItemSheet.E3().F().f(), addCustomBindingItemSheet.E3().F().e());
                } else if (addCustomBindingItemSheet.E3().M(text2)) {
                    string = addCustomBindingItemSheet.getString(c.e.mp_wl_ip_address_already_exit);
                }
            }
            tPTextField.setError((CharSequence) string);
            return;
        }
        tPTextField.setError((CharSequence) null);
    }

    private final void L3(TPTextField tPTextField, boolean z10) {
        TextWatcher textWatcher;
        EditText editText = tPTextField.getEditText();
        if (z10) {
            if (editText != null) {
                textWatcher = new b(editText, this);
            } else {
                return;
            }
        } else if (editText != null) {
            textWatcher = new c(this);
        } else {
            return;
        }
        editText.addTextChangedListener(textWatcher);
    }

    private final void M3() {
        E3().H().j(getViewLifecycleOwner(), new g(new AddCustomBindingItemSheet$subscribeToViewModel$1(this)));
    }

    /* access modifiers changed from: private */
    public static final void N3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: B3 */
    public x G2(@NotNull View view, @Nullable Bundle bundle) {
        f0.p(view, "container");
        x a10 = x.a(view);
        f0.o(a10, "bind(container)");
        return a10;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        S1(Integer.valueOf(c.C0303c.mp_wl_sheet_custom_mac_address));
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        C2(Integer.valueOf(c.e.mp_wl_enter_addresses));
        u2(Integer.valueOf(c.f.mp_svg_nav_cross));
        q2(Integer.valueOf(c.k.common_close));
        o2(Integer.valueOf(c.k.common_add));
        V1(new h(this));
        h2(Boolean.FALSE);
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        G3();
        M3();
    }
}
