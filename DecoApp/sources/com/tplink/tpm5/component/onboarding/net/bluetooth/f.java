package com.tplink.tpm5.component.onboarding.net.bluetooth;

import android.app.Application;
import android.os.Build;
import androidx.core.content.ContextCompat;
import com.tplink.libtpnetwork.exception.AppException;
import com.tplink.tpble.BLEStateReceiver;
import com.tplink.tpble.b0;
import com.tplink.tpble.c0;
import com.tplink.tpble.l;
import com.tplink.tpble.u;
import com.tplink.tpble.z;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import io.reactivex.e0;
import java.util.List;

public class f implements a {

    /* renamed from: n  reason: collision with root package name */
    private static final String f75242n = "00008881-0000-1000-8000-00805f9b34fb";

    /* renamed from: o  reason: collision with root package name */
    public static final String f75243o = "00008891-0000-1000-8000-00805f9b34fb";

    /* renamed from: p  reason: collision with root package name */
    private static final int f75244p = -1;

    /* renamed from: k  reason: collision with root package name */
    private final Application f75245k;

    /* renamed from: l  reason: collision with root package name */
    private final z f75246l = z.d();

    /* renamed from: m  reason: collision with root package name */
    private BLEStateReceiver f75247m;

    class a implements b0 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ io.reactivex.b0 f75248a;

        a(io.reactivex.b0 b0Var) {
            this.f75248a = b0Var;
        }

        public void a() {
            td.a.e(a.f75228a, "BluetoothStateReceiver connectOn");
            this.f75248a.onNext(Boolean.TRUE);
        }

        public void b() {
            td.a.e(a.f75228a, "BluetoothStateReceiver connectOff");
            this.f75248a.onNext(Boolean.FALSE);
        }
    }

    public f(Application application) {
        this.f75245k = application;
    }

    private void m(io.reactivex.b0<Boolean> b0Var) {
        if (this.f75247m == null) {
            BLEStateReceiver bLEStateReceiver = new BLEStateReceiver();
            this.f75247m = bLEStateReceiver;
            bLEStateReceiver.b(new a(b0Var));
            ExtensionsKt.T(this.f75245k, this.f75247m, BLEStateReceiver.a());
        }
    }

    private boolean n() {
        return Build.VERSION.SDK_INT >= 31;
    }

    private String o() {
        return !f() ? a.f75234g : (!n() || !g()) ? !d() ? a.f75231d : !c() ? "ERROR_CODE_LOCATION_OFF" : !b() ? "ERROR_CODE_NO_LOCATION_PERMISSION" : a.f75229b : a.f75235h;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 p(String str) throws Exception {
        return a.f75229b.equals(str) ? this.f75246l.j(this.f75245k, new u("00008881-0000-1000-8000-00805f9b34fb")) : io.reactivex.z.error((Throwable) new AppException(-1, str));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q(io.reactivex.b0 b0Var) throws Exception {
        m(b0Var);
        b0Var.b(new b(this));
    }

    /* access modifiers changed from: private */
    public void r() {
        this.f75246l.k();
    }

    /* access modifiers changed from: private */
    public void s() {
        BLEStateReceiver bLEStateReceiver = this.f75247m;
        if (bLEStateReceiver != null) {
            this.f75245k.unregisterReceiver(bLEStateReceiver);
            this.f75247m = null;
        }
    }

    public void a() {
        s();
        r();
    }

    public boolean b() {
        return ContextCompat.checkSelfPermission(this.f75245k, "android.permission.ACCESS_COARSE_LOCATION") == 0 && ContextCompat.checkSelfPermission(this.f75245k, "android.permission.ACCESS_FINE_LOCATION") == 0;
    }

    public boolean c() {
        return c0.d(this.f75245k);
    }

    public boolean d() {
        return c0.c(this.f75245k);
    }

    public io.reactivex.z<Boolean> e() {
        return io.reactivex.z.create(new e(this));
    }

    public boolean f() {
        return this.f75245k.getPackageManager().hasSystemFeature("android.hardware.bluetooth_le");
    }

    public boolean g() {
        return (n() && ContextCompat.checkSelfPermission(this.f75245k, "android.permission.BLUETOOTH_SCAN") == 0 && ContextCompat.checkSelfPermission(this.f75245k, "android.permission.BLUETOOTH_CONNECT") == 0) ? false : true;
    }

    public io.reactivex.z<List<l>> h() {
        return io.reactivex.z.just(o()).flatMap(new c(this)).doFinally(new d(this));
    }
}
