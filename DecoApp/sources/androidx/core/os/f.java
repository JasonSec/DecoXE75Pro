package androidx.core.os;

import android.os.Environment;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.io.File;

public final class f {

    /* renamed from: a  reason: collision with root package name */
    private static final String f9171a = "EnvironmentCompat";

    /* renamed from: b  reason: collision with root package name */
    public static final String f9172b = "unknown";

    @RequiresApi(19)
    static class a {
        private a() {
        }

        @DoNotInline
        static String a(File file) {
            return Environment.getStorageState(file);
        }
    }

    @RequiresApi(21)
    static class b {
        private b() {
        }

        @DoNotInline
        static String a(File file) {
            return Environment.getExternalStorageState(file);
        }
    }

    private f() {
    }

    @NonNull
    public static String a(@NonNull File file) {
        return b.a(file);
    }
}
