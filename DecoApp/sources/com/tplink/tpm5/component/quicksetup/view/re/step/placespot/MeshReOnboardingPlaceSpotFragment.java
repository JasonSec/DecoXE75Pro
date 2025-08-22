package com.tplink.tpm5.component.quicksetup.view.re.step.placespot;

import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.onboarding.flow.b;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingBaseFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.common.a;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import gk.ac;
import kotlin.d1;
import org.libpag.PAGFile;
import org.libpag.PAGImage;
import org.libpag.PAGView;
import sb.c;
import sb.d;

public class MeshReOnboardingPlaceSpotFragment extends MeshOnboardingBaseFragment<ac, a> {

    /* renamed from: u  reason: collision with root package name */
    private static final String f78354u = "pag/onboarding/installguide/mesh_onboarding_first_floor.pag";

    /* renamed from: v  reason: collision with root package name */
    private static final String f78355v = "pag/onboarding/installguide/mesh_onboarding_second_floor.pag";

    /* renamed from: w  reason: collision with root package name */
    private static final String f78356w = "pag/onboarding/installguide/mesh_onboarding_third_floor.pag";

    /* renamed from: r  reason: collision with root package name */
    private int f78357r = 1;

    /* renamed from: s  reason: collision with root package name */
    private PAGView f78358s;

    /* renamed from: t  reason: collision with root package name */
    private c f78359t;

    private void J1() {
        int i10 = this.f78357r;
        if (i10 > 1) {
            this.f78357r = i10 - 1;
            V1();
        }
    }

    private void K1() {
        int i10 = this.f78357r;
        if (i10 < 3) {
            this.f78357r = i10 + 1;
            V1();
        }
    }

    private void L1() {
        if (g.q(((ac) this.f21616j).f80491c.getContext())) {
            ((ac) this.f21616j).f80490b.setClickable(false);
            ((ac) this.f21616j).f80493e.setClickable(false);
        }
        g.g(((ac) this.f21616j).f80491c).r(new d(this)).j(new e(this)).c(new f(this)).s();
        T t10 = this.f21616j;
        g.x(((ac) t10).f80498j.f22378b, ((ac) t10).f80496h);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String M1() {
        return ((ac) this.f21616j).f80492d.getText().toString();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ d1 N1() {
        J1();
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ d1 O1() {
        K1();
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P1(View view) {
        if (this.f78359t == null) {
            this.f78359t = new c();
        }
        if (!this.f78359t.b(d.b("com/tplink/tpm5/component/quicksetup/view/re/step/placespot/MeshReOnboardingPlaceSpotFragment", "lambda$initView$0", new Object[]{view}))) {
            J1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q1(View view) {
        if (this.f78359t == null) {
            this.f78359t = new c();
        }
        if (!this.f78359t.b(d.b("com/tplink/tpm5/component/quicksetup/view/re/step/placespot/MeshReOnboardingPlaceSpotFragment", "lambda$initView$1", new Object[]{view}))) {
            K1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R1(View view) {
        com.tplink.tpm5.component.onboarding.template.d<MeshOnboardingCriteria> dVar;
        if (this.f78359t == null) {
            this.f78359t = new c();
        }
        if (!this.f78359t.b(d.b("com/tplink/tpm5/component/quicksetup/view/re/step/placespot/MeshReOnboardingPlaceSpotFragment", "lambda$initView$2", new Object[]{view})) && (dVar = this.f77877q) != null) {
            dVar.l();
        }
    }

    @NonNull
    public static MeshReOnboardingPlaceSpotFragment S1(b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        MeshReOnboardingPlaceSpotFragment meshReOnboardingPlaceSpotFragment = new MeshReOnboardingPlaceSpotFragment();
        meshReOnboardingPlaceSpotFragment.setArguments(bundle);
        return meshReOnboardingPlaceSpotFragment;
    }

    private void T1(String str) {
        if (getContext() != null) {
            PAGFile R = ExtensionsKt.R(getContext(), str);
            int u02 = this.f77875o.u0();
            R.replaceImage(0, PAGImage.FromBitmap(BitmapFactory.decodeResource(getResources(), u02)));
            if (this.f77876p.b().isEasyMeshSetup()) {
                u02 = R.mipmap.ic_device_router;
            }
            R.replaceImage(1, PAGImage.FromBitmap(BitmapFactory.decodeResource(getResources(), u02)));
            this.f78358s.freeCache();
            this.f78358s.setComposition(R);
            this.f78358s.setRepeatCount(1);
            this.f78358s.play();
        }
    }

    private void U1(@NonNull ImageView imageView, boolean z10) {
        imageView.setAlpha(z10 ? 1.0f : 0.5f);
        imageView.setEnabled(z10);
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x00a1  */
    /* JADX WARNING: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void V1() {
        /*
            r4 = this;
            int r0 = r4.f78357r
            r1 = 0
            r2 = 1
            if (r0 == r2) goto L_0x0064
            r3 = 2
            if (r0 == r3) goto L_0x0039
            r3 = 3
            if (r0 == r3) goto L_0x000e
            goto L_0x0091
        L_0x000e:
            boolean r0 = r4.isAdded()
            if (r0 == 0) goto L_0x0024
            T r0 = r4.f21616j
            gk.ac r0 = (gk.ac) r0
            android.widget.TextView r0 = r0.f80492d
            r3 = 2131959074(0x7f131d22, float:1.9554778E38)
            java.lang.String r3 = r4.getString(r3)
            r0.setText(r3)
        L_0x0024:
            T r0 = r4.f21616j
            gk.ac r0 = (gk.ac) r0
            android.widget.ImageView r0 = r0.f80490b
            r4.U1(r0, r2)
            T r0 = r4.f21616j
            gk.ac r0 = (gk.ac) r0
            android.widget.ImageView r0 = r0.f80493e
            r4.U1(r0, r1)
            java.lang.String r0 = "pag/onboarding/installguide/mesh_onboarding_third_floor.pag"
            goto L_0x008e
        L_0x0039:
            boolean r0 = r4.isAdded()
            if (r0 == 0) goto L_0x004f
            T r0 = r4.f21616j
            gk.ac r0 = (gk.ac) r0
            android.widget.TextView r0 = r0.f80492d
            r1 = 2131959076(0x7f131d24, float:1.9554782E38)
            java.lang.String r1 = r4.getString(r1)
            r0.setText(r1)
        L_0x004f:
            T r0 = r4.f21616j
            gk.ac r0 = (gk.ac) r0
            android.widget.ImageView r0 = r0.f80490b
            r4.U1(r0, r2)
            T r0 = r4.f21616j
            gk.ac r0 = (gk.ac) r0
            android.widget.ImageView r0 = r0.f80493e
            r4.U1(r0, r2)
            java.lang.String r0 = "pag/onboarding/installguide/mesh_onboarding_second_floor.pag"
            goto L_0x008e
        L_0x0064:
            boolean r0 = r4.isAdded()
            if (r0 == 0) goto L_0x007a
            T r0 = r4.f21616j
            gk.ac r0 = (gk.ac) r0
            android.widget.TextView r0 = r0.f80492d
            r3 = 2131959073(0x7f131d21, float:1.9554776E38)
            java.lang.String r3 = r4.getString(r3)
            r0.setText(r3)
        L_0x007a:
            T r0 = r4.f21616j
            gk.ac r0 = (gk.ac) r0
            android.widget.ImageView r0 = r0.f80490b
            r4.U1(r0, r1)
            T r0 = r4.f21616j
            gk.ac r0 = (gk.ac) r0
            android.widget.ImageView r0 = r0.f80493e
            r4.U1(r0, r2)
            java.lang.String r0 = "pag/onboarding/installguide/mesh_onboarding_first_floor.pag"
        L_0x008e:
            r4.T1(r0)
        L_0x0091:
            T r0 = r4.f21616j
            gk.ac r0 = (gk.ac) r0
            com.tplink.design.card.TPConstraintCardView r0 = r0.f80491c
            android.content.Context r0 = r0.getContext()
            boolean r0 = com.tplink.design.util.accessibility.g.q(r0)
            if (r0 == 0) goto L_0x00b3
            T r0 = r4.f21616j
            r1 = r0
            gk.ac r1 = (gk.ac) r1
            com.tplink.design.card.TPConstraintCardView r1 = r1.f80491c
            gk.ac r0 = (gk.ac) r0
            android.widget.TextView r0 = r0.f80492d
            java.lang.CharSequence r0 = r0.getText()
            r1.announceForAccessibility(r0)
        L_0x00b3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.quicksetup.view.re.step.placespot.MeshReOnboardingPlaceSpotFragment.V1():void");
    }

    /* access modifiers changed from: protected */
    /* renamed from: I1 */
    public ac q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return ac.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public Class<a> r1() {
        return null;
    }

    /* access modifiers changed from: protected */
    public void t1() {
        PAGView pAGView = new PAGView(getContext());
        this.f78358s = pAGView;
        pAGView.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        ((ac) this.f21616j).f80497i.addView(this.f78358s);
    }

    /* access modifiers changed from: protected */
    public void u1() {
        j1(((ac) this.f21616j).f80498j.f22378b);
        ((ac) this.f21616j).f80498j.f22378b.setNavigationIcon((int) R.drawable.mp_svg_nav_cross);
        ((ac) this.f21616j).f80498j.f22378b.setNavigationContentDescription((int) R.string.talkback_close);
        ((ac) this.f21616j).f80490b.setOnClickListener(new a(this));
        ((ac) this.f21616j).f80493e.setOnClickListener(new b(this));
        ((ac) this.f21616j).f80494f.setOnClickListener(new c(this));
        V1();
        L1();
    }

    /* access modifiers changed from: protected */
    public void z1() {
    }
}
