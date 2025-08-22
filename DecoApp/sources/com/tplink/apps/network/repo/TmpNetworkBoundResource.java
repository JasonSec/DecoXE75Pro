package com.tplink.apps.network.repo;

import androidx.lifecycle.f0;
import com.tplink.apps.extensions.resource.NetworkBoundResource;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.tmp.y;
import gm.l;
import io.reactivex.e0;
import io.reactivex.q;
import io.reactivex.w;
import io.reactivex.z;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b \u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u0004\b\u0002\u0010\u00032\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0004Bk\u0012\n\u0010\u0016\u001a\u0006\u0012\u0002\b\u00030\u0013\u0012\u0006\u0010\u001a\u001a\u00020\u0017\u0012\u0006\u0010\u001d\u001a\u00028\u0000\u0012\f\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00020\u001e\u0012\u0006\u0010%\u001a\u00020\"\u0012\b\u0010)\u001a\u0004\u0018\u00010&\u0012\f\u0010+\u001a\b\u0012\u0004\u0012\u00028\u00010\u001e\u0012\u0018\u0010.\u001a\u0014\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00018\u0001\u0018\u00010-\u0018\u00010,¢\u0006\u0004\b/\u00100J\u000e\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00020\u0005H\u0002J\u000e\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\u0007H\u0014J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00028\u0001H\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000e\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00020\u0007H\u0014J\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\t\u001a\u0004\u0018\u00018\u0001H\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u0011\u0010\u0011\u001a\u0004\u0018\u00018\u0002H\u0014¢\u0006\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0016\u001a\u0006\u0012\u0002\b\u00030\u00138\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001d\u001a\u00028\u00008\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00020\u001e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010%\u001a\u00020\"8\u0002X\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010)\u001a\u0004\u0018\u00010&8\u0002X\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00028\u00010\u001e8\u0002X\u0004¢\u0006\u0006\n\u0004\b*\u0010 ¨\u00061"}, d2 = {"Lcom/tplink/apps/network/repo/TmpNetworkBoundResource;", "ParamsType", "ResultType", "ResponseType", "Lcom/tplink/apps/extensions/resource/NetworkBoundResource;", "Lio/reactivex/z;", "L", "Lio/reactivex/q;", "w", "result", "", "H", "(Ljava/lang/Object;)Z", "m", "Lkotlin/d1;", "E", "(Ljava/lang/Object;)V", "P", "()Ljava/lang/Object;", "Lcom/tplink/apps/network/repo/TmpNetworkBaseRepository;", "b", "Lcom/tplink/apps/network/repo/TmpNetworkBaseRepository;", "repository", "Lcom/tplink/apps/network/tmp/y;", "c", "Lcom/tplink/apps/network/tmp/y;", "command", "d", "Ljava/lang/Object;", "params", "Ljava/lang/Class;", "e", "Ljava/lang/Class;", "clazz", "", "f", "J", "timeout", "", "g", "Ljava/lang/String;", "extrasTag", "h", "resultTypeClass", "Landroidx/lifecycle/f0;", "Lcom/tplink/apps/extensions/resource/k;", "resourceResult", "<init>", "(Lcom/tplink/apps/network/repo/TmpNetworkBaseRepository;Lcom/tplink/apps/network/tmp/y;Ljava/lang/Object;Ljava/lang/Class;JLjava/lang/String;Ljava/lang/Class;Landroidx/lifecycle/f0;)V", "tmp_release"}, k = 1, mv = {1, 7, 1})
public abstract class TmpNetworkBoundResource<ParamsType, ResultType, ResponseType> extends NetworkBoundResource<ResultType, ResponseType> {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final TmpNetworkBaseRepository<?> f44666b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final y f44667c;

    /* renamed from: d  reason: collision with root package name */
    private final ParamsType f44668d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final Class<ResponseType> f44669e;

    /* renamed from: f  reason: collision with root package name */
    private final long f44670f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private final String f44671g;
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final Class<ResultType> f44672h;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TmpNetworkBoundResource(@NotNull TmpNetworkBaseRepository<?> tmpNetworkBaseRepository, @NotNull y yVar, ParamsType paramstype, @NotNull Class<ResponseType> cls, long j10, @Nullable String str, @NotNull Class<ResultType> cls2, @Nullable f0<k<ResultType>> f0Var) {
        super(f0Var);
        kotlin.jvm.internal.f0.p(tmpNetworkBaseRepository, "repository");
        kotlin.jvm.internal.f0.p(yVar, "command");
        kotlin.jvm.internal.f0.p(cls, "clazz");
        kotlin.jvm.internal.f0.p(cls2, "resultTypeClass");
        this.f44666b = tmpNetworkBaseRepository;
        this.f44667c = yVar;
        this.f44668d = paramstype;
        this.f44669e = cls;
        this.f44670f = j10;
        this.f44671g = str;
        this.f44672h = cls2;
    }

    private final z<ResponseType> L() {
        z<ResponseType> flatMap = z.fromCallable(new d(this)).flatMap(new e(TmpNetworkBoundResource$callProcessResponse$2.f44673a));
        kotlin.jvm.internal.f0.o(flatMap, "fromCallable {\n         …onseType> -> observable }");
        return flatMap;
    }

    /* access modifiers changed from: private */
    public static final z M(TmpNetworkBoundResource tmpNetworkBoundResource) {
        kotlin.jvm.internal.f0.p(tmpNetworkBoundResource, "this$0");
        Object P = tmpNetworkBoundResource.P();
        return P != null ? z.just(P) : z.empty();
    }

    /* access modifiers changed from: private */
    public static final e0 N(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final w O(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (w) lVar.invoke(obj);
    }

    /* access modifiers changed from: protected */
    public void E(@Nullable ResultType resulttype) {
        this.f44666b.saveToDatabaseInternal$tmp_release(this.f44671g, resulttype);
    }

    /* access modifiers changed from: protected */
    public boolean H(ResultType resulttype) {
        return true;
    }

    /* access modifiers changed from: protected */
    @Nullable
    public ResponseType P() {
        return null;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public q<ResponseType> m() {
        q<R> lastElement = this.f44666b.postRemoteRequest$tmp_release(this.f44667c, this.f44668d, this.f44669e, this.f44670f).switchIfEmpty(L()).flatMapMaybe(new c(TmpNetworkBoundResource$createNetworkCall$1.f44674a)).lastElement();
        kotlin.jvm.internal.f0.o(lastElement, "repository.postRemoteReq…           .lastElement()");
        return lastElement;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public q<ResultType> w() {
        return this.f44666b.loadFromDatabaseInternal$tmp_release(this.f44671g, this.f44672h);
    }
}
