package com.tplink.tpm5.component.parentalcontrol.tm.view.timecontrol;

import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.format.DateFormat;
import android.text.style.AbsoluteSizeSpan;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.c;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.util.accessibility.g;
import com.tplink.libtputility.platform.PlatformUtils;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.ClockTimeBean;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.BedTimeBean;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerBean;
import com.tplink.tpm5.component.parentalcontrol.tm.view.ParentControlTMProfileSettingFragment;
import com.tplink.tpm5.component.parentalcontrol.tm.view.base.ParentControlTMBaseFragment;
import com.tplink.tpm5.component.parentalcontrol.tm.viewmodel.i0;
import g8.l;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import jk.a;
import org.jetbrains.annotations.NotNull;

public class ParentControlTMBedtimeEditFragment extends ParentControlTMBaseFragment<l> {

    /* renamed from: t  reason: collision with root package name */
    public static final String f76131t = "data_source";

    /* renamed from: o  reason: collision with root package name */
    private int f76132o;

    /* renamed from: p  reason: collision with root package name */
    private BedTimeBean f76133p;

    /* renamed from: q  reason: collision with root package name */
    private ClockTimeBean f76134q = new ClockTimeBean(true, 0, 300);

    /* renamed from: r  reason: collision with root package name */
    private l f76135r;

    /* renamed from: s  reason: collision with root package name */
    private i0 f76136s;

    private void G1() {
        c cVar = new c();
        cVar.H(((l) this.f28066b).f47386l);
        cVar.K(((l) this.f28066b).f47381g.getId(), 7, ((l) this.f28066b).f47386l.getId(), 7);
        cVar.K(((l) this.f28066b).f47379e.getId(), 6, ((l) this.f28066b).f47386l.getId(), 6);
        cVar.K(((l) this.f28066b).f47379e.getId(), 3, ((l) this.f28066b).f47376b.getId(), 4);
        cVar.r(((l) this.f28066b).f47386l);
    }

    private void H1() {
        int i10 = this.f76132o;
        if (i10 == 33) {
            this.f76133p.setSetupSchoolNightBedTime(this.f76134q.getEnable().booleanValue());
            this.f76133p.setSchoolNightTimeToSleep(this.f76134q.getEnable().booleanValue() ? this.f76134q.getBegin().intValue() : this.f75914l.getBedTimeBean().getSchoolNightTimeToSleep());
            this.f76133p.setSchoolNightTimeToWeekUp(this.f76134q.getEnable().booleanValue() ? this.f76134q.getEnd().intValue() : this.f75914l.getBedTimeBean().getSchoolNightTimeToWeekUp());
        } else if (i10 == 34) {
            this.f76133p.setSetupWeekendNightBedTime(this.f76134q.getEnable().booleanValue());
            this.f76133p.setWeekendNightTimeToSleep(this.f76134q.getEnable().booleanValue() ? this.f76134q.getBegin().intValue() : this.f75914l.getBedTimeBean().getWeekendNightTimeToSleep());
            this.f76133p.setWeekendNightTimeToWeekUp(this.f76134q.getEnable().booleanValue() ? this.f76134q.getEnd().intValue() : this.f75914l.getBedTimeBean().getWeekendNightTimeToWeekUp());
        }
    }

    private SpannableStringBuilder I1(int i10) {
        boolean h10 = PlatformUtils.h(requireContext());
        String B = a.B(i10);
        if (h10) {
            return new SpannableStringBuilder(a.x(i10));
        }
        String J1 = J1(i10);
        int indexOf = B.indexOf(J1);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(B);
        spannableStringBuilder.setSpan(new AbsoluteSizeSpan(16, true), indexOf, J1.length() + indexOf, 33);
        return spannableStringBuilder;
    }

    private String J1(int i10) {
        Calendar instance = Calendar.getInstance();
        instance.setTime(new Date());
        instance.set(11, i10 / 60);
        instance.set(12, i10 % 60);
        instance.set(13, 0);
        return new SimpleDateFormat(DateFormat.getBestDateTimePattern(Locale.getDefault(), "a"), Locale.getDefault()).format(instance.getTime());
    }

    private String K1() {
        int i10 = this.f76132o;
        if (i10 != 33) {
            return i10 != 34 ? "" : getString(R.string.family_care_time_mode_weekends);
        }
        return getString(this.f76136s.l() ? R.string.parent_control_time_limit_bedtime_school_night : R.string.parent_control_time_control_workday);
    }

    private void L1() {
        ClockTimeBean clockTimeBean;
        BedTimeBean g10 = this.f76136s.g();
        this.f76133p = g10;
        if (g10 != null) {
            int i10 = this.f76132o;
            if (33 == i10) {
                clockTimeBean = new ClockTimeBean(this.f76133p.isSetupSchoolNightBedTime(), this.f76133p.getSchoolNightTimeToSleep(), this.f76133p.getSchoolNightTimeToWeekUp());
            } else if (34 == i10) {
                clockTimeBean = new ClockTimeBean(this.f76133p.isSetupWeekendNightBedTime(), this.f76133p.getWeekendNightTimeToSleep(), this.f76133p.getWeekendNightTimeToWeekUp());
            } else {
                return;
            }
            this.f76134q = clockTimeBean;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M1(int i10, int i11) {
        this.f76134q.setBegin(Integer.valueOf(i10));
        this.f76134q.setEnd(Integer.valueOf(i11));
        R1();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N1(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (z11) {
            this.f76134q.setEnable(Boolean.valueOf(z10));
            this.f76135r.f47385k.setEnable(z10);
            this.f76135r.f47386l.setVisibility(this.f76134q.getEnable().booleanValue() ? 0 : 8);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String O1() {
        return g.s(this.f76135r.f47381g.getText().toString(), this.f76135r.f47376b.getText().toString());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String P1() {
        return g.s(this.f76135r.f47379e.getText().toString(), this.f76135r.f47377c.getText().toString());
    }

    public static ParentControlTMBedtimeEditFragment Q1(int i10, OwnerBean ownerBean) {
        Bundle bundle = new Bundle();
        bundle.putInt("data_source", i10);
        bundle.putSerializable(ParentControlTMProfileSettingFragment.M4, ownerBean);
        ParentControlTMBedtimeEditFragment parentControlTMBedtimeEditFragment = new ParentControlTMBedtimeEditFragment();
        parentControlTMBedtimeEditFragment.setArguments(bundle);
        return parentControlTMBedtimeEditFragment;
    }

    private void R1() {
        this.f76135r.f47376b.setTextSize(28.0f);
        this.f76135r.f47377c.setTextSize(28.0f);
        this.f76135r.f47376b.setText(I1(this.f76134q.getBegin().intValue()));
        this.f76135r.f47377c.setText(I1(this.f76134q.getEnd().intValue()));
        this.f76135r.f47385k.setIs24Format(PlatformUtils.h(requireContext()));
        TextView textView = ((l) this.f28066b).f47381g;
        textView.setContentDescription(((l) this.f28066b).f47381g.getText() + ((l) this.f28066b).f47376b.getText().toString());
        TextView textView2 = ((l) this.f28066b).f47379e;
        textView2.setContentDescription(((l) this.f28066b).f47379e.getText() + ((l) this.f28066b).f47377c.getText().toString());
    }

    /* access modifiers changed from: protected */
    /* renamed from: F1 */
    public l q0(@NotNull @NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f76135r = l.d(layoutInflater, viewGroup, false);
        setHasOptionsMenu(true);
        j1(this.f76135r.f47388n.f22378b);
        return this.f76135r;
    }

    public void onResume() {
        super.onResume();
        R1();
    }

    /* access modifiers changed from: protected */
    public void r1() {
        super.r1();
        if (getArguments() != null) {
            this.f76132o = getArguments().getInt("data_source");
        }
        L1();
    }

    /* access modifiers changed from: protected */
    public void u1() {
        H1();
        this.f76136s.t(this.f76133p);
        getParentFragmentManager().u().C(R.id.parental_control_container, ParentControlTMBedtimeFragment.P1(this.f75914l)).r();
    }

    /* access modifiers changed from: protected */
    public void w1() {
        this.f76135r.f47385k.setTime(this.f76134q.getBegin().intValue(), this.f76134q.getEnd().intValue(), PlatformUtils.h(requireContext()));
        this.f76135r.f47385k.setOnTimeChangeListener(new a(this));
        R1();
    }

    /* access modifiers changed from: protected */
    public void x1() {
        this.f76135r.f47388n.f22378b.setTitle(K1());
        int i10 = 0;
        this.f76135r.f47387m.setVisibility(0);
        TPConstraintCardView tPConstraintCardView = this.f76135r.f47386l;
        if (!this.f76134q.getEnable().booleanValue()) {
            i10 = 8;
        }
        tPConstraintCardView.setVisibility(i10);
        this.f76135r.f47387m.setActionChecked(this.f76134q.getEnable().booleanValue());
        this.f76135r.f47387m.getItemViewHelper().t(new b(this));
        this.f76135r.f47384j.setVisibility(8);
        if (g.E(requireContext())) {
            G1();
        }
        g.g(this.f76135r.f47378d).r(new c(this));
        g.g(this.f76135r.f47380f).r(new d(this));
    }

    /* access modifiers changed from: protected */
    public void z1() {
        this.f76136s = (i0) new w0((a1) requireActivity(), (w0.b) new i(requireActivity())).a(i0.class);
    }
}
