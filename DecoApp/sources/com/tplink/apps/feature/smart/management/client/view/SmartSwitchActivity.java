package com.tplink.apps.feature.smart.management.client.view;

import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.TextView;
import androidx.viewpager2.widget.ViewPager2;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.apps.data.iot.client.model.base.IotSwitchBean;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.smart.management.c;
import com.tplink.apps.feature.smart.management.client.adapter.h;
import com.tplink.design.card.TPConstraintCardView;
import dagger.hilt.android.AndroidEntryPoint;
import io.reactivex.z;
import java.util.List;
import java.util.concurrent.TimeUnit;
import sb.c;
import sb.d;
import v8.g;
import v8.k0;
import v8.v0;

@AndroidEntryPoint
public class SmartSwitchActivity extends o {
    private static final int O2 = 500;
    /* access modifiers changed from: private */
    public h V1;

    /* renamed from: b2  reason: collision with root package name */
    private IotSwitchBean f40250b2;

    /* renamed from: i2  reason: collision with root package name */
    private int f40251i2;
    /* access modifiers changed from: private */

    /* renamed from: v2  reason: collision with root package name */
    public int f40252v2;

    /* renamed from: w2  reason: collision with root package name */
    private boolean f40253w2;

    /* renamed from: x1  reason: collision with root package name */
    private k0 f40254x1;

    /* renamed from: x2  reason: collision with root package name */
    private io.reactivex.disposables.b f40255x2;

    /* renamed from: y1  reason: collision with root package name */
    private v0 f40256y1;

    /* renamed from: y2  reason: collision with root package name */
    private c f40257y2;

    class a extends ViewPager2.OnPageChangeCallback {
        a() {
        }

        public void onPageSelected(int i10) {
            SmartSwitchActivity smartSwitchActivity = SmartSwitchActivity.this;
            smartSwitchActivity.S = smartSwitchActivity.V1.i().get(i10);
            SmartSwitchActivity.this.z3();
        }
    }

    class b implements h.b {
        b() {
        }

        public void a(int i10) {
            int unused = SmartSwitchActivity.this.f40252v2 = i10;
        }

        public void b() {
            if (SmartSwitchActivity.this.S.isOnline()) {
                SmartSwitchActivity.this.b3();
                SmartSwitchActivity.this.E2();
            }
        }
    }

    private void A3() {
        if (this.f40250b2 == null || !z2() || this.f40250b2.getDetail() == null) {
            ((g) this.J).getRoot().setBackgroundResource(0);
            this.f40256y1.f52528p.setVisibility(8);
            ((g) this.J).f52221j.getRoot().setVisibility(0);
            this.f40254x1.f52348g.setVisibility(8);
            this.f40254x1.f52346e.setVisibility(8);
        } else {
            x3();
        }
        this.f40254x1.f52351j.setVisibility(8);
        this.f40254x1.f52350i.setVisibility(0);
        this.f40254x1.f52351j.clearAnimation();
        this.f40254x1.f52348g.setOnClickListener(new v3(this));
        this.f40254x1.f52346e.setOnClickListener(new w3(this));
    }

    /* access modifiers changed from: private */
    public void b3() {
        if (this.W.e0()) {
            onPageReadOnly(((g) this.J).getRoot());
        } else if (this.f40250b2 != null) {
            Animation loadAnimation = AnimationUtils.loadAnimation(getApplication(), c.a.mp_anim_rotate_loading);
            this.f40254x1.f52351j.setVisibility(0);
            this.f40254x1.f52350i.setVisibility(4);
            if (this.f40254x1.f52351j.getAnimation() == null) {
                this.f40254x1.f52351j.startAnimation(loadAnimation);
            }
            this.f40254x1.f52345d.setUserInputEnabled(false);
            IotSwitchBean iotSwitchBean = this.f40250b2;
            iotSwitchBean.setIs_on(this.f40254x1.f52349h.isSelected());
            this.W.M0(iotSwitchBean);
            this.f40254x1.f52348g.setEnabled(false);
        }
    }

    private void c3() {
        io.reactivex.disposables.b bVar = this.f40255x2;
        if (bVar != null) {
            bVar.dispose();
        }
    }

    private void d3() {
        if (s2() instanceof IotSwitchBean) {
            this.f40250b2 = (IotSwitchBean) s2();
        }
    }

    private void e3() {
        d3();
        f3();
        A3();
        com.tplink.design.util.accessibility.g.g(this.f40254x1.f52348g).g().r(new x3(this));
        com.tplink.design.util.accessibility.g.g(this.f40254x1.f52346e).g().r(new y3(this));
        com.tplink.design.util.accessibility.g.g(this.f40256y1.X).o(new z3());
        com.tplink.design.util.accessibility.g.g(this.f40256y1.I).o(new a4());
        com.tplink.design.util.accessibility.g.g(this.f40256y1.f52538z).o(new b4());
        com.tplink.design.util.accessibility.g.g(this.f40256y1.f52529q).o(new c4());
        com.tplink.design.util.accessibility.g.g(this.f40256y1.f52523k).o(new d4());
        com.tplink.design.util.accessibility.g.g(this.f40256y1.f52519g).o(new s3());
        com.tplink.design.util.accessibility.g.g(this.f40256y1.f52515c).o(new t3());
    }

    private void f3() {
        h hVar = new h(this);
        this.V1 = hVar;
        hVar.setHasStableIds(true);
        this.f40254x1.f52345d.setAdapter(this.V1);
        this.f40254x1.f52345d.registerOnPageChangeCallback(new a());
        k0 k0Var = this.f40254x1;
        k0Var.f52343b.setViewPager(k0Var.f52345d);
        this.V1.registerAdapterDataObserver(this.f40254x1.f52343b.getAdapterDataObserver());
        this.V1.o(new b());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String g3() {
        return this.f40254x1.f52353l.getText().toString();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String h3() {
        return this.f40254x1.f52347f.getText().toString();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p3(Long l10) throws Exception {
        int i10;
        if (z2() && this.f40253w2 && (i10 = this.f40252v2) != this.f40251i2) {
            this.f40251i2 = i10;
            IotSwitchBean iotSwitchBean = this.f40250b2;
            if (iotSwitchBean != null) {
                iotSwitchBean.setPower_level(i10);
                this.W.I0(this.f40250b2);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q3(Void voidR) {
        this.f40254x1.f52345d.setUserInputEnabled(true);
        E2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r3(View view) {
        if (this.f40257y2 == null) {
            this.f40257y2 = new sb.c();
        }
        if (!this.f40257y2.b(d.b("com/tplink/apps/feature/smart/management/client/view/SmartSwitchActivity", "lambda$updateView$10", new Object[]{view}))) {
            u2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s3(View view) {
        if (this.f40257y2 == null) {
            this.f40257y2 = new sb.c();
        }
        if (!this.f40257y2.b(d.b("com/tplink/apps/feature/smart/management/client/view/SmartSwitchActivity", "lambda$updateView$9", new Object[]{view}))) {
            b3();
        }
    }

    private void t3() {
        TPConstraintCardView tPConstraintCardView;
        String str;
        int i10;
        int i11;
        StringBuilder sb2;
        int i12 = 8;
        this.f40256y1.f52528p.setVisibility((this.f40250b2.isEnergyUsageSupport() || this.f40250b2.isTimeUsageSupport()) ? 0 : 8);
        boolean z10 = this.f40250b2.isEnergyUsageSupport() && this.f40250b2.isTimeUsageSupport();
        this.f40256y1.I.setVisibility(z10 ? 0 : 8);
        this.f40256y1.f52538z.setVisibility(z10 ? 0 : 8);
        this.f40256y1.f52529q.setVisibility(z10 ? 0 : 8);
        this.f40256y1.f52523k.setVisibility(z10 ? 8 : 0);
        this.f40256y1.f52519g.setVisibility(z10 ? 8 : 0);
        TPConstraintCardView tPConstraintCardView2 = this.f40256y1.f52515c;
        if (!z10) {
            i12 = 0;
        }
        tPConstraintCardView2.setVisibility(i12);
        if (!this.f40250b2.isEnergyUsageSupport() || !this.f40250b2.isTimeUsageSupport()) {
            if (this.f40250b2.isEnergyUsageSupport()) {
                TextView textView = this.f40256y1.f52524l;
                i10 = c.h.mp_iot_sub_page_iot_switch_usage_energy;
                textView.setText(i10);
                this.f40256y1.f52520h.setText(i10);
                this.f40256y1.f52516d.setText(i10);
                TextView textView2 = this.f40256y1.f52526n;
                int i13 = c.h.mp_iot_sub_page_iot_switch_usage_energy_unit;
                textView2.setText(i13);
                this.f40256y1.f52522j.setText(i13);
                this.f40256y1.f52518f.setText(i13);
                this.W.R0(this.f40256y1.f52525m, this.f40250b2.getEnergy_usage_today());
                this.W.R0(this.f40256y1.f52521i, this.f40250b2.getEnergy_usage_past7());
                this.W.R0(this.f40256y1.f52517e, this.f40250b2.getEnergy_usage_past30());
                StringBuilder sb3 = new StringBuilder();
                sb3.append(this.f40256y1.W.getText());
                sb3.append(", ");
                sb3.append(getString(i10));
                sb3.append(kl.a.f87086c);
                sb3.append(this.f40256y1.f52525m.getText());
                sb3.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                i11 = c.h.mp_iot_kwh_unit;
                sb3.append(getString(i11));
                this.f40256y1.f52523k.setContentDescription(sb3.toString());
                this.f40256y1.f52519g.setContentDescription(this.f40256y1.H.getText() + ", " + getString(i10) + kl.a.f87086c + this.f40256y1.f52521i.getText() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + getString(i11));
                sb2 = new StringBuilder();
            } else if (this.f40250b2.isTimeUsageSupport()) {
                TextView textView3 = this.f40256y1.f52524l;
                i10 = c.h.mp_iot_smart_device_runtime;
                textView3.setText(i10);
                this.f40256y1.f52520h.setText(i10);
                this.f40256y1.f52516d.setText(i10);
                TextView textView4 = this.f40256y1.f52526n;
                int i14 = c.k.parent_control_time_limit_dail_time_hour;
                textView4.setText(i14);
                this.f40256y1.f52522j.setText(i14);
                this.f40256y1.f52518f.setText(i14);
                this.W.T0(this.f40256y1.f52525m, this.f40250b2.getTime_usage_today());
                this.W.T0(this.f40256y1.f52521i, this.f40250b2.getTime_usage_past7());
                this.W.T0(this.f40256y1.f52517e, this.f40250b2.getTime_usage_past30());
                StringBuilder sb4 = new StringBuilder();
                sb4.append(this.f40256y1.W.getText());
                sb4.append(", ");
                sb4.append(getString(i10));
                sb4.append(kl.a.f87086c);
                sb4.append(this.f40256y1.f52525m.getText());
                sb4.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                i11 = c.k.common_hours;
                sb4.append(getString(i11));
                this.f40256y1.f52523k.setContentDescription(sb4.toString());
                this.f40256y1.f52519g.setContentDescription(this.f40256y1.H.getText() + ", " + getString(i10) + kl.a.f87086c + this.f40256y1.f52521i.getText() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + getString(i11));
                sb2 = new StringBuilder();
            } else {
                return;
            }
            sb2.append(this.f40256y1.f52537y.getText());
            sb2.append(", ");
            sb2.append(getString(i10));
            sb2.append(kl.a.f87086c);
            sb2.append(this.f40256y1.f52517e.getText());
            sb2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            sb2.append(getString(i11));
            str = sb2.toString();
            tPConstraintCardView = this.f40256y1.f52515c;
        } else {
            this.W.T0(this.f40256y1.Q, this.f40250b2.getTime_usage_today());
            this.W.R0(this.f40256y1.L, this.f40250b2.getEnergy_usage_today());
            this.W.T0(this.f40256y1.F, this.f40250b2.getTime_usage_past7());
            this.W.R0(this.f40256y1.C, this.f40250b2.getEnergy_usage_past7());
            this.W.T0(this.f40256y1.f52535w, this.f40250b2.getTime_usage_past30());
            this.W.R0(this.f40256y1.f52532t, this.f40250b2.getEnergy_usage_past30());
            StringBuilder sb5 = new StringBuilder();
            sb5.append(this.f40256y1.W.getText());
            sb5.append(", ");
            sb5.append(this.f40256y1.P.getText());
            sb5.append(kl.a.f87086c);
            sb5.append(this.f40256y1.Q.getText());
            sb5.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            int i15 = c.k.common_hours;
            sb5.append(getString(i15));
            sb5.append(this.f40256y1.K.getText());
            sb5.append(kl.a.f87086c);
            sb5.append(this.f40256y1.L.getText());
            sb5.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            int i16 = c.h.mp_iot_kwh_unit;
            sb5.append(getString(i16));
            this.f40256y1.I.setContentDescription(sb5.toString());
            this.f40256y1.f52538z.setContentDescription(this.f40256y1.H.getText() + ", " + this.f40256y1.E.getText() + kl.a.f87086c + this.f40256y1.F.getText() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + getString(i15) + this.f40256y1.B.getText() + kl.a.f87086c + this.f40256y1.C.getText() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + getString(i16));
            str = this.f40256y1.f52537y.getText() + ", " + this.f40256y1.f52534v.getText() + kl.a.f87086c + this.f40256y1.f52535w.getText() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + getString(i15) + this.f40256y1.f52531s.getText() + kl.a.f87086c + this.f40256y1.f52532t.getText() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + getString(i16);
            tPConstraintCardView = this.f40256y1.f52529q;
        }
        tPConstraintCardView.setContentDescription(str);
    }

    private void u3() {
        this.f40254x1.f52345d.setVisibility(0);
        if (this.f40250b2.isLevelControlSupport()) {
            if (this.f40250b2.getPower_level() > 0) {
                int power_level = this.f40250b2.getPower_level();
                this.f40251i2 = power_level;
                this.f40252v2 = power_level;
            } else {
                this.f40251i2 = 0;
                this.f40252v2 = 0;
            }
            v3();
        }
    }

    private void v3() {
        c3();
        this.f40255x2 = z.interval(0, 500, TimeUnit.MILLISECONDS).subscribeOn(io.reactivex.schedulers.b.d()).observeOn(io.reactivex.schedulers.b.d()).subscribe(new r3(this));
    }

    private void w3() {
        this.W.L().j(this, new u3(this));
    }

    private void x3() {
        this.f40253w2 = this.f40250b2.is_on();
        ((g) this.J).getRoot().setBackgroundResource(this.f40253w2 ? c.d.mp_iot_bitmap_smart_client_common_bg : 0);
        this.f40254x1.f52350i.setSelected(!this.f40253w2);
        this.f40254x1.f52349h.setSelected(!this.f40253w2);
        this.f40254x1.f52348g.setEnabled(this.f40250b2.isOnAndOffSupport());
        this.f40254x1.f52353l.setText(getString(this.f40253w2 ? c.k.common_on : c.k.common_off));
        ((g) this.J).f52221j.getRoot().setVisibility(8);
        this.f40254x1.f52348g.setVisibility(0);
        this.f40254x1.f52346e.setVisibility(0);
        u3();
        t3();
    }

    private void y3() {
        List<IotClientBean> Q = this.W.Q(this.S);
        this.V1.q(Q);
        this.f40254x1.f52345d.setCurrentItem(this.V1.i().indexOf(this.S));
        this.f40254x1.f52343b.setVisibility(Q.size() > 1 ? 0 : 4);
    }

    /* access modifiers changed from: private */
    public void z3() {
        IotClientBean N;
        IotClientBean iotClientBean = this.S;
        if (iotClientBean != null && (N = this.W.N(iotClientBean.getIot_client_id(), this.S.getModule())) != null) {
            this.S = N;
            x2();
            d3();
            A3();
            this.W.U0(this.S);
        }
    }

    /* access modifiers changed from: protected */
    public void F2() {
        d3();
        y3();
        A3();
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        super.onDestroy();
        c3();
    }

    /* access modifiers changed from: protected */
    public int q2() {
        return c.f.mp_iot_layout_smart_client_detail_switch;
    }

    /* access modifiers changed from: protected */
    public void y2() {
        k0 a10 = k0.a(p2());
        this.f40254x1 = a10;
        this.f40256y1 = v0.a(a10.getRoot());
        e3();
        w3();
    }
}
