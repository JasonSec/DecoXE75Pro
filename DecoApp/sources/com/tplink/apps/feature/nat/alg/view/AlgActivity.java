package com.tplink.apps.feature.nat.alg.view;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModelLazy;
import com.tplink.apps.architecture.BaseMvvmActivity;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.nat.alg.viewmodel.AlgViewModel;
import com.tplink.apps.feature.nat.c;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.snackbar.TPSnackBar;
import com.tplink.design.switchmaterial.TPSwitch;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.component.more.wireless.viewmodel.a0;
import dagger.hilt.android.AndroidEntryPoint;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;
import sb.c;
import sb.d;
import y7.b;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b)\u0010*J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0003H\u0002J\b\u0010\b\u001a\u00020\u0003H\u0002J\u0012\u0010\u000b\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002J\u0019\u0010\u000e\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0010\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u0019\u0010\u0011\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0011\u0010\u000fJ\u0012\u0010\u0014\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002J\u0012\u0010\u0017\u001a\u00020\u00022\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0014J\u0012\u0010\u0018\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0014J\u0012\u0010\u001b\u001a\u00020\f2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016J\u0010\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016J\b\u0010\u001f\u001a\u00020\fH\u0014R\u001b\u0010%\u001a\u00020 8BX\u0002¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0018\u0010(\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006+"}, d2 = {"Lcom/tplink/apps/feature/nat/alg/view/AlgActivity;", "Lcom/tplink/apps/architecture/BaseMvvmActivity;", "Ly7/b;", "Lkotlin/d1;", "J2", "H2", "v2", "K2", "F2", "Lu5/a;", "algInfo", "I2", "", "res", "B2", "(Ljava/lang/Boolean;)V", "C2", "E2", "Lu5/b;", "bean", "D2", "Landroid/os/Bundle;", "savedInstanceState", "u2", "e2", "Landroid/view/Menu;", "menu", "onCreateOptionsMenu", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "O1", "Lcom/tplink/apps/feature/nat/alg/viewmodel/AlgViewModel;", "S", "Lkotlin/p;", "A2", "()Lcom/tplink/apps/feature/nat/alg/viewmodel/AlgViewModel;", "viewModel", "W", "Landroid/view/MenuItem;", "saveMenuItem", "<init>", "()V", "nat_release"}, k = 1, mv = {1, 7, 1})
@AndroidEntryPoint
public final class AlgActivity extends Hilt_AlgActivity<b> {
    private static c X;
    @NotNull
    private final p S = new ViewModelLazy(n0.d(AlgViewModel.class), new AlgActivity$special$$inlined$viewModels$default$2(this), new AlgActivity$special$$inlined$viewModels$default$1(this), new AlgActivity$special$$inlined$viewModels$default$3((gm.a) null, this));
    /* access modifiers changed from: private */
    @Nullable
    public MenuItem W;

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¨\u0006\t"}, d2 = {"com/tplink/apps/feature/nat/alg/view/AlgActivity$a", "Lcom/tplink/design/extentions/b;", "Landroid/widget/CompoundButton;", "button", "", "isChecked", "fromUser", "Lkotlin/d1;", "j", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements com.tplink.design.extentions.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ AlgActivity f32462a;

        a(AlgActivity algActivity) {
            this.f32462a = algActivity;
        }

        public void j(@NotNull CompoundButton compoundButton, boolean z10, boolean z11) {
            f0.p(compoundButton, a0.B);
            MenuItem p22 = this.f32462a.W;
            if (p22 != null) {
                p22.setEnabled(this.f32462a.O1());
            }
        }
    }

    private final AlgViewModel A2() {
        return (AlgViewModel) this.S.getValue();
    }

    /* access modifiers changed from: private */
    public final void B2(Boolean bool) {
        if (bool == null) {
            MenuItem menuItem = this.W;
            if (menuItem != null) {
                menuItem.setActionView(b.k.tpds_menu_action_view_toolbar_loading);
            }
        } else if (f0.g(bool, Boolean.TRUE)) {
            MenuItem menuItem2 = this.W;
            if (menuItem2 != null) {
                menuItem2.setActionView((View) null);
            }
            I2(A2().s());
            ((y7.b) J1()).f35271c.setVisibility(8);
            ((y7.b) J1()).f35272d.setVisibility(0);
        } else if (f0.g(bool, Boolean.FALSE)) {
            MenuItem menuItem3 = this.W;
            if (menuItem3 != null) {
                menuItem3.setActionView((View) null);
            }
            finish();
        }
    }

    /* access modifiers changed from: private */
    public final void C2(Boolean bool) {
        if (bool == null) {
            MenuItem menuItem = this.W;
            if (menuItem != null) {
                menuItem.setActionView(b.k.tpds_menu_action_view_toolbar_loading);
            }
        } else if (f0.g(bool, Boolean.TRUE)) {
            MenuItem menuItem2 = this.W;
            if (menuItem2 != null) {
                menuItem2.setActionView((View) null);
            }
            finish();
        } else if (f0.g(bool, Boolean.FALSE)) {
            MenuItem menuItem3 = this.W;
            if (menuItem3 != null) {
                menuItem3.setActionView((View) null);
            }
            I2(A2().s());
            TPSnackBar.Companion companion = TPSnackBar.f46707y;
            ConstraintLayout b10 = ((y7.b) J1()).getRoot();
            f0.o(b10, "viewBinding.root");
            String string = getString(c.e.mp_wl_alg_common_failed_to_configure, new Object[]{getString(c.e.mp_wl_alg_title)});
            f0.o(string, "getString(\n             …le)\n                    )");
            companion.b(b10, string, AlgActivity$handleALGInfoSetEvent$1.f32463a);
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x004a  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x004e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void D2(u5.b r5) {
        /*
            r4 = this;
            r0 = 1
            r1 = 0
            if (r5 == 0) goto L_0x000c
            boolean r2 = r5.e()
            if (r2 != r0) goto L_0x000c
            r2 = r0
            goto L_0x000d
        L_0x000c:
            r2 = r1
        L_0x000d:
            r3 = 8
            if (r2 != 0) goto L_0x002b
            if (r5 == 0) goto L_0x001b
            boolean r2 = r5.f()
            if (r2 != r0) goto L_0x001b
            r2 = r0
            goto L_0x001c
        L_0x001b:
            r2 = r1
        L_0x001c:
            if (r2 == 0) goto L_0x001f
            goto L_0x002b
        L_0x001f:
            t1.c r2 = r4.J1()
            y7.b r2 = (y7.b) r2
            com.tplink.design.card.TPConstraintCardView r2 = r2.f35270b
            r2.setVisibility(r1)
            goto L_0x0036
        L_0x002b:
            t1.c r2 = r4.J1()
            y7.b r2 = (y7.b) r2
            com.tplink.design.card.TPConstraintCardView r2 = r2.f35270b
            r2.setVisibility(r3)
        L_0x0036:
            if (r5 == 0) goto L_0x003f
            boolean r5 = r5.f()
            if (r5 != r0) goto L_0x003f
            goto L_0x0040
        L_0x003f:
            r0 = r1
        L_0x0040:
            t1.c r5 = r4.J1()
            y7.b r5 = (y7.b) r5
            com.tplink.design.list.TPTwoLineItemView r5 = r5.f35278j
            if (r0 == 0) goto L_0x004e
            r5.setVisibility(r3)
            goto L_0x0051
        L_0x004e:
            r5.setVisibility(r1)
        L_0x0051:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.nat.alg.view.AlgActivity.D2(u5.b):void");
    }

    /* access modifiers changed from: private */
    public final void E2(Boolean bool) {
        TPSwitch tPSwitch;
        boolean z10;
        if (f0.g(bool, Boolean.TRUE)) {
            ((y7.b) J1()).f35283o.setVisibility(8);
            ((y7.b) J1()).f35284p.setVisibility(8);
            tPSwitch = ((y7.b) J1()).f35278j.getActionSwitch();
            z10 = true;
        } else {
            z10 = false;
            ((y7.b) J1()).f35283o.setVisibility(0);
            ((y7.b) J1()).f35284p.setVisibility(0);
            tPSwitch = ((y7.b) J1()).f35278j.getActionSwitch();
        }
        tPSwitch.setEnabled(z10);
        ((y7.b) J1()).f35276h.getActionSwitch().setEnabled(z10);
        ((y7.b) J1()).f35275g.getActionSwitch().setEnabled(z10);
        ((y7.b) J1()).f35273e.getActionSwitch().setEnabled(z10);
        ((y7.b) J1()).f35281m.getActionSwitch().setEnabled(z10);
        ((y7.b) J1()).f35274f.getActionSwitch().setEnabled(z10);
        ((y7.b) J1()).f35279k.getActionSwitch().setEnabled(z10);
        ((y7.b) J1()).f35280l.getActionSwitch().setEnabled(z10);
    }

    private final void F2() {
        a aVar = new a(this);
        ((y7.b) J1()).f35284p.setOnClickListener(new a(this));
        ((y7.b) J1()).f35278j.getActionSwitch().setOnUserCheckedChangeListener(aVar);
        ((y7.b) J1()).f35276h.getActionSwitch().setOnUserCheckedChangeListener(aVar);
        ((y7.b) J1()).f35275g.getActionSwitch().setOnUserCheckedChangeListener(aVar);
        ((y7.b) J1()).f35273e.getActionSwitch().setOnUserCheckedChangeListener(aVar);
        ((y7.b) J1()).f35281m.getActionSwitch().setOnUserCheckedChangeListener(aVar);
        ((y7.b) J1()).f35274f.getActionSwitch().setOnUserCheckedChangeListener(aVar);
        ((y7.b) J1()).f35279k.getActionSwitch().setOnUserCheckedChangeListener(aVar);
        ((y7.b) J1()).f35280l.getActionSwitch().setOnUserCheckedChangeListener(aVar);
    }

    /* access modifiers changed from: private */
    public static final void G2(AlgActivity algActivity, View view) {
        if (X == null) {
            X = new sb.c();
        }
        if (!X.b(d.b("com/tplink/apps/feature/nat/alg/view/AlgActivity", "initItemListener$lambda$4", new Object[]{view}))) {
            f0.p(algActivity, "this$0");
            BaseMvvmActivity.T1(algActivity, "tplink://modular.platform/feature/lan/nat/scaffold", (Bundle) null, (Integer) null, 6, (Object) null);
        }
    }

    private final void H2() {
        int i10;
        TextView textView;
        setTitle(c.e.mp_wl_alg_title);
        if (A2().u()) {
            textView = ((y7.b) J1()).f35282n;
            i10 = 0;
        } else {
            textView = ((y7.b) J1()).f35282n;
            i10 = 8;
        }
        textView.setVisibility(i10);
        K2();
        F2();
        TextView textView2 = ((y7.b) J1()).f35284p;
        f0.o(textView2, "viewBinding.tvNatTips2");
        g.g(textView2).g();
    }

    private final void I2(u5.a aVar) {
        if (aVar == null) {
            return;
        }
        if (!A2().x()) {
            ((y7.b) J1()).f35278j.getActionSwitch().setChecked(aVar.o());
            ((y7.b) J1()).f35276h.getActionSwitch().setChecked(aVar.n());
            ((y7.b) J1()).f35275g.getActionSwitch().setChecked(aVar.m());
            ((y7.b) J1()).f35273e.getActionSwitch().setChecked(aVar.k());
            ((y7.b) J1()).f35281m.getActionSwitch().setChecked(aVar.r());
            ((y7.b) J1()).f35274f.getActionSwitch().setChecked(aVar.l());
            ((y7.b) J1()).f35279k.getActionSwitch().setChecked(aVar.p());
            ((y7.b) J1()).f35280l.getActionSwitch().setChecked(aVar.q());
            return;
        }
        ((y7.b) J1()).f35278j.getActionSwitch().setVisibility(8);
        ((y7.b) J1()).f35276h.getActionSwitch().setVisibility(8);
        ((y7.b) J1()).f35275g.getActionSwitch().setVisibility(8);
        ((y7.b) J1()).f35273e.getActionSwitch().setVisibility(8);
        ((y7.b) J1()).f35281m.getActionSwitch().setVisibility(8);
        ((y7.b) J1()).f35274f.getActionSwitch().setVisibility(8);
        ((y7.b) J1()).f35279k.getActionSwitch().setVisibility(8);
        ((y7.b) J1()).f35280l.getActionSwitch().setVisibility(8);
        ((y7.b) J1()).f35278j.setContentText(aVar.o() ? c.k.common_on : c.k.common_off);
        ((y7.b) J1()).f35276h.setContentText(aVar.n() ? c.k.common_on : c.k.common_off);
        ((y7.b) J1()).f35275g.setContentText(aVar.m() ? c.k.common_on : c.k.common_off);
        ((y7.b) J1()).f35273e.setContentText(aVar.k() ? c.k.common_on : c.k.common_off);
        ((y7.b) J1()).f35281m.setContentText(aVar.r() ? c.k.common_on : c.k.common_off);
        ((y7.b) J1()).f35274f.setContentText(aVar.l() ? c.k.common_on : c.k.common_off);
        ((y7.b) J1()).f35279k.setContentText(aVar.p() ? c.k.common_on : c.k.common_off);
        ((y7.b) J1()).f35280l.setContentText(aVar.q() ? c.k.common_on : c.k.common_off);
    }

    private final void J2() {
        A2().z();
    }

    private final void K2() {
        TPTwoLineItemView tPTwoLineItemView = ((y7.b) J1()).f35278j;
        int i10 = c.e.mp_wl_alg_pass_through;
        tPTwoLineItemView.setTitleText(getString(i10, new Object[]{getString(c.e.mp_wl_alg_pptp)}));
        ((y7.b) J1()).f35276h.setTitleText(getString(i10, new Object[]{getString(c.e.mp_wl_alg_l2tp)}));
        ((y7.b) J1()).f35275g.setTitleText(getString(i10, new Object[]{getString(c.e.mp_wl_alg_ipsec)}));
        TPTwoLineItemView tPTwoLineItemView2 = ((y7.b) J1()).f35273e;
        int i11 = c.e.mp_wl_alg_item_title;
        tPTwoLineItemView2.setTitleText(getString(i11, new Object[]{getString(c.e.mp_wl_alg_ftp)}));
        ((y7.b) J1()).f35281m.setTitleText(getString(i11, new Object[]{getString(c.e.mp_wl_alg_tftp)}));
        ((y7.b) J1()).f35274f.setTitleText(getString(i11, new Object[]{getString(c.e.mp_wl_alg_h_323)}));
        ((y7.b) J1()).f35279k.setTitleText(getString(i11, new Object[]{getString(c.e.mp_wl_alg_rtsp)}));
        ((y7.b) J1()).f35280l.setTitleText(getString(i11, new Object[]{getString(c.e.mp_wl_alg_sip)}));
    }

    private final void v2() {
        A2().r().j(this, new b(new AlgActivity$doSubscribeViewModel$1(this)));
        A2().t().j(this, new c(new AlgActivity$doSubscribeViewModel$2(this)));
        A2().w().j(this, new d(new AlgActivity$doSubscribeViewModel$3(this)));
        A2().v().j(this, new e(new AlgActivity$doSubscribeViewModel$4(this)));
    }

    /* access modifiers changed from: private */
    public static final void w2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void x2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void y2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void z2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: protected */
    public boolean O1() {
        return A2().y(((y7.b) J1()).f35278j.getActionSwitch().isChecked(), ((y7.b) J1()).f35276h.getActionSwitch().isChecked(), ((y7.b) J1()).f35275g.getActionSwitch().isChecked(), ((y7.b) J1()).f35273e.getActionSwitch().isChecked(), ((y7.b) J1()).f35281m.getActionSwitch().isChecked(), ((y7.b) J1()).f35274f.getActionSwitch().isChecked(), ((y7.b) J1()).f35279k.getActionSwitch().isChecked(), ((y7.b) J1()).f35280l.getActionSwitch().isChecked()) && !A2().x();
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        J2();
        H2();
        v2();
    }

    public boolean onCreateOptionsMenu(@Nullable Menu menu) {
        getMenuInflater().inflate(c.i.mp_menu_save, menu);
        MenuItem findItem = menu != null ? menu.findItem(c.g.common_save) : null;
        this.W = findItem;
        if (findItem != null) {
            findItem.setEnabled(false);
        }
        MenuItem menuItem = this.W;
        if (menuItem != null) {
            menuItem.setVisible(!A2().x());
        }
        return true;
    }

    public boolean onOptionsItemSelected(@NotNull MenuItem menuItem) {
        f0.p(menuItem, "item");
        if (menuItem.getItemId() != c.g.common_save) {
            return super.onOptionsItemSelected(menuItem);
        }
        A2().G(((y7.b) J1()).f35278j.getActionSwitch().isChecked(), ((y7.b) J1()).f35276h.getActionSwitch().isChecked(), ((y7.b) J1()).f35275g.getActionSwitch().isChecked(), ((y7.b) J1()).f35273e.getActionSwitch().isChecked(), ((y7.b) J1()).f35281m.getActionSwitch().isChecked(), ((y7.b) J1()).f35274f.getActionSwitch().isChecked(), ((y7.b) J1()).f35279k.getActionSwitch().isChecked(), ((y7.b) J1()).f35280l.getActionSwitch().isChecked());
        return true;
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: u2 */
    public y7.b t1(@Nullable Bundle bundle) {
        y7.b c10 = y7.b.c(getLayoutInflater());
        f0.o(c10, "inflate(layoutInflater)");
        return c10;
    }
}
