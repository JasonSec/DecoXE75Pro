package com.tplink.apps.network.tapo.transport.http.cookie;

import androidx.annotation.NonNull;
import java.util.List;
import okhttp3.m;
import okhttp3.n;
import okhttp3.v;

public class CookieJarImpl implements n {
    private CookieStore cookieStore;

    public CookieJarImpl(CookieStore cookieStore2) {
        if (cookieStore2 != null) {
            this.cookieStore = cookieStore2;
            return;
        }
        throw new IllegalArgumentException("cookieStore can not be null.");
    }

    public CookieStore getCookieStore() {
        return this.cookieStore;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0029, code lost:
        return r2;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized java.util.List<okhttp3.m> loadForRequest(@androidx.annotation.NonNull okhttp3.v r2) {
        /*
            r1 = this;
            monitor-enter(r1)
            com.tplink.apps.network.tapo.transport.http.cookie.CookieStore r0 = r1.cookieStore     // Catch:{ all -> 0x002a }
            boolean r0 = r0.shouldAddCookie()     // Catch:{ all -> 0x002a }
            if (r0 != 0) goto L_0x0010
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch:{ all -> 0x002a }
            r2.<init>()     // Catch:{ all -> 0x002a }
            monitor-exit(r1)
            return r2
        L_0x0010:
            com.tplink.apps.network.tapo.transport.http.cookie.CookieStore r0 = r1.cookieStore     // Catch:{ all -> 0x002a }
            java.util.List r2 = r0.get(r2)     // Catch:{ all -> 0x002a }
            if (r2 != 0) goto L_0x001d
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch:{ all -> 0x002a }
            r2.<init>()     // Catch:{ all -> 0x002a }
        L_0x001d:
            boolean r0 = r2.isEmpty()     // Catch:{ all -> 0x002a }
            if (r0 == 0) goto L_0x0028
            com.tplink.apps.network.tapo.transport.http.cookie.CookieStore r0 = r1.cookieStore     // Catch:{ all -> 0x002a }
            r0.removeCache()     // Catch:{ all -> 0x002a }
        L_0x0028:
            monitor-exit(r1)
            return r2
        L_0x002a:
            r2 = move-exception
            monitor-exit(r1)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.tapo.transport.http.cookie.CookieJarImpl.loadForRequest(okhttp3.v):java.util.List");
    }

    public synchronized void saveFromResponse(@NonNull v vVar, @NonNull List<m> list) {
        this.cookieStore.add(vVar, list);
    }
}
