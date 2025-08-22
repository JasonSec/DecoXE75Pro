package com.tplink.apps.extensions.spannable;

import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0003B\u0011\b\u0002\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\u0007\u0010\u0005¨\u0006\r"}, d2 = {"Lcom/tplink/apps/extensions/spannable/b;", "", "", "a", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "colorID", "b", "typeface", "Lcom/tplink/apps/extensions/spannable/b$a;", "builder", "<init>", "(Lcom/tplink/apps/extensions/spannable/b$a;)V", "extensions_release"}, k = 1, mv = {1, 7, 1})
public final class b {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final Integer f29803a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final Integer f29804b;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u0001B\u0015\b\u0007\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0004\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0006\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0005J\u0006\u0010\b\u001a\u00020\u0007R$\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0000@\u0000X\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR$\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0000@\u0000X\u000e¢\u0006\u0012\n\u0004\b\n\u0010\t\u001a\u0004\b\u000f\u0010\u000b\"\u0004\b\u0010\u0010\r¨\u0006\u0015"}, d2 = {"Lcom/tplink/apps/extensions/spannable/b$a;", "", "", "val", "f", "(Ljava/lang/Integer;)Lcom/tplink/apps/extensions/spannable/b$a;", "g", "Lcom/tplink/apps/extensions/spannable/b;", "a", "Ljava/lang/Integer;", "b", "()Ljava/lang/Integer;", "d", "(Ljava/lang/Integer;)V", "colorID", "c", "e", "typeface", "copy", "<init>", "(Lcom/tplink/apps/extensions/spannable/b;)V", "extensions_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        @Nullable

        /* renamed from: a  reason: collision with root package name */
        private Integer f29805a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        private Integer f29806b;

        @JvmOverloads
        public a() {
            this((b) null, 1, (u) null);
        }

        @JvmOverloads
        public a(@Nullable b bVar) {
            Integer num = null;
            this.f29805a = bVar != null ? bVar.a() : null;
            this.f29806b = bVar != null ? bVar.b() : num;
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ a(b bVar, int i10, u uVar) {
            this((i10 & 1) != 0 ? null : bVar);
        }

        @NotNull
        public final b a() {
            return new b(this, (u) null);
        }

        @Nullable
        public final Integer b() {
            return this.f29805a;
        }

        @Nullable
        public final Integer c() {
            return this.f29806b;
        }

        public final void d(@Nullable Integer num) {
            this.f29805a = num;
        }

        public final void e(@Nullable Integer num) {
            this.f29806b = num;
        }

        @NotNull
        public final a f(@Nullable Integer num) {
            this.f29805a = num;
            return this;
        }

        @NotNull
        public final a g(@Nullable Integer num) {
            this.f29806b = num;
            return this;
        }
    }

    private b(a aVar) {
        this.f29803a = aVar.b();
        this.f29804b = aVar.c();
    }

    public /* synthetic */ b(a aVar, u uVar) {
        this(aVar);
    }

    @Nullable
    public final Integer a() {
        return this.f29803a;
    }

    @Nullable
    public final Integer b() {
        return this.f29804b;
    }
}
