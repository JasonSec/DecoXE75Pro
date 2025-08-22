package com.tplink.apps.feature.security.homeshield.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.data.security.homeshield.model.p;
import com.tplink.apps.design.c;
import com.tplink.apps.design.widget.PswStrengthView;
import com.tplink.apps.feature.security.homeshield.c;
import com.tplink.design.list.TPThreeLineItemView;
import com.tplink.design.text.TPTextFieldStrengthIndicator;
import java.util.ArrayList;
import java.util.List;
import n8.c;
import o8.k;
import pb.b;

public class m0 extends RecyclerView.Adapter<a> {

    /* renamed from: a  reason: collision with root package name */
    private final List<c> f39170a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private View.OnClickListener f39171b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f39172c = false;

    public static class a extends RecyclerView.a0 {
        final k I;

        public a(@NonNull View view) {
            super(view);
            this.I = k.a(view);
        }
    }

    private void M(a aVar) {
        TPThreeLineItemView b10 = aVar.I.getRoot();
        Context context = b10.getContext();
        RecyclerView.m mVar = (RecyclerView.m) b10.getLayoutParams();
        mVar.height = -2;
        aVar.I.getRoot().setLayoutParams(mVar);
        ((ConstraintLayout.b) b10.getTitle().getLayoutParams()).topMargin = com.tplink.libtputility.platform.a.b(context, 10.0f);
        ((ConstraintLayout.b) b10.getContent().getLayoutParams()).f7629z = com.tplink.libtputility.platform.a.b(context, 10.0f);
        ((ConstraintLayout.b) b10.getDetail().getLayoutParams()).bottomMargin = com.tplink.libtputility.platform.a.b(context, 10.0f);
    }

    private void q(a aVar) {
        TPThreeLineItemView b10 = aVar.I.getRoot();
        Context context = b10.getContext();
        ConstraintLayout.b bVar = new ConstraintLayout.b(-2, -2);
        bVar.setMarginStart(com.tplink.libtputility.platform.a.b(context, 0.0f));
        int i10 = b.h.content;
        bVar.f7617s = i10;
        bVar.f7623v = 0;
        bVar.f7597i = i10;
        bVar.f7603l = i10;
        bVar.G = 0.0f;
        ConstraintLayout.b bVar2 = (ConstraintLayout.b) b10.getContent().getLayoutParams();
        bVar2.width = -2;
        bVar2.G = 0.0f;
        TPTextFieldStrengthIndicator tPTextFieldStrengthIndicator = new TPTextFieldStrengthIndicator(context);
        tPTextFieldStrengthIndicator.setTag(-1);
        tPTextFieldStrengthIndicator.setLayoutParams(bVar);
        b10.addView(tPTextFieldStrengthIndicator);
    }

    private void r(a aVar) {
        TPThreeLineItemView b10 = aVar.I.getRoot();
        Context context = b10.getContext();
        ConstraintLayout.b bVar = new ConstraintLayout.b(-2, -2);
        bVar.setMarginStart(com.tplink.libtputility.platform.a.b(context, 8.0f));
        int i10 = b.h.content;
        bVar.f7617s = i10;
        bVar.f7623v = 0;
        bVar.f7597i = i10;
        bVar.f7603l = i10;
        bVar.G = 0.0f;
        ConstraintLayout.b bVar2 = (ConstraintLayout.b) b10.getContent().getLayoutParams();
        bVar2.width = -2;
        bVar2.G = 0.0f;
        PswStrengthView pswStrengthView = new PswStrengthView(context);
        pswStrengthView.setTag(-1);
        pswStrengthView.setLayoutParams(bVar);
        b10.addView(pswStrengthView);
    }

    private int t(List<p> list) {
        if (list == null || list.isEmpty()) {
            return -1;
        }
        int i10 = -1;
        for (p next : list) {
            if (next.i()) {
                int k10 = next.k();
                if (i10 == -1 || i10 > k10) {
                    i10 = k10;
                }
            }
        }
        return i10;
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x012d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void u(com.tplink.apps.feature.security.homeshield.adapter.m0.a r6, int r7, n8.c r8, android.content.Context r9) {
        /*
            r5 = this;
            o8.k r6 = r6.I
            com.tplink.design.list.TPThreeLineItemView r6 = r6.getRoot()
            java.lang.String r0 = r8.x(r9)
            r6.setTitleText((java.lang.String) r0)
            java.lang.String r0 = r8.f(r9)
            r6.setContentText((java.lang.String) r0)
            android.widget.TextView r0 = r6.getContent()
            java.lang.String r1 = "unknown"
            java.lang.String r2 = r8.v()
            boolean r1 = r1.equals(r2)
            r0.setActivated(r1)
            java.lang.String r0 = "unsafe"
            java.lang.String r1 = r8.v()
            boolean r0 = r0.equals(r1)
            r1 = 1
            r2 = 8
            r3 = 0
            if (r0 == 0) goto L_0x0082
            android.widget.TextView r0 = r6.getDetail()
            java.lang.String r4 = r8.g(r9)
            r0.setText(r4)
            android.widget.TextView r0 = r6.getDetail()
            r0.setVisibility(r3)
            android.widget.TextView r0 = r6.getDetail()
            r0.setEnabled(r1)
            android.widget.ImageView r0 = r6.getEndIcon()
            r0.setVisibility(r3)
            android.widget.ImageView r0 = r6.getEndIcon()
            int r4 = com.tplink.apps.design.c.f.mp_svg_warning_ring_error
            r0.setImageResource(r4)
            com.tplink.design.indicator.TPLoadingIndicator r0 = r6.getActionLoading()
            r0.setVisibility(r2)
            r6.setClickable(r1)
            android.view.View$OnClickListener r0 = r5.f39171b
            if (r0 == 0) goto L_0x0078
            java.lang.String r8 = r8.w()
            r6.setTag(r8)
            android.view.View$OnClickListener r8 = r5.f39171b
            r6.setOnClickListener(r8)
        L_0x0078:
            com.tplink.design.util.accessibility.d r8 = com.tplink.design.util.accessibility.g.g(r6)
            com.tplink.apps.feature.security.homeshield.adapter.a0 r0 = new com.tplink.apps.feature.security.homeshield.adapter.a0
            r0.<init>(r6, r9)
            goto L_0x00b8
        L_0x0082:
            java.lang.String r0 = "safe"
            java.lang.String r4 = r8.v()
            boolean r0 = r0.equals(r4)
            if (r0 == 0) goto L_0x00bc
            android.widget.TextView r8 = r6.getDetail()
            r8.setVisibility(r2)
            android.widget.ImageView r8 = r6.getEndIcon()
            r8.setVisibility(r3)
            android.widget.ImageView r8 = r6.getEndIcon()
            int r0 = com.tplink.apps.feature.security.homeshield.c.b.svg_security_check_safe
            r8.setImageResource(r0)
            com.tplink.design.indicator.TPLoadingIndicator r8 = r6.getActionLoading()
            r8.setVisibility(r2)
            r6.setClickable(r3)
            com.tplink.design.util.accessibility.d r8 = com.tplink.design.util.accessibility.g.g(r6)
            com.tplink.apps.feature.security.homeshield.adapter.d0 r0 = new com.tplink.apps.feature.security.homeshield.adapter.d0
            r0.<init>(r6, r9)
        L_0x00b8:
            r8.r(r0)
            goto L_0x011b
        L_0x00bc:
            java.lang.String r9 = "checking"
            java.lang.String r0 = r8.v()
            boolean r9 = r9.equals(r0)
            if (r9 != 0) goto L_0x00f7
            java.lang.String r9 = "waiting"
            java.lang.String r8 = r8.v()
            boolean r8 = r9.equals(r8)
            if (r8 == 0) goto L_0x00d5
            goto L_0x00f7
        L_0x00d5:
            android.widget.TextView r8 = r6.getDetail()
            r8.setVisibility(r2)
            android.widget.ImageView r8 = r6.getEndIcon()
            r8.setVisibility(r2)
            com.tplink.design.indicator.TPLoadingIndicator r8 = r6.getActionLoading()
            r8.setVisibility(r2)
            r6.setClickable(r3)
            com.tplink.design.util.accessibility.d r8 = com.tplink.design.util.accessibility.g.g(r6)
            com.tplink.apps.feature.security.homeshield.adapter.f0 r9 = new com.tplink.apps.feature.security.homeshield.adapter.f0
            r9.<init>(r6)
            goto L_0x0118
        L_0x00f7:
            android.widget.TextView r8 = r6.getDetail()
            r8.setVisibility(r2)
            com.tplink.design.indicator.TPLoadingIndicator r8 = r6.getActionLoading()
            r8.setVisibility(r3)
            android.widget.ImageView r8 = r6.getEndIcon()
            r8.setVisibility(r2)
            r6.setClickable(r3)
            com.tplink.design.util.accessibility.d r8 = com.tplink.design.util.accessibility.g.g(r6)
            com.tplink.apps.feature.security.homeshield.adapter.e0 r9 = new com.tplink.apps.feature.security.homeshield.adapter.e0
            r9.<init>(r6)
        L_0x0118:
            r8.r(r9)
        L_0x011b:
            android.widget.ImageView r8 = r6.getEndIcon()
            r9 = 2
            r8.setImportantForAccessibility(r9)
            java.util.List<n8.c> r8 = r5.f39170a
            int r8 = r8.size()
            int r8 = r8 - r1
            if (r7 == r8) goto L_0x012d
            goto L_0x012e
        L_0x012d:
            r1 = r3
        L_0x012e:
            r6.K(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.security.homeshield.adapter.m0.u(com.tplink.apps.feature.security.homeshield.adapter.m0$a, int, n8.c, android.content.Context):void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:34:0x015c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void v(com.tplink.apps.feature.security.homeshield.adapter.m0.a r6, int r7, n8.c r8, android.content.Context r9) {
        /*
            r5 = this;
            o8.k r6 = r6.I
            com.tplink.design.list.TPThreeLineItemView r6 = r6.getRoot()
            java.lang.String r0 = r8.x(r9)
            r6.setTitleText((java.lang.String) r0)
            java.util.List r0 = r8.q()
            int r0 = r5.t(r0)
            r1 = -1
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            android.view.View r1 = r6.findViewWithTag(r1)
            com.tplink.design.text.TPTextFieldStrengthIndicator r1 = (com.tplink.design.text.TPTextFieldStrengthIndicator) r1
            int r2 = pb.b.h.indicator_text_tv
            android.view.View r2 = r1.findViewById(r2)
            android.widget.TextView r2 = (android.widget.TextView) r2
            r3 = 8
            r2.setVisibility(r3)
            r1.J(r0)
            r2 = 0
            r1.setVisibility(r2)
            r4 = 1
            if (r0 >= 0) goto L_0x00ad
            android.widget.TextView r0 = r6.getDetail()
            r0.setVisibility(r3)
            com.tplink.design.indicator.TPLoadingIndicator r0 = r6.getActionLoading()
            r0.setVisibility(r2)
            android.widget.ImageView r0 = r6.getEndIcon()
            r0.setVisibility(r3)
            r6.setClickable(r2)
            r1.setVisibility(r3)
            java.lang.String r0 = "abort"
            java.lang.String r1 = r8.v()
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0093
            java.lang.String r0 = "unknown"
            java.lang.String r1 = r8.v()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x006b
            goto L_0x0093
        L_0x006b:
            java.lang.String r0 = "checking"
            java.lang.String r1 = r8.v()
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0083
            java.lang.String r0 = "waiting"
            java.lang.String r8 = r8.v()
            boolean r8 = r0.equals(r8)
            if (r8 == 0) goto L_0x014b
        L_0x0083:
            int r8 = com.tplink.apps.design.c.k.homecare_scan_detecting
            r6.setContentText((int) r8)
            com.tplink.design.util.accessibility.d r8 = com.tplink.design.util.accessibility.g.g(r6)
            com.tplink.apps.feature.security.homeshield.adapter.l0 r0 = new com.tplink.apps.feature.security.homeshield.adapter.l0
            r0.<init>(r6, r9)
            goto L_0x0148
        L_0x0093:
            int r8 = com.tplink.apps.feature.security.homeshield.c.f.security_scan_to_be_detect
            r6.setContentText((int) r8)
            com.tplink.design.indicator.TPLoadingIndicator r8 = r6.getActionLoading()
            r8.setVisibility(r3)
            com.tplink.design.util.accessibility.d r8 = com.tplink.design.util.accessibility.g.g(r6)
            com.tplink.apps.feature.security.homeshield.adapter.k0 r9 = new com.tplink.apps.feature.security.homeshield.adapter.k0
            r9.<init>(r6)
            r8.r(r9)
            goto L_0x014b
        L_0x00ad:
            r1 = 40
            if (r0 >= r1) goto L_0x010a
            r1 = 20
            if (r0 >= r1) goto L_0x00b8
            int r0 = com.tplink.apps.design.c.k.password_strength_poor
            goto L_0x00ba
        L_0x00b8:
            int r0 = com.tplink.apps.design.c.k.network_client_signal_weak
        L_0x00ba:
            r6.setContentText((int) r0)
            android.widget.TextView r0 = r6.getDetail()
            java.lang.String r1 = r8.g(r9)
            r0.setText(r1)
            android.widget.TextView r0 = r6.getDetail()
            r0.setVisibility(r2)
            android.widget.TextView r0 = r6.getDetail()
            r0.setEnabled(r4)
            android.widget.ImageView r0 = r6.getEndIcon()
            r0.setVisibility(r2)
            android.widget.ImageView r0 = r6.getEndIcon()
            int r1 = com.tplink.apps.design.c.f.mp_svg_warning_ring_error
            r0.setImageResource(r1)
            com.tplink.design.indicator.TPLoadingIndicator r0 = r6.getActionLoading()
            r0.setVisibility(r3)
            r6.setClickable(r4)
            android.view.View$OnClickListener r0 = r5.f39171b
            if (r0 == 0) goto L_0x0100
            java.lang.String r8 = r8.w()
            r6.setTag(r8)
            android.view.View$OnClickListener r8 = r5.f39171b
            r6.setOnClickListener(r8)
        L_0x0100:
            com.tplink.design.util.accessibility.d r8 = com.tplink.design.util.accessibility.g.g(r6)
            com.tplink.apps.feature.security.homeshield.adapter.b0 r0 = new com.tplink.apps.feature.security.homeshield.adapter.b0
            r0.<init>(r6, r9)
            goto L_0x0148
        L_0x010a:
            r8 = 60
            if (r0 >= r8) goto L_0x0114
            int r8 = com.tplink.apps.feature.security.homeshield.c.f.security_scan_pwd_strength_result_medium
        L_0x0110:
            r6.setContentText((int) r8)
            goto L_0x011e
        L_0x0114:
            r8 = 80
            if (r0 >= r8) goto L_0x011b
            int r8 = com.tplink.apps.design.c.k.homecare_scan_pwd_strength_result_high
            goto L_0x0110
        L_0x011b:
            int r8 = com.tplink.apps.design.c.k.password_strength_very_strong
            goto L_0x0110
        L_0x011e:
            android.widget.TextView r8 = r6.getDetail()
            r8.setVisibility(r3)
            android.widget.ImageView r8 = r6.getEndIcon()
            r8.setVisibility(r2)
            android.widget.ImageView r8 = r6.getEndIcon()
            int r0 = com.tplink.apps.feature.security.homeshield.c.b.svg_security_check_safe
            r8.setImageResource(r0)
            com.tplink.design.indicator.TPLoadingIndicator r8 = r6.getActionLoading()
            r8.setVisibility(r3)
            r6.setClickable(r2)
            com.tplink.design.util.accessibility.d r8 = com.tplink.design.util.accessibility.g.g(r6)
            com.tplink.apps.feature.security.homeshield.adapter.c0 r0 = new com.tplink.apps.feature.security.homeshield.adapter.c0
            r0.<init>(r6, r9)
        L_0x0148:
            r8.r(r0)
        L_0x014b:
            android.widget.ImageView r8 = r6.getEndIcon()
            r9 = 2
            r8.setImportantForAccessibility(r9)
            java.util.List<n8.c> r8 = r5.f39170a
            int r8 = r8.size()
            int r8 = r8 - r4
            if (r7 == r8) goto L_0x015d
            r2 = r4
        L_0x015d:
            r6.K(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.security.homeshield.adapter.m0.v(com.tplink.apps.feature.security.homeshield.adapter.m0$a, int, n8.c, android.content.Context):void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:26:0x0142  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void w(com.tplink.apps.feature.security.homeshield.adapter.m0.a r6, int r7, n8.c r8, android.content.Context r9) {
        /*
            r5 = this;
            o8.k r6 = r6.I
            com.tplink.design.list.TPThreeLineItemView r6 = r6.getRoot()
            java.lang.String r0 = r8.x(r9)
            r6.setTitleText((java.lang.String) r0)
            java.util.List r0 = r8.q()
            int r0 = r5.t(r0)
            r1 = -1
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            android.view.View r1 = r6.findViewWithTag(r1)
            com.tplink.apps.design.widget.PswStrengthView r1 = (com.tplink.apps.design.widget.PswStrengthView) r1
            r1.setStrength((int) r0)
            r2 = 0
            r1.setVisibility(r2)
            r3 = 1
            r4 = 8
            if (r0 >= 0) goto L_0x00a1
            android.widget.TextView r0 = r6.getDetail()
            r0.setVisibility(r4)
            com.tplink.design.indicator.TPLoadingIndicator r0 = r6.getActionLoading()
            r0.setVisibility(r2)
            android.widget.ImageView r0 = r6.getEndIcon()
            r0.setVisibility(r4)
            r6.setClickable(r2)
            r1.setVisibility(r4)
            java.lang.String r0 = "abort"
            java.lang.String r1 = r8.v()
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0087
            java.lang.String r0 = "unknown"
            java.lang.String r1 = r8.v()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0060
            goto L_0x0087
        L_0x0060:
            java.lang.String r0 = "checking"
            java.lang.String r1 = r8.v()
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0078
            java.lang.String r0 = "waiting"
            java.lang.String r8 = r8.v()
            boolean r8 = r0.equals(r8)
            if (r8 == 0) goto L_0x0131
        L_0x0078:
            int r8 = com.tplink.apps.design.c.k.homecare_scan_detecting
            r6.setContentText((int) r8)
            com.tplink.design.util.accessibility.d r8 = com.tplink.design.util.accessibility.g.g(r6)
            com.tplink.apps.feature.security.homeshield.adapter.h0 r0 = new com.tplink.apps.feature.security.homeshield.adapter.h0
            r0.<init>(r6, r9)
            goto L_0x00f6
        L_0x0087:
            int r8 = com.tplink.apps.feature.security.homeshield.c.f.security_scan_to_be_detect
            r6.setContentText((int) r8)
            com.tplink.design.indicator.TPLoadingIndicator r8 = r6.getActionLoading()
            r8.setVisibility(r4)
            com.tplink.design.util.accessibility.d r8 = com.tplink.design.util.accessibility.g.g(r6)
            com.tplink.apps.feature.security.homeshield.adapter.g0 r9 = new com.tplink.apps.feature.security.homeshield.adapter.g0
            r9.<init>(r6)
            r8.r(r9)
            goto L_0x0131
        L_0x00a1:
            r1 = 20
            if (r0 > r1) goto L_0x00fa
            int r0 = com.tplink.apps.design.c.k.network_client_signal_weak
            r6.setContentText((int) r0)
            android.widget.TextView r0 = r6.getDetail()
            java.lang.String r1 = r8.g(r9)
            r0.setText(r1)
            android.widget.TextView r0 = r6.getDetail()
            r0.setVisibility(r2)
            android.widget.TextView r0 = r6.getDetail()
            r0.setEnabled(r3)
            android.widget.ImageView r0 = r6.getEndIcon()
            r0.setVisibility(r2)
            android.widget.ImageView r0 = r6.getEndIcon()
            int r1 = com.tplink.apps.design.c.f.mp_svg_warning_ring_error
            r0.setImageResource(r1)
            com.tplink.design.indicator.TPLoadingIndicator r0 = r6.getActionLoading()
            r0.setVisibility(r4)
            r6.setClickable(r3)
            android.view.View$OnClickListener r0 = r5.f39171b
            if (r0 == 0) goto L_0x00ed
            java.lang.String r8 = r8.w()
            r6.setTag(r8)
            android.view.View$OnClickListener r8 = r5.f39171b
            r6.setOnClickListener(r8)
        L_0x00ed:
            com.tplink.design.util.accessibility.d r8 = com.tplink.design.util.accessibility.g.g(r6)
            com.tplink.apps.feature.security.homeshield.adapter.i0 r0 = new com.tplink.apps.feature.security.homeshield.adapter.i0
            r0.<init>(r6, r9)
        L_0x00f6:
            r8.r(r0)
            goto L_0x0131
        L_0x00fa:
            r8 = 40
            if (r0 > r8) goto L_0x0101
            int r8 = com.tplink.apps.feature.security.homeshield.c.f.security_scan_pwd_strength_result_medium
            goto L_0x0103
        L_0x0101:
            int r8 = com.tplink.apps.design.c.k.homecare_scan_pwd_strength_result_high
        L_0x0103:
            r6.setContentText((int) r8)
            android.widget.TextView r8 = r6.getDetail()
            r8.setVisibility(r4)
            android.widget.ImageView r8 = r6.getEndIcon()
            r8.setVisibility(r2)
            android.widget.ImageView r8 = r6.getEndIcon()
            int r0 = com.tplink.apps.feature.security.homeshield.c.b.svg_security_check_safe
            r8.setImageResource(r0)
            com.tplink.design.indicator.TPLoadingIndicator r8 = r6.getActionLoading()
            r8.setVisibility(r4)
            r6.setClickable(r2)
            com.tplink.design.util.accessibility.d r8 = com.tplink.design.util.accessibility.g.g(r6)
            com.tplink.apps.feature.security.homeshield.adapter.j0 r0 = new com.tplink.apps.feature.security.homeshield.adapter.j0
            r0.<init>(r6, r9)
            goto L_0x00f6
        L_0x0131:
            android.widget.ImageView r8 = r6.getEndIcon()
            r9 = 2
            r8.setImportantForAccessibility(r9)
            java.util.List<n8.c> r8 = r5.f39170a
            int r8 = r8.size()
            int r8 = r8 - r3
            if (r7 == r8) goto L_0x0143
            r2 = r3
        L_0x0143:
            r6.K(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.security.homeshield.adapter.m0.w(com.tplink.apps.feature.security.homeshield.adapter.m0$a, int, n8.c, android.content.Context):void");
    }

    /* renamed from: J */
    public void onBindViewHolder(@NonNull a aVar, int i10) {
        c cVar = this.f39170a.get(i10);
        Context context = aVar.I.getRoot().getContext();
        aVar.I.getRoot().getTitle().setSingleLine(false);
        aVar.I.getRoot().getContent().setSingleLine(false);
        aVar.I.getRoot().getStartIcon().setImageResource(c.f.mp_svg_arrow_down_primary);
        aVar.I.getRoot().getStartIcon().setVisibility(4);
        if (getItemViewType(i10) != 0) {
            u(aVar, i10, cVar, context);
        } else if (this.f39172c) {
            w(aVar, i10, cVar, context);
        } else {
            v(aVar, i10, cVar, context);
        }
        M(aVar);
        if (aVar.I.getRoot().findViewWithTag(-1) != null) {
            aVar.I.getRoot().findViewWithTag(-1).setImportantForAccessibility(2);
        }
    }

    @NonNull
    /* renamed from: K */
    public a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        a aVar = new a(LayoutInflater.from(viewGroup.getContext()).inflate(c.d.item_security_detail_network, viewGroup, false));
        if (i10 == 0) {
            if (this.f39172c) {
                r(aVar);
            } else {
                q(aVar);
            }
        }
        return aVar;
    }

    public void L(List<n8.c> list) {
        if (list != null) {
            this.f39170a.clear();
            this.f39170a.addAll(list);
        }
        notifyDataSetChanged();
    }

    public void N(View.OnClickListener onClickListener) {
        this.f39171b = onClickListener;
    }

    public void O(boolean z10) {
        this.f39172c = z10;
    }

    public int getItemCount() {
        return this.f39170a.size();
    }

    public int getItemViewType(int i10) {
        String w10 = this.f39170a.get(i10).w();
        if ("wifi_password".equals(w10) || "wifi_password_6g".equals(w10) || "wifi_password_iot".equals(w10) || "wifi_password_mlo".equals(w10)) {
            return 0;
        }
        return "unsafe".equals(this.f39170a.get(i10).v()) ? 1 : 2;
    }

    public List<n8.c> s() {
        return this.f39170a;
    }
}
