package com.tplink.tpm5.component.network.device.view;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.easymesh.view.EasyMeshActivity;
import com.tplink.tpm5.component.network.device.adapter.u;
import com.tplink.tpm5.component.network.device.viewmodel.m1;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import com.tplink.tpm5.component.quicksetup.view.common.tips.MoreDecoIntroduceFragment;
import gk.k2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import lj.b;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;
import td.a;

public class DeviceSetGatewayActivity extends BaseActivity {
    private static final int V1 = 100;

    /* renamed from: b2  reason: collision with root package name */
    private static final int f73438b2 = 90;

    /* renamed from: x1  reason: collision with root package name */
    private static final String f73439x1 = "reboot_time";

    /* renamed from: y1  reason: collision with root package name */
    private static final int f73440y1 = 5000;
    private u Q = null;
    private String S;
    private String W;
    private String X;
    private final List<b> Y = new ArrayList();
    private boolean Z = false;

    /* renamed from: b1  reason: collision with root package name */
    private k2 f73441b1;

    /* renamed from: i1  reason: collision with root package name */
    private m1 f73442i1;

    /* renamed from: v1  reason: collision with root package name */
    private c f73443v1;

    private void A2() {
        if (!TextUtils.isEmpty(this.W) && !TextUtils.isEmpty(this.X) && !this.W.equals(this.S)) {
            x2.b bVar = new x2.b(this);
            bVar.J(R.string.set_gateway_switching_main_deco_title).n(getString(R.string.set_gateway_switching_main_deco_content, new Object[]{this.X})).B(R.string.iot_lights_device_not_compatible_continue_text, new g5(this)).r(R.string.common_cancel, new h5(this)).d(false);
            bVar.O();
        }
    }

    @NonNull
    private String B2(b bVar) {
        int i10;
        if (bVar == null) {
            return getString(R.string.device_gateway_set_choose_deco_tips);
        }
        EnumOperationMode recommendOperationMode = OnboardingDeviceModel.fromCloudModelOrDefault(bVar.h()).getRecommendOperationMode();
        if (EnumOperationMode.MODE_MOBILE_5G == recommendOperationMode || EnumOperationMode.MODE_LTE == recommendOperationMode) {
            i10 = R.string.device_gateway_set_choose_cpe_deco_note;
        } else if (EnumOperationMode.MODE_DSL_MODEM != recommendOperationMode) {
            return getString(R.string.device_gateway_set_choose_deco_tips);
        } else {
            i10 = R.string.device_gateway_set_choose_dsl_deco_note;
        }
        return getString(i10);
    }

    private void C2() {
        MoreDecoIntroduceFragment.u3((String) null).show(B0(), MoreDecoIntroduceFragment.class.getName());
    }

    /* access modifiers changed from: private */
    public void D2(Boolean bool) {
        a.c("DeviceSetGatewayActivity reconnect network result = " + Boolean.TRUE.equals(bool));
        this.f73441b1.f83096n.getProgressView().setProgressAnimatorDuration(5000);
        this.f73441b1.f83096n.getProgressView().setMaxProgress(100);
        this.f73441b1.f83096n.getProgressView().setProgress(100.0f);
        this.f73441b1.f83096n.setOnProgressListener(new d5(this));
    }

    private void E2() {
        Iterator<b> it2 = this.Y.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            b next = it2.next();
            if (next.l()) {
                this.S = next.e();
                if (this.W == null) {
                    this.W = next.e();
                }
                this.X = next.j();
            }
        }
        if (TextUtils.isEmpty(this.S) && this.Y.size() > 0) {
            b bVar = this.Y.get(0);
            this.W = bVar.e();
            this.X = bVar.j();
        }
    }

    private void F2() {
        int intExtra;
        f1((Toolbar) findViewById(R.id.toolbar));
        m2(getString(R.string.set_gateway_set_main_deco));
        this.f73441b1.f83099q.setOnClickListener(new e5(this));
        this.f73441b1.f83089g.setText(ik.b.g(this, R.string.device_gateway_home_care_not_support_note_new));
        this.f73441b1.f83089g.setVisibility(this.f73442i1.q() ? 0 : 8);
        u uVar = new u(this, this.Y);
        this.Q = uVar;
        this.f73441b1.f83085c.setAdapter(uVar);
        this.Q.k(new f5(this));
        Intent intent = getIntent();
        if (intent != null && (intExtra = intent.getIntExtra(f73439x1, -1)) != -1) {
            Q2(Integer.valueOf(intExtra));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G2(DialogInterface dialogInterface, int i10) {
        sk.c.k().u(a.b.f59274e, a.C0470a.B);
        this.f73442i1.setGateway(this.W);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H2(DialogInterface dialogInterface, int i10) {
        this.Q.i();
        this.W = this.S;
        E2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I2(float f10) {
        if (f10 == ((float) this.f73441b1.f83096n.getProgressView().getMaxProgress())) {
            Intent intent = new Intent();
            intent.putExtra("new_gateway_id", this.W);
            intent.putExtra("is_set_gateway", true);
            setResult(-1, intent);
            finish();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J2(View view) {
        if (this.f73443v1 == null) {
            this.f73443v1 = new c();
        }
        if (!this.f73443v1.b(d.b("com/tplink/tpm5/component/network/device/view/DeviceSetGatewayActivity", "lambda$initView$0", new Object[]{view}))) {
            C2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K2(View view) {
        if (this.f73443v1 == null) {
            this.f73443v1 = new c();
        }
        if (!this.f73443v1.b(d.b("com/tplink/tpm5/component/network/device/view/DeviceSetGatewayActivity", "lambda$initView$1", new Object[]{view}))) {
            O2((b) view.getTag());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L2(float f10) {
        if (f10 == ((float) this.f73441b1.f83096n.getProgressView().getMaxProgress())) {
            this.f73442i1.x(this.W);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M2(DialogInterface dialogInterface, int i10) {
        P2();
        K1(EasyMeshActivity.class);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N2(DialogInterface dialogInterface, int i10) {
        P2();
        E2();
    }

    private void O2(b bVar) {
        if (bVar != null && !y2(bVar)) {
            this.W = bVar.e();
            this.X = bVar.j();
            this.f73441b1.f83095m.setText(B2(bVar));
            A2();
        }
    }

    private void P2() {
        this.Q.i();
        this.W = this.S;
        E2();
    }

    /* access modifiers changed from: private */
    public void Q2(Integer num) {
        if (num == null) {
            com.tplink.design.dialog.b.n(this, (Integer) null, getString(R.string.common_waiting));
        } else if (num.intValue() <= -1) {
            this.Q.i();
            this.W = this.S;
            E2();
            com.tplink.design.dialog.b.d();
            nk.b.D(getString(R.string.common_save_failed), this.f73441b1.getRoot());
        } else {
            this.Z = true;
            com.tplink.design.dialog.b.d();
            this.f73441b1.f83098p.f22378b.setVisibility(8);
            this.f73441b1.f83093k.setVisibility(8);
            this.f73441b1.f83094l.setVisibility(0);
            this.f73441b1.f83096n.getProgressView().setProgressAnimatorDuration(num.intValue() * 1000);
            this.f73441b1.f83096n.getProgressView().setMaxProgress(90);
            this.f73441b1.f83096n.getProgressView().setProgress(90.0f);
            this.f73441b1.f83096n.setOnProgressListener(new c5(this));
        }
    }

    private void R2() {
        x2.b bVar = new x2.b(this);
        bVar.m(R.string.easy_mesh_controller_not_support_set_main).B(R.string.easy_mesh_controller_go_disable, new i5(this)).r(R.string.common_cancel, new z4(this)).d(false);
        bVar.O();
    }

    private void S2() {
        this.f73442i1.j().j(this, new y4(this));
        this.f73442i1.l().j(this, new a5(this));
        this.f73442i1.m().j(this, new b5(this));
    }

    /* access modifiers changed from: private */
    public void T2(List<b> list) {
        if (list != null) {
            this.Y.clear();
            this.Y.addAll(list);
            this.Q.notifyDataSetChanged();
            if (this.Y.isEmpty()) {
                this.f73441b1.f83092j.setVisibility(0);
                this.f73441b1.f83086d.setVisibility(8);
            } else {
                this.f73441b1.f83092j.setVisibility(8);
                this.f73441b1.f83086d.setVisibility(0);
            }
            if (!this.f73442i1.o() || !this.f73442i1.p()) {
                this.f73441b1.f83087e.setVisibility(8);
                this.f73441b1.f83088f.setVisibility(8);
            } else {
                this.f73441b1.f83087e.setVisibility(0);
                this.f73441b1.f83088f.setVisibility(0);
            }
        }
        E2();
    }

    private boolean y2(b bVar) {
        if (this.f73442i1.o() && !Boolean.TRUE.equals(bVar.k()) && this.f73442i1.n()) {
            for (GenericDevice next : this.f73442i1.k()) {
                if (!next.isMasterDevice() && ld.b.j(next) != null) {
                    R2();
                    return true;
                }
            }
        }
        return false;
    }

    private void z2() {
        if ((TextUtils.isEmpty(this.W) || this.W.equals(this.S) || TextUtils.isEmpty(this.S)) && !this.Z) {
            finish();
        }
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        this.f73442i1 = (m1) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(m1.class);
        F2();
        S2();
    }

    public void onBackPressed() {
        z2();
    }

    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        z2();
        return false;
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        k2 c10 = k2.c(getLayoutInflater());
        this.f73441b1 = c10;
        setContentView((View) c10.getRoot());
    }
}
