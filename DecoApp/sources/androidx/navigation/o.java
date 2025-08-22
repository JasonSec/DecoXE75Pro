package androidx.navigation;

import android.os.Bundle;
import androidx.annotation.RestrictTo;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u00002\u00020\u0001:\u0001\u0010B3\b\u0000\u0012\u000e\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000f\u0012\u0006\u0010\u0018\u001a\u00020\b\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001\u0012\u0006\u0010\u001e\u001a\u00020\b¢\u0006\u0004\b\u001f\u0010 J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007J\b\u0010\n\u001a\u00020\u0002H\u0016J\u0013\u0010\f\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u0002J\b\u0010\u000e\u001a\u00020\rH\u0016R\u001f\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0018\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u001a\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017R\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u00018\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u001b\u001a\u0004\b\u0010\u0010\u001c¨\u0006!"}, d2 = {"Landroidx/navigation/o;", "", "", "name", "Landroid/os/Bundle;", "bundle", "Lkotlin/d1;", "e", "", "f", "toString", "other", "equals", "", "hashCode", "Landroidx/navigation/j0;", "a", "Landroidx/navigation/j0;", "b", "()Landroidx/navigation/j0;", "type", "Z", "d", "()Z", "isNullable", "c", "isDefaultValuePresent", "Ljava/lang/Object;", "()Ljava/lang/Object;", "defaultValue", "defaultValuePresent", "<init>", "(Landroidx/navigation/j0;ZLjava/lang/Object;Z)V", "navigation-common_release"}, k = 1, mv = {1, 6, 0})
public final class o {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final j0<Object> f12710a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f12711b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f12712c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private final Object f12713d;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0005\u001a\u00020\u0000\"\u0004\b\u0000\u0010\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003J\u000e\u0010\b\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006J\u0010\u0010\n\u001a\u00020\u00002\b\u0010\t\u001a\u0004\u0018\u00010\u0001J\u0006\u0010\f\u001a\u00020\u000bR \u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00038\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000eR\u0018\u0010\t\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u000fR\u0016\u0010\u0010\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u000e¨\u0006\u0013"}, d2 = {"Landroidx/navigation/o$a;", "", "T", "Landroidx/navigation/j0;", "type", "d", "", "isNullable", "c", "defaultValue", "b", "Landroidx/navigation/o;", "a", "Landroidx/navigation/j0;", "Z", "Ljava/lang/Object;", "defaultValuePresent", "<init>", "()V", "navigation-common_release"}, k = 1, mv = {1, 6, 0})
    public static final class a {
        @Nullable

        /* renamed from: a  reason: collision with root package name */
        private j0<Object> f12714a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f12715b;
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        private Object f12716c;

        /* renamed from: d  reason: collision with root package name */
        private boolean f12717d;

        @NotNull
        public final o a() {
            j0<Object> j0Var = this.f12714a;
            if (j0Var == null) {
                j0Var = j0.f12677c.c(this.f12716c);
            }
            return new o(j0Var, this.f12715b, this.f12716c, this.f12717d);
        }

        @NotNull
        public final a b(@Nullable Object obj) {
            this.f12716c = obj;
            this.f12717d = true;
            return this;
        }

        @NotNull
        public final a c(boolean z10) {
            this.f12715b = z10;
            return this;
        }

        @NotNull
        public final <T> a d(@NotNull j0<T> j0Var) {
            f0.p(j0Var, "type");
            this.f12714a = j0Var;
            return this;
        }
    }

    public o(@NotNull j0<Object> j0Var, boolean z10, @Nullable Object obj, boolean z11) {
        f0.p(j0Var, "type");
        boolean z12 = false;
        if (j0Var.f() || !z10) {
            if ((z10 || !z11 || obj != null) ? true : z12) {
                this.f12710a = j0Var;
                this.f12711b = z10;
                this.f12713d = obj;
                this.f12712c = z11;
                return;
            }
            throw new IllegalArgumentException(("Argument with type " + j0Var.c() + " has null value but is not nullable.").toString());
        }
        throw new IllegalArgumentException((j0Var.c() + " does not allow nullable values").toString());
    }

    @Nullable
    public final Object a() {
        return this.f12713d;
    }

    @NotNull
    public final j0<Object> b() {
        return this.f12710a;
    }

    public final boolean c() {
        return this.f12712c;
    }

    public final boolean d() {
        return this.f12711b;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public final void e(@NotNull String str, @NotNull Bundle bundle) {
        f0.p(str, "name");
        f0.p(bundle, "bundle");
        if (this.f12712c) {
            this.f12710a.i(bundle, str, this.f12713d);
        }
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !f0.g(o.class, obj.getClass())) {
            return false;
        }
        o oVar = (o) obj;
        if (this.f12711b != oVar.f12711b || this.f12712c != oVar.f12712c || !f0.g(this.f12710a, oVar.f12710a)) {
            return false;
        }
        Object obj2 = this.f12713d;
        Object obj3 = oVar.f12713d;
        return obj2 != null ? f0.g(obj2, obj3) : obj3 == null;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public final boolean f(@NotNull String str, @NotNull Bundle bundle) {
        f0.p(str, "name");
        f0.p(bundle, "bundle");
        if (!this.f12711b && bundle.containsKey(str) && bundle.get(str) == null) {
            return false;
        }
        try {
            this.f12710a.b(bundle, str);
            return true;
        } catch (ClassCastException unused) {
            return false;
        }
    }

    public int hashCode() {
        int hashCode = ((((this.f12710a.hashCode() * 31) + (this.f12711b ? 1 : 0)) * 31) + (this.f12712c ? 1 : 0)) * 31;
        Object obj = this.f12713d;
        return hashCode + (obj != null ? obj.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(o.class.getSimpleName());
        sb2.append(" Type: " + this.f12710a);
        sb2.append(" Nullable: " + this.f12711b);
        if (this.f12712c) {
            sb2.append(" DefaultValue: " + this.f12713d);
        }
        String sb3 = sb2.toString();
        f0.o(sb3, "sb.toString()");
        return sb3;
    }
}
