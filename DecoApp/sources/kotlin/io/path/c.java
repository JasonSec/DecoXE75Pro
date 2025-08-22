package kotlin.io.path;

import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.i;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u000e¢\u0006\u0004\b\u0017\u0010\u0018J\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\u0006\u0010\u0004\u001a\u00020\u0003J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016J\u0018\u0010\r\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016R\u0017\u0010\u0012\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0013R\u001c\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u00148\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u0015¨\u0006\u0019"}, d2 = {"Lkotlin/io/path/c;", "Ljava/nio/file/SimpleFileVisitor;", "Ljava/nio/file/Path;", "Lkotlin/io/path/j;", "directoryNode", "", "c", "dir", "Ljava/nio/file/attribute/BasicFileAttributes;", "attrs", "Ljava/nio/file/FileVisitResult;", "b", "file", "d", "", "a", "Z", "()Z", "followLinks", "Lkotlin/io/path/j;", "Lkotlin/collections/i;", "Lkotlin/collections/i;", "entries", "<init>", "(Z)V", "kotlin-stdlib-jdk7"}, k = 1, mv = {1, 7, 1})
final class c extends SimpleFileVisitor<Path> {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f92464a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private j f92465b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private i<j> f92466c = new i<>();

    public c(boolean z10) {
        this.f92464a = z10;
    }

    public final boolean a() {
        return this.f92464a;
    }

    @NotNull
    /* renamed from: b */
    public FileVisitResult preVisitDirectory(@NotNull Path path, @NotNull BasicFileAttributes basicFileAttributes) {
        f0.p(path, "dir");
        f0.p(basicFileAttributes, "attrs");
        this.f92466c.add(new j(path, basicFileAttributes.fileKey(), this.f92465b));
        FileVisitResult preVisitDirectory = super.preVisitDirectory(path, basicFileAttributes);
        f0.o(preVisitDirectory, "super.preVisitDirectory(dir, attrs)");
        return preVisitDirectory;
    }

    @NotNull
    public final List<j> c(@NotNull j jVar) {
        f0.p(jVar, "directoryNode");
        this.f92465b = jVar;
        Path unused = Files.walkFileTree(jVar.d(), i.f92476a.b(this.f92464a), 1, this);
        this.f92466c.removeFirst();
        i<j> iVar = this.f92466c;
        this.f92466c = new i<>();
        return iVar;
    }

    @NotNull
    /* renamed from: d */
    public FileVisitResult visitFile(@NotNull Path path, @NotNull BasicFileAttributes basicFileAttributes) {
        f0.p(path, "file");
        f0.p(basicFileAttributes, "attrs");
        this.f92466c.add(new j(path, (Object) null, this.f92465b));
        FileVisitResult visitFile = super.visitFile(path, basicFileAttributes);
        f0.o(visitFile, "super.visitFile(file, attrs)");
        return visitFile;
    }
}
