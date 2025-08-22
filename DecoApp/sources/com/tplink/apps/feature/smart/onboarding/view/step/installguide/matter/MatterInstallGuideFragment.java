package com.tplink.apps.feature.smart.onboarding.view.step.installguide.matter;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tplink.apps.design.view.flow.content.b;
import com.tplink.apps.design.view.flow.template.e;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingCriteria;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep;
import com.tplink.apps.feature.smart.onboarding.view.step.IoTBaseFragment;
import com.tplink.apps.feature.smart.onboarding.view.step.special.MatterPayloadContainerFragment;
import com.tplink.apps.feature.smart.onboarding.viewmodel.matter.MatterPayloadViewModel;
import com.tplink.design.util.accessibility.g;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;
import y8.i0;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00152\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0016B\u0007¢\u0006\u0004\b\u0013\u0010\u0014J$\u0010\n\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0014J\u000e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u000bH\u0014J\b\u0010\u000e\u001a\u00020\rH\u0016J\b\u0010\u0010\u001a\u00020\u000fH\u0014J\b\u0010\u0011\u001a\u00020\u000fH\u0014J\b\u0010\u0012\u001a\u00020\u000fH\u0014¨\u0006\u0017"}, d2 = {"Lcom/tplink/apps/feature/smart/onboarding/view/step/installguide/matter/MatterInstallGuideFragment;", "Lcom/tplink/apps/feature/smart/onboarding/view/step/IoTBaseFragment;", "Ly8/i0;", "Lcom/tplink/apps/feature/smart/onboarding/viewmodel/matter/MatterPayloadViewModel;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "z1", "Ljava/lang/Class;", "p1", "", "m", "Lkotlin/d1;", "r1", "v1", "q1", "<init>", "()V", "n", "a", "onboarding_release"}, k = 1, mv = {1, 7, 1})
public final class MatterInstallGuideFragment extends IoTBaseFragment<i0, MatterPayloadViewModel> {
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    public static final a f41287n = new a((u) null);

    /* renamed from: o  reason: collision with root package name */
    private static c f41288o;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u001e\u0010\u0007\u001a\u00020\u00062\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002H\u0007¨\u0006\n"}, d2 = {"Lcom/tplink/apps/feature/smart/onboarding/view/step/installguide/matter/MatterInstallGuideFragment$a;", "", "Lcom/tplink/apps/design/view/flow/c;", "Lcom/tplink/apps/feature/smart/onboarding/bean/IoTOnboardingCriteria;", "Lcom/tplink/apps/feature/smart/onboarding/view/flow/base/OnboardingStep;", "onboardingContext", "Lcom/tplink/apps/feature/smart/onboarding/view/step/installguide/matter/MatterInstallGuideFragment;", "a", "<init>", "()V", "onboarding_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @JvmStatic
        @NotNull
        public final MatterInstallGuideFragment a(@Nullable com.tplink.apps.design.view.flow.c<IoTOnboardingCriteria, OnboardingStep> cVar) {
            Bundle bundle = new Bundle();
            b.g(bundle, cVar);
            MatterInstallGuideFragment matterInstallGuideFragment = new MatterInstallGuideFragment();
            matterInstallGuideFragment.setArguments(bundle);
            return matterInstallGuideFragment;
        }
    }

    /* access modifiers changed from: private */
    public static final void A1(MatterInstallGuideFragment matterInstallGuideFragment, View view) {
        if (f41288o == null) {
            f41288o = new c();
        }
        if (!f41288o.b(d.b("com/tplink/apps/feature/smart/onboarding/view/step/installguide/matter/MatterInstallGuideFragment", "initView$lambda$3$lambda$0", new Object[]{view}))) {
            f0.p(matterInstallGuideFragment, "this$0");
            matterInstallGuideFragment.m();
        }
    }

    /* access modifiers changed from: private */
    public static final void B1(MatterInstallGuideFragment matterInstallGuideFragment, View view) {
        if (f41288o == null) {
            f41288o = new c();
        }
        if (!f41288o.b(d.b("com/tplink/apps/feature/smart/onboarding/view/step/installguide/matter/MatterInstallGuideFragment", "initView$lambda$3$lambda$1", new Object[]{view}))) {
            f0.p(matterInstallGuideFragment, "this$0");
            matterInstallGuideFragment.f41094l.b().getMatterOnboardingBean().h(MatterPayloadContainerFragment.f41584o);
            e<IoTOnboardingCriteria, OnboardingStep> eVar = matterInstallGuideFragment.f41095m;
            if (eVar != null) {
                eVar.V(matterInstallGuideFragment.f41094l);
            }
            e<IoTOnboardingCriteria, OnboardingStep> eVar2 = matterInstallGuideFragment.f41095m;
            if (eVar2 != null) {
                eVar2.l();
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void C1(MatterInstallGuideFragment matterInstallGuideFragment, View view) {
        if (f41288o == null) {
            f41288o = new c();
        }
        if (!f41288o.b(d.b("com/tplink/apps/feature/smart/onboarding/view/step/installguide/matter/MatterInstallGuideFragment", "initView$lambda$3$lambda$2", new Object[]{view}))) {
            f0.p(matterInstallGuideFragment, "this$0");
            matterInstallGuideFragment.f41094l.b().getMatterOnboardingBean().h(MatterPayloadContainerFragment.f41585p);
            e<IoTOnboardingCriteria, OnboardingStep> eVar = matterInstallGuideFragment.f41095m;
            if (eVar != null) {
                eVar.V(matterInstallGuideFragment.f41094l);
            }
            e<IoTOnboardingCriteria, OnboardingStep> eVar2 = matterInstallGuideFragment.f41095m;
            if (eVar2 != null) {
                eVar2.l();
            }
        }
    }

    @JvmStatic
    @NotNull
    public static final MatterInstallGuideFragment D1(@Nullable com.tplink.apps.design.view.flow.c<IoTOnboardingCriteria, OnboardingStep> cVar) {
        return f41287n.a(cVar);
    }

    public boolean m() {
        e<IoTOnboardingCriteria, OnboardingStep> eVar = this.f41095m;
        if (eVar == null) {
            return true;
        }
        eVar.t();
        return true;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public Class<MatterPayloadViewModel> p1() {
        return MatterPayloadViewModel.class;
    }

    /* access modifiers changed from: protected */
    public void q1() {
    }

    /* access modifiers changed from: protected */
    public void r1() {
        i0 i0Var = (i0) N0();
        i0Var.f52963j.setOnClickListener(new a(this));
        TextView textView = i0Var.f52970q;
        f0.o(textView, "titleTextView");
        g.g(textView).m(true);
        i0Var.f52970q.setText(c.i.mp_iot_matter_pair_device);
        i0Var.f52959f.setText(getString(c.i.mp_iot_matter_guide_tips));
        i0Var.f52961h.setVisibility(0);
        i0Var.f52961h.setText(getString(c.i.mp_iot_matter_guide_tips_two));
        i0Var.f52967n.setVisibility(0);
        i0Var.f52967n.setText(getString(c.i.mp_iot_matter_guide_tips_three));
        i0Var.f52958e.setLayoutResource(c.f.mp_iot_viewstub_matter_guide_content);
        i0Var.f52958e.inflate();
        i0Var.f52964k.setText(c.i.mp_iot_kid_shield_create_profile_scan_title);
        i0Var.f52964k.setOnClickListener(new b(this));
        i0Var.f52962i.setText(c.i.mp_iot_matter_enter_numeric_code);
        i0Var.f52962i.setOnClickListener(new c(this));
        i0Var.f52966m.setVisibility(8);
        i0Var.f52965l.setVisibility(8);
    }

    /* access modifiers changed from: protected */
    public void v1() {
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: z1 */
    public i0 q0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        i0 d10 = i0.d(layoutInflater, viewGroup, false);
        f0.o(d10, "inflate(inflater, container, false)");
        return d10;
    }
}
