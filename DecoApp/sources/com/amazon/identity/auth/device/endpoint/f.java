package com.amazon.identity.auth.device.endpoint;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import com.amazon.identity.auth.device.AuthError;
import com.amazon.identity.auth.device.authorization.Service;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import com.amazon.identity.auth.device.endpoint.w;
import com.amazon.identity.auth.device.utils.MAPUtils;
import com.amazon.identity.auth.map.device.utils.a;
import com.tplink.tpm5.component.account.cooperation.view.l;
import com.tplink.tpm5.component.more.wan.b;
import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.net.MalformedURLException;
import java.net.ProtocolException;
import java.net.URL;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import javax.net.ssl.HttpsURLConnection;

@SuppressLint({"TrustAllX509TrustManager"})
public abstract class f<T extends w> extends a<T> {
    private static final String A = "User-Agent";
    private static final String B = "X-Amzn-RequestId";

    /* renamed from: p  reason: collision with root package name */
    protected static final String f17816p = "di.hw.name";

    /* renamed from: q  reason: collision with root package name */
    protected static final String f17817q = "di.hw.version";

    /* renamed from: r  reason: collision with root package name */
    protected static final String f17818r = "di.os.name";

    /* renamed from: s  reason: collision with root package name */
    protected static final String f17819s = "di.os.version";

    /* renamed from: t  reason: collision with root package name */
    protected static final String f17820t = "di.sdk.version";

    /* renamed from: u  reason: collision with root package name */
    protected static final String f17821u = "app_version";

    /* renamed from: v  reason: collision with root package name */
    protected static final String f17822v = "app_name";

    /* renamed from: w  reason: collision with root package name */
    protected static final String f17823w = "Android";

    /* renamed from: x  reason: collision with root package name */
    private static final int f17824x = 10;

    /* renamed from: y  reason: collision with root package name */
    private static final String f17825y = "com.amazon.identity.auth.device.endpoint.f";

    /* renamed from: z  reason: collision with root package name */
    private static final String f17826z = ("LWAAndroidSDK/3.0.6/Android/" + Build.VERSION.RELEASE + b.K + Build.MODEL);

    /* renamed from: j  reason: collision with root package name */
    protected final List<Pair<String, String>> f17827j = new ArrayList(10);

    /* renamed from: k  reason: collision with root package name */
    private String f17828k;

    /* renamed from: l  reason: collision with root package name */
    private String f17829l;

    /* renamed from: m  reason: collision with root package name */
    private String f17830m = "3.0.6";

    /* renamed from: n  reason: collision with root package name */
    private Context f17831n;

    /* renamed from: o  reason: collision with root package name */
    private AppInfo f17832o;

    public f(Context context, AppInfo appInfo) {
        this.f17831n = context;
        this.f17832o = appInfo;
        this.f17828k = MAPUtils.g(context);
        this.f17829l = MAPUtils.k(context);
    }

    private void o() {
        this.f17827j.add(new Pair(f17822v, this.f17828k));
        if (this.f17829l != null) {
            this.f17827j.add(new Pair(f17821u, this.f17829l));
        }
    }

    private void p() {
        this.f17789c.add(new Pair("User-Agent", f17826z));
        this.f17789c.add(new Pair("Accept-Language", t()));
        this.f17789c.add(new Pair("Accept", "application/json"));
        this.f17789c.add(new Pair("Accept-Charset", "UTF-8"));
        this.f17789c.add(new Pair(B, UUID.randomUUID().toString()));
    }

    private void q() {
        String str = Build.MANUFACTURER;
        if (!TextUtils.isEmpty(str) && !str.equals("unknown")) {
            this.f17827j.add(new Pair(f17816p, str));
        }
        String str2 = Build.MODEL;
        if (!TextUtils.isEmpty(str2) && !str2.equals("unknown")) {
            this.f17827j.add(new Pair(f17817q, str2));
        }
        this.f17827j.add(new Pair(f17818r, "Android"));
        String str3 = Build.VERSION.RELEASE;
        if (!TextUtils.isEmpty(str3) && !str3.equals("unknown")) {
            this.f17827j.add(new Pair(f17819s, str3));
        }
        this.f17827j.add(new Pair(f17820t, this.f17830m));
    }

    private void r() {
        List<Pair<String, String>> v10 = v();
        if (v10 != null) {
            this.f17789c.addAll(v10);
        }
    }

    private void s() throws AuthError {
        List<Pair<String, String>> w10 = w();
        if (w10 != null) {
            this.f17827j.addAll(w10);
        }
    }

    private String t() {
        String str = Locale.getDefault().getLanguage() + "-" + Locale.getDefault().getCountry();
        a.g(f17825y, "Device Language is: " + str);
        return str;
    }

    private List<Pair<String, String>> x() {
        for (Pair next : this.f17827j) {
            if (next != null) {
                String str = f17825y;
                a.l(str, "Parameter Added to request", "name=" + ((String) next.first) + " val=" + ((String) next.second));
            } else {
                a.c(f17825y, "Parameter Added to request was NULL");
            }
        }
        return this.f17827j;
    }

    /* access modifiers changed from: protected */
    public String c() throws MalformedURLException {
        String u10 = u();
        String e10 = com.amazon.identity.auth.device.env.b.a(this.f17831n, this.f17832o).d(Service.PANDA).c(y()).e();
        return new URL(e10 + u10).toString();
    }

    /* access modifiers changed from: protected */
    public void d() {
        p();
        r();
    }

    /* access modifiers changed from: protected */
    public void f() throws AuthError {
        s();
        o();
        q();
    }

    /* access modifiers changed from: protected */
    public void j(HttpsURLConnection httpsURLConnection) throws ProtocolException {
        httpsURLConnection.setRequestMethod("POST");
    }

    /* access modifiers changed from: protected */
    public void m(HttpsURLConnection httpsURLConnection) throws IOException, AuthError {
        httpsURLConnection.setDoOutput(true);
        String z10 = z();
        if (!TextUtils.isEmpty(z10)) {
            byte[] bytes = z10.getBytes("UTF-8");
            httpsURLConnection.setFixedLengthStreamingMode(bytes.length);
            OutputStream outputStream = httpsURLConnection.getOutputStream();
            try {
                outputStream.write(bytes);
            } finally {
                try {
                    outputStream.flush();
                } catch (IOException e10) {
                    a.d(f17825y, "Couldn't flush write body stream", e10);
                }
                try {
                    outputStream.close();
                } catch (IOException e11) {
                    a.d(f17825y, "Couldn't close write body stream", e11);
                }
            }
        }
    }

    /* access modifiers changed from: protected */
    public abstract String u();

    /* access modifiers changed from: protected */
    public abstract List<Pair<String, String>> v();

    /* access modifiers changed from: protected */
    public abstract List<Pair<String, String>> w() throws AuthError;

    /* access modifiers changed from: protected */
    public boolean y() {
        return false;
    }

    /* access modifiers changed from: protected */
    public String z() throws AuthError, UnsupportedEncodingException {
        StringBuilder sb2 = new StringBuilder();
        boolean z10 = true;
        for (Pair next : x()) {
            if (!TextUtils.isEmpty((CharSequence) next.first) && !TextUtils.isEmpty((CharSequence) next.second)) {
                if (z10) {
                    z10 = false;
                } else {
                    sb2.append(l.f58374u);
                }
                sb2.append(URLEncoder.encode((String) next.first, "UTF-8"));
                sb2.append("=");
                sb2.append(URLEncoder.encode((String) next.second, "UTF-8"));
            }
        }
        String sb3 = sb2.toString();
        a.l(f17825y, "Request body", sb3);
        return sb3;
    }
}
