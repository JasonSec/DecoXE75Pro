package com.tplink.tpm5.component.more.voip.emergency.view;

import android.os.Bundle;
import android.view.View;
import android.widget.CompoundButton;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.EmergencyBean;
import gk.b7;
import java.util.ArrayList;
import java.util.Map;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;
import wi.a;
import xi.h;

public class EmergencyActivity extends BaseActivity {
    private static final int Z = 3;
    private int Q;
    private a S;
    private b7 W;
    private h X;
    private c Y;

    private void A2() {
        this.X.k().j(this, new f(this));
        this.X.j().j(this, new g(this));
    }

    /* access modifiers changed from: private */
    public void B2(k<EmergencyBean> kVar) {
        EmergencyBean c10 = kVar != null ? kVar.c() : null;
        if (c10 != null) {
            if (c10.getEnable() != null) {
                this.W.f80683b.getActionSwitch().setChecked(c10.getEnable().booleanValue());
            } else {
                this.W.f80683b.getActionSwitch().setChecked(false);
            }
            this.Q = c10.getNoOperationTime() != null ? c10.getNoOperationTime().intValue() : 3;
            this.W.f80690i.setContentText(this.Q + getString(R.string.home_care_antivirus_times_second));
            this.W.f80687f.setText(String.format(getString(R.string.voip_emergency_tip_text), new Object[]{Integer.valueOf(this.Q)}));
            if (c10.getNumberList() != null) {
                this.S.i(c10.getNumberList());
            }
        }
    }

    private void s2() {
        l2(R.string.voip_emergency_number);
        if (this.X.n()) {
            this.W.f80689h.getRoot().setVisibility(0);
        }
        this.W.f80683b.getActionSwitch().setOnUserCheckedChangeListener(new h(this));
        this.W.f80690i.setOnClickListener(new i(this));
        a aVar = new a(new ArrayList());
        this.S = aVar;
        aVar.g(new j(this));
        this.W.f80685d.setAdapter(this.S);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (z11) {
            if (this.X.n()) {
                onPageReadOnly(this.W.getRoot());
                this.W.f80683b.setActionChecked(!z10);
                return;
            }
            this.X.v(z10);
        }
        x2(z10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u2(View view) {
        if (this.Y == null) {
            this.Y = new c();
        }
        if (!this.Y.b(d.b("com/tplink/tpm5/component/more/voip/emergency/view/EmergencyActivity", "lambda$initView$1", new Object[]{view}))) {
            if (this.X.n()) {
                onPageReadOnly(this.W.getRoot());
            } else {
                z2(this.Q);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v2(View view) {
        if (this.Y == null) {
            this.Y = new c();
        }
        if (!this.Y.b(d.b("com/tplink/tpm5/component/more/voip/emergency/view/EmergencyActivity", "lambda$initView$2", new Object[]{view}))) {
            if (this.X.n()) {
                onPageReadOnly(this.W.getRoot());
            } else {
                y2(((Integer) view.getTag()).intValue());
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w2(Map map) {
        this.S.h(map);
    }

    private void x2(boolean z10) {
        int i10 = z10 ? 0 : 8;
        this.W.f80683b.K(z10);
        this.W.f80690i.setVisibility(i10);
        this.W.f80686e.setVisibility(i10);
        this.W.f80685d.setVisibility(i10);
        this.W.f80687f.setVisibility(i10);
    }

    private void y2(int i10) {
        AddEmergencyFragment.G3(i10).show(B0(), AddEmergencyFragment.class.getName());
    }

    private void z2(int i10) {
        OperationTimeFragment.C3(i10).show(B0(), OperationTimeFragment.class.getName());
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        this.X = (h) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(h.class);
        A2();
        s2();
        this.X.m();
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        b7 c10 = b7.c(getLayoutInflater());
        this.W = c10;
        setContentView((View) c10.getRoot());
    }
}
