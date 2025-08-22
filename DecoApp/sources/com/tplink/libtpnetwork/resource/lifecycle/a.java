package com.tplink.libtpnetwork.resource.lifecycle;

import android.os.Bundle;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\b\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0015\u0010\u0016J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0004HÆ\u0003J\u001d\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0004HÆ\u0001J\t\u0010\t\u001a\u00020\u0002HÖ\u0001J\t\u0010\u000b\u001a\u00020\nHÖ\u0001J\u0013\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, d2 = {"Lcom/tplink/libtpnetwork/resource/lifecycle/a;", "", "", "a", "Landroid/os/Bundle;", "b", "key", "data", "c", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/String;", "f", "()Ljava/lang/String;", "Landroid/os/Bundle;", "e", "()Landroid/os/Bundle;", "<init>", "(Ljava/lang/String;Landroid/os/Bundle;)V", "libtpnetwork_distRelease"}, k = 1, mv = {1, 7, 1})
public final class a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f56982a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Bundle f56983b;

    public a(@NotNull String str, @NotNull Bundle bundle) {
        f0.p(str, "key");
        f0.p(bundle, "data");
        this.f56982a = str;
        this.f56983b = bundle;
    }

    public static /* synthetic */ a d(a aVar, String str, Bundle bundle, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = aVar.f56982a;
        }
        if ((i10 & 2) != 0) {
            bundle = aVar.f56983b;
        }
        return aVar.c(str, bundle);
    }

    @NotNull
    public final String a() {
        return this.f56982a;
    }

    @NotNull
    public final Bundle b() {
        return this.f56983b;
    }

    @NotNull
    public final a c(@NotNull String str, @NotNull Bundle bundle) {
        f0.p(str, "key");
        f0.p(bundle, "data");
        return new a(str, bundle);
    }

    @NotNull
    public final Bundle e() {
        return this.f56983b;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return f0.g(this.f56982a, aVar.f56982a) && f0.g(this.f56983b, aVar.f56983b);
    }

    @NotNull
    public final String f() {
        return this.f56982a;
    }

    public int hashCode() {
        return (this.f56982a.hashCode() * 31) + this.f56983b.hashCode();
    }

    @NotNull
    public String toString() {
        return "AppFeedbackMsg(key=" + this.f56982a + ", data=" + this.f56983b + ')';
    }
}
