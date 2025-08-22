package com.tplink.apps.feature.smart.onboarding.view;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.data.iot.onboarding.model.DeviceIotTssBean;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.smart.onboarding.adapter.t0;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import dagger.hilt.android.AndroidEntryPoint;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import sb.c;
import sb.d;
import y8.g2;

@AndroidEntryPoint
public class IotTssResultFragment extends k {

    /* renamed from: b2  reason: collision with root package name */
    private static final String f41017b2 = "EXTRA_TSS_RESULT";
    private c V1;

    /* renamed from: v1  reason: collision with root package name */
    private g2 f41018v1;

    /* renamed from: x1  reason: collision with root package name */
    private List<DeviceIotTssBean> f41019x1;

    /* renamed from: y1  reason: collision with root package name */
    private a f41020y1;

    public interface a {
        void a(DeviceIotTssBean deviceIotTssBean);

        void onDismiss();
    }

    private void L2() {
        Boolean bool = Boolean.FALSE;
        U1(bool);
        Y1(TPModalBottomSheet.ScreenType.CARD_SCREEN);
        C2(Integer.valueOf(c.i.mp_iot_tss_new_device));
        u2(Integer.valueOf(c.C0348c.mp_iot_svg_tss_new_device));
        r2(bool);
        k2(Integer.valueOf(c.f.mp_svg_cross_circle_surface));
        g2(Integer.valueOf(c.i.mp_iot_talkback_close));
        S1(Integer.valueOf(c.f.mp_iot_sheet_iot_tss_result));
    }

    private void M2() {
        if (getArguments() != null && getArguments().containsKey(f41017b2)) {
            this.f41019x1 = (ArrayList) getArguments().getSerializable(f41017b2);
        }
    }

    private void N2() {
        if (this.f41019x1.size() > 1) {
            this.f41018v1.f52905c.setText(c.i.mp_iot_tss_found_multi_device);
            return;
        }
        DeviceIotTssBean deviceIotTssBean = this.f41019x1.get(0);
        String h10 = com.tplink.apps.feature.smart.onboarding.view.utils.a.h(deviceIotTssBean.getDeviceModel(), z8.a.e(deviceIotTssBean));
        this.f41018v1.f52905c.setText(getString(c.i.mp_iot_tss_found_single_device, h10));
    }

    private void O2() {
        List<DeviceIotTssBean> list = this.f41019x1;
        if (list == null || list.isEmpty()) {
            dismiss();
            return;
        }
        N2();
        this.f41018v1.f52907e.setAdapter(new t0(this.f41019x1));
        this.f41018v1.f52907e.setPageTransformer(new com.tplink.apps.feature.smart.onboarding.view.widget.c());
        if (this.f41019x1.size() > 1) {
            this.f41018v1.f52906d.setVisibility(0);
            g2 g2Var = this.f41018v1;
            g2Var.f52906d.setViewPager(g2Var.f52907e);
        } else {
            this.f41018v1.f52906d.setVisibility(8);
        }
        this.f41018v1.f52904b.setOnClickListener(new v1(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P2(View view) {
        if (this.V1 == null) {
            this.V1 = new sb.c();
        }
        if (!this.V1.b(d.b("com/tplink/apps/feature/smart/onboarding/view/IotTssResultFragment", "lambda$initView$0", new Object[]{view}))) {
            dismiss();
            a aVar = this.f41020y1;
            if (aVar != null) {
                aVar.a(this.f41019x1.get(this.f41018v1.f52907e.getCurrentItem()));
            }
        }
    }

    public static IotTssResultFragment Q2(List<DeviceIotTssBean> list) {
        Bundle bundle = new Bundle();
        bundle.putSerializable(f41017b2, (Serializable) list);
        IotTssResultFragment iotTssResultFragment = new IotTssResultFragment();
        iotTssResultFragment.setArguments(bundle);
        return iotTssResultFragment;
    }

    public void L1(@NonNull View view, @Nullable Bundle bundle) {
        super.L1(view, bundle);
        this.f41018v1 = g2.a(view);
        M2();
        O2();
    }

    public void R2(a aVar) {
        this.f41020y1 = aVar;
    }

    public void onCreate(@Nullable Bundle bundle) {
        L2();
        super.onCreate(bundle);
    }

    public void onDismiss(@NonNull DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        a aVar = this.f41020y1;
        if (aVar != null) {
            aVar.onDismiss();
        }
    }
}
