package com.tplink.apps.feature.smart.management.client.view;

import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.Group;
import androidx.lifecycle.w0;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tplink.apps.data.iot.client.model.EnumIoTClientConnectionType;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.apps.data.iot.client.model.network.SimpleLinkPriorityBean;
import com.tplink.apps.data.iot.client.model.network.SimpleLinkedDeviceBean;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.smart.management.c;
import com.tplink.apps.feature.smart.management.client.adapter.b;
import com.tplink.apps.feature.smart.management.client.adapter.f;
import com.tplink.apps.feature.smart.management.client.viewmodel.SmartClientLinkPriorityViewModel;
import com.tplink.design.snackbar.TPSnackBar;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.Nullable;
import v8.a;

@AndroidEntryPoint
public class SmartClientLinkPriorityActivity extends f<a> {
    private MenuItem S = null;
    private SmartClientLinkPriorityViewModel W;
    private IotClientBean X = null;
    private SimpleLinkPriorityBean Y;
    private b Z;

    /* renamed from: b1  reason: collision with root package name */
    private f f40182b1;

    /* renamed from: i1  reason: collision with root package name */
    private List<i5.a> f40183i1 = null;

    private boolean A2() {
        SimpleLinkPriorityBean simpleLinkPriorityBean = this.Y;
        if (simpleLinkPriorityBean == null) {
            return true;
        }
        if ((simpleLinkPriorityBean.isBandAuto() && this.Z.f() != c.h.mp_iot_advanced_ipv6_address_type_auto) || (this.Y.isDeviceAuto() && !"".equals(this.f40182b1.i()))) {
            return true;
        }
        boolean y22 = y2(this.Y.getDeviceId());
        if (!this.Y.isBandAuto() && this.Z.f() != r2(false, this.Y.getBand())) {
            return true;
        }
        if (!this.Y.isDeviceAuto() && this.Y.getDeviceId() != null) {
            if (!y22 && (!"".equals(this.f40182b1.i()) || !this.f40182b1.h())) {
                return true;
            }
            if (y22 && !this.f40182b1.i().equals(this.Y.getDeviceId())) {
                return true;
            }
        }
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B2(View view) {
        q2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C2(int i10, DialogInterface dialogInterface, int i11) {
        this.Z.k(i10);
        L2(i10);
    }

    private void D2() {
        int i10;
        Group group;
        List<i5.a> list = this.f40183i1;
        if (list == null || this.Y == null || list.size() <= 1) {
            group = ((a) this.J).f52104m;
            i10 = 8;
        } else {
            this.f40182b1.q((this.Y.isDeviceAuto() || !y2(this.Y.getDeviceId())) ? "" : this.Y.getDeviceId(), z2());
            group = ((a) this.J).f52104m;
            i10 = 0;
        }
        group.setVisibility(i10);
    }

    private void E2() {
        this.X.setLinkPriorityBean(w2());
        this.W.r(this.X);
    }

    private void F2(int i10) {
        View findViewById = findViewById(c.e.toolbar);
        if (findViewById instanceof Toolbar) {
            Toolbar toolbar = (Toolbar) findViewById;
            toolbar.setTitle(i10);
            toolbar.setNavigationContentDescription(c.k.talkback_back);
        }
    }

    private void G2(int i10) {
        new x2.b(this).B(c.h.mp_iot_iot_lights_device_not_compatible_continue_text, (DialogInterface.OnClickListener) null).r(c.k.common_cancel, new l1(this, i10)).m(c.h.mp_iot_link_priority_connect_6g_tips).O();
    }

    private void H2() {
        this.W.m().j(this, new i1(this));
        I2();
    }

    private void I2() {
        List<i5.a> k10 = this.W.k();
        if (k10 != null && !k10.isEmpty()) {
            this.f40183i1 = k10;
            this.f40182b1.o(k10);
            D2();
        }
    }

    private void J2() {
        if (this.X != null) {
            for (IotClientBean next : this.W.j()) {
                if (this.X.getIot_client_id() != null && this.X.getIot_client_id().equals(next.getIot_client_id())) {
                    this.X = next;
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public void K2(Boolean bool) {
        if (bool == null) {
            com.tplink.design.dialog.b.n(this, (Integer) null, (CharSequence) null);
        } else if (bool.booleanValue()) {
            com.tplink.design.dialog.b.d();
            setResult(-1);
            finish();
        } else {
            J2();
            N2();
            com.tplink.design.dialog.b.d();
            TPSnackBar.u(getString(c.k.common_save_failed), ((a) this.J).getRoot());
        }
    }

    private void L2(int i10) {
        String str;
        TextView textView = ((a) this.J).f52095d;
        if (i10 == c.h.mp_iot_advanced_ipv6_address_type_auto) {
            str = getString(c.h.mp_iot_link_priority_auto_band_enable_illusion);
        } else {
            str = getString(c.h.mp_iot_link_priority_auto_band_disable_illusion, new Object[]{getString(i10), getString(i10)});
        }
        textView.setText(str);
    }

    private void M2() {
        String str;
        TextView textView = ((a) this.J).f52105n;
        if ("".equals(this.f40182b1.i())) {
            str = getString(c.h.mp_iot_link_priority_prefer_device_enable_illusion);
        } else {
            str = getString(c.h.mp_iot_link_priority_prefer_device_disable_illusion, new Object[]{t2()});
        }
        textView.setText(str);
    }

    private void N2() {
        SimpleLinkedDeviceBean simpleLinkedDeviceBean;
        IotClientBean iotClientBean = this.X;
        if (iotClientBean != null) {
            this.Y = iotClientBean.getLinkPriorityBean();
            simpleLinkedDeviceBean = this.X.getLinked_device_info();
        } else {
            simpleLinkedDeviceBean = null;
        }
        if (simpleLinkedDeviceBean != null) {
            if (!TextUtils.isEmpty(simpleLinkedDeviceBean.getDeviceId())) {
                ((a) this.J).f52097f.setContentText(this.W.l(simpleLinkedDeviceBean.getDeviceId(), this));
            }
            if (v2(simpleLinkedDeviceBean) == null) {
                ((a) this.J).f52096e.setVisibility(8);
            } else {
                ((a) this.J).f52096e.setVisibility(0);
                ((a) this.J).f52096e.setContentText(v2(simpleLinkedDeviceBean));
            }
        }
        SimpleLinkPriorityBean simpleLinkPriorityBean = this.Y;
        if (simpleLinkPriorityBean != null) {
            int r22 = r2(simpleLinkPriorityBean.isBandAuto(), this.Y.getBand());
            this.Z.k(r22);
            this.f40182b1.q((this.Y.isDeviceAuto() || !y2(this.Y.getDeviceId())) ? "" : this.Y.getDeviceId(), z2());
            L2(r22);
            M2();
        }
    }

    /* access modifiers changed from: private */
    public void p2(int i10, int i11) {
        if (i11 == c.h.mp_iot_wireless_band_6) {
            G2(i10);
        }
        L2(i11);
        MenuItem menuItem = this.S;
        if (menuItem != null) {
            menuItem.setEnabled(A2());
        }
    }

    private void q2() {
        M2();
        MenuItem menuItem = this.S;
        if (menuItem != null) {
            menuItem.setEnabled(A2());
        }
    }

    private int r2(boolean z10, List<EnumIoTClientConnectionType> list) {
        return z10 ? c.h.mp_iot_advanced_ipv6_address_type_auto : list != null ? list.contains(EnumIoTClientConnectionType.BAND2_4) ? c.h.mp_iot_wireless_band_2_4 : list.contains(EnumIoTClientConnectionType.BAND6) ? c.h.mp_iot_wireless_band_6 : c.h.mp_iot_wireless_band_5 : c.h.mp_iot_advanced_ipv6_address_type_auto;
    }

    private List<EnumIoTClientConnectionType> s2(int i10) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(i10 == c.h.mp_iot_wireless_band_2_4 ? EnumIoTClientConnectionType.BAND2_4 : i10 == c.h.mp_iot_wireless_band_6 ? EnumIoTClientConnectionType.BAND6 : i10 == c.h.mp_iot_wireless_band_2_5 ? EnumIoTClientConnectionType.BAND2_BAND5 : i10 == c.h.mp_iot_wireless_band_2_6 ? EnumIoTClientConnectionType.BAND2_BAND6 : i10 == c.h.mp_iot_wireless_band_5_6 ? EnumIoTClientConnectionType.BAND5_BAND6 : i10 == c.h.mp_iot_wireless_band_2_5_6 ? EnumIoTClientConnectionType.BAND2_BAND5_BAND6 : EnumIoTClientConnectionType.BAND5);
        return arrayList;
    }

    private String t2() {
        String i10 = this.f40182b1.i();
        List<i5.a> list = this.f40183i1;
        if (list == null) {
            return "";
        }
        for (i5.a next : list) {
            if (i10.equals(next.a())) {
                return w8.a.k(next, this);
            }
        }
        return "";
    }

    private void u2() {
        Bundle extras;
        if (getIntent() != null && (extras = getIntent().getExtras()) != null) {
            this.X = (IotClientBean) extras.getSerializable("iot_device");
        }
    }

    private String v2(SimpleLinkedDeviceBean simpleLinkedDeviceBean) {
        return w8.a.a(getApplication(), simpleLinkedDeviceBean);
    }

    private SimpleLinkPriorityBean w2() {
        SimpleLinkPriorityBean simpleLinkPriorityBean = new SimpleLinkPriorityBean();
        b bVar = this.Z;
        String str = null;
        boolean z10 = true;
        if (bVar != null) {
            simpleLinkPriorityBean.setBandAuto(bVar.f() == c.h.mp_iot_advanced_ipv6_address_type_auto);
            simpleLinkPriorityBean.setBand(simpleLinkPriorityBean.isBandAuto() ? null : s2(this.Z.f()));
        }
        f fVar = this.f40182b1;
        if (fVar != null) {
            if (!"".equals(fVar.i()) || this.f40182b1.h()) {
                z10 = false;
            }
            simpleLinkPriorityBean.setDeviceAuto(z10);
            if (!simpleLinkPriorityBean.isDeviceAuto()) {
                str = this.f40182b1.i();
            }
            simpleLinkPriorityBean.setDeviceId(str);
        }
        return simpleLinkPriorityBean;
    }

    private void x2() {
        F2(c.h.mp_iot_link_priority_connection_preference_title);
        ArrayList arrayList = new ArrayList();
        arrayList.add(Integer.valueOf(c.h.mp_iot_advanced_ipv6_address_type_auto));
        arrayList.add(Integer.valueOf(c.h.mp_iot_wireless_band_2_4));
        arrayList.add(Integer.valueOf(c.h.mp_iot_wireless_band_5));
        if (this.W.n()) {
            arrayList.add(Integer.valueOf(c.h.mp_iot_wireless_band_6));
        }
        b bVar = new b(this, arrayList);
        this.Z = bVar;
        bVar.setHasStableIds(true);
        ((a) this.J).f52093b.setAdapter(this.Z);
        ((a) this.J).f52093b.setLayoutManager(new LinearLayoutManager(this));
        this.Z.l(new j1(this));
        f fVar = new f(this, (List<i5.a>) null);
        this.f40182b1 = fVar;
        fVar.setHasStableIds(true);
        ((a) this.J).f52101j.setAdapter(this.f40182b1);
        ((a) this.J).f52101j.setLayoutManager(new LinearLayoutManager(this));
        this.f40182b1.r(new k1(this));
        N2();
    }

    private boolean y2(String str) {
        List<i5.a> list = this.f40183i1;
        if (list == null || str == null) {
            return false;
        }
        for (i5.a next : list) {
            if (str.equals(next.a())) {
                return next.i();
            }
        }
        return false;
    }

    private boolean z2() {
        return !this.Y.isDeviceAuto() && !y2(this.Y.getDeviceId());
    }

    public boolean O1() {
        return A2() && this.S.isVisible();
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        this.W = (SmartClientLinkPriorityViewModel) new w0(this).a(SmartClientLinkPriorityViewModel.class);
        u2();
        x2();
        H2();
    }

    /* access modifiers changed from: protected */
    @androidx.annotation.Nullable
    /* renamed from: o2 */
    public a t1(@androidx.annotation.Nullable Bundle bundle) {
        return a.c(getLayoutInflater());
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(c.i.mp_menu_save, menu);
        MenuItem findItem = menu.findItem(c.g.common_save);
        this.S = findItem;
        findItem.setEnabled(false);
        return super.onCreateOptionsMenu(menu);
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != c.g.common_save) {
            return super.onOptionsItemSelected(menuItem);
        }
        if (this.X == null) {
            return false;
        }
        E2();
        return false;
    }
}
