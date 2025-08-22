package androidx.core.text;

import android.text.TextUtils;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.util.Locale;

public final class d0 {

    /* renamed from: a  reason: collision with root package name */
    private static final Locale f9350a = new Locale("", "");

    /* renamed from: b  reason: collision with root package name */
    private static final String f9351b = "Arab";

    /* renamed from: c  reason: collision with root package name */
    private static final String f9352c = "Hebr";

    @RequiresApi(17)
    static class a {
        private a() {
        }

        @DoNotInline
        static int a(Locale locale) {
            return TextUtils.getLayoutDirectionFromLocale(locale);
        }
    }

    private d0() {
    }

    private static int a(@NonNull Locale locale) {
        byte directionality = Character.getDirectionality(locale.getDisplayName(locale).charAt(0));
        return (directionality == 1 || directionality == 2) ? 1 : 0;
    }

    public static int b(@Nullable Locale locale) {
        return a.a(locale);
    }

    @NonNull
    public static String c(@NonNull String str) {
        return TextUtils.htmlEncode(str);
    }
}
