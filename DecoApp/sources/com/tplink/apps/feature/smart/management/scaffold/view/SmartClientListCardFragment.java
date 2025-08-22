package com.tplink.apps.feature.smart.management.scaffold.view;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.w0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.data.iot.client.model.EnumIotCategoryType;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.smart.management.c;
import com.tplink.apps.feature.smart.management.client.view.SmartLightActivity;
import com.tplink.apps.feature.smart.management.client.view.SmartLightStripActivity;
import com.tplink.apps.feature.smart.management.client.view.SmartLockActivity;
import com.tplink.apps.feature.smart.management.client.view.SmartOccupancyTagActivity;
import com.tplink.apps.feature.smart.management.client.view.SmartSensorActivity;
import com.tplink.apps.feature.smart.management.client.view.SmartSwitchActivity;
import com.tplink.apps.feature.smart.management.scaffold.adapter.x;
import com.tplink.apps.feature.smart.management.scaffold.adapter.y;
import com.tplink.apps.feature.smart.management.scaffold.viewmodel.SmartClientListCardViewModel;
import com.tplink.design.dialog.b;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.ArrayList;
import java.util.List;
import pb.b;
import sb.c;
import sb.d;
import v8.p;

@AndroidEntryPoint
public class SmartClientListCardFragment extends b<p> {

    /* renamed from: o  reason: collision with root package name */
    private x f40516o;

    /* renamed from: p  reason: collision with root package name */
    private SmartClientListCardViewModel f40517p;

    /* renamed from: q  reason: collision with root package name */
    private c f40518q;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f40519a;

        /* JADX WARNING: Can't wrap try/catch for region: R(14:0|1|2|3|4|5|6|7|8|9|10|11|12|14) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType[] r0 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f40519a = r0
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.LIGHT_STRIP     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f40519a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.LIGHT     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f40519a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.LOCK     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f40519a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.SENSOR     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f40519a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.OCCUPANCY_TAG     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f40519a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.SWITCH     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.smart.management.scaffold.view.SmartClientListCardFragment.a.<clinit>():void");
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A1(View view) {
        if (this.f40518q == null) {
            this.f40518q = new c();
        }
        if (!this.f40518q.b(d.b("com/tplink/apps/feature/smart/management/scaffold/view/SmartClientListCardFragment", "lambda$initView$0", new Object[]{view}))) {
            Y0("CategoryNetwork", "ActionClick", "smartHome");
            O0(SmartDetailActivity.class);
            SmartClientListCardViewModel smartClientListCardViewModel = this.f40517p;
            smartClientListCardViewModel.O(smartClientListCardViewModel.w());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B1(View view) {
        IotClientBean iotClientBean;
        if (this.f40518q == null) {
            this.f40518q = new c();
        }
        if (!this.f40518q.b(d.b("com/tplink/apps/feature/smart/management/scaffold/view/SmartClientListCardFragment", "lambda$initView$1", new Object[]{view})) && (iotClientBean = (IotClientBean) view.getTag()) != null) {
            y1(iotClientBean);
            Y0("CategoryNetwork", "ActionClick", "smartDetail");
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C1(DialogInterface dialogInterface, int i10) {
        this.f40517p.J(true);
    }

    /* access modifiers changed from: private */
    public void D1(List<IotClientBean> list) {
        if (list == null) {
            b.m(requireContext(), Integer.valueOf(c.k.common_waiting));
            return;
        }
        b.d();
        if (!list.isEmpty()) {
            E1(list);
        }
    }

    private void E1(List<IotClientBean> list) {
        x2.b bVar = new x2.b(requireContext());
        bVar.m(c.h.mp_iot_m6_dashboard_main_zigbee_master_reset_notice).B(c.k.common_remove_all, new x(this)).d(false);
        View inflate = LayoutInflater.from(requireContext()).inflate(c.f.mp_iot_iotdevice_to_be_removed_list, (ViewGroup) null);
        RecyclerView recyclerView = (RecyclerView) inflate.findViewById(c.e.iotdevice_to_be_removed_list_rv);
        ((ConstraintLayout.b) recyclerView.getLayoutParams()).height = getResources().getDimensionPixelOffset(b.f.tpds_all_dp_64) * 3;
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(requireContext(), 1, false);
        linearLayoutManager.setOrientation(1);
        recyclerView.setLayoutManager(linearLayoutManager);
        recyclerView.setAdapter(new y(list, this.f40517p.x()));
        bVar.M(inflate).O();
    }

    /* access modifiers changed from: private */
    public void F1(List<IotClientBean> list) {
        ((p) this.f28066b).f52421d.setText(getString(c.h.mp_iot_smart_device_list_card_title, Integer.valueOf(list.size())));
        this.f40516o.z(new ArrayList(list));
    }

    private void y1(IotClientBean iotClientBean) {
        FragmentActivity fragmentActivity;
        Class cls;
        Bundle bundle = new Bundle();
        Intent intent = new Intent();
        bundle.putSerializable("iot_device", iotClientBean);
        EnumIotCategoryType category = iotClientBean.getCategory();
        if (category != null) {
            switch (a.f40519a[category.ordinal()]) {
                case 1:
                    fragmentActivity = getActivity();
                    cls = SmartLightStripActivity.class;
                    break;
                case 2:
                    fragmentActivity = getActivity();
                    cls = SmartLightActivity.class;
                    break;
                case 3:
                    fragmentActivity = getActivity();
                    cls = SmartLockActivity.class;
                    break;
                case 4:
                    fragmentActivity = getActivity();
                    cls = SmartSensorActivity.class;
                    break;
                case 5:
                    fragmentActivity = getActivity();
                    cls = SmartOccupancyTagActivity.class;
                    break;
                case 6:
                    fragmentActivity = getActivity();
                    cls = SmartSwitchActivity.class;
                    break;
                default:
                    return;
            }
            intent.setClass(fragmentActivity, cls);
        }
        intent.putExtras(bundle);
        startActivity(intent);
    }

    private void z1() {
        ((p) this.f28066b).f52419b.setOnClickListener(new y(this));
        List<IotClientBean> r10 = this.f40517p.r();
        x xVar = new x(requireContext(), new ArrayList(r10));
        this.f40516o = xVar;
        xVar.m(new z(this));
        ((p) this.f28066b).f52420c.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        ((p) this.f28066b).f52420c.setAdapter(this.f40516o);
        ((p) this.f28066b).f52421d.setText(getString(c.h.mp_iot_smart_device_list_card_title, Integer.valueOf(r10.size())));
    }

    public void f1() {
        super.f1();
        this.f40517p.M();
    }

    public void g1() {
        super.g1();
        this.f40517p.K();
    }

    /* access modifiers changed from: protected */
    public void h1() {
        super.h1();
        this.f40517p.t();
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        this.f40517p = (SmartClientListCardViewModel) new w0(this).a(SmartClientListCardViewModel.class);
        z1();
        this.f40517p.u().j(getViewLifecycleOwner(), new v(this));
        this.f40517p.y().j(getViewLifecycleOwner(), new w(this));
        this.f40517p.L(Boolean.TRUE);
    }

    /* access modifiers changed from: protected */
    /* renamed from: x1 */
    public p q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return p.d(layoutInflater, viewGroup, false);
    }
}
