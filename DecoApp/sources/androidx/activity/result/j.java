package androidx.activity.result;

import b.b;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0000¢\u0006\u0004\b\n\u0010\u000bR*\u0010\t\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028\u0006@@X\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0004\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\f"}, d2 = {"Landroidx/activity/result/j;", "", "Lb/b$k$f;", "<set-?>", "a", "Lb/b$k$f;", "()Lb/b$k$f;", "b", "(Lb/b$k$f;)V", "mediaType", "<init>", "()V", "activity_release"}, k = 1, mv = {1, 7, 1})
public final class j {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private b.k.f f163a = b.k.C0150b.f15476a;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0006\u001a\u00020\u0005R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Landroidx/activity/result/j$a;", "", "Lb/b$k$f;", "mediaType", "b", "Landroidx/activity/result/j;", "a", "Lb/b$k$f;", "<init>", "()V", "activity_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private b.k.f f164a = b.k.C0150b.f15476a;

        @NotNull
        public final j a() {
            j jVar = new j();
            jVar.b(this.f164a);
            return jVar;
        }

        @NotNull
        public final a b(@NotNull b.k.f fVar) {
            f0.p(fVar, "mediaType");
            this.f164a = fVar;
            return this;
        }
    }

    @NotNull
    public final b.k.f a() {
        return this.f163a;
    }

    public final void b(@NotNull b.k.f fVar) {
        f0.p(fVar, "<set-?>");
        this.f163a = fVar;
    }
}
