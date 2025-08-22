package com.tplink.tpresourceupdate.packageinstall;

import android.os.Handler;
import android.os.Looper;
import com.tplink.tpresourceupdate.utils.d;
import com.tplink.tpresourceupdate.utils.e;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\u000b\u001a\u00020\b\u0012\u0006\u0010\r\u001a\u00020\b\u0012\u0006\u0010\u0011\u001a\u00020\u000e¢\u0006\u0004\b\u0016\u0010\u0017J\b\u0010\u0003\u001a\u00020\u0002H\u0016R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\r\u001a\u00020\b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\f\u0010\nR\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0018"}, d2 = {"Lcom/tplink/tpresourceupdate/packageinstall/g;", "Ljava/lang/Runnable;", "Lkotlin/d1;", "run", "", "a", "Ljava/lang/String;", "packageName", "Ljava/io/File;", "b", "Ljava/io/File;", "zipFile", "c", "unzipDir", "Lcom/tplink/tpresourceupdate/packageinstall/d;", "d", "Lcom/tplink/tpresourceupdate/packageinstall/d;", "unzipListener", "Landroid/os/Handler;", "e", "Landroid/os/Handler;", "mHandler", "<init>", "(Ljava/lang/String;Ljava/io/File;Ljava/io/File;Lcom/tplink/tpresourceupdate/packageinstall/d;)V", "tpresourceupdate_release"}, k = 1, mv = {1, 6, 0})
public final class g implements Runnable {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f80074a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final File f80075b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final File f80076c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final d f80077d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final Handler f80078e = new Handler(Looper.getMainLooper());

    public g(@NotNull String str, @NotNull File file, @NotNull File file2, @NotNull d dVar) {
        f0.p(str, "packageName");
        f0.p(file, "zipFile");
        f0.p(file2, "unzipDir");
        f0.p(dVar, "unzipListener");
        this.f80074a = str;
        this.f80075b = file;
        this.f80076c = file2;
        this.f80077d = dVar;
    }

    /* access modifiers changed from: private */
    public static final void c(g gVar) {
        f0.p(gVar, "this$0");
        gVar.f80077d.a(gVar.f80074a, true);
    }

    /* access modifiers changed from: private */
    public static final void d(g gVar) {
        f0.p(gVar, "this$0");
        gVar.f80077d.a(gVar.f80074a, false);
    }

    public void run() {
        try {
            d dVar = d.f80153a;
            dVar.F(this.f80075b, this.f80076c);
            dVar.e(this.f80075b);
            this.f80078e.post(new e(this));
        } catch (Exception unused) {
            d.f80153a.e(this.f80076c);
            this.f80078e.post(new f(this));
            e.a aVar = e.f80154a;
            aVar.b(new Throwable("Unzip failed, zip file path:" + this.f80075b.getAbsolutePath() + ", unzip path:" + this.f80076c.getAbsolutePath() + '.'));
        }
    }
}
