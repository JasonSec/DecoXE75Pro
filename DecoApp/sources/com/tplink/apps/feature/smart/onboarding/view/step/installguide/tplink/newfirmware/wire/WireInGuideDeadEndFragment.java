package com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.architecture.BaseMvvmFragment;
import com.tplink.apps.design.view.flow.content.b;
import com.tplink.apps.design.view.flow.template.e;
import com.tplink.apps.design.view.flow.template.g;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingCriteria;
import com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep;
import com.tplink.apps.feature.smart.onboarding.view.template.IoTPageViewModel;
import sb.c;
import sb.d;
import y8.h0;

public class WireInGuideDeadEndFragment extends BaseMvvmFragment<h0> implements g {

    /* renamed from: j  reason: collision with root package name */
    private e<IoTOnboardingCriteria, OnboardingStep> f41343j;

    /* renamed from: k  reason: collision with root package name */
    private IoTPageViewModel f41344k;

    /* renamed from: l  reason: collision with root package name */
    private c f41345l;

    private void r1() {
        this.f41344k = (IoTPageViewModel) b.b(getArguments(), "EXTRA_PAGE_VIEW_MODEL", IoTPageViewModel.class);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s1(View view) {
        if (this.f41345l == null) {
            this.f41345l = new c();
        }
        if (!this.f41345l.b(d.b("com/tplink/apps/feature/smart/onboarding/view/step/installguide/tplink/newfirmware/wire/WireInGuideDeadEndFragment", "lambda$subscribeViewModel$0", new Object[]{view}))) {
            this.f41343j.s();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t1(View view) {
        if (this.f41345l == null) {
            this.f41345l = new c();
        }
        if (!this.f41345l.b(d.b("com/tplink/apps/feature/smart/onboarding/view/step/installguide/tplink/newfirmware/wire/WireInGuideDeadEndFragment", "lambda$subscribeViewModel$1", new Object[]{view}))) {
            this.f41343j.e();
        }
    }

    public static WireInGuideDeadEndFragment u1(IoTPageViewModel ioTPageViewModel) {
        Bundle bundle = new Bundle();
        b.e(bundle, "EXTRA_PAGE_VIEW_MODEL", ioTPageViewModel);
        WireInGuideDeadEndFragment wireInGuideDeadEndFragment = new WireInGuideDeadEndFragment();
        wireInGuideDeadEndFragment.setArguments(bundle);
        return wireInGuideDeadEndFragment;
    }

    public void F(e eVar) {
        this.f41343j = eVar;
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        if (this.f41344k != null) {
            com.tplink.apps.feature.smart.onboarding.view.template.e eVar = new com.tplink.apps.feature.smart.onboarding.view.template.e(((h0) this.f28066b).getRoot());
            IoTPageViewModel I = new IoTPageViewModel.b(this.f41344k).U(1).b0(new a(this)).h0(new b(this)).I();
            this.f41344k = I;
            eVar.c(I);
        }
    }

    public boolean m() {
        this.f41343j.e();
        return true;
    }

    /* access modifiers changed from: protected */
    /* renamed from: q1 */
    public h0 q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        r1();
        return h0.d(layoutInflater, viewGroup, false);
    }
}
