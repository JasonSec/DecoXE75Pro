package com.tplink.apps.feature.internet.wan.view;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.EditText;
import androidx.fragment.app.FragmentManager;
import com.tplink.apps.data.internet.wan.model.MacClone;
import com.tplink.apps.data.internet.wan.model.VlanInfo;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.internet.c;
import com.tplink.apps.feature.internet.wan.viewmodel.InternetProfileSettingViewModel;
import com.tplink.apps.feature.internet.wan.viewmodel.z;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.component.more.wireless.viewmodel.a0;
import dagger.hilt.android.AndroidEntryPoint;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import o7.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@AndroidEntryPoint
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000 :2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0002;<B\u0007¢\u0006\u0004\b8\u00109J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0004H\u0002J\b\u0010\t\u001a\u00020\bH\u0002J\b\u0010\n\u001a\u00020\bH\u0002J\b\u0010\u000b\u001a\u00020\bH\u0002J\b\u0010\f\u001a\u00020\bH\u0002J\b\u0010\r\u001a\u00020\bH\u0002J\b\u0010\u000e\u001a\u00020\bH\u0002J\b\u0010\u000f\u001a\u00020\bH\u0002J\u001b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0015\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0014J\u0012\u0010\u001d\u001a\u00020\u00042\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0014J\u0012\u0010\u001e\u001a\u00020\u00042\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0014J\u0010\u0010!\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u001fH\u0016R\u001b\u0010'\u001a\u00020\"8BX\u0002¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0018\u0010+\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0018\u0010/\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\"\u00107\u001a\u0002008\u0006@\u0006X.¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106¨\u0006="}, d2 = {"Lcom/tplink/apps/feature/internet/wan/view/InternetProfileAdvancedFragment;", "Lcom/tplink/apps/architecture/BaseMvvmModalSheet;", "Lo7/m;", "Lcom/tplink/design/bottomsheet/TPModalBottomSheet$b;", "Lkotlin/d1;", "M3", "P3", "a4", "", "W3", "L3", "K3", "J3", "X3", "Y3", "V3", "", "param", "", "b4", "(Ljava/lang/Integer;)Ljava/lang/String;", "s", "H3", "(Ljava/lang/String;)Ljava/lang/Integer;", "Landroid/view/View;", "container", "Landroid/os/Bundle;", "savedInstanceState", "I3", "q3", "L2", "Lcom/tplink/design/bottomsheet/TPModalBottomSheet;", "sheet", "i0", "Lcom/tplink/apps/feature/internet/wan/viewmodel/InternetProfileSettingViewModel;", "x2", "Lkotlin/p;", "N3", "()Lcom/tplink/apps/feature/internet/wan/viewmodel/InternetProfileSettingViewModel;", "mViewModel", "Lcom/tplink/apps/data/internet/wan/model/VlanInfo;", "y2", "Lcom/tplink/apps/data/internet/wan/model/VlanInfo;", "mVlanInfo", "Lcom/tplink/apps/data/internet/wan/model/MacClone;", "O2", "Lcom/tplink/apps/data/internet/wan/model/MacClone;", "mMacClone", "Lcom/tplink/apps/feature/internet/wan/viewmodel/z;", "V2", "Lcom/tplink/apps/feature/internet/wan/viewmodel/z;", "O3", "()Lcom/tplink/apps/feature/internet/wan/viewmodel/z;", "Z3", "(Lcom/tplink/apps/feature/internet/wan/viewmodel/z;)V", "viewModelFactoryBuilder", "<init>", "()V", "w3", "a", "b", "internet_release"}, k = 1, mv = {1, 7, 1})
public final class InternetProfileAdvancedFragment extends Hilt_InternetProfileAdvancedFragment<m> implements TPModalBottomSheet.b {
    @NotNull
    private static final String E3 = "currentVLANInfo";
    private static sb.c E4 = null;
    @NotNull
    private static final String M3 = "currentMacClone";
    @NotNull

    /* renamed from: w3  reason: collision with root package name */
    public static final a f31491w3 = new a((u) null);
    /* access modifiers changed from: private */
    @Nullable
    public MacClone O2;
    @Inject
    public z V2;
    @NotNull

    /* renamed from: x2  reason: collision with root package name */
    private final p f31492x2 = r.a(new InternetProfileAdvancedFragment$mViewModel$2(this));
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: y2  reason: collision with root package name */
    public VlanInfo f31493y2;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004R\u0014\u0010\t\u001a\u00020\b8\u0002XT¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\b8\u0002XT¢\u0006\u0006\n\u0004\b\u000b\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/tplink/apps/feature/internet/wan/view/InternetProfileAdvancedFragment$a;", "", "Lcom/tplink/apps/data/internet/wan/model/VlanInfo;", "vlanInfo", "Lcom/tplink/apps/data/internet/wan/model/MacClone;", "macClone", "Lcom/tplink/apps/feature/internet/wan/view/InternetProfileAdvancedFragment;", "a", "", "CURRENT_MAC_CLONE", "Ljava/lang/String;", "CURRENT_VLAN_INFO", "<init>", "()V", "internet_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final InternetProfileAdvancedFragment a(@Nullable VlanInfo vlanInfo, @Nullable MacClone macClone) {
            Bundle bundle = new Bundle();
            bundle.putSerializable(InternetProfileAdvancedFragment.E3, vlanInfo);
            bundle.putSerializable(InternetProfileAdvancedFragment.M3, macClone);
            InternetProfileAdvancedFragment internetProfileAdvancedFragment = new InternetProfileAdvancedFragment();
            internetProfileAdvancedFragment.setArguments(bundle);
            return internetProfileAdvancedFragment;
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"Lcom/tplink/apps/feature/internet/wan/view/InternetProfileAdvancedFragment$b;", "Lcom/tplink/apps/extensions/inputmethod/b;", "Landroid/text/Editable;", "s", "Lkotlin/d1;", "afterTextChanged", "Landroid/widget/EditText;", "edit", "<init>", "(Lcom/tplink/apps/feature/internet/wan/view/InternetProfileAdvancedFragment;Landroid/widget/EditText;)V", "internet_release"}, k = 1, mv = {1, 7, 1})
    private final class b extends com.tplink.apps.extensions.inputmethod.b {

        /* renamed from: k  reason: collision with root package name */
        final /* synthetic */ InternetProfileAdvancedFragment f31494k;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(@NotNull InternetProfileAdvancedFragment internetProfileAdvancedFragment, EditText editText) {
            super(editText);
            f0.p(editText, "edit");
            this.f31494k = internetProfileAdvancedFragment;
        }

        public void afterTextChanged(@NotNull Editable editable) {
            f0.p(editable, "s");
            super.afterTextChanged(editable);
            if (!TextUtils.isEmpty(InternetProfileAdvancedFragment.F3(this.f31494k).f33956d.getError())) {
                InternetProfileAdvancedFragment.F3(this.f31494k).f33956d.setError((CharSequence) null);
            }
            MacClone C3 = this.f31494k.O2;
            if (C3 != null) {
                C3.setMac(editable.toString());
            }
            MacClone C32 = this.f31494k.O2;
            if (C32 != null) {
                C32.setMode("custom");
            }
            this.f31494k.a4();
        }
    }

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¨\u0006\t"}, d2 = {"com/tplink/apps/feature/internet/wan/view/InternetProfileAdvancedFragment$c", "Lcom/tplink/design/extentions/b;", "Landroid/widget/CompoundButton;", "button", "", "isChecked", "fromUser", "Lkotlin/d1;", "j", "internet_release"}, k = 1, mv = {1, 7, 1})
    public static final class c implements com.tplink.design.extentions.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ InternetProfileAdvancedFragment f31495a;

        c(InternetProfileAdvancedFragment internetProfileAdvancedFragment) {
            this.f31495a = internetProfileAdvancedFragment;
        }

        public void j(@NotNull CompoundButton compoundButton, boolean z10, boolean z11) {
            f0.p(compoundButton, a0.B);
            TPTextField tPTextField = InternetProfileAdvancedFragment.F3(this.f31495a).f33961i;
            f0.o(tPTextField, "viewBinding.mpWlVlanIdTf");
            int i10 = 0;
            tPTextField.setVisibility(z10 ? 0 : 8);
            TPTextField tPTextField2 = InternetProfileAdvancedFragment.F3(this.f31495a).f33962j;
            f0.o(tPTextField2, "viewBinding.mpWlVlanPriorityTf");
            if (!z10) {
                i10 = 8;
            }
            tPTextField2.setVisibility(i10);
            InternetProfileAdvancedFragment.F3(this.f31495a).f33959g.K(z10);
            VlanInfo E3 = this.f31495a.f31493y2;
            if (E3 != null) {
                E3.setEnable(Boolean.valueOf(z10));
            }
            this.f31495a.a4();
        }
    }

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¨\u0006\t"}, d2 = {"com/tplink/apps/feature/internet/wan/view/InternetProfileAdvancedFragment$d", "Lcom/tplink/design/extentions/b;", "Landroid/widget/CompoundButton;", "button", "", "isChecked", "fromUser", "Lkotlin/d1;", "j", "internet_release"}, k = 1, mv = {1, 7, 1})
    public static final class d implements com.tplink.design.extentions.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ InternetProfileAdvancedFragment f31496a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ boolean f31497b;

        d(InternetProfileAdvancedFragment internetProfileAdvancedFragment, boolean z10) {
            this.f31496a = internetProfileAdvancedFragment;
            this.f31497b = z10;
        }

        public void j(@NotNull CompoundButton compoundButton, boolean z10, boolean z11) {
            f0.p(compoundButton, a0.B);
            TPTextField tPTextField = InternetProfileAdvancedFragment.F3(this.f31496a).f33956d;
            f0.o(tPTextField, "viewBinding.mpWlAdvanceMacCloneTf");
            int i10 = 8;
            tPTextField.setVisibility(z10 ? 0 : 8);
            TPConstraintCardView tPConstraintCardView = InternetProfileAdvancedFragment.F3(this.f31496a).f33957e;
            f0.o(tPConstraintCardView, "viewBinding.mpWlAdvanceUseClientMacCv");
            if (z10 && this.f31496a.N3().B0() && !this.f31497b) {
                i10 = 0;
            }
            tPConstraintCardView.setVisibility(i10);
            InternetProfileAdvancedFragment.F3(this.f31496a).f33955c.K(z10);
            MacClone C3 = this.f31496a.O2;
            if (C3 != null) {
                C3.setEnable(Boolean.valueOf(z10));
            }
            this.f31496a.a4();
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/apps/feature/internet/wan/view/InternetProfileAdvancedFragment$e", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lkotlin/d1;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "internet_release"}, k = 1, mv = {1, 7, 1})
    public static final class e implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ InternetProfileAdvancedFragment f31498a;

        e(InternetProfileAdvancedFragment internetProfileAdvancedFragment) {
            this.f31498a = internetProfileAdvancedFragment;
        }

        public void afterTextChanged(@Nullable Editable editable) {
            if (!TextUtils.isEmpty(InternetProfileAdvancedFragment.F3(this.f31498a).f33961i.getError())) {
                InternetProfileAdvancedFragment.F3(this.f31498a).f33961i.setError((CharSequence) null);
            }
            VlanInfo E3 = this.f31498a.f31493y2;
            if (E3 != null) {
                InternetProfileAdvancedFragment internetProfileAdvancedFragment = this.f31498a;
                E3.setId(internetProfileAdvancedFragment.H3(InternetProfileAdvancedFragment.F3(internetProfileAdvancedFragment).f33961i.getText()));
            }
            this.f31498a.a4();
        }

        public void beforeTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/apps/feature/internet/wan/view/InternetProfileAdvancedFragment$f", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lkotlin/d1;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "internet_release"}, k = 1, mv = {1, 7, 1})
    public static final class f implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ InternetProfileAdvancedFragment f31499a;

        f(InternetProfileAdvancedFragment internetProfileAdvancedFragment) {
            this.f31499a = internetProfileAdvancedFragment;
        }

        public void afterTextChanged(@Nullable Editable editable) {
            if (!TextUtils.isEmpty(InternetProfileAdvancedFragment.F3(this.f31499a).f33962j.getError())) {
                InternetProfileAdvancedFragment.F3(this.f31499a).f33962j.setError((CharSequence) null);
            }
            VlanInfo E3 = this.f31499a.f31493y2;
            if (E3 != null) {
                InternetProfileAdvancedFragment internetProfileAdvancedFragment = this.f31499a;
                E3.setPriority(internetProfileAdvancedFragment.H3(InternetProfileAdvancedFragment.F3(internetProfileAdvancedFragment).f33962j.getText()));
            }
            this.f31499a.a4();
        }

        public void beforeTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    public static final /* synthetic */ m F3(InternetProfileAdvancedFragment internetProfileAdvancedFragment) {
        return (m) internetProfileAdvancedFragment.Y2();
    }

    /* access modifiers changed from: private */
    public final Integer H3(String str) {
        try {
            return Integer.valueOf(Integer.parseInt(str));
        } catch (NumberFormatException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    private final boolean J3() {
        boolean V3 = V3();
        ((m) Y2()).f33956d.setError((CharSequence) V3 ? null : getString(c.k.quicksetup_ip_setting_mac_invalid));
        return V3;
    }

    private final boolean K3() {
        String str;
        boolean X3 = X3();
        TPTextField tPTextField = ((m) Y2()).f33961i;
        if (X3) {
            str = null;
        } else {
            str = getString(c.d.mp_wl_value_range_error, 1, 4094);
        }
        tPTextField.setError((CharSequence) str);
        return X3;
    }

    private final boolean L3() {
        String str;
        boolean Y3 = Y3();
        TPTextField tPTextField = ((m) Y2()).f33962j;
        if (Y3) {
            str = null;
        } else {
            str = getString(c.d.mp_wl_value_range_error, 0, 7);
        }
        tPTextField.setError((CharSequence) str);
        return Y3;
    }

    private final void M3() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            VlanInfo vlanInfo = (VlanInfo) arguments.getSerializable(E3);
            if (vlanInfo == null) {
                vlanInfo = new VlanInfo(Boolean.FALSE, (Integer) null, (Integer) null, (Boolean) null, (Boolean) null, 30, (u) null);
            }
            this.f31493y2 = vlanInfo;
            MacClone macClone = (MacClone) arguments.getSerializable(M3);
            if (macClone == null) {
                macClone = new MacClone(Boolean.FALSE, (String) null, (String) null, 6, (u) null);
            }
            this.O2 = macClone;
        }
    }

    /* access modifiers changed from: private */
    public final InternetProfileSettingViewModel N3() {
        return (InternetProfileSettingViewModel) this.f31492x2.getValue();
    }

    private final void P3() {
        Boolean enable;
        Boolean enable2;
        boolean H0 = N3().H0();
        ((m) Y2()).f33959g.getActionSwitch().setOnUserCheckedChangeListener(new c(this));
        ((m) Y2()).f33959g.getActionSwitch().setEnabled(!H0);
        ((m) Y2()).f33955c.getActionSwitch().setOnUserCheckedChangeListener(new d(this, H0));
        ((m) Y2()).f33955c.getActionSwitch().setEnabled(!H0);
        ((m) Y2()).f33960h.setOnClickListener(new p1(this));
        TPConstraintCardView tPConstraintCardView = ((m) Y2()).f33957e;
        f0.o(tPConstraintCardView, "viewBinding.mpWlAdvanceUseClientMacCv");
        MacClone macClone = this.O2;
        int i10 = 0;
        tPConstraintCardView.setVisibility((macClone != null ? f0.g(macClone.getEnable(), Boolean.TRUE) : false) && N3().B0() && !H0 ? 0 : 8);
        ((m) Y2()).f33961i.addTextChangedListener(new e(this));
        ((m) Y2()).f33961i.setEnabled(!H0);
        ((m) Y2()).f33962j.addTextChangedListener(new f(this));
        ((m) Y2()).f33962j.setEnabled(!H0);
        EditText editText = ((m) Y2()).f33956d.getEditText();
        if (editText != null) {
            editText.addTextChangedListener(new b(this, editText));
        }
        ((m) Y2()).f33956d.setEnabled(!H0);
        EditText editText2 = ((m) Y2()).f33961i.getEditText();
        if (editText2 != null) {
            editText2.setOnFocusChangeListener(new q1(this));
        }
        ((m) Y2()).f33961i.setEnabled(!H0);
        EditText editText3 = ((m) Y2()).f33962j.getEditText();
        if (editText3 != null) {
            editText3.setOnFocusChangeListener(new r1(this));
        }
        ((m) Y2()).f33962j.setEnabled(!H0);
        EditText editText4 = ((m) Y2()).f33956d.getEditText();
        if (editText4 != null) {
            editText4.setOnFocusChangeListener(new s1(this));
        }
        ((m) Y2()).f33956d.setEnabled(!H0);
        TPTextField tPTextField = ((m) Y2()).f33961i;
        VlanInfo vlanInfo = this.f31493y2;
        String str = null;
        tPTextField.setText(b4(vlanInfo != null ? vlanInfo.getId() : null));
        TPTextField tPTextField2 = ((m) Y2()).f33962j;
        VlanInfo vlanInfo2 = this.f31493y2;
        tPTextField2.setText(b4(vlanInfo2 != null ? vlanInfo2.getPriority() : null));
        TPSingleLineItemView tPSingleLineItemView = ((m) Y2()).f33959g;
        VlanInfo vlanInfo3 = this.f31493y2;
        tPSingleLineItemView.setActionChecked((vlanInfo3 == null || (enable2 = vlanInfo3.getEnable()) == null) ? false : enable2.booleanValue());
        TPTextField tPTextField3 = ((m) Y2()).f33956d;
        MacClone macClone2 = this.O2;
        if (macClone2 != null) {
            str = macClone2.getMac();
        }
        tPTextField3.setText(str);
        TPSingleLineItemView tPSingleLineItemView2 = ((m) Y2()).f33955c;
        MacClone macClone3 = this.O2;
        tPSingleLineItemView2.setActionChecked((macClone3 == null || (enable = macClone3.getEnable()) == null) ? false : enable.booleanValue());
        TPConstraintCardView tPConstraintCardView2 = ((m) Y2()).f33958f;
        f0.o(tPConstraintCardView2, "viewBinding.mpWlAdvanceVlanCv");
        tPConstraintCardView2.setVisibility(N3().O0() ? 0 : 8);
        TPConstraintCardView tPConstraintCardView3 = ((m) Y2()).f33954b;
        f0.o(tPConstraintCardView3, "viewBinding.mpWlAdvanceMacCloneCv");
        if (!N3().C0()) {
            i10 = 8;
        }
        tPConstraintCardView3.setVisibility(i10);
    }

    /* access modifiers changed from: private */
    public static final void Q3(InternetProfileAdvancedFragment internetProfileAdvancedFragment, View view) {
        if (E4 == null) {
            E4 = new sb.c();
        }
        if (!E4.b(sb.d.b("com/tplink/apps/feature/internet/wan/view/InternetProfileAdvancedFragment", "initView$lambda$2", new Object[]{view}))) {
            f0.p(internetProfileAdvancedFragment, "this$0");
            InternetProfileMacClientFragment a10 = InternetProfileMacClientFragment.M3.a(((m) internetProfileAdvancedFragment.Y2()).f33956d.getText());
            a10.G3(new t1(internetProfileAdvancedFragment));
            FragmentManager parentFragmentManager = internetProfileAdvancedFragment.getParentFragmentManager();
            f0.o(parentFragmentManager, "parentFragmentManager");
            a10.show(parentFragmentManager, InternetProfileMacClientFragment.class.getSimpleName());
        }
    }

    /* access modifiers changed from: private */
    public static final void R3(InternetProfileAdvancedFragment internetProfileAdvancedFragment, String str) {
        f0.p(internetProfileAdvancedFragment, "this$0");
        ((m) internetProfileAdvancedFragment.Y2()).f33956d.setText(str);
        MacClone macClone = internetProfileAdvancedFragment.O2;
        if (macClone != null) {
            macClone.setMode("connected_device");
        }
    }

    /* access modifiers changed from: private */
    public static final void S3(InternetProfileAdvancedFragment internetProfileAdvancedFragment, View view, boolean z10) {
        f0.p(internetProfileAdvancedFragment, "this$0");
        if (!z10) {
            internetProfileAdvancedFragment.K3();
            internetProfileAdvancedFragment.a4();
        }
    }

    /* access modifiers changed from: private */
    public static final void T3(InternetProfileAdvancedFragment internetProfileAdvancedFragment, View view, boolean z10) {
        f0.p(internetProfileAdvancedFragment, "this$0");
        if (!z10) {
            internetProfileAdvancedFragment.L3();
            internetProfileAdvancedFragment.a4();
        }
    }

    /* access modifiers changed from: private */
    public static final void U3(InternetProfileAdvancedFragment internetProfileAdvancedFragment, View view, boolean z10) {
        f0.p(internetProfileAdvancedFragment, "this$0");
        if (!z10) {
            internetProfileAdvancedFragment.J3();
            internetProfileAdvancedFragment.a4();
        }
    }

    private final boolean V3() {
        return vd.b.n(((m) Y2()).f33956d.getText());
    }

    private final boolean W3() {
        return (!((m) Y2()).f33959g.I() || (((m) Y2()).f33959g.I() && X3() && Y3())) && (!((m) Y2()).f33955c.I() || (((m) Y2()).f33955c.I() && V3()));
    }

    private final boolean X3() {
        if (!TextUtils.isEmpty(((m) Y2()).f33961i.getText()) && H3(((m) Y2()).f33961i.getText()) != null) {
            Integer H3 = H3(((m) Y2()).f33961i.getText());
            f0.m(H3);
            if (H3.intValue() >= 1 && H3(((m) Y2()).f33961i.getText()) != null) {
                Integer H32 = H3(((m) Y2()).f33961i.getText());
                f0.m(H32);
                if (H32.intValue() <= 4094) {
                    return true;
                }
            }
        }
        return false;
    }

    private final boolean Y3() {
        if (!TextUtils.isEmpty(((m) Y2()).f33962j.getText()) && H3(((m) Y2()).f33962j.getText()) != null) {
            Integer H3 = H3(((m) Y2()).f33962j.getText());
            f0.m(H3);
            if (H3.intValue() >= 0 && H3(((m) Y2()).f33962j.getText()) != null) {
                Integer H32 = H3(((m) Y2()).f33962j.getText());
                f0.m(H32);
                if (H32.intValue() <= 7) {
                    return true;
                }
            }
        }
        return false;
    }

    /* access modifiers changed from: private */
    public final void a4() {
        h2(Boolean.valueOf(W3() && (N3().N0(this.f31493y2) || N3().A0(this.O2))));
    }

    private final String b4(Integer num) {
        int intValue;
        if (num == null || (intValue = num.intValue()) == -1) {
            return null;
        }
        return String.valueOf(intValue);
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: I3 */
    public m G2(@NotNull View view, @Nullable Bundle bundle) {
        f0.p(view, "container");
        m a10 = m.a(view);
        f0.o(a10, "bind(container)");
        return a10;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        u2(Integer.valueOf(c.f.mp_svg_nav_arrow_start));
        q2(Integer.valueOf(c.d.mp_wl_common_back));
        C2(Integer.valueOf(c.d.mp_wl_common_advanced));
        o2(Integer.valueOf(c.k.common_done));
        V1(this);
        R1(false);
        setCancelable(false);
        S1(Integer.valueOf(c.C0296c.mp_wl_fragment_multiwan_profile_advanced));
        h2(Boolean.FALSE);
    }

    @NotNull
    public final z O3() {
        z zVar = this.V2;
        if (zVar != null) {
            return zVar;
        }
        f0.S("viewModelFactoryBuilder");
        return null;
    }

    public final void Z3(@NotNull z zVar) {
        f0.p(zVar, "<set-?>");
        this.V2 = zVar;
    }

    public void i0(@NotNull TPModalBottomSheet tPModalBottomSheet) {
        f0.p(tPModalBottomSheet, "sheet");
        boolean z10 = false;
        if (N3().N0(this.f31493y2)) {
            VlanInfo vlanInfo = this.f31493y2;
            if (vlanInfo != null ? f0.g(vlanInfo.getEnable(), Boolean.FALSE) : false) {
                VlanInfo vlanInfo2 = this.f31493y2;
                if (vlanInfo2 != null) {
                    vlanInfo2.setId((Integer) null);
                }
                VlanInfo vlanInfo3 = this.f31493y2;
                if (vlanInfo3 != null) {
                    vlanInfo3.setPriority((Integer) null);
                }
            }
            N3().g1(true, this.f31493y2);
        }
        if (N3().A0(this.O2)) {
            MacClone macClone = this.O2;
            if (macClone != null) {
                z10 = f0.g(macClone.getEnable(), Boolean.FALSE);
            }
            if (z10) {
                MacClone macClone2 = this.O2;
                if (macClone2 != null) {
                    macClone2.setMac((String) null);
                }
                MacClone macClone3 = this.O2;
                if (macClone3 != null) {
                    macClone3.setMode((String) null);
                }
            }
            N3().e1(true, this.O2);
        }
        dismiss();
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        M3();
        P3();
    }
}
