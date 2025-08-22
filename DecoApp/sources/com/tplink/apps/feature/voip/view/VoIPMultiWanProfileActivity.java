package com.tplink.apps.feature.voip.view;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModelLazy;
import androidx.recyclerview.widget.ConcatAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.Scopes;
import com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile;
import com.tplink.apps.data.internet.wan.model.ProfileInfo;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.internet.c;
import com.tplink.apps.feature.internet.wan.view.InternetProfileContainerFragment;
import com.tplink.apps.feature.voip.c;
import com.tplink.apps.feature.voip.viewmodel.VoIPProfileListViewModel;
import com.tplink.design.menu.TPPopupMenu;
import com.tplink.design.snackbar.TPSnackBar;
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
import z9.d;
import z9.f;
import z9.h;

@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\bP\u0010QJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\u0012\u0010\b\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002J\b\u0010\t\u001a\u00020\u0003H\u0002J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\nH\u0002J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\nH\u0002J\"\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002J\b\u0010\u0012\u001a\u00020\u0003H\u0002J\u0018\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\nH\u0002J\u0010\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\nH\u0002J\u0019\u0010\u0018\u001a\u00020\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001b\u001a\u00020\u00032\b\u0010\u001a\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u001b\u0010\u0019J\b\u0010\u001c\u001a\u00020\u0003H\u0002J\n\u0010\u001d\u001a\u0004\u0018\u00010\u0006H\u0002J\u0010\u0010 \u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u001eH\u0002J\u0010\u0010!\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002J\u0012\u0010$\u001a\u00020\u00022\b\u0010#\u001a\u0004\u0018\u00010\"H\u0014J\u0012\u0010%\u001a\u00020\u00032\b\u0010#\u001a\u0004\u0018\u00010\"H\u0014J\u0012\u0010(\u001a\u00020\u000e2\b\u0010'\u001a\u0004\u0018\u00010&H\u0016J\u0010\u0010+\u001a\u00020\u000e2\u0006\u0010*\u001a\u00020)H\u0016R\u0018\u0010.\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u001b\u00104\u001a\u00020/8BX\u0002¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u001b\u00109\u001a\u0002058BX\u0002¢\u0006\f\n\u0004\b6\u00101\u001a\u0004\b7\u00108R\u001b\u0010>\u001a\u00020:8BX\u0002¢\u0006\f\n\u0004\b;\u00101\u001a\u0004\b<\u0010=R\u001b\u0010A\u001a\u0002058BX\u0002¢\u0006\f\n\u0004\b?\u00101\u001a\u0004\b@\u00108R\u001b\u0010D\u001a\u00020:8BX\u0002¢\u0006\f\n\u0004\bB\u00101\u001a\u0004\bC\u0010=R\u001b\u0010G\u001a\u0002058BX\u0002¢\u0006\f\n\u0004\bE\u00101\u001a\u0004\bF\u00108R\u001b\u0010J\u001a\u00020:8BX\u0002¢\u0006\f\n\u0004\bH\u00101\u001a\u0004\bI\u0010=R\u001b\u0010O\u001a\u00020K8BX\u0002¢\u0006\f\n\u0004\bL\u00101\u001a\u0004\bM\u0010N¨\u0006R"}, d2 = {"Lcom/tplink/apps/feature/voip/view/VoIPMultiWanProfileActivity;", "Lcom/tplink/apps/architecture/BaseMvvmActivity;", "Laa/b;", "Lkotlin/d1;", "a3", "k3", "Lcom/tplink/apps/data/voip/model/a;", "voIPProfileBean", "r3", "T2", "Lcom/tplink/apps/data/internet/wan/model/InternetMultiWanProfile;", "profile", "U2", "V2", "", "isCreate", "isReadOnly", "W2", "j3", "Landroid/view/View;", "v", "h3", "f3", "result", "Z2", "(Ljava/lang/Boolean;)V", "success", "Y2", "q3", "S2", "", "errorCode", "e3", "J2", "Landroid/os/Bundle;", "savedInstanceState", "I2", "e2", "Landroid/view/Menu;", "menu", "onCreateOptionsMenu", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "S", "Landroid/view/MenuItem;", "saveMenuItem", "Lcom/tplink/apps/feature/voip/viewmodel/VoIPProfileListViewModel;", "W", "Lkotlin/p;", "R2", "()Lcom/tplink/apps/feature/voip/viewmodel/VoIPProfileListViewModel;", "mViewModel", "Lz9/h;", "X", "Q2", "()Lz9/h;", "mInternetTitleAdapter", "Lz9/d;", "Y", "P2", "()Lz9/d;", "mInternetAdapter", "Z", "O2", "mISPTitleAdapter", "b1", "N2", "mISPAdapter", "i1", "M2", "mCustomTitleAdapter", "v1", "L2", "mCustomAdapter", "Lz9/f;", "x1", "K2", "()Lz9/f;", "mAddProfileAdapter", "<init>", "()V", "voip_release"}, k = 1, mv = {1, 7, 1})
@AndroidEntryPoint
public final class VoIPMultiWanProfileActivity extends Hilt_VoIPMultiWanProfileActivity<aa.b> {

    /* renamed from: y1  reason: collision with root package name */
    private static sb.c f43559y1;
    @Nullable
    private MenuItem S;
    @NotNull
    private final p W = new ViewModelLazy(n0.d(VoIPProfileListViewModel.class), new VoIPMultiWanProfileActivity$special$$inlined$viewModels$default$2(this), new VoIPMultiWanProfileActivity$special$$inlined$viewModels$default$1(this), new VoIPMultiWanProfileActivity$special$$inlined$viewModels$default$3((gm.a) null, this));
    @NotNull
    private final p X = r.a(new VoIPMultiWanProfileActivity$mInternetTitleAdapter$2(this));
    @NotNull
    private final p Y = r.a(VoIPMultiWanProfileActivity$mInternetAdapter$2.f43571a);
    @NotNull
    private final p Z = r.a(new VoIPMultiWanProfileActivity$mISPTitleAdapter$2(this));
    @NotNull

    /* renamed from: b1  reason: collision with root package name */
    private final p f43560b1 = r.a(VoIPMultiWanProfileActivity$mISPAdapter$2.f43570a);
    @NotNull

    /* renamed from: i1  reason: collision with root package name */
    private final p f43561i1 = r.a(new VoIPMultiWanProfileActivity$mCustomTitleAdapter$2(this));
    @NotNull

    /* renamed from: v1  reason: collision with root package name */
    private final p f43562v1 = r.a(VoIPMultiWanProfileActivity$mCustomAdapter$2.f43569a);
    @NotNull

    /* renamed from: x1  reason: collision with root package name */
    private final p f43563x1 = r.a(VoIPMultiWanProfileActivity$mAddProfileAdapter$2.f43568a);

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0007"}, d2 = {"com/tplink/apps/feature/voip/view/VoIPMultiWanProfileActivity$a", "Lz9/d$b;", "Lcom/tplink/apps/data/internet/wan/model/InternetMultiWanProfile;", "profile", "Lkotlin/d1;", "a", "b", "voip_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements d.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ VoIPMultiWanProfileActivity f43564a;

        a(VoIPMultiWanProfileActivity voIPMultiWanProfileActivity) {
            this.f43564a = voIPMultiWanProfileActivity;
        }

        public void a(@NotNull InternetMultiWanProfile internetMultiWanProfile) {
            f0.p(internetMultiWanProfile, Scopes.PROFILE);
            d w22 = this.f43564a.L2();
            ProfileInfo profileInfo = internetMultiWanProfile.getProfileInfo();
            String str = null;
            w22.q(profileInfo != null ? profileInfo.getProfileId() : null);
            d y22 = this.f43564a.N2();
            ProfileInfo profileInfo2 = internetMultiWanProfile.getProfileInfo();
            if (profileInfo2 != null) {
                str = profileInfo2.getProfileId();
            }
            y22.q(str);
            this.f43564a.q3();
        }

        public void b(@NotNull InternetMultiWanProfile internetMultiWanProfile) {
            f0.p(internetMultiWanProfile, Scopes.PROFILE);
            this.f43564a.V2(internetMultiWanProfile);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0007"}, d2 = {"com/tplink/apps/feature/voip/view/VoIPMultiWanProfileActivity$b", "Lz9/d$b;", "Lcom/tplink/apps/data/internet/wan/model/InternetMultiWanProfile;", "profile", "Lkotlin/d1;", "a", "b", "voip_release"}, k = 1, mv = {1, 7, 1})
    public static final class b implements d.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ VoIPMultiWanProfileActivity f43565a;

        b(VoIPMultiWanProfileActivity voIPMultiWanProfileActivity) {
            this.f43565a = voIPMultiWanProfileActivity;
        }

        public void a(@NotNull InternetMultiWanProfile internetMultiWanProfile) {
            f0.p(internetMultiWanProfile, Scopes.PROFILE);
            d w22 = this.f43565a.L2();
            ProfileInfo profileInfo = internetMultiWanProfile.getProfileInfo();
            String str = null;
            w22.q(profileInfo != null ? profileInfo.getProfileId() : null);
            d A2 = this.f43565a.P2();
            ProfileInfo profileInfo2 = internetMultiWanProfile.getProfileInfo();
            if (profileInfo2 != null) {
                str = profileInfo2.getProfileId();
            }
            A2.q(str);
            this.f43565a.q3();
        }

        public void b(@NotNull InternetMultiWanProfile internetMultiWanProfile) {
            f0.p(internetMultiWanProfile, Scopes.PROFILE);
            this.f43565a.V2(internetMultiWanProfile);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0007"}, d2 = {"com/tplink/apps/feature/voip/view/VoIPMultiWanProfileActivity$c", "Lz9/d$b;", "Lcom/tplink/apps/data/internet/wan/model/InternetMultiWanProfile;", "profile", "Lkotlin/d1;", "a", "b", "voip_release"}, k = 1, mv = {1, 7, 1})
    public static final class c implements d.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ VoIPMultiWanProfileActivity f43566a;

        c(VoIPMultiWanProfileActivity voIPMultiWanProfileActivity) {
            this.f43566a = voIPMultiWanProfileActivity;
        }

        public void a(@NotNull InternetMultiWanProfile internetMultiWanProfile) {
            f0.p(internetMultiWanProfile, Scopes.PROFILE);
            d y22 = this.f43566a.N2();
            ProfileInfo profileInfo = internetMultiWanProfile.getProfileInfo();
            String str = null;
            y22.q(profileInfo != null ? profileInfo.getProfileId() : null);
            d A2 = this.f43566a.P2();
            ProfileInfo profileInfo2 = internetMultiWanProfile.getProfileInfo();
            if (profileInfo2 != null) {
                str = profileInfo2.getProfileId();
            }
            A2.q(str);
            this.f43566a.q3();
        }

        public void b(@NotNull InternetMultiWanProfile internetMultiWanProfile) {
            f0.p(internetMultiWanProfile, Scopes.PROFILE);
            this.f43566a.U2(internetMultiWanProfile);
        }
    }

    private final int J2(int i10) {
        return i10 != 2 ? i10 != 3 ? c.k.common_save_failed : c.C0369c.mp_wl_profile_error_used_for_iptv : c.C0369c.mp_wl_profile_error_used_for_internet;
    }

    /* access modifiers changed from: private */
    public final f K2() {
        return (f) this.f43563x1.getValue();
    }

    /* access modifiers changed from: private */
    public final d L2() {
        return (d) this.f43562v1.getValue();
    }

    /* access modifiers changed from: private */
    public final h M2() {
        return (h) this.f43561i1.getValue();
    }

    /* access modifiers changed from: private */
    public final d N2() {
        return (d) this.f43560b1.getValue();
    }

    /* access modifiers changed from: private */
    public final h O2() {
        return (h) this.Z.getValue();
    }

    /* access modifiers changed from: private */
    public final d P2() {
        return (d) this.Y.getValue();
    }

    /* access modifiers changed from: private */
    public final h Q2() {
        return (h) this.X.getValue();
    }

    private final VoIPProfileListViewModel R2() {
        return (VoIPProfileListViewModel) this.W.getValue();
    }

    private final com.tplink.apps.data.voip.model.a S2() {
        if (P2().g() != null) {
            return new com.tplink.apps.data.voip.model.a(P2().g(), "internet");
        }
        if (N2().g() != null) {
            return new com.tplink.apps.data.voip.model.a(N2().g(), "voip");
        }
        if (L2().g() != null) {
            return new com.tplink.apps.data.voip.model.a(L2().g(), "voip");
        }
        return null;
    }

    private final void T2() {
        if (L2().getItemCount() >= R2().y()) {
            j3();
        } else {
            W2(true, false, (InternetMultiWanProfile) null);
        }
    }

    /* access modifiers changed from: private */
    public final void U2(InternetMultiWanProfile internetMultiWanProfile) {
        W2(false, false, internetMultiWanProfile);
    }

    /* access modifiers changed from: private */
    public final void V2(InternetMultiWanProfile internetMultiWanProfile) {
        W2(false, true, internetMultiWanProfile);
    }

    private final void W2(boolean z10, boolean z11, InternetMultiWanProfile internetMultiWanProfile) {
        InternetProfileContainerFragment a10 = InternetProfileContainerFragment.E4.a(z10, z11, internetMultiWanProfile);
        a10.N3(new m(this));
        FragmentManager B0 = B0();
        f0.o(B0, "supportFragmentManager");
        a10.show(B0, InternetProfileContainerFragment.class.getSimpleName());
    }

    /* access modifiers changed from: private */
    public static final void X2(VoIPMultiWanProfileActivity voIPMultiWanProfileActivity) {
        f0.p(voIPMultiWanProfileActivity, "this$0");
        voIPMultiWanProfileActivity.R2().D();
    }

    /* access modifiers changed from: private */
    public final void Y2(Boolean bool) {
        if (bool == null) {
            MenuItem menuItem = this.S;
            if (menuItem != null) {
                menuItem.setActionView(b.k.tpds_menu_action_view_toolbar_loading);
            }
        } else if (f0.g(bool, Boolean.TRUE)) {
            finish();
        } else if (f0.g(bool, Boolean.FALSE)) {
            e3(R2().F() ? 2 : R2().E() ? 3 : 1);
        }
    }

    /* access modifiers changed from: private */
    public final void Z2(Boolean bool) {
        if (bool != null) {
            q3();
            if (f0.g(bool, Boolean.FALSE)) {
                TPSnackBar.Companion companion = TPSnackBar.f46707y;
                ConstraintLayout b10 = ((aa.b) J1()).getRoot();
                f0.o(b10, "viewBinding.root");
                String string = getString(c.k.common_save_failed);
                f0.o(string, "getString(com.tplink.app…tring.common_save_failed)");
                companion.b(b10, string, VoIPMultiWanProfileActivity$handleRemoveProfileEvent$1.f43567a);
            }
        }
    }

    private final void a3() {
        setTitle(c.C0369c.mp_wl_voip_profile);
        ConcatAdapter.Config a10 = new ConcatAdapter.Config.a().b(true).a();
        f0.o(a10, "Builder().setIsolateViewTypes(true).build()");
        ConcatAdapter concatAdapter = new ConcatAdapter(a10, (RecyclerView.Adapter<? extends RecyclerView.a0>[]) new RecyclerView.Adapter[0]);
        concatAdapter.f(Q2());
        concatAdapter.f(P2());
        concatAdapter.f(O2());
        concatAdapter.f(N2());
        concatAdapter.f(M2());
        concatAdapter.f(L2());
        concatAdapter.f(K2());
        P2().n(new a(this));
        N2().n(new b(this));
        d L2 = L2();
        L2.n(new c(this));
        L2.o(new n(this));
        M2().i(new o(this));
        K2().i(true);
        K2().j(new p(this));
        ((aa.b) J1()).f35524b.setAdapter(concatAdapter);
    }

    /* access modifiers changed from: private */
    public static final boolean b3(VoIPMultiWanProfileActivity voIPMultiWanProfileActivity, View view) {
        ProfileInfo profileInfo;
        f0.p(voIPMultiWanProfileActivity, "this$0");
        Object tag = view.getTag();
        f0.n(tag, "null cannot be cast to non-null type com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile");
        InternetMultiWanProfile internetMultiWanProfile = (InternetMultiWanProfile) tag;
        ProfileInfo profileInfo2 = internetMultiWanProfile.getProfileInfo();
        String str = null;
        String profileId = profileInfo2 != null ? profileInfo2.getProfileId() : null;
        InternetMultiWanProfile e10 = voIPMultiWanProfileActivity.R2().x().e();
        if (!(e10 == null || (profileInfo = e10.getProfileInfo()) == null)) {
            str = profileInfo.getProfileId();
        }
        if (f0.g(profileId, str)) {
            return true;
        }
        f0.o(view, "it");
        voIPMultiWanProfileActivity.h3(view, internetMultiWanProfile);
        return true;
    }

    /* access modifiers changed from: private */
    public static final void c3(VoIPMultiWanProfileActivity voIPMultiWanProfileActivity, View view) {
        if (f43559y1 == null) {
            f43559y1 = new sb.c();
        }
        if (!f43559y1.b(sb.d.b("com/tplink/apps/feature/voip/view/VoIPMultiWanProfileActivity", "initView$lambda$4", new Object[]{view}))) {
            f0.p(voIPMultiWanProfileActivity, "this$0");
            voIPMultiWanProfileActivity.T2();
        }
    }

    /* access modifiers changed from: private */
    public static final void d3(VoIPMultiWanProfileActivity voIPMultiWanProfileActivity, View view) {
        if (f43559y1 == null) {
            f43559y1 = new sb.c();
        }
        if (!f43559y1.b(sb.d.b("com/tplink/apps/feature/voip/view/VoIPMultiWanProfileActivity", "initView$lambda$5", new Object[]{view}))) {
            f0.p(voIPMultiWanProfileActivity, "this$0");
            voIPMultiWanProfileActivity.T2();
        }
    }

    private final void e3(int i10) {
        TPSnackBar.Companion companion = TPSnackBar.f46707y;
        ConstraintLayout b10 = ((aa.b) J1()).getRoot();
        f0.o(b10, "viewBinding.root");
        String string = getString(J2(i10));
        f0.o(string, "getString(getErrorToastResourceId(errorCode))");
        companion.b(b10, string, VoIPMultiWanProfileActivity$showErrorToast$1.f43572a);
    }

    private final void f3(InternetMultiWanProfile internetMultiWanProfile) {
        new x2.b(this, b.p.ThemeOverlay_TPDesign_Dialog_Error).B(c.k.common_delete, new j(this, internetMultiWanProfile)).r(c.k.common_cancel, (DialogInterface.OnClickListener) null).n(getString(c.C0369c.mp_wl_delete_voip_profile_warning)).O();
    }

    /* access modifiers changed from: private */
    public static final void g3(VoIPMultiWanProfileActivity voIPMultiWanProfileActivity, InternetMultiWanProfile internetMultiWanProfile, DialogInterface dialogInterface, int i10) {
        String str;
        f0.p(voIPMultiWanProfileActivity, "this$0");
        f0.p(internetMultiWanProfile, "$profile");
        voIPMultiWanProfileActivity.L2().l(internetMultiWanProfile);
        VoIPProfileListViewModel R2 = voIPMultiWanProfileActivity.R2();
        ProfileInfo profileInfo = internetMultiWanProfile.getProfileInfo();
        if (profileInfo == null || (str = profileInfo.getProfileId()) == null) {
            str = "";
        }
        R2.H(str);
    }

    private final void h3(View view, InternetMultiWanProfile internetMultiWanProfile) {
        new TPPopupMenu(this, view, c.i.mp_menu_remove).l(new l(this, internetMultiWanProfile)).o();
    }

    /* access modifiers changed from: private */
    public static final boolean i3(VoIPMultiWanProfileActivity voIPMultiWanProfileActivity, InternetMultiWanProfile internetMultiWanProfile, MenuItem menuItem) {
        f0.p(voIPMultiWanProfileActivity, "this$0");
        f0.p(internetMultiWanProfile, "$profile");
        voIPMultiWanProfileActivity.f3(internetMultiWanProfile);
        return true;
    }

    private final void j3() {
        String str;
        x2.b w02 = new x2.b(this, b.p.ThemeOverlay_TPDesign_Dialog).B(c.k.common_ok, (DialogInterface.OnClickListener) null);
        if (R2().y() > 1) {
            str = getString(c.d.mp_wl_profiles_count_maximum, new Object[]{Integer.valueOf(R2().y())});
        } else {
            str = getString(c.d.mp_wl_profile_count_maximum);
        }
        w02.n(str).O();
    }

    private final void k3() {
        R2().A().j(this, new q(new VoIPMultiWanProfileActivity$subscribeToViewModel$1(this)));
        R2().w().j(this, new r(new VoIPMultiWanProfileActivity$subscribeToViewModel$2(this)));
        R2().C().j(this, new s(new VoIPMultiWanProfileActivity$subscribeToViewModel$3(this)));
        R2().B().j(this, new t(new VoIPMultiWanProfileActivity$subscribeToViewModel$4(this)));
        R2().z().j(this, new k(new VoIPMultiWanProfileActivity$subscribeToViewModel$5(this)));
    }

    /* access modifiers changed from: private */
    public static final void l3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void m3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void n3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void o3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void p3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0012, code lost:
        r0 = r0.getProfileInfo();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void q3() {
        /*
            r4 = this;
            com.tplink.apps.data.voip.model.a r0 = r4.S2()
            android.view.MenuItem r1 = r4.S
            if (r1 != 0) goto L_0x0009
            goto L_0x0042
        L_0x0009:
            if (r0 == 0) goto L_0x003e
            com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile r0 = r0.e()
            r2 = 0
            if (r0 == 0) goto L_0x001d
            com.tplink.apps.data.internet.wan.model.ProfileInfo r0 = r0.getProfileInfo()
            if (r0 == 0) goto L_0x001d
            java.lang.String r0 = r0.getProfileId()
            goto L_0x001e
        L_0x001d:
            r0 = r2
        L_0x001e:
            com.tplink.apps.feature.voip.viewmodel.VoIPProfileListViewModel r3 = r4.R2()
            com.tplink.apps.data.voip.model.a r3 = r3.x()
            com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile r3 = r3.e()
            if (r3 == 0) goto L_0x0036
            com.tplink.apps.data.internet.wan.model.ProfileInfo r3 = r3.getProfileInfo()
            if (r3 == 0) goto L_0x0036
            java.lang.String r2 = r3.getProfileId()
        L_0x0036:
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r2)
            if (r0 != 0) goto L_0x003e
            r0 = 1
            goto L_0x003f
        L_0x003e:
            r0 = 0
        L_0x003f:
            r1.setEnabled(r0)
        L_0x0042:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.voip.view.VoIPMultiWanProfileActivity.q3():void");
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x001c, code lost:
        r1 = r1.getProfileInfo();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void r3(com.tplink.apps.data.voip.model.a r4) {
        /*
            r3 = this;
            if (r4 == 0) goto L_0x005b
            android.view.MenuItem r0 = r3.S
            r1 = 0
            if (r0 == 0) goto L_0x000f
            boolean r0 = r0.isEnabled()
            r2 = 1
            if (r0 != r2) goto L_0x000f
            r1 = r2
        L_0x000f:
            if (r1 != 0) goto L_0x005b
            z9.d r0 = r3.P2()
            com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile r1 = r4.e()
            r2 = 0
            if (r1 == 0) goto L_0x0027
            com.tplink.apps.data.internet.wan.model.ProfileInfo r1 = r1.getProfileInfo()
            if (r1 == 0) goto L_0x0027
            java.lang.String r1 = r1.getProfileId()
            goto L_0x0028
        L_0x0027:
            r1 = r2
        L_0x0028:
            r0.q(r1)
            z9.d r0 = r3.N2()
            com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile r1 = r4.e()
            if (r1 == 0) goto L_0x0040
            com.tplink.apps.data.internet.wan.model.ProfileInfo r1 = r1.getProfileInfo()
            if (r1 == 0) goto L_0x0040
            java.lang.String r1 = r1.getProfileId()
            goto L_0x0041
        L_0x0040:
            r1 = r2
        L_0x0041:
            r0.q(r1)
            z9.d r0 = r3.L2()
            com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile r4 = r4.e()
            if (r4 == 0) goto L_0x0058
            com.tplink.apps.data.internet.wan.model.ProfileInfo r4 = r4.getProfileInfo()
            if (r4 == 0) goto L_0x0058
            java.lang.String r2 = r4.getProfileId()
        L_0x0058:
            r0.q(r2)
        L_0x005b:
            r3.q3()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.voip.view.VoIPMultiWanProfileActivity.r3(com.tplink.apps.data.voip.model.a):void");
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: I2 */
    public aa.b t1(@Nullable Bundle bundle) {
        aa.b c10 = aa.b.c(getLayoutInflater());
        f0.o(c10, "inflate(layoutInflater)");
        return c10;
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        a3();
        k3();
        R2().D();
    }

    public boolean onCreateOptionsMenu(@Nullable Menu menu) {
        MenuItem add = menu != null ? menu.add(c.k.common_save) : null;
        this.S = add;
        if (add != null) {
            add.setShowAsAction(2);
        }
        q3();
        return true;
    }

    public boolean onOptionsItemSelected(@NotNull MenuItem menuItem) {
        f0.p(menuItem, "item");
        MenuItem menuItem2 = this.S;
        boolean z10 = false;
        if (menuItem2 != null && menuItem.getItemId() == menuItem2.getItemId()) {
            z10 = true;
        }
        if (!z10) {
            return super.onOptionsItemSelected(menuItem);
        }
        com.tplink.apps.data.voip.model.a S2 = S2();
        VoIPProfileListViewModel R2 = R2();
        if (S2 == null) {
            S2 = new com.tplink.apps.data.voip.model.a((InternetMultiWanProfile) null, (String) null, 3, (u) null);
        }
        R2.O(S2);
        return true;
    }
}
