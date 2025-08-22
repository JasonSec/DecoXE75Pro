package com.tplink.apps.feature.smart.onboarding.view.step.placementguide;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.CoroutineLiveDataKt;
import androidx.viewpager2.widget.ViewPager2;
import com.tplink.apps.architecture.BaseMvvmFragment;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingDeviceModel;
import com.tplink.apps.feature.smart.onboarding.c;
import java.util.ArrayList;
import java.util.List;
import sb.c;
import sb.d;
import y8.s0;

public class SmartPlacementGuidePlugFragment extends BaseMvvmFragment<s0> {

    /* renamed from: j  reason: collision with root package name */
    private String f41433j;

    /* renamed from: k  reason: collision with root package name */
    private c f41434k;

    class a extends ViewPager2.OnPageChangeCallback {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Runnable f41435a;

        a(Runnable runnable) {
            this.f41435a = runnable;
        }

        public void onPageSelected(int i10) {
            super.onPageSelected(i10);
            SmartPlacementGuidePlugFragment.this.J0().removeCallbacks(this.f41435a);
            SmartPlacementGuidePlugFragment.this.J0().postDelayed(this.f41435a, CoroutineLiveDataKt.f11872a);
        }
    }

    public static SmartPlacementGuidePlugFragment A1(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("device_type", str);
        SmartPlacementGuidePlugFragment smartPlacementGuidePlugFragment = new SmartPlacementGuidePlugFragment();
        smartPlacementGuidePlugFragment.setArguments(bundle);
        return smartPlacementGuidePlugFragment;
    }

    private void t1(List<Integer> list, List<Integer> list2, String str) {
        IoTOnboardingDeviceModel fromDeviceModel = str != null ? IoTOnboardingDeviceModel.fromDeviceModel(str) : null;
        if (fromDeviceModel == null) {
            fromDeviceModel = IoTOnboardingDeviceModel.P400M;
        }
        list.addAll(fromDeviceModel.getGuideImagesResList());
        list2.addAll(fromDeviceModel.getGuideTipsResList());
    }

    private void v1() {
        Bundle arguments;
        if (getArguments() != null && (arguments = getArguments()) != null) {
            this.f41433j = arguments.getString("device_type");
        }
    }

    private void w1() {
        ((s0) this.f28066b).f53213e.f22378b.setTitle(c.i.mp_iot_smart_iot_placement_guide);
        ((s0) this.f28066b).f53213e.f22378b.setNavigationOnClickListener(new c(this));
        ((s0) this.f28066b).f53210b.setOnClickListener(new d(this));
        ((s0) this.f28066b).f53210b.setVisibility(0);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        t1(arrayList, arrayList2, this.f41433j);
        e eVar = new e(this, arrayList);
        ((s0) this.f28066b).f53212d.setAdapter(new b(arrayList, arrayList2));
        T t10 = this.f28066b;
        ((s0) t10).f53211c.setViewPager(((s0) t10).f53212d);
        ((s0) this.f28066b).f53212d.registerOnPageChangeCallback(new a(eVar));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x1(View view) {
        if (this.f41434k == null) {
            this.f41434k = new sb.c();
        }
        if (!this.f41434k.b(d.b("com/tplink/apps/feature/smart/onboarding/view/step/placementguide/SmartPlacementGuidePlugFragment", "lambda$initView$0", new Object[]{view}))) {
            m();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y1(View view) {
        if (this.f41434k == null) {
            this.f41434k = new sb.c();
        }
        if (!this.f41434k.b(d.b("com/tplink/apps/feature/smart/onboarding/view/step/placementguide/SmartPlacementGuidePlugFragment", "lambda$initView$1", new Object[]{view}))) {
            m();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z1(List list) {
        ((s0) this.f28066b).f53212d.setCurrentItem(((s0) this.f28066b).f53212d.getCurrentItem() == list.size() + -1 ? 0 : ((s0) this.f28066b).f53212d.getCurrentItem() + 1);
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
    }

    public boolean m() {
        if (getActivity() == null) {
            return super.m();
        }
        getActivity().finish();
        return true;
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: u1 */
    public s0 q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f28066b = s0.c(getLayoutInflater());
        v1();
        w1();
        return (s0) this.f28066b;
    }
}
