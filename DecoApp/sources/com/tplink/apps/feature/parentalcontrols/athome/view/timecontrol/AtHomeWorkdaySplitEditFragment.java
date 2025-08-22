package com.tplink.apps.feature.parentalcontrols.athome.view.timecontrol;

import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import b7.b;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.apps.feature.parentalcontrols.athome.view.base.AtHomeBaseActivity;
import com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel;
import com.tplink.design.checkbox.TPCheckbox;
import com.tplink.design.util.accessibility.d;
import com.tplink.design.util.accessibility.g;
import dagger.hilt.android.AndroidEntryPoint;
import g8.l1;
import java.util.Objects;
import sb.c;

@AndroidEntryPoint
public class AtHomeWorkdaySplitEditFragment extends z2<l1, AtHomeProfileDetailViewModel> {
    private static final int G6 = 4;
    private static final int M5 = 5;
    private static final int P7 = 3;
    private static final int P9 = 1;
    private static final int S7 = 2;

    /* renamed from: cc  reason: collision with root package name */
    private static final int f37119cc = 6;

    /* renamed from: sa  reason: collision with root package name */
    private static final int f37120sa = 0;
    private Byte E3;
    private Byte E4;
    private c G5;
    private Byte M3;
    private Byte M4 = (byte) 62;
    private l1 O2;
    private Byte S4 = (byte) 65;
    private a V2;

    /* renamed from: w3  reason: collision with root package name */
    private Byte f37121w3;

    public interface a {
        void a(byte b10, byte b11);
    }

    private String K3(int i10) {
        return getString(c.h.mp_hs_parent_control_time_control_set_weekend_label) + b.h0(requireContext(), i10);
    }

    private String L3(CheckBox checkBox) {
        return !checkBox.isChecked() ? getString(c.h.mp_hs_parent_control_time_control_split_set_workday_hint) : "";
    }

    private String M3(CheckBox checkBox) {
        return !checkBox.isChecked() ? getString(c.h.mp_hs_parent_control_time_control_split_set_weekend_hint) : "";
    }

    private void N3() {
        if (!Objects.equals(this.f37121w3, this.E3) || !Objects.equals(this.M3, this.E4)) {
            com.tplink.design.dialog.b.n(requireContext(), (Integer) null, (CharSequence) null);
            com.tplink.apps.data.parentalcontrols.athome.model.a aVar = new com.tplink.apps.data.parentalcontrols.athome.model.a(this.f36482b2);
            aVar.f1(this.E3);
            aVar.d1(this.E4);
            ((AtHomeProfileDetailViewModel) this.V1).n(aVar);
            return;
        }
        dismiss();
    }

    /* access modifiers changed from: private */
    public void O3(CompoundButton compoundButton, boolean z10) {
        int i10;
        int id2 = compoundButton.getId();
        if (id2 == c.d.homecare_workday_edit_monday_cb) {
            i10 = 5;
        } else if (id2 == c.d.homecare_workday_edit_tuesday_cb) {
            i10 = 4;
        } else if (id2 == c.d.homecare_workday_edit_wednesday_cb) {
            i10 = 3;
        } else if (id2 == c.d.homecare_workday_edit_thursday_cb) {
            i10 = 2;
        } else if (id2 == c.d.homecare_workday_edit_friday_cb) {
            i10 = 1;
        } else if (id2 == c.d.homecare_workday_edit_saturday_cb) {
            i10 = 0;
        } else if (id2 == c.d.homecare_workday_edit_sunday_cb) {
            i10 = 6;
        } else {
            return;
        }
        d4(z10, i10);
    }

    /* access modifiers changed from: private */
    public void P3(CompoundButton compoundButton, boolean z10) {
        int i10;
        int id2 = compoundButton.getId();
        if (id2 == c.d.homecare_workday_edit_monday_cb) {
            i10 = 5;
        } else if (id2 == c.d.homecare_workday_edit_tuesday_cb) {
            i10 = 4;
        } else if (id2 == c.d.homecare_workday_edit_wednesday_cb) {
            i10 = 3;
        } else if (id2 == c.d.homecare_workday_edit_thursday_cb) {
            i10 = 2;
        } else if (id2 == c.d.homecare_workday_edit_friday_cb) {
            i10 = 1;
        } else if (id2 == c.d.homecare_workday_edit_saturday_cb) {
            i10 = 0;
        } else if (id2 == c.d.homecare_workday_edit_sunday_cb) {
            i10 = 6;
        } else {
            return;
        }
        c4(z10, i10);
    }

    private void Q3() {
        g.g(this.O2.f47399d).t();
        g.g(this.O2.f47401f).t();
        TPCheckbox tPCheckbox = this.O2.f47400e.f47342c;
        Boolean bool = Boolean.FALSE;
        R3(tPCheckbox, bool);
        R3(this.O2.f47400e.f47346g, bool);
        R3(this.O2.f47400e.f47347h, bool);
        R3(this.O2.f47400e.f47345f, bool);
        R3(this.O2.f47400e.f47341b, bool);
        R3(this.O2.f47400e.f47343d, bool);
        R3(this.O2.f47400e.f47344e, bool);
        TPCheckbox tPCheckbox2 = this.O2.f47398c.f47342c;
        Boolean bool2 = Boolean.TRUE;
        R3(tPCheckbox2, bool2);
        R3(this.O2.f47398c.f47346g, bool2);
        R3(this.O2.f47398c.f47347h, bool2);
        R3(this.O2.f47398c.f47345f, bool2);
        R3(this.O2.f47398c.f47341b, bool2);
        R3(this.O2.f47398c.f47343d, bool2);
        R3(this.O2.f47398c.f47344e, bool2);
    }

    private void R3(TPCheckbox tPCheckbox, Boolean bool) {
        d h10 = g.g(tPCheckbox).g().h(new m2(this, bool, tPCheckbox));
        Objects.requireNonNull(tPCheckbox);
        h10.i(new g2(tPCheckbox));
        tPCheckbox.setBackgroundResourceHighContrast(c.f.mp_selector_checkbox_circle_high_contrast);
    }

    private void S3() {
        U1(Boolean.FALSE);
        u2(Integer.valueOf(c.f.mp_svg_date));
        k2(Integer.valueOf(c.f.mp_svg_cross_circle_surface));
        int i10 = c.k.common_close;
        q2(Integer.valueOf(i10));
        g2(Integer.valueOf(i10));
        S1(Integer.valueOf(c.e.mp_hs_sheet_parent_control_homecare_workday_edit));
    }

    private void T3() {
        this.O2.f47398c.f47342c.setText(b.i0(requireContext(), 1));
        this.O2.f47398c.f47346g.setText(b.i0(requireContext(), 2));
        this.O2.f47398c.f47347h.setText(b.i0(requireContext(), 3));
        this.O2.f47398c.f47345f.setText(b.i0(requireContext(), 4));
        this.O2.f47398c.f47341b.setText(b.i0(requireContext(), 5));
        this.O2.f47398c.f47343d.setText(b.i0(requireContext(), 6));
        this.O2.f47398c.f47344e.setText(b.i0(requireContext(), 0));
        this.O2.f47400e.f47342c.setText(b.i0(requireContext(), 1));
        this.O2.f47400e.f47346g.setText(b.i0(requireContext(), 2));
        this.O2.f47400e.f47347h.setText(b.i0(requireContext(), 3));
        this.O2.f47400e.f47345f.setText(b.i0(requireContext(), 4));
        this.O2.f47400e.f47341b.setText(b.i0(requireContext(), 5));
        this.O2.f47400e.f47343d.setText(b.i0(requireContext(), 6));
        this.O2.f47400e.f47344e.setText(b.i0(requireContext(), 0));
        this.O2.f47398c.f47342c.setContentDescription(K3(1));
        this.O2.f47398c.f47346g.setContentDescription(K3(2));
        this.O2.f47398c.f47347h.setContentDescription(K3(3));
        this.O2.f47398c.f47345f.setContentDescription(K3(4));
        this.O2.f47398c.f47341b.setContentDescription(K3(5));
        this.O2.f47398c.f47343d.setContentDescription(K3(6));
        this.O2.f47398c.f47344e.setContentDescription(K3(0));
        this.O2.f47400e.f47342c.setContentDescription(K3(1));
        this.O2.f47400e.f47346g.setContentDescription(K3(2));
        this.O2.f47400e.f47347h.setContentDescription(K3(3));
        this.O2.f47400e.f47345f.setContentDescription(K3(4));
        this.O2.f47400e.f47341b.setContentDescription(K3(5));
        this.O2.f47400e.f47343d.setContentDescription(K3(6));
        this.O2.f47400e.f47344e.setContentDescription(K3(0));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String U3(Boolean bool, TPCheckbox tPCheckbox) {
        return bool.booleanValue() ? L3(tPCheckbox) : M3(tPCheckbox);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V3(View view) {
        if (this.G5 == null) {
            this.G5 = new sb.c();
        }
        if (!this.G5.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/view/timecontrol/AtHomeWorkdaySplitEditFragment", "lambda$initView$0", new Object[]{view}))) {
            N3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W3(Boolean bool) {
        com.tplink.design.dialog.b.d();
        if (bool == null) {
            return;
        }
        if (bool.booleanValue()) {
            a aVar = this.V2;
            if (aVar != null) {
                aVar.a(this.E3.byteValue(), this.E4.byteValue());
            }
            dismiss();
            return;
        }
        com.tplink.design.dialog.b.k(requireContext(), Integer.valueOf(c.k.common_failed), (CharSequence) null);
    }

    public static AtHomeWorkdaySplitEditFragment X3(String str) {
        Bundle bundle = new Bundle();
        bundle.putString(AtHomeBaseActivity.S, str);
        AtHomeWorkdaySplitEditFragment atHomeWorkdaySplitEditFragment = new AtHomeWorkdaySplitEditFragment();
        atHomeWorkdaySplitEditFragment.setArguments(bundle);
        return atHomeWorkdaySplitEditFragment;
    }

    private void Z3(int i10, int i11) {
        for (int i12 = 0; i12 < 7; i12++) {
            boolean z10 = true;
            int i13 = 1 << i12;
            b4(i12, (i10 & i13) > 0);
            if ((i13 & i11) <= 0) {
                z10 = false;
            }
            a4(i12, z10);
        }
    }

    private void a4(int i10, boolean z10) {
        TPCheckbox tPCheckbox;
        switch (i10) {
            case 0:
                tPCheckbox = this.O2.f47400e.f47343d;
                break;
            case 1:
                tPCheckbox = this.O2.f47400e.f47341b;
                break;
            case 2:
                tPCheckbox = this.O2.f47400e.f47345f;
                break;
            case 3:
                tPCheckbox = this.O2.f47400e.f47347h;
                break;
            case 4:
                tPCheckbox = this.O2.f47400e.f47346g;
                break;
            case 5:
                tPCheckbox = this.O2.f47400e.f47342c;
                break;
            case 6:
                tPCheckbox = this.O2.f47400e.f47344e;
                break;
            default:
                return;
        }
        tPCheckbox.setChecked(z10);
    }

    private void b4(int i10, boolean z10) {
        TPCheckbox tPCheckbox;
        switch (i10) {
            case 0:
                tPCheckbox = this.O2.f47398c.f47343d;
                break;
            case 1:
                tPCheckbox = this.O2.f47398c.f47341b;
                break;
            case 2:
                tPCheckbox = this.O2.f47398c.f47345f;
                break;
            case 3:
                tPCheckbox = this.O2.f47398c.f47347h;
                break;
            case 4:
                tPCheckbox = this.O2.f47398c.f47346g;
                break;
            case 5:
                tPCheckbox = this.O2.f47398c.f47342c;
                break;
            case 6:
                tPCheckbox = this.O2.f47398c.f47344e;
                break;
            default:
                return;
        }
        tPCheckbox.setChecked(z10);
    }

    private void c4(boolean z10, int i10) {
        if (z10) {
            this.E4 = Byte.valueOf((byte) (this.E4.byteValue() | (1 << i10)));
            b4(i10, false);
            return;
        }
        this.E4 = Byte.valueOf((byte) (this.E4.byteValue() ^ (1 << i10)));
    }

    private void d4(boolean z10, int i10) {
        if (z10) {
            this.E3 = Byte.valueOf((byte) (this.E3.byteValue() | (1 << i10)));
            a4(i10, false);
            return;
        }
        this.E3 = Byte.valueOf((byte) (this.E3.byteValue() ^ (1 << i10)));
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: J3 */
    public l1 G2(@NonNull View view, @Nullable Bundle bundle) {
        l1 a10 = l1.a(view);
        this.O2 = a10;
        return a10;
    }

    /* access modifiers changed from: protected */
    public void L2(Bundle bundle) {
        super.L2(bundle);
        S3();
    }

    public void Y3(a aVar) {
        this.V2 = aVar;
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
        com.tplink.apps.data.parentalcontrols.athome.model.a c02 = ((AtHomeProfileDetailViewModel) this.V1).c0(this.f36482b2);
        Byte A0 = c02.A0() == null ? this.M4 : c02.A0();
        this.f37121w3 = A0;
        this.E3 = A0;
        Byte y02 = c02.y0() == null ? this.S4 : c02.y0();
        this.M3 = y02;
        this.E4 = y02;
        this.O2.f47402g.setText(getString(c.h.parent_control_tm_edit_work_day_note, getString(c.k.parent_control_time_control_and, getString(c.h.family_care_bed_time), getString(c.k.device_owner_daily_time_title))));
        T3();
        Q3();
        Z3(this.E3.byteValue(), this.E4.byteValue());
        this.O2.f47398c.f47342c.setOnCheckedChangeListener(new j2(this));
        this.O2.f47398c.f47346g.setOnCheckedChangeListener(new j2(this));
        this.O2.f47398c.f47347h.setOnCheckedChangeListener(new j2(this));
        this.O2.f47398c.f47345f.setOnCheckedChangeListener(new j2(this));
        this.O2.f47398c.f47341b.setOnCheckedChangeListener(new j2(this));
        this.O2.f47398c.f47343d.setOnCheckedChangeListener(new j2(this));
        this.O2.f47398c.f47344e.setOnCheckedChangeListener(new j2(this));
        this.O2.f47400e.f47342c.setOnCheckedChangeListener(new k2(this));
        this.O2.f47400e.f47346g.setOnCheckedChangeListener(new k2(this));
        this.O2.f47400e.f47347h.setOnCheckedChangeListener(new k2(this));
        this.O2.f47400e.f47345f.setOnCheckedChangeListener(new k2(this));
        this.O2.f47400e.f47341b.setOnCheckedChangeListener(new k2(this));
        this.O2.f47400e.f47343d.setOnCheckedChangeListener(new k2(this));
        this.O2.f47400e.f47344e.setOnCheckedChangeListener(new k2(this));
        this.O2.f47397b.setOnClickListener(new l2(this));
        this.O2.getRoot().measure(0, 0);
        int measuredHeight = this.O2.getRoot().getMeasuredHeight();
        if (W0() != null) {
            W0().measure(0, 0);
            measuredHeight += W0().getMeasuredHeight();
        }
        W1(Integer.valueOf(measuredHeight));
    }

    /* access modifiers changed from: protected */
    public void z3() {
        ((AtHomeProfileDetailViewModel) this.V1).a0().j(getViewLifecycleOwner(), new i2(this));
    }
}
