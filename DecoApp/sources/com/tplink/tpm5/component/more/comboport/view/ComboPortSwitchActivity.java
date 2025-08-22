package com.tplink.tpm5.component.more.comboport.view;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.g;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import b.b;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.dashboard.view.MainActivity;
import gk.q1;
import qg.f;
import sb.c;
import sb.d;
import x2.b;

public class ComboPortSwitchActivity extends BaseActivity {
    private static final String V1 = "is_working_mode_reboot";

    /* renamed from: b2  reason: collision with root package name */
    private static final String f61901b2 = "working_mode_reboot_time";

    /* renamed from: i2  reason: collision with root package name */
    private static final String f61902i2 = "reboot_time";

    /* renamed from: v1  reason: collision with root package name */
    public static final String f61903v1 = "efficient_port";

    /* renamed from: x1  reason: collision with root package name */
    public static final String f61904x1 = "efficient_port_status";

    /* renamed from: y1  reason: collision with root package name */
    public static final String f61905y1 = "device_id";
    private q1 Q;
    private f S;
    private String W;
    private int X = -1;
    private int Y = -1;
    private String Z;

    /* renamed from: b1  reason: collision with root package name */
    private g<Intent> f61906b1;

    /* renamed from: i1  reason: collision with root package name */
    private c f61907i1;

    /* access modifiers changed from: private */
    public /* synthetic */ void A2(ActivityResult activityResult) {
        if (activityResult.c() == -1) {
            setResult(-1);
            finish();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String B2() {
        return getString(R.string.wan_port_ada_ports_vertical_position_tip, new Object[]{2, com.tplink.design.util.accessibility.g.s(getString(R.string.combo_ethernet_port), getString(R.string.combo_spf_port))});
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C2(DialogInterface dialogInterface, int i10) {
        this.S.p(this.W, this.X);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D2(DialogInterface dialogInterface, int i10) {
        this.X = this.Y;
        H2();
        dialogInterface.dismiss();
    }

    private void E2() {
        com.tplink.design.util.accessibility.g.g(this.Q.f84604d).r(new f(this));
    }

    private void F2() {
        new b(this).B(R.string.delta_device_switch, new g(this)).r(R.string.common_cancel, new h(this)).J(R.string.common_switch_port).m(this.S.j().equals(this.W) ? R.string.combo_port_switch_fap_port_message : R.string.combo_port_switch_re_port_message).O();
    }

    private void G2(TPTwoLineItemView tPTwoLineItemView) {
        TextView label;
        int i10;
        if ("wan".equals(this.Z)) {
            tPTwoLineItemView.getLabel().setVisibility(0);
            tPTwoLineItemView.getLabel().setText(R.string.advanced_wan);
            tPTwoLineItemView.getLabel().setTextColor(ContextCompat.getColor(this, nk.b.o(this)));
            label = tPTwoLineItemView.getLabel();
            i10 = R.drawable.shape_rect_label_bg;
        } else if ("lan".equals(this.Z)) {
            tPTwoLineItemView.getLabel().setVisibility(0);
            tPTwoLineItemView.getLabel().setText(R.string.advanced_lan);
            tPTwoLineItemView.getLabel().setTextColor(ContextCompat.getColor(this, nk.b.o(this)));
            label = tPTwoLineItemView.getLabel();
            i10 = R.drawable.shape_rect_combo_port_lan_bg;
        } else {
            tPTwoLineItemView.getLabel().setVisibility(8);
            return;
        }
        label.setBackgroundResource(i10);
    }

    private void H2() {
        int i10 = 0;
        this.Q.f84602b.getEndIcon().setVisibility(this.X == 0 ? 0 : 4);
        ImageView endIcon = this.Q.f84607g.getEndIcon();
        if (1 != this.X) {
            i10 = 4;
        }
        endIcon.setVisibility(i10);
    }

    private void u2() {
        if (getIntent() != null) {
            this.X = getIntent().getIntExtra(f61903v1, -1);
            this.Z = getIntent().getStringExtra(f61904x1);
            this.W = getIntent().getStringExtra("device_id");
        }
    }

    private void v2(int i10) {
        if (this.W.equals(this.S.j())) {
            Intent intent = new Intent(this, MainActivity.class);
            intent.putExtra(V1, true);
            intent.putExtra(f61901b2, i10);
            intent.addFlags(67108864);
            startActivity(intent);
            return;
        }
        Intent intent2 = new Intent(this, ComboPortRebootActivity.class);
        intent2.putExtra(f61902i2, i10);
        this.f61906b1.b(intent2);
    }

    /* access modifiers changed from: private */
    public void w2(pg.b bVar) {
        if (bVar == null) {
            com.tplink.design.dialog.b.l(this);
            return;
        }
        com.tplink.design.dialog.b.d();
        if (bVar.a() == null || bVar.a().intValue() <= 0) {
            nk.b.D(getString(R.string.common_failed), this.Q.getRoot());
            return;
        }
        com.tplink.design.dialog.b.t(this, Integer.valueOf(R.string.common_succeeded));
        v2(bVar.a().intValue());
    }

    private void x2() {
        TPTwoLineItemView tPTwoLineItemView;
        l2(R.string.common_combo_port);
        int i10 = this.X;
        H2();
        if (i10 == 0) {
            G2(this.Q.f84602b);
            tPTwoLineItemView = this.Q.f84607g;
        } else {
            G2(this.Q.f84607g);
            tPTwoLineItemView = this.Q.f84602b;
        }
        tPTwoLineItemView.getLabel().setVisibility(8);
        this.Q.f84602b.setOnClickListener(new i(this));
        this.Q.f84607g.setOnClickListener(new j(this));
        this.f61906b1 = registerForActivityResult(new b.n(), new k(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y2(View view) {
        int i10;
        if (this.f61907i1 == null) {
            this.f61907i1 = new c();
        }
        if (!this.f61907i1.b(d.b("com/tplink/tpm5/component/more/comboport/view/ComboPortSwitchActivity", "lambda$initView$0", new Object[]{view})) && (i10 = this.X) != 0) {
            this.Y = i10;
            this.X = 0;
            H2();
            F2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z2(View view) {
        if (this.f61907i1 == null) {
            this.f61907i1 = new c();
        }
        if (!this.f61907i1.b(d.b("com/tplink/tpm5/component/more/comboport/view/ComboPortSwitchActivity", "lambda$initView$1", new Object[]{view}))) {
            int i10 = this.X;
            this.Y = i10;
            if (1 != i10) {
                this.X = 1;
                H2();
                F2();
            }
        }
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        f fVar = (f) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(f.class);
        this.S = fVar;
        fVar.i().j(this, new e(this));
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable Bundle bundle) {
        q1 c10 = q1.c(getLayoutInflater());
        this.Q = c10;
        setContentView((View) c10.getRoot());
        u2();
        x2();
        E2();
    }
}
