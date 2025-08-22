package kotlin.io.path;

import java.nio.file.Path;
import java.nio.file.Paths;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\f\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ\u0016\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002R\u001c\u0010\t\u001a\n \u0006*\u0004\u0018\u00010\u00020\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u001c\u0010\u000b\u001a\n \u0006*\u0004\u0018\u00010\u00020\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\n\u0010\b¨\u0006\u000e"}, d2 = {"Lkotlin/io/path/r;", "", "Ljava/nio/file/Path;", "path", "base", "a", "kotlin.jvm.PlatformType", "b", "Ljava/nio/file/Path;", "emptyPath", "c", "parentPath", "<init>", "()V", "kotlin-stdlib-jdk7"}, k = 1, mv = {1, 7, 1})
final class r {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final r f92485a = new r();

    /* renamed from: b  reason: collision with root package name */
    private static final Path f92486b = Paths.get("", new String[0]);

    /* renamed from: c  reason: collision with root package name */
    private static final Path f92487c = Paths.get("..", new String[0]);

    private r() {
    }

    @NotNull
    public final Path a(@NotNull Path path, @NotNull Path path2) {
        f0.p(path, "path");
        f0.p(path2, "base");
        Path a10 = path2.normalize();
        Path a11 = path.normalize();
        Path a12 = a10.relativize(a11);
        int min = Math.min(a10.getNameCount(), a11.getNameCount());
        int i10 = 0;
        while (i10 < min) {
            Path a13 = a10.getName(i10);
            Path path3 = f92487c;
            if (!f0.g(a13, path3)) {
                break;
            } else if (f0.g(a11.getName(i10), path3)) {
                i10++;
            } else {
                throw new IllegalArgumentException("Unable to compute relative path");
            }
        }
        if (f0.g(a11, a10) || !f0.g(a10, f92486b)) {
            String obj = a12.toString();
            String a14 = a12.getFileSystem().getSeparator();
            f0.o(a14, "rn.fileSystem.separator");
            a11 = u.J1(obj, a14, false, 2, (Object) null) ? a12.getFileSystem().getPath(StringsKt___StringsKt.C6(obj, a12.getFileSystem().getSeparator().length()), new String[0]) : a12;
        }
        f0.o(a11, "r");
        return a11;
    }
}
