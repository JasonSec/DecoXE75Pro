package com.tplink.apps.feature.internet.wan.view;

import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.EditText;
import androidx.appcompat.view.d;
import com.tplink.apps.data.internet.wan.model.IPTVInfo;
import com.tplink.apps.data.internet.wan.model.ProfileInfo;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.internet.c;
import com.tplink.apps.feature.internet.wan.viewmodel.InternetProfileSettingViewModel;
import com.tplink.apps.feature.internet.wan.viewmodel.z;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.text.TPTextField;
import com.tplink.design.topbar.TPTopBar;
import com.tplink.tpm5.component.more.wireless.viewmodel.a0;
import dagger.hilt.android.AndroidEntryPoint;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.p;
import o7.n;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b&\u0010'J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0002J\b\u0010\b\u001a\u00020\u0006H\u0002J\u0012\u0010\u000b\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014J$\u0010\u0010\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014R\u001b\u0010\u0016\u001a\u00020\u00118BX\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001d\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\"\u0010%\u001a\u00020\u001e8\u0006@\u0006X.¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u0006("}, d2 = {"Lcom/tplink/apps/feature/internet/wan/view/InternetProfileNameFragment;", "Lcom/tplink/apps/architecture/BaseMvvmFragment;", "Lo7/n;", "Lkotlin/d1;", "F1", "J1", "", "C1", "H1", "Landroid/os/Bundle;", "savedInstanceState", "l1", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "B1", "Lcom/tplink/apps/feature/internet/wan/viewmodel/InternetProfileSettingViewModel;", "o", "Lkotlin/p;", "D1", "()Lcom/tplink/apps/feature/internet/wan/viewmodel/InternetProfileSettingViewModel;", "mViewModel", "", "p", "Ljava/lang/String;", "profileName", "q", "Z", "enableDial", "Lcom/tplink/apps/feature/internet/wan/viewmodel/z;", "r", "Lcom/tplink/apps/feature/internet/wan/viewmodel/z;", "E1", "()Lcom/tplink/apps/feature/internet/wan/viewmodel/z;", "I1", "(Lcom/tplink/apps/feature/internet/wan/viewmodel/z;)V", "viewModelFactoryBuilder", "<init>", "()V", "internet_release"}, k = 1, mv = {1, 7, 1})
@AndroidEntryPoint
public final class InternetProfileNameFragment extends Hilt_InternetProfileNameFragment<n> {
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final p f31515o = r.a(new InternetProfileNameFragment$mViewModel$2(this));
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: p  reason: collision with root package name */
    public String f31516p;
    /* access modifiers changed from: private */

    /* renamed from: q  reason: collision with root package name */
    public boolean f31517q = true;
    @Inject

    /* renamed from: r  reason: collision with root package name */
    public z f31518r;

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\u0005"}, d2 = {"com/tplink/apps/feature/internet/wan/view/InternetProfileNameFragment$a", "Lcom/tplink/design/topbar/TPTopBar$c;", "Lkotlin/d1;", "a", "b", "internet_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements TPTopBar.c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ InternetProfileNameFragment f31519a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ boolean f31520b;

        a(InternetProfileNameFragment internetProfileNameFragment, boolean z10) {
            this.f31519a = internetProfileNameFragment;
            this.f31520b = z10;
        }

        public void a() {
            com.tplink.apps.extensions.inputmethod.a.c(this.f31519a.requireContext(), this.f31519a.requireView().getWindowToken());
            if (this.f31519a.C1()) {
                this.f31519a.D1().V0(this.f31519a.f31517q ? this.f31520b ? 3 : 4 : this.f31520b ? 6 : 7);
                this.f31519a.D1().f1(true, this.f31519a.f31516p);
                return;
            }
            InternetProfileNameFragment.x1(this.f31519a).f33968f.setEndOptionEnable(false);
        }

        public void b() {
            com.tplink.apps.extensions.inputmethod.a.c(this.f31519a.requireContext(), this.f31519a.requireView().getWindowToken());
            if (this.f31520b) {
                this.f31519a.D1().U0(true);
                return;
            }
            InternetProfileSettingViewModel v12 = this.f31519a.D1();
            IPTVInfo iptvInfo = this.f31519a.D1().g0().getIptvInfo();
            v12.V0((!f0.g(iptvInfo != null ? iptvInfo.getType() : null, "normal") || !this.f31519a.D1().D0()) ? 4 : 7);
            this.f31519a.D1().f1(false, (String) null);
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/apps/feature/internet/wan/view/InternetProfileNameFragment$b", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lkotlin/d1;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "internet_release"}, k = 1, mv = {1, 7, 1})
    public static final class b implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ InternetProfileNameFragment f31521a;

        b(InternetProfileNameFragment internetProfileNameFragment) {
            this.f31521a = internetProfileNameFragment;
        }

        public void afterTextChanged(@Nullable Editable editable) {
            if (!TextUtils.isEmpty(InternetProfileNameFragment.x1(this.f31521a).f33967e.getError())) {
                InternetProfileNameFragment.x1(this.f31521a).f33967e.setError((CharSequence) null);
            }
            this.f31521a.f31516p = String.valueOf(editable);
            this.f31521a.J1();
        }

        public void beforeTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¨\u0006\t"}, d2 = {"com/tplink/apps/feature/internet/wan/view/InternetProfileNameFragment$c", "Lcom/tplink/design/extentions/b;", "Landroid/widget/CompoundButton;", "button", "", "isChecked", "fromUser", "Lkotlin/d1;", "j", "internet_release"}, k = 1, mv = {1, 7, 1})
    public static final class c implements com.tplink.design.extentions.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ InternetProfileNameFragment f31522a;

        c(InternetProfileNameFragment internetProfileNameFragment) {
            this.f31522a = internetProfileNameFragment;
        }

        public void j(@NotNull CompoundButton compoundButton, boolean z10, boolean z11) {
            f0.p(compoundButton, a0.B);
            this.f31522a.f31517q = z10;
            this.f31522a.J1();
        }
    }

    /* access modifiers changed from: private */
    public final boolean C1() {
        String string = getString(c.k.please_enter_from_to_characters, 1, 64);
        f0.o(string, "getString(\n            c…COUNT_RANGE_END\n        )");
        String string2 = getString(c.d.mp_wl_internet_error_name_existed);
        f0.o(string2, "getString(R.string.mp_wl…ernet_error_name_existed)");
        if (TextUtils.isEmpty(this.f31516p)) {
            ((n) N0()).f33967e.setError((CharSequence) string);
            return false;
        }
        String str = this.f31516p;
        f0.m(str);
        if (str.length() > 64) {
            ((n) N0()).f33967e.setError((CharSequence) string);
            return false;
        } else if (!H1()) {
            ((n) N0()).f33967e.setError((CharSequence) string2);
            return false;
        } else {
            ((n) N0()).f33967e.setError((CharSequence) null);
            return true;
        }
    }

    /* access modifiers changed from: private */
    public final InternetProfileSettingViewModel D1() {
        return (InternetProfileSettingViewModel) this.f31515o.getValue();
    }

    private final void F1() {
        TPConstraintCardView tPConstraintCardView;
        boolean o02 = D1().o0();
        ((n) N0()).f33968f.setTitle(c.d.mp_wl_profile_name);
        boolean z10 = false;
        int i10 = 8;
        TPTopBar tPTopBar = ((n) N0()).f33968f;
        if (o02) {
            tPTopBar.setEndOptionText(c.k.common_next);
            ((n) N0()).f33968f.setStartOptionIcon(c.f.mp_svg_nav_cross);
            ((n) N0()).f33965c.setActionChecked(true);
            tPConstraintCardView = ((n) N0()).f33964b;
            f0.o(tPConstraintCardView, "viewBinding.mpProfileConnectionCv");
            if (D1().D0()) {
                i10 = 0;
            }
        } else {
            tPTopBar.setEndOptionText(c.k.common_save);
            ((n) N0()).f33968f.setStartOptionIcon(c.f.mp_svg_nav_arrow_start);
            tPConstraintCardView = ((n) N0()).f33964b;
            f0.o(tPConstraintCardView, "viewBinding.mpProfileConnectionCv");
        }
        tPConstraintCardView.setVisibility(i10);
        ((n) N0()).f33968f.setActionListener(new a(this, o02));
        ((n) N0()).f33967e.addTextChangedListener(new b(this));
        EditText editText = ((n) N0()).f33967e.getEditText();
        if (editText != null) {
            editText.setOnFocusChangeListener(new g2(this));
        }
        ((n) N0()).f33965c.getActionSwitch().setOnUserCheckedChangeListener(new c(this));
        TPTextField tPTextField = ((n) N0()).f33967e;
        ProfileInfo profileInfo = D1().g0().getProfileInfo();
        String str = null;
        tPTextField.setText(profileInfo != null ? profileInfo.getProfileName() : null);
        IPTVInfo iptvInfo = D1().g0().getIptvInfo();
        if (iptvInfo != null) {
            str = iptvInfo.getType();
        }
        if (!f0.g(str, "normal") || !D1().D0()) {
            z10 = true;
        }
        this.f31517q = z10;
        ((n) N0()).f33965c.setActionChecked(this.f31517q);
    }

    /* access modifiers changed from: private */
    public static final void G1(InternetProfileNameFragment internetProfileNameFragment, View view, boolean z10) {
        f0.p(internetProfileNameFragment, "this$0");
        if (!z10) {
            internetProfileNameFragment.C1();
            internetProfileNameFragment.J1();
        }
    }

    private final boolean H1() {
        String str = this.f31516p;
        ProfileInfo profileInfo = D1().g0().getProfileInfo();
        return !f0.g(str, profileInfo != null ? profileInfo.getProfileName() : null) && !TextUtils.isEmpty(this.f31516p);
    }

    /* access modifiers changed from: private */
    public final void J1() {
        ((n) N0()).f33968f.setEndOptionEnable(H1());
    }

    public static final /* synthetic */ n x1(InternetProfileNameFragment internetProfileNameFragment) {
        return (n) internetProfileNameFragment.N0();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: B1 */
    public n q0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        n d10 = n.d(layoutInflater.cloneInContext(new d((Context) requireActivity(), b.p.ThemeOverlay_TPDesign_BottomSheetDialog)), viewGroup, false);
        f0.o(d10, "inflate(modalInflater, container, false)");
        return d10;
    }

    @NotNull
    public final z E1() {
        z zVar = this.f31518r;
        if (zVar != null) {
            return zVar;
        }
        f0.S("viewModelFactoryBuilder");
        return null;
    }

    public final void I1(@NotNull z zVar) {
        f0.p(zVar, "<set-?>");
        this.f31518r = zVar;
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        F1();
    }
}
