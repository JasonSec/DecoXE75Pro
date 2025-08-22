package com.tplink.apps.feature.smart.management.space.view;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.d0;
import androidx.lifecycle.w0;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.apps.data.iot.client.model.space.IoTClientSpaceBean;
import com.tplink.apps.data.iot.client.model.space.IotInfoBean;
import com.tplink.apps.data.iot.client.model.space.SpaceBean;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.smart.management.c;
import com.tplink.apps.feature.smart.management.space.adapter.e;
import com.tplink.apps.feature.smart.management.space.bean.IotLocationBean;
import com.tplink.apps.feature.smart.management.space.viewmodel.ClientSpaceVewModel;
import com.tplink.design.menu.TPListPopupWindow;
import com.tplink.design.menu.TPSimplePopupAdapter;
import com.tplink.design.menu.TPSimplePopupMenuItem;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import sb.c;
import v8.d;
import x2.b;

@AndroidEntryPoint
public class ClientSpaceActivity extends o<d> {
    private IotClientBean S;
    private c V1;
    private MenuItem W;
    private ClientSpaceVewModel X;
    private String Y;
    private String Z;

    /* renamed from: b1  reason: collision with root package name */
    private e f40724b1;

    /* renamed from: i1  reason: collision with root package name */
    private e f40725i1;

    /* renamed from: v1  reason: collision with root package name */
    private final List<IotLocationBean> f40726v1 = new ArrayList();

    /* renamed from: x1  reason: collision with root package name */
    private final List<IotLocationBean> f40727x1 = new ArrayList();

    /* renamed from: y1  reason: collision with root package name */
    private boolean f40728y1 = false;

    private void A2() {
        IotClientBean iotClientBean = this.S;
        if (iotClientBean != null) {
            String space_id = iotClientBean.getSpace_id();
            this.Z = space_id;
            this.Y = space_id;
        }
        if (TextUtils.isEmpty(this.Y)) {
            this.Z = "0";
            this.Y = "0";
        }
    }

    private void B2() {
        K2(c.h.mp_iot_iot_location_title);
        e eVar = new e(this, this.f40726v1);
        this.f40724b1 = eVar;
        eVar.setHasStableIds(true);
        e eVar2 = new e(this, this.f40727x1);
        this.f40725i1 = eVar2;
        eVar2.setHasStableIds(true);
        ((d) this.J).f52154e.setAdapter(this.f40724b1);
        ((d) this.J).f52152c.setAdapter(this.f40725i1);
        this.f40724b1.m(new d(this));
        this.f40725i1.m(new e(this));
        this.f40725i1.n(new f(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C2(View view) {
        IotLocationBean iotLocationBean;
        if (this.V1 == null) {
            this.V1 = new sb.c();
        }
        if (!this.V1.b(sb.d.b("com/tplink/apps/feature/smart/management/space/view/ClientSpaceActivity", "lambda$initView$0", new Object[]{view})) && (iotLocationBean = (IotLocationBean) view.getTag()) != null) {
            J2(iotLocationBean);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D2(View view) {
        IotLocationBean iotLocationBean;
        if (this.V1 == null) {
            this.V1 = new sb.c();
        }
        if (this.V1.b(sb.d.b("com/tplink/apps/feature/smart/management/space/view/ClientSpaceActivity", "lambda$initView$1", new Object[]{view})) || (iotLocationBean = (IotLocationBean) view.getTag()) == null) {
            return;
        }
        if (iotLocationBean.isAddLocation()) {
            t2();
        } else {
            J2(iotLocationBean);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean E2(View view) {
        IotLocationBean iotLocationBean = (IotLocationBean) view.getTag();
        if (iotLocationBean == null || iotLocationBean.isAddLocation()) {
            return true;
        }
        L2(view, iotLocationBean);
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F2(IotLocationBean iotLocationBean, AdapterView adapterView, View view, int i10, long j10) {
        N2(iotLocationBean.getLocationInfo());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G2(SpaceBean spaceBean, DialogInterface dialogInterface, int i10) {
        this.f40728y1 = false;
        IotClientBean iotClientBean = this.S;
        if (iotClientBean != null && v2(iotClientBean.getSpace_id(), spaceBean)) {
            String spaceId = this.f40726v1.get(0).getLocationInfo().getSpaceId();
            this.Z = spaceId;
            this.Y = spaceId;
            this.f40728y1 = true;
        }
        this.X.H(spaceBean.getSpaceId());
    }

    private void H2() {
        IotClientBean iotClientBean = this.S;
        if (iotClientBean != null) {
            this.X.G(iotClientBean.getIot_client_id(), this.Y);
        }
    }

    private void I2() {
        List list;
        SpaceBean spaceBean = null;
        for (IotLocationBean next : this.f40726v1) {
            if (next.getLocationInfo() != null && next.isLocationSelected()) {
                spaceBean = next.getLocationInfo();
            }
        }
        for (IotLocationBean next2 : this.f40727x1) {
            if (next2.getLocationInfo() != null && next2.isLocationSelected()) {
                spaceBean = next2.getLocationInfo();
            }
        }
        if (spaceBean != null) {
            IotClientBean iotClientBean = this.S;
            if (iotClientBean != null) {
                iotClientBean.setSpace_id(spaceBean.getSpaceId());
                IotInfoBean iotInfoBean = new IotInfoBean();
                iotInfoBean.setSpaceId(this.S.getSpace_id());
                iotInfoBean.setModule(this.S.getModule());
                iotInfoBean.setCategory(this.S.getCategory());
                iotInfoBean.setIotDeviceId(this.S.getIot_client_id());
                list = Collections.singletonList(iotInfoBean);
            } else {
                list = null;
            }
            this.X.I(list, (List<IotInfoBean>) null, (List<IoTClientSpaceBean>) null);
            H2();
            Intent intent = new Intent();
            intent.putExtra("device_space_id", this.Y);
            setResult(-1, intent);
            finish();
        }
    }

    private void J2(IotLocationBean iotLocationBean) {
        if (iotLocationBean != null && iotLocationBean.getLocationInfo() != null) {
            this.Y = iotLocationBean.getLocationInfo().getSpaceId();
            for (IotLocationBean next : this.f40726v1) {
                next.setLocationSelected(false);
                if (this.Y.equals(next.getLocationInfo().getSpaceId())) {
                    next.setLocationSelected(true);
                }
            }
            this.f40724b1.notifyDataSetChanged();
            for (IotLocationBean next2 : this.f40727x1) {
                next2.setLocationSelected(false);
                if (!next2.isAddLocation() && this.Y.equals(next2.getLocationInfo().getSpaceId())) {
                    next2.setLocationSelected(true);
                }
            }
            this.f40725i1.notifyDataSetChanged();
            u2();
        }
    }

    private void K2(int i10) {
        View findViewById = findViewById(c.e.toolbar);
        if (findViewById instanceof Toolbar) {
            ((Toolbar) findViewById).setTitle(i10);
        }
    }

    private void L2(View view, IotLocationBean iotLocationBean) {
        if (iotLocationBean != null && iotLocationBean.getLocationInfo() != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new TPSimplePopupMenuItem(c.k.common_delete, 0));
            new TPListPopupWindow(this, view).k(new TPSimplePopupAdapter(this, arrayList)).o(new g(this, iotLocationBean)).l(d0.f9815c).s();
        }
    }

    private void M2() {
        new b(this).B(c.k.common_remove, (DialogInterface.OnClickListener) null).r(c.k.common_cancel, (DialogInterface.OnClickListener) null).n(getString(c.h.mp_iot_m6_add_iot_space_max_size_warning, new Object[]{String.valueOf(this.X.s())})).O();
    }

    private void N2(SpaceBean spaceBean) {
        new b(this).m(c.h.mp_iot_m6_add_iot_space_remove_message).B(c.k.common_remove, new h(this, spaceBean)).r(c.k.common_cancel, (DialogInterface.OnClickListener) null).O();
    }

    /* access modifiers changed from: private */
    public void O2(List<SpaceBean> list) {
        this.f40726v1.clear();
        this.f40727x1.clear();
        this.X.J(list);
        boolean z10 = false;
        for (SpaceBean next : list) {
            IotLocationBean iotLocationBean = new IotLocationBean(next, false, false);
            if (!TextUtils.isEmpty(this.Y) && this.Y.equals(next.getSpaceId())) {
                iotLocationBean.setLocationSelected(true);
                z10 = true;
            }
            (next.isDefaultAvatar() ? this.f40726v1 : this.f40727x1).add(iotLocationBean);
        }
        if (!z10 && !this.f40726v1.isEmpty()) {
            this.f40726v1.get(0).setLocationSelected(true);
            if (this.f40726v1.get(0).getLocationInfo() != null) {
                String spaceId = this.f40726v1.get(0).getLocationInfo().getSpaceId();
                this.Z = spaceId;
                this.Y = spaceId;
            }
        }
        if (this.X.w()) {
            this.f40727x1.add(new IotLocationBean((SpaceBean) null, false, true));
        }
        e eVar = this.f40724b1;
        if (eVar != null) {
            eVar.notifyDataSetChanged();
        }
        e eVar2 = this.f40725i1;
        if (eVar2 != null) {
            eVar2.notifyDataSetChanged();
        }
        u2();
    }

    private void P2() {
        boolean z10 = false;
        for (IotLocationBean next : this.f40726v1) {
            next.setLocationSelected(false);
            if (!next.isAddLocation() && next.getLocationInfo() != null && this.Y.equals(next.getLocationInfo().getSpaceId())) {
                next.setLocationSelected(true);
                z10 = true;
            }
        }
        for (IotLocationBean next2 : this.f40727x1) {
            next2.setLocationSelected(false);
            if (!next2.isAddLocation() && next2.getLocationInfo() != null && this.Y.equals(next2.getLocationInfo().getSpaceId())) {
                next2.setLocationSelected(true);
                z10 = true;
            }
        }
        if (!z10 && !this.f40726v1.isEmpty()) {
            this.f40726v1.get(0).setLocationSelected(true);
            if (this.f40726v1.get(0).getLocationInfo() != null) {
                String spaceId = this.f40726v1.get(0).getLocationInfo().getSpaceId();
                this.Z = spaceId;
                this.Y = spaceId;
            }
        }
        e eVar = this.f40724b1;
        if (eVar != null) {
            eVar.notifyDataSetChanged();
        }
        e eVar2 = this.f40725i1;
        if (eVar2 != null) {
            eVar2.notifyDataSetChanged();
        }
    }

    private void t2() {
        if (this.X.x()) {
            IotClientBean iotClientBean = this.S;
            ClientSpaceAddFragment Z2 = iotClientBean != null ? ClientSpaceAddFragment.Z2(iotClientBean, new c(this)) : null;
            if (Z2 != null) {
                Z2.show(B0(), ClientSpaceAddFragment.class.getName());
                return;
            }
            return;
        }
        M2();
    }

    private void u2() {
        MenuItem menuItem = this.W;
        if (menuItem != null) {
            menuItem.setEnabled(O1());
        }
    }

    private boolean v2(String str, SpaceBean spaceBean) {
        return Objects.equals(str, spaceBean.getSpaceId()) && !this.f40726v1.isEmpty() && this.f40726v1.get(0).getLocationInfo() != null;
    }

    private void w2() {
        if (!O1()) {
            Intent intent = new Intent();
            intent.putExtra("device_space_id", this.Y);
            setResult(-1, intent);
            finish();
            return;
        }
        Z1();
    }

    private void x2() {
        Bundle extras;
        if (getIntent() != null && (extras = getIntent().getExtras()) != null) {
            this.S = (IotClientBean) extras.getSerializable("iot_device");
        }
    }

    /* access modifiers changed from: private */
    public void y2(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.Z = str;
            this.Y = str;
            IotClientBean iotClientBean = this.S;
            if (iotClientBean != null) {
                iotClientBean.setSpace_id(str);
            }
            H2();
            u2();
            P2();
        }
    }

    /* access modifiers changed from: private */
    public void z2(Boolean bool) {
        if (!Boolean.TRUE.equals(bool)) {
            A2();
        } else if (this.f40728y1) {
            IotClientBean iotClientBean = this.S;
            if (iotClientBean != null) {
                iotClientBean.setSpace_id(this.Y);
            }
            H2();
        }
    }

    public boolean O1() {
        return !this.Y.equals(this.Z);
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.X = (ClientSpaceVewModel) new w0(this).a(ClientSpaceVewModel.class);
        x2();
        A2();
        B2();
        this.X.q().j(this, new a(this));
        this.X.t().j(this, new b(this));
        this.X.u();
    }

    public void onBackPressed() {
        w2();
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(c.i.mp_menu_save, menu);
        MenuItem findItem = menu.findItem(c.g.common_save);
        this.W = findItem;
        findItem.setEnabled(O1());
        return super.onCreateOptionsMenu(menu);
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == c.g.common_save) {
            I2();
        }
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        w2();
        return true;
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: s2 */
    public d t1(@Nullable Bundle bundle) {
        return d.c(getLayoutInflater());
    }
}
