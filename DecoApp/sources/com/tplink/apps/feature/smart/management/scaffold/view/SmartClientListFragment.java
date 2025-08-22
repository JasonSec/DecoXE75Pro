package com.tplink.apps.feature.smart.management.scaffold.view;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.w0;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.data.iot.client.model.EnumIotCategoryType;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.apps.data.iot.client.model.space.SpaceBean;
import com.tplink.apps.data.smartaction.model.automation.AutomationTaskBean;
import com.tplink.apps.feature.smart.management.client.view.SmartLightActivity;
import com.tplink.apps.feature.smart.management.client.view.SmartLightStripActivity;
import com.tplink.apps.feature.smart.management.client.view.SmartLockActivity;
import com.tplink.apps.feature.smart.management.client.view.SmartOccupancyTagActivity;
import com.tplink.apps.feature.smart.management.client.view.SmartSensorActivity;
import com.tplink.apps.feature.smart.management.client.view.SmartSwitchActivity;
import com.tplink.apps.feature.smart.management.scaffold.adapter.w;
import com.tplink.apps.feature.smart.management.scaffold.viewmodel.SmartClientListViewModel;
import com.tplink.design.util.accessibility.g;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.ArrayList;
import java.util.List;
import sb.c;
import sb.d;
import v8.o;

@AndroidEntryPoint
public class SmartClientListFragment extends c<o> {
    /* access modifiers changed from: private */

    /* renamed from: o  reason: collision with root package name */
    public o f40520o;
    /* access modifiers changed from: private */

    /* renamed from: p  reason: collision with root package name */
    public SmartClientListViewModel f40521p;
    /* access modifiers changed from: private */

    /* renamed from: q  reason: collision with root package name */
    public w f40522q;
    /* access modifiers changed from: private */

    /* renamed from: r  reason: collision with root package name */
    public boolean f40523r;

    /* renamed from: s  reason: collision with root package name */
    private c f40524s;

    class a implements w.c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ List f40525a;

        a(List list) {
            this.f40525a = list;
        }

        public void a(IotClientBean iotClientBean, boolean z10) {
            SmartClientListFragment.this.E1(iotClientBean, z10);
        }

        public void b(IotClientBean iotClientBean) {
            if (SmartClientListFragment.this.f40521p.v()) {
                SmartClientListFragment.this.f40522q.m0(SmartClientListFragment.this.f40521p.n(), SmartClientListFragment.this.f40521p.t(), this.f40525a, true);
                SmartClientListFragment smartClientListFragment = SmartClientListFragment.this;
                smartClientListFragment.e1(smartClientListFragment.f40520o.getRoot());
                return;
            }
            boolean unused = SmartClientListFragment.this.f40523r = true;
            SmartClientListFragment.this.f40521p.C(iotClientBean);
        }
    }

    static /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f40527a;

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
                f40527a = r0
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.LIGHT_STRIP     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f40527a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.LIGHT     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f40527a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.LOCK     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f40527a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.SENSOR     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f40527a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.OCCUPANCY_TAG     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f40527a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.SWITCH     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.smart.management.scaffold.view.SmartClientListFragment.b.<clinit>():void");
        }
    }

    /* access modifiers changed from: private */
    public void E1(IotClientBean iotClientBean, boolean z10) {
        Class cls;
        FragmentActivity fragmentActivity;
        Bundle bundle = new Bundle();
        Intent intent = new Intent();
        bundle.putSerializable("iot_device", iotClientBean);
        bundle.putBoolean("is_camera_blocked", z10);
        EnumIotCategoryType category = iotClientBean.getCategory();
        if (category != null) {
            switch (b.f40527a[category.ordinal()]) {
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

    private void F1() {
        GridLayoutManager gridLayoutManager;
        RecyclerView recyclerView;
        g.g(this.f40520o.f52411d).m(true);
        List<IotClientBean> n10 = this.f40521p.n();
        List<SpaceBean> t10 = this.f40521p.t();
        List<AutomationTaskBean> p10 = this.f40521p.p();
        if (n10.isEmpty()) {
            this.f40520o.f52410c.setVisibility(8);
            this.f40520o.f52409b.setVisibility(0);
        } else {
            this.f40520o.f52410c.setVisibility(0);
            this.f40520o.f52409b.setVisibility(8);
        }
        if (g.E(requireContext())) {
            recyclerView = this.f40520o.f52410c;
            gridLayoutManager = new GridLayoutManager(getContext(), 1);
        } else {
            recyclerView = this.f40520o.f52410c;
            gridLayoutManager = new GridLayoutManager(getContext(), 2);
        }
        recyclerView.setLayoutManager(gridLayoutManager);
        w wVar = new w(n10, t10, p10, requireContext());
        this.f40522q = wVar;
        wVar.setHasStableIds(true);
        this.f40522q.l0(this.f40521p.q());
        this.f40522q.Y(new a(p10));
        this.f40520o.f52410c.setAdapter(this.f40522q);
        this.f40520o.f52409b.setBlankActionClickListener(new b0(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G1(View view) {
        if (this.f40524s == null) {
            this.f40524s = new c();
        }
        if (!this.f40524s.b(d.b("com/tplink/apps/feature/smart/management/scaffold/view/SmartClientListFragment", "lambda$initView$0", new Object[]{view}))) {
            T0("tplink://modular.platform/feature/iotonboarding/brand_select");
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H1(List list) {
        K1(list, false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I1(Boolean bool) {
        if (bool != null) {
            this.f40523r = false;
            K1(this.f40521p.n(), !bool.booleanValue());
        }
    }

    private void J1() {
        this.f40521p.s().j(getViewLifecycleOwner(), new c0(this));
        this.f40521p.o().j(getViewLifecycleOwner(), new d0(this));
        this.f40521p.r().j(getViewLifecycleOwner(), new e0(this));
    }

    private void K1(List<IotClientBean> list, boolean z10) {
        if (list == null) {
            list = new ArrayList<>();
        }
        L1(list, this.f40521p.t(), this.f40521p.p(), z10);
    }

    private void L1(List<IotClientBean> list, List<SpaceBean> list2, List<AutomationTaskBean> list3, boolean z10) {
        if (this.f40523r) {
            return;
        }
        if (list.isEmpty()) {
            this.f40520o.f52410c.setVisibility(8);
            this.f40520o.f52409b.setVisibility(0);
            return;
        }
        this.f40520o.f52410c.setVisibility(0);
        this.f40520o.f52409b.setVisibility(8);
        this.f40522q.m0(list, list2, list3, z10);
    }

    /* access modifiers changed from: private */
    public void M1(List<AutomationTaskBean> list) {
        List<IotClientBean> n10 = this.f40521p.n();
        List<SpaceBean> t10 = this.f40521p.t();
        if (list == null) {
            list = new ArrayList<>();
        }
        L1(n10, t10, list, false);
    }

    /* access modifiers changed from: protected */
    /* renamed from: D1 */
    public o q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        o d10 = o.d(layoutInflater, viewGroup, false);
        this.f40520o = d10;
        return d10;
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        this.f40521p = (SmartClientListViewModel) new w0(this).a(SmartClientListViewModel.class);
        F1();
        J1();
    }

    /* access modifiers changed from: protected */
    public void o1() {
        this.f40521p.D();
    }
}
