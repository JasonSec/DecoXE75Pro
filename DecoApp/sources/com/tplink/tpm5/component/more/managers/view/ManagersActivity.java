package com.tplink.tpm5.component.more.managers.view;

import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.view.d0;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.a1;
import androidx.lifecycle.g0;
import androidx.lifecycle.w0;
import com.bumptech.glide.k;
import com.google.android.material.textfield.TextInputEditText;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.dialog.b;
import com.tplink.design.menu.TPListPopupWindow;
import com.tplink.design.menu.TPPopupMenu;
import com.tplink.design.menu.TPSimplePopupAdapter;
import com.tplink.design.menu.TPSimplePopupMenuItem;
import com.tplink.libtputility.platform.a;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.account.login.view.LoginActivity;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.dashboard.view.MainActivity;
import com.tplink.tpm5.component.more.managers.adapter.e;
import com.tplink.tpm5.component.more.managers.bean.ManagerListItem;
import com.tplink.tpm5.component.more.managers.viewmodel.z;
import gk.d4;
import gk.vp;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

public class ManagersActivity extends BaseActivity<d4> {

    /* renamed from: b1  reason: collision with root package name */
    private static final String f63868b1 = "ManagerHelpFragment";

    /* renamed from: i1  reason: collision with root package name */
    private static c f63869i1;
    private final ArrayList<ManagerListItem> Q = new ArrayList<>();
    private e S = null;
    private MenuItem W = null;
    private z X = null;
    private d4 Y;
    private c Z;

    private void F2() {
        new ManagerPermissionFragment().show(B0(), ManagerPermissionFragment.class.getName());
    }

    private void G2(ManagerListItem managerListItem) {
        ManagerSettingsFragment.T3(managerListItem).show(B0(), ManagerSettingsFragment.class.getName());
    }

    private void H2(ManagerListItem managerListItem) {
        ManagerViewPermissionFragment.v3(managerListItem).show(B0(), ManagerViewPermissionFragment.class.getName());
    }

    private void I2() {
        o3(M2() ? false : this.X.i0());
    }

    /* access modifiers changed from: private */
    public void J2(ManagerListItem managerListItem) {
        if (managerListItem != null) {
            if (managerListItem.isOwner()) {
                this.Y.f81223e.setLabelText(getString(R.string.common_owner));
                this.Y.f81223e.setClickable(false);
                this.Y.f81223e.setEndIcon((Drawable) null);
                this.Y.f81223e.K(false);
                this.Y.f81228j.setVisibility(8);
                this.Y.f81225g.getTitle().setText(R.string.m6_setting_setting_manager);
                this.Y.f81220b.setVisibility(0);
            } else {
                this.Y.f81223e.setLabelText(getString(R.string.m6_setting_setting_manager));
                this.Y.f81223e.getLabel().setMaxWidth(getResources().getDimensionPixelSize(R.dimen.tpds_all_dp_160));
                this.Y.f81223e.setEndIcon((int) R.drawable.mp_svg_nav_more_secondary);
                this.Y.f81223e.getEndIcon().setContentDescription(getString(R.string.talkback_detail));
                this.Y.f81223e.K(true);
                this.Y.f81228j.setVisibility(0);
                this.Y.f81228j.setOnClickListener(new k0(this, managerListItem));
                this.Y.f81220b.setVisibility(8);
                this.Y.f81223e.setClickable(true);
                this.Y.f81225g.getTitle().setText(R.string.common_owner);
            }
            int b10 = a.b(this, 40.0f);
            this.Y.f81223e.getTitle().setText(managerListItem.getName());
            this.Y.f81223e.setContentText(String.format("%s%s", new Object[]{"‎", managerListItem.getDetail()}));
            this.Y.f81223e.getStartIcon().setVisibility(0);
            ((k) ((k) (managerListItem.getAvatarUrl() == null ? com.bumptech.glide.c.H(this).p(Integer.valueOf(R.drawable.svg_user_icon_default)) : ((k) com.bumptech.glide.c.H(this).r(managerListItem.getAvatarUrl()).B0(R.drawable.svg_user_icon_default)).j1((k) com.bumptech.glide.c.H(this).p(Integer.valueOf(R.drawable.svg_user_icon_default)).A0(b10, b10))).A0(b10, b10)).k()).u1(this.Y.f81223e.getStartIcon());
        }
    }

    /* access modifiers changed from: private */
    public void K2(List<ManagerListItem> list) {
        this.Q.clear();
        this.Q.addAll(list);
        this.S.notifyDataSetChanged();
        n3();
    }

    private void L2() {
        m2(getString(R.string.m6_setting_setting_manager));
        this.Y.f81223e.setClickable(false);
        this.Y.f81223e.setOnClickListener(new f0(this));
        this.Y.f81222d.setBlankActionClickListener(new g0(this));
        this.Y.f81227i.setHasFixedSize(true);
        e eVar = new e(this, this.Q, this.X.c0());
        this.S = eVar;
        eVar.p(new h0(this));
        this.S.o(new i0(this));
        this.Y.f81227i.setAdapter(this.S);
        this.Y.f81221c.setOnClickListener(new j0(this));
    }

    private boolean M2() {
        if (this.X.d0()) {
            return true;
        }
        if (!this.X.i0()) {
            return false;
        }
        if (!this.X.b0()) {
            return !this.Q.isEmpty() && this.Q.get(0).isOwner();
        }
        return true;
    }

    private boolean N2(View view, MotionEvent motionEvent) {
        if (!(view instanceof TextInputEditText)) {
            return false;
        }
        int[] iArr = {0, 0};
        view.getLocationInWindow(iArr);
        int i10 = iArr[0];
        int i11 = iArr[1];
        return motionEvent.getX() <= ((float) i10) || motionEvent.getX() >= ((float) (view.getWidth() + i10)) || motionEvent.getY() <= ((float) i11) || motionEvent.getY() >= ((float) (view.getHeight() + i11));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O2(ManagerListItem managerListItem, View view) {
        if (this.Z == null) {
            this.Z = new c();
        }
        if (!this.Z.b(d.b("com/tplink/tpm5/component/more/managers/view/ManagersActivity", "lambda$handleUserInfoViewShow$13", new Object[]{view}))) {
            if (this.X.d0()) {
                H2(managerListItem);
            } else {
                h3();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P2(View view) {
        if (this.Z == null) {
            this.Z = new c();
        }
        if (!this.Z.b(d.b("com/tplink/tpm5/component/more/managers/view/ManagersActivity", "lambda$initViews$0", new Object[]{view}))) {
            k3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q2(View view) {
        if (this.Z == null) {
            this.Z = new c();
        }
        if (!this.Z.b(d.b("com/tplink/tpm5/component/more/managers/view/ManagersActivity", "lambda$initViews$1", new Object[]{view}))) {
            sk.c.k().v("CategoryButtonClicks", a.C0470a.C0, a.c.f59352d3);
            g3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean R2(View view) {
        c3(view);
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S2(View view) {
        if (this.Z == null) {
            this.Z = new c();
        }
        if (!this.Z.b(d.b("com/tplink/tpm5/component/more/managers/view/ManagersActivity", "lambda$initViews$3", new Object[]{view}))) {
            G2((ManagerListItem) view.getTag());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T2(View view) {
        if (this.Z == null) {
            this.Z = new c();
        }
        if (!this.Z.b(d.b("com/tplink/tpm5/component/more/managers/view/ManagersActivity", "lambda$initViews$4", new Object[]{view}))) {
            g3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean U2(ManagerListItem managerListItem, MenuItem menuItem) {
        sk.c.k().v("CategoryButtonClicks", a.C0470a.C0, a.c.f59358e3);
        i3(managerListItem);
        return false;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void V2(TPModalBottomSheet tPModalBottomSheet, View view) {
        if (f63869i1 == null) {
            f63869i1 = new c();
        }
        if (!f63869i1.b(d.b("com/tplink/tpm5/component/more/managers/view/ManagersActivity", "lambda$showManageHelperPage$11", new Object[]{view}))) {
            tPModalBottomSheet.dismiss();
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void W2(TPModalBottomSheet tPModalBottomSheet, View view) {
        vp a10 = vp.a(view);
        a10.f86015d.setOnClickListener(new d0(tPModalBottomSheet));
        tPModalBottomSheet.C0(a10.f86014c);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X2(ManagerListItem managerListItem, DialogInterface dialogInterface, int i10) {
        this.X.G(managerListItem.getDetail());
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y2(AdapterView adapterView, View view, int i10, long j10) {
        l3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z2(DialogInterface dialogInterface, int i10) {
        this.X.B();
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a3(com.tplink.apps.extensions.resource.k kVar) {
        I2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b3(com.tplink.apps.extensions.resource.k kVar) {
        I2();
    }

    private void c3(@NonNull View view) {
        ManagerListItem managerListItem = (ManagerListItem) view.getTag();
        if (!managerListItem.isOwner()) {
            new TPPopupMenu(this, view, R.menu.mp_menu_remove).l(new u(this, managerListItem)).i(d0.f9815c).o();
        }
    }

    /* access modifiers changed from: private */
    public void d3(Integer num) {
        if (num == null) {
            b.n(this, Integer.valueOf(R.string.common_waiting), (CharSequence) null);
            return;
        }
        b.d();
        int intValue = num.intValue();
        if (intValue == -20651) {
            K1(LoginActivity.class);
            finish();
        } else if (intValue != 0) {
            nk.b.D(getString(R.string.device_unbind_device_failed), this.Y.getRoot());
        } else {
            Intent intent = new Intent(this, MainActivity.class);
            intent.putExtra("is_user_abandon", true);
            intent.addFlags(67108864);
            startActivity(intent);
        }
    }

    /* access modifiers changed from: private */
    public void e3(Integer num) {
        if (num == null) {
            b.n(this, Integer.valueOf(R.string.common_waiting), (CharSequence) null);
            return;
        }
        b.d();
        if (num.intValue() != 0) {
            j3(getString(R.string.managers_remove_admin_failed));
        }
    }

    private void f3() {
        new TPModalBottomSheet.Builder().A(R.drawable.svg_nav_help_highlight).K(true).z(false).m(R.drawable.mp_svg_cross_circle).j(R.string.talkback_close).u(TPModalBottomSheet.ScreenType.AUTO_HEIGHT_SCREEN).f(R.layout.sheet_managers_helper).g(new v()).L(B0(), f63868b1);
    }

    private void g3() {
        ManagerAddFragment.f63856b2.a().show(B0(), ManagerAddFragment.class.getName());
    }

    private void h3() {
        new ManagersPrivilegeHelperFragment().show(B0(), ManagersPrivilegeHelperFragment.class.getName());
    }

    private void i3(@NonNull ManagerListItem managerListItem) {
        new x2.b(this, 2132017987).K(getString(R.string.managers_remove_dialog_title, new Object[]{managerListItem.getName()})).n(getString(R.string.managers_remove_dialog_message, new Object[]{managerListItem.getName()})).B(R.string.common_remove, new l0(this, managerListItem)).r(R.string.common_cancel, (DialogInterface.OnClickListener) null).O();
    }

    private void j3(String str) {
        nk.b.D(str, this.Y.getRoot());
    }

    private void k3() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new TPSimplePopupMenuItem((int) R.string.manager_stop_managing_this_network, 0));
        new TPListPopupWindow(this, this.Y.f81223e.getEndIcon()).k(new TPSimplePopupAdapter(this, arrayList)).o(new w(this)).l(d0.f9815c).s();
    }

    private void l3() {
        View inflate = getLayoutInflater().inflate(R.layout.dialog_alert_custom_title, (ViewGroup) null);
        ((TextView) inflate.findViewById(R.id.title)).setText(R.string.manager_remove_user_title);
        new x2.b(this, 2132017987).f(inflate).m(R.string.manager_remove_user_tip).B(R.string.common_unbind, new e0(this)).r(R.string.common_cancel, (DialogInterface.OnClickListener) null).O();
    }

    private void m3() {
        g0 g0Var;
        LiveData liveData;
        this.X.V().j(this, new x(this));
        this.X.W().j(this, new y(this));
        this.X.K().j(this, new z(this));
        this.X.I().j(this, new a0(this));
        if (this.X.d0()) {
            liveData = this.X.S();
            g0Var = new b0(this);
        } else {
            liveData = this.X.Q();
            g0Var = new c0(this);
        }
        liveData.j(this, g0Var);
    }

    private void n3() {
        if (this.Q.isEmpty()) {
            this.Y.f81221c.setVisibility(8);
            this.Y.f81222d.setVisibility(0);
            this.Y.f81222d.setBlankActionTextVisibility(true);
            this.Y.f81227i.setVisibility(8);
            return;
        }
        this.Y.f81221c.setVisibility(0);
        this.Y.f81222d.setVisibility(8);
        this.Y.f81227i.setVisibility(0);
    }

    private void o3(boolean z10) {
        MenuItem menuItem = this.W;
        if (menuItem != null) {
            menuItem.setVisible(z10);
        }
    }

    /* access modifiers changed from: protected */
    public String B1() {
        return a.d.B;
    }

    public boolean dispatchTouchEvent(@NonNull MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0) {
            return getWindow().superDispatchTouchEvent(motionEvent) || onTouchEvent(motionEvent);
        }
        if (N2(getCurrentFocus(), motionEvent)) {
            com.tplink.libtputility.platform.a.m(this);
            if (this.Q.isEmpty()) {
                this.Y.f81222d.setVisibility(0);
                this.Y.f81222d.setBlankActionTextVisibility(true);
                this.Y.f81221c.setVisibility(8);
            } else {
                this.Y.f81221c.setVisibility(0);
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        this.X = (z) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(z.class);
        m3();
        L2();
        this.X.L();
        this.X.H();
        this.X.P();
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_manager_help, menu);
        this.W = menu.findItem(R.id.menu_item_manager_setting);
        I2();
        menu.findItem(R.id.menu_item_manager_help).setVisible(!this.X.d0());
        return true;
    }

    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.menu_item_manager_help) {
            f3();
        } else if (menuItem.getItemId() == R.id.menu_item_manager_setting) {
            F2();
        }
        return super.onOptionsItemSelected(menuItem);
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        getWindow().addFlags(8192);
        d4 c10 = d4.c(getLayoutInflater());
        this.Y = c10;
        setContentView((View) c10.getRoot());
    }
}
