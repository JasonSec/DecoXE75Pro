package com.amazon.identity.auth.device.endpoint;

import android.content.Context;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import com.amazon.identity.auth.device.endpoint.w;
import java.net.ProtocolException;
import javax.net.ssl.HttpsURLConnection;

public abstract class e<T extends w> extends f<T> {
    public e(Context context, AppInfo appInfo) {
        super(context, appInfo);
    }

    /* access modifiers changed from: protected */
    public void j(HttpsURLConnection httpsURLConnection) throws ProtocolException {
        httpsURLConnection.setRequestMethod("GET");
    }

    /* access modifiers changed from: protected */
    public void m(HttpsURLConnection httpsURLConnection) {
    }
}
