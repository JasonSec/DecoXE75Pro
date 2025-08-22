package com.tplink.tpm5.component.antivirus.norton.repository;

import com.tplink.apps.data.security.norton.model.h;
import com.tplink.apps.data.security.norton.repository.d;
import com.tplink.libtpnetwork.mesh.context.c;
import io.reactivex.z;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \r2\u00020\u0001:\u0001\u0007B\u0011\b\u0007\u0012\u0006\u0010\u0010\u001a\u00020\u000e¢\u0006\u0004\b\u0016\u0010\u0017J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\u0010\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016J\u0010\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\fH\u0016R\u0014\u0010\u0010\u001a\u00020\u000e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000fR\u001b\u0010\u0015\u001a\u00020\u00118BX\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0018"}, d2 = {"Lcom/tplink/tpm5/component/antivirus/norton/repository/TopoPortCheckerRepository;", "Lcom/tplink/apps/data/security/norton/repository/d;", "", "d", "", "b", "", "a", "Lcom/tplink/apps/data/security/norton/model/h;", "history", "Lio/reactivex/a;", "e", "Lio/reactivex/z;", "c", "Lcom/tplink/libtpnetwork/mesh/context/c;", "Lcom/tplink/libtpnetwork/mesh/context/c;", "networkContext", "Lcom/tplink/tpm5/component/antivirus/norton/repository/c;", "Lkotlin/p;", "h", "()Lcom/tplink/tpm5/component/antivirus/norton/repository/c;", "portCheckerRepository", "<init>", "(Lcom/tplink/libtpnetwork/mesh/context/c;)V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class TopoPortCheckerRepository implements d {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final a f59822c = new a((u) null);

    /* renamed from: d  reason: collision with root package name */
    private static final int f59823d = 10;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final c f59824a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final p f59825b = r.a(new TopoPortCheckerRepository$portCheckerRepository$2(this));

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/tplink/tpm5/component/antivirus/norton/repository/TopoPortCheckerRepository$a;", "", "", "MAX_HISTORY_NUM", "I", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    @Inject
    public TopoPortCheckerRepository(@NotNull c cVar) {
        f0.p(cVar, "networkContext");
        this.f59824a = cVar;
    }

    private final c h() {
        Object value = this.f59825b.getValue();
        f0.o(value, "<get-portCheckerRepository>(...)");
        return (c) value;
    }

    /* access modifiers changed from: private */
    public static final d1 i(TopoPortCheckerRepository topoPortCheckerRepository, h hVar) {
        f0.p(topoPortCheckerRepository, "this$0");
        f0.p(hVar, "$history");
        topoPortCheckerRepository.h().f(hVar);
        return d1.f92397a;
    }

    public int a() {
        return 10;
    }

    @NotNull
    public String b() {
        return this.f59824a.f44351b.L();
    }

    @NotNull
    public z<h> c() {
        return h().e();
    }

    public boolean d() {
        return !this.f59824a.N() && !this.f59824a.O();
    }

    @NotNull
    public io.reactivex.a e(@NotNull h hVar) {
        f0.p(hVar, "history");
        io.reactivex.a W = io.reactivex.a.W(new q(this, hVar));
        f0.o(W, "fromCallable {\n         …istory(history)\n        }");
        return W;
    }
}
