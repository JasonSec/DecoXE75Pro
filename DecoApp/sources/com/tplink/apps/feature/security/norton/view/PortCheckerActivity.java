package com.tplink.apps.feature.security.norton.view;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import androidx.navigation.fragment.NavHostFragment;
import androidx.navigation.ui.d;
import com.tplink.apps.architecture.BaseMvvmActivity;
import com.tplink.apps.feature.security.norton.analysis.NortonAnalysis;
import com.tplink.apps.feature.security.norton.c;
import dagger.hilt.android.AndroidEntryPoint;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q8.b;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u0005\u001a\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0014J\u0012\u0010\u0007\u001a\u00020\u00062\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0014J\b\u0010\b\u001a\u00020\u0006H\u0014¨\u0006\u000b"}, d2 = {"Lcom/tplink/apps/feature/security/norton/view/PortCheckerActivity;", "Lcom/tplink/apps/architecture/BaseMvvmActivity;", "Lq8/b;", "Landroid/os/Bundle;", "savedInstanceState", "k2", "Lkotlin/d1;", "e2", "onDestroy", "<init>", "()V", "norton_release"}, k = 1, mv = {1, 7, 1})
@AndroidEntryPoint
public final class PortCheckerActivity extends Hilt_PortCheckerActivity<b> {
    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        Fragment r02 = B0().r0(c.C0342c.nav_host_fragment);
        f0.n(r02, "null cannot be cast to non-null type androidx.navigation.fragment.NavHostFragment");
        NavController g02 = ((NavHostFragment) r02).g0();
        d a10 = new d.a(new int[0]).a();
        if (W0() != null) {
            androidx.navigation.ui.c.b(this, g02, a10);
        }
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: k2 */
    public b t1(@Nullable Bundle bundle) {
        b c10 = b.c(getLayoutInflater());
        f0.o(c10, "inflate(layoutInflater)");
        return c10;
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        BaseMvvmActivity.X1(this, "N360", NortonAnalysis.ACTION_NORTON_OPEN_PORT_CHECKER, (String) null, 4, (Object) null);
        super.onDestroy();
    }
}
