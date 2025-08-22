package com.tplink.tpm5.component.more.camerasecurity.view;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.camerasecurity.viewmodel.y;
import g8.b2;
import sb.c;
import sb.d;

public class CameraWorkdayEditFragment extends BaseMvvmModalSheet<b2> {
    private static final int E3 = 5;
    private static final int M3 = 6;
    private static final int O2 = 2;
    private static final int V2 = 3;

    /* renamed from: w3  reason: collision with root package name */
    private static final int f61589w3 = 4;

    /* renamed from: x2  reason: collision with root package name */
    private static final int f61590x2 = 0;

    /* renamed from: y2  reason: collision with root package name */
    private static final int f61591y2 = 1;
    private y V1;

    /* renamed from: b2  reason: collision with root package name */
    private byte f61592b2 = 62;

    /* renamed from: i2  reason: collision with root package name */
    private byte f61593i2;

    /* renamed from: v2  reason: collision with root package name */
    private a f61594v2;

    /* renamed from: w2  reason: collision with root package name */
    private c f61595w2;

    public interface a {
        void a(byte b10);
    }

    /* access modifiers changed from: private */
    public void A3(CompoundButton compoundButton, boolean z10) {
        int i10;
        switch (compoundButton.getId()) {
            case R.id.workday_edit_friday_cb:
                i10 = 5;
                break;
            case R.id.workday_edit_monday_cb:
                i10 = 1;
                break;
            case R.id.workday_edit_saturday_cb:
                i10 = 6;
                break;
            case R.id.workday_edit_sunday_cb:
                i10 = 0;
                break;
            case R.id.workday_edit_thursday_cb:
                i10 = 4;
                break;
            case R.id.workday_edit_tuesday_cb:
                i10 = 2;
                break;
            case R.id.workday_edit_wednesday_cb:
                i10 = 3;
                break;
            default:
                return;
        }
        O3(z10, i10);
    }

    private void B3() {
        this.V1.L0(Byte.valueOf(this.f61593i2));
        a aVar = this.f61594v2;
        if (aVar != null) {
            aVar.a(this.f61593i2);
        }
        dismiss();
    }

    private void C3() {
        C0(((b2) this.Y).f47178k);
        M3(((b2) this.Y).f47175h, 0);
        M3(((b2) this.Y).f47173f, 1);
        M3(((b2) this.Y).f47179l, 2);
        M3(((b2) this.Y).f47180m, 3);
        M3(((b2) this.Y).f47176i, 4);
        M3(((b2) this.Y).f47172e, 5);
        M3(((b2) this.Y).f47174g, 6);
        g.g(((b2) this.Y).f47181n).r(new p2(this));
        g.g(((b2) this.Y).f47182o).r(new q2(this));
        g.g(((b2) this.Y).f47178k).t();
    }

    private void D3() {
        byte b10;
        E3();
        if (this.V1.T().getCustomWorkday() != null) {
            b10 = this.V1.T().getCustomWorkday().byteValue();
            this.f61592b2 = b10;
        } else {
            b10 = this.f61592b2;
        }
        this.f61593i2 = b10;
        ((b2) this.Y).f47177j.setText(R.string.camera_security_custom_workday_tip);
        ((b2) this.Y).f47173f.setChecked(F3(1));
        ((b2) this.Y).f47179l.setChecked(F3(2));
        ((b2) this.Y).f47180m.setChecked(F3(3));
        ((b2) this.Y).f47176i.setChecked(F3(4));
        ((b2) this.Y).f47172e.setChecked(F3(5));
        ((b2) this.Y).f47174g.setChecked(F3(6));
        ((b2) this.Y).f47175h.setChecked(F3(0));
        ((b2) this.Y).f47173f.setOnCheckedChangeListener(new n2(this));
        ((b2) this.Y).f47179l.setOnCheckedChangeListener(new n2(this));
        ((b2) this.Y).f47180m.setOnCheckedChangeListener(new n2(this));
        ((b2) this.Y).f47176i.setOnCheckedChangeListener(new n2(this));
        ((b2) this.Y).f47172e.setOnCheckedChangeListener(new n2(this));
        ((b2) this.Y).f47174g.setOnCheckedChangeListener(new n2(this));
        ((b2) this.Y).f47175h.setOnCheckedChangeListener(new n2(this));
        ((b2) this.Y).f47170c.setOnClickListener(new o2(this));
    }

    private void E3() {
        ((b2) this.Y).f47173f.setText(uj.a.e(requireContext(), 1));
        ((b2) this.Y).f47179l.setText(uj.a.e(requireContext(), 2));
        ((b2) this.Y).f47180m.setText(uj.a.e(requireContext(), 3));
        ((b2) this.Y).f47176i.setText(uj.a.e(requireContext(), 4));
        ((b2) this.Y).f47172e.setText(uj.a.e(requireContext(), 5));
        ((b2) this.Y).f47174g.setText(uj.a.e(requireContext(), 6));
        ((b2) this.Y).f47175h.setText(uj.a.e(requireContext(), 0));
    }

    private boolean F3(int i10) {
        return ((this.f61593i2 >> (6 - i10)) & 1) == 1;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String G3() {
        return g.s(getString(R.string.onboarding_led_guide_blue), getString(R.string.parent_control_time_control_workday));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String H3() {
        return g.s(getString(R.string.mp_iot_quicksetup_switch_three_way_color_grey), getString(R.string.family_care_time_mode_weekends));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I3(View view) {
        if (this.f61595w2 == null) {
            this.f61595w2 = new c();
        }
        if (!this.f61595w2.b(d.b("com/tplink/tpm5/component/more/camerasecurity/view/CameraWorkdayEditFragment", "lambda$initView$0", new Object[]{view}))) {
            B3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String J3(CheckBox checkBox) {
        return getString(checkBox.isChecked() ? R.string.camera_security_set_as_weekends : R.string.camera_security_set_as_weekdays);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String K3(CheckBox checkBox, int i10) {
        if (checkBox.isChecked()) {
            return g.s(uj.a.c(requireContext(), i10), getString(R.string.parent_control_time_control_workday));
        }
        return g.s(uj.a.c(requireContext(), i10), getString(R.string.family_care_time_mode_weekends));
    }

    private void M3(CheckBox checkBox, int i10) {
        g.g(checkBox).g().h(new r2(this, checkBox)).r(new s2(this, checkBox, i10)).o(new t2());
    }

    private void O3(boolean z10, int i10) {
        this.f61593i2 = (byte) (z10 ? this.f61593i2 | (1 << (6 - i10)) : this.f61593i2 & (127 - (1 << (6 - i10))));
    }

    private void P3() {
        ((b2) this.Y).f47175h.setBackgroundResourceHighContrast(R.drawable.mp_selector_checkbox_circle_high_contrast);
        ((b2) this.Y).f47173f.setBackgroundResourceHighContrast(R.drawable.mp_selector_checkbox_circle_high_contrast);
        ((b2) this.Y).f47179l.setBackgroundResourceHighContrast(R.drawable.mp_selector_checkbox_circle_high_contrast);
        ((b2) this.Y).f47180m.setBackgroundResourceHighContrast(R.drawable.mp_selector_checkbox_circle_high_contrast);
        ((b2) this.Y).f47176i.setBackgroundResourceHighContrast(R.drawable.mp_selector_checkbox_circle_high_contrast);
        ((b2) this.Y).f47172e.setBackgroundResourceHighContrast(R.drawable.mp_selector_checkbox_circle_high_contrast);
        ((b2) this.Y).f47174g.setBackgroundResourceHighContrast(R.drawable.mp_selector_checkbox_circle_high_contrast);
        ((b2) this.Y).f47181n.setCompoundDrawablesWithIntrinsicBounds(ContextCompat.getDrawable(requireContext(), R.drawable.mp_shape_circle_dot_color_primary), ContextCompat.getDrawable(requireContext(), R.drawable.mp_shape_circle_dot_color_primary_high_contrast), (Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        ((b2) this.Y).f47182o.setCompoundDrawablesWithIntrinsicBounds(ContextCompat.getDrawable(requireContext(), R.drawable.mp_shape_circle_dot_text_color_secondary), ContextCompat.getDrawable(requireContext(), R.drawable.mp_shape_circle_dot_color_gray_dark_high_contrast), (Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        Y1(TPModalBottomSheet.ScreenType.AUTO_HEIGHT_SCREEN);
        Boolean bool = Boolean.FALSE;
        U1(bool);
        u2(Integer.valueOf(R.drawable.mp_svg_date));
        k2(Integer.valueOf(R.drawable.mp_svg_cross_circle_surface));
        r2(bool);
        g2(Integer.valueOf(R.string.talkback_close));
        if (W0() != null) {
            W0().getStartOptionView().setImportantForAccessibility(2);
        }
        S1(Integer.valueOf(R.layout.sheet_parent_control_workday_edit));
    }

    public void N3(a aVar) {
        this.f61594v2 = aVar;
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.V1 = (y) new w0((a1) requireActivity(), (w0.b) new i((Fragment) this)).a(y.class);
        D3();
        C3();
        P3();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: z3 */
    public b2 G2(@NonNull View view, @Nullable Bundle bundle) {
        return b2.a(view);
    }
}
