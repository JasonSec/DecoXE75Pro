package com.tplink.lib.networktoolsbox.ui.settings.view;

import android.os.Bundle;
import android.view.MenuItem;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.common.base.BaseActivity;
import com.tplink.lib.networktoolsbox.ui.settings.LicenseAdapter;
import com.tplink.lib.networktoolsbox.ui.settings.model.LicenseItem;
import ic.e;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\u0012\u0010\t\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014J\u0012\u0010\n\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014J\u0010\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016R\u001b\u0010\u0014\u001a\u00020\u000f8FX\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0017"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/settings/view/LicenseListActivity;", "Lcom/tplink/lib/networktoolsbox/common/base/BaseActivity;", "Lic/e;", "Lkotlin/d1;", "R2", "Q2", "P2", "Landroid/os/Bundle;", "savedInstanceState", "N2", "e2", "Landroid/view/MenuItem;", "item", "", "onOptionsItemSelected", "Lcom/tplink/lib/networktoolsbox/ui/settings/LicenseAdapter;", "W", "Lkotlin/p;", "O2", "()Lcom/tplink/lib/networktoolsbox/ui/settings/LicenseAdapter;", "adapter", "<init>", "()V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
@Route(path = "/about/LICENSE_LIST")
public final class LicenseListActivity extends BaseActivity<e> {
    @NotNull
    private final p W = r.a(LicenseListActivity$adapter$2.f54620a);

    private final void P2() {
        O2().f(CollectionsKt__CollectionsKt.M(new LicenseItem("Gson", c.r.about_license_gson), new LicenseItem("Logger", c.r.about_license_logger), new LicenseItem("lottie-android", c.r.about_license_lottie), new LicenseItem("OkHttp", c.r.about_license_ok_http), new LicenseItem("RippleEffect", c.r.about_license_rippleeffect), new LicenseItem("RxJava", c.r.about_license_rxjava), new LicenseItem("RxAndroid", c.r.about_license_rxandroid)));
    }

    private final void Q2() {
        f1(((e) J1()).f66379c);
    }

    private final void R2() {
        Q2();
        ((e) J1()).f66378b.setAdapter(O2());
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: N2 */
    public e t1(@Nullable Bundle bundle) {
        e c10 = e.c(getLayoutInflater());
        f0.o(c10, "inflate(layoutInflater)");
        return c10;
    }

    @NotNull
    public final LicenseAdapter O2() {
        return (LicenseAdapter) this.W.getValue();
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        R2();
        P2();
    }

    public boolean onOptionsItemSelected(@NotNull MenuItem menuItem) {
        f0.p(menuItem, "item");
        onBackPressed();
        return super.onOptionsItemSelected(menuItem);
    }
}
