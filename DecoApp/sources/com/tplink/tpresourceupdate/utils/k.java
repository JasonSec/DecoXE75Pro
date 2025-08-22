package com.tplink.tpresourceupdate.utils;

import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.d;
import com.bumptech.glide.load.f;
import com.bumptech.glide.load.model.o;
import com.bumptech.glide.load.model.p;
import com.bumptech.glide.load.model.s;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import ob.a;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0002H\u0016J.\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\f2\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016¨\u0006\u0011"}, d2 = {"Lcom/tplink/tpresourceupdate/utils/k;", "Lcom/bumptech/glide/load/model/o;", "Lcom/tplink/tpresourceupdate/utils/l;", "Ljava/io/InputStream;", "model", "", "d", "", "width", "height", "Lcom/bumptech/glide/load/f;", "options", "Lcom/bumptech/glide/load/model/o$a;", "c", "<init>", "()V", "a", "tpresourceupdate_release"}, k = 1, mv = {1, 6, 0})
public final class k implements o<l, InputStream> {

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u001c\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\t\u001a\u00020\bH\u0016¨\u0006\f"}, d2 = {"Lcom/tplink/tpresourceupdate/utils/k$a;", "Lcom/bumptech/glide/load/model/p;", "Lcom/tplink/tpresourceupdate/utils/l;", "Ljava/io/InputStream;", "Lcom/bumptech/glide/load/model/s;", "multiFactory", "Lcom/bumptech/glide/load/model/o;", "d", "Lkotlin/d1;", "c", "<init>", "()V", "tpresourceupdate_release"}, k = 1, mv = {1, 6, 0})
    public static final class a implements p<l, InputStream> {
        public void c() {
        }

        @NotNull
        public o<l, InputStream> d(@NotNull s sVar) {
            f0.p(sVar, "multiFactory");
            return new k();
        }
    }

    @Metadata(d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\"\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0010\u0010\u0006\u001a\f\u0012\b\b\u0000\u0012\u0004\u0018\u00010\u00020\u0005H\u0016J\b\u0010\t\u001a\u00020\u0007H\u0016J\b\u0010\n\u001a\u00020\u0007H\u0016J\u000e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000bH\u0016J\b\u0010\u000e\u001a\u00020\rH\u0016¨\u0006\u000f"}, d2 = {"com/tplink/tpresourceupdate/utils/k$b", "Lcom/bumptech/glide/load/data/d;", "Ljava/io/InputStream;", "Lcom/bumptech/glide/Priority;", "priority", "Lcom/bumptech/glide/load/data/d$a;", "callback", "Lkotlin/d1;", "f", "b", "cancel", "Ljava/lang/Class;", "a", "Lcom/bumptech/glide/load/DataSource;", "e", "tpresourceupdate_release"}, k = 1, mv = {1, 6, 0})
    public static final class b implements d<InputStream> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ l f80161a;

        b(l lVar) {
            this.f80161a = lVar;
        }

        @NotNull
        public Class<InputStream> a() {
            return InputStream.class;
        }

        public void b() {
        }

        public void cancel() {
        }

        @NotNull
        public DataSource e() {
            return DataSource.REMOTE;
        }

        public void f(@NotNull Priority priority, @NotNull d.a<? super InputStream> aVar) {
            f0.p(priority, "priority");
            f0.p(aVar, "callback");
            aVar.d(new FileInputStream(new File(this.f80161a.f())));
        }
    }

    @NotNull
    /* renamed from: c */
    public o.a<InputStream> b(@NotNull l lVar, int i10, int i11, @NotNull f fVar) {
        f0.p(lVar, a.e.f49635i);
        f0.p(fVar, "options");
        return new o.a<>(lVar, new b(lVar));
    }

    /* renamed from: d */
    public boolean a(@NotNull l lVar) {
        f0.p(lVar, a.e.f49635i);
        String f10 = lVar.f();
        f0.o(f10, "model.toStringUrl()");
        Locale locale = Locale.getDefault();
        f0.o(locale, "getDefault()");
        String lowerCase = f10.toLowerCase(locale);
        f0.o(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        return u.J1(lowerCase, com.tplink.tpresourceupdate.b.f79981r, false, 2, (Object) null);
    }
}
