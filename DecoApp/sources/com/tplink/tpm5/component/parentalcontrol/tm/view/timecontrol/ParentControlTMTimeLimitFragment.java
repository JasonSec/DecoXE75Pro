package com.tplink.tpm5.component.parentalcontrol.tm.view.timecontrol;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.design.picker.TPTimePeriodPickerView;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerBean;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.TimeLimitBean;
import com.tplink.tpm5.component.parentalcontrol.tm.view.ParentControlTMProfileSettingFragment;
import com.tplink.tpm5.component.parentalcontrol.tm.view.base.ParentControlTMBaseFragment;
import com.tplink.tpm5.component.parentalcontrol.tm.viewmodel.i0;
import com.tplink.tpm5.util.talkback.b;
import com.zyyoona7.wheel.WheelView;
import gk.md;
import java.util.ArrayList;
import jk.a;
import org.jetbrains.annotations.NotNull;
import sb.c;
import sb.d;

public class ParentControlTMTimeLimitFragment extends ParentControlTMBaseFragment<md> {

    /* renamed from: u  reason: collision with root package name */
    private static final String f76141u = "0";

    /* renamed from: v  reason: collision with root package name */
    private static final String f76142v = "30";

    /* renamed from: o  reason: collision with root package name */
    private md f76143o;

    /* renamed from: p  reason: collision with root package name */
    private i0 f76144p;

    /* renamed from: q  reason: collision with root package name */
    private TPTimePeriodPickerView f76145q;

    /* renamed from: r  reason: collision with root package name */
    private TPTimePeriodPickerView f76146r;

    /* renamed from: s  reason: collision with root package name */
    private TimeLimitBean f76147s;

    /* renamed from: t  reason: collision with root package name */
    private c f76148t;

    private void L1(int i10, int i11, boolean z10) {
        String str;
        TPTimePeriodPickerView tPTimePeriodPickerView = z10 ? this.f76145q : this.f76146r;
        int i12 = 0;
        if (i10 == 0 || i11 == 0) {
            TimeLimitBean timeLimitBean = this.f76147s;
            if (z10) {
                timeLimitBean.setWorkdayLimitTime(false);
                this.f76147s.setWorkdayDailyTime(this.f75914l.getTimeLimitBean().getWorkdayDailyTime());
            } else {
                timeLimitBean.setWeekendLimitTime(false);
                this.f76147s.setWeekendDailyTime(this.f75914l.getTimeLimitBean().getWeekendDailyTime());
            }
            str = "";
            tPTimePeriodPickerView.setHourRightText(str);
        } else {
            int i13 = (i10 - 1) * 60;
            if (i11 - 1 != 0) {
                i12 = 30;
            }
            TimeLimitBean timeLimitBean2 = this.f76147s;
            if (z10) {
                timeLimitBean2.setWorkdayLimitTime(true);
                this.f76147s.setWorkdayDailyTime(i13 + i12);
            } else {
                timeLimitBean2.setWeekendLimitTime(true);
                this.f76147s.setWeekendDailyTime(i13 + i12);
            }
            tPTimePeriodPickerView.setHourRightText(getString(R.string.common_time_hour));
            str = getString(R.string.common_time_minute);
        }
        tPTimePeriodPickerView.setMinuteRightText(str);
        if (z10) {
            b2();
        } else {
            a2();
        }
        p1();
    }

    private String M1(int i10) {
        return a.s(requireContext(), i10);
    }

    private void N1() {
        int i10 = 2;
        if (this.f76147s.isWorkdayLimitTime()) {
            int workdayDailyTime = this.f76147s.getWorkdayDailyTime();
            int i11 = workdayDailyTime / 60;
            int i12 = workdayDailyTime % 60;
            int i13 = i11 + 1;
            this.f76143o.f83703f.setHourWheelSelectPosition(i13);
            this.f76143o.f83703f.setMinuteWheelSelectPosition(i12 == 0 ? 1 : 2);
            L1(i13, i12 == 0 ? 1 : 2, true);
        } else {
            this.f76143o.f83703f.setHourWheelSelectPosition(0);
            this.f76143o.f83703f.setMinuteWheelSelectPosition(0);
            L1(0, 0, true);
        }
        if (this.f76147s.isWeekendLimitTime()) {
            int weekendDailyTime = this.f76147s.getWeekendDailyTime();
            int i14 = weekendDailyTime / 60;
            int i15 = weekendDailyTime % 60;
            int i16 = i14 + 1;
            this.f76143o.f83706i.setHourWheelSelectPosition(i16);
            this.f76143o.f83706i.setMinuteWheelSelectPosition(i15 == 0 ? 1 : 2);
            if (i15 == 0) {
                i10 = 1;
            }
            L1(i16, i10, false);
            return;
        }
        this.f76143o.f83706i.setHourWheelSelectPosition(0);
        this.f76143o.f83706i.setMinuteWheelSelectPosition(0);
        L1(0, 0, false);
    }

    private void O1() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList.add(getString(R.string.parent_control_time_limit_no_limit));
        for (int i10 = 0; i10 < 9; i10++) {
            arrayList.add(Integer.toString(i10));
        }
        arrayList2.add("");
        arrayList2.add("0");
        arrayList2.add(f76142v);
        this.f76145q.setHourWheelData(arrayList);
        this.f76145q.setMinuteWheelData(arrayList2);
        this.f76146r.setHourWheelData(arrayList);
        this.f76146r.setMinuteWheelData(arrayList2);
    }

    private boolean P1() {
        return this.f76144p.m(this.f75914l, this.f76147s);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q1(View view) {
        if (this.f76148t == null) {
            this.f76148t = new c();
        }
        if (!this.f76148t.b(d.b("com/tplink/tpm5/component/parentalcontrol/tm/view/timecontrol/ParentControlTMTimeLimitFragment", "lambda$initView$0", new Object[]{view}))) {
            if (this.f76145q.getVisibility() != 0) {
                this.f76145q.setVisibility(0);
            } else {
                this.f76145q.setVisibility(8);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R1(View view) {
        if (this.f76148t == null) {
            this.f76148t = new c();
        }
        if (!this.f76148t.b(d.b("com/tplink/tpm5/component/parentalcontrol/tm/view/timecontrol/ParentControlTMTimeLimitFragment", "lambda$initView$1", new Object[]{view}))) {
            if (this.f76146r.getVisibility() != 0) {
                this.f76146r.setVisibility(0);
                this.f76143o.f83705h.K(true);
                return;
            }
            this.f76146r.setVisibility(8);
            this.f76143o.f83705h.K(false);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S1(View view) {
        if (this.f76148t == null) {
            this.f76148t = new c();
        }
        if (!this.f76148t.b(d.b("com/tplink/tpm5/component/parentalcontrol/tm/view/timecontrol/ParentControlTMTimeLimitFragment", "lambda$initView$2", new Object[]{view}))) {
            c2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T1(WheelView wheelView, com.zyyoona7.wheel.adapter.a aVar, int i10) {
        if (i10 == 0 && this.f76145q.getMinuteWheelSelectPosition() != 0) {
            this.f76145q.setMinuteWheelSelectPosition(0);
        } else if (i10 == 1 && (this.f76145q.getMinuteWheelSelectPosition() == 0 || this.f76145q.getMinuteWheelSelectPosition() == 1)) {
            this.f76145q.setMinuteWheelSelectPosition(2);
        } else if ((i10 == 9 && this.f76145q.getMinuteWheelSelectPosition() == 2) || (i10 > 0 && this.f76145q.getMinuteWheelSelectPosition() == 0)) {
            this.f76145q.setMinuteWheelSelectPosition(1);
        }
        L1(i10, this.f76145q.getMinuteWheelSelectPosition(), true);
        if (b.a(requireContext())) {
            ((md) this.f21616j).getRoot().announceForAccessibility(this.f76143o.f83702e.getContent().getText());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U1(WheelView wheelView, com.zyyoona7.wheel.adapter.a aVar, int i10) {
        if (i10 == 0 && this.f76145q.getHourWheelSelectPosition() != 0) {
            this.f76145q.setHourWheelSelectPosition(0);
        } else if (i10 == 1 && (this.f76145q.getHourWheelSelectPosition() == 0 || this.f76145q.getHourWheelSelectPosition() == 1)) {
            this.f76145q.setHourWheelSelectPosition(2);
        } else if (i10 == 2) {
            if (this.f76145q.getHourWheelSelectPosition() == 9) {
                this.f76145q.setHourWheelSelectPosition(8);
            }
            if (this.f76145q.getHourWheelSelectPosition() == 0) {
                this.f76145q.setHourWheelSelectPosition(1);
            }
        }
        L1(this.f76145q.getHourWheelSelectPosition(), i10, true);
        if (b.a(requireContext())) {
            ((md) this.f21616j).getRoot().announceForAccessibility(this.f76143o.f83702e.getContent().getText());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V1(WheelView wheelView, com.zyyoona7.wheel.adapter.a aVar, int i10) {
        if (i10 == 0 && this.f76146r.getMinuteWheelSelectPosition() != 0) {
            this.f76146r.setMinuteWheelSelectPosition(0);
        } else if (i10 == 1 && (this.f76146r.getMinuteWheelSelectPosition() == 0 || this.f76146r.getMinuteWheelSelectPosition() == 1)) {
            this.f76146r.setMinuteWheelSelectPosition(2);
        } else if ((i10 == 9 && this.f76146r.getMinuteWheelSelectPosition() == 2) || (i10 > 0 && this.f76146r.getMinuteWheelSelectPosition() == 0)) {
            this.f76146r.setMinuteWheelSelectPosition(1);
        }
        L1(i10, this.f76146r.getMinuteWheelSelectPosition(), false);
        if (b.a(requireContext())) {
            ((md) this.f21616j).getRoot().announceForAccessibility(this.f76143o.f83705h.getContent().getText());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W1(WheelView wheelView, com.zyyoona7.wheel.adapter.a aVar, int i10) {
        if (i10 == 0 && this.f76146r.getHourWheelSelectPosition() != 0) {
            this.f76146r.setHourWheelSelectPosition(0);
        } else if (i10 == 1 && (this.f76146r.getHourWheelSelectPosition() == 0 || this.f76146r.getHourWheelSelectPosition() == 1)) {
            this.f76146r.setHourWheelSelectPosition(2);
        } else if (i10 == 2) {
            if (this.f76146r.getHourWheelSelectPosition() == 9) {
                this.f76146r.setHourWheelSelectPosition(8);
            }
            if (this.f76146r.getHourWheelSelectPosition() == 0) {
                this.f76146r.setHourWheelSelectPosition(1);
            }
        }
        L1(this.f76146r.getHourWheelSelectPosition(), i10, false);
        if (b.a(requireContext())) {
            ((md) this.f21616j).getRoot().announceForAccessibility(this.f76143o.f83705h.getContent().getText());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X1(Boolean bool) {
        if (bool != null) {
            com.tplink.design.dialog.b.d();
            if (bool.booleanValue()) {
                q1();
                return;
            }
            com.tplink.apps.feature.parentalcontrols.athome.utils.d.w(getString(R.string.common_failed_to_save_changes, getString(R.string.device_owner_daily_time_title)), ((md) this.f21616j).getRoot());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y1(int i10, int i11) {
        this.f76144p.s(Integer.valueOf(i10));
        this.f76144p.r(Integer.valueOf(i11));
        p1();
    }

    public static ParentControlTMTimeLimitFragment Z1(OwnerBean ownerBean) {
        Bundle bundle = new Bundle();
        bundle.putSerializable(ParentControlTMProfileSettingFragment.M4, ownerBean);
        ParentControlTMTimeLimitFragment parentControlTMTimeLimitFragment = new ParentControlTMTimeLimitFragment();
        parentControlTMTimeLimitFragment.setArguments(bundle);
        return parentControlTMTimeLimitFragment;
    }

    private void a2() {
        this.f76143o.f83705h.setContentText(this.f76147s.isWeekendLimitTime() ? M1(this.f76147s.getWeekendDailyTime()) : getString(R.string.parent_control_time_limit_no_limit));
    }

    private void b2() {
        this.f76143o.f83702e.setContentText(this.f76147s.isWorkdayLimitTime() ? M1(this.f76147s.getWorkdayDailyTime()) : getString(R.string.parent_control_time_limit_no_limit));
    }

    private void c2() {
        ParentControlTMWorkdayEditFragment L3 = ParentControlTMWorkdayEditFragment.L3(this.f76144p.j().intValue(), this.f76144p.i().intValue());
        L3.N3(new j(this));
        L3.show(getChildFragmentManager(), ParentControlTMWorkdayEditFragment.class.getName());
    }

    /* access modifiers changed from: protected */
    /* renamed from: K1 */
    public md q0(@NotNull @NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        md d10 = md.d(layoutInflater, viewGroup, false);
        this.f76143o = d10;
        this.f76145q = d10.f83703f;
        this.f76146r = d10.f83706i;
        d10.f83700c.f22382d.setTitle((int) R.string.device_owner_daily_time_title);
        setHasOptionsMenu(true);
        j1(this.f76143o.f83700c.f22382d);
        return this.f76143o;
    }

    /* access modifiers changed from: protected */
    public void p1() {
        MenuItem menuItem = this.f75916n;
        if (menuItem != null && this.f76144p != null) {
            menuItem.setEnabled(P1());
        }
    }

    /* access modifiers changed from: protected */
    public void r1() {
        super.r1();
        if (this.f76144p.n()) {
            if (this.f76144p.j() == null) {
                this.f76144p.s(Integer.valueOf(this.f75914l.getWorkDayValue()));
            }
            if (this.f76144p.i() == null) {
                this.f76144p.r(Integer.valueOf(this.f75914l.getWeekendValue()));
            }
        }
        this.f76147s = new TimeLimitBean();
        TimeLimitBean timeLimitBean = this.f75914l.getTimeLimitBean();
        this.f76147s.setWorkdayLimitTime(timeLimitBean.isWorkdayLimitTime());
        this.f76147s.setWorkdayDailyTime(timeLimitBean.getWorkdayDailyTime());
        this.f76147s.setWeekendLimitTime(timeLimitBean.isWeekendLimitTime());
        this.f76147s.setWeekendDailyTime(timeLimitBean.getWeekendDailyTime());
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
        if (P1()) {
            A1();
        } else {
            q1();
        }
    }

    /* access modifiers changed from: protected */
    public void v1() {
        if (P1()) {
            this.f75914l.setTimeLimitBean(this.f76147s);
            this.f76144p.q(this.f75914l);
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
        O1();
        N1();
        this.f76143o.f83704g.setVisibility(this.f76144p.n() ? 0 : 8);
        this.f76143o.f83702e.setOnClickListener(new k(this));
        this.f76143o.f83705h.setOnClickListener(new l(this));
        this.f76143o.f83704g.setOnClickListener(new m(this));
        g.g(this.f76143o.f83704g).g();
        this.f76145q.setHourWheelOnSelectListener(new n(this));
        this.f76145q.setMinuteWheelOnSelectListener(new o(this));
        this.f76146r.setHourWheelOnSelectListener(new p(this));
        this.f76146r.setMinuteWheelOnSelectListener(new q(this));
    }

    /* access modifiers changed from: protected */
    public void z1() {
        i0 i0Var = (i0) new w0((a1) requireActivity(), (w0.b) new i(requireActivity())).a(i0.class);
        this.f76144p = i0Var;
        i0Var.h().j(this, new r(this));
    }
}
