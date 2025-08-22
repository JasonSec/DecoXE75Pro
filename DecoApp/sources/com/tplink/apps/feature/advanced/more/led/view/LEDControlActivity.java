package com.tplink.apps.feature.advanced.more.led.view;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.format.DateFormat;
import android.text.method.LinkMovementMethod;
import android.util.TypedValue;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import androidx.lifecycle.ViewModelLazy;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.architecture.BaseMvvmActivity;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.advanced.more.c;
import com.tplink.apps.feature.advanced.more.led.adapter.LEDControlAdapter;
import com.tplink.apps.feature.advanced.more.led.viewmodel.LedControlViewModel;
import com.tplink.design.extentions.b;
import com.tplink.tpm5.component.more.wireless.viewmodel.a0;
import dagger.hilt.android.AndroidEntryPoint;
import gm.l;
import k7.c;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;

@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\bC\u0010DJ\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\t\u001a\u00020\u0006H\u0002J\u001c\u0010\u000f\u001a\u00020\r2\n\u0010\f\u001a\u00060\nR\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002J\b\u0010\u0010\u001a\u00020\u0006H\u0002J\b\u0010\u0011\u001a\u00020\u0006H\u0002J\f\u0010\u0013\u001a\u00020\u0006*\u00020\u0012H\u0002J\b\u0010\u0014\u001a\u00020\u0006H\u0002J\u0014\u0010\u0017\u001a\u00020\u0006*\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0015H\u0002J\b\u0010\u0018\u001a\u00020\u0006H\u0002J\b\u0010\u0019\u001a\u00020\u0006H\u0002J\u0012\u0010\u001c\u001a\u00020\u00022\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0014J\u0012\u0010\u001d\u001a\u00020\u00062\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0014J\u0010\u0010 \u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u001eH\u0016J\u0010\u0010\"\u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u0012H\u0016J\b\u0010#\u001a\u00020\u0004H\u0014J\u0010\u0010%\u001a\u00020\u00062\u0006\u0010$\u001a\u00020\u0004H\u0016J\b\u0010&\u001a\u00020\u0006H\u0016J\b\u0010'\u001a\u00020\u0006H\u0016J\u0018\u0010*\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\r2\u0006\u0010)\u001a\u00020\rH\u0016J\u0018\u0010-\u001a\u00020,2\u0006\u0010+\u001a\u00020\r2\u0006\u0010)\u001a\u00020\rH\u0016J\u0018\u0010.\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\r2\u0006\u0010)\u001a\u00020\rH\u0016J(\u00103\u001a\u00020,2\u0006\u0010/\u001a\u00020\r2\u0006\u00100\u001a\u00020\r2\u0006\u00101\u001a\u00020\r2\u0006\u00102\u001a\u00020\rH\u0016J\n\u00105\u001a\u0004\u0018\u000104H\u0016R\u001b\u0010;\u001a\u0002068BX\u0002¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u0016\u0010?\u001a\u00020<8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b=\u0010>R\u0018\u0010B\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b@\u0010A¨\u0006E"}, d2 = {"Lcom/tplink/apps/feature/advanced/more/led/view/LEDControlActivity;", "Lcom/tplink/apps/architecture/BaseMvvmActivity;", "Lk7/c;", "Lcom/tplink/apps/feature/advanced/more/led/adapter/LEDControlAdapter$a;", "", "functionEnabled", "Lkotlin/d1;", "H2", "(Ljava/lang/Boolean;)V", "Q2", "Landroid/content/res/Resources$Theme;", "Landroid/content/res/Resources;", "theme", "", "attrResId", "K2", "O2", "N2", "Landroid/view/MenuItem;", "T2", "R2", "Landroid/content/Context;", "context", "S2", "M2", "f3", "Landroid/os/Bundle;", "savedInstanceState", "J2", "e2", "Landroid/view/Menu;", "menu", "onCreateOptionsMenu", "item", "onOptionsItemSelected", "O1", "isEnable", "F", "U", "b0", "hourOfDay", "minute", "L", "hour", "", "v", "f0", "startHour", "startMinute", "endHour", "endMinute", "x", "Lcom/tplink/apps/data/advanced/more/led/model/c;", "D", "Lcom/tplink/apps/feature/advanced/more/led/viewmodel/LedControlViewModel;", "S", "Lkotlin/p;", "L2", "()Lcom/tplink/apps/feature/advanced/more/led/viewmodel/LedControlViewModel;", "viewModel", "Lcom/tplink/apps/feature/advanced/more/led/adapter/LEDControlAdapter;", "W", "Lcom/tplink/apps/feature/advanced/more/led/adapter/LEDControlAdapter;", "adapter", "X", "Landroid/view/MenuItem;", "loadingMenuItem", "<init>", "()V", "more_release"}, k = 1, mv = {1, 7, 1})
@AndroidEntryPoint
public final class LEDControlActivity extends Hilt_LEDControlActivity<c> implements LEDControlAdapter.a {
    @NotNull
    private final p S = new ViewModelLazy(n0.d(LedControlViewModel.class), new LEDControlActivity$special$$inlined$viewModels$default$2(this), new LEDControlActivity$special$$inlined$viewModels$default$1(this), new LEDControlActivity$special$$inlined$viewModels$default$3((gm.a) null, this));
    /* access modifiers changed from: private */
    public LEDControlAdapter W;
    /* access modifiers changed from: private */
    @Nullable
    public MenuItem X;

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¨\u0006\t"}, d2 = {"com/tplink/apps/feature/advanced/more/led/view/LEDControlActivity$a", "Lcom/tplink/design/extentions/b;", "Landroid/widget/CompoundButton;", "button", "", "isChecked", "fromUser", "Lkotlin/d1;", "j", "more_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ LEDControlActivity f30036a;

        a(LEDControlActivity lEDControlActivity) {
            this.f30036a = lEDControlActivity;
        }

        public void j(@NotNull CompoundButton compoundButton, boolean z10, boolean z11) {
            f0.p(compoundButton, a0.B);
            if (z11) {
                androidx.lifecycle.f0<com.tplink.apps.data.advanced.more.led.model.c> H = this.f30036a.L2().H();
                com.tplink.apps.data.advanced.more.led.model.c f10 = this.f30036a.L2().H().f();
                if (f10 != null) {
                    f10.w(z10);
                } else {
                    f10 = null;
                }
                H.q(f10);
            }
        }
    }

    public static final /* synthetic */ c B2(LEDControlActivity lEDControlActivity) {
        return (c) lEDControlActivity.J1();
    }

    /* access modifiers changed from: private */
    public final void H2(Boolean bool) {
        String str;
        x2.b D0 = new x2.b(this).J(c.g.mp_ad_customize_button_other_dialog_title);
        if (f0.g(bool, Boolean.TRUE)) {
            int i10 = c.g.mp_ad_led_customize_button_other_dialog_message_on;
            int i11 = c.g.mp_ad_led_led_control;
            str = getString(i10, new Object[]{getString(i11), getString(i11)});
        } else {
            int i12 = c.g.mp_ad_led_customize_button_other_dialog_message_off;
            int i13 = c.g.mp_ad_led_led_control;
            str = getString(i12, new Object[]{getString(i13), getString(i13)});
        }
        D0.n(str).B(c.k.common_ok, new d(this)).d(false).O();
    }

    /* access modifiers changed from: private */
    public static final void I2(LEDControlActivity lEDControlActivity, DialogInterface dialogInterface, int i10) {
        f0.p(lEDControlActivity, "this$0");
        dialogInterface.dismiss();
        lEDControlActivity.finish();
    }

    private final int K2(Resources.Theme theme, int i10) {
        TypedValue typedValue = new TypedValue();
        theme.resolveAttribute(i10, typedValue, true);
        return typedValue.resourceId;
    }

    /* access modifiers changed from: private */
    public final LedControlViewModel L2() {
        return (LedControlViewModel) this.S.getValue();
    }

    private final void M2() {
        BaseMvvmActivity.T1(this, "tplink://modular.platform/feature/more/re_easy_mesh", (Bundle) null, (Integer) null, 6, (Object) null);
    }

    /* access modifiers changed from: private */
    public final void N2() {
        MenuItem menuItem = this.X;
        if (menuItem != null) {
            menuItem.setVisible(true);
        }
        ((k7.c) J1()).f33668e.getActionSwitch().setVisibility(0);
        ((k7.c) J1()).f33668e.setClickable(true);
        LEDControlAdapter lEDControlAdapter = this.W;
        if (lEDControlAdapter == null) {
            f0.S("adapter");
            lEDControlAdapter = null;
        }
        lEDControlAdapter.v(true);
        ((k7.c) J1()).f33670g.setVisibility(8);
    }

    private final void O2() {
        ((k7.c) J1()).f33670g.setVisibility(0);
        com.tplink.apps.extensions.spannable.a aVar = com.tplink.apps.extensions.spannable.a.f29779a;
        int i10 = c.g.mp_ad_led_unable_to_edit_notice;
        String string = getString(c.g.mp_ad_led_easy_mesh);
        f0.o(string, "getString(R.string.mp_ad_led_easy_mesh)");
        Resources.Theme theme = getTheme();
        f0.o(theme, "this.theme");
        int i11 = b.c.colorPrimary;
        int K2 = K2(theme, i11);
        Resources.Theme theme2 = getTheme();
        f0.o(theme2, "this.theme");
        ((k7.c) J1()).f33670g.setText(aVar.r(this, i10, string, true, K2, K2(theme2, i11), new c(this)));
        ((k7.c) J1()).f33670g.setHighlightColor(getResources().getColor(17170445));
        ((k7.c) J1()).f33670g.setMovementMethod(LinkMovementMethod.getInstance());
    }

    /* access modifiers changed from: private */
    public static final void P2(LEDControlActivity lEDControlActivity, View view) {
        f0.p(lEDControlActivity, "this$0");
        lEDControlActivity.M2();
    }

    /* access modifiers changed from: private */
    public final void Q2() {
        MenuItem menuItem = this.X;
        if (menuItem != null) {
            menuItem.setVisible(false);
        }
        ((k7.c) J1()).f33668e.getActionSwitch().setEnabled(false);
        ((k7.c) J1()).f33668e.setClickable(false);
        ((k7.c) J1()).f33672i.setEnabled(false);
        LEDControlAdapter lEDControlAdapter = this.W;
        if (lEDControlAdapter == null) {
            f0.S("adapter");
            lEDControlAdapter = null;
        }
        lEDControlAdapter.v(false);
        O2();
    }

    private final void R2() {
        setTitle(c.g.mp_ad_led_led_control);
        LEDControlAdapter lEDControlAdapter = new LEDControlAdapter(L2().X());
        this.W = lEDControlAdapter;
        lEDControlAdapter.t(DateFormat.is24HourFormat(getApplication()));
        LEDControlAdapter lEDControlAdapter2 = this.W;
        LEDControlAdapter lEDControlAdapter3 = null;
        if (lEDControlAdapter2 == null) {
            f0.S("adapter");
            lEDControlAdapter2 = null;
        }
        lEDControlAdapter2.p(this);
        ((k7.c) J1()).f33672i.setItemAnimator((RecyclerView.ItemAnimator) null);
        RecyclerView recyclerView = ((k7.c) J1()).f33672i;
        LEDControlAdapter lEDControlAdapter4 = this.W;
        if (lEDControlAdapter4 == null) {
            f0.S("adapter");
        } else {
            lEDControlAdapter3 = lEDControlAdapter4;
        }
        recyclerView.setAdapter(lEDControlAdapter3);
        ((k7.c) J1()).f33668e.getActionSwitch().setOnUserCheckedChangeListener(new a(this));
        if (L2().X()) {
            ((k7.c) J1()).f33668e.getItemViewHelper().h().setEnabled(false);
            ((k7.c) J1()).f33666c.setEnabled(false);
        }
    }

    private final void S2(MenuItem menuItem, Context context) {
        menuItem.setActionView(View.inflate(context, b.k.tpds_menu_action_view_toolbar_loading, (ViewGroup) null));
    }

    /* access modifiers changed from: private */
    public final void T2(MenuItem menuItem) {
        menuItem.setActionView((View) null);
    }

    /* access modifiers changed from: private */
    public static final void U2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void V2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void W2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void X2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void Y2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void Z2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void a3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void b3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void c3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void d3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void e3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final void f3() {
        Integer J = L2().J();
        if (J != null) {
            int intValue = J.intValue();
            ((k7.c) J1()).f33669f.setVisibility(0);
            ((k7.c) J1()).f33669f.setText(getString(intValue));
            d1 d1Var = d1.f92397a;
            return;
        }
        new LEDControlActivity$updateEcoModeTip$2(this);
    }

    @Nullable
    public com.tplink.apps.data.advanced.more.led.model.c D() {
        return L2().H().f();
    }

    public void F(boolean z10) {
        L2().n0(z10);
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: J2 */
    public k7.c t1(@Nullable Bundle bundle) {
        k7.c c10 = k7.c.c(getLayoutInflater());
        f0.o(c10, "inflate(layoutInflater)");
        return c10;
    }

    public void L(int i10, int i11) {
        androidx.lifecycle.f0<com.tplink.apps.data.advanced.more.led.model.c> H = L2().H();
        com.tplink.apps.data.advanced.more.led.model.c f10 = L2().H().f();
        if (f10 != null) {
            f10.D(i10);
            f10.E(i11);
            if (f10.o() == f10.m() && f10.p() == f10.n()) {
                if (i11 < 59) {
                    f10.E(i11 + 1);
                } else {
                    int i12 = 0;
                    f10.E(0);
                    if (i10 < 23) {
                        i12 = i10 + 1;
                    }
                    f10.D(i12);
                }
            }
        } else {
            f10 = null;
        }
        H.n(f10);
    }

    /* access modifiers changed from: protected */
    public boolean O1() {
        MenuItem menuItem = this.X;
        return menuItem != null && menuItem.isEnabled();
    }

    public void U() {
        L2().x();
    }

    public void b0() {
        L2().y();
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        R2();
        L2().Y().j(this, new a(new LEDControlActivity$subscribeViewModel$1(this)));
        L2().I().j(this, new com.tplink.apps.extensions.livedata.b(new LEDControlActivity$subscribeViewModel$2(this)));
        L2().a0().j(this, new f(new LEDControlActivity$subscribeViewModel$3(this)));
        L2().R().j(this, new g(new LEDControlActivity$subscribeViewModel$4(this)));
        L2().G().j(this, new h(new LEDControlActivity$subscribeViewModel$5(this)));
        L2().L().j(this, new i(new LEDControlActivity$subscribeViewModel$6(this)));
        L2().V().j(this, new j(new LEDControlActivity$subscribeViewModel$7(this)));
        L2().H().j(this, new k(new LEDControlActivity$subscribeViewModel$8(this)));
        L2().T().j(this, new l(new LEDControlActivity$subscribeViewModel$9(this)));
        L2().P().j(this, new m(new LEDControlActivity$subscribeViewModel$10(this)));
        L2().F().j(this, new b(new LEDControlActivity$subscribeViewModel$11(this)));
        L2().D().j(this, new e(new LEDControlActivity$subscribeViewModel$12(this)));
    }

    public void f0(int i10, int i11) {
        androidx.lifecycle.f0<com.tplink.apps.data.advanced.more.led.model.c> H = L2().H();
        com.tplink.apps.data.advanced.more.led.model.c f10 = L2().H().f();
        if (f10 != null) {
            f10.x(i10);
            f10.y(i11);
            if (f10.o() == f10.m() && f10.p() == f10.n()) {
                if (i11 < 59) {
                    f10.y(i11 + 1);
                } else {
                    int i12 = 0;
                    f10.y(0);
                    if (i10 < 23) {
                        i12 = i10 + 1;
                    }
                    f10.x(i12);
                }
            }
        } else {
            f10 = null;
        }
        H.n(f10);
    }

    public boolean onCreateOptionsMenu(@NotNull Menu menu) {
        f0.p(menu, "menu");
        MenuItem add = menu.add(getString(c.k.common_save));
        if (add != null) {
            add.setShowAsAction(2);
            boolean z10 = false;
            add.setVisible(L2().H().f() != null);
            Boolean f10 = L2().Y().f();
            if (f10 != null) {
                f0.o(f10, "viewModel.isSaveEnable.value ?: false");
                z10 = f10.booleanValue();
            }
            add.setEnabled(z10);
        } else {
            add = null;
        }
        this.X = add;
        return true;
    }

    public boolean onOptionsItemSelected(@NotNull MenuItem menuItem) {
        f0.p(menuItem, "item");
        if (f0.g(menuItem, this.X)) {
            S2(menuItem, this);
            L2().h0();
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @NotNull
    public String v(int i10, int i11) {
        String string;
        String str;
        if (DateFormat.is24HourFormat(getApplication())) {
            string = getString(c.g.mp_ad_led_time_format_24hr, new Object[]{Integer.valueOf(i10), Integer.valueOf(i11)});
            str = "{\n            getString(…, hour, minute)\n        }";
        } else {
            int i12 = c.g.mp_ad_led_time_format_12hr;
            Object[] objArr = new Object[3];
            objArr[0] = Integer.valueOf(i10 == 0 ? 12 : i10 > 12 ? i10 - 12 : i10);
            objArr[1] = Integer.valueOf(i11);
            objArr[2] = getString(i10 < 12 ? c.k.common_unit_am : c.k.common_unit_pm);
            string = getString(i12, objArr);
            str = "{\n            getString(…)\n            )\n        }";
        }
        f0.o(string, str);
        return string;
    }

    @NotNull
    public String x(int i10, int i11, int i12, int i13) {
        String str;
        String string;
        String str2;
        boolean z10 = ((i10 * 60) + i11) - ((i12 * 60) + i13) > 0;
        if (DateFormat.is24HourFormat(getApplication())) {
            int i14 = c.g.mp_ad_led_time_format_12hr;
            Object[] objArr = new Object[3];
            objArr[0] = Integer.valueOf(i12);
            objArr[1] = Integer.valueOf(i13);
            objArr[2] = z10 ? getString(c.g.mp_ad_led_parent_ctrl_schedule_next_day) : "";
            string = getString(i14, objArr);
            str2 = "{\n            getString(…\"\n            )\n        }";
        } else {
            int i15 = c.g.mp_ad_led_time_format_12hr;
            Object[] objArr2 = new Object[3];
            objArr2[0] = Integer.valueOf(i12 == 0 ? 12 : i12 > 12 ? i12 - 12 : i12);
            objArr2[1] = Integer.valueOf(i13);
            if (i12 < 12 && z10) {
                str = getString(c.g.mp_ad_led_am_format, new Object[]{getString(c.g.mp_ad_led_parent_ctrl_schedule_next_day)});
            } else if (z10) {
                str = getString(c.g.mp_ad_led_pm_format, new Object[]{getString(c.g.mp_ad_led_parent_ctrl_schedule_next_day)});
            } else {
                str = getString(i12 < 12 ? c.k.common_unit_am : c.k.common_unit_pm);
            }
            objArr2[2] = str;
            string = getString(i15, objArr2);
            str2 = "{\n            getString(…)\n            )\n        }";
        }
        f0.o(string, str2);
        return string;
    }
}
