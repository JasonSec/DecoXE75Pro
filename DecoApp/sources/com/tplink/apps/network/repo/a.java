package com.tplink.apps.network.repo;

import com.tplink.apps.network.tmp.v;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 \n2\u00020\u0001:\u0002\u0005\nB\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0004H\u0016R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u000b"}, d2 = {"Lcom/tplink/apps/network/repo/a;", "Lcom/tplink/apps/network/repo/j;", "Lkotlin/d1;", "f", "Lcom/tplink/apps/network/repo/i;", "a", "Lcom/tplink/apps/network/repo/i;", "repositoryStore", "<init>", "()V", "b", "tmp_release"}, k = 1, mv = {1, 7, 1})
public final class a implements j {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final C0381a f44675b = new C0381a((u) null);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final b f44676c = new b();
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final i f44677a = new i();

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\r\u0010\fJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u0012\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007R\u001a\u0010\t\u001a\u00020\b8\u0002X\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u0012\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/tplink/apps/network/repo/a$a;", "", "Lcom/tplink/apps/network/tmp/v;", "meshNetworkContext", "Lcom/tplink/apps/network/repo/a;", "c", "Lkotlin/d1;", "a", "Lcom/tplink/apps/network/repo/a$b;", "HOLDER_MESH_CONTEXT_MANAGER", "Lcom/tplink/apps/network/repo/a$b;", "getHOLDER_MESH_CONTEXT_MANAGER$annotations", "()V", "<init>", "tmp_release"}, k = 1, mv = {1, 7, 1})
    /* renamed from: com.tplink.apps.network.repo.a$a  reason: collision with other inner class name */
    public static final class C0381a {
        private C0381a() {
        }

        public /* synthetic */ C0381a(u uVar) {
            this();
        }

        @JvmStatic
        private static /* synthetic */ void b() {
        }

        @JvmStatic
        public final void a(@Nullable v vVar) {
            a.f44676c.a(vVar);
        }

        @JvmStatic
        @NotNull
        public final a c(@NotNull v vVar) {
            f0.p(vVar, "meshNetworkContext");
            return a.f44676c.b(vVar);
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\t\b\u0000¢\u0006\u0004\b\f\u0010\rJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0010\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002R \u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00040\t8\u0002X\u0004¢\u0006\u0006\n\u0004\b\b\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/tplink/apps/network/repo/a$b;", "", "Lcom/tplink/apps/network/tmp/v;", "parentContext", "Lcom/tplink/apps/network/repo/a;", "b", "meshNetworkContext", "Lkotlin/d1;", "a", "", "Ljava/util/Map;", "contextHolders", "<init>", "()V", "tmp_release"}, k = 1, mv = {1, 7, 1})
    public static final class b {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final Map<v, a> f44678a = new HashMap();

        public final void a(@Nullable v vVar) {
            a remove;
            if (!(vVar == null || (remove = this.f44678a.remove(vVar)) == null)) {
                remove.f();
            }
            this.f44678a.clear();
        }

        @NotNull
        public final a b(@NotNull v vVar) {
            f0.p(vVar, "parentContext");
            a aVar = this.f44678a.get(vVar);
            if (aVar != null) {
                return aVar;
            }
            a aVar2 = new a();
            this.f44678a.put(vVar, aVar2);
            return aVar2;
        }
    }

    @JvmStatic
    public static final void d(@Nullable v vVar) {
        f44675b.a(vVar);
    }

    @JvmStatic
    @NotNull
    public static final a e(@NotNull v vVar) {
        return f44675b.c(vVar);
    }

    /* access modifiers changed from: private */
    public final void f() {
        this.f44677a.a();
    }

    @NotNull
    public i a() {
        return this.f44677a;
    }
}
