package com.tplink.apps.feature.advanced.more.operationmode.view;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.ViewModelLazy;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.advanced.more.c;
import com.tplink.apps.feature.advanced.more.operationmode.viewmodel.OperationModeViewModel;
import com.tplink.design.radio.TPRadioButton;
import com.tplink.design.util.accessibility.g;
import dagger.hilt.android.AndroidEntryPoint;
import gm.l;
import k7.e;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;
import sb.c;
import sb.d;
import x2.b;

@AndroidEntryPoint
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000 %2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001&B\u0007¢\u0006\u0004\b#\u0010$J\u0014\u0010\u0007\u001a\u00020\u0006*\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\f\u0010\b\u001a\u00020\u0006*\u00020\u0003H\u0002J\b\u0010\t\u001a\u00020\u0006H\u0002J\b\u0010\n\u001a\u00020\u0006H\u0002J\b\u0010\u000b\u001a\u00020\u0006H\u0002J\b\u0010\f\u001a\u00020\u0006H\u0002J\b\u0010\r\u001a\u00020\u0006H\u0002J\b\u0010\u000e\u001a\u00020\u0006H\u0002J\u0012\u0010\u0011\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0014J\b\u0010\u0012\u001a\u00020\u0006H\u0014J\u0012\u0010\u0013\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0014J\u0010\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0016J\u0010\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0003H\u0016R\u001b\u0010\u001f\u001a\u00020\u001a8BX\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0018\u0010\"\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b \u0010!¨\u0006'"}, d2 = {"Lcom/tplink/apps/feature/advanced/more/operationmode/view/OperationModeActivity;", "Lcom/tplink/apps/architecture/BaseMvvmActivity;", "Lk7/e;", "Landroid/view/MenuItem;", "Landroid/content/Context;", "context", "Lkotlin/d1;", "H2", "I2", "y2", "w2", "D2", "C2", "B2", "F2", "Landroid/os/Bundle;", "savedInstanceState", "v2", "onStart", "e2", "Landroid/view/Menu;", "menu", "", "onCreateOptionsMenu", "item", "onOptionsItemSelected", "Lcom/tplink/apps/feature/advanced/more/operationmode/viewmodel/OperationModeViewModel;", "S", "Lkotlin/p;", "x2", "()Lcom/tplink/apps/feature/advanced/more/operationmode/viewmodel/OperationModeViewModel;", "viewModel", "W", "Landroid/view/MenuItem;", "loadingMenuItem", "<init>", "()V", "X", "a", "more_release"}, k = 1, mv = {1, 7, 1})
public final class OperationModeActivity extends Hilt_OperationModeActivity<e> {
    @NotNull
    public static final a X = new a((u) null);
    @NotNull
    private static final String Y = "PAGE_TYPE";
    @NotNull
    private static final String Z = "Rebooting Page";
    @NotNull

    /* renamed from: b1  reason: collision with root package name */
    private static final String f30167b1 = "toolbar_title";
    @NotNull

    /* renamed from: i1  reason: collision with root package name */
    private static final String f30168i1 = "url";
    @NotNull

    /* renamed from: v1  reason: collision with root package name */
    private static final String f30169v1 = "https://www.tp-link.com/support/faq/3350/?app=aginet";

    /* renamed from: x1  reason: collision with root package name */
    private static c f30170x1;
    @NotNull
    private final p S = new ViewModelLazy(n0.d(OperationModeViewModel.class), new OperationModeActivity$special$$inlined$viewModels$default$2(this), new OperationModeActivity$special$$inlined$viewModels$default$1(this), new OperationModeActivity$special$$inlined$viewModels$default$3((gm.a) null, this));
    /* access modifiers changed from: private */
    @Nullable
    public MenuItem W;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\b\u0010\u0004¨\u0006\u000b"}, d2 = {"Lcom/tplink/apps/feature/advanced/more/operationmode/view/OperationModeActivity$a;", "", "", "CLOUD_CHANGE_AGENT_QAS", "Ljava/lang/String;", "PAGE_TYPE", "REBOOTING", "TOOLBAR_TITLE", "URL", "<init>", "()V", "more_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    /* access modifiers changed from: private */
    public static final void A2(OperationModeActivity operationModeActivity, View view) {
        if (f30170x1 == null) {
            f30170x1 = new c();
        }
        if (!f30170x1.b(d.b("com/tplink/apps/feature/advanced/more/operationmode/view/OperationModeActivity", "initView$lambda$4", new Object[]{view}))) {
            f0.p(operationModeActivity, "this$0");
            if (operationModeActivity.x2().p()) {
                operationModeActivity.B2();
                if (operationModeActivity.x2().q()) {
                    operationModeActivity.F2();
                }
            }
        }
    }

    private final void B2() {
        ((e) J1()).f33687k.setChecked(true);
        ((e) J1()).f33688l.setChecked(false);
        w2();
    }

    private final void C2() {
        ((e) J1()).f33688l.setChecked(true);
        ((e) J1()).f33687k.setChecked(false);
        w2();
    }

    private final void D2() {
        new b(this).n(getString(c.g.mp_ad_reboot_network_title)).C(getString(c.g.mp_ad_reboot_network), new c(this)).s(getString(c.k.common_cancel), (DialogInterface.OnClickListener) null).O();
    }

    /* access modifiers changed from: private */
    public static final void E2(OperationModeActivity operationModeActivity, DialogInterface dialogInterface, int i10) {
        f0.p(operationModeActivity, "this$0");
        MenuItem menuItem = operationModeActivity.W;
        if (menuItem != null) {
            operationModeActivity.H2(menuItem, operationModeActivity);
        }
        operationModeActivity.x2().w(((e) operationModeActivity.J1()).f33688l.isChecked() ? "Router" : "AP");
    }

    private final void F2() {
        b Z2 = new b(this).m(c.g.mp_ad_operation_mode_tip_homeshield).B(c.k.common_continue_anyway, (DialogInterface.OnClickListener) null).r(c.k.common_cancel, new f(this)).d(false);
        f0.o(Z2, "MaterialAlertDialogBuild…    .setCancelable(false)");
        Z2.O();
    }

    /* access modifiers changed from: private */
    public static final void G2(OperationModeActivity operationModeActivity, DialogInterface dialogInterface, int i10) {
        f0.p(operationModeActivity, "this$0");
        operationModeActivity.C2();
    }

    private final void H2(MenuItem menuItem, Context context) {
        menuItem.setActionView(View.inflate(context, b.k.tpds_menu_action_view_toolbar_loading, (ViewGroup) null));
    }

    /* access modifiers changed from: private */
    public final void I2(MenuItem menuItem) {
        menuItem.setActionView((View) null);
    }

    /* access modifiers changed from: private */
    public static final void J2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void K2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    public static final /* synthetic */ e r2(OperationModeActivity operationModeActivity) {
        return (e) operationModeActivity.J1();
    }

    private final void w2() {
        MenuItem menuItem = this.W;
        if (menuItem != null) {
            menuItem.setEnabled((f0.g(x2().n().f(), "Router") && !((e) J1()).f33688l.isChecked()) || (f0.g(x2().n().f(), "AP") && !((e) J1()).f33687k.isChecked()));
        }
    }

    /* access modifiers changed from: private */
    public final OperationModeViewModel x2() {
        return (OperationModeViewModel) this.S.getValue();
    }

    private final void y2() {
        setTitle(c.g.mp_ad_operation_mode);
        ((e) J1()).f33682f.setClickable(x2().p());
        ((e) J1()).f33683g.setClickable(x2().p());
        TPRadioButton tPRadioButton = ((e) J1()).f33687k;
        f0.o(tPRadioButton, "viewBinding.rbAp");
        int i10 = 0;
        tPRadioButton.setVisibility(x2().p() ? 0 : 8);
        TPRadioButton tPRadioButton2 = ((e) J1()).f33688l;
        f0.o(tPRadioButton2, "viewBinding.rbRouter");
        tPRadioButton2.setVisibility(x2().p() ? 0 : 8);
        TextView textView = ((e) J1()).f33681e;
        f0.o(textView, "viewBinding.apTv");
        textView.setVisibility(x2().p() ^ true ? 0 : 8);
        TextView textView2 = ((e) J1()).f33691o;
        f0.o(textView2, "viewBinding.routerTv");
        if (!(!x2().p())) {
            i10 = 8;
        }
        textView2.setVisibility(i10);
        ((e) J1()).f33683g.setOnClickListener(new a(this));
        ((e) J1()).f33682f.setOnClickListener(new b(this));
        TPRadioButton tPRadioButton3 = ((e) J1()).f33688l;
        f0.o(tPRadioButton3, "viewBinding.rbRouter");
        g.g(tPRadioButton3).g();
        TPRadioButton tPRadioButton4 = ((e) J1()).f33687k;
        f0.o(tPRadioButton4, "viewBinding.rbAp");
        g.g(tPRadioButton4).g();
    }

    /* access modifiers changed from: private */
    public static final void z2(OperationModeActivity operationModeActivity, View view) {
        if (f30170x1 == null) {
            f30170x1 = new sb.c();
        }
        if (!f30170x1.b(d.b("com/tplink/apps/feature/advanced/more/operationmode/view/OperationModeActivity", "initView$lambda$3", new Object[]{view}))) {
            f0.p(operationModeActivity, "this$0");
            if (operationModeActivity.x2().p()) {
                operationModeActivity.C2();
            }
        }
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        y2();
        x2().n().j(this, new d(new OperationModeActivity$subscribeViewModel$1(this)));
        x2().m().j(this, new e(new OperationModeActivity$subscribeViewModel$2(this)));
        x2().o().j(this, new com.tplink.apps.extensions.livedata.b(new OperationModeActivity$subscribeViewModel$3(this)));
    }

    public boolean onCreateOptionsMenu(@NotNull Menu menu) {
        f0.p(menu, "menu");
        MenuItem add = menu.add(getString(c.k.common_save));
        if (add != null) {
            add.setShowAsAction(2);
            MenuItem menuItem = this.W;
            if (menuItem != null) {
                menuItem.setVisible(x2().n().f() != null && x2().p());
            }
        } else {
            add = null;
        }
        this.W = add;
        w2();
        return true;
    }

    public boolean onOptionsItemSelected(@NotNull MenuItem menuItem) {
        f0.p(menuItem, "item");
        if (f0.g(menuItem, this.W)) {
            D2();
        }
        return super.onOptionsItemSelected(menuItem);
    }

    /* access modifiers changed from: protected */
    public void onStart() {
        super.onStart();
        x2().s(Boolean.TRUE);
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: v2 */
    public e t1(@Nullable Bundle bundle) {
        e c10 = e.c(getLayoutInflater());
        f0.o(c10, "inflate(layoutInflater)");
        return c10;
    }
}
