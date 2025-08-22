package com.tplink.tpm5.component.parentalcontrol.tm.view.timecontrol;

import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import b7.b;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.checkbox.TPCheckbox;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.parentalcontrol.tm.view.insight.w;
import gk.dr;
import java.util.Objects;
import sb.c;
import sb.d;

public class ParentControlTMWorkdayEditFragment extends BaseMvvmModalSheet<dr> {
    public static final String O2 = "bedtime_weekend";

    /* renamed from: y2  reason: collision with root package name */
    public static final String f76149y2 = "bedtime_workday";
    private a V1;

    /* renamed from: b2  reason: collision with root package name */
    private int f76150b2 = 31;

    /* renamed from: i2  reason: collision with root package name */
    private int f76151i2 = 31;

    /* renamed from: v2  reason: collision with root package name */
    private int f76152v2 = 96;

    /* renamed from: w2  reason: collision with root package name */
    private int f76153w2 = 96;

    /* renamed from: x2  reason: collision with root package name */
    private c f76154x2;

    public interface a {
        void a(int i10, int i11);
    }

    private String A3(boolean z10, boolean z11) {
        return z11 ? z10 ? "" : getString(R.string.mp_hs_parent_control_time_control_split_set_workday_hint) : z10 ? "" : getString(R.string.mp_hs_parent_control_time_control_split_set_weekend_hint);
    }

    private void B3() {
        a aVar;
        int i10 = this.f76150b2;
        int i11 = this.f76151i2;
        if (!((i10 == i11 && this.f76152v2 == this.f76153w2) || (aVar = this.V1) == null)) {
            aVar.a(i11, this.f76153w2);
        }
        dismiss();
    }

    /* access modifiers changed from: private */
    public void C3(CompoundButton compoundButton, boolean z10) {
        int i10;
        switch (compoundButton.getId()) {
            case R.id.workday_edit_friday_cb:
                i10 = 4;
                break;
            case R.id.workday_edit_monday_cb:
                i10 = 0;
                break;
            case R.id.workday_edit_saturday_cb:
                i10 = 5;
                break;
            case R.id.workday_edit_sunday_cb:
                i10 = 6;
                break;
            case R.id.workday_edit_thursday_cb:
                i10 = 3;
                break;
            case R.id.workday_edit_tuesday_cb:
                i10 = 1;
                break;
            case R.id.workday_edit_wednesday_cb:
                i10 = 2;
                break;
            default:
                return;
        }
        S3(z10, i10);
    }

    /* access modifiers changed from: private */
    public void D3(CompoundButton compoundButton, boolean z10) {
        int i10;
        switch (compoundButton.getId()) {
            case R.id.workday_edit_friday_cb:
                i10 = 4;
                break;
            case R.id.workday_edit_monday_cb:
                i10 = 0;
                break;
            case R.id.workday_edit_saturday_cb:
                i10 = 5;
                break;
            case R.id.workday_edit_sunday_cb:
                i10 = 6;
                break;
            case R.id.workday_edit_thursday_cb:
                i10 = 3;
                break;
            case R.id.workday_edit_tuesday_cb:
                i10 = 1;
                break;
            case R.id.workday_edit_wednesday_cb:
                i10 = 2;
                break;
            default:
                return;
        }
        R3(z10, i10);
    }

    private void E3() {
        g.g(((dr) this.Y).f81411d).t();
        g.g(((dr) this.Y).f81413f).t();
        M3(((dr) this.Y).f81410c.f86466e, 0, true);
        M3(((dr) this.Y).f81410c.f86464c, 1, true);
        M3(((dr) this.Y).f81410c.f86468g, 2, true);
        M3(((dr) this.Y).f81410c.f86469h, 3, true);
        M3(((dr) this.Y).f81410c.f86467f, 4, true);
        M3(((dr) this.Y).f81410c.f86463b, 5, true);
        M3(((dr) this.Y).f81410c.f86465d, 6, true);
        M3(((dr) this.Y).f81412e.f86466e, 0, false);
        M3(((dr) this.Y).f81412e.f86464c, 1, false);
        M3(((dr) this.Y).f81412e.f86468g, 2, false);
        M3(((dr) this.Y).f81412e.f86469h, 3, false);
        M3(((dr) this.Y).f81412e.f86467f, 4, false);
        M3(((dr) this.Y).f81412e.f86463b, 5, false);
        M3(((dr) this.Y).f81412e.f86465d, 6, false);
    }

    private void F3() {
        U1(Boolean.FALSE);
        u2(Integer.valueOf(R.drawable.mp_svg_date));
        k2(Integer.valueOf(R.drawable.mp_svg_cross_circle_surface));
        Integer valueOf = Integer.valueOf(R.string.talkback_close);
        q2(valueOf);
        g2(valueOf);
        S1(Integer.valueOf(R.layout.sheet_parent_control_tm_workday_edit));
    }

    private void G3() {
        String string = getString(R.string.parent_control_time_control_and, getString(R.string.family_care_bed_time), getString(R.string.device_owner_daily_time_title));
        ((dr) this.Y).f81414g.setText(getString(R.string.parent_control_tm_edit_work_day_note, string));
        H3();
        O3(this.f76151i2, this.f76153w2);
        ((dr) this.Y).f81410c.f86464c.setOnCheckedChangeListener(new u(this));
        ((dr) this.Y).f81410c.f86468g.setOnCheckedChangeListener(new u(this));
        ((dr) this.Y).f81410c.f86469h.setOnCheckedChangeListener(new u(this));
        ((dr) this.Y).f81410c.f86467f.setOnCheckedChangeListener(new u(this));
        ((dr) this.Y).f81410c.f86463b.setOnCheckedChangeListener(new u(this));
        ((dr) this.Y).f81410c.f86465d.setOnCheckedChangeListener(new u(this));
        ((dr) this.Y).f81410c.f86466e.setOnCheckedChangeListener(new u(this));
        ((dr) this.Y).f81412e.f86464c.setOnCheckedChangeListener(new v(this));
        ((dr) this.Y).f81412e.f86468g.setOnCheckedChangeListener(new v(this));
        ((dr) this.Y).f81412e.f86469h.setOnCheckedChangeListener(new v(this));
        ((dr) this.Y).f81412e.f86467f.setOnCheckedChangeListener(new v(this));
        ((dr) this.Y).f81412e.f86463b.setOnCheckedChangeListener(new v(this));
        ((dr) this.Y).f81412e.f86465d.setOnCheckedChangeListener(new v(this));
        ((dr) this.Y).f81412e.f86466e.setOnCheckedChangeListener(new v(this));
        ((dr) this.Y).f81409b.setOnClickListener(new w(this));
        ((dr) this.Y).getRoot().measure(0, 0);
        int measuredHeight = ((dr) this.Y).getRoot().getMeasuredHeight();
        if (W0() != null) {
            W0().measure(0, 0);
            measuredHeight += W0().getMeasuredHeight();
        }
        W1(Integer.valueOf(measuredHeight));
        E3();
        T3();
    }

    private void H3() {
        ((dr) this.Y).f81410c.f86464c.setText(uj.a.e(requireContext(), 1));
        ((dr) this.Y).f81410c.f86468g.setText(uj.a.e(requireContext(), 2));
        ((dr) this.Y).f81410c.f86469h.setText(uj.a.e(requireContext(), 3));
        ((dr) this.Y).f81410c.f86467f.setText(uj.a.e(requireContext(), 4));
        ((dr) this.Y).f81410c.f86463b.setText(uj.a.e(requireContext(), 5));
        ((dr) this.Y).f81410c.f86465d.setText(uj.a.e(requireContext(), 6));
        ((dr) this.Y).f81410c.f86466e.setText(uj.a.e(requireContext(), 0));
        ((dr) this.Y).f81412e.f86464c.setText(uj.a.e(requireContext(), 1));
        ((dr) this.Y).f81412e.f86468g.setText(uj.a.e(requireContext(), 2));
        ((dr) this.Y).f81412e.f86469h.setText(uj.a.e(requireContext(), 3));
        ((dr) this.Y).f81412e.f86467f.setText(uj.a.e(requireContext(), 4));
        ((dr) this.Y).f81412e.f86463b.setText(uj.a.e(requireContext(), 5));
        ((dr) this.Y).f81412e.f86465d.setText(uj.a.e(requireContext(), 6));
        ((dr) this.Y).f81412e.f86466e.setText(uj.a.e(requireContext(), 0));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I3(View view) {
        if (this.f76154x2 == null) {
            this.f76154x2 = new c();
        }
        if (!this.f76154x2.b(d.b("com/tplink/tpm5/component/parentalcontrol/tm/view/timecontrol/ParentControlTMWorkdayEditFragment", "lambda$initView$0", new Object[]{view}))) {
            B3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String J3(CheckBox checkBox, boolean z10) {
        return A3(checkBox.isChecked(), z10);
    }

    public static ParentControlTMWorkdayEditFragment L3(int i10, int i11) {
        Bundle bundle = new Bundle();
        bundle.putInt(f76149y2, i10);
        bundle.putInt(O2, i11);
        ParentControlTMWorkdayEditFragment parentControlTMWorkdayEditFragment = new ParentControlTMWorkdayEditFragment();
        parentControlTMWorkdayEditFragment.setArguments(bundle);
        return parentControlTMWorkdayEditFragment;
    }

    private void M3(View view, int i10, boolean z10) {
        CheckBox checkBox = (CheckBox) view;
        com.tplink.design.util.accessibility.d g10 = g.g(checkBox).g();
        Objects.requireNonNull(checkBox);
        g10.f(new w(checkBox)).h(new s(this, checkBox, z10)).r(new t(this, i10));
    }

    private void O3(int i10, int i11) {
        for (int i12 = 0; i12 < 7; i12++) {
            boolean z10 = true;
            int i13 = 1 << i12;
            Q3(i12, (i10 & i13) > 0);
            if ((i13 & i11) <= 0) {
                z10 = false;
            }
            P3(i12, z10);
        }
    }

    private void P3(int i10, boolean z10) {
        TPCheckbox tPCheckbox;
        switch (i10) {
            case 0:
                tPCheckbox = ((dr) this.Y).f81412e.f86464c;
                break;
            case 1:
                tPCheckbox = ((dr) this.Y).f81412e.f86468g;
                break;
            case 2:
                tPCheckbox = ((dr) this.Y).f81412e.f86469h;
                break;
            case 3:
                tPCheckbox = ((dr) this.Y).f81412e.f86467f;
                break;
            case 4:
                tPCheckbox = ((dr) this.Y).f81412e.f86463b;
                break;
            case 5:
                tPCheckbox = ((dr) this.Y).f81412e.f86465d;
                break;
            case 6:
                tPCheckbox = ((dr) this.Y).f81412e.f86466e;
                break;
            default:
                return;
        }
        tPCheckbox.setChecked(z10);
    }

    private void Q3(int i10, boolean z10) {
        TPCheckbox tPCheckbox;
        switch (i10) {
            case 0:
                tPCheckbox = ((dr) this.Y).f81410c.f86464c;
                break;
            case 1:
                tPCheckbox = ((dr) this.Y).f81410c.f86468g;
                break;
            case 2:
                tPCheckbox = ((dr) this.Y).f81410c.f86469h;
                break;
            case 3:
                tPCheckbox = ((dr) this.Y).f81410c.f86467f;
                break;
            case 4:
                tPCheckbox = ((dr) this.Y).f81410c.f86463b;
                break;
            case 5:
                tPCheckbox = ((dr) this.Y).f81410c.f86465d;
                break;
            case 6:
                tPCheckbox = ((dr) this.Y).f81410c.f86466e;
                break;
            default:
                return;
        }
        tPCheckbox.setChecked(z10);
    }

    private void R3(boolean z10, int i10) {
        if (z10) {
            this.f76153w2 |= 1 << i10;
            Q3(i10, false);
            return;
        }
        this.f76153w2 ^= 1 << i10;
    }

    private void S3(boolean z10, int i10) {
        if (z10) {
            this.f76151i2 |= 1 << i10;
            P3(i10, false);
            return;
        }
        this.f76151i2 ^= 1 << i10;
    }

    private void T3() {
        ((dr) this.Y).f81410c.f86466e.setBackgroundResourceHighContrast(R.drawable.mp_selector_checkbox_circle_high_contrast);
        ((dr) this.Y).f81410c.f86464c.setBackgroundResourceHighContrast(R.drawable.mp_selector_checkbox_circle_high_contrast);
        ((dr) this.Y).f81410c.f86468g.setBackgroundResourceHighContrast(R.drawable.mp_selector_checkbox_circle_high_contrast);
        ((dr) this.Y).f81410c.f86469h.setBackgroundResourceHighContrast(R.drawable.mp_selector_checkbox_circle_high_contrast);
        ((dr) this.Y).f81410c.f86467f.setBackgroundResourceHighContrast(R.drawable.mp_selector_checkbox_circle_high_contrast);
        ((dr) this.Y).f81410c.f86463b.setBackgroundResourceHighContrast(R.drawable.mp_selector_checkbox_circle_high_contrast);
        ((dr) this.Y).f81410c.f86465d.setBackgroundResourceHighContrast(R.drawable.mp_selector_checkbox_circle_high_contrast);
        ((dr) this.Y).f81412e.f86466e.setBackgroundResourceHighContrast(R.drawable.mp_selector_checkbox_circle_high_contrast);
        ((dr) this.Y).f81412e.f86464c.setBackgroundResourceHighContrast(R.drawable.mp_selector_checkbox_circle_high_contrast);
        ((dr) this.Y).f81412e.f86468g.setBackgroundResourceHighContrast(R.drawable.mp_selector_checkbox_circle_high_contrast);
        ((dr) this.Y).f81412e.f86469h.setBackgroundResourceHighContrast(R.drawable.mp_selector_checkbox_circle_high_contrast);
        ((dr) this.Y).f81412e.f86467f.setBackgroundResourceHighContrast(R.drawable.mp_selector_checkbox_circle_high_contrast);
        ((dr) this.Y).f81412e.f86463b.setBackgroundResourceHighContrast(R.drawable.mp_selector_checkbox_circle_high_contrast);
        ((dr) this.Y).f81412e.f86465d.setBackgroundResourceHighContrast(R.drawable.mp_selector_checkbox_circle_high_contrast);
    }

    /* access modifiers changed from: private */
    /* renamed from: y3 */
    public String K3(int i10) {
        return b.h0(requireContext(), i10);
    }

    private void z3() {
        if (getArguments() != null) {
            if (getArguments().containsKey(f76149y2)) {
                this.f76150b2 = getArguments().getInt(f76149y2);
                this.f76151i2 = getArguments().getInt(f76149y2);
            }
            if (getArguments().containsKey(O2)) {
                this.f76152v2 = getArguments().getInt(O2);
                this.f76153w2 = getArguments().getInt(O2);
            }
        }
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        F3();
        z3();
    }

    public void N3(a aVar) {
        this.V1 = aVar;
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        G3();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: x3 */
    public dr G2(@NonNull View view, @Nullable Bundle bundle) {
        return dr.a(view);
    }
}
