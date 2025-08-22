package com.tplink.apps.feature.report.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.ColorRes;
import androidx.annotation.NonNull;
import androidx.annotation.StringRes;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.w0;
import com.tplink.apps.architecture.BaseMvvmFragment;
import com.tplink.apps.extensions.spannable.a;
import com.tplink.apps.feature.report.adapter.i;
import com.tplink.apps.feature.report.viewmodel.HomecareAviraReportViewModel;
import com.tplink.design.util.accessibility.g;
import m8.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class HomeCareReportSmartFragment extends BaseMvvmFragment<u> {

    /* renamed from: j  reason: collision with root package name */
    private HomecareAviraReportViewModel f38863j;

    /* renamed from: k  reason: collision with root package name */
    private i f38864k;

    /* renamed from: l  reason: collision with root package name */
    private i f38865l;

    private CharSequence r1(String str, @StringRes int i10, @ColorRes int i11) {
        return a.H().h(requireContext(), i10, str, "sans-serif-medium", (int) (requireContext().getResources().getConfiguration().fontScale * 30.0f), i11);
    }

    private void s1() {
        this.f38864k = new i();
        this.f38865l = new i();
        ((u) this.f28066b).f48831f.setAdapter(this.f38864k);
        ((u) this.f28066b).f48828c.setAdapter(this.f38865l);
        g.g(((u) this.f28066b).f48838m).t();
    }

    /* JADX WARNING: Removed duplicated region for block: B:24:0x00e0  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x00f8  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x0140  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x0156  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x0193  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x019d  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x01ab  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x01cb  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void v1(com.tplink.apps.data.report.model.SmartReportBean r8) {
        /*
            r7 = this;
            r0 = 8
            r1 = 0
            if (r8 == 0) goto L_0x01ec
            com.tplink.apps.data.report.model.SmartBean r2 = r8.getAutomation()
            java.util.List r2 = r2.getRuleList()
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L_0x0023
            com.tplink.apps.data.report.model.SmartBean r2 = r8.getShortcut()
            java.util.List r2 = r2.getRuleList()
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L_0x0023
            goto L_0x01ec
        L_0x0023:
            T r2 = r7.f28066b
            m8.u r2 = (m8.u) r2
            com.tplink.design.divider.MaterialDivider r2 = r2.f48829d
            r2.setVisibility(r1)
            com.tplink.apps.data.report.model.SmartBean r2 = r8.getShortcut()
            java.util.List r2 = r2.getRuleList()
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L_0x004d
            T r2 = r7.f28066b
            m8.u r2 = (m8.u) r2
            android.widget.TextView r2 = r2.f48830e
            r2.setVisibility(r0)
            T r2 = r7.f28066b
            m8.u r2 = (m8.u) r2
            androidx.recyclerview.widget.RecyclerView r2 = r2.f48831f
            r2.setVisibility(r0)
            goto L_0x005f
        L_0x004d:
            T r2 = r7.f28066b
            m8.u r2 = (m8.u) r2
            android.widget.TextView r2 = r2.f48830e
            r2.setVisibility(r1)
            T r2 = r7.f28066b
            m8.u r2 = (m8.u) r2
            androidx.recyclerview.widget.RecyclerView r2 = r2.f48831f
            r2.setVisibility(r1)
        L_0x005f:
            com.tplink.apps.data.report.model.SmartBean r2 = r8.getAutomation()
            java.util.List r2 = r2.getRuleList()
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L_0x0080
            T r2 = r7.f28066b
            m8.u r2 = (m8.u) r2
            android.widget.TextView r2 = r2.f48827b
            r2.setVisibility(r0)
            T r2 = r7.f28066b
            m8.u r2 = (m8.u) r2
            androidx.recyclerview.widget.RecyclerView r2 = r2.f48828c
            r2.setVisibility(r0)
            goto L_0x0092
        L_0x0080:
            T r0 = r7.f28066b
            m8.u r0 = (m8.u) r0
            android.widget.TextView r0 = r0.f48827b
            r0.setVisibility(r1)
            T r0 = r7.f28066b
            m8.u r0 = (m8.u) r0
            androidx.recyclerview.widget.RecyclerView r0 = r0.f48828c
            r0.setVisibility(r1)
        L_0x0092:
            com.tplink.apps.data.report.model.SmartBean r0 = r8.getShortcut()
            int r0 = r0.getTotalCount()
            r2 = 1
            r3 = 999(0x3e7, float:1.4E-42)
            if (r0 <= r3) goto L_0x00b7
            T r0 = r7.f28066b
            m8.u r0 = (m8.u) r0
            android.widget.TextView r0 = r0.f48837l
            int r4 = com.tplink.apps.feature.report.c.h.report_smart_times_999
            java.lang.String r4 = r7.getString(r4)
        L_0x00ab:
            int r5 = com.tplink.apps.design.c.k.home_care_times_num
        L_0x00ad:
            int r6 = com.tplink.apps.feature.report.c.C0338c.report_device_blue
            java.lang.CharSequence r4 = r7.r1(r4, r5, r6)
            r0.setText(r4)
            goto L_0x00d6
        L_0x00b7:
            T r0 = r7.f28066b
            m8.u r0 = (m8.u) r0
            android.widget.TextView r0 = r0.f48837l
            com.tplink.apps.data.report.model.SmartBean r4 = r8.getShortcut()
            int r4 = r4.getTotalCount()
            java.lang.String r4 = java.lang.String.valueOf(r4)
            com.tplink.apps.data.report.model.SmartBean r5 = r8.getShortcut()
            int r5 = r5.getTotalCount()
            if (r5 != r2) goto L_0x00ab
            int r5 = com.tplink.apps.design.c.k.home_care_time_num
            goto L_0x00ad
        L_0x00d6:
            com.tplink.apps.data.report.model.SmartBean r0 = r8.getAutomation()
            int r0 = r0.getTotalCount()
            if (r0 <= r3) goto L_0x00f8
            T r0 = r7.f28066b
            m8.u r0 = (m8.u) r0
            android.widget.TextView r0 = r0.f48834i
            int r2 = com.tplink.apps.feature.report.c.h.report_smart_times_999
            java.lang.String r2 = r7.getString(r2)
            int r3 = com.tplink.apps.design.c.k.home_care_times_num
            int r4 = com.tplink.apps.feature.report.c.C0338c.report_device_purple
            java.lang.CharSequence r2 = r7.r1(r2, r3, r4)
        L_0x00f4:
            r0.setText(r2)
            goto L_0x0120
        L_0x00f8:
            T r0 = r7.f28066b
            m8.u r0 = (m8.u) r0
            android.widget.TextView r0 = r0.f48834i
            com.tplink.apps.data.report.model.SmartBean r3 = r8.getAutomation()
            int r3 = r3.getTotalCount()
            java.lang.String r3 = java.lang.String.valueOf(r3)
            com.tplink.apps.data.report.model.SmartBean r4 = r8.getAutomation()
            int r4 = r4.getTotalCount()
            if (r4 != r2) goto L_0x0117
            int r2 = com.tplink.apps.design.c.k.home_care_time_num
            goto L_0x0119
        L_0x0117:
            int r2 = com.tplink.apps.design.c.k.home_care_times_num
        L_0x0119:
            int r4 = com.tplink.apps.feature.report.c.C0338c.report_device_purple
            java.lang.CharSequence r2 = r7.r1(r3, r2, r4)
            goto L_0x00f4
        L_0x0120:
            T r0 = r7.f28066b
            m8.u r0 = (m8.u) r0
            android.widget.TextView r0 = r0.f48830e
            int r2 = com.tplink.apps.feature.report.c.h.report_smart_most_used_shortcuts_title
            r0.setText(r2)
            T r0 = r7.f28066b
            m8.u r0 = (m8.u) r0
            android.widget.TextView r0 = r0.f48827b
            int r2 = com.tplink.apps.feature.report.c.h.report_smart_most_used_automations_title
            r0.setText(r2)
            com.tplink.apps.data.report.model.SmartBean r0 = r8.getShortcut()
            java.util.List r0 = r0.getRuleList()
            if (r0 != 0) goto L_0x014c
            com.tplink.apps.data.report.model.SmartBean r0 = r8.getShortcut()
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r0.setRuleList(r2)
        L_0x014c:
            com.tplink.apps.data.report.model.SmartBean r0 = r8.getAutomation()
            java.util.List r0 = r0.getRuleList()
            if (r0 != 0) goto L_0x0162
            com.tplink.apps.data.report.model.SmartBean r0 = r8.getAutomation()
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r0.setRuleList(r2)
        L_0x0162:
            java.util.ArrayList r0 = new java.util.ArrayList
            com.tplink.apps.data.report.model.SmartBean r2 = r8.getShortcut()
            java.util.List r2 = r2.getRuleList()
            r0.<init>(r2)
            java.util.ArrayList r2 = new java.util.ArrayList
            com.tplink.apps.data.report.model.SmartBean r8 = r8.getAutomation()
            java.util.List r8 = r8.getRuleList()
            r2.<init>(r8)
            com.tplink.apps.feature.report.view.f2 r8 = new com.tplink.apps.feature.report.view.f2
            r8.<init>()
            java.util.Collections.sort(r0, r8)
            com.tplink.apps.feature.report.view.g2 r8 = new com.tplink.apps.feature.report.view.g2
            r8.<init>()
            java.util.Collections.sort(r2, r8)
            int r8 = r0.size()
            r3 = 5
            if (r8 <= r3) goto L_0x0197
            java.util.List r0 = r0.subList(r1, r3)
        L_0x0197:
            int r8 = r2.size()
            if (r8 <= r3) goto L_0x01a1
            java.util.List r2 = r2.subList(r1, r3)
        L_0x01a1:
            java.util.Iterator r8 = r0.iterator()
        L_0x01a5:
            boolean r1 = r8.hasNext()
            if (r1 == 0) goto L_0x01c1
            java.lang.Object r1 = r8.next()
            com.tplink.apps.data.report.model.SmartInfoBean r1 = (com.tplink.apps.data.report.model.SmartInfoBean) r1
            com.tplink.apps.feature.report.viewmodel.HomecareAviraReportViewModel r3 = r7.f38863j
            java.lang.String r4 = r1.getSmartId()
            java.lang.String r3 = r3.m0(r4)
            if (r3 == 0) goto L_0x01a5
            r1.setSmartName(r3)
            goto L_0x01a5
        L_0x01c1:
            java.util.Iterator r8 = r2.iterator()
        L_0x01c5:
            boolean r1 = r8.hasNext()
            if (r1 == 0) goto L_0x01e1
            java.lang.Object r1 = r8.next()
            com.tplink.apps.data.report.model.SmartInfoBean r1 = (com.tplink.apps.data.report.model.SmartInfoBean) r1
            com.tplink.apps.feature.report.viewmodel.HomecareAviraReportViewModel r3 = r7.f38863j
            java.lang.String r4 = r1.getSmartId()
            java.lang.String r3 = r3.L(r4)
            if (r3 == 0) goto L_0x01c5
            r1.setSmartName(r3)
            goto L_0x01c5
        L_0x01e1:
            com.tplink.apps.feature.report.adapter.i r8 = r7.f38864k
            r8.e(r0)
            com.tplink.apps.feature.report.adapter.i r8 = r7.f38865l
            r8.e(r2)
            goto L_0x0241
        L_0x01ec:
            T r8 = r7.f28066b
            m8.u r8 = (m8.u) r8
            android.widget.TextView r8 = r8.f48837l
            java.lang.String r2 = java.lang.String.valueOf(r1)
            int r3 = com.tplink.apps.design.c.k.home_care_times_num
            int r4 = com.tplink.apps.feature.report.c.C0338c.report_device_blue
            java.lang.CharSequence r2 = r7.r1(r2, r3, r4)
            r8.setText(r2)
            T r8 = r7.f28066b
            m8.u r8 = (m8.u) r8
            android.widget.TextView r8 = r8.f48834i
            java.lang.String r1 = java.lang.String.valueOf(r1)
            int r2 = com.tplink.apps.feature.report.c.C0338c.report_device_purple
            java.lang.CharSequence r1 = r7.r1(r1, r3, r2)
            r8.setText(r1)
            T r8 = r7.f28066b
            m8.u r8 = (m8.u) r8
            com.tplink.design.divider.MaterialDivider r8 = r8.f48829d
            r8.setVisibility(r0)
            T r8 = r7.f28066b
            m8.u r8 = (m8.u) r8
            android.widget.TextView r8 = r8.f48830e
            r8.setVisibility(r0)
            T r8 = r7.f28066b
            m8.u r8 = (m8.u) r8
            androidx.recyclerview.widget.RecyclerView r8 = r8.f48831f
            r8.setVisibility(r0)
            T r8 = r7.f28066b
            m8.u r8 = (m8.u) r8
            android.widget.TextView r8 = r8.f48827b
            r8.setVisibility(r0)
            T r8 = r7.f28066b
            m8.u r8 = (m8.u) r8
            androidx.recyclerview.widget.RecyclerView r8 = r8.f48828c
            r8.setVisibility(r0)
        L_0x0241:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.report.view.HomeCareReportSmartFragment.v1(com.tplink.apps.data.report.model.SmartReportBean):void");
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        this.f38863j = (HomecareAviraReportViewModel) new w0(requireActivity()).a(HomecareAviraReportViewModel.class);
        s1();
        v1(this.f38863j.n0());
        ((u) this.f28066b).f48835j.setFocusable(true);
        ((u) this.f28066b).f48832g.setFocusable(true);
    }

    public void onStart() {
        super.onStart();
        ViewParent parent = ((u) this.f28066b).getRoot().getParent();
        if (parent instanceof ViewGroup) {
            ViewCompat.R1((View) parent, 2);
        }
    }

    /* access modifiers changed from: protected */
    /* renamed from: q1 */
    public u q0(@NotNull @NonNull LayoutInflater layoutInflater, @Nullable @androidx.annotation.Nullable ViewGroup viewGroup, @Nullable @androidx.annotation.Nullable Bundle bundle) {
        return u.d(layoutInflater, viewGroup, false);
    }
}
