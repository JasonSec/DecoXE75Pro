package com.tplink.tls.session;

import com.tplink.tls.codec.tslp.bo.TslpAuthRequest;
import com.tplink.tls.codec.tslp.bo.TslpAuthResponse;
import com.tplink.tls.codec.tslp.bo.TslpBusinessRequest;
import com.tplink.tls.codec.tslp.bo.TslpBusinessResponse;
import com.tplink.tls.exception.TlaException;
import java.util.List;
import java.util.concurrent.CountDownLatch;

public final class j implements i {

    /* renamed from: a  reason: collision with root package name */
    private k f57771a;

    /* renamed from: b  reason: collision with root package name */
    private k f57772b;

    /* renamed from: c  reason: collision with root package name */
    private final CountDownLatch f57773c = new CountDownLatch(1);

    /* renamed from: d  reason: collision with root package name */
    private k f57774d;

    /* renamed from: e  reason: collision with root package name */
    private TlaException f57775e;

    public j(List<k> list) {
        if (list != null && !list.isEmpty()) {
            this.f57771a = list.get(0);
            if (list.size() > 1) {
                this.f57772b = list.get(1);
            }
        }
    }

    public TslpBusinessRequest a(TslpBusinessRequest tslpBusinessRequest) throws TlaException {
        k kVar = this.f57774d;
        if (kVar != null) {
            return kVar.a(tslpBusinessRequest);
        }
        throw new TlaException(-2004);
    }

    public void b(TslpBusinessResponse tslpBusinessResponse) throws TlaException {
        k kVar = this.f57774d;
        if (kVar != null) {
            kVar.b(tslpBusinessResponse);
            return;
        }
        throw new TlaException(-2004);
    }

    public void c(TlaException tlaException) {
        k kVar = this.f57774d;
        if (kVar == null) {
            this.f57775e = new TlaException(tlaException, this.f57775e);
        } else {
            kVar.c(tlaException);
            this.f57775e = null;
        }
        this.f57773c.countDown();
    }

    public void clear() {
        k kVar = this.f57771a;
        if (kVar != null) {
            kVar.clear();
        }
        k kVar2 = this.f57772b;
        if (kVar2 != null) {
            kVar2.clear();
        }
    }

    public h connect() throws InterruptedException {
        this.f57773c.await();
        k kVar = this.f57774d;
        if (kVar != null) {
            return kVar.connect();
        }
        TlaException tlaException = this.f57775e;
        if (tlaException == null) {
            tlaException = new TlaException(-2004);
        }
        throw tlaException;
    }

    public TslpAuthRequest d(TslpAuthResponse tslpAuthResponse) throws TlaException {
        if (this.f57774d == null) {
            this.f57774d = this.f57771a;
        }
        if (this.f57774d == null) {
            this.f57774d = this.f57772b;
        }
        try {
            return this.f57774d.d(tslpAuthResponse);
        } catch (TlaException e10) {
            TlaException tlaException = new TlaException(e10, this.f57775e);
            this.f57775e = tlaException;
            k kVar = this.f57774d;
            k kVar2 = this.f57772b;
            if (kVar != kVar2) {
                this.f57774d = kVar2;
                if (kVar2 != null) {
                    return kVar2.d((TslpAuthResponse) null);
                }
            }
            throw tlaException;
        }
    }
}
