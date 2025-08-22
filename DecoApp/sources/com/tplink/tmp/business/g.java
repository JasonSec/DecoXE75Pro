package com.tplink.tmp.business;

import com.tplink.apps.network.kasa.base.devices.AbstractSmartDevice;
import com.tplink.tmp.exception.TPGeneralNetworkException;
import io.reactivex.annotations.NonNull;
import io.reactivex.e0;
import io.reactivex.z;
import java.util.Arrays;

public abstract class g {

    /* renamed from: e  reason: collision with root package name */
    private static final String f57794e = "AppBusinessLayer";

    /* renamed from: f  reason: collision with root package name */
    public static final short f57795f = 0;

    /* renamed from: a  reason: collision with root package name */
    private final Byte f57796a;

    /* renamed from: b  reason: collision with root package name */
    private final Byte f57797b;

    /* renamed from: c  reason: collision with root package name */
    private final b f57798c;

    /* renamed from: d  reason: collision with root package name */
    private a f57799d;

    public interface a {
        void a(Throwable th2);
    }

    public interface b {
        z<byte[]> a(byte[] bArr);

        void b(g gVar);

        void close();

        void reset();
    }

    protected g(byte b10, byte b11, @NonNull b bVar) {
        this.f57796a = Byte.valueOf(b10);
        this.f57797b = Byte.valueOf(b11);
        this.f57798c = bVar;
        bVar.b(this);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Boolean j(short s10, byte[] bArr) throws Exception {
        return Boolean.valueOf(s10 == 0 && bArr == null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 k(short s10, byte[] bArr, Boolean bool) throws Exception {
        return Boolean.TRUE.equals(bool) ? this.f57798c.a((byte[]) null).map(new e(this)) : v(o(s10, bArr));
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ byte[] l(ze.b bVar) throws Exception {
        return bVar.b() == null ? new byte[0] : bVar.b();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ ze.b m(ze.b bVar) throws Exception {
        if (bVar.a() == null) {
            bVar.d(new ze.a(this.f57796a.byteValue(), this.f57797b.byteValue()));
        }
        return bVar;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 n(ze.b bVar) throws Exception {
        byte[] c10 = bVar.c();
        if (com.tplink.tmp.util.a.a(0)) {
            com.tplink.tmp.util.a.b(0, f57794e, "sendAppBusinessPacket：" + Arrays.toString(c10));
        }
        return this.f57798c.a(c10);
    }

    private void q(Throwable th2, boolean z10) {
        if (this.f57799d == null) {
            return;
        }
        if (z10 || !TPGeneralNetworkException.isConnectableRetryException(th2)) {
            this.f57799d.a(th2);
        }
    }

    private z<ze.b> s(ze.b bVar) {
        return z.fromCallable(new d(this, bVar));
    }

    /* access modifiers changed from: private */
    public ze.b x(byte[] bArr) throws AppBusinessLayerException {
        if (com.tplink.tmp.util.a.a(0)) {
            com.tplink.tmp.util.a.b(0, f57794e, "verifyBusinessDataResult：" + Arrays.toString(bArr));
        }
        if (bArr.length >= 2) {
            ze.b bVar = new ze.b(bArr);
            if (this.f57796a.byteValue() != bVar.a().a()) {
                t();
                throw new AppBusinessLayerException(-3000);
            } else if (this.f57797b.byteValue() == bVar.a().b()) {
                return p(bVar);
            } else {
                t();
                throw new AppBusinessLayerException(-3001);
            }
        } else {
            throw new AppBusinessLayerException(-3002);
        }
    }

    public void g() {
        com.tplink.tmp.util.a.b(2, f57794e, "close");
        this.f57798c.close();
    }

    public Byte h() {
        return this.f57796a;
    }

    public Byte i() {
        return this.f57797b;
    }

    /* access modifiers changed from: protected */
    public abstract ze.b o(short s10, byte[] bArr);

    /* access modifiers changed from: protected */
    public ze.b p(ze.b bVar) throws AppBusinessLayerException {
        return bVar;
    }

    public z<byte[]> r(short s10, byte[] bArr) {
        return z.fromCallable(new a(s10, bArr)).flatMap(new b(this, s10, bArr)).map(new c()).subscribeOn(io.reactivex.schedulers.b.d());
    }

    public void t() {
        com.tplink.tmp.util.a.b(2, f57794e, AbstractSmartDevice.RESET_DEVICE);
        this.f57798c.reset();
    }

    public void u(Throwable th2) {
        q(th2, false);
        t();
    }

    /* access modifiers changed from: protected */
    public final z<ze.b> v(ze.b bVar) {
        return s(bVar).flatMap(new f(this)).map(new e(this));
    }

    public void w(a aVar) {
        this.f57799d = aVar;
    }
}
