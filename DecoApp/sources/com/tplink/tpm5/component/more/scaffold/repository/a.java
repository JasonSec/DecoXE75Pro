package com.tplink.tpm5.component.more.scaffold.repository;

import androidx.appsearch.app.g;
import androidx.appsearch.app.k;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016J \u0010\t\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0016J \u0010\n\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0016¨\u0006\r"}, d2 = {"Lcom/tplink/tpm5/component/more/scaffold/repository/a;", "Landroidx/appsearch/app/k;", "", "currentVersion", "finalVersion", "", "c", "Landroidx/appsearch/app/g;", "document", "b", "a", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class a extends k {
    @NotNull
    public g a(int i10, int i11, @NotNull g gVar) {
        f0.p(gVar, "document");
        return gVar;
    }

    @NotNull
    public g b(int i10, int i11, @NotNull g gVar) {
        f0.p(gVar, "document");
        g.a<g.a<?>> C = gVar.C();
        f0.o(C, "document.toBuilder()");
        if (i10 == 1) {
            C.m("isClick", false);
        }
        g a10 = C.a();
        f0.o(a10, "builder.build()");
        return a10;
    }

    public boolean c(int i10, int i11) {
        return i10 < i11;
    }
}
