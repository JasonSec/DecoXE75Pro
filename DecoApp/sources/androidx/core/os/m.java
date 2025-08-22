package androidx.core.os;

import android.os.LocaleList;
import androidx.annotation.DoNotInline;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.OptIn;
import androidx.annotation.RequiresApi;
import androidx.annotation.Size;
import androidx.core.os.BuildCompat;
import androidx.core.text.e;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import java.util.Locale;

public final class m {

    /* renamed from: b  reason: collision with root package name */
    private static final m f9179b = a(new Locale[0]);

    /* renamed from: a  reason: collision with root package name */
    private final o f9180a;

    @RequiresApi(21)
    static class a {

        /* renamed from: a  reason: collision with root package name */
        private static final Locale[] f9181a = {new Locale("en", "XA"), new Locale("ar", "XB")};

        private a() {
        }

        @DoNotInline
        static Locale a(String str) {
            return Locale.forLanguageTag(str);
        }

        private static boolean b(Locale locale) {
            for (Locale equals : f9181a) {
                if (equals.equals(locale)) {
                    return true;
                }
            }
            return false;
        }

        @DoNotInline
        static boolean c(@NonNull Locale locale, @NonNull Locale locale2) {
            if (locale.equals(locale2)) {
                return true;
            }
            if (!locale.getLanguage().equals(locale2.getLanguage()) || b(locale) || b(locale2)) {
                return false;
            }
            String c10 = e.c(locale);
            if (!c10.isEmpty()) {
                return c10.equals(e.c(locale2));
            }
            String country = locale.getCountry();
            return country.isEmpty() || country.equals(locale2.getCountry());
        }
    }

    @RequiresApi(24)
    static class b {
        private b() {
        }

        @DoNotInline
        static LocaleList a(Locale... localeArr) {
            return new LocaleList(localeArr);
        }

        @DoNotInline
        static LocaleList b() {
            return LocaleList.getAdjustedDefault();
        }

        @DoNotInline
        static LocaleList c() {
            return LocaleList.getDefault();
        }
    }

    private m(o oVar) {
        this.f9180a = oVar;
    }

    @NonNull
    public static m a(@NonNull Locale... localeArr) {
        return o(b.a(localeArr));
    }

    static Locale b(String str) {
        if (str.contains("-")) {
            String[] split = str.split("-", -1);
            if (split.length > 2) {
                return new Locale(split[0], split[1], split[2]);
            }
            if (split.length > 1) {
                return new Locale(split[0], split[1]);
            }
            if (split.length == 1) {
                return new Locale(split[0]);
            }
        } else if (!str.contains("_")) {
            return new Locale(str);
        } else {
            String[] split2 = str.split("_", -1);
            if (split2.length > 2) {
                return new Locale(split2[0], split2[1], split2[2]);
            }
            if (split2.length > 1) {
                return new Locale(split2[0], split2[1]);
            }
            if (split2.length == 1) {
                return new Locale(split2[0]);
            }
        }
        throw new IllegalArgumentException("Can not parse language tag: [" + str + "]");
    }

    @NonNull
    public static m c(@Nullable String str) {
        if (str == null || str.isEmpty()) {
            return g();
        }
        String[] split = str.split(AppInfo.f17638o, -1);
        int length = split.length;
        Locale[] localeArr = new Locale[length];
        for (int i10 = 0; i10 < length; i10++) {
            localeArr[i10] = a.a(split[i10]);
        }
        return a(localeArr);
    }

    @Size(min = 1)
    @NonNull
    public static m e() {
        return o(b.b());
    }

    @Size(min = 1)
    @NonNull
    public static m f() {
        return o(b.c());
    }

    @NonNull
    public static m g() {
        return f9179b;
    }

    @RequiresApi(21)
    @OptIn(markerClass = {BuildCompat.PrereleaseSdkCheck.class})
    public static boolean k(@NonNull Locale locale, @NonNull Locale locale2) {
        return BuildCompat.k() ? LocaleList.matchesLanguageAndScript(locale, locale2) : a.c(locale, locale2);
    }

    @RequiresApi(24)
    @NonNull
    public static m o(@NonNull LocaleList localeList) {
        return new m(new p(localeList));
    }

    @RequiresApi(24)
    @Deprecated
    public static m p(Object obj) {
        return o((LocaleList) obj);
    }

    @Nullable
    public Locale d(int i10) {
        return this.f9180a.get(i10);
    }

    public boolean equals(Object obj) {
        return (obj instanceof m) && this.f9180a.equals(((m) obj).f9180a);
    }

    @Nullable
    public Locale h(@NonNull String[] strArr) {
        return this.f9180a.d(strArr);
    }

    public int hashCode() {
        return this.f9180a.hashCode();
    }

    @IntRange(from = -1)
    public int i(@Nullable Locale locale) {
        return this.f9180a.a(locale);
    }

    public boolean j() {
        return this.f9180a.isEmpty();
    }

    @IntRange(from = 0)
    public int l() {
        return this.f9180a.size();
    }

    @NonNull
    public String m() {
        return this.f9180a.b();
    }

    @Nullable
    public Object n() {
        return this.f9180a.c();
    }

    @NonNull
    public String toString() {
        return this.f9180a.toString();
    }
}
