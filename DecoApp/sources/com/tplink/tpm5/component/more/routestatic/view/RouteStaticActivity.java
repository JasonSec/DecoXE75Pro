package com.tplink.tpm5.component.more.routestatic.view;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.d0;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.design.menu.TPListPopupWindow;
import com.tplink.design.menu.TPSimplePopupAdapter;
import com.tplink.design.menu.TPSimplePopupMenuItem;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.routestatic.adapter.b;
import com.tplink.tpm5.component.more.routestatic.repository.bo.RouteStaticBean;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import ei.l;
import gk.u5;
import java.util.ArrayList;
import java.util.List;
import sb.c;
import sb.d;

public class RouteStaticActivity extends BaseActivity<u5> {
    private u5 Q;
    private l S;
    private b W;
    private MenuItem X = null;
    private c Y;

    private void A2() {
        new RouteSystemFragment().show(B0(), RouteSystemFragment.class.getName());
    }

    private void B2() {
        l2(R.string.route_static_title);
        b bVar = new b();
        this.W = bVar;
        bVar.j(this.S.D());
        this.Q.f85630d.setAdapter(this.W);
        this.Q.f85628b.setBlankActionClickListener(new e(this));
        this.Q.f85631e.setOnClickListener(new f(this));
        this.W.l(new g(this));
        this.W.m(new h(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C2(View view) {
        if (this.Y == null) {
            this.Y = new c();
        }
        if (!this.Y.b(d.b("com/tplink/tpm5/component/more/routestatic/view/RouteStaticActivity", "lambda$initView$0", new Object[]{view}))) {
            x2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D2(View view) {
        if (this.Y == null) {
            this.Y = new c();
        }
        if (!this.Y.b(d.b("com/tplink/tpm5/component/more/routestatic/view/RouteStaticActivity", "lambda$initView$1", new Object[]{view}))) {
            A2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E2(View view) {
        if (this.Y == null) {
            this.Y = new c();
        }
        if (!this.Y.b(d.b("com/tplink/tpm5/component/more/routestatic/view/RouteStaticActivity", "lambda$initView$2", new Object[]{view}))) {
            if (this.S.G()) {
                onPageReadOnly(this.Q.getRoot());
            } else {
                z2((RouteStaticBean) view.getTag());
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean F2(View view) {
        if (this.S.G()) {
            onPageReadOnly(this.Q.getRoot());
            return true;
        }
        RouteStaticBean routeStaticBean = (RouteStaticBean) view.getTag();
        if (routeStaticBean != null) {
            P2(view, routeStaticBean);
        }
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G2(Boolean bool) {
        R2(bool != null && bool.booleanValue());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H2(Integer num) {
        if (num.intValue() != 0) {
            nk.b.D(getString(R.string.common_failed), this.Q.getRoot());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I2(RouteStaticBean routeStaticBean, DialogInterface dialogInterface, int i10) {
        this.S.T(routeStaticBean);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J2(RouteStaticBean routeStaticBean, AdapterView adapterView, View view, int i10, long j10) {
        N2(routeStaticBean);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K2(View view) {
        ExtensionsKt.w(this);
    }

    private void L2(boolean z10) {
        MenuItem menuItem = this.X;
        if (menuItem != null) {
            menuItem.setVisible(z10);
        }
    }

    private void M2() {
        this.S.u().j(this, new a(this));
        this.S.q().j(this, new b(this));
        this.S.w().j(this, new c(this));
    }

    private void N2(@NonNull RouteStaticBean routeStaticBean) {
        new x2.b(this).K(getString(R.string.family_care_delete_title, new Object[]{routeStaticBean.getName()})).m(R.string.route_static_delete_route_confirm).B(R.string.common_delete, new i(this, routeStaticBean)).r(R.string.common_cancel, (DialogInterface.OnClickListener) null).O();
    }

    private void O2() {
        new x2.b(this).n(getString(R.string.route_static_static_route_exceed_maximum_value, new Object[]{Integer.valueOf(this.S.v())})).B(R.string.common_ok, (DialogInterface.OnClickListener) null).O();
    }

    private void P2(View view, RouteStaticBean routeStaticBean) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new TPSimplePopupMenuItem((int) R.string.common_delete, 0));
        new TPListPopupWindow(this, view).k(new TPSimplePopupAdapter(this, arrayList)).o(new j(this, routeStaticBean)).l(d0.f9815c).s();
    }

    /* access modifiers changed from: private */
    public void Q2(List<RouteStaticBean> list) {
        if (list == null || list.isEmpty()) {
            this.Q.f85630d.setVisibility(8);
            this.Q.f85628b.setVisibility(0);
        } else {
            this.Q.f85630d.setVisibility(0);
            this.W.k(list);
            this.Q.f85628b.setVisibility(8);
        }
        L2(this.S.D());
    }

    private void R2(boolean z10) {
        TextView textView;
        int i10;
        L2(z10);
        if (z10) {
            this.W.j(true);
            this.Q.f85628b.setBlankActionTextVisibility(true);
            this.Q.f85629c.setVisibility(8);
            return;
        }
        this.W.j(false);
        this.Q.f85628b.setBlankActionTextVisibility(false);
        this.Q.f85629c.setVisibility(0);
        if (this.S.G()) {
            this.Q.f85631e.setVisibility(4);
            textView = this.Q.f85629c;
            i10 = R.string.manager_permission_tip;
        } else if (this.S.C()) {
            this.Q.f85629c.setText(com.tplink.tpm5.util.spannable.d.H().p(this, R.string.advanced_feature_local_connection_un_support_tdp_ver_hint, getString(R.string.common_update_now), true, nk.b.r(this), nk.b.u(this), new d(this)));
            this.Q.f85629c.setMovementMethod(com.tplink.tpm5.util.spannable.d.H().I());
            return;
        } else if (this.S.F()) {
            textView = this.Q.f85629c;
            i10 = R.string.advanced_feature_disable_hint;
        } else {
            textView = this.Q.f85629c;
            i10 = R.string.advanced_feature_manager_disable_hint;
        }
        textView.setText(i10);
    }

    private void x2() {
        new RouteStaticAddFragment().show(B0(), RouteStaticAddFragment.class.getName());
    }

    private void z2(RouteStaticBean routeStaticBean) {
        Intent intent = new Intent(this, RouteStaticModifyActivity.class);
        intent.putExtra("RouteStaticBean", routeStaticBean);
        startActivity(intent);
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.S = (l) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(l.class);
        B2();
        M2();
        this.S.s();
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.mp_menu_add, menu);
        MenuItem findItem = menu.findItem(R.id.common_add);
        this.X = findItem;
        findItem.setVisible(this.S.D() && this.Q.f85630d.getVisibility() == 0);
        return super.onCreateOptionsMenu(menu);
    }

    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        if (menuItem.getItemId() != R.id.common_add) {
            return super.onOptionsItemSelected(menuItem);
        }
        if (this.S.G()) {
            onPageReadOnly(this.Q.getRoot());
            return true;
        } else if (this.W.getItemCount() < this.S.v()) {
            x2();
            return true;
        } else {
            O2();
            return true;
        }
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: y2 */
    public u5 t1(@Nullable Bundle bundle) {
        u5 c10 = u5.c(getLayoutInflater());
        this.Q = c10;
        return c10;
    }
}
