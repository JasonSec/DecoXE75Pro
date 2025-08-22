package com.tplink.tpm5.component.network.device.view;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.network.manager.model.GenericNetwork;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.network.device.adapter.f0;
import com.tplink.tpm5.component.network.device.bean.DeviceInfoItem;
import com.tplink.tpm5.component.network.device.viewmodel.DeviceTopologyHelper;
import com.tplink.tpm5.component.network.device.viewmodel.x2;
import gk.io;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class DeviceMoreFragment extends TPModalBottomSheet {

    /* renamed from: b1  reason: collision with root package name */
    public static final String f73426b1 = "more_device";

    /* renamed from: i1  reason: collision with root package name */
    public static final String f73427i1 = "wifi_schedule_status";
    private io X;
    private x2 Y;
    private f0 Z;

    class a implements f0.a {
        a() {
        }

        public void a(View view) {
            DeviceMoreFragment.this.K2((DeviceInfoItem) view.getTag());
            DeviceMoreFragment.this.dismissAllowingStateLoss();
        }

        public void b(DeviceInfoItem deviceInfoItem) {
        }
    }

    /* access modifiers changed from: private */
    public void K2(DeviceInfoItem deviceInfoItem) {
        Intent intent = new Intent(requireContext(), DeviceDetailActivity.class);
        intent.putExtra("device_id", deviceInfoItem.getDeviceId());
        startActivity(intent);
    }

    private void L2() {
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        C2(Integer.valueOf(R.string.m6_automation_add_new_task_trigger_complete_security_title));
        k2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
        g2(Integer.valueOf(R.string.talkback_close));
        m2(new l3(this));
        S1(Integer.valueOf(R.layout.sheet_device_more));
    }

    private void M2() {
        HashMap hashMap = new HashMap();
        hashMap.put(DeviceTopologyHelper.f73738l, Boolean.valueOf(this.Y.B1()));
        hashMap.put(DeviceTopologyHelper.f73739m, Boolean.valueOf(this.Y.T1()));
        hashMap.put(DeviceTopologyHelper.f73740n, Boolean.valueOf(this.Y.b2()));
        f0 f0Var = new f0(requireContext(), new ArrayList(), this.Y.u1(), hashMap);
        this.Z = f0Var;
        this.X.f82737c.setAdapter(f0Var);
        if (getArguments() != null) {
            List<DeviceInfoItem> list = (List) getArguments().getSerializable(f73426b1);
            boolean z10 = getArguments().getBoolean("wifi_schedule_status");
            if (list != null) {
                D2(getString(R.string.common_deco_number, Integer.valueOf(list.size())));
                this.Z.y(list, this.Y.u1(), z10);
                ArrayList arrayList = new ArrayList();
                for (DeviceInfoItem deviceId : list) {
                    arrayList.add(deviceId.getDeviceId());
                }
                this.Y.R2(arrayList);
            }
        }
        this.Z.u(new a());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N2(Map map) {
        this.Z.z(map);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O2(Map map) {
        this.Z.C(map);
    }

    public static DeviceMoreFragment P2(List<DeviceInfoItem> list, boolean z10) {
        Bundle bundle = new Bundle();
        bundle.putSerializable(f73426b1, (Serializable) list);
        bundle.putBoolean("wifi_schedule_status", z10);
        DeviceMoreFragment deviceMoreFragment = new DeviceMoreFragment();
        deviceMoreFragment.setArguments(bundle);
        return deviceMoreFragment;
    }

    private void Q2() {
        this.Y.i0().j(getViewLifecycleOwner(), new m3(this));
        this.Y.l0().j(getViewLifecycleOwner(), new n3(this));
        this.Y.s0().j(getViewLifecycleOwner(), new o3(this));
    }

    /* access modifiers changed from: private */
    public void R2(GenericNetwork genericNetwork) {
        if (genericNetwork != null && this.Y.s0().f() != null) {
            this.Z.C(this.Y.s0().f());
        }
    }

    public void L1(@NotNull View view, @Nullable Bundle bundle) {
        this.X = io.a(view);
        this.Y = (x2) new w0((a1) this, (w0.b) new i((Fragment) this)).a(x2.class);
        M2();
        Q2();
    }

    public void onCreate(@androidx.annotation.Nullable Bundle bundle) {
        super.onCreate(bundle);
        L2();
    }

    public void onResume() {
        super.onResume();
        this.Y.T2(false);
        this.Y.P2();
    }
}
