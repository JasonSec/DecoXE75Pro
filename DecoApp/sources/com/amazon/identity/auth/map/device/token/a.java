package com.amazon.identity.auth.map.device.token;

import android.text.TextUtils;
import android.text.format.Time;
import com.amazon.identity.auth.device.AuthError;
import com.amazon.identity.auth.map.device.AccountManagerConstants;
import java.util.HashMap;
import java.util.Map;

public abstract class a implements b {

    /* renamed from: d  reason: collision with root package name */
    private static final String f18087d = "com.amazon.identity.auth.map.device.token.a";

    /* renamed from: e  reason: collision with root package name */
    public static final String f18088e = "creation_time";

    /* renamed from: f  reason: collision with root package name */
    public static final String f18089f = "expires_in";

    /* renamed from: g  reason: collision with root package name */
    public static final long f18090g = 0;

    /* renamed from: h  reason: collision with root package name */
    public static final long f18091h = -1;

    /* renamed from: a  reason: collision with root package name */
    private final String f18092a;

    /* renamed from: b  reason: collision with root package name */
    protected final Time f18093b;

    /* renamed from: c  reason: collision with root package name */
    protected Map<String, String> f18094c;

    private a() {
        this.f18093b = new Time();
        this.f18092a = null;
    }

    public a(a aVar) {
        Time time = new Time();
        this.f18093b = time;
        if (aVar == null || TextUtils.isEmpty(aVar.b())) {
            throw new IllegalArgumentException("Token string may not be null for an AbstractToken");
        }
        this.f18092a = aVar.b();
        time.set(aVar.f18093b);
        this.f18094c = new HashMap(aVar.f18094c);
    }

    public a(String str) {
        Time time = new Time();
        this.f18093b = time;
        if (!TextUtils.isEmpty(str)) {
            this.f18092a = str;
            time.setToNow();
            this.f18094c = new HashMap();
            c();
            return;
        }
        throw new IllegalArgumentException("Token string may not be null for an AbstractToken");
    }

    public a(Map<String, String> map) throws AuthError {
        Time time = new Time();
        this.f18093b = time;
        String str = map.get("token");
        this.f18092a = str;
        if (!TextUtils.isEmpty(str)) {
            this.f18094c = map;
            String str2 = map.get(f18088e);
            if (str2 == null) {
                com.amazon.identity.auth.map.device.utils.a.g(f18087d, "creation_time not found in token data when creating Token, setting creation time to now");
                time.setToNow();
            } else {
                try {
                    time.set(Long.parseLong(str2));
                    return;
                } catch (NumberFormatException unused) {
                    com.amazon.identity.auth.map.device.utils.a.c(f18087d, "Unable to parse creation_time from token data when creating Token, setting creation time to now");
                    this.f18093b.setToNow();
                    time = this.f18093b;
                }
            }
            map.put(f18088e, String.valueOf(time.toMillis(false)));
            return;
        }
        throw new IllegalArgumentException("Token string may not be null for an AbstractToken");
    }

    public static AccountManagerConstants.REGION_HINT a(String str) {
        AccountManagerConstants.REGION_HINT region_hint = AccountManagerConstants.REGION_HINT.EU;
        if (region_hint.toString().equalsIgnoreCase(str)) {
            return region_hint;
        }
        AccountManagerConstants.REGION_HINT region_hint2 = AccountManagerConstants.REGION_HINT.FE;
        if (region_hint2.toString().equalsIgnoreCase(str)) {
            return region_hint2;
        }
        AccountManagerConstants.REGION_HINT region_hint3 = AccountManagerConstants.REGION_HINT.CN;
        return region_hint3.toString().equalsIgnoreCase(str) ? region_hint3 : AccountManagerConstants.REGION_HINT.NA;
    }

    private void c() {
        this.f18094c.put("token", this.f18092a);
        this.f18094c.put(f18088e, String.valueOf(this.f18093b.toMillis(false)));
    }

    protected static long d(long j10) {
        return j10 / 1000;
    }

    public static long e(long j10) {
        return j10 * 1000;
    }

    /* access modifiers changed from: protected */
    public final String b() {
        return this.f18092a;
    }

    public final Map<String, String> getData() {
        return this.f18094c;
    }

    public String getDirectedId() {
        return this.f18094c.get("directedid");
    }

    public Time getLocalTimestamp() {
        return this.f18093b;
    }
}
