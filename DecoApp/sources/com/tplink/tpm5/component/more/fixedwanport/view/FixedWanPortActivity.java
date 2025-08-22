package com.tplink.tpm5.component.more.fixedwanport.view;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.fixedwanport.repository.bo.FixedWanPortBean;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import com.tplink.tpm5.util.spannable.d;
import gk.c3;
import hh.o;
import nk.b;
import sb.c;

public class FixedWanPortActivity extends BaseActivity {
    private c3 Q;
    private o S;
    private c W;

    private void A2() {
        FixedWanPortFragment.R3(2).show(B0(), FixedWanPortFragment.class.getName());
    }

    private void B2() {
        this.S.u().j(this, new m(this));
        this.S.y().j(this, new n(this));
    }

    private void C2(boolean z10) {
        int i10;
        TextView textView;
        int i11 = 0;
        if (this.S.C()) {
            this.Q.f80918g.getRoot().setVisibility(0);
            this.Q.f80917f.setVisibility(8);
            return;
        }
        if (this.S.E()) {
            this.Q.f80917f.setText(d.H().p(this, R.string.advanced_feature_local_connection_un_support_tdp_ver_hint, getString(R.string.common_update_now), true, b.r(this), b.u(this), new k(this)));
            this.Q.f80917f.setMovementMethod(d.H().I());
        } else {
            if (this.S.G()) {
                textView = this.Q.f80917f;
                i10 = R.string.advanced_feature_disable_hint;
            } else {
                textView = this.Q.f80917f;
                i10 = R.string.advanced_feature_manager_disable_hint;
            }
            textView.setText(i10);
        }
        this.Q.f80917f.setVisibility(z10 ? 8 : 0);
        TPConstraintCardView tPConstraintCardView = this.Q.f80913b;
        if (!z10) {
            i11 = 8;
        }
        tPConstraintCardView.setVisibility(i11);
        this.Q.f80918g.getRoot().setVisibility(8);
        this.Q.f80914c.setClickable(z10);
        this.Q.f80914c.setEnabled(z10);
        this.Q.f80920i.setClickable(z10);
        this.Q.f80920i.setEnabled(z10);
    }

    /* access modifiers changed from: private */
    public void D2(FixedWanPortBean fixedWanPortBean) {
        if (fixedWanPortBean != null) {
            int size = fixedWanPortBean.getPortList() == null ? 2 : fixedWanPortBean.getPortList().size();
            this.Q.f80919h.setImageResource(this.S.w(size));
            this.Q.f80920i.setTitleText(t2(fixedWanPortBean.getFixedWanPortValue(), size));
            this.Q.f80916e.setVisibility(0);
            z2(size);
        }
    }

    private String s2(int i10) {
        StringBuilder sb2 = new StringBuilder();
        int i11 = 0;
        while (i11 < i10) {
            int i12 = i11 + 1;
            sb2.append(getString(R.string.iptv_port_select_title, new Object[]{Integer.valueOf(i12)}));
            if (i11 < i10 - 1) {
                sb2.append(", ");
            }
            i11 = i12;
        }
        return sb2.toString();
    }

    private String t2(int i10, int i11) {
        if (i10 < 0 || i10 >= i11) {
            return null;
        }
        return getString(R.string.iptv_port_select_title, new Object[]{Integer.valueOf(i10 + 1)});
    }

    private void u2() {
        l2(R.string.advanced_fixed_wan_port);
        this.Q.f80914c.setOnClickListener(new o(this));
        z2(2);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v2(View view) {
        if (this.W == null) {
            this.W = new c();
        }
        if (!this.W.b(sb.d.b("com/tplink/tpm5/component/more/fixedwanport/view/FixedWanPortActivity", "lambda$initView$0", new Object[]{view}))) {
            if (this.S.C()) {
                onPageReadOnly(this.Q.getRoot());
            } else {
                A2();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String w2(int i10) {
        if (this.S.D()) {
            return getString(R.string.wan_port_ada_ports_horizontal_position_tip, new Object[]{Integer.valueOf(i10), s2(i10)});
        }
        return getString(R.string.wan_port_ada_ports_vertical_position_tip, new Object[]{Integer.valueOf(i10), s2(i10)});
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x2(Boolean bool) {
        C2(bool != null && bool.booleanValue());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y2(View view) {
        ExtensionsKt.w(this);
    }

    private void z2(int i10) {
        g.g(this.Q.f80919h).r(new l(this, i10));
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.S = (o) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(o.class);
        u2();
        B2();
        this.S.t();
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable Bundle bundle) {
        c3 c10 = c3.c(getLayoutInflater());
        this.Q = c10;
        setContentView((View) c10.getRoot());
    }
}
