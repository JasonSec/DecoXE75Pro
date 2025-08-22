package com.tplink.lib.networktoolsbox.ui.guiding.view;

import android.os.Bundle;
import android.view.MenuItem;
import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.NavHostFragment;
import androidx.navigation.g0;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tplink.base.util.y;
import com.tplink.lib.networktoolsbox.NetworkToolsBox;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.common.base.BaseActivity;
import ic.i;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\r\u0010\u000eJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u0012\u0010\u0007\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014J\u0012\u0010\b\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014J\u0010\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¨\u0006\u000f"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/guiding/view/GuideActivity;", "Lcom/tplink/lib/networktoolsbox/common/base/BaseActivity;", "Lic/i;", "Lkotlin/d1;", "O2", "Landroid/os/Bundle;", "savedInstanceState", "N2", "e2", "Landroid/view/MenuItem;", "item", "", "onOptionsItemSelected", "<init>", "()V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
@Route(path = "/guiding/Main")
public final class GuideActivity extends BaseActivity<i> {
    private final void O2() {
        super.y2(GuideActivity$observeWifiChange$1.f54301a, GuideActivity$observeWifiChange$2.f54302a, GuideActivity$observeWifiChange$3.f54303a, GuideActivity$observeWifiChange$4.f54304a);
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: N2 */
    public i t1(@Nullable Bundle bundle) {
        int i10;
        g0 g0Var;
        i c10 = i.c(getLayoutInflater());
        f0.o(c10, "inflate(layoutInflater)");
        y.f(this, getResources().getColor(c.f.tools_guiding_background));
        Fragment r02 = B0().r0(c.i.nav_host_fragment);
        f0.n(r02, "null cannot be cast to non-null type androidx.navigation.fragment.NavHostFragment");
        NavHostFragment navHostFragment = (NavHostFragment) r02;
        if (NetworkToolsBox.Companion.d()) {
            g0Var = navHostFragment.g0().M();
            i10 = c.o.tools_guide_navi;
        } else {
            g0Var = navHostFragment.g0().M();
            i10 = c.o.tools_embedded_guide_navi;
        }
        navHostFragment.g0().M0(g0Var.b(i10));
        return c10;
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        O2();
    }

    public boolean onOptionsItemSelected(@NotNull MenuItem menuItem) {
        f0.p(menuItem, "item");
        if (menuItem.getItemId() != 16908332) {
            return false;
        }
        onBackPressed();
        return true;
    }
}
