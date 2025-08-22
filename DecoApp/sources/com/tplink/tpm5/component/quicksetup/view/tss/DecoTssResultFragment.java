package com.tplink.tpm5.component.quicksetup.view.tss;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import com.tplink.tpm5.component.quicksetup.repository.bo.DeviceTssBean;
import gk.eo;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import sb.c;
import sb.d;

public class DecoTssResultFragment extends BaseMvvmModalSheet<eo> {

    /* renamed from: w2  reason: collision with root package name */
    private static final String f78388w2 = "EXTRA_TSS_RESULT";

    /* renamed from: x2  reason: collision with root package name */
    private static final String f78389x2 = "EXTRA_DEVICE_INFO";
    private List<DeviceTssBean> V1;

    /* renamed from: b2  reason: collision with root package name */
    private DeviceTssBean f78390b2;

    /* renamed from: i2  reason: collision with root package name */
    private a f78391i2;

    /* renamed from: v2  reason: collision with root package name */
    private c f78392v2;

    public interface a {
        void a(List<DeviceTssBean> list);

        void onDismiss();
    }

    private void A3() {
        if (getArguments() != null) {
            this.V1 = (ArrayList) getArguments().getSerializable(f78388w2);
            this.f78390b2 = (DeviceTssBean) getArguments().getSerializable(f78389x2);
        }
    }

    private void B3() {
        ((eo) this.Y).f81693b.setVisibility(0);
        ((eo) this.Y).f81699h.setVisibility(0);
        ((eo) this.Y).f81695d.setText(R.string.tss_found_multi_device);
        ((eo) this.Y).f81699h.setAdapter(new com.tplink.tpm5.component.network.scaffold.adapter.c(this.V1, new c(this)));
        ((eo) this.Y).f81693b.setOnClickListener(new d(this));
    }

    private void C3(@NonNull DeviceTssBean deviceTssBean) {
        ((eo) this.Y).f81701j.setVisibility(0);
        String displayDeviceModel = OnboardingDeviceModel.getDisplayDeviceModel(deviceTssBean.getDeviceModel());
        ((eo) this.Y).f81695d.setText(getString(R.string.tss_found_single_device, displayDeviceModel));
        ((eo) this.Y).f81698g.setText(displayDeviceModel);
        ((eo) this.Y).f81697f.setText(deviceTssBean.getDeviceMac());
        ((eo) this.Y).f81696e.setImageResource(OnboardingDeviceModel.fromModelOrDefault(deviceTssBean.getDeviceModel()).getDeviceLargeImageResource(deviceTssBean.getDeviceColor()));
        ((eo) this.Y).f81694c.setOnClickListener(new e(this));
    }

    private void D3() {
        List<DeviceTssBean> list = this.V1;
        if (list == null || list.isEmpty()) {
            dismiss();
        } else if (this.V1.size() == 1) {
            C3(this.V1.get(0));
        } else {
            B3();
        }
    }

    private void E3() {
        if (this.f78390b2 == null) {
            D3();
        } else {
            z3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String F3() {
        return g.s(getString(R.string.mp_tss_v2_ada_model), (String) ((eo) this.Y).f81698g.getText(), getString(R.string.mp_tss_v2_ada_mac_address), (String) ((eo) this.Y).f81697f.getText());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G3(View view) {
        if (this.f78392v2 == null) {
            this.f78392v2 = new c();
        }
        if (!this.f78392v2.b(d.b("com/tplink/tpm5/component/quicksetup/view/tss/DecoTssResultFragment", "lambda$initApSetupView$0", new Object[]{view}))) {
            a aVar = this.f78391i2;
            if (aVar != null) {
                aVar.a(Collections.singletonList(this.f78390b2));
            }
            dismiss();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H3(View view) {
        if (this.f78392v2 == null) {
            this.f78392v2 = new c();
        }
        if (!this.f78392v2.b(d.b("com/tplink/tpm5/component/quicksetup/view/tss/DecoTssResultFragment", "lambda$initMultiDeviceView$2", new Object[]{view}))) {
            a aVar = this.f78391i2;
            if (aVar != null) {
                aVar.a(Collections.singletonList((DeviceTssBean) view.getTag()));
            }
            dismiss();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I3(View view) {
        if (this.f78392v2 == null) {
            this.f78392v2 = new c();
        }
        if (!this.f78392v2.b(d.b("com/tplink/tpm5/component/quicksetup/view/tss/DecoTssResultFragment", "lambda$initMultiDeviceView$3", new Object[]{view}))) {
            a aVar = this.f78391i2;
            if (aVar != null) {
                aVar.a(this.V1);
            }
            dismiss();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J3(View view) {
        if (this.f78392v2 == null) {
            this.f78392v2 = new c();
        }
        if (!this.f78392v2.b(d.b("com/tplink/tpm5/component/quicksetup/view/tss/DecoTssResultFragment", "lambda$initSingleDeviceView$1", new Object[]{view}))) {
            a aVar = this.f78391i2;
            if (aVar != null) {
                aVar.a(this.V1);
            }
            dismiss();
        }
    }

    @NonNull
    public static DecoTssResultFragment K3(DeviceTssBean deviceTssBean) {
        Bundle bundle = new Bundle();
        bundle.putSerializable(f78389x2, deviceTssBean);
        DecoTssResultFragment decoTssResultFragment = new DecoTssResultFragment();
        decoTssResultFragment.setArguments(bundle);
        return decoTssResultFragment;
    }

    @NonNull
    public static DecoTssResultFragment L3(List<DeviceTssBean> list) {
        Bundle bundle = new Bundle();
        bundle.putSerializable(f78388w2, (Serializable) list);
        DecoTssResultFragment decoTssResultFragment = new DecoTssResultFragment();
        decoTssResultFragment.setArguments(bundle);
        return decoTssResultFragment;
    }

    private void y3() {
        g.g(((eo) this.Y).f81700i).r(new a(this));
        g.x(W0(), ((eo) this.Y).f81695d);
    }

    private void z3() {
        C2(Integer.valueOf(R.string.onboarding_optimize_found_nearby_deco_tip));
        u2(Integer.valueOf(R.drawable.svg_setup_deco));
        C3(this.f78390b2);
        ((eo) this.Y).f81694c.setText(R.string.ocr_set_up_deco);
        ((eo) this.Y).f81694c.setOnClickListener(new b(this));
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        Y1(TPModalBottomSheet.ScreenType.CARD_SCREEN);
        u2(Integer.valueOf(R.drawable.svg_tss_new_device));
        r2(Boolean.FALSE);
        k2(Integer.valueOf(R.drawable.mp_svg_cross_circle_surface));
        g2(Integer.valueOf(R.string.talkback_close));
        C2(Integer.valueOf(R.string.tss_new_device));
        S1(Integer.valueOf(R.layout.sheet_deco_tss_result));
    }

    public void M3(a aVar) {
        this.f78391i2 = aVar;
    }

    public void onDismiss(@NonNull DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        a aVar = this.f78391i2;
        if (aVar != null) {
            aVar.onDismiss();
        }
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        A3();
        E3();
        y3();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: x3 */
    public eo G2(@NonNull View view, @Nullable Bundle bundle) {
        return eo.a(view);
    }
}
