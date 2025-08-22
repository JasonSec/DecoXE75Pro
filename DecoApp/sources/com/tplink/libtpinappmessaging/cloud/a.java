package com.tplink.libtpinappmessaging.cloud;

import android.text.TextUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.d0;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000  2\u00020\u0001:\u0003\u000e\b\u000bB\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u000f¢\u0006\u0004\b\u001e\u0010\u001fJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\b\u001a\u00020\u0006H\u0002J\u0010\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0004H\u0002J\u0010\u0010\f\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0004H\u0002J\b\u0010\r\u001a\u00020\u0006H\u0016J\u0006\u0010\u000e\u001a\u00020\u0006R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u000f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u000f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0010R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0013R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u0016R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0019R\u0016\u0010\u001d\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006!"}, d2 = {"Lcom/tplink/libtpinappmessaging/cloud/a;", "Ljava/lang/Runnable;", "Ljava/net/URL;", "url", "", "redirectTimes", "Lkotlin/d1;", "e", "b", "statusCode", "", "c", "d", "run", "a", "", "Ljava/lang/String;", "filePathName", "Ljava/net/HttpURLConnection;", "Ljava/net/HttpURLConnection;", "urlConnection", "Ljava/io/InputStream;", "Ljava/io/InputStream;", "inputStream", "Ljava/io/OutputStream;", "Ljava/io/OutputStream;", "outputStream", "f", "Z", "isCancelled", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "g", "libtpinappmessaging_release"}, k = 1, mv = {1, 6, 0})
public final class a implements Runnable {
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public static final C0444a f55379g = new C0444a((u) null);
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private static final b f55380h = new b();

    /* renamed from: i  reason: collision with root package name */
    private static final int f55381i = 5;

    /* renamed from: j  reason: collision with root package name */
    private static final int f55382j = 10000;
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final String f55383a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f55384b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private HttpURLConnection f55385c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private InputStream f55386d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private OutputStream f55387e;

    /* renamed from: f  reason: collision with root package name */
    private volatile boolean f55388f;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\b\u0010\u0007¨\u0006\u000b"}, d2 = {"Lcom/tplink/libtpinappmessaging/cloud/a$a;", "", "Lcom/tplink/libtpinappmessaging/cloud/a$b;", "DEFAULT_CONNECTION_FACTORY", "Lcom/tplink/libtpinappmessaging/cloud/a$b;", "", "MAX_REDIRECT_TIMES", "I", "TIME_OUT", "<init>", "()V", "libtpinappmessaging_release"}, k = 1, mv = {1, 6, 0})
    /* renamed from: com.tplink.libtpinappmessaging.cloud.a$a  reason: collision with other inner class name */
    public static final class C0444a {
        private C0444a() {
        }

        public /* synthetic */ C0444a(u uVar) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lcom/tplink/libtpinappmessaging/cloud/a$b;", "Lcom/tplink/libtpinappmessaging/cloud/a$c;", "Ljava/net/URL;", "url", "Ljava/net/HttpURLConnection;", "a", "<init>", "()V", "libtpinappmessaging_release"}, k = 1, mv = {1, 6, 0})
    private static final class b implements c {
        @NotNull
        public HttpURLConnection a(@NotNull URL url) throws IOException {
            f0.p(url, "url");
            URLConnection openConnection = url.openConnection();
            if (openConnection != null) {
                return (HttpURLConnection) openConnection;
            }
            throw new NullPointerException("null cannot be cast to non-null type java.net.HttpURLConnection");
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b`\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0006"}, d2 = {"Lcom/tplink/libtpinappmessaging/cloud/a$c;", "", "Ljava/net/URL;", "url", "Ljava/net/HttpURLConnection;", "a", "libtpinappmessaging_release"}, k = 1, mv = {1, 6, 0})
    public interface c {
        @NotNull
        HttpURLConnection a(@NotNull URL url) throws IOException;
    }

    public a(@Nullable String str, @NotNull String str2) {
        f0.p(str2, "filePathName");
        this.f55383a = str;
        this.f55384b = str2;
    }

    private final void b() {
        d1 d1Var;
        try {
            Result.a aVar = Result.Companion;
            InputStream inputStream = this.f55386d;
            if (inputStream != null) {
                inputStream.close();
            }
            OutputStream outputStream = this.f55387e;
            if (outputStream != null) {
                outputStream.close();
                d1Var = d1.f92397a;
            } else {
                d1Var = null;
            }
            Result.m3constructorimpl(d1Var);
        } catch (Throwable th2) {
            Result.a aVar2 = Result.Companion;
            Result.m3constructorimpl(d0.a(th2));
        }
        HttpURLConnection httpURLConnection = this.f55385c;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        this.f55385c = null;
    }

    private final boolean c(int i10) {
        return i10 / 100 == 2;
    }

    private final boolean d(int i10) {
        return i10 / 100 == 3;
    }

    private final void e(URL url, int i10) {
        Object obj;
        try {
            Result.a aVar = Result.Companion;
            HttpURLConnection a10 = f55380h.a(url);
            this.f55385c = a10;
            if (a10 != null) {
                a10.setConnectTimeout(10000);
                a10.setReadTimeout(10000);
                a10.setUseCaches(false);
                a10.setDoInput(true);
                a10.setInstanceFollowRedirects(false);
                a10.connect();
                this.f55386d = a10.getInputStream();
            }
            if (!this.f55388f) {
                HttpURLConnection httpURLConnection = this.f55385c;
                if (httpURLConnection != null) {
                    f0.m(httpURLConnection);
                    int responseCode = httpURLConnection.getResponseCode();
                    if (c(responseCode)) {
                        HttpURLConnection httpURLConnection2 = this.f55385c;
                        f0.m(httpURLConnection2);
                        InputStream inputStream = httpURLConnection2.getInputStream();
                        if (inputStream != null) {
                            this.f55386d = inputStream;
                            File file = new File(this.f55384b);
                            if (file.exists()) {
                                file.delete();
                            }
                            file.createNewFile();
                            this.f55387e = new FileOutputStream(file);
                            byte[] bArr = new byte[4096];
                            while (true) {
                                InputStream inputStream2 = this.f55386d;
                                f0.m(inputStream2);
                                int read = inputStream2.read(bArr);
                                if (read == -1) {
                                    break;
                                }
                                OutputStream outputStream = this.f55387e;
                                f0.m(outputStream);
                                outputStream.write(bArr, 0, read);
                            }
                            OutputStream outputStream2 = this.f55387e;
                            f0.m(outputStream2);
                            outputStream2.flush();
                            OutputStream outputStream3 = this.f55387e;
                            f0.m(outputStream3);
                            outputStream3.close();
                            InputStream inputStream3 = this.f55386d;
                            f0.m(inputStream3);
                            inputStream3.close();
                        } else {
                            return;
                        }
                    } else if (d(responseCode)) {
                        HttpURLConnection httpURLConnection3 = this.f55385c;
                        f0.m(httpURLConnection3);
                        String headerField = httpURLConnection3.getHeaderField("Location");
                        if (!TextUtils.isEmpty(headerField)) {
                            b();
                            URL url2 = new URL(url, headerField);
                            if (i10 < 5) {
                                e(url2, i10 + 1);
                            }
                        } else {
                            return;
                        }
                    }
                    obj = Result.m3constructorimpl(d1.f92397a);
                    Throwable r52 = Result.m6exceptionOrNullimpl(obj);
                    if (r52 != null) {
                        r52.printStackTrace();
                    }
                }
            }
        } catch (Throwable th2) {
            Result.a aVar2 = Result.Companion;
            obj = Result.m3constructorimpl(d0.a(th2));
        }
    }

    public final void a() {
        this.f55388f = true;
    }

    public void run() {
        Object obj;
        if (!TextUtils.isEmpty(this.f55383a)) {
            try {
                Result.a aVar = Result.Companion;
                e(new URL(this.f55383a), 0);
                obj = Result.m3constructorimpl(d1.f92397a);
            } catch (Throwable th2) {
                Result.a aVar2 = Result.Companion;
                obj = Result.m3constructorimpl(d0.a(th2));
            }
            Throwable r02 = Result.m6exceptionOrNullimpl(obj);
            if (r02 != null) {
                r02.printStackTrace();
            }
        }
    }
}
