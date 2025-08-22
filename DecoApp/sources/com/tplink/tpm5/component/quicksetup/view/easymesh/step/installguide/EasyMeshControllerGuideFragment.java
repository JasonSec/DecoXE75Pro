package com.tplink.tpm5.component.quicksetup.view.easymesh.step.installguide;

import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.onboarding.flow.b;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingBaseFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.easymesh.s0;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import gk.no;
import gk.q9;
import org.libpag.PAGFile;
import org.libpag.PAGImage;
import org.libpag.PAGView;
import sb.c;
import sb.d;

public class EasyMeshControllerGuideFragment extends MeshOnboardingBaseFragment<q9, s0> {

    /* renamed from: s  reason: collision with root package name */
    private static final String f78089s = "pag/onboarding/easymesh/easy_mesh_agent_guide.pag";

    /* renamed from: t  reason: collision with root package name */
    private static c f78090t;

    /* renamed from: r  reason: collision with root package name */
    private c f78091r;

    private void H1() {
        if (getContext() != null) {
            PAGView pAGView = new PAGView(getContext());
            pAGView.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
            ((q9) this.f28066b).f84691b.addView(pAGView);
            PAGFile R = ExtensionsKt.R(getContext(), f78089s);
            R.replaceImage(0, PAGImage.FromBitmap(BitmapFactory.decodeResource(getResources(), this.f77875o.u0())));
            pAGView.freeCache();
            pAGView.setComposition(R);
            pAGView.setRepeatCount(1);
            pAGView.play();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I1(View view) {
        if (this.f78091r == null) {
            this.f78091r = new c();
        }
        if (!this.f78091r.b(d.b("com/tplink/tpm5/component/quicksetup/view/easymesh/step/installguide/EasyMeshControllerGuideFragment", "lambda$initView$0", new Object[]{view}))) {
            N1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J1(View view) {
        com.tplink.tpm5.component.onboarding.template.d<MeshOnboardingCriteria> dVar;
        if (this.f78091r == null) {
            this.f78091r = new c();
        }
        if (!this.f78091r.b(d.b("com/tplink/tpm5/component/quicksetup/view/easymesh/step/installguide/EasyMeshControllerGuideFragment", "lambda$initView$1", new Object[]{view})) && (dVar = this.f77877q) != null) {
            dVar.l();
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void K1(TPModalBottomSheet tPModalBottomSheet, View view) {
        if (f78090t == null) {
            f78090t = new c();
        }
        if (!f78090t.b(d.b("com/tplink/tpm5/component/quicksetup/view/easymesh/step/installguide/EasyMeshControllerGuideFragment", "lambda$showEasyMeshHelpFragment$2", new Object[]{view}))) {
            tPModalBottomSheet.dismiss();
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void L1(TPModalBottomSheet tPModalBottomSheet, View view) {
        no a10 = no.a(view);
        a10.f83953b.setOnClickListener(new d(tPModalBottomSheet));
        tPModalBottomSheet.C0(a10.f83955d);
    }

    @NonNull
    public static EasyMeshControllerGuideFragment M1(b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        EasyMeshControllerGuideFragment easyMeshControllerGuideFragment = new EasyMeshControllerGuideFragment();
        easyMeshControllerGuideFragment.setArguments(bundle);
        return easyMeshControllerGuideFragment;
    }

    private void N1() {
        new TPModalBottomSheet.Builder().u(TPModalBottomSheet.ScreenType.AUTO_HEIGHT_SCREEN).A(R.drawable.mp_svg_warning_ring_error).K(true).z(false).m(R.drawable.mp_svg_cross_circle_surface).f(R.layout.sheet_easy_mesh_guide).g(new c()).L(getChildFragmentManager(), EasyMeshControllerGuideFragment.class.getSimpleName());
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: G1 */
    public q9 q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return q9.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public String L0() {
        return a.d.f59590r1;
    }

    public boolean m() {
        B1();
        return true;
    }

    public void onResume() {
        super.onResume();
        this.f77875o.n3(System.currentTimeMillis());
        com.tplink.tpm5.component.onboarding.template.d<MeshOnboardingCriteria> dVar = this.f77877q;
        if (dVar != null) {
            dVar.Z(this.f77876p);
        }
    }

    /* access modifiers changed from: protected */
    public Class<s0> r1() {
        return s0.class;
    }

    /* access modifiers changed from: protected */
    public void t1() {
    }

    /* access modifiers changed from: protected */
    public void u1() {
        j1(((q9) this.f21616j).f84696g.f22378b);
        H1();
        ((q9) this.f21616j).f84692c.setOnClickListener(new e(this));
        ((q9) this.f21616j).f84695f.setOnClickListener(new f(this));
        g.g(((q9) this.f21616j).f84692c).g();
        T t10 = this.f21616j;
        g.x(((q9) t10).f84696g.f22378b, ((q9) t10).f84694e);
    }

    /* access modifiers changed from: protected */
    public void z1() {
    }
}
