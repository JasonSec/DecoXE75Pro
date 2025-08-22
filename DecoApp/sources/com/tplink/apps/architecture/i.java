package com.tplink.apps.architecture;

import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0000\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u0017\u0010\u000b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/tplink/apps/architecture/i;", "", "Lcom/tplink/apps/architecture/h;", "a", "Lcom/tplink/apps/architecture/h;", "()Lcom/tplink/apps/architecture/h;", "mCallback", "", "b", "Z", "()Z", "mRecursive", "<init>", "(Lcom/tplink/apps/architecture/h;Z)V", "architecture_release"}, k = 1, mv = {1, 7, 1})
public final class i {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final h f28099a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f28100b;

    public i(@NotNull h hVar, boolean z10) {
        f0.p(hVar, "mCallback");
        this.f28099a = hVar;
        this.f28100b = z10;
    }

    @NotNull
    public final h a() {
        return this.f28099a;
    }

    public final boolean b() {
        return this.f28100b;
    }
}
