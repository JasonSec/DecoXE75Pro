package com.airbnb.lottie.network;

import android.content.Context;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import androidx.core.util.n;
import com.airbnb.lottie.f;
import com.airbnb.lottie.g;
import com.airbnb.lottie.m;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.zip.ZipInputStream;

public class b {

    /* renamed from: a  reason: collision with root package name */
    private final Context f17079a;

    /* renamed from: b  reason: collision with root package name */
    private final String f17080b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private final a f17081c;

    private b(Context context, String str, @Nullable String str2) {
        Context applicationContext = context.getApplicationContext();
        this.f17079a = applicationContext;
        this.f17080b = str;
        if (str2 == null) {
            this.f17081c = null;
        } else {
            this.f17081c = new a(applicationContext);
        }
    }

    @WorkerThread
    @Nullable
    private f a() {
        n<FileExtension, InputStream> b10;
        a aVar = this.f17081c;
        if (aVar == null || (b10 = aVar.b(this.f17080b)) == null) {
            return null;
        }
        FileExtension fileExtension = (FileExtension) b10.f9452a;
        InputStream inputStream = (InputStream) b10.f9453b;
        m<f> B = fileExtension == FileExtension.ZIP ? g.B(new ZipInputStream(inputStream), this.f17080b) : g.k(inputStream, this.f17080b);
        if (B.b() != null) {
            return B.b();
        }
        return null;
    }

    @WorkerThread
    private m<f> b() {
        try {
            return c();
        } catch (IOException e10) {
            return new m<>((Throwable) e10);
        }
    }

    @WorkerThread
    private m<f> c() throws IOException {
        com.airbnb.lottie.utils.f.a("Fetching " + this.f17080b);
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(this.f17080b).openConnection();
        httpURLConnection.setRequestMethod("GET");
        try {
            httpURLConnection.connect();
            if (httpURLConnection.getErrorStream() == null) {
                if (httpURLConnection.getResponseCode() == 200) {
                    m<f> g10 = g(httpURLConnection);
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("Completed fetch from network. Success: ");
                    sb2.append(g10.b() != null);
                    com.airbnb.lottie.utils.f.a(sb2.toString());
                    httpURLConnection.disconnect();
                    return g10;
                }
            }
            String f10 = f(httpURLConnection);
            return new m<>((Throwable) new IllegalArgumentException("Unable to fetch " + this.f17080b + ". Failed with " + httpURLConnection.getResponseCode() + "\n" + f10));
        } catch (Exception e10) {
            return new m<>((Throwable) e10);
        } finally {
            httpURLConnection.disconnect();
        }
    }

    public static m<f> e(Context context, String str, @Nullable String str2) {
        return new b(context, str, str2).d();
    }

    private String f(HttpURLConnection httpURLConnection) throws IOException {
        httpURLConnection.getResponseCode();
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getErrorStream()));
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            try {
                String readLine = bufferedReader.readLine();
                if (readLine != null) {
                    sb2.append(readLine);
                    sb2.append(10);
                } else {
                    try {
                        break;
                    } catch (Exception unused) {
                    }
                }
            } catch (Exception e10) {
                throw e10;
            } catch (Throwable th2) {
                try {
                    bufferedReader.close();
                } catch (Exception unused2) {
                }
                throw th2;
            }
        }
        bufferedReader.close();
        return sb2.toString();
    }

    @Nullable
    private m<f> g(HttpURLConnection httpURLConnection) throws IOException {
        m<f> mVar;
        FileExtension fileExtension;
        String contentType = httpURLConnection.getContentType();
        if (contentType == null) {
            contentType = "application/json";
        }
        if (contentType.contains("application/zip")) {
            com.airbnb.lottie.utils.f.a("Handling zip response.");
            fileExtension = FileExtension.ZIP;
            a aVar = this.f17081c;
            mVar = aVar == null ? g.B(new ZipInputStream(httpURLConnection.getInputStream()), (String) null) : g.B(new ZipInputStream(new FileInputStream(aVar.g(this.f17080b, httpURLConnection.getInputStream(), fileExtension))), this.f17080b);
        } else {
            com.airbnb.lottie.utils.f.a("Received json response.");
            fileExtension = FileExtension.JSON;
            a aVar2 = this.f17081c;
            mVar = aVar2 == null ? g.k(httpURLConnection.getInputStream(), (String) null) : g.k(new FileInputStream(new File(aVar2.g(this.f17080b, httpURLConnection.getInputStream(), fileExtension).getAbsolutePath())), this.f17080b);
        }
        if (!(this.f17081c == null || mVar.b() == null)) {
            this.f17081c.f(this.f17080b, fileExtension);
        }
        return mVar;
    }

    @WorkerThread
    public m<f> d() {
        f a10 = a();
        if (a10 != null) {
            return new m<>(a10);
        }
        com.airbnb.lottie.utils.f.a("Animation for " + this.f17080b + " not found in cache. Fetching from network.");
        return b();
    }
}
