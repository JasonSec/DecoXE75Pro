package com.tplink.tpm5.component.network.client.view;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.tplink.design.searchview.internal.TPMaterialSearchView;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.network.client.adapter.c0;
import com.tplink.tpm5.component.network.client.adapter.j0;
import com.tplink.tpm5.component.network.client.bean.ClientFingBean;
import com.tplink.tpm5.component.network.client.bean.ClientFingTypeBean;
import com.tplink.tpm5.component.network.client.bean.ClientFingTypeCategoryBean;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.component.network.client.repository.bo.FingClientTypeGroup;
import com.tplink.tpm5.component.network.client.viewmodel.h4;
import gk.n1;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.jetbrains.annotations.Nullable;

public class ClientTypeSettingActivity extends BaseActivity {

    /* renamed from: x1  reason: collision with root package name */
    private static final String[] f72634x1 = {"phone", "pc", "laptop", "tablet", "entertainment", "printer", "iot_device", "other"};
    private final List<ClientFingTypeCategoryBean> Q = new ArrayList();
    private final List<ClientFingTypeCategoryBean> S = new ArrayList();
    /* access modifiers changed from: private */
    public String W = null;
    /* access modifiers changed from: private */
    public int X = 3;
    private ClientBean Y;
    /* access modifiers changed from: private */
    public c0 Z;
    /* access modifiers changed from: private */

    /* renamed from: b1  reason: collision with root package name */
    public j0 f72635b1;

    /* renamed from: i1  reason: collision with root package name */
    private h4 f72636i1;
    /* access modifiers changed from: private */

    /* renamed from: v1  reason: collision with root package name */
    public n1 f72637v1;

    class a implements c0.d {
        a() {
        }

        public void a(int i10) {
            ClientTypeSettingActivity.this.f72637v1.f83833b.smoothScrollToPosition(i10 + ClientTypeSettingActivity.this.X + 1);
        }

        public void b(int i10) {
            ClientTypeSettingActivity.this.f72637v1.f83833b.smoothScrollToPosition(i10);
            ClientTypeSettingActivity.this.Z.notifyItemChanged(i10);
        }
    }

    class b implements TPMaterialSearchView.g {
        b() {
        }

        public void a() {
            String s10 = ClientTypeSettingActivity.this.f72635b1.s();
            if (s10 != null && !s10.equals(ClientTypeSettingActivity.this.Z.k())) {
                ClientTypeSettingActivity.this.Z.t(s10);
            }
            String unused = ClientTypeSettingActivity.this.W = null;
            ClientTypeSettingActivity.this.f72635b1.A((String) null);
            ClientTypeSettingActivity.this.f72637v1.f83834c.setSuggestionLayoutManager(new StaggeredGridLayoutManager(ClientTypeSettingActivity.this.X, 1));
        }

        public void b() {
            ClientTypeSettingActivity.this.f72635b1.A(ClientTypeSettingActivity.this.Z.k());
        }
    }

    class c implements TPMaterialSearchView.f {
        c() {
        }

        public boolean onQueryTextChange(String str) {
            return false;
        }

        public boolean onQueryTextSubmit(String str) {
            ClientTypeSettingActivity.this.v2(str);
            return true;
        }
    }

    private void A2() {
        ClientBean clientBean = this.Y;
        String clientType = clientBean != null ? clientBean.getClientType() : null;
        ClientBean clientBean2 = this.Y;
        String S2 = (clientBean2 == null || TextUtils.isEmpty(clientBean2.getCustomClientType())) ? com.tplink.tpm5.util.extensions.b.S(clientType) : this.Y.getCustomClientType();
        this.f72637v1.f83833b.setLayoutManager(new StaggeredGridLayoutManager(this.X, 1));
        c0 c0Var = new c0(this, this.Q, S2, this.f72636i1.t());
        this.Z = c0Var;
        c0Var.v(new a());
        this.f72637v1.f83833b.setAdapter(this.Z);
        this.f72637v1.f83833b.setItemAnimator((RecyclerView.ItemAnimator) null);
        this.Z.s();
    }

    private void B2() {
        this.f72635b1 = new j0(this.Q, this);
        this.f72637v1.f83834c.setManager(B0());
        StaggeredGridLayoutManager staggeredGridLayoutManager = new StaggeredGridLayoutManager(this.X, 1);
        this.f72637v1.f83834c.setSuggestionBackground((Drawable) null);
        this.f72637v1.f83834c.setSuggestionLayoutManager(staggeredGridLayoutManager);
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.tpds_all_dp_16);
        this.f72637v1.f83834c.setSuggestionLayoutMargin(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
        this.f72637v1.f83834c.setSuggestionAnimatorEnable(Boolean.FALSE);
        this.f72637v1.f83834c.setSearchViewAdapter(this.f72635b1);
        this.f72637v1.f83834c.setSearchViewListener(new b());
        this.f72637v1.f83834c.setTextChangeListener(new k7(this));
        this.f72637v1.f83834c.setOnQueryTextListener(new c());
    }

    private void C2() {
        if (this.f72636i1.t()) {
            this.f72637v1.f83834c.setVisibility(0);
            B2();
        } else {
            this.f72637v1.f83834c.setVisibility(8);
        }
        A2();
    }

    private void D2() {
        ClientBean clientBean = new ClientBean();
        clientBean.setEnablePriority(this.Y.isEnablePriority());
        clientBean.setMac(this.Y.getMac());
        clientBean.setRemainTime(this.Y.getRemainTime());
        clientBean.setName(this.Y.getName());
        clientBean.setSpaceId(this.Y.getSpaceId());
        if (this.f72636i1.t()) {
            clientBean.setCustomClientType(this.Y.getCustomClientType());
            clientBean.setHasSetClientType(Boolean.TRUE);
        } else {
            clientBean.setClientType(this.Y.getClientType());
            clientBean.setUserSetNameType(true);
        }
        this.f72636i1.H(clientBean, this.Y.getInterfaceType(), true);
    }

    private void u2() {
        if (this.Y == null) {
            finish();
            return;
        }
        String k10 = this.Z.k();
        String clientType = this.Y.getClientType();
        if (!Objects.equals(k10, TextUtils.isEmpty(this.Y.getCustomClientType()) ? com.tplink.tpm5.util.extensions.b.S(clientType) : this.Y.getCustomClientType())) {
            if (this.f72636i1.t()) {
                this.Y.setCustomClientType(k10);
                this.Y.setHasSetClientType(Boolean.TRUE);
                D2();
                clientType = k10;
            } else {
                clientType = com.tplink.tpm5.util.extensions.b.R(k10);
                this.Y.setClientType(clientType);
                this.Y.setUserSetNameType(true);
                D2();
            }
        }
        Intent intent = getIntent();
        intent.putExtra("device_type", clientType);
        setResult(-1, intent);
        sk.c.k().v("CategoryButtonClicks", a.C0470a.R0, k10);
        finish();
    }

    /* access modifiers changed from: private */
    public void v2(String str) {
        if (!Objects.equals(this.W, str)) {
            this.W = str;
            this.S.clear();
            if (TextUtils.isEmpty(str)) {
                for (ClientFingTypeCategoryBean a10 : this.Q) {
                    ClientFingTypeCategoryBean a11 = a10.a();
                    a11.m(Boolean.FALSE);
                    this.S.add(a11);
                }
            } else {
                ArrayList arrayList = new ArrayList();
                for (ClientFingTypeCategoryBean next : this.Q) {
                    if (next.i()) {
                        for (ClientFingTypeCategoryBean next2 : next.d()) {
                            if (!next.h() && next2.c() != null && getString(com.tplink.tpm5.util.extensions.b.s(next2.c().getTypeName())).toLowerCase().contains(str.toLowerCase())) {
                                arrayList.add(next2.a().c());
                            }
                        }
                    }
                }
                if (!arrayList.isEmpty()) {
                    this.S.addAll(w2(arrayList));
                }
            }
            this.f72635b1.B(this.S, true);
        }
    }

    private List<ClientFingTypeCategoryBean> w2(List<ClientFingTypeBean> list) {
        ClientFingTypeCategoryBean clientFingTypeCategoryBean;
        int i10;
        ClientFingTypeCategoryBean clientFingTypeCategoryBean2;
        int i11;
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        for (int i12 = 0; i12 < size; i12++) {
            arrayList.add(new ClientFingTypeCategoryBean(list.get(i12)));
        }
        int i13 = this.X;
        int i14 = size % i13;
        if (i14 != 0) {
            int i15 = i13 - i14;
            for (int i16 = 0; i16 < i15; i16++) {
                arrayList.add(new ClientFingTypeCategoryBean(true));
            }
        }
        int size2 = arrayList.size();
        if (size2 / this.X <= 1) {
            for (int i17 = 0; i17 < size2; i17++) {
                if (i17 == 0) {
                    clientFingTypeCategoryBean2 = (ClientFingTypeCategoryBean) arrayList.get(i17);
                    i11 = 5;
                } else if (i17 == size2 - 1) {
                    clientFingTypeCategoryBean2 = (ClientFingTypeCategoryBean) arrayList.get(i17);
                    i11 = 6;
                } else {
                    ((ClientFingTypeCategoryBean) arrayList.get(i17)).p(0);
                }
                clientFingTypeCategoryBean2.p(i11);
            }
        } else {
            for (int i18 = 0; i18 < size2; i18++) {
                if (i18 == 0) {
                    ((ClientFingTypeCategoryBean) arrayList.get(i18)).p(1);
                } else {
                    int i19 = this.X;
                    if (i18 == i19 - 1) {
                        clientFingTypeCategoryBean = (ClientFingTypeCategoryBean) arrayList.get(i18);
                        i10 = 2;
                    } else if (i18 == size2 - i19) {
                        clientFingTypeCategoryBean = (ClientFingTypeCategoryBean) arrayList.get(i18);
                        i10 = 3;
                    } else if (i18 == size2 - 1) {
                        clientFingTypeCategoryBean = (ClientFingTypeCategoryBean) arrayList.get(i18);
                        i10 = 4;
                    } else {
                        ((ClientFingTypeCategoryBean) arrayList.get(i18)).p(0);
                    }
                    clientFingTypeCategoryBean.p(i10);
                }
            }
        }
        return arrayList;
    }

    private List<ClientFingTypeCategoryBean> x2(ClientFingBean clientFingBean) {
        ArrayList arrayList = new ArrayList();
        if (!(clientFingBean == null || clientFingBean.getFingTypeMap() == null)) {
            for (Map.Entry next : clientFingBean.getFingTypeMap().entrySet()) {
                ClientFingTypeCategoryBean clientFingTypeCategoryBean = new ClientFingTypeCategoryBean();
                List<ClientFingTypeCategoryBean> w22 = w2((List) next.getValue());
                clientFingTypeCategoryBean.o(true);
                clientFingTypeCategoryBean.n((String) next.getKey());
                clientFingTypeCategoryBean.l(w22);
                clientFingTypeCategoryBean.m(Boolean.valueOf(FingClientTypeGroup.FING_GROUP_MORE.equals(next.getKey())));
                arrayList.add(clientFingTypeCategoryBean);
            }
        }
        return arrayList;
    }

    private void z2() {
        List<ClientFingTypeCategoryBean> list;
        List<ClientFingTypeCategoryBean> w22;
        this.Q.clear();
        if (this.f72636i1.t()) {
            list = this.Q;
            w22 = x2((ClientFingBean) kk.a.a(this, "mesh/client/extend_client_type.json", ClientFingBean.class));
        } else {
            ArrayList arrayList = new ArrayList();
            int i10 = 0;
            while (true) {
                String[] strArr = f72634x1;
                if (i10 >= strArr.length) {
                    break;
                }
                ClientFingTypeBean clientFingTypeBean = new ClientFingTypeBean();
                clientFingTypeBean.setTypeId(i10);
                clientFingTypeBean.setTypeName(com.tplink.tpm5.util.extensions.b.S(strArr[i10]));
                arrayList.add(clientFingTypeBean);
                i10++;
            }
            list = this.Q;
            w22 = w2(arrayList);
        }
        list.addAll(w22);
    }

    /* access modifiers changed from: protected */
    public String B1() {
        return a.d.S;
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        this.f72636i1 = (h4) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(h4.class);
        this.X = g.E(this) ? 2 : 3;
        z2();
        C2();
    }

    public void onBackPressed() {
        u2();
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        u2();
        return true;
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        n1 c10 = n1.c(getLayoutInflater());
        this.f72637v1 = c10;
        setContentView((View) c10.getRoot());
        l2(R.string.device_clients_type_title);
        y2();
    }

    public void y2() {
        Bundle extras;
        if (getIntent() != null && (extras = getIntent().getExtras()) != null) {
            this.Y = (ClientBean) extras.getSerializable("client");
        }
    }
}
