package com.tplink.tpm5.component.core.lifecycle;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import androidx.lifecycle.i0;
import com.tplink.apps.network.manager.context.NetworkConnectionResult;
import com.tplink.apps.network.manager.exception.NetworkConnectException;
import com.tplink.design.dialog.b;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.MeshNetworkManager;
import com.tplink.libtpnetwork.mesh.repository.s1;
import com.tplink.libtpnetwork.utils.j;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.lifecycle.e;
import com.tplink.tpm5.component.account.login.view.LoginActivity;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.analysis.bean.ConnectResultType;
import com.tplink.tpm5.component.analysis.bean.ConnectionType;
import com.tplink.tpm5.component.analysis.bean.NetworkReconnectAnalysisBean;
import com.tplink.tpm5.component.analysis.bean.ReconnectType;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.dashboard.view.MainActivity;
import io.reactivex.disposables.a;
import ol.g;

public class d0 {

    /* renamed from: l  reason: collision with root package name */
    public static final int f60605l = 1;

    /* renamed from: m  reason: collision with root package name */
    public static final int f60606m = 2;

    /* renamed from: n  reason: collision with root package name */
    public static final int f60607n = 3;

    /* renamed from: o  reason: collision with root package name */
    private static final String f60608o = "MeshNetworkConnectionWatchdog";

    /* renamed from: a  reason: collision with root package name */
    private final e f60609a;

    /* renamed from: b  reason: collision with root package name */
    private final s1 f60610b;

    /* renamed from: c  reason: collision with root package name */
    private final a f60611c = new a();

    /* renamed from: d  reason: collision with root package name */
    private volatile boolean f60612d = false;

    /* renamed from: e  reason: collision with root package name */
    private boolean f60613e = false;

    /* renamed from: f  reason: collision with root package name */
    private boolean f60614f = false;

    /* renamed from: g  reason: collision with root package name */
    private boolean f60615g = false;

    /* renamed from: h  reason: collision with root package name */
    private Intent f60616h = null;

    /* renamed from: i  reason: collision with root package name */
    private long f60617i = -1;

    /* renamed from: j  reason: collision with root package name */
    private ReconnectType f60618j = null;

    /* renamed from: k  reason: collision with root package name */
    private ConnectResultType f60619k = null;

    public d0(e eVar, c cVar) {
        this.f60609a = eVar;
        this.f60610b = (s1) t.a(cVar, s1.class);
        cVar.h().j(i0.h(), new q(this));
        cVar.v().j(i0.h(), new r(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B(Boolean bool) {
        this.f60612d = bool == null || bool.booleanValue();
        if (bool == null) {
            t();
        } else if (Boolean.TRUE.equals(bool)) {
            this.f60611c.e();
        } else {
            this.f60609a.o((c) this.f60610b.getNetworkContext());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C(NetworkConnectionResult networkConnectionResult) {
        Activity p10 = e.p();
        if ((networkConnectionResult == NetworkConnectionResult.UNREACHABLE || networkConnectionResult == NetworkConnectionResult.INTERNET_UNAVAILABLE) && p10 != null && !(p10 instanceof MainActivity) && e.q()) {
            I();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D(DialogInterface dialogInterface, int i10) {
        o(true);
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E(DialogInterface dialogInterface, int i10) {
        ((c) this.f60610b.getNetworkContext()).j0(NetworkConnectionResult.FORCED_OFFLINE);
        r(1);
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F(DialogInterface dialogInterface) {
        this.f60614f = false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G(DialogInterface dialogInterface) {
        this.f60615g = false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H(DialogInterface dialogInterface, int i10) {
        r(2);
        dialogInterface.dismiss();
    }

    private void K() {
        if (!this.f60614f) {
            b.d();
            Activity p10 = e.p();
            if (p10 == null || p10.isDestroyed() || p10.isFinishing()) {
                ((c) this.f60610b.getNetworkContext()).j0(NetworkConnectionResult.FORCED_OFFLINE);
                r(1);
                return;
            }
            this.f60614f = true;
            new x2.b(p10).J(R.string.dialog_forced_offline_title).m(R.string.dialog_forced_offline_message).B(R.string.common_manage, new a0(this)).r(R.string.common_cancel, new b0(this)).d(false).y(new c0(this)).O();
        }
    }

    private void L() {
        Activity p10;
        if (!this.f60615g && (p10 = e.p()) != null) {
            this.f60615g = true;
            new x2.b(p10).m(R.string.dashboard_network_deleted_notice).B(R.string.common_ok, new y(this)).d(false).y(new z(this)).O();
        }
    }

    private void M() {
        if (!this.f60613e) {
            this.f60613e = true;
            Activity p10 = e.p();
            if (p10 == null || p10.isDestroyed() || p10.isFinishing()) {
                r(1);
            } else {
                b.n(p10, Integer.valueOf(R.string.dashboard_network_reacquiring_network), (CharSequence) null);
            }
        }
    }

    private void N() {
        ReconnectType reconnectType;
        ConnectResultType connectResultType;
        long j10 = this.f60617i;
        if (j10 != -1 && (reconnectType = this.f60618j) != null && (connectResultType = this.f60619k) != null) {
            NetworkReconnectAnalysisBean networkReconnectAnalysisBean = new NetworkReconnectAnalysisBean(reconnectType, (ConnectionType) null, j10, connectResultType);
            networkReconnectAnalysisBean.setConnectionType(((c) this.f60610b.getNetworkContext()).G() ? ConnectionType.PASSTHROUGH : ConnectionType.SSH2);
            sk.c.k().v(a.b.f59312s, a.C0470a.V0, rd.b.a().z(networkReconnectAnalysisBean));
        }
    }

    private void o(boolean z10) {
        ((MeshNetworkManager) com.tplink.apps.network.cloud.c.a(((c) this.f60610b.getNetworkContext()).g(), MeshNetworkManager.class)).J2((c) this.f60610b.getNetworkContext(), z10 ? null : p()).R(new p(this, z10)).r0(io.reactivex.android.schedulers.a.c()).L(new u(this)).N(new v(this)).L0(new w(this), new x(this));
    }

    private g<io.reactivex.disposables.b> p() {
        return new s(this);
    }

    /* access modifiers changed from: private */
    public void q() {
        if (this.f60613e) {
            b.d();
            this.f60613e = false;
        }
    }

    private void r(int i10) {
        Activity p10 = e.p();
        if (p10 != null) {
            Intent intent = new Intent(p10, MainActivity.class);
            intent.putExtra("auto_reconnect_result", i10);
            intent.addFlags(67108864);
            if (e.q()) {
                p10.startActivity(intent);
            } else {
                this.f60616h = intent;
            }
        }
    }

    private void s() {
        Activity p10 = e.p();
        if (p10 != null) {
            Intent intent = new Intent(p10, LoginActivity.class);
            intent.addFlags(32768);
            if (e.q()) {
                u(p10, intent);
                p.t().o0(a.d.f59576p);
                return;
            }
            this.f60616h = intent;
        }
    }

    private void t() {
        this.f60612d = true;
        this.f60611c.e();
        K();
    }

    private void u(Activity activity, Intent intent) {
        androidx.appcompat.app.c h10 = b.h(activity, Integer.valueOf(R.string.account_login_fail_tip), (CharSequence) null, Integer.valueOf(R.drawable.svg_account_login_fail));
        if (h10 != null) {
            h10.setOnDismissListener(new t(activity, intent));
        }
    }

    /* access modifiers changed from: private */
    public void v(Throwable th2) {
        td.a.h(f60608o, th2, "", new Object[0]);
        this.f60617i = System.currentTimeMillis() - this.f60617i;
        this.f60619k = ConnectResultType.FAIL;
        q();
        if (th2 instanceof NetworkConnectException) {
            if (((NetworkConnectException) th2).getErrCode() == 8) {
                L();
            }
        } else if (j.i(th2)) {
            s();
        }
    }

    /* access modifiers changed from: private */
    public void w() {
        this.f60617i = System.currentTimeMillis() - this.f60617i;
        q();
        this.f60619k = ConnectResultType.SUCCESS;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x(boolean z10, io.reactivex.disposables.b bVar) throws Exception {
        this.f60612d = false;
        this.f60611c.e();
        this.f60611c.b(bVar);
        if (z10) {
            p().accept(bVar);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y() throws Exception {
        N();
        this.f60609a.o((c) this.f60610b.getNetworkContext());
        this.f60611c.e();
        q();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z(io.reactivex.disposables.b bVar) throws Exception {
        this.f60618j = ReconnectType.ENTER_BACKGROUND;
        this.f60617i = System.currentTimeMillis();
    }

    public void I() {
        td.a.B(f60608o, "monitor " + this.f60612d);
        if (this.f60612d) {
            this.f60611c.e();
            return;
        }
        Activity p10 = e.p();
        if (p10 != null) {
            if (this.f60616h != null) {
                td.a.B(f60608o, "monitor startActivity");
                if (this.f60616h.getComponent() == null || !LoginActivity.class.getName().equals(this.f60616h.getComponent().getClassName())) {
                    p10.startActivity(this.f60616h);
                } else {
                    u(p10, this.f60616h);
                }
                this.f60616h = null;
            } else if (this.f60611c.g() <= 0) {
                td.a.B(f60608o, "autoConnectNetwork");
                o(true);
            }
        }
    }

    public void J() {
        td.a.B(f60608o, "MeshNetworkConnectionWatchdog reset");
        ((c) this.f60610b.getNetworkContext()).v().p(i0.h());
        ((c) this.f60610b.getNetworkContext()).h().p(i0.h());
        this.f60611c.e();
    }
}
