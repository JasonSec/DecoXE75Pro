package androidx.appsearch.app;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.appsearch.exceptions.AppSearchException;
import androidx.core.util.r;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import k.b;

public class g {

    /* renamed from: g  reason: collision with root package name */
    private static final String f1824g = "AppSearchGenericDocumen";

    /* renamed from: h  reason: collision with root package name */
    private static final int f1825h = 16;

    /* renamed from: i  reason: collision with root package name */
    private static final int f1826i = 0;

    /* renamed from: j  reason: collision with root package name */
    private static final long f1827j = 0;

    /* renamed from: k  reason: collision with root package name */
    private static final String f1828k = "properties";

    /* renamed from: l  reason: collision with root package name */
    private static final String f1829l = "byteArray";

    /* renamed from: m  reason: collision with root package name */
    private static final String f1830m = "schemaType";

    /* renamed from: n  reason: collision with root package name */
    private static final String f1831n = "id";

    /* renamed from: o  reason: collision with root package name */
    private static final String f1832o = "score";

    /* renamed from: p  reason: collision with root package name */
    private static final String f1833p = "ttlMillis";

    /* renamed from: q  reason: collision with root package name */
    private static final String f1834q = "creationTimestampMillis";

    /* renamed from: r  reason: collision with root package name */
    private static final String f1835r = "namespace";
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    final Bundle f1836a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final Bundle f1837b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    private final String f1838c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    private final String f1839d;

    /* renamed from: e  reason: collision with root package name */
    private final long f1840e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private Integer f1841f;

    @SuppressLint({"StaticFinalBuilder"})
    public static class a<BuilderType extends a> {

        /* renamed from: a  reason: collision with root package name */
        private Bundle f1842a;

        /* renamed from: b  reason: collision with root package name */
        private Bundle f1843b;

        /* renamed from: c  reason: collision with root package name */
        private final BuilderType f1844c;

        /* renamed from: d  reason: collision with root package name */
        private boolean f1845d = false;

        a(@NonNull Bundle bundle) {
            Bundle bundle2 = (Bundle) r.l(bundle);
            this.f1842a = bundle2;
            this.f1843b = bundle2.getBundle(g.f1828k);
            this.f1844c = this;
        }

        public a(@NonNull String str, @NonNull String str2, @NonNull String str3) {
            r.l(str);
            r.l(str2);
            r.l(str3);
            Bundle bundle = new Bundle();
            this.f1842a = bundle;
            this.f1844c = this;
            bundle.putString(g.f1835r, str);
            this.f1842a.putString(g.f1831n, str2);
            this.f1842a.putString(g.f1830m, str3);
            this.f1842a.putLong(g.f1833p, 0);
            this.f1842a.putInt(g.f1832o, 0);
            Bundle bundle2 = new Bundle();
            this.f1843b = bundle2;
            this.f1842a.putBundle(g.f1828k, bundle2);
        }

        private void c(@NonNull String str, @NonNull double[] dArr) {
            this.f1843b.putDoubleArray(str, dArr);
        }

        private void d(@NonNull String str, @NonNull long[] jArr) {
            this.f1843b.putLongArray(str, jArr);
        }

        private void e(@NonNull String str, @NonNull g[] gVarArr) {
            Parcelable[] parcelableArr = new Parcelable[gVarArr.length];
            int i10 = 0;
            while (i10 < gVarArr.length) {
                g gVar = gVarArr[i10];
                if (gVar != null) {
                    parcelableArr[i10] = gVar.f1836a;
                    i10++;
                } else {
                    throw new IllegalArgumentException("The document at " + i10 + " is null.");
                }
            }
            this.f1843b.putParcelableArray(str, parcelableArr);
        }

        private void f(@NonNull String str, @NonNull String[] strArr) throws IllegalArgumentException {
            int i10 = 0;
            while (i10 < strArr.length) {
                if (strArr[i10] != null) {
                    i10++;
                } else {
                    throw new IllegalArgumentException("The String at " + i10 + " is null.");
                }
            }
            this.f1843b.putStringArray(str, strArr);
        }

        private void g(@NonNull String str, @NonNull boolean[] zArr) {
            this.f1843b.putBooleanArray(str, zArr);
        }

        private void h(@NonNull String str, @NonNull byte[][] bArr) {
            ArrayList arrayList = new ArrayList(bArr.length);
            int i10 = 0;
            while (i10 < bArr.length) {
                if (bArr[i10] != null) {
                    Bundle bundle = new Bundle();
                    bundle.putByteArray(g.f1829l, bArr[i10]);
                    arrayList.add(bundle);
                    i10++;
                } else {
                    throw new IllegalArgumentException("The byte[] at " + i10 + " is null.");
                }
            }
            this.f1843b.putParcelableArrayList(str, arrayList);
        }

        private void i() {
            if (this.f1845d) {
                Bundle b10 = k.a.b(this.f1842a);
                this.f1842a = b10;
                this.f1843b = b10.getBundle(g.f1828k);
                this.f1845d = false;
            }
        }

        @NonNull
        public g a() {
            this.f1845d = true;
            if (this.f1842a.getLong(g.f1834q, -1) == -1) {
                this.f1842a.putLong(g.f1834q, System.currentTimeMillis());
            }
            return new g(this.f1842a);
        }

        @NonNull
        public BuilderType b(@NonNull String str) {
            r.l(str);
            i();
            this.f1843b.remove(str);
            return this.f1844c;
        }

        @NonNull
        public BuilderType j(long j10) {
            i();
            this.f1842a.putLong(g.f1834q, j10);
            return this.f1844c;
        }

        @NonNull
        public BuilderType k(@NonNull String str) {
            r.l(str);
            i();
            this.f1842a.putString(g.f1831n, str);
            return this.f1844c;
        }

        @NonNull
        public BuilderType l(@NonNull String str) {
            r.l(str);
            i();
            this.f1842a.putString(g.f1835r, str);
            return this.f1844c;
        }

        @NonNull
        public BuilderType m(@NonNull String str, @NonNull boolean... zArr) {
            r.l(str);
            r.l(zArr);
            i();
            g(str, zArr);
            return this.f1844c;
        }

        @NonNull
        public BuilderType n(@NonNull String str, @NonNull byte[]... bArr) {
            r.l(str);
            r.l(bArr);
            i();
            h(str, bArr);
            return this.f1844c;
        }

        @NonNull
        public BuilderType o(@NonNull String str, @NonNull g... gVarArr) {
            r.l(str);
            r.l(gVarArr);
            i();
            e(str, gVarArr);
            return this.f1844c;
        }

        @NonNull
        public BuilderType p(@NonNull String str, @NonNull double... dArr) {
            r.l(str);
            r.l(dArr);
            i();
            c(str, dArr);
            return this.f1844c;
        }

        @NonNull
        public BuilderType q(@NonNull String str, @NonNull long... jArr) {
            r.l(str);
            r.l(jArr);
            i();
            d(str, jArr);
            return this.f1844c;
        }

        @NonNull
        public BuilderType r(@NonNull String str, @NonNull String... strArr) {
            r.l(str);
            r.l(strArr);
            i();
            f(str, strArr);
            return this.f1844c;
        }

        @NonNull
        public BuilderType s(@NonNull String str) {
            r.l(str);
            i();
            this.f1842a.putString(g.f1830m, str);
            return this.f1844c;
        }

        @NonNull
        public BuilderType t(@IntRange(from = 0, to = 2147483647L) int i10) {
            if (i10 >= 0) {
                i();
                this.f1842a.putInt(g.f1832o, i10);
                return this.f1844c;
            }
            throw new IllegalArgumentException("Document score cannot be negative.");
        }

        @NonNull
        public BuilderType u(long j10) {
            if (j10 >= 0) {
                i();
                this.f1842a.putLong(g.f1833p, j10);
                return this.f1844c;
            }
            throw new IllegalArgumentException("Document ttlMillis cannot be negative.");
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public g(@NonNull Bundle bundle) {
        r.l(bundle);
        this.f1836a = bundle;
        this.f1837b = (Bundle) r.l((Bundle) bundle.getParcelable(f1828k));
        this.f1838c = (String) r.l(bundle.getString(f1831n));
        this.f1839d = (String) r.l(bundle.getString(f1830m));
        this.f1840e = bundle.getLong(f1834q, System.currentTimeMillis());
    }

    protected g(@NonNull g gVar) {
        this(gVar.f1836a);
    }

    @Nullable
    private static <T> T B(@NonNull String str, @Nullable Object obj, @NonNull Class<T> cls) {
        if (obj == null) {
            return null;
        }
        try {
            return cls.cast(obj);
        } catch (ClassCastException e10) {
            Log.w(f1824g, "Error casting to requested type for path \"" + str + "\"", e10);
            return null;
        }
    }

    private static void E(@NonNull String str, @NonNull String str2, int i10) {
        if (i10 > 1) {
            Log.w(f1824g, "The value for \"" + str2 + "\" contains " + i10 + " elements. Only the first one will be returned from getProperty" + str + "(). Try getProperty" + str + "Array().");
        }
    }

    private void b(@NonNull String str, @NonNull Object obj, @NonNull b bVar) {
        r.l(str);
        r.l(obj);
        r.l(bVar);
        bVar.b("\"").b(str).b("\": [");
        int i10 = 0;
        if (obj instanceof g[]) {
            g[] gVarArr = (g[]) obj;
            while (i10 < gVarArr.length) {
                bVar.b("\n");
                bVar.f();
                gVarArr[i10].a(bVar);
                if (i10 != gVarArr.length - 1) {
                    bVar.b(AppInfo.f17638o);
                }
                bVar.b("\n");
                bVar.e();
                i10++;
            }
            bVar.b("]");
            return;
        }
        int length = Array.getLength(obj);
        while (i10 < length) {
            Object obj2 = Array.get(obj, i10);
            if (obj2 instanceof String) {
                bVar.b("\"").b((String) obj2).b("\"");
            } else {
                bVar.b(obj2 instanceof byte[] ? Arrays.toString((byte[]) obj2) : obj2.toString());
            }
            if (i10 != length - 1) {
                bVar.b(", ");
            } else {
                bVar.b("]");
            }
            i10++;
        }
    }

    @Nullable
    private static Object c(@NonNull List<Object> list) {
        if (list.isEmpty()) {
            return null;
        }
        Object obj = list.get(0);
        if (obj instanceof String[]) {
            int i10 = 0;
            for (int i11 = 0; i11 < list.size(); i11++) {
                i10 += ((String[]) list.get(i11)).length;
            }
            String[] strArr = new String[i10];
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                String[] strArr2 = (String[]) list.get(i13);
                System.arraycopy(strArr2, 0, strArr, i12, strArr2.length);
                i12 += strArr2.length;
            }
            return strArr;
        } else if (obj instanceof long[]) {
            int i14 = 0;
            for (int i15 = 0; i15 < list.size(); i15++) {
                i14 += ((long[]) list.get(i15)).length;
            }
            long[] jArr = new long[i14];
            int i16 = 0;
            for (int i17 = 0; i17 < list.size(); i17++) {
                long[] jArr2 = (long[]) list.get(i17);
                System.arraycopy(jArr2, 0, jArr, i16, jArr2.length);
                i16 += jArr2.length;
            }
            return jArr;
        } else if (obj instanceof double[]) {
            int i18 = 0;
            for (int i19 = 0; i19 < list.size(); i19++) {
                i18 += ((double[]) list.get(i19)).length;
            }
            double[] dArr = new double[i18];
            int i20 = 0;
            for (int i21 = 0; i21 < list.size(); i21++) {
                double[] dArr2 = (double[]) list.get(i21);
                System.arraycopy(dArr2, 0, dArr, i20, dArr2.length);
                i20 += dArr2.length;
            }
            return dArr;
        } else if (obj instanceof boolean[]) {
            int i22 = 0;
            for (int i23 = 0; i23 < list.size(); i23++) {
                i22 += ((boolean[]) list.get(i23)).length;
            }
            boolean[] zArr = new boolean[i22];
            int i24 = 0;
            for (int i25 = 0; i25 < list.size(); i25++) {
                boolean[] zArr2 = (boolean[]) list.get(i25);
                System.arraycopy(zArr2, 0, zArr, i24, zArr2.length);
                i24 += zArr2.length;
            }
            return zArr;
        } else if (obj instanceof List) {
            int i26 = 0;
            for (int i27 = 0; i27 < list.size(); i27++) {
                i26 += ((List) list.get(i27)).size();
            }
            ArrayList arrayList = new ArrayList(i26);
            for (int i28 = 0; i28 < list.size(); i28++) {
                arrayList.addAll((List) list.get(i28));
            }
            return arrayList;
        } else if (obj instanceof Parcelable[]) {
            int i29 = 0;
            for (int i30 = 0; i30 < list.size(); i30++) {
                i29 += ((Parcelable[]) list.get(i30)).length;
            }
            Parcelable[] parcelableArr = new Parcelable[i29];
            int i31 = 0;
            for (int i32 = 0; i32 < list.size(); i32++) {
                Parcelable[] parcelableArr2 = (Parcelable[]) list.get(i32);
                System.arraycopy(parcelableArr2, 0, parcelableArr, i31, parcelableArr2.length);
                i31 += parcelableArr2.length;
            }
            return parcelableArr;
        } else {
            throw new IllegalStateException("Unexpected property type: " + obj);
        }
    }

    @NonNull
    public static g d(@NonNull Object obj) throws AppSearchException {
        r.l(obj);
        return f.a().c(obj).toGenericDocument(obj);
    }

    public static int h() {
        return 16;
    }

    @Nullable
    private static Object x(@NonNull String str, @NonNull Bundle bundle) {
        boolean z10;
        String str2;
        Object obj;
        r.l(str);
        r.l(bundle);
        Bundle bundle2 = (Bundle) r.l(bundle.getBundle(f1828k));
        int i10 = 0;
        while (true) {
            if (i10 >= str.length()) {
                z10 = false;
                i10 = -1;
                break;
            }
            char charAt = str.charAt(i10);
            if (charAt == '[' || charAt == '.') {
                z10 = charAt == '[';
            } else {
                i10++;
            }
        }
        Object obj2 = i10 == -1 ? bundle2.get(str) : bundle2.get(str.substring(0, i10));
        if (obj2 == null || i10 == -1) {
            return obj2;
        }
        if (!z10) {
            str2 = str.substring(i10 + 1);
        } else {
            int indexOf = str.indexOf(93, i10);
            if (indexOf != -1) {
                int i11 = indexOf + 1;
                if (i11 >= str.length() || str.charAt(i11) == '.') {
                    int parseInt = Integer.parseInt(str.substring(i10 + 1, indexOf));
                    if (parseInt >= 0) {
                        String substring = i11 < str.length() ? str.substring(indexOf + 2) : null;
                        if (obj2 instanceof String[]) {
                            String[] strArr = (String[]) obj2;
                            if (parseInt < strArr.length) {
                                obj = Arrays.copyOfRange(strArr, parseInt, parseInt + 1);
                                str2 = substring;
                            }
                        } else if (obj2 instanceof long[]) {
                            long[] jArr = (long[]) obj2;
                            if (parseInt < jArr.length) {
                                obj = Arrays.copyOfRange(jArr, parseInt, parseInt + 1);
                                str2 = substring;
                            }
                        } else if (obj2 instanceof double[]) {
                            double[] dArr = (double[]) obj2;
                            if (parseInt < dArr.length) {
                                obj = Arrays.copyOfRange(dArr, parseInt, parseInt + 1);
                                str2 = substring;
                            }
                        } else if (obj2 instanceof boolean[]) {
                            boolean[] zArr = (boolean[]) obj2;
                            if (parseInt < zArr.length) {
                                obj = Arrays.copyOfRange(zArr, parseInt, parseInt + 1);
                                str2 = substring;
                            }
                        } else if (obj2 instanceof List) {
                            List list = (List) obj2;
                            if (parseInt < list.size()) {
                                obj = list.subList(parseInt, parseInt + 1);
                                str2 = substring;
                            }
                        } else if (obj2 instanceof Parcelable[]) {
                            Parcelable[] parcelableArr = (Parcelable[]) obj2;
                            if (parseInt < parcelableArr.length) {
                                obj = (Bundle) parcelableArr[parseInt];
                                str2 = substring;
                            }
                        } else {
                            throw new IllegalStateException("Unsupported value type: " + obj2);
                        }
                        obj = null;
                        str2 = substring;
                    } else {
                        throw new IllegalArgumentException("Path index less than 0: " + str);
                    }
                } else {
                    throw new IllegalArgumentException("Malformed path (']' not followed by '.'): " + str);
                }
            } else {
                throw new IllegalArgumentException("Malformed path (no ending ']'): " + str);
            }
        }
        if (obj2 == null || str2 == null) {
            return obj2;
        }
        if (obj2 instanceof Bundle) {
            return x(str2, (Bundle) obj2);
        }
        if (obj2 instanceof Parcelable[]) {
            Parcelable[] parcelableArr2 = (Parcelable[]) obj2;
            if (parcelableArr2.length == 1) {
                return x(str2, (Bundle) parcelableArr2[0]);
            }
            ArrayList arrayList = new ArrayList(parcelableArr2.length);
            for (Parcelable parcelable : parcelableArr2) {
                Object x10 = x(str2, (Bundle) parcelable);
                if (x10 != null) {
                    arrayList.add(x10);
                }
            }
            return c(arrayList);
        }
        Log.e(f1824g, "Failed to apply path to document; no nested value found: " + str);
        return null;
    }

    public long A() {
        return this.f1836a.getLong(f1833p, 0);
    }

    @NonNull
    public a<a<?>> C() {
        return new a<>(k.a.b(this.f1836a));
    }

    @NonNull
    public <T> T D(@NonNull Class<T> cls) throws AppSearchException {
        r.l(cls);
        return f.a().b(cls).fromGenericDocument(this);
    }

    /* access modifiers changed from: package-private */
    public void a(@NonNull b bVar) {
        r.l(bVar);
        bVar.b("{\n");
        bVar.f();
        bVar.b("namespace: \"").b(i()).b("\",\n");
        bVar.b("id: \"").b(g()).b("\",\n");
        bVar.b("score: ").a(Integer.valueOf(z())).b(",\n");
        bVar.b("schemaType: \"").b(y()).b("\",\n");
        bVar.b("creationTimestampMillis: ").a(Long.valueOf(f())).b(",\n");
        bVar.b("timeToLiveMillis: ").a(Long.valueOf(A())).b(",\n");
        bVar.b("properties: {\n");
        String[] strArr = (String[]) u().toArray(new String[0]);
        Arrays.sort(strArr);
        for (int i10 = 0; i10 < strArr.length; i10++) {
            Object j10 = j(strArr[i10]);
            bVar.f();
            b(strArr[i10], j10, bVar);
            if (i10 != strArr.length - 1) {
                bVar.b(",\n");
            }
            bVar.e();
        }
        bVar.b("\n");
        bVar.b("}");
        bVar.e();
        bVar.b("\n");
        bVar.b("}");
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public Bundle e() {
        return this.f1836a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        return k.a.c(this.f1836a, ((g) obj).f1836a);
    }

    public long f() {
        return this.f1840e;
    }

    @NonNull
    public String g() {
        return this.f1838c;
    }

    public int hashCode() {
        if (this.f1841f == null) {
            this.f1841f = Integer.valueOf(k.a.d(this.f1836a));
        }
        return this.f1841f.intValue();
    }

    @NonNull
    public String i() {
        return this.f1836a.getString(f1835r, "");
    }

    @Nullable
    public Object j(@NonNull String str) {
        StringBuilder sb2;
        StringBuilder sb3;
        r.l(str);
        Object x10 = x(str, this.f1836a);
        int i10 = 0;
        if (x10 instanceof Bundle) {
            return new g[]{new g((Bundle) x10)};
        } else if (x10 instanceof List) {
            List list = (List) x10;
            if (list.size() == 0) {
                return null;
            }
            byte[][] bArr = new byte[list.size()][];
            while (i10 < list.size()) {
                Bundle bundle = (Bundle) list.get(i10);
                if (bundle == null) {
                    sb3 = new StringBuilder();
                    sb3.append("The inner bundle is null at ");
                    sb3.append(i10);
                    sb3.append(", for path: ");
                    sb3.append(str);
                } else {
                    byte[] byteArray = bundle.getByteArray(f1829l);
                    if (byteArray == null) {
                        sb3 = new StringBuilder();
                        sb3.append("The bundle at ");
                        sb3.append(i10);
                        sb3.append(" contains a null byte[].");
                    } else {
                        bArr[i10] = byteArray;
                        i10++;
                    }
                }
                Log.e(f1824g, sb3.toString());
                i10++;
            }
            return bArr;
        } else if (!(x10 instanceof Parcelable[])) {
            return x10;
        } else {
            Parcelable[] parcelableArr = (Parcelable[]) x10;
            if (parcelableArr.length == 0) {
                return null;
            }
            g[] gVarArr = new g[parcelableArr.length];
            while (i10 < parcelableArr.length) {
                Parcelable parcelable = parcelableArr[i10];
                if (parcelable == null) {
                    sb2 = new StringBuilder();
                    sb2.append("The inner bundle is null at ");
                    sb2.append(i10);
                    sb2.append(", for path: ");
                } else if (!(parcelable instanceof Bundle)) {
                    sb2 = new StringBuilder();
                    sb2.append("The inner element at ");
                    sb2.append(i10);
                    sb2.append(" is a ");
                    sb2.append(parcelableArr[i10].getClass());
                    sb2.append(", not a Bundle for path: ");
                } else {
                    gVarArr[i10] = new g((Bundle) parcelable);
                    i10++;
                }
                sb2.append(str);
                Log.e(f1824g, sb2.toString());
                i10++;
            }
            return gVarArr;
        }
    }

    public boolean k(@NonNull String str) {
        r.l(str);
        boolean[] l10 = l(str);
        if (l10 == null || l10.length == 0) {
            return false;
        }
        E("Boolean", str, l10.length);
        return l10[0];
    }

    @Nullable
    public boolean[] l(@NonNull String str) {
        r.l(str);
        return (boolean[]) B(str, j(str), boolean[].class);
    }

    @Nullable
    public byte[] m(@NonNull String str) {
        r.l(str);
        byte[][] n10 = n(str);
        if (n10 == null || n10.length == 0) {
            return null;
        }
        E("ByteArray", str, n10.length);
        return n10[0];
    }

    @SuppressLint({"ArrayReturn"})
    @Nullable
    public byte[][] n(@NonNull String str) {
        r.l(str);
        return (byte[][]) B(str, j(str), byte[][].class);
    }

    @Nullable
    public g o(@NonNull String str) {
        r.l(str);
        g[] p10 = p(str);
        if (p10 == null || p10.length == 0) {
            return null;
        }
        E("Document", str, p10.length);
        return p10[0];
    }

    @SuppressLint({"ArrayReturn"})
    @Nullable
    public g[] p(@NonNull String str) {
        r.l(str);
        return (g[]) B(str, j(str), g[].class);
    }

    public double q(@NonNull String str) {
        r.l(str);
        double[] r10 = r(str);
        if (r10 == null || r10.length == 0) {
            return 0.0d;
        }
        E("Double", str, r10.length);
        return r10[0];
    }

    @Nullable
    public double[] r(@NonNull String str) {
        r.l(str);
        return (double[]) B(str, j(str), double[].class);
    }

    public long s(@NonNull String str) {
        r.l(str);
        long[] t10 = t(str);
        if (t10 == null || t10.length == 0) {
            return 0;
        }
        E("Long", str, t10.length);
        return t10[0];
    }

    @Nullable
    public long[] t(@NonNull String str) {
        r.l(str);
        return (long[]) B(str, j(str), long[].class);
    }

    @NonNull
    public String toString() {
        b bVar = new b();
        a(bVar);
        return bVar.toString();
    }

    @NonNull
    public Set<String> u() {
        return Collections.unmodifiableSet(this.f1837b.keySet());
    }

    @Nullable
    public String v(@NonNull String str) {
        r.l(str);
        String[] w10 = w(str);
        if (w10 == null || w10.length == 0) {
            return null;
        }
        E("String", str, w10.length);
        return w10[0];
    }

    @Nullable
    public String[] w(@NonNull String str) {
        r.l(str);
        return (String[]) B(str, j(str), String[].class);
    }

    @NonNull
    public String y() {
        return this.f1839d;
    }

    public int z() {
        return this.f1836a.getInt(f1832o, 0);
    }
}
