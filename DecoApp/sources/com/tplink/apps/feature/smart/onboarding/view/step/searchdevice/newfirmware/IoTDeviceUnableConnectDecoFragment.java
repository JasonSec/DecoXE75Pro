package com.tplink.apps.feature.smart.onboarding.view.step.searchdevice.newfirmware;

import android.content.ActivityNotFoundException;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingCriteria;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep;
import com.tplink.apps.feature.smart.onboarding.view.step.IoTBaseFragment;
import com.tplink.apps.feature.smart.onboarding.viewmodel.IoTDeviceNewFirmwareSearchViewModel;
import com.tplink.design.text.TPTextViewDrawable;
import com.tplink.design.util.accessibility.g;
import com.tplink.libtpwifi.l;
import pb.b;
import sb.c;
import sb.d;
import y8.t0;

public class IoTDeviceUnableConnectDecoFragment extends IoTBaseFragment<t0, IoTDeviceNewFirmwareSearchViewModel> {

    /* renamed from: q  reason: collision with root package name */
    public static final String f41524q = "inner_error_code";

    /* renamed from: r  reason: collision with root package name */
    private static final int f41525r = 1;

    /* renamed from: s  reason: collision with root package name */
    private static final String f41526s = "FeedbackType";

    /* renamed from: n  reason: collision with root package name */
    private b f41527n;

    /* renamed from: o  reason: collision with root package name */
    private int f41528o = 1;

    /* renamed from: p  reason: collision with root package name */
    private c f41529p;

    class a extends ClickableSpan {
        a() {
        }

        public void onClick(View view) {
            Bundle bundle = new Bundle();
            bundle.putInt("FeedbackType", 1);
            IoTDeviceUnableConnectDecoFragment.this.V0("tplink://modular.platform/feature/account/feedback", bundle, (Integer) null);
        }

        public void updateDrawState(@NonNull TextPaint textPaint) {
            textPaint.setUnderlineText(true);
            textPaint.setColor(IoTDeviceUnableConnectDecoFragment.this.getResources().getColor(IoTDeviceUnableConnectDecoFragment.this.B0(16842907)));
        }
    }

    interface b {
        void a();
    }

    private SpannableString G1() {
        String string = getString(c.i.mp_iot_quicksetup_common_contact_us_end);
        SpannableString spannableString = new SpannableString(string);
        spannableString.setSpan(new a(), 0, string.length(), 33);
        return spannableString;
    }

    private SpannableString H1() {
        return com.tplink.apps.extensions.spannable.a.H().r(requireContext(), c.i.mp_iot_quicksetup_failed_to_find_check_blocklist_place_holder_deny, e7.c.b(requireContext()), true, B0(16842907), B0(b.c.textColorLinkVariant), new f(this));
    }

    private SpannableString I1() {
        String string = getString(c.i.mp_iot_m6_setting_setting_wifi);
        String string2 = getString(c.i.mp_iot_quicksetup_check_deco_enable);
        int indexOf = string2.indexOf(string);
        int length = indexOf + string.length();
        return (indexOf <= 0 || length <= 0) ? new SpannableString(string2) : com.tplink.apps.extensions.spannable.a.H().s(getContext(), string2, indexOf, length, true, B0(16842907), B0(b.c.textColorLinkVariant), new g(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J1(View view) {
        T0("tplink://modular.platform/feature/client/client_block_list");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K1(View view) {
        T0("tplink://modular.platform/feature/more/wireless_home");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L1(View view) {
        b bVar;
        if (this.f41529p == null) {
            this.f41529p = new sb.c();
        }
        if (!this.f41529p.b(d.b("com/tplink/apps/feature/smart/onboarding/view/step/searchdevice/newfirmware/IoTDeviceUnableConnectDecoFragment", "lambda$initView$0", new Object[]{view}))) {
            if (!F1()) {
                R1();
            } else if (this.f41095m != null && (bVar = this.f41527n) != null) {
                bVar.a();
                this.f41095m.e();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M1(View view) {
        if (this.f41529p == null) {
            this.f41529p = new sb.c();
        }
        if (!this.f41529p.b(d.b("com/tplink/apps/feature/smart/onboarding/view/step/searchdevice/newfirmware/IoTDeviceUnableConnectDecoFragment", "lambda$initView$1", new Object[]{view}))) {
            this.f41095m.s();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N1(View view) {
        if (this.f41529p == null) {
            this.f41529p = new sb.c();
        }
        if (!this.f41529p.b(d.b("com/tplink/apps/feature/smart/onboarding/view/step/searchdevice/newfirmware/IoTDeviceUnableConnectDecoFragment", "lambda$initView$2", new Object[]{view}))) {
            this.f41095m.s();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O1(DialogInterface dialogInterface, int i10) {
        S1();
    }

    public static IoTDeviceUnableConnectDecoFragment P1(b bVar, int i10, com.tplink.apps.design.view.flow.c<IoTOnboardingCriteria, OnboardingStep> cVar) {
        IoTDeviceUnableConnectDecoFragment ioTDeviceUnableConnectDecoFragment = new IoTDeviceUnableConnectDecoFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("inner_error_code", i10);
        com.tplink.apps.design.view.flow.content.b.g(bundle, cVar);
        ioTDeviceUnableConnectDecoFragment.Q1(bVar);
        ioTDeviceUnableConnectDecoFragment.setArguments(bundle);
        return ioTDeviceUnableConnectDecoFragment;
    }

    private void S1() {
        if (l.s().B()) {
            z0();
        } else if (Build.VERSION.SDK_INT >= 29) {
            try {
                startActivity(new Intent("android.settings.panel.action.WIFI"));
            } catch (ActivityNotFoundException unused) {
                startActivity(new Intent("android.settings.WIFI_SETTINGS"));
            }
        } else {
            l.s().C();
        }
    }

    /* access modifiers changed from: protected */
    /* renamed from: E1 */
    public t0 q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return t0.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public boolean F1() {
        return com.tplink.apps.feature.smart.onboarding.bean.d.p(getContext());
    }

    /* access modifiers changed from: protected */
    @Nullable
    public String L0() {
        if (1 == this.f41528o) {
            return this.f41093k.isTapoDevice() ? "TapoOnBoardingConnectNetworkFailed" : "KasaOnBoardingConnectNetworkFailed";
        }
        return null;
    }

    public void Q1(b bVar) {
        this.f41527n = bVar;
    }

    /* access modifiers changed from: protected */
    public void R1() {
        View inflate = LayoutInflater.from(getContext()).inflate(c.f.mp_iot_layout_top_image_dlg, (ViewGroup) null);
        ((ImageView) inflate.findViewById(c.d.description_iv)).setImageResource(c.h.mp_iot_ill_wifi_permission);
        ((TextView) inflate.findViewById(c.d.description_title_tv)).setText(c.i.mp_iot_quicksetup_no_wifi_open);
        ((TextView) inflate.findViewById(c.d.description_tips_tv)).setText(c.i.mp_iot_quicksetup_enable_wifi_tips);
        new x2.b(requireContext()).M(inflate).r(c.k.common_cancel, (DialogInterface.OnClickListener) null).B(c.i.mp_iot_quicksetup_turn_on_wifi, new h(this)).a().show();
    }

    /* access modifiers changed from: protected */
    public Class<IoTDeviceNewFirmwareSearchViewModel> p1() {
        return IoTDeviceNewFirmwareSearchViewModel.class;
    }

    /* access modifiers changed from: protected */
    public void q1() {
        if (getArguments() != null && getArguments().containsKey("inner_error_code")) {
            this.f41528o = getArguments().getInt("inner_error_code", 1);
        }
    }

    /* access modifiers changed from: protected */
    public void r1() {
        TPTextViewDrawable tPTextViewDrawable;
        int i10;
        j1(((t0) this.f28066b).f53237k);
        g.g(((t0) this.f28066b).f53236j).m(true);
        ((t0) this.f28066b).f53238l.setOnClickListener(new i(this));
        ((t0) this.f28066b).f53229c.setText(getString(c.k.quicksetup_common_contact_us_problem));
        ((t0) this.f28066b).f53229c.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
        ((t0) this.f28066b).f53229c.append(G1());
        ((t0) this.f28066b).f53229c.setMovementMethod(LinkMovementMethod.getInstance());
        int i11 = this.f41528o;
        if (i11 == 2) {
            ((t0) this.f28066b).f53238l.setText(c.k.common_exit);
            ((t0) this.f28066b).f53238l.setOnClickListener(new j(this));
            tPTextViewDrawable = ((t0) this.f28066b).f53231e;
            i10 = c.i.mp_iot_need_update_tapo_firmware;
        } else if (i11 == 5) {
            ((t0) this.f28066b).f53238l.setText(c.k.common_exit);
            ((t0) this.f28066b).f53238l.setOnClickListener(new k(this));
            tPTextViewDrawable = ((t0) this.f28066b).f53231e;
            i10 = c.i.mp_iot_need_update_kasa_firmware;
        } else {
            ((t0) this.f28066b).f53233g.setText(H1());
            ((t0) this.f28066b).f53233g.setMovementMethod(LinkMovementMethod.getInstance());
            ((t0) this.f28066b).f53234h.setText(I1());
            ((t0) this.f28066b).f53234h.setMovementMethod(LinkMovementMethod.getInstance());
            return;
        }
        tPTextViewDrawable.setText(i10);
        ((t0) this.f28066b).f53233g.setVisibility(8);
        ((t0) this.f28066b).f53234h.setVisibility(8);
        ((t0) this.f28066b).f53232f.setVisibility(8);
    }

    /* access modifiers changed from: protected */
    public void v1() {
    }
}
