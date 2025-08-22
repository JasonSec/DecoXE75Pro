package androidx.core.os;

import android.content.res.Configuration;
import android.os.LocaleList;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

public final class e {

    @RequiresApi(24)
    static class a {
        private a() {
        }

        @DoNotInline
        static LocaleList a(Configuration configuration) {
            return configuration.getLocales();
        }
    }

    private e() {
    }

    @NonNull
    public static m a(@NonNull Configuration configuration) {
        return m.o(a.a(configuration));
    }
}
