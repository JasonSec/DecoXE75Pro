package com.tplink.tls.session;

import com.tplink.tls.codec.tslp.bo.TslpAuthRequest;
import com.tplink.tls.codec.tslp.bo.TslpAuthResponse;
import com.tplink.tls.codec.tslp.bo.TslpBusinessRequest;
import com.tplink.tls.codec.tslp.bo.TslpBusinessResponse;
import com.tplink.tls.exception.TlaException;

public interface i {
    TslpBusinessRequest a(TslpBusinessRequest tslpBusinessRequest) throws TlaException;

    void b(TslpBusinessResponse tslpBusinessResponse) throws TlaException;

    void c(TlaException tlaException);

    void clear();

    h connect() throws InterruptedException;

    TslpAuthRequest d(TslpAuthResponse tslpAuthResponse) throws TlaException;
}
