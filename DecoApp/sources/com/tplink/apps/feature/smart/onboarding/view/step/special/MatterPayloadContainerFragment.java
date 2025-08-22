package com.tplink.apps.feature.smart.onboarding.view.step.special;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.tplink.apps.design.view.flow.c;
import com.tplink.apps.design.view.flow.template.e;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingCriteria;
import com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep;
import com.tplink.apps.feature.smart.onboarding.view.step.IoTBaseFragment;
import com.tplink.apps.feature.smart.onboarding.viewmodel.matter.MatterPayloadViewModel;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import y8.b;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u00142\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0015B\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\b\u0010\u0005\u001a\u00020\u0004H\u0002J$\u0010\f\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014J\u000e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\rH\u0014J\b\u0010\u000f\u001a\u00020\u0004H\u0014J\b\u0010\u0010\u001a\u00020\u0004H\u0014J\b\u0010\u0011\u001a\u00020\u0004H\u0014¨\u0006\u0016"}, d2 = {"Lcom/tplink/apps/feature/smart/onboarding/view/step/special/MatterPayloadContainerFragment;", "Lcom/tplink/apps/feature/smart/onboarding/view/step/IoTBaseFragment;", "Ly8/b;", "Lcom/tplink/apps/feature/smart/onboarding/viewmodel/matter/MatterPayloadViewModel;", "Lkotlin/d1;", "y1", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "w1", "Ljava/lang/Class;", "p1", "v1", "q1", "r1", "<init>", "()V", "n", "a", "onboarding_release"}, k = 1, mv = {1, 7, 1})
public final class MatterPayloadContainerFragment extends IoTBaseFragment<b, MatterPayloadViewModel> {
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    public static final a f41583n = new a((u) null);
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    public static final String f41584o = "scan_payload";
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    public static final String f41585p = "input_payload";

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ\u001e\u0010\u0007\u001a\u00020\u00062\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002H\u0007R\u0014\u0010\t\u001a\u00020\b8\u0006XT¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\b8\u0006XT¢\u0006\u0006\n\u0004\b\u000b\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/tplink/apps/feature/smart/onboarding/view/step/special/MatterPayloadContainerFragment$a;", "", "Lcom/tplink/apps/design/view/flow/c;", "Lcom/tplink/apps/feature/smart/onboarding/bean/IoTOnboardingCriteria;", "Lcom/tplink/apps/feature/smart/onboarding/view/flow/base/OnboardingStep;", "onboardingContext", "Lcom/tplink/apps/feature/smart/onboarding/view/step/special/MatterPayloadContainerFragment;", "a", "", "ACTION_INPUT_PAYLOAD", "Ljava/lang/String;", "ACTION_SCAN_PAYLOAD", "<init>", "()V", "onboarding_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @JvmStatic
        @NotNull
        public final MatterPayloadContainerFragment a(@Nullable c<IoTOnboardingCriteria, OnboardingStep> cVar) {
            Bundle bundle = new Bundle();
            com.tplink.apps.design.view.flow.content.b.g(bundle, cVar);
            MatterPayloadContainerFragment matterPayloadContainerFragment = new MatterPayloadContainerFragment();
            matterPayloadContainerFragment.setArguments(bundle);
            return matterPayloadContainerFragment;
        }
    }

    @JvmStatic
    @NotNull
    public static final MatterPayloadContainerFragment x1(@Nullable c<IoTOnboardingCriteria, OnboardingStep> cVar) {
        return f41583n.a(cVar);
    }

    private final void y1() {
        MatterPayloadScanFragment a10 = MatterPayloadScanFragment.f41592y.a(this.f41094l);
        e<IoTOnboardingCriteria, OnboardingStep> eVar = this.f41095m;
        if (eVar != null) {
            eVar.g(a10, MatterPayloadScanFragment.class.getSimpleName());
        }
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
        String d10 = this.f41094l.b().getMatterOnboardingBean().d();
        if (!f0.g(d10, f41584o) && f0.g(d10, f41585p)) {
            MatterPayloadInputFragment a10 = MatterPayloadInputFragment.f41586n.a(this.f41094l);
            e<IoTOnboardingCriteria, OnboardingStep> eVar = this.f41095m;
            if (eVar != null) {
                eVar.g(a10, MatterPayloadInputFragment.class.getSimpleName());
                return;
            }
            return;
        }
        y1();
    }

    /* access modifiers changed from: protected */
    public void v1() {
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: w1 */
    public b q0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        b d10 = b.d(layoutInflater, viewGroup, false);
        f0.o(d10, "inflate(inflater, container, false)");
        return d10;
    }
}
