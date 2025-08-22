package com.tplink.apps.feature.iptv.multiwan.view;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.recyclerview.widget.ConcatAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.Scopes;
import com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile;
import com.tplink.apps.data.internet.wan.model.ProfileInfo;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.internet.c;
import com.tplink.apps.feature.internet.wan.view.InternetProfileContainerFragment;
import com.tplink.apps.feature.iptv.c;
import com.tplink.apps.feature.iptv.multiwan.viewmodel.IPTVMultiWanParamViewModel;
import com.tplink.apps.feature.iptv.multiwan.viewmodel.IPTVMultiWanProfileViewModel;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.menu.TPPopupMenu;
import com.tplink.design.snackbar.TPSnackBar;
import dagger.hilt.android.AndroidEntryPoint;
import gm.l;
import java.io.Serializable;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p7.e;
import pb.b;
import t7.g;
import u7.d;

@AndroidEntryPoint
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u0000 F2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001GB\u0007¢\u0006\u0004\bD\u0010EJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0003H\u0002J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\bH\u0002J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\bH\u0002J\"\u0010\u000f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002J\u0018\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\bH\u0002J\u0010\u0010\u0013\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\bH\u0002J\b\u0010\u0014\u001a\u00020\u0003H\u0002J\u0019\u0010\u0016\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\n\u0010\u0018\u001a\u0004\u0018\u00010\bH\u0002J$\u0010\u001f\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0014J\u0012\u0010 \u001a\u00020\u00032\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0014R\u001b\u0010&\u001a\u00020!8BX\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u001b\u0010+\u001a\u00020'8BX\u0002¢\u0006\f\n\u0004\b(\u0010#\u001a\u0004\b)\u0010*R\u001b\u00100\u001a\u00020,8BX\u0002¢\u0006\f\n\u0004\b-\u0010#\u001a\u0004\b.\u0010/R\u001b\u00105\u001a\u0002018BX\u0002¢\u0006\f\n\u0004\b2\u0010#\u001a\u0004\b3\u00104R\u001b\u00108\u001a\u00020,8BX\u0002¢\u0006\f\n\u0004\b6\u0010#\u001a\u0004\b7\u0010/R\u001b\u0010;\u001a\u0002018BX\u0002¢\u0006\f\n\u0004\b9\u0010#\u001a\u0004\b:\u00104R\u001b\u0010@\u001a\u00020<8BX\u0002¢\u0006\f\n\u0004\b=\u0010#\u001a\u0004\b>\u0010?R\u0018\u0010C\u001a\u0004\u0018\u00010A8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010B¨\u0006H"}, d2 = {"Lcom/tplink/apps/feature/iptv/multiwan/view/IPTVMultiWanProfileFragment;", "Lcom/tplink/apps/architecture/BaseMvvmFragment;", "Lt7/g;", "Lkotlin/d1;", "O1", "d2", "m2", "X1", "Lcom/tplink/apps/data/internet/wan/model/InternetMultiWanProfile;", "profile", "Y1", "Z1", "", "isCreate", "isReadOnly", "a2", "Landroid/view/View;", "v", "j2", "h2", "l2", "result", "c2", "(Ljava/lang/Boolean;)V", "W1", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "N1", "l1", "Lcom/tplink/apps/feature/iptv/multiwan/viewmodel/IPTVMultiWanProfileViewModel;", "o", "Lkotlin/p;", "V1", "()Lcom/tplink/apps/feature/iptv/multiwan/viewmodel/IPTVMultiWanProfileViewModel;", "mViewModel", "Lcom/tplink/apps/feature/iptv/multiwan/viewmodel/IPTVMultiWanParamViewModel;", "p", "U1", "()Lcom/tplink/apps/feature/iptv/multiwan/viewmodel/IPTVMultiWanParamViewModel;", "mParamViewModel", "Lp7/g;", "q", "T1", "()Lp7/g;", "mISPTitleAdapter", "Lu7/d;", "r", "S1", "()Lu7/d;", "mISPAdapter", "s", "R1", "mCustomTitleAdapter", "t", "Q1", "mCustomAdapter", "Lp7/e;", "u", "P1", "()Lp7/e;", "mAddProfileAdapter", "", "Ljava/lang/String;", "connectedProfileId", "<init>", "()V", "w", "a", "iptv_release"}, k = 1, mv = {1, 7, 1})
public final class IPTVMultiWanProfileFragment extends Hilt_IPTVMultiWanProfileFragment<g> {
    @NotNull

    /* renamed from: w  reason: collision with root package name */
    public static final a f31744w = new a((u) null);

    /* renamed from: x  reason: collision with root package name */
    private static sb.c f31745x;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final p f31746o;
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    private final p f31747p = FragmentViewModelLazyKt.h(this, n0.d(IPTVMultiWanParamViewModel.class), new IPTVMultiWanProfileFragment$special$$inlined$activityViewModels$default$1(this), new IPTVMultiWanProfileFragment$special$$inlined$activityViewModels$default$2((gm.a) null, this), new IPTVMultiWanProfileFragment$special$$inlined$activityViewModels$default$3(this));
    @NotNull

    /* renamed from: q  reason: collision with root package name */
    private final p f31748q = r.a(new IPTVMultiWanProfileFragment$mISPTitleAdapter$2(this));
    @NotNull

    /* renamed from: r  reason: collision with root package name */
    private final p f31749r = r.a(IPTVMultiWanProfileFragment$mISPAdapter$2.f31759a);
    @NotNull

    /* renamed from: s  reason: collision with root package name */
    private final p f31750s = r.a(new IPTVMultiWanProfileFragment$mCustomTitleAdapter$2(this));
    @NotNull

    /* renamed from: t  reason: collision with root package name */
    private final p f31751t = r.a(IPTVMultiWanProfileFragment$mCustomAdapter$2.f31758a);
    @NotNull

    /* renamed from: u  reason: collision with root package name */
    private final p f31752u = r.a(IPTVMultiWanProfileFragment$mAddProfileAdapter$2.f31757a);
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: v  reason: collision with root package name */
    public String f31753v;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¨\u0006\b"}, d2 = {"Lcom/tplink/apps/feature/iptv/multiwan/view/IPTVMultiWanProfileFragment$a;", "", "Lcom/tplink/apps/data/internet/wan/model/InternetMultiWanProfile;", "profile", "Lcom/tplink/apps/feature/iptv/multiwan/view/IPTVMultiWanProfileFragment;", "a", "<init>", "()V", "iptv_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final IPTVMultiWanProfileFragment a(@Nullable InternetMultiWanProfile internetMultiWanProfile) {
            Bundle bundle = new Bundle();
            bundle.putSerializable(IPTVMultiWanProfileActivity.Y, internetMultiWanProfile);
            IPTVMultiWanProfileFragment iPTVMultiWanProfileFragment = new IPTVMultiWanProfileFragment();
            iPTVMultiWanProfileFragment.setArguments(bundle);
            return iPTVMultiWanProfileFragment;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0007"}, d2 = {"com/tplink/apps/feature/iptv/multiwan/view/IPTVMultiWanProfileFragment$b", "Lu7/d$b;", "Lcom/tplink/apps/data/internet/wan/model/InternetMultiWanProfile;", "profile", "Lkotlin/d1;", "a", "b", "iptv_release"}, k = 1, mv = {1, 7, 1})
    public static final class b implements d.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ IPTVMultiWanProfileFragment f31754a;

        b(IPTVMultiWanProfileFragment iPTVMultiWanProfileFragment) {
            this.f31754a = iPTVMultiWanProfileFragment;
        }

        public void a(@NotNull InternetMultiWanProfile internetMultiWanProfile) {
            f0.p(internetMultiWanProfile, Scopes.PROFILE);
            this.f31754a.Q1().g();
            this.f31754a.U1().p(this.f31754a.W1());
        }

        public void b(@NotNull InternetMultiWanProfile internetMultiWanProfile) {
            f0.p(internetMultiWanProfile, Scopes.PROFILE);
            this.f31754a.Z1(internetMultiWanProfile);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0007"}, d2 = {"com/tplink/apps/feature/iptv/multiwan/view/IPTVMultiWanProfileFragment$c", "Lu7/d$b;", "Lcom/tplink/apps/data/internet/wan/model/InternetMultiWanProfile;", "profile", "Lkotlin/d1;", "a", "b", "iptv_release"}, k = 1, mv = {1, 7, 1})
    public static final class c implements d.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ IPTVMultiWanProfileFragment f31755a;

        c(IPTVMultiWanProfileFragment iPTVMultiWanProfileFragment) {
            this.f31755a = iPTVMultiWanProfileFragment;
        }

        public void a(@NotNull InternetMultiWanProfile internetMultiWanProfile) {
            f0.p(internetMultiWanProfile, Scopes.PROFILE);
            this.f31755a.S1().g();
            this.f31755a.U1().p(this.f31755a.W1());
        }

        public void b(@NotNull InternetMultiWanProfile internetMultiWanProfile) {
            f0.p(internetMultiWanProfile, Scopes.PROFILE);
            this.f31755a.Y1(internetMultiWanProfile);
        }
    }

    public IPTVMultiWanProfileFragment() {
        p c10 = r.c(LazyThreadSafetyMode.NONE, new IPTVMultiWanProfileFragment$special$$inlined$viewModels$default$2(new IPTVMultiWanProfileFragment$special$$inlined$viewModels$default$1(this)));
        this.f31746o = FragmentViewModelLazyKt.h(this, n0.d(IPTVMultiWanProfileViewModel.class), new IPTVMultiWanProfileFragment$special$$inlined$viewModels$default$3(c10), new IPTVMultiWanProfileFragment$special$$inlined$viewModels$default$4((gm.a) null, c10), new IPTVMultiWanProfileFragment$special$$inlined$viewModels$default$5(this, c10));
    }

    private final void O1() {
        Serializable serializable;
        Bundle arguments = getArguments();
        if (arguments != null && (serializable = arguments.getSerializable(IPTVMultiWanProfileActivity.Y)) != null) {
            f0.n(serializable, "null cannot be cast to non-null type com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile");
            InternetMultiWanProfile internetMultiWanProfile = (InternetMultiWanProfile) serializable;
            ProfileInfo profileInfo = internetMultiWanProfile.getProfileInfo();
            (f0.g(profileInfo != null ? profileInfo.getIspType() : null, "app_preset") ? S1() : Q1()).r(internetMultiWanProfile);
        }
    }

    /* access modifiers changed from: private */
    public final e P1() {
        return (e) this.f31752u.getValue();
    }

    /* access modifiers changed from: private */
    public final d Q1() {
        return (d) this.f31751t.getValue();
    }

    /* access modifiers changed from: private */
    public final p7.g R1() {
        return (p7.g) this.f31750s.getValue();
    }

    /* access modifiers changed from: private */
    public final d S1() {
        return (d) this.f31749r.getValue();
    }

    /* access modifiers changed from: private */
    public final p7.g T1() {
        return (p7.g) this.f31748q.getValue();
    }

    /* access modifiers changed from: private */
    public final IPTVMultiWanParamViewModel U1() {
        return (IPTVMultiWanParamViewModel) this.f31747p.getValue();
    }

    private final IPTVMultiWanProfileViewModel V1() {
        return (IPTVMultiWanProfileViewModel) this.f31746o.getValue();
    }

    /* access modifiers changed from: private */
    public final InternetMultiWanProfile W1() {
        d Q1;
        if (S1().h() != null) {
            Q1 = S1();
        } else if (Q1().h() == null) {
            return null;
        } else {
            Q1 = Q1();
        }
        return Q1.h();
    }

    private final void X1() {
        if (Q1().getItemCount() >= V1().o()) {
            l2();
        } else {
            a2(true, false, (InternetMultiWanProfile) null);
        }
    }

    /* access modifiers changed from: private */
    public final void Y1(InternetMultiWanProfile internetMultiWanProfile) {
        a2(false, false, internetMultiWanProfile);
    }

    /* access modifiers changed from: private */
    public final void Z1(InternetMultiWanProfile internetMultiWanProfile) {
        a2(false, true, internetMultiWanProfile);
    }

    private final void a2(boolean z10, boolean z11, InternetMultiWanProfile internetMultiWanProfile) {
        InternetProfileContainerFragment a10 = InternetProfileContainerFragment.E4.a(z10, z11, internetMultiWanProfile);
        a10.N3(new q0(this));
        FragmentManager parentFragmentManager = getParentFragmentManager();
        f0.o(parentFragmentManager, "parentFragmentManager");
        a10.show(parentFragmentManager, InternetProfileContainerFragment.class.getSimpleName());
    }

    /* access modifiers changed from: private */
    public static final void b2(IPTVMultiWanProfileFragment iPTVMultiWanProfileFragment) {
        f0.p(iPTVMultiWanProfileFragment, "this$0");
        iPTVMultiWanProfileFragment.V1().q();
    }

    /* access modifiers changed from: private */
    public final void c2(Boolean bool) {
        if (bool != null) {
            U1().p(W1());
            if (f0.g(bool, Boolean.FALSE)) {
                TPSnackBar.Companion companion = TPSnackBar.f46707y;
                ConstraintLayout b10 = ((g) N0()).getRoot();
                f0.o(b10, "viewBinding.root");
                String string = getString(c.k.common_save_failed);
                f0.o(string, "getString(com.tplink.app…tring.common_save_failed)");
                companion.b(b10, string, IPTVMultiWanProfileFragment$handleRemoveProfileEvent$1.f31756a);
            }
        }
    }

    private final void d2() {
        ConcatAdapter.Config a10 = new ConcatAdapter.Config.a().b(true).a();
        f0.o(a10, "Builder().setIsolateViewTypes(true).build()");
        ConcatAdapter concatAdapter = new ConcatAdapter(a10, (RecyclerView.Adapter<? extends RecyclerView.a0>[]) new RecyclerView.Adapter[0]);
        concatAdapter.f(T1());
        concatAdapter.f(S1());
        concatAdapter.f(R1());
        concatAdapter.f(Q1());
        concatAdapter.f(P1());
        S1().o(new b(this));
        S1().n(V1().m());
        T1().j(V1().m().isEmpty());
        S1().q(V1().m().isEmpty());
        d Q1 = Q1();
        Q1.o(new c(this));
        Q1.p(new r0(this));
        R1().i(new s0(this));
        P1().i(true);
        P1().j(new t0(this));
        ((g) N0()).f35034b.setAdapter(concatAdapter);
    }

    /* access modifiers changed from: private */
    public static final boolean e2(IPTVMultiWanProfileFragment iPTVMultiWanProfileFragment, View view) {
        f0.p(iPTVMultiWanProfileFragment, "this$0");
        Object tag = view.getTag();
        f0.n(tag, "null cannot be cast to non-null type com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile");
        InternetMultiWanProfile internetMultiWanProfile = (InternetMultiWanProfile) tag;
        ProfileInfo profileInfo = internetMultiWanProfile.getProfileInfo();
        if (f0.g(profileInfo != null ? profileInfo.getProfileId() : null, iPTVMultiWanProfileFragment.f31753v)) {
            return true;
        }
        f0.o(view, "it");
        iPTVMultiWanProfileFragment.j2(view, internetMultiWanProfile);
        return true;
    }

    /* access modifiers changed from: private */
    public static final void f2(IPTVMultiWanProfileFragment iPTVMultiWanProfileFragment, View view) {
        if (f31745x == null) {
            f31745x = new sb.c();
        }
        if (!f31745x.b(sb.d.b("com/tplink/apps/feature/iptv/multiwan/view/IPTVMultiWanProfileFragment", "initView$lambda$5", new Object[]{view}))) {
            f0.p(iPTVMultiWanProfileFragment, "this$0");
            iPTVMultiWanProfileFragment.X1();
        }
    }

    /* access modifiers changed from: private */
    public static final void g2(IPTVMultiWanProfileFragment iPTVMultiWanProfileFragment, View view) {
        if (f31745x == null) {
            f31745x = new sb.c();
        }
        if (!f31745x.b(sb.d.b("com/tplink/apps/feature/iptv/multiwan/view/IPTVMultiWanProfileFragment", "initView$lambda$6", new Object[]{view}))) {
            f0.p(iPTVMultiWanProfileFragment, "this$0");
            iPTVMultiWanProfileFragment.X1();
        }
    }

    private final void h2(InternetMultiWanProfile internetMultiWanProfile) {
        new x2.b(requireContext(), b.p.ThemeOverlay_TPDesign_Dialog_Error).B(c.k.common_delete, new p0(this, internetMultiWanProfile)).r(c.k.common_cancel, (DialogInterface.OnClickListener) null).n(getString(c.C0298c.mp_wl_iptv_delete_profile_warning)).O();
    }

    /* access modifiers changed from: private */
    public static final void i2(IPTVMultiWanProfileFragment iPTVMultiWanProfileFragment, InternetMultiWanProfile internetMultiWanProfile, DialogInterface dialogInterface, int i10) {
        String str;
        f0.p(iPTVMultiWanProfileFragment, "this$0");
        f0.p(internetMultiWanProfile, "$profile");
        iPTVMultiWanProfileFragment.Q1().m(internetMultiWanProfile);
        IPTVMultiWanProfileViewModel V1 = iPTVMultiWanProfileFragment.V1();
        ProfileInfo profileInfo = internetMultiWanProfile.getProfileInfo();
        if (profileInfo == null || (str = profileInfo.getProfileId()) == null) {
            str = "";
        }
        V1.r(str);
    }

    private final void j2(View view, InternetMultiWanProfile internetMultiWanProfile) {
        Context requireContext = requireContext();
        f0.o(requireContext, "requireContext()");
        new TPPopupMenu(requireContext, view, c.i.mp_menu_remove).l(new u0(this, internetMultiWanProfile)).o();
    }

    /* access modifiers changed from: private */
    public static final boolean k2(IPTVMultiWanProfileFragment iPTVMultiWanProfileFragment, InternetMultiWanProfile internetMultiWanProfile, MenuItem menuItem) {
        f0.p(iPTVMultiWanProfileFragment, "this$0");
        f0.p(internetMultiWanProfile, "$profile");
        iPTVMultiWanProfileFragment.h2(internetMultiWanProfile);
        return true;
    }

    private final void l2() {
        String str;
        x2.b w02 = new x2.b(requireContext(), b.p.ThemeOverlay_TPDesign_Dialog).B(c.k.common_ok, (DialogInterface.OnClickListener) null);
        if (V1().o() > 1) {
            str = getString(c.d.mp_wl_profiles_count_maximum, Integer.valueOf(V1().o()));
        } else {
            str = getString(c.d.mp_wl_profile_count_maximum);
        }
        w02.n(str).O();
    }

    private final void m2() {
        V1().l().j(getViewLifecycleOwner(), new v0(new IPTVMultiWanProfileFragment$subscribeToViewModel$1(this)));
        V1().n().j(this, new w0(new IPTVMultiWanProfileFragment$subscribeToViewModel$2(this)));
        V1().k().j(getViewLifecycleOwner(), new x0(new IPTVMultiWanProfileFragment$subscribeToViewModel$3(this)));
        V1().p().j(getViewLifecycleOwner(), new y0(new IPTVMultiWanProfileFragment$subscribeToViewModel$4(this)));
    }

    /* access modifiers changed from: private */
    public static final void n2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void o2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void p2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void q2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: N1 */
    public g q0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        String str;
        g gVar;
        f0.p(layoutInflater, "inflater");
        if (getParentFragment() instanceof TPModalBottomSheet) {
            gVar = g.d(layoutInflater.cloneInContext(new androidx.appcompat.view.d((Context) requireActivity(), b.p.ThemeOverlay_TPDesign_BottomSheetDialog)), viewGroup, false);
            str = "{\n            val modalI…ntainer, false)\n        }";
        } else {
            gVar = g.d(layoutInflater, viewGroup, false);
            str = "{\n            MpWlFragme…ntainer, false)\n        }";
        }
        f0.o(gVar, str);
        return gVar;
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        O1();
        d2();
        m2();
        V1().q();
    }
}
