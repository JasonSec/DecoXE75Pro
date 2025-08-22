package com.tplink.tpm5.component.more.voip.telephonydevice.view;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.a1;
import androidx.lifecycle.g0;
import androidx.lifecycle.w0;
import androidx.lifecycle.x;
import cj.u;
import com.google.android.material.bottomsheet.a;
import com.google.android.material.slider.Slider;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.apps.extensions.resource.k;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.topbar.TPTopBar;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.DeviceNumberBean;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.TelephonyDeviceBean;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result.DectDeviceResult;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result.PhoneDeviceResult;
import com.tplink.tpm5.util.talkback.b;
import gk.ws;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.d1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

public class TelephonyDeviceFragment extends BaseMvvmModalSheet<ws> implements TextWatcher, Slider.b {
    public static final String E4 = "phone_device";
    private static final String G5 = "device_name";
    public static final String M4 = "dect_device";
    private static final String M5 = "quick_set";
    private static final String S4 = "device_id";
    private TPTopBar E3;
    private c M3;
    private List<String> O2 = new ArrayList();
    private boolean V1;
    private TelephonyDeviceBean V2;

    /* renamed from: b2  reason: collision with root package name */
    private String f69086b2;

    /* renamed from: i2  reason: collision with root package name */
    private String f69087i2;

    /* renamed from: v2  reason: collision with root package name */
    private String f69088v2 = "";

    /* renamed from: w2  reason: collision with root package name */
    private String f69089w2 = "";

    /* renamed from: w3  reason: collision with root package name */
    private u f69090w3;

    /* renamed from: x2  reason: collision with root package name */
    private String f69091x2 = "";

    /* renamed from: y2  reason: collision with root package name */
    private List<String> f69092y2 = new ArrayList();

    private void M3() {
        h2(Boolean.valueOf(!((ws) this.Y).f86286b.toString().isEmpty() && (!(this.f69091x2.isEmpty() ? ((ws) this.Y).f86286b.getText().trim() : this.f69091x2).equals(this.V2.getName()) || !(this.f69089w2.isEmpty() ? this.V2.getOutgoingNumber() : this.f69089w2).equals(this.V2.getOutgoingNumber()) || !T3(this.O2.isEmpty() ? this.V2.getIncomingNumber() : this.O2, this.V2.getIncomingNumber()) || ((ws) this.Y).f86302r.getActionSwitch().isChecked() != this.V2.getVadSupport().booleanValue() || ((ws) this.Y).f86301q.getValue() != ((float) (this.V2.getSpeakerGain().intValue() + 28)) || ((ws) this.Y).f86293i.getValue() != ((float) (this.V2.getMicGain().intValue() + 28)))));
    }

    private void N3() {
        if (getArguments() != null) {
            this.V1 = getArguments().getBoolean(M5);
            this.f69086b2 = getArguments().getString("device_id");
            this.f69087i2 = getArguments().getString(G5);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0053, code lost:
        if (W0() != null) goto L_0x002c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0065, code lost:
        if (W0() != null) goto L_0x002c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x002a, code lost:
        if (W0() != null) goto L_0x002c;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void O3(java.lang.Integer r4) {
        /*
            r3 = this;
            r0 = 0
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            boolean r1 = r4.equals(r1)
            if (r1 == 0) goto L_0x000f
            r3.dismiss()
            goto L_0x0068
        L_0x000f:
            r1 = -4901(0xffffffffffffecdb, float:NaN)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            boolean r1 = r4.equals(r1)
            if (r1 == 0) goto L_0x0038
            android.app.Dialog r4 = r3.getDialog()
            r1 = 2131960671(0x7f13235f, float:1.9558017E38)
            java.lang.String r1 = r3.getString(r1)
            com.tplink.design.topbar.TPTopBar r2 = r3.W0()
            if (r2 == 0) goto L_0x0034
        L_0x002c:
            com.tplink.design.topbar.TPTopBar r0 = r3.W0()
            int r0 = r0.getMeasuredHeight()
        L_0x0034:
            nk.b.B(r4, r1, r0)
            goto L_0x0068
        L_0x0038:
            r1 = -4903(0xffffffffffffecd9, float:NaN)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            boolean r4 = r4.equals(r1)
            if (r4 == 0) goto L_0x0056
            android.app.Dialog r4 = r3.getDialog()
            r1 = 2131960683(0x7f13236b, float:1.9558042E38)
            java.lang.String r1 = r3.getString(r1)
            com.tplink.design.topbar.TPTopBar r2 = r3.W0()
            if (r2 == 0) goto L_0x0034
            goto L_0x002c
        L_0x0056:
            android.app.Dialog r4 = r3.getDialog()
            r1 = 2131953096(0x7f1305c8, float:1.9542653E38)
            java.lang.String r1 = r3.getString(r1)
            com.tplink.design.topbar.TPTopBar r2 = r3.W0()
            if (r2 == 0) goto L_0x0034
            goto L_0x002c
        L_0x0068:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.voip.telephonydevice.view.TelephonyDeviceFragment.O3(java.lang.Integer):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0053, code lost:
        if (W0() != null) goto L_0x002c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0065, code lost:
        if (W0() != null) goto L_0x002c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x002a, code lost:
        if (W0() != null) goto L_0x002c;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void P3(java.lang.Integer r4) {
        /*
            r3 = this;
            r0 = 0
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            boolean r1 = r4.equals(r1)
            if (r1 == 0) goto L_0x000f
            r3.dismiss()
            goto L_0x0068
        L_0x000f:
            r1 = -4831(0xffffffffffffed21, float:NaN)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            boolean r1 = r4.equals(r1)
            if (r1 == 0) goto L_0x0038
            android.app.Dialog r4 = r3.getDialog()
            r1 = 2131960671(0x7f13235f, float:1.9558017E38)
            java.lang.String r1 = r3.getString(r1)
            com.tplink.design.topbar.TPTopBar r2 = r3.W0()
            if (r2 == 0) goto L_0x0034
        L_0x002c:
            com.tplink.design.topbar.TPTopBar r0 = r3.W0()
            int r0 = r0.getMeasuredHeight()
        L_0x0034:
            nk.b.B(r4, r1, r0)
            goto L_0x0068
        L_0x0038:
            r1 = -4832(0xffffffffffffed20, float:NaN)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            boolean r4 = r4.equals(r1)
            if (r4 == 0) goto L_0x0056
            android.app.Dialog r4 = r3.getDialog()
            r1 = 2131960714(0x7f13238a, float:1.9558104E38)
            java.lang.String r1 = r3.getString(r1)
            com.tplink.design.topbar.TPTopBar r2 = r3.W0()
            if (r2 == 0) goto L_0x0034
            goto L_0x002c
        L_0x0056:
            android.app.Dialog r4 = r3.getDialog()
            r1 = 2131953096(0x7f1305c8, float:1.9542653E38)
            java.lang.String r1 = r3.getString(r1)
            com.tplink.design.topbar.TPTopBar r2 = r3.W0()
            if (r2 == 0) goto L_0x0034
            goto L_0x002c
        L_0x0068:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.voip.telephonydevice.view.TelephonyDeviceFragment.P3(java.lang.Integer):void");
    }

    private void Q3() {
        float f10;
        Slider slider;
        if (g.q(requireContext())) {
            slider = ((ws) this.Y).f86301q;
            f10 = 2.0f;
        } else {
            slider = ((ws) this.Y).f86301q;
            f10 = 1.0f;
        }
        slider.setStepSize(f10);
        ((ws) this.Y).f86293i.setStepSize(f10);
        T t10 = this.Y;
        R3(((ws) t10).f86297m, ((ws) t10).f86301q);
        T t11 = this.Y;
        R3(((ws) t11).f86289e, ((ws) t11).f86293i);
    }

    private void R3(TPConstraintCardView tPConstraintCardView, Slider slider) {
        g.g(tPConstraintCardView).s().r(new n0(this, slider)).q(R.string.voip_adjust_step_size_to_1_percent, getString(R.string.voip_adjust_step_size_to_1_percent), new o0(slider)).q(R.string.voip_adjust_step_size_to_5_percent, getString(R.string.voip_adjust_step_size_to_5_percent), new p0(slider)).q(R.string.voip_adjust_step_size_to_10_percent, getString(R.string.voip_adjust_step_size_to_10_percent), new q0(slider)).j(new z(this, slider)).c(new a0(this, slider));
    }

    private void S3() {
        ((ws) this.Y).f86286b.addTextChangedListener(this);
        ((ws) this.Y).f86301q.h(this);
        ((ws) this.Y).f86293i.h(this);
        ((ws) this.Y).f86295k.setOnClickListener(new i0(this));
        ((ws) this.Y).f86288d.setOnClickListener(new j0(this));
        ((ws) this.Y).f86302r.getActionSwitch().setOnUserCheckedChangeListener(new k0(this));
        ((ws) this.Y).f86296l.setOnClickListener(new l0(this));
        EditText editText = ((ws) this.Y).f86286b.getEditText();
        Objects.requireNonNull(editText);
        editText.setImeOptions(6);
        EditText editText2 = ((ws) this.Y).f86286b.getEditText();
        Objects.requireNonNull(editText2);
        editText2.setImeActionLabel(getString(R.string.common_save), 6);
        EditText editText3 = ((ws) this.Y).f86286b.getEditText();
        Objects.requireNonNull(editText3);
        editText3.setOnEditorActionListener(new m0(this));
    }

    private boolean T3(List<String> list, List<String> list2) {
        Collections.sort(list);
        Collections.sort(list2);
        return list.equals(list2);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String U3(Slider slider) {
        return g.s(getString(R.string.voip_speaker_gain), getString(R.string.mp_report_type_percent, Integer.valueOf((((int) slider.getValue()) * 100) / 40)));
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ d1 V3(Slider slider) {
        slider.setStepSize(0.4f);
        slider.setValue(((float) ((int) ((slider.getValue() * 10.0f) / 4.0f))) * 0.4f);
        return null;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ d1 W3(Slider slider) {
        slider.setStepSize(2.0f);
        slider.setValue((float) (((int) (slider.getValue() / 2.0f)) * 2));
        return null;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ d1 X3(Slider slider) {
        slider.setStepSize(4.0f);
        slider.setValue((float) (((int) (slider.getValue() / 4.0f)) * 4));
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ d1 Y3(Slider slider) {
        float value = slider.getValue() + slider.getStepSize();
        if (value <= 40.0f) {
            slider.setValue(value);
        }
        slider.announceForAccessibility(getString(R.string.mp_iot_brightness_slide_step, Integer.valueOf((((int) slider.getValue()) * 100) / 40)));
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ d1 Z3(Slider slider) {
        float value = slider.getValue() - slider.getStepSize();
        if (value >= 0.0f) {
            slider.setValue(value);
        }
        slider.announceForAccessibility(getString(R.string.mp_iot_brightness_slide_step, Integer.valueOf((((int) slider.getValue()) * 100) / 40)));
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a4(View view) {
        if (this.M3 == null) {
            this.M3 = new c();
        }
        if (!this.M3.b(d.b("com/tplink/tpm5/component/more/voip/telephonydevice/view/TelephonyDeviceFragment", "lambda$initView$1", new Object[]{view}))) {
            p4();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b4(View view) {
        if (this.M3 == null) {
            this.M3 = new c();
        }
        if (!this.M3.b(d.b("com/tplink/tpm5/component/more/voip/telephonydevice/view/TelephonyDeviceFragment", "lambda$initView$2", new Object[]{view}))) {
            o4();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c4(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (z11) {
            M3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d4(View view) {
        if (this.M3 == null) {
            this.M3 = new c();
        }
        if (!this.M3.b(d.b("com/tplink/tpm5/component/more/voip/telephonydevice/view/TelephonyDeviceFragment", "lambda$initView$4", new Object[]{view}))) {
            if (E4.equals(this.f69087i2)) {
                this.f69090w3.n0(this.V2.getPhoneId());
            } else if (M4.equals(this.f69087i2)) {
                this.f69090w3.m0(this.V2.getDectId());
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean e4(TextView textView, int i10, KeyEvent keyEvent) {
        if (6 != i10) {
            return false;
        }
        ((ws) this.Y).f86286b.clearFocus();
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean f4(DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
        if (i10 != 4 || keyEvent.getAction() != 1) {
            return false;
        }
        dismiss();
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g4(List list) {
        this.O2 = list;
        this.f69092y2 = list;
        M3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h4(DeviceNumberBean deviceNumberBean) {
        String numberId = deviceNumberBean.getNumberId();
        this.f69089w2 = numberId;
        this.f69088v2 = numberId;
        ((ws) this.Y).f86295k.setContentText("auto".equals(deviceNumberBean.getNumber()) ? getString(R.string.advanced_ipv6_address_type_auto) : deviceNumberBean.getNumber());
        M3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i4(Integer num) {
        this.E3.setEndOptionLoadingIndicatorVisible(num == null);
        if (num != null) {
            P3(num);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j4(Integer num) {
        this.E3.setEndOptionLoadingIndicatorVisible(num == null);
        if (num != null) {
            O3(num);
        }
    }

    public static TelephonyDeviceFragment k4(boolean z10, String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putBoolean(M5, z10);
        bundle.putString("device_id", str);
        bundle.putString(G5, str2);
        TelephonyDeviceFragment telephonyDeviceFragment = new TelephonyDeviceFragment();
        telephonyDeviceFragment.setArguments(bundle);
        return telephonyDeviceFragment;
    }

    /* access modifiers changed from: private */
    public void l4() {
        if (E4.equals(this.f69087i2)) {
            this.f69090w3.i0(new TelephonyDeviceBean(this.V2.getPhoneId(), (String) null, ((ws) this.Y).f86286b.getText().trim(), this.f69088v2, this.f69092y2, ((ws) this.Y).f86302r.getActionSwitch().isChecked(), m4((int) ((ws) this.Y).f86301q.getValue()), m4((int) ((ws) this.Y).f86293i.getValue())));
        } else if (M4.equals(this.f69087i2)) {
            this.f69090w3.f0(new TelephonyDeviceBean((String) null, this.V2.getDectId(), ((ws) this.Y).f86286b.getText().trim(), this.f69088v2, this.f69092y2, ((ws) this.Y).f86302r.getActionSwitch().isChecked(), m4((int) ((ws) this.Y).f86301q.getValue()), m4((int) ((ws) this.Y).f86293i.getValue())));
        }
        this.E3.setEndOptionLoadingIndicatorVisible(true);
    }

    private int m4(int i10) {
        return i10 - 28;
    }

    private int n4(int i10) {
        return i10 + 28;
    }

    private void o4() {
        IncomingCallsFragment C3 = IncomingCallsFragment.C3(new ArrayList(this.f69092y2), this.f69087i2);
        C3.show(getChildFragmentManager(), IncomingCallsFragment.class.getName());
        C3.w3(new y(this));
    }

    private void p4() {
        OutgoingCallsFragment C3 = OutgoingCallsFragment.C3(this.f69088v2, this.f69087i2);
        C3.show(getChildFragmentManager(), OutgoingCallsFragment.class.getName());
        C3.w3(new b0(this));
    }

    private void q4() {
        LiveData<Integer> B;
        x viewLifecycleOwner;
        g0 f0Var;
        if (E4.equals(this.f69087i2)) {
            this.f69090w3.D().j(getViewLifecycleOwner(), new c0(this));
            B = this.f69090w3.C();
            viewLifecycleOwner = getViewLifecycleOwner();
            f0Var = new d0(this);
        } else if (M4.equals(this.f69087i2)) {
            this.f69090w3.y().j(getViewLifecycleOwner(), new e0(this));
            B = this.f69090w3.B();
            viewLifecycleOwner = getViewLifecycleOwner();
            f0Var = new f0(this);
        } else {
            return;
        }
        B.j(viewLifecycleOwner, f0Var);
    }

    /* access modifiers changed from: private */
    public void r4(k<DectDeviceResult> kVar) {
        DectDeviceResult c10 = kVar != null ? kVar.c() : null;
        if (c10 != null && c10.getDectList() != null) {
            for (TelephonyDeviceBean next : c10.getDectList()) {
                if (next.getDectId().equals(this.f69086b2)) {
                    this.V2 = next;
                }
            }
            ((ws) this.Y).f86286b.setText(this.f69091x2.isEmpty() ? this.V2.getName() : this.f69091x2);
            this.f69088v2 = this.V2.getOutgoingNumber();
            this.f69092y2 = this.V2.getIncomingNumber();
            Iterator<DeviceNumberBean> it2 = c10.getOutgoingList().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                DeviceNumberBean next2 = it2.next();
                if (next2.getNumberId().equals(this.f69088v2)) {
                    ((ws) this.Y).f86295k.setContentText("auto".equals(next2.getNumber()) ? getString(R.string.advanced_ipv6_address_type_auto) : next2.getNumber());
                }
            }
            ((ws) this.Y).f86302r.getActionSwitch().setChecked(this.V2.getVadSupport().booleanValue());
            ((ws) this.Y).f86301q.setValue((float) n4(this.V2.getSpeakerGain().intValue()));
            ((ws) this.Y).f86293i.setValue((float) n4(this.V2.getMicGain().intValue()));
        }
    }

    /* access modifiers changed from: private */
    public void s4(k<PhoneDeviceResult> kVar) {
        PhoneDeviceResult c10 = kVar != null ? kVar.c() : null;
        if (c10 != null && c10.getPhoneList() != null) {
            for (TelephonyDeviceBean next : c10.getPhoneList()) {
                if (next.getPhoneId().equals(this.f69086b2)) {
                    this.V2 = next;
                }
            }
            ((ws) this.Y).f86286b.setText(this.f69091x2.isEmpty() ? this.V2.getName() : this.f69091x2);
            this.f69088v2 = this.f69089w2.isEmpty() ? this.V2.getOutgoingNumber() : this.f69089w2;
            this.f69092y2 = this.O2.isEmpty() ? this.V2.getIncomingNumber() : this.O2;
            for (DeviceNumberBean next2 : c10.getOutgoingList()) {
                if (next2.getNumberId().equals(this.f69088v2)) {
                    ((ws) this.Y).f86295k.setContentText("auto".equals(next2.getNumber()) ? getString(R.string.advanced_ipv6_address_type_auto) : next2.getNumber());
                }
            }
            ((ws) this.Y).f86302r.getActionSwitch().setChecked(this.V2.getVadSupport().booleanValue());
            ((ws) this.Y).f86301q.setValue((float) n4(this.V2.getSpeakerGain().intValue()));
            ((ws) this.Y).f86293i.setValue((float) n4(this.V2.getMicGain().intValue()));
        }
    }

    public void L1(@NotNull View view, @Nullable Bundle bundle) {
        super.L1(view, bundle);
        this.E3 = (TPTopBar) view.getRootView().findViewById(R.id.bottom_sheet_topbar);
    }

    /* access modifiers changed from: protected */
    public void L2(@androidx.annotation.Nullable Bundle bundle) {
        super.L2(bundle);
        N3();
        Y1(!this.V1 ? TPModalBottomSheet.ScreenType.NO_TITLE_FULL_SCREEN : TPModalBottomSheet.ScreenType.FULL_SCREEN);
        Boolean bool = Boolean.FALSE;
        U1(bool);
        u2(Integer.valueOf(this.V1 ? R.drawable.mp_svg_nav_cross : R.drawable.mp_svg_nav_arrow_start));
        q2(Integer.valueOf(this.V1 ? R.string.talkback_close : R.string.talkback_back));
        U1(Boolean.valueOf(this.V1));
        C2(Integer.valueOf(R.string.voip_telephony_device));
        o2(Integer.valueOf(R.string.common_save));
        S1(Integer.valueOf(R.layout.sheet_telephony_device));
        h2(bool);
        m2(new h0(this));
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: L3 */
    public ws G2(@NonNull View view, @androidx.annotation.Nullable Bundle bundle) {
        return ws.a(view);
    }

    /* renamed from: a0 */
    public void c(@NonNull Slider slider) {
        String str;
        int i10;
        M3();
        if (b.a(requireContext())) {
            if (slider.equals(((ws) this.Y).f86301q)) {
                i10 = R.string.voip_speaker_gain;
            } else if (slider.equals(((ws) this.Y).f86293i)) {
                i10 = R.string.voip_mic_gain;
            } else {
                str = "";
                NestedScrollView b10 = ((ws) this.Y).getRoot();
                b10.announceForAccessibility(str + ", " + ((int) slider.getValue()));
                slider.setContentDescription(str + ", " + ((int) slider.getValue()));
            }
            str = getString(i10);
            NestedScrollView b102 = ((ws) this.Y).getRoot();
            b102.announceForAccessibility(str + ", " + ((int) slider.getValue()));
            slider.setContentDescription(str + ", " + ((int) slider.getValue()));
        }
    }

    public void afterTextChanged(Editable editable) {
        String trim = ((ws) this.Y).f86286b.getText().trim();
        this.f69091x2 = trim;
        if (trim.isEmpty()) {
            h2(Boolean.FALSE);
        } else {
            M3();
        }
        EditText editText = ((ws) this.Y).f86286b.getEditText();
        Objects.requireNonNull(editText);
        editText.setSelection(((ws) this.Y).f86286b.getText().length());
    }

    public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
    }

    @NotNull
    public Dialog onCreateDialog(@Nullable Bundle bundle) {
        if (this.V1) {
            return super.onCreateDialog(bundle);
        }
        a aVar = new a(requireContext(), getTheme());
        aVar.setOnKeyListener(new g0(this));
        return aVar;
    }

    public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
    }

    /* access modifiers changed from: protected */
    public void q3(@androidx.annotation.Nullable Bundle bundle) {
        this.f69090w3 = (u) new w0((a1) requireActivity(), (w0.b) new i((Fragment) this)).a(u.class);
        S3();
        q4();
        this.f69090w3.E();
        this.f69090w3.z();
        Q3();
    }

    /* renamed from: w */
    public void b(@NonNull Slider slider) {
    }
}
