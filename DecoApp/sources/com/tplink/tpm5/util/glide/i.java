package com.tplink.tpm5.util.glide;

import androidx.core.app.NotificationCompat;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.HttpException;
import com.bumptech.glide.load.data.d;
import com.bumptech.glide.util.c;
import com.bumptech.glide.util.m;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import okhttp3.b0;
import okhttp3.d0;
import okhttp3.e;
import okhttp3.e0;
import okhttp3.f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 &2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u0015B\u0017\u0012\u0006\u0010\u0019\u001a\u00020\u0017\u0012\u0006\u0010\u001c\u001a\u00020\u001a¢\u0006\u0004\b$\u0010%J \u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\u0007\u001a\n\u0012\u0006\b\u0000\u0012\u00020\u00020\u0006H\u0016J\u0018\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016J\u0018\u0010\u0011\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016J\b\u0010\u0012\u001a\u00020\bH\u0016J\b\u0010\u0013\u001a\u00020\bH\u0016J\u000e\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00020\u0014H\u0016J\b\u0010\r\u001a\u00020\u0016H\u0016R\u0014\u0010\u0019\u001a\u00020\u00178\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u001a8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001bR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u001dR\u0018\u0010!\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010 R \u0010\u0007\u001a\f\u0012\u0006\b\u0000\u0012\u00020\u0002\u0018\u00010\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\r\u0010\"R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\t\u0010#¨\u0006'"}, d2 = {"Lcom/tplink/tpm5/util/glide/i;", "Lcom/bumptech/glide/load/data/d;", "Ljava/io/InputStream;", "Lokhttp3/f;", "Lcom/bumptech/glide/Priority;", "priority", "Lcom/bumptech/glide/load/data/d$a;", "callback", "Lkotlin/d1;", "f", "Lokhttp3/e;", "call", "Ljava/io/IOException;", "e", "c", "Lokhttp3/d0;", "response", "d", "b", "cancel", "Ljava/lang/Class;", "a", "Lcom/bumptech/glide/load/DataSource;", "Lokhttp3/e$a;", "Lokhttp3/e$a;", "client", "Lcom/tplink/tpm5/util/glide/f;", "Lcom/tplink/tpm5/util/glide/f;", "url", "Ljava/io/InputStream;", "stream", "Lokhttp3/e0;", "Lokhttp3/e0;", "responseBody", "Lcom/bumptech/glide/load/data/d$a;", "Lokhttp3/e;", "<init>", "(Lokhttp3/e$a;Lcom/tplink/tpm5/util/glide/f;)V", "g", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class i implements d<InputStream>, f {
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public static final a f79500g = new a((u) null);
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private static final String f79501h = "HttpsUrlStreamFetcher";
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final e.a f79502a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final f f79503b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private InputStream f79504c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private e0 f79505d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private d.a<? super InputStream> f79506e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private volatile e f79507f;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/tplink/tpm5/util/glide/i$a;", "", "", "TAG", "Ljava/lang/String;", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    public i(@NotNull e.a aVar, @NotNull f fVar) {
        f0.p(aVar, "client");
        f0.p(fVar, "url");
        this.f79502a = aVar;
        this.f79503b = fVar;
    }

    @NotNull
    public Class<InputStream> a() {
        return InputStream.class;
    }

    public void b() {
        try {
            InputStream inputStream = this.f79504c;
            if (inputStream != null) {
                f0.m(inputStream);
                inputStream.close();
            }
        } catch (IOException unused) {
        }
        e0 e0Var = this.f79505d;
        if (e0Var != null) {
            f0.m(e0Var);
            e0Var.close();
        }
        this.f79506e = null;
    }

    public void c(@NotNull e eVar, @NotNull IOException iOException) {
        f0.p(eVar, NotificationCompat.f8184q0);
        f0.p(iOException, "e");
        td.a.h(f79501h, iOException, "OkHttp failed to obtain result", new Object[0]);
        d.a<? super InputStream> aVar = this.f79506e;
        f0.m(aVar);
        aVar.c(iOException);
    }

    public void cancel() {
        e eVar = this.f79507f;
        if (eVar != null) {
            eVar.cancel();
        }
    }

    public void d(@NotNull e eVar, @NotNull d0 d0Var) {
        f0.p(eVar, NotificationCompat.f8184q0);
        f0.p(d0Var, "response");
        this.f79505d = d0Var.a();
        if (d0Var.y()) {
            long h10 = ((e0) m.d(this.f79505d)).h();
            e0 e0Var = this.f79505d;
            f0.m(e0Var);
            this.f79504c = c.c(e0Var.a(), h10);
            d.a<? super InputStream> aVar = this.f79506e;
            f0.m(aVar);
            aVar.d(this.f79504c);
            return;
        }
        d.a<? super InputStream> aVar2 = this.f79506e;
        f0.m(aVar2);
        aVar2.c(new HttpException(d0Var.z(), d0Var.h()));
    }

    @NotNull
    public DataSource e() {
        return DataSource.REMOTE;
    }

    public void f(@NotNull Priority priority, @NotNull d.a<? super InputStream> aVar) {
        f0.p(priority, "priority");
        f0.p(aVar, "callback");
        b0.a q10 = new b0.a().q(this.f79503b.h());
        for (Map.Entry next : this.f79503b.d().entrySet()) {
            q10.a((String) next.getKey(), (String) next.getValue());
        }
        b0 b10 = q10.b();
        this.f79506e = aVar;
        this.f79507f = this.f79502a.a(b10);
        e eVar = this.f79507f;
        f0.m(eVar);
        eVar.Q5(this);
    }
}
