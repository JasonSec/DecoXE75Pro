package com.google.android.datatransport.cct;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.datatransport.c;
import com.google.android.datatransport.cct.internal.ClientInfo;
import com.google.android.datatransport.cct.internal.NetworkConnectionInfo;
import com.google.android.datatransport.cct.internal.QosTier;
import com.google.android.datatransport.cct.internal.j;
import com.google.android.datatransport.cct.internal.k;
import com.google.android.datatransport.cct.internal.l;
import com.google.android.datatransport.runtime.backends.BackendResponse;
import com.google.android.datatransport.runtime.backends.g;
import com.google.android.datatransport.runtime.backends.m;
import com.google.android.datatransport.runtime.i;
import com.google.firebase.encoders.DataEncoder;
import com.google.firebase.encoders.EncodingException;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

final class d implements m {
    private static final String A = "fingerprint";
    private static final String B = "locale";
    private static final String C = "country";
    private static final String D = "mcc_mnc";
    private static final String E = "tz-offset";
    private static final String F = "application_build";

    /* renamed from: h  reason: collision with root package name */
    private static final String f20923h = "CctTransportBackend";

    /* renamed from: i  reason: collision with root package name */
    private static final int f20924i = 30000;

    /* renamed from: j  reason: collision with root package name */
    private static final int f20925j = 130000;

    /* renamed from: k  reason: collision with root package name */
    private static final int f20926k = -1;

    /* renamed from: l  reason: collision with root package name */
    private static final String f20927l = "Accept-Encoding";

    /* renamed from: m  reason: collision with root package name */
    private static final String f20928m = "Content-Encoding";

    /* renamed from: n  reason: collision with root package name */
    private static final String f20929n = "gzip";

    /* renamed from: o  reason: collision with root package name */
    private static final String f20930o = "Content-Type";

    /* renamed from: p  reason: collision with root package name */
    static final String f20931p = "X-Goog-Api-Key";

    /* renamed from: q  reason: collision with root package name */
    private static final String f20932q = "application/json";
    @VisibleForTesting

    /* renamed from: r  reason: collision with root package name */
    static final String f20933r = "net-type";
    @VisibleForTesting

    /* renamed from: s  reason: collision with root package name */
    static final String f20934s = "mobile-subtype";

    /* renamed from: t  reason: collision with root package name */
    private static final String f20935t = "sdk-version";

    /* renamed from: u  reason: collision with root package name */
    private static final String f20936u = "model";

    /* renamed from: v  reason: collision with root package name */
    private static final String f20937v = "hardware";

    /* renamed from: w  reason: collision with root package name */
    private static final String f20938w = "device";

    /* renamed from: x  reason: collision with root package name */
    private static final String f20939x = "product";

    /* renamed from: y  reason: collision with root package name */
    private static final String f20940y = "os-uild";

    /* renamed from: z  reason: collision with root package name */
    private static final String f20941z = "manufacturer";

    /* renamed from: a  reason: collision with root package name */
    private final DataEncoder f20942a;

    /* renamed from: b  reason: collision with root package name */
    private final ConnectivityManager f20943b;

    /* renamed from: c  reason: collision with root package name */
    private final Context f20944c;

    /* renamed from: d  reason: collision with root package name */
    final URL f20945d;

    /* renamed from: e  reason: collision with root package name */
    private final com.google.android.datatransport.runtime.time.a f20946e;

    /* renamed from: f  reason: collision with root package name */
    private final com.google.android.datatransport.runtime.time.a f20947f;

    /* renamed from: g  reason: collision with root package name */
    private final int f20948g;

    static final class a {

        /* renamed from: a  reason: collision with root package name */
        final URL f20949a;

        /* renamed from: b  reason: collision with root package name */
        final j f20950b;
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        final String f20951c;

        a(URL url, j jVar, @Nullable String str) {
            this.f20949a = url;
            this.f20950b = jVar;
            this.f20951c = str;
        }

        /* access modifiers changed from: package-private */
        public a a(URL url) {
            return new a(url, this.f20950b, this.f20951c);
        }
    }

    static final class b {

        /* renamed from: a  reason: collision with root package name */
        final int f20952a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        final URL f20953b;

        /* renamed from: c  reason: collision with root package name */
        final long f20954c;

        b(int i10, @Nullable URL url, long j10) {
            this.f20952a = i10;
            this.f20953b = url;
            this.f20954c = j10;
        }
    }

    d(Context context, com.google.android.datatransport.runtime.time.a aVar, com.google.android.datatransport.runtime.time.a aVar2) {
        this(context, aVar, aVar2, f20925j);
    }

    d(Context context, com.google.android.datatransport.runtime.time.a aVar, com.google.android.datatransport.runtime.time.a aVar2, int i10) {
        this.f20942a = j.b();
        this.f20944c = context;
        this.f20943b = (ConnectivityManager) context.getSystemService("connectivity");
        this.f20945d = n(a.f20912d);
        this.f20946e = aVar2;
        this.f20947f = aVar;
        this.f20948g = i10;
    }

    /* access modifiers changed from: private */
    public b e(a aVar) throws IOException {
        GZIPOutputStream gZIPOutputStream;
        InputStream m10;
        r2.a.h(f20923h, "Making request to: %s", aVar.f20949a);
        HttpURLConnection httpURLConnection = (HttpURLConnection) aVar.f20949a.openConnection();
        httpURLConnection.setConnectTimeout(30000);
        httpURLConnection.setReadTimeout(this.f20948g);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setRequestProperty("User-Agent", String.format("datatransport/%s android/", new Object[]{"3.1.9"}));
        httpURLConnection.setRequestProperty("Content-Encoding", "gzip");
        httpURLConnection.setRequestProperty("Content-Type", "application/json");
        httpURLConnection.setRequestProperty("Accept-Encoding", "gzip");
        String str = aVar.f20951c;
        if (str != null) {
            httpURLConnection.setRequestProperty(f20931p, str);
        }
        try {
            OutputStream outputStream = httpURLConnection.getOutputStream();
            try {
                gZIPOutputStream = new GZIPOutputStream(outputStream);
                this.f20942a.encode(aVar.f20950b, new BufferedWriter(new OutputStreamWriter(gZIPOutputStream)));
                gZIPOutputStream.close();
                if (outputStream != null) {
                    outputStream.close();
                }
                int responseCode = httpURLConnection.getResponseCode();
                r2.a.h(f20923h, "Status Code: %d", Integer.valueOf(responseCode));
                r2.a.c(f20923h, "Content-Type: %s", httpURLConnection.getHeaderField("Content-Type"));
                r2.a.c(f20923h, "Content-Encoding: %s", httpURLConnection.getHeaderField("Content-Encoding"));
                if (responseCode == 302 || responseCode == 301 || responseCode == 307) {
                    return new b(responseCode, new URL(httpURLConnection.getHeaderField("Location")), 0);
                }
                if (responseCode != 200) {
                    return new b(responseCode, (URL) null, 0);
                }
                InputStream inputStream = httpURLConnection.getInputStream();
                try {
                    m10 = m(inputStream, httpURLConnection.getHeaderField("Content-Encoding"));
                    b bVar = new b(responseCode, (URL) null, com.google.android.datatransport.cct.internal.m.b(new BufferedReader(new InputStreamReader(m10))).c());
                    if (m10 != null) {
                        m10.close();
                    }
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    return bVar;
                } catch (Throwable th2) {
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                        }
                    }
                    throw th2;
                }
                throw th;
                throw th;
            } catch (Throwable th4) {
                if (outputStream != null) {
                    outputStream.close();
                }
                throw th4;
            }
        } catch (ConnectException | UnknownHostException e10) {
            r2.a.f(f20923h, "Couldn't open connection, returning with 500", e10);
            return new b(500, (URL) null, 0);
        } catch (EncodingException | IOException e11) {
            r2.a.f(f20923h, "Couldn't encode request, returning with 400", e11);
            return new b(400, (URL) null, 0);
        } catch (Throwable th5) {
            th4.addSuppressed(th5);
        }
    }

    private static int f(NetworkInfo networkInfo) {
        NetworkConnectionInfo.MobileSubtype mobileSubtype;
        if (networkInfo == null) {
            mobileSubtype = NetworkConnectionInfo.MobileSubtype.UNKNOWN_MOBILE_SUBTYPE;
        } else {
            int subtype = networkInfo.getSubtype();
            if (subtype == -1) {
                mobileSubtype = NetworkConnectionInfo.MobileSubtype.COMBINED;
            } else if (NetworkConnectionInfo.MobileSubtype.forNumber(subtype) != null) {
                return subtype;
            } else {
                return 0;
            }
        }
        return mobileSubtype.getValue();
    }

    private static int g(NetworkInfo networkInfo) {
        return networkInfo == null ? NetworkConnectionInfo.NetworkType.NONE.getValue() : networkInfo.getType();
    }

    private static int h(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException e10) {
            r2.a.f(f20923h, "Unable to find version code for package", e10);
            return -1;
        }
    }

    private j i(g gVar) {
        k.a aVar;
        HashMap hashMap = new HashMap();
        for (com.google.android.datatransport.runtime.j next : gVar.c()) {
            String l10 = next.l();
            if (!hashMap.containsKey(l10)) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(next);
                hashMap.put(l10, arrayList);
            } else {
                ((List) hashMap.get(l10)).add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Map.Entry entry : hashMap.entrySet()) {
            com.google.android.datatransport.runtime.j jVar = (com.google.android.datatransport.runtime.j) ((List) entry.getValue()).get(0);
            l.a b10 = l.a().f(QosTier.DEFAULT).g(this.f20947f.a()).h(this.f20946e.a()).b(ClientInfo.a().c(ClientInfo.ClientType.ANDROID_FIREBASE).b(com.google.android.datatransport.cct.internal.a.a().m(Integer.valueOf(jVar.g(f20935t))).j(jVar.b("model")).f(jVar.b(f20937v)).d(jVar.b("device")).l(jVar.b(f20939x)).k(jVar.b(f20940y)).h(jVar.b(f20941z)).e(jVar.b(A)).c(jVar.b(C)).g(jVar.b("locale")).i(jVar.b(D)).b(jVar.b(F)).a()).a());
            try {
                b10.i(Integer.parseInt((String) entry.getKey()));
            } catch (NumberFormatException unused) {
                b10.j((String) entry.getKey());
            }
            ArrayList arrayList3 = new ArrayList();
            for (com.google.android.datatransport.runtime.j jVar2 : (List) entry.getValue()) {
                i e10 = jVar2.e();
                c b11 = e10.b();
                if (b11.equals(c.b("proto"))) {
                    aVar = k.j(e10.a());
                } else if (b11.equals(c.b("json"))) {
                    aVar = k.i(new String(e10.a(), Charset.forName("UTF-8")));
                } else {
                    r2.a.i(f20923h, "Received event of unsupported encoding %s. Skipping...", b11);
                }
                aVar.c(jVar2.f()).d(jVar2.m()).h(jVar2.h(E)).e(NetworkConnectionInfo.a().c(NetworkConnectionInfo.NetworkType.forNumber(jVar2.g(f20933r))).b(NetworkConnectionInfo.MobileSubtype.forNumber(jVar2.g(f20934s))).a());
                if (jVar2.d() != null) {
                    aVar.b(jVar2.d());
                }
                arrayList3.add(aVar.a());
            }
            b10.c(arrayList3);
            arrayList2.add(b10.a());
        }
        return j.a(arrayList2);
    }

    private static TelephonyManager j(Context context) {
        return (TelephonyManager) context.getSystemService("phone");
    }

    @VisibleForTesting
    static long k() {
        Calendar.getInstance();
        return (long) (TimeZone.getDefault().getOffset(Calendar.getInstance().getTimeInMillis()) / 1000);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ a l(a aVar, b bVar) {
        URL url = bVar.f20953b;
        if (url == null) {
            return null;
        }
        r2.a.c(f20923h, "Following redirect to: %s", url);
        return aVar.a(bVar.f20953b);
    }

    private static InputStream m(InputStream inputStream, String str) throws IOException {
        return "gzip".equals(str) ? new GZIPInputStream(inputStream) : inputStream;
    }

    private static URL n(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e10) {
            throw new IllegalArgumentException("Invalid url: " + str, e10);
        }
    }

    public com.google.android.datatransport.runtime.j a(com.google.android.datatransport.runtime.j jVar) {
        NetworkInfo activeNetworkInfo = this.f20943b.getActiveNetworkInfo();
        return jVar.n().a(f20935t, Build.VERSION.SDK_INT).c("model", Build.MODEL).c(f20937v, Build.HARDWARE).c("device", Build.DEVICE).c(f20939x, Build.PRODUCT).c(f20940y, Build.ID).c(f20941z, Build.MANUFACTURER).c(A, Build.FINGERPRINT).b(E, k()).a(f20933r, g(activeNetworkInfo)).a(f20934s, f(activeNetworkInfo)).c(C, Locale.getDefault().getCountry()).c("locale", Locale.getDefault().getLanguage()).c(D, j(this.f20944c).getSimOperator()).c(F, Integer.toString(h(this.f20944c))).d();
    }

    public BackendResponse b(g gVar) {
        j i10 = i(gVar);
        URL url = this.f20945d;
        String str = null;
        if (gVar.d() != null) {
            try {
                a e10 = a.e(gVar.d());
                if (e10.f() != null) {
                    str = e10.f();
                }
                if (e10.g() != null) {
                    url = n(e10.g());
                }
            } catch (IllegalArgumentException unused) {
                return BackendResponse.a();
            }
        }
        try {
            b bVar = (b) s2.b.a(5, new a(url, i10, str), new b(this), new c());
            int i11 = bVar.f20952a;
            if (i11 == 200) {
                return BackendResponse.e(bVar.f20954c);
            }
            if (i11 < 500) {
                if (i11 != 404) {
                    return i11 == 400 ? BackendResponse.d() : BackendResponse.a();
                }
            }
            return BackendResponse.f();
        } catch (IOException e11) {
            r2.a.f(f20923h, "Could not make request to the backend", e11);
            return BackendResponse.f();
        }
    }
}
