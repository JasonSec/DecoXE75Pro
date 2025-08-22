package com.tplink.lib.networktoolsbox.ui.permission.view;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.tplink.base.util.g;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.lib.networktoolsbox.c;
import ic.v;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0018\u0010\b\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u001a\u0010\r\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016R\u0016\u0010\u0011\u001a\u00020\u000e8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0017\u001a\u00020\u00128BX\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u001a"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/permission/view/LocationDialogFragment;", "Lcom/tplink/design/bottomsheet/TPModalBottomSheet;", "Lkotlin/d1;", "I2", "Landroidx/fragment/app/Fragment;", "fragment", "", "tag", "G2", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "L1", "Lic/v;", "X", "Lic/v;", "binding", "Lcom/tplink/lib/networktoolsbox/ui/permission/view/WifiInterferLocationWhyFragment;", "Y", "Lkotlin/p;", "H2", "()Lcom/tplink/lib/networktoolsbox/ui/permission/view/WifiInterferLocationWhyFragment;", "locationNoticeFragment", "<init>", "()V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class LocationDialogFragment extends TPModalBottomSheet {
    private v X;
    @NotNull
    private final p Y = r.a(LocationDialogFragment$locationNoticeFragment$2.f54461a);

    private final void G2(Fragment fragment, String str) {
        getChildFragmentManager().u().g(c.i.container_ly, fragment, str).r();
    }

    private final WifiInterferLocationWhyFragment H2() {
        return (WifiInterferLocationWhyFragment) this.Y.getValue();
    }

    private final void I2() {
        WifiInterferLocationWhyFragment H2 = H2();
        String name = H2().getClass().getName();
        f0.o(name, "locationNoticeFragment.javaClass.name");
        G2(H2, name);
    }

    public void L1(@NotNull View view, @Nullable Bundle bundle) {
        f0.p(view, "view");
        super.L1(view, bundle);
        v a10 = v.a(view);
        f0.o(a10, "bind(view)");
        this.X = a10;
        W1(Integer.valueOf(g.a(400.0f)));
        I2();
    }
}
