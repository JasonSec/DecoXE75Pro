package androidx.core.database;

import android.database.CursorWindow;
import android.os.Build;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

public final class b {

    @RequiresApi(15)
    static class a {
        private a() {
        }

        @DoNotInline
        static CursorWindow a(String str) {
            return new CursorWindow(str);
        }
    }

    @RequiresApi(28)
    /* renamed from: androidx.core.database.b$b  reason: collision with other inner class name */
    static class C0063b {
        private C0063b() {
        }

        @DoNotInline
        static CursorWindow a(String str, long j10) {
            return new CursorWindow(str, j10);
        }
    }

    private b() {
    }

    @NonNull
    public static CursorWindow a(@Nullable String str, long j10) {
        return Build.VERSION.SDK_INT >= 28 ? C0063b.a(str, j10) : a.a(str);
    }
}
