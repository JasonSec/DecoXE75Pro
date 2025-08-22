package com.tplink.base.ndt7;

import androidx.core.app.NotificationCompat;
import com.google.gson.Gson;
import com.tplink.base.ndt7.a;
import gb.c;
import gb.d;
import gb.h;
import gb.i;
import gb.k;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import okhttp3.b0;
import okhttp3.c0;
import okhttp3.d0;
import okhttp3.e;
import okhttp3.e0;
import okhttp3.f;
import okhttp3.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u00002\u00020\u0001:\u0001&B\u0007¢\u0006\u0004\b$\u0010%J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0018\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0018\u0010\u000b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\n\u0010\r\u001a\u0004\u0018\u00010\fH\u0002J\u0006\u0010\u000e\u001a\u00020\u0006J\u0006\u0010\u000f\u001a\u00020\u0006J\u0006\u0010\u0010\u001a\u00020\u0006J\u0006\u0010\u0011\u001a\u00020\u0006R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001b\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010\"\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006'"}, d2 = {"Lcom/tplink/base/ndt7/NDTTest;", "Lcom/tplink/base/ndt7/a;", "Lgb/k;", "urls", "Ljava/util/concurrent/Semaphore;", "speedTestLock", "Lkotlin/d1;", "selectTestType", "", "url", "startUpload", "startDownload", "Lokhttp3/e;", "getHostname", "getSpeedTestServerAndStart", "getSpeedTestServer", "startTest", "stopTest", "Lcom/tplink/base/ndt7/b;", "downloader", "Lcom/tplink/base/ndt7/b;", "Lcom/tplink/base/ndt7/e;", "uploader", "Lcom/tplink/base/ndt7/e;", "Ljava/util/concurrent/ExecutorService;", "executorService", "Ljava/util/concurrent/ExecutorService;", "runLock", "Ljava/util/concurrent/Semaphore;", "", "Lgb/i;", "hostInfoResult", "Ljava/util/List;", "Lokhttp3/z;", "httpClient", "Lokhttp3/z;", "<init>", "()V", "TestType", "libNTC_release"}, k = 1, mv = {1, 7, 1})
public abstract class NDTTest implements a {
    @Nullable
    private b downloader;
    @Nullable
    private ExecutorService executorService;
    /* access modifiers changed from: private */
    @Nullable
    public List<i> hostInfoResult;
    @Nullable
    private z httpClient;
    @NotNull
    private Semaphore runLock = new Semaphore(1);
    @Nullable
    private e uploader;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/tplink/base/ndt7/NDTTest$TestType;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "UPLOAD", "DOWNLOAD", "DOWNLOAD_AND_UPLOAD", "libNTC_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public enum TestType {
        UPLOAD("upload"),
        DOWNLOAD("download"),
        DOWNLOAD_AND_UPLOAD("DownloadAndUpload");
        
        @NotNull
        private final String value;

        private TestType(String str) {
            this.value = str;
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0018\u0010\n\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¨\u0006\u000b"}, d2 = {"com/tplink/base/ndt7/NDTTest$a", "Lokhttp3/f;", "Lokhttp3/e;", "call", "Ljava/io/IOException;", "e", "Lkotlin/d1;", "c", "Lokhttp3/d0;", "response", "d", "libNTC_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements f {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ NDTTest f45277a;

        a(NDTTest nDTTest) {
            this.f45277a = nDTTest;
        }

        public void c(@NotNull e eVar, @NotNull IOException iOException) {
            f0.p(eVar, NotificationCompat.f8184q0);
            f0.p(iOException, "e");
            this.f45277a.onServerGetFinish(iOException);
        }

        public void d(@NotNull e eVar, @NotNull d0 d0Var) {
            f0.p(eVar, NotificationCompat.f8184q0);
            f0.p(d0Var, "response");
            try {
                Gson gson = new Gson();
                e0 a10 = d0Var.a();
                Object n10 = gson.n(a10 != null ? a10.y() : null, gb.f.class);
                f0.o(n10, "Gson().fromJson(response…nameResponse::class.java)");
                this.f45277a.hostInfoResult = ((gb.f) n10).d();
                NDTTest nDTTest = this.f45277a;
                nDTTest.onServerListGet(nDTTest.hostInfoResult);
            } catch (Exception e10) {
                this.f45277a.onServerGetFinish(e10);
            }
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0018\u0010\n\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¨\u0006\u000b"}, d2 = {"com/tplink/base/ndt7/NDTTest$b", "Lokhttp3/f;", "Lokhttp3/e;", "call", "Ljava/io/IOException;", "e", "Lkotlin/d1;", "c", "Lokhttp3/d0;", "response", "d", "libNTC_release"}, k = 1, mv = {1, 7, 1})
    public static final class b implements f {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ NDTTest f45278a;

        b(NDTTest nDTTest) {
            this.f45278a = nDTTest;
        }

        public void c(@NotNull e eVar, @NotNull IOException iOException) {
            f0.p(eVar, NotificationCompat.f8184q0);
            f0.p(iOException, "e");
            this.f45278a.onServerGetFinish(iOException);
        }

        public void d(@NotNull e eVar, @NotNull d0 d0Var) {
            f0.p(eVar, NotificationCompat.f8184q0);
            f0.p(d0Var, "response");
            try {
                Gson gson = new Gson();
                e0 a10 = d0Var.a();
                Object n10 = gson.n(a10 != null ? a10.y() : null, gb.f.class);
                f0.o(n10, "Gson().fromJson(response…nameResponse::class.java)");
                this.f45278a.hostInfoResult = ((gb.f) n10).d();
                this.f45278a.startTest();
            } catch (Exception e10) {
                this.f45278a.onServerGetFinish(e10);
            }
        }
    }

    public NDTTest() {
        if (this.httpClient == null) {
            this.httpClient = hb.b.b(hb.b.f47961a, 0, 0, 0, 7, (Object) null);
        }
    }

    private final e getHostname() {
        b0 b10 = new b0.a().j("GET", (c0) null).q("https://locate.measurementlab.net/v2/nearest/ndt/ndt7?client_name=ndt7-android&client_version=1.0").b();
        z zVar = this.httpClient;
        if (zVar != null) {
            return zVar.a(b10);
        }
        return null;
    }

    private final void selectTestType(k kVar, Semaphore semaphore) {
        ExecutorService executorService2 = this.executorService;
        if (executorService2 != null) {
            executorService2.submit(new c(this, kVar, semaphore));
        }
        ExecutorService executorService3 = this.executorService;
        if (executorService3 != null) {
            executorService3.submit(new d(this, kVar, semaphore));
        }
        this.runLock.release();
    }

    /* access modifiers changed from: private */
    public static final void selectTestType$lambda$1(NDTTest nDTTest, k kVar, Semaphore semaphore) {
        f0.p(nDTTest, "this$0");
        f0.p(kVar, "$urls");
        f0.p(semaphore, "$speedTestLock");
        nDTTest.startDownload(kVar.h(), semaphore);
    }

    /* access modifiers changed from: private */
    public static final void selectTestType$lambda$2(NDTTest nDTTest, k kVar, Semaphore semaphore) {
        f0.p(nDTTest, "this$0");
        f0.p(kVar, "$urls");
        f0.p(semaphore, "$speedTestLock");
        nDTTest.startUpload(kVar.j(), semaphore);
    }

    private final void startDownload(String str, Semaphore semaphore) {
        try {
            semaphore.tryAcquire(20, TimeUnit.SECONDS);
            b bVar = this.downloader;
            if (bVar != null) {
                bVar.g(str, this.httpClient);
            }
        } catch (InterruptedException unused) {
        }
    }

    private final void startUpload(String str, Semaphore semaphore) {
        try {
            semaphore.tryAcquire(20, TimeUnit.SECONDS);
            e eVar = this.uploader;
            if (eVar != null) {
                eVar.g(str, this.httpClient);
            }
        } catch (InterruptedException unused) {
        }
    }

    public final void getSpeedTestServer() {
        e hostname = getHostname();
        if (hostname != null) {
            hostname.Q5(new a(this));
        }
    }

    public final void getSpeedTestServerAndStart() {
        e hostname = getHostname();
        if (hostname != null) {
            hostname.Q5(new b(this));
        }
    }

    public void onDownloadProgress(@NotNull d dVar) {
        a.C0389a.a(this, dVar);
    }

    public void onFinished(@Nullable d dVar, @Nullable Throwable th2, @Nullable TestType testType) {
        a.C0389a.b(this, dVar, th2, testType);
    }

    public void onMeasurementDownloadProgress(@NotNull h hVar) {
        a.C0389a.c(this, hVar);
    }

    public void onMeasurementUploadProgress(@NotNull h hVar) {
        a.C0389a.d(this, hVar);
    }

    public void onServerGetFinish(@Nullable Throwable th2) {
        a.C0389a.e(this, th2);
    }

    public void onServerListGet(@Nullable List<i> list) {
        a.C0389a.f(this, list);
    }

    public void onUploadProgress(@NotNull d dVar) {
        a.C0389a.g(this, dVar);
    }

    public final void startTest() {
        i iVar;
        k h10;
        if (this.runLock.tryAcquire() && this.hostInfoResult != null) {
            this.executorService = Executors.newSingleThreadScheduledExecutor();
            Semaphore semaphore = new Semaphore(1);
            try {
                c cVar = new c(new NDTTest$startTest$downloadCbRegistry$1(this), new NDTTest$startTest$downloadCbRegistry$2(this), new NDTTest$startTest$downloadCbRegistry$3(this));
                c cVar2 = new c(new NDTTest$startTest$uploadCbRegistry$1(this), new NDTTest$startTest$uploadCbRegistry$2(this), new NDTTest$startTest$uploadCbRegistry$3(this));
                ExecutorService executorService2 = this.executorService;
                f0.m(executorService2);
                this.downloader = new b(cVar, executorService2, semaphore);
                ExecutorService executorService3 = this.executorService;
                f0.m(executorService3);
                this.uploader = new e(cVar2, executorService3, semaphore);
                List<i> list = this.hostInfoResult;
                if (list != null && (iVar = list.get(0)) != null && (h10 = iVar.h()) != null) {
                    selectTestType(h10, semaphore);
                }
            } catch (Exception e10) {
                throw e10;
            }
        }
    }

    public final void stopTest() {
        ExecutorService executorService2 = this.executorService;
        if (executorService2 != null) {
            executorService2.shutdownNow();
        }
        b bVar = this.downloader;
        if (bVar != null) {
            bVar.h();
        }
        e eVar = this.uploader;
        if (eVar != null) {
            eVar.h();
        }
        this.runLock.release();
    }
}
