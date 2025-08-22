package com.amazon.identity.auth.device;

import android.net.Uri;
import com.amazon.identity.auth.map.device.utils.a;
import java.util.LinkedHashMap;
import java.util.Map;

public final class g {

    /* renamed from: b  reason: collision with root package name */
    private static final String f17881b = "com.amazon.identity.auth.device.g";

    /* renamed from: c  reason: collision with root package name */
    static final int f17882c = 10;

    /* renamed from: d  reason: collision with root package name */
    private static g f17883d;

    /* renamed from: a  reason: collision with root package name */
    private final Map<String, Uri> f17884a = new LinkedHashMap();

    public static synchronized g a() {
        g gVar;
        synchronized (g.class) {
            if (f17883d == null) {
                f17883d = new g();
            }
            gVar = f17883d;
        }
        return gVar;
    }

    public synchronized boolean b(String str) {
        return this.f17884a.containsKey(str);
    }

    public synchronized void c(String str, Uri uri) {
        if (str == null) {
            throw new IllegalArgumentException("requestId must be non-null");
        } else if (uri != null) {
            while (this.f17884a.size() >= 10) {
                String next = this.f17884a.keySet().iterator().next();
                String str2 = f17881b;
                a.a(str2, "Purging pending response for request ID " + next);
                this.f17884a.remove(next);
            }
            String str3 = f17881b;
            a.a(str3, "Recording pending response for request ID " + str);
            this.f17884a.put(str, uri);
        } else {
            throw new IllegalArgumentException("responseUri must be non-null");
        }
    }

    public synchronized Uri d(String str) {
        String str2 = f17881b;
        a.a(str2, "Dequeuing pending response for request ID " + str);
        return this.f17884a.remove(str);
    }

    public int e() {
        return this.f17884a.size();
    }
}
