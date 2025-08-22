package kotlin.io.path;

import java.nio.file.Path;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010(\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00018\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00008\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000eR*\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00108\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0003\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0018"}, d2 = {"Lkotlin/io/path/j;", "", "Ljava/nio/file/Path;", "a", "Ljava/nio/file/Path;", "d", "()Ljava/nio/file/Path;", "path", "b", "Ljava/lang/Object;", "()Ljava/lang/Object;", "key", "c", "Lkotlin/io/path/j;", "()Lkotlin/io/path/j;", "parent", "", "Ljava/util/Iterator;", "()Ljava/util/Iterator;", "e", "(Ljava/util/Iterator;)V", "contentIterator", "<init>", "(Ljava/nio/file/Path;Ljava/lang/Object;Lkotlin/io/path/j;)V", "kotlin-stdlib-jdk7"}, k = 1, mv = {1, 7, 1})
final class j {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Path f92481a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final Object f92482b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private final j f92483c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private Iterator<j> f92484d;

    public j(@NotNull Path path, @Nullable Object obj, @Nullable j jVar) {
        f0.p(path, "path");
        this.f92481a = path;
        this.f92482b = obj;
        this.f92483c = jVar;
    }

    @Nullable
    public final Iterator<j> a() {
        return this.f92484d;
    }

    @Nullable
    public final Object b() {
        return this.f92482b;
    }

    @Nullable
    public final j c() {
        return this.f92483c;
    }

    @NotNull
    public final Path d() {
        return this.f92481a;
    }

    public final void e(@Nullable Iterator<j> it2) {
        this.f92484d = it2;
    }
}
