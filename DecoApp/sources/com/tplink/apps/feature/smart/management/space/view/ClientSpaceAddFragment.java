package com.tplink.apps.feature.smart.management.space.view;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import androidx.lifecycle.w0;
import androidx.recyclerview.widget.GridLayoutManager;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.apps.data.iot.client.model.space.IotInfoBean;
import com.tplink.apps.data.iot.client.model.space.SpaceBean;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.smart.management.c;
import com.tplink.apps.feature.smart.management.space.adapter.g;
import com.tplink.apps.feature.smart.management.space.bean.IotLocationBean;
import com.tplink.apps.feature.smart.management.space.viewmodel.ClientSpaceVewModel;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.snackbar.TPSnackBar;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;
import v8.c1;

@AndroidEntryPoint
public class ClientSpaceAddFragment extends p {
    private final List<SpaceBean> V1 = new ArrayList();

    /* renamed from: b2  reason: collision with root package name */
    private final List<IotLocationBean> f40729b2 = new ArrayList();

    /* renamed from: i2  reason: collision with root package name */
    private g f40730i2;
    /* access modifiers changed from: private */

    /* renamed from: v1  reason: collision with root package name */
    public c1 f40731v1;

    /* renamed from: v2  reason: collision with root package name */
    private ClientSpaceVewModel f40732v2;

    /* renamed from: w2  reason: collision with root package name */
    private b f40733w2;

    /* renamed from: x1  reason: collision with root package name */
    private IotClientBean f40734x1;

    /* renamed from: x2  reason: collision with root package name */
    private c f40735x2;

    /* renamed from: y1  reason: collision with root package name */
    private final List<SpaceBean> f40736y1 = new ArrayList();

    class a implements TextWatcher {
        a() {
        }

        public void afterTextChanged(Editable editable) {
            ClientSpaceAddFragment.this.f40731v1.f52147d.setError((CharSequence) null);
            ClientSpaceAddFragment clientSpaceAddFragment = ClientSpaceAddFragment.this;
            clientSpaceAddFragment.h2(Boolean.valueOf(clientSpaceAddFragment.X2()));
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    interface b {
        void a(String str);
    }

    /* access modifiers changed from: private */
    public void Q2() {
        SpaceBean spaceBean = new SpaceBean();
        for (IotLocationBean next : this.f40729b2) {
            if (next.isLocationSelected() && next.getLocationInfo() != null) {
                spaceBean.setAvatar(next.getLocationInfo().getAvatar());
            }
        }
        spaceBean.setName(this.f40731v1.f52147d.getText());
        IotClientBean iotClientBean = this.f40734x1;
        if (iotClientBean != null && !TextUtils.isEmpty(iotClientBean.getIot_client_id())) {
            ArrayList arrayList = new ArrayList();
            IotInfoBean iotInfoBean = new IotInfoBean();
            iotInfoBean.setIotDeviceId(this.f40734x1.getIot_client_id());
            iotInfoBean.setModule(this.f40734x1.getModule());
            iotInfoBean.setCategory(this.f40734x1.getCategory());
            arrayList.add(iotInfoBean);
            spaceBean.setIotInfoList(arrayList);
        }
        com.tplink.design.dialog.b.n(getContext(), (Integer) null, (CharSequence) null);
        this.f40732v2.o(spaceBean);
    }

    private void R2() {
        if (getArguments() != null && getArguments().containsKey("iot_device")) {
            this.f40734x1 = (IotClientBean) getArguments().getSerializable("iot_device");
        }
    }

    private void S2(List<SpaceBean> list) {
        com.tplink.design.dialog.b.d();
        this.V1.clear();
        for (SpaceBean clone : list) {
            this.V1.add(clone.clone());
        }
        for (SpaceBean next : this.f40736y1) {
            Iterator<SpaceBean> it2 = this.V1.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                SpaceBean next2 = it2.next();
                if (next2.getSpaceId().equals(next.getSpaceId())) {
                    this.V1.remove(next2);
                    break;
                }
            }
        }
        String spaceId = !this.V1.isEmpty() ? this.V1.get(0).getSpaceId() : "";
        dismiss();
        b bVar = this.f40733w2;
        if (bVar != null) {
            bVar.a(spaceId);
        }
    }

    private void T2() {
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        Boolean bool = Boolean.FALSE;
        h2(bool);
        U1(bool);
        C2(Integer.valueOf(c.h.mp_iot_location_custom_location));
        u2(Integer.valueOf(c.f.mp_svg_nav_cross));
        q2(Integer.valueOf(c.h.mp_iot_talkback_close));
        o2(Integer.valueOf(c.k.common_done));
        w2(new l(this));
        m2(new m(this));
        S1(Integer.valueOf(c.f.mp_iot_sheet_add_client_space));
    }

    private void U2(List<SpaceBean> list) {
        this.f40736y1.clear();
        for (SpaceBean clone : list) {
            this.f40736y1.add(clone.clone());
        }
    }

    private void V2() {
        R2();
        for (String str : getResources().getStringArray(c.b.iot_space_avatar)) {
            SpaceBean spaceBean = new SpaceBean();
            spaceBean.setAvatar(str);
            spaceBean.setName(str);
            spaceBean.setDefaultAvatar(true);
            this.f40729b2.add(new IotLocationBean(spaceBean, false, false));
        }
        if (!this.f40729b2.isEmpty()) {
            this.f40729b2.get(0).setLocationSelected(true);
        }
    }

    private void W2() {
        this.f40731v1.f52147d.addTextChangedListener(new a());
        g gVar = new g(this.f40729b2);
        this.f40730i2 = gVar;
        gVar.setHasStableIds(true);
        this.f40731v1.f52146c.setAdapter(this.f40730i2);
        this.f40731v1.f52146c.setLayoutManager(new GridLayoutManager(getContext(), 4));
        this.f40730i2.i(new j(this));
    }

    /* access modifiers changed from: private */
    public boolean X2() {
        String text = this.f40731v1.f52147d.getText();
        if (!TextUtils.isEmpty(text)) {
            if (text.length() <= 64) {
                return true;
            }
            this.f40731v1.f52147d.setError((CharSequence) getString(c.h.mp_iot_m6_add_iot_space_name_exceed_max_length));
        }
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y2(View view) {
        IotLocationBean iotLocationBean;
        if (this.f40735x2 == null) {
            this.f40735x2 = new sb.c();
        }
        if (!this.f40735x2.b(d.b("com/tplink/apps/feature/smart/management/space/view/ClientSpaceAddFragment", "lambda$initView$0", new Object[]{view})) && (iotLocationBean = (IotLocationBean) view.getTag()) != null) {
            b3(iotLocationBean);
        }
    }

    public static ClientSpaceAddFragment Z2(IotClientBean iotClientBean, b bVar) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("iot_device", iotClientBean);
        ClientSpaceAddFragment clientSpaceAddFragment = new ClientSpaceAddFragment();
        clientSpaceAddFragment.a3(bVar);
        clientSpaceAddFragment.setArguments(bundle);
        return clientSpaceAddFragment;
    }

    private void a3(b bVar) {
        this.f40733w2 = bVar;
    }

    private void b3(IotLocationBean iotLocationBean) {
        int indexOf = this.f40729b2.indexOf(iotLocationBean);
        for (IotLocationBean locationSelected : this.f40729b2) {
            locationSelected.setLocationSelected(false);
        }
        this.f40729b2.get(indexOf).setLocationSelected(true);
        this.f40730i2.notifyDataSetChanged();
    }

    private void c3() {
        this.f40732v2.v().j(getViewLifecycleOwner(), new k(this));
    }

    /* access modifiers changed from: private */
    public void d3(List<SpaceBean> list) {
        if (list == null) {
            com.tplink.design.dialog.b.d();
            TPSnackBar.t(getDialog(), getString(c.k.common_save_failed), W0());
            return;
        }
        S2(list);
    }

    public void L1(@NotNull View view, @Nullable Bundle bundle) {
        super.L1(view, bundle);
        this.f40731v1 = c1.a(view);
        this.f40732v2 = (ClientSpaceVewModel) new w0(this).a(ClientSpaceVewModel.class);
        W2();
        U2(this.f40732v2.r());
        c3();
    }

    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        V2();
        T2();
    }
}
