package com.tplink.tpm5.component.parentalcontrol.tm.view.timecontrol;

import android.content.Context;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.google.android.material.card.MaterialCardView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.util.accessibility.g;
import com.tplink.libtputility.platform.PlatformUtils;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.BedTimeBean;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerBean;
import com.tplink.tpm5.component.parentalcontrol.tm.view.ParentControlTMProfileSettingFragment;
import com.tplink.tpm5.component.parentalcontrol.tm.view.base.ParentControlTMBaseFragment;
import com.tplink.tpm5.component.parentalcontrol.tm.viewmodel.i0;
import com.tplink.tpm5.util.spannable.d;
import gk.kd;
import jk.a;
import nk.b;
import org.jetbrains.annotations.NotNull;
import sb.c;

public class ParentControlTMBedtimeFragment extends ParentControlTMBaseFragment<kd> {

    /* renamed from: o  reason: collision with root package name */
    private kd f76137o;

    /* renamed from: p  reason: collision with root package name */
    private i0 f76138p;

    /* renamed from: q  reason: collision with root package name */
    private BedTimeBean f76139q;

    /* renamed from: r  reason: collision with root package name */
    private c f76140r;

    private SpannableStringBuilder H1(int i10, int i11) {
        boolean h10 = PlatformUtils.h(requireContext());
        String x10 = h10 ? a.x(i10) : a.B(i10);
        String x11 = h10 ? a.x(i11) : a.B(i11);
        d H = d.H();
        Context requireContext = requireContext();
        return H.x(requireContext, x10 + " - ", R.drawable.svg_moon_enable, b.i(requireContext()), true).append(d.H().x(requireContext(), x11, R.drawable.svg_sun_enable, b.i(requireContext()), true));
    }

    private String I1(int i10, int i11) {
        boolean h10 = PlatformUtils.h(requireContext());
        String x10 = h10 ? a.x(i10) : a.B(i10);
        String x11 = h10 ? a.x(i11) : a.B(i11);
        return x10 + ", " + getString(R.string.led_off_time_to) + ", " + x11;
    }

    private boolean J1() {
        return this.f76138p.k(this.f75914l);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K1(View view) {
        if (this.f76140r == null) {
            this.f76140r = new c();
        }
        if (!this.f76140r.b(sb.d.b("com/tplink/tpm5/component/parentalcontrol/tm/view/timecontrol/ParentControlTMBedtimeFragment", "lambda$initView$0", new Object[]{view}))) {
            R1(33);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L1(View view) {
        if (this.f76140r == null) {
            this.f76140r = new c();
        }
        if (!this.f76140r.b(sb.d.b("com/tplink/tpm5/component/parentalcontrol/tm/view/timecontrol/ParentControlTMBedtimeFragment", "lambda$initView$1", new Object[]{view}))) {
            R1(34);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M1(View view) {
        if (this.f76140r == null) {
            this.f76140r = new c();
        }
        if (!this.f76140r.b(sb.d.b("com/tplink/tpm5/component/parentalcontrol/tm/view/timecontrol/ParentControlTMBedtimeFragment", "lambda$initView$2", new Object[]{view}))) {
            Q1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N1(Boolean bool) {
        if (bool != null) {
            com.tplink.design.dialog.b.d();
            if (bool.booleanValue()) {
                q1();
                return;
            }
            com.tplink.apps.feature.parentalcontrols.athome.utils.d.w(getString(R.string.common_failed_to_save_changes, getString(R.string.family_care_bed_time)), ((kd) this.f21616j).getRoot());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O1(int i10, int i11) {
        this.f76138p.s(Integer.valueOf(i10));
        this.f76138p.r(Integer.valueOf(i11));
        p1();
    }

    public static ParentControlTMBedtimeFragment P1(OwnerBean ownerBean) {
        Bundle bundle = new Bundle();
        bundle.putSerializable(ParentControlTMProfileSettingFragment.M4, ownerBean);
        ParentControlTMBedtimeFragment parentControlTMBedtimeFragment = new ParentControlTMBedtimeFragment();
        parentControlTMBedtimeFragment.setArguments(bundle);
        return parentControlTMBedtimeFragment;
    }

    private void Q1() {
        ParentControlTMWorkdayEditFragment L3 = ParentControlTMWorkdayEditFragment.L3(this.f76138p.j().intValue(), this.f76138p.i().intValue());
        L3.N3(new i(this));
        L3.show(getChildFragmentManager(), ParentControlTMWorkdayEditFragment.class.getName());
    }

    private void R1(int i10) {
        this.f76138p.t(this.f76139q);
        getParentFragmentManager().u().C(R.id.parental_control_container, ParentControlTMBedtimeEditFragment.Q1(i10, this.f75914l)).r();
    }

    /* access modifiers changed from: protected */
    /* renamed from: G1 */
    public kd q0(@NotNull @NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        kd d10 = kd.d(layoutInflater, viewGroup, false);
        this.f76137o = d10;
        d10.f83204c.f22382d.setTitle((int) R.string.family_care_bed_time);
        setHasOptionsMenu(true);
        j1(this.f76137o.f83204c.f22382d);
        return this.f76137o;
    }

    /* access modifiers changed from: protected */
    public void p1() {
        MenuItem menuItem = this.f75916n;
        if (menuItem != null && this.f76138p != null) {
            menuItem.setEnabled(J1());
        }
    }

    /* access modifiers changed from: protected */
    public void r1() {
        super.r1();
        if (this.f76138p.n()) {
            if (this.f76138p.j() == null) {
                this.f76138p.s(Integer.valueOf(this.f75914l.getWorkDayValue()));
            }
            if (this.f76138p.i() == null) {
                this.f76138p.r(Integer.valueOf(this.f75914l.getWeekendValue()));
            }
        }
        BedTimeBean g10 = this.f76138p.g();
        this.f76139q = g10;
        if (g10 == null) {
            this.f76139q = new BedTimeBean();
            BedTimeBean bedTimeBean = this.f75914l.getBedTimeBean();
            this.f76139q.setSetupWeekendNightBedTime(bedTimeBean.isSetupWeekendNightBedTime());
            this.f76139q.setSetupSchoolNightBedTime(bedTimeBean.isSetupSchoolNightBedTime());
            this.f76139q.setWeekendNightTimeToWeekUp(bedTimeBean.getWeekendNightTimeToWeekUp());
            this.f76139q.setWeekendNightTimeToSleep(bedTimeBean.getWeekendNightTimeToSleep());
            this.f76139q.setSchoolNightTimeToWeekUp(bedTimeBean.getSchoolNightTimeToWeekUp());
            this.f76139q.setSchoolNightTimeToSleep(bedTimeBean.getSchoolNightTimeToSleep());
            this.f76138p.t(bedTimeBean);
        }
    }

    /* access modifiers changed from: protected */
    public int s1() {
        return R.menu.mp_menu_save;
    }

    /* access modifiers changed from: protected */
    public int t1() {
        return R.id.common_save;
    }

    /* access modifiers changed from: protected */
    public void u1() {
        if (J1()) {
            A1();
        } else {
            q1();
        }
    }

    /* access modifiers changed from: protected */
    public void v1() {
        if (J1()) {
            this.f75914l.setBedTimeBean(this.f76138p.g());
            this.f76138p.q(this.f75914l);
            com.tplink.design.dialog.b.n(requireContext(), (Integer) null, (CharSequence) null);
            return;
        }
        q1();
    }

    /* access modifiers changed from: protected */
    public void w1() {
    }

    /* access modifiers changed from: protected */
    public void x1() {
        String str;
        TPTwoLineItemView tPTwoLineItemView;
        String str2;
        TPTwoLineItemView tPTwoLineItemView2;
        if (this.f76138p.l()) {
            this.f76137o.f83206e.setTitleText((int) R.string.parent_control_time_limit_bedtime_school_night);
            this.f76137o.f83208g.setTitleText((int) R.string.family_care_time_mode_weekends);
        }
        int i10 = 0;
        if (this.f76139q.isSetupSchoolNightBedTime()) {
            this.f76137o.f83206e.setContentText((CharSequence) H1(this.f76139q.getSchoolNightTimeToSleep(), this.f76139q.getSchoolNightTimeToWeekUp()));
            tPTwoLineItemView = this.f76137o.f83206e;
            str = g.s(tPTwoLineItemView.getTitle().getText().toString(), I1(this.f76139q.getSchoolNightTimeToSleep(), this.f76139q.getSchoolNightTimeToWeekUp()));
        } else {
            this.f76137o.f83206e.setContentText((int) R.string.common_off);
            tPTwoLineItemView = this.f76137o.f83206e;
            str = g.s(tPTwoLineItemView.getTitle().getText().toString(), getString(R.string.common_off));
        }
        tPTwoLineItemView.setContentDescription(str);
        if (this.f76139q.isSetupWeekendNightBedTime()) {
            this.f76137o.f83208g.setContentText((CharSequence) H1(this.f76139q.getWeekendNightTimeToSleep(), this.f76139q.getWeekendNightTimeToWeekUp()));
            tPTwoLineItemView2 = this.f76137o.f83208g;
            str2 = g.s(tPTwoLineItemView2.getTitle().getText().toString(), I1(this.f76139q.getWeekendNightTimeToSleep(), this.f76139q.getWeekendNightTimeToWeekUp()));
        } else {
            this.f76137o.f83208g.setContentText((int) R.string.common_off);
            tPTwoLineItemView2 = this.f76137o.f83208g;
            str2 = g.s(tPTwoLineItemView2.getTitle().getText().toString(), getString(R.string.common_off));
        }
        tPTwoLineItemView2.setContentDescription(str2);
        this.f76137o.f83206e.setOnClickListener(new e(this));
        this.f76137o.f83208g.setOnClickListener(new f(this));
        MaterialCardView materialCardView = this.f76137o.f83207f;
        if (!this.f76138p.n()) {
            i10 = 8;
        }
        materialCardView.setVisibility(i10);
        this.f76137o.f83207f.setOnClickListener(new g(this));
        g.g(this.f76137o.f83207f).g();
    }

    /* access modifiers changed from: protected */
    public void z1() {
        i0 i0Var = (i0) new w0((a1) requireActivity(), (w0.b) new i(requireActivity())).a(i0.class);
        this.f76138p = i0Var;
        i0Var.h().j(getViewLifecycleOwner(), new h(this));
    }
}
