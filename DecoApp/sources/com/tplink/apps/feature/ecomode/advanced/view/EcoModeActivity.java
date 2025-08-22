package com.tplink.apps.feature.ecomode.advanced.view;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelLazy;
import androidx.navigation.NavController;
import androidx.navigation.fragment.NavHostFragment;
import androidx.navigation.ui.d;
import com.tplink.apps.feature.advanced.ecomode.c;
import com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel;
import com.tplink.apps.feature.ecomode.analysis.EcoModeAnalysis;
import com.tplink.apps.feature.ecomode.analysis.EcoModeEntryAnalysisBean;
import dagger.hilt.android.AndroidEntryPoint;
import j7.a;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u0012\u0010\u0007\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014J\u0012\u0010\b\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014J\u0006\u0010\t\u001a\u00020\u0003J\u0006\u0010\n\u001a\u00020\u0003R\u001b\u0010\u0010\u001a\u00020\u000b8BX\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0013"}, d2 = {"Lcom/tplink/apps/feature/ecomode/advanced/view/EcoModeActivity;", "Lcom/tplink/apps/architecture/BaseMvvmActivity;", "Lj7/a;", "Lkotlin/d1;", "o2", "Landroid/os/Bundle;", "savedInstanceState", "k2", "e2", "n2", "l2", "Lcom/tplink/apps/feature/ecomode/advanced/viewmodel/EcoModeViewModel;", "S", "Lkotlin/p;", "m2", "()Lcom/tplink/apps/feature/ecomode/advanced/viewmodel/EcoModeViewModel;", "viewModel", "<init>", "()V", "ecomode_release"}, k = 1, mv = {1, 7, 1})
@AndroidEntryPoint
public final class EcoModeActivity extends Hilt_EcoModeActivity<a> {
    @NotNull
    private final p S = new ViewModelLazy(n0.d(EcoModeViewModel.class), new EcoModeActivity$special$$inlined$viewModels$default$2(this), new EcoModeActivity$special$$inlined$viewModels$default$1(this), new EcoModeActivity$special$$inlined$viewModels$default$3((gm.a) null, this));

    private final EcoModeViewModel m2() {
        return (EcoModeViewModel) this.S.getValue();
    }

    private final void o2() {
        if (m2().L2() && m2().q1() != null) {
            String q12 = m2().q1();
            f0.m(q12);
            W1(EcoModeAnalysis.CATEGORY_ECO_MODE_AUTO, "ActionEntry", new EcoModeEntryAnalysisBean(q12).toString());
        }
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        l2();
        n2();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: k2 */
    public a t1(@Nullable Bundle bundle) {
        a c10 = a.c(getLayoutInflater());
        f0.o(c10, "inflate(layoutInflater)");
        return c10;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000a, code lost:
        r1 = r1.getExtras();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void l2() {
        /*
            r3 = this;
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r0 = r3.m2()
            android.content.Intent r1 = r3.getIntent()
            if (r1 == 0) goto L_0x0017
            android.os.Bundle r1 = r1.getExtras()
            if (r1 == 0) goto L_0x0017
            java.lang.String r2 = "entry"
            java.lang.String r1 = r1.getString(r2)
            goto L_0x0018
        L_0x0017:
            r1 = 0
        L_0x0018:
            r0.K3(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.ecomode.advanced.view.EcoModeActivity.l2():void");
    }

    public final void n2() {
        o2();
        Fragment r02 = B0().r0(c.e.nav_host_fragment);
        f0.n(r02, "null cannot be cast to non-null type androidx.navigation.fragment.NavHostFragment");
        NavController g02 = ((NavHostFragment) r02).g0();
        d a10 = new d.a(new int[0]).a();
        if (W0() != null) {
            androidx.navigation.ui.c.b(this, g02, a10);
        }
    }
}
