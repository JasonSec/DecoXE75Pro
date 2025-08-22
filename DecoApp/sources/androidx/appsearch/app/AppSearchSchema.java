package androidx.appsearch.app;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.appsearch.exceptions.IllegalSchemaException;
import androidx.core.util.m;
import androidx.core.util.r;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Set;

public final class AppSearchSchema {

    /* renamed from: b  reason: collision with root package name */
    private static final String f1728b = "schemaType";

    /* renamed from: c  reason: collision with root package name */
    private static final String f1729c = "properties";

    /* renamed from: a  reason: collision with root package name */
    private final Bundle f1730a;

    public static abstract class PropertyConfig {

        /* renamed from: c  reason: collision with root package name */
        static final String f1731c = "name";

        /* renamed from: d  reason: collision with root package name */
        static final String f1732d = "dataType";

        /* renamed from: e  reason: collision with root package name */
        static final String f1733e = "cardinality";
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})

        /* renamed from: f  reason: collision with root package name */
        public static final int f1734f = 1;
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})

        /* renamed from: g  reason: collision with root package name */
        public static final int f1735g = 2;
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})

        /* renamed from: h  reason: collision with root package name */
        public static final int f1736h = 3;
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})

        /* renamed from: i  reason: collision with root package name */
        public static final int f1737i = 4;

        /* renamed from: j  reason: collision with root package name */
        public static final int f1738j = 5;

        /* renamed from: k  reason: collision with root package name */
        public static final int f1739k = 6;

        /* renamed from: l  reason: collision with root package name */
        public static final int f1740l = 1;

        /* renamed from: m  reason: collision with root package name */
        public static final int f1741m = 2;

        /* renamed from: n  reason: collision with root package name */
        public static final int f1742n = 3;

        /* renamed from: a  reason: collision with root package name */
        final Bundle f1743a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        private Integer f1744b;

        @Retention(RetentionPolicy.SOURCE)
        public @interface Cardinality {
        }

        @Retention(RetentionPolicy.SOURCE)
        public @interface DataType {
        }

        PropertyConfig(@NonNull Bundle bundle) {
            this.f1743a = (Bundle) r.l(bundle);
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public static PropertyConfig b(@NonNull Bundle bundle) {
            switch (bundle.getInt(f1732d)) {
                case 1:
                    return new StringPropertyConfig(bundle);
                case 2:
                    return new f(bundle);
                case 3:
                    return new e(bundle);
                case 4:
                    return new a(bundle);
                case 5:
                    return new c(bundle);
                case 6:
                    return new d(bundle);
                default:
                    throw new IllegalArgumentException("Unsupported property bundle of type " + bundle.getInt(f1732d) + "; contents: " + bundle);
            }
        }

        /* access modifiers changed from: package-private */
        public void a(@NonNull k.b bVar) {
            String str;
            r.l(bVar);
            bVar.b("{\n");
            bVar.f();
            bVar.b("name: \"").b(e()).b("\",\n");
            if (this instanceof StringPropertyConfig) {
                ((StringPropertyConfig) this).f(bVar);
            } else if (this instanceof d) {
                ((d) this).f(bVar);
            }
            int c10 = c();
            bVar.b(c10 != 1 ? c10 != 2 ? c10 != 3 ? "cardinality: CARDINALITY_UNKNOWN,\n" : "cardinality: CARDINALITY_REQUIRED,\n" : "cardinality: CARDINALITY_OPTIONAL,\n" : "cardinality: CARDINALITY_REPEATED,\n");
            switch (d()) {
                case 1:
                    str = "dataType: DATA_TYPE_STRING,\n";
                    break;
                case 2:
                    str = "dataType: DATA_TYPE_LONG,\n";
                    break;
                case 3:
                    str = "dataType: DATA_TYPE_DOUBLE,\n";
                    break;
                case 4:
                    str = "dataType: DATA_TYPE_BOOLEAN,\n";
                    break;
                case 5:
                    str = "dataType: DATA_TYPE_BYTES,\n";
                    break;
                case 6:
                    str = "dataType: DATA_TYPE_DOCUMENT,\n";
                    break;
                default:
                    str = "dataType: DATA_TYPE_UNKNOWN,\n";
                    break;
            }
            bVar.b(str);
            bVar.e();
            bVar.b("}");
        }

        public int c() {
            return this.f1743a.getInt(f1733e, 2);
        }

        public int d() {
            return this.f1743a.getInt(f1732d, -1);
        }

        @NonNull
        public String e() {
            return this.f1743a.getString(f1731c, "");
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PropertyConfig)) {
                return false;
            }
            return k.a.c(this.f1743a, ((PropertyConfig) obj).f1743a);
        }

        public int hashCode() {
            if (this.f1744b == null) {
                this.f1744b = Integer.valueOf(k.a.d(this.f1743a));
            }
            return this.f1744b.intValue();
        }

        @NonNull
        public String toString() {
            k.b bVar = new k.b();
            a(bVar);
            return bVar.toString();
        }
    }

    public static final class StringPropertyConfig extends PropertyConfig {

        /* renamed from: o  reason: collision with root package name */
        private static final String f1745o = "indexingType";

        /* renamed from: p  reason: collision with root package name */
        private static final String f1746p = "tokenizerType";

        /* renamed from: q  reason: collision with root package name */
        public static final int f1747q = 0;

        /* renamed from: r  reason: collision with root package name */
        public static final int f1748r = 1;

        /* renamed from: s  reason: collision with root package name */
        public static final int f1749s = 2;

        /* renamed from: t  reason: collision with root package name */
        public static final int f1750t = 0;

        /* renamed from: u  reason: collision with root package name */
        public static final int f1751u = 1;

        @Retention(RetentionPolicy.SOURCE)
        public @interface IndexingType {
        }

        @Retention(RetentionPolicy.SOURCE)
        public @interface TokenizerType {
        }

        public static final class a {

            /* renamed from: a  reason: collision with root package name */
            private final String f1752a;

            /* renamed from: b  reason: collision with root package name */
            private int f1753b = 2;

            /* renamed from: c  reason: collision with root package name */
            private int f1754c = 0;

            /* renamed from: d  reason: collision with root package name */
            private int f1755d = 0;

            public a(@NonNull String str) {
                this.f1752a = (String) r.l(str);
            }

            @NonNull
            public StringPropertyConfig a() {
                String str;
                boolean z10 = false;
                if (this.f1755d == 0) {
                    if (this.f1754c == 0) {
                        z10 = true;
                    }
                    str = "Cannot set TOKENIZER_TYPE_NONE with an indexing type other than INDEXING_TYPE_NONE.";
                } else {
                    if (this.f1754c != 0) {
                        z10 = true;
                    }
                    str = "Cannot set TOKENIZER_TYPE_PLAIN  with INDEXING_TYPE_NONE.";
                }
                r.o(z10, str);
                Bundle bundle = new Bundle();
                bundle.putString("name", this.f1752a);
                bundle.putInt("dataType", 1);
                bundle.putInt("cardinality", this.f1753b);
                bundle.putInt(StringPropertyConfig.f1745o, this.f1754c);
                bundle.putInt(StringPropertyConfig.f1746p, this.f1755d);
                return new StringPropertyConfig(bundle);
            }

            @NonNull
            public a b(int i10) {
                r.g(i10, 1, 3, "cardinality");
                this.f1753b = i10;
                return this;
            }

            @NonNull
            public a c(int i10) {
                r.g(i10, 0, 2, StringPropertyConfig.f1745o);
                this.f1754c = i10;
                return this;
            }

            @NonNull
            public a d(int i10) {
                r.g(i10, 0, 1, StringPropertyConfig.f1746p);
                this.f1755d = i10;
                return this;
            }
        }

        StringPropertyConfig(@NonNull Bundle bundle) {
            super(bundle);
        }

        /* access modifiers changed from: package-private */
        public void f(@NonNull k.b bVar) {
            int g10 = g();
            bVar.b(g10 != 0 ? g10 != 1 ? g10 != 2 ? "indexingType: INDEXING_TYPE_UNKNOWN,\n" : "indexingType: INDEXING_TYPE_PREFIXES,\n" : "indexingType: INDEXING_TYPE_EXACT_TERMS,\n" : "indexingType: INDEXING_TYPE_NONE,\n");
            int h10 = h();
            bVar.b(h10 != 0 ? h10 != 1 ? "tokenizerType: TOKENIZER_TYPE_UNKNOWN,\n" : "tokenizerType: TOKENIZER_TYPE_PLAIN,\n" : "tokenizerType: TOKENIZER_TYPE_NONE,\n");
        }

        public int g() {
            return this.f1743a.getInt(f1745o);
        }

        public int h() {
            return this.f1743a.getInt(f1746p);
        }
    }

    public static final class a extends PropertyConfig {

        /* renamed from: androidx.appsearch.app.AppSearchSchema$a$a  reason: collision with other inner class name */
        public static final class C0015a {

            /* renamed from: a  reason: collision with root package name */
            private final String f1756a;

            /* renamed from: b  reason: collision with root package name */
            private int f1757b = 2;

            public C0015a(@NonNull String str) {
                this.f1756a = (String) r.l(str);
            }

            @NonNull
            public a a() {
                Bundle bundle = new Bundle();
                bundle.putString("name", this.f1756a);
                bundle.putInt("dataType", 4);
                bundle.putInt("cardinality", this.f1757b);
                return new a(bundle);
            }

            @NonNull
            public C0015a b(int i10) {
                r.g(i10, 1, 3, "cardinality");
                this.f1757b = i10;
                return this;
            }
        }

        a(@NonNull Bundle bundle) {
            super(bundle);
        }
    }

    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private final String f1758a;

        /* renamed from: b  reason: collision with root package name */
        private ArrayList<Bundle> f1759b = new ArrayList<>();

        /* renamed from: c  reason: collision with root package name */
        private final Set<String> f1760c = new androidx.collection.c();

        /* renamed from: d  reason: collision with root package name */
        private boolean f1761d = false;

        public b(@NonNull String str) {
            r.l(str);
            this.f1758a = str;
        }

        private void c() {
            if (this.f1761d) {
                this.f1759b = new ArrayList<>(this.f1759b);
                this.f1761d = false;
            }
        }

        @NonNull
        public b a(@NonNull PropertyConfig propertyConfig) {
            r.l(propertyConfig);
            c();
            String e10 = propertyConfig.e();
            if (this.f1760c.add(e10)) {
                this.f1759b.add(propertyConfig.f1743a);
                return this;
            }
            throw new IllegalSchemaException("Property defined more than once: " + e10);
        }

        @NonNull
        public AppSearchSchema b() {
            Bundle bundle = new Bundle();
            bundle.putString(AppSearchSchema.f1728b, this.f1758a);
            bundle.putParcelableArrayList(AppSearchSchema.f1729c, this.f1759b);
            this.f1761d = true;
            return new AppSearchSchema(bundle);
        }
    }

    public static final class c extends PropertyConfig {

        public static final class a {

            /* renamed from: a  reason: collision with root package name */
            private final String f1762a;

            /* renamed from: b  reason: collision with root package name */
            private int f1763b = 2;

            public a(@NonNull String str) {
                this.f1762a = (String) r.l(str);
            }

            @NonNull
            public c a() {
                Bundle bundle = new Bundle();
                bundle.putString("name", this.f1762a);
                bundle.putInt("dataType", 5);
                bundle.putInt("cardinality", this.f1763b);
                return new c(bundle);
            }

            @NonNull
            public a b(int i10) {
                r.g(i10, 1, 3, "cardinality");
                this.f1763b = i10;
                return this;
            }
        }

        c(@NonNull Bundle bundle) {
            super(bundle);
        }
    }

    public static final class d extends PropertyConfig {

        /* renamed from: o  reason: collision with root package name */
        private static final String f1764o = "schemaType";

        /* renamed from: p  reason: collision with root package name */
        private static final String f1765p = "indexNestedProperties";

        public static final class a {

            /* renamed from: a  reason: collision with root package name */
            private final String f1766a;

            /* renamed from: b  reason: collision with root package name */
            private final String f1767b;

            /* renamed from: c  reason: collision with root package name */
            private int f1768c = 2;

            /* renamed from: d  reason: collision with root package name */
            private boolean f1769d = false;

            public a(@NonNull String str, @NonNull String str2) {
                this.f1766a = (String) r.l(str);
                this.f1767b = (String) r.l(str2);
            }

            @NonNull
            public d a() {
                Bundle bundle = new Bundle();
                bundle.putString("name", this.f1766a);
                bundle.putInt("dataType", 6);
                bundle.putInt("cardinality", this.f1768c);
                bundle.putBoolean(d.f1765p, this.f1769d);
                bundle.putString(d.f1764o, this.f1767b);
                return new d(bundle);
            }

            @NonNull
            public a b(int i10) {
                r.g(i10, 1, 3, "cardinality");
                this.f1768c = i10;
                return this;
            }

            @NonNull
            public a c(boolean z10) {
                this.f1769d = z10;
                return this;
            }
        }

        d(@NonNull Bundle bundle) {
            super(bundle);
        }

        /* access modifiers changed from: package-private */
        public void f(@NonNull k.b bVar) {
            bVar.b("shouldIndexNestedProperties: ").a(Boolean.valueOf(h())).b(",\n");
            bVar.b("schemaType: \"").b(g()).b("\",\n");
        }

        @NonNull
        public String g() {
            return (String) r.l(this.f1743a.getString(f1764o));
        }

        public boolean h() {
            return this.f1743a.getBoolean(f1765p);
        }
    }

    public static final class e extends PropertyConfig {

        public static final class a {

            /* renamed from: a  reason: collision with root package name */
            private final String f1770a;

            /* renamed from: b  reason: collision with root package name */
            private int f1771b = 2;

            public a(@NonNull String str) {
                this.f1770a = (String) r.l(str);
            }

            @NonNull
            public e a() {
                Bundle bundle = new Bundle();
                bundle.putString("name", this.f1770a);
                bundle.putInt("dataType", 3);
                bundle.putInt("cardinality", this.f1771b);
                return new e(bundle);
            }

            @NonNull
            public a b(int i10) {
                r.g(i10, 1, 3, "cardinality");
                this.f1771b = i10;
                return this;
            }
        }

        e(@NonNull Bundle bundle) {
            super(bundle);
        }
    }

    public static final class f extends PropertyConfig {

        public static final class a {

            /* renamed from: a  reason: collision with root package name */
            private final String f1772a;

            /* renamed from: b  reason: collision with root package name */
            private int f1773b = 2;

            public a(@NonNull String str) {
                this.f1772a = (String) r.l(str);
            }

            @NonNull
            public f a() {
                Bundle bundle = new Bundle();
                bundle.putString("name", this.f1772a);
                bundle.putInt("dataType", 2);
                bundle.putInt("cardinality", this.f1773b);
                return new f(bundle);
            }

            @NonNull
            public a b(int i10) {
                r.g(i10, 1, 3, "cardinality");
                this.f1773b = i10;
                return this;
            }
        }

        f(@NonNull Bundle bundle) {
            super(bundle);
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public AppSearchSchema(@NonNull Bundle bundle) {
        r.l(bundle);
        this.f1730a = bundle;
    }

    private void b(@NonNull k.b bVar) {
        r.l(bVar);
        bVar.b("{\n");
        bVar.f();
        bVar.b("schemaType: \"").b(e()).b("\",\n");
        bVar.b("properties: [\n");
        PropertyConfig[] propertyConfigArr = (PropertyConfig[]) d().toArray(new PropertyConfig[0]);
        Arrays.sort(propertyConfigArr, new b());
        for (int i10 = 0; i10 < propertyConfigArr.length; i10++) {
            PropertyConfig propertyConfig = propertyConfigArr[i10];
            bVar.f();
            propertyConfig.a(bVar);
            if (i10 != propertyConfigArr.length - 1) {
                bVar.b(",\n");
            }
            bVar.e();
        }
        bVar.b("\n");
        bVar.b("]\n");
        bVar.e();
        bVar.b("}");
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public Bundle c() {
        return this.f1730a;
    }

    @NonNull
    public List<PropertyConfig> d() {
        ArrayList parcelableArrayList = this.f1730a.getParcelableArrayList(f1729c);
        if (parcelableArrayList.isEmpty()) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList(parcelableArrayList.size());
        for (int i10 = 0; i10 < parcelableArrayList.size(); i10++) {
            arrayList.add(PropertyConfig.b((Bundle) parcelableArrayList.get(i10)));
        }
        return arrayList;
    }

    @NonNull
    public String e() {
        return this.f1730a.getString(f1728b, "");
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AppSearchSchema)) {
            return false;
        }
        AppSearchSchema appSearchSchema = (AppSearchSchema) obj;
        if (!e().equals(appSearchSchema.e())) {
            return false;
        }
        return d().equals(appSearchSchema.d());
    }

    public int hashCode() {
        return m.b(e(), d());
    }

    @NonNull
    public String toString() {
        k.b bVar = new k.b();
        b(bVar);
        return bVar.toString();
    }
}
