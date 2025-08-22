package com.tplink.tpm5.component.more.wan.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import com.tplink.apps.network.manager.model.GenericNetwork;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.wan.b;
import com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType;
import com.tplink.tpm5.component.more.wan.repository.bo.IPv6InfoBean;
import com.tplink.tpm5.component.more.wan.repository.s;
import com.tplink.tpm5.component.more.workingmode.repository.j;
import com.tplink.tpm5.component.quicksetup.repository.bo.DsLiteType;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public abstract class p0<T> extends h {

    /* renamed from: i  reason: collision with root package name */
    public static final String f70833i = "********";

    /* renamed from: e  reason: collision with root package name */
    protected final s f70834e = ((s) t.a(this.f60585c, s.class));

    /* renamed from: f  reason: collision with root package name */
    protected final j f70835f = ((j) t.a(this.f60585c, j.class));

    /* renamed from: g  reason: collision with root package name */
    protected final d0<T> f70836g = new d0<>();

    /* renamed from: h  reason: collision with root package name */
    private final f0<EnumWanConnectType> f70837h = new f0<>();

    public p0(@NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean C(GenericNetwork genericNetwork) {
        return Boolean.valueOf(this.f60585c.G());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ List D(GenericNetwork genericNetwork) {
        ArrayList arrayList = new ArrayList();
        if (this.f60585c.b9()) {
            if (!this.f60585c.W4()) {
                arrayList.add(1L);
            }
            if (!this.f60585c.Y4()) {
                arrayList.add(2L);
            }
        }
        return arrayList;
    }

    public boolean A() {
        return this.f60585c.F8();
    }

    public boolean B() {
        return this.f60585c.a9();
    }

    public void E(EnumWanConnectType enumWanConnectType) {
        this.f70837h.n(enumWanConnectType);
    }

    public void F(T t10) {
        this.f70836g.n(t10);
    }

    public LiveData<Boolean> e() {
        return r0.b(this.f60585c.w(), new o0(this));
    }

    public LiveData<List<Long>> f() {
        return r0.b(this.f60585c.w(), new n0(this));
    }

    public EnumWanConnectType g(EnumWanConnectType enumWanConnectType, String str, String str2, Integer num, String str3) {
        if (EnumWanConnectType.DS_LITE.equals(enumWanConnectType) && v() && n()) {
            return DsLiteType.TRANSIX.equals(str2) ? EnumWanConnectType.DS_LITE_TRANSIX : DsLiteType.XPASS.equals(str2) ? EnumWanConnectType.DS_LITE_XPASS : DsLiteType.V6_CONNECT.equals(str2) ? EnumWanConnectType.DS_LITE_V6_CONNECT : EnumWanConnectType.DS_LITE_OTHER;
        }
        if (!EnumWanConnectType.V6_PLUS.equals(enumWanConnectType) || !v() || !A()) {
            return (!EnumWanConnectType.OCN.equals(enumWanConnectType) || !v() || !A()) ? enumWanConnectType : EnumWanConnectType.MAP_E_OCN;
        }
        boolean z10 = num == null || num.equals(3);
        return (Objects.equals(num, 2) || (z10 && b.h(str3))) ? EnumWanConnectType.MAP_E_IPV6_OPTION : (Objects.equals(num, 1) || (z10 && !b.h(str3))) ? EnumWanConnectType.MAP_E_V6_PLUS : enumWanConnectType;
    }

    public LiveData<EnumWanConnectType> h() {
        return this.f70837h;
    }

    public String i() {
        IPv6InfoBean I = this.f70834e.I();
        if (I == null || I.getIPv6WanBean() == null || I.getIPv6WanBean().getIpInfoBean() == null) {
            return null;
        }
        return I.getIPv6WanBean().getIpInfoBean().getIp();
    }

    public LiveData<T> j() {
        return this.f70836g;
    }

    public boolean k() {
        return this.f70835f.v();
    }

    public boolean l() {
        return this.f60585c.U1();
    }

    public boolean m() {
        return this.f70835f.y();
    }

    public boolean n() {
        return this.f60585c.D2();
    }

    public boolean o() {
        return this.f60585c.H3();
    }

    public boolean p() {
        return this.f70834e.a0();
    }

    public boolean q() {
        return this.f60585c.M4();
    }

    public boolean r() {
        return this.f60585c.X4();
    }

    public boolean s() {
        return this.f60585c.Z4();
    }

    public boolean t() {
        return this.f60585c.d5();
    }

    public boolean u() {
        return this.f60585c.e5();
    }

    public boolean v() {
        return ExtensionsKt.G(this.f60585c.p0());
    }

    public boolean w() {
        return this.f60585c.o0();
    }

    public boolean x() {
        return this.f70835f.z();
    }

    public boolean y() {
        return this.f70835f.A();
    }

    public boolean z() {
        return this.f60585c.P();
    }
}
