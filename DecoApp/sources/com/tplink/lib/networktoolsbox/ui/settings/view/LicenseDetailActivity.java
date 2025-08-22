package com.tplink.lib.networktoolsbox.ui.settings.view;

import android.os.Bundle;
import android.view.MenuItem;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tplink.lib.networktoolsbox.common.base.BaseActivity;
import ic.f;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\u0012\u0010\b\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014J\u0012\u0010\t\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014J\u0010\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¨\u0006\u0010"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/settings/view/LicenseDetailActivity;", "Lcom/tplink/lib/networktoolsbox/common/base/BaseActivity;", "Lic/f;", "Lkotlin/d1;", "P2", "O2", "Landroid/os/Bundle;", "savedInstanceState", "N2", "e2", "Landroid/view/MenuItem;", "item", "", "onOptionsItemSelected", "<init>", "()V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
@Route(path = "/about/LICENSE_DETAIL")
public final class LicenseDetailActivity extends BaseActivity<f> {
    private final void O2() {
        f1(((f) J1()).f66392c);
    }

    private final void P2() {
        O2();
        String stringExtra = getIntent().getStringExtra("name");
        int intExtra = getIntent().getIntExtra("contentId", 0);
        ((f) J1()).f66392c.setTitle((CharSequence) stringExtra);
        if (intExtra > 0) {
            ((f) J1()).f66393d.setText(getString(intExtra));
        }
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: N2 */
    public f t1(@Nullable Bundle bundle) {
        f c10 = f.c(getLayoutInflater());
        f0.o(c10, "inflate(layoutInflater)");
        return c10;
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        P2();
    }

    public boolean onOptionsItemSelected(@NotNull MenuItem menuItem) {
        f0.p(menuItem, "item");
        onBackPressed();
        return super.onOptionsItemSelected(menuItem);
    }
}
