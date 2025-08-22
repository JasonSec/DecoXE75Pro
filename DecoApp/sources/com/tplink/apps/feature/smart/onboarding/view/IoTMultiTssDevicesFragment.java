package com.tplink.apps.feature.smart.onboarding.view;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.w0;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.apps.data.iot.onboarding.model.DeviceIotTssBean;
import com.tplink.apps.data.tss.model.TssResourceBean;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.smart.iot.client.c;
import com.tplink.apps.feature.smart.onboarding.adapter.b0;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.apps.feature.smart.onboarding.viewmodel.entrance.IoTTPLinkDeviceCategoryViewModel;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.util.accessibility.g;
import java.io.Serializable;
import java.util.List;
import sb.c;
import sb.d;
import y8.f2;

public class IoTMultiTssDevicesFragment extends BaseMvvmModalSheet<f2> {

    /* renamed from: w2  reason: collision with root package name */
    private static final String f40981w2 = "EXTRA_MULTI_TSS_DEVICES";
    private List<DeviceIotTssBean> V1;

    /* renamed from: b2  reason: collision with root package name */
    private IoTTPLinkDeviceCategoryViewModel f40982b2;

    /* renamed from: i2  reason: collision with root package name */
    private b f40983i2;

    /* renamed from: v2  reason: collision with root package name */
    private c f40984v2;

    class a extends RecyclerView.i {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ b0 f40985a;

        a(b0 b0Var) {
            this.f40985a = b0Var;
        }

        public void onItemRangeChanged(int i10, int i11) {
            super.onItemRangeChanged(i10, i11);
            ((f2) IoTMultiTssDevicesFragment.this.Y).f52877d.setEnabled(!this.f40985a.f().isEmpty());
        }
    }

    public interface b {
        void a(List<DeviceIotTssBean> list);
    }

    private void B3() {
        int i10;
        String deviceType = this.V1.get(0).getDeviceType();
        if ("SMART.TAPOBULB".equals(deviceType) || "IOT.SMARTBULB".equals(deviceType)) {
            i10 = c.C0344c.mp_iot_svg_iot_smart_light;
        } else if ("SMART.TAPOPLUG".equals(deviceType) || "IOT.SMARTPLUGSWITCH".equals(deviceType) || "SMART.KASAPLUG".equals(deviceType)) {
            i10 = c.C0344c.mp_iot_svg_iot_smart_plug;
        } else if ("SMART.TAPOSWITCH".equals(deviceType) || "SMART.KASASWITCH".equals(deviceType)) {
            i10 = c.C0344c.mp_iot_svg_iot_smart_switch;
        } else {
            return;
        }
        u2(Integer.valueOf(i10));
    }

    private void w3() {
        g.g(((f2) this.Y).f52879f).m(true);
        B3();
        b0 b0Var = new b0(this.V1, new b0(this));
        b0Var.registerAdapterDataObserver(new a(b0Var));
        ((f2) this.Y).f52876c.setAdapter(b0Var);
        ((f2) this.Y).f52877d.setOnClickListener(new c0(this, b0Var));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x3(ImageView imageView, TssResourceBean tssResourceBean) {
        this.f40982b2.N(imageView, tssResourceBean);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y3(b0 b0Var, View view) {
        if (this.f40984v2 == null) {
            this.f40984v2 = new sb.c();
        }
        if (!this.f40984v2.b(d.b("com/tplink/apps/feature/smart/onboarding/view/IoTMultiTssDevicesFragment", "lambda$initView$1", new Object[]{view}))) {
            b bVar = this.f40983i2;
            if (bVar != null) {
                bVar.a(b0Var.f());
            }
            dismiss();
        }
    }

    @NonNull
    public static IoTMultiTssDevicesFragment z3(List<DeviceIotTssBean> list) {
        Bundle bundle = new Bundle();
        bundle.putSerializable(f40981w2, (Serializable) list);
        IoTMultiTssDevicesFragment ioTMultiTssDevicesFragment = new IoTMultiTssDevicesFragment();
        ioTMultiTssDevicesFragment.setArguments(bundle);
        return ioTMultiTssDevicesFragment;
    }

    public void A3(b bVar) {
        this.f40983i2 = bVar;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        Y1(TPModalBottomSheet.ScreenType.AUTO_HEIGHT_SCREEN);
        Boolean bool = Boolean.FALSE;
        U1(bool);
        r2(bool);
        v2(0);
        u2(Integer.valueOf(c.C0348c.mp_iot_tss_svg_tplink_logo));
        k2(Integer.valueOf(c.f.mp_svg_cross_circle_surface));
        g2(Integer.valueOf(c.k.common_close));
        S1(Integer.valueOf(c.f.mp_iot_sheet_iot_multi_tss_devices));
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        if (getArguments() != null) {
            this.V1 = (List) getArguments().getSerializable(f40981w2);
        }
        this.f40982b2 = (IoTTPLinkDeviceCategoryViewModel) new w0(this).a(IoTTPLinkDeviceCategoryViewModel.class);
        List<DeviceIotTssBean> list = this.V1;
        if (list == null || list.isEmpty()) {
            dismiss();
        } else {
            w3();
        }
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: v3 */
    public f2 G2(@NonNull View view, @Nullable Bundle bundle) {
        return f2.a(view);
    }
}
