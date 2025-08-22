package androidx.core.net;

import android.net.Uri;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\r\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\b\u001a\r\u0010\u0004\u001a\u00020\u0001*\u00020\u0003H\b\u001a\n\u0010\u0005\u001a\u00020\u0003*\u00020\u0001¨\u0006\u0006"}, d2 = {"", "Landroid/net/Uri;", "c", "Ljava/io/File;", "b", "a", "core-ktx_release"}, k = 2, mv = {1, 7, 1})
public final class e {
    @NotNull
    public static final File a(@NotNull Uri uri) {
        f0.p(uri, "<this>");
        if (f0.g(uri.getScheme(), "file")) {
            String path = uri.getPath();
            if (path != null) {
                return new File(path);
            }
            throw new IllegalArgumentException(("Uri path is null: " + uri).toString());
        }
        throw new IllegalArgumentException(("Uri lacks 'file' scheme: " + uri).toString());
    }

    @NotNull
    public static final Uri b(@NotNull File file) {
        f0.p(file, "<this>");
        Uri fromFile = Uri.fromFile(file);
        f0.o(fromFile, "fromFile(this)");
        return fromFile;
    }

    @NotNull
    public static final Uri c(@NotNull String str) {
        f0.p(str, "<this>");
        Uri parse = Uri.parse(str);
        f0.o(parse, "parse(this)");
        return parse;
    }
}
