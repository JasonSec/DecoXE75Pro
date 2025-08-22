package com.tplink.apps.feature.smart.onboarding.view.step.discovery.matter;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tplink.apps.design.c;
import com.tplink.apps.design.view.flow.c;
import com.tplink.apps.design.view.flow.content.b;
import com.tplink.apps.design.view.flow.template.e;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingCriteria;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep;
import com.tplink.apps.feature.smart.onboarding.view.step.IoTBaseFragment;
import com.tplink.apps.feature.smart.onboarding.viewmodel.matter.IoTMatterDeviceAddViewModel;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.text.TPTextViewDrawable;
import com.tplink.design.util.accessibility.g;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;
import y8.m0;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0012\u0018\u0000 02\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u00011B\u0007¢\u0006\u0004\b.\u0010/J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\b\u001a\u00020\u0006H\u0002J\b\u0010\t\u001a\u00020\u0006H\u0002J\b\u0010\n\u001a\u00020\u0006H\u0002J\b\u0010\u000b\u001a\u00020\u0006H\u0002J\b\u0010\f\u001a\u00020\u0006H\u0002J\b\u0010\r\u001a\u00020\u0006H\u0002J\b\u0010\u000e\u001a\u00020\u0006H\u0002J\b\u0010\u000f\u001a\u00020\u0006H\u0002J\b\u0010\u0010\u001a\u00020\u0006H\u0002J\b\u0010\u0011\u001a\u00020\u0006H\u0002J$\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0014J\u000e\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00030\u0019H\u0014J\b\u0010\u001b\u001a\u00020\u0006H\u0014J\b\u0010\u001c\u001a\u00020\u0006H\u0014J\u000e\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u001dJ\u0016\u0010#\u001a\u00020\u00062\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020 J\b\u0010$\u001a\u00020\u0006H\u0014J\n\u0010%\u001a\u0004\u0018\u00010 H\u0014R\u0016\u0010(\u001a\u00020\u001d8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010+\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0018\u0010-\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b,\u0010*¨\u00062"}, d2 = {"Lcom/tplink/apps/feature/smart/onboarding/view/step/discovery/matter/MatterDeviceAddFailFragment;", "Lcom/tplink/apps/feature/smart/onboarding/view/step/IoTBaseFragment;", "Ly8/m0;", "Lcom/tplink/apps/feature/smart/onboarding/viewmodel/matter/IoTMatterDeviceAddViewModel;", "", "visibility", "Lkotlin/d1;", "l2", "R1", "e2", "b2", "Y1", "O1", "V1", "N1", "L1", "m2", "M1", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "K1", "Ljava/lang/Class;", "p1", "v1", "q1", "", "error", "j2", "", "productName", "vendorName", "k2", "r1", "L0", "n", "I", "mError", "o", "Ljava/lang/String;", "mProductName", "p", "mVendorName", "<init>", "()V", "q", "a", "onboarding_release"}, k = 1, mv = {1, 7, 1})
public final class MatterDeviceAddFailFragment extends IoTBaseFragment<m0, IoTMatterDeviceAddViewModel> {
    @NotNull

    /* renamed from: q  reason: collision with root package name */
    public static final a f41193q = new a((u) null);

    /* renamed from: r  reason: collision with root package name */
    private static c f41194r;

    /* renamed from: n  reason: collision with root package name */
    private int f41195n = -1;
    @Nullable

    /* renamed from: o  reason: collision with root package name */
    private String f41196o;
    @Nullable

    /* renamed from: p  reason: collision with root package name */
    private String f41197p;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u001e\u0010\u0007\u001a\u00020\u00062\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002H\u0007¨\u0006\n"}, d2 = {"Lcom/tplink/apps/feature/smart/onboarding/view/step/discovery/matter/MatterDeviceAddFailFragment$a;", "", "Lcom/tplink/apps/design/view/flow/c;", "Lcom/tplink/apps/feature/smart/onboarding/bean/IoTOnboardingCriteria;", "Lcom/tplink/apps/feature/smart/onboarding/view/flow/base/OnboardingStep;", "onboardingContext", "Lcom/tplink/apps/feature/smart/onboarding/view/step/discovery/matter/MatterDeviceAddFailFragment;", "a", "<init>", "()V", "onboarding_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @JvmStatic
        @NotNull
        public final MatterDeviceAddFailFragment a(@Nullable com.tplink.apps.design.view.flow.c<IoTOnboardingCriteria, OnboardingStep> cVar) {
            Bundle bundle = new Bundle();
            b.g(bundle, cVar);
            MatterDeviceAddFailFragment matterDeviceAddFailFragment = new MatterDeviceAddFailFragment();
            matterDeviceAddFailFragment.setArguments(bundle);
            return matterDeviceAddFailFragment;
        }
    }

    private final void L1() {
        ((IoTMatterDeviceAddViewModel) this.f41092j).t();
        e<IoTOnboardingCriteria, OnboardingStep> eVar = this.f41095m;
        if (eVar != null) {
            eVar.e();
        }
    }

    private final void M1() {
        com.tplink.apps.design.view.flow.c<IoTOnboardingCriteria, OnboardingStep> c10 = new c.b(this.f41094l).d(OnboardingStep.MATTER_PAYLOAD).c();
        this.f41094l = c10;
        e<IoTOnboardingCriteria, OnboardingStep> eVar = this.f41095m;
        if (eVar != null) {
            eVar.V(c10);
        }
        e<IoTOnboardingCriteria, OnboardingStep> eVar2 = this.f41095m;
        if (eVar2 != null) {
            eVar2.l();
        }
        z0();
    }

    private final void N1() {
        V0("tplink://modular.platform/feature/account/feedback", (Bundle) null, (Integer) null);
    }

    private final void O1() {
        int i10;
        l2(false);
        m0 m0Var = (m0) N0();
        m0Var.f53062n.setVisibility(8);
        m0Var.f53055g.setText(getString(c.i.mp_iot_matter_uncertified_device));
        m0Var.f53051c.setText(getString(c.i.mp_iot_matter_uncertified_device_content));
        TPConstraintCardView tPConstraintCardView = m0Var.f53059k;
        if (TextUtils.isEmpty(this.f41196o) || TextUtils.isEmpty(this.f41197p)) {
            i10 = 8;
        } else {
            m0Var.f53052d.getContent().setText(this.f41196o);
            m0Var.f53063o.getContent().setText(this.f41197p);
            i10 = 0;
        }
        tPConstraintCardView.setVisibility(i10);
        m0Var.f53058j.setText(getString(c.i.mp_iot_matter_cancel_setup));
        m0Var.f53057i.setVisibility(0);
        m0Var.f53057i.setText(getString(c.k.common_continue_anyway));
        m0Var.f53061m.setVisibility(8);
        m0Var.f53058j.setOnClickListener(new l(this));
        m0Var.f53057i.setActionAsLink(false);
        m0Var.f53057i.setOnClickListener(new m(this));
    }

    /* access modifiers changed from: private */
    public static final void P1(MatterDeviceAddFailFragment matterDeviceAddFailFragment, View view) {
        if (f41194r == null) {
            f41194r = new sb.c();
        }
        if (!f41194r.b(d.b("com/tplink/apps/feature/smart/onboarding/view/step/discovery/matter/MatterDeviceAddFailFragment", "initForDACError$lambda$16$lambda$14", new Object[]{view}))) {
            f0.p(matterDeviceAddFailFragment, "this$0");
            e<IoTOnboardingCriteria, OnboardingStep> eVar = matterDeviceAddFailFragment.f41095m;
            if (eVar != null) {
                eVar.s();
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void Q1(MatterDeviceAddFailFragment matterDeviceAddFailFragment, View view) {
        if (f41194r == null) {
            f41194r = new sb.c();
        }
        if (!f41194r.b(d.b("com/tplink/apps/feature/smart/onboarding/view/step/discovery/matter/MatterDeviceAddFailFragment", "initForDACError$lambda$16$lambda$15", new Object[]{view}))) {
            f0.p(matterDeviceAddFailFragment, "this$0");
            matterDeviceAddFailFragment.L1();
        }
    }

    private final void R1() {
        l2(false);
        m0 m0Var = (m0) N0();
        m0Var.f53055g.setText(getString(c.i.mp_iot_matter_device_already_added));
        int i10 = 8;
        m0Var.f53062n.setVisibility(8);
        m0Var.f53051c.setText(getString(c.i.mp_iot_matter_device_already_added_content_delete));
        TPConstraintCardView tPConstraintCardView = m0Var.f53059k;
        if (!TextUtils.isEmpty(this.f41196o) && !TextUtils.isEmpty(this.f41197p)) {
            m0Var.f53052d.getContent().setText(this.f41196o);
            m0Var.f53063o.getContent().setText(this.f41197p);
            i10 = 0;
        }
        tPConstraintCardView.setVisibility(i10);
        m0Var.f53058j.setText(getString(c.i.mp_iot_matter_delete_and_setup));
        m0Var.f53057i.setVisibility(0);
        m0Var.f53057i.setText(getString(c.k.quicksetup_common_contact_us_problem));
        m0Var.f53061m.setVisibility(0);
        m0Var.f53061m.setText(getString(c.i.mp_iot_matter_cancel_setup));
        m0Var.f53058j.setOnClickListener(new i(this));
        m0Var.f53061m.setOnClickListener(new j(this));
        m0Var.f53057i.setActionAsLink(true);
        m0Var.f53057i.setOnClickListener(new k(this));
    }

    /* access modifiers changed from: private */
    public static final void S1(MatterDeviceAddFailFragment matterDeviceAddFailFragment, View view) {
        if (f41194r == null) {
            f41194r = new sb.c();
        }
        if (!f41194r.b(d.b("com/tplink/apps/feature/smart/onboarding/view/step/discovery/matter/MatterDeviceAddFailFragment", "initForDuplicateDevice$lambda$4$lambda$1", new Object[]{view}))) {
            f0.p(matterDeviceAddFailFragment, "this$0");
            ((IoTMatterDeviceAddViewModel) matterDeviceAddFailFragment.f41092j).q();
            e<IoTOnboardingCriteria, OnboardingStep> eVar = matterDeviceAddFailFragment.f41095m;
            if (eVar != null) {
                eVar.e();
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void T1(MatterDeviceAddFailFragment matterDeviceAddFailFragment, View view) {
        if (f41194r == null) {
            f41194r = new sb.c();
        }
        if (!f41194r.b(d.b("com/tplink/apps/feature/smart/onboarding/view/step/discovery/matter/MatterDeviceAddFailFragment", "initForDuplicateDevice$lambda$4$lambda$2", new Object[]{view}))) {
            f0.p(matterDeviceAddFailFragment, "this$0");
            e<IoTOnboardingCriteria, OnboardingStep> eVar = matterDeviceAddFailFragment.f41095m;
            if (eVar != null) {
                eVar.s();
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void U1(MatterDeviceAddFailFragment matterDeviceAddFailFragment, View view) {
        if (f41194r == null) {
            f41194r = new sb.c();
        }
        if (!f41194r.b(d.b("com/tplink/apps/feature/smart/onboarding/view/step/discovery/matter/MatterDeviceAddFailFragment", "initForDuplicateDevice$lambda$4$lambda$3", new Object[]{view}))) {
            f0.p(matterDeviceAddFailFragment, "this$0");
            matterDeviceAddFailFragment.N1();
        }
    }

    private final void V1() {
        l2(true);
        m0 m0Var = (m0) N0();
        m0Var.f53055g.setText(getString(c.i.mp_iot_matter_fail_network));
        m0Var.f53062n.setVisibility(0);
        m0Var.f53053e.setText(getString(c.i.mp_iot_matter_fail_common_tips));
        m0Var.f53060l.setText(getString(c.i.mp_iot_matter_fail_common_tips_two));
        m0Var.f53059k.setVisibility(8);
        m0Var.f53058j.setText(getString(c.i.mp_iot_common_try_again));
        m0Var.f53057i.setVisibility(0);
        m0Var.f53057i.setText(getString(c.k.quicksetup_common_contact_us_problem));
        m0Var.f53061m.setVisibility(8);
        m0Var.f53058j.setOnClickListener(new n(this));
        m0Var.f53057i.setActionAsLink(false);
        m0Var.f53057i.setOnClickListener(new b(this));
    }

    /* access modifiers changed from: private */
    public static final void W1(MatterDeviceAddFailFragment matterDeviceAddFailFragment, View view) {
        if (f41194r == null) {
            f41194r = new sb.c();
        }
        if (!f41194r.b(d.b("com/tplink/apps/feature/smart/onboarding/view/step/discovery/matter/MatterDeviceAddFailFragment", "initForNetworkError$lambda$19$lambda$17", new Object[]{view}))) {
            f0.p(matterDeviceAddFailFragment, "this$0");
            matterDeviceAddFailFragment.m2();
        }
    }

    /* access modifiers changed from: private */
    public static final void X1(MatterDeviceAddFailFragment matterDeviceAddFailFragment, View view) {
        if (f41194r == null) {
            f41194r = new sb.c();
        }
        if (!f41194r.b(d.b("com/tplink/apps/feature/smart/onboarding/view/step/discovery/matter/MatterDeviceAddFailFragment", "initForNetworkError$lambda$19$lambda$18", new Object[]{view}))) {
            f0.p(matterDeviceAddFailFragment, "this$0");
            matterDeviceAddFailFragment.N1();
        }
    }

    private final void Y1() {
        ((IoTMatterDeviceAddViewModel) this.f41092j).y();
        l2(false);
        m0 m0Var = (m0) N0();
        m0Var.f53055g.setText(getString(c.i.mp_iot_matter_fail_set_up));
        m0Var.f53062n.setVisibility(8);
        m0Var.f53051c.setText(getString(c.i.mp_iot_matter_must_reset_device));
        m0Var.f53059k.setVisibility(8);
        m0Var.f53058j.setText(getString(c.i.mp_iot_common_try_again));
        m0Var.f53057i.setVisibility(0);
        m0Var.f53057i.setText(getString(c.k.quicksetup_common_contact_us_problem));
        m0Var.f53061m.setVisibility(8);
        m0Var.f53058j.setOnClickListener(new a(this));
        m0Var.f53057i.setActionAsLink(false);
        m0Var.f53057i.setOnClickListener(new f(this));
    }

    /* access modifiers changed from: private */
    public static final void Z1(MatterDeviceAddFailFragment matterDeviceAddFailFragment, View view) {
        if (f41194r == null) {
            f41194r = new sb.c();
        }
        if (!f41194r.b(d.b("com/tplink/apps/feature/smart/onboarding/view/step/discovery/matter/MatterDeviceAddFailFragment", "initForTheErrorNeedReset$lambda$13$lambda$11", new Object[]{view}))) {
            f0.p(matterDeviceAddFailFragment, "this$0");
            matterDeviceAddFailFragment.M1();
        }
    }

    /* access modifiers changed from: private */
    public static final void a2(MatterDeviceAddFailFragment matterDeviceAddFailFragment, View view) {
        if (f41194r == null) {
            f41194r = new sb.c();
        }
        if (!f41194r.b(d.b("com/tplink/apps/feature/smart/onboarding/view/step/discovery/matter/MatterDeviceAddFailFragment", "initForTheErrorNeedReset$lambda$13$lambda$12", new Object[]{view}))) {
            f0.p(matterDeviceAddFailFragment, "this$0");
            matterDeviceAddFailFragment.N1();
        }
    }

    private final void b2() {
        int i10;
        l2(false);
        m0 m0Var = (m0) N0();
        m0Var.f53055g.setText(getString(c.i.mp_iot_matter_device_not_support));
        m0Var.f53062n.setVisibility(8);
        m0Var.f53051c.setText(getString(c.i.mp_iot_matter_not_support_text));
        TPConstraintCardView tPConstraintCardView = m0Var.f53059k;
        if (TextUtils.isEmpty(this.f41196o) || TextUtils.isEmpty(this.f41197p)) {
            i10 = 8;
        } else {
            m0Var.f53052d.getContent().setText(this.f41196o);
            m0Var.f53063o.getContent().setText(this.f41197p);
            i10 = 0;
        }
        tPConstraintCardView.setVisibility(i10);
        m0Var.f53058j.setText(getString(c.i.mp_iot_matter_cancel_setup));
        m0Var.f53057i.setVisibility(0);
        m0Var.f53057i.setText(getString(c.k.quicksetup_common_contact_us_problem));
        m0Var.f53061m.setVisibility(8);
        m0Var.f53058j.setOnClickListener(new g(this));
        m0Var.f53057i.setActionAsLink(false);
        m0Var.f53057i.setOnClickListener(new h(this));
    }

    /* access modifiers changed from: private */
    public static final void c2(MatterDeviceAddFailFragment matterDeviceAddFailFragment, View view) {
        if (f41194r == null) {
            f41194r = new sb.c();
        }
        if (!f41194r.b(d.b("com/tplink/apps/feature/smart/onboarding/view/step/discovery/matter/MatterDeviceAddFailFragment", "initForUnsupportedDevice$lambda$10$lambda$8", new Object[]{view}))) {
            f0.p(matterDeviceAddFailFragment, "this$0");
            e<IoTOnboardingCriteria, OnboardingStep> eVar = matterDeviceAddFailFragment.f41095m;
            if (eVar != null) {
                eVar.s();
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void d2(MatterDeviceAddFailFragment matterDeviceAddFailFragment, View view) {
        if (f41194r == null) {
            f41194r = new sb.c();
        }
        if (!f41194r.b(d.b("com/tplink/apps/feature/smart/onboarding/view/step/discovery/matter/MatterDeviceAddFailFragment", "initForUnsupportedDevice$lambda$10$lambda$9", new Object[]{view}))) {
            f0.p(matterDeviceAddFailFragment, "this$0");
            matterDeviceAddFailFragment.N1();
        }
    }

    private final void e2() {
        int i10;
        l2(false);
        m0 m0Var = (m0) N0();
        m0Var.f53055g.setText(getString(c.i.mp_iot_matter_device_not_support_thread));
        m0Var.f53062n.setVisibility(8);
        m0Var.f53051c.setText(getString(c.i.mp_iot_matter_device_not_support_thread_tips));
        TPConstraintCardView tPConstraintCardView = m0Var.f53059k;
        if (TextUtils.isEmpty(this.f41196o) || TextUtils.isEmpty(this.f41197p)) {
            i10 = 8;
        } else {
            m0Var.f53052d.getContent().setText(this.f41196o);
            m0Var.f53063o.getContent().setText(this.f41197p);
            i10 = 0;
        }
        tPConstraintCardView.setVisibility(i10);
        m0Var.f53058j.setText(getString(c.i.mp_iot_matter_cancel_setup));
        m0Var.f53057i.setVisibility(0);
        m0Var.f53057i.setText(getString(c.k.quicksetup_common_contact_us_problem));
        m0Var.f53061m.setVisibility(8);
        m0Var.f53058j.setOnClickListener(new d(this));
        m0Var.f53057i.setActionAsLink(false);
        m0Var.f53057i.setOnClickListener(new e(this));
    }

    /* access modifiers changed from: private */
    public static final void f2(MatterDeviceAddFailFragment matterDeviceAddFailFragment, View view) {
        if (f41194r == null) {
            f41194r = new sb.c();
        }
        if (!f41194r.b(d.b("com/tplink/apps/feature/smart/onboarding/view/step/discovery/matter/MatterDeviceAddFailFragment", "initForUnsupportedProtocol$lambda$7$lambda$5", new Object[]{view}))) {
            f0.p(matterDeviceAddFailFragment, "this$0");
            e<IoTOnboardingCriteria, OnboardingStep> eVar = matterDeviceAddFailFragment.f41095m;
            if (eVar != null) {
                eVar.s();
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void g2(MatterDeviceAddFailFragment matterDeviceAddFailFragment, View view) {
        if (f41194r == null) {
            f41194r = new sb.c();
        }
        if (!f41194r.b(d.b("com/tplink/apps/feature/smart/onboarding/view/step/discovery/matter/MatterDeviceAddFailFragment", "initForUnsupportedProtocol$lambda$7$lambda$6", new Object[]{view}))) {
            f0.p(matterDeviceAddFailFragment, "this$0");
            matterDeviceAddFailFragment.N1();
        }
    }

    /* access modifiers changed from: private */
    public static final void h2(MatterDeviceAddFailFragment matterDeviceAddFailFragment, View view) {
        if (f41194r == null) {
            f41194r = new sb.c();
        }
        if (!f41194r.b(d.b("com/tplink/apps/feature/smart/onboarding/view/step/discovery/matter/MatterDeviceAddFailFragment", "initView$lambda$0", new Object[]{view}))) {
            f0.p(matterDeviceAddFailFragment, "this$0");
            matterDeviceAddFailFragment.m();
        }
    }

    @JvmStatic
    @NotNull
    public static final MatterDeviceAddFailFragment i2(@Nullable com.tplink.apps.design.view.flow.c<IoTOnboardingCriteria, OnboardingStep> cVar) {
        return f41193q.a(cVar);
    }

    private final void l2(boolean z10) {
        int i10 = 8;
        ((m0) N0()).f53051c.setVisibility(z10 ? 8 : 0);
        ((m0) N0()).f53053e.setVisibility(z10 ? 0 : 8);
        TPTextViewDrawable tPTextViewDrawable = ((m0) N0()).f53060l;
        if (z10) {
            i10 = 0;
        }
        tPTextViewDrawable.setVisibility(i10);
    }

    private final void m2() {
        Context requireContext = requireContext();
        f0.o(requireContext, "requireContext()");
        ((IoTMatterDeviceAddViewModel) this.f41092j).z(requireContext);
        e<IoTOnboardingCriteria, OnboardingStep> eVar = this.f41095m;
        if (eVar != null) {
            eVar.e();
        }
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: K1 */
    public m0 q0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        m0 d10 = m0.d(layoutInflater, viewGroup, false);
        f0.o(d10, "inflate(inflater, container, false)");
        return d10;
    }

    /* access modifiers changed from: protected */
    @Nullable
    public String L0() {
        int i10 = this.f41195n;
        if (i10 == 1000) {
            return "MatterOnBoardingDACError";
        }
        if (i10 == 1015) {
            return "MatterOnBoardingUnsupportProtocol";
        }
        switch (i10) {
            case 1004:
            case 1005:
            case 1006:
            case 1007:
                return "MatterOnBoardingNeedReset";
            case 1008:
            case 1009:
                return "MatterOnBoardingDecoNeedComplete";
            case 1010:
                return "MatterOnBoardingUnsupportType";
            case 1011:
                return "MatterOnBoardingDuplicateDevice";
            case 1012:
            case 1013:
                return "MatterOnBoardingNetStatusError";
            default:
                return "MatterOnBoardingOtherError";
        }
    }

    public final void j2(int i10) {
        this.f41195n = i10;
    }

    public final void k2(@NotNull String str, @NotNull String str2) {
        f0.p(str, "productName");
        f0.p(str2, "vendorName");
        this.f41196o = str;
        this.f41197p = str2;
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
        TextView textView = ((m0) N0()).f53055g;
        f0.o(textView, "viewBinding.innerTitleTextView");
        g.g(textView).m(true);
        ((m0) N0()).f53056h.setNavigationOnClickListener(new c(this));
        int i10 = this.f41195n;
        if (i10 == 1000) {
            O1();
        } else if (i10 != 1015) {
            switch (i10) {
                case 1010:
                    b2();
                    return;
                case 1011:
                    R1();
                    return;
                case 1012:
                case 1013:
                    V1();
                    return;
                default:
                    Y1();
                    return;
            }
        } else {
            e2();
        }
    }

    /* access modifiers changed from: protected */
    public void v1() {
    }
}
