package com.tplink.tpm5.component.more.backhaul.view;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.backhaul.repository.bo.BackhaulOptimizationBean;
import com.tplink.tpm5.component.more.ecomode.advanced.repository.bo.EcoModeAdvancedBean;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import fg.f;
import gk.d0;
import sb.c;
import sb.d;
import x2.b;

public class BackhaulOptimizationActivity extends BaseActivity<d0> {
    private f Q;
    private String S = "auto";
    private String W;
    private boolean X = true;
    private MenuItem Y = null;
    private String Z = null;

    /* renamed from: b1  reason: collision with root package name */
    private c f61358b1;

    private void A2() {
        if (getIntent() != null) {
            this.Z = getIntent().getStringExtra("trackerAction");
        }
    }

    private void B2() {
        l2(R.string.wireless_network_mode_title);
        if (this.Q.l()) {
            ((d0) this.J).f81172i.getRoot().setVisibility(0);
        }
        ((d0) this.J).f81167d.getContent().setSingleLine(false);
        ((d0) this.J).f81167d.getActionRadio().setClickable(false);
        ((d0) this.J).f81167d.setOnClickListener(new a(this));
        ((d0) this.J).f81169f.getContent().setSingleLine(false);
        ((d0) this.J).f81169f.getActionRadio().setClickable(false);
        ((d0) this.J).f81169f.setOnClickListener(new b(this));
        ((d0) this.J).f81168e.getContent().setSingleLine(false);
        ((d0) this.J).f81168e.getActionRadio().setClickable(false);
        ((d0) this.J).f81168e.setOnClickListener(new c(this));
        ((d0) this.J).f81170g.setOnClickListener(new d(this));
        H2(false);
        g.g(((d0) this.J).f81170g).g();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C2(View view) {
        if (this.f61358b1 == null) {
            this.f61358b1 = new c();
        }
        if (!this.f61358b1.b(d.b("com/tplink/tpm5/component/more/backhaul/view/BackhaulOptimizationActivity", "lambda$initView$0", new Object[]{view}))) {
            L2("auto");
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D2(View view) {
        if (this.f61358b1 == null) {
            this.f61358b1 = new c();
        }
        if (!this.f61358b1.b(d.b("com/tplink/tpm5/component/more/backhaul/view/BackhaulOptimizationActivity", "lambda$initView$1", new Object[]{view}))) {
            L2(BackhaulOptimizationBean.LinkMode.MODE_WIRELESS_LINK_UP);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E2(View view) {
        if (this.f61358b1 == null) {
            this.f61358b1 = new c();
        }
        if (!this.f61358b1.b(d.b("com/tplink/tpm5/component/more/backhaul/view/BackhaulOptimizationActivity", "lambda$initView$2", new Object[]{view}))) {
            L2(BackhaulOptimizationBean.LinkMode.MODE_WIRELESS_LINK_DOWN);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F2(View view) {
        if (this.f61358b1 == null) {
            this.f61358b1 = new c();
        }
        if (!this.f61358b1.b(d.b("com/tplink/tpm5/component/more/backhaul/view/BackhaulOptimizationActivity", "lambda$initView$3", new Object[]{view}))) {
            Bundle bundle = new Bundle();
            bundle.putString("entry", a.c.f59419o4);
            R1("tplink://modular.platform/feature/more/ecomode", bundle);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G2(DialogInterface dialogInterface, int i10) {
        x2();
    }

    private void H2(boolean z10) {
        ((d0) this.J).f81167d.setClickable(z10);
        ((d0) this.J).f81169f.setClickable(z10);
        ((d0) this.J).f81168e.setClickable(z10);
    }

    private void I2(boolean z10) {
        ((d0) this.J).f81167d.getTitle().setEnabled(z10);
        ((d0) this.J).f81169f.getTitle().setEnabled(z10);
        ((d0) this.J).f81168e.getTitle().setEnabled(z10);
    }

    private void J2() {
        new b(this).m(R.string.backhaul_optimization_module_switch_confirm_content).r(R.string.common_cancel, (DialogInterface.OnClickListener) null).B(R.string.backhaul_optimization_switch_mode, new h(this)).O();
    }

    private void K2() {
        this.Q.h().j(this, new e(this));
        this.Q.k().j(this, new f(this));
        if (this.Q.n()) {
            this.Q.j().j(this, new g(this));
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0080, code lost:
        r5 = ((gk.d0) r4.J).f81169f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0086, code lost:
        r5.setActionChecked(false);
        r5 = ((gk.d0) r4.J).f81168e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x008f, code lost:
        r5.setActionChecked(false);
        w2(!r4.W.equals(r4.S));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void L2(java.lang.String r5) {
        /*
            r4 = this;
            fg.f r0 = r4.Q
            boolean r0 = r0.l()
            if (r0 == 0) goto L_0x0014
            T r5 = r4.J
            gk.d0 r5 = (gk.d0) r5
            androidx.constraintlayout.widget.ConstraintLayout r5 = r5.getRoot()
            r4.onPageReadOnly(r5)
            return
        L_0x0014:
            if (r5 == 0) goto L_0x009e
            java.lang.String r0 = r4.W
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L_0x0020
            goto L_0x009e
        L_0x0020:
            r4.W = r5
            int r0 = r5.hashCode()
            r1 = 1
            r2 = 0
            r3 = -1
            switch(r0) {
                case 3005871: goto L_0x0043;
                case 1346877791: goto L_0x0038;
                case 1563897446: goto L_0x002d;
                default: goto L_0x002c;
            }
        L_0x002c:
            goto L_0x004d
        L_0x002d:
            java.lang.String r0 = "wireless_link_down"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L_0x0036
            goto L_0x004d
        L_0x0036:
            r3 = 2
            goto L_0x004d
        L_0x0038:
            java.lang.String r0 = "wireless_link_up"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L_0x0041
            goto L_0x004d
        L_0x0041:
            r3 = r1
            goto L_0x004d
        L_0x0043:
            java.lang.String r0 = "auto"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L_0x004c
            goto L_0x004d
        L_0x004c:
            r3 = r2
        L_0x004d:
            T r5 = r4.J
            gk.d0 r5 = (gk.d0) r5
            switch(r3) {
                case 0: goto L_0x007b;
                case 1: goto L_0x006f;
                case 2: goto L_0x005a;
                default: goto L_0x0054;
            }
        L_0x0054:
            com.tplink.design.list.TPTwoLineItemView r5 = r5.f81167d
            r5.setActionChecked(r2)
            goto L_0x0080
        L_0x005a:
            com.tplink.design.list.TPTwoLineItemView r5 = r5.f81168e
            r5.setActionChecked(r1)
            T r5 = r4.J
            gk.d0 r5 = (gk.d0) r5
            com.tplink.design.list.TPTwoLineItemView r5 = r5.f81167d
            r5.setActionChecked(r2)
            T r5 = r4.J
            gk.d0 r5 = (gk.d0) r5
            com.tplink.design.list.TPTwoLineItemView r5 = r5.f81169f
            goto L_0x008f
        L_0x006f:
            com.tplink.design.list.TPTwoLineItemView r5 = r5.f81169f
            r5.setActionChecked(r1)
            T r5 = r4.J
            gk.d0 r5 = (gk.d0) r5
            com.tplink.design.list.TPTwoLineItemView r5 = r5.f81167d
            goto L_0x0086
        L_0x007b:
            com.tplink.design.list.TPTwoLineItemView r5 = r5.f81167d
            r5.setActionChecked(r1)
        L_0x0080:
            T r5 = r4.J
            gk.d0 r5 = (gk.d0) r5
            com.tplink.design.list.TPTwoLineItemView r5 = r5.f81169f
        L_0x0086:
            r5.setActionChecked(r2)
            T r5 = r4.J
            gk.d0 r5 = (gk.d0) r5
            com.tplink.design.list.TPTwoLineItemView r5 = r5.f81168e
        L_0x008f:
            r5.setActionChecked(r2)
            java.lang.String r5 = r4.W
            java.lang.String r0 = r4.S
            boolean r5 = r5.equals(r0)
            r5 = r5 ^ r1
            r4.w2(r5)
        L_0x009e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.backhaul.view.BackhaulOptimizationActivity.L2(java.lang.String):void");
    }

    /* access modifiers changed from: private */
    public void M2(EcoModeAdvancedBean ecoModeAdvancedBean) {
        if (ecoModeAdvancedBean == null || (!ecoModeAdvancedBean.isEcoAutoLevel2() && !ecoModeAdvancedBean.isEcoAutoLevel3())) {
            ((d0) this.J).f81170g.setVisibility(8);
            ((d0) this.J).f81171h.setVisibility(8);
            ((d0) this.J).f81165b.setText(R.string.backhaul_optimization_module_note1);
            ((d0) this.J).f81166c.setText(R.string.backhaul_optimization_module_note2);
            H2(true);
            I2(true);
            return;
        }
        ((d0) this.J).f81170g.setVisibility(0);
        ((d0) this.J).f81171h.setVisibility(0);
        ((d0) this.J).f81165b.setText(R.string.eco_mode_backhaul_tip_1);
        ((d0) this.J).f81166c.setText(R.string.eco_mode_backhaul_tip_2);
        H2(false);
        I2(false);
    }

    /* access modifiers changed from: private */
    public void N2(BackhaulOptimizationBean backhaulOptimizationBean) {
        if (!O1()) {
            boolean z10 = !this.Q.m();
            this.X = z10;
            ((d0) this.J).f81173j.setVisibility(z10 ? 8 : 0);
            MenuItem menuItem = this.Y;
            if (menuItem != null) {
                menuItem.setVisible(this.X);
            }
            this.S = (backhaulOptimizationBean == null || backhaulOptimizationBean.getMode() == null) ? BackhaulOptimizationBean.LinkMode.MODE_WIRELESS_LINK_UP : backhaulOptimizationBean.getMode();
            L2(this.S);
            H2(this.X);
        }
    }

    private void w2(boolean z10) {
        MenuItem menuItem = this.Y;
        if (menuItem != null) {
            menuItem.setEnabled(z10);
        }
    }

    private void x2() {
        z2();
        this.Q.t(this.W);
    }

    /* access modifiers changed from: private */
    public void y2(Boolean bool) {
        if (bool == null) {
            H2(false);
            ExtensionsKt.a0(this.Y, true);
            return;
        }
        ExtensionsKt.a0(this.Y, false);
        H2(true);
        if (Boolean.TRUE.equals(bool)) {
            w2(false);
            finish();
            return;
        }
        nk.b.D(getString(R.string.common_save_failed), ((d0) this.J).getRoot());
        w2(true);
    }

    private void z2() {
        String str = this.Z;
        if (str != null && !str.isEmpty()) {
            p.t().a3();
        }
    }

    /* access modifiers changed from: protected */
    public boolean O1() {
        String str = this.W;
        return str != null && !str.equals(this.S);
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.Q = (f) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(f.class);
        A2();
        B2();
        K2();
        this.Q.i();
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.mp_menu_save, menu);
        MenuItem findItem = menu.findItem(R.id.common_save);
        this.Y = findItem;
        findItem.setEnabled(false);
        this.Y.setVisible(this.X);
        return super.onCreateOptionsMenu(menu);
    }

    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        if (menuItem.getItemId() != R.id.common_save) {
            return super.onOptionsItemSelected(menuItem);
        }
        if (BackhaulOptimizationBean.LinkMode.MODE_WIRELESS_LINK_UP.equals(this.W)) {
            J2();
            return true;
        }
        x2();
        return true;
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: v2 */
    public d0 t1(@Nullable Bundle bundle) {
        return d0.c(getLayoutInflater());
    }
}
