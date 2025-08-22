package com.tplink.lib.networktoolsbox.ui.vpn.view;

import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.app.ActionBar;
import androidx.fragment.app.FragmentManager;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tplink.lib.networktoolsbox.common.base.BaseActivity;
import ic.r;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\u0012\u0010\b\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014J\u0012\u0010\t\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014J\u0010\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016R\u001b\u0010\u0013\u001a\u00020\u000e8BX\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0016"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/vpn/view/VPNActivity;", "Lcom/tplink/lib/networktoolsbox/common/base/BaseActivity;", "Lic/r;", "Lkotlin/d1;", "S2", "Q2", "Landroid/os/Bundle;", "savedInstanceState", "O2", "e2", "Landroid/view/MenuItem;", "item", "", "onOptionsItemSelected", "Lcom/tplink/lib/networktoolsbox/ui/vpn/view/VPNPurchaseFragment;", "W", "Lkotlin/p;", "P2", "()Lcom/tplink/lib/networktoolsbox/ui/vpn/view/VPNPurchaseFragment;", "purchaseFragment", "<init>", "()V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
@Route(path = "/vpn/Main")
public final class VPNActivity extends BaseActivity<r> {
    private static c X;
    @NotNull
    private final p W = r.a(VPNActivity$purchaseFragment$2.f54827a);

    private final VPNPurchaseFragment P2() {
        return (VPNPurchaseFragment) this.W.getValue();
    }

    private final void Q2() {
        ((r) J1()).f66715e.setOnClickListener(new a(this));
    }

    /* access modifiers changed from: private */
    public static final void R2(VPNActivity vPNActivity, View view) {
        if (X == null) {
            X = new c();
        }
        if (!X.b(d.b("com/tplink/lib/networktoolsbox/ui/vpn/view/VPNActivity", "initClick$lambda$0", new Object[]{view}))) {
            f0.p(vPNActivity, "this$0");
            VPNPurchaseFragment P2 = vPNActivity.P2();
            FragmentManager B0 = vPNActivity.B0();
            f0.o(B0, "supportFragmentManager");
            P2.show(B0, n0.d(VPNPurchaseFragment.class).t());
        }
    }

    private final void S2() {
        f1(((r) J1()).f66712b);
        ActionBar W0 = W0();
        if (W0 != null) {
            W0.d0(false);
        }
        Q2();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: O2 */
    public r t1(@Nullable Bundle bundle) {
        r c10 = r.c(getLayoutInflater());
        f0.o(c10, "inflate(layoutInflater)");
        return c10;
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        S2();
    }

    public boolean onOptionsItemSelected(@NotNull MenuItem menuItem) {
        f0.p(menuItem, "item");
        onBackPressed();
        return super.onOptionsItemSelected(menuItem);
    }
}
