package com.tplink.tpresourceupdate.packageinstall;

import com.tplink.tpresourceupdate.utils.Md5Utils;
import com.tplink.tpresourceupdate.utils.d;
import java.io.File;
import java.util.HashMap;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u000b2\u00020\u0001:\u0001\u0016B\u0017\u0012\u0006\u0010\u0018\u001a\u00020\u0015\u0012\u0006\u0010\u001c\u001a\u00020\u0019¢\u0006\u0004\b'\u0010(J\u0018\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0002J\u0018\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0002J\u0018\u0010\b\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0002J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0018\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0002H\u0002J\u0018\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0002H\u0002J\u0016\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u0002J\u001e\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR0\u0010 \u001a\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00110\u001dj\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0011`\u001e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001fR\u0014\u0010#\u001a\u00020!8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\"R\u0014\u0010&\u001a\u00020$8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010%¨\u0006)"}, d2 = {"Lcom/tplink/tpresourceupdate/packageinstall/c;", "", "", "packageName", "packageMd5", "", "j", "k", "l", "Lkotlin/d1;", "g", "f", "Ljava/io/File;", "c", "md5", "e", "d", "Lcom/tplink/tpresourceupdate/packageinstall/b;", "installListener", "h", "i", "Lcom/tplink/tpresourceupdate/resourceconfig/a;", "a", "Lcom/tplink/tpresourceupdate/resourceconfig/a;", "mTPPackageConfigManager", "Lcom/tplink/tpresourceupdate/eventreport/a;", "b", "Lcom/tplink/tpresourceupdate/eventreport/a;", "mEventReporter", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "Ljava/util/HashMap;", "listenerMap", "Lcom/tplink/tpresourceupdate/packageinstall/a;", "Lcom/tplink/tpresourceupdate/packageinstall/a;", "mUnzipThreadFactory", "Ljava/util/concurrent/ThreadPoolExecutor;", "Ljava/util/concurrent/ThreadPoolExecutor;", "mUnzipExecutorService", "<init>", "(Lcom/tplink/tpresourceupdate/resourceconfig/a;Lcom/tplink/tpresourceupdate/eventreport/a;)V", "tpresourceupdate_release"}, k = 1, mv = {1, 6, 0})
public final class c {
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public static final a f80059f = new a((u) null);

    /* renamed from: g  reason: collision with root package name */
    public static final int f80060g = 10003;

    /* renamed from: h  reason: collision with root package name */
    public static final int f80061h = 10004;

    /* renamed from: i  reason: collision with root package name */
    public static final int f80062i = 10005;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    public static final String f80063j = "TPResourceInstallManager - install failed, file not exist";
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    public static final String f80064k = "TPResourceInstallManager - install failed, md5 not match";
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    public static final String f80065l = "TPResourceInstallManager - install failed, unknown exception occurs when unzipping";
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final com.tplink.tpresourceupdate.resourceconfig.a f80066a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final com.tplink.tpresourceupdate.eventreport.a f80067b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final HashMap<String, b> f80068c = new HashMap<>();
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final a f80069d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final ThreadPoolExecutor f80070e;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0006XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00058\u0006XT¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\n\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\u00058\u0006XT¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007¨\u0006\u000e"}, d2 = {"Lcom/tplink/tpresourceupdate/packageinstall/c$a;", "", "", "FILE_NOT_EXIST", "Ljava/lang/String;", "", "FILE_NOT_EXIST_CODE", "I", "MD5_NOT_MATCH", "MD5_NOT_MATCH_CODE", "UNZIP_FAILED", "UNZIP_FAILED_CODE", "<init>", "()V", "tpresourceupdate_release"}, k = 1, mv = {1, 6, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¨\u0006\b"}, d2 = {"com/tplink/tpresourceupdate/packageinstall/c$b", "Lcom/tplink/tpresourceupdate/packageinstall/d;", "", "packageName", "", "isSucceed", "Lkotlin/d1;", "a", "tpresourceupdate_release"}, k = 1, mv = {1, 6, 0})
    public static final class b implements d {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c f80071a;

        b(c cVar) {
            this.f80071a = cVar;
        }

        public void a(@NotNull String str, boolean z10) {
            f0.p(str, "packageName");
            if (z10) {
                this.f80071a.g(str);
            } else {
                this.f80071a.f(str);
            }
        }
    }

    public c(@NotNull com.tplink.tpresourceupdate.resourceconfig.a aVar, @NotNull com.tplink.tpresourceupdate.eventreport.a aVar2) {
        f0.p(aVar, "mTPPackageConfigManager");
        f0.p(aVar2, "mEventReporter");
        this.f80066a = aVar;
        this.f80067b = aVar2;
        a aVar3 = new a("TPPackageUpdate-TPPackageInstallManager");
        this.f80069d = aVar3;
        this.f80070e = new ThreadPoolExecutor(Runtime.getRuntime().availableProcessors() * 2, Integer.MAX_VALUE, 30, TimeUnit.SECONDS, new SynchronousQueue(), aVar3, new ThreadPoolExecutor.CallerRunsPolicy());
    }

    private final File c(String str) {
        return new File(this.f80066a.i(), str);
    }

    private final File d(String str, String str2) {
        return new File(new File(c(str), str2), com.tplink.tpresourceupdate.b.f79972i);
    }

    private final File e(String str, String str2) {
        return new File(new File(c(str), str2), com.tplink.tpresourceupdate.b.f79968e);
    }

    /* access modifiers changed from: private */
    public final void f(String str) {
        b bVar = this.f80068c.get(str);
        this.f80067b.j(str, f80062i);
        if (bVar != null) {
            bVar.b(f80062i, f80065l);
        }
        this.f80068c.remove(str);
    }

    /* access modifiers changed from: private */
    public final void g(String str) {
        String j10 = this.f80066a.j(str);
        d dVar = d.f80153a;
        dVar.A(this.f80066a.i() + i.c.f16177b + str, j10);
        this.f80066a.y(str);
        b bVar = this.f80068c.get(str);
        if (bVar != null) {
            bVar.a();
        }
        this.f80068c.remove(str);
        this.f80067b.l(str);
    }

    private final boolean j(String str, String str2) {
        return e(str, str2).exists();
    }

    private final boolean k(String str, String str2) {
        if (str2.length() == 0) {
            return false;
        }
        return Md5Utils.f80150a.b(e(str, str2), str2);
    }

    private final boolean l(String str, String str2) {
        if (str2.length() == 0) {
            return false;
        }
        this.f80070e.execute(new g(str, e(str, str2), d(str, str2), new b(this)));
        return true;
    }

    public final void h(@NotNull b bVar, @NotNull String str) {
        f0.p(bVar, "installListener");
        f0.p(str, "packageName");
        i(bVar, str, this.f80066a.j(str));
    }

    public final void i(@NotNull b bVar, @NotNull String str, @NotNull String str2) {
        f0.p(bVar, "installListener");
        f0.p(str, "packageName");
        f0.p(str2, "packageMd5");
        this.f80067b.k(str);
        if (!j(str, str2)) {
            this.f80067b.j(str, f80060g);
            bVar.b(f80060g, f80063j);
        } else if (!k(str, str2)) {
            this.f80067b.j(str, f80061h);
            d.f80153a.e(e(str, str2));
            bVar.b(f80061h, f80064k);
        } else {
            this.f80068c.put(str, bVar);
            if (!l(str, str2)) {
                f(str);
            }
        }
    }
}
