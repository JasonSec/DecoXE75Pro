package com.tplink.apps.feature.smart.onboarding.view.step.quicksetup;

import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.apps.data.iot.client.model.space.SpaceBean;
import com.tplink.apps.design.c;
import com.tplink.apps.design.view.flow.template.e;
import com.tplink.apps.feature.smart.onboarding.adapter.d;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingCriteria;
import com.tplink.apps.feature.smart.onboarding.bean.IotLocationBean;
import com.tplink.apps.feature.smart.onboarding.bean.analysis.IotOnBoardingAnalysisBean;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep;
import com.tplink.apps.feature.smart.onboarding.view.step.IoTBaseFragment;
import com.tplink.apps.feature.smart.onboarding.viewmodel.IoTDeviceQsViewModel;
import com.tplink.design.snackbar.TPSnackBar;
import com.tplink.design.util.accessibility.g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import sb.c;
import x2.b;
import y8.c0;

public class IoTDeviceSpaceSettingFragment extends IoTBaseFragment<c0, IoTDeviceQsViewModel> {

    /* renamed from: n  reason: collision with root package name */
    private c0 f41488n;

    /* renamed from: o  reason: collision with root package name */
    private String f41489o;

    /* renamed from: p  reason: collision with root package name */
    private boolean f41490p;

    /* renamed from: q  reason: collision with root package name */
    private IotClientBean f41491q;

    /* renamed from: r  reason: collision with root package name */
    private a f41492r;

    /* renamed from: s  reason: collision with root package name */
    private d f41493s;

    /* renamed from: t  reason: collision with root package name */
    private d f41494t;

    /* renamed from: u  reason: collision with root package name */
    private final List<IotLocationBean> f41495u = new ArrayList();

    /* renamed from: v  reason: collision with root package name */
    private final List<IotLocationBean> f41496v = new ArrayList();

    /* renamed from: w  reason: collision with root package name */
    private c f41497w;

    interface a {
        void a(String str);
    }

    private void E1() {
        if (((IoTDeviceQsViewModel) this.f41092j).D()) {
            IoTDeviceAddSpaceFragment.Z2(new q(this)).show(getChildFragmentManager(), IoTDeviceAddSpaceFragment.class.getSimpleName());
        } else {
            S1();
        }
    }

    private String F1() {
        IotLocationBean next;
        Iterator<IotLocationBean> it2 = this.f41495u.iterator();
        while (true) {
            if (it2.hasNext()) {
                next = it2.next();
                if (next.getLocationInfo() != null && this.f41489o.equals(next.getLocationInfo().getSpaceId())) {
                    break;
                }
            } else {
                Iterator<IotLocationBean> it3 = this.f41496v.iterator();
                while (it3.hasNext()) {
                    next = it3.next();
                    if (next.getLocationInfo() == null || !this.f41489o.equals(next.getLocationInfo().getSpaceId())) {
                    }
                }
                return null;
            }
        }
        return next.getLocationInfo().getName();
    }

    private void G1() {
        if (this.f41095m != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.f41491q);
            this.f41095m.g(IoTDeviceQsSettingFragment.A1(arrayList, false), IoTDeviceQsSettingFragment.class.getSimpleName());
            if (!this.f41488n.f52768h.getText().equals(getString(c.i.mp_iot_common_retry))) {
                Y0("CategoryIoTQuickSetup", "ActionSetNickname", new IotOnBoardingAnalysisBean(F1(), this.f41491q.getType_name()).toString());
            }
        }
    }

    /* access modifiers changed from: private */
    public void H1(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f41489o = str;
            U1(((IoTDeviceQsViewModel) this.f41092j).u());
        }
    }

    private void I1() {
        TPSnackBar.a aVar = new TPSnackBar.a(this.f41488n.getRoot(), getString(c.i.mp_iot_network_unstable_tip));
        aVar.U(true);
        aVar.a().q();
        this.f41488n.f52763c.setVisibility(0);
        this.f41488n.f52768h.setText(c.i.mp_iot_common_retry);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J1(View view) {
        if (this.f41497w == null) {
            this.f41497w = new sb.c();
        }
        if (!this.f41497w.b(sb.d.b("com/tplink/apps/feature/smart/onboarding/view/step/quicksetup/IoTDeviceSpaceSettingFragment", "lambda$initView$1", new Object[]{view}))) {
            P1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K1(View view) {
        e<IoTOnboardingCriteria, OnboardingStep> eVar;
        if (this.f41497w == null) {
            this.f41497w = new sb.c();
        }
        if (!this.f41497w.b(sb.d.b("com/tplink/apps/feature/smart/onboarding/view/step/quicksetup/IoTDeviceSpaceSettingFragment", "lambda$initView$2", new Object[]{view})) && (eVar = this.f41095m) != null) {
            eVar.l();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L1(View view) {
        IotLocationBean iotLocationBean;
        if (this.f41497w == null) {
            this.f41497w = new sb.c();
        }
        if (!this.f41497w.b(sb.d.b("com/tplink/apps/feature/smart/onboarding/view/step/quicksetup/IoTDeviceSpaceSettingFragment", "lambda$initView$3", new Object[]{view})) && (iotLocationBean = (IotLocationBean) view.getTag()) != null) {
            R1(iotLocationBean);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M1(View view) {
        IotLocationBean iotLocationBean;
        if (this.f41497w == null) {
            this.f41497w = new sb.c();
        }
        if (this.f41497w.b(sb.d.b("com/tplink/apps/feature/smart/onboarding/view/step/quicksetup/IoTDeviceSpaceSettingFragment", "lambda$initView$4", new Object[]{view})) || (iotLocationBean = (IotLocationBean) view.getTag()) == null) {
            return;
        }
        if (iotLocationBean.isAddLocation()) {
            E1();
        } else {
            R1(iotLocationBean);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N1(Void voidR) {
        I1();
    }

    public static IoTDeviceSpaceSettingFragment O1(IotClientBean iotClientBean, boolean z10, a aVar) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("iot_device", iotClientBean);
        bundle.putBoolean(IoTDeviceAddedListFragment.f41467q, z10);
        IoTDeviceSpaceSettingFragment ioTDeviceSpaceSettingFragment = new IoTDeviceSpaceSettingFragment();
        ioTDeviceSpaceSettingFragment.Q1(aVar);
        ioTDeviceSpaceSettingFragment.setArguments(bundle);
        return ioTDeviceSpaceSettingFragment;
    }

    private void P1() {
        a aVar;
        IotClientBean iotClientBean = this.f41491q;
        if (iotClientBean != null) {
            iotClientBean.setSpace_id(this.f41489o);
            T1();
        }
        if (!this.f41490p) {
            G1();
        } else if (this.f41095m != null && (aVar = this.f41492r) != null) {
            aVar.a(this.f41489o);
            this.f41095m.e();
        }
    }

    private void R1(IotLocationBean iotLocationBean) {
        if (iotLocationBean != null && iotLocationBean.getLocationInfo() != null) {
            this.f41489o = iotLocationBean.getLocationInfo().getSpaceId();
            for (IotLocationBean next : this.f41495u) {
                next.setLocationSelected(false);
                if (this.f41489o.equals(next.getLocationInfo().getSpaceId())) {
                    next.setLocationSelected(true);
                }
            }
            this.f41493s.notifyDataSetChanged();
            for (IotLocationBean next2 : this.f41496v) {
                next2.setLocationSelected(false);
                if (!next2.isAddLocation() && this.f41489o.equals(next2.getLocationInfo().getSpaceId())) {
                    next2.setLocationSelected(true);
                }
            }
            this.f41494t.notifyDataSetChanged();
        }
    }

    private void S1() {
        new b(requireContext()).B(c.k.common_remove, (DialogInterface.OnClickListener) null).r(c.k.common_cancel, (DialogInterface.OnClickListener) null).n(getString(c.i.mp_iot_m6_add_iot_space_max_size_warning, String.valueOf(((IoTDeviceQsViewModel) this.f41092j).v()))).O();
    }

    private void T1() {
        Y0("CategorySmart", "ActionIoTOnboardingSelectLocation", new IotOnBoardingAnalysisBean(F1()).toString());
    }

    /* access modifiers changed from: private */
    public void U1(List<SpaceBean> list) {
        this.f41495u.clear();
        this.f41496v.clear();
        ((IoTDeviceQsViewModel) this.f41092j).O(list);
        boolean z10 = false;
        for (SpaceBean next : list) {
            IotLocationBean iotLocationBean = new IotLocationBean(next, false, false);
            if (!TextUtils.isEmpty(this.f41489o) && this.f41489o.equals(next.getSpaceId())) {
                iotLocationBean.setLocationSelected(true);
                z10 = true;
            }
            (next.isDefaultAvatar() ? this.f41495u : this.f41496v).add(iotLocationBean);
        }
        if (!z10 && !this.f41495u.isEmpty()) {
            this.f41495u.get(0).setLocationSelected(true);
            if (this.f41495u.get(0).getLocationInfo() != null) {
                this.f41489o = this.f41495u.get(0).getLocationInfo().getSpaceId();
            }
        }
        this.f41496v.add(new IotLocationBean((SpaceBean) null, false, true));
        d dVar = this.f41493s;
        if (dVar != null) {
            dVar.notifyDataSetChanged();
        }
        d dVar2 = this.f41494t;
        if (dVar2 != null) {
            dVar2.notifyDataSetChanged();
        }
    }

    /* access modifiers changed from: protected */
    /* renamed from: D1 */
    public c0 q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        c0 d10 = c0.d(layoutInflater, viewGroup, false);
        this.f41488n = d10;
        j1(d10.f52769i.f22378b);
        return this.f41488n;
    }

    public void Q1(a aVar) {
        this.f41492r = aVar;
    }

    public boolean m() {
        e<IoTOnboardingCriteria, OnboardingStep> eVar = this.f41095m;
        if (eVar == null) {
            return super.m();
        }
        eVar.e();
        return true;
    }

    /* access modifiers changed from: protected */
    public Class<IoTDeviceQsViewModel> p1() {
        return IoTDeviceQsViewModel.class;
    }

    /* access modifiers changed from: protected */
    public void q1() {
        if (getArguments() != null) {
            if (getArguments().containsKey("iot_device")) {
                this.f41491q = (IotClientBean) getArguments().getSerializable("iot_device");
            }
            if (getArguments().containsKey(IoTDeviceAddedListFragment.f41467q)) {
                this.f41490p = getArguments().getBoolean(IoTDeviceAddedListFragment.f41467q, false);
            }
            IotClientBean iotClientBean = this.f41491q;
            if (iotClientBean != null) {
                this.f41489o = iotClientBean.getSpace_id();
            }
            if (TextUtils.isEmpty(this.f41489o)) {
                this.f41489o = "0";
            }
            ((IoTDeviceQsViewModel) this.f41092j).A();
        }
    }

    /* access modifiers changed from: protected */
    public void r1() {
        int i10;
        Button button;
        g.g(this.f41488n.f52762b).m(true);
        this.f41488n.f52768h.setOnClickListener(new r(this));
        this.f41488n.f52763c.setOnClickListener(new s(this));
        this.f41493s = new d(requireContext(), this.f41495u);
        this.f41494t = new d(requireContext(), this.f41496v);
        this.f41493s.setHasStableIds(true);
        this.f41494t.setHasStableIds(true);
        this.f41488n.f52767g.setAdapter(this.f41493s);
        this.f41488n.f52765e.setAdapter(this.f41494t);
        this.f41493s.k(new t(this));
        this.f41494t.k(new u(this));
        if (this.f41490p) {
            button = this.f41488n.f52768h;
            i10 = c.k.common_save;
        } else {
            button = this.f41488n.f52768h;
            i10 = c.k.common_next;
        }
        button.setText(i10);
    }

    /* access modifiers changed from: protected */
    public void v1() {
        ((IoTDeviceQsViewModel) this.f41092j).r().j(this, new v(this));
        ((IoTDeviceQsViewModel) this.f41092j).z().j(this, new w(this));
    }
}
