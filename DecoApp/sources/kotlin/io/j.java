package kotlin.io;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000 \n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003\u001a\f\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0000\u001a\u001c\u0010\t\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u0001H\u0000\"\u0018\u0010\f\u001a\u00020\u0000*\u00020\u00048@X\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b\"\u0018\u0010\u000f\u001a\u00020\u0004*\u00020\u00048@X\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e\"\u0015\u0010\u0013\u001a\u00020\u0010*\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"", "", "b", "(Ljava/lang/String;)I", "Ljava/io/File;", "Lkotlin/io/g;", "f", "beginIndex", "endIndex", "e", "c", "(Ljava/io/File;)Ljava/lang/String;", "rootName", "a", "(Ljava/io/File;)Ljava/io/File;", "root", "", "d", "(Ljava/io/File;)Z", "isRooted", "kotlin-stdlib"}, k = 5, mv = {1, 7, 1}, xs = "kotlin/io/FilesKt")
class j {
    @NotNull
    public static final File a(@NotNull File file) {
        f0.p(file, "<this>");
        return new File(c(file));
    }

    private static final int b(String str) {
        char c10;
        int q32;
        int q33 = StringsKt__StringsKt.q3(str, File.separatorChar, 0, false, 4, (Object) null);
        if (q33 == 0) {
            if (str.length() <= 1 || str.charAt(1) != (c10 = File.separatorChar) || (q32 = StringsKt__StringsKt.q3(str, c10, 2, false, 4, (Object) null)) < 0) {
                return 1;
            }
            int q34 = StringsKt__StringsKt.q3(str, File.separatorChar, q32 + 1, false, 4, (Object) null);
            return q34 >= 0 ? q34 + 1 : str.length();
        } else if (q33 > 0 && str.charAt(q33 - 1) == ':') {
            return q33 + 1;
        } else {
            if (q33 != -1 || !StringsKt__StringsKt.a3(str, ':', false, 2, (Object) null)) {
                return 0;
            }
            return str.length();
        }
    }

    @NotNull
    public static final String c(@NotNull File file) {
        f0.p(file, "<this>");
        String path = file.getPath();
        f0.o(path, "path");
        String path2 = file.getPath();
        f0.o(path2, "path");
        String substring = path.substring(0, b(path2));
        f0.o(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    public static final boolean d(@NotNull File file) {
        f0.p(file, "<this>");
        String path = file.getPath();
        f0.o(path, "path");
        return b(path) > 0;
    }

    @NotNull
    public static final File e(@NotNull File file, int i10, int i11) {
        f0.p(file, "<this>");
        return f(file).j(i10, i11);
    }

    @NotNull
    public static final g f(@NotNull File file) {
        List list;
        f0.p(file, "<this>");
        String path = file.getPath();
        f0.o(path, "path");
        int b10 = b(path);
        String substring = path.substring(0, b10);
        f0.o(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        String substring2 = path.substring(b10);
        f0.o(substring2, "this as java.lang.String).substring(startIndex)");
        if (substring2.length() == 0) {
            list = CollectionsKt__CollectionsKt.F();
        } else {
            Iterable<String> S4 = StringsKt__StringsKt.S4(substring2, new char[]{File.separatorChar}, false, 0, 6, (Object) null);
            ArrayList arrayList = new ArrayList(v.Z(S4, 10));
            for (String file2 : S4) {
                arrayList.add(new File(file2));
            }
            list = arrayList;
        }
        return new g(new File(substring), list);
    }
}
