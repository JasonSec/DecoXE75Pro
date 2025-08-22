package com.tplink.apps.network.cloud.basic.repo;

import com.tplink.cloud.repository.e;
import io.reactivex.q;
import io.reactivex.z;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import mb.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010&\u001a\u00020%\u0012\u0006\u0010$\u001a\u00020\u001f¢\u0006\u0004\b'\u0010(JB\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t\"\u0004\b\u0000\u0010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00032\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0007H\u0004JF\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000b0\t\"\u0004\b\u0000\u0010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00032\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0004J=\u0010\u000f\u001a\u00020\u000e\"\u0004\b\u0000\u0010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\u0010\r\u001a\u0004\u0018\u00018\u0000H\u0004¢\u0006\u0004\b\u000f\u0010\u0010J&\u0010\u0011\u001a\u00020\u000e2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003H\u0004J)\u0010\u0014\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0013\u001a\u00028\u0000H\u0004¢\u0006\u0004\b\u0014\u0010\u0015J-\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u0016\"\u0004\b\u0000\u0010\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0013\u001a\u00028\u0000H\u0004¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u001a\u001a\u00020\u000e\"\u0004\b\u0000\u0010\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0019\u001a\u00028\u0000H\u0004¢\u0006\u0004\b\u001a\u0010\u001bJ)\u0010\u001c\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0013\u001a\u00028\u0000H\u0004¢\u0006\u0004\b\u001c\u0010\u0015J-\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u0016\"\u0004\b\u0000\u0010\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0013\u001a\u00028\u0000H\u0004¢\u0006\u0004\b\u001d\u0010\u0018J'\u0010\u001e\u001a\u00020\u000e\"\u0004\b\u0000\u0010\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0019\u001a\u00028\u0000H\u0004¢\u0006\u0004\b\u001e\u0010\u001bR\u001a\u0010$\u001a\u00020\u001f8\u0004X\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006)"}, d2 = {"Lcom/tplink/apps/network/cloud/basic/repo/AbstractCloudStoreRepository;", "Lcom/tplink/cloud/repository/e;", "R", "", "accountKey", "moduleTag", "extrasTag", "Ljava/lang/Class;", "resultTypeClass", "Lio/reactivex/q;", "m2", "", "n2", "result", "Lkotlin/d1;", "s2", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V", "k2", "tag", "defaultValue", "q2", "(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;", "Lio/reactivex/z;", "r2", "(Ljava/lang/String;Ljava/lang/Object;)Lio/reactivex/z;", "info", "u2", "(Ljava/lang/String;Ljava/lang/Object;)V", "o2", "p2", "t2", "Lcom/tplink/apps/network/cloud/basic/repo/a;", "a", "Lcom/tplink/apps/network/cloud/basic/repo/a;", "l2", "()Lcom/tplink/apps/network/cloud/basic/repo/a;", "cloudCacheStore", "Lmb/d;", "accountContext", "<init>", "(Lmb/d;Lcom/tplink/apps/network/cloud/basic/repo/a;)V", "cloud_release"}, k = 1, mv = {1, 7, 1})
public abstract class AbstractCloudStoreRepository extends e {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final a f43622a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AbstractCloudStoreRepository(@NotNull d dVar, @NotNull a aVar) {
        super(dVar);
        f0.p(dVar, "accountContext");
        f0.p(aVar, "cloudCacheStore");
        this.f43622a = aVar;
    }

    /* access modifiers changed from: protected */
    public final void k2(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        if (str != null && str2 != null && str3 != null) {
            this.f43622a.i(str, str2, str3);
        }
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final a l2() {
        return this.f43622a;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final <R> q<R> m2(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable Class<R> cls) {
        return this.f43622a.h(str, str2, str3, cls);
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final <R> q<List<R>> n2(@Nullable String str, @Nullable String str2, @Nullable String str3, @NotNull Class<R> cls) {
        f0.p(cls, "resultTypeClass");
        return this.f43622a.j(str, str2, str3, cls);
    }

    /* access modifiers changed from: protected */
    @Nullable
    public final <R> R o2(@Nullable String str, R r10) {
        return this.f43622a.d(str, r10);
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final <R> z<R> p2(@Nullable String str, R r10) {
        return this.f43622a.b(str, r10);
    }

    /* access modifiers changed from: protected */
    @Nullable
    public final <R> R q2(@Nullable String str, R r10) {
        return this.f43622a.a(str, r10);
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final <R> z<R> r2(@Nullable String str, R r10) {
        return this.f43622a.f(str, r10);
    }

    /* access modifiers changed from: protected */
    public final <R> void s2(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable R r10) {
        if (r10 != null && str != null && str2 != null && str3 != null) {
            this.f43622a.k(str, str2, str3, r10);
        }
    }

    /* access modifiers changed from: protected */
    public final <R> void t2(@Nullable String str, R r10) {
        this.f43622a.c(str, r10);
    }

    /* access modifiers changed from: protected */
    public final <R> void u2(@Nullable String str, R r10) {
        this.f43622a.e(str, r10);
    }
}
