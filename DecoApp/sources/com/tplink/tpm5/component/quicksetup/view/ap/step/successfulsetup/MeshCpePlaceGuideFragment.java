package com.tplink.tpm5.component.quicksetup.view.ap.step.successfulsetup;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewpager2.widget.ViewPager2;
import com.tplink.design.util.accessibility.g;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.onboarding.flow.b;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingBaseFragment;
import gk.wa;
import java.util.ArrayList;
import java.util.List;
import sb.c;
import sb.d;

public class MeshCpePlaceGuideFragment extends MeshOnboardingBaseFragment<wa, com.tplink.tpm5.component.quicksetup.viewmodel.common.a> {

    /* renamed from: t  reason: collision with root package name */
    private static final long f77207t = 5000;

    /* renamed from: r  reason: collision with root package name */
    private final List<Integer> f77208r = new ArrayList();

    /* renamed from: s  reason: collision with root package name */
    private c f77209s;

    class a extends ViewPager2.OnPageChangeCallback {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Runnable f77210a;

        a(Runnable runnable) {
            this.f77210a = runnable;
        }

        public void onPageSelected(int i10) {
            super.onPageSelected(i10);
            MeshCpePlaceGuideFragment.this.f21617k.removeCallbacks(this.f77210a);
            MeshCpePlaceGuideFragment.this.f21617k.postDelayed(this.f77210a, 5000);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H1() {
        ((wa) this.f21616j).f86139e.setCurrentItem(((wa) this.f21616j).f86139e.getCurrentItem() == this.f77208r.size() + -1 ? 0 : ((wa) this.f21616j).f86139e.getCurrentItem() + 1);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I1(View view) {
        if (this.f77209s == null) {
            this.f77209s = new c();
        }
        if (!this.f77209s.b(d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/successfulsetup/MeshCpePlaceGuideFragment", "lambda$initView$1", new Object[]{view})) && this.f77877q != null) {
            this.f77877q.g(MeshSuccessAllSetFragment.F1(this.f77876p), MeshSuccessAllSetFragment.class.getSimpleName());
        }
    }

    @NonNull
    public static MeshCpePlaceGuideFragment J1(b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        MeshCpePlaceGuideFragment meshCpePlaceGuideFragment = new MeshCpePlaceGuideFragment();
        meshCpePlaceGuideFragment.setArguments(bundle);
        return meshCpePlaceGuideFragment;
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: G1 */
    public wa q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return wa.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public String L0() {
        return a.d.f59581p4;
    }

    /* access modifiers changed from: protected */
    public Class<com.tplink.tpm5.component.quicksetup.viewmodel.common.a> r1() {
        return null;
    }

    /* access modifiers changed from: protected */
    public void t1() {
        this.f77208r.add(Integer.valueOf(R.drawable.svg_location_optimize_first));
        this.f77208r.add(Integer.valueOf(R.drawable.svg_location_optimize_second));
        this.f77208r.add(Integer.valueOf(R.drawable.svg_location_optimize_third));
    }

    /* access modifiers changed from: protected */
    public void u1() {
        j1(((wa) this.f21616j).f86141g.f22378b);
        TextView textView = ((wa) this.f21616j).f86136b;
        Object[] objArr = new Object[1];
        objArr[0] = getString(this.f77876p.b().getAppOnboardingMode() == EnumOperationMode.MODE_LTE ? R.string.common_4g : R.string.common_5g);
        textView.setText(getString(R.string.onboarding_optimize_cpe_mode_position_guide_content, objArr));
        ((wa) this.f21616j).f86139e.setAdapter(new com.tplink.tpm5.component.more.location.adapter.a(this.f77208r));
        ((wa) this.f21616j).f86139e.registerOnPageChangeCallback(new a(new d(this)));
        T t10 = this.f21616j;
        ((wa) t10).f86137c.setViewPager(((wa) t10).f86139e);
        ((wa) this.f21616j).f86140f.setOnClickListener(new e(this));
        T t11 = this.f21616j;
        g.x(((wa) t11).f86141g.f22378b, ((wa) t11).f86138d);
    }

    /* access modifiers changed from: protected */
    public void z1() {
    }
}
