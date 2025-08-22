package androidx.core.app;

import android.app.Person;
import android.os.Bundle;
import android.os.PersistableBundle;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.graphics.drawable.IconCompat;

public class u3 {

    /* renamed from: g  reason: collision with root package name */
    private static final String f8578g = "name";

    /* renamed from: h  reason: collision with root package name */
    private static final String f8579h = "icon";

    /* renamed from: i  reason: collision with root package name */
    private static final String f8580i = "uri";

    /* renamed from: j  reason: collision with root package name */
    private static final String f8581j = "key";

    /* renamed from: k  reason: collision with root package name */
    private static final String f8582k = "isBot";

    /* renamed from: l  reason: collision with root package name */
    private static final String f8583l = "isImportant";
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    CharSequence f8584a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    IconCompat f8585b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    String f8586c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    String f8587d;

    /* renamed from: e  reason: collision with root package name */
    boolean f8588e;

    /* renamed from: f  reason: collision with root package name */
    boolean f8589f;

    @RequiresApi(22)
    static class a {
        private a() {
        }

        @DoNotInline
        static u3 a(PersistableBundle persistableBundle) {
            return new c().f(persistableBundle.getString(u3.f8578g)).g(persistableBundle.getString(u3.f8580i)).e(persistableBundle.getString(u3.f8581j)).b(persistableBundle.getBoolean(u3.f8582k)).d(persistableBundle.getBoolean(u3.f8583l)).a();
        }

        @DoNotInline
        static PersistableBundle b(u3 u3Var) {
            PersistableBundle persistableBundle = new PersistableBundle();
            CharSequence charSequence = u3Var.f8584a;
            persistableBundle.putString(u3.f8578g, charSequence != null ? charSequence.toString() : null);
            persistableBundle.putString(u3.f8580i, u3Var.f8586c);
            persistableBundle.putString(u3.f8581j, u3Var.f8587d);
            persistableBundle.putBoolean(u3.f8582k, u3Var.f8588e);
            persistableBundle.putBoolean(u3.f8583l, u3Var.f8589f);
            return persistableBundle;
        }
    }

    @RequiresApi(28)
    static class b {
        private b() {
        }

        @DoNotInline
        static u3 a(Person person) {
            return new c().f(person.getName()).c(person.getIcon() != null ? IconCompat.l(person.getIcon()) : null).g(person.getUri()).e(person.getKey()).b(person.isBot()).d(person.isImportant()).a();
        }

        @DoNotInline
        static Person b(u3 u3Var) {
            return new Person.Builder().setName(u3Var.f()).setIcon(u3Var.d() != null ? u3Var.d().J() : null).setUri(u3Var.g()).setKey(u3Var.e()).setBot(u3Var.h()).setImportant(u3Var.i()).build();
        }
    }

    public static class c {
        @Nullable

        /* renamed from: a  reason: collision with root package name */
        CharSequence f8590a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        IconCompat f8591b;
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        String f8592c;
        @Nullable

        /* renamed from: d  reason: collision with root package name */
        String f8593d;

        /* renamed from: e  reason: collision with root package name */
        boolean f8594e;

        /* renamed from: f  reason: collision with root package name */
        boolean f8595f;

        public c() {
        }

        c(u3 u3Var) {
            this.f8590a = u3Var.f8584a;
            this.f8591b = u3Var.f8585b;
            this.f8592c = u3Var.f8586c;
            this.f8593d = u3Var.f8587d;
            this.f8594e = u3Var.f8588e;
            this.f8595f = u3Var.f8589f;
        }

        @NonNull
        public u3 a() {
            return new u3(this);
        }

        @NonNull
        public c b(boolean z10) {
            this.f8594e = z10;
            return this;
        }

        @NonNull
        public c c(@Nullable IconCompat iconCompat) {
            this.f8591b = iconCompat;
            return this;
        }

        @NonNull
        public c d(boolean z10) {
            this.f8595f = z10;
            return this;
        }

        @NonNull
        public c e(@Nullable String str) {
            this.f8593d = str;
            return this;
        }

        @NonNull
        public c f(@Nullable CharSequence charSequence) {
            this.f8590a = charSequence;
            return this;
        }

        @NonNull
        public c g(@Nullable String str) {
            this.f8592c = str;
            return this;
        }
    }

    u3(c cVar) {
        this.f8584a = cVar.f8590a;
        this.f8585b = cVar.f8591b;
        this.f8586c = cVar.f8592c;
        this.f8587d = cVar.f8593d;
        this.f8588e = cVar.f8594e;
        this.f8589f = cVar.f8595f;
    }

    @RequiresApi(28)
    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static u3 a(@NonNull Person person) {
        return b.a(person);
    }

    @NonNull
    public static u3 b(@NonNull Bundle bundle) {
        Bundle bundle2 = bundle.getBundle(f8579h);
        return new c().f(bundle.getCharSequence(f8578g)).c(bundle2 != null ? IconCompat.j(bundle2) : null).g(bundle.getString(f8580i)).e(bundle.getString(f8581j)).b(bundle.getBoolean(f8582k)).d(bundle.getBoolean(f8583l)).a();
    }

    @RequiresApi(22)
    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static u3 c(@NonNull PersistableBundle persistableBundle) {
        return a.a(persistableBundle);
    }

    @Nullable
    public IconCompat d() {
        return this.f8585b;
    }

    @Nullable
    public String e() {
        return this.f8587d;
    }

    @Nullable
    public CharSequence f() {
        return this.f8584a;
    }

    @Nullable
    public String g() {
        return this.f8586c;
    }

    public boolean h() {
        return this.f8588e;
    }

    public boolean i() {
        return this.f8589f;
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public String j() {
        String str = this.f8586c;
        if (str != null) {
            return str;
        }
        if (this.f8584a == null) {
            return "";
        }
        return "name:" + this.f8584a;
    }

    @RequiresApi(28)
    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public Person k() {
        return b.b(this);
    }

    @NonNull
    public c l() {
        return new c(this);
    }

    @NonNull
    public Bundle m() {
        Bundle bundle = new Bundle();
        bundle.putCharSequence(f8578g, this.f8584a);
        IconCompat iconCompat = this.f8585b;
        bundle.putBundle(f8579h, iconCompat != null ? iconCompat.toBundle() : null);
        bundle.putString(f8580i, this.f8586c);
        bundle.putString(f8581j, this.f8587d);
        bundle.putBoolean(f8582k, this.f8588e);
        bundle.putBoolean(f8583l, this.f8589f);
        return bundle;
    }

    @RequiresApi(22)
    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public PersistableBundle n() {
        return a.b(this);
    }
}
