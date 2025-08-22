package com.tplink.lib.networktoolsbox.ui.permission.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.tplink.lib.networktoolsbox.common.base.BaseFragment;
import ic.c2;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u000f2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\r\u0010\u000eJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J$\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014J\u0012\u0010\f\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¨\u0006\u0011"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/permission/view/WifiInterferLocationWhyFragment;", "Lcom/tplink/lib/networktoolsbox/common/base/BaseFragment;", "Lic/c2;", "Lkotlin/d1;", "J0", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "I0", "G0", "<init>", "()V", "f", "a", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class WifiInterferLocationWhyFragment extends BaseFragment<c2> {
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public static final a f54462f = new a((u) null);

    /* renamed from: g  reason: collision with root package name */
    private static c f54463g;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\u0006"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/permission/view/WifiInterferLocationWhyFragment$a;", "", "Lcom/tplink/lib/networktoolsbox/ui/permission/view/WifiInterferLocationWhyFragment;", "a", "<init>", "()V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final WifiInterferLocationWhyFragment a() {
            return new WifiInterferLocationWhyFragment();
        }
    }

    private final void J0() {
        ((c2) u0()).f66314c.setOnClickListener(new a(this));
    }

    /* access modifiers changed from: private */
    public static final void K0(WifiInterferLocationWhyFragment wifiInterferLocationWhyFragment, View view) {
        if (f54463g == null) {
            f54463g = new c();
        }
        if (!f54463g.b(d.b("com/tplink/lib/networktoolsbox/ui/permission/view/WifiInterferLocationWhyFragment", "initView$lambda$0", new Object[]{view}))) {
            f0.p(wifiInterferLocationWhyFragment, "this$0");
            FragmentActivity activity = wifiInterferLocationWhyFragment.getActivity();
            if (activity != null) {
                activity.onBackPressed();
            }
        }
    }

    /* access modifiers changed from: protected */
    public void G0(@Nullable Bundle bundle) {
        J0();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: I0 */
    public c2 o0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        c2 c10 = c2.c(getLayoutInflater());
        f0.o(c10, "inflate(layoutInflater)");
        return c10;
    }
}
