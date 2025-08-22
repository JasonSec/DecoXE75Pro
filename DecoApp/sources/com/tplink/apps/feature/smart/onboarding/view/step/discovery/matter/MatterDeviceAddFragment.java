package com.tplink.apps.feature.smart.onboarding.view.step.discovery.matter;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.tplink.apps.design.view.flow.c;
import com.tplink.apps.design.view.flow.content.b;
import com.tplink.apps.design.view.flow.template.e;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingCriteria;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep;
import com.tplink.apps.feature.smart.onboarding.view.step.IoTBaseFragment;
import com.tplink.apps.feature.smart.onboarding.viewmodel.matter.IoTMatterDeviceAddViewModel;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libpag.PAGFile;
import org.libpag.PAGImage;
import y8.l0;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u001c2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u001dB\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\b\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\b\u0010\t\u001a\u00020\u0004H\u0002J$\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0014J\u000e\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u0011H\u0014J\b\u0010\u0013\u001a\u00020\u0004H\u0014J\b\u0010\u0014\u001a\u00020\u0004H\u0014J\b\u0010\u0015\u001a\u00020\u0004H\u0014R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001e"}, d2 = {"Lcom/tplink/apps/feature/smart/onboarding/view/step/discovery/matter/MatterDeviceAddFragment;", "Lcom/tplink/apps/feature/smart/onboarding/view/step/IoTBaseFragment;", "Ly8/l0;", "Lcom/tplink/apps/feature/smart/onboarding/viewmodel/matter/IoTMatterDeviceAddViewModel;", "Lkotlin/d1;", "C1", "", "error", "F1", "G1", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "B1", "Ljava/lang/Class;", "p1", "v1", "q1", "r1", "Lcom/tplink/apps/feature/smart/onboarding/view/step/discovery/matter/MatterDeviceAddFailFragment;", "n", "Lcom/tplink/apps/feature/smart/onboarding/view/step/discovery/matter/MatterDeviceAddFailFragment;", "mFailFragment", "<init>", "()V", "o", "a", "onboarding_release"}, k = 1, mv = {1, 7, 1})
public final class MatterDeviceAddFragment extends IoTBaseFragment<l0, IoTMatterDeviceAddViewModel> {
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    public static final a f41198o = new a((u) null);
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    private static final String f41199p = "pag/iotonboarding/smart_iot_onboarding_communication.pag";
    /* access modifiers changed from: private */

    /* renamed from: q  reason: collision with root package name */
    public static final String f41200q = MatterDeviceAddFragment.class.getSimpleName();
    @Nullable

    /* renamed from: n  reason: collision with root package name */
    private MatterDeviceAddFailFragment f41201n;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001e\u0010\u0007\u001a\u00020\u00062\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002H\u0007R\u0014\u0010\t\u001a\u00020\b8\u0002XT¢\u0006\u0006\n\u0004\b\t\u0010\nR\u001c\u0010\f\u001a\n \u000b*\u0004\u0018\u00010\b0\b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\f\u0010\n¨\u0006\u000f"}, d2 = {"Lcom/tplink/apps/feature/smart/onboarding/view/step/discovery/matter/MatterDeviceAddFragment$a;", "", "Lcom/tplink/apps/design/view/flow/c;", "Lcom/tplink/apps/feature/smart/onboarding/bean/IoTOnboardingCriteria;", "Lcom/tplink/apps/feature/smart/onboarding/view/flow/base/OnboardingStep;", "onboardingContext", "Lcom/tplink/apps/feature/smart/onboarding/view/step/discovery/matter/MatterDeviceAddFragment;", "a", "", "PAG_FILE_COMMUNICATION", "Ljava/lang/String;", "kotlin.jvm.PlatformType", "TAG", "<init>", "()V", "onboarding_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @JvmStatic
        @NotNull
        public final MatterDeviceAddFragment a(@Nullable c<IoTOnboardingCriteria, OnboardingStep> cVar) {
            Bundle bundle = new Bundle();
            b.g(bundle, cVar);
            MatterDeviceAddFragment matterDeviceAddFragment = new MatterDeviceAddFragment();
            matterDeviceAddFragment.setArguments(bundle);
            return matterDeviceAddFragment;
        }
    }

    /* access modifiers changed from: private */
    public final void C1() {
        e<IoTOnboardingCriteria, OnboardingStep> eVar = this.f41095m;
        if (eVar != null) {
            td.a.l(f41200q, "completeResultLiveData: jump next page");
            eVar.V(this.f41094l);
            this.f41094l.b().getMatterOnboardingBean().g(((IoTMatterDeviceAddViewModel) this.f41092j).w());
            eVar.V(this.f41094l);
            eVar.l();
        }
    }

    @JvmStatic
    @NotNull
    public static final MatterDeviceAddFragment D1(@Nullable c<IoTOnboardingCriteria, OnboardingStep> cVar) {
        return f41198o.a(cVar);
    }

    /* access modifiers changed from: private */
    public static final void E1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final void F1(int i10) {
        if (this.f41201n == null) {
            this.f41201n = MatterDeviceAddFailFragment.f41193q.a(this.f41094l);
        }
        MatterDeviceAddFailFragment matterDeviceAddFailFragment = this.f41201n;
        if (matterDeviceAddFailFragment != null && !matterDeviceAddFailFragment.isVisible()) {
            matterDeviceAddFailFragment.j2(i10);
            matterDeviceAddFailFragment.k2(((IoTMatterDeviceAddViewModel) this.f41092j).v(), ((IoTMatterDeviceAddViewModel) this.f41092j).x());
            e<IoTOnboardingCriteria, OnboardingStep> eVar = this.f41095m;
            if (eVar != null) {
                eVar.g(this.f41201n, MatterDeviceAddFailFragment.class.getSimpleName());
            }
        }
    }

    private final void G1() {
        Context requireContext = requireContext();
        f0.o(requireContext, "requireContext()");
        ((IoTMatterDeviceAddViewModel) this.f41092j).z(requireContext);
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: B1 */
    public l0 q0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        l0 d10 = l0.d(layoutInflater, viewGroup, false);
        f0.o(d10, "inflate(inflater, container, false)");
        return d10;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public Class<IoTMatterDeviceAddViewModel> p1() {
        return IoTMatterDeviceAddViewModel.class;
    }

    /* access modifiers changed from: protected */
    public void q1() {
    }

    /* access modifiers changed from: protected */
    public void r1() {
        j1(((l0) N0()).f53031f);
        PAGFile Load = PAGFile.Load(getResources().getAssets(), f41199p);
        Context requireContext = requireContext();
        f0.o(requireContext, "requireContext()");
        Load.replaceImage(0, PAGImage.FromBitmap(z8.a.h(requireContext, this.f41093k.getDeviceImageRes())));
        ((l0) N0()).f53029d.setComposition(Load);
        ((l0) N0()).f53029d.setRepeatCount(0);
        ((l0) N0()).f53029d.play();
        ((l0) N0()).f53028c.setText(c.i.mp_iot_quicksetup_connect_to_deco_network);
        G1();
    }

    /* access modifiers changed from: protected */
    public void v1() {
        IoTOnboardingCriteria b10 = this.f41094l.b();
        f0.o(b10, "onboardingContext.flowData");
        ((IoTMatterDeviceAddViewModel) this.f41092j).C(b10);
        ((IoTMatterDeviceAddViewModel) this.f41092j).u().j(this, new o(new MatterDeviceAddFragment$setViewModel$1(this)));
    }
}
