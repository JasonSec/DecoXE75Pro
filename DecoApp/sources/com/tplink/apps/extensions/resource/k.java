package com.tplink.apps.extensions.resource;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\r\u0018\u0000 \u0006*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\u0004B-\b\u0002\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00018\u0000\u0012\u0006\u0010\u0012\u001a\u00020\u000e\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\b\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u0019\u0010\r\u001a\u0004\u0018\u00018\u00008\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0012\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0011\u0010\u0019\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0011R\u0011\u0010\u001b\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0011R\u0011\u0010\u001d\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0011¨\u0006 "}, d2 = {"Lcom/tplink/apps/extensions/resource/k;", "T", "", "Lcom/tplink/apps/extensions/resource/ResourceStatus;", "a", "Lcom/tplink/apps/extensions/resource/ResourceStatus;", "e", "()Lcom/tplink/apps/extensions/resource/ResourceStatus;", "status", "b", "Ljava/lang/Object;", "c", "()Ljava/lang/Object;", "data", "", "Z", "i", "()Z", "isPush", "", "d", "Ljava/lang/Throwable;", "()Ljava/lang/Throwable;", "errorMessage", "h", "isLoading", "j", "isSuccess", "g", "isError", "<init>", "(Lcom/tplink/apps/extensions/resource/ResourceStatus;Ljava/lang/Object;ZLjava/lang/Throwable;)V", "extensions_release"}, k = 1, mv = {1, 7, 1})
public final class k<T> {
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public static final a f29754e = new a((u) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final ResourceStatus f29755a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final T f29756b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f29757c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private final Throwable f29758d;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0017\u0010\u0018J?\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00010\n\"\u0004\b\u0001\u0010\u00022\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0003¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00010\n\"\u0004\b\u0001\u0010\u00022\u0006\u0010\u0005\u001a\u00028\u0001H\u0007¢\u0006\u0004\b\r\u0010\u000eJ-\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00010\n\"\u0004\b\u0001\u0010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u000f\u0010\u0010J/\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00010\n\"\u0004\b\u0001\u0010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00018\u00012\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J7\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00010\n\"\u0004\b\u0001\u0010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\b\u0013\u0010\u0014J%\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00010\n\"\u0004\b\u0001\u0010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00018\u0001H\u0007¢\u0006\u0004\b\u0015\u0010\u000eJ-\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00010\n\"\u0004\b\u0001\u0010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0016\u0010\u0010¨\u0006\u0019"}, d2 = {"Lcom/tplink/apps/extensions/resource/k$a;", "", "T", "Lcom/tplink/apps/extensions/resource/ResourceStatus;", "status", "data", "", "push", "", "errorMessage", "Lcom/tplink/apps/extensions/resource/k;", "d", "(Lcom/tplink/apps/extensions/resource/ResourceStatus;Ljava/lang/Object;ZLjava/lang/Throwable;)Lcom/tplink/apps/extensions/resource/k;", "g", "(Ljava/lang/Object;)Lcom/tplink/apps/extensions/resource/k;", "h", "(Ljava/lang/Object;Z)Lcom/tplink/apps/extensions/resource/k;", "b", "(Ljava/lang/Object;Ljava/lang/Throwable;)Lcom/tplink/apps/extensions/resource/k;", "c", "(Ljava/lang/Object;ZLjava/lang/Throwable;)Lcom/tplink/apps/extensions/resource/k;", "e", "f", "<init>", "()V", "extensions_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        /* access modifiers changed from: private */
        @JvmStatic
        public final <T> k<T> d(ResourceStatus resourceStatus, T t10, boolean z10, Throwable th2) {
            return new k(resourceStatus, t10, z10, th2, (u) null);
        }

        @JvmStatic
        @NotNull
        public final <T> k<T> b(@Nullable T t10, @Nullable Throwable th2) {
            return d(ResourceStatus.ERROR, t10, false, th2);
        }

        @JvmStatic
        @NotNull
        public final <T> k<T> c(@Nullable T t10, boolean z10, @Nullable Throwable th2) {
            return d(ResourceStatus.ERROR, t10, z10, th2);
        }

        @JvmStatic
        @NotNull
        public final <T> k<T> e(@Nullable T t10) {
            return d(ResourceStatus.LOADING, t10, false, (Throwable) null);
        }

        @JvmStatic
        @NotNull
        public final <T> k<T> f(@Nullable T t10, boolean z10) {
            return d(ResourceStatus.LOADING, t10, z10, (Throwable) null);
        }

        @JvmStatic
        @NotNull
        public final <T> k<T> g(T t10) {
            return d(ResourceStatus.SUCCESS, t10, false, (Throwable) null);
        }

        @JvmStatic
        @NotNull
        public final <T> k<T> h(@Nullable T t10, boolean z10) {
            return d(ResourceStatus.SUCCESS, t10, z10, (Throwable) null);
        }
    }

    private k(ResourceStatus resourceStatus, T t10, boolean z10, Throwable th2) {
        this.f29755a = resourceStatus;
        this.f29756b = t10;
        this.f29757c = z10;
        this.f29758d = th2;
    }

    public /* synthetic */ k(ResourceStatus resourceStatus, Object obj, boolean z10, Throwable th2, u uVar) {
        this(resourceStatus, obj, z10, th2);
    }

    @JvmStatic
    @NotNull
    public static final <T> k<T> a(@Nullable T t10, @Nullable Throwable th2) {
        return f29754e.b(t10, th2);
    }

    @JvmStatic
    @NotNull
    public static final <T> k<T> b(@Nullable T t10, boolean z10, @Nullable Throwable th2) {
        return f29754e.c(t10, z10, th2);
    }

    @JvmStatic
    private static final <T> k<T> f(ResourceStatus resourceStatus, T t10, boolean z10, Throwable th2) {
        return f29754e.d(resourceStatus, t10, z10, th2);
    }

    @JvmStatic
    @NotNull
    public static final <T> k<T> k(@Nullable T t10) {
        return f29754e.e(t10);
    }

    @JvmStatic
    @NotNull
    public static final <T> k<T> l(@Nullable T t10, boolean z10) {
        return f29754e.f(t10, z10);
    }

    @JvmStatic
    @NotNull
    public static final <T> k<T> m(T t10) {
        return f29754e.g(t10);
    }

    @JvmStatic
    @NotNull
    public static final <T> k<T> n(@Nullable T t10, boolean z10) {
        return f29754e.h(t10, z10);
    }

    @Nullable
    public final T c() {
        return this.f29756b;
    }

    @Nullable
    public final Throwable d() {
        return this.f29758d;
    }

    @NotNull
    public final ResourceStatus e() {
        return this.f29755a;
    }

    public final boolean g() {
        return this.f29755a == ResourceStatus.ERROR;
    }

    public final boolean h() {
        return this.f29755a == ResourceStatus.LOADING;
    }

    public final boolean i() {
        return this.f29757c;
    }

    public final boolean j() {
        return this.f29755a == ResourceStatus.SUCCESS;
    }
}
