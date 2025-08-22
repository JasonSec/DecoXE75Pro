package com.tplink.apps.feature.internet.multiwan.view;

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
import com.tplink.apps.feature.internet.multiwan.viewmodel.InternetProfileListViewModel;
import com.tplink.apps.feature.internet.wan.view.InternetProfileContainerFragment;
import com.tplink.design.menu.TPPopupMenu;
import com.tplink.design.snackbar.TPSnackBar;
import dagger.hilt.android.AndroidEntryPoint;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p7.c;
import p7.e;
import p7.g;
import pb.b;
import sb.c;
import sb.d;

@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\bE\u0010FJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0007H\u0002J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0007H\u0002J\"\u0010\u000e\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002J\u0018\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u0007H\u0002J\u0010\u0010\u0012\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0007H\u0002J\b\u0010\u0013\u001a\u00020\u0003H\u0002J\u0019\u0010\u0015\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0017\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u0017\u0010\u0016J\u0010\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u0018H\u0002J\n\u0010\u001b\u001a\u0004\u0018\u00010\u0007H\u0002J\b\u0010\u001c\u001a\u00020\u0003H\u0002J\u0012\u0010\u001f\u001a\u00020\u00022\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0014J\u0012\u0010 \u001a\u00020\u00032\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0014J\u0012\u0010#\u001a\u00020\u000b2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0016J\u0010\u0010&\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020$H\u0016R\u0018\u0010)\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u001b\u0010/\u001a\u00020*8BX\u0002¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u001b\u00104\u001a\u0002008BX\u0002¢\u0006\f\n\u0004\b1\u0010,\u001a\u0004\b2\u00103R\u001b\u00109\u001a\u0002058BX\u0002¢\u0006\f\n\u0004\b6\u0010,\u001a\u0004\b7\u00108R\u001b\u0010<\u001a\u0002008BX\u0002¢\u0006\f\n\u0004\b:\u0010,\u001a\u0004\b;\u00103R\u001b\u0010?\u001a\u0002058BX\u0002¢\u0006\f\n\u0004\b=\u0010,\u001a\u0004\b>\u00108R\u001b\u0010D\u001a\u00020@8BX\u0002¢\u0006\f\n\u0004\bA\u0010,\u001a\u0004\bB\u0010C¨\u0006G"}, d2 = {"Lcom/tplink/apps/feature/internet/multiwan/view/InternetMultiWanProfileActivity;", "Lcom/tplink/apps/architecture/BaseMvvmActivity;", "Lo7/b;", "Lkotlin/d1;", "U2", "e3", "N2", "Lcom/tplink/apps/data/internet/wan/model/InternetMultiWanProfile;", "profile", "O2", "P2", "", "isCreate", "isReadOnly", "Q2", "Landroid/view/View;", "v", "b3", "Z2", "d3", "result", "S2", "(Ljava/lang/Boolean;)V", "T2", "", "errorCode", "Y2", "G2", "k3", "Landroid/os/Bundle;", "savedInstanceState", "F2", "e2", "Landroid/view/Menu;", "menu", "onCreateOptionsMenu", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "S", "Landroid/view/MenuItem;", "saveMenuItem", "Lcom/tplink/apps/feature/internet/multiwan/viewmodel/InternetProfileListViewModel;", "W", "Lkotlin/p;", "M2", "()Lcom/tplink/apps/feature/internet/multiwan/viewmodel/InternetProfileListViewModel;", "mViewModel", "Lp7/g;", "X", "L2", "()Lp7/g;", "mISPTitleAdapter", "Lp7/c;", "Y", "K2", "()Lp7/c;", "mISPAdapter", "Z", "J2", "mCustomTitleAdapter", "b1", "I2", "mCustomAdapter", "Lp7/e;", "i1", "H2", "()Lp7/e;", "mAddProfileAdapter", "<init>", "()V", "internet_release"}, k = 1, mv = {1, 7, 1})
@AndroidEntryPoint
public final class InternetMultiWanProfileActivity extends Hilt_InternetMultiWanProfileActivity<o7.b> {

    /* renamed from: v1  reason: collision with root package name */
    private static c f31293v1;
    @Nullable
    private MenuItem S;
    @NotNull
    private final p W = new ViewModelLazy(n0.d(InternetProfileListViewModel.class), new InternetMultiWanProfileActivity$special$$inlined$viewModels$default$2(this), new InternetMultiWanProfileActivity$special$$inlined$viewModels$default$1(this), new InternetMultiWanProfileActivity$special$$inlined$viewModels$default$3((gm.a) null, this));
    @NotNull
    private final p X = r.a(new InternetMultiWanProfileActivity$mISPTitleAdapter$2(this));
    @NotNull
    private final p Y = r.a(InternetMultiWanProfileActivity$mISPAdapter$2.f31301a);
    @NotNull
    private final p Z = r.a(new InternetMultiWanProfileActivity$mCustomTitleAdapter$2(this));
    @NotNull

    /* renamed from: b1  reason: collision with root package name */
    private final p f31294b1 = r.a(InternetMultiWanProfileActivity$mCustomAdapter$2.f31300a);
    @NotNull

    /* renamed from: i1  reason: collision with root package name */
    private final p f31295i1 = r.a(InternetMultiWanProfileActivity$mAddProfileAdapter$2.f31299a);

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0007"}, d2 = {"com/tplink/apps/feature/internet/multiwan/view/InternetMultiWanProfileActivity$a", "Lp7/c$b;", "Lcom/tplink/apps/data/internet/wan/model/InternetMultiWanProfile;", "profile", "Lkotlin/d1;", "a", "b", "internet_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements c.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ InternetMultiWanProfileActivity f31296a;

        a(InternetMultiWanProfileActivity internetMultiWanProfileActivity) {
            this.f31296a = internetMultiWanProfileActivity;
        }

        public void a(@NotNull InternetMultiWanProfile internetMultiWanProfile) {
            f0.p(internetMultiWanProfile, Scopes.PROFILE);
            p7.c w22 = this.f31296a.I2();
            ProfileInfo profileInfo = internetMultiWanProfile.getProfileInfo();
            w22.q(profileInfo != null ? profileInfo.getProfileId() : null);
            this.f31296a.k3();
        }

        public void b(@NotNull InternetMultiWanProfile internetMultiWanProfile) {
            f0.p(internetMultiWanProfile, Scopes.PROFILE);
            this.f31296a.P2(internetMultiWanProfile);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0007"}, d2 = {"com/tplink/apps/feature/internet/multiwan/view/InternetMultiWanProfileActivity$b", "Lp7/c$b;", "Lcom/tplink/apps/data/internet/wan/model/InternetMultiWanProfile;", "profile", "Lkotlin/d1;", "a", "b", "internet_release"}, k = 1, mv = {1, 7, 1})
    public static final class b implements c.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ InternetMultiWanProfileActivity f31297a;

        b(InternetMultiWanProfileActivity internetMultiWanProfileActivity) {
            this.f31297a = internetMultiWanProfileActivity;
        }

        public void a(@NotNull InternetMultiWanProfile internetMultiWanProfile) {
            f0.p(internetMultiWanProfile, Scopes.PROFILE);
            p7.c y22 = this.f31297a.K2();
            ProfileInfo profileInfo = internetMultiWanProfile.getProfileInfo();
            y22.q(profileInfo != null ? profileInfo.getProfileId() : null);
            this.f31297a.k3();
        }

        public void b(@NotNull InternetMultiWanProfile internetMultiWanProfile) {
            f0.p(internetMultiWanProfile, Scopes.PROFILE);
            this.f31297a.O2(internetMultiWanProfile);
        }
    }

    private final InternetMultiWanProfile G2() {
        p7.c I2;
        if (K2().g() != null) {
            I2 = K2();
        } else if (I2().g() == null) {
            return null;
        } else {
            I2 = I2();
        }
        return I2.g();
    }

    /* access modifiers changed from: private */
    public final e H2() {
        return (e) this.f31295i1.getValue();
    }

    /* access modifiers changed from: private */
    public final p7.c I2() {
        return (p7.c) this.f31294b1.getValue();
    }

    /* access modifiers changed from: private */
    public final g J2() {
        return (g) this.Z.getValue();
    }

    /* access modifiers changed from: private */
    public final p7.c K2() {
        return (p7.c) this.Y.getValue();
    }

    /* access modifiers changed from: private */
    public final g L2() {
        return (g) this.X.getValue();
    }

    private final InternetProfileListViewModel M2() {
        return (InternetProfileListViewModel) this.W.getValue();
    }

    private final void N2() {
        if (I2().getItemCount() >= M2().y()) {
            d3();
        } else {
            Q2(true, false, (InternetMultiWanProfile) null);
        }
    }

    /* access modifiers changed from: private */
    public final void O2(InternetMultiWanProfile internetMultiWanProfile) {
        Q2(false, false, internetMultiWanProfile);
    }

    /* access modifiers changed from: private */
    public final void P2(InternetMultiWanProfile internetMultiWanProfile) {
        Q2(false, true, internetMultiWanProfile);
    }

    private final void Q2(boolean z10, boolean z11, InternetMultiWanProfile internetMultiWanProfile) {
        InternetProfileContainerFragment a10 = InternetProfileContainerFragment.E4.a(z10, z11, internetMultiWanProfile);
        a10.N3(new k(this));
        FragmentManager B0 = B0();
        f0.o(B0, "supportFragmentManager");
        a10.show(B0, InternetProfileContainerFragment.class.getSimpleName());
    }

    /* access modifiers changed from: private */
    public static final void R2(InternetMultiWanProfileActivity internetMultiWanProfileActivity) {
        f0.p(internetMultiWanProfileActivity, "this$0");
        internetMultiWanProfileActivity.M2().x();
    }

    /* access modifiers changed from: private */
    public final void S2(Boolean bool) {
        if (bool == null) {
            MenuItem menuItem = this.S;
            if (menuItem != null) {
                menuItem.setActionView(b.k.tpds_menu_action_view_toolbar_loading);
            }
        } else if (f0.g(bool, Boolean.TRUE)) {
            MenuItem menuItem2 = this.S;
            if (menuItem2 != null) {
                menuItem2.setActionView((View) null);
            }
            finish();
        } else if (f0.g(bool, Boolean.FALSE)) {
            Y2(M2().q());
            MenuItem menuItem3 = this.S;
            if (menuItem3 != null) {
                menuItem3.setActionView((View) null);
            }
        }
    }

    /* access modifiers changed from: private */
    public final void T2(Boolean bool) {
        if (bool != null) {
            k3();
            if (f0.g(bool, Boolean.FALSE)) {
                TPSnackBar.Companion companion = TPSnackBar.f46707y;
                ConstraintLayout b10 = ((o7.b) J1()).getRoot();
                f0.o(b10, "viewBinding.root");
                String string = getString(c.k.common_save_failed);
                f0.o(string, "getString(com.tplink.app…tring.common_save_failed)");
                companion.b(b10, string, InternetMultiWanProfileActivity$handleRemoveProfileEvent$1.f31298a);
            }
        }
    }

    private final void U2() {
        setTitle(c.d.mp_wl_multiwan_internet_title);
        ConcatAdapter.Config a10 = new ConcatAdapter.Config.a().b(true).a();
        f0.o(a10, "Builder().setIsolateViewTypes(true).build()");
        ConcatAdapter concatAdapter = new ConcatAdapter(a10, (RecyclerView.Adapter<? extends RecyclerView.a0>[]) new RecyclerView.Adapter[0]);
        concatAdapter.f(L2());
        concatAdapter.f(K2());
        concatAdapter.f(J2());
        concatAdapter.f(I2());
        concatAdapter.f(H2());
        K2().n(new a(this));
        J2().i(new l(this));
        p7.c I2 = I2();
        I2.n(new b(this));
        I2.o(new m(this));
        H2().j(new n(this));
        H2().i(true);
        ((o7.b) J1()).f33842b.setAdapter(concatAdapter);
    }

    /* access modifiers changed from: private */
    public static final void V2(InternetMultiWanProfileActivity internetMultiWanProfileActivity, View view) {
        if (f31293v1 == null) {
            f31293v1 = new sb.c();
        }
        if (!f31293v1.b(d.b("com/tplink/apps/feature/internet/multiwan/view/InternetMultiWanProfileActivity", "initView$lambda$2", new Object[]{view}))) {
            f0.p(internetMultiWanProfileActivity, "this$0");
            internetMultiWanProfileActivity.N2();
        }
    }

    /* access modifiers changed from: private */
    public static final boolean W2(InternetMultiWanProfileActivity internetMultiWanProfileActivity, View view) {
        ProfileInfo profileInfo;
        f0.p(internetMultiWanProfileActivity, "this$0");
        Object tag = view.getTag();
        f0.n(tag, "null cannot be cast to non-null type com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile");
        InternetMultiWanProfile internetMultiWanProfile = (InternetMultiWanProfile) tag;
        ProfileInfo profileInfo2 = internetMultiWanProfile.getProfileInfo();
        String str = null;
        String profileId = profileInfo2 != null ? profileInfo2.getProfileId() : null;
        InternetMultiWanProfile n10 = internetMultiWanProfileActivity.M2().w().n();
        if (!(n10 == null || (profileInfo = n10.getProfileInfo()) == null)) {
            str = profileInfo.getProfileId();
        }
        if (f0.g(profileId, str)) {
            return true;
        }
        f0.o(view, "it");
        internetMultiWanProfileActivity.b3(view, internetMultiWanProfile);
        return true;
    }

    /* access modifiers changed from: private */
    public static final void X2(InternetMultiWanProfileActivity internetMultiWanProfileActivity, View view) {
        if (f31293v1 == null) {
            f31293v1 = new sb.c();
        }
        if (!f31293v1.b(d.b("com/tplink/apps/feature/internet/multiwan/view/InternetMultiWanProfileActivity", "initView$lambda$5", new Object[]{view}))) {
            f0.p(internetMultiWanProfileActivity, "this$0");
            internetMultiWanProfileActivity.N2();
        }
    }

    private final void Y2(int i10) {
        TPSnackBar.Companion companion = TPSnackBar.f46707y;
        ConstraintLayout b10 = ((o7.b) J1()).getRoot();
        f0.o(b10, "viewBinding.root");
        String string = getString(r7.a.b(i10));
        f0.o(string, "getString(errorCode.getErrorToastResourceId())");
        companion.b(b10, string, InternetMultiWanProfileActivity$showErrorToast$1.f31302a);
    }

    private final void Z2(InternetMultiWanProfile internetMultiWanProfile) {
        new x2.b(this, b.p.ThemeOverlay_TPDesign_Dialog_Error).B(c.k.common_delete, new j(this, internetMultiWanProfile)).r(c.k.common_cancel, (DialogInterface.OnClickListener) null).n(getString(c.d.mp_wl_delete_profile_warning)).O();
    }

    /* access modifiers changed from: private */
    public static final void a3(InternetMultiWanProfileActivity internetMultiWanProfileActivity, InternetMultiWanProfile internetMultiWanProfile, DialogInterface dialogInterface, int i10) {
        String str;
        f0.p(internetMultiWanProfileActivity, "this$0");
        f0.p(internetMultiWanProfile, "$profile");
        internetMultiWanProfileActivity.I2().l(internetMultiWanProfile);
        InternetProfileListViewModel M2 = internetMultiWanProfileActivity.M2();
        ProfileInfo profileInfo = internetMultiWanProfile.getProfileInfo();
        if (profileInfo == null || (str = profileInfo.getProfileId()) == null) {
            str = "";
        }
        M2.A(str);
    }

    private final void b3(View view, InternetMultiWanProfile internetMultiWanProfile) {
        new TPPopupMenu(this, view, c.i.mp_menu_remove).l(new e(this, internetMultiWanProfile)).o();
    }

    /* access modifiers changed from: private */
    public static final boolean c3(InternetMultiWanProfileActivity internetMultiWanProfileActivity, InternetMultiWanProfile internetMultiWanProfile, MenuItem menuItem) {
        f0.p(internetMultiWanProfileActivity, "this$0");
        f0.p(internetMultiWanProfile, "$profile");
        internetMultiWanProfileActivity.Z2(internetMultiWanProfile);
        return true;
    }

    private final void d3() {
        String str;
        x2.b w02 = new x2.b(this, b.p.ThemeOverlay_TPDesign_Dialog).B(c.k.common_ok, (DialogInterface.OnClickListener) null);
        if (M2().y() > 1) {
            str = getString(c.d.mp_wl_profiles_count_maximum, new Object[]{Integer.valueOf(M2().y())});
        } else {
            str = getString(c.d.mp_wl_profile_count_maximum);
        }
        w02.n(str).O();
    }

    private final void e3() {
        M2().t().j(this, new d(new InternetMultiWanProfileActivity$subscribeToViewModel$1(this)));
        M2().u().j(this, new f(new InternetMultiWanProfileActivity$subscribeToViewModel$2(this)));
        M2().s().j(this, new g(new InternetMultiWanProfileActivity$subscribeToViewModel$3(this)));
        M2().r().j(this, new h(new InternetMultiWanProfileActivity$subscribeToViewModel$4(this)));
        M2().z().j(this, new i(new InternetMultiWanProfileActivity$subscribeToViewModel$5(this)));
    }

    /* access modifiers changed from: private */
    public static final void f3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void g3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void h3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void i3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void j3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:4:0x000c, code lost:
        r3 = r0.getProfileInfo();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void k3() {
        /*
            r4 = this;
            com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile r0 = r4.G2()
            android.view.MenuItem r1 = r4.S
            if (r1 != 0) goto L_0x0009
            goto L_0x004a
        L_0x0009:
            r2 = 0
            if (r0 == 0) goto L_0x0017
            com.tplink.apps.data.internet.wan.model.ProfileInfo r3 = r0.getProfileInfo()
            if (r3 == 0) goto L_0x0017
            java.lang.String r3 = r3.getProfileId()
            goto L_0x0018
        L_0x0017:
            r3 = r2
        L_0x0018:
            if (r3 == 0) goto L_0x0046
            com.tplink.apps.data.internet.wan.model.ProfileInfo r0 = r0.getProfileInfo()
            if (r0 == 0) goto L_0x0025
            java.lang.String r0 = r0.getProfileId()
            goto L_0x0026
        L_0x0025:
            r0 = r2
        L_0x0026:
            com.tplink.apps.feature.internet.multiwan.viewmodel.InternetProfileListViewModel r3 = r4.M2()
            com.tplink.apps.data.internet.wan.model.e r3 = r3.w()
            com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile r3 = r3.n()
            if (r3 == 0) goto L_0x003e
            com.tplink.apps.data.internet.wan.model.ProfileInfo r3 = r3.getProfileInfo()
            if (r3 == 0) goto L_0x003e
            java.lang.String r2 = r3.getProfileId()
        L_0x003e:
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r2)
            if (r0 != 0) goto L_0x0046
            r0 = 1
            goto L_0x0047
        L_0x0046:
            r0 = 0
        L_0x0047:
            r1.setEnabled(r0)
        L_0x004a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.internet.multiwan.view.InternetMultiWanProfileActivity.k3():void");
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: F2 */
    public o7.b t1(@Nullable Bundle bundle) {
        o7.b c10 = o7.b.c(getLayoutInflater());
        f0.o(c10, "inflate(layoutInflater)");
        return c10;
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        U2();
        e3();
        M2().v();
    }

    public boolean onCreateOptionsMenu(@Nullable Menu menu) {
        MenuItem add = menu != null ? menu.add(c.k.common_save) : null;
        this.S = add;
        if (add != null) {
            add.setShowAsAction(2);
        }
        k3();
        return true;
    }

    public boolean onOptionsItemSelected(@NotNull MenuItem menuItem) {
        ProfileInfo profileInfo;
        String profileId;
        f0.p(menuItem, "item");
        if (!f0.g(menuItem, this.S)) {
            return super.onOptionsItemSelected(menuItem);
        }
        InternetMultiWanProfile G2 = G2();
        if (!(G2 == null || (profileInfo = G2.getProfileInfo()) == null || (profileId = profileInfo.getProfileId()) == null)) {
            M2().E(true, profileId);
        }
        return true;
    }
}
