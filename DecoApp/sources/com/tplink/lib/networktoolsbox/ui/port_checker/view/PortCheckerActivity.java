package com.tplink.lib.networktoolsbox.ui.port_checker.view;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Checkable;
import android.widget.TextView;
import androidx.appcompat.app.ActionBar;
import androidx.core.view.p0;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tplink.design.text.TPTextField;
import com.tplink.design.text.TPTextView;
import com.tplink.design.util.accessibility.g;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.common.base.BaseActivity;
import com.tplink.lib.networktoolsbox.common.base.q;
import com.tplink.lib.networktoolsbox.common.constant.ModuleType;
import com.tplink.lib.networktoolsbox.common.model.TpToolsErrorCode;
import com.tplink.lib.networktoolsbox.common.utils.TpToolsErrMsg;
import com.tplink.lib.networktoolsbox.common.utils.extend.ExtensionKt;
import com.tplink.lib.networktoolsbox.ui.port_checker.PortCheckerPortListAdapter;
import com.tplink.lib.networktoolsbox.ui.port_checker.viewModel.PortCheckerViewModel;
import ec.a;
import gm.l;
import ic.n;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b*\u0010+J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0003H\u0002J\b\u0010\b\u001a\u00020\u0003H\u0002J\b\u0010\t\u001a\u00020\u0003H\u0002J\u0012\u0010\f\u001a\u00020\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014J\u0012\u0010\r\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014J\u0012\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016J\u0010\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016J\b\u0010\u0015\u001a\u00020\u0003H\u0014J\b\u0010\u0016\u001a\u00020\u0010H\u0014R\u0016\u0010\u001a\u001a\u00020\u00178\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001b\u0010 \u001a\u00020\u001b8BX\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001b\u0010%\u001a\u00020!8BX\u0002¢\u0006\f\n\u0004\b\"\u0010\u001d\u001a\u0004\b#\u0010$R\u0014\u0010)\u001a\u00020&8\u0002XD¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006,"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/port_checker/view/PortCheckerActivity;", "Lcom/tplink/lib/networktoolsbox/common/base/BaseActivity;", "Lic/n;", "Lkotlin/d1;", "h3", "j3", "i3", "o3", "n3", "y3", "Landroid/os/Bundle;", "savedInstanceState", "e3", "e2", "Landroid/view/Menu;", "menu", "", "onCreateOptionsMenu", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "Z1", "O1", "Lcom/tplink/lib/networktoolsbox/ui/port_checker/PortCheckerPortListAdapter;", "W", "Lcom/tplink/lib/networktoolsbox/ui/port_checker/PortCheckerPortListAdapter;", "portListAdapter", "Lcom/tplink/lib/networktoolsbox/ui/port_checker/view/PortCheckerHistoryModalFragment;", "X", "Lkotlin/p;", "f3", "()Lcom/tplink/lib/networktoolsbox/ui/port_checker/view/PortCheckerHistoryModalFragment;", "historyModalFragment", "Lcom/tplink/lib/networktoolsbox/ui/port_checker/viewModel/PortCheckerViewModel;", "Y", "g3", "()Lcom/tplink/lib/networktoolsbox/ui/port_checker/viewModel/PortCheckerViewModel;", "mViewModel", "", "Z", "Ljava/lang/String;", "IP_REGULAR_EXPRESSION", "<init>", "()V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
@Route(path = "/portChecker/Main")
public final class PortCheckerActivity extends BaseActivity<n> {

    /* renamed from: b1  reason: collision with root package name */
    private static c f54574b1;
    /* access modifiers changed from: private */
    public PortCheckerPortListAdapter W;
    @NotNull
    private final p X = r.a(PortCheckerActivity$historyModalFragment$2.f54576a);
    @NotNull
    private final p Y = r.a(new PortCheckerActivity$mViewModel$2(this));
    /* access modifiers changed from: private */
    @NotNull
    public final String Z = "^[0-9.]+$";

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/lib/networktoolsbox/ui/port_checker/view/PortCheckerActivity$a", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lkotlin/d1;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PortCheckerActivity f54575a;

        a(PortCheckerActivity portCheckerActivity) {
            this.f54575a = portCheckerActivity;
        }

        public void afterTextChanged(@Nullable Editable editable) {
            PortCheckerActivity.c3(this.f54575a).f66569c.setError((CharSequence) null);
            this.f54575a.g3().setTargetHost(PortCheckerActivity.c3(this.f54575a).f66569c.getText());
        }

        public void beforeTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    public static final /* synthetic */ n c3(PortCheckerActivity portCheckerActivity) {
        return (n) portCheckerActivity.J1();
    }

    private final PortCheckerHistoryModalFragment f3() {
        return (PortCheckerHistoryModalFragment) this.X.getValue();
    }

    /* access modifiers changed from: private */
    public final PortCheckerViewModel g3() {
        return (PortCheckerViewModel) this.Y.getValue();
    }

    private final void h3() {
        f1(((n) J1()).f66577k);
        ActionBar W0 = W0();
        if (W0 != null) {
            W0.d0(false);
        }
    }

    private final void i3() {
        h3();
        ((n) J1()).f66569c.addTextChangedListener(new a(this));
        PortCheckerPortListAdapter portCheckerPortListAdapter = new PortCheckerPortListAdapter();
        this.W = portCheckerPortListAdapter;
        portCheckerPortListAdapter.setHasStableIds(true);
        PortCheckerPortListAdapter portCheckerPortListAdapter2 = null;
        ((n) J1()).f66574h.setItemAnimator((RecyclerView.ItemAnimator) null);
        RecyclerView recyclerView = ((n) J1()).f66574h;
        PortCheckerPortListAdapter portCheckerPortListAdapter3 = this.W;
        if (portCheckerPortListAdapter3 == null) {
            f0.S("portListAdapter");
        } else {
            portCheckerPortListAdapter2 = portCheckerPortListAdapter3;
        }
        recyclerView.setAdapter(portCheckerPortListAdapter2);
        ActionBar W0 = W0();
        if (W0 != null) {
            W0.d0(false);
        }
        TPTextView tPTextView = ((n) J1()).f66580n;
        f0.o(tPTextView, "viewBinding.tvScanningHost");
        g.g(tPTextView).r(new PortCheckerActivity$initView$2(this));
        TextView textView = ((n) J1()).f66579m;
        f0.o(textView, "viewBinding.tvScanningDetailInfo");
        g.g(textView).r(new PortCheckerActivity$initView$3(this));
    }

    private final void j3() {
        ((n) J1()).f66568b.setOnClickListener(new a(this));
        ((n) J1()).f66575i.setOnClickListener(new d(this));
        ((n) J1()).f66578l.setOnClickListener(new e(this));
    }

    /* access modifiers changed from: private */
    public static final void k3(PortCheckerActivity portCheckerActivity, View view) {
        if (f54574b1 == null) {
            f54574b1 = new c();
        }
        if (!f54574b1.b(d.b("com/tplink/lib/networktoolsbox/ui/port_checker/view/PortCheckerActivity", "setOnClick$lambda$4", new Object[]{view}))) {
            f0.p(portCheckerActivity, "this$0");
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis - ExtensionKt.D(view) > 800 || (view instanceof Checkable)) {
                ExtensionKt.V(view, currentTimeMillis);
                TPTextField tPTextField = c3(portCheckerActivity).f66569c;
                f0.o(tPTextField, "viewBinding.etTargetHost");
                ExtensionKt.H(tPTextField);
                c3(portCheckerActivity).f66569c.clearFocus();
                Boolean f10 = portCheckerActivity.g3().getIsScanning().f();
                f0.m(f10);
                Boolean bool = f10;
                f0.o(bool, "it");
                if (bool.booleanValue()) {
                    portCheckerActivity.g3().stopScan();
                } else if (portCheckerActivity.g3().checkHostValid()) {
                    portCheckerActivity.g3().startCheckPort();
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void l3(PortCheckerActivity portCheckerActivity, View view) {
        if (f54574b1 == null) {
            f54574b1 = new c();
        }
        if (!f54574b1.b(d.b("com/tplink/lib/networktoolsbox/ui/port_checker/view/PortCheckerActivity", "setOnClick$lambda$5", new Object[]{view}))) {
            f0.p(portCheckerActivity, "this$0");
            TPTextField tPTextField = ((n) portCheckerActivity.J1()).f66569c;
            f0.o(tPTextField, "viewBinding.etTargetHost");
            ExtensionKt.H(tPTextField);
            ((n) portCheckerActivity.J1()).f66569c.clearFocus();
        }
    }

    /* access modifiers changed from: private */
    public static final void m3(PortCheckerActivity portCheckerActivity, View view) {
        if (f54574b1 == null) {
            f54574b1 = new c();
        }
        if (!f54574b1.b(d.b("com/tplink/lib/networktoolsbox/ui/port_checker/view/PortCheckerActivity", "setOnClick$lambda$7", new Object[]{view}))) {
            f0.p(portCheckerActivity, "this$0");
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis - ExtensionKt.D(view) > 800 || (view instanceof Checkable)) {
                ExtensionKt.V(view, currentTimeMillis);
                Boolean f10 = portCheckerActivity.g3().getIsScanning().f();
                f0.m(f10);
                if (!f10.booleanValue()) {
                    portCheckerActivity.g3().scanCurrentDevice();
                }
            }
        }
    }

    private final void n3() {
        PortCheckerHistoryModalFragment f32 = f3();
        FragmentManager B0 = B0();
        f0.o(B0, "supportFragmentManager");
        f32.show(B0, "history");
    }

    private final void o3() {
        g3().getPortOpenResultLiveData().j(this, new f(new PortCheckerActivity$subscribeToViewModel$1(g3())));
        g3().getPortScanFinishLiveData().j(this, new g(new PortCheckerActivity$subscribeToViewModel$2(this)));
        g3().getScanResultLiveData().j(this, new h(new PortCheckerActivity$subscribeToViewModel$3(this)));
        g3().getConnectChangeLiveData().j(this, new i(new PortCheckerActivity$subscribeToViewModel$4(this)));
        g3().getShowScanContent().j(this, new j(new PortCheckerActivity$subscribeToViewModel$5(this)));
        g3().getScanProgress().j(this, new k(new PortCheckerActivity$subscribeToViewModel$6(this)));
        g3().getShowWarning().j(this, new l(new PortCheckerActivity$subscribeToViewModel$7(this)));
        g3().getIsScanning().j(this, new b(new PortCheckerActivity$subscribeToViewModel$8(this)));
        g3().getOpenPortInfoList().j(this, new c(new PortCheckerActivity$subscribeToViewModel$9(this)));
    }

    /* access modifiers changed from: private */
    public static final void p3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void q3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void r3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void s3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void t3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void u3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void v3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void w3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void x3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final void y3() {
        ((n) J1()).f66568b.setText(g3().getBtnText());
        ((n) J1()).f66580n.setText(g3().getScanningHostName());
        ((n) J1()).f66579m.setText(g3().getScanningDetailInfo());
        ((n) J1()).f66572f.setVisibility(g3().getNoOpenPorts() ? 0 : 8);
        TPTextView tPTextView = ((n) J1()).f66580n;
        f0.o(tPTextView, "viewBinding.tvScanningHost");
        g.b(tPTextView);
    }

    /* access modifiers changed from: protected */
    public boolean O1() {
        Boolean f10 = g3().getIsScanning().f();
        if (f10 == null) {
            return false;
        }
        return f10.booleanValue();
    }

    /* access modifiers changed from: protected */
    public void Z1() {
        TpToolsErrMsg b10 = TpToolsErrMsg.a.b(TpToolsErrMsg.Companion, this, TpToolsErrorCode.ERROR_CODE_PORT_CHECK_QUIT, new PortCheckerActivity$onPageDataChanged$msg$1(this), (gm.a) null, 8, (Object) null);
        q.f54007a.s(this, b10.getTitle(), b10.getErrMsg(), b10.getNegtiveStr(), b10.getPositiveStr(), b10.getPositiveAction(), b10.getNegtiveAction());
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        sk.c k10;
        String str;
        i3();
        j3();
        K2(g3());
        o3();
        String stringExtra = getIntent().getStringExtra(ModuleType.MODULE_TYPE.IP_LOOK_UP);
        String stringExtra2 = getIntent().getStringExtra("from");
        if (stringExtra2 != null) {
            if (f0.g(stringExtra2, "camera detect")) {
                k10 = sk.c.k();
                str = "fromDetectCamera";
            } else if (f0.g(stringExtra2, "device scan")) {
                k10 = sk.c.k();
                str = "fromScanDevices";
            }
            k10.v(a.b.f66007m, "ActionEnter", str);
        }
        if (!(stringExtra == null || stringExtra.length() == 0)) {
            g3().setTargetHost(stringExtra);
            ((n) J1()).f66569c.setText(stringExtra);
            TPTextField tPTextField = ((n) J1()).f66569c;
            f0.o(tPTextField, "viewBinding.etTargetHost");
            ExtensionKt.H(tPTextField);
            g3().startCheckPort(stringExtra);
        }
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: e3 */
    public n t1(@Nullable Bundle bundle) {
        n c10 = n.c(getLayoutInflater());
        f0.o(c10, "inflate(layoutInflater)");
        return c10;
    }

    public boolean onCreateOptionsMenu(@Nullable Menu menu) {
        MenuItem findItem;
        getMenuInflater().inflate(c.m.tools_menu_history, menu);
        if (menu == null || (findItem = menu.findItem(c.i.menu_history)) == null) {
            return true;
        }
        p0.q(findItem, e.a.a(this, c.f.tools_textColorPrimary));
        return true;
    }

    public boolean onOptionsItemSelected(@NotNull MenuItem menuItem) {
        f0.p(menuItem, "item");
        if (menuItem.getItemId() == c.i.menu_history) {
            n3();
        }
        return super.onOptionsItemSelected(menuItem);
    }
}
