package com.tplink.lib.networktoolsbox.common.utils.extend;

import com.github.florent37.runtimepermission.c;
import com.github.florent37.runtimepermission.e;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u000f\u0010\rJ\u001c\u0010\u0006\u001a\u00020\u00002\u0014\u0010\u0005\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u00040\u0002R$\u0010\u000e\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/utils/extend/i;", "", "Lkotlin/Function1;", "Lcom/github/florent37/runtimepermission/c;", "Lkotlin/d1;", "block", "c", "Lcom/github/florent37/runtimepermission/e;", "a", "Lcom/github/florent37/runtimepermission/e;", "b", "()Lcom/github/florent37/runtimepermission/e;", "e", "(Lcom/github/florent37/runtimepermission/e;)V", "runtimePermission", "<init>", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class i {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private e f54086a;

    public i(@Nullable e eVar) {
        this.f54086a = eVar;
        if (eVar != null) {
            try {
                eVar.c();
            } catch (Exception unused) {
                this.f54086a = null;
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void d(l lVar, c cVar) {
        f0.p(lVar, "$block");
        if (cVar.g() || cVar.h()) {
            lVar.invoke(cVar);
        }
    }

    @Nullable
    public final e b() {
        return this.f54086a;
    }

    @NotNull
    public final i c(@NotNull l<? super c, d1> lVar) {
        f0.p(lVar, "block");
        e eVar = this.f54086a;
        if ((eVar != null ? eVar.q(new h(lVar)) : null) == null) {
            lVar.invoke(null);
        }
        return this;
    }

    public final void e(@Nullable e eVar) {
        this.f54086a = eVar;
    }
}
