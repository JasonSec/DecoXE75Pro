package kotlin.io.path;

import gm.p;
import java.io.IOException;
import java.nio.file.FileVisitResult;
import java.nio.file.Path;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.attribute.BasicFileAttributes;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001By\u0012\u001a\u0010\u0010\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000e\u0012\u001a\u0010\u0011\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000e\u0012\u001a\u0010\u0012\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000e\u0012\u001c\u0010\u0013\u001a\u0018\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000e¢\u0006\u0004\b\u0014\u0010\u0015J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0018\u0010\t\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0018\u0010\f\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016J\u001a\u0010\r\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016R(\u0010\u0010\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000fR(\u0010\u0011\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000fR(\u0010\u0012\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000fR*\u0010\u0013\u001a\u0018\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000f¨\u0006\u0016"}, d2 = {"Lkotlin/io/path/f;", "Ljava/nio/file/SimpleFileVisitor;", "Ljava/nio/file/Path;", "dir", "Ljava/nio/file/attribute/BasicFileAttributes;", "attrs", "Ljava/nio/file/FileVisitResult;", "b", "file", "c", "Ljava/io/IOException;", "exc", "d", "a", "Lkotlin/Function2;", "Lgm/p;", "onPreVisitDirectory", "onVisitFile", "onVisitFileFailed", "onPostVisitDirectory", "<init>", "(Lgm/p;Lgm/p;Lgm/p;Lgm/p;)V", "kotlin-stdlib-jdk7"}, k = 1, mv = {1, 7, 1})
final class f extends SimpleFileVisitor<Path> {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final p<Path, BasicFileAttributes, FileVisitResult> f92472a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final p<Path, BasicFileAttributes, FileVisitResult> f92473b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private final p<Path, IOException, FileVisitResult> f92474c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private final p<Path, IOException, FileVisitResult> f92475d;

    public f(@Nullable p<? super Path, ? super BasicFileAttributes, ? extends FileVisitResult> pVar, @Nullable p<? super Path, ? super BasicFileAttributes, ? extends FileVisitResult> pVar2, @Nullable p<? super Path, ? super IOException, ? extends FileVisitResult> pVar3, @Nullable p<? super Path, ? super IOException, ? extends FileVisitResult> pVar4) {
        this.f92472a = pVar;
        this.f92473b = pVar2;
        this.f92474c = pVar3;
        this.f92475d = pVar4;
    }

    @NotNull
    /* renamed from: a */
    public FileVisitResult postVisitDirectory(@NotNull Path path, @Nullable IOException iOException) {
        FileVisitResult invoke;
        f0.p(path, "dir");
        p<Path, IOException, FileVisitResult> pVar = this.f92475d;
        if (pVar != null && (invoke = pVar.invoke(path, iOException)) != null) {
            return invoke;
        }
        FileVisitResult postVisitDirectory = super.postVisitDirectory(path, iOException);
        f0.o(postVisitDirectory, "super.postVisitDirectory(dir, exc)");
        return postVisitDirectory;
    }

    @NotNull
    /* renamed from: b */
    public FileVisitResult preVisitDirectory(@NotNull Path path, @NotNull BasicFileAttributes basicFileAttributes) {
        FileVisitResult invoke;
        f0.p(path, "dir");
        f0.p(basicFileAttributes, "attrs");
        p<Path, BasicFileAttributes, FileVisitResult> pVar = this.f92472a;
        if (pVar != null && (invoke = pVar.invoke(path, basicFileAttributes)) != null) {
            return invoke;
        }
        FileVisitResult preVisitDirectory = super.preVisitDirectory(path, basicFileAttributes);
        f0.o(preVisitDirectory, "super.preVisitDirectory(dir, attrs)");
        return preVisitDirectory;
    }

    @NotNull
    /* renamed from: c */
    public FileVisitResult visitFile(@NotNull Path path, @NotNull BasicFileAttributes basicFileAttributes) {
        FileVisitResult invoke;
        f0.p(path, "file");
        f0.p(basicFileAttributes, "attrs");
        p<Path, BasicFileAttributes, FileVisitResult> pVar = this.f92473b;
        if (pVar != null && (invoke = pVar.invoke(path, basicFileAttributes)) != null) {
            return invoke;
        }
        FileVisitResult visitFile = super.visitFile(path, basicFileAttributes);
        f0.o(visitFile, "super.visitFile(file, attrs)");
        return visitFile;
    }

    @NotNull
    /* renamed from: d */
    public FileVisitResult visitFileFailed(@NotNull Path path, @NotNull IOException iOException) {
        FileVisitResult invoke;
        f0.p(path, "file");
        f0.p(iOException, "exc");
        p<Path, IOException, FileVisitResult> pVar = this.f92474c;
        if (pVar != null && (invoke = pVar.invoke(path, iOException)) != null) {
            return invoke;
        }
        FileVisitResult visitFileFailed = super.visitFileFailed(path, iOException);
        f0.o(visitFileFailed, "super.visitFileFailed(file, exc)");
        return visitFileFailed;
    }
}
