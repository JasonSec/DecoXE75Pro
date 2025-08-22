package com.tplink.tpm5.util.glide;

import com.bumptech.glide.load.f;
import com.bumptech.glide.load.model.o;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import ob.a;
import okhttp3.e;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u000f¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0002H\u0016J.\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\r2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016R\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0015"}, d2 = {"Lcom/tplink/tpm5/util/glide/h;", "Lcom/bumptech/glide/load/model/o;", "Lcom/tplink/tpm5/util/glide/f;", "Ljava/io/InputStream;", "httpsUrlModel", "", "d", "model", "", "width", "height", "Lcom/bumptech/glide/load/f;", "options", "Lcom/bumptech/glide/load/model/o$a;", "c", "Lokhttp3/e$a;", "a", "Lokhttp3/e$a;", "client", "<init>", "(Lokhttp3/e$a;)V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class h implements o<f, InputStream> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final e.a f79499a;

    public h(@NotNull e.a aVar) {
        f0.p(aVar, "client");
        this.f79499a = aVar;
    }

    @NotNull
    /* renamed from: c */
    public o.a<InputStream> b(@NotNull f fVar, int i10, int i11, @NotNull f fVar2) {
        f0.p(fVar, a.e.f49635i);
        f0.p(fVar2, "options");
        return new o.a<>(fVar, new i(this.f79499a, fVar));
    }

    /* renamed from: d */
    public boolean a(@NotNull f fVar) {
        f0.p(fVar, "httpsUrlModel");
        return fVar.g();
    }
}
