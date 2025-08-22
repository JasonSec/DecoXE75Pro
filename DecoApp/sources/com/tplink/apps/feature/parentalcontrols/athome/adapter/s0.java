package com.tplink.apps.feature.parentalcontrols.athome.adapter;

import android.content.Context;
import android.view.View;
import androidx.annotation.NonNull;
import b7.b;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppLimitRule;
import com.tplink.apps.extensions.talkback.e;
import com.tplink.apps.feature.parentalcontrols.athome.adapter.a;
import com.tplink.apps.feature.parentalcontrols.athome.bean.c;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.design.list.TPListItemViewHelper;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.picker.TPTimePeriodPickerView;
import com.tplink.design.util.accessibility.g;
import com.zyyoona7.wheel.WheelView;
import g8.j0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import sb.d;

public class s0 extends a {

    /* renamed from: o  reason: collision with root package name */
    private final List<c> f36019o = new ArrayList();

    /* renamed from: p  reason: collision with root package name */
    private ProfileDpiAppLimitRule f36020p;

    /* renamed from: q  reason: collision with root package name */
    private sb.c f36021q;

    private void A(TPTimePeriodPickerView tPTimePeriodPickerView, Context context, c cVar, a.C0329a aVar) {
        tPTimePeriodPickerView.post(new e0(this, cVar, tPTimePeriodPickerView));
        tPTimePeriodPickerView.setTag(cVar);
        TPTimePeriodPickerView tPTimePeriodPickerView2 = tPTimePeriodPickerView;
        c cVar2 = cVar;
        a.C0329a aVar2 = aVar;
        Context context2 = context;
        tPTimePeriodPickerView.setHourWheelOnSelectListener(new j0(this, tPTimePeriodPickerView2, cVar2, aVar2, context2));
        tPTimePeriodPickerView.setMinuteWheelOnSelectListener(new k0(this, tPTimePeriodPickerView2, cVar2, aVar2, context2));
        g.g(aVar.I.f47338b).r(new l0(cVar, context, aVar));
    }

    private void B(TPTimePeriodPickerView tPTimePeriodPickerView, Context context, c cVar, a.C0329a aVar) {
        tPTimePeriodPickerView.post(new f0(this, cVar, tPTimePeriodPickerView));
        tPTimePeriodPickerView.setTag(cVar);
        TPTimePeriodPickerView tPTimePeriodPickerView2 = tPTimePeriodPickerView;
        c cVar2 = cVar;
        a.C0329a aVar2 = aVar;
        Context context2 = context;
        tPTimePeriodPickerView.setHourWheelOnSelectListener(new g0(this, tPTimePeriodPickerView2, cVar2, aVar2, context2));
        tPTimePeriodPickerView.setMinuteWheelOnSelectListener(new h0(this, tPTimePeriodPickerView2, cVar2, aVar2, context2));
        g.g(aVar.I.f47338b).r(new i0(cVar, context, aVar));
    }

    private void C(a.C0329a aVar, boolean z10, c cVar) {
        List<String> list;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (!z10) {
            arrayList.add(aVar.I.getRoot().getContext().getString(c.h.parent_control_time_limit_no_limit));
        }
        int i10 = 0;
        for (int i11 = 0; i11 <= 8; i11++) {
            arrayList.add(i11 + " h");
        }
        for (int i12 = 10; i12 <= 16; i12 += 2) {
            arrayList.add(i12 + " h");
        }
        if (i(cVar.a().intValue())) {
            i10 = cVar.a().intValue() / 60;
        }
        if (i(cVar.a().intValue()) && cVar.c()) {
            if (i10 == 0) {
                list = this.f35705c;
            } else if (i10 == 16) {
                arrayList2.add("0 m");
            } else {
                list = this.f35704b;
            }
            arrayList2.addAll(list);
        }
        if (arrayList2.isEmpty()) {
            arrayList2.add("");
        }
        this.f35706d = arrayList.size() - 1;
        aVar.I.f47339c.setHourWheelData(arrayList);
        aVar.I.f47339c.setMinuteWheelData(arrayList2);
    }

    private boolean D(int i10) {
        if (this.f36020p.getEnableCustomDay() == null) {
            this.f36020p.setEnableCustomDay((byte) 0);
        }
        return ((this.f36020p.getEnableCustomDay().byteValue() >> (6 - i10)) & 1) == 1;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E(com.tplink.apps.feature.parentalcontrols.athome.bean.c cVar, TPTimePeriodPickerView tPTimePeriodPickerView) {
        int i10;
        if (i(cVar.a().intValue())) {
            tPTimePeriodPickerView.setHourWheelSelectPosition(f(cVar.a().intValue()));
            i10 = g(cVar.a().intValue());
        } else {
            tPTimePeriodPickerView.setHourWheelSelectPosition(0);
            i10 = 1;
        }
        tPTimePeriodPickerView.setMinuteWheelSelectPosition(i10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F(TPTimePeriodPickerView tPTimePeriodPickerView, int i10, com.tplink.apps.feature.parentalcontrols.athome.bean.c cVar, a.C0329a aVar, Context context) {
        int i11;
        if (tPTimePeriodPickerView.getVisibility() != 8) {
            int i12 = 0;
            if (i10 == 0) {
                int minuteWheelSelectPosition = tPTimePeriodPickerView.getMinuteWheelSelectPosition() - 1;
                if (minuteWheelSelectPosition >= 0) {
                    i12 = minuteWheelSelectPosition;
                }
                tPTimePeriodPickerView.setMinuteWheelData(this.f35705c);
                tPTimePeriodPickerView.setMinuteWheelSelectPosition(i12);
                i11 = this.f35703a.get(i10).intValue() + 1;
                i12++;
            } else {
                if (i10 == this.f35706d) {
                    tPTimePeriodPickerView.setMinuteWheelData(Collections.singletonList("0 m"));
                } else {
                    i12 = tPTimePeriodPickerView.getMinuteWheelSelectPosition();
                    if (cVar.a().intValue() / 60 < 1) {
                        i12++;
                    }
                    tPTimePeriodPickerView.setMinuteWheelData(this.f35704b);
                    tPTimePeriodPickerView.setMinuteWheelSelectPosition(i12);
                }
                i11 = this.f35703a.get(i10).intValue() + 1;
            }
            T(i11, i12, cVar);
            aVar.I.f47338b.setContentText(e(context, cVar.a().intValue()));
            if (e.c(aVar.f13134a.getContext())) {
                aVar.I.getRoot().announceForAccessibility(aVar.I.f47338b.getContent().getText());
            }
            View.OnClickListener onClickListener = this.f35707e;
            if (onClickListener != null) {
                onClickListener.onClick(tPTimePeriodPickerView);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G(TPTimePeriodPickerView tPTimePeriodPickerView, com.tplink.apps.feature.parentalcontrols.athome.bean.c cVar, a.C0329a aVar, Context context, WheelView wheelView, com.zyyoona7.wheel.adapter.a aVar2, int i10) {
        tPTimePeriodPickerView.post(new o0(this, tPTimePeriodPickerView, i10, cVar, aVar, context));
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x007a  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0093  */
    /* JADX WARNING: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ void H(com.tplink.design.picker.TPTimePeriodPickerView r3, int r4, com.tplink.apps.feature.parentalcontrols.athome.bean.c r5, com.tplink.apps.feature.parentalcontrols.athome.adapter.a.C0329a r6, android.content.Context r7) {
        /*
            r2 = this;
            int r0 = r3.getVisibility()
            r1 = 8
            if (r0 != r1) goto L_0x0009
            return
        L_0x0009:
            int r0 = r3.getHourWheelSelectPosition()
            if (r0 != 0) goto L_0x0027
            java.util.List<java.lang.Integer> r0 = r2.f35703a
            int r1 = r3.getHourWheelSelectPosition()
            java.lang.Object r0 = r0.get(r1)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            int r0 = r0 + 1
            int r4 = r4 + 1
        L_0x0023:
            r2.T(r0, r4, r5)
            goto L_0x005b
        L_0x0027:
            if (r4 == 0) goto L_0x0048
            int r0 = r3.getHourWheelSelectPosition()
            int r1 = r2.f35706d
            if (r0 != r1) goto L_0x0048
            java.util.List<java.lang.Integer> r4 = r2.f35703a
            int r0 = r3.getHourWheelSelectPosition()
            java.lang.Object r4 = r4.get(r0)
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r4 = r4.intValue()
            int r4 = r4 + 1
            r0 = 0
            r2.T(r4, r0, r5)
            goto L_0x005b
        L_0x0048:
            java.util.List<java.lang.Integer> r0 = r2.f35703a
            int r1 = r3.getHourWheelSelectPosition()
            java.lang.Object r0 = r0.get(r1)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            int r0 = r0 + 1
            goto L_0x0023
        L_0x005b:
            g8.j0 r4 = r6.I
            com.tplink.design.list.TPTwoLineItemView r4 = r4.f47338b
            java.lang.Integer r5 = r5.a()
            int r5 = r5.intValue()
            java.lang.String r5 = r2.e(r7, r5)
            r4.setContentText((java.lang.String) r5)
            android.view.View r4 = r6.f13134a
            android.content.Context r4 = r4.getContext()
            boolean r4 = com.tplink.apps.extensions.talkback.e.c(r4)
            if (r4 == 0) goto L_0x008f
            g8.j0 r4 = r6.I
            android.widget.LinearLayout r4 = r4.getRoot()
            g8.j0 r5 = r6.I
            com.tplink.design.list.TPTwoLineItemView r5 = r5.f47338b
            android.widget.TextView r5 = r5.getContent()
            java.lang.CharSequence r5 = r5.getText()
            r4.announceForAccessibility(r5)
        L_0x008f:
            android.view.View$OnClickListener r4 = r2.f35707e
            if (r4 == 0) goto L_0x0096
            r4.onClick(r3)
        L_0x0096:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.parentalcontrols.athome.adapter.s0.H(com.tplink.design.picker.TPTimePeriodPickerView, int, com.tplink.apps.feature.parentalcontrols.athome.bean.c, com.tplink.apps.feature.parentalcontrols.athome.adapter.a$a, android.content.Context):void");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I(TPTimePeriodPickerView tPTimePeriodPickerView, com.tplink.apps.feature.parentalcontrols.athome.bean.c cVar, a.C0329a aVar, Context context, WheelView wheelView, com.zyyoona7.wheel.adapter.a aVar2, int i10) {
        tPTimePeriodPickerView.post(new n0(this, tPTimePeriodPickerView, i10, cVar, aVar, context));
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String J(com.tplink.apps.feature.parentalcontrols.athome.bean.c cVar, Context context, a.C0329a aVar) {
        return g.s(aVar.I.f47338b.getTitle().getText().toString(), cVar.a().intValue() > 0 ? b.c0(context, cVar.a().intValue()) : context.getString(c.h.parent_control_time_limit_no_limit));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K(TPTimePeriodPickerView tPTimePeriodPickerView, com.tplink.apps.feature.parentalcontrols.athome.bean.c cVar, a.C0329a aVar, Context context, WheelView wheelView, com.zyyoona7.wheel.adapter.a aVar2, int i10) {
        tPTimePeriodPickerView.post(new p0(this, tPTimePeriodPickerView, i10, cVar, aVar, context));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L(TPTimePeriodPickerView tPTimePeriodPickerView, com.tplink.apps.feature.parentalcontrols.athome.bean.c cVar, int i10, a.C0329a aVar, Context context) {
        if (tPTimePeriodPickerView.getVisibility() != 8) {
            if (tPTimePeriodPickerView.getHourWheelSelectPosition() <= 0) {
                cVar.f(false);
            } else {
                cVar.f(true);
                int intValue = this.f35703a.get(tPTimePeriodPickerView.getHourWheelSelectPosition() - 1).intValue();
                int i11 = intValue + 1;
                if (intValue == 0) {
                    i10++;
                }
                T(i11, i10, cVar);
            }
            aVar.I.f47338b.setContentText(cVar.c() ? e(context, cVar.a().intValue()) : context.getText(c.h.parent_control_time_limit_no_limit));
            View.OnClickListener onClickListener = this.f35707e;
            if (onClickListener != null) {
                onClickListener.onClick(tPTimePeriodPickerView);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M(TPTimePeriodPickerView tPTimePeriodPickerView, com.tplink.apps.feature.parentalcontrols.athome.bean.c cVar, a.C0329a aVar, Context context, WheelView wheelView, com.zyyoona7.wheel.adapter.a aVar2, int i10) {
        tPTimePeriodPickerView.post(new m0(this, tPTimePeriodPickerView, cVar, i10, aVar, context));
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String N(com.tplink.apps.feature.parentalcontrols.athome.bean.c cVar, Context context, a.C0329a aVar) {
        return g.s(aVar.I.f47338b.getTitle().getText().toString(), (!cVar.c() || cVar.a().intValue() <= 0) ? context.getString(c.h.parent_control_time_limit_no_limit) : b.c0(context, cVar.a().intValue()));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O(com.tplink.apps.feature.parentalcontrols.athome.bean.c cVar, TPTimePeriodPickerView tPTimePeriodPickerView) {
        int i10;
        if (!i(cVar.a().intValue()) || !cVar.c()) {
            i10 = 0;
            tPTimePeriodPickerView.setHourWheelSelectPosition(0);
        } else {
            tPTimePeriodPickerView.setHourWheelSelectPosition(f(cVar.a().intValue()) + 1);
            i10 = g(cVar.a().intValue());
        }
        tPTimePeriodPickerView.setMinuteWheelSelectPosition(i10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P(TPTimePeriodPickerView tPTimePeriodPickerView, int i10, com.tplink.apps.feature.parentalcontrols.athome.bean.c cVar, a.C0329a aVar, Context context) {
        List<String> list;
        if (tPTimePeriodPickerView.getVisibility() != 8) {
            int i11 = 0;
            if (i10 == 0) {
                tPTimePeriodPickerView.setMinuteWheelData(Collections.emptyList());
                tPTimePeriodPickerView.setMinuteWheelSelectPosition(0);
                cVar.f(false);
                T(0, 0, cVar);
            } else if (i10 == 1) {
                int minuteWheelSelectPosition = tPTimePeriodPickerView.getMinuteWheelSelectPosition() - 1;
                if (minuteWheelSelectPosition >= 0) {
                    i11 = minuteWheelSelectPosition;
                }
                tPTimePeriodPickerView.setMinuteWheelData(this.f35705c);
                tPTimePeriodPickerView.setMinuteWheelSelectPosition(i11);
                cVar.f(true);
                T(1, i11 + 1, cVar);
            } else {
                if (i10 == this.f35706d) {
                    list = Collections.singletonList("0 m");
                } else {
                    i11 = tPTimePeriodPickerView.getMinuteWheelSelectPosition();
                    if (cVar.a().intValue() / 60 < 1) {
                        i11++;
                    }
                    list = this.f35704b;
                }
                tPTimePeriodPickerView.setMinuteWheelData(list);
                tPTimePeriodPickerView.setMinuteWheelSelectPosition(i11);
                cVar.f(true);
                T(this.f35703a.get(i10 - 1).intValue() + 1, i11, cVar);
            }
            aVar.I.f47338b.setContentText(cVar.c() ? e(context, cVar.a().intValue()) : context.getText(c.h.parent_control_time_limit_no_limit));
            View.OnClickListener onClickListener = this.f35707e;
            if (onClickListener != null) {
                onClickListener.onClick(tPTimePeriodPickerView);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q(TPTimePeriodPickerView tPTimePeriodPickerView, a.C0329a aVar, int i10, View view) {
        if (this.f36021q == null) {
            this.f36021q = new sb.c();
        }
        boolean z10 = true;
        if (!this.f36021q.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/adapter/DpiTimeAdapter", "lambda$onBindViewHolder$0", new Object[]{view}))) {
            int visibility = tPTimePeriodPickerView.getVisibility();
            TPTwoLineItemView tPTwoLineItemView = aVar.I.f47338b;
            if (visibility == 8) {
                tPTwoLineItemView.K(true);
                tPTimePeriodPickerView.setVisibility(0);
                return;
            }
            if (i10 == this.f36019o.size() - 1) {
                z10 = false;
            }
            tPTwoLineItemView.K(z10);
            tPTimePeriodPickerView.setVisibility(8);
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String R(TPTimePeriodPickerView tPTimePeriodPickerView, Context context) {
        if (tPTimePeriodPickerView.getVisibility() == 0) {
            return g.s(context.getString(c.h.mp_hs_parent_control_insights_website_expanded_value), context.getString(c.h.mp_hs_parent_control_insights_age_expanded_hint));
        }
        return g.s(context.getString(c.h.mp_hs_parent_control_insights_website_collapsed_value), context.getString(c.h.mp_hs_parent_control_time_collapsed_hint));
    }

    private void T(int i10, int i11, com.tplink.apps.feature.parentalcontrols.athome.bean.c cVar) {
        if (i10 == 0) {
            cVar.f(false);
        } else {
            cVar.e(Integer.valueOf(((i10 - 1) * 60) + (i11 * 15)));
        }
    }

    /* renamed from: S */
    public void onBindViewHolder(@NonNull a.C0329a aVar, int i10) {
        com.tplink.apps.feature.parentalcontrols.athome.bean.c cVar = this.f36019o.get(i10);
        Context context = aVar.I.getRoot().getContext();
        j0 j0Var = aVar.I;
        TPTimePeriodPickerView tPTimePeriodPickerView = j0Var.f47339c;
        j0Var.f47338b.getTitle().setText(h(cVar.b()));
        boolean z10 = false;
        boolean z11 = 32 == cVar.b();
        C(aVar, z11, cVar);
        if (z11) {
            A(tPTimePeriodPickerView, context, cVar, aVar);
            aVar.I.f47338b.setContentText(e(context, cVar.a().intValue()));
        } else {
            B(tPTimePeriodPickerView, context, cVar, aVar);
            aVar.I.f47338b.setContentText(cVar.c() ? e(context, cVar.a().intValue()) : context.getText(c.h.parent_control_time_limit_no_limit));
        }
        k(aVar.I.f47338b, cVar.d());
        TPListItemViewHelper itemViewHelper = aVar.I.f47338b.getItemViewHelper();
        if (i10 != this.f36019o.size() - 1) {
            z10 = true;
        }
        itemViewHelper.R(z10);
        tPTimePeriodPickerView.setVisibility(8);
        aVar.I.f47338b.setOnClickListener(new q0(this, tPTimePeriodPickerView, aVar, i10));
        g.g(aVar.I.f47338b).h(new r0(tPTimePeriodPickerView, context));
    }

    public void U(ProfileDpiAppLimitRule profileDpiAppLimitRule, boolean z10) {
        com.tplink.apps.feature.parentalcontrols.athome.bean.c cVar;
        List<com.tplink.apps.feature.parentalcontrols.athome.bean.c> list;
        this.f36020p = profileDpiAppLimitRule;
        this.f36019o.clear();
        if (profileDpiAppLimitRule.getMode() != null) {
            String mode = profileDpiAppLimitRule.getMode();
            mode.hashCode();
            char c10 = 65535;
            switch (mode.hashCode()) {
                case -1349088399:
                    if (mode.equals("custom")) {
                        c10 = 0;
                        break;
                    }
                    break;
                case 95346201:
                    if (mode.equals("daily")) {
                        c10 = 1;
                        break;
                    }
                    break;
                case 1525159659:
                    if (mode.equals("workday")) {
                        c10 = 2;
                        break;
                    }
                    break;
            }
            switch (c10) {
                case 0:
                    if (profileDpiAppLimitRule.getCustomTime() == null || profileDpiAppLimitRule.getCustomTime().isEmpty()) {
                        profileDpiAppLimitRule.setCustomTime(Arrays.asList(new Integer[]{0, 0, 0, 0, 0, 0, 0}));
                    }
                    this.f36019o.add(new com.tplink.apps.feature.parentalcontrols.athome.bean.c(41, profileDpiAppLimitRule.getCustomTime().get(0), D(0), z10));
                    this.f36019o.add(new com.tplink.apps.feature.parentalcontrols.athome.bean.c(35, profileDpiAppLimitRule.getCustomTime().get(1), D(1), z10));
                    this.f36019o.add(new com.tplink.apps.feature.parentalcontrols.athome.bean.c(36, profileDpiAppLimitRule.getCustomTime().get(2), D(2), z10));
                    this.f36019o.add(new com.tplink.apps.feature.parentalcontrols.athome.bean.c(37, profileDpiAppLimitRule.getCustomTime().get(3), D(3), z10));
                    this.f36019o.add(new com.tplink.apps.feature.parentalcontrols.athome.bean.c(38, profileDpiAppLimitRule.getCustomTime().get(4), D(4), z10));
                    this.f36019o.add(new com.tplink.apps.feature.parentalcontrols.athome.bean.c(39, profileDpiAppLimitRule.getCustomTime().get(5), D(5), z10));
                    this.f36019o.add(new com.tplink.apps.feature.parentalcontrols.athome.bean.c(40, profileDpiAppLimitRule.getCustomTime().get(6), D(6), z10));
                    break;
                case 1:
                    if (profileDpiAppLimitRule.getDailyTime() == null) {
                        profileDpiAppLimitRule.setDailyTime(0);
                    }
                    if (!i(profileDpiAppLimitRule.getDailyTime().intValue())) {
                        profileDpiAppLimitRule.setDailyTime(15);
                    }
                    list = this.f36019o;
                    cVar = new com.tplink.apps.feature.parentalcontrols.athome.bean.c(32, profileDpiAppLimitRule.getDailyTime(), true, z10);
                    break;
                case 2:
                    if (profileDpiAppLimitRule.getWorkdayTime() == null) {
                        profileDpiAppLimitRule.setWorkdayTime(0);
                    }
                    if (profileDpiAppLimitRule.getWeekendTime() == null) {
                        profileDpiAppLimitRule.setWeekendTime(0);
                    }
                    if (profileDpiAppLimitRule.getWorkdayTimeLimit() == null) {
                        profileDpiAppLimitRule.setWorkdayTimeLimit(Boolean.FALSE);
                    }
                    if (profileDpiAppLimitRule.getWeekendTimeLimit() == null) {
                        profileDpiAppLimitRule.setWeekendTimeLimit(Boolean.FALSE);
                    }
                    this.f36019o.add(new com.tplink.apps.feature.parentalcontrols.athome.bean.c(33, profileDpiAppLimitRule.getWorkdayTime(), profileDpiAppLimitRule.getWorkdayTimeLimit().booleanValue(), z10));
                    list = this.f36019o;
                    cVar = new com.tplink.apps.feature.parentalcontrols.athome.bean.c(34, profileDpiAppLimitRule.getWeekendTime(), profileDpiAppLimitRule.getWeekendTimeLimit().booleanValue(), z10);
                    break;
            }
            list.add(cVar);
        }
        notifyDataSetChanged();
    }

    public int getItemCount() {
        return this.f36019o.size();
    }
}
