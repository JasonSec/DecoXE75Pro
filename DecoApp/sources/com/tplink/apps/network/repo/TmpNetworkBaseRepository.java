package com.tplink.apps.network.repo;

import androidx.lifecycle.f0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.tmp.AppClient;
import com.tplink.apps.network.tmp.v;
import com.tplink.apps.network.tmp.y;
import com.tplink.apps.network.tmp.z;
import com.tplink.tpm5.component.appwidget.i;
import gm.l;
import io.reactivex.e0;
import io.reactivex.q;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.u;
import ol.g;
import ol.o;
import org.apache.commons.net.nntp.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003B#\b\u0007\u0012\u0006\u0010@\u001a\u00028\u0000\u0012\u0006\u0010C\u001a\u00020B\u0012\b\b\u0002\u0010F\u001a\u00020E¢\u0006\u0004\bH\u0010IJ\u000f\u0010\u0004\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0007\u001a\u00020\u0006H\u0016JG\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00020\u0011\"\u0004\b\u0001\u0010\b\"\u0004\b\u0002\u0010\t2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00028\u00012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0018\u001a\u00020\u0015H\u0000¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u001a\u001a\u00020\u0015H\u0000¢\u0006\u0004\b\u0019\u0010\u0017J3\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00010\u001f\"\u0004\b\u0001\u0010\u001b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00010\rH\u0000¢\u0006\u0004\b \u0010!J)\u0010&\u001a\u00020\u0015\"\u0004\b\u0001\u0010\u001b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u0010#\u001a\u0004\u0018\u00018\u0001H\u0000¢\u0006\u0004\b$\u0010%J,\u0010'\u001a\b\u0012\u0004\u0012\u00028\u00010\u001f\"\u0004\b\u0001\u0010\u001b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00010\rH\u0004J2\u0010)\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010(0\u001f\"\u0004\b\u0001\u0010\u001b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00010\rH\u0004J)\u0010*\u001a\u00020\u0015\"\u0004\b\u0001\u0010\u001b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u0010#\u001a\u0004\u0018\u00018\u0001H\u0004¢\u0006\u0004\b*\u0010%J\u0012\u0010+\u001a\u00020\u00152\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0004J¯\u0001\u00104\u001a\b\u0012\u0004\u0012\u00028\u00030\u001f\"\u0004\b\u0001\u0010\b\"\b\b\u0002\u0010\t*\u00020\u0003\"\u0004\b\u0003\u0010\u001b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00028\u00012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00020\r2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00030\r2\u0012\u0010-\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030,2\u0010\b\u0002\u00100\u001a\n\u0012\u0004\u0012\u00020/\u0018\u00010.2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u001a\b\u0002\u00103\u001a\u0014\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00018\u0003\u0018\u000102\u0018\u000101H\u0005¢\u0006\u0004\b4\u00105JÕ\u0001\u0010:\u001a\b\u0012\u0004\u0012\u00028\u00020\u001f\"\u0004\b\u0001\u0010\b\"\b\b\u0002\u0010\t*\u00020\u0003\"\u0004\b\u0003\u0010\u001b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00028\u00012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00020\r2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00030\r2\u0012\u0010-\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030,2\n\b\u0002\u00106\u001a\u0004\u0018\u00018\u00022\u0010\b\u0002\u00108\u001a\n\u0012\u0004\u0012\u00028\u0003\u0018\u0001072\u0018\b\u0002\u00109\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010/\u0012\u0004\u0012\u00028\u0003\u0018\u00010,2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u001a\b\u0002\u00103\u001a\u0014\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00018\u0003\u0018\u000102\u0018\u000101H\u0005¢\u0006\u0004\b:\u0010;J\b\u0010<\u001a\u00020\u0015H\u0014J\b\u0010=\u001a\u00020\u0015H\u0014J\n\u0010>\u001a\u0004\u0018\u00010\u001cH$J\n\u0010?\u001a\u0004\u0018\u00010\u001cH\u0014R\u0014\u0010@\u001a\u00028\u00008\u0004X\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0014\u0010C\u001a\u00020B8\u0004X\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0014\u0010F\u001a\u00020E8\u0004X\u0004¢\u0006\u0006\n\u0004\bF\u0010G¨\u0006J"}, d2 = {"Lcom/tplink/apps/network/repo/TmpNetworkBaseRepository;", "Lcom/tplink/apps/network/tmp/v;", "T", "", "getNetworkContext", "()Lcom/tplink/apps/network/tmp/v;", "", "isTMPAvailable", "P", "R", "Lcom/tplink/apps/network/tmp/y;", "command", "params", "Ljava/lang/Class;", "clazz", "", "timeout", "Lio/reactivex/z;", "postRemoteRequest$tmp_release", "(Lcom/tplink/apps/network/tmp/y;Ljava/lang/Object;Ljava/lang/Class;J)Lio/reactivex/z;", "postRemoteRequest", "Lkotlin/d1;", "clearInternal$tmp_release", "()V", "clearInternal", "preloadCacheDataInternal$tmp_release", "preloadCacheDataInternal", "ResultType", "", "extrasTag", "resultTypeClass", "Lio/reactivex/q;", "loadFromDatabaseInternal$tmp_release", "(Ljava/lang/String;Ljava/lang/Class;)Lio/reactivex/q;", "loadFromDatabaseInternal", "result", "saveToDatabaseInternal$tmp_release", "(Ljava/lang/String;Ljava/lang/Object;)V", "saveToDatabaseInternal", "loadFromDatabase", "", "loadListFromDatabase", "saveToDatabase", "deleteFromDatabase", "Lol/o;", "responseMapper", "Lol/g;", "", "fetchErrorConsumer", "Landroidx/lifecycle/f0;", "Lcom/tplink/apps/extensions/resource/k;", "liveData", "postRequestForGet", "(Lcom/tplink/apps/network/tmp/y;Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/Class;Lol/o;Lol/g;JLjava/lang/String;Landroidx/lifecycle/f0;)Lio/reactivex/q;", "defaultResponse", "Ljava/util/concurrent/Callable;", "supplier", "fetchErrorMapper", "postRequestForSet", "(Lcom/tplink/apps/network/tmp/y;Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/Class;Lol/o;Ljava/lang/Object;Ljava/util/concurrent/Callable;Lol/o;JLjava/lang/String;Landroidx/lifecycle/f0;)Lio/reactivex/q;", "onCleared", "preloadCacheData", "getNetworkCacheKey", "getModuleTag", "networkContext", "Lcom/tplink/apps/network/tmp/v;", "Lcom/tplink/apps/network/repo/f;", "networkCacheStore", "Lcom/tplink/apps/network/repo/f;", "Lcom/tplink/apps/network/tmp/AppClient;", "appClient", "Lcom/tplink/apps/network/tmp/AppClient;", "<init>", "(Lcom/tplink/apps/network/tmp/v;Lcom/tplink/apps/network/repo/f;Lcom/tplink/apps/network/tmp/AppClient;)V", "tmp_release"}, k = 1, mv = {1, 7, 1})
public abstract class TmpNetworkBaseRepository<T extends v> {
    @NotNull
    @JvmField
    protected final AppClient appClient;
    @NotNull
    @JvmField
    protected final f networkCacheStore;
    @NotNull
    @JvmField
    protected final T networkContext;

    @Metadata(d1 = {"\u0000\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0001J\u0019\u0010\u0003\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0002\u001a\u00028\u0002H\u0014¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0007\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0006\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/tplink/apps/network/repo/TmpNetworkBaseRepository$a", "Lcom/tplink/apps/network/repo/TmpNetworkBoundResource;", "responseType", "z", "(Ljava/lang/Object;)Ljava/lang/Object;", "", "throwable", "y", "(Ljava/lang/Throwable;)Ljava/lang/Object;", "tmp_release"}, k = 1, mv = {1, 7, 1})
    public static final class a extends TmpNetworkBoundResource<P, ResultType, R> {

        /* renamed from: i  reason: collision with root package name */
        final /* synthetic */ o<R, ResultType> f44659i;

        /* renamed from: j  reason: collision with root package name */
        final /* synthetic */ g<Throwable> f44660j;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(TmpNetworkBaseRepository<T> tmpNetworkBaseRepository, y yVar, P p10, Class<R> cls, long j10, String str, Class<ResultType> cls2, f0<k<ResultType>> f0Var, o<R, ResultType> oVar, g<Throwable> gVar) {
            super(tmpNetworkBaseRepository, yVar, p10, cls, j10, str, cls2, f0Var);
            this.f44659i = oVar;
            this.f44660j = gVar;
        }

        /* access modifiers changed from: protected */
        @Nullable
        public ResultType y(@NotNull Throwable th2) throws Exception {
            kotlin.jvm.internal.f0.p(th2, "throwable");
            g<Throwable> gVar = this.f44660j;
            if (gVar != null) {
                gVar.accept(th2);
            }
            return super.y(th2);
        }

        /* access modifiers changed from: protected */
        @Nullable
        public ResultType z(@NotNull R r10) throws Exception {
            kotlin.jvm.internal.f0.p(r10, "responseType");
            return this.f44659i.apply(r10);
        }
    }

    @Metadata(d1 = {"\u0000\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0001J\u0011\u0010\u0002\u001a\u0004\u0018\u00018\u0001H\u0014¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0004\u001a\u0004\u0018\u00018\u0002H\u0014¢\u0006\u0004\b\u0004\u0010\u0003J\u0019\u0010\u0006\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0005\u001a\u00028\u0002H\u0014¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\n\u001a\u0004\u0018\u00018\u00012\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"com/tplink/apps/network/repo/TmpNetworkBaseRepository$b", "Lcom/tplink/apps/network/repo/TmpNetworkBoundResource;", "x", "()Ljava/lang/Object;", "P", "responseType", "z", "(Ljava/lang/Object;)Ljava/lang/Object;", "", "throwable", "y", "(Ljava/lang/Throwable;)Ljava/lang/Object;", "tmp_release"}, k = 1, mv = {1, 7, 1})
    public static final class b extends TmpNetworkBoundResource<P, ResultType, R> {

        /* renamed from: i  reason: collision with root package name */
        final /* synthetic */ Callable<ResultType> f44661i;

        /* renamed from: j  reason: collision with root package name */
        final /* synthetic */ R f44662j;

        /* renamed from: k  reason: collision with root package name */
        final /* synthetic */ o<R, ResultType> f44663k;

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ o<Throwable, ResultType> f44664l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(TmpNetworkBaseRepository<T> tmpNetworkBaseRepository, y yVar, P p10, Class<R> cls, long j10, String str, Class<ResultType> cls2, f0<k<ResultType>> f0Var, Callable<ResultType> callable, R r10, o<R, ResultType> oVar, o<Throwable, ResultType> oVar2) {
            super(tmpNetworkBaseRepository, yVar, p10, cls, j10, str, cls2, f0Var);
            this.f44661i = callable;
            this.f44662j = r10;
            this.f44663k = oVar;
            this.f44664l = oVar2;
        }

        /* access modifiers changed from: protected */
        @Nullable
        public R P() {
            return this.f44662j;
        }

        /* access modifiers changed from: protected */
        @Nullable
        public ResultType x() throws Exception {
            Callable<ResultType> callable = this.f44661i;
            return callable != null ? callable.call() : super.x();
        }

        /* access modifiers changed from: protected */
        @Nullable
        public ResultType y(@NotNull Throwable th2) throws Exception {
            kotlin.jvm.internal.f0.p(th2, "throwable");
            o<Throwable, ResultType> oVar = this.f44664l;
            return oVar == null ? super.y(th2) : oVar.apply(th2);
        }

        /* access modifiers changed from: protected */
        @Nullable
        public ResultType z(@NotNull R r10) throws Exception {
            kotlin.jvm.internal.f0.p(r10, "responseType");
            return this.f44663k.apply(r10);
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TmpNetworkBaseRepository(@NotNull T t10, @NotNull f fVar) {
        this(t10, fVar, (AppClient) null, 4, (u) null);
        kotlin.jvm.internal.f0.p(t10, "networkContext");
        kotlin.jvm.internal.f0.p(fVar, "networkCacheStore");
    }

    @JvmOverloads
    public TmpNetworkBaseRepository(@NotNull T t10, @NotNull f fVar, @NotNull AppClient appClient2) {
        kotlin.jvm.internal.f0.p(t10, "networkContext");
        kotlin.jvm.internal.f0.p(fVar, "networkCacheStore");
        kotlin.jvm.internal.f0.p(appClient2, "appClient");
        this.networkContext = t10;
        this.networkCacheStore = fVar;
        this.appClient = appClient2;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TmpNetworkBaseRepository(v vVar, f fVar, AppClient appClient2, int i10, u uVar) {
        this(vVar, fVar, (i10 & 4) != 0 ? z.c(vVar) : appClient2);
    }

    /* access modifiers changed from: private */
    public static final e0 postRemoteRequest$lambda$0(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    public static /* synthetic */ q postRequestForGet$default(TmpNetworkBaseRepository tmpNetworkBaseRepository, y yVar, Object obj, Class cls, Class cls2, o oVar, g gVar, long j10, String str, f0 f0Var, int i10, Object obj2) {
        int i11 = i10;
        if (obj2 == null) {
            return tmpNetworkBaseRepository.postRequestForGet(yVar, obj, cls, cls2, oVar, (i11 & 32) != 0 ? null : gVar, (i11 & 64) != 0 ? 30 : j10, (i11 & 128) != 0 ? null : str, (i11 & 256) != 0 ? null : f0Var);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: postRequestForGet");
    }

    public static /* synthetic */ q postRequestForSet$default(TmpNetworkBaseRepository tmpNetworkBaseRepository, y yVar, Object obj, Class cls, Class cls2, o oVar, Object obj2, Callable callable, o oVar2, long j10, String str, f0 f0Var, int i10, Object obj3) {
        int i11 = i10;
        if (obj3 == null) {
            return tmpNetworkBaseRepository.postRequestForSet(yVar, obj, cls, cls2, oVar, (i11 & 32) != 0 ? null : obj2, (i11 & 64) != 0 ? null : callable, (i11 & 128) != 0 ? null : oVar2, (i11 & 256) != 0 ? 30 : j10, (i11 & 512) != 0 ? null : str, (i11 & 1024) != 0 ? null : f0Var);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: postRequestForSet");
    }

    public final void clearInternal$tmp_release() {
        onCleared();
    }

    /* access modifiers changed from: protected */
    public final void deleteFromDatabase(@Nullable String str) {
        String moduleTag;
        String networkCacheKey;
        if (str != null && (moduleTag = getModuleTag()) != null && (networkCacheKey = getNetworkCacheKey()) != null) {
            this.networkCacheStore.g(networkCacheKey, moduleTag, str).J0();
        }
    }

    /* access modifiers changed from: protected */
    @Nullable
    public String getModuleTag() {
        return null;
    }

    /* access modifiers changed from: protected */
    @Nullable
    public abstract String getNetworkCacheKey();

    @NotNull
    public T getNetworkContext() {
        return this.networkContext;
    }

    public boolean isTMPAvailable() {
        return this.appClient.W();
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final <ResultType> q<ResultType> loadFromDatabase(@Nullable String str, @NotNull Class<ResultType> cls) {
        kotlin.jvm.internal.f0.p(cls, "resultTypeClass");
        if (str == null) {
            q<ResultType> X = q.X();
            kotlin.jvm.internal.f0.o(X, "empty()");
            return X;
        }
        String moduleTag = getModuleTag();
        if (moduleTag == null) {
            q<ResultType> X2 = q.X();
            kotlin.jvm.internal.f0.o(X2, "empty()");
            return X2;
        }
        String networkCacheKey = getNetworkCacheKey();
        if (networkCacheKey == null) {
            q<ResultType> X3 = q.X();
            kotlin.jvm.internal.f0.o(X3, "empty()");
            return X3;
        }
        q<ResultType> t12 = this.networkCacheStore.i(networkCacheKey, moduleTag, str, cls).U0(q.X()).t1(io.reactivex.schedulers.b.d());
        kotlin.jvm.internal.f0.o(t12, "networkCacheStore.loadSp…scribeOn(Schedulers.io())");
        return t12;
    }

    @NotNull
    public final <ResultType> q<ResultType> loadFromDatabaseInternal$tmp_release(@Nullable String str, @NotNull Class<ResultType> cls) {
        kotlin.jvm.internal.f0.p(cls, "resultTypeClass");
        return loadFromDatabase(str, cls);
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final <ResultType> q<List<ResultType>> loadListFromDatabase(@Nullable String str, @NotNull Class<ResultType> cls) {
        kotlin.jvm.internal.f0.p(cls, "resultTypeClass");
        if (str == null) {
            q<List<ResultType>> X = q.X();
            kotlin.jvm.internal.f0.o(X, "empty()");
            return X;
        }
        String moduleTag = getModuleTag();
        if (moduleTag == null) {
            q<List<ResultType>> X2 = q.X();
            kotlin.jvm.internal.f0.o(X2, "empty()");
            return X2;
        }
        String networkCacheKey = getNetworkCacheKey();
        if (networkCacheKey == null) {
            q<List<ResultType>> X3 = q.X();
            kotlin.jvm.internal.f0.o(X3, "empty()");
            return X3;
        }
        q<List<ResultType>> t12 = this.networkCacheStore.h(networkCacheKey, moduleTag, str, cls).U0(q.X()).t1(io.reactivex.schedulers.b.d());
        kotlin.jvm.internal.f0.o(t12, "networkCacheStore.loadSp…scribeOn(Schedulers.io())");
        return t12;
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
    }

    @NotNull
    public final <P, R> io.reactivex.z<R> postRemoteRequest$tmp_release(@NotNull y yVar, P p10, @NotNull Class<R> cls, long j10) {
        kotlin.jvm.internal.f0.p(yVar, "command");
        kotlin.jvm.internal.f0.p(cls, "clazz");
        io.reactivex.z<R> onErrorResumeNext = this.appClient.l0(yVar, p10, cls, j10).onErrorResumeNext(new b(TmpNetworkBaseRepository$postRemoteRequest$1.f44665a));
        kotlin.jvm.internal.f0.o(onErrorResumeNext, "appClient.postRequest(co…          }\n            }");
        return onErrorResumeNext;
    }

    /* access modifiers changed from: protected */
    @NotNull
    @JvmOverloads
    public final <P, R, ResultType> q<ResultType> postRequestForGet(@NotNull y yVar, P p10, @NotNull Class<R> cls, @NotNull Class<ResultType> cls2, @NotNull o<R, ResultType> oVar) {
        kotlin.jvm.internal.f0.p(yVar, "command");
        Class<R> cls3 = cls;
        kotlin.jvm.internal.f0.p(cls3, "clazz");
        Class<ResultType> cls4 = cls2;
        kotlin.jvm.internal.f0.p(cls4, "resultTypeClass");
        o<R, ResultType> oVar2 = oVar;
        kotlin.jvm.internal.f0.p(oVar2, "responseMapper");
        return postRequestForGet$default(this, yVar, p10, cls3, cls4, oVar2, (g) null, 0, (String) null, (f0) null, h.G, (Object) null);
    }

    /* access modifiers changed from: protected */
    @NotNull
    @JvmOverloads
    public final <P, R, ResultType> q<ResultType> postRequestForGet(@NotNull y yVar, P p10, @NotNull Class<R> cls, @NotNull Class<ResultType> cls2, @NotNull o<R, ResultType> oVar, @Nullable g<Throwable> gVar) {
        kotlin.jvm.internal.f0.p(yVar, "command");
        Class<R> cls3 = cls;
        kotlin.jvm.internal.f0.p(cls3, "clazz");
        Class<ResultType> cls4 = cls2;
        kotlin.jvm.internal.f0.p(cls4, "resultTypeClass");
        o<R, ResultType> oVar2 = oVar;
        kotlin.jvm.internal.f0.p(oVar2, "responseMapper");
        return postRequestForGet$default(this, yVar, p10, cls3, cls4, oVar2, gVar, 0, (String) null, (f0) null, 448, (Object) null);
    }

    /* access modifiers changed from: protected */
    @NotNull
    @JvmOverloads
    public final <P, R, ResultType> q<ResultType> postRequestForGet(@NotNull y yVar, P p10, @NotNull Class<R> cls, @NotNull Class<ResultType> cls2, @NotNull o<R, ResultType> oVar, @Nullable g<Throwable> gVar, long j10) {
        kotlin.jvm.internal.f0.p(yVar, "command");
        Class<R> cls3 = cls;
        kotlin.jvm.internal.f0.p(cls3, "clazz");
        Class<ResultType> cls4 = cls2;
        kotlin.jvm.internal.f0.p(cls4, "resultTypeClass");
        o<R, ResultType> oVar2 = oVar;
        kotlin.jvm.internal.f0.p(oVar2, "responseMapper");
        return postRequestForGet$default(this, yVar, p10, cls3, cls4, oVar2, gVar, j10, (String) null, (f0) null, 384, (Object) null);
    }

    /* access modifiers changed from: protected */
    @NotNull
    @JvmOverloads
    public final <P, R, ResultType> q<ResultType> postRequestForGet(@NotNull y yVar, P p10, @NotNull Class<R> cls, @NotNull Class<ResultType> cls2, @NotNull o<R, ResultType> oVar, @Nullable g<Throwable> gVar, long j10, @Nullable String str) {
        kotlin.jvm.internal.f0.p(yVar, "command");
        Class<R> cls3 = cls;
        kotlin.jvm.internal.f0.p(cls3, "clazz");
        Class<ResultType> cls4 = cls2;
        kotlin.jvm.internal.f0.p(cls4, "resultTypeClass");
        o<R, ResultType> oVar2 = oVar;
        kotlin.jvm.internal.f0.p(oVar2, "responseMapper");
        return postRequestForGet$default(this, yVar, p10, cls3, cls4, oVar2, gVar, j10, str, (f0) null, 256, (Object) null);
    }

    /* access modifiers changed from: protected */
    @NotNull
    @JvmOverloads
    public final <P, R, ResultType> q<ResultType> postRequestForGet(@NotNull y yVar, P p10, @NotNull Class<R> cls, @NotNull Class<ResultType> cls2, @NotNull o<R, ResultType> oVar, @Nullable g<Throwable> gVar, long j10, @Nullable String str, @Nullable f0<k<ResultType>> f0Var) {
        kotlin.jvm.internal.f0.p(yVar, "command");
        Class<R> cls3 = cls;
        kotlin.jvm.internal.f0.p(cls3, "clazz");
        Class<ResultType> cls4 = cls2;
        kotlin.jvm.internal.f0.p(cls4, "resultTypeClass");
        o<R, ResultType> oVar2 = oVar;
        kotlin.jvm.internal.f0.p(oVar2, "responseMapper");
        return new a(this, yVar, p10, cls3, j10, str, cls4, f0Var, oVar2, gVar).s();
    }

    /* access modifiers changed from: protected */
    @NotNull
    @JvmOverloads
    public final <P, R, ResultType> q<R> postRequestForSet(@NotNull y yVar, P p10, @NotNull Class<R> cls, @NotNull Class<ResultType> cls2, @NotNull o<R, ResultType> oVar) {
        y yVar2 = yVar;
        kotlin.jvm.internal.f0.p(yVar2, "command");
        Class<R> cls3 = cls;
        kotlin.jvm.internal.f0.p(cls3, "clazz");
        Class<ResultType> cls4 = cls2;
        kotlin.jvm.internal.f0.p(cls4, "resultTypeClass");
        o<R, ResultType> oVar2 = oVar;
        kotlin.jvm.internal.f0.p(oVar2, "responseMapper");
        return postRequestForSet$default(this, yVar2, p10, cls3, cls4, oVar2, (Object) null, (Callable) null, (o) null, 0, (String) null, (f0) null, i.F, (Object) null);
    }

    /* access modifiers changed from: protected */
    @NotNull
    @JvmOverloads
    public final <P, R, ResultType> q<R> postRequestForSet(@NotNull y yVar, P p10, @NotNull Class<R> cls, @NotNull Class<ResultType> cls2, @NotNull o<R, ResultType> oVar, @Nullable R r10) {
        y yVar2 = yVar;
        kotlin.jvm.internal.f0.p(yVar2, "command");
        Class<R> cls3 = cls;
        kotlin.jvm.internal.f0.p(cls3, "clazz");
        Class<ResultType> cls4 = cls2;
        kotlin.jvm.internal.f0.p(cls4, "resultTypeClass");
        o<R, ResultType> oVar2 = oVar;
        kotlin.jvm.internal.f0.p(oVar2, "responseMapper");
        return postRequestForSet$default(this, yVar2, p10, cls3, cls4, oVar2, r10, (Callable) null, (o) null, 0, (String) null, (f0) null, 1984, (Object) null);
    }

    /* access modifiers changed from: protected */
    @NotNull
    @JvmOverloads
    public final <P, R, ResultType> q<R> postRequestForSet(@NotNull y yVar, P p10, @NotNull Class<R> cls, @NotNull Class<ResultType> cls2, @NotNull o<R, ResultType> oVar, @Nullable R r10, @Nullable Callable<ResultType> callable) {
        y yVar2 = yVar;
        kotlin.jvm.internal.f0.p(yVar2, "command");
        Class<R> cls3 = cls;
        kotlin.jvm.internal.f0.p(cls3, "clazz");
        Class<ResultType> cls4 = cls2;
        kotlin.jvm.internal.f0.p(cls4, "resultTypeClass");
        o<R, ResultType> oVar2 = oVar;
        kotlin.jvm.internal.f0.p(oVar2, "responseMapper");
        return postRequestForSet$default(this, yVar2, p10, cls3, cls4, oVar2, r10, callable, (o) null, 0, (String) null, (f0) null, 1920, (Object) null);
    }

    /* access modifiers changed from: protected */
    @NotNull
    @JvmOverloads
    public final <P, R, ResultType> q<R> postRequestForSet(@NotNull y yVar, P p10, @NotNull Class<R> cls, @NotNull Class<ResultType> cls2, @NotNull o<R, ResultType> oVar, @Nullable R r10, @Nullable Callable<ResultType> callable, @Nullable o<Throwable, ResultType> oVar2) {
        y yVar2 = yVar;
        kotlin.jvm.internal.f0.p(yVar2, "command");
        Class<R> cls3 = cls;
        kotlin.jvm.internal.f0.p(cls3, "clazz");
        Class<ResultType> cls4 = cls2;
        kotlin.jvm.internal.f0.p(cls4, "resultTypeClass");
        o<R, ResultType> oVar3 = oVar;
        kotlin.jvm.internal.f0.p(oVar3, "responseMapper");
        return postRequestForSet$default(this, yVar2, p10, cls3, cls4, oVar3, r10, callable, oVar2, 0, (String) null, (f0) null, 1792, (Object) null);
    }

    /* access modifiers changed from: protected */
    @NotNull
    @JvmOverloads
    public final <P, R, ResultType> q<R> postRequestForSet(@NotNull y yVar, P p10, @NotNull Class<R> cls, @NotNull Class<ResultType> cls2, @NotNull o<R, ResultType> oVar, @Nullable R r10, @Nullable Callable<ResultType> callable, @Nullable o<Throwable, ResultType> oVar2, long j10) {
        y yVar2 = yVar;
        kotlin.jvm.internal.f0.p(yVar2, "command");
        Class<R> cls3 = cls;
        kotlin.jvm.internal.f0.p(cls3, "clazz");
        Class<ResultType> cls4 = cls2;
        kotlin.jvm.internal.f0.p(cls4, "resultTypeClass");
        o<R, ResultType> oVar3 = oVar;
        kotlin.jvm.internal.f0.p(oVar3, "responseMapper");
        return postRequestForSet$default(this, yVar2, p10, cls3, cls4, oVar3, r10, callable, oVar2, j10, (String) null, (f0) null, tl.y.f98327cd, (Object) null);
    }

    /* access modifiers changed from: protected */
    @NotNull
    @JvmOverloads
    public final <P, R, ResultType> q<R> postRequestForSet(@NotNull y yVar, P p10, @NotNull Class<R> cls, @NotNull Class<ResultType> cls2, @NotNull o<R, ResultType> oVar, @Nullable R r10, @Nullable Callable<ResultType> callable, @Nullable o<Throwable, ResultType> oVar2, long j10, @Nullable String str) {
        y yVar2 = yVar;
        kotlin.jvm.internal.f0.p(yVar2, "command");
        Class<R> cls3 = cls;
        kotlin.jvm.internal.f0.p(cls3, "clazz");
        Class<ResultType> cls4 = cls2;
        kotlin.jvm.internal.f0.p(cls4, "resultTypeClass");
        o<R, ResultType> oVar3 = oVar;
        kotlin.jvm.internal.f0.p(oVar3, "responseMapper");
        return postRequestForSet$default(this, yVar2, p10, cls3, cls4, oVar3, r10, callable, oVar2, j10, str, (f0) null, 1024, (Object) null);
    }

    /* access modifiers changed from: protected */
    @NotNull
    @JvmOverloads
    public final <P, R, ResultType> q<R> postRequestForSet(@NotNull y yVar, P p10, @NotNull Class<R> cls, @NotNull Class<ResultType> cls2, @NotNull o<R, ResultType> oVar, @Nullable R r10, @Nullable Callable<ResultType> callable, @Nullable o<Throwable, ResultType> oVar2, long j10, @Nullable String str, @Nullable f0<k<ResultType>> f0Var) {
        y yVar2 = yVar;
        kotlin.jvm.internal.f0.p(yVar2, "command");
        Class<R> cls3 = cls;
        kotlin.jvm.internal.f0.p(cls3, "clazz");
        Class<ResultType> cls4 = cls2;
        kotlin.jvm.internal.f0.p(cls4, "resultTypeClass");
        o<R, ResultType> oVar3 = oVar;
        kotlin.jvm.internal.f0.p(oVar3, "responseMapper");
        return new b(this, yVar2, p10, cls3, j10, str, cls4, f0Var, callable, r10, oVar3, oVar2).F();
    }

    /* access modifiers changed from: protected */
    public void preloadCacheData() {
    }

    public final void preloadCacheDataInternal$tmp_release() {
        preloadCacheData();
    }

    /* access modifiers changed from: protected */
    public final <ResultType> void saveToDatabase(@Nullable String str, @Nullable ResultType resulttype) {
        String moduleTag;
        String networkCacheKey;
        if (resulttype != null && str != null && (moduleTag = getModuleTag()) != null && (networkCacheKey = getNetworkCacheKey()) != null) {
            this.networkCacheStore.m(networkCacheKey, moduleTag, str, resulttype).J0();
        }
    }

    public final <ResultType> void saveToDatabaseInternal$tmp_release(@Nullable String str, @Nullable ResultType resulttype) {
        saveToDatabase(str, resulttype);
    }
}
