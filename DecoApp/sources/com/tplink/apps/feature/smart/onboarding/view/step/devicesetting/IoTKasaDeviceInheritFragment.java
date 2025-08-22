package com.tplink.apps.feature.smart.onboarding.view.step.devicesetting;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.lifecycle.w0;
import com.google.android.material.bottomsheet.a;
import com.tplink.apps.design.c;
import com.tplink.apps.design.view.flow.template.e;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingCriteria;
import com.tplink.apps.feature.smart.onboarding.bean.d;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep;
import com.tplink.apps.feature.smart.onboarding.viewmodel.IoTDeviceCommunicationViewModel;
import com.tplink.design.util.accessibility.g;
import dagger.hilt.android.AndroidEntryPoint;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import x2.b;
import y8.t;

@AndroidEntryPoint
public class IoTKasaDeviceInheritFragment extends a {
    private c V1;

    /* renamed from: v1  reason: collision with root package name */
    private t f41177v1;

    /* renamed from: x1  reason: collision with root package name */
    private IoTDeviceCommunicationViewModel f41178x1;

    /* renamed from: y1  reason: collision with root package name */
    private e<IoTOnboardingCriteria, OnboardingStep> f41179y1;

    private void P2() {
        if (d.p(getContext())) {
            this.f41178x1.u();
            dismiss();
            return;
        }
        Z2();
        this.f41177v1.f53225f.O();
        this.f41177v1.f53226g.O();
    }

    private void Q2() {
        if (d.p(getContext())) {
            this.f41178x1.W(true);
            this.f41178x1.X();
            dismiss();
            return;
        }
        Z2();
        this.f41177v1.f53225f.setInProgress(false);
    }

    private void R2() {
        U1(Boolean.FALSE);
        Boolean bool = Boolean.TRUE;
        s2(bool);
        i2(bool);
        a2(false);
        S1(Integer.valueOf(c.f.mp_iot_fragment_iot_device_inherit));
    }

    private void S2() {
        g.g(this.f41177v1.f53223d).m(true);
        if (this.f41178x1.K() || !this.f41178x1.F() || this.f41178x1.I()) {
            this.f41177v1.f53223d.setText(getString(c.i.mp_iot_quicksetup_device_inherit_title));
            this.f41177v1.f53221b.setText(c.i.mp_iot_quicksetup_device_inherit_detail);
            this.f41177v1.f53225f.setDefaultText((CharSequence) getString(c.i.mp_iot_quicksetup_device_inherit_keep));
            this.f41177v1.f53226g.setVisibility(0);
        } else {
            this.f41177v1.f53223d.setText(c.i.mp_iot_quicksetup_device_inherit_another_account_title);
            this.f41177v1.f53221b.setText(c.i.mp_iot_quicksetup_device_inherit_another_account_detail);
            this.f41177v1.f53225f.setDefaultText((CharSequence) getString(c.i.mp_iot_quicksetup_device_inherit_reset_setting));
            this.f41177v1.f53226g.setVisibility(8);
            this.f41177v1.f53222c.setVisibility(0);
            if (!(this.f41178x1.h() == null || this.f41178x1.h().getDeviceContext() == null || this.f41178x1.h().getDeviceContext().getBoundEmail() == null)) {
                this.f41177v1.f53222c.setText(getString(c.i.mp_iot_quicksetup_device_inherit_another_account_retention_configuration, this.f41178x1.h().getDeviceContext().getBoundEmail()));
                this.f41177v1.f53225f.setOnClickListener(new i(this));
                this.f41177v1.f53226g.setOnClickListener(new j(this));
                this.f41177v1.f53224e.setOnClickListener(new k(this));
            }
        }
        this.f41177v1.f53222c.setVisibility(8);
        this.f41177v1.f53225f.setOnClickListener(new i(this));
        this.f41177v1.f53226g.setOnClickListener(new j(this));
        this.f41177v1.f53224e.setOnClickListener(new k(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T2(View view) {
        if (this.V1 == null) {
            this.V1 = new sb.c();
        }
        if (!this.V1.b(sb.d.b("com/tplink/apps/feature/smart/onboarding/view/step/devicesetting/IoTKasaDeviceInheritFragment", "lambda$initView$1", new Object[]{view}))) {
            if (this.f41178x1.I()) {
                Q2();
            } else {
                P2();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U2(View view) {
        if (this.V1 == null) {
            this.V1 = new sb.c();
        }
        if (!this.V1.b(sb.d.b("com/tplink/apps/feature/smart/onboarding/view/step/devicesetting/IoTKasaDeviceInheritFragment", "lambda$initView$2", new Object[]{view}))) {
            P2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V2(View view) {
        e<IoTOnboardingCriteria, OnboardingStep> eVar;
        if (this.V1 == null) {
            this.V1 = new sb.c();
        }
        if (!this.V1.b(sb.d.b("com/tplink/apps/feature/smart/onboarding/view/step/devicesetting/IoTKasaDeviceInheritFragment", "lambda$initView$3", new Object[]{view})) && (eVar = this.f41179y1) != null) {
            eVar.s();
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ boolean W2(DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
        return i10 == 4 && keyEvent.getAction() == 1;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X2(DialogInterface dialogInterface, int i10) {
        startActivity(new Intent("android.settings.WIFI_SETTINGS"));
    }

    public static IoTKasaDeviceInheritFragment Y2() {
        return new IoTKasaDeviceInheritFragment();
    }

    private void a3() {
    }

    public void L1(@NotNull View view, @Nullable Bundle bundle) {
        super.L1(view, bundle);
        this.f41177v1 = t.a(view);
        this.f41178x1 = (IoTDeviceCommunicationViewModel) new w0(requireActivity()).a(IoTDeviceCommunicationViewModel.class);
        S2();
        a3();
    }

    /* access modifiers changed from: protected */
    public void Z2() {
        View inflate = LayoutInflater.from(getContext()).inflate(c.f.mp_iot_layout_top_image_dlg, (ViewGroup) null);
        ((ImageView) inflate.findViewById(c.d.description_iv)).setImageResource(c.h.mp_iot_ill_wifi_permission);
        ((TextView) inflate.findViewById(c.d.description_title_tv)).setText(c.i.mp_iot_quicksetup_no_wifi_open);
        ((TextView) inflate.findViewById(c.d.description_tips_tv)).setText(c.i.mp_iot_quicksetup_enable_wifi_tips);
        new b(requireContext()).M(inflate).r(c.k.common_cancel, (DialogInterface.OnClickListener) null).B(c.i.mp_iot_quicksetup_turn_on_wifi, new m(this)).a().show();
    }

    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        if (context instanceof e) {
            this.f41179y1 = (e) context;
        }
    }

    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        R2();
    }

    @NonNull
    public Dialog onCreateDialog(@androidx.annotation.Nullable Bundle bundle) {
        a aVar = new a(requireContext(), getTheme());
        aVar.setOnKeyListener(new l());
        return aVar;
    }
}
