package com.tplink.tpm5.component.more.usb.view;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.g;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import b.b;
import com.tplink.apps.extensions.resource.k;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.usb.adapter.b;
import com.tplink.tpm5.component.more.usb.bean.TimeMachineDeviceBean;
import com.tplink.tpm5.component.more.usb.repository.bo.result.TimeMachineListResult;
import com.tplink.tpm5.component.more.usb.viewmodel.d;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import gk.o6;
import java.util.ArrayList;
import sb.c;

public class TimeMachineActivity extends BaseActivity {

    /* renamed from: b1  reason: collision with root package name */
    public static final String f65671b1 = "disk";

    /* renamed from: i1  reason: collision with root package name */
    public static final String f65672i1 = "storage_limit";

    /* renamed from: v1  reason: collision with root package name */
    public static final String f65673v1 = "time_machine_bean";
    private o6 Q;
    private d S;
    private b W;
    private MenuItem X;
    private g<Intent> Y;
    private c Z;

    /* access modifiers changed from: private */
    public /* synthetic */ void A2(View view) {
        if (this.Z == null) {
            this.Z = new c();
        }
        if (!this.Z.b(sb.d.b("com/tplink/tpm5/component/more/usb/view/TimeMachineActivity", "lambda$initView$3", new Object[]{view}))) {
            if (this.S.m()) {
                onPageReadOnly(this.Q.getRoot());
                return;
            }
            TimeMachineDeviceBean timeMachineDeviceBean = (TimeMachineDeviceBean) view.getTag();
            timeMachineDeviceBean.setEnable(true ^ timeMachineDeviceBean.isEnable());
            if (this.S.k(this.W.f())) {
                this.Q.f84095c.setActionChecked(false);
            }
            this.W.notifyDataSetChanged();
            MenuItem menuItem = this.X;
            if (menuItem != null) {
                menuItem.setEnabled(this.S.g(this.Q.f84095c.I(), this.W.f()));
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B2(CompoundButton compoundButton, boolean z10, boolean z11) {
        int i10 = 0;
        if (z11) {
            if (this.S.m()) {
                onPageReadOnly(this.Q.getRoot());
                z10 = !z10;
                this.Q.f84095c.setActionChecked(z10);
            } else {
                if (z10 && (this.W.f() == null || this.W.f().isEmpty())) {
                    G2();
                    this.Q.f84095c.setActionChecked(false);
                    z10 = false;
                } else if (z10 && this.S.l()) {
                    F2();
                    this.S.q();
                }
                this.S.r(z10, this.W.f());
                this.W.notifyDataSetChanged();
                MenuItem menuItem = this.X;
                if (menuItem != null) {
                    menuItem.setEnabled(this.S.g(z10, this.W.f()));
                }
            }
        }
        this.Q.f84101i.setVisibility(z10 ? 8 : 0);
        Group group = this.Q.f84097e;
        if (!z10) {
            i10 = 8;
        }
        group.setVisibility(i10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C2(View view) {
        if (this.Z == null) {
            this.Z = new c();
        }
        if (!this.Z.b(sb.d.b("com/tplink/tpm5/component/more/usb/view/TimeMachineActivity", "lambda$initView$5", new Object[]{view}))) {
            F2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D2(Integer num) {
        ExtensionsKt.a0(this.X, false);
        if (num.intValue() == 0) {
            finish();
        } else {
            nk.b.D(getString(R.string.usb_time_machine_set_failed_tips), this.Q.getRoot());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E2(ActivityResult activityResult) {
        Intent b10 = activityResult.b();
        if (activityResult.c() == -1 && b10 != null) {
            J2(b10);
        }
    }

    private void F2() {
        new TimeMachineGuideFragment().show(B0(), TimeMachineGuideFragment.class.getName());
    }

    private void G2() {
        new x2.b(this).m(R.string.usb_time_machine_list_empty_tip).B(R.string.common_ok, (DialogInterface.OnClickListener) null).O();
    }

    private void H2() {
        this.S.i().j(this, new g(this));
        this.S.j().j(this, new h(this));
    }

    /* access modifiers changed from: private */
    public void I2(k<TimeMachineListResult> kVar) {
        int i10 = 8;
        if (kVar == null || kVar.c() == null) {
            this.Q.f84095c.getActionSwitch().setChecked(false);
            this.Q.f84101i.setVisibility(0);
            this.Q.f84097e.setVisibility(8);
            return;
        }
        TimeMachineListResult c10 = kVar.c();
        this.Q.f84095c.getActionSwitch().setChecked(c10.isEnable());
        if (c10.isEnable()) {
            this.Q.f84101i.setVisibility(8);
            this.Q.f84099g.setVisibility(0);
            TextView textView = this.Q.f84100h;
            if (c10.getTimeMachineList() != null && !c10.getTimeMachineList().isEmpty()) {
                i10 = 0;
            }
            textView.setVisibility(i10);
        } else {
            this.Q.f84101i.setVisibility(0);
            this.Q.f84097e.setVisibility(8);
        }
        this.W.n(this.S.f(c10.getTimeMachineList()));
    }

    private void J2(Intent intent) {
        this.W.m((TimeMachineDeviceBean) intent.getSerializableExtra(f65673v1));
        MenuItem menuItem = this.X;
        if (menuItem != null) {
            menuItem.setEnabled(this.S.g(this.Q.f84095c.I(), this.W.f()));
        }
    }

    private void v2(String str, TimeMachineDeviceBean timeMachineDeviceBean) {
        Intent intent = new Intent(this, TimeMachineSettingActivity.class);
        intent.putExtra(UsbSettingActivity.Y, str);
        intent.putExtra(f65673v1, timeMachineDeviceBean);
        this.Y.b(intent);
    }

    private void w2() {
        this.S.s(this.Q.f84095c.I(), this.W.f());
        ExtensionsKt.a0(this.X, true);
    }

    private void x2() {
        l2(R.string.usb_time_machine);
        if (this.S.m()) {
            this.Q.f84094b.getRoot().setVisibility(0);
        }
        b bVar = new b(this);
        this.W = bVar;
        this.Q.f84099g.setAdapter(bVar);
        this.W.j(new j(this));
        this.W.l(new k(this));
        this.W.k(new l(this));
        this.Q.f84095c.getActionSwitch().setOnUserCheckedChangeListener(new m(this));
        this.Q.f84098f.setOnClickListener(new n(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y2(View view) {
        if (this.Z == null) {
            this.Z = new c();
        }
        if (!this.Z.b(sb.d.b("com/tplink/tpm5/component/more/usb/view/TimeMachineActivity", "lambda$initView$1", new Object[]{view}))) {
            if (this.S.m()) {
                onPageReadOnly(this.Q.getRoot());
            } else {
                v2(f65671b1, (TimeMachineDeviceBean) view.getTag());
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z2(View view) {
        if (this.Z == null) {
            this.Z = new c();
        }
        if (!this.Z.b(sb.d.b("com/tplink/tpm5/component/more/usb/view/TimeMachineActivity", "lambda$initView$2", new Object[]{view}))) {
            if (this.S.m()) {
                onPageReadOnly(this.Q.getRoot());
            } else {
                v2(f65672i1, (TimeMachineDeviceBean) view.getTag());
            }
        }
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.S = (d) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(d.class);
        H2();
        x2();
        this.Y = registerForActivityResult(new b.n(), new i(this));
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.mp_menu_save, menu);
        MenuItem findItem = menu.findItem(R.id.common_save);
        this.X = findItem;
        d dVar = this.S;
        boolean I = this.Q.f84095c.I();
        com.tplink.tpm5.component.more.usb.adapter.b bVar = this.W;
        findItem.setEnabled(dVar.g(I, bVar != null ? bVar.f() : new ArrayList()));
        return super.onCreateOptionsMenu(menu);
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != R.id.common_save) {
            return super.onOptionsItemSelected(menuItem);
        }
        if (this.S.m()) {
            onPageReadOnly(this.Q.getRoot());
            return true;
        }
        w2();
        return true;
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable Bundle bundle) {
        o6 c10 = o6.c(getLayoutInflater());
        this.Q = c10;
        setContentView((View) c10.getRoot());
    }
}
