package com.tplink.tpm5.component.more.avs.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import com.tplink.apps.network.tmp.exception.TMPException;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.tpm5.component.more.avs.repository.bo.ProductBluetoothBean;
import com.tplink.tpm5.component.more.avs.repository.bo.ProductSoundBean;
import com.tplink.tpm5.component.more.avs.repository.c;
import eg.a;
import java.util.List;
import org.jetbrains.annotations.NotNull;

public class h extends r {

    /* renamed from: u  reason: collision with root package name */
    private final f0<ProductSoundBean> f61295u = new f0<>();

    /* renamed from: v  reason: collision with root package name */
    private final f0<ProductBluetoothBean> f61296v = new f0<>();

    /* renamed from: w  reason: collision with root package name */
    private final c f61297w = ((c) t.a(this.f60585c, c.class));

    /* renamed from: x  reason: collision with root package name */
    private String f61298x;

    /* renamed from: y  reason: collision with root package name */
    private ProductSoundBean f61299y;

    /* renamed from: z  reason: collision with root package name */
    private ProductBluetoothBean f61300z;

    public h(@NotNull @NonNull Application application, m0 m0Var, com.tplink.libtpnetwork.mesh.context.c cVar) {
        super(application, m0Var, cVar);
    }

    /* access modifiers changed from: private */
    public a V0(List<a> list) {
        if (list == null) {
            return null;
        }
        for (a next : list) {
            if (next.b().equals(this.f61298x)) {
                return next;
            }
        }
        return null;
    }

    /* access modifiers changed from: private */
    public void W0(Throwable th2) {
        if (!TMPException.isCancelException(th2)) {
            this.f61296v.n(this.f61300z);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X0(ProductBluetoothBean productBluetoothBean) throws Exception {
        this.f61300z = productBluetoothBean;
        this.f61296v.n(productBluetoothBean);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y0(ProductSoundBean productSoundBean) throws Exception {
        this.f61299y = productSoundBean;
        this.f61295u.n(productSoundBean);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a1(ProductSoundBean productSoundBean) throws Exception {
        this.f61299y = productSoundBean;
        this.f61295u.n(productSoundBean);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b1(Throwable th2) throws Exception {
        if (!TMPException.isCancelException(th2)) {
            this.f61295u.n(this.f61299y);
        }
    }

    /* access modifiers changed from: private */
    /* renamed from: g1 */
    public void Z0(ProductBluetoothBean productBluetoothBean) {
        if (this.f61300z == null) {
            this.f61300z = new ProductBluetoothBean();
        }
        this.f61300z.setBluetooth(productBluetoothBean.isBluetooth());
        this.f61296v.n(this.f61300z);
    }

    public LiveData<ProductBluetoothBean> Q0() {
        return this.f61296v;
    }

    public void R0(String str) {
        this.f61297w.i(str).subscribe(new c(this));
    }

    public LiveData<ProductSoundBean> S0() {
        return this.f61295u;
    }

    public void T0(String str) {
        this.f61297w.n(str).subscribe(new e(this));
    }

    public LiveData<a> U0() {
        return r0.b(k0(), new d(this));
    }

    public void c1(ProductBluetoothBean productBluetoothBean) {
        this.f61297w.t(productBluetoothBean).L0(new f(this, productBluetoothBean), new g(this));
    }

    public void d1(ProductSoundBean productSoundBean) {
        this.f61297w.u(productSoundBean).L0(new a(this, productSoundBean), new b(this));
    }

    public void e1(String str) {
        this.f61298x = str;
    }

    public void f1() {
        W(this.f61298x, false);
    }
}
