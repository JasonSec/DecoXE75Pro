package com.tplink.tpm5.component.more.cpe.viewmodel;

import android.app.Application;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import com.tplink.apps.network.tdp.TDPNetworkService;
import com.tplink.apps.network.tdp.bean.TDPMeshDevice;
import com.tplink.apps.network.tmp.exception.TMPException;
import com.tplink.libtpnetwork.exception.AppException;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent2;
import com.tplink.libtpwifi.d;
import com.tplink.libtpwifi.l;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.analysis.bean.SaveResultType;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.cpe.repository.q;
import io.reactivex.g;
import io.reactivex.z;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.ProtocolException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import org.jetbrains.annotations.NotNull;
import xd.b;

public class z0 extends h {

    /* renamed from: k  reason: collision with root package name */
    public static final String f62308k = "com.tplink.tpm5.component.more.cpe.viewmodel.z0";

    /* renamed from: l  reason: collision with root package name */
    public static final int f62309l = 1;

    /* renamed from: m  reason: collision with root package name */
    public static final int f62310m = 2;

    /* renamed from: n  reason: collision with root package name */
    public static final int f62311n = 3;

    /* renamed from: o  reason: collision with root package name */
    public static final int f62312o = -1;

    /* renamed from: p  reason: collision with root package name */
    public static final int f62313p = -2;

    /* renamed from: q  reason: collision with root package name */
    public static final int f62314q = -3;

    /* renamed from: r  reason: collision with root package name */
    private static final String f62315r = "/ISPProfile/";

    /* renamed from: s  reason: collision with root package name */
    private static final String f62316s = "isp-profile-update.zip";

    /* renamed from: t  reason: collision with root package name */
    private static final String f62317t = "deco-android.tp-link.com";

    /* renamed from: e  reason: collision with root package name */
    private final String f62318e = (getApplication().getApplicationContext().getCacheDir().getAbsolutePath() + f62315r);

    /* renamed from: f  reason: collision with root package name */
    private final SingleLiveEvent2<Integer> f62319f = new SingleLiveEvent2<>();

    /* renamed from: g  reason: collision with root package name */
    private q f62320g = ((q) t.a(this.f60585c, t()));

    /* renamed from: h  reason: collision with root package name */
    private c f62321h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f62322i = false;

    /* renamed from: j  reason: collision with root package name */
    private volatile boolean f62323j = true;

    public z0(@NotNull @NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ g A(boolean z10, String str, Boolean bool) throws Exception {
        if (!Boolean.TRUE.equals(bool) && !z10) {
            throw new AppException(-3);
        } else if (this.f62320g.Q() > l(str)) {
            String m10 = m();
            if (!b.i(m10)) {
                return this.f62320g.S0(false, m10);
            }
            throw new AppException(-2);
        } else {
            throw new AppException(3);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B(io.reactivex.disposables.b bVar) throws Exception {
        this.f62319f.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C() throws Exception {
        this.f62321h = (c) this.f62320g.getNetworkContext();
        this.f62319f.n(2);
        I(2);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D(Throwable th2) throws Exception {
        if (TMPException.isCancelException(th2)) {
            return;
        }
        if (th2 instanceof AppException) {
            AppException appException = (AppException) th2;
            this.f62319f.n(Integer.valueOf(appException.getErrCode()));
            I(appException.getErrCode());
            return;
        }
        this.f62319f.n(-2);
        I(-2);
    }

    private void H(boolean z10) {
        sk.c.k().v(a.b.H, this.f62322i ? a.C0470a.D1 : this.f60585c.q6() ? a.C0470a.E1 : a.C0470a.F1, (z10 ? SaveResultType.SUCCESS : SaveResultType.FAIL).name());
    }

    private void I(int i10) {
        if (i10 == -2) {
            J(false);
        } else if (i10 == -1) {
            H(false);
        } else if (i10 == 1) {
            H(true);
        } else if (i10 == 2) {
            J(true);
        }
    }

    private void J(boolean z10) {
        sk.c.k().v(a.b.H, this.f62322i ? a.C0470a.G1 : a.C0470a.H1, (z10 ? SaveResultType.SUCCESS : SaveResultType.FAIL).name());
    }

    private int l(String str) {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException e10) {
            td.a.i(e10, "", new Object[0]);
            return -1;
        }
    }

    private String m() {
        FileInputStream fileInputStream;
        String str = null;
        try {
            fileInputStream = new FileInputStream(this.f62318e + f62316s);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[4096];
            while (true) {
                int read = fileInputStream.read(bArr);
                if (read == -1) {
                    break;
                }
                byteArrayOutputStream.write(bArr, 0, read);
            }
            str = xd.a.f(byteArrayOutputStream.toByteArray());
            byteArrayOutputStream.close();
            fileInputStream.close();
        } catch (IOException e10) {
            td.a.i(e10, "", new Object[0]);
        } catch (Throwable th2) {
            th.addSuppressed(th2);
        }
        return str;
        throw th;
    }

    private z<Boolean> n(String str) {
        String str2 = f62308k;
        td.a.e(str2, "connectNetworkDevice wifiSSID = " + s(str));
        td.a.e(str2, "connectNetworkDevice getCurrentSSid() = " + s(p()));
        return (str == null || (Build.VERSION.SDK_INT >= 29 && d.f57313a.equals(p()))) ? TDPNetworkService.f44820a.p1(getApplication(), str, 6).filter(new x0(this)).flatMap(new y0()).defaultIfEmpty(Boolean.FALSE) : z.just(Boolean.valueOf(str.equals(p())));
    }

    private String s(String str) {
        return b.i(str) ? str : xd.a.r(str);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean v(TDPMeshDevice tDPMeshDevice) throws Exception {
        return TextUtils.equals(tDPMeshDevice.getDeviceId(), this.f60585c.C());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x(org.reactivestreams.q qVar) throws Exception {
        this.f62319f.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y(boolean z10, String str, Boolean bool) throws Exception {
        if (!this.f62323j) {
            this.f62323j = true;
        }
        if (z10) {
            F(true, (String) null, str);
        } else {
            this.f62319f.n(1);
        }
        I(1);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z(Throwable th2) throws Exception {
        this.f62323j = !(th2 instanceof ProtocolException) && !(th2 instanceof UnknownHostException) && !(th2 instanceof SocketException) && !(th2 instanceof SocketTimeoutException);
        this.f62319f.n(-1);
        I(-1);
    }

    public void E(String str, String str2) {
        F(false, str, str2);
    }

    public void F(boolean z10, String str, String str2) {
        n(str).flatMapCompletable(new t0(this, z10, str2)).R(new u0(this)).L0(new v0(this), new w0(this));
    }

    public void G(c cVar) {
        this.f60585c = cVar;
        this.f62320g = (q) t.a(cVar, q.class);
    }

    public void o(boolean z10, String str) {
        this.f62320g.B(com.tplink.tpm5.b.f21609t, this.f62318e + f62316s, f62317t).m6(io.reactivex.schedulers.b.d()).g2(new q0(this)).h6(new r0(this, z10, str), new s0(this));
    }

    public String p() {
        String t10 = l.s().t();
        return t10 != null ? t10.replace("\"", "") : "";
    }

    public c q() {
        return this.f62321h;
    }

    public LiveData<Integer> r() {
        return this.f62319f;
    }

    /* access modifiers changed from: protected */
    public Class<? extends q> t() {
        return q.class;
    }

    public boolean u() {
        return this.f60585c.q6() && this.f62323j;
    }
}
