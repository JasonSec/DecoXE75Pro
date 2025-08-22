package com.tplink.tpm5.component.more.internetbackup.view;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.LinearInterpolator;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.internetbackup.adapter.f;
import com.tplink.tpm5.component.more.internetbackup.repository.bo.HotspotScanInfoBean;
import com.tplink.tpm5.component.more.internetbackup.viewmodel.k0;
import gk.ks;
import java.util.List;
import sb.c;
import sb.d;

public class HotspotSelectFragment extends BaseMvvmModalSheet<ks> {
    private k0 V1;

    /* renamed from: b2  reason: collision with root package name */
    private f f63235b2;

    /* renamed from: i2  reason: collision with root package name */
    private boolean f63236i2 = false;

    /* renamed from: v2  reason: collision with root package name */
    private c f63237v2;

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x002e, code lost:
        if (W0() == null) goto L_0x0060;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0055, code lost:
        if (W0() == null) goto L_0x0060;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void A3(java.lang.Integer r4) {
        /*
            r3 = this;
            r0 = 1
            r1 = 0
            if (r4 != 0) goto L_0x0006
            r2 = r0
            goto L_0x0007
        L_0x0006:
            r2 = r1
        L_0x0007:
            r3.f63236i2 = r2
            if (r4 != 0) goto L_0x000c
            return
        L_0x000c:
            T r2 = r3.Y
            gk.ks r2 = (gk.ks) r2
            com.tplink.design.button.TPIndeterminateProgressButton r2 = r2.f83298j
            r2.O()
            int r4 = r4.intValue()
            r2 = -6201(0xffffffffffffe7c7, float:NaN)
            if (r4 == r2) goto L_0x0038
            if (r4 == 0) goto L_0x0031
            android.app.Dialog r4 = r3.getDialog()
            r0 = 2131953247(0x7f13065f, float:1.954296E38)
            java.lang.String r0 = r3.getString(r0)
            com.tplink.design.topbar.TPTopBar r2 = r3.W0()
            if (r2 != 0) goto L_0x0058
            goto L_0x0060
        L_0x0031:
            r3.J3()
            r3.dismiss()
            goto L_0x0063
        L_0x0038:
            android.app.Dialog r4 = r3.getDialog()
            java.lang.Object[] r0 = new java.lang.Object[r0]
            com.tplink.tpm5.component.more.internetbackup.viewmodel.k0 r2 = r3.V1
            int r2 = r2.c0()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0[r1] = r2
            r2 = 2131954329(0x7f130a99, float:1.9545154E38)
            java.lang.String r0 = r3.getString(r2, r0)
            com.tplink.design.topbar.TPTopBar r2 = r3.W0()
            if (r2 != 0) goto L_0x0058
            goto L_0x0060
        L_0x0058:
            com.tplink.design.topbar.TPTopBar r1 = r3.W0()
            int r1 = r1.getMeasuredHeight()
        L_0x0060:
            nk.b.B(r4, r0, r1)
        L_0x0063:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.internetbackup.view.HotspotSelectFragment.A3(java.lang.Integer):void");
    }

    private void B3() {
        if (getContext() != null) {
            Animation loadAnimation = AnimationUtils.loadAnimation(getContext(), R.anim.rotate);
            ((ks) this.Y).f83291c.setVisibility(0);
            ((ks) this.Y).f83292d.setVisibility(0);
            if (((ks) this.Y).f83291c.getAnimation() == null) {
                loadAnimation.setDuration(1800);
                loadAnimation.setInterpolator(new LinearInterpolator());
                ((ks) this.Y).f83291c.startAnimation(loadAnimation);
            }
        }
        f fVar = new f();
        this.f63235b2 = fVar;
        fVar.l(new w(this));
        ((ks) this.Y).f83296h.setAdapter(this.f63235b2);
        ((ks) this.Y).f83293e.setOnClickListener(new x(this));
        ((ks) this.Y).f83298j.setOnClickListener(new y(this));
        ((ks) this.Y).f83298j.setEnabled(false);
        g.g(((ks) this.Y).f83292d).t();
        g.g(((ks) this.Y).f83300l).t();
        g.x(W0(), ((ks) this.Y).f83300l);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C3(View view) {
        if (this.f63237v2 == null) {
            this.f63237v2 = new c();
        }
        if (!this.f63237v2.b(d.b("com/tplink/tpm5/component/more/internetbackup/view/HotspotSelectFragment", "lambda$initView$0", new Object[]{view})) && !this.f63236i2) {
            HotspotScanInfoBean hotspotScanInfoBean = (HotspotScanInfoBean) view.getTag();
            if (hotspotScanInfoBean.isEncrypted()) {
                I3(hotspotScanInfoBean.getSsid());
                return;
            }
            this.f63235b2.m(hotspotScanInfoBean);
            ((ks) this.Y).f83298j.setEnabled(this.f63235b2.g());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D3(View view) {
        if (this.f63237v2 == null) {
            this.f63237v2 = new c();
        }
        if (!this.f63237v2.b(d.b("com/tplink/tpm5/component/more/internetbackup/view/HotspotSelectFragment", "lambda$initView$1", new Object[]{view})) && !this.f63236i2) {
            I3("");
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E3(View view) {
        if (this.f63237v2 == null) {
            this.f63237v2 = new c();
        }
        if (!this.f63237v2.b(d.b("com/tplink/tpm5/component/more/internetbackup/view/HotspotSelectFragment", "lambda$initView$2", new Object[]{view}))) {
            this.V1.J(this.f63235b2.f().getSsid(), "");
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F3() {
        this.V1.K();
        dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G3(List list) {
        View view;
        int i10;
        this.f63235b2.k(list);
        if (this.f63235b2.getItemCount() > 0) {
            ((ks) this.Y).f83297i.setVisibility(0);
            ((ks) this.Y).f83296h.setVisibility(0);
            view = ((ks) this.Y).f83296h;
            i10 = R.string.ada_backup_nearby_hotspots_searched;
        } else {
            ((ks) this.Y).f83297i.setVisibility(8);
            ((ks) this.Y).f83296h.setVisibility(8);
            view = ((ks) this.Y).f83301m;
            i10 = R.string.internet_backup_no_hotspot;
        }
        view.announceForAccessibility(getString(i10));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H3(Boolean bool) {
        if (Boolean.TRUE.equals(bool)) {
            if (this.f63235b2.getItemCount() == 0) {
                ((ks) this.Y).f83297i.setVisibility(8);
                ((ks) this.Y).f83296h.setVisibility(8);
                ((ks) this.Y).f83291c.clearAnimation();
                ((ks) this.Y).f83291c.setVisibility(8);
                ((ks) this.Y).f83292d.setVisibility(8);
                ((ks) this.Y).f83301m.setVisibility(0);
            } else {
                ((ks) this.Y).f83297i.setVisibility(0);
                ((ks) this.Y).f83296h.setVisibility(0);
                ((ks) this.Y).f83299k.setVisibility(8);
            }
            ((ks) this.Y).f83291c.clearAnimation();
        }
    }

    private void I3(String str) {
        HotspotDetailFragment L3 = HotspotDetailFragment.L3(str);
        L3.M3(new c0(this));
        L3.show(getParentFragmentManager(), HotspotDetailFragment.class.getSimpleName());
    }

    private void J3() {
        HotspotInternetTestFragment.W3(false, false).show(getParentFragmentManager(), HotspotInternetTestFragment.class.getSimpleName());
    }

    private void K3() {
        this.V1.V().j(getViewLifecycleOwner(), new z(this));
        this.V1.W().j(getViewLifecycleOwner(), new a0(this));
        this.V1.T().j(getViewLifecycleOwner(), new b0(this));
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        S1(Integer.valueOf(R.layout.sheet_select_hotspot));
        u2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
        q2(Integer.valueOf(R.string.talkback_close));
    }

    public void onDismiss(@NonNull DialogInterface dialogInterface) {
        k0 k0Var = this.V1;
        if (k0Var != null) {
            k0Var.K();
            this.V1.c1();
        }
        T t10 = this.Y;
        if (t10 != null) {
            ((ks) t10).f83291c.clearAnimation();
        }
        super.onDismiss(dialogInterface);
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.V1 = (k0) new w0((a1) requireActivity(), (w0.b) new i(requireActivity())).a(k0.class);
        B3();
        K3();
        this.V1.X();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: z3 */
    public ks G2(@NonNull View view, @Nullable Bundle bundle) {
        return ks.a(view);
    }
}
