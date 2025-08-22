package com.tplink.tpm5.util.glide;

import com.bumptech.glide.load.model.o;
import com.bumptech.glide.load.model.p;
import com.bumptech.glide.load.model.s;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import okhttp3.e;
import okhttp3.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00102\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u000bB\u0013\b\u0007\u0012\b\b\u0002\u0010\r\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\u000fJ\u001c\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\t\u001a\u00020\bH\u0016R\u0014\u0010\r\u001a\u00020\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u0011"}, d2 = {"Lcom/tplink/tpm5/util/glide/g;", "Lcom/bumptech/glide/load/model/p;", "Lcom/tplink/tpm5/util/glide/f;", "Ljava/io/InputStream;", "Lcom/bumptech/glide/load/model/s;", "multiFactory", "Lcom/bumptech/glide/load/model/o;", "d", "Lkotlin/d1;", "c", "Lokhttp3/e$a;", "a", "Lokhttp3/e$a;", "client", "<init>", "(Lokhttp3/e$a;)V", "b", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class g implements p<f, InputStream> {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final a f79496b = new a((u) null);
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    public static volatile e.a f79497c;
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final e.a f79498a;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bR\u001e\u0010\u0003\u001a\u0004\u0018\u00010\u00028B@\u0002X\u000e¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/tplink/tpm5/util/glide/g$a;", "", "Lokhttp3/e$a;", "internalClient", "Lokhttp3/e$a;", "b", "()Lokhttp3/e$a;", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        /* access modifiers changed from: private */
        public final e.a b() {
            if (g.f79497c == null) {
                synchronized (g.class) {
                    if (g.f79497c == null) {
                        g.f79497c = new z();
                    }
                    d1 d1Var = d1.f92397a;
                }
            }
            return g.f79497c;
        }
    }

    @JvmOverloads
    public g() {
        this((e.a) null, 1, (u) null);
    }

    @JvmOverloads
    public g(@NotNull e.a aVar) {
        f0.p(aVar, "client");
        this.f79498a = aVar;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ g(okhttp3.e.a r1, int r2, kotlin.jvm.internal.u r3) {
        /*
            r0 = this;
            r2 = r2 & 1
            if (r2 == 0) goto L_0x000d
            com.tplink.tpm5.util.glide.g$a r1 = f79496b
            okhttp3.e$a r1 = r1.b()
            kotlin.jvm.internal.f0.m(r1)
        L_0x000d:
            r0.<init>(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.util.glide.g.<init>(okhttp3.e$a, int, kotlin.jvm.internal.u):void");
    }

    public void c() {
    }

    @NotNull
    public o<f, InputStream> d(@NotNull s sVar) {
        f0.p(sVar, "multiFactory");
        return new h(this.f79498a);
    }
}
