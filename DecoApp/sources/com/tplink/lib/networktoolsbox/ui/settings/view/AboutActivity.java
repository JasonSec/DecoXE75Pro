package com.tplink.lib.networktoolsbox.ui.settings.view;

import android.os.Bundle;
import android.view.MenuItem;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.common.base.BaseActivity;
import com.tplink.lib.networktoolsbox.ui.settings.AboutAdapter;
import com.tplink.lib.networktoolsbox.ui.settings.model.AboutItem;
import com.tplink.lib.networktoolsbox.ui.settings.model.AboutItemType;
import com.tplink.libtputility.platform.PlatformUtils;
import ic.a;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\u0012\u0010\t\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014J\u0012\u0010\n\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014J\u0010\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016R\u001b\u0010\u0014\u001a\u00020\u000f8FX\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0017"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/settings/view/AboutActivity;", "Lcom/tplink/lib/networktoolsbox/common/base/BaseActivity;", "Lic/a;", "Lkotlin/d1;", "R2", "Q2", "P2", "Landroid/os/Bundle;", "savedInstanceState", "N2", "e2", "Landroid/view/MenuItem;", "item", "", "onOptionsItemSelected", "Lcom/tplink/lib/networktoolsbox/ui/settings/AboutAdapter;", "W", "Lkotlin/p;", "O2", "()Lcom/tplink/lib/networktoolsbox/ui/settings/AboutAdapter;", "adapter", "<init>", "()V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
@Route(path = "/about/Main")
public final class AboutActivity extends BaseActivity<a> {
    @NotNull
    private final p W = r.a(new AboutActivity$adapter$2(this));

    private final void P2() {
        ((a) J1()).f66226e.setText(getString(c.r.tools_about_app_version, new Object[]{PlatformUtils.n(getApplication(), getPackageName())}));
        O2().f(CollectionsKt__CollectionsKt.M(new AboutItem(c.r.tools_terms_of_use, AboutItemType.TERM_OF_US), new AboutItem(c.r.tools_privacy_policy, AboutItemType.PRIVACY_POLICY), new AboutItem(c.r.tools_settings_about_licenses, AboutItemType.LICENSES)));
    }

    private final void Q2() {
        f1(((a) J1()).f66225d);
    }

    private final void R2() {
        Q2();
        ((a) J1()).f66224c.setAdapter(O2());
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: N2 */
    public a t1(@Nullable Bundle bundle) {
        a c10 = a.c(getLayoutInflater());
        f0.o(c10, "inflate(layoutInflater)");
        return c10;
    }

    @NotNull
    public final AboutAdapter O2() {
        return (AboutAdapter) this.W.getValue();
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
