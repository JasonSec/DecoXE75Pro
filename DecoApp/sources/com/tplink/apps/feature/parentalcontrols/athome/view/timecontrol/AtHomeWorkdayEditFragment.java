package com.tplink.apps.feature.parentalcontrols.athome.view.timecontrol;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.CompoundButton;
import androidx.annotation.CallSuper;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.apps.feature.parentalcontrols.athome.view.base.AtHomeBaseActivity;
import com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.checkbox.TPCheckbox;
import com.tplink.design.dialog.b;
import com.tplink.design.util.accessibility.g;
import dagger.hilt.android.AndroidEntryPoint;
import g8.b2;
import java.util.Objects;
import sb.c;
import sb.d;

@AndroidEntryPoint
public class AtHomeWorkdayEditFragment extends y2<b2, AtHomeProfileDetailViewModel> {
    private a E3;
    private c M3;
    protected b2 O2;
    private byte V2 = 62;

    /* renamed from: w3  reason: collision with root package name */
    private byte f37118w3;

    public interface a {
        void a(byte b10);
    }

    /* access modifiers changed from: private */
    public void M3(CompoundButton compoundButton, boolean z10) {
        int i10;
        int id2 = compoundButton.getId();
        if (id2 == c.d.workday_edit_monday_cb) {
            i10 = 1;
        } else if (id2 == c.d.workday_edit_tuesday_cb) {
            i10 = 2;
        } else if (id2 == c.d.workday_edit_wednesday_cb) {
            i10 = 3;
        } else if (id2 == c.d.workday_edit_thursday_cb) {
            i10 = 4;
        } else if (id2 == c.d.workday_edit_friday_cb) {
            i10 = 5;
        } else if (id2 == c.d.workday_edit_saturday_cb) {
            i10 = 6;
        } else if (id2 == c.d.workday_edit_sunday_cb) {
            i10 = 0;
        } else {
            return;
        }
        c4(z10, i10);
    }

    private void N3() {
        if (this.V2 != this.f37118w3) {
            b.n(requireContext(), (Integer) null, (CharSequence) null);
            com.tplink.apps.data.parentalcontrols.athome.model.a aVar = new com.tplink.apps.data.parentalcontrols.athome.model.a(this.f36482b2);
            aVar.f1(Byte.valueOf(this.f37118w3));
            ((AtHomeProfileDetailViewModel) this.V1).n(aVar);
            return;
        }
        dismiss();
    }

    private void O3() {
        a4(this.O2.f47173f, 1);
        a4(this.O2.f47179l, 2);
        a4(this.O2.f47180m, 3);
        a4(this.O2.f47176i, 4);
        a4(this.O2.f47172e, 5);
        a4(this.O2.f47174g, 6);
        a4(this.O2.f47175h, 0);
        g.g(this.O2.f47181n).r(new z1(this));
        g.g(this.O2.f47182o).r(new a2(this));
        this.O2.f47181n.setCompoundDrawablesWithIntrinsicBounds(ContextCompat.getDrawable(requireContext(), c.f.mp_shape_circle_dot_color_primary), ContextCompat.getDrawable(requireContext(), c.f.mp_shape_circle_dot_color_primary_high_contrast), (Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        this.O2.f47182o.setCompoundDrawablesWithIntrinsicBounds(ContextCompat.getDrawable(requireContext(), c.f.mp_shape_circle_dot_text_color_secondary), ContextCompat.getDrawable(requireContext(), c.f.mp_shape_circle_dot_color_gray_dark_high_contrast), (Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
    }

    private void P3() {
        Y1(TPModalBottomSheet.ScreenType.AUTO_HEIGHT_SCREEN);
        Boolean bool = Boolean.FALSE;
        U1(bool);
        u2(Integer.valueOf(c.f.mp_svg_date));
        r2(bool);
        k2(Integer.valueOf(c.f.mp_svg_cross_circle_surface));
        g2(Integer.valueOf(c.k.common_close));
        S1(Integer.valueOf(c.e.sheet_parent_control_workday_edit));
    }

    private void Q3() {
        this.O2.f47173f.setText(b7.b.i0(requireContext(), 1));
        this.O2.f47179l.setText(b7.b.i0(requireContext(), 2));
        this.O2.f47180m.setText(b7.b.i0(requireContext(), 3));
        this.O2.f47176i.setText(b7.b.i0(requireContext(), 4));
        this.O2.f47172e.setText(b7.b.i0(requireContext(), 5));
        this.O2.f47174g.setText(b7.b.i0(requireContext(), 6));
        this.O2.f47175h.setText(b7.b.i0(requireContext(), 0));
    }

    private boolean S3(int i10) {
        return ((this.f37118w3 >> (6 - i10)) & 1) == 1;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String T3() {
        return g.s(getString(c.h.mp_hs_parent_control_blue), getString(c.k.parent_control_time_control_workday));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String U3() {
        return g.s(getString(c.h.mp_hs_parent_control_grey), getString(c.h.family_care_time_mode_weekends));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V3(View view) {
        if (this.M3 == null) {
            this.M3 = new sb.c();
        }
        if (!this.M3.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/timecontrol/AtHomeWorkdayEditFragment", "lambda$initView$0", new Object[]{view}))) {
            N3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String W3(int i10, TPCheckbox tPCheckbox) {
        return g.s(b7.b.h0(requireContext(), i10), getString(tPCheckbox.isChecked() ? c.k.parent_control_time_control_workday : c.h.family_care_time_mode_weekends));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String X3(TPCheckbox tPCheckbox) {
        return getString(tPCheckbox.isChecked() ? c.h.mp_hs_parent_control_time_control_switch_to_weekend_hint : c.h.mp_hs_parent_control_time_control_switch_to_weekday_hint);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y3(Boolean bool) {
        b.d();
        if (bool == null) {
            return;
        }
        if (bool.booleanValue()) {
            a aVar = this.E3;
            if (aVar != null) {
                aVar.a(this.f37118w3);
            }
            dismiss();
            return;
        }
        b.k(requireContext(), Integer.valueOf(c.k.common_failed), (CharSequence) null);
    }

    public static AtHomeWorkdayEditFragment Z3(String str) {
        Bundle bundle = new Bundle();
        bundle.putString(AtHomeBaseActivity.S, str);
        AtHomeWorkdayEditFragment atHomeWorkdayEditFragment = new AtHomeWorkdayEditFragment();
        atHomeWorkdayEditFragment.setArguments(bundle);
        return atHomeWorkdayEditFragment;
    }

    private void a4(TPCheckbox tPCheckbox, int i10) {
        com.tplink.design.util.accessibility.d h10 = g.g(tPCheckbox).g().r(new e2(this, i10, tPCheckbox)).h(new f2(this, tPCheckbox));
        Objects.requireNonNull(tPCheckbox);
        h10.i(new g2(tPCheckbox));
        tPCheckbox.setBackgroundResourceHighContrast(c.f.mp_selector_checkbox_circle_high_contrast);
    }

    private void c4(boolean z10, int i10) {
        this.f37118w3 = (byte) (z10 ? this.f37118w3 | (1 << (6 - i10)) : this.f37118w3 & (127 - (1 << (6 - i10))));
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        P3();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: L3 */
    public b2 G2(@NonNull View view, @org.jetbrains.annotations.Nullable Bundle bundle) {
        b2 a10 = b2.a(view);
        this.O2 = a10;
        return a10;
    }

    /* access modifiers changed from: protected */
    public void R3() {
        String str;
        int i10;
        if (((AtHomeProfileDetailViewModel) this.V1).z0()) {
            str = String.format("%s, %s, %s", new Object[]{getString(c.h.parent_control_app_limits), getString(c.h.family_care_bed_time), getString(c.k.parent_control_time_control_and, getString(c.k.device_owner_daily_time_title), getString(c.h.family_care_off_time))});
        } else if (!((AtHomeProfileDetailViewModel) this.V1).R2() || !((AtHomeProfileDetailViewModel) this.V1).e3() || !((AtHomeProfileDetailViewModel) this.V1).Z2()) {
            if (((AtHomeProfileDetailViewModel) this.V1).R2()) {
                if (((AtHomeProfileDetailViewModel) this.V1).e3() || ((AtHomeProfileDetailViewModel) this.V1).Z2()) {
                    int i11 = c.k.parent_control_time_control_and;
                    Object[] objArr = new Object[2];
                    objArr[0] = getString(c.h.family_care_bed_time);
                    objArr[1] = getString(((AtHomeProfileDetailViewModel) this.V1).e3() ? c.k.device_owner_daily_time_title : c.h.family_care_off_time);
                    str = getString(i11, objArr);
                } else {
                    i10 = c.h.family_care_bed_time;
                }
            } else if (((AtHomeProfileDetailViewModel) this.V1).e3()) {
                if (!((AtHomeProfileDetailViewModel) this.V1).Z2()) {
                    i10 = c.k.device_owner_daily_time_title;
                } else {
                    str = getString(c.k.parent_control_time_control_and, getString(c.k.device_owner_daily_time_title), getString(c.h.family_care_off_time));
                }
            } else if (((AtHomeProfileDetailViewModel) this.V1).Z2()) {
                i10 = c.h.family_care_off_time;
            } else {
                str = "";
            }
            str = getString(i10);
        } else {
            str = String.format("%s, %s", new Object[]{getString(c.h.family_care_bed_time), getString(c.k.parent_control_time_control_and, getString(c.k.device_owner_daily_time_title), getString(c.h.family_care_off_time))});
        }
        this.O2.f47177j.setText(getString(c.h.parent_control_tm_edit_work_day_note, str));
    }

    public void b4(a aVar) {
        this.E3 = aVar;
    }

    public /* bridge */ /* synthetic */ Context getContext() {
        return super.getContext();
    }

    @CallSuper
    @MainThread
    public /* bridge */ /* synthetic */ void onAttach(Activity activity) {
        super.onAttach(activity);
    }

    @CallSuper
    public /* bridge */ /* synthetic */ void onAttach(Context context) {
        super.onAttach(context);
    }

    public /* bridge */ /* synthetic */ LayoutInflater onGetLayoutInflater(Bundle bundle) {
        return super.onGetLayoutInflater(bundle);
    }

    /* access modifiers changed from: protected */
    public void t3() {
        if (getArguments() != null && getArguments().containsKey(AtHomeBaseActivity.S)) {
            this.f36482b2 = getArguments().getString(AtHomeBaseActivity.S);
        }
    }

    /* access modifiers changed from: protected */
    public Class<? extends AtHomeProfileDetailViewModel> u3() {
        return AtHomeProfileDetailViewModel.class;
    }

    /* access modifiers changed from: protected */
    public void x3() {
        R3();
        Q3();
        O3();
        com.tplink.apps.data.parentalcontrols.athome.model.a c02 = ((AtHomeProfileDetailViewModel) this.V1).c0(this.f36482b2);
        byte byteValue = c02.A0() == null ? 0 : c02.A0().byteValue();
        this.V2 = byteValue;
        this.f37118w3 = byteValue;
        this.O2.f47173f.setChecked(S3(1));
        this.O2.f47179l.setChecked(S3(2));
        this.O2.f47180m.setChecked(S3(3));
        this.O2.f47176i.setChecked(S3(4));
        this.O2.f47172e.setChecked(S3(5));
        this.O2.f47174g.setChecked(S3(6));
        this.O2.f47175h.setChecked(S3(0));
        this.O2.f47173f.setOnCheckedChangeListener(new c2(this));
        this.O2.f47179l.setOnCheckedChangeListener(new c2(this));
        this.O2.f47180m.setOnCheckedChangeListener(new c2(this));
        this.O2.f47176i.setOnCheckedChangeListener(new c2(this));
        this.O2.f47172e.setOnCheckedChangeListener(new c2(this));
        this.O2.f47174g.setOnCheckedChangeListener(new c2(this));
        this.O2.f47175h.setOnCheckedChangeListener(new c2(this));
        this.O2.f47170c.setOnClickListener(new d2(this));
    }

    /* access modifiers changed from: protected */
    public void z3() {
        ((AtHomeProfileDetailViewModel) this.V1).a0().j(getViewLifecycleOwner(), new b2(this));
    }
}
