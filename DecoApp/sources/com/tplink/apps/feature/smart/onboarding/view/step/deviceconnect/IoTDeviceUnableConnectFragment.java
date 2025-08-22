package com.tplink.apps.feature.smart.onboarding.view.step.deviceconnect;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.apps.design.c;
import com.tplink.apps.design.view.flow.template.e;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingCriteria;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingDeviceModel;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep;
import com.tplink.apps.feature.smart.onboarding.view.step.IoTBaseFragment;
import com.tplink.apps.feature.smart.onboarding.viewmodel.IoTDeviceConnectViewModel;
import com.tplink.design.snackbar.TPSnackBar;
import com.tplink.design.text.TPTextViewDrawable;
import com.tplink.design.util.accessibility.g;
import com.tplink.libtpwifi.l;
import pb.b;
import sb.c;
import sb.d;
import y8.u0;

public class IoTDeviceUnableConnectFragment extends IoTBaseFragment<u0, IoTDeviceConnectViewModel> {

    /* renamed from: q  reason: collision with root package name */
    public static final String f41099q = "XP2ePdLatwg";

    /* renamed from: r  reason: collision with root package name */
    public static final String f41100r = "inner_error_code";

    /* renamed from: s  reason: collision with root package name */
    private static final int f41101s = 1;

    /* renamed from: t  reason: collision with root package name */
    private static final String f41102t = "FeedbackType";

    /* renamed from: n  reason: collision with root package name */
    private b f41103n;

    /* renamed from: o  reason: collision with root package name */
    private int f41104o = 1;

    /* renamed from: p  reason: collision with root package name */
    private c f41105p;

    class a extends ClickableSpan {
        a() {
        }

        public void onClick(View view) {
            Bundle bundle = new Bundle();
            bundle.putInt("FeedbackType", 1);
            IoTDeviceUnableConnectFragment.this.V0("tplink://modular.platform/feature/account/feedback", bundle, (Integer) null);
        }

        public void updateDrawState(@NonNull TextPaint textPaint) {
            textPaint.setUnderlineText(true);
            textPaint.setColor(IoTDeviceUnableConnectFragment.this.getResources().getColor(IoTDeviceUnableConnectFragment.this.B0(16842907)));
        }
    }

    public interface b {
        void a();
    }

    private void G1(TextView textView) {
        int i10;
        if (textView != null) {
            IoTOnboardingDeviceModel ioTOnboardingDeviceModel = this.f41093k;
            if (ioTOnboardingDeviceModel == IoTOnboardingDeviceModel.P125 || ioTOnboardingDeviceModel == IoTOnboardingDeviceModel.P125M || ioTOnboardingDeviceModel == IoTOnboardingDeviceModel.TP15) {
                i10 = c.i.mp_iot_quicksetup_no_find_plug_check_blink_orange_and_blue_color;
            } else if (ioTOnboardingDeviceModel == IoTOnboardingDeviceModel.P300) {
                i10 = c.i.mp_iot_quicksetup_no_find_plug_check_blink_white_and_orange_color;
            } else {
                return;
            }
            textView.setText(i10);
        }
    }

    private SpannableString I1() {
        String string = getString(c.i.mp_iot_quicksetup_common_contact_us_end);
        SpannableString spannableString = new SpannableString(string);
        spannableString.setSpan(new a(), 0, string.length(), 33);
        return spannableString;
    }

    private SpannableString J1(String str) {
        return com.tplink.apps.extensions.spannable.a.H().x(requireContext(), c.i.mp_iot_quicksetup_fail_faq_tips, getString(c.i.mp_iot_quicksetup_video_guide), getString(c.i.mp_iot_trouble_shooting_contact_us), true, B0(16842907), B0(b.c.textColorLinkVariant), new i(this), new j(this, str));
    }

    private void M1() {
        if (this.f41093k.isBleSupported()) {
            ViewStub viewStub = (ViewStub) ((u0) this.f28066b).getRoot().findViewById(c.d.ble_connect_device);
            if (viewStub != null) {
                viewStub.inflate();
                G1((TextView) ((u0) this.f28066b).getRoot().findViewById(c.d.reset_tips_tv));
            }
        } else if (this.f41093k.getNoFindDeviceTipLayoutRes() > 0) {
            ViewStub viewStub2 = (ViewStub) ((u0) this.f28066b).getRoot().findViewById(c.d.wifi_connect_device);
            viewStub2.setLayoutResource(this.f41093k.getNoFindDeviceTipLayoutRes());
            View inflate = viewStub2.inflate();
            TPTextViewDrawable tPTextViewDrawable = (TPTextViewDrawable) inflate.findViewById(c.d.connect_device_network);
            LinearLayout linearLayout = (LinearLayout) inflate.findViewById(c.d.layout_reset);
            if (!((IoTDeviceConnectViewModel) this.f41092j).N()) {
                linearLayout.setVisibility(8);
            }
            if (tPTextViewDrawable != null) {
                String iotDeviceSSID = this.f41093k.getIotDeviceSSID();
                tPTextViewDrawable.setText(getString(c.i.mp_iot_quicksetup_make_sure_phone_connect_device, iotDeviceSSID));
            }
        }
    }

    private void N1() {
        ((u0) this.f28066b).f53265k.setText(c.k.common_exit);
        ((u0) this.f28066b).f53265k.setOnClickListener(new f(this));
        ViewStub viewStub = (ViewStub) ((u0) this.f28066b).getRoot().findViewById(c.d.need_update_deco_firmware);
        if (viewStub != null) {
            viewStub.inflate();
        }
    }

    private void O1() {
        ((u0) this.f28066b).f53265k.setText(c.k.common_exit);
        ((u0) this.f28066b).f53265k.setOnClickListener(new g(this));
        ViewStub viewStub = (ViewStub) ((u0) this.f28066b).getRoot().findViewById(c.d.need_update_tapo_firmware);
        if (viewStub != null) {
            viewStub.inflate();
            ((TPTextViewDrawable) ((u0) this.f28066b).getRoot().findViewById(c.d.tips_tvd)).setText(c.i.mp_iot_need_update_kasa_firmware);
        }
    }

    private void P1() {
        ((u0) this.f28066b).f53265k.setText(c.k.common_exit);
        ((u0) this.f28066b).f53265k.setOnClickListener(new h(this));
        ViewStub viewStub = (ViewStub) ((u0) this.f28066b).getRoot().findViewById(c.d.need_update_tapo_firmware);
        if (viewStub != null) {
            viewStub.inflate();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q1(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("FeedbackType", 1);
        V0("tplink://modular.platform/feature/account/feedback", bundle, (Integer) null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R1(String str, View view) {
        L1(str);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S1(View view) {
        if (this.f41105p == null) {
            this.f41105p = new sb.c();
        }
        if (!this.f41105p.b(d.b("com/tplink/apps/feature/smart/onboarding/view/step/deviceconnect/IoTDeviceUnableConnectFragment", "lambda$initView$0", new Object[]{view}))) {
            if (this.f41093k.isBleSupported() || H1()) {
                e<IoTOnboardingCriteria, OnboardingStep> eVar = this.f41095m;
                if (eVar != null && this.f41103n != null) {
                    eVar.e();
                    this.f41103n.a();
                    return;
                }
                return;
            }
            a2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T1(View view) {
        if (this.f41105p == null) {
            this.f41105p = new sb.c();
        }
        if (!this.f41105p.b(d.b("com/tplink/apps/feature/smart/onboarding/view/step/deviceconnect/IoTDeviceUnableConnectFragment", "lambda$initViewForUpdateDecoFirmware$1", new Object[]{view}))) {
            this.f41095m.s();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U1(View view) {
        if (this.f41105p == null) {
            this.f41105p = new sb.c();
        }
        if (!this.f41105p.b(d.b("com/tplink/apps/feature/smart/onboarding/view/step/deviceconnect/IoTDeviceUnableConnectFragment", "lambda$initViewForUpdateKasaFirmware$2", new Object[]{view}))) {
            this.f41095m.s();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V1(View view) {
        if (this.f41105p == null) {
            this.f41105p = new sb.c();
        }
        if (!this.f41105p.b(d.b("com/tplink/apps/feature/smart/onboarding/view/step/deviceconnect/IoTDeviceUnableConnectFragment", "lambda$initViewForUpdateTapoFirmware$3", new Object[]{view}))) {
            this.f41095m.s();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W1(DialogInterface dialogInterface, int i10) {
        b2();
    }

    public static IoTDeviceUnableConnectFragment X1(com.tplink.apps.design.view.flow.c<IoTOnboardingCriteria, OnboardingStep> cVar, b bVar) {
        return Y1(cVar, bVar, 1);
    }

    public static IoTDeviceUnableConnectFragment Y1(com.tplink.apps.design.view.flow.c<IoTOnboardingCriteria, OnboardingStep> cVar, b bVar, int i10) {
        Bundle bundle = new Bundle();
        bundle.putInt("inner_error_code", i10);
        com.tplink.apps.design.view.flow.content.b.g(bundle, cVar);
        IoTDeviceUnableConnectFragment ioTDeviceUnableConnectFragment = new IoTDeviceUnableConnectFragment();
        ioTDeviceUnableConnectFragment.Z1(bVar);
        ioTDeviceUnableConnectFragment.setArguments(bundle);
        return ioTDeviceUnableConnectFragment;
    }

    private void b2() {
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
    /* renamed from: F1 */
    public u0 q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return u0.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public boolean H1() {
        return com.tplink.apps.feature.smart.onboarding.bean.d.p(getContext());
    }

    public void K1(Activity activity, String str) {
        if (activity != null && !activity.isDestroyed() && !activity.isFinishing()) {
            try {
                activity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
            } catch (Exception unused) {
                TPSnackBar.u(getString(c.k.common_failed), ((u0) this.f28066b).getRoot());
            }
        }
    }

    /* access modifiers changed from: protected */
    @Nullable
    public String L0() {
        int i10 = this.f41104o;
        return i10 == 3 ? "IoTOnBoardingNeedupdateDecoFwForKLAP" : (i10 == 2 || i10 == 5) ? "IoTOnBoardingNeedupdateIoTFwForKLAP" : ((IoTDeviceConnectViewModel) this.f41092j).N() ? "TapoOnBoardingSearchSmartDeviceFailed" : "KasaOnBoardingSearchSmartDeviceFailed";
    }

    public void L1(String str) {
        if (getActivity() != null && !getActivity().isDestroyed() && !getActivity().isFinishing()) {
            try {
                getActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("vnd.youtube:" + str)));
            } catch (Exception unused) {
                K1(getActivity(), "http://www.youtube.com/watch?v=" + str);
            }
        }
    }

    public void Z1(b bVar) {
        this.f41103n = bVar;
    }

    /* access modifiers changed from: protected */
    public void a2() {
        View inflate = LayoutInflater.from(getContext()).inflate(c.f.mp_iot_layout_top_image_dlg, (ViewGroup) null);
        ((ImageView) inflate.findViewById(c.d.description_iv)).setImageResource(c.h.mp_iot_ill_wifi_permission);
        ((TextView) inflate.findViewById(c.d.description_title_tv)).setText(c.i.mp_iot_quicksetup_no_wifi_open);
        ((TextView) inflate.findViewById(c.d.description_tips_tv)).setText(c.i.mp_iot_quicksetup_enable_wifi_tips);
        new x2.b(requireContext()).M(inflate).r(c.k.common_cancel, (DialogInterface.OnClickListener) null).B(c.i.mp_iot_quicksetup_turn_on_wifi, new e(this)).a().show();
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setHasOptionsMenu(true);
    }

    /* access modifiers changed from: protected */
    public Class<IoTDeviceConnectViewModel> p1() {
        return IoTDeviceConnectViewModel.class;
    }

    /* access modifiers changed from: protected */
    public void q1() {
        if (getArguments() != null && getArguments().containsKey("inner_error_code")) {
            this.f41104o = getArguments().getInt("inner_error_code", 1);
        }
    }

    /* access modifiers changed from: protected */
    public void r1() {
        j1(((u0) this.f28066b).f53264j);
        g.g(((u0) this.f28066b).f53263i).m(true);
        ((u0) this.f28066b).f53265k.setOnClickListener(new d(this));
        ((u0) this.f28066b).f53258d.setText(getString(c.k.quicksetup_common_contact_us_problem));
        ((u0) this.f28066b).f53258d.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
        ((u0) this.f28066b).f53258d.append(I1());
        ((u0) this.f28066b).f53258d.setMovementMethod(LinkMovementMethod.getInstance());
        if (this.f41093k != IoTOnboardingDeviceModel.P100 || !((IoTDeviceConnectViewModel) this.f41092j).M()) {
            ((u0) this.f28066b).f53258d.setVisibility(0);
            ((u0) this.f28066b).f53260f.setVisibility(8);
        } else {
            ((u0) this.f28066b).f53258d.setVisibility(8);
            ((u0) this.f28066b).f53260f.setVisibility(0);
            ((u0) this.f28066b).f53260f.setText(J1(f41099q));
        }
        ((u0) this.f28066b).f53260f.setClickable(true);
        ((u0) this.f28066b).f53260f.setMovementMethod(com.tplink.apps.extensions.spannable.a.H().I());
        int i10 = this.f41104o;
        if (i10 == 3) {
            N1();
        } else if (i10 == 2) {
            P1();
        } else if (i10 == 5) {
            O1();
        } else {
            M1();
        }
    }

    /* access modifiers changed from: protected */
    public void v1() {
    }
}
