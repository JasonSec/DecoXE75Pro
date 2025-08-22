package com.tplink.tpm5.component.quicksetup.view.fastswitch.step.internetdetect;

import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.onboarding.flow.b;
import com.tplink.tpm5.component.onboarding.template.d;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingBaseFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.fastswitch.b0;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import gk.yb;
import org.libpag.PAGFile;
import org.libpag.PAGImage;
import org.libpag.PAGView;

public class MeshFastSwitchInternetDetectFragment extends MeshOnboardingBaseFragment<yb, b0> {

    /* renamed from: r  reason: collision with root package name */
    private static final String f78131r = "pag/onboarding/internetdetect/mesh_onboarding_internet_detect_start.pag";

    /* renamed from: s  reason: collision with root package name */
    private static final String f78132s = "pag/onboarding/internetdetect/mesh_onboarding_internet_detecting.pag";

    class a implements PAGView.PAGViewListener {
        a() {
        }

        public void onAnimationCancel(PAGView pAGView) {
        }

        public void onAnimationEnd(PAGView pAGView) {
            MeshFastSwitchInternetDetectFragment.this.O1(MeshFastSwitchInternetDetectFragment.f78132s, 0);
            ((b0) MeshFastSwitchInternetDetectFragment.this.f77872l).h();
        }

        public void onAnimationRepeat(PAGView pAGView) {
        }

        public void onAnimationStart(PAGView pAGView) {
        }

        public void onAnimationUpdate(PAGView pAGView) {
        }
    }

    private void J1(boolean z10) {
        if (this.f77877q != null) {
            this.f77877q.g(MeshFastSwitchInternetErrorFragment.O1(z10, this.f77876p), MeshFastSwitchInternetErrorFragment.class.getName());
        }
    }

    /* access modifiers changed from: private */
    public void K1() {
        d<MeshOnboardingCriteria> dVar = this.f77877q;
        if (dVar != null) {
            dVar.l();
        }
    }

    /* access modifiers changed from: private */
    public void L1(Boolean bool) {
        boolean z10;
        if (bool == null) {
            z10 = true;
        } else if (bool.booleanValue()) {
            ((yb) this.f21616j).f86657b.setText(R.string.quicksetup_create_new_network_online);
            this.f21617k.postDelayed(new b(this), 1000);
            return;
        } else {
            z10 = false;
        }
        J1(z10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M1() {
        ((yb) this.f21616j).f86660e.play();
    }

    @NonNull
    public static MeshFastSwitchInternetDetectFragment N1(b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        MeshFastSwitchInternetDetectFragment meshFastSwitchInternetDetectFragment = new MeshFastSwitchInternetDetectFragment();
        meshFastSwitchInternetDetectFragment.setArguments(bundle);
        return meshFastSwitchInternetDetectFragment;
    }

    /* access modifiers changed from: private */
    public void O1(String str, int i10) {
        if (isAdded() && getContext() != null) {
            PAGFile R = ExtensionsKt.R(getContext(), str);
            R.replaceImage(0, PAGImage.FromBitmap(BitmapFactory.decodeResource(getResources(), this.f77873m.getCategoryImageResource())));
            ((yb) this.f21616j).f86660e.setComposition(R);
            ((yb) this.f21616j).f86660e.setRepeatCount(i10);
            this.f21617k.post(new a(this));
        }
    }

    /* access modifiers changed from: private */
    public void P1() {
        ((yb) this.f21616j).f86657b.setText(R.string.fast_switch_main_deco_replaced);
        ((yb) this.f21616j).f86658c.setImageResource(this.f77873m.getCategoryImageResource());
        ((yb) this.f21616j).f86661f.setVisibility(0);
        ((yb) this.f21616j).f86660e.setVisibility(4);
        ((yb) this.f21616j).f86660e.freeCache();
        ((yb) this.f21616j).f86660e.stop();
        this.f21617k.postDelayed(new d(this), 3000);
    }

    /* access modifiers changed from: protected */
    /* renamed from: I1 */
    public yb q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return yb.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public Class<b0> r1() {
        return b0.class;
    }

    /* access modifiers changed from: protected */
    public void t1() {
    }

    /* access modifiers changed from: protected */
    public void u1() {
        j1(((yb) this.f21616j).f86662g.f22378b);
        ((yb) this.f21616j).f86662g.f22378b.setNavigationIcon((int) R.drawable.mp_svg_nav_cross);
        ((yb) this.f21616j).f86662g.f22378b.setNavigationContentDescription((int) R.string.talkback_close);
        ((yb) this.f21616j).f86657b.setText(R.string.quicksetup_testing_internet);
        O1(f78131r, 1);
        ((yb) this.f21616j).f86660e.addListener(new a());
        T t10 = this.f21616j;
        g.x(((yb) t10).f86662g.f22378b, ((yb) t10).f86657b);
    }

    /* access modifiers changed from: protected */
    public void z1() {
        ((b0) this.f77872l).x().j(getViewLifecycleOwner(), new c(this));
    }
}
