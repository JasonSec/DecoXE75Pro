package com.tplink.apps.feature.smart.onboarding.view.step.searchdevice.newfirmware;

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
import com.tplink.apps.design.view.flow.content.b;
import com.tplink.apps.design.view.flow.template.e;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingCriteria;
import com.tplink.apps.feature.smart.onboarding.bean.d;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep;
import com.tplink.apps.feature.smart.onboarding.viewmodel.IoTDeviceNewFirmwareSearchViewModel;
import com.tplink.design.util.accessibility.g;
import dagger.hilt.android.AndroidEntryPoint;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import y8.t;

@AndroidEntryPoint
public class IoTTapoDeviceInheritFragment extends a {
    private e<IoTOnboardingCriteria, OnboardingStep> V1;

    /* renamed from: b2  reason: collision with root package name */
    private c f41531b2;

    /* renamed from: v1  reason: collision with root package name */
    private t f41532v1;

    /* renamed from: x1  reason: collision with root package name */
    private IoTDeviceNewFirmwareSearchViewModel f41533x1;

    /* renamed from: y1  reason: collision with root package name */
    protected com.tplink.apps.design.view.flow.c<IoTOnboardingCriteria, OnboardingStep> f41534y1;

    private void P2() {
        if (d.p(getContext())) {
            if (this.V1 != null) {
                this.f41534y1.b().setInherit(false);
                this.f41534y1.b().setFoundDeviceIdList(this.f41533x1.A());
                this.V1.V(this.f41534y1);
                this.V1.l();
            }
            dismiss();
            return;
        }
        b3();
        this.f41532v1.f53225f.O();
        this.f41532v1.f53226g.O();
    }

    private void Q2() {
        this.f41534y1 = b.d(getArguments(), IoTOnboardingCriteria.class, OnboardingStep.class);
    }

    private void R2() {
        if (d.p(getContext())) {
            if (this.V1 != null) {
                this.f41534y1.b().setInherit(true);
                this.f41534y1.b().setFoundDeviceIdList(this.f41533x1.A());
                this.V1.V(this.f41534y1);
                this.V1.l();
            }
            dismiss();
            return;
        }
        b3();
        this.f41532v1.f53225f.setInProgress(false);
    }

    private void S2() {
        U1(Boolean.FALSE);
        Boolean bool = Boolean.TRUE;
        s2(bool);
        i2(bool);
        a2(false);
        S1(Integer.valueOf(c.f.mp_iot_fragment_iot_device_inherit));
    }

    private void T2() {
        g.g(this.f41532v1.f53223d).m(true);
        this.f41532v1.f53223d.setText(getString(c.i.mp_iot_quicksetup_device_inherit_title));
        this.f41532v1.f53221b.setText(c.i.mp_iot_quicksetup_device_inherit_detail);
        this.f41532v1.f53225f.setDefaultText((CharSequence) getString(c.i.mp_iot_quicksetup_device_inherit_keep));
        this.f41532v1.f53226g.setVisibility(0);
        this.f41532v1.f53222c.setVisibility(8);
        this.f41532v1.f53225f.setOnClickListener(new l(this));
        this.f41532v1.f53226g.setOnClickListener(new m(this));
        this.f41532v1.f53224e.setOnClickListener(new n(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U2(View view) {
        if (this.f41531b2 == null) {
            this.f41531b2 = new sb.c();
        }
        if (!this.f41531b2.b(sb.d.b("com/tplink/apps/feature/smart/onboarding/view/step/searchdevice/newfirmware/IoTTapoDeviceInheritFragment", "lambda$initView$1", new Object[]{view}))) {
            R2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V2(View view) {
        if (this.f41531b2 == null) {
            this.f41531b2 = new sb.c();
        }
        if (!this.f41531b2.b(sb.d.b("com/tplink/apps/feature/smart/onboarding/view/step/searchdevice/newfirmware/IoTTapoDeviceInheritFragment", "lambda$initView$2", new Object[]{view}))) {
            P2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W2(View view) {
        e<IoTOnboardingCriteria, OnboardingStep> eVar;
        if (this.f41531b2 == null) {
            this.f41531b2 = new sb.c();
        }
        if (!this.f41531b2.b(sb.d.b("com/tplink/apps/feature/smart/onboarding/view/step/searchdevice/newfirmware/IoTTapoDeviceInheritFragment", "lambda$initView$3", new Object[]{view})) && (eVar = this.V1) != null) {
            eVar.s();
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ boolean X2(DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
        return i10 == 4 && keyEvent.getAction() == 1;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y2(DialogInterface dialogInterface, int i10) {
        startActivity(new Intent("android.settings.WIFI_SETTINGS"));
    }

    public static IoTTapoDeviceInheritFragment Z2(com.tplink.apps.design.view.flow.c<IoTOnboardingCriteria, OnboardingStep> cVar) {
        Bundle bundle = new Bundle();
        b.g(bundle, cVar);
        IoTTapoDeviceInheritFragment ioTTapoDeviceInheritFragment = new IoTTapoDeviceInheritFragment();
        ioTTapoDeviceInheritFragment.setArguments(bundle);
        return ioTTapoDeviceInheritFragment;
    }

    public void L1(@NotNull View view, @Nullable Bundle bundle) {
        super.L1(view, bundle);
        this.f41532v1 = t.a(view);
        T2();
        this.f41533x1 = (IoTDeviceNewFirmwareSearchViewModel) new w0(requireActivity()).a(IoTDeviceNewFirmwareSearchViewModel.class);
    }

    /* access modifiers changed from: protected */
    public void a3() {
        Q2();
    }

    /* access modifiers changed from: protected */
    public void b3() {
        View inflate = LayoutInflater.from(getContext()).inflate(c.f.mp_iot_layout_top_image_dlg, (ViewGroup) null);
        ((ImageView) inflate.findViewById(c.d.description_iv)).setImageResource(c.h.mp_iot_ill_wifi_permission);
        ((TextView) inflate.findViewById(c.d.description_title_tv)).setText(c.i.mp_iot_quicksetup_no_wifi_open);
        ((TextView) inflate.findViewById(c.d.description_tips_tv)).setText(c.i.mp_iot_quicksetup_enable_wifi_tips);
        new x2.b(requireContext()).M(inflate).r(c.k.common_cancel, (DialogInterface.OnClickListener) null).B(c.i.mp_iot_quicksetup_turn_on_wifi, new p(this)).a().show();
    }

    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        if (context instanceof e) {
            this.V1 = (e) context;
        }
    }

    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        S2();
        a3();
    }

    @NonNull
    public Dialog onCreateDialog(@androidx.annotation.Nullable Bundle bundle) {
        a aVar = new a(requireContext(), getTheme());
        aVar.setOnKeyListener(new o());
        return aVar;
    }
}
