package com.tplink.apps.feature.advanced.more.mountingguide.view;

import android.content.DialogInterface;
import android.os.Bundle;
import androidx.appcompat.app.c;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelLazy;
import androidx.navigation.NavGraph;
import androidx.navigation.fragment.f;
import androidx.navigation.o;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.advanced.more.c;
import com.tplink.apps.feature.advanced.more.mountingguide.viewModel.MountGuideViewModel;
import dagger.hilt.android.AndroidEntryPoint;
import gm.l;
import k7.d;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x2.b;

@AndroidEntryPoint
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 \u001b2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001cB\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\u0012\u0010\t\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014J\u0012\u0010\n\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0016\u0010\u0012\u001a\u00020\u000f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0018\u001a\u00020\u00138BX\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001d"}, d2 = {"Lcom/tplink/apps/feature/advanced/more/mountingguide/view/MountingGuideActivity;", "Lcom/tplink/apps/architecture/BaseMvvmActivity;", "Lk7/d;", "Lkotlin/d1;", "s2", "r2", "t2", "Landroid/os/Bundle;", "savedInstanceState", "p2", "e2", "Landroidx/appcompat/app/c;", "S", "Landroidx/appcompat/app/c;", "exitDialog", "", "W", "Z", "isNetworkChange", "Lcom/tplink/apps/feature/advanced/more/mountingguide/viewModel/MountGuideViewModel;", "X", "Lkotlin/p;", "q2", "()Lcom/tplink/apps/feature/advanced/more/mountingguide/viewModel/MountGuideViewModel;", "viewModel", "<init>", "()V", "Y", "a", "more_release"}, k = 1, mv = {1, 7, 1})
public final class MountingGuideActivity extends Hilt_MountingGuideActivity<d> {
    @NotNull
    public static final a Y = new a((u) null);
    @NotNull
    public static final String Z = "FROM_ONBOARDING";
    @NotNull

    /* renamed from: b1  reason: collision with root package name */
    public static final String f30136b1 = "NETWORK_CHANGE";
    @Nullable
    private c S;
    private boolean W;
    @NotNull
    private final p X = new ViewModelLazy(n0.d(MountGuideViewModel.class), new MountingGuideActivity$special$$inlined$viewModels$default$2(this), new MountingGuideActivity$special$$inlined$viewModels$default$1(this), new MountingGuideActivity$special$$inlined$viewModels$default$3((gm.a) null, this));

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\b"}, d2 = {"Lcom/tplink/apps/feature/advanced/more/mountingguide/view/MountingGuideActivity$a;", "", "", "FROM_ONBOARDING", "Ljava/lang/String;", "NETWORK_CHANGE", "<init>", "()V", "more_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    private final MountGuideViewModel q2() {
        return (MountGuideViewModel) this.X.getValue();
    }

    /* access modifiers changed from: private */
    public final void r2() {
        finish();
    }

    private final void s2() {
        boolean booleanExtra = getIntent().getBooleanExtra(Z, false);
        this.W = getIntent().getBooleanExtra(f30136b1, false);
        Fragment r02 = B0().r0(c.C0293c.nav_host_fragment);
        if (r02 != null) {
            NavGraph K = f.a(r02).K();
            o a10 = new o.a().b(Boolean.valueOf(booleanExtra)).a();
            o a11 = new o.a().b(Boolean.valueOf(this.W)).a();
            K.c(Z, a10);
            K.c(f30136b1, a11);
        }
    }

    /* access modifiers changed from: private */
    public final void t2() {
        androidx.appcompat.app.c cVar;
        if (this.S == null) {
            this.S = new b(this).m(c.g.mp_ad_mount_exit_message).B(c.g.mp_ad_common_quit, new g(this)).r(c.k.common_cancel, (DialogInterface.OnClickListener) null).a();
        }
        androidx.appcompat.app.c cVar2 = this.S;
        boolean z10 = false;
        if (cVar2 != null && !cVar2.isShowing()) {
            z10 = true;
        }
        if (z10 && (cVar = this.S) != null) {
            cVar.show();
        }
    }

    /* access modifiers changed from: private */
    public static final void u2(MountingGuideActivity mountingGuideActivity, DialogInterface dialogInterface, int i10) {
        f0.p(mountingGuideActivity, "this$0");
        if (mountingGuideActivity.getIntent().getBooleanExtra(Z, false)) {
            mountingGuideActivity.finish();
        }
    }

    /* access modifiers changed from: private */
    public static final void v2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void w2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        s2();
        q2().n().j(this, new h(new MountingGuideActivity$subscribeViewModel$1(this)));
        q2().o().j(this, new i(new MountingGuideActivity$subscribeViewModel$2(this)));
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: p2 */
    public d t1(@Nullable Bundle bundle) {
        d c10 = d.c(getLayoutInflater());
        f0.o(c10, "inflate(layoutInflater)");
        return c10;
    }
}
