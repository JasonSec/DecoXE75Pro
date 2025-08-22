package com.tplink.tls.session;

import com.tplink.tls.codec.tslp.bo.TslpBusinessRequest;
import com.tplink.tls.codec.tslp.bo.TslpBusinessResponse;
import com.tplink.tls.exception.TlaException;
import java.util.List;
import java.util.concurrent.CountDownLatch;

public abstract class k implements i {

    /* renamed from: a  reason: collision with root package name */
    protected final String f57776a;

    /* renamed from: b  reason: collision with root package name */
    protected final List<String> f57777b;

    /* renamed from: c  reason: collision with root package name */
    protected final CountDownLatch f57778c = new CountDownLatch(1);

    /* renamed from: d  reason: collision with root package name */
    protected final h f57779d;

    /* renamed from: e  reason: collision with root package name */
    protected a f57780e;

    /* renamed from: f  reason: collision with root package name */
    protected TlaException f57781f;

    public interface a {
        void a(TslpBusinessResponse tslpBusinessResponse, TlaException tlaException);
    }

    protected k(h hVar, String str, List<String> list) {
        if (hVar == null) {
            this.f57779d = new h((String) null, -1, (String) null, (com.tplink.security.cipher.a) null);
        } else {
            this.f57779d = new h(hVar.c(), -1, hVar.d(), hVar.a());
        }
        this.f57776a = str;
        this.f57777b = list;
    }

    public TslpBusinessRequest a(TslpBusinessRequest tslpBusinessRequest) throws TlaException {
        if (this.f57779d.a() != null) {
            tslpBusinessRequest.setBusinessData(this.f57779d.a().b(tslpBusinessRequest.getRawRequest(), tslpBusinessRequest.getSequence()).a());
            return tslpBusinessRequest;
        }
        throw new TlaException(-2004);
    }

    public void b(TslpBusinessResponse tslpBusinessResponse) throws TlaException {
        if (this.f57779d.a() != null) {
            tslpBusinessResponse.setRawResponse(this.f57779d.a().a(tslpBusinessResponse.getBusinessData(), tslpBusinessResponse.getSequence()));
            a aVar = this.f57780e;
            if (aVar != null) {
                aVar.a(tslpBusinessResponse, (TlaException) null);
                return;
            }
            return;
        }
        throw new TlaException(-2004);
    }

    public void c(TlaException tlaException) {
        if (tlaException == null) {
            this.f57781f = null;
            g.b(1, "TlaSessionContext", "Session Auth Done");
        }
        if (this.f57780e == null || this.f57779d.a() == null) {
            this.f57781f = tlaException;
        } else {
            this.f57781f = null;
            this.f57780e.a((TslpBusinessResponse) null, tlaException);
        }
        this.f57778c.countDown();
    }

    public h connect() throws InterruptedException {
        this.f57778c.await();
        TlaException tlaException = this.f57781f;
        if (tlaException == null) {
            return this.f57779d;
        }
        throw tlaException;
    }

    public void e(a aVar) {
        this.f57780e = aVar;
    }
}
