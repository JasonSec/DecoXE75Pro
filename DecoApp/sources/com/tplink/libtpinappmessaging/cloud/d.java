package com.tplink.libtpinappmessaging.cloud;

import android.text.TextUtils;
import dd.e;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;

public class d implements Runnable {

    /* renamed from: k  reason: collision with root package name */
    private static final b f55398k = new a();

    /* renamed from: l  reason: collision with root package name */
    private static final int f55399l = 5;

    /* renamed from: a  reason: collision with root package name */
    private String f55400a;

    /* renamed from: b  reason: collision with root package name */
    private String f55401b;

    /* renamed from: c  reason: collision with root package name */
    private final int f55402c;

    /* renamed from: d  reason: collision with root package name */
    private final e f55403d;

    /* renamed from: e  reason: collision with root package name */
    private final b f55404e;

    /* renamed from: f  reason: collision with root package name */
    private HttpURLConnection f55405f;

    /* renamed from: g  reason: collision with root package name */
    private InputStream f55406g;

    /* renamed from: h  reason: collision with root package name */
    private OutputStream f55407h;

    /* renamed from: i  reason: collision with root package name */
    private volatile boolean f55408i;

    /* renamed from: j  reason: collision with root package name */
    private final String f55409j;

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

    private d(String str, String str2, int i10, String str3, e eVar, b bVar) {
        this.f55401b = str2;
        this.f55400a = str;
        this.f55402c = i10;
        this.f55404e = bVar;
        this.f55409j = str3 + File.separator + str2;
        this.f55403d = eVar;
    }

    public d(String str, String str2, String str3, e eVar) {
        this(str, str2, 10000, str3, eVar, f55398k);
    }

    private static boolean c(int i10) {
        return i10 / 100 == 2;
    }

    private static boolean d(int i10) {
        return i10 / 100 == 3;
    }

    public void a() {
        this.f55408i = true;
    }

    public void b() {
        InputStream inputStream = this.f55406g;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
        OutputStream outputStream = this.f55407h;
        if (outputStream != null) {
            try {
                outputStream.close();
            } catch (IOException unused2) {
            }
        }
        HttpURLConnection httpURLConnection = this.f55405f;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        this.f55405f = null;
    }

    public void e(URL url, int i10) {
        try {
            HttpURLConnection a10 = this.f55404e.a(url);
            this.f55405f = a10;
            a10.setConnectTimeout(this.f55402c);
            this.f55405f.setReadTimeout(this.f55402c);
            this.f55405f.setUseCaches(false);
            this.f55405f.setDoInput(true);
            this.f55405f.setInstanceFollowRedirects(false);
            this.f55405f.connect();
            this.f55406g = this.f55405f.getInputStream();
            if (!this.f55408i) {
                int responseCode = this.f55405f.getResponseCode();
                if (c(responseCode)) {
                    this.f55406g = this.f55405f.getInputStream();
                    File file = new File(this.f55409j);
                    if (file.exists()) {
                        file.delete();
                    }
                    file.createNewFile();
                    this.f55407h = new FileOutputStream(file);
                    byte[] bArr = new byte[4096];
                    while (true) {
                        int read = this.f55406g.read(bArr);
                        if (read != -1) {
                            this.f55407h.write(bArr, 0, read);
                        } else {
                            this.f55407h.flush();
                            this.f55407h.close();
                            this.f55406g.close();
                            this.f55403d.b(this.f55401b, this.f55409j);
                            return;
                        }
                    }
                } else if (d(responseCode)) {
                    String headerField = this.f55405f.getHeaderField("Location");
                    if (TextUtils.isEmpty(headerField)) {
                        e eVar = this.f55403d;
                        eVar.c("statusCode:" + responseCode);
                        return;
                    }
                    b();
                    URL url2 = new URL(url, headerField);
                    if (i10 < 5) {
                        e(url2, i10 + 1);
                    }
                } else {
                    e eVar2 = this.f55403d;
                    eVar2.c("statusCode:" + responseCode);
                }
            }
        } catch (IOException e10) {
            e10.printStackTrace();
            this.f55403d.c(e10.getMessage());
        }
    }

    public void run() {
        if (TextUtils.isEmpty(this.f55401b) || TextUtils.isEmpty(this.f55400a)) {
            this.f55403d.c("materialId or url empty!!!");
            return;
        }
        e eVar = this.f55403d;
        eVar.a("materialId:" + this.f55401b + " url:" + this.f55400a);
        try {
            e(new URL(this.f55400a), 0);
        } catch (IOException e10) {
            e10.printStackTrace();
        }
    }
}
