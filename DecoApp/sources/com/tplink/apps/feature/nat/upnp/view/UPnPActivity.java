package com.tplink.apps.feature.nat.upnp.view;

import android.os.Bundle;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.ViewModelLazy;
import com.tplink.apps.architecture.BaseMvvmActivity;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.nat.c;
import com.tplink.apps.feature.nat.upnp.viewmodel.UPnPViewModel;
import com.tplink.design.dialog.b;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.snackbar.TPSnackBar;
import com.tplink.design.switchmaterial.TPSwitch;
import com.tplink.design.util.accessibility.g;
import dagger.hilt.android.AndroidEntryPoint;
import gm.a;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;
import y7.i;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\u0019\u0010\t\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\f\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\f\u0010\nJ\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0007H\u0002J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0007H\u0002J\u0012\u0010\u0011\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0014J\u0012\u0010\u0012\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0014R\u001b\u0010\u0018\u001a\u00020\u00138BX\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001b"}, d2 = {"Lcom/tplink/apps/feature/nat/upnp/view/UPnPActivity;", "Lcom/tplink/apps/architecture/BaseMvvmActivity;", "Ly7/i;", "Lkotlin/d1;", "K2", "G2", "w2", "", "res", "D2", "(Ljava/lang/Boolean;)V", "status", "E2", "C2", "F2", "Landroid/os/Bundle;", "savedInstanceState", "v2", "e2", "Lcom/tplink/apps/feature/nat/upnp/viewmodel/UPnPViewModel;", "S", "Lkotlin/p;", "B2", "()Lcom/tplink/apps/feature/nat/upnp/viewmodel/UPnPViewModel;", "mViewModel", "<init>", "()V", "nat_release"}, k = 1, mv = {1, 7, 1})
@AndroidEntryPoint
public final class UPnPActivity extends Hilt_UPnPActivity<i> {
    private static c W;
    @NotNull
    private final p S = new ViewModelLazy(n0.d(UPnPViewModel.class), new UPnPActivity$special$$inlined$viewModels$default$2(this), new UPnPActivity$special$$inlined$viewModels$default$1(this), new UPnPActivity$special$$inlined$viewModels$default$3((a) null, this));

    /* access modifiers changed from: private */
    public static final void A2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final UPnPViewModel B2() {
        return (UPnPViewModel) this.S.getValue();
    }

    /* access modifiers changed from: private */
    public final void C2(boolean z10) {
        if (!z10) {
            b.a.v(b.f46261a, this, (Integer) null, (CharSequence) null, 6, (Object) null);
            finish();
        }
    }

    /* access modifiers changed from: private */
    public final void D2(Boolean bool) {
        TPSwitch tPSwitch;
        boolean z10;
        if (f0.g(bool, Boolean.TRUE)) {
            ((i) J1()).f35383d.setVisibility(8);
            ((i) J1()).f35384e.setVisibility(8);
            tPSwitch = ((i) J1()).f35385f.getActionSwitch();
            z10 = true;
        } else {
            z10 = false;
            ((i) J1()).f35383d.setVisibility(0);
            ((i) J1()).f35384e.setVisibility(0);
            tPSwitch = ((i) J1()).f35385f.getActionSwitch();
        }
        tPSwitch.setEnabled(z10);
    }

    /* access modifiers changed from: private */
    public final void E2(Boolean bool) {
        int i10;
        TPTwoLineItemView tPTwoLineItemView;
        if (bool == null) {
            ((i) J1()).f35385f.getActionSwitch().setStateLoading(true);
            return;
        }
        ((i) J1()).f35385f.getActionSwitch().setStateLoading(false);
        ((i) J1()).f35385f.getActionSwitch().setClickable(false);
        if (B2().B()) {
            ((i) J1()).f35385f.getActionSwitch().setVisibility(8);
            if (bool.booleanValue()) {
                tPTwoLineItemView = ((i) J1()).f35385f;
                i10 = c.k.common_on;
            } else {
                tPTwoLineItemView = ((i) J1()).f35385f;
                i10 = c.k.common_off;
            }
            tPTwoLineItemView.setContentText(i10);
        } else if (!f0.g(Boolean.valueOf(((i) J1()).f35385f.I()), bool)) {
            ((i) J1()).f35385f.setActionChecked(bool.booleanValue());
        }
        if (!bool.booleanValue() || !B2().A()) {
            ((i) J1()).f35381b.setVisibility(8);
        } else {
            ((i) J1()).f35381b.setVisibility(0);
        }
    }

    /* access modifiers changed from: private */
    public final void F2(boolean z10) {
        ((i) J1()).f35385f.getActionSwitch().setStateLoading(false);
        ((i) J1()).f35385f.getActionSwitch().setClickable(false);
        if (!z10) {
            String string = getString(f0.g(B2().x().f(), Boolean.TRUE) ? c.e.mp_wl_upnp_fail_to_disable_notice : c.e.mp_wl_upnp_fail_to_enable_notice);
            f0.o(string, "if (mViewModel.upnpStatu…_notice\n                )");
            TPSnackBar.Companion companion = TPSnackBar.f46707y;
            LinearLayout b10 = ((i) J1()).getRoot();
            f0.o(b10, "viewBinding.root");
            companion.b(b10, string, UPnPActivity$handleSetUPNPStatus$1.f33042a);
        }
    }

    private final void G2() {
        ((i) J1()).f35384e.setOnClickListener(new a(this));
        ((i) J1()).f35385f.F(true);
        setTitle(c.e.mp_wl_upnp_title);
        ((i) J1()).f35385f.setActionCheckedChangeListener(new b(this));
        ((i) J1()).f35382c.setOnClickListener(new c(this));
        ((i) J1()).f35385f.getActionSwitch().setClickable(false);
        TextView textView = ((i) J1()).f35384e;
        f0.o(textView, "viewBinding.tvNatTips2");
        g.g(textView).g();
    }

    /* access modifiers changed from: private */
    public static final void H2(UPnPActivity uPnPActivity, View view) {
        if (W == null) {
            W = new sb.c();
        }
        if (!W.b(d.b("com/tplink/apps/feature/nat/upnp/view/UPnPActivity", "initView$lambda$0", new Object[]{view}))) {
            f0.p(uPnPActivity, "this$0");
            BaseMvvmActivity.T1(uPnPActivity, "tplink://modular.platform/feature/lan/nat/scaffold", (Bundle) null, (Integer) null, 6, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public static final void I2(UPnPActivity uPnPActivity, CompoundButton compoundButton, boolean z10, boolean z11) {
        f0.p(uPnPActivity, "this$0");
        f0.p(compoundButton, "<anonymous parameter 0>");
        if (z11) {
            uPnPActivity.B2().C(z10);
            ((i) uPnPActivity.J1()).f35385f.getActionSwitch().setStateLoading(true);
        }
    }

    /* access modifiers changed from: private */
    public static final void J2(UPnPActivity uPnPActivity, View view) {
        if (W == null) {
            W = new sb.c();
        }
        if (!W.b(d.b("com/tplink/apps/feature/nat/upnp/view/UPnPActivity", "initView$lambda$2", new Object[]{view}))) {
            f0.p(uPnPActivity, "this$0");
            BaseMvvmActivity.T1(uPnPActivity, "tplink://modular.platform/feature/lan/nat/upnp_port_map", (Bundle) null, (Integer) null, 6, (Object) null);
        }
    }

    private final void K2() {
        B2().s();
    }

    private final void w2() {
        B2().y().j(this, new d(new UPnPActivity$doSubscribeViewModel$1(this)));
        B2().z().j(this, new e(new UPnPActivity$doSubscribeViewModel$2(this)));
        B2().x().j(this, new f(new UPnPActivity$doSubscribeViewModel$3(this)));
        B2().o().j(this, new g(new UPnPActivity$doSubscribeViewModel$4(this)));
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
    public void e2(@Nullable Bundle bundle) {
        K2();
        G2();
        w2();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: v2 */
    public i t1(@Nullable Bundle bundle) {
        i c10 = i.c(getLayoutInflater());
        f0.o(c10, "inflate(layoutInflater)");
        return c10;
    }
}
