package com.bumptech.glide.load.data;

import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.HttpException;
import com.bumptech.glide.load.data.d;
import com.bumptech.glide.load.model.h;
import com.bumptech.glide.util.c;
import com.bumptech.glide.util.i;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Map;

public class j implements d<InputStream> {

    /* renamed from: g  reason: collision with root package name */
    private static final String f18655g = "HttpUrlFetcher";

    /* renamed from: h  reason: collision with root package name */
    private static final int f18656h = 5;
    @VisibleForTesting

    /* renamed from: i  reason: collision with root package name */
    static final String f18657i = "Location";
    @VisibleForTesting

    /* renamed from: j  reason: collision with root package name */
    static final b f18658j = new a();
    @VisibleForTesting

    /* renamed from: k  reason: collision with root package name */
    static final int f18659k = -1;

    /* renamed from: a  reason: collision with root package name */
    private final h f18660a;

    /* renamed from: b  reason: collision with root package name */
    private final int f18661b;

    /* renamed from: c  reason: collision with root package name */
    private final b f18662c;

    /* renamed from: d  reason: collision with root package name */
    private HttpURLConnection f18663d;

    /* renamed from: e  reason: collision with root package name */
    private InputStream f18664e;

    /* renamed from: f  reason: collision with root package name */
    private volatile boolean f18665f;

    private static class a implements b {
        a() {
        }

        public HttpURLConnection a(URL url) throws IOException {
            return (HttpURLConnection) url.openConnection();
        }
    }

    interface b {
        HttpURLConnection a(URL url) throws IOException;
    }

    public j(h hVar, int i10) {
        this(hVar, i10, f18658j);
    }

    @VisibleForTesting
    j(h hVar, int i10, b bVar) {
        this.f18660a = hVar;
        this.f18661b = i10;
        this.f18662c = bVar;
    }

    private HttpURLConnection c(URL url, Map<String, String> map) throws HttpException {
        try {
            HttpURLConnection a10 = this.f18662c.a(url);
            for (Map.Entry next : map.entrySet()) {
                a10.addRequestProperty((String) next.getKey(), (String) next.getValue());
            }
            a10.setConnectTimeout(this.f18661b);
            a10.setReadTimeout(this.f18661b);
            a10.setUseCaches(false);
            a10.setDoInput(true);
            a10.setInstanceFollowRedirects(false);
            return a10;
        } catch (IOException e10) {
            throw new HttpException("URL.openConnection threw", 0, e10);
        }
    }

    private static int d(HttpURLConnection httpURLConnection) {
        try {
            return httpURLConnection.getResponseCode();
        } catch (IOException e10) {
            if (!Log.isLoggable(f18655g, 3)) {
                return -1;
            }
            Log.d(f18655g, "Failed to get a response code", e10);
            return -1;
        }
    }

    private InputStream g(HttpURLConnection httpURLConnection) throws HttpException {
        InputStream inputStream;
        try {
            if (TextUtils.isEmpty(httpURLConnection.getContentEncoding())) {
                inputStream = c.c(httpURLConnection.getInputStream(), (long) httpURLConnection.getContentLength());
            } else {
                if (Log.isLoggable(f18655g, 3)) {
                    Log.d(f18655g, "Got non empty content encoding: " + httpURLConnection.getContentEncoding());
                }
                inputStream = httpURLConnection.getInputStream();
            }
            this.f18664e = inputStream;
            return this.f18664e;
        } catch (IOException e10) {
            throw new HttpException("Failed to obtain InputStream", d(httpURLConnection), e10);
        }
    }

    private static boolean h(int i10) {
        return i10 / 100 == 2;
    }

    private static boolean i(int i10) {
        return i10 / 100 == 3;
    }

    private InputStream j(URL url, int i10, URL url2, Map<String, String> map) throws HttpException {
        if (i10 < 5) {
            if (url2 != null) {
                try {
                    if (url.toURI().equals(url2.toURI())) {
                        throw new HttpException("In re-direct loop", -1);
                    }
                } catch (URISyntaxException unused) {
                }
            }
            HttpURLConnection c10 = c(url, map);
            this.f18663d = c10;
            try {
                c10.connect();
                this.f18664e = this.f18663d.getInputStream();
                if (this.f18665f) {
                    return null;
                }
                int d10 = d(this.f18663d);
                if (h(d10)) {
                    return g(this.f18663d);
                }
                if (i(d10)) {
                    String headerField = this.f18663d.getHeaderField("Location");
                    if (!TextUtils.isEmpty(headerField)) {
                        try {
                            URL url3 = new URL(url, headerField);
                            b();
                            return j(url3, i10 + 1, url, map);
                        } catch (MalformedURLException e10) {
                            throw new HttpException("Bad redirect url: " + headerField, d10, e10);
                        }
                    } else {
                        throw new HttpException("Received empty or null redirect url", d10);
                    }
                } else if (d10 == -1) {
                    throw new HttpException(d10);
                } else {
                    try {
                        throw new HttpException(this.f18663d.getResponseMessage(), d10);
                    } catch (IOException e11) {
                        throw new HttpException("Failed to get a response message", d10, e11);
                    }
                }
            } catch (IOException e12) {
                throw new HttpException("Failed to connect or obtain data", d(this.f18663d), e12);
            }
        } else {
            throw new HttpException("Too many (> 5) redirects!", -1);
        }
    }

    @NonNull
    public Class<InputStream> a() {
        return InputStream.class;
    }

    public void b() {
        InputStream inputStream = this.f18664e;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
        HttpURLConnection httpURLConnection = this.f18663d;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        this.f18663d = null;
    }

    public void cancel() {
        this.f18665f = true;
    }

    @NonNull
    public DataSource e() {
        return DataSource.REMOTE;
    }

    public void f(@NonNull Priority priority, @NonNull d.a<? super InputStream> aVar) {
        StringBuilder sb2;
        long b10 = i.b();
        try {
            aVar.d(j(this.f18660a.i(), 0, (URL) null, this.f18660a.e()));
            if (Log.isLoggable(f18655g, 2)) {
                sb2 = new StringBuilder();
                sb2.append("Finished http url fetcher fetch in ");
                sb2.append(i.a(b10));
                Log.v(f18655g, sb2.toString());
            }
        } catch (IOException e10) {
            if (Log.isLoggable(f18655g, 3)) {
                Log.d(f18655g, "Failed to load data for url", e10);
            }
            aVar.c(e10);
            if (Log.isLoggable(f18655g, 2)) {
                sb2 = new StringBuilder();
            }
        } catch (Throwable th2) {
            if (Log.isLoggable(f18655g, 2)) {
                Log.v(f18655g, "Finished http url fetcher fetch in " + i.a(b10));
            }
            throw th2;
        }
    }
}
