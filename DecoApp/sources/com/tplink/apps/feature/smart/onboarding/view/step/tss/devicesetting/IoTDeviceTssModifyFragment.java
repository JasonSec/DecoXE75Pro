package com.tplink.apps.feature.smart.onboarding.view.step.tss.devicesetting;

import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.w0;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.apps.data.iot.client.model.space.SpaceBean;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.smart.onboarding.adapter.n0;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingCriteria;
import com.tplink.apps.feature.smart.onboarding.bean.IotLocationBean;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep;
import com.tplink.apps.feature.smart.onboarding.view.step.quicksetup.IoTDeviceAddSpaceFragment;
import com.tplink.apps.feature.smart.onboarding.viewmodel.IoTDeviceQsViewModel;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.util.accessibility.g;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import sb.c;
import sb.d;
import y8.e2;

@AndroidEntryPoint
public class IoTDeviceTssModifyFragment extends a<e2> {
    private final List<IotLocationBean> E3 = new ArrayList();
    private c E4;
    private final List<IotLocationBean> M3 = new ArrayList();
    /* access modifiers changed from: private */
    public IotClientBean O2;
    private n0 V2;

    /* renamed from: w3  reason: collision with root package name */
    private n0 f41631w3;
    /* access modifiers changed from: private */

    /* renamed from: x2  reason: collision with root package name */
    public IoTDeviceQsViewModel f41632x2;

    /* renamed from: y2  reason: collision with root package name */
    private b f41633y2;

    class a implements TextWatcher {
        a() {
        }

        public void afterTextChanged(Editable editable) {
            int s10 = IoTDeviceTssModifyFragment.this.f41632x2.s(IoTDeviceTssModifyFragment.this.O2);
            if (editable.toString().length() > s10) {
                ((e2) IoTDeviceTssModifyFragment.this.Y).f52844c.setError((CharSequence) IoTDeviceTssModifyFragment.this.getString(c.k.please_enter_from_to_characters, 1, Integer.valueOf(s10)));
                IoTDeviceTssModifyFragment.this.h2(Boolean.FALSE);
                return;
            }
            ((e2) IoTDeviceTssModifyFragment.this.Y).f52844c.setError((CharSequence) null);
            IoTDeviceTssModifyFragment.this.h2(Boolean.valueOf(!TextUtils.isEmpty(editable.toString())));
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    interface b {
        void a(IotClientBean iotClientBean);
    }

    private void J3() {
        if (this.f41632x2.D()) {
            IoTDeviceAddSpaceFragment.Z2(new g(this)).show(getChildFragmentManager(), IoTDeviceAddSpaceFragment.class.getSimpleName());
        } else {
            U3();
        }
    }

    private void K3() {
        if (getArguments() != null) {
            this.O2 = (IotClientBean) getArguments().getSerializable("iot_device");
        }
        if (this.O2 == null) {
            this.O2 = new IotClientBean();
        }
    }

    private void L3() {
        g.g(((e2) this.Y).f52850i).m(true);
        ((e2) this.Y).f52844c.setText(this.O2.getName());
        ((e2) this.Y).f52844c.addTextChangedListener(new a());
        if (TextUtils.isEmpty(this.O2.getSpace_id())) {
            this.O2.setSpace_id("0");
        }
        n0 n0Var = new n0(requireContext(), this.E3);
        this.V2 = n0Var;
        n0Var.setHasStableIds(true);
        this.V2.k(new b(this));
        ((e2) this.Y).f52848g.setAdapter(this.V2);
        n0 n0Var2 = new n0(requireContext(), this.M3);
        this.f41631w3 = n0Var2;
        n0Var2.setHasStableIds(true);
        this.f41631w3.k(new c(this));
        ((e2) this.Y).f52846e.setAdapter(this.f41631w3);
        if (((e2) this.Y).f52844c.getEditText() != null) {
            ((e2) this.Y).f52844c.getEditText().setImeOptions(6);
            ((e2) this.Y).f52844c.getEditText().requestFocus();
            com.tplink.apps.extensions.inputmethod.a.g(getActivity(), getDialog(), ((e2) this.Y).f52844c.getEditText());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M3(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.O2.setSpace_id(str);
            V3(this.f41632x2.u());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N3(TPModalBottomSheet tPModalBottomSheet) {
        if (this.f41633y2 != null) {
            this.O2.setName(((e2) this.Y).f52844c.getText());
            this.f41633y2.a(this.O2);
        }
        tPModalBottomSheet.dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O3(View view) {
        if (this.E4 == null) {
            this.E4 = new sb.c();
        }
        if (!this.E4.b(d.b("com/tplink/apps/feature/smart/onboarding/view/step/tss/devicesetting/IoTDeviceTssModifyFragment", "lambda$initView$1", new Object[]{view}))) {
            IotLocationBean iotLocationBean = (IotLocationBean) view.getTag();
            if (iotLocationBean != null) {
                T3(iotLocationBean);
            }
            h2(Boolean.valueOf(!TextUtils.isEmpty(((e2) this.Y).f52844c.getText())));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P3(View view) {
        if (this.E4 == null) {
            this.E4 = new sb.c();
        }
        if (!this.E4.b(d.b("com/tplink/apps/feature/smart/onboarding/view/step/tss/devicesetting/IoTDeviceTssModifyFragment", "lambda$initView$2", new Object[]{view}))) {
            IotLocationBean iotLocationBean = (IotLocationBean) view.getTag();
            if (iotLocationBean != null) {
                if (iotLocationBean.isAddLocation()) {
                    J3();
                } else {
                    T3(iotLocationBean);
                }
            }
            h2(Boolean.valueOf(!TextUtils.isEmpty(((e2) this.Y).f52844c.getText())));
        }
    }

    @NonNull
    public static IoTDeviceTssModifyFragment R3(IotClientBean iotClientBean, com.tplink.apps.design.view.flow.c<IoTOnboardingCriteria, OnboardingStep> cVar) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("iot_device", iotClientBean);
        com.tplink.apps.design.view.flow.content.b.g(bundle, cVar);
        IoTDeviceTssModifyFragment ioTDeviceTssModifyFragment = new IoTDeviceTssModifyFragment();
        ioTDeviceTssModifyFragment.setArguments(bundle);
        return ioTDeviceTssModifyFragment;
    }

    private void T3(IotLocationBean iotLocationBean) {
        if (iotLocationBean != null && iotLocationBean.getLocationInfo() != null) {
            this.O2.setSpace_id(iotLocationBean.getLocationInfo().getSpaceId());
            for (IotLocationBean next : this.E3) {
                next.setLocationSelected(false);
                if (this.O2.getSpace_id().equals(next.getLocationInfo().getSpaceId())) {
                    next.setLocationSelected(true);
                }
            }
            this.V2.notifyDataSetChanged();
            for (IotLocationBean next2 : this.M3) {
                next2.setLocationSelected(false);
                if (!next2.isAddLocation() && this.O2.getSpace_id().equals(next2.getLocationInfo().getSpaceId())) {
                    next2.setLocationSelected(true);
                }
            }
            this.f41631w3.notifyDataSetChanged();
        }
    }

    private void U3() {
        new x2.b(requireContext()).d(false).n(getString(c.i.mp_iot_m6_add_iot_space_max_size_warning, String.valueOf(this.f41632x2.v()))).B(c.k.common_remove, (DialogInterface.OnClickListener) null).r(c.k.common_cancel, (DialogInterface.OnClickListener) null).O();
    }

    /* access modifiers changed from: private */
    public void V3(List<SpaceBean> list) {
        this.E3.clear();
        this.M3.clear();
        Collections.sort(list, new d());
        boolean z10 = false;
        for (SpaceBean next : list) {
            IotLocationBean iotLocationBean = new IotLocationBean(next, false, false);
            if (!TextUtils.isEmpty(this.O2.getSpace_id()) && this.O2.getSpace_id().equals(next.getSpaceId())) {
                iotLocationBean.setLocationSelected(true);
                z10 = true;
            }
            (next.isDefaultAvatar() ? this.E3 : this.M3).add(iotLocationBean);
        }
        if (!z10 && !this.E3.isEmpty()) {
            this.E3.get(0).setLocationSelected(true);
            if (this.E3.get(0).getLocationInfo() != null) {
                this.O2.setSpace_id(this.E3.get(0).getLocationInfo().getSpaceId());
            }
        }
        this.M3.add(new IotLocationBean((SpaceBean) null, false, true));
        n0 n0Var = this.V2;
        if (n0Var != null) {
            n0Var.notifyDataSetChanged();
        }
        n0 n0Var2 = this.f41631w3;
        if (n0Var2 != null) {
            n0Var2.notifyDataSetChanged();
        }
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: I3 */
    public e2 G2(@NonNull View view, @Nullable Bundle bundle) {
        return e2.a(view);
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        Boolean bool = Boolean.FALSE;
        U1(bool);
        u2(Integer.valueOf(c.f.mp_svg_nav_cross));
        q2(Integer.valueOf(c.i.mp_iot_talkback_close));
        h2(bool);
        o2(Integer.valueOf(c.k.common_done));
        V1(new f(this));
        S1(Integer.valueOf(c.f.mp_iot_sheet_iot_device_tss_modify));
    }

    public void S3(b bVar) {
        this.f41633y2 = bVar;
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.f41632x2 = (IoTDeviceQsViewModel) new w0(getActivity() == null ? this : getActivity()).a(IoTDeviceQsViewModel.class);
        K3();
        L3();
        this.f41632x2.r().j(getViewLifecycleOwner(), new e(this));
    }
}
