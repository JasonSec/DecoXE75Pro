package com.tplink.apps.feature.nat.scaffold.view;

import android.os.Bundle;
import android.view.View;
import android.widget.CompoundButton;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModelLazy;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.nat.c;
import com.tplink.apps.feature.nat.scaffold.viewmodel.NatViewModel;
import com.tplink.design.snackbar.TPSnackBar;
import dagger.hilt.android.AndroidEntryPoint;
import gm.a;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import y7.e;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\u0012\u0010\t\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002J\b\u0010\n\u001a\u00020\u0003H\u0002J\b\u0010\u000b\u001a\u00020\u0003H\u0002J\u0012\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014J\u0012\u0010\u000f\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014R\u001b\u0010\u0015\u001a\u00020\u00108BX\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0018"}, d2 = {"Lcom/tplink/apps/feature/nat/scaffold/view/NatActivity;", "Lcom/tplink/apps/architecture/BaseMvvmActivity;", "Ly7/e;", "Lkotlin/d1;", "y2", "w2", "x2", "", "enable", "B2", "v2", "t2", "Landroid/os/Bundle;", "savedInstanceState", "r2", "e2", "Lcom/tplink/apps/feature/nat/scaffold/viewmodel/NatViewModel;", "S", "Lkotlin/p;", "s2", "()Lcom/tplink/apps/feature/nat/scaffold/viewmodel/NatViewModel;", "natViewModel", "<init>", "()V", "nat_release"}, k = 1, mv = {1, 7, 1})
@AndroidEntryPoint
public final class NatActivity extends Hilt_NatActivity<e> {
    @NotNull
    private final p S = new ViewModelLazy(n0.d(NatViewModel.class), new NatActivity$special$$inlined$viewModels$default$2(this), new NatActivity$special$$inlined$viewModels$default$1(this), new NatActivity$special$$inlined$viewModels$default$3((a) null, this));

    /* access modifiers changed from: private */
    public static final void A2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final void B2(String str) {
        e eVar = (e) J1();
        eVar.f35317b.getActionSwitch().setStateLoading(false);
        eVar.f35317b.getActionSwitch().setChecked(f0.g(str, "on"));
    }

    public static final /* synthetic */ e n2(NatActivity natActivity) {
        return (e) natActivity.J1();
    }

    private final NatViewModel s2() {
        return (NatViewModel) this.S.getValue();
    }

    private final void t2() {
        View findViewById = findViewById(c.g.toolbar);
        f0.o(findViewById, "findViewById(com.tplink.apps.design.R.id.toolbar)");
        ((Toolbar) findViewById).setTitle(c.e.mp_wl_common_nat);
        e eVar = (e) J1();
        eVar.f35317b.getActionSwitch().setOnUserCheckedChangeListener(new c(this));
        eVar.f35317b.getActionSwitch().setLoadingEnable(true);
    }

    /* access modifiers changed from: private */
    public static final void u2(NatActivity natActivity, CompoundButton compoundButton, boolean z10, boolean z11) {
        f0.p(natActivity, "this$0");
        f0.p(compoundButton, "<anonymous parameter 0>");
        if (z11) {
            natActivity.s2().m(z10);
        }
    }

    private final void v2() {
        s2().l();
    }

    /* access modifiers changed from: private */
    public final void w2() {
        TPSnackBar.Companion companion = TPSnackBar.f46707y;
        String string = getString(c.k.common_failed);
        f0.o(string, "getString(com.tplink.app…n.R.string.common_failed)");
        ConstraintLayout b10 = ((e) J1()).getRoot();
        f0.o(b10, "viewBinding.root");
        companion.h(string, b10);
    }

    /* access modifiers changed from: private */
    public final void x2() {
        TPSnackBar.Companion companion = TPSnackBar.f46707y;
        ConstraintLayout b10 = ((e) J1()).getRoot();
        f0.o(b10, "viewBinding.root");
        String string = getString(c.k.save_fail_note, new Object[]{getString(c.e.mp_wl_common_nat)});
        f0.o(string, "getString(com.tplink.app…string.mp_wl_common_nat))");
        companion.b(b10, string, NatActivity$showSaveFail$1.f33027a);
    }

    private final void y2() {
        s2().j().j(this, new a(new NatActivity$subscribeToViewModel$1(this)));
        s2().k().j(this, new b(new NatActivity$subscribeToViewModel$2(this)));
    }

    /* access modifiers changed from: private */
    public static final void z2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        t2();
        v2();
        y2();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: r2 */
    public e t1(@Nullable Bundle bundle) {
        e c10 = e.c(getLayoutInflater());
        f0.o(c10, "inflate(layoutInflater)");
        return c10;
    }
}
