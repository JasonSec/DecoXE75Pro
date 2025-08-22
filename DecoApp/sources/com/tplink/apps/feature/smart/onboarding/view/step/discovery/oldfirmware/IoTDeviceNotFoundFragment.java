package com.tplink.apps.feature.smart.onboarding.view.step.discovery.oldfirmware;

import android.content.DialogInterface;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.apps.design.c;
import com.tplink.apps.design.view.flow.template.e;
import com.tplink.apps.feature.smart.onboarding.adapter.o0;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingCriteria;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingDeviceModel;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep;
import com.tplink.apps.feature.smart.onboarding.view.step.IoTBaseFragment;
import com.tplink.apps.feature.smart.onboarding.viewmodel.IoTDeviceFoundViewModel;
import com.tplink.design.divider.MaterialDivider;
import com.tplink.design.util.accessibility.g;
import pb.b;
import sb.c;
import sb.d;
import x2.b;
import y8.x;

public class IoTDeviceNotFoundFragment extends IoTBaseFragment<x, IoTDeviceFoundViewModel> {

    /* renamed from: r  reason: collision with root package name */
    private static final int f41235r = 1;

    /* renamed from: s  reason: collision with root package name */
    private static final String f41236s = "FeedbackType";

    /* renamed from: t  reason: collision with root package name */
    private static final String f41237t = "CoordinatorReset";

    /* renamed from: u  reason: collision with root package name */
    private static final String f41238u = "IoTOnboardingDeviceModel";

    /* renamed from: n  reason: collision with root package name */
    private boolean f41239n = false;

    /* renamed from: o  reason: collision with root package name */
    private IoTOnboardingDeviceModel f41240o;

    /* renamed from: p  reason: collision with root package name */
    private x f41241p;

    /* renamed from: q  reason: collision with root package name */
    private c f41242q;

    class a extends ClickableSpan {
        a() {
        }

        public void onClick(View view) {
            Bundle bundle = new Bundle();
            bundle.putInt("FeedbackType", 1);
            IoTDeviceNotFoundFragment.this.V0("tplink://modular.platform/feature/account/feedback", bundle, (Integer) null);
        }

        public void updateDrawState(@NonNull TextPaint textPaint) {
            textPaint.setUnderlineText(true);
            textPaint.setColor(IoTDeviceNotFoundFragment.this.getResources().getColor(IoTDeviceNotFoundFragment.this.B0(16842907)));
        }
    }

    private SpannableString B1() {
        String string = getString(c.i.mp_iot_quicksetup_common_contact_us_end);
        SpannableString spannableString = new SpannableString(string);
        spannableString.setSpan(new a(), 0, string.length(), 33);
        return spannableString;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C1(View view) {
        e<IoTOnboardingCriteria, OnboardingStep> eVar;
        if (this.f41242q == null) {
            this.f41242q = new sb.c();
        }
        if (!this.f41242q.b(d.b("com/tplink/apps/feature/smart/onboarding/view/step/discovery/oldfirmware/IoTDeviceNotFoundFragment", "lambda$initView$0", new Object[]{view})) && (eVar = this.f41095m) != null) {
            eVar.t();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D1(DialogInterface dialogInterface, int i10) {
        ((IoTDeviceFoundViewModel) this.f41092j).p();
    }

    public static IoTDeviceNotFoundFragment E1(boolean z10, IoTOnboardingDeviceModel ioTOnboardingDeviceModel) {
        Bundle bundle = new Bundle();
        bundle.putBoolean(f41237t, z10);
        bundle.putSerializable(f41238u, ioTOnboardingDeviceModel);
        IoTDeviceNotFoundFragment ioTDeviceNotFoundFragment = new IoTDeviceNotFoundFragment();
        ioTDeviceNotFoundFragment.setArguments(bundle);
        return ioTDeviceNotFoundFragment;
    }

    private void F1(CharSequence charSequence) {
        ((x) this.f28066b).f53308c.setText(charSequence);
    }

    private void G1(String str) {
        b bVar = new b(requireContext());
        int i10 = 0;
        bVar.n(str).B(c.k.common_remove_all, new l(this)).d(false);
        View inflate = LayoutInflater.from(requireContext()).inflate(c.f.mp_iot_iotdevice_to_be_removed_list, (ViewGroup) null);
        RecyclerView recyclerView = (RecyclerView) inflate.findViewById(c.d.iotdevice_to_be_removed_list_rv);
        MaterialDivider materialDivider = (MaterialDivider) inflate.findViewById(c.d.iotdevice_to_be_removed_list_divider);
        ((ConstraintLayout.b) recyclerView.getLayoutParams()).height = getResources().getDimensionPixelOffset(b.f.tpds_all_dp_64) * 3;
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(requireContext(), 1, false);
        linearLayoutManager.setOrientation(1);
        recyclerView.setLayoutManager(linearLayoutManager);
        o0 o0Var = new o0(((IoTDeviceFoundViewModel) this.f41092j).E(), ((IoTDeviceFoundViewModel) this.f41092j).B());
        if (((IoTDeviceFoundViewModel) this.f41092j).D() <= 0) {
            i10 = 8;
        }
        materialDivider.setVisibility(i10);
        recyclerView.setAdapter(o0Var);
        bVar.M(inflate).O();
    }

    private void H1() {
        String str;
        int w10 = ((IoTDeviceFoundViewModel) this.f41092j).w();
        String C = ((IoTDeviceFoundViewModel) this.f41092j).C();
        if (w10 == 2) {
            F1(getString(c.i.mp_iot_m6_iot_zigbee_coordinator_device_found, C));
            str = "CoordinatorResetCurrent";
        } else if (w10 == 3) {
            F1(getString(c.i.mp_iot_m6_iot_zigbee_coordinator_device_not_found));
            str = "CoordinatorResetNotFound";
        } else if (w10 == 4) {
            F1(getString(c.i.mp_iot_m6_iot_zigbee_coordinator_device_found, C));
            G1(getString(c.i.mp_iot_m6_iot_zigbee_coordinator_remove_zigbee, C));
            str = "CoordinatorResetHasZigbee";
        } else if (w10 == 5) {
            F1(getString(c.i.mp_iot_m6_iot_zigbee_coordinator_device_found, C));
            ((IoTDeviceFoundViewModel) this.f41092j).p();
            str = "CoordinatorResetNoZigbee";
        } else {
            return;
        }
        td.a.l(f41237t, str);
    }

    /* access modifiers changed from: protected */
    /* renamed from: A1 */
    public x q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        x d10 = x.d(layoutInflater, viewGroup, false);
        this.f41241p = d10;
        j1(d10.f53311f.f22378b);
        return this.f41241p;
    }

    /* access modifiers changed from: protected */
    @Nullable
    public String L0() {
        return "LocalDeviceSearchNoDevice";
    }

    public boolean m() {
        e<IoTOnboardingCriteria, OnboardingStep> eVar = this.f41095m;
        if (eVar == null) {
            return super.m();
        }
        eVar.s();
        return true;
    }

    /* access modifiers changed from: protected */
    public Class<IoTDeviceFoundViewModel> p1() {
        return IoTDeviceFoundViewModel.class;
    }

    /* access modifiers changed from: protected */
    public void q1() {
        if (getArguments() != null) {
            if (getArguments().containsKey(f41237t)) {
                this.f41239n = getArguments().getBoolean(f41237t);
            }
            if (getArguments().containsKey(f41238u)) {
                this.f41240o = (IoTOnboardingDeviceModel) getArguments().getSerializable(f41238u);
            }
        }
    }

    /* access modifiers changed from: protected */
    public void r1() {
        Button button;
        int i10;
        TextView textView;
        int i11;
        g.g(this.f41241p.f53309d).m(true);
        this.f41241p.f53311f.f22378b.setNavigationIcon(c.f.mp_svg_nav_cross);
        this.f41241p.f53311f.f22378b.setNavigationContentDescription(c.i.mp_iot_talkback_close);
        this.f41241p.f53310e.setOnClickListener(new m(this));
        if (this.f41239n) {
            H1();
        }
        IoTOnboardingDeviceModel ioTOnboardingDeviceModel = this.f41240o;
        if (ioTOnboardingDeviceModel == IoTOnboardingDeviceModel.PHILIPS_BRIDGE) {
            textView = this.f41241p.f53308c;
            i11 = c.i.mp_iot_smart_hue_bridge_not_found;
        } else if (ioTOnboardingDeviceModel == IoTOnboardingDeviceModel.PHILIPS_LIGHT) {
            textView = this.f41241p.f53308c;
            i11 = c.i.mp_iot_smart_hue_blight_not_found;
        } else {
            this.f41241p.f53308c.setText(c.i.mp_iot_smart_iot_device_not_found_content);
            button = this.f41241p.f53310e;
            i10 = c.k.iot_lights_scan_again_text;
            button.setText(i10);
            ((x) this.f28066b).f53307b.setText(getString(c.k.quicksetup_common_contact_us_problem));
            ((x) this.f28066b).f53307b.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            ((x) this.f28066b).f53307b.append(B1());
            ((x) this.f28066b).f53307b.setMovementMethod(LinkMovementMethod.getInstance());
            ((x) this.f28066b).f53307b.setVisibility(0);
        }
        textView.setText(i11);
        button = this.f41241p.f53310e;
        i10 = c.k.common_rescan;
        button.setText(i10);
        ((x) this.f28066b).f53307b.setText(getString(c.k.quicksetup_common_contact_us_problem));
        ((x) this.f28066b).f53307b.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
        ((x) this.f28066b).f53307b.append(B1());
        ((x) this.f28066b).f53307b.setMovementMethod(LinkMovementMethod.getInstance());
        ((x) this.f28066b).f53307b.setVisibility(0);
    }

    /* access modifiers changed from: protected */
    public void v1() {
    }
}
