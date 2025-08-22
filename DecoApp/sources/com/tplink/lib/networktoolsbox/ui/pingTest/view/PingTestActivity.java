package com.tplink.lib.networktoolsbox.ui.pingTest.view;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Checkable;
import androidx.appcompat.app.ActionBar;
import androidx.core.view.p0;
import androidx.fragment.app.FragmentManager;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.text.TPTextField;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.common.base.BaseActivity;
import com.tplink.lib.networktoolsbox.common.constant.ModuleType;
import com.tplink.lib.networktoolsbox.common.router.RouterActivityPath;
import com.tplink.lib.networktoolsbox.common.utils.extend.ExtensionKt;
import com.tplink.lib.networktoolsbox.ui.pingTest.viewModel.PingTestViewModel;
import gm.l;
import ic.m;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

@Route(path = "/pingTest/Main")
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 \"2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001#B\u0007¢\u0006\u0004\b \u0010!J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0002J\b\u0010\t\u001a\u00020\u0003H\u0002J\b\u0010\n\u001a\u00020\u0003H\u0002J\b\u0010\u000b\u001a\u00020\u0003H\u0002J\b\u0010\f\u001a\u00020\u0003H\u0002J\b\u0010\r\u001a\u00020\u0003H\u0002J\b\u0010\u000e\u001a\u00020\u0003H\u0002J\u0012\u0010\u0011\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0014J\u0012\u0010\u0012\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0014J\u0012\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016J\u0010\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0016R\u001b\u0010\u001f\u001a\u00020\u001a8BX\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006$"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/pingTest/view/PingTestActivity;", "Lcom/tplink/lib/networktoolsbox/common/base/BaseActivity;", "Lic/m;", "Lkotlin/d1;", "Z2", "", "targetHost", "targetType", "e3", "X2", "W2", "f3", "Y2", "c3", "d3", "Landroid/os/Bundle;", "savedInstanceState", "U2", "e2", "Landroid/view/Menu;", "menu", "", "onCreateOptionsMenu", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "Lcom/tplink/lib/networktoolsbox/ui/pingTest/viewModel/PingTestViewModel;", "W", "Lkotlin/p;", "V2", "()Lcom/tplink/lib/networktoolsbox/ui/pingTest/viewModel/PingTestViewModel;", "mViewModel", "<init>", "()V", "X", "a", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class PingTestActivity extends BaseActivity<m> {
    @NotNull
    public static final a X = new a((u) null);
    @NotNull
    public static final String Y = "https://www.google.com/";
    @NotNull
    public static final String Z = "https://www.tp-link.com/en/";

    /* renamed from: b1  reason: collision with root package name */
    private static c f54498b1;
    @NotNull
    private final p W = r.a(new PingTestActivity$mViewModel$2(this));

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\b"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/pingTest/view/PingTestActivity$a;", "", "", "GOOGLE_URL", "Ljava/lang/String;", "TPLINK_URL", "<init>", "()V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/lib/networktoolsbox/ui/pingTest/view/PingTestActivity$b", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lkotlin/d1;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class b implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PingTestActivity f54499a;

        b(PingTestActivity pingTestActivity) {
            this.f54499a = pingTestActivity;
        }

        public void afterTextChanged(@Nullable Editable editable) {
            this.f54499a.V2().getTargetHost().q(String.valueOf(editable));
            PingTestActivity.S2(this.f54499a).f66547c.setError((CharSequence) null);
        }

        public void beforeTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    public static final /* synthetic */ m S2(PingTestActivity pingTestActivity) {
        return (m) pingTestActivity.J1();
    }

    /* access modifiers changed from: private */
    public final PingTestViewModel V2() {
        return (PingTestViewModel) this.W.getValue();
    }

    private final void W2() {
        f1(((m) J1()).f66551g);
        ActionBar W0 = W0();
        if (W0 != null) {
            W0.d0(false);
        }
    }

    private final void X2() {
        W2();
        ((m) J1()).f66552h.getTitle().setTextSize(17.0f);
        ((m) J1()).f66553i.getTitle().setTextSize(17.0f);
        ((m) J1()).f66554j.getTitle().setTextSize(17.0f);
        ((m) J1()).f66547c.addTextChangedListener(new b(this));
    }

    private final void Y2() {
        super.y2(PingTestActivity$observeWiFiChange$1.f54500a, new PingTestActivity$observeWiFiChange$2(this), new PingTestActivity$observeWiFiChange$3(this), PingTestActivity$observeWiFiChange$4.f54501a);
    }

    private final void Z2() {
        ((m) J1()).f66546b.setOnClickListener(new d(this));
        TPSingleLineItemView tPSingleLineItemView = ((m) J1()).f66552h;
        f0.o(tPSingleLineItemView, "viewBinding.tpItemGateway");
        ExtensionKt.W(tPSingleLineItemView, new PingTestActivity$setOnClickListener$2(this, (kotlin.coroutines.c<? super PingTestActivity$setOnClickListener$2>) null));
        TPSingleLineItemView tPSingleLineItemView2 = ((m) J1()).f66553i;
        f0.o(tPSingleLineItemView2, "viewBinding.tpItemGoogle");
        ExtensionKt.W(tPSingleLineItemView2, new PingTestActivity$setOnClickListener$3(this, (kotlin.coroutines.c<? super PingTestActivity$setOnClickListener$3>) null));
        TPSingleLineItemView tPSingleLineItemView3 = ((m) J1()).f66554j;
        f0.o(tPSingleLineItemView3, "viewBinding.tpItemTplink");
        ExtensionKt.W(tPSingleLineItemView3, new PingTestActivity$setOnClickListener$4(this, (kotlin.coroutines.c<? super PingTestActivity$setOnClickListener$4>) null));
        ((m) J1()).f66549e.setOnClickListener(new e(this));
    }

    /* access modifiers changed from: private */
    public static final void a3(PingTestActivity pingTestActivity, View view) {
        String f10;
        if (f54498b1 == null) {
            f54498b1 = new c();
        }
        if (!f54498b1.b(d.b("com/tplink/lib/networktoolsbox/ui/pingTest/view/PingTestActivity", "setOnClickListener$lambda$2", new Object[]{view}))) {
            f0.p(pingTestActivity, "this$0");
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis - ExtensionKt.D(view) > 800 || (view instanceof Checkable)) {
                ExtensionKt.V(view, currentTimeMillis);
                TPTextField tPTextField = S2(pingTestActivity).f66547c;
                f0.o(tPTextField, "viewBinding.etTargetHost");
                ExtensionKt.H(tPTextField);
                S2(pingTestActivity).f66547c.clearFocus();
                if (pingTestActivity.V2().isUrlValid() && (f10 = pingTestActivity.V2().getTargetHost().f()) != null) {
                    f0.o(f10, "host");
                    pingTestActivity.e3(f10, "custom");
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void b3(PingTestActivity pingTestActivity, View view) {
        if (f54498b1 == null) {
            f54498b1 = new c();
        }
        if (!f54498b1.b(d.b("com/tplink/lib/networktoolsbox/ui/pingTest/view/PingTestActivity", "setOnClickListener$lambda$4", new Object[]{view}))) {
            f0.p(pingTestActivity, "this$0");
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis - ExtensionKt.D(view) > 800 || (view instanceof Checkable)) {
                ExtensionKt.V(view, currentTimeMillis);
                TPTextField tPTextField = S2(pingTestActivity).f66547c;
                f0.o(tPTextField, "viewBinding.etTargetHost");
                ExtensionKt.H(tPTextField);
                S2(pingTestActivity).f66547c.clearFocus();
            }
        }
    }

    private final void c3() {
        PingTestHistoryModalFragment a10 = PingTestHistoryModalFragment.Z.a();
        FragmentManager B0 = B0();
        f0.o(B0, "supportFragmentManager");
        a10.show(B0, "history");
    }

    private final void d3() {
        PingTestSettingModalFragment a10 = PingTestSettingModalFragment.f54503i1.a();
        FragmentManager B0 = B0();
        f0.o(B0, "supportFragmentManager");
        a10.show(B0, "pingSetting");
    }

    /* access modifiers changed from: private */
    public final void e3(String str, String str2) {
        com.alibaba.android.arouter.launcher.a.j().d(RouterActivityPath.PingTest.PAGER_SITUATION).withString("targetHost", str).withString("targetType", str2).navigation();
    }

    private final void f3() {
        V2().getNetInfo();
        V2().getShowInvalidUrlWarning().j(this, new b(new PingTestActivity$subscribeToViewModel$1(this)));
        V2().getShowGateWay().j(this, new c(new PingTestActivity$subscribeToViewModel$2(this)));
    }

    /* access modifiers changed from: private */
    public static final void g3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void h3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: U2 */
    public m t1(@Nullable Bundle bundle) {
        m c10 = m.c(getLayoutInflater());
        f0.o(c10, "inflate(layoutInflater)");
        return c10;
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        X2();
        Z2();
        f3();
        String stringExtra = getIntent().getStringExtra(ModuleType.MODULE_TYPE.IP_LOOK_UP);
        if (!(stringExtra == null || stringExtra.length() == 0)) {
            V2().getTargetHost().q(stringExtra);
        }
        Y2();
    }

    public boolean onCreateOptionsMenu(@Nullable Menu menu) {
        MenuItem findItem;
        MenuItem findItem2;
        getMenuInflater().inflate(c.m.tools_menu_ping_test_bar, menu);
        if (!(menu == null || (findItem2 = menu.findItem(c.i.menu_setting)) == null)) {
            p0.q(findItem2, e.a.a(this, c.f.tools_textColorPrimary));
        }
        if (menu == null || (findItem = menu.findItem(c.i.menu_history)) == null) {
            return true;
        }
        p0.q(findItem, e.a.a(this, c.f.tools_textColorPrimary));
        return true;
    }

    public boolean onOptionsItemSelected(@NotNull MenuItem menuItem) {
        f0.p(menuItem, "item");
        TPTextField tPTextField = ((m) J1()).f66547c;
        f0.o(tPTextField, "viewBinding.etTargetHost");
        ExtensionKt.H(tPTextField);
        ((m) J1()).f66547c.clearFocus();
        int itemId = menuItem.getItemId();
        if (itemId == c.i.menu_setting) {
            d3();
        } else if (itemId == c.i.menu_history) {
            c3();
        }
        return super.onOptionsItemSelected(menuItem);
    }
}
