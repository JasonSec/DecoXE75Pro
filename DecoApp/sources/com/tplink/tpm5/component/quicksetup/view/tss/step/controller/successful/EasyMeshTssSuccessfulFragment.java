package com.tplink.tpm5.component.quicksetup.view.tss.step.controller.successful;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.onboarding.flow.b;
import com.tplink.tpm5.component.quicksetup.bean.DiscoveredDeviceAliasBean;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.view.MeshOnboardingActivity;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingBaseFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.easymesh.i0;
import com.tplink.tpm5.component.smart.tss.utils.TPResUpdateUtils;
import gk.u9;
import kotlin.d1;
import sb.c;
import sb.d;

public class EasyMeshTssSuccessfulFragment extends MeshOnboardingBaseFragment<u9, i0> {

    /* renamed from: r  reason: collision with root package name */
    private c f78451r;

    class a implements ViewTreeObserver.OnGlobalLayoutListener {
        a() {
        }

        public void onGlobalLayout() {
            ((u9) EasyMeshTssSuccessfulFragment.this.f21616j).f85666f.requestFocus();
            ((u9) EasyMeshTssSuccessfulFragment.this.f21616j).f85666f.sendAccessibilityEvent(8);
            ((u9) EasyMeshTssSuccessfulFragment.this.f21616j).f85666f.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }
    }

    private boolean I1() {
        if (((i0) this.f77872l).q().size() == 1) {
            return true;
        }
        String deviceModel = ((i0) this.f77872l).q().get(0).getDeviceModel();
        for (DiscoveredDeviceAliasBean next : ((i0) this.f77872l).q()) {
            if (next.getDeviceModel() != null && !next.getDeviceModel().equals(deviceModel)) {
                return false;
            }
        }
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ d1 J1(Drawable drawable) {
        ((u9) this.f21616j).f85662b.setImageDrawable(drawable);
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K1(View view) {
        if (this.f78451r == null) {
            this.f78451r = new c();
        }
        if (!this.f78451r.b(d.b("com/tplink/tpm5/component/quicksetup/view/tss/step/controller/successful/EasyMeshTssSuccessfulFragment", "lambda$initView$1", new Object[]{view})) && this.f77877q != null) {
            Intent intent = new Intent();
            intent.putExtra(com.tplink.tpm5.component.quicksetup.view.common.c.f77929g, true);
            requireActivity().setResult(MeshOnboardingActivity.f76511y1, intent);
            this.f77877q.l();
        }
    }

    @NonNull
    public static EasyMeshTssSuccessfulFragment L1(b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        EasyMeshTssSuccessfulFragment easyMeshTssSuccessfulFragment = new EasyMeshTssSuccessfulFragment();
        easyMeshTssSuccessfulFragment.setArguments(bundle);
        return easyMeshTssSuccessfulFragment;
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: H1 */
    public u9 q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return u9.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public String L0() {
        return a.d.f59632y1;
    }

    /* access modifiers changed from: protected */
    public Class<i0> r1() {
        return i0.class;
    }

    /* access modifiers changed from: protected */
    public void t1() {
    }

    /* access modifiers changed from: protected */
    public void u1() {
        if (I1()) {
            TPResUpdateUtils.d(((u9) this.f21616j).f85662b.getContext(), com.tplink.tpm5.util.extensions.b.b(this.f77876p.b().getTssDeviceList().get(0)), new a(this));
        } else {
            ((u9) this.f21616j).f85662b.setImageResource(R.mipmap.ic_device_router);
        }
        ((u9) this.f21616j).f85663c.setOnClickListener(new b(this));
        if (g.q(((u9) this.f21616j).f85666f.getContext())) {
            ((u9) this.f21616j).f85666f.getViewTreeObserver().addOnGlobalLayoutListener(new a());
        }
    }

    /* access modifiers changed from: protected */
    public void z1() {
        this.f77875o.Q3(false);
    }
}
