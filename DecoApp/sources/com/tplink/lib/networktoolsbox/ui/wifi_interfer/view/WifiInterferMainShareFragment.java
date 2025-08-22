package com.tplink.lib.networktoolsbox.ui.wifi_interfer.view;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Checkable;
import androidx.constraintlayout.helper.widget.Layer;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.y;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.util.accessibility.g;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.common.base.BaseActivity;
import com.tplink.lib.networktoolsbox.common.base.BaseFragment;
import com.tplink.lib.networktoolsbox.common.utils.extend.ExtensionKt;
import com.tplink.lib.networktoolsbox.ui.wifi_interfer.view.history.HistoryModalFragment;
import com.tplink.lib.networktoolsbox.ui.wifi_interfer.viewModel.WifiInterferViewModel;
import gm.l;
import ic.a2;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u001d2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001eB\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0003H\u0003J$\u0010\u000e\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014J\u0012\u0010\u000f\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014R\u001b\u0010\u0015\u001a\u00020\u00108FX\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001b\u0010\u001a\u001a\u00020\u00168BX\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0012\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001f"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/wifi_interfer/view/WifiInterferMainShareFragment;", "Lcom/tplink/lib/networktoolsbox/common/base/BaseFragment;", "Lic/a2;", "Lkotlin/d1;", "T0", "a1", "U0", "Z0", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Q0", "G0", "Lcom/tplink/lib/networktoolsbox/ui/wifi_interfer/view/history/HistoryModalFragment;", "f", "Lkotlin/p;", "R0", "()Lcom/tplink/lib/networktoolsbox/ui/wifi_interfer/view/history/HistoryModalFragment;", "historyModalSheet", "Lcom/tplink/lib/networktoolsbox/ui/wifi_interfer/viewModel/WifiInterferViewModel;", "g", "S0", "()Lcom/tplink/lib/networktoolsbox/ui/wifi_interfer/viewModel/WifiInterferViewModel;", "mViewModel", "<init>", "()V", "h", "a", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class WifiInterferMainShareFragment extends BaseFragment<a2> {
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public static final a f54846h = new a((u) null);

    /* renamed from: i  reason: collision with root package name */
    private static c f54847i;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final p f54848f = r.a(WifiInterferMainShareFragment$historyModalSheet$2.f54850a);
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final p f54849g = r.a(new WifiInterferMainShareFragment$mViewModel$2(this));

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\u0006"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/wifi_interfer/view/WifiInterferMainShareFragment$a;", "", "Lcom/tplink/lib/networktoolsbox/ui/wifi_interfer/view/WifiInterferMainShareFragment;", "a", "<init>", "()V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final WifiInterferMainShareFragment a() {
            return new WifiInterferMainShareFragment();
        }
    }

    public static final /* synthetic */ a2 N0(WifiInterferMainShareFragment wifiInterferMainShareFragment) {
        return (a2) wifiInterferMainShareFragment.u0();
    }

    /* access modifiers changed from: private */
    public final WifiInterferViewModel S0() {
        return (WifiInterferViewModel) this.f54849g.getValue();
    }

    private final void T0() {
        y.a(this).d(new WifiInterferMainShareFragment$initView$1(this, (kotlin.coroutines.c<? super WifiInterferMainShareFragment$initView$1>) null));
        U0();
        ((a2) u0()).f66244k.setEndContentDescription(c.r.common_history);
        ((a2) u0()).f66244k.setStartContentDescription(c.r.talkback_back);
        g.b(((a2) u0()).f66244k.getEndOptionView());
        Layer layer = ((a2) u0()).f66239f;
        f0.o(layer, "mViewBinding.clCard2Content1");
        g.g(layer).r(new WifiInterferMainShareFragment$initView$2(this));
        TPTwoLineItemView tPTwoLineItemView = ((a2) u0()).f66246m;
        f0.o(tPTwoLineItemView, "mViewBinding.wifiItemConnect");
        g.g(tPTwoLineItemView).h(new WifiInterferMainShareFragment$initView$3(this));
    }

    private final void U0() {
        ((a2) u0()).f66247n.setOnClickListener(new i(this));
        ((a2) u0()).f66246m.setOnClickListener(new j(this));
        ((a2) u0()).f66235b.setOnClickListener(new k(this));
        ((a2) u0()).f66236c.setOnClickListener(new l(this));
        ((a2) u0()).f66244k.setActionListener(new WifiInterferMainShareFragment$setOnClick$5(this));
    }

    /* access modifiers changed from: private */
    public static final void V0(WifiInterferMainShareFragment wifiInterferMainShareFragment, View view) {
        if (f54847i == null) {
            f54847i = new sb.c();
        }
        if (!f54847i.b(d.b("com/tplink/lib/networktoolsbox/ui/wifi_interfer/view/WifiInterferMainShareFragment", "setOnClick$lambda$3", new Object[]{view}))) {
            f0.p(wifiInterferMainShareFragment, "this$0");
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis - ExtensionKt.D(view) > 800 || (view instanceof Checkable)) {
                ExtensionKt.V(view, currentTimeMillis);
                wifiInterferMainShareFragment.startActivity(new Intent("android.settings.WIFI_SETTINGS"));
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void W0(WifiInterferMainShareFragment wifiInterferMainShareFragment, View view) {
        if (f54847i == null) {
            f54847i = new sb.c();
        }
        if (!f54847i.b(d.b("com/tplink/lib/networktoolsbox/ui/wifi_interfer/view/WifiInterferMainShareFragment", "setOnClick$lambda$5", new Object[]{view}))) {
            f0.p(wifiInterferMainShareFragment, "this$0");
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis - ExtensionKt.D(view) > 800 || (view instanceof Checkable)) {
                ExtensionKt.V(view, currentTimeMillis);
                wifiInterferMainShareFragment.startActivity(new Intent("android.settings.WIFI_SETTINGS"));
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void X0(WifiInterferMainShareFragment wifiInterferMainShareFragment, View view) {
        if (f54847i == null) {
            f54847i = new sb.c();
        }
        if (!f54847i.b(d.b("com/tplink/lib/networktoolsbox/ui/wifi_interfer/view/WifiInterferMainShareFragment", "setOnClick$lambda$7", new Object[]{view}))) {
            f0.p(wifiInterferMainShareFragment, "this$0");
            FragmentActivity activity = wifiInterferMainShareFragment.getActivity();
            f0.n(activity, "null cannot be cast to non-null type com.tplink.lib.networktoolsbox.common.base.BaseActivity<*>");
            BaseActivity baseActivity = (BaseActivity) activity;
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis - ExtensionKt.D(view) > 800 || (view instanceof Checkable)) {
                ExtensionKt.V(view, currentTimeMillis);
                wifiInterferMainShareFragment.S0().requireSdk23(new WifiInterferMainShareFragment$setOnClick$3$1$1(baseActivity, wifiInterferMainShareFragment), new WifiInterferMainShareFragment$setOnClick$3$1$2(baseActivity));
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void Y0(WifiInterferMainShareFragment wifiInterferMainShareFragment, View view) {
        if (f54847i == null) {
            f54847i = new sb.c();
        }
        if (!f54847i.b(d.b("com/tplink/lib/networktoolsbox/ui/wifi_interfer/view/WifiInterferMainShareFragment", "setOnClick$lambda$9", new Object[]{view}))) {
            f0.p(wifiInterferMainShareFragment, "this$0");
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis - ExtensionKt.D(view) > 800 || (view instanceof Checkable)) {
                ExtensionKt.V(view, currentTimeMillis);
                ExtensionKt.L(wifiInterferMainShareFragment, c.i.action_wifiInterferMainShareFragment_to_wifiInterferTestParamSettingShareFragment);
            }
        }
    }

    /* access modifiers changed from: private */
    @SuppressLint({"CommitTransaction"})
    public final void Z0() {
        HistoryModalFragment R0 = R0();
        FragmentManager childFragmentManager = getChildFragmentManager();
        f0.o(childFragmentManager, "childFragmentManager");
        R0.show(childFragmentManager, "history");
    }

    private final void a1() {
        S0().getIsWifiAvailable().j(this, new m(new WifiInterferMainShareFragment$subscribeToViewModel$1(this)));
        S0().getApTestInfo().j(this, new n(new WifiInterferMainShareFragment$subscribeToViewModel$2(this)));
    }

    /* access modifiers changed from: private */
    public static final void b1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void c1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: protected */
    public void G0(@Nullable Bundle bundle) {
        T0();
        a1();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: Q0 */
    public a2 o0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        a2 d10 = a2.d(layoutInflater, viewGroup, false);
        f0.o(d10, "inflate(inflater, container, false)");
        return d10;
    }

    @NotNull
    public final HistoryModalFragment R0() {
        return (HistoryModalFragment) this.f54848f.getValue();
    }
}
