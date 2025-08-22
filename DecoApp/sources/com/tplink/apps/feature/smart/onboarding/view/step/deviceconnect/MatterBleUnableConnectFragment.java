package com.tplink.apps.feature.smart.onboarding.view.step.deviceconnect;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tplink.apps.design.view.flow.content.b;
import com.tplink.apps.design.view.flow.template.e;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingCriteria;
import com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep;
import com.tplink.apps.feature.smart.onboarding.view.step.IoTBaseFragment;
import com.tplink.apps.feature.smart.onboarding.viewmodel.matter.IoTMatterBleConnectViewModel;
import com.tplink.design.util.accessibility.g;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;
import y8.p0;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u0000 \u00152\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0016B\u0007¢\u0006\u0004\b\u0013\u0010\u0014J$\u0010\n\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0014J\u000e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u000bH\u0014J\b\u0010\u000e\u001a\u00020\rH\u0014J\b\u0010\u000f\u001a\u00020\rH\u0014J\b\u0010\u0010\u001a\u00020\rH\u0014J\n\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0014¨\u0006\u0017"}, d2 = {"Lcom/tplink/apps/feature/smart/onboarding/view/step/deviceconnect/MatterBleUnableConnectFragment;", "Lcom/tplink/apps/feature/smart/onboarding/view/step/IoTBaseFragment;", "Ly8/p0;", "Lcom/tplink/apps/feature/smart/onboarding/viewmodel/matter/IoTMatterBleConnectViewModel;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "z1", "Ljava/lang/Class;", "p1", "Lkotlin/d1;", "v1", "q1", "r1", "", "L0", "<init>", "()V", "n", "a", "onboarding_release"}, k = 1, mv = {1, 7, 1})
public final class MatterBleUnableConnectFragment extends IoTBaseFragment<p0, IoTMatterBleConnectViewModel> {
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    public static final a f41134n = new a((u) null);

    /* renamed from: o  reason: collision with root package name */
    private static c f41135o;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u001e\u0010\u0007\u001a\u00020\u00062\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002H\u0007¨\u0006\n"}, d2 = {"Lcom/tplink/apps/feature/smart/onboarding/view/step/deviceconnect/MatterBleUnableConnectFragment$a;", "", "Lcom/tplink/apps/design/view/flow/c;", "Lcom/tplink/apps/feature/smart/onboarding/bean/IoTOnboardingCriteria;", "Lcom/tplink/apps/feature/smart/onboarding/view/flow/base/OnboardingStep;", "onboardingContext", "Lcom/tplink/apps/feature/smart/onboarding/view/step/deviceconnect/MatterBleUnableConnectFragment;", "a", "<init>", "()V", "onboarding_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @JvmStatic
        @NotNull
        public final MatterBleUnableConnectFragment a(@Nullable com.tplink.apps.design.view.flow.c<IoTOnboardingCriteria, OnboardingStep> cVar) {
            Bundle bundle = new Bundle();
            b.g(bundle, cVar);
            MatterBleUnableConnectFragment matterBleUnableConnectFragment = new MatterBleUnableConnectFragment();
            matterBleUnableConnectFragment.setArguments(bundle);
            return matterBleUnableConnectFragment;
        }
    }

    /* access modifiers changed from: private */
    public static final void A1(MatterBleUnableConnectFragment matterBleUnableConnectFragment, View view) {
        if (f41135o == null) {
            f41135o = new c();
        }
        if (!f41135o.b(d.b("com/tplink/apps/feature/smart/onboarding/view/step/deviceconnect/MatterBleUnableConnectFragment", "initView$lambda$0", new Object[]{view}))) {
            f0.p(matterBleUnableConnectFragment, "this$0");
            matterBleUnableConnectFragment.m();
        }
    }

    /* access modifiers changed from: private */
    public static final void B1(MatterBleUnableConnectFragment matterBleUnableConnectFragment, View view) {
        if (f41135o == null) {
            f41135o = new c();
        }
        if (!f41135o.b(d.b("com/tplink/apps/feature/smart/onboarding/view/step/deviceconnect/MatterBleUnableConnectFragment", "initView$lambda$1", new Object[]{view}))) {
            f0.p(matterBleUnableConnectFragment, "this$0");
            e<IoTOnboardingCriteria, OnboardingStep> eVar = matterBleUnableConnectFragment.f41095m;
            if (eVar != null) {
                eVar.e();
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void C1(MatterBleUnableConnectFragment matterBleUnableConnectFragment, View view) {
        if (f41135o == null) {
            f41135o = new c();
        }
        if (!f41135o.b(d.b("com/tplink/apps/feature/smart/onboarding/view/step/deviceconnect/MatterBleUnableConnectFragment", "initView$lambda$2", new Object[]{view}))) {
            f0.p(matterBleUnableConnectFragment, "this$0");
            matterBleUnableConnectFragment.V0("tplink://modular.platform/feature/account/feedback", (Bundle) null, (Integer) null);
        }
    }

    @JvmStatic
    @NotNull
    public static final MatterBleUnableConnectFragment D1(@Nullable com.tplink.apps.design.view.flow.c<IoTOnboardingCriteria, OnboardingStep> cVar) {
        return f41134n.a(cVar);
    }

    /* access modifiers changed from: protected */
    @Nullable
    public String L0() {
        return "MatterOnBoardingPairDeviceFailed";
    }

    /* access modifiers changed from: protected */
    @NotNull
    public Class<IoTMatterBleConnectViewModel> p1() {
        return IoTMatterBleConnectViewModel.class;
    }

    /* access modifiers changed from: protected */
    public void q1() {
    }

    /* access modifiers changed from: protected */
    public void r1() {
        TextView textView = ((p0) N0()).f53138d;
        f0.o(textView, "viewBinding.innerTitleTextView");
        g.g(textView).m(true);
        ((p0) N0()).f53139e.setNavigationOnClickListener(new f0(this));
        ((p0) N0()).f53144j.setOnClickListener(new g0(this));
        ((p0) N0()).f53140f.setOnClickListener(new h0(this));
    }

    /* access modifiers changed from: protected */
    public void v1() {
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: z1 */
    public p0 q0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        p0 d10 = p0.d(layoutInflater, viewGroup, false);
        f0.o(d10, "inflate(inflater, container, false)");
        return d10;
    }
}
