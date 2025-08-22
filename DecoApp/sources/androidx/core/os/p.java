package androidx.core.os;

import android.os.LocaleList;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.util.Locale;

@RequiresApi(24)
final class p implements o {

    /* renamed from: a  reason: collision with root package name */
    private final LocaleList f9188a;

    p(Object obj) {
        this.f9188a = (LocaleList) obj;
    }

    public int a(Locale locale) {
        return this.f9188a.indexOf(locale);
    }

    public String b() {
        return this.f9188a.toLanguageTags();
    }

    public Object c() {
        return this.f9188a;
    }

    @Nullable
    public Locale d(@NonNull String[] strArr) {
        return this.f9188a.getFirstMatch(strArr);
    }

    public boolean equals(Object obj) {
        return this.f9188a.equals(((o) obj).c());
    }

    public Locale get(int i10) {
        return this.f9188a.get(i10);
    }

    public int hashCode() {
        return this.f9188a.hashCode();
    }

    public boolean isEmpty() {
        return this.f9188a.isEmpty();
    }

    public int size() {
        return this.f9188a.size();
    }

    public String toString() {
        return this.f9188a.toString();
    }
}
