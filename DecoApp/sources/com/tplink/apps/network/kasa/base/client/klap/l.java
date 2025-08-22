package com.tplink.apps.network.kasa.base.client.klap;

import android.text.TextUtils;
import com.tplink.apps.network.kasa.base.client.TPDeviceResponse;
import com.tplink.apps.network.kasa.base.devices.DeviceFactory;
import com.tplink.apps.network.kasa.base.devices.SmartDevice;
import com.tplink.apps.network.kasa.base.devices.common.AccountSyncRequest;
import com.tplink.apps.network.kasa.base.protocol.IOTRequest;
import com.tplink.apps.network.kasa.base.protocol.IOTResponse;
import com.tplink.apps.network.kasa.base.response.IOTResponseHandler;
import com.tplink.apps.network.kasa.bean.DeviceContextImpl;
import com.tplink.apps.network.kasa.bean.IOTContextImpl;
import com.tplink.apps.network.kasa.util.g;
import com.tplink.cloud.core.https.d;
import io.netty.handler.codec.http.HttpHeaders;
import io.reactivex.annotations.NonNull;
import io.reactivex.e0;
import io.reactivex.z;
import java.nio.charset.StandardCharsets;
import okhttp3.c0;
import okhttp3.x;
import ol.o;
import org.apache.commons.codec.DecoderException;
import org.jetbrains.annotations.NotNull;
import qa.c;
import retrofit2.s;

public class l extends com.tplink.apps.network.kasa.base.client.a {
    /* access modifiers changed from: private */

    /* renamed from: s  reason: collision with root package name */
    public static final String f44107s = "l";

    /* renamed from: t  reason: collision with root package name */
    public static final int f44108t = 80;

    /* renamed from: u  reason: collision with root package name */
    private static final int f44109u = 3;

    /* renamed from: v  reason: collision with root package name */
    private static final String f44110v = "HAND_SHAKE_ERROR_1";

    /* renamed from: w  reason: collision with root package name */
    private static final String f44111w = "HAND_SHAKE_ERROR_2";

    /* renamed from: x  reason: collision with root package name */
    public static final String f44112x = "kasa@tp-link.net";

    /* renamed from: y  reason: collision with root package name */
    public static final String f44113y = "kasaSetup";

    /* renamed from: d  reason: collision with root package name */
    private final String f44114d = "multipart/form-data";

    /* renamed from: e  reason: collision with root package name */
    private c f44115e;

    /* renamed from: f  reason: collision with root package name */
    private n f44116f;

    /* renamed from: g  reason: collision with root package name */
    private pa.a f44117g;

    /* renamed from: h  reason: collision with root package name */
    private String f44118h;

    /* renamed from: i  reason: collision with root package name */
    private byte[] f44119i;

    /* renamed from: j  reason: collision with root package name */
    private String f44120j;

    /* renamed from: k  reason: collision with root package name */
    private byte[] f44121k;

    /* renamed from: l  reason: collision with root package name */
    private byte[] f44122l;

    /* renamed from: m  reason: collision with root package name */
    private byte[] f44123m;

    /* renamed from: n  reason: collision with root package name */
    private byte[] f44124n;

    /* renamed from: o  reason: collision with root package name */
    private byte[] f44125o;

    /* renamed from: p  reason: collision with root package name */
    private Integer f44126p;

    /* renamed from: q  reason: collision with root package name */
    private Boolean f44127q;

    /* renamed from: r  reason: collision with root package name */
    private String f44128r;

    class a extends IOTResponseHandler {
        a() {
        }

        public void onComplete(IOTResponse iOTResponse) {
            td.a.k("sync account onComplete");
        }

        public void onException(IOTResponse iOTResponse) {
            td.a.k("sync account onFailed");
        }

        public void onFailed(IOTResponse iOTResponse) {
            td.a.k("sync account onFailed");
        }
    }

    private class b implements o<z<? extends Throwable>, z<?>> {

        /* renamed from: a  reason: collision with root package name */
        private final int f44130a;

        /* renamed from: b  reason: collision with root package name */
        private int f44131b;

        public b(int i10) {
            this.f44130a = i10;
        }

        /* access modifiers changed from: private */
        public /* synthetic */ e0 c(Throwable th2) throws Exception {
            String n10 = l.f44107s;
            td.a.e(n10, "retry throwable " + th2.getMessage());
            if (!l.f44110v.equals(th2.getMessage()) && !l.f44111w.equals(th2.getMessage())) {
                int i10 = this.f44131b + 1;
                this.f44131b = i10;
                if (i10 <= this.f44130a) {
                    return z.just(Boolean.TRUE);
                }
            }
            l.this.L();
            return z.error(th2);
        }

        /* renamed from: b */
        public z<?> apply(@NonNull z<? extends Throwable> zVar) throws Exception {
            return zVar.flatMap(new m(this));
        }
    }

    public l(IOTRequest iOTRequest, Object obj) {
        super(iOTRequest, obj);
        this.f44089a = iOTRequest;
        IOTContextImpl iotContext = iOTRequest.getIotContext();
        this.f44090b = iOTRequest.getIotContext();
        this.f44118h = g.Q(iotContext.getDeviceContext().getDeviceId()).toUpperCase();
        pa.a aVar = new pa.a();
        this.f44117g = aVar;
        this.f44115e = new c(aVar, iotContext.getDeviceContext().getDeviceId());
        String str = "http://" + this.f44090b.getDeviceContext().getIPAddress() + ":" + 80 + com.tplink.tpm5.component.more.wan.b.K;
        this.f44116f = (n) d.b(new o(this.f44115e, str)).a(str).g(n.class);
        this.f44127q = this.f44090b.getDeviceContext().getANS();
        this.f44126p = this.f44090b.getDeviceContext().getKlapVer();
        this.f44128r = this.f44090b.getDeviceContext().getPassword();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 A(s sVar) throws Exception {
        Boolean bool;
        if (sVar.b() == 200) {
            if (sVar.f() != null && !sVar.f().d(HttpHeaders.Names.SET_COOKIE).isEmpty()) {
                String d10 = sVar.f().d(HttpHeaders.Names.SET_COOKIE);
                if (d10 != null) {
                    String[] split = d10.split(";");
                    if (split.length == 2) {
                        this.f44120j = split[0];
                    } else {
                        td.a.l("hand1", "cookie format error");
                    }
                }
                byte[] c10 = ((okhttp3.e0) sVar.a()).c();
                if (c10 != null && c10.length == 48) {
                    this.f44122l = ma.c.e(c10, 0, 16);
                    if ((y() ? ma.d.e(ma.c.b(this.f44121k, this.f44122l, this.f44119i)) : ma.d.e(ma.c.a(this.f44121k, this.f44119i))).equals(com.tplink.apps.network.kasa.util.c.r(ma.c.e(c10, 16, c10.length - 16)))) {
                        td.a.l(f44107s, "handshake1 dev confirm check success");
                        this.f44123m = com.tplink.apps.network.kasa.util.c.g(y() ? ma.d.e(ma.c.b(this.f44122l, this.f44121k, this.f44119i)) : ma.d.e(ma.c.a(this.f44122l, this.f44119i)));
                    } else {
                        td.a.l(f44107s, "handshake1 dev confirm check failed");
                        Q();
                    }
                }
                bool = Boolean.TRUE;
            }
            bool = Boolean.FALSE;
        } else {
            if (sVar.b() == 403) {
                L();
                Q();
            }
            bool = Boolean.FALSE;
        }
        return z.just(bool);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B(s sVar) throws Exception {
        if (sVar.b() == 200) {
            td.a.l(f44107s, "hand 2 ok");
            r();
        } else if (sVar.b() == 403) {
            z.error((Throwable) new Exception(sVar.h()));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 C(q qVar) throws Exception {
        if (qVar.e() == 0) {
            return P();
        }
        qVar.j(qVar.e() + 1);
        return z.just(qVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 D(q qVar) throws Exception {
        return O(qVar, qVar.a());
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ TPDeviceResponse E(Throwable th2) throws Exception {
        return new TPDeviceResponse((IOTResponse) null, new Exception(th2.getMessage()), (String) null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 F(q qVar, s sVar) throws Exception {
        if (sVar.b() == 200) {
            return z.just(new TPDeviceResponse((IOTResponse) null, (Exception) null, new String(com.tplink.apps.network.kasa.util.c.g(p(((okhttp3.e0) sVar.a()).c(), qVar)))));
        }
        String str = f44107s;
        td.a.e(str, "sendRetrofitRequest " + sVar.h());
        return z.error((Throwable) new Exception(sVar.h()));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 G(Boolean bool) throws Exception {
        if (bool.booleanValue()) {
            return x();
        }
        td.a.g(f44107s, f44110v);
        return z.error((Throwable) new Exception(f44110v));
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ e0 H(s sVar) throws Exception {
        return sVar.b() == 200 ? z.just(Boolean.TRUE) : z.error((Throwable) new Exception(f44111w));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 I(Boolean bool) throws Exception {
        return bool.booleanValue() ? w().flatMap(new j(this)).flatMap(new k()) : z.just(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 J(Boolean bool) throws Exception {
        q sessionInfoByDeviceIdMD5 = KLAPSessionManager.INSTANCE.getSessionInfoByDeviceIdMD5(g.Q(this.f44090b.getDeviceContext().getDeviceId()).toUpperCase());
        sessionInfoByDeviceIdMD5.j(sessionInfoByDeviceIdMD5.e() + 1);
        return z.just(sessionInfoByDeviceIdMD5);
    }

    private boolean K() {
        String str = this.f44118h;
        if (str == null) {
            return false;
        }
        q sessionInfoByDeviceIdMD5 = KLAPSessionManager.INSTANCE.getSessionInfoByDeviceIdMD5(str);
        return sessionInfoByDeviceIdMD5 == null || !z(sessionInfoByDeviceIdMD5);
    }

    /* access modifiers changed from: private */
    public void L() {
        String str = f44107s;
        td.a.e(str, "remove session " + this.f44118h);
        KLAPSessionManager.INSTANCE.removeSessionInfoByDeviceId(this.f44118h);
    }

    private z<TPDeviceResponse> O(q qVar, String str) throws DecoderException {
        return this.f44116f.a(qVar.e(), c0.f(x.d("multipart/form-data"), com.tplink.apps.network.kasa.util.c.g(q(g.s0(this.f44091c), qVar))), str).flatMap(new a(this, qVar));
    }

    private void Q() {
        try {
            AccountSyncRequest accountSyncRequest = new AccountSyncRequest();
            String t10 = xd.a.t(this.f44089a.getIotContext().getUserContext().getEmail());
            String t11 = xd.a.t(this.f44128r);
            String r10 = com.tplink.apps.network.kasa.util.c.r(g.Q(this.f44089a.getIotContext().getUserContext().getEmail()).toUpperCase().getBytes());
            String r11 = com.tplink.apps.network.kasa.util.c.r(g.Q(this.f44128r).toUpperCase().getBytes());
            accountSyncRequest.setNewKlap(Boolean.valueOf(y()));
            if (y()) {
                accountSyncRequest.setUsernameSha1(t10);
            } else {
                accountSyncRequest.setUsernameMd5(r10);
            }
            if (!TextUtils.isEmpty(this.f44128r)) {
                if (y()) {
                    accountSyncRequest.setPasswordSha1(t11);
                } else {
                    accountSyncRequest.setPasswordMd5(r11);
                }
                DeviceContextImpl deviceContext = this.f44089a.getIotContext().getDeviceContext();
                deviceContext.setIsLocal(Boolean.FALSE);
                IOTRequest build = IOTRequest.builder().deviceContext(deviceContext).userContext(this.f44089a.getIotContext().getUserContext()).request(accountSyncRequest).build();
                SmartDevice resolve = DeviceFactory.resolve(build.getIotContext().getDeviceContext().getDeviceType(), build.getIotContext().getDeviceContext().getModel());
                if (resolve != null) {
                    resolve.invoke(build, new a());
                    return;
                }
                return;
            }
            td.a.l(this.f44118h, "sync account onFailed for password is null...");
        } catch (Exception e10) {
            td.a.f(e10.getMessage());
        }
    }

    private String p(byte[] bArr, q qVar) {
        if (!(qVar == null || bArr == null)) {
            try {
                return com.tplink.apps.network.kasa.util.c.r(ma.a.a(ma.c.e(bArr, 32, bArr.length - 32), com.tplink.apps.network.kasa.util.c.g(qVar.d()), this.f44125o));
            } catch (DecoderException e10) {
                e10.printStackTrace();
            }
        }
        return null;
    }

    private String q(String str, q qVar) {
        if (qVar == null) {
            return null;
        }
        try {
            byte[] f10 = ma.b.f(qVar.e());
            byte[] g10 = com.tplink.apps.network.kasa.util.c.g(qVar.b());
            this.f44125o = ma.c.a(ma.c.e(g10, 0, g10.length - 4), f10);
            byte[] b10 = ma.a.b(str.getBytes(StandardCharsets.UTF_8), com.tplink.apps.network.kasa.util.c.g(qVar.d()), this.f44125o);
            byte[] c10 = ma.d.c(ma.c.b(com.tplink.apps.network.kasa.util.c.g(qVar.c()), f10, b10));
            this.f44124n = c10;
            return com.tplink.apps.network.kasa.util.c.r(ma.c.a(c10, b10));
        } catch (DecoderException e10) {
            e10.printStackTrace();
            return str;
        }
    }

    private void r() {
        try {
            byte[] e10 = ma.c.e(com.tplink.apps.network.kasa.util.c.g(ma.d.e(ma.c.c("lsk".getBytes(StandardCharsets.UTF_8), this.f44121k, this.f44122l, this.f44119i))), 0, 16);
            byte[] e11 = ma.c.e(com.tplink.apps.network.kasa.util.c.g(ma.d.e(ma.c.c("ldk".getBytes(StandardCharsets.UTF_8), this.f44121k, this.f44122l, this.f44119i))), 0, 28);
            String e12 = ma.d.e(ma.c.c("iv".getBytes(StandardCharsets.UTF_8), this.f44121k, this.f44122l, this.f44119i));
            byte[] e13 = ma.c.e(com.tplink.apps.network.kasa.util.c.g(e12), 0, 16);
            byte[] g10 = com.tplink.apps.network.kasa.util.c.g(e12);
            KLAPSessionManager.INSTANCE.saveSessionInfo(this.f44118h, new q(this.f44120j, com.tplink.apps.network.kasa.util.c.r(e10), com.tplink.apps.network.kasa.util.c.r(e11), com.tplink.apps.network.kasa.util.c.r(e13), ma.b.a(ma.c.e(g10, g10.length - 4, 4)) & Integer.MAX_VALUE));
        } catch (DecoderException e14) {
            e14.printStackTrace();
        }
    }

    private void s() {
        String email = this.f44089a.getIotContext().getUserContext().getEmail();
        this.f44089a.getIotContext().getUserContext().getPassword();
        String str = ("kasa@tp-link.net".equals(email) || this.f44127q.booleanValue()) ? "kasaSetup" : this.f44128r;
        try {
            if (y()) {
                this.f44119i = com.tplink.apps.network.kasa.util.c.g(ma.d.e(ma.c.a(com.tplink.apps.network.kasa.util.c.g(xd.a.t(email)), com.tplink.apps.network.kasa.util.c.g(xd.a.t(str)))));
            } else {
                this.f44119i = com.tplink.apps.network.kasa.util.c.g(ma.d.a(ma.c.a(com.tplink.apps.network.kasa.util.c.g(ma.d.b(email)), com.tplink.apps.network.kasa.util.c.g(ma.d.b(str)))));
            }
        } catch (DecoderException e10) {
            e10.printStackTrace();
        }
    }

    /* access modifiers changed from: private */
    public q t() {
        q sessionInfoByDeviceIdMD5 = KLAPSessionManager.INSTANCE.getSessionInfoByDeviceIdMD5(this.f44118h);
        if (sessionInfoByDeviceIdMD5 != null) {
            return sessionInfoByDeviceIdMD5;
        }
        String str = f44107s;
        td.a.e(str, "get session null " + this.f44118h);
        return new q("", "", "", "", 0);
    }

    private z<Boolean> u(byte[] bArr) {
        return this.f44116f.b(c0.f(x.d("multipart/form-data"), bArr)).flatMap(new b(this));
    }

    private z<s<okhttp3.e0>> v(byte[] bArr) {
        return this.f44116f.c(c0.f(x.d("multipart/form-data"), bArr), this.f44120j);
    }

    private z<Boolean> w() throws DecoderException {
        s();
        String str = f44107s;
        td.a.l(str, this.f44118h + " handshake1 new KLAP transport = " + y());
        byte[] d10 = ma.c.d(16);
        this.f44121k = d10;
        return u(com.tplink.apps.network.kasa.util.c.g(com.tplink.apps.network.kasa.util.c.r(d10)));
    }

    private z<s<okhttp3.e0>> x() throws DecoderException {
        return v(com.tplink.apps.network.kasa.util.c.g(com.tplink.apps.network.kasa.util.c.r(this.f44123m))).doOnNext(new g(this));
    }

    private boolean y() {
        Integer num = this.f44126p;
        return num != null && num.intValue() >= 1;
    }

    private boolean z(q qVar) {
        return (qVar == null || qVar.a() == null || qVar.b() == null || qVar.c() == null || qVar.d() == null || qVar.e() == 0) ? false : true;
    }

    @NotNull
    /* renamed from: M */
    public TPDeviceResponse e() {
        return N().blockingLast(new TPDeviceResponse((IOTResponse) null, new Exception("error"), (String) null));
    }

    public z<TPDeviceResponse> N() {
        return z.fromCallable(new c(this)).flatMap(new d(this)).flatMap(new e(this)).retryWhen(new b(3)).onErrorReturn(new f()).subscribeOn(io.reactivex.schedulers.b.d());
    }

    public z<q> P() {
        return z.just(Boolean.valueOf(K())).flatMap(new h(this)).flatMap(new i(this));
    }
}
