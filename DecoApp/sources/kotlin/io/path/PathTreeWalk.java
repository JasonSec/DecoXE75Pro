package kotlin.io.path;

import gm.l;
import java.nio.file.FileSystemLoopException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.d1;
import kotlin.jvm.internal.c0;
import kotlin.jvm.internal.f0;
import kotlin.sequences.m;
import kotlin.sequences.o;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010(\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001f\u0012\u0006\u0010\u0014\u001a\u00020\u0002\u0012\u000e\u0010\u0019\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00160\u0015¢\u0006\u0004\b&\u0010'JG\u0010\f\u001a\u00020\n*\b\u0012\u0004\u0012\u00020\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0018\u0010\u000b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\t\u0012\u0004\u0012\u00020\n0\bHHø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ\u000e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000eH\u0002J\u000e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00020\u000eH\u0002J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u000eH\u0002R\u0014\u0010\u0014\u001a\u00020\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0019\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00160\u00158\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u001a8BX\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00158BX\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u0014\u0010#\u001a\u00020\u001a8BX\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010\u001cR\u0014\u0010%\u001a\u00020\u001a8BX\u0004¢\u0006\u0006\u001a\u0004\b$\u0010\u001c\u0002\u0004\n\u0002\b\u0019¨\u0006("}, d2 = {"Lkotlin/io/path/PathTreeWalk;", "Lkotlin/sequences/m;", "Ljava/nio/file/Path;", "Lkotlin/sequences/o;", "Lkotlin/io/path/j;", "node", "Lkotlin/io/path/c;", "entriesReader", "Lkotlin/Function1;", "", "Lkotlin/d1;", "entriesAction", "m", "(Lkotlin/sequences/o;Lkotlin/io/path/j;Lkotlin/io/path/c;Lgm/l;Lkotlin/coroutines/c;)Ljava/lang/Object;", "", "h", "g", "iterator", "a", "Ljava/nio/file/Path;", "start", "", "Lkotlin/io/path/PathWalkOption;", "b", "[Lkotlin/io/path/PathWalkOption;", "options", "", "i", "()Z", "followLinks", "Ljava/nio/file/LinkOption;", "k", "()[Ljava/nio/file/LinkOption;", "linkOptions", "j", "includeDirectories", "l", "isBFS", "<init>", "(Ljava/nio/file/Path;[Lkotlin/io/path/PathWalkOption;)V", "kotlin-stdlib-jdk7"}, k = 1, mv = {1, 7, 1})
@ExperimentalPathApi
public final class PathTreeWalk implements m<Path> {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final Path f92462a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final PathWalkOption[] f92463b;

    public PathTreeWalk(@NotNull Path path, @NotNull PathWalkOption[] pathWalkOptionArr) {
        f0.p(path, "start");
        f0.p(pathWalkOptionArr, "options");
        this.f92462a = path;
        this.f92463b = pathWalkOptionArr;
    }

    private final Iterator<Path> g() {
        return q.a(new PathTreeWalk$bfsIterator$1(this, (c<? super PathTreeWalk$bfsIterator$1>) null));
    }

    private final Iterator<Path> h() {
        return q.a(new PathTreeWalk$dfsIterator$1(this, (c<? super PathTreeWalk$dfsIterator$1>) null));
    }

    /* access modifiers changed from: private */
    public final boolean i() {
        return ArraysKt___ArraysKt.T8(this.f92463b, PathWalkOption.FOLLOW_LINKS);
    }

    /* access modifiers changed from: private */
    public final boolean j() {
        return ArraysKt___ArraysKt.T8(this.f92463b, PathWalkOption.INCLUDE_DIRECTORIES);
    }

    /* access modifiers changed from: private */
    public final LinkOption[] k() {
        return i.f92476a.a(i());
    }

    private final boolean l() {
        return ArraysKt___ArraysKt.T8(this.f92463b, PathWalkOption.BREADTH_FIRST);
    }

    private final Object m(o<? super Path> oVar, j jVar, c cVar, l<? super List<j>, d1> lVar, c<? super d1> cVar2) {
        Path d10 = jVar.d();
        LinkOption[] e10 = k();
        LinkOption[] linkOptionArr = (LinkOption[]) Arrays.copyOf(e10, e10.length);
        if (!Files.isDirectory(d10, (LinkOption[]) Arrays.copyOf(linkOptionArr, linkOptionArr.length))) {
            if (Files.exists(d10, (LinkOption[]) Arrays.copyOf(new LinkOption[]{LinkOption.NOFOLLOW_LINKS}, 1))) {
                c0.e(0);
                oVar.a(d10, cVar2);
                c0.e(1);
                return d1.f92397a;
            }
        } else if (!w.c(jVar)) {
            if (j()) {
                c0.e(0);
                oVar.a(d10, cVar2);
                c0.e(1);
            }
            LinkOption[] e11 = k();
            LinkOption[] linkOptionArr2 = (LinkOption[]) Arrays.copyOf(e11, e11.length);
            if (Files.isDirectory(d10, (LinkOption[]) Arrays.copyOf(linkOptionArr2, linkOptionArr2.length))) {
                lVar.invoke(cVar.c(jVar));
            }
        } else {
            throw new FileSystemLoopException(d10.toString());
        }
        return d1.f92397a;
    }

    @NotNull
    public Iterator<Path> iterator() {
        return l() ? g() : h();
    }
}
