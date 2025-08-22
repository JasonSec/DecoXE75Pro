package com.tplink.tpm5.component.more.optimization.base.view;

import android.animation.ArgbEvaluator;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.google.android.material.appbar.AppBarLayout;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseFragment;
import com.tplink.tpm5.component.account.accessibility.AccessibilityManager;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.backhaul.view.BackhaulOptimizationActivity;
import com.tplink.tpm5.component.more.optimization.base.bean.BandChannelBean;
import com.tplink.tpm5.component.more.optimization.base.viewmodel.f;
import com.tplink.tpm5.widget.AppBarStateChangeListener;
import gk.vc;
import java.util.ArrayList;
import java.util.List;
import sb.c;
import sb.d;
import uh.b;

public abstract class NetworkOptimizationDetailFragment<VM extends f> extends BaseFragment<vc> {

    /* renamed from: t  reason: collision with root package name */
    public static final int f64039t = 0;

    /* renamed from: u  reason: collision with root package name */
    public static final int f64040u = 1;

    /* renamed from: v  reason: collision with root package name */
    public static final int f64041v = 2;

    /* renamed from: w  reason: collision with root package name */
    public static final int f64042w = 3;

    /* renamed from: x  reason: collision with root package name */
    public static final int f64043x = 4;

    /* renamed from: l  reason: collision with root package name */
    protected Boolean f64044l = null;

    /* renamed from: m  reason: collision with root package name */
    protected Boolean f64045m = null;

    /* renamed from: n  reason: collision with root package name */
    protected int f64046n = 0;

    /* renamed from: o  reason: collision with root package name */
    protected RotateAnimation f64047o;

    /* renamed from: p  reason: collision with root package name */
    protected b f64048p;

    /* renamed from: q  reason: collision with root package name */
    protected VM f64049q;

    /* renamed from: r  reason: collision with root package name */
    protected vc f64050r;

    /* renamed from: s  reason: collision with root package name */
    private c f64051s;

    /* access modifiers changed from: private */
    public /* synthetic */ void F1(View view) {
        if (this.f64051s == null) {
            this.f64051s = new c();
        }
        if (!this.f64051s.b(d.b("com/tplink/tpm5/component/more/optimization/base/view/NetworkOptimizationDetailFragment", "lambda$initView$1", new Object[]{view}))) {
            if (this.f64049q.s()) {
                e1(((vc) this.f21616j).getRoot());
            } else {
                A1();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G1(View view) {
        if (this.f64051s == null) {
            this.f64051s = new c();
        }
        if (!this.f64051s.b(d.b("com/tplink/tpm5/component/more/optimization/base/view/NetworkOptimizationDetailFragment", "lambda$initView$2", new Object[]{view}))) {
            Intent intent = new Intent(requireContext(), BackhaulOptimizationActivity.class);
            intent.putExtra("trackerAction", a.C0470a.f59237w2);
            startActivity(intent);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H1(View view) {
        if (this.f64051s == null) {
            this.f64051s = new c();
        }
        if (!this.f64051s.b(d.b("com/tplink/tpm5/component/more/optimization/base/view/NetworkOptimizationDetailFragment", "lambda$initView$3", new Object[]{view}))) {
            Intent intent = new Intent(requireContext(), BackhaulOptimizationActivity.class);
            intent.putExtra("trackerAction", a.C0470a.f59237w2);
            startActivity(intent);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I1(List list) {
        S1();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J1(View view) {
        TPTwoLineItemView tPTwoLineItemView;
        int i10;
        if (this.f64051s == null) {
            this.f64051s = new c();
        }
        if (!this.f64051s.b(d.b("com/tplink/tpm5/component/more/optimization/base/view/NetworkOptimizationDetailFragment", "lambda$updateChannelView$5", new Object[]{view}))) {
            if (this.f64050r.f85940l.getVisibility() == 0) {
                this.f64050r.f85940l.setVisibility(8);
                this.f64050r.f85942n.K(false);
                tPTwoLineItemView = this.f64050r.f85942n;
                i10 = R.drawable.mp_svg_arrow_end_primary;
            } else {
                this.f64050r.f85940l.setVisibility(0);
                this.f64050r.f85942n.K(true);
                tPTwoLineItemView = this.f64050r.f85942n;
                i10 = R.drawable.mp_svg_arrow_down_primary;
            }
            tPTwoLineItemView.setStartIcon(i10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K1(View view) {
        if (this.f64051s == null) {
            this.f64051s = new c();
        }
        if (!this.f64051s.b(d.b("com/tplink/tpm5/component/more/optimization/base/view/NetworkOptimizationDetailFragment", "lambda$updateScanFailView$6", new Object[]{view}))) {
            requireActivity().finish();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L1(View view) {
        if (this.f64051s == null) {
            this.f64051s = new c();
        }
        if (!this.f64051s.b(d.b("com/tplink/tpm5/component/more/optimization/base/view/NetworkOptimizationDetailFragment", "lambda$updateScanFailView$7", new Object[]{view}))) {
            this.f64050r.f85935g.setVisibility(8);
            this.f64050r.f85930b.setVisibility(0);
            this.f64050r.f85945q.setVisibility(0);
            A1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M1() {
        this.f64050r.f85947s.startAnimation(this.f64047o);
    }

    /* access modifiers changed from: private */
    public void P1(Boolean bool) {
        if (Boolean.TRUE.equals(bool)) {
            z1();
        }
    }

    /* access modifiers changed from: protected */
    public abstract void A1();

    /* access modifiers changed from: protected */
    public abstract Class<VM> B1();

    /* access modifiers changed from: protected */
    public void C1() {
        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 360.0f, 1, 0.0f, 1, 0.0f);
        this.f64047o = rotateAnimation;
        rotateAnimation.setDuration(1800);
        this.f64047o.setRepeatCount(-1);
        this.f64047o.setRepeatMode(1);
        this.f64047o.setInterpolator(new LinearInterpolator());
    }

    /* access modifiers changed from: protected */
    public void D1() {
        this.f64050r.f85930b.e(new AppBarStateChangeListener() {
            public void onStateChanged(AppBarLayout appBarLayout, AppBarStateChangeListener.State state, int i10) {
                if (NetworkOptimizationDetailFragment.this.isAdded()) {
                    float abs = 1.0f - (((float) Math.abs(i10)) / ((float) appBarLayout.getTotalScrollRange()));
                    int intValue = ((Integer) new ArgbEvaluator().evaluate(abs, Integer.valueOf(ContextCompat.getColor(NetworkOptimizationDetailFragment.this.requireContext(), R.color.tpds_color_text_color_primary)), Integer.valueOf(ContextCompat.getColor(NetworkOptimizationDetailFragment.this.requireContext(), R.color.tpds_color_on_primary)))).intValue();
                    NetworkOptimizationDetailFragment.this.f64050r.f85952x.setNavigationIconTint(intValue);
                    NetworkOptimizationDetailFragment.this.f64050r.f85952x.setTitleTextColor(intValue);
                    NetworkOptimizationDetailFragment.this.f64050r.f85943o.setAlpha(abs);
                    NetworkOptimizationDetailFragment.this.f64050r.f85933e.setAlpha(abs);
                }
            }
        });
    }

    /* access modifiers changed from: protected */
    public void E1() {
        View.OnClickListener onClickListener;
        View view;
        this.f64050r.f85932d.getRoot().setVisibility(this.f64049q.s() ? 0 : 8);
        this.f64050r.f85946r.setOnClickListener(new b(this));
        this.f64050r.f85942n.getEndIcon().setVisibility(8);
        b bVar = new b(new ArrayList());
        this.f64048p = bVar;
        bVar.setHasStableIds(true);
        this.f64050r.f85940l.setAdapter(this.f64048p);
        C1();
        D1();
        Q1();
        if (g.q(requireContext())) {
            view = this.f64050r.B;
            onClickListener = new c(this);
        } else {
            view = this.f64050r.f85953y;
            onClickListener = new d(this);
        }
        view.setOnClickListener(onClickListener);
        g.g(this.f64050r.B).g();
        g.g(this.f64050r.f85951w).t();
        if (AccessibilityManager.f58274a.l() && !this.f64049q.t()) {
            ((vc) this.f21616j).f85933e.getBackground().setTint(E0(R.color.colorful_card_bg_first_high_contrast));
        }
    }

    /* access modifiers changed from: protected */
    public void N1(String str) {
        if (this.f64049q.o().f() != null && !this.f64049q.o().f().isEmpty()) {
            R1(this.f64049q.o().f(), str);
        }
    }

    /* access modifiers changed from: protected */
    public abstract void O1();

    /* access modifiers changed from: protected */
    public void Q1() {
        X1();
        V1();
        a2();
        Z1();
        U1();
        S1();
        b2();
    }

    /* access modifiers changed from: protected */
    public void R1(List<BandChannelBean> list, String str) {
        if (list != null && !list.isEmpty()) {
            for (BandChannelBean channelStatus : list) {
                channelStatus.setChannelStatus(str);
            }
            td.a.g("scanChannelData", com.tplink.apps.network.kasa.util.g.s0(list));
            this.f64048p.i(list);
        }
    }

    /* access modifiers changed from: protected */
    public void S1() {
        String str;
        this.f64050r.f85942n.setClickable(true);
        this.f64050r.f85942n.setOnClickListener(new h(this));
        int i10 = this.f64046n;
        if (i10 == 0) {
            str = "waiting";
        } else if (i10 == 1) {
            str = BandChannelBean.BandChannelStatus.DETECTING;
        } else if (i10 == 2) {
            str = !Boolean.TRUE.equals(this.f64045m) ? BandChannelBean.BandChannelStatus.PERFECT : BandChannelBean.BandChannelStatus.TO_BE_OPTIMIZED;
        } else if (i10 == 3) {
            str = "optimizing";
        } else {
            return;
        }
        N1(str);
    }

    /* access modifiers changed from: protected */
    public void T1(List<BandChannelBean> list) {
        if (this.f64046n == 3) {
            this.f64046n = 4;
            this.f64044l = Boolean.TRUE;
            this.f64045m = Boolean.FALSE;
            if (list != null && !list.isEmpty()) {
                td.a.g("optimizedChannelData", com.tplink.apps.network.kasa.util.g.s0(list));
                this.f64048p.i(list);
            }
            p.t().p(a.c.f59485z4);
            Q1();
            this.f64050r.B.setVisibility(this.f64049q.u(list) ? 0 : 8);
        }
    }

    /* access modifiers changed from: protected */
    public void U1() {
        int i10;
        ImageView imageView;
        int i11 = this.f64046n;
        if (i11 == 0 || i11 == 1) {
            imageView = this.f64050r.f85941m;
            i10 = R.mipmap.ill_network_quality_scanning;
        } else {
            imageView = this.f64050r.f85941m;
            i10 = R.mipmap.ill_scan_result_bg;
        }
        imageView.setImageResource(i10);
    }

    /* access modifiers changed from: protected */
    public void V1() {
        TextView textView;
        int i10 = this.f64046n;
        int i11 = R.string.network_optimization_detail_desc;
        if (i10 != 0) {
            if (i10 == 1) {
                this.f64050r.f85949u.setVisibility(0);
                this.f64050r.f85949u.setText(R.string.network_optimization_detail_desc);
                O1();
            } else if (i10 != 2) {
                if (i10 == 3) {
                    this.f64050r.f85949u.setVisibility(0);
                    this.f64050r.f85949u.setText(R.string.network_optimization_channel_optimizing);
                    this.f64050r.f85946r.setVisibility(4);
                    this.f64050r.f85951w.setVisibility(0);
                    TextView textView2 = this.f64050r.f85951w;
                    textView2.setText(getString(R.string.network_optimization_check_wifi_interference) + "...");
                } else if (i10 == 4) {
                    this.f64050r.f85949u.setVisibility(8);
                    this.f64050r.f85946r.setVisibility(4);
                    if (Boolean.TRUE.equals(this.f64044l)) {
                        this.f64050r.f85951w.setVisibility(0);
                        textView = this.f64050r.f85951w;
                        i11 = R.string.network_optimization_result_well;
                        textView.setText(i11);
                    } else {
                        this.f64050r.f85951w.setVisibility(8);
                    }
                }
            }
            TextView textView3 = this.f64050r.f85949u;
            textView3.setContentDescription(textView3.getText().toString().replace("...", ""));
            TextView textView4 = this.f64050r.f85951w;
            textView4.setContentDescription(textView4.getText().toString().replace("...", ""));
        }
        this.f64050r.f85946r.setVisibility(0);
        this.f64050r.f85951w.setVisibility(8);
        this.f64050r.f85946r.setText(R.string.home_care_scan);
        this.f64050r.f85949u.setVisibility(0);
        textView = this.f64050r.f85949u;
        textView.setText(i11);
        TextView textView32 = this.f64050r.f85949u;
        textView32.setContentDescription(textView32.getText().toString().replace("...", ""));
        TextView textView42 = this.f64050r.f85951w;
        textView42.setContentDescription(textView42.getText().toString().replace("...", ""));
    }

    /* access modifiers changed from: protected */
    public void W1() {
        this.f64046n = 2;
        int top = this.f64050r.f85952x.getTop() + com.tplink.libtputility.platform.a.b(requireContext(), 16.0f);
        Y1(true);
        this.f64050r.f85946r.setVisibility(0);
        this.f64050r.f85947s.clearAnimation();
        this.f64050r.f85947s.setVisibility(4);
        N1("waiting");
        this.f64050r.f85951w.setVisibility(8);
        this.f64050r.f85935g.setVisibility(0);
        this.f64050r.f85930b.setVisibility(8);
        this.f64050r.f85945q.setVisibility(8);
        ConstraintLayout.b bVar = (ConstraintLayout.b) this.f64050r.f85938j.getLayoutParams();
        bVar.topMargin = top;
        this.f64050r.f85938j.setLayoutParams(bVar);
        this.f64050r.f85938j.setOnClickListener(new e(this));
        this.f64050r.f85934f.setOnClickListener(new f(this));
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x002f, code lost:
        if (java.lang.Boolean.TRUE.equals(r4.f64045m) == false) goto L_0x0017;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void X1() {
        /*
            r4 = this;
            int r0 = r4.f64046n
            r1 = 2131689762(0x7f0f0122, float:1.9008549E38)
            if (r0 == 0) goto L_0x0032
            r2 = 1
            if (r0 == r2) goto L_0x0032
            r2 = 2
            r3 = 2131233869(0x7f080c4d, float:1.8083888E38)
            if (r0 == r2) goto L_0x0027
            r1 = 3
            if (r0 == r1) goto L_0x001f
            r1 = 4
            if (r0 == r1) goto L_0x0017
            goto L_0x0039
        L_0x0017:
            gk.vc r0 = r4.f64050r
            android.widget.ImageView r0 = r0.f85948t
            r0.setImageResource(r3)
            goto L_0x0039
        L_0x001f:
            gk.vc r0 = r4.f64050r
            android.widget.ImageView r0 = r0.f85948t
            r1 = 2131689757(0x7f0f011d, float:1.9008538E38)
            goto L_0x0036
        L_0x0027:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            java.lang.Boolean r2 = r4.f64045m
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L_0x0032
            goto L_0x0017
        L_0x0032:
            gk.vc r0 = r4.f64050r
            android.widget.ImageView r0 = r0.f85948t
        L_0x0036:
            r0.setImageResource(r1)
        L_0x0039:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.optimization.base.view.NetworkOptimizationDetailFragment.X1():void");
    }

    /* access modifiers changed from: protected */
    public void Y1(boolean z10) {
        ImageView imageView;
        this.f64050r.f85946r.setEnabled(true);
        this.f64050r.f85946r.setText(R.string.home_care_scan);
        this.f64050r.f85947s.clearAnimation();
        this.f64047o.reset();
        int i10 = R.drawable.svg_scan_risk;
        if (z10) {
            imageView = this.f64050r.f85948t;
        } else {
            imageView = this.f64050r.f85948t;
            if (!Boolean.TRUE.equals(this.f64045m)) {
                i10 = R.drawable.svg_scan_success;
            }
        }
        imageView.setImageResource(i10);
    }

    /* access modifiers changed from: protected */
    public void Z1() {
        int i10 = this.f64046n;
        if (i10 == 1 || i10 == 3) {
            this.f64050r.f85947s.setVisibility(0);
            this.f21617k.post(new g(this));
            return;
        }
        this.f64047o.reset();
        this.f64050r.f85947s.clearAnimation();
        this.f64050r.f85947s.setVisibility(4);
    }

    /* access modifiers changed from: protected */
    public void a2() {
        int i10;
        TextView textView;
        int i11 = this.f64046n;
        if (!(i11 == 0 || i11 == 1)) {
            if (i11 == 2) {
                this.f64050r.f85950v.setVisibility(0);
                if (Boolean.TRUE.equals(this.f64045m)) {
                    textView = this.f64050r.f85950v;
                    i10 = R.string.network_channel_analyze_to_be_optimized;
                    textView.setText(i10);
                    return;
                }
            } else if (i11 != 3) {
                if (i11 == 4) {
                    this.f64050r.f85950v.setVisibility(0);
                    if (!Boolean.TRUE.equals(this.f64044l)) {
                        textView = this.f64050r.f85950v;
                        i10 = R.string.common_failed;
                        textView.setText(i10);
                        return;
                    }
                } else {
                    return;
                }
            }
            this.f64050r.f85950v.setText(R.string.common_perfect);
            return;
        }
        this.f64050r.f85950v.setVisibility(8);
    }

    /* access modifiers changed from: protected */
    public abstract void b2();

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        this.f64049q = (f) new w0((a1) requireActivity(), (w0.b) new i(requireActivity())).a(B1());
        j1(this.f64050r.f85952x);
        if (getArguments() != null) {
            this.f64046n = getArguments().getInt("initializeState", 0);
        }
        E1();
        this.f64049q.n();
        this.f64049q.o().j(getViewLifecycleOwner(), new i(this));
        this.f64049q.j().j(getViewLifecycleOwner(), new j(this));
        this.f64049q.l().j(getViewLifecycleOwner(), new k(this));
    }

    public boolean m() {
        y1();
        this.f64050r.f85947s.clearAnimation();
        RotateAnimation rotateAnimation = this.f64047o;
        if (rotateAnimation != null) {
            rotateAnimation.reset();
        }
        return super.m();
    }

    /* access modifiers changed from: protected */
    /* renamed from: x1 */
    public vc q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        vc d10 = vc.d(getLayoutInflater(), viewGroup, false);
        this.f64050r = d10;
        return d10;
    }

    /* access modifiers changed from: protected */
    public abstract void y1();

    /* access modifiers changed from: protected */
    public void z1() {
        p.t().b3();
    }
}
