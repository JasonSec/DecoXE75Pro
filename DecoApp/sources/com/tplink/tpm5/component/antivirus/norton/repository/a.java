package com.tplink.tpm5.component.antivirus.norton.repository;

import com.tplink.apps.data.security.norton.model.b;
import com.tplink.libtpnetwork.mesh.context.base.d;
import com.tplink.libtpnetwork.mesh.context.c;
import io.reactivex.z;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u000f\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002J\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0003J\b\u0010\t\u001a\u00020\bH\u0014¨\u0006\u000f"}, d2 = {"Lcom/tplink/tpm5/component/antivirus/norton/repository/a;", "Lcom/tplink/libtpnetwork/mesh/context/base/d;", "Lio/reactivex/z;", "Lcom/tplink/apps/data/security/norton/model/b;", "e", "history", "Lkotlin/d1;", "f", "", "getModuleTag", "Lcom/tplink/libtpnetwork/mesh/context/c;", "meshNetworkContext", "<init>", "(Lcom/tplink/libtpnetwork/mesh/context/c;)V", "a", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class a extends d {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final C0471a f59835a = new C0471a((u) null);
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final String f59836b = "MAC_LOOKUP";
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final String f59837c = "MAC_LOOKUP_RESULT";

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\b"}, d2 = {"Lcom/tplink/tpm5/component/antivirus/norton/repository/a$a;", "", "", "EXTRA_TAG_MAC_LOOKUP_RESULT", "Ljava/lang/String;", "MODULE_TAG", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    /* renamed from: com.tplink.tpm5.component.antivirus.norton.repository.a$a  reason: collision with other inner class name */
    public static final class C0471a {
        private C0471a() {
        }

        public /* synthetic */ C0471a(u uVar) {
            this();
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public a(@NotNull c cVar) {
        super(cVar);
        f0.p(cVar, "meshNetworkContext");
    }

    @NotNull
    public final z<b> e() {
        z<ResultType> N1 = loadFromDatabase(f59837c, b.class).N1();
        f0.o(N1, "loadFromDatabase(\n      …\n        ).toObservable()");
        return N1;
    }

    public final void f(@NotNull b bVar) {
        f0.p(bVar, "history");
        saveToDatabase(f59837c, bVar);
    }

    /* access modifiers changed from: protected */
    @NotNull
    public String getModuleTag() {
        return f59836b;
    }
}
