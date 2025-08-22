package com.tplink.tpm5.component.more.easymesh.view;

import ah.a;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.g;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import b.b;
import bh.b;
import com.tplink.apps.extensions.resource.k;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.analysis.bean.EasyMeshAnalysisBean;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.dashboard.view.MainActivity;
import com.tplink.tpm5.component.more.easymesh.repository.bo.EasyMeshInfoBean;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingAttachmentBean;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import com.tplink.tpm5.component.quicksetup.view.MeshOnboardingActivity;
import gk.u2;
import java.util.List;
import sb.c;
import sb.d;

public class EasyMeshActivity extends BaseActivity<u2> {
    private b Q;
    private a S;
    private final g<Intent> W = z2();
    private c X;

    private void A2() {
        Intent intent = new Intent(this, MainActivity.class);
        intent.putExtra("is_delete_network", true);
        intent.addFlags(67108864);
        startActivity(intent);
        finish();
    }

    /* JADX WARNING: type inference failed for: r6v2, types: [java.io.Serializable] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void B2(android.content.Intent r6) {
        /*
            r5 = this;
            java.lang.String r0 = "mNewNetworkMasterId"
            java.lang.String r1 = "is_create_new_network"
            r2 = 0
            r3 = 0
            if (r6 == 0) goto L_0x001f
            boolean r4 = r6.hasExtra(r1)
            if (r4 == 0) goto L_0x0012
            boolean r2 = r6.getBooleanExtra(r1, r2)
        L_0x0012:
            boolean r4 = r6.hasExtra(r0)
            if (r4 == 0) goto L_0x001f
            java.io.Serializable r6 = r6.getSerializableExtra(r0)
            r3 = r6
            com.tplink.tpm5.component.quicksetup.repository.bo.result.QsMasterResult r3 = (com.tplink.tpm5.component.quicksetup.repository.bo.result.QsMasterResult) r3
        L_0x001f:
            android.content.Intent r6 = new android.content.Intent
            java.lang.Class<com.tplink.tpm5.component.dashboard.view.MainActivity> r4 = com.tplink.tpm5.component.dashboard.view.MainActivity.class
            r6.<init>(r5, r4)
            android.os.Bundle r4 = new android.os.Bundle
            r4.<init>()
            r4.putBoolean(r1, r2)
            r4.putSerializable(r0, r3)
            r6.putExtras(r4)
            r5.startActivity(r6)
            r5.finish()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.easymesh.view.EasyMeshActivity.B2(android.content.Intent):void");
    }

    private void C2() {
        ((u2) this.J).f85614f.setActionChecked(true);
        if (this.S.getItemCount() == 0) {
            P2();
        } else {
            O2();
        }
        sk.c.k().v(a.b.f59273d1, a.C0470a.F5, new EasyMeshAnalysisBean(this.S.getItemCount()).toString());
    }

    private void D2() {
        l2(R.string.advanced_easy_mesh);
        int i10 = 0;
        if (this.Q.h()) {
            ((u2) this.J).f85617i.getRoot().setVisibility(0);
        }
        ((u2) this.J).f85614f.setActionCheckedChangeListener(new a(this));
        TPUnderlineButton tPUnderlineButton = ((u2) this.J).f85610b;
        if (!this.Q.i()) {
            i10 = 8;
        }
        tPUnderlineButton.setVisibility(i10);
        ((u2) this.J).f85610b.setOnClickListener(new b(this));
        ah.a aVar = new ah.a();
        this.S = aVar;
        ((u2) this.J).f85612d.setAdapter(aVar);
        com.tplink.design.util.accessibility.g.g(((u2) this.J).f85610b).g();
        com.tplink.design.util.accessibility.g.g(((u2) this.J).f85613e).t();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E2(ActivityResult activityResult) {
        int c10 = activityResult.c();
        Intent b10 = activityResult.b();
        if (c10 == MeshOnboardingActivity.f76511y1) {
            B2(b10);
        } else if (c10 == MeshOnboardingActivity.f76505b2) {
            A2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (z11) {
            ((u2) this.J).f85614f.getActionSwitch().setLoadingEnable(false);
            ((u2) this.J).f85614f.getActionSwitch().setClickable(false);
            if (this.Q.h()) {
                onPageReadOnly(((u2) this.J).getRoot());
                ((u2) this.J).f85614f.setActionChecked(!z10);
            } else if (z10) {
                x2(true);
            } else {
                C2();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G2(View view) {
        if (this.X == null) {
            this.X = new c();
        }
        if (!this.X.b(d.b("com/tplink/tpm5/component/more/easymesh/view/EasyMeshActivity", "lambda$initView$1", new Object[]{view}))) {
            if (this.Q.h()) {
                onPageReadOnly(((u2) this.J).getRoot());
            } else {
                N2();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H2(DialogInterface dialogInterface, int i10) {
        x2(false);
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J2(DialogInterface dialogInterface, int i10) {
        x2(false);
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L2(k kVar) {
        if (kVar == null) {
            S2((EasyMeshInfoBean) null);
            return;
        }
        S2((EasyMeshInfoBean) kVar.c());
        ((u2) this.J).f85614f.getActionSwitch().setStateLoading(false);
        ((u2) this.J).f85614f.getActionSwitch().setClickable(false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M2(List list) {
        this.S.g(list);
        R2();
    }

    private void N2() {
        OnboardingDeviceModel fromModelOrDefault = OnboardingDeviceModel.fromModelOrDefault(this.Q.g());
        MeshOnboardingActivity.H2(this, this.W, fromModelOrDefault, y2(fromModelOrDefault));
    }

    private void O2() {
        new x2.b(this, 2132017853).m(R.string.advanced_easy_mesh_turn_off_device_not_empty).B(R.string.network_disable_easy_mesh, new h(this)).r(R.string.common_cancel, new i()).O();
    }

    private void P2() {
        new x2.b(this).m(R.string.advanced_easy_mesh_turn_off_device_empty).B(R.string.advanced_notify_disable, new c(this)).r(R.string.common_cancel, new d()).O();
    }

    private void Q2() {
        this.Q.e().j(this, new f(this));
        this.Q.d().j(this, new g(this));
    }

    private void R2() {
        int i10 = 0;
        ((u2) this.J).f85613e.setText(getString(R.string.advanced_easy_mesh_device_title, new Object[]{Integer.valueOf(this.S.getItemCount())}));
        if (((u2) this.J).f85614f.I()) {
            ((u2) this.J).f85612d.setVisibility(0);
            TPBlankView tPBlankView = ((u2) this.J).f85611c;
            if (this.S.getItemCount() != 0) {
                i10 = 8;
            }
            tPBlankView.setVisibility(i10);
            return;
        }
        ((u2) this.J).f85612d.setVisibility(8);
        ((u2) this.J).f85611c.setVisibility(8);
    }

    private void S2(EasyMeshInfoBean easyMeshInfoBean) {
        int i10 = 0;
        if (easyMeshInfoBean == null) {
            ((u2) this.J).f85614f.setActionChecked(false);
            ((u2) this.J).f85613e.setVisibility(8);
            ((u2) this.J).f85612d.setVisibility(8);
            ((u2) this.J).f85611c.setVisibility(8);
            return;
        }
        ((u2) this.J).f85614f.setActionChecked(easyMeshInfoBean.isEnable());
        TextView textView = ((u2) this.J).f85613e;
        if (!easyMeshInfoBean.isEnable()) {
            i10 = 8;
        }
        textView.setVisibility(i10);
        R2();
    }

    private void x2(boolean z10) {
        this.Q.k(z10);
        ((u2) this.J).f85614f.F(true);
        ((u2) this.J).f85614f.getActionSwitch().setStateLoading(true);
        ((u2) this.J).f85614f.getActionSwitch().setClickable(false);
    }

    @NonNull
    private g<Intent> z2() {
        return registerForActivityResult(new b.n(), new e(this));
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.Q = (bh.b) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(bh.b.class);
        D2();
        Q2();
        this.Q.f();
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: w2 */
    public u2 t1(@Nullable Bundle bundle) {
        return u2.c(getLayoutInflater());
    }

    public MeshOnboardingAttachmentBean y2(OnboardingDeviceModel onboardingDeviceModel) {
        MeshOnboardingAttachmentBean meshOnboardingAttachmentBean = new MeshOnboardingAttachmentBean(onboardingDeviceModel);
        meshOnboardingAttachmentBean.setEasyMeshAgentSetup(true);
        return meshOnboardingAttachmentBean;
    }
}
