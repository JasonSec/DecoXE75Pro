package com.amazon.identity.auth.device.endpoint;

import com.amazon.identity.auth.map.device.utils.a;
import java.io.IOException;
import java.net.URL;
import java.security.SecureRandom;
import java.util.HashMap;
import java.util.Locale;
import java.util.Random;
import javax.net.ssl.HttpsURLConnection;
import org.xbill.DNS.TTL;

public class j {

    /* renamed from: f  reason: collision with root package name */
    private static final HashMap<String, g> f17844f = new HashMap<>();

    /* renamed from: g  reason: collision with root package name */
    private static final String f17845g = j.class.getSimpleName();

    /* renamed from: h  reason: collision with root package name */
    private static final int f17846h = 30;

    /* renamed from: i  reason: collision with root package name */
    private static final int f17847i = 429;

    /* renamed from: j  reason: collision with root package name */
    private static final int f17848j = 599;

    /* renamed from: a  reason: collision with root package name */
    private final Random f17849a = new SecureRandom();

    /* renamed from: b  reason: collision with root package name */
    private int f17850b;

    /* renamed from: c  reason: collision with root package name */
    private int f17851c;

    /* renamed from: d  reason: collision with root package name */
    private int f17852d = 0;

    /* renamed from: e  reason: collision with root package name */
    private int f17853e;

    public j(int i10, int i11) {
        this.f17850b = i10;
        this.f17851c = i11;
        this.f17853e = a(this.f17852d);
        if (this.f17850b <= 0) {
            this.f17850b = 10;
            a.q(f17845g, String.format("ExponentialBackoffHelper: was constructed with a first retry interval value less than or equal to zero. It has been set to a default value (%d ms)", new Object[]{10}));
        }
    }

    private int a(int i10) {
        int i11 = 1;
        for (int i12 = 0; i12 < i10 && this.f17850b * i11 * 2 <= this.f17851c; i12++) {
            i11 *= 2;
        }
        return i11;
    }

    public static g b(URL url) {
        g gVar;
        String d10 = d(url);
        HashMap<String, g> hashMap = f17844f;
        synchronized (hashMap) {
            g gVar2 = hashMap.get(d10);
            gVar = gVar2 == null ? new g(url) : gVar2.e(url);
            hashMap.put(d10, gVar);
        }
        return gVar;
    }

    public static g c(URL url) {
        g gVar;
        HashMap<String, g> hashMap = f17844f;
        synchronized (hashMap) {
            gVar = hashMap.get(d(url));
        }
        return gVar;
    }

    private static String d(URL url) {
        return url.getHost() + url.getPath();
    }

    public static int e(long j10, Random random) {
        int min = (int) Math.min(TTL.MAX_VALUE, (60 * j10) / 100);
        if (min == 0) {
            return (int) j10;
        }
        return (int) ((j10 - ((long) (min / 2))) + ((long) random.nextInt(min)));
    }

    public static boolean f(URL url) {
        return c(url) != null;
    }

    public static boolean g(int i10) {
        return i10 == 429 || (i10 >= 500 && i10 <= f17848j);
    }

    public static void j(URL url) throws BackoffException {
        g c10 = c(url);
        if (c10 != null && c10.h()) {
            g c11 = c(url);
            String d10 = d(url);
            String str = f17845g;
            Locale locale = Locale.ENGLISH;
            a.a(str, String.format(locale, "Host is %s not available and currently in backoff interval", new Object[]{d10}));
            if (c11 != null) {
                throw new BackoffException(String.format(locale, "Service %s is unavailable and currently in backoff interval, please retry after %d ms.", new Object[]{url.getHost(), Long.valueOf(c11.f() - System.currentTimeMillis())}), c10);
            } else {
                throw new BackoffException(String.format(locale, "Ran in to a rare race condition during backoff interval, this call is backed off but %s server is back to available after this point.", new Object[]{url.getHost()}), c10);
            }
        }
    }

    public static int k(HttpsURLConnection httpsURLConnection) throws IOException {
        int responseCode = httpsURLConnection.getResponseCode();
        l(responseCode, httpsURLConnection.getURL());
        return responseCode;
    }

    public static g l(int i10, URL url) {
        if (g(i10)) {
            a.c(f17845g, String.format(Locale.ENGLISH, "MAP received %d response from server, so updating the backoff info", new Object[]{Integer.valueOf(i10)}));
            return b(url);
        }
        HashMap<String, g> hashMap = f17844f;
        synchronized (hashMap) {
            hashMap.remove(d(url));
        }
        return null;
    }

    public int h() {
        this.f17852d++;
        int i10 = this.f17850b;
        int i11 = this.f17853e;
        int i12 = i10 * i11;
        if (i12 * 2 <= this.f17851c) {
            this.f17853e = i11 * 2;
        }
        return e((long) i12, this.f17849a);
    }

    public int i() {
        return this.f17852d;
    }
}
