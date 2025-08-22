package com.tplink.lib.networktoolsbox.ui.permission.view;

import android.os.Bundle;
import android.view.MenuItem;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tplink.lib.networktoolsbox.common.base.BaseActivity;
import com.tplink.lib.networktoolsbox.ui.permission.viewModel.PermissionViewModel;
import ic.g;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(path = "/permission/Permission")
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 \u00152\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0016B\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u0012\u0010\u0007\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014J\u0012\u0010\b\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014J\u0010\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016R\u001b\u0010\u0012\u001a\u00020\r8BX\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0017"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/permission/view/WifiLocationPermissionActivity;", "Lcom/tplink/lib/networktoolsbox/common/base/BaseActivity;", "Lic/g;", "Lkotlin/d1;", "Q2", "Landroid/os/Bundle;", "savedInstanceState", "O2", "e2", "Landroid/view/MenuItem;", "item", "", "onOptionsItemSelected", "Lcom/tplink/lib/networktoolsbox/ui/permission/viewModel/PermissionViewModel;", "W", "Lkotlin/p;", "P2", "()Lcom/tplink/lib/networktoolsbox/ui/permission/viewModel/PermissionViewModel;", "mViewModel", "<init>", "()V", "X", "a", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class WifiLocationPermissionActivity extends BaseActivity<g> {
    @NotNull
    public static final a X = new a((u) null);
    @NotNull
    public static final String Y = "from";
    public static final int Z = 0;

    /* renamed from: b1  reason: collision with root package name */
    public static final int f54468b1 = 1;
    @NotNull
    private final p W = r.a(new WifiLocationPermissionActivity$mViewModel$2(this));

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0006XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00058\u0006XT¢\u0006\u0006\n\u0004\b\b\u0010\u0007¨\u0006\u000b"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/permission/view/WifiLocationPermissionActivity$a;", "", "", "FROM", "Ljava/lang/String;", "", "FROM_EXAM", "I", "FROM_INTERFER", "<init>", "()V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    /* access modifiers changed from: private */
    public final PermissionViewModel P2() {
        return (PermissionViewModel) this.W.getValue();
    }

    private final void Q2() {
        super.y2(WifiLocationPermissionActivity$observeWifiChange$1.f54469a, new WifiLocationPermissionActivity$observeWifiChange$2(this), new WifiLocationPermissionActivity$observeWifiChange$3(this), WifiLocationPermissionActivity$observeWifiChange$4.f54470a);
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: O2 */
    public g t1(@Nullable Bundle bundle) {
        g c10 = g.c(getLayoutInflater());
        f0.o(c10, "inflate(layoutInflater)");
        return c10;
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        Q2();
    }

    public boolean onOptionsItemSelected(@NotNull MenuItem menuItem) {
        f0.p(menuItem, "item");
        return false;
    }
}
