package com.tplink.apps.feature.nat.ipmacbinding.view;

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
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.navigation.fragment.f;
import com.tplink.apps.data.nat.ipmacbinding.model.IpMacBindingItem;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.nat.c;
import com.tplink.apps.feature.nat.ipmacbinding.viewmodel.IpMacBindingViewModel;
import com.tplink.design.snackbar.TPSnackBar;
import com.tplink.design.text.TPTextField;
import com.tplink.design.topbar.TPMaterialToolBar;
import dagger.hilt.android.AndroidEntryPoint;
import gm.l;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;
import sb.d;
import y7.m;

@AndroidEntryPoint
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000 >2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001?B\u0007¢\u0006\u0004\b<\u0010=J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\u0019\u0010\t\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000e\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0007H\u0002J\u0018\u0010\u000f\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0007H\u0002J\u0010\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0010H\u0002J\b\u0010\u0013\u001a\u00020\u0003H\u0002J\b\u0010\u0014\u001a\u00020\u0007H\u0002J\b\u0010\u0015\u001a\u00020\u0007H\u0002J$\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0014J\u0012\u0010\u001d\u001a\u00020\u00032\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0014J\u0018\u0010!\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0017\u001a\u00020 H\u0016J\u0010\u0010$\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\"H\u0016J\b\u0010%\u001a\u00020\u0007H\u0016R\u0018\u0010(\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u001b\u0010.\u001a\u00020)8BX\u0002¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0018\u00102\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u00106\u001a\u0004\u0018\u0001038\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0018\u00108\u001a\u0004\u0018\u0001038\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b7\u00105R\u0016\u0010;\u001a\u00020\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b9\u0010:¨\u0006@"}, d2 = {"Lcom/tplink/apps/feature/nat/ipmacbinding/view/BindingDetailFragment;", "Lcom/tplink/apps/architecture/BaseMvvmFragment;", "Ly7/m;", "Lkotlin/d1;", "C1", "D1", "N1", "", "result", "B1", "(Ljava/lang/Boolean;)V", "Lcom/tplink/design/text/TPTextField;", "textField", "isMac", "K1", "I1", "", "key", "L1", "H1", "G1", "F1", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "z1", "l1", "Landroid/view/Menu;", "menu", "Landroid/view/MenuInflater;", "onCreateOptionsMenu", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "m", "o", "Landroid/view/MenuItem;", "menuItem", "Lcom/tplink/apps/feature/nat/ipmacbinding/viewmodel/IpMacBindingViewModel;", "p", "Lkotlin/p;", "A1", "()Lcom/tplink/apps/feature/nat/ipmacbinding/viewmodel/IpMacBindingViewModel;", "viewModel", "Landroidx/appcompat/app/c;", "q", "Landroidx/appcompat/app/c;", "deleteDialog", "Lcom/tplink/apps/data/nat/ipmacbinding/model/IpMacBindingItem;", "r", "Lcom/tplink/apps/data/nat/ipmacbinding/model/IpMacBindingItem;", "originIpMacBindingItem", "s", "ipMacBindingItem", "t", "Z", "isCustom", "<init>", "()V", "u", "a", "nat_release"}, k = 1, mv = {1, 7, 1})
public final class BindingDetailFragment extends Hilt_BindingDetailFragment<m> {
    @NotNull

    /* renamed from: u  reason: collision with root package name */
    public static final a f32603u = new a((u) null);
    @NotNull

    /* renamed from: v  reason: collision with root package name */
    public static final String f32604v = "IPMacBindingItem";

    /* renamed from: w  reason: collision with root package name */
    private static sb.c f32605w;
    @Nullable

    /* renamed from: o  reason: collision with root package name */
    private MenuItem f32606o;
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    private final p f32607p = FragmentViewModelLazyKt.h(this, n0.d(IpMacBindingViewModel.class), new BindingDetailFragment$special$$inlined$activityViewModels$default$1(this), new BindingDetailFragment$special$$inlined$activityViewModels$default$2((gm.a) null, this), new BindingDetailFragment$special$$inlined$activityViewModels$default$3(this));
    @Nullable

    /* renamed from: q  reason: collision with root package name */
    private androidx.appcompat.app.c f32608q;
    @Nullable

    /* renamed from: r  reason: collision with root package name */
    private IpMacBindingItem f32609r;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: s  reason: collision with root package name */
    public IpMacBindingItem f32610s;

    /* renamed from: t  reason: collision with root package name */
    private boolean f32611t;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/tplink/apps/feature/nat/ipmacbinding/view/BindingDetailFragment$a;", "", "", "IP_MAC_BINDING_ITEM", "Ljava/lang/String;", "<init>", "()V", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/apps/feature/nat/ipmacbinding/view/BindingDetailFragment$b", "Lcom/tplink/apps/extensions/inputmethod/b;", "Landroid/text/Editable;", "s", "Lkotlin/d1;", "afterTextChanged", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class b extends com.tplink.apps.extensions.inputmethod.b {

        /* renamed from: k  reason: collision with root package name */
        final /* synthetic */ BindingDetailFragment f32612k;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(EditText editText, BindingDetailFragment bindingDetailFragment) {
            super(editText);
            this.f32612k = bindingDetailFragment;
            f0.o(editText, "it");
        }

        public void afterTextChanged(@NotNull Editable editable) {
            f0.p(editable, "s");
            super.afterTextChanged(editable);
            IpMacBindingItem w12 = this.f32612k.f32610s;
            if (w12 != null) {
                w12.setMac(editable.toString());
            }
            this.f32612k.H1();
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/apps/feature/nat/ipmacbinding/view/BindingDetailFragment$c", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lkotlin/d1;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class c implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ BindingDetailFragment f32613a;

        c(BindingDetailFragment bindingDetailFragment) {
            this.f32613a = bindingDetailFragment;
        }

        public void afterTextChanged(@Nullable Editable editable) {
            IpMacBindingItem w12 = this.f32613a.f32610s;
            if (w12 != null) {
                w12.setIpAddress(editable != null ? editable.toString() : null);
            }
            this.f32613a.H1();
        }

        public void beforeTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    private final IpMacBindingViewModel A1() {
        return (IpMacBindingViewModel) this.f32607p.getValue();
    }

    /* access modifiers changed from: private */
    public final void B1(Boolean bool) {
        if (bool == null) {
            MenuItem menuItem = this.f32606o;
            if (menuItem != null) {
                menuItem.setActionView(b.k.tpds_menu_action_view_toolbar_loading);
            }
        } else if (f0.g(bool, Boolean.TRUE)) {
            MenuItem menuItem2 = this.f32606o;
            if (menuItem2 != null) {
                menuItem2.setActionView((View) null);
            }
            f.a(this).q0();
        } else {
            MenuItem menuItem3 = this.f32606o;
            if (menuItem3 != null) {
                menuItem3.setActionView((View) null);
            }
            TPSnackBar.Companion companion = TPSnackBar.f46707y;
            String string = getString(c.k.common_failed);
            f0.o(string, "getString(com.tplink.app…n.R.string.common_failed)");
            ConstraintLayout b10 = ((m) N0()).getRoot();
            f0.o(b10, "viewBinding.root");
            companion.h(string, b10);
        }
    }

    private final void C1() {
        Bundle arguments = getArguments();
        String str = null;
        Serializable serializable = arguments != null ? arguments.getSerializable(f32604v) : null;
        IpMacBindingItem ipMacBindingItem = serializable instanceof IpMacBindingItem ? (IpMacBindingItem) serializable : null;
        this.f32610s = ipMacBindingItem;
        this.f32609r = ipMacBindingItem != null ? IpMacBindingItem.copy$default(ipMacBindingItem, (Boolean) null, (String) null, (String) null, (String) null, (String) null, 31, (Object) null) : null;
        IpMacBindingItem ipMacBindingItem2 = this.f32610s;
        if (ipMacBindingItem2 != null) {
            str = ipMacBindingItem2.getName();
        }
        this.f32611t = str == null || str.length() == 0;
    }

    private final void D1() {
        setHasOptionsMenu(true);
        j1(((m) N0()).f35432m.f22378b);
        String str = null;
        if (this.f32611t) {
            ((m) N0()).f35432m.f22378b.setTitle(getString(c.e.mp_wl_custom_rule));
            ((m) N0()).f35422c.setVisibility(8);
            ((m) N0()).f35430k.setVisibility(0);
            TPTextField tPTextField = ((m) N0()).f35425f;
            IpMacBindingItem ipMacBindingItem = this.f32610s;
            tPTextField.setText(ipMacBindingItem != null ? ipMacBindingItem.getIpAddress() : null);
            TPTextField tPTextField2 = ((m) N0()).f35425f;
            f0.o(tPTextField2, "viewBinding.customIpTf");
            K1(tPTextField2, false);
            TPTextField tPTextField3 = ((m) N0()).f35425f;
            f0.o(tPTextField3, "viewBinding.customIpTf");
            I1(tPTextField3, false);
            TPTextField tPTextField4 = ((m) N0()).f35426g;
            IpMacBindingItem ipMacBindingItem2 = this.f32610s;
            if (ipMacBindingItem2 != null) {
                str = ipMacBindingItem2.getMac();
            }
            tPTextField4.setText(str);
            TPTextField tPTextField5 = ((m) N0()).f35426g;
            f0.o(tPTextField5, "viewBinding.customMacTf");
            K1(tPTextField5, true);
            TPTextField tPTextField6 = ((m) N0()).f35426g;
            f0.o(tPTextField6, "viewBinding.customMacTf");
            I1(tPTextField6, true);
        } else {
            TPMaterialToolBar tPMaterialToolBar = ((m) N0()).f35432m.f22378b;
            IpMacBindingItem ipMacBindingItem3 = this.f32610s;
            tPMaterialToolBar.setTitle(ipMacBindingItem3 != null ? ipMacBindingItem3.getName() : null);
            ((m) N0()).f35422c.setVisibility(0);
            ((m) N0()).f35430k.setVisibility(8);
            ((m) N0()).f35429j.getContent().setVisibility(0);
            TextView content = ((m) N0()).f35429j.getContent();
            IpMacBindingItem ipMacBindingItem4 = this.f32610s;
            content.setText(ipMacBindingItem4 != null ? ipMacBindingItem4.getName() : null);
            ((m) N0()).f35428i.getContent().setVisibility(0);
            TextView content2 = ((m) N0()).f35428i.getContent();
            IpMacBindingItem ipMacBindingItem5 = this.f32610s;
            content2.setText(ipMacBindingItem5 != null ? ipMacBindingItem5.getMac() : null);
            TPTextField tPTextField7 = ((m) N0()).f35424e;
            IpMacBindingItem ipMacBindingItem6 = this.f32610s;
            if (ipMacBindingItem6 != null) {
                str = ipMacBindingItem6.getIpAddress();
            }
            tPTextField7.setText(str);
            TPTextField tPTextField8 = ((m) N0()).f35424e;
            f0.o(tPTextField8, "viewBinding.clientIpTf");
            K1(tPTextField8, false);
            TPTextField tPTextField9 = ((m) N0()).f35424e;
            f0.o(tPTextField9, "viewBinding.clientIpTf");
            I1(tPTextField9, false);
        }
        ((m) N0()).f35427h.setOnClickListener(new k(this));
    }

    /* access modifiers changed from: private */
    public static final void E1(BindingDetailFragment bindingDetailFragment, View view) {
        String ipAddress;
        if (f32605w == null) {
            f32605w = new sb.c();
        }
        if (!f32605w.b(d.b("com/tplink/apps/feature/nat/ipmacbinding/view/BindingDetailFragment", "initView$lambda$1", new Object[]{view}))) {
            f0.p(bindingDetailFragment, "this$0");
            IpMacBindingItem ipMacBindingItem = bindingDetailFragment.f32609r;
            if (ipMacBindingItem != null && (ipAddress = ipMacBindingItem.getIpAddress()) != null) {
                bindingDetailFragment.L1(ipAddress);
            }
        }
    }

    private final boolean F1() {
        if (this.f32611t) {
            if (((m) N0()).f35426g.getError() == null && ((m) N0()).f35425f.getError() == null) {
                return true;
            }
        } else if (((m) N0()).f35424e.getError() == null) {
            return true;
        }
        return false;
    }

    private final boolean G1() {
        if (this.f32611t) {
            if (((m) N0()).f35426g.getText().length() > 0) {
                TPTextField tPTextField = ((m) N0()).f35425f;
                f0.o(tPTextField, "viewBinding.customIpTf");
                if (tPTextField.getChildCount() != 0) {
                    return true;
                }
            }
        } else if (((m) N0()).f35424e.getText().length() > 0) {
            return true;
        }
        return false;
    }

    /* access modifiers changed from: private */
    public final void H1() {
        MenuItem menuItem = this.f32606o;
        if (menuItem != null) {
            menuItem.setEnabled(G1() && F1() && A1().Q(this.f32609r, this.f32610s));
        }
    }

    private final void I1(TPTextField tPTextField, boolean z10) {
        EditText editText = tPTextField.getEditText();
        if (editText != null) {
            editText.setOnFocusChangeListener(new l(this, tPTextField, z10));
        }
    }

    /* access modifiers changed from: private */
    public static final void J1(BindingDetailFragment bindingDetailFragment, TPTextField tPTextField, boolean z10, View view, boolean z11) {
        String string;
        f0.p(bindingDetailFragment, "this$0");
        f0.p(tPTextField, "$textField");
        if (z11) {
            InputMethodManager inputMethodManager = (InputMethodManager) bindingDetailFragment.requireActivity().getSystemService("input_method");
            if (inputMethodManager != null) {
                inputMethodManager.showSoftInput(view, 1);
            }
        } else {
            if (z10) {
                String text = tPTextField.getText();
                Context requireContext = bindingDetailFragment.requireContext();
                f0.o(requireContext, "requireContext()");
                string = com.tplink.apps.extensions.talkback.d.d(requireContext, text);
            } else {
                String text2 = tPTextField.getText();
                Context requireContext2 = bindingDetailFragment.requireContext();
                f0.o(requireContext2, "requireContext()");
                String c10 = com.tplink.apps.extensions.talkback.d.c(requireContext2, text2);
                if (c10 != null) {
                    tPTextField.setError((CharSequence) c10);
                    return;
                } else if (!bindingDetailFragment.A1().N(text2)) {
                    string = bindingDetailFragment.getString(c.e.mp_wl_address_reservation_lease_time_error_notice, bindingDetailFragment.A1().F().f(), bindingDetailFragment.A1().F().e());
                } else if (bindingDetailFragment.A1().M(text2)) {
                    IpMacBindingItem ipMacBindingItem = bindingDetailFragment.f32609r;
                    String ipAddress = ipMacBindingItem != null ? ipMacBindingItem.getIpAddress() : null;
                    IpMacBindingItem ipMacBindingItem2 = bindingDetailFragment.f32610s;
                    if (!f0.g(ipAddress, ipMacBindingItem2 != null ? ipMacBindingItem2.getIpAddress() : null)) {
                        string = bindingDetailFragment.getString(c.e.mp_wl_ip_address_already_exit);
                    }
                }
            }
            tPTextField.setError((CharSequence) string);
            return;
        }
        tPTextField.setError((CharSequence) null);
    }

    private final void K1(TPTextField tPTextField, boolean z10) {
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

    private final void L1(String str) {
        if (this.f32608q == null) {
            this.f32608q = new x2.b(requireContext(), c.l.ThemeOverlay_MP_Dialog_Error_Positive).m(c.e.mp_wl_ip_mac_binding_delete_rule_notice).r(c.k.common_cancel, (DialogInterface.OnClickListener) null).B(c.k.common_delete, new m(this, str)).a();
        }
        androidx.appcompat.app.c cVar = this.f32608q;
        if (cVar != null) {
            cVar.show();
        }
    }

    /* access modifiers changed from: private */
    public static final void M1(BindingDetailFragment bindingDetailFragment, String str, DialogInterface dialogInterface, int i10) {
        f0.p(bindingDetailFragment, "this$0");
        f0.p(str, "$key");
        bindingDetailFragment.A1().U(str);
    }

    private final void N1() {
        A1().H().j(getViewLifecycleOwner(), new j(new BindingDetailFragment$subscribeToViewModel$1(this)));
    }

    /* access modifiers changed from: private */
    public static final void O1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        C1();
        D1();
        N1();
    }

    public boolean m() {
        f.a(this).q0();
        return true;
    }

    public void onCreateOptionsMenu(@NotNull Menu menu, @NotNull MenuInflater menuInflater) {
        f0.p(menu, "menu");
        f0.p(menuInflater, "inflater");
        super.onCreateOptionsMenu(menu, menuInflater);
        menuInflater.inflate(c.i.mp_menu_save, menu);
        MenuItem findItem = menu.findItem(c.g.common_save);
        this.f32606o = findItem;
        if (findItem != null) {
            findItem.setEnabled(false);
        }
    }

    public boolean onOptionsItemSelected(@NotNull MenuItem menuItem) {
        f0.p(menuItem, "item");
        if (menuItem.getItemId() != c.g.common_save) {
            return super.onOptionsItemSelected(menuItem);
        }
        com.tplink.apps.extensions.inputmethod.a.c(requireActivity(), requireView().getWindowToken());
        View currentFocus = requireActivity().getCurrentFocus();
        if (currentFocus != null) {
            currentFocus.clearFocus();
        }
        IpMacBindingViewModel A1 = A1();
        IpMacBindingItem ipMacBindingItem = this.f32610s;
        String str = null;
        String ipAddress = ipMacBindingItem != null ? ipMacBindingItem.getIpAddress() : null;
        IpMacBindingItem ipMacBindingItem2 = this.f32610s;
        String mac = ipMacBindingItem2 != null ? ipMacBindingItem2.getMac() : null;
        IpMacBindingItem ipMacBindingItem3 = this.f32609r;
        if (ipMacBindingItem3 != null) {
            str = ipMacBindingItem3.getIpAddress();
        }
        if (!A1.R(ipAddress, mac, str)) {
            MenuItem menuItem2 = this.f32606o;
            if (menuItem2 != null) {
                menuItem2.setEnabled(false);
            }
            return false;
        }
        A1().f0(this.f32609r, this.f32610s);
        return true;
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: z1 */
    public m q0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        m c10 = m.c(getLayoutInflater());
        f0.o(c10, "inflate(layoutInflater)");
        return c10;
    }
}
