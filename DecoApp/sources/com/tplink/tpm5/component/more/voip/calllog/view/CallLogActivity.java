package com.tplink.tpm5.component.more.voip.calllog.view;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.core.view.d0;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.design.dialog.b;
import com.tplink.design.menu.TPPopupMenu;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.CallLogBean;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result.CallLogResult;
import gk.z6;
import java.util.ArrayList;
import java.util.Map;
import org.jetbrains.annotations.Nullable;
import sb.c;
import ti.d;
import ui.g;

public class CallLogActivity extends BaseActivity {
    private int Q = 0;
    private MenuItem S;
    private d W;
    private z6 X;
    private g Y;
    private c Z;

    /* access modifiers changed from: private */
    public /* synthetic */ void A2(View view) {
        if (this.Z == null) {
            this.Z = new c();
        }
        if (!this.Z.b(sb.d.b("com/tplink/tpm5/component/more/voip/calllog/view/CallLogActivity", "lambda$initView$2", new Object[]{view}))) {
            if (this.Y.o()) {
                onPageReadOnly(this.X.getRoot());
            } else {
                H2(view, ((CallLogBean) view.getTag()).getId());
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B2(DialogInterface dialogInterface, int i10) {
        w2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean C2(String str, MenuItem menuItem) {
        if (menuItem.getItemId() != R.id.menu_remove) {
            return false;
        }
        this.Y.v(str);
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D2(Boolean bool) {
        if (bool == null) {
            b.n(this, (Integer) null, (CharSequence) null);
        } else if (bool.booleanValue()) {
            b.u(this, Integer.valueOf(R.string.common_succeeded), (CharSequence) null);
        } else {
            b.d();
            nk.b.D(getString(R.string.common_failed), this.X.getRoot());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E2(Map map) {
        this.W.u(map);
    }

    private void F2(CallLogBean callLogBean) {
        CallLogInfoFragment.J3(true, callLogBean).show(B0(), CallLogInfoFragment.class.getName());
    }

    private void G2() {
        new x2.b(this).m(R.string.voip_call_log_clear_text).r(R.string.common_cancel, (DialogInterface.OnClickListener) null).B(R.string.common_clear, new a(this)).d(false).O();
    }

    private void H2(View view, String str) {
        new TPPopupMenu(this, view, R.menu.mp_menu_remove).i(d0.f9815c).l(new e(this, str)).o();
    }

    private void I2() {
        this.Y.j().j(this, new b(this));
        this.Y.k().j(this, new c(this));
        this.Y.m().j(this, new d(this));
    }

    /* access modifiers changed from: private */
    public void J2(k<CallLogResult> kVar) {
        CallLogResult c10;
        if (kVar != null && (c10 = kVar.c()) != null) {
            this.Q += c10.getAmount();
            if (c10.getCallLogList() == null || c10.getCallLogList().isEmpty()) {
                this.X.f86848b.setVisibility(0);
                this.X.f86849c.setVisibility(8);
                this.X.f86850d.getRoot().setVisibility(8);
                v2(false);
                return;
            }
            this.X.f86848b.setVisibility(8);
            this.X.f86849c.setVisibility(0);
            this.W.t(c10.getCallLogList());
            v2(true);
            this.Y.u(c10.getCallLogList());
            if (this.Y.o()) {
                this.X.f86850d.getRoot().setVisibility(0);
            }
        }
    }

    private void v2(boolean z10) {
        MenuItem menuItem = this.S;
        if (menuItem != null) {
            menuItem.setEnabled(z10);
        }
    }

    private void w2() {
        this.Y.i();
    }

    private void x2() {
        l2(R.string.voip_call_log);
        d dVar = new d(new ArrayList());
        this.W = dVar;
        dVar.r(new f(this));
        this.W.s(new g(this));
        this.W.q(new h(this));
        this.X.f86849c.setAdapter(this.W);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y2(View view) {
        if (this.Z == null) {
            this.Z = new c();
        }
        if (!this.Z.b(sb.d.b("com/tplink/tpm5/component/more/voip/calllog/view/CallLogActivity", "lambda$initView$0", new Object[]{view}))) {
            if (this.Y.o()) {
                onPageReadOnly(this.X.getRoot());
            } else {
                F2((CallLogBean) view.getTag());
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean z2(View view) {
        if (this.Y.o()) {
            onPageReadOnly(this.X.getRoot());
            return true;
        }
        H2(view, ((CallLogBean) view.getTag()).getId());
        return true;
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        this.Y = (g) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(g.class);
        I2();
        x2();
        this.Y.l(this.Q);
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.mp_menu_clear, menu);
        MenuItem findItem = menu.findItem(R.id.common_clear);
        this.S = findItem;
        findItem.setEnabled(false);
        return true;
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != R.id.common_clear) {
            return super.onOptionsItemSelected(menuItem);
        }
        if (this.Y.o()) {
            onPageReadOnly(this.X.getRoot());
            return true;
        }
        G2();
        return true;
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        z6 c10 = z6.c(getLayoutInflater());
        this.X = c10;
        setContentView((View) c10.getRoot());
    }
}
