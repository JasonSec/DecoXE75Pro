package com.tplink.apps.feature.smart.onboarding.view.step;

import android.content.Context;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.w0;
import com.tplink.apps.architecture.BaseMvvmFragment;
import com.tplink.apps.design.view.flow.content.b;
import com.tplink.apps.design.view.flow.template.e;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingCriteria;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingDeviceModel;
import com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep;
import com.tplink.apps.feature.smart.onboarding.viewmodel.IoTOnboardingFlowBaseViewModel;
import t1.c;

public abstract class IoTBaseFragment<T extends c, V extends IoTOnboardingFlowBaseViewModel> extends BaseMvvmFragment<T> {

    /* renamed from: j  reason: collision with root package name */
    protected V f41092j;

    /* renamed from: k  reason: collision with root package name */
    protected IoTOnboardingDeviceModel f41093k;

    /* renamed from: l  reason: collision with root package name */
    protected com.tplink.apps.design.view.flow.c<IoTOnboardingCriteria, OnboardingStep> f41094l;

    /* renamed from: m  reason: collision with root package name */
    protected e<IoTOnboardingCriteria, OnboardingStep> f41095m;

    private void o1() {
        this.f41094l = b.d(getArguments(), IoTOnboardingCriteria.class, OnboardingStep.class);
    }

    private void s1() {
        w0 w0Var;
        com.tplink.apps.design.view.flow.c<IoTOnboardingCriteria, OnboardingStep> cVar = this.f41094l;
        if (cVar != null) {
            this.f41093k = cVar.b().getDeviceModel();
        }
        if (p1() != null) {
            if (t1()) {
                w0Var = new w0(getActivity() == null ? this : getActivity());
            } else {
                w0Var = new w0(this);
            }
            this.f41092j = (IoTOnboardingFlowBaseViewModel) w0Var.a(p1());
            com.tplink.apps.design.view.flow.c<IoTOnboardingCriteria, OnboardingStep> cVar2 = this.f41094l;
            if (cVar2 != null) {
                this.f41092j.j(cVar2.b());
            }
        }
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        u1();
        s1();
        v1();
        q1();
        r1();
    }

    public boolean m() {
        e<IoTOnboardingCriteria, OnboardingStep> eVar = this.f41095m;
        if (eVar == null) {
            return super.m();
        }
        eVar.s();
        return true;
    }

    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        if (context instanceof e) {
            this.f41095m = (e) context;
        }
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setHasOptionsMenu(true);
    }

    public void onCreateOptionsMenu(@NonNull Menu menu, @NonNull MenuInflater menuInflater) {
        menu.clear();
        super.onCreateOptionsMenu(menu, menuInflater);
    }

    /* access modifiers changed from: protected */
    public abstract Class<V> p1();

    /* access modifiers changed from: protected */
    public abstract void q1();

    /* access modifiers changed from: protected */
    public abstract void r1();

    /* access modifiers changed from: protected */
    public boolean t1() {
        return true;
    }

    /* access modifiers changed from: protected */
    public void u1() {
        o1();
    }

    /* access modifiers changed from: protected */
    public abstract void v1();
}
