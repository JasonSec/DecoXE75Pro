package com.github.florent37.runtimepermission.kotlin;

import com.github.florent37.runtimepermission.c;
import com.github.florent37.runtimepermission.e;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\r\u001a\u00020\u0007¢\u0006\u0004\b\u000e\u0010\fJ\u001a\u0010\u0006\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002R\"\u0010\r\u001a\u00020\u00078\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u000f"}, d2 = {"Lcom/github/florent37/runtimepermission/kotlin/b;", "", "Lkotlin/Function1;", "Lcom/github/florent37/runtimepermission/c;", "Lkotlin/d1;", "block", "b", "Lcom/github/florent37/runtimepermission/e;", "a", "Lcom/github/florent37/runtimepermission/e;", "()Lcom/github/florent37/runtimepermission/e;", "c", "(Lcom/github/florent37/runtimepermission/e;)V", "runtimePermission", "<init>", "runtime-permission-kotlin_release"}, k = 1, mv = {1, 4, 0})
public final class b {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private e f20346a;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/github/florent37/runtimepermission/c;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Lcom/github/florent37/runtimepermission/c;)V"}, k = 3, mv = {1, 4, 0})
    static final class a implements j2.e {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ l f20347a;

        a(l lVar) {
            this.f20347a = lVar;
        }

        public final void a(c cVar) {
            if (cVar.g() || cVar.h()) {
                l lVar = this.f20347a;
                f0.h(cVar, "it");
                lVar.invoke(cVar);
            }
        }
    }

    public b(@NotNull e eVar) {
        f0.q(eVar, "runtimePermission");
        this.f20346a = eVar;
        eVar.c();
    }

    @NotNull
    public final e a() {
        return this.f20346a;
    }

    @NotNull
    public final b b(@NotNull l<? super c, d1> lVar) {
        f0.q(lVar, "block");
        this.f20346a.q(new a(lVar));
        return this;
    }

    public final void c(@NotNull e eVar) {
        f0.q(eVar, "<set-?>");
        this.f20346a = eVar;
    }
}
