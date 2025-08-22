package androidx.core.app;

import android.app.LocaleManager;
import android.content.Context;
import android.content.res.Configuration;
import android.os.LocaleList;
import androidx.annotation.AnyThread;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.OptIn;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import androidx.core.os.BuildCompat;
import androidx.core.os.m;
import java.util.Locale;
import ob.a;

public final class w {

    @RequiresApi(21)
    static class a {
        private a() {
        }

        @DoNotInline
        static String a(Locale locale) {
            return locale.toLanguageTag();
        }
    }

    @RequiresApi(24)
    static class b {
        private b() {
        }

        @DoNotInline
        static m a(Configuration configuration) {
            return m.c(configuration.getLocales().toLanguageTags());
        }
    }

    @RequiresApi(33)
    static class c {
        private c() {
        }

        @DoNotInline
        static LocaleList a(Object obj) {
            return ((LocaleManager) obj).getSystemLocales();
        }
    }

    private w() {
    }

    @VisibleForTesting
    static m a(Configuration configuration) {
        return b.a(configuration);
    }

    @RequiresApi(33)
    private static Object b(Context context) {
        return context.getSystemService(a.e.f49632f);
    }

    @NonNull
    @OptIn(markerClass = {BuildCompat.PrereleaseSdkCheck.class})
    @AnyThread
    public static m c(@NonNull Context context) {
        m g10 = m.g();
        if (!BuildCompat.k()) {
            return a(context.getApplicationContext().getResources().getConfiguration());
        }
        Object b10 = b(context);
        return b10 != null ? m.o(c.a(b10)) : g10;
    }
}
