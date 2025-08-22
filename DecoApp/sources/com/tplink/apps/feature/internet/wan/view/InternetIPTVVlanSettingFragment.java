package com.tplink.apps.feature.internet.wan.view;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.Fragment;
import com.tplink.apps.data.internet.wan.model.IPTVInfo;
import com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile;
import com.tplink.apps.data.internet.wan.model.ProfileInfo;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.internet.c;
import com.tplink.apps.feature.internet.wan.viewmodel.InternetProfileSettingViewModel;
import com.tplink.apps.feature.internet.wan.viewmodel.z;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.dialog.b;
import com.tplink.design.snackbar.TPSnackBar;
import com.tplink.design.text.TPTextField;
import com.tplink.design.topbar.TPTopBar;
import dagger.hilt.android.AndroidEntryPoint;
import gm.l;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import o7.j;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;
import sb.d;

@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b:\u0010;J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\u0019\u0010\b\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\nH\u0002J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\rH\u0002J\b\u0010\u0010\u001a\u00020\u0003H\u0002J\b\u0010\u0011\u001a\u00020\u0006H\u0002J\b\u0010\u0012\u001a\u00020\u0006H\u0002J\b\u0010\u0013\u001a\u00020\u0006H\u0002J\b\u0010\u0014\u001a\u00020\u0006H\u0002J\b\u0010\u0015\u001a\u00020\u0006H\u0002J\b\u0010\u0016\u001a\u00020\u0006H\u0002J\b\u0010\u0017\u001a\u00020\u0006H\u0002J\u001b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001d\u001a\u0004\u0018\u00010\n2\u0006\u0010\u001c\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\b\u0010\u001f\u001a\u00020\u0003H\u0002J$\u0010&\u001a\u00020\u00022\u0006\u0010!\u001a\u00020 2\b\u0010#\u001a\u0004\u0018\u00010\"2\b\u0010%\u001a\u0004\u0018\u00010$H\u0014J\u0012\u0010'\u001a\u00020\u00032\b\u0010%\u001a\u0004\u0018\u00010$H\u0014R\u001b\u0010-\u001a\u00020(8BX\u0002¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0014\u00101\u001a\u00020.8\u0002X\u0004¢\u0006\u0006\n\u0004\b/\u00100R\"\u00109\u001a\u0002028\u0006@\u0006X.¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108¨\u0006<"}, d2 = {"Lcom/tplink/apps/feature/internet/wan/view/InternetIPTVVlanSettingFragment;", "Lcom/tplink/apps/architecture/BaseMvvmFragment;", "Lo7/j;", "Lkotlin/d1;", "P1", "d2", "", "success", "O1", "(Ljava/lang/Boolean;)V", "", "errorCode", "a2", "Lcom/tplink/apps/data/internet/wan/model/InternetMultiWanProfile;", "profile", "b2", "g2", "J1", "V1", "L1", "K1", "W1", "X1", "U1", "param", "", "h2", "(Ljava/lang/Integer;)Ljava/lang/String;", "s", "H1", "(Ljava/lang/String;)Ljava/lang/Integer;", "Y1", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "I1", "l1", "Lcom/tplink/apps/feature/internet/wan/viewmodel/InternetProfileSettingViewModel;", "o", "Lkotlin/p;", "M1", "()Lcom/tplink/apps/feature/internet/wan/viewmodel/InternetProfileSettingViewModel;", "mViewModel", "Lcom/tplink/apps/data/internet/wan/model/IPTVInfo;", "p", "Lcom/tplink/apps/data/internet/wan/model/IPTVInfo;", "cacheIPTVInfo", "Lcom/tplink/apps/feature/internet/wan/viewmodel/z;", "q", "Lcom/tplink/apps/feature/internet/wan/viewmodel/z;", "N1", "()Lcom/tplink/apps/feature/internet/wan/viewmodel/z;", "Z1", "(Lcom/tplink/apps/feature/internet/wan/viewmodel/z;)V", "viewModelFactoryBuilder", "<init>", "()V", "internet_release"}, k = 1, mv = {1, 7, 1})
@AndroidEntryPoint
public final class InternetIPTVVlanSettingFragment extends Hilt_InternetIPTVVlanSettingFragment<j> {

    /* renamed from: r  reason: collision with root package name */
    private static sb.c f31409r;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final p f31410o = r.a(new InternetIPTVVlanSettingFragment$mViewModel$2(this));
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    public final IPTVInfo f31411p = new IPTVInfo((Boolean) null, (Boolean) null, (String) null, (Integer) null, (Integer) null, (Boolean) null, (List) null, 127, (u) null);
    @Inject

    /* renamed from: q  reason: collision with root package name */
    public z f31412q;

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\u0005"}, d2 = {"com/tplink/apps/feature/internet/wan/view/InternetIPTVVlanSettingFragment$a", "Lcom/tplink/design/topbar/TPTopBar$c;", "Lkotlin/d1;", "a", "b", "internet_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements TPTopBar.c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ InternetIPTVVlanSettingFragment f31413a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ boolean f31414b;

        a(InternetIPTVVlanSettingFragment internetIPTVVlanSettingFragment, boolean z10) {
            this.f31413a = internetIPTVVlanSettingFragment;
            this.f31414b = z10;
        }

        public void a() {
            com.tplink.apps.extensions.inputmethod.a.c(this.f31413a.requireContext(), this.f31413a.requireView().getWindowToken());
            if (this.f31413a.J1()) {
                this.f31413a.Y1();
            } else {
                this.f31413a.g2();
            }
        }

        public void b() {
            com.tplink.apps.extensions.inputmethod.a.c(this.f31413a.requireContext(), this.f31413a.requireView().getWindowToken());
            if (this.f31414b) {
                this.f31413a.M1().V0(0);
            } else {
                this.f31413a.M1().U0(true);
            }
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/apps/feature/internet/wan/view/InternetIPTVVlanSettingFragment$b", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lkotlin/d1;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "internet_release"}, k = 1, mv = {1, 7, 1})
    public static final class b implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ InternetIPTVVlanSettingFragment f31415a;

        b(InternetIPTVVlanSettingFragment internetIPTVVlanSettingFragment) {
            this.f31415a = internetIPTVVlanSettingFragment;
        }

        public void afterTextChanged(@Nullable Editable editable) {
            if (!TextUtils.isEmpty(InternetIPTVVlanSettingFragment.D1(this.f31415a).f33938c.getError())) {
                InternetIPTVVlanSettingFragment.D1(this.f31415a).f33938c.setError((CharSequence) null);
            }
            IPTVInfo B1 = this.f31415a.f31411p;
            InternetIPTVVlanSettingFragment internetIPTVVlanSettingFragment = this.f31415a;
            B1.setId(internetIPTVVlanSettingFragment.H1(InternetIPTVVlanSettingFragment.D1(internetIPTVVlanSettingFragment).f33938c.getText()));
            this.f31415a.g2();
        }

        public void beforeTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/apps/feature/internet/wan/view/InternetIPTVVlanSettingFragment$c", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lkotlin/d1;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "internet_release"}, k = 1, mv = {1, 7, 1})
    public static final class c implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ InternetIPTVVlanSettingFragment f31416a;

        c(InternetIPTVVlanSettingFragment internetIPTVVlanSettingFragment) {
            this.f31416a = internetIPTVVlanSettingFragment;
        }

        public void afterTextChanged(@Nullable Editable editable) {
            if (!TextUtils.isEmpty(InternetIPTVVlanSettingFragment.D1(this.f31416a).f33939d.getError())) {
                InternetIPTVVlanSettingFragment.D1(this.f31416a).f33939d.setError((CharSequence) null);
            }
            IPTVInfo B1 = this.f31416a.f31411p;
            InternetIPTVVlanSettingFragment internetIPTVVlanSettingFragment = this.f31416a;
            B1.setPriority(internetIPTVVlanSettingFragment.H1(InternetIPTVVlanSettingFragment.D1(internetIPTVVlanSettingFragment).f33939d.getText()));
            this.f31416a.g2();
        }

        public void beforeTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    public static final /* synthetic */ j D1(InternetIPTVVlanSettingFragment internetIPTVVlanSettingFragment) {
        return (j) internetIPTVVlanSettingFragment.N0();
    }

    /* access modifiers changed from: private */
    public final Integer H1(String str) {
        try {
            return Integer.valueOf(Integer.parseInt(str));
        } catch (NumberFormatException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    /* access modifiers changed from: private */
    public final boolean J1() {
        return L1() && K1();
    }

    private final boolean K1() {
        String str;
        boolean W1 = W1();
        TPTextField tPTextField = ((j) N0()).f33938c;
        if (W1) {
            str = null;
        } else {
            str = getString(c.d.mp_wl_value_range_error, 1, 4094);
        }
        tPTextField.setError((CharSequence) str);
        return W1;
    }

    private final boolean L1() {
        String str;
        boolean W1 = W1();
        TPTextField tPTextField = ((j) N0()).f33939d;
        if (W1) {
            str = null;
        } else {
            str = getString(c.d.mp_wl_value_range_error, 0, 7);
        }
        tPTextField.setError((CharSequence) str);
        return W1;
    }

    /* access modifiers changed from: private */
    public final InternetProfileSettingViewModel M1() {
        return (InternetProfileSettingViewModel) this.f31410o.getValue();
    }

    /* access modifiers changed from: private */
    public final void O1(Boolean bool) {
        TPTopBar tPTopBar;
        boolean z10;
        if (bool == null) {
            b.a aVar = com.tplink.design.dialog.b.f46261a;
            Context requireContext = requireContext();
            f0.o(requireContext, "requireContext()");
            b.a.A(aVar, requireContext, (Integer) null, (CharSequence) null, (Integer) null, 14, (Object) null);
            tPTopBar = ((j) N0()).f33943h;
            z10 = false;
        } else if (f0.g(bool, Boolean.TRUE)) {
            b.a aVar2 = com.tplink.design.dialog.b.f46261a;
            aVar2.d();
            Context requireContext2 = requireContext();
            f0.o(requireContext2, "requireContext()");
            b.a.I(aVar2, requireContext2, (Integer) null, (CharSequence) null, 6, (Object) null);
            return;
        } else if (f0.g(bool, Boolean.FALSE)) {
            com.tplink.design.dialog.b.f46261a.d();
            a2(M1().j0());
            tPTopBar = ((j) N0()).f33943h;
            z10 = true;
        } else {
            return;
        }
        tPTopBar.setEndOptionEnable(z10);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:52:0x0227, code lost:
        if (kotlin.jvm.internal.f0.g(r1, r5) == false) goto L_0x022b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void P1() {
        /*
            r8 = this;
            com.tplink.apps.feature.internet.wan.viewmodel.InternetProfileSettingViewModel r0 = r8.M1()
            boolean r0 = r0.o0()
            com.tplink.apps.feature.internet.wan.viewmodel.InternetProfileSettingViewModel r1 = r8.M1()
            boolean r1 = r1.H0()
            java.lang.String r2 = "viewBinding.mpProfileNameCv"
            r3 = 8
            r4 = 0
            r5 = 0
            t1.c r6 = r8.N0()
            o7.j r6 = (o7.j) r6
            com.tplink.design.topbar.TPTopBar r6 = r6.f33943h
            if (r0 == 0) goto L_0x004e
            int r7 = com.tplink.apps.feature.internet.c.d.mp_wl_new_profile
            r6.setTitle((int) r7)
            t1.c r6 = r8.N0()
            o7.j r6 = (o7.j) r6
            com.tplink.design.topbar.TPTopBar r6 = r6.f33943h
            int r7 = com.tplink.apps.design.c.f.mp_svg_nav_arrow_start
            r6.setStartOptionIcon((int) r7)
            t1.c r6 = r8.N0()
            o7.j r6 = (o7.j) r6
            com.tplink.design.topbar.TPTopBar r6 = r6.f33943h
            int r7 = com.tplink.apps.design.c.k.common_save
            r6.setEndOptionText((int) r7)
            t1.c r6 = r8.N0()
            o7.j r6 = (o7.j) r6
            com.tplink.design.card.TPConstraintCardView r6 = r6.f33941f
            kotlin.jvm.internal.f0.o(r6, r2)
            r6.setVisibility(r3)
            goto L_0x00bc
        L_0x004e:
            com.tplink.apps.feature.internet.wan.viewmodel.InternetProfileSettingViewModel r7 = r8.M1()
            com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile r7 = r7.g0()
            com.tplink.apps.data.internet.wan.model.ProfileInfo r7 = r7.getProfileInfo()
            if (r7 == 0) goto L_0x0061
            java.lang.String r7 = r7.getProfileName()
            goto L_0x0062
        L_0x0061:
            r7 = r5
        L_0x0062:
            r6.setTitle((java.lang.String) r7)
            t1.c r6 = r8.N0()
            o7.j r6 = (o7.j) r6
            com.tplink.design.topbar.TPTopBar r6 = r6.f33943h
            int r7 = com.tplink.apps.design.c.f.mp_svg_nav_cross
            r6.setStartOptionIcon((int) r7)
            t1.c r6 = r8.N0()
            o7.j r6 = (o7.j) r6
            com.tplink.design.topbar.TPTopBar r6 = r6.f33943h
            int r7 = com.tplink.apps.design.c.k.common_save
            r6.setEndOptionText((int) r7)
            t1.c r6 = r8.N0()
            o7.j r6 = (o7.j) r6
            com.tplink.design.card.TPConstraintCardView r6 = r6.f33941f
            kotlin.jvm.internal.f0.o(r6, r2)
            r6.setVisibility(r4)
            t1.c r2 = r8.N0()
            o7.j r2 = (o7.j) r2
            com.tplink.design.card.TPConstraintCardView r2 = r2.f33941f
            com.tplink.apps.feature.internet.wan.view.n r6 = new com.tplink.apps.feature.internet.wan.view.n
            r6.<init>(r8)
            r2.setOnClickListener(r6)
            t1.c r2 = r8.N0()
            o7.j r2 = (o7.j) r2
            com.tplink.design.list.TPTwoLineItemView r2 = r2.f33942g
            com.tplink.apps.feature.internet.wan.viewmodel.InternetProfileSettingViewModel r6 = r8.M1()
            com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile r6 = r6.g0()
            com.tplink.apps.data.internet.wan.model.ProfileInfo r6 = r6.getProfileInfo()
            if (r6 == 0) goto L_0x00b8
            java.lang.String r6 = r6.getProfileName()
            goto L_0x00b9
        L_0x00b8:
            r6 = r5
        L_0x00b9:
            r2.setContentText((java.lang.String) r6)
        L_0x00bc:
            t1.c r2 = r8.N0()
            o7.j r2 = (o7.j) r2
            com.tplink.design.topbar.TPTopBar r2 = r2.f33943h
            com.tplink.apps.feature.internet.wan.view.InternetIPTVVlanSettingFragment$a r6 = new com.tplink.apps.feature.internet.wan.view.InternetIPTVVlanSettingFragment$a
            r6.<init>(r8, r0)
            r2.setActionListener(r6)
            t1.c r0 = r8.N0()
            o7.j r0 = (o7.j) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33942g
            com.tplink.apps.feature.internet.wan.viewmodel.InternetProfileSettingViewModel r2 = r8.M1()
            com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile r2 = r2.g0()
            com.tplink.apps.data.internet.wan.model.ProfileInfo r2 = r2.getProfileInfo()
            if (r2 == 0) goto L_0x00e7
            java.lang.String r2 = r2.getProfileName()
            goto L_0x00e8
        L_0x00e7:
            r2 = r5
        L_0x00e8:
            r0.setContentText((java.lang.String) r2)
            com.tplink.apps.feature.internet.wan.viewmodel.InternetProfileSettingViewModel r0 = r8.M1()
            com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile r0 = r0.g0()
            com.tplink.apps.data.internet.wan.model.IPTVInfo r0 = r0.getIptvInfo()
            if (r0 == 0) goto L_0x011f
            t1.c r2 = r8.N0()
            o7.j r2 = (o7.j) r2
            com.tplink.design.text.TPTextField r2 = r2.f33938c
            java.lang.Integer r6 = r0.getId()
            java.lang.String r6 = r8.h2(r6)
            r2.setText(r6)
            t1.c r2 = r8.N0()
            o7.j r2 = (o7.j) r2
            com.tplink.design.text.TPTextField r2 = r2.f33939d
            java.lang.Integer r6 = r0.getPriority()
            java.lang.String r6 = r8.h2(r6)
            r2.setText(r6)
        L_0x011f:
            t1.c r2 = r8.N0()
            o7.j r2 = (o7.j) r2
            com.tplink.design.text.TPTextField r2 = r2.f33938c
            r6 = r1 ^ 1
            r2.setEnabled(r6)
            t1.c r2 = r8.N0()
            o7.j r2 = (o7.j) r2
            com.tplink.design.card.TPConstraintCardView r2 = r2.f33941f
            r6 = r1 ^ 1
            r2.setEnabled(r6)
            t1.c r2 = r8.N0()
            o7.j r2 = (o7.j) r2
            com.tplink.design.text.TPTextField r2 = r2.f33939d
            r6 = r1 ^ 1
            r2.setEnabled(r6)
            r2 = 1
            if (r1 == 0) goto L_0x0178
            t1.c r1 = r8.N0()
            o7.j r1 = (o7.j) r1
            com.tplink.design.topbar.TPTopBar r1 = r1.f33943h
            r1.setEndOptionVisible(r4)
            t1.c r1 = r8.N0()
            o7.j r1 = (o7.j) r1
            com.tplink.design.card.TPConstraintCardView r1 = r1.f33940e
            java.lang.String r6 = "viewBinding.mpProfileIptvVlanCv"
            kotlin.jvm.internal.f0.o(r1, r6)
            if (r0 == 0) goto L_0x0168
            java.lang.String r0 = r0.getType()
            goto L_0x0169
        L_0x0168:
            r0 = r5
        L_0x0169:
            java.lang.String r6 = "bridge"
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r6)
            r0 = r0 ^ r2
            if (r0 == 0) goto L_0x0174
            r0 = r4
            goto L_0x0175
        L_0x0174:
            r0 = r3
        L_0x0175:
            r1.setVisibility(r0)
        L_0x0178:
            t1.c r0 = r8.N0()
            o7.j r0 = (o7.j) r0
            com.tplink.design.text.TPTextField r0 = r0.f33938c
            com.tplink.apps.feature.internet.wan.view.InternetIPTVVlanSettingFragment$b r1 = new com.tplink.apps.feature.internet.wan.view.InternetIPTVVlanSettingFragment$b
            r1.<init>(r8)
            r0.addTextChangedListener(r1)
            t1.c r0 = r8.N0()
            o7.j r0 = (o7.j) r0
            com.tplink.design.text.TPTextField r0 = r0.f33939d
            com.tplink.apps.feature.internet.wan.view.InternetIPTVVlanSettingFragment$c r1 = new com.tplink.apps.feature.internet.wan.view.InternetIPTVVlanSettingFragment$c
            r1.<init>(r8)
            r0.addTextChangedListener(r1)
            t1.c r0 = r8.N0()
            o7.j r0 = (o7.j) r0
            com.tplink.design.text.TPTextField r0 = r0.f33938c
            android.widget.EditText r0 = r0.getEditText()
            if (r0 == 0) goto L_0x01ae
            com.tplink.apps.feature.internet.wan.view.o r1 = new com.tplink.apps.feature.internet.wan.view.o
            r1.<init>(r8)
            r0.setOnFocusChangeListener(r1)
        L_0x01ae:
            t1.c r0 = r8.N0()
            o7.j r0 = (o7.j) r0
            com.tplink.design.text.TPTextField r0 = r0.f33939d
            android.widget.EditText r0 = r0.getEditText()
            if (r0 == 0) goto L_0x01c4
            com.tplink.apps.feature.internet.wan.view.p r1 = new com.tplink.apps.feature.internet.wan.view.p
            r1.<init>(r8)
            r0.setOnFocusChangeListener(r1)
        L_0x01c4:
            t1.c r0 = r8.N0()
            o7.j r0 = (o7.j) r0
            android.widget.Button r0 = r0.f33937b
            com.tplink.apps.feature.internet.wan.view.q r1 = new com.tplink.apps.feature.internet.wan.view.q
            r1.<init>(r8)
            r0.setOnClickListener(r1)
            t1.c r0 = r8.N0()
            o7.j r0 = (o7.j) r0
            android.widget.Button r0 = r0.f33937b
            java.lang.String r1 = "viewBinding.mpDeleteProfileBtn"
            kotlin.jvm.internal.f0.o(r0, r1)
            com.tplink.apps.feature.internet.wan.viewmodel.InternetProfileSettingViewModel r1 = r8.M1()
            boolean r1 = r1.H0()
            if (r1 != 0) goto L_0x022a
            com.tplink.apps.feature.internet.wan.viewmodel.InternetProfileSettingViewModel r1 = r8.M1()
            boolean r1 = r1.o0()
            if (r1 != 0) goto L_0x022a
            com.tplink.apps.feature.internet.wan.viewmodel.InternetProfileSettingViewModel r1 = r8.M1()
            com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile r1 = r1.g0()
            com.tplink.apps.data.internet.wan.model.ProfileInfo r1 = r1.getProfileInfo()
            if (r1 == 0) goto L_0x0208
            java.lang.String r1 = r1.getProfileId()
            goto L_0x0209
        L_0x0208:
            r1 = r5
        L_0x0209:
            com.tplink.apps.feature.internet.wan.viewmodel.InternetProfileSettingViewModel r6 = r8.M1()
            com.tplink.apps.data.internet.wan.model.e r6 = r6.f0()
            if (r6 == 0) goto L_0x0223
            com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile r6 = r6.n()
            if (r6 == 0) goto L_0x0223
            com.tplink.apps.data.internet.wan.model.ProfileInfo r6 = r6.getProfileInfo()
            if (r6 == 0) goto L_0x0223
            java.lang.String r5 = r6.getProfileId()
        L_0x0223:
            boolean r1 = kotlin.jvm.internal.f0.g(r1, r5)
            if (r1 != 0) goto L_0x022a
            goto L_0x022b
        L_0x022a:
            r2 = r4
        L_0x022b:
            if (r2 == 0) goto L_0x022e
            r3 = r4
        L_0x022e:
            r0.setVisibility(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.internet.wan.view.InternetIPTVVlanSettingFragment.P1():void");
    }

    /* access modifiers changed from: private */
    public static final void Q1(InternetIPTVVlanSettingFragment internetIPTVVlanSettingFragment, View view) {
        if (f31409r == null) {
            f31409r = new sb.c();
        }
        if (!f31409r.b(d.b("com/tplink/apps/feature/internet/wan/view/InternetIPTVVlanSettingFragment", "initView$lambda$0", new Object[]{view}))) {
            f0.p(internetIPTVVlanSettingFragment, "this$0");
            internetIPTVVlanSettingFragment.M1().V0(2);
        }
    }

    /* access modifiers changed from: private */
    public static final void R1(InternetIPTVVlanSettingFragment internetIPTVVlanSettingFragment, View view, boolean z10) {
        f0.p(internetIPTVVlanSettingFragment, "this$0");
        if (!z10) {
            internetIPTVVlanSettingFragment.K1();
            internetIPTVVlanSettingFragment.g2();
        }
    }

    /* access modifiers changed from: private */
    public static final void S1(InternetIPTVVlanSettingFragment internetIPTVVlanSettingFragment, View view, boolean z10) {
        f0.p(internetIPTVVlanSettingFragment, "this$0");
        if (!z10) {
            internetIPTVVlanSettingFragment.L1();
            internetIPTVVlanSettingFragment.g2();
        }
    }

    /* access modifiers changed from: private */
    public static final void T1(InternetIPTVVlanSettingFragment internetIPTVVlanSettingFragment, View view) {
        if (f31409r == null) {
            f31409r = new sb.c();
        }
        if (!f31409r.b(d.b("com/tplink/apps/feature/internet/wan/view/InternetIPTVVlanSettingFragment", "initView$lambda$4", new Object[]{view}))) {
            f0.p(internetIPTVVlanSettingFragment, "this$0");
            internetIPTVVlanSettingFragment.b2(internetIPTVVlanSettingFragment.M1().g0());
        }
    }

    private final boolean U1() {
        Integer id2 = this.f31411p.getId();
        IPTVInfo iptvInfo = M1().g0().getIptvInfo();
        Integer num = null;
        if (f0.g(id2, iptvInfo != null ? iptvInfo.getId() : null)) {
            Integer priority = this.f31411p.getPriority();
            IPTVInfo iptvInfo2 = M1().g0().getIptvInfo();
            if (iptvInfo2 != null) {
                num = iptvInfo2.getPriority();
            }
            return !f0.g(priority, num);
        }
    }

    private final boolean V1() {
        return W1() && X1();
    }

    private final boolean W1() {
        return !TextUtils.isEmpty(((j) N0()).f33938c.getText()) && Integer.parseInt(((j) N0()).f33938c.getText()) >= 1 && Integer.parseInt(((j) N0()).f33938c.getText()) <= 4094;
    }

    private final boolean X1() {
        return !TextUtils.isEmpty(((j) N0()).f33939d.getText()) && Integer.parseInt(((j) N0()).f33939d.getText()) >= 0 && Integer.parseInt(((j) N0()).f33939d.getText()) <= 7;
    }

    /* access modifiers changed from: private */
    public final void Y1() {
        boolean o02 = M1().o0();
        this.f31411p.setType("normal");
        M1().d1(true, this.f31411p);
        if (o02) {
            M1().t(false);
        } else {
            M1().Q0();
        }
    }

    private final void a2(int i10) {
        Fragment requireParentFragment = requireParentFragment();
        f0.n(requireParentFragment, "null cannot be cast to non-null type com.tplink.design.bottomsheet.TPModalBottomSheet");
        TPSnackBar.Companion companion = TPSnackBar.f46707y;
        Window window = ((TPModalBottomSheet) requireParentFragment).requireDialog().getWindow();
        f0.m(window);
        View decorView = window.getDecorView();
        f0.o(decorView, "parent.requireDialog().window!!.decorView");
        String string = getString(r7.a.b(i10));
        f0.o(string, "getString(errorCode.getErrorToastResourceId())");
        companion.b(decorView, string, InternetIPTVVlanSettingFragment$showErrorToast$1.f31417a);
    }

    private final void b2(InternetMultiWanProfile internetMultiWanProfile) {
        new x2.b(requireContext(), b.p.ThemeOverlay_TPDesign_Dialog_Error).B(c.k.common_delete, new m(this, internetMultiWanProfile)).r(c.k.common_cancel, (DialogInterface.OnClickListener) null).n(getString(c.d.mp_wl_delete_profile_warning)).O();
    }

    /* access modifiers changed from: private */
    public static final void c2(InternetIPTVVlanSettingFragment internetIPTVVlanSettingFragment, InternetMultiWanProfile internetMultiWanProfile, DialogInterface dialogInterface, int i10) {
        String str;
        f0.p(internetIPTVVlanSettingFragment, "this$0");
        f0.p(internetMultiWanProfile, "$profile");
        InternetProfileSettingViewModel M1 = internetIPTVVlanSettingFragment.M1();
        ProfileInfo profileInfo = internetMultiWanProfile.getProfileInfo();
        if (profileInfo == null || (str = profileInfo.getProfileId()) == null) {
            str = "";
        }
        M1.X0(str);
        internetIPTVVlanSettingFragment.M1().U0(false);
    }

    private final void d2() {
        M1().k0().j(getViewLifecycleOwner(), new r(new InternetIPTVVlanSettingFragment$subscribeToViewModel$1(this)));
        M1().Q().j(getViewLifecycleOwner(), new s(new InternetIPTVVlanSettingFragment$subscribeToViewModel$2(this)));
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
    public final void g2() {
        ((j) N0()).f33943h.setEndOptionEnable(V1() && U1());
    }

    private final String h2(Integer num) {
        int intValue;
        if (num == null || (intValue = num.intValue()) == -1) {
            return null;
        }
        return String.valueOf(intValue);
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: I1 */
    public j q0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        j d10 = j.d(layoutInflater.cloneInContext(new androidx.appcompat.view.d((Context) requireActivity(), b.p.ThemeOverlay_TPDesign_BottomSheetDialog)), viewGroup, false);
        f0.o(d10, "inflate(modalInflater, container, false)");
        return d10;
    }

    @NotNull
    public final z N1() {
        z zVar = this.f31412q;
        if (zVar != null) {
            return zVar;
        }
        f0.S("viewModelFactoryBuilder");
        return null;
    }

    public final void Z1(@NotNull z zVar) {
        f0.p(zVar, "<set-?>");
        this.f31412q = zVar;
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        P1();
        d2();
    }
}
