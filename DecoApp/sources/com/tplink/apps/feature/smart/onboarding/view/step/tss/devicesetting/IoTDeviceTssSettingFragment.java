package com.tplink.apps.feature.smart.onboarding.view.step.tss.devicesetting;

import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.apps.data.iot.client.model.space.SpaceBean;
import com.tplink.apps.design.c;
import com.tplink.apps.design.view.flow.template.e;
import com.tplink.apps.feature.smart.onboarding.adapter.f0;
import com.tplink.apps.feature.smart.onboarding.adapter.n0;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingCriteria;
import com.tplink.apps.feature.smart.onboarding.bean.IotLocationBean;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep;
import com.tplink.apps.feature.smart.onboarding.view.step.IoTBaseFragment;
import com.tplink.apps.feature.smart.onboarding.view.step.quicksetup.IoTDeviceAddSpaceFragment;
import com.tplink.apps.feature.smart.onboarding.view.step.quicksetup.IoTDeviceQsSettingFragment;
import com.tplink.apps.feature.smart.onboarding.viewmodel.IoTDeviceQsViewModel;
import com.tplink.design.snackbar.TPSnackBar;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import sb.c;
import sb.d;
import y8.f0;

public class IoTDeviceTssSettingFragment extends IoTBaseFragment<f0, IoTDeviceQsViewModel> {

    /* renamed from: n  reason: collision with root package name */
    private String f41635n;
    /* access modifiers changed from: private */

    /* renamed from: o  reason: collision with root package name */
    public IotClientBean f41636o;

    /* renamed from: p  reason: collision with root package name */
    private n0 f41637p;

    /* renamed from: q  reason: collision with root package name */
    private n0 f41638q;

    /* renamed from: r  reason: collision with root package name */
    private final List<IotLocationBean> f41639r = new ArrayList();

    /* renamed from: s  reason: collision with root package name */
    private final List<IotLocationBean> f41640s = new ArrayList();
    /* access modifiers changed from: private */

    /* renamed from: t  reason: collision with root package name */
    public com.tplink.apps.feature.smart.onboarding.adapter.f0 f41641t;

    /* renamed from: u  reason: collision with root package name */
    private final List<SpaceBean> f41642u = new ArrayList();

    /* renamed from: v  reason: collision with root package name */
    private c f41643v;

    class a implements TextWatcher {
        a() {
        }

        public void afterTextChanged(Editable editable) {
            int s10 = ((IoTDeviceQsViewModel) IoTDeviceTssSettingFragment.this.f41092j).s(IoTDeviceTssSettingFragment.this.f41636o);
            if (editable.toString().length() > s10) {
                ((f0) IoTDeviceTssSettingFragment.this.f28066b).f52861d.setError((CharSequence) IoTDeviceTssSettingFragment.this.getString(c.k.please_enter_from_to_characters, 1, Integer.valueOf(s10)));
                ((f0) IoTDeviceTssSettingFragment.this.f28066b).f52869l.setEnabled(false);
                return;
            }
            ((f0) IoTDeviceTssSettingFragment.this.f28066b).f52861d.setError((CharSequence) null);
            ((f0) IoTDeviceTssSettingFragment.this.f28066b).f52869l.setEnabled(!TextUtils.isEmpty(editable.toString()));
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    class b implements f0.a {
        b() {
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void d(IotClientBean iotClientBean) {
            ((IoTDeviceQsViewModel) IoTDeviceTssSettingFragment.this.f41092j).P(iotClientBean);
            IoTDeviceTssSettingFragment.this.f41641t.q(new ArrayList(((IoTDeviceQsViewModel) IoTDeviceTssSettingFragment.this.f41092j).q()));
        }

        public void a(View view) {
            IoTDeviceTssModifyFragment R3 = IoTDeviceTssModifyFragment.R3((IotClientBean) view.getTag(), IoTDeviceTssSettingFragment.this.f41094l);
            R3.S3(new s(this));
            R3.show(IoTDeviceTssSettingFragment.this.getChildFragmentManager(), IoTDeviceTssModifyFragment.class.getSimpleName());
        }

        public void b(View view) {
            IotClientBean iotClientBean = (IotClientBean) view.getTag();
            if (iotClientBean != null) {
                ((IoTDeviceQsViewModel) IoTDeviceTssSettingFragment.this.f41092j).B(iotClientBean);
            }
        }
    }

    private void S1() {
        if (((IoTDeviceQsViewModel) this.f41092j).D()) {
            IoTDeviceAddSpaceFragment.Z2(new m(this)).show(getChildFragmentManager(), IoTDeviceAddSpaceFragment.class.getSimpleName());
        } else {
            i2();
        }
    }

    private void T1() {
        ArrayList arrayList;
        if (((IoTDeviceQsViewModel) this.f41092j).q().size() <= 1) {
            this.f41636o.setName(((y8.f0) this.f28066b).f52861d.getText());
            this.f41636o.setSpace_id(this.f41635n);
            arrayList = new ArrayList();
            arrayList.add(this.f41636o);
        } else {
            arrayList = ((IoTDeviceQsViewModel) this.f41092j).w().isEmpty() ? new ArrayList(((IoTDeviceQsViewModel) this.f41092j).q()) : new ArrayList(((IoTDeviceQsViewModel) this.f41092j).w());
        }
        if (this.f41095m != null) {
            this.f41095m.g(IoTDeviceQsSettingFragment.A1(arrayList, true), IoTDeviceQsSettingFragment.class.getSimpleName());
        }
    }

    private void U1() {
        TPSnackBar.a aVar = new TPSnackBar.a(((y8.f0) this.f28066b).getRoot(), getString(c.i.mp_iot_network_unstable_tip));
        aVar.U(true);
        aVar.a().q();
        ((y8.f0) this.f28066b).f52869l.setVisibility(8);
        ((y8.f0) this.f28066b).f52868k.setVisibility(0);
        ((y8.f0) this.f28066b).f52868k.setText(c.i.mp_iot_common_retry);
        ((y8.f0) this.f28066b).f52868k.setOnClickListener(new i(this));
        ((y8.f0) this.f28066b).f52862e.setVisibility(0);
    }

    private void V1() {
        ((y8.f0) this.f28066b).f52859b.setVisibility(0);
        ((y8.f0) this.f28066b).f52860c.setVisibility(8);
        ((y8.f0) this.f28066b).f52867j.setVisibility(8);
        ((y8.f0) this.f28066b).f52865h.setVisibility(8);
        com.tplink.apps.feature.smart.onboarding.adapter.f0 f0Var = new com.tplink.apps.feature.smart.onboarding.adapter.f0(new ArrayList(((IoTDeviceQsViewModel) this.f41092j).q()), this.f41642u);
        this.f41641t = f0Var;
        f0Var.setHasStableIds(true);
        this.f41641t.p(new b());
        ((y8.f0) this.f28066b).f52864g.setAdapter(this.f41641t);
        ((y8.f0) this.f28066b).f52869l.setVisibility(8);
        ((y8.f0) this.f28066b).f52868k.setVisibility(0);
        ((y8.f0) this.f28066b).f52868k.setOnClickListener(new o(this));
    }

    private void W1() {
        IotClientBean iotClientBean = ((IoTDeviceQsViewModel) this.f41092j).q().get(0);
        this.f41636o = iotClientBean;
        ((y8.f0) this.f28066b).f52861d.setText(TextUtils.isEmpty(iotClientBean.getName()) ? com.tplink.apps.feature.smart.onboarding.view.utils.a.k(this.f41636o) : this.f41636o.getName());
        ((y8.f0) this.f28066b).f52861d.addTextChangedListener(new a());
        String space_id = this.f41636o.getSpace_id();
        this.f41635n = space_id;
        if (TextUtils.isEmpty(space_id)) {
            this.f41635n = "0";
        }
        n0 n0Var = new n0(requireContext(), this.f41639r);
        this.f41637p = n0Var;
        n0Var.k(new j(this));
        ((y8.f0) this.f28066b).f52866i.setAdapter(this.f41637p);
        n0 n0Var2 = new n0(requireContext(), this.f41640s);
        this.f41638q = n0Var2;
        n0Var2.k(new k(this));
        ((y8.f0) this.f28066b).f52864g.setAdapter(this.f41638q);
        ((y8.f0) this.f28066b).f52869l.setOnClickListener(new l(this));
        if (((y8.f0) this.f28066b).f52861d.getEditText() != null) {
            ((y8.f0) this.f28066b).f52861d.getEditText().setImeOptions(6);
            ((y8.f0) this.f28066b).f52861d.getEditText().requestFocus();
            com.tplink.apps.extensions.inputmethod.a.h(getActivity());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X1(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f41635n = str;
            j2(((IoTDeviceQsViewModel) this.f41092j).u());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y1(View view) {
        if (this.f41643v == null) {
            this.f41643v = new sb.c();
        }
        if (!this.f41643v.b(d.b("com/tplink/apps/feature/smart/onboarding/view/step/tss/devicesetting/IoTDeviceTssSettingFragment", "lambda$handleTssQuickSetupFailed$8", new Object[]{view}))) {
            T1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z1(View view) {
        if (this.f41643v == null) {
            this.f41643v = new sb.c();
        }
        if (!this.f41643v.b(d.b("com/tplink/apps/feature/smart/onboarding/view/step/tss/devicesetting/IoTDeviceTssSettingFragment", "lambda$initMultiView$7", new Object[]{view}))) {
            T1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a2(View view) {
        IotLocationBean iotLocationBean;
        if (this.f41643v == null) {
            this.f41643v = new sb.c();
        }
        if (!this.f41643v.b(d.b("com/tplink/apps/feature/smart/onboarding/view/step/tss/devicesetting/IoTDeviceTssSettingFragment", "lambda$initSingleView$2", new Object[]{view})) && (iotLocationBean = (IotLocationBean) view.getTag()) != null) {
            h2(iotLocationBean);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b2(View view) {
        IotLocationBean iotLocationBean;
        if (this.f41643v == null) {
            this.f41643v = new sb.c();
        }
        if (this.f41643v.b(d.b("com/tplink/apps/feature/smart/onboarding/view/step/tss/devicesetting/IoTDeviceTssSettingFragment", "lambda$initSingleView$3", new Object[]{view})) || (iotLocationBean = (IotLocationBean) view.getTag()) == null) {
            return;
        }
        if (iotLocationBean.isAddLocation()) {
            S1();
        } else {
            h2(iotLocationBean);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c2(View view) {
        if (this.f41643v == null) {
            this.f41643v = new sb.c();
        }
        if (!this.f41643v.b(d.b("com/tplink/apps/feature/smart/onboarding/view/step/tss/devicesetting/IoTDeviceTssSettingFragment", "lambda$initSingleView$4", new Object[]{view}))) {
            T1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d2(View view) {
        e<IoTOnboardingCriteria, OnboardingStep> eVar;
        if (this.f41643v == null) {
            this.f41643v = new sb.c();
        }
        if (!this.f41643v.b(d.b("com/tplink/apps/feature/smart/onboarding/view/step/tss/devicesetting/IoTDeviceTssSettingFragment", "lambda$initView$1", new Object[]{view})) && (eVar = this.f41095m) != null) {
            eVar.l();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e2(Void voidR) {
        U1();
    }

    public static IoTDeviceTssSettingFragment g2(com.tplink.apps.design.view.flow.c<IoTOnboardingCriteria, OnboardingStep> cVar) {
        Bundle bundle = new Bundle();
        com.tplink.apps.design.view.flow.content.b.g(bundle, cVar);
        IoTDeviceTssSettingFragment ioTDeviceTssSettingFragment = new IoTDeviceTssSettingFragment();
        ioTDeviceTssSettingFragment.setArguments(bundle);
        return ioTDeviceTssSettingFragment;
    }

    private void h2(IotLocationBean iotLocationBean) {
        if (iotLocationBean != null && iotLocationBean.getLocationInfo() != null) {
            this.f41635n = iotLocationBean.getLocationInfo().getSpaceId();
            for (IotLocationBean next : this.f41639r) {
                next.setLocationSelected(false);
                if (this.f41635n.equals(next.getLocationInfo().getSpaceId())) {
                    next.setLocationSelected(true);
                }
            }
            this.f41637p.notifyDataSetChanged();
            for (IotLocationBean next2 : this.f41640s) {
                next2.setLocationSelected(false);
                if (!next2.isAddLocation() && this.f41635n.equals(next2.getLocationInfo().getSpaceId())) {
                    next2.setLocationSelected(true);
                }
            }
            this.f41638q.notifyDataSetChanged();
        }
    }

    private void i2() {
        new x2.b(requireContext()).d(false).n(getString(c.i.mp_iot_m6_add_iot_space_max_size_warning, String.valueOf(((IoTDeviceQsViewModel) this.f41092j).v()))).B(c.k.common_remove, (DialogInterface.OnClickListener) null).r(c.k.common_cancel, (DialogInterface.OnClickListener) null).O();
    }

    /* access modifiers changed from: private */
    public void j2(List<SpaceBean> list) {
        this.f41642u.clear();
        this.f41642u.addAll(list);
        this.f41639r.clear();
        this.f41640s.clear();
        Collections.sort(list, new n());
        boolean z10 = false;
        for (SpaceBean next : list) {
            IotLocationBean iotLocationBean = new IotLocationBean(next, false, false);
            if (!TextUtils.isEmpty(this.f41635n) && this.f41635n.equals(next.getSpaceId())) {
                iotLocationBean.setLocationSelected(true);
                z10 = true;
            }
            (next.isDefaultAvatar() ? this.f41639r : this.f41640s).add(iotLocationBean);
        }
        if (!z10 && !this.f41639r.isEmpty()) {
            this.f41639r.get(0).setLocationSelected(true);
            if (this.f41639r.get(0).getLocationInfo() != null) {
                this.f41635n = this.f41639r.get(0).getLocationInfo().getSpaceId();
            }
        }
        this.f41640s.add(new IotLocationBean((SpaceBean) null, false, true));
        n0 n0Var = this.f41637p;
        if (n0Var != null) {
            n0Var.notifyDataSetChanged();
        }
        n0 n0Var2 = this.f41638q;
        if (n0Var2 != null) {
            n0Var2.notifyDataSetChanged();
        }
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: R1 */
    public y8.f0 q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return y8.f0.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public Class<IoTDeviceQsViewModel> p1() {
        return IoTDeviceQsViewModel.class;
    }

    /* access modifiers changed from: protected */
    public void q1() {
        ((IoTDeviceQsViewModel) this.f41092j).C();
        ((IoTDeviceQsViewModel) this.f41092j).A();
    }

    /* access modifiers changed from: protected */
    public void r1() {
        j1(((y8.f0) this.f28066b).f52871n.f22378b);
        if (((IoTDeviceQsViewModel) this.f41092j).q().size() <= 1) {
            W1();
        } else {
            V1();
        }
        ((y8.f0) this.f28066b).f52862e.setOnClickListener(new r(this));
    }

    /* access modifiers changed from: protected */
    public void v1() {
        ((IoTDeviceQsViewModel) this.f41092j).r().j(getViewLifecycleOwner(), new p(this));
        ((IoTDeviceQsViewModel) this.f41092j).x().j(getViewLifecycleOwner(), new q(this));
    }
}
