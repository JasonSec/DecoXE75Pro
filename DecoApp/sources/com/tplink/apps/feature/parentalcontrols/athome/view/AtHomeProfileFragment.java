package com.tplink.apps.feature.parentalcontrols.athome.view;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.w0;
import androidx.recyclerview.widget.ConcatAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.apps.data.parentalcontrols.athome.model.FamilyTime;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.parentalcontrols.athome.adapter.d2;
import com.tplink.apps.feature.parentalcontrols.athome.adapter.k1;
import com.tplink.apps.feature.parentalcontrols.athome.adapter.q3;
import com.tplink.apps.feature.parentalcontrols.athome.bean.analysis.ParentalControlsAnalysis;
import com.tplink.apps.feature.parentalcontrols.athome.bean.g;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.apps.feature.parentalcontrols.athome.utils.d;
import com.tplink.apps.feature.parentalcontrols.athome.view.base.AtHomeBaseActivity;
import com.tplink.apps.feature.parentalcontrols.athome.view.family.ParentControlFamilySettingFragment;
import com.tplink.apps.feature.parentalcontrols.athome.view.insights.AtHomeInsightsActivity;
import com.tplink.apps.feature.parentalcontrols.athome.view.insights.FlexibleBlockProfileFragment;
import com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileViewModel;
import com.tplink.apps.feature.parentalcontrols.athome.viewmodel.ParentControlFamilyTimeViewModel;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.dialog.b;
import com.tplink.design.picker.TPWheelView;
import com.zyyoona7.wheel.WheelView;
import dagger.hilt.android.AndroidEntryPoint;
import g8.c2;
import g8.z;
import java.util.HashSet;
import java.util.List;
import sb.c;
import z3.f;

@AndroidEntryPoint
public class AtHomeProfileFragment extends z<z, AtHomeProfileViewModel> {

    /* renamed from: z  reason: collision with root package name */
    private static c f36209z;

    /* renamed from: t  reason: collision with root package name */
    private k1 f36210t;

    /* renamed from: u  reason: collision with root package name */
    private d2 f36211u;

    /* renamed from: v  reason: collision with root package name */
    private q3 f36212v;

    /* renamed from: w  reason: collision with root package name */
    private FamilyTime f36213w;

    /* renamed from: x  reason: collision with root package name */
    private ParentControlFamilyTimeViewModel f36214x;

    /* renamed from: y  reason: collision with root package name */
    private c f36215y;

    class a implements q3.e {
        a() {
        }

        public void a(View view) {
            AtHomeProfileFragment.this.y2(view);
        }

        public void b(View view) {
            com.tplink.apps.data.parentalcontrols.athome.model.a aVar = (com.tplink.apps.data.parentalcontrols.athome.model.a) view.getTag();
            if (aVar.U() || aVar.u0() <= 0) {
                AtHomeProfileFragment.this.s2(aVar);
            } else if (((AtHomeProfileViewModel) AtHomeProfileFragment.this.f36480l).B0()) {
                AtHomeProfileFragment.this.U2(aVar);
            } else {
                AtHomeProfileFragment.this.T2(aVar);
            }
        }

        public void c(View view) {
            AtHomeProfileFragment.this.W2((com.tplink.apps.data.parentalcontrols.athome.model.a) view.getTag());
        }

        public void d() {
            AtHomeProfileFragment.this.w2();
        }
    }

    /* access modifiers changed from: private */
    public void A2(Boolean bool) {
        if (bool == null) {
            return;
        }
        if (bool.booleanValue()) {
            b.u(requireContext(), Integer.valueOf(c.k.common_succeeded), (CharSequence) null);
        } else {
            d.w(getString(c.h.parent_control_dpi_common_failed), ((z) this.f28066b).getRoot());
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0097, code lost:
        if (r8 != 0) goto L_0x00af;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private java.util.List<java.lang.String> B2(com.tplink.apps.data.parentalcontrols.athome.model.a r8) {
        /*
            r7 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            R r1 = r7.f36480l
            com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileViewModel r1 = (com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileViewModel) r1
            boolean r1 = r1.v0()
            r2 = 1073741824(0x40000000, float:2.0)
            r3 = 1065353216(0x3f800000, float:1.0)
            r4 = 1056964608(0x3f000000, float:0.5)
            if (r1 == 0) goto L_0x009a
            boolean r1 = r8.U()
            if (r1 != 0) goto L_0x002a
            int r1 = r8.u0()
            if (r1 <= 0) goto L_0x002a
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.h.parent_control_insights_block_for_today
            java.lang.String r1 = r7.getString(r1)
            r0.add(r1)
        L_0x002a:
            int r8 = r8.u0()
            float r8 = (float) r8
            r1 = -1073741824(0xffffffffc0000000, float:-2.0)
            float r5 = java.lang.Math.abs(r1)
            r6 = 1114636288(0x42700000, float:60.0)
            float r5 = r5 * r6
            int r5 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
            if (r5 < 0) goto L_0x0043
            java.lang.String r1 = java.lang.String.valueOf(r1)
            r0.add(r1)
        L_0x0043:
            r1 = -1082130432(0xffffffffbf800000, float:-1.0)
            float r5 = java.lang.Math.abs(r1)
            float r5 = r5 * r6
            int r5 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
            if (r5 < 0) goto L_0x0055
            java.lang.String r1 = java.lang.String.valueOf(r1)
            r0.add(r1)
        L_0x0055:
            r1 = -1090519040(0xffffffffbf000000, float:-0.5)
            float r5 = java.lang.Math.abs(r1)
            float r5 = r5 * r6
            int r8 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
            if (r8 < 0) goto L_0x0067
            java.lang.String r8 = java.lang.String.valueOf(r1)
            r0.add(r8)
        L_0x0067:
            java.util.Calendar r8 = b7.b.K()
            r1 = 11
            int r1 = r8.get(r1)
            r5 = 12
            int r8 = r8.get(r5)
            r5 = 23
            if (r1 < r5) goto L_0x007f
            r6 = 30
            if (r8 > r6) goto L_0x0086
        L_0x007f:
            java.lang.String r4 = java.lang.String.valueOf(r4)
            r0.add(r4)
        L_0x0086:
            if (r1 < r5) goto L_0x008a
            if (r8 != 0) goto L_0x0091
        L_0x008a:
            java.lang.String r3 = java.lang.String.valueOf(r3)
            r0.add(r3)
        L_0x0091:
            r3 = 22
            if (r1 < r3) goto L_0x00a8
            if (r1 != r3) goto L_0x00af
            if (r8 != 0) goto L_0x00af
            goto L_0x00a8
        L_0x009a:
            java.lang.String r8 = java.lang.String.valueOf(r4)
            r0.add(r8)
            java.lang.String r8 = java.lang.String.valueOf(r3)
            r0.add(r8)
        L_0x00a8:
            java.lang.String r8 = java.lang.String.valueOf(r2)
            r0.add(r8)
        L_0x00af:
            int r8 = com.tplink.apps.feature.parentalcontrols.athome.c.h.parent_control_insights_no_limit_for_today
            java.lang.String r8 = r7.getString(r8)
            r0.add(r8)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.parentalcontrols.athome.view.AtHomeProfileFragment.B2(com.tplink.apps.data.parentalcontrols.athome.model.a):java.util.List");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C2(f fVar) {
        ((AtHomeProfileViewModel) this.f36480l).q();
        this.f36214x.w();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D2(View view) {
        if (this.f36215y == null) {
            this.f36215y = new sb.c();
        }
        if (!this.f36215y.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/view/AtHomeProfileFragment", "lambda$initView$1", new Object[]{view}))) {
            u2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E2(View view) {
        if (this.f36215y == null) {
            this.f36215y = new sb.c();
        }
        if (!this.f36215y.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/view/AtHomeProfileFragment", "lambda$initView$2", new Object[]{view}))) {
            this.f36211u.h(false);
            ((AtHomeProfileViewModel) this.f36480l).u1(2);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F2(View view) {
        if (this.f36215y == null) {
            this.f36215y = new sb.c();
        }
        if (!this.f36215y.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/view/AtHomeProfileFragment", "lambda$initView$3", new Object[]{view}))) {
            x1(ParentalControlsAnalysis.LABEL_ENTRY_IAP_PARENTAL_CONTROL_HOMEPAGE);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G2(com.tplink.apps.data.parentalcontrols.athome.model.a aVar, DialogInterface dialogInterface, int i10) {
        s2(aVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H2(DialogInterface dialogInterface, int i10) {
        a3(((AtHomeProfileViewModel) this.f36480l).g0().f());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I2(DialogInterface dialogInterface) {
        a3(((AtHomeProfileViewModel) this.f36480l).g0().f());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J2(com.tplink.apps.data.parentalcontrols.athome.model.a aVar, FlexibleBlockProfileFragment flexibleBlockProfileFragment, String str) {
        ((AtHomeProfileViewModel) this.f36480l).O(aVar, true, str);
        flexibleBlockProfileFragment.dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K2(androidx.appcompat.app.c cVar, View view) {
        if (this.f36215y == null) {
            this.f36215y = new sb.c();
        }
        if (!this.f36215y.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/view/AtHomeProfileFragment", "lambda$showFamilyCareExpireDialog$6", new Object[]{view}))) {
            cVar.dismiss();
            x1(ParentalControlsAnalysis.LABEL_ENTRY_IAP_PARENTAL_CONTROL_HOMEPAGE);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L2(androidx.appcompat.app.c cVar, com.tplink.apps.data.parentalcontrols.athome.model.a aVar, View view) {
        if (this.f36215y == null) {
            this.f36215y = new sb.c();
        }
        if (!this.f36215y.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/view/AtHomeProfileFragment", "lambda$showFamilyCareExpireDialog$7", new Object[]{view}))) {
            cVar.dismiss();
            ((AtHomeProfileViewModel) this.f36480l).p(aVar);
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void M2(androidx.appcompat.app.c cVar, View view) {
        if (f36209z == null) {
            f36209z = new sb.c();
        }
        if (!f36209z.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/view/AtHomeProfileFragment", "lambda$showFamilyCareExpireDialog$8", new Object[]{view}))) {
            cVar.dismiss();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N2(com.tplink.apps.data.parentalcontrols.athome.model.a aVar, androidx.appcompat.app.c cVar) {
        TextView textView = (TextView) cVar.findViewById(c.d.subscribe_now_btn);
        TextView textView2 = (TextView) cVar.findViewById(c.d.delete_member_btn);
        TextView textView3 = (TextView) cVar.findViewById(c.d.subscribe_later_btn);
        if (textView != null) {
            textView.setOnClickListener(new n(this, cVar));
        }
        if (textView2 != null) {
            textView2.setOnClickListener(new o(this, cVar, aVar));
        }
        if (textView3 != null) {
            textView3.setOnClickListener(new p(cVar));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O2(List list, boolean z10, TPWheelView tPWheelView, WheelView wheelView, com.zyyoona7.wheel.adapter.a aVar, int i10) {
        String str;
        if (i10 == list.size() - 1 || (i10 == 0 && ((AtHomeProfileViewModel) this.f36480l).v0() && z10)) {
            str = "";
        } else {
            str = getString((String.valueOf(-1.0f).equals(list.get(i10)) || String.valueOf(1.0f).equals(list.get(i10))) ? c.k.speedtest_unit_hour : c.k.common_hours);
        }
        wheelView.setRightText(str);
        tPWheelView.setContentDescription(((String) list.get(i10)) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + wheelView.getRightText());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P2(TPWheelView tPWheelView, com.tplink.apps.data.parentalcontrols.athome.model.a aVar, boolean z10, List list, TPModalBottomSheet tPModalBottomSheet, View view) {
        int i10;
        AtHomeProfileViewModel atHomeProfileViewModel;
        if (this.f36215y == null) {
            this.f36215y = new sb.c();
        }
        if (!this.f36215y.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/view/AtHomeProfileFragment", "lambda$showRewardOwnerDialog$15", new Object[]{view}))) {
            int selectedPosition = tPWheelView.getSelectedPosition();
            String g02 = aVar.g0();
            if (((AtHomeProfileViewModel) this.f36480l).v0()) {
                if (selectedPosition == 0 && z10) {
                    atHomeProfileViewModel = (AtHomeProfileViewModel) this.f36480l;
                    i10 = -1440;
                } else if (selectedPosition == list.size() - 1) {
                    atHomeProfileViewModel = (AtHomeProfileViewModel) this.f36480l;
                    i10 = 1440;
                } else {
                    float parseFloat = Float.parseFloat((String) list.get(selectedPosition)) * 60.0f;
                    td.a.g("adjustTime", String.valueOf(parseFloat));
                    ((AtHomeProfileViewModel) this.f36480l).r(g02, (int) parseFloat);
                    tPModalBottomSheet.dismiss();
                }
            } else if (selectedPosition == 0) {
                atHomeProfileViewModel = (AtHomeProfileViewModel) this.f36480l;
                i10 = 30;
            } else if (selectedPosition == 1) {
                atHomeProfileViewModel = (AtHomeProfileViewModel) this.f36480l;
                i10 = 60;
            } else if (selectedPosition != 2) {
                if (selectedPosition == 3) {
                    atHomeProfileViewModel = (AtHomeProfileViewModel) this.f36480l;
                    i10 = -1;
                }
                tPModalBottomSheet.dismiss();
            } else {
                atHomeProfileViewModel = (AtHomeProfileViewModel) this.f36480l;
                i10 = 120;
            }
            atHomeProfileViewModel.r(g02, i10);
            tPModalBottomSheet.dismiss();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q2(com.tplink.apps.data.parentalcontrols.athome.model.a aVar, TPModalBottomSheet tPModalBottomSheet, View view) {
        boolean z10 = !aVar.U() && aVar.u0() > 0;
        c2 a10 = c2.a(view);
        TPWheelView tPWheelView = a10.f47195d;
        List<String> B2 = B2(aVar);
        tPWheelView.setData(B2);
        tPWheelView.setSelectedPosition(t2(B2));
        tPWheelView.setRightText(getString(c.h.parent_control_insights_no_limit_for_today).equals(B2.get(tPWheelView.getSelectedPosition())) ? "" : getString(c.k.common_hours));
        tPWheelView.setFocusable(true);
        tPWheelView.setContentDescription(B2.get(tPWheelView.getSelectedPosition()) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + tPWheelView.getRightText());
        a10.f47196e.setText(((AtHomeProfileViewModel) this.f36480l).v0() ? c.h.parental_control_reward_add_subtract_only_tip : c.h.parental_control_reward_add_only_tip);
        a10.f47194c.setText(getString(c.h.parental_control_remaining_time, b7.b.g0(requireContext(), aVar.u0())));
        tPWheelView.setOnItemSelectedListener(new t(this, B2, z10, tPWheelView));
        a10.f47193b.setOnClickListener(new u(this, tPWheelView, aVar, z10, B2, tPModalBottomSheet));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R2(g gVar) {
        this.f36212v.y(gVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S2(com.tplink.apps.data.parentalcontrols.athome.model.f fVar) {
        this.f36212v.A(fVar);
    }

    /* access modifiers changed from: private */
    public void T2(com.tplink.apps.data.parentalcontrols.athome.model.a aVar) {
        new x2.b(requireContext()).J(c.h.parent_control_block_internet_access).n(getString(c.h.parent_control_block_internet_message, aVar.getName() == null ? "" : aVar.getName())).B(c.k.common_block, new w(this, aVar)).r(c.k.common_cancel, new x(this)).x(new b(this)).O();
    }

    /* access modifiers changed from: private */
    public void U2(com.tplink.apps.data.parentalcontrols.athome.model.a aVar) {
        a3(((AtHomeProfileViewModel) this.f36480l).g0().f());
        FlexibleBlockProfileFragment a10 = FlexibleBlockProfileFragment.f36772i2.a(aVar.getName());
        a10.A3(new s(this, aVar, a10));
        a10.show(getChildFragmentManager(), FlexibleBlockProfileFragment.class.getName());
    }

    private void V2(com.tplink.apps.data.parentalcontrols.athome.model.a aVar) {
        com.tplink.design.extentions.f.o(new x2.b(requireContext()).L(c.e.layout_dialog_family_care_expire), new m(this, aVar)).show();
    }

    /* access modifiers changed from: private */
    public void W2(com.tplink.apps.data.parentalcontrols.athome.model.a aVar) {
        new TPModalBottomSheet.Builder().u(TPModalBottomSheet.ScreenType.AUTO_HEIGHT_SCREEN).h(false).A(c.C0330c.svg_parental_ctrl_adjust_time).m(c.f.mp_svg_cross_circle_surface).z(false).j(c.k.common_close).f(c.e.sheet_parental_control_reward).g(new v(this, aVar)).L(getChildFragmentManager(), "TPModalBottomSheet");
    }

    /* access modifiers changed from: private */
    public void X2(Integer num) {
        d2 d2Var;
        boolean l10;
        if (isAdded() && num != null && !((AtHomeProfileViewModel) this.f36480l).m()) {
            int intValue = num.intValue();
            if (intValue != 0) {
                if (intValue == 1) {
                    d2Var = this.f36211u;
                    l10 = true ^ ((AtHomeProfileViewModel) this.f36480l).l();
                } else if (intValue == 2) {
                    d2Var = this.f36211u;
                    l10 = false;
                } else {
                    return;
                }
                d2Var.h(l10);
                return;
            }
            new ParentControlHomeCareUpgradeGuideFragment().show(getChildFragmentManager(), ParentControlHomeCareUpgradeGuideFragment.class.getName());
        }
    }

    private void Y2() {
        if (((AtHomeProfileViewModel) this.f36480l).F1()) {
            ((z) this.f28066b).f47752c.n0();
        }
        ((AtHomeProfileViewModel) this.f36480l).d0().j(getViewLifecycleOwner(), new c(this));
        ((AtHomeProfileViewModel) this.f36480l).A1().j(getViewLifecycleOwner(), new d(this));
        ((AtHomeProfileViewModel) this.f36480l).e0().j(getViewLifecycleOwner(), new e(this));
        ((AtHomeProfileViewModel) this.f36480l).f0().j(getViewLifecycleOwner(), new f(this));
        ((AtHomeProfileViewModel) this.f36480l).g0().j(getViewLifecycleOwner(), new g(this));
        ((AtHomeProfileViewModel) this.f36480l).i0().j(getViewLifecycleOwner(), new h(this));
        ((AtHomeProfileViewModel) this.f36480l).v1().j(getViewLifecycleOwner(), new i(this));
        this.f36214x.x().j(getViewLifecycleOwner(), new j(this));
        ((AtHomeProfileViewModel) this.f36480l).D1().j(getViewLifecycleOwner(), new k(this));
    }

    /* access modifiers changed from: private */
    public void Z2(List<com.tplink.apps.data.parentalcontrols.athome.model.a> list) {
        ((z) this.f28066b).f47752c.w();
        if (list != null) {
            ((AtHomeProfileViewModel) this.f36480l).E1(list);
        }
    }

    /* access modifiers changed from: private */
    public void a3(HashSet<String> hashSet) {
        if (hashSet != null) {
            this.f36212v.C(hashSet);
        }
    }

    /* access modifiers changed from: private */
    public void b3(HashSet<String> hashSet) {
        if (hashSet != null) {
            this.f36212v.D(hashSet);
        }
    }

    /* access modifiers changed from: private */
    public void s2(com.tplink.apps.data.parentalcontrols.athome.model.a aVar) {
        ((AtHomeProfileViewModel) this.f36480l).h(aVar, aVar.T() == null || !aVar.T().booleanValue());
    }

    private int t2(List<String> list) {
        if (list == null || list.isEmpty()) {
            return -1;
        }
        for (int i10 = 0; i10 < list.size(); i10++) {
            if (String.valueOf(0.5f).equals(list.get(i10)) || String.valueOf(1.0f).equals(list.get(i10)) || String.valueOf(2.0f).equals(list.get(i10))) {
                return i10;
            }
        }
        return list.size() - 1;
    }

    private void u2() {
        ParentControlFamilySettingFragment.l4(this.f36213w).show(getChildFragmentManager(), ParentControlFamilySettingFragment.class.getName());
    }

    private void v2(com.tplink.apps.data.parentalcontrols.athome.model.a aVar) {
        Intent intent = new Intent(getActivity(), AtHomeInsightsActivity.class);
        intent.putExtra(AtHomeBaseActivity.S, aVar.g0());
        startActivity(intent);
    }

    /* access modifiers changed from: private */
    public void w2() {
        if (!((AtHomeProfileViewModel) this.f36480l).y0()) {
            y1(ParentalControlsAnalysis.LABEL_ENTRY_IAP_PARENTAL_CONTROL_HOMEPAGE);
        } else {
            new ParentControlGuideFragment().show(getChildFragmentManager(), ParentControlGuideFragment.class.getName());
        }
    }

    /* access modifiers changed from: private */
    public void x2(com.tplink.apps.feature.parentalcontrols.athome.bean.a aVar) {
        if (aVar == null) {
            return;
        }
        if (aVar.c()) {
            b.u(requireContext(), Integer.valueOf(c.k.common_succeeded), (CharSequence) null);
        } else {
            d.w(getString(c.h.parent_control_dpi_common_failed), ((z) this.f28066b).getRoot());
        }
    }

    /* access modifiers changed from: private */
    public void y2(View view) {
        com.tplink.apps.data.parentalcontrols.athome.model.a aVar = (com.tplink.apps.data.parentalcontrols.athome.model.a) view.getTag();
        if (aVar.K()) {
            v2(aVar);
        } else {
            V2(aVar);
        }
    }

    /* access modifiers changed from: private */
    public void z2(FamilyTime familyTime) {
        this.f36210t.l(familyTime);
        if (familyTime != null) {
            this.f36213w = familyTime;
        }
    }

    /* access modifiers changed from: protected */
    public void C1() {
        ((z) this.f28066b).f47752c.P(new a(this));
        k1 k1Var = new k1();
        this.f36210t = k1Var;
        k1Var.m(new l(this));
        d2 d2Var = new d2();
        this.f36211u = d2Var;
        d2Var.g(new q(this), new r(this));
        q3 q3Var = new q3(G0());
        this.f36212v = q3Var;
        q3Var.B(new a());
        ((z) this.f28066b).f47753d.setAdapter(new ConcatAdapter(new ConcatAdapter.Config.a().b(true).a(), (RecyclerView.Adapter<? extends RecyclerView.a0>[]) new RecyclerView.Adapter[]{this.f36211u, this.f36210t, this.f36212v}));
        this.f36212v.notifyDataSetChanged();
    }

    /* access modifiers changed from: protected */
    public void D1() {
        super.D1();
        this.f36214x = (ParentControlFamilyTimeViewModel) new w0(getParentFragment() == null ? this : getParentFragment()).a(ParentControlFamilyTimeViewModel.class);
    }

    /* access modifiers changed from: protected */
    public void F1() {
        super.F1();
        ((AtHomeProfileViewModel) this.f36480l).q();
        this.f36214x.w();
    }

    /* access modifiers changed from: protected */
    public void G1() {
        Y2();
    }

    /* access modifiers changed from: protected */
    public void H1() {
        super.H1();
        ((AtHomeProfileViewModel) this.f36480l).M1();
    }

    /* access modifiers changed from: protected */
    public void h1() {
        super.h1();
        ((AtHomeProfileViewModel) this.f36480l).C1();
    }

    /* access modifiers changed from: protected */
    /* renamed from: r2 */
    public z q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return z.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public void s1() {
        super.s1();
        ((AtHomeProfileViewModel) this.f36480l).y1();
        this.f36214x.w();
    }

    /* access modifiers changed from: protected */
    public Class<AtHomeProfileViewModel> v1() {
        return AtHomeProfileViewModel.class;
    }
}
