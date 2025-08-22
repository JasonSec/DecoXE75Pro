package com.tplink.tpm5.component.parentalcontrol.tm.view.client;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import com.tplink.apps.data.client.model.ClientSampleModel;
import com.tplink.apps.feature.parentalcontrols.athome.bean.ProfileBasicInfoBean;
import com.tplink.apps.feature.parentalcontrols.athome.view.ParentControlRandomMacGuideFragment;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.dialog.b;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.component.network.client.view.ClientDetailActivity;
import com.tplink.tpm5.component.parentalcontrol.tm.adapter.m;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.EnumTMPClientType;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerClientBean;
import dagger.hilt.android.AndroidEntryPoint;
import g8.d2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import sb.c;
import sb.d;

@AndroidEntryPoint
public class ParentControlTMClientEditActivity extends a {
    private c V1;

    /* renamed from: b1  reason: collision with root package name */
    private d2 f75927b1;

    /* renamed from: i1  reason: collision with root package name */
    private m f75928i1;

    /* renamed from: v1  reason: collision with root package name */
    private List<String> f75929v1 = new ArrayList();

    /* renamed from: x1  reason: collision with root package name */
    private final List<String> f75930x1 = new ArrayList();

    /* renamed from: y1  reason: collision with root package name */
    private boolean f75931y1;

    private void I2() {
        if (this.f75931y1) {
            ParentControlRandomMacGuideFragment parentControlRandomMacGuideFragment = new ParentControlRandomMacGuideFragment();
            parentControlRandomMacGuideFragment.I3(new i(this));
            parentControlRandomMacGuideFragment.show(B0(), ParentControlRandomMacGuideFragment.class.getName());
            this.f75931y1 = false;
            this.S.x0();
            return;
        }
        Y2();
    }

    private List<ClientBean> J2(List<String> list) {
        List<ClientBean> E = this.S.E();
        ArrayList arrayList = new ArrayList();
        if (E != null) {
            for (ClientBean next : E) {
                if (list.contains(next.getMac())) {
                    arrayList.add(next);
                }
            }
        }
        return arrayList;
    }

    private Map<String, ClientSampleModel> K2(List<ClientBean> list) {
        HashMap hashMap = new HashMap();
        for (ClientBean next : list) {
            hashMap.put(next.getMac(), this.S.B(next.getMac()));
        }
        return hashMap;
    }

    private List<OwnerClientBean> L2() {
        List<ClientBean> E = this.S.E();
        ArrayList arrayList = new ArrayList();
        if (E != null) {
            for (ClientBean next : E) {
                if (next.getOwnerId().isEmpty() && this.f75929v1.contains(next.getMac())) {
                    arrayList.add(new OwnerClientBean(next.getMac(), next.getName(), EnumTMPClientType.value(next.getClientType())));
                }
            }
        }
        return arrayList;
    }

    private List<String> M2(List<OwnerClientBean> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null && !list.isEmpty()) {
            for (OwnerClientBean next : list) {
                if (next != null) {
                    arrayList.add(next.getMacAddress());
                }
            }
        }
        return arrayList;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N2(DialogInterface dialogInterface) {
        Y2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O2(View view) {
        if (this.V1 == null) {
            this.V1 = new c();
        }
        if (!this.V1.b(d.b("com/tplink/tpm5/component/parentalcontrol/tm/view/client/ParentControlTMClientEditActivity", "lambda$initContentView$0", new Object[]{view}))) {
            this.f75927b1.f47225d.setVisibility(8);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P2(View view) {
        if (this.V1 == null) {
            this.V1 = new c();
        }
        if (!this.V1.b(d.b("com/tplink/tpm5/component/parentalcontrol/tm/view/client/ParentControlTMClientEditActivity", "lambda$initContentView$1", new Object[]{view}))) {
            X2((ClientBean) view.getTag());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q2(Integer num) {
        String str;
        if (num != null) {
            b.d();
            if (num.intValue() == 0) {
                finish();
                return;
            }
            if (-3402 == num.intValue()) {
                str = getString(R.string.parent_control_add_client_range_out);
            } else {
                str = getString(R.string.common_failed_to_save_changes, new Object[]{getString(R.string.family_care_owner_devices)});
            }
            com.tplink.apps.feature.parentalcontrols.athome.utils.d.w(str, this.Q.getRoot());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R2(Boolean bool) {
        this.f75931y1 = bool.booleanValue();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S2(ClientBean clientBean, DialogInterface dialogInterface, int i10) {
        V2(clientBean);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T2(ClientBean clientBean, DialogInterface dialogInterface, int i10) {
        Intent intent = new Intent(this, ClientDetailActivity.class);
        Bundle bundle = new Bundle();
        bundle.putSerializable("client", clientBean);
        bundle.putSerializable(com.tplink.tpm5.util.extensions.b.f79475b, clientBean.getMac());
        bundle.putBoolean(ClientDetailActivity.E3, true);
        intent.putExtras(bundle);
        startActivity(intent);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U2(List list) {
        this.f75929v1.addAll(list);
        Z2(J2(this.f75929v1));
        W2(this.f75929v1.isEmpty());
    }

    private void V2(ClientBean clientBean) {
        if (clientBean.getOwnerId().equals(this.W.getOwnerId()) && !this.f75930x1.contains(clientBean.getMac())) {
            this.f75930x1.add(clientBean.getMac());
        }
        this.f75929v1.remove(clientBean.getMac());
        Z2(J2(this.f75929v1));
        a3(J2(this.f75929v1));
        W2(this.f75929v1.isEmpty());
    }

    private void W2(boolean z10) {
        int i10 = 8;
        this.f75927b1.f47226e.setVisibility(z10 ? 8 : 0);
        TPBlankView tPBlankView = this.f75927b1.f47227f;
        if (z10) {
            i10 = 0;
        }
        tPBlankView.setVisibility(i10);
    }

    private void X2(ClientBean clientBean) {
        new x2.b(this, 2132017987).n(com.tplink.tpm5.util.extensions.b.n(clientBean, this)).B(R.string.common_remove, new d(this, clientBean)).r(R.string.smart_iot_device_info, new e(this, clientBean)).O();
    }

    private void Y2() {
        ProfileBasicInfoBean profileBasicInfoBean = new ProfileBasicInfoBean();
        profileBasicInfoBean.setSelectList(this.f75929v1);
        ParentControlTMClientListFragment p42 = ParentControlTMClientListFragment.p4(this.W, profileBasicInfoBean);
        p42.q4(new h(this));
        p42.show(B0(), ParentControlTMClientListFragment.class.getName());
    }

    private void Z2(List<ClientBean> list) {
        this.f75928i1.p(K2(list));
        this.f75928i1.s(list);
    }

    private void a3(List<ClientBean> list) {
        TextView textView;
        String string;
        if (list == null || list.isEmpty()) {
            this.f75927b1.f47225d.setVisibility(8);
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (ClientBean next : list) {
            if (this.S.T(this.W).contains(next.getName())) {
                arrayList.add(next.getName());
            }
        }
        String[] strArr = (String[]) new LinkedHashSet(arrayList).toArray(new String[0]);
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < strArr.length; i10++) {
            sb2.append(strArr[i10]);
            if (i10 != strArr.length - 1) {
                sb2.append(AppInfo.f17638o);
            }
        }
        if (strArr.length == 1) {
            textView = this.f75927b1.f47224c;
            string = getString(R.string.parental_control_same_name_device_tip, new Object[]{sb2});
        } else if (strArr.length > 0) {
            textView = this.f75927b1.f47224c;
            string = getString(R.string.parental_control_same_name_devices_tip, new Object[]{sb2});
        } else {
            this.f75927b1.f47225d.setVisibility(8);
            return;
        }
        textView.setText(string);
        this.f75927b1.f47225d.setVisibility(0);
    }

    /* access modifiers changed from: protected */
    public void o2(View view) {
        this.f75927b1 = d2.a(view);
    }

    public void onBackPressed() {
        if (!L2().isEmpty() || !this.f75930x1.isEmpty()) {
            b.n(this, (Integer) null, (CharSequence) null);
            this.S.q0(this.W.getOwnerId(), L2(), this.f75930x1);
            return;
        }
        super.onBackPressed();
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.mp_menu_add, menu);
        return super.onCreateOptionsMenu(menu);
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (itemId == R.id.common_add) {
            I2();
            return true;
        } else if (itemId != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        } else {
            onBackPressed();
            return true;
        }
    }

    /* access modifiers changed from: protected */
    public int p2() {
        return R.layout.viewstub_parent_control_client_edit;
    }

    /* access modifiers changed from: protected */
    public int r2() {
        return R.string.family_care_owner_devices;
    }

    /* access modifiers changed from: protected */
    public void t2() {
        this.Q.f47144c.f22389c.setTitleEnabled(false);
        List<String> M2 = M2(this.W.getClientBean());
        this.f75929v1 = M2;
        List<ClientBean> J2 = J2(M2);
        W2(J2.isEmpty());
        this.f75927b1.f47223b.setOnClickListener(new b(this));
        a3(J2);
        this.f75928i1 = new m();
        Z2(J2);
        this.f75927b1.f47228g.setAdapter(this.f75928i1);
        this.f75928i1.q(new c(this));
    }

    /* access modifiers changed from: protected */
    public void v2() {
        this.S.H().j(this, new f(this));
        this.S.D();
        this.S.Q().j(this, new g(this));
    }
}
