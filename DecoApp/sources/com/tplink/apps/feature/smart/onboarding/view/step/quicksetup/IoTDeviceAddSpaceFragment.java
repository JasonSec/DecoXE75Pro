package com.tplink.apps.feature.smart.onboarding.view.step.quicksetup;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import androidx.lifecycle.w0;
import androidx.recyclerview.widget.GridLayoutManager;
import com.tplink.apps.data.iot.client.model.space.SpaceBean;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.smart.onboarding.adapter.f;
import com.tplink.apps.feature.smart.onboarding.bean.IotLocationBean;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.apps.feature.smart.onboarding.viewmodel.ClientSpaceVewModel;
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
import y8.c2;

@AndroidEntryPoint
public class IoTDeviceAddSpaceFragment extends a {
    private final List<IotLocationBean> V1 = new ArrayList();

    /* renamed from: b2  reason: collision with root package name */
    private f f41459b2;

    /* renamed from: i2  reason: collision with root package name */
    private ClientSpaceVewModel f41460i2;
    /* access modifiers changed from: private */

    /* renamed from: v1  reason: collision with root package name */
    public c2 f41461v1;

    /* renamed from: v2  reason: collision with root package name */
    private b f41462v2;

    /* renamed from: w2  reason: collision with root package name */
    private c f41463w2;

    /* renamed from: x1  reason: collision with root package name */
    private final List<SpaceBean> f41464x1 = new ArrayList();

    /* renamed from: y1  reason: collision with root package name */
    private final List<SpaceBean> f41465y1 = new ArrayList();

    class a implements TextWatcher {
        a() {
        }

        public void afterTextChanged(Editable editable) {
            IoTDeviceAddSpaceFragment.this.f41461v1.f52776d.setError((CharSequence) null);
            IoTDeviceAddSpaceFragment ioTDeviceAddSpaceFragment = IoTDeviceAddSpaceFragment.this;
            ioTDeviceAddSpaceFragment.h2(Boolean.valueOf(ioTDeviceAddSpaceFragment.W2()));
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    public interface b {
        void a(String str);
    }

    private void Q2() {
        SpaceBean spaceBean = new SpaceBean();
        for (IotLocationBean next : this.V1) {
            if (next.isLocationSelected() && next.getLocationInfo() != null) {
                spaceBean.setAvatar(next.getLocationInfo().getAvatar());
            }
        }
        spaceBean.setName(this.f41461v1.f52776d.getText());
        com.tplink.libtputility.platform.a.m(requireActivity());
        com.tplink.design.dialog.b.n(requireContext(), (Integer) null, (CharSequence) null);
        this.f41460i2.o(spaceBean);
    }

    private void R2(List<SpaceBean> list) {
        com.tplink.design.dialog.b.d();
        this.f41465y1.clear();
        for (SpaceBean clone : list) {
            this.f41465y1.add(clone.clone());
        }
        for (SpaceBean next : this.f41464x1) {
            Iterator<SpaceBean> it2 = this.f41465y1.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                SpaceBean next2 = it2.next();
                if (next2.getSpaceId().equals(next.getSpaceId())) {
                    this.f41465y1.remove(next2);
                    break;
                }
            }
        }
        String spaceId = !this.f41465y1.isEmpty() ? this.f41465y1.get(0).getSpaceId() : "";
        dismiss();
        b bVar = this.f41462v2;
        if (bVar != null) {
            bVar.a(spaceId);
        }
    }

    private void S2() {
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        Boolean bool = Boolean.FALSE;
        h2(bool);
        U1(bool);
        C2(Integer.valueOf(c.i.mp_iot_location_custom_location));
        u2(Integer.valueOf(c.f.mp_svg_nav_cross));
        q2(Integer.valueOf(c.i.mp_iot_talkback_close));
        o2(Integer.valueOf(c.k.common_add));
        V1(new b(this));
        S1(Integer.valueOf(c.f.mp_iot_sheet_add_client_space));
    }

    private void T2(List<SpaceBean> list) {
        this.f41464x1.clear();
        for (SpaceBean clone : list) {
            this.f41464x1.add(clone.clone());
        }
    }

    private void U2() {
        for (String str : getResources().getStringArray(c.a.iot_space_avatar)) {
            SpaceBean spaceBean = new SpaceBean();
            spaceBean.setAvatar(str);
            spaceBean.setName(str);
            spaceBean.setDefaultAvatar(true);
            this.V1.add(new IotLocationBean(spaceBean, false, false));
        }
        if (!this.V1.isEmpty()) {
            this.V1.get(0).setLocationSelected(true);
        }
    }

    private void V2() {
        this.f41461v1.f52776d.addTextChangedListener(new a());
        f fVar = new f(this.V1);
        this.f41459b2 = fVar;
        fVar.setHasStableIds(true);
        this.f41461v1.f52775c.setAdapter(this.f41459b2);
        this.f41461v1.f52775c.setLayoutManager(new GridLayoutManager(getContext(), 4));
        this.f41459b2.i(new d(this));
    }

    /* access modifiers changed from: private */
    public boolean W2() {
        String text = this.f41461v1.f52776d.getText();
        if (!TextUtils.isEmpty(text)) {
            if (text.length() <= 64) {
                return true;
            }
            this.f41461v1.f52776d.setError((CharSequence) getString(c.i.mp_iot_m6_add_iot_space_name_exceed_max_length));
        }
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X2(TPModalBottomSheet tPModalBottomSheet) {
        Q2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y2(View view) {
        IotLocationBean iotLocationBean;
        if (this.f41463w2 == null) {
            this.f41463w2 = new sb.c();
        }
        if (!this.f41463w2.b(d.b("com/tplink/apps/feature/smart/onboarding/view/step/quicksetup/IoTDeviceAddSpaceFragment", "lambda$initView$1", new Object[]{view})) && (iotLocationBean = (IotLocationBean) view.getTag()) != null) {
            b3(iotLocationBean);
        }
    }

    public static IoTDeviceAddSpaceFragment Z2(b bVar) {
        IoTDeviceAddSpaceFragment ioTDeviceAddSpaceFragment = new IoTDeviceAddSpaceFragment();
        ioTDeviceAddSpaceFragment.a3(bVar);
        return ioTDeviceAddSpaceFragment;
    }

    private void a3(b bVar) {
        this.f41462v2 = bVar;
    }

    private void b3(IotLocationBean iotLocationBean) {
        int indexOf = this.V1.indexOf(iotLocationBean);
        for (IotLocationBean locationSelected : this.V1) {
            locationSelected.setLocationSelected(false);
        }
        this.V1.get(indexOf).setLocationSelected(true);
        this.f41459b2.notifyDataSetChanged();
    }

    private void c3() {
        this.f41460i2.v().j(getViewLifecycleOwner(), new c(this));
    }

    /* access modifiers changed from: private */
    public void d3(List<SpaceBean> list) {
        if (list == null) {
            com.tplink.design.dialog.b.d();
            TPSnackBar.t(getDialog(), getString(c.k.common_save_failed), W0());
            return;
        }
        R2(list);
    }

    public void L1(@NotNull View view, @Nullable Bundle bundle) {
        super.L1(view, bundle);
        this.f41461v1 = c2.a(view);
        this.f41460i2 = (ClientSpaceVewModel) new w0(this).a(ClientSpaceVewModel.class);
        V2();
        T2(this.f41460i2.r());
        c3();
    }

    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        U2();
        S2();
    }
}
