package com.tplink.tpm5.component.more.camerasecurity.view;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.google.android.material.card.MaterialCardView;
import com.tplink.apps.extensions.resource.k;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.divider.MaterialDivider;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.picker.TPTimePickerView;
import com.tplink.design.radio.TPRadioButton;
import com.tplink.design.switchmaterial.TPSwitch;
import com.tplink.design.util.accessibility.g;
import com.tplink.libtputility.platform.PlatformUtils;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseFragment;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.camerasecurity.repository.bo.CameraSecurityBean;
import com.tplink.tpm5.component.more.camerasecurity.repository.bo.TimeBlockBean;
import com.tplink.tpm5.component.more.camerasecurity.repository.bo.TimeBlockModeBean;
import com.tplink.tpm5.component.more.camerasecurity.viewmodel.y;
import com.tplink.tpm5.util.talkback.b;
import gk.o8;
import sb.c;
import sb.d;

public class BlockScheduleFragment extends BaseFragment<o8> {

    /* renamed from: q  reason: collision with root package name */
    public static final String f61510q = "block_schedule_status";

    /* renamed from: r  reason: collision with root package name */
    private static final int f61511r = 0;

    /* renamed from: s  reason: collision with root package name */
    private static final int f61512s = 1;

    /* renamed from: t  reason: collision with root package name */
    private static final int f61513t = 2;

    /* renamed from: l  reason: collision with root package name */
    private y f61514l;

    /* renamed from: m  reason: collision with root package name */
    private a f61515m;

    /* renamed from: n  reason: collision with root package name */
    private int f61516n = 0;

    /* renamed from: o  reason: collision with root package name */
    private boolean f61517o;

    /* renamed from: p  reason: collision with root package name */
    private c f61518p;

    public interface a {
        void a(TimeBlockBean timeBlockBean);
    }

    private void A2(TPTwoLineItemView tPTwoLineItemView, TPTwoLineItemView tPTwoLineItemView2, TimeBlockModeBean timeBlockModeBean) {
        int i10 = 1200;
        String y10 = jk.a.y(getContext(), 1200);
        int i11 = 450;
        String y11 = jk.a.y(getContext(), 450);
        String u10 = jk.a.u(getContext(), 1200);
        String u11 = jk.a.u(getContext(), 450);
        if (timeBlockModeBean.getTimeBegin() != null) {
            i10 = timeBlockModeBean.getTimeBegin().intValue();
            y10 = jk.a.y(getContext(), i10);
            u10 = jk.a.u(getContext(), i10);
        }
        if (timeBlockModeBean.getTimeEnd() != null) {
            i11 = timeBlockModeBean.getTimeEnd().intValue();
            y11 = jk.a.y(getContext(), i11);
            u11 = jk.a.u(getContext(), i11);
        }
        if (i11 >= 0 && i10 >= i11) {
            String string = getString(R.string.common_brackets_placeholder_format, y11, getString(R.string.led_next_day));
            u11 = g.s(u11, getString(R.string.led_next_day));
            y11 = string;
        }
        tPTwoLineItemView.setContentText(y10);
        tPTwoLineItemView2.setContentText(y11);
        String[] strArr = {getString(R.string.common_from), u10};
        Boolean bool = Boolean.TRUE;
        String t10 = g.t(strArr, bool);
        String t11 = g.t(new String[]{getString(R.string.led_off_time_to), u11}, bool);
        g.g(tPTwoLineItemView).r(new s(t10));
        g.g(tPTwoLineItemView2).r(new t(t11));
    }

    private void B2(TimeBlockModeBean timeBlockModeBean, TPTimePickerView tPTimePickerView, TPTimePickerView tPTimePickerView2) {
        if (timeBlockModeBean != null && timeBlockModeBean.getTimeBegin() != null && timeBlockModeBean.getTimeEnd() != null) {
            int intValue = timeBlockModeBean.getTimeBegin().intValue() / 60;
            int intValue2 = timeBlockModeBean.getTimeBegin().intValue() % 60;
            int intValue3 = timeBlockModeBean.getTimeEnd().intValue() / 60;
            int intValue4 = timeBlockModeBean.getTimeEnd().intValue() % 60;
            if (PlatformUtils.h(requireActivity())) {
                tPTimePickerView.setTimeFor24(intValue, intValue2, 0);
            } else if (intValue < 12) {
                tPTimePickerView.setTimeFor12(intValue, intValue2, 0, true);
            } else {
                if (intValue != 12) {
                    intValue -= 12;
                }
                tPTimePickerView.setTimeFor12(intValue, intValue2, 0, false);
            }
            if (PlatformUtils.h(requireActivity())) {
                tPTimePickerView2.setTimeFor24(intValue3, intValue4, 0);
            } else if (intValue3 < 12) {
                tPTimePickerView2.setTimeFor12(intValue3, intValue4, 0, true);
            } else {
                if (intValue3 != 12) {
                    intValue3 -= 12;
                }
                tPTimePickerView2.setTimeFor12(intValue3, intValue4, 0, false);
            }
        }
    }

    private void C2() {
        ((o8) this.f21616j).f84142t.setVisibility(8);
        ((o8) this.f21616j).f84140r.setVisibility(8);
        ((o8) this.f21616j).A.setVisibility(8);
        ((o8) this.f21616j).f84147y.setVisibility(8);
        if (((o8) this.f21616j).f84143u.getActionSwitch().isChecked()) {
            ((o8) this.f21616j).f84141s.setVisibility(0);
            ((o8) this.f21616j).f84139q.setVisibility(0);
            ((o8) this.f21616j).f84138p.setVisibility(0);
        } else {
            ((o8) this.f21616j).f84141s.setVisibility(8);
            ((o8) this.f21616j).f84139q.setVisibility(8);
            ((o8) this.f21616j).f84138p.setVisibility(8);
        }
        if (((o8) this.f21616j).B.getActionSwitch().isChecked()) {
            ((o8) this.f21616j).f84148z.setVisibility(0);
            ((o8) this.f21616j).f84146x.setVisibility(0);
            ((o8) this.f21616j).f84145w.setVisibility(0);
            return;
        }
        ((o8) this.f21616j).f84148z.setVisibility(8);
        ((o8) this.f21616j).f84146x.setVisibility(8);
        ((o8) this.f21616j).f84145w.setVisibility(8);
    }

    private void D2(boolean z10, TimeBlockBean timeBlockBean) {
        TimeBlockModeBean timeBlockModeBean;
        boolean z11 = false;
        if (timeBlockBean != null && timeBlockBean.getWorkday() != null) {
            T t10 = this.f21616j;
            A2(((o8) t10).f84141s, ((o8) t10).f84139q, timeBlockBean.getWorkday());
            if (timeBlockBean.getWorkday().getEnable() == null || timeBlockBean.getWorkday().getEnable().booleanValue() || timeBlockBean.getWeekend().getEnable() == null || timeBlockBean.getWeekend().getEnable().booleanValue()) {
                TPSwitch actionSwitch = ((o8) this.f21616j).f84143u.getActionSwitch();
                if (timeBlockBean.getWorkday().getEnable() != null && timeBlockBean.getWorkday().getEnable().booleanValue()) {
                    z11 = true;
                }
                actionSwitch.setChecked(z11);
            } else {
                ((o8) this.f21616j).f84143u.getActionSwitch().setChecked(true);
                y yVar = this.f61514l;
                Boolean bool = Boolean.TRUE;
                yVar.P0(-1, -1, -1, -1, -1, -1, bool, bool);
            }
            timeBlockModeBean = timeBlockBean.getWorkday();
        } else if (this.f61514l.T() != null && this.f61514l.T().getWorkday() != null) {
            T t11 = this.f21616j;
            A2(((o8) t11).f84141s, ((o8) t11).f84139q, this.f61514l.T().getWorkday());
            TPSwitch actionSwitch2 = ((o8) this.f21616j).f84143u.getActionSwitch();
            if (this.f61514l.T().getWorkday().getEnable() != null && this.f61514l.T().getWorkday().getEnable().booleanValue()) {
                z11 = true;
            }
            actionSwitch2.setChecked(z11);
            if (z10) {
                timeBlockModeBean = this.f61514l.T().getWorkday();
            } else {
                return;
            }
        } else {
            return;
        }
        T t12 = this.f21616j;
        B2(timeBlockModeBean, ((o8) t12).f84142t, ((o8) t12).f84140r);
    }

    private void E2(boolean z10, TimeBlockBean timeBlockBean) {
        TimeBlockModeBean timeBlockModeBean;
        boolean z11 = false;
        if (timeBlockBean != null && timeBlockBean.getWeekend() != null) {
            T t10 = this.f21616j;
            A2(((o8) t10).f84148z, ((o8) t10).f84146x, timeBlockBean.getWeekend());
            if (timeBlockBean.getWorkday().getEnable() == null || timeBlockBean.getWorkday().getEnable().booleanValue() || timeBlockBean.getWeekend().getEnable() == null || timeBlockBean.getWeekend().getEnable().booleanValue()) {
                TPSwitch actionSwitch = ((o8) this.f21616j).B.getActionSwitch();
                if (timeBlockBean.getWeekend().getEnable() != null && timeBlockBean.getWeekend().getEnable().booleanValue()) {
                    z11 = true;
                }
                actionSwitch.setChecked(z11);
            } else {
                ((o8) this.f21616j).B.getActionSwitch().setChecked(true);
                y yVar = this.f61514l;
                Boolean bool = Boolean.TRUE;
                yVar.P0(-1, -1, -1, -1, -1, -1, bool, bool);
            }
            timeBlockModeBean = timeBlockBean.getWeekend();
        } else if (this.f61514l.T() != null && this.f61514l.T().getWeekend() != null) {
            T t11 = this.f21616j;
            A2(((o8) t11).f84148z, ((o8) t11).f84146x, this.f61514l.T().getWeekend());
            TPSwitch actionSwitch2 = ((o8) this.f21616j).B.getActionSwitch();
            if (this.f61514l.T().getWeekend().getEnable() != null && this.f61514l.T().getWeekend().getEnable().booleanValue()) {
                z11 = true;
            }
            actionSwitch2.setChecked(z11);
            if (z10) {
                timeBlockModeBean = this.f61514l.T().getWeekend();
            } else {
                return;
            }
        } else {
            return;
        }
        T t12 = this.f21616j;
        B2(timeBlockModeBean, ((o8) t12).A, ((o8) t12).f84147y);
    }

    private void O1() {
        this.f61514l.y0();
        a aVar = this.f61515m;
        if (aVar != null) {
            aVar.a(this.f61514l.T());
        }
    }

    private void P1() {
        if (getArguments() != null && getArguments().containsKey(f61510q)) {
            this.f61517o = getArguments().getBoolean(f61510q);
        }
    }

    private void Q1() {
        T t10 = this.f21616j;
        t2(((o8) t10).f84133k, ((o8) t10).f84134l);
        T t11 = this.f21616j;
        t2(((o8) t11).f84131i, ((o8) t11).f84132j);
        T t12 = this.f21616j;
        t2(((o8) t12).f84141s, ((o8) t12).f84142t);
        T t13 = this.f21616j;
        t2(((o8) t13).f84139q, ((o8) t13).f84140r);
        T t14 = this.f21616j;
        t2(((o8) t14).f84148z, ((o8) t14).A);
        T t15 = this.f21616j;
        t2(((o8) t15).f84146x, ((o8) t15).f84147y);
        g.g(((o8) this.f21616j).f84135m).g();
    }

    private void R1() {
        if (this.f61517o) {
            y2(this.f61514l.F());
            s2();
        } else {
            y2(this.f61514l.R());
        }
        ((o8) this.f21616j).f84126d.getActionRadio().setClickable(false);
        ((o8) this.f21616j).f84124b.getActionRadio().setClickable(false);
        ((o8) this.f21616j).f84128f.getActionRadio().setClickable(false);
        ((o8) this.f21616j).f84126d.setOnClickListener(new x(this));
        ((o8) this.f21616j).f84124b.setOnClickListener(new i(this));
        ((o8) this.f21616j).f84128f.setOnClickListener(new j(this));
        ((o8) this.f21616j).f84133k.setOnClickListener(new k(this));
        ((o8) this.f21616j).f84131i.setOnClickListener(new l(this));
        ((o8) this.f21616j).f84134l.setOnTimeSelectedListener(new m(this));
        ((o8) this.f21616j).f84132j.setOnTimeSelectedListener(new n(this));
        ((o8) this.f21616j).f84143u.getActionSwitch().setOnUserCheckedChangeListener(new o(this));
        ((o8) this.f21616j).f84141s.setOnClickListener(new q(this));
        ((o8) this.f21616j).f84139q.setOnClickListener(new r(this));
        ((o8) this.f21616j).f84142t.setOnTimeSelectedListener(new y(this));
        ((o8) this.f21616j).f84140r.setOnTimeSelectedListener(new z(this));
        ((o8) this.f21616j).B.getActionSwitch().setOnUserCheckedChangeListener(new a0(this));
        ((o8) this.f21616j).f84148z.setOnClickListener(new b0(this));
        ((o8) this.f21616j).f84146x.setOnClickListener(new c0(this));
        ((o8) this.f21616j).A.setOnTimeSelectedListener(new f(this));
        ((o8) this.f21616j).f84147y.setOnTimeSelectedListener(new g(this));
        ((o8) this.f21616j).f84136n.setOnClickListener(new h(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S1(View view) {
        if (this.f61518p == null) {
            this.f61518p = new c();
        }
        if (!this.f61518p.b(d.b("com/tplink/tpm5/component/more/camerasecurity/view/BlockScheduleFragment", "lambda$initView$1", new Object[]{view}))) {
            this.f61516n = 0;
            u2();
            ((o8) this.f21616j).f84129g.setVisibility(8);
            ((o8) this.f21616j).f84137o.setVisibility(8);
            ((o8) this.f21616j).f84144v.setVisibility(8);
            ((o8) this.f21616j).f84135m.setVisibility(8);
            this.f61514l.J0(Boolean.FALSE, (String) null);
            O1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T1(View view) {
        if (this.f61518p == null) {
            this.f61518p = new c();
        }
        int i10 = 0;
        if (!this.f61518p.b(d.b("com/tplink/tpm5/component/more/camerasecurity/view/BlockScheduleFragment", "lambda$initView$10", new Object[]{view}))) {
            ((o8) this.f21616j).f84142t.setVisibility(8);
            T t10 = this.f21616j;
            TPTimePickerView tPTimePickerView = ((o8) t10).f84140r;
            if (((o8) t10).f84140r.getVisibility() == 0) {
                i10 = 8;
            }
            tPTimePickerView.setVisibility(i10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U1(boolean z10, int i10, int i11, int i12, boolean z11) {
        int selectedMinute;
        String B;
        if (z10) {
            selectedMinute = (((o8) this.f21616j).f84142t.getSelectedHour() * 60) + ((o8) this.f21616j).f84142t.getSelectedMinute();
            B = jk.a.x(selectedMinute);
        } else {
            selectedMinute = ((o8) this.f21616j).f84142t.getSelectedMinute() + (((z11 ? 0 : 12) + (((o8) this.f21616j).f84142t.getSelectedHour() % 12)) * 60);
            B = jk.a.B(selectedMinute);
        }
        this.f61514l.O0(-1, -1, selectedMinute, -1, -1, -1);
        D2(false, (TimeBlockBean) null);
        O1();
        if (b.a(requireContext())) {
            ((o8) this.f21616j).getRoot().announceForAccessibility(B);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V1(boolean z10, int i10, int i11, int i12, boolean z11) {
        int selectedMinute;
        String B;
        if (z10) {
            selectedMinute = (((o8) this.f21616j).f84140r.getSelectedHour() * 60) + ((o8) this.f21616j).f84140r.getSelectedMinute();
            B = jk.a.x(selectedMinute);
        } else {
            selectedMinute = ((o8) this.f21616j).f84140r.getSelectedMinute() + (((z11 ? 0 : 12) + (((o8) this.f21616j).f84140r.getSelectedHour() % 12)) * 60);
            B = jk.a.B(selectedMinute);
        }
        this.f61514l.O0(-1, -1, -1, selectedMinute, -1, -1);
        D2(false, (TimeBlockBean) null);
        O1();
        if (b.a(requireContext())) {
            ((o8) this.f21616j).getRoot().announceForAccessibility(B);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W1(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (z11) {
            if (z10 || ((o8) this.f21616j).f84143u.getActionSwitch().isChecked()) {
                this.f61514l.P0(-1, -1, -1, -1, -1, -1, (Boolean) null, Boolean.valueOf(z10));
            } else {
                z10 = true;
                ((o8) this.f21616j).B.getActionSwitch().setChecked(true);
                x2();
            }
            int i10 = 0;
            ((o8) this.f21616j).f84148z.setVisibility(z10 ? 0 : 8);
            ((o8) this.f21616j).f84146x.setVisibility(z10 ? 0 : 8);
            MaterialDivider materialDivider = ((o8) this.f21616j).f84145w;
            if (!z10) {
                i10 = 8;
            }
            materialDivider.setVisibility(i10);
            if (!z10) {
                ((o8) this.f21616j).A.setVisibility(8);
                ((o8) this.f21616j).f84147y.setVisibility(8);
            }
            O1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X1(View view) {
        if (this.f61518p == null) {
            this.f61518p = new c();
        }
        int i10 = 0;
        if (!this.f61518p.b(d.b("com/tplink/tpm5/component/more/camerasecurity/view/BlockScheduleFragment", "lambda$initView$14", new Object[]{view}))) {
            T t10 = this.f21616j;
            TPTimePickerView tPTimePickerView = ((o8) t10).A;
            if (((o8) t10).A.getVisibility() == 0) {
                i10 = 8;
            }
            tPTimePickerView.setVisibility(i10);
            ((o8) this.f21616j).f84147y.setVisibility(8);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y1(View view) {
        if (this.f61518p == null) {
            this.f61518p = new c();
        }
        int i10 = 0;
        if (!this.f61518p.b(d.b("com/tplink/tpm5/component/more/camerasecurity/view/BlockScheduleFragment", "lambda$initView$15", new Object[]{view}))) {
            ((o8) this.f21616j).A.setVisibility(8);
            T t10 = this.f21616j;
            TPTimePickerView tPTimePickerView = ((o8) t10).f84147y;
            if (((o8) t10).f84147y.getVisibility() == 0) {
                i10 = 8;
            }
            tPTimePickerView.setVisibility(i10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z1(boolean z10, int i10, int i11, int i12, boolean z11) {
        int selectedMinute;
        String B;
        if (z10) {
            selectedMinute = (((o8) this.f21616j).A.getSelectedHour() * 60) + ((o8) this.f21616j).A.getSelectedMinute();
            B = jk.a.x(selectedMinute);
        } else {
            selectedMinute = ((o8) this.f21616j).A.getSelectedMinute() + (((z11 ? 0 : 12) + (((o8) this.f21616j).A.getSelectedHour() % 12)) * 60);
            B = jk.a.B(selectedMinute);
        }
        this.f61514l.O0(-1, -1, -1, -1, selectedMinute, -1);
        E2(false, (TimeBlockBean) null);
        O1();
        if (b.a(requireContext())) {
            ((o8) this.f21616j).getRoot().announceForAccessibility(B);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a2(boolean z10, int i10, int i11, int i12, boolean z11) {
        int selectedMinute;
        String B;
        if (z10) {
            selectedMinute = (((o8) this.f21616j).f84147y.getSelectedHour() * 60) + ((o8) this.f21616j).f84147y.getSelectedMinute();
            B = jk.a.x(selectedMinute);
        } else {
            selectedMinute = ((o8) this.f21616j).f84147y.getSelectedMinute() + (((z11 ? 0 : 12) + (((o8) this.f21616j).f84147y.getSelectedHour() % 12)) * 60);
            B = jk.a.B(selectedMinute);
        }
        this.f61514l.O0(-1, -1, -1, -1, -1, selectedMinute);
        E2(false, (TimeBlockBean) null);
        O1();
        if (b.a(requireContext())) {
            ((o8) this.f21616j).getRoot().announceForAccessibility(B);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b2(byte b10) {
        O1();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c2(View view) {
        if (this.f61518p == null) {
            this.f61518p = new c();
        }
        if (!this.f61518p.b(d.b("com/tplink/tpm5/component/more/camerasecurity/view/BlockScheduleFragment", "lambda$initView$19", new Object[]{view}))) {
            CameraWorkdayEditFragment cameraWorkdayEditFragment = new CameraWorkdayEditFragment();
            cameraWorkdayEditFragment.N3(new p(this));
            cameraWorkdayEditFragment.show(getChildFragmentManager(), CameraWorkdayEditFragment.class.getName());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d2(View view) {
        if (this.f61518p == null) {
            this.f61518p = new c();
        }
        if (!this.f61518p.b(d.b("com/tplink/tpm5/component/more/camerasecurity/view/BlockScheduleFragment", "lambda$initView$2", new Object[]{view}))) {
            this.f61516n = 1;
            u2();
            ((o8) this.f21616j).f84129g.setVisibility(0);
            ((o8) this.f21616j).f84137o.setVisibility(8);
            ((o8) this.f21616j).f84144v.setVisibility(8);
            ((o8) this.f21616j).f84135m.setVisibility(8);
            this.f61514l.J0(Boolean.TRUE, "daily");
            O1();
            ((o8) this.f21616j).f84133k.sendAccessibilityEvent(8);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e2(View view) {
        if (this.f61518p == null) {
            this.f61518p = new c();
        }
        if (!this.f61518p.b(d.b("com/tplink/tpm5/component/more/camerasecurity/view/BlockScheduleFragment", "lambda$initView$3", new Object[]{view}))) {
            this.f61516n = 2;
            u2();
            ((o8) this.f21616j).f84129g.setVisibility(8);
            ((o8) this.f21616j).f84137o.setVisibility(0);
            ((o8) this.f21616j).f84144v.setVisibility(0);
            ((o8) this.f21616j).f84135m.setVisibility(0);
            this.f61514l.J0(Boolean.TRUE, "workday");
            O1();
            ((o8) this.f21616j).f84143u.sendAccessibilityEvent(8);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f2(View view) {
        if (this.f61518p == null) {
            this.f61518p = new c();
        }
        int i10 = 0;
        if (!this.f61518p.b(d.b("com/tplink/tpm5/component/more/camerasecurity/view/BlockScheduleFragment", "lambda$initView$4", new Object[]{view}))) {
            T t10 = this.f21616j;
            TPTimePickerView tPTimePickerView = ((o8) t10).f84134l;
            if (((o8) t10).f84134l.getVisibility() == 0) {
                i10 = 8;
            }
            tPTimePickerView.setVisibility(i10);
            ((o8) this.f21616j).f84132j.setVisibility(8);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g2(View view) {
        if (this.f61518p == null) {
            this.f61518p = new c();
        }
        int i10 = 0;
        if (!this.f61518p.b(d.b("com/tplink/tpm5/component/more/camerasecurity/view/BlockScheduleFragment", "lambda$initView$5", new Object[]{view}))) {
            ((o8) this.f21616j).f84134l.setVisibility(8);
            T t10 = this.f21616j;
            TPTimePickerView tPTimePickerView = ((o8) t10).f84132j;
            if (((o8) t10).f84132j.getVisibility() == 0) {
                i10 = 8;
            }
            tPTimePickerView.setVisibility(i10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h2(boolean z10, int i10, int i11, int i12, boolean z11) {
        int selectedMinute;
        String B;
        if (z10) {
            selectedMinute = (((o8) this.f21616j).f84134l.getSelectedHour() * 60) + ((o8) this.f21616j).f84134l.getSelectedMinute();
            B = jk.a.x(selectedMinute);
        } else {
            selectedMinute = ((o8) this.f21616j).f84134l.getSelectedMinute() + (((z11 ? 0 : 12) + (((o8) this.f21616j).f84134l.getSelectedHour() % 12)) * 60);
            B = jk.a.B(selectedMinute);
        }
        this.f61514l.O0(selectedMinute, -1, -1, -1, -1, -1);
        z2(false, (TimeBlockBean) null);
        O1();
        if (b.a(requireContext())) {
            ((o8) this.f21616j).getRoot().announceForAccessibility(B);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i2(boolean z10, int i10, int i11, int i12, boolean z11) {
        int selectedMinute;
        String B;
        if (z10) {
            selectedMinute = (((o8) this.f21616j).f84132j.getSelectedHour() * 60) + ((o8) this.f21616j).f84132j.getSelectedMinute();
            B = jk.a.x(selectedMinute);
        } else {
            selectedMinute = ((o8) this.f21616j).f84132j.getSelectedMinute() + (((z11 ? 0 : 12) + (((o8) this.f21616j).f84132j.getSelectedHour() % 12)) * 60);
            B = jk.a.B(selectedMinute);
        }
        this.f61514l.O0(-1, selectedMinute, -1, -1, -1, -1);
        z2(false, (TimeBlockBean) null);
        O1();
        if (b.a(requireContext())) {
            ((o8) this.f21616j).getRoot().announceForAccessibility(B);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (z11) {
            if (z10 || ((o8) this.f21616j).B.getActionSwitch().isChecked()) {
                this.f61514l.P0(-1, -1, -1, -1, -1, -1, Boolean.valueOf(z10), (Boolean) null);
            } else {
                z10 = true;
                ((o8) this.f21616j).f84143u.getActionSwitch().setChecked(true);
                x2();
            }
            int i10 = 8;
            if (!z10) {
                ((o8) this.f21616j).f84142t.setVisibility(8);
                ((o8) this.f21616j).f84140r.setVisibility(8);
            }
            ((o8) this.f21616j).f84141s.setVisibility(z10 ? 0 : 8);
            ((o8) this.f21616j).f84139q.setVisibility(z10 ? 0 : 8);
            MaterialDivider materialDivider = ((o8) this.f21616j).f84138p;
            if (z10) {
                i10 = 0;
            }
            materialDivider.setVisibility(i10);
            O1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k2(View view) {
        if (this.f61518p == null) {
            this.f61518p = new c();
        }
        int i10 = 0;
        if (!this.f61518p.b(d.b("com/tplink/tpm5/component/more/camerasecurity/view/BlockScheduleFragment", "lambda$initView$9", new Object[]{view}))) {
            ((o8) this.f21616j).f84140r.setVisibility(8);
            T t10 = this.f21616j;
            TPTimePickerView tPTimePickerView = ((o8) t10).f84142t;
            if (((o8) t10).f84142t.getVisibility() == 0) {
                i10 = 8;
            }
            tPTimePickerView.setVisibility(i10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String l2(TPTimePickerView tPTimePickerView) {
        if (tPTimePickerView.getVisibility() == 0) {
            return g.s(getString(R.string.mp_security_expanded), getString(R.string.camera_security_activate_to_collapse));
        }
        return g.s(getString(R.string.mp_security_collapsed), getString(R.string.camera_security_activate_to_expand_time_edit_schedule));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n2(DialogInterface dialogInterface, int i10) {
        this.f61516n = 0;
        u2();
        this.f61514l.J0(Boolean.FALSE, (String) null);
        ((o8) this.f21616j).f84129g.setVisibility(8);
        ((o8) this.f21616j).f84137o.setVisibility(8);
        ((o8) this.f21616j).f84144v.setVisibility(8);
        O1();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o2(k kVar) {
        if (kVar.c() != null && ((CameraSecurityBean) kVar.c()).getHomeMode() != null && ((CameraSecurityBean) kVar.c()).getHomeMode().getTimingBlock() != null) {
            y2(((CameraSecurityBean) kVar.c()).getHomeMode().getTimingBlock());
            O1();
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String p2(String str) {
        return str;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String q2(String str) {
        return str;
    }

    public static BlockScheduleFragment r2(boolean z10) {
        Bundle bundle = new Bundle();
        bundle.putBoolean(f61510q, z10);
        BlockScheduleFragment blockScheduleFragment = new BlockScheduleFragment();
        blockScheduleFragment.setArguments(bundle);
        return blockScheduleFragment;
    }

    private void s2() {
        ((o8) this.f21616j).f84125c.setCardBackgroundColor(ContextCompat.getColor(requireContext(), R.color.tpds_color_bottom_sheet_card_background));
        ((o8) this.f21616j).f84129g.setCardBackgroundColor(ContextCompat.getColor(requireContext(), R.color.tpds_color_bottom_sheet_card_background));
        ((o8) this.f21616j).f84137o.setCardBackgroundColor(ContextCompat.getColor(requireContext(), R.color.tpds_color_bottom_sheet_card_background));
        ((o8) this.f21616j).f84144v.setCardBackgroundColor(ContextCompat.getColor(requireContext(), R.color.tpds_color_bottom_sheet_card_background));
        ((o8) this.f21616j).f84135m.setCardBackgroundColor(ContextCompat.getColor(requireContext(), R.color.tpds_color_bottom_sheet_card_background));
    }

    private void t2(TPTwoLineItemView tPTwoLineItemView, TPTimePickerView tPTimePickerView) {
        g.g(tPTwoLineItemView).g().h(new u(this, tPTimePickerView));
    }

    private void u2() {
        boolean z10 = false;
        ((o8) this.f21616j).f84126d.getActionRadio().setChecked(this.f61516n == 0);
        ((o8) this.f21616j).f84124b.getActionRadio().setChecked(this.f61516n == 1);
        TPRadioButton actionRadio = ((o8) this.f21616j).f84128f.getActionRadio();
        if (this.f61516n == 2) {
            z10 = true;
        }
        actionRadio.setChecked(z10);
    }

    private void w2(boolean z10) {
        int i10 = 0;
        ((o8) this.f21616j).f84129g.setVisibility(z10 ? 0 : 8);
        ((o8) this.f21616j).f84137o.setVisibility(z10 ? 8 : 0);
        ((o8) this.f21616j).f84144v.setVisibility(z10 ? 8 : 0);
        MaterialCardView materialCardView = ((o8) this.f21616j).f84135m;
        if (z10) {
            i10 = 8;
        }
        materialCardView.setVisibility(i10);
    }

    private void x2() {
        new x2.b(requireActivity()).J(R.string.camera_security_weekdays_weekends_not_set_title).m(R.string.camera_security_weekdays_weekends_not_set_massage).r(R.string.common_cancel, new v()).B(R.string.common_confirm, new w(this)).O();
    }

    private void y2(TimeBlockBean timeBlockBean) {
        if (timeBlockBean != null) {
            z2(true, timeBlockBean);
            D2(true, timeBlockBean);
            E2(true, timeBlockBean);
            int i10 = 0;
            if (timeBlockBean.getEnable() == null || !timeBlockBean.getEnable().booleanValue()) {
                boolean z10 = this.f61517o;
                this.f61516n = z10 ? 1 : 0;
                TPConstraintCardView tPConstraintCardView = ((o8) this.f21616j).f84129g;
                if (!z10) {
                    i10 = 8;
                }
                tPConstraintCardView.setVisibility(i10);
                if (this.f61517o) {
                    this.f61514l.J0(Boolean.TRUE, "daily");
                }
                ((o8) this.f21616j).f84137o.setVisibility(8);
                ((o8) this.f21616j).f84144v.setVisibility(8);
                ((o8) this.f21616j).f84135m.setVisibility(8);
            } else {
                if (timeBlockBean.getMode() != null) {
                    if ("daily".equals(timeBlockBean.getMode())) {
                        this.f61516n = 1;
                        w2(true);
                    } else {
                        this.f61516n = 2;
                        w2(false);
                    }
                }
                C2();
            }
            u2();
            C2();
        }
    }

    private void z2(boolean z10, TimeBlockBean timeBlockBean) {
        TimeBlockModeBean daily;
        if (timeBlockBean != null && timeBlockBean.getDaily() != null) {
            T t10 = this.f21616j;
            A2(((o8) t10).f84133k, ((o8) t10).f84131i, timeBlockBean.getDaily());
            daily = timeBlockBean.getDaily();
        } else if (this.f61514l.T() != null && this.f61514l.T().getDaily() != null) {
            T t11 = this.f21616j;
            A2(((o8) t11).f84133k, ((o8) t11).f84131i, this.f61514l.T().getDaily());
            if (z10) {
                daily = this.f61514l.T().getDaily();
            } else {
                return;
            }
        } else {
            return;
        }
        T t12 = this.f21616j;
        B2(daily, ((o8) t12).f84134l, ((o8) t12).f84132j);
    }

    /* access modifiers changed from: protected */
    /* renamed from: N1 */
    public o8 q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return o8.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        this.f61514l = (y) new w0((a1) requireActivity(), (w0.b) new i(requireActivity())).a(y.class);
        P1();
        R1();
        if (!this.f61517o) {
            this.f61514l.H().j(getViewLifecycleOwner(), new e(this));
        }
        Q1();
    }

    public void v2(a aVar) {
        this.f61515m = aVar;
    }
}
