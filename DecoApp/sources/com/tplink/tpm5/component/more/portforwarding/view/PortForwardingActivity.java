package com.tplink.tpm5.component.more.portforwarding.view;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.g;
import androidx.annotation.NonNull;
import androidx.core.view.d0;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import b.b;
import com.tplink.apps.extensions.resource.k;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.menu.TPPopupMenu;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.portforwarding.repository.bo.PortForwardingBean;
import com.tplink.tpm5.component.more.portforwarding.repository.bo.result.PortForwardingListResult;
import gk.e5;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;
import vh.e;
import wh.x;
import x2.b;

public class PortForwardingActivity extends BaseActivity<e5> {
    public static final int V1 = -3;

    /* renamed from: b2  reason: collision with root package name */
    private static final Comparator<PortForwardingBean> f64240b2 = new a();

    /* renamed from: v1  reason: collision with root package name */
    public static final String f64241v1 = "port_item";

    /* renamed from: x1  reason: collision with root package name */
    public static final String f64242x1 = "delete_item";

    /* renamed from: y1  reason: collision with root package name */
    public static final int f64243y1 = -2;
    private final List<PortForwardingBean> Q = new ArrayList();
    private MenuItem S = null;
    private e W = null;
    private PortForwardingBean X = null;
    private View Y = null;
    private x Z = null;

    /* renamed from: b1  reason: collision with root package name */
    private e5 f64244b1;

    /* renamed from: i1  reason: collision with root package name */
    private c f64245i1;

    /* access modifiers changed from: private */
    public /* synthetic */ void A2(View view) {
        if (this.f64245i1 == null) {
            this.f64245i1 = new c();
        }
        if (!this.f64245i1.b(d.b("com/tplink/tpm5/component/more/portforwarding/view/PortForwardingActivity", "lambda$initView$4", new Object[]{view}))) {
            if (this.Z.m()) {
                onPageReadOnly(this.f64244b1.getRoot());
            } else {
                new PortForwardingAddFragment().show(B0(), PortForwardingAddFragment.class.getName());
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean B2(View view, MenuItem menuItem) {
        if (menuItem.getItemId() != R.id.menu_delete) {
            return false;
        }
        sk.c.k().v("CategoryButtonClicks", a.C0470a.f59221u0, a.c.R2);
        this.X = (PortForwardingBean) view.getTag();
        this.Z.g((PortForwardingBean) view.getTag());
        return false;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ int C2(PortForwardingBean portForwardingBean, PortForwardingBean portForwardingBean2) {
        if (portForwardingBean == null && portForwardingBean2 == null) {
            return 0;
        }
        if (portForwardingBean == null) {
            return -1;
        }
        if (portForwardingBean2 == null) {
            return 1;
        }
        return portForwardingBean.getServiceName().compareToIgnoreCase(portForwardingBean2.getServiceName());
    }

    private void D2(View view) {
        new TPPopupMenu(this, view, R.menu.mp_menu_delete).l(new b(this, view)).i(d0.f9815c).o();
    }

    /* access modifiers changed from: private */
    public void E2(Boolean bool) {
        TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) this.Y;
        if (tPTwoLineItemView != null) {
            if (bool == null) {
                tPTwoLineItemView.setEnabled(false);
                tPTwoLineItemView.getActionLoading().setVisibility(0);
                return;
            }
            boolean booleanValue = bool.booleanValue();
            tPTwoLineItemView.setEnabled(true);
            if (!booleanValue) {
                tPTwoLineItemView.setClickable(true);
            }
            tPTwoLineItemView.getActionLoading().setVisibility(8);
        }
    }

    private void F2() {
        new b(this).n(getString(R.string.advanced_port_forwarding_list_capacity_limited_tip, new Object[]{Integer.valueOf(this.Z.k())})).B(R.string.common_ok, (DialogInterface.OnClickListener) null).O();
    }

    private void G2() {
        this.Z.j().j(this, new g(this));
        this.Z.h().j(this, new h(this));
    }

    /* access modifiers changed from: private */
    public void H2(@NonNull k<PortForwardingListResult> kVar) {
        if (kVar.c() != null) {
            this.f64244b1.f81554f.setLoading(false);
            MenuItem menuItem = this.S;
            if (menuItem != null) {
                menuItem.setVisible(true);
            }
            List<PortForwardingBean> emptyList = Collections.emptyList();
            if (kVar.c().getPortForwardingList() != null) {
                emptyList = kVar.c().getPortForwardingList();
            }
            I2(emptyList);
        }
    }

    private void I2(List<PortForwardingBean> list) {
        if (list != null) {
            this.Q.clear();
            this.Q.addAll(list);
            this.Q.sort(f64240b2);
        }
        this.W.notifyDataSetChanged();
        if (this.Q.isEmpty()) {
            this.f64244b1.f81553e.setVisibility(8);
            this.f64244b1.f81554f.setVisibility(0);
            if (this.Z.m()) {
                this.f64244b1.f81552d.getRoot().setVisibility(8);
                this.f64244b1.f81551c.getRoot().setVisibility(0);
                return;
            }
            return;
        }
        this.f64244b1.f81554f.setVisibility(8);
        this.f64244b1.f81553e.setVisibility(0);
        if (this.Z.m()) {
            this.f64244b1.f81552d.getRoot().setVisibility(0);
            this.f64244b1.f81551c.getRoot().setVisibility(8);
        }
    }

    private void w2() {
        l2(R.string.port_forwarding_title);
        g registerForActivityResult = registerForActivityResult(new b.n(), new c(this));
        e eVar = new e(this.Q);
        this.W = eVar;
        this.f64244b1.f81553e.setAdapter(eVar);
        this.W.n(new d(this));
        this.W.m(new e(this, registerForActivityResult));
        this.f64244b1.f81554f.setBlankActionClickListener(new f(this));
        this.f64244b1.f81551c.f81672b.setGravity(17);
        MenuItem menuItem = this.S;
        if (menuItem != null) {
            menuItem.setVisible(false);
        }
        this.f64244b1.f81554f.setLoading(true);
        this.f64244b1.f81553e.setVisibility(8);
        this.f64244b1.f81554f.setVisibility(0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x2(ActivityResult activityResult) {
        if (activityResult.c() == -3 && activityResult.b() != null) {
            PortForwardingBean portForwardingBean = (PortForwardingBean) activityResult.b().getSerializableExtra("delete_item");
            this.X = portForwardingBean;
            if (portForwardingBean != null) {
                this.Z.g(portForwardingBean);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean y2(View view) {
        if (this.Z.m()) {
            onPageReadOnly(this.f64244b1.getRoot());
            return false;
        }
        this.Y = view;
        D2(view);
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z2(g gVar, View view) {
        if (this.f64245i1 == null) {
            this.f64245i1 = new c();
        }
        if (!this.f64245i1.b(d.b("com/tplink/tpm5/component/more/portforwarding/view/PortForwardingActivity", "lambda$initView$3", new Object[]{view}))) {
            if (this.Z.m()) {
                onPageReadOnly(this.f64244b1.getRoot());
                return;
            }
            Intent intent = new Intent(this, PortForwardingEditActivity.class);
            intent.putExtra("port_item", (PortForwardingBean) view.getTag());
            this.Y = view;
            gVar.b(intent);
        }
    }

    /* access modifiers changed from: protected */
    public String B1() {
        return a.d.J;
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        x xVar = (x) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(x.class);
        this.Z = xVar;
        xVar.i();
        w2();
        G2();
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.mp_menu_add, menu);
        this.S = menu.findItem(R.id.common_add);
        return super.onCreateOptionsMenu(menu);
    }

    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        if (menuItem.getItemId() != R.id.common_add) {
            return super.onOptionsItemSelected(menuItem);
        }
        if (this.Z.m()) {
            onPageReadOnly(this.f64244b1.getRoot());
            return true;
        } else if (this.Z.l()) {
            F2();
            return true;
        } else {
            sk.c.k().v("CategoryButtonClicks", a.C0470a.f59221u0, a.c.Q2);
            new PortForwardingAddFragment().show(B0(), PortForwardingAddFragment.class.getName());
            return true;
        }
    }

    /* access modifiers changed from: protected */
    @androidx.annotation.Nullable
    /* renamed from: v2 */
    public e5 t1(@androidx.annotation.Nullable Bundle bundle) {
        e5 c10 = e5.c(getLayoutInflater());
        this.f64244b1 = c10;
        return c10;
    }
}
