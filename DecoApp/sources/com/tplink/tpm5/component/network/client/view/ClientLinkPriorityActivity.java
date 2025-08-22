package com.tplink.tpm5.component.network.client.view;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.apps.network.manager.model.GenericNetwork;
import com.tplink.design.util.accessibility.g;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.network.client.adapter.k;
import com.tplink.tpm5.component.network.client.adapter.n0;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.component.network.client.repository.bo.LinkPriorityBean;
import com.tplink.tpm5.component.network.client.viewmodel.m1;
import gk.g1;
import java.util.ArrayList;
import java.util.List;
import ld.b;
import lj.e;
import org.jetbrains.annotations.Nullable;

public class ClientLinkPriorityActivity extends BaseActivity {
    private g1 Q;
    private MenuItem S = null;
    private m1 W;
    private ClientBean X = null;
    private LinkPriorityBean Y;
    private k Z;

    /* renamed from: b1  reason: collision with root package name */
    private n0 f72592b1;

    /* renamed from: i1  reason: collision with root package name */
    private List<GenericDevice> f72593i1 = null;

    private boolean A2(String str) {
        List<GenericDevice> list = this.f72593i1;
        if (list == null || str == null) {
            return false;
        }
        for (GenericDevice next : list) {
            if (str.equals(next.getDeviceId())) {
                return b.s0(next);
            }
        }
        return false;
    }

    private boolean B2() {
        LinkPriorityBean linkPriorityBean = this.Y;
        return linkPriorityBean != null && !linkPriorityBean.isDeviceAuto() && !A2(this.Y.getDeviceId());
    }

    private boolean C2() {
        LinkPriorityBean linkPriorityBean = this.Y;
        if (linkPriorityBean == null) {
            return true;
        }
        if ((linkPriorityBean.isBandAuto() && this.Z.f() != R.string.advanced_ipv6_address_type_auto) || (this.Y.isDeviceAuto() && !"".equals(this.f72592b1.i()))) {
            return true;
        }
        boolean A2 = A2(this.Y.getDeviceId());
        if (!this.Y.isBandAuto() && this.Z.f() != u2(false, this.Y.getBand())) {
            return true;
        }
        if (!this.Y.isDeviceAuto() && this.Y.getDeviceId() != null) {
            if (!A2 && (!"".equals(this.f72592b1.i()) || !this.f72592b1.h())) {
                return true;
            }
            if (A2 && !this.f72592b1.i().equals(this.Y.getDeviceId())) {
                return true;
            }
        }
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D2(View view) {
        t2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E2(int i10, DialogInterface dialogInterface, int i11) {
        this.Z.k(i10);
        M2(i10);
    }

    private void F2() {
        this.X.setLinkPriorityBean(y2());
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.X);
        this.W.o(arrayList);
    }

    private void G2() {
        int i10;
        Group group;
        LinkPriorityBean linkPriorityBean;
        List<GenericDevice> list = this.f72593i1;
        if (list == null || list.size() <= 1 || (linkPriorityBean = this.Y) == null) {
            group = this.Q.f82003m;
            i10 = 8;
        } else {
            this.f72592b1.q((linkPriorityBean.isDeviceAuto() || !A2(this.Y.getDeviceId())) ? "" : this.Y.getDeviceId(), B2());
            group = this.Q.f82003m;
            i10 = 0;
        }
        group.setVisibility(i10);
    }

    private void H2(int i10) {
        new x2.b(this).B(R.string.iot_lights_device_not_compatible_continue_text, (DialogInterface.OnClickListener) null).r(R.string.common_cancel, new z3(this, i10)).m(R.string.link_priority_connect_6g_tips).O();
    }

    private void I2() {
        this.W.g().j(this, new c4(this));
        this.W.j().j(this, new d4(this));
    }

    private void J2() {
        if (this.X != null) {
            List<ClientBean> f10 = this.W.f();
            for (int i10 = 0; i10 < f10.size(); i10++) {
                if (this.X.getMac() != null && this.X.getMac().equals(f10.get(i10).getMac())) {
                    this.X = f10.get(i10);
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public void K2(Integer num) {
        if (num == null) {
            com.tplink.design.dialog.b.n(this, (Integer) null, (CharSequence) null);
        } else if (num.intValue() == 0) {
            com.tplink.design.dialog.b.d();
            Intent intent = new Intent();
            intent.putExtra("client", this.X);
            setResult(-1, intent);
            finish();
        } else {
            J2();
            O2();
            nk.b.D(getString(R.string.common_save_failed), this.Q.getRoot());
        }
    }

    /* access modifiers changed from: private */
    public void L2(GenericNetwork genericNetwork) {
        if (genericNetwork != null) {
            List<GenericDevice> F = genericNetwork.F();
            this.f72593i1 = F;
            this.f72592b1.o(F);
            G2();
            O2();
        }
    }

    private void M2(int i10) {
        String str;
        TextView textView = this.Q.f81994d;
        if (i10 == R.string.advanced_ipv6_address_type_auto) {
            str = getString(R.string.link_priority_auto_band_enable_illusion);
        } else {
            str = getString(R.string.link_priority_auto_band_disable_illusion, new Object[]{getString(i10), getString(i10)});
        }
        textView.setText(str);
    }

    private void N2() {
        String str;
        TextView textView = this.Q.f82004n;
        if ("".equals(this.f72592b1.i())) {
            str = getString(R.string.link_priority_prefer_device_enable_illusion);
        } else {
            str = getString(R.string.link_priority_prefer_device_disable_illusion, new Object[]{w2()});
        }
        textView.setText(str);
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x0088  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void O2() {
        /*
            r5 = this;
            com.tplink.tpm5.component.network.client.repository.bo.ClientBean r0 = r5.X
            if (r0 == 0) goto L_0x0011
            com.tplink.tpm5.component.network.client.repository.bo.LinkPriorityBean r0 = r0.getLinkPriorityBean()
            r5.Y = r0
            com.tplink.tpm5.component.network.client.repository.bo.ClientBean r0 = r5.X
            com.tplink.tpm5.component.network.client.repository.bo.LinkedDeviceBean r0 = r0.getLinkedDeviceInfo()
            goto L_0x0012
        L_0x0011:
            r0 = 0
        L_0x0012:
            r1 = 8
            if (r0 == 0) goto L_0x0076
            java.lang.String r2 = r0.getDeviceId()
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            r3 = 0
            if (r2 == 0) goto L_0x002a
            gk.g1 r2 = r5.Q
            com.tplink.design.list.TPTwoLineItemView r2 = r2.f81996f
            r2.setVisibility(r1)
            r2 = 1
            goto L_0x003f
        L_0x002a:
            gk.g1 r2 = r5.Q
            com.tplink.design.list.TPTwoLineItemView r2 = r2.f81996f
            r2.setVisibility(r3)
            gk.g1 r2 = r5.Q
            com.tplink.design.list.TPTwoLineItemView r2 = r2.f81996f
            com.tplink.tpm5.component.network.client.viewmodel.m1 r4 = r5.W
            java.lang.String r4 = r4.i(r0)
            r2.setContentText((java.lang.String) r4)
            r2 = r3
        L_0x003f:
            com.tplink.tpm5.component.network.client.viewmodel.m1 r4 = r5.W
            java.lang.String r4 = r4.h(r0)
            if (r4 != 0) goto L_0x004f
            gk.g1 r0 = r5.Q
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f81995e
            r0.setVisibility(r1)
            goto L_0x0064
        L_0x004f:
            gk.g1 r2 = r5.Q
            com.tplink.design.list.TPTwoLineItemView r2 = r2.f81995e
            r2.setVisibility(r3)
            gk.g1 r2 = r5.Q
            com.tplink.design.list.TPTwoLineItemView r2 = r2.f81995e
            com.tplink.tpm5.component.network.client.viewmodel.m1 r4 = r5.W
            java.lang.String r0 = r4.h(r0)
            r2.setContentText((java.lang.String) r0)
            r2 = r3
        L_0x0064:
            if (r2 == 0) goto L_0x0067
            goto L_0x0076
        L_0x0067:
            gk.g1 r0 = r5.Q
            com.tplink.design.list.TPListSectionView r0 = r0.f81998h
            r0.setVisibility(r3)
            gk.g1 r0 = r5.Q
            com.tplink.design.card.TPConstraintCardView r0 = r0.f81997g
            r0.setVisibility(r3)
            goto L_0x0084
        L_0x0076:
            gk.g1 r0 = r5.Q
            com.tplink.design.list.TPListSectionView r0 = r0.f81998h
            r0.setVisibility(r1)
            gk.g1 r0 = r5.Q
            com.tplink.design.card.TPConstraintCardView r0 = r0.f81997g
            r0.setVisibility(r1)
        L_0x0084:
            com.tplink.tpm5.component.network.client.repository.bo.LinkPriorityBean r0 = r5.Y
            if (r0 == 0) goto L_0x00c7
            boolean r0 = r0.isBandAuto()
            com.tplink.tpm5.component.network.client.repository.bo.LinkPriorityBean r1 = r5.Y
            java.util.List r1 = r1.getBand()
            int r0 = r5.u2(r0, r1)
            com.tplink.tpm5.component.network.client.adapter.k r1 = r5.Z
            r1.k(r0)
            com.tplink.tpm5.component.network.client.repository.bo.LinkPriorityBean r1 = r5.Y
            java.lang.String r1 = r1.getDeviceId()
            com.tplink.tpm5.component.network.client.adapter.n0 r2 = r5.f72592b1
            com.tplink.tpm5.component.network.client.repository.bo.LinkPriorityBean r3 = r5.Y
            boolean r3 = r3.isDeviceAuto()
            if (r3 != 0) goto L_0x00b8
            boolean r1 = r5.A2(r1)
            if (r1 == 0) goto L_0x00b8
            com.tplink.tpm5.component.network.client.repository.bo.LinkPriorityBean r1 = r5.Y
            java.lang.String r1 = r1.getDeviceId()
            goto L_0x00ba
        L_0x00b8:
            java.lang.String r1 = ""
        L_0x00ba:
            boolean r3 = r5.B2()
            r2.q(r1, r3)
            r5.M2(r0)
            r5.N2()
        L_0x00c7:
            gk.g1 r0 = r5.Q
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f81995e
            android.widget.TextView r0 = r0.getContent()
            gk.g1 r1 = r5.Q
            com.tplink.design.list.TPTwoLineItemView r1 = r1.f81995e
            android.widget.TextView r1 = r1.getContent()
            java.lang.CharSequence r1 = r1.getText()
            java.lang.String r1 = r1.toString()
            java.lang.String r1 = com.tplink.tpm5.component.network.client.view.q7.s(r5, r1)
            r0.setContentDescription(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.client.view.ClientLinkPriorityActivity.O2():void");
    }

    /* access modifiers changed from: private */
    public void s2(int i10, int i11) {
        if (i11 == R.string.wireless_band_6) {
            H2(i10);
        }
        M2(i11);
        MenuItem menuItem = this.S;
        if (menuItem != null) {
            menuItem.setEnabled(C2());
        }
    }

    private void t2() {
        N2();
        MenuItem menuItem = this.S;
        if (menuItem != null) {
            menuItem.setEnabled(C2());
        }
    }

    private int u2(boolean z10, List<EnumConnectionType> list) {
        return (!z10 && list != null) ? list.contains(EnumConnectionType.BAND2_4) ? R.string.wireless_band_2_4 : (list.contains(EnumConnectionType.BAND6) || list.contains(EnumConnectionType.BAND6_2)) ? R.string.wireless_band_6 : R.string.wireless_band_5 : R.string.advanced_ipv6_address_type_auto;
    }

    private List<EnumConnectionType> v2(int i10) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(i10 != R.string.wireless_band_2_4 ? i10 != R.string.wireless_band_6 ? EnumConnectionType.BAND5 : EnumConnectionType.BAND6 : EnumConnectionType.BAND2_4);
        return arrayList;
    }

    private String w2() {
        String i10 = this.f72592b1.i();
        List<GenericDevice> list = this.f72593i1;
        if (list == null) {
            return "";
        }
        for (GenericDevice next : list) {
            if (i10.equals(next.getDeviceId())) {
                return next.getDeviceNickname();
            }
        }
        return "";
    }

    private void x2() {
        Bundle extras;
        if (getIntent() != null && (extras = getIntent().getExtras()) != null) {
            this.X = (ClientBean) extras.getSerializable("client");
        }
    }

    private LinkPriorityBean y2() {
        LinkPriorityBean linkPriorityBean = new LinkPriorityBean();
        k kVar = this.Z;
        String str = null;
        boolean z10 = true;
        if (kVar != null) {
            linkPriorityBean.setBandAuto(kVar.f() == R.string.advanced_ipv6_address_type_auto);
            linkPriorityBean.setBand(linkPriorityBean.isBandAuto() ? null : v2(this.Z.f()));
        }
        n0 n0Var = this.f72592b1;
        if (n0Var != null) {
            if (!"".equals(n0Var.i()) || this.f72592b1.h()) {
                z10 = false;
            }
            linkPriorityBean.setDeviceAuto(z10);
            if (!z10) {
                str = this.f72592b1.i();
            }
            linkPriorityBean.setDeviceId(str);
        }
        return linkPriorityBean;
    }

    private void z2() {
        l2(R.string.link_priority_connection_preference_title);
        ArrayList arrayList = new ArrayList();
        arrayList.add(Integer.valueOf(R.string.advanced_ipv6_address_type_auto));
        arrayList.add(Integer.valueOf(R.string.wireless_band_2_4));
        arrayList.add(Integer.valueOf(R.string.wireless_band_5));
        if (this.W.k()) {
            arrayList.add(Integer.valueOf(R.string.wireless_band_6));
        }
        k kVar = new k(this, arrayList);
        this.Z = kVar;
        this.Q.f81992b.setAdapter(kVar);
        this.Q.f81992b.setLayoutManager(new LinearLayoutManager(this));
        this.Z.l(new a4(this));
        n0 n0Var = new n0(this, (List<e>) null);
        this.f72592b1 = n0Var;
        this.Q.f82000j.setAdapter(n0Var);
        this.Q.f82000j.setLayoutManager(new LinearLayoutManager(this));
        this.f72592b1.r(new b4(this));
        O2();
        g.g(this.Q.f81998h).t();
        g.g(this.Q.f81999i).t();
        g.g(this.Q.f82005o).t();
    }

    public boolean O1() {
        return C2() && this.S.isVisible();
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        this.W = (m1) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(m1.class);
        x2();
        z2();
        I2();
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.mp_menu_save, menu);
        MenuItem findItem = menu.findItem(R.id.common_save);
        this.S = findItem;
        findItem.setEnabled(false);
        return super.onCreateOptionsMenu(menu);
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != R.id.common_save) {
            return super.onOptionsItemSelected(menuItem);
        }
        if (this.X == null) {
            return false;
        }
        F2();
        return false;
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        g1 c10 = g1.c(getLayoutInflater());
        this.Q = c10;
        setContentView((View) c10.getRoot());
    }
}
