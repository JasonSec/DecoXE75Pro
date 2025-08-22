package com.tplink.apps.feature.smart.management.scaffold.view;

import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.n;
import com.google.android.material.shape.p;
import com.google.android.material.shape.s;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.smart.iot.client.c;
import com.tplink.apps.feature.smart.management.c;
import com.tplink.design.util.accessibility.g;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.libpag.PAGFile;
import org.libpag.PAGView;
import pb.b;
import sb.c;
import sb.d;
import v8.l0;
import v8.r;

@AndroidEntryPoint
public class SmartGuidePageFragment extends g<r> {
    private static final String A = "pag/smart/smart_light_off.pag";
    private static final String B = "pag/smart/smart_sleep.pag";
    private static final String C = "pag/smart/smart_go_home.pag";

    /* renamed from: u  reason: collision with root package name */
    public static final String f40537u = "smart_guide_type";

    /* renamed from: v  reason: collision with root package name */
    public static final String f40538v = "smart_guide_type_device";

    /* renamed from: w  reason: collision with root package name */
    public static final String f40539w = "smart_guide_type_shortcut";

    /* renamed from: x  reason: collision with root package name */
    public static final String f40540x = "smart_guide_type_automation";

    /* renamed from: y  reason: collision with root package name */
    private static final String f40541y = "Kasa KL130";

    /* renamed from: z  reason: collision with root package name */
    private static final String f40542z = "pag/smart/smart_light_on.pag";
    /* access modifiers changed from: private */

    /* renamed from: o  reason: collision with root package name */
    public String f40543o = f40538v;

    /* renamed from: p  reason: collision with root package name */
    private l0 f40544p;
    /* access modifiers changed from: private */

    /* renamed from: q  reason: collision with root package name */
    public boolean f40545q = false;

    /* renamed from: r  reason: collision with root package name */
    private PAGView f40546r;

    /* renamed from: s  reason: collision with root package name */
    private PopupWindow f40547s;

    /* renamed from: t  reason: collision with root package name */
    private c f40548t;

    class a implements PAGView.PAGViewListener {
        a() {
        }

        public void onAnimationCancel(PAGView pAGView) {
        }

        /* JADX WARNING: Removed duplicated region for block: B:17:0x003c  */
        /* JADX WARNING: Removed duplicated region for block: B:23:0x0065  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void onAnimationEnd(org.libpag.PAGView r4) {
            /*
                r3 = this;
                com.tplink.apps.feature.smart.management.scaffold.view.SmartGuidePageFragment r4 = com.tplink.apps.feature.smart.management.scaffold.view.SmartGuidePageFragment.this
                java.lang.String r4 = r4.f40543o
                int r0 = r4.hashCode()
                r1 = -1758820302(0xffffffff972a8832, float:-5.5101865E-25)
                r2 = 1
                if (r0 == r1) goto L_0x002f
                r1 = 765294083(0x2d9d7603, float:1.7901241E-11)
                if (r0 == r1) goto L_0x0025
                r1 = 1523701058(0x5ad1d542, float:2.95313748E16)
                if (r0 == r1) goto L_0x001b
                goto L_0x0039
            L_0x001b:
                java.lang.String r0 = "smart_guide_type_device"
                boolean r4 = r4.equals(r0)
                if (r4 == 0) goto L_0x0039
                r4 = 2
                goto L_0x003a
            L_0x0025:
                java.lang.String r0 = "smart_guide_type_automation"
                boolean r4 = r4.equals(r0)
                if (r4 == 0) goto L_0x0039
                r4 = r2
                goto L_0x003a
            L_0x002f:
                java.lang.String r0 = "smart_guide_type_shortcut"
                boolean r4 = r4.equals(r0)
                if (r4 == 0) goto L_0x0039
                r4 = 0
                goto L_0x003a
            L_0x0039:
                r4 = -1
            L_0x003a:
                if (r4 == 0) goto L_0x0065
                if (r4 == r2) goto L_0x0050
                com.tplink.apps.feature.smart.management.scaffold.view.SmartGuidePageFragment r4 = com.tplink.apps.feature.smart.management.scaffold.view.SmartGuidePageFragment.this
                boolean r4 = r4.f40545q
                if (r4 == 0) goto L_0x004b
                com.tplink.apps.feature.smart.management.scaffold.view.SmartGuidePageFragment r4 = com.tplink.apps.feature.smart.management.scaffold.view.SmartGuidePageFragment.this
                java.lang.String r0 = "pag/smart/smart_light_off.pag"
                goto L_0x0069
            L_0x004b:
                com.tplink.apps.feature.smart.management.scaffold.view.SmartGuidePageFragment r4 = com.tplink.apps.feature.smart.management.scaffold.view.SmartGuidePageFragment.this
                java.lang.String r0 = "pag/smart/smart_light_on.pag"
                goto L_0x0069
            L_0x0050:
                com.tplink.apps.feature.smart.management.scaffold.view.SmartGuidePageFragment r4 = com.tplink.apps.feature.smart.management.scaffold.view.SmartGuidePageFragment.this
                t1.c r4 = r4.f28066b
                v8.r r4 = (v8.r) r4
                com.tplink.design.list.TPTwoLineItemView r4 = r4.f52444c
                int r0 = com.tplink.apps.feature.smart.management.c.d.mp_iot_svg_hook_circle_primary
                r4.setEndIcon((int) r0)
                com.tplink.apps.feature.smart.management.scaffold.view.SmartGuidePageFragment r4 = com.tplink.apps.feature.smart.management.scaffold.view.SmartGuidePageFragment.this
                r4.O1()
                goto L_0x006c
            L_0x0065:
                com.tplink.apps.feature.smart.management.scaffold.view.SmartGuidePageFragment r4 = com.tplink.apps.feature.smart.management.scaffold.view.SmartGuidePageFragment.this
                java.lang.String r0 = "pag/smart/smart_sleep.pag"
            L_0x0069:
                r4.l2(r0)
            L_0x006c:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.smart.management.scaffold.view.SmartGuidePageFragment.a.onAnimationEnd(org.libpag.PAGView):void");
        }

        public void onAnimationRepeat(PAGView pAGView) {
        }

        public void onAnimationStart(PAGView pAGView) {
        }

        public void onAnimationUpdate(PAGView pAGView) {
        }
    }

    class b extends s {

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ boolean f40550c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(float f10, boolean z10, boolean z11) {
            super(f10, z10);
            this.f40550c = z11;
        }

        public void b(float f10, float f11, float f12, @NotNull @NonNull p pVar) {
            super.b(f10, this.f40550c ? f11 * 1.5f : f11 / 3.0f, f12, pVar);
        }
    }

    private void K1() {
        this.f40546r.addListener(new a());
    }

    private void M1() {
        O1();
        if (this.f40545q) {
            j2();
        } else {
            k2();
        }
        this.f40546r.play();
    }

    private MaterialShapeDrawable N1() {
        boolean o10 = com.tplink.libtputility.platform.a.o(requireContext());
        n.b a10 = n.a();
        Resources resources = getResources();
        int i10 = b.f.tpds_all_dp_10;
        n m10 = a10.o(resources.getDimension(i10)).G(new b(getResources().getDimension(i10), false, o10)).m();
        n m11 = n.a().o(getResources().getDimension(i10)).t(new s(getResources().getDimension(i10), false)).m();
        if (f40538v.equals(this.f40543o)) {
            m10 = m11;
        }
        MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable(m10);
        materialShapeDrawable.r0(Paint.Style.FILL);
        materialShapeDrawable.setTint(ContextCompat.getColor(requireContext(), c.C0345c.smart_guide_popup_view_background_color));
        return materialShapeDrawable;
    }

    /* access modifiers changed from: private */
    public void O1() {
        PopupWindow popupWindow = this.f40547s;
        if (popupWindow != null && popupWindow.isShowing()) {
            this.f40547s.dismiss();
        }
    }

    private List<Integer> P1() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(Integer.valueOf(c.C0344c.mp_iot_svg_iot_smart_time));
        arrayList.add(Integer.valueOf(c.f.mp_svg_arrow_line_end));
        arrayList.add(Integer.valueOf(c.C0344c.mp_iot_svg_iot_smart_light));
        arrayList.add(Integer.valueOf(c.C0344c.mp_iot_svg_iot_smart_plug));
        return arrayList;
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x0038  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0040  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private int Q1() {
        /*
            r4 = this;
            java.lang.String r0 = r4.f40543o
            int r1 = r0.hashCode()
            r2 = -1758820302(0xffffffff972a8832, float:-5.5101865E-25)
            r3 = 1
            if (r1 == r2) goto L_0x002b
            r2 = 765294083(0x2d9d7603, float:1.7901241E-11)
            if (r1 == r2) goto L_0x0021
            r2 = 1523701058(0x5ad1d542, float:2.95313748E16)
            if (r1 == r2) goto L_0x0017
            goto L_0x0035
        L_0x0017:
            java.lang.String r1 = "smart_guide_type_device"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0035
            r0 = 2
            goto L_0x0036
        L_0x0021:
            java.lang.String r1 = "smart_guide_type_automation"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0035
            r0 = r3
            goto L_0x0036
        L_0x002b:
            java.lang.String r1 = "smart_guide_type_shortcut"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0035
            r0 = 0
            goto L_0x0036
        L_0x0035:
            r0 = -1
        L_0x0036:
            if (r0 == 0) goto L_0x0040
            if (r0 == r3) goto L_0x003d
            int r0 = com.tplink.apps.feature.smart.management.c.h.mp_iot_smart_guide_tap_device
            return r0
        L_0x003d:
            int r0 = com.tplink.apps.feature.smart.management.c.h.mp_iot_smart_guide_tap_automation
            return r0
        L_0x0040:
            int r0 = com.tplink.apps.feature.smart.management.c.h.mp_iot_smart_guide_tap_shortcut
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.smart.management.scaffold.view.SmartGuidePageFragment.Q1():int");
    }

    private void R1() {
        if (getArguments() != null && getArguments().containsKey(f40537u)) {
            this.f40543o = getArguments().getString(f40537u);
        }
    }

    private void S1() {
        PAGView pAGView = new PAGView(getContext());
        this.f40546r = pAGView;
        pAGView.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        ((r) this.f28066b).f52452k.addView(this.f40546r);
        g2();
        g.g(this.f40544p.getRoot()).g().r(new e1(this));
        this.f40544p.f52375g.setImportantForAccessibility(2);
        this.f40544p.f52376h.setImportantForAccessibility(2);
        this.f40544p.f52370b.setImportantForAccessibility(2);
        this.f40544p.f52372d.setImportantForAccessibility(2);
        if (g.q(requireContext())) {
            this.f40544p.getRoot().setOnClickListener(new f1(this));
        }
        g.g(((r) this.f28066b).f52449h).g().r(new g1(this));
        g.g(((r) this.f28066b).f52444c).r(new h1(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String T1() {
        String[] strArr = new String[4];
        strArr[0] = getString(c.h.mp_iot_smart_guide_device_control);
        strArr[1] = this.f40544p.f52376h.getText().toString();
        strArr[2] = this.f40544p.f52375g.getText().toString();
        strArr[3] = getString(this.f40544p.f52371c.isSelected() ? c.k.common_on : c.k.common_off);
        return g.s(strArr);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U1(View view) {
        if (this.f40548t == null) {
            this.f40548t = new sb.c();
        }
        if (!this.f40548t.b(d.b("com/tplink/apps/feature/smart/management/scaffold/view/SmartGuidePageFragment", "lambda$initView$1", new Object[]{view}))) {
            M1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String V1() {
        return g.s(getString(c.h.mp_iot_smart_guide_shortcut), ((r) this.f28066b).f52451j.getText().toString());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String W1() {
        return g.s(getString(c.h.mp_iot_m6_automation_function_title), ((r) this.f28066b).f52444c.getTitle().getText().toString());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X1() {
        this.f40546r.play();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y1() {
        if (isAdded()) {
            p2(this.f40544p.f52378j);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z1(View view) {
        if (this.f40548t == null) {
            this.f40548t = new sb.c();
        }
        if (!this.f40548t.b(d.b("com/tplink/apps/feature/smart/management/scaffold/view/SmartGuidePageFragment", "lambda$showDeviceView$9", new Object[]{view}))) {
            M1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a2(boolean z10, View view) {
        PopupWindow popupWindow;
        int i10;
        if (z10) {
            popupWindow = this.f40547s;
            i10 = (-(view.getWidth() / 2)) + (this.f40547s.getWidth() / 2);
        } else {
            popupWindow = this.f40547s;
            i10 = (view.getWidth() / 2) - (this.f40547s.getWidth() / 2);
        }
        popupWindow.showAsDropDown(view, i10, (-this.f40547s.getHeight()) - view.getHeight());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b2() {
        View view;
        PopupWindow popupWindow;
        if (f40539w.equals(this.f40543o)) {
            popupWindow = this.f40547s;
            view = ((r) this.f28066b).f52449h;
        } else {
            popupWindow = this.f40547s;
            view = ((r) this.f28066b).f52444c;
        }
        popupWindow.showAsDropDown(view, 0, -getResources().getDimensionPixelSize(b.f.tpds_all_dp_10));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c2() {
        ((r) this.f28066b).f52448g.setImageResource(c.f.mp_iot_ic_circle_info_sucess);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d2() {
        ((r) this.f28066b).f52448g.setImageResource(c.C0344c.mp_iot_svg_smart_shortcut_sleep);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e2(View view) {
        if (this.f40548t == null) {
            this.f40548t = new sb.c();
        }
        if (!this.f40548t.b(d.b("com/tplink/apps/feature/smart/management/scaffold/view/SmartGuidePageFragment", "lambda$showShortcutView$6", new Object[]{view}))) {
            O1();
            this.f40546r.play();
            J0().postDelayed(new w0(this), 500);
            J0().postDelayed(new z0(this), 2500);
        }
    }

    public static SmartGuidePageFragment f2(String str) {
        Bundle bundle = new Bundle();
        bundle.putString(f40537u, str);
        SmartGuidePageFragment smartGuidePageFragment = new SmartGuidePageFragment();
        smartGuidePageFragment.setArguments(bundle);
        return smartGuidePageFragment;
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x0043  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x004f  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void g2() {
        /*
            r5 = this;
            org.libpag.PAGView r0 = r5.f40546r
            r0.clearAnimation()
            org.libpag.PAGView r0 = r5.f40546r
            r0.freeCache()
            java.lang.String r0 = r5.f40543o
            int r1 = r0.hashCode()
            r2 = -1758820302(0xffffffff972a8832, float:-5.5101865E-25)
            r3 = 0
            r4 = 1
            if (r1 == r2) goto L_0x0036
            r2 = 765294083(0x2d9d7603, float:1.7901241E-11)
            if (r1 == r2) goto L_0x002c
            r2 = 1523701058(0x5ad1d542, float:2.95313748E16)
            if (r1 == r2) goto L_0x0022
            goto L_0x0040
        L_0x0022:
            java.lang.String r1 = "smart_guide_type_device"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0040
            r0 = 2
            goto L_0x0041
        L_0x002c:
            java.lang.String r1 = "smart_guide_type_automation"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0040
            r0 = r4
            goto L_0x0041
        L_0x0036:
            java.lang.String r1 = "smart_guide_type_shortcut"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0040
            r0 = r3
            goto L_0x0041
        L_0x0040:
            r0 = -1
        L_0x0041:
            if (r0 == 0) goto L_0x004f
            if (r0 == r4) goto L_0x004b
            r5.f40545q = r3
            r5.o2()
            goto L_0x0052
        L_0x004b:
            r5.n2()
            goto L_0x0052
        L_0x004f:
            r5.q2()
        L_0x0052:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.smart.management.scaffold.view.SmartGuidePageFragment.g2():void");
    }

    private void h2() {
        l2(f40542z);
        ((r) this.f28066b).f52447f.f52550f.setCheckable(false);
        ((r) this.f28066b).f52447f.f52550f.setSelected(false);
        this.f40544p.f52371c.setSelected(false);
        this.f40544p.f52373e.setVisibility(8);
        this.f40544p.f52372d.setVisibility(8);
    }

    private void i2() {
        l2(B);
        ((r) this.f28066b).f52448g.setImageResource(c.C0344c.mp_iot_svg_smart_shortcut_sleep);
    }

    private void j2() {
        this.f40545q = false;
        l2(A);
        ((r) this.f28066b).f52447f.f52550f.setCheckable(false);
        ((r) this.f28066b).f52447f.f52550f.setSelected(false);
        this.f40544p.f52371c.setSelected(false);
        this.f40544p.f52373e.setVisibility(8);
        this.f40544p.f52372d.setVisibility(8);
    }

    private void k2() {
        this.f40545q = true;
        l2(f40542z);
        ((r) this.f28066b).f52447f.f52550f.setCheckable(true);
        ((r) this.f28066b).f52447f.f52550f.setSelected(true);
        this.f40544p.f52371c.setSelected(true);
        this.f40544p.f52373e.setVisibility(0);
        this.f40544p.f52373e.setColor(-543488);
        this.f40544p.f52372d.setVisibility(0);
        this.f40544p.f52372d.setText(getString(c.k.common_percent_format, 100));
    }

    /* access modifiers changed from: private */
    public void l2(String str) {
        this.f40546r.setComposition(PAGFile.Load(getResources().getAssets(), str));
        this.f40546r.setRepeatCount(1);
    }

    private void m2(TextView textView) {
        textView.setBackground(N1());
        textView.setText(Q1());
    }

    private void n2() {
        l2(C);
        ((r) this.f28066b).f52447f.getRoot().setVisibility(8);
        ((r) this.f28066b).f52449h.setVisibility(8);
        ((r) this.f28066b).f52444c.setVisibility(0);
        p2(((r) this.f28066b).f52444c.getContent());
        ((r) this.f28066b).f52444c.getEndIcon().setVisibility(8);
        ((r) this.f28066b).f52446e.setText(c.h.mp_iot_smart_guide_description_automation);
        ((r) this.f28066b).f52444c.setContentText((CharSequence) com.tplink.apps.extensions.spannable.a.H().E(getContext(), P1(), 24, 24));
        ((r) this.f28066b).getRoot().post(new c1(this));
    }

    private void o2() {
        l2(f40542z);
        ((r) this.f28066b).f52447f.f52550f.setCheckable(false);
        ((r) this.f28066b).f52447f.f52550f.setSelected(false);
        this.f40544p.f52371c.setSelected(false);
        this.f40544p.f52373e.setVisibility(8);
        this.f40544p.f52372d.setVisibility(8);
        ((r) this.f28066b).f52447f.getRoot().setVisibility(0);
        ((r) this.f28066b).f52449h.setVisibility(8);
        ((r) this.f28066b).f52444c.setVisibility(8);
        ((r) this.f28066b).f52446e.setText(c.h.mp_iot_smart_guide_description_device);
        J0().postDelayed(new a1(this), 200);
        this.f40544p.f52376h.setText(f40541y);
        this.f40544p.f52376h.setCompoundDrawables((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        this.f40544p.f52375g.setText(c.h.mp_iot_iot_location_title);
        this.f40544p.f52378j.setEnabled(true);
        this.f40544p.f52378j.setOnClickListener(new b1(this));
    }

    private void p2(View view) {
        view.setContentDescription(getString(Q1()));
        View inflate = LayoutInflater.from(requireContext()).inflate(c.f.mp_iot_layout_smart_guide_dialog, (ViewGroup) null);
        m2((TextView) inflate.findViewById(c.e.description_tv));
        if (this.f40547s == null) {
            inflate.measure(0, 0);
            this.f40547s = new PopupWindow(inflate, inflate.getMeasuredWidth(), inflate.getMeasuredHeight(), true);
        }
        this.f40547s.setFocusable(false);
        this.f40547s.setBackgroundDrawable(new ColorDrawable(0));
        this.f40547s.setOutsideTouchable(false);
        this.f40547s.setTouchable(false);
        this.f40547s.setAnimationStyle(c.i.Widget_MP_PopupAnimate);
        boolean o10 = com.tplink.libtputility.platform.a.o(requireContext());
        if (f40538v.equals(this.f40543o)) {
            view.post(new x0(this, o10, view));
        } else {
            view.post(new y0(this));
        }
    }

    private void q2() {
        l2(B);
        ((r) this.f28066b).f52447f.getRoot().setVisibility(8);
        ((r) this.f28066b).f52449h.setVisibility(0);
        ((r) this.f28066b).f52444c.setVisibility(8);
        p2(((r) this.f28066b).f52448g);
        ((r) this.f28066b).f52446e.setText(c.h.mp_iot_smart_guide_description_shortcut);
        ((r) this.f28066b).f52443b.setOnClickListener(new d1(this));
        K1();
    }

    /* access modifiers changed from: protected */
    /* renamed from: L1 */
    public r q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return r.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0052, code lost:
        if (r0.equals(f40539w) != false) goto L_0x0056;
     */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0058  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0064  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void f1() {
        /*
            r5 = this;
            android.widget.PopupWindow r0 = r5.f40547s
            r1 = 0
            if (r0 == 0) goto L_0x0015
            boolean r0 = r0.isShowing()
            if (r0 == 0) goto L_0x0015
            android.widget.PopupWindow r0 = r5.f40547s
            r0.setAnimationStyle(r1)
            android.widget.PopupWindow r0 = r5.f40547s
            r0.dismiss()
        L_0x0015:
            org.libpag.PAGView r0 = r5.f40546r
            r0.stop()
            org.libpag.PAGView r0 = r5.f40546r
            r2 = 0
            r0.setProgress(r2)
            java.lang.String r0 = r5.f40543o
            int r2 = r0.hashCode()
            r3 = -1758820302(0xffffffff972a8832, float:-5.5101865E-25)
            r4 = 1
            if (r2 == r3) goto L_0x004c
            r1 = 765294083(0x2d9d7603, float:1.7901241E-11)
            if (r2 == r1) goto L_0x0042
            r1 = 1523701058(0x5ad1d542, float:2.95313748E16)
            if (r2 == r1) goto L_0x0038
            goto L_0x0055
        L_0x0038:
            java.lang.String r1 = "smart_guide_type_device"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0055
            r1 = 2
            goto L_0x0056
        L_0x0042:
            java.lang.String r1 = "smart_guide_type_automation"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0055
            r1 = r4
            goto L_0x0056
        L_0x004c:
            java.lang.String r2 = "smart_guide_type_shortcut"
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L_0x0055
            goto L_0x0056
        L_0x0055:
            r1 = -1
        L_0x0056:
            if (r1 == 0) goto L_0x0064
            if (r1 == r4) goto L_0x005e
            r5.h2()
            goto L_0x0067
        L_0x005e:
            java.lang.String r0 = "pag/smart/smart_go_home.pag"
            r5.l2(r0)
            goto L_0x0067
        L_0x0064:
            r5.i2()
        L_0x0067:
            super.f1()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.smart.management.scaffold.view.SmartGuidePageFragment.f1():void");
    }

    /* access modifiers changed from: protected */
    public void l1(@org.jetbrains.annotations.Nullable @Nullable Bundle bundle) {
        this.f40544p = ((r) this.f28066b).f52447f.f52546b;
        R1();
        S1();
    }

    /* access modifiers changed from: protected */
    public void o1() {
        g2();
    }
}
