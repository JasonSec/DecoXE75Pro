package com.tplink.apps.feature.smart.management.client.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import com.airbnb.lottie.LottieAnimationView;
import com.tplink.apps.data.iot.client.model.base.IotLockBean;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.smart.management.c;
import com.tplink.design.extentions.f;
import com.tplink.design.util.accessibility.g;
import dagger.hilt.android.AndroidEntryPoint;
import sb.c;
import sb.d;
import v8.h0;

@AndroidEntryPoint
public class SmartLockActivity extends l {
    private c V1;
    /* access modifiers changed from: private */

    /* renamed from: x1  reason: collision with root package name */
    public h0 f40237x1;

    /* renamed from: y1  reason: collision with root package name */
    private IotLockBean f40238y1;

    class a extends AnimatorListenerAdapter {
        a() {
        }

        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            SmartLockActivity.this.f40237x1.f52277j.setText(SmartLockActivity.this.getString(c.k.common_unlock));
            SmartLockActivity.this.f40237x1.f52274g.setSelected(!SmartLockActivity.this.f40237x1.f52274g.isSelected());
            SmartLockActivity.this.f40237x1.f52272e.setImageResource(c.g.mp_iot_ill_smart_lock_locked);
            SmartLockActivity.this.f40237x1.f52273f.setEnabled(true);
            SmartLockActivity.this.f40237x1.f52272e.setVisibility(0);
        }
    }

    static /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f40240a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|(3:5|6|8)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        static {
            /*
                com.tplink.apps.data.iot.client.model.EnumIotLockStatus[] r0 = com.tplink.apps.data.iot.client.model.EnumIotLockStatus.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f40240a = r0
                com.tplink.apps.data.iot.client.model.EnumIotLockStatus r1 = com.tplink.apps.data.iot.client.model.EnumIotLockStatus.LOCKED     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f40240a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.apps.data.iot.client.model.EnumIotLockStatus r1 = com.tplink.apps.data.iot.client.model.EnumIotLockStatus.UNLOCKED     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f40240a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.apps.data.iot.client.model.EnumIotLockStatus r1 = com.tplink.apps.data.iot.client.model.EnumIotLockStatus.JAMMED     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.smart.management.client.view.SmartLockActivity.b.<clinit>():void");
        }
    }

    private void S2() {
        if (s2() instanceof IotLockBean) {
            this.f40238y1 = (IotLockBean) s2();
        }
    }

    private void T2() {
        F2();
        d3();
        g.g(this.f40237x1.f52273f).g().r(new c3(this));
        g.g(this.f40237x1.f52270c).g().r(new d3(this));
        g.g(((v8.g) this.J).f52220i.getRoot()).r(new e3(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String U2() {
        return this.f40237x1.f52277j.getText().toString();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String V2() {
        return this.f40237x1.f52271d.getText().toString();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String W2() {
        return (String) f.a(((v8.g) this.J).f52220i.f52142b.getText().toString(), ((v8.g) this.J).f52220i.f52143c.getVisibility() == 0 ? ((v8.g) this.J).f52220i.f52143c.getText().toString() : null, ", ");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X2(View view) {
        if (this.V1 == null) {
            this.V1 = new sb.c();
        }
        if (!this.V1.b(d.b("com/tplink/apps/feature/smart/management/client/view/SmartLockActivity", "lambda$setOnClickListener$3", new Object[]{view}))) {
            if (this.W.e0()) {
                onPageReadOnly(((v8.g) this.J).getRoot());
                return;
            }
            IotLockBean iotLockBean = this.f40238y1;
            iotLockBean.setIs_on(true ^ this.f40237x1.f52274g.isSelected());
            this.W.I0(iotLockBean);
            a3(iotLockBean.is_on());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y2(View view) {
        if (this.V1 == null) {
            this.V1 = new sb.c();
        }
        if (!this.V1.b(d.b("com/tplink/apps/feature/smart/management/client/view/SmartLockActivity", "lambda$setOnClickListener$4", new Object[]{view}))) {
            v2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z2(Void voidR) {
        E2();
    }

    private void b3() {
        this.f40237x1.f52269b.setAnimation("lottie/smart/smart_lock.json");
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x009f  */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x00a1  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x00b1  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x00b3  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x00c3  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void c3() {
        /*
            r5 = this;
            int[] r0 = com.tplink.apps.feature.smart.management.client.view.SmartLockActivity.b.f40240a
            com.tplink.apps.data.iot.client.model.base.IotLockBean r1 = r5.f40238y1
            com.tplink.apps.data.iot.client.model.EnumIotLockStatus r1 = r1.getLock_status()
            int r1 = r1.ordinal()
            r0 = r0[r1]
            r1 = 1
            r2 = 0
            r3 = 8
            if (r0 == r1) goto L_0x005c
            r4 = 2
            if (r0 == r4) goto L_0x0041
            r4 = 3
            if (r0 == r4) goto L_0x001b
            goto L_0x0079
        L_0x001b:
            v8.h0 r0 = r5.f40237x1
            android.widget.ImageView r0 = r0.f52272e
            int r4 = com.tplink.apps.feature.smart.management.c.g.mp_iot_ill_smart_lock_jammed
            r0.setImageResource(r4)
            T r0 = r5.J
            v8.g r0 = (v8.g) r0
            v8.c0 r0 = r0.f52220i
            android.widget.TextView r0 = r0.f52142b
            int r4 = com.tplink.apps.feature.smart.management.c.h.mp_iot_smart_lock_detail_jammed
            java.lang.String r4 = r5.getString(r4)
            r0.setText(r4)
            T r0 = r5.J
            v8.g r0 = (v8.g) r0
            v8.c0 r0 = r0.f52220i
            android.widget.TextView r0 = r0.f52143c
            r0.setVisibility(r3)
            goto L_0x0079
        L_0x0041:
            v8.h0 r0 = r5.f40237x1
            android.widget.TextView r0 = r0.f52277j
            int r4 = com.tplink.apps.design.c.k.common_lock
            java.lang.String r4 = r5.getString(r4)
            r0.setText(r4)
            v8.h0 r0 = r5.f40237x1
            android.widget.ImageView r0 = r0.f52274g
            r0.setSelected(r1)
            v8.h0 r0 = r5.f40237x1
            android.widget.ImageView r0 = r0.f52272e
            int r4 = com.tplink.apps.feature.smart.management.c.g.mp_iot_ill_smart_lock_unlock
            goto L_0x0076
        L_0x005c:
            v8.h0 r0 = r5.f40237x1
            android.widget.TextView r0 = r0.f52277j
            int r4 = com.tplink.apps.design.c.k.common_unlock
            java.lang.String r4 = r5.getString(r4)
            r0.setText(r4)
            v8.h0 r0 = r5.f40237x1
            android.widget.ImageView r0 = r0.f52274g
            r0.setSelected(r2)
            v8.h0 r0 = r5.f40237x1
            android.widget.ImageView r0 = r0.f52272e
            int r4 = com.tplink.apps.feature.smart.management.c.g.mp_iot_ill_smart_lock_locked
        L_0x0076:
            r0.setImageResource(r4)
        L_0x0079:
            v8.h0 r0 = r5.f40237x1
            com.tplink.design.card.TPConstraintCardView r0 = r0.f52273f
            r0.setEnabled(r1)
            T r0 = r5.J
            v8.g r0 = (v8.g) r0
            v8.d0 r0 = r0.f52221j
            com.tplink.design.card.TPConstraintCardView r0 = r0.getRoot()
            r0.setVisibility(r3)
            T r0 = r5.J
            v8.g r0 = (v8.g) r0
            v8.c0 r0 = r0.f52220i
            com.tplink.design.card.TPConstraintCardView r0 = r0.getRoot()
            com.tplink.apps.data.iot.client.model.base.IotLockBean r1 = r5.f40238y1
            boolean r1 = r1.is_lock_jammed()
            if (r1 == 0) goto L_0x00a1
            r1 = r2
            goto L_0x00a2
        L_0x00a1:
            r1 = r3
        L_0x00a2:
            r0.setVisibility(r1)
            v8.h0 r0 = r5.f40237x1
            com.tplink.design.card.TPConstraintCardView r0 = r0.f52273f
            com.tplink.apps.data.iot.client.model.base.IotLockBean r1 = r5.f40238y1
            boolean r1 = r1.is_lock_jammed()
            if (r1 == 0) goto L_0x00b3
            r1 = r3
            goto L_0x00b4
        L_0x00b3:
            r1 = r2
        L_0x00b4:
            r0.setVisibility(r1)
            v8.h0 r0 = r5.f40237x1
            com.tplink.design.card.TPConstraintCardView r0 = r0.f52270c
            com.tplink.apps.data.iot.client.model.base.IotLockBean r1 = r5.f40238y1
            boolean r1 = r1.is_lock_jammed()
            if (r1 == 0) goto L_0x00c4
            r2 = r3
        L_0x00c4:
            r0.setVisibility(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.smart.management.client.view.SmartLockActivity.c3():void");
    }

    private void d3() {
        this.f40237x1.f52273f.setOnClickListener(new a3(this));
        this.f40237x1.f52270c.setOnClickListener(new b3(this));
    }

    private void e3() {
        this.W.L().j(this, new z2(this));
    }

    private void f3() {
        if (this.f40238y1 == null || !z2() || this.f40238y1.getDetail() == null) {
            ((v8.g) this.J).f52221j.getRoot().setVisibility(0);
            this.f40237x1.f52272e.setImageResource(c.g.mp_iot_ill_smart_lock_offline);
            this.f40237x1.f52273f.setVisibility(8);
            this.f40237x1.f52270c.setVisibility(8);
            return;
        }
        c3();
    }

    /* access modifiers changed from: protected */
    public void F2() {
        S2();
        R2();
        f3();
    }

    /* access modifiers changed from: protected */
    public void R2() {
        this.f40237x1.f52269b.setVisibility(8);
        this.f40237x1.f52269b.n();
    }

    /* access modifiers changed from: protected */
    public void a3(boolean z10) {
        LottieAnimationView lottieAnimationView;
        float f10;
        this.f40237x1.f52273f.setEnabled(false);
        this.f40237x1.f52269b.setVisibility(0);
        if (z10) {
            lottieAnimationView = this.f40237x1.f52269b;
            f10 = 1.0f;
        } else {
            lottieAnimationView = this.f40237x1.f52269b;
            f10 = -1.0f;
        }
        lottieAnimationView.setSpeed(f10);
        this.f40237x1.f52269b.A();
        this.f40237x1.f52272e.setVisibility(4);
        this.f40237x1.f52269b.i(new a());
    }

    /* access modifiers changed from: protected */
    public int q2() {
        return c.f.mp_iot_layout_smart_client_detail_lock;
    }

    /* access modifiers changed from: protected */
    public void y2() {
        this.f40237x1 = h0.a(p2());
        b3();
        T2();
        e3();
    }
}
