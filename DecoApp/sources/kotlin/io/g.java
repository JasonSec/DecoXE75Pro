package kotlin.io;

import gm.l;
import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0013\b\b\u0018\u00002\u00020\u0001B\u001f\b\u0000\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\b¢\u0006\u0004\b\"\u0010#J\u0016\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002J\t\u0010\u0007\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\bHÆ\u0003J#\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\n\u001a\u00020\u00052\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\bHÆ\u0001J\t\u0010\u000e\u001a\u00020\rHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0002HÖ\u0001J\u0013\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\n\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u001b\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u001e\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010!\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u001f\u0010 ¨\u0006$"}, d2 = {"Lkotlin/io/g;", "", "", "beginIndex", "endIndex", "Ljava/io/File;", "j", "a", "", "b", "root", "segments", "c", "", "toString", "hashCode", "other", "", "equals", "Ljava/io/File;", "e", "()Ljava/io/File;", "Ljava/util/List;", "g", "()Ljava/util/List;", "f", "()Ljava/lang/String;", "rootName", "i", "()Z", "isRooted", "h", "()I", "size", "<init>", "(Ljava/io/File;Ljava/util/List;)V", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
public final class g {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final File f92426a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final List<File> f92427b;

    public g(@NotNull File file, @NotNull List<? extends File> list) {
        f0.p(file, "root");
        f0.p(list, "segments");
        this.f92426a = file;
        this.f92427b = list;
    }

    public static /* synthetic */ g d(g gVar, File file, List<File> list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            file = gVar.f92426a;
        }
        if ((i10 & 2) != 0) {
            list = gVar.f92427b;
        }
        return gVar.c(file, list);
    }

    @NotNull
    public final File a() {
        return this.f92426a;
    }

    @NotNull
    public final List<File> b() {
        return this.f92427b;
    }

    @NotNull
    public final g c(@NotNull File file, @NotNull List<? extends File> list) {
        f0.p(file, "root");
        f0.p(list, "segments");
        return new g(file, list);
    }

    @NotNull
    public final File e() {
        return this.f92426a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return f0.g(this.f92426a, gVar.f92426a) && f0.g(this.f92427b, gVar.f92427b);
    }

    @NotNull
    public final String f() {
        String path = this.f92426a.getPath();
        f0.o(path, "root.path");
        return path;
    }

    @NotNull
    public final List<File> g() {
        return this.f92427b;
    }

    public final int h() {
        return this.f92427b.size();
    }

    public int hashCode() {
        return (this.f92426a.hashCode() * 31) + this.f92427b.hashCode();
    }

    public final boolean i() {
        String path = this.f92426a.getPath();
        f0.o(path, "root.path");
        return path.length() > 0;
    }

    @NotNull
    public final File j(int i10, int i11) {
        if (i10 < 0 || i10 > i11 || i11 > h()) {
            throw new IllegalArgumentException();
        }
        String str = File.separator;
        f0.o(str, "separator");
        return new File(CollectionsKt___CollectionsKt.h3(this.f92427b.subList(i10, i11), str, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (l) null, 62, (Object) null));
    }

    @NotNull
    public String toString() {
        return "FilePathComponents(root=" + this.f92426a + ", segments=" + this.f92427b + ')';
    }
}
