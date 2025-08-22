package com.tplink.tpm5.component.more.internetbackup.view;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.analysis.bean.InternetBackupAnalysisBean;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.hybridmesh.view.HybridMeshActivity;
import com.tplink.tpm5.component.more.internetbackup.viewmodel.d;
import com.tplink.tpm5.component.more.workingmode.view.BackupActivity;
import gk.j3;
import nk.b;
import sb.c;

public class InternetBackupModeActivity extends BaseActivity<j3> {
    private d Q;
    private c S;

    /* access modifiers changed from: private */
    public /* synthetic */ void A2(View view) {
        if (this.S == null) {
            this.S = new c();
        }
        if (!this.S.b(sb.d.b("com/tplink/tpm5/component/more/internetbackup/view/InternetBackupModeActivity", "lambda$initView$2", new Object[]{view}))) {
            K1(InternetBackupActivity.class);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String B2() {
        String[] strArr = new String[3];
        strArr[0] = ((j3) this.J).f82811c.getTitle().getText().toString();
        strArr[1] = ((j3) this.J).f82810b.isSelected() ? ((j3) this.J).f82811c.getLabel().getText().toString() : "";
        strArr[2] = ((j3) this.J).f82811c.getContent().getText().toString();
        return g.s(strArr);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String C2() {
        String[] strArr = new String[3];
        strArr[0] = ((j3) this.J).f82817i.getTitle().getText().toString();
        strArr[1] = ((j3) this.J).f82816h.isSelected() ? ((j3) this.J).f82817i.getLabel().getText().toString() : "";
        strArr[2] = ((j3) this.J).f82817i.getContent().getText().toString();
        return g.s(strArr);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String D2() {
        String[] strArr = new String[3];
        strArr[0] = ((j3) this.J).f82814f.getTitle().getText().toString();
        strArr[1] = ((j3) this.J).f82813e.isSelected() ? ((j3) this.J).f82814f.getLabel().getText().toString() : "";
        strArr[2] = ((j3) this.J).f82814f.getContent().getText().toString();
        return g.s(strArr);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E2(Boolean bool) {
        if (Boolean.TRUE.equals(bool)) {
            I2(true, false, false);
            this.Q.q(InternetBackupAnalysisBean.BACKUP_MODE_CPE);
            return;
        }
        ((j3) this.J).f82811c.setLabelText((String) null);
        ((j3) this.J).f82810b.setSelected(false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F2(Boolean bool) {
        if (Boolean.TRUE.equals(bool)) {
            I2(false, true, false);
            this.Q.q(InternetBackupAnalysisBean.BACKUP_MODE_HYBRID_MESH);
            return;
        }
        ((j3) this.J).f82817i.setLabelText((String) null);
        ((j3) this.J).f82816h.setSelected(false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G2(Boolean bool) {
        if (Boolean.TRUE.equals(bool)) {
            I2(false, false, true);
            this.Q.q(InternetBackupAnalysisBean.BACKUP_MODE_HOTSPOT);
            return;
        }
        ((j3) this.J).f82814f.setLabelText((String) null);
        ((j3) this.J).f82813e.setSelected(false);
    }

    private void H2() {
        this.Q.f().j(this, new g2(this));
        this.Q.h().j(this, new h2(this));
        this.Q.i().j(this, new i2(this));
    }

    private void I2(boolean z10, boolean z11, boolean z12) {
        if (z10) {
            ((j3) this.J).f82811c.setLabelText((int) R.string.common_enabled);
            ((j3) this.J).f82810b.setSelected(true);
        } else {
            ((j3) this.J).f82811c.setLabelText((String) null);
            ((j3) this.J).f82810b.setSelected(false);
        }
        TPTwoLineItemView tPTwoLineItemView = ((j3) this.J).f82817i;
        if (z11) {
            tPTwoLineItemView.setLabelText((int) R.string.common_enabled);
            ((j3) this.J).f82816h.setSelected(true);
        } else {
            tPTwoLineItemView.setLabelText((String) null);
            ((j3) this.J).f82816h.setSelected(false);
        }
        TPTwoLineItemView tPTwoLineItemView2 = ((j3) this.J).f82814f;
        if (z12) {
            tPTwoLineItemView2.setLabelText((int) R.string.common_enabled);
            ((j3) this.J).f82813e.setSelected(true);
            return;
        }
        tPTwoLineItemView2.setLabelText((String) null);
        ((j3) this.J).f82813e.setSelected(false);
    }

    private void x2() {
        if (this.Q.j()) {
            ((j3) this.J).f82810b.setVisibility(0);
            ((j3) this.J).f82810b.setOnClickListener(new a2(this));
            ((j3) this.J).f82811c.setTitleText("lte".equals(this.Q.g()) ? R.string.working_mode_backup_lte : R.string.working_mode_backup_5g);
            ((j3) this.J).f82811c.getContent().setSingleLine(false);
        } else {
            ((j3) this.J).f82810b.setVisibility(8);
        }
        ((j3) this.J).f82811c.getLabel().setTextColor(ContextCompat.getColor(this, b.o(this)));
        ((j3) this.J).f82811c.getLabel().setBackgroundResource(R.drawable.shape_rect_label_primary_bg);
        if (this.Q.k()) {
            ((j3) this.J).f82816h.setVisibility(0);
            ((j3) this.J).f82816h.setOnClickListener(new b2(this));
            ((j3) this.J).f82817i.getContent().setSingleLine(false);
        } else {
            ((j3) this.J).f82816h.setVisibility(8);
        }
        ((j3) this.J).f82817i.getLabel().setTextColor(ContextCompat.getColor(this, b.o(this)));
        ((j3) this.J).f82817i.getLabel().setBackgroundResource(R.drawable.shape_rect_label_primary_bg);
        if (this.Q.l()) {
            ((j3) this.J).f82813e.setVisibility(0);
            ((j3) this.J).f82813e.setOnClickListener(new c2(this));
            ((j3) this.J).f82814f.getContent().setSingleLine(false);
        } else {
            ((j3) this.J).f82813e.setVisibility(8);
        }
        ((j3) this.J).f82814f.getLabel().setTextColor(ContextCompat.getColor(this, b.o(this)));
        ((j3) this.J).f82814f.getLabel().setBackgroundResource(R.drawable.shape_rect_label_primary_bg);
        boolean q10 = g.q(this);
        g.g(((j3) this.J).f82821m).t();
        ((j3) this.J).f82810b.setFocusable(q10);
        ((j3) this.J).f82810b.setFocusableInTouchMode(q10);
        g.g(((j3) this.J).f82810b).g().r(new d2(this));
        ((j3) this.J).f82816h.setFocusable(q10);
        ((j3) this.J).f82816h.setFocusableInTouchMode(q10);
        g.g(((j3) this.J).f82816h).g().r(new e2(this));
        ((j3) this.J).f82813e.setFocusable(q10);
        ((j3) this.J).f82813e.setFocusableInTouchMode(q10);
        g.g(((j3) this.J).f82813e).g().r(new f2(this));
        T t10 = this.J;
        g.x(((j3) t10).f82823o.f22378b, ((j3) t10).f82821m);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y2(View view) {
        if (this.S == null) {
            this.S = new c();
        }
        if (!this.S.b(sb.d.b("com/tplink/tpm5/component/more/internetbackup/view/InternetBackupModeActivity", "lambda$initView$0", new Object[]{view}))) {
            K1(BackupActivity.class);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z2(View view) {
        if (this.S == null) {
            this.S = new c();
        }
        if (!this.S.b(sb.d.b("com/tplink/tpm5/component/more/internetbackup/view/InternetBackupModeActivity", "lambda$initView$1", new Object[]{view}))) {
            K1(HybridMeshActivity.class);
        }
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.Q = (d) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(d.class);
        x2();
        H2();
        this.Q.p();
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: w2 */
    public j3 t1(@Nullable Bundle bundle) {
        return j3.c(getLayoutInflater());
    }
}
