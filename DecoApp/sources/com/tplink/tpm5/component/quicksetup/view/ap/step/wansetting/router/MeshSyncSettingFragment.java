package com.tplink.tpm5.component.quicksetup.view.ap.step.wansetting.router;

import android.content.DialogInterface;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.view.View;
import android.view.ViewStub;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.text.TPTextViewDrawable;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.analysis.bean.OnBoardingAnalysisBean;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import com.tplink.tpm5.component.quicksetup.repository.bo.result.QsSyncConfigResult;
import com.tplink.tpm5.component.quicksetup.viewmodel.ap.v;
import com.tplink.tpm5.component.quicksetup.viewmodel.common.u0;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import g7.b;
import gk.hl;
import gk.mq;
import java.util.Objects;
import org.libpag.PAGFile;
import org.libpag.PAGImage;
import org.libpag.PAGView;
import sb.c;
import sb.d;

public class MeshSyncSettingFragment extends BaseMvvmModalSheet<mq> {
    private static final String O2 = "pag/onboarding/wifisetting/mesh_onboarding_wifi_config.pag";
    private static final String V2 = "EXTRA_DEVICE_MODEL";

    /* renamed from: w3  reason: collision with root package name */
    private static final String f77491w3 = "EXTRA_DEVICE_COLOR";
    private long V1;

    /* renamed from: b2  reason: collision with root package name */
    private String f77492b2;

    /* renamed from: i2  reason: collision with root package name */
    private String f77493i2;

    /* renamed from: v2  reason: collision with root package name */
    private a f77494v2;

    /* renamed from: w2  reason: collision with root package name */
    private v f77495w2;

    /* renamed from: x2  reason: collision with root package name */
    private hl f77496x2;

    /* renamed from: y2  reason: collision with root package name */
    private c f77497y2;

    public interface a {
        void a(QsSyncConfigResult qsSyncConfigResult);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A3(View view) {
        if (this.f77497y2 == null) {
            this.f77497y2 = new c();
        }
        if (!this.f77497y2.b(d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/wansetting/router/MeshSyncSettingFragment", "lambda$initView$1", new Object[]{view}))) {
            ((mq) this.Y).f83797g.setText(getString(R.string.mesh_onboarding_sync_setting_processing, getString(R.string.advanced_pppoe)));
            ((mq) this.Y).f83793c.setVisibility(8);
            ((mq) this.Y).f83794d.setVisibility(8);
            ((mq) this.Y).f83792b.setVisibility(8);
            ((mq) this.Y).f83795e.setVisibility(0);
            PAGFile R = ExtensionsKt.R(requireContext(), O2);
            R.replaceImage(0, PAGImage.FromBitmap(BitmapFactory.decodeResource(getResources(), OnboardingDeviceModel.fromModelOrDefault(this.f77492b2).getCategoryImageResource(this.f77493i2))));
            ((mq) this.Y).f83795e.setComposition(R);
            ((mq) this.Y).f83795e.setRepeatCount(0);
            b U2 = U2();
            PAGView pAGView = ((mq) this.Y).f83795e;
            Objects.requireNonNull(pAGView);
            U2.post(new com.tplink.apps.feature.smart.onboarding.view.step.deviceconnect.a(pAGView));
            this.V1 = System.currentTimeMillis();
            this.f77495w2.K0();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B3(View view) {
        if (this.f77497y2 == null) {
            this.f77497y2 = new c();
        }
        if (!this.f77497y2.b(d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/wansetting/router/MeshSyncSettingFragment", "lambda$initView$2", new Object[]{view}))) {
            ((mq) this.Y).f83796f.setVisibility(8);
            this.V1 = System.currentTimeMillis();
            this.f77495w2.K0();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C3(View view) {
        if (this.f77497y2 == null) {
            this.f77497y2 = new c();
        }
        if (!this.f77497y2.b(d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/wansetting/router/MeshSyncSettingFragment", "lambda$initView$3", new Object[]{view}))) {
            dismiss();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D3(ViewStub viewStub, View view) {
        hl a10 = hl.a(view);
        this.f77496x2 = a10;
        a10.f82473h.setOnClickListener(new t1(this));
        this.f77496x2.f82472g.setOnClickListener(new u1(this));
        g.g(this.f77496x2.f82470e).t();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E3(QsSyncConfigResult qsSyncConfigResult) {
        int errorCode;
        if (qsSyncConfigResult == null) {
            errorCode = 1;
        } else if (qsSyncConfigResult.getErrorCode() == 0) {
            I3(qsSyncConfigResult);
            return;
        } else {
            errorCode = qsSyncConfigResult.getErrorCode();
        }
        H3(errorCode);
    }

    @NonNull
    public static MeshSyncSettingFragment F3(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString(V2, str);
        bundle.putString(f77491w3, str2);
        MeshSyncSettingFragment meshSyncSettingFragment = new MeshSyncSettingFragment();
        meshSyncSettingFragment.setArguments(bundle);
        return meshSyncSettingFragment;
    }

    private void H3(int i10) {
        TPTextViewDrawable tPTextViewDrawable;
        int i11;
        ((mq) this.Y).f83796f.setVisibility(0);
        if (i10 == 2) {
            tPTextViewDrawable = this.f77496x2.f82470e;
            i11 = R.string.mesh_onboarding_sync_setting_error_title_1;
        } else {
            tPTextViewDrawable = this.f77496x2.f82470e;
            i11 = R.string.mesh_onboarding_sync_setting_error_title_2;
        }
        tPTextViewDrawable.setText(i11);
        sk.c.k().y(a.d.K4);
    }

    private void I3(QsSyncConfigResult qsSyncConfigResult) {
        a aVar = this.f77494v2;
        if (aVar != null) {
            aVar.a(qsSyncConfigResult);
        }
        J3();
        dismiss();
    }

    private void J3() {
        OnBoardingAnalysisBean onBoardingAnalysisBean = new OnBoardingAnalysisBean();
        onBoardingAnalysisBean.setTime((System.currentTimeMillis() - this.V1) / 1000);
        sk.c.k().v(a.b.f59297l1, a.C0470a.W5, rd.b.a().z(onBoardingAnalysisBean));
    }

    private void y3() {
        if (getArguments() != null) {
            this.f77492b2 = getArguments().getString(V2);
            this.f77493i2 = getArguments().getString(f77491w3);
        }
        if (this.f77492b2 == null) {
            this.f77492b2 = OnboardingDeviceModel.M5.getModel();
        }
        sk.c.k().u(a.b.f59297l1, "ActionEntry");
    }

    private void z3() {
        ((mq) this.Y).f83792b.setOnClickListener(new q1(this));
        ((mq) this.Y).f83796f.setOnInflateListener(new r1(this));
        g.x(W0(), ((mq) this.Y).f83797g);
    }

    public void G3(a aVar) {
        this.f77494v2 = aVar;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        S1(Integer.valueOf(R.layout.sheet_mesh_sync_setting));
        u2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
        q2(Integer.valueOf(R.string.talkback_close));
        R1(false);
        a2(false);
        setCancelable(false);
    }

    public void onDismiss(@NonNull DialogInterface dialogInterface) {
        this.f77495w2.L0();
        super.onDismiss(dialogInterface);
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        v vVar = (v) new w0((a1) requireActivity(), (w0.b) new u0(requireActivity())).a(v.class);
        this.f77495w2 = vVar;
        vVar.J().j(getViewLifecycleOwner(), new s1(this));
        this.f77495w2.J0();
        y3();
        z3();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: x3 */
    public mq G2(@NonNull View view, @Nullable Bundle bundle) {
        return mq.a(view);
    }
}
