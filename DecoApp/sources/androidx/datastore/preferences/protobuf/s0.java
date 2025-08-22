package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.h1;
import java.lang.reflect.Field;

final class s0 implements Comparable<s0> {

    /* renamed from: a  reason: collision with root package name */
    private final Field f10756a;

    /* renamed from: b  reason: collision with root package name */
    private final FieldType f10757b;

    /* renamed from: c  reason: collision with root package name */
    private final Class<?> f10758c;

    /* renamed from: d  reason: collision with root package name */
    private final int f10759d;

    /* renamed from: e  reason: collision with root package name */
    private final Field f10760e;

    /* renamed from: f  reason: collision with root package name */
    private final int f10761f;

    /* renamed from: g  reason: collision with root package name */
    private final boolean f10762g;

    /* renamed from: h  reason: collision with root package name */
    private final boolean f10763h;

    /* renamed from: i  reason: collision with root package name */
    private final l2 f10764i;

    /* renamed from: j  reason: collision with root package name */
    private final Field f10765j;

    /* renamed from: k  reason: collision with root package name */
    private final Class<?> f10766k;

    /* renamed from: l  reason: collision with root package name */
    private final Object f10767l;

    /* renamed from: m  reason: collision with root package name */
    private final h1.e f10768m;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f10769a;

        /* JADX WARNING: Can't wrap try/catch for region: R(8:0|1|2|3|4|5|6|(3:7|8|10)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        static {
            /*
                androidx.datastore.preferences.protobuf.FieldType[] r0 = androidx.datastore.preferences.protobuf.FieldType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f10769a = r0
                androidx.datastore.preferences.protobuf.FieldType r1 = androidx.datastore.preferences.protobuf.FieldType.MESSAGE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f10769a     // Catch:{ NoSuchFieldError -> 0x001d }
                androidx.datastore.preferences.protobuf.FieldType r1 = androidx.datastore.preferences.protobuf.FieldType.GROUP     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f10769a     // Catch:{ NoSuchFieldError -> 0x0028 }
                androidx.datastore.preferences.protobuf.FieldType r1 = androidx.datastore.preferences.protobuf.FieldType.MESSAGE_LIST     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f10769a     // Catch:{ NoSuchFieldError -> 0x0033 }
                androidx.datastore.preferences.protobuf.FieldType r1 = androidx.datastore.preferences.protobuf.FieldType.GROUP_LIST     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.s0.a.<clinit>():void");
        }
    }

    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private Field f10770a;

        /* renamed from: b  reason: collision with root package name */
        private FieldType f10771b;

        /* renamed from: c  reason: collision with root package name */
        private int f10772c;

        /* renamed from: d  reason: collision with root package name */
        private Field f10773d;

        /* renamed from: e  reason: collision with root package name */
        private int f10774e;

        /* renamed from: f  reason: collision with root package name */
        private boolean f10775f;

        /* renamed from: g  reason: collision with root package name */
        private boolean f10776g;

        /* renamed from: h  reason: collision with root package name */
        private l2 f10777h;

        /* renamed from: i  reason: collision with root package name */
        private Class<?> f10778i;

        /* renamed from: j  reason: collision with root package name */
        private Object f10779j;

        /* renamed from: k  reason: collision with root package name */
        private h1.e f10780k;

        /* renamed from: l  reason: collision with root package name */
        private Field f10781l;

        private b() {
        }

        /* synthetic */ b(a aVar) {
            this();
        }

        public s0 a() {
            l2 l2Var = this.f10777h;
            if (l2Var != null) {
                return s0.j(this.f10772c, this.f10771b, l2Var, this.f10778i, this.f10776g, this.f10780k);
            }
            Object obj = this.f10779j;
            if (obj != null) {
                return s0.h(this.f10770a, this.f10772c, obj, this.f10780k);
            }
            Field field = this.f10773d;
            if (field != null) {
                boolean z10 = this.f10775f;
                Field field2 = this.f10770a;
                int i10 = this.f10772c;
                FieldType fieldType = this.f10771b;
                int i11 = this.f10774e;
                boolean z11 = this.f10776g;
                h1.e eVar = this.f10780k;
                return z10 ? s0.p(field2, i10, fieldType, field, i11, z11, eVar) : s0.m(field2, i10, fieldType, field, i11, z11, eVar);
            }
            h1.e eVar2 = this.f10780k;
            if (eVar2 != null) {
                Field field3 = this.f10781l;
                return field3 == null ? s0.g(this.f10770a, this.f10772c, this.f10771b, eVar2) : s0.l(this.f10770a, this.f10772c, this.f10771b, eVar2, field3);
            }
            Field field4 = this.f10781l;
            return field4 == null ? s0.e(this.f10770a, this.f10772c, this.f10771b, this.f10776g) : s0.k(this.f10770a, this.f10772c, this.f10771b, field4);
        }

        public b b(Field field) {
            this.f10781l = field;
            return this;
        }

        public b c(boolean z10) {
            this.f10776g = z10;
            return this;
        }

        public b d(h1.e eVar) {
            this.f10780k = eVar;
            return this;
        }

        public b e(Field field) {
            if (this.f10777h == null) {
                this.f10770a = field;
                return this;
            }
            throw new IllegalStateException("Cannot set field when building a oneof.");
        }

        public b f(int i10) {
            this.f10772c = i10;
            return this;
        }

        public b g(Object obj) {
            this.f10779j = obj;
            return this;
        }

        public b h(l2 l2Var, Class<?> cls) {
            if (this.f10770a == null && this.f10773d == null) {
                this.f10777h = l2Var;
                this.f10778i = cls;
                return this;
            }
            throw new IllegalStateException("Cannot set oneof when field or presenceField have been provided");
        }

        public b i(Field field, int i10) {
            this.f10773d = (Field) h1.e(field, "presenceField");
            this.f10774e = i10;
            return this;
        }

        public b j(boolean z10) {
            this.f10775f = z10;
            return this;
        }

        public b k(FieldType fieldType) {
            this.f10771b = fieldType;
            return this;
        }
    }

    private s0(Field field, int i10, FieldType fieldType, Class<?> cls, Field field2, int i11, boolean z10, boolean z11, l2 l2Var, Class<?> cls2, Object obj, h1.e eVar, Field field3) {
        this.f10756a = field;
        this.f10757b = fieldType;
        this.f10758c = cls;
        this.f10759d = i10;
        this.f10760e = field2;
        this.f10761f = i11;
        this.f10762g = z10;
        this.f10763h = z11;
        this.f10764i = l2Var;
        this.f10766k = cls2;
        this.f10767l = obj;
        this.f10768m = eVar;
        this.f10765j = field3;
    }

    private static boolean E(int i10) {
        return i10 != 0 && (i10 & (i10 + -1)) == 0;
    }

    public static b G() {
        return new b((a) null);
    }

    private static void a(int i10) {
        if (i10 <= 0) {
            throw new IllegalArgumentException("fieldNumber must be positive: " + i10);
        }
    }

    public static s0 e(Field field, int i10, FieldType fieldType, boolean z10) {
        FieldType fieldType2 = fieldType;
        a(i10);
        Field field2 = field;
        h1.e(field, "field");
        h1.e(fieldType2, "fieldType");
        if (fieldType2 != FieldType.MESSAGE_LIST && fieldType2 != FieldType.GROUP_LIST) {
            return new s0(field, i10, fieldType, (Class<?>) null, (Field) null, 0, false, z10, (l2) null, (Class<?>) null, (Object) null, (h1.e) null, (Field) null);
        }
        throw new IllegalStateException("Shouldn't be called for repeated message fields.");
    }

    public static s0 g(Field field, int i10, FieldType fieldType, h1.e eVar) {
        a(i10);
        h1.e(field, "field");
        return new s0(field, i10, fieldType, (Class<?>) null, (Field) null, 0, false, false, (l2) null, (Class<?>) null, (Object) null, eVar, (Field) null);
    }

    public static s0 h(Field field, int i10, Object obj, h1.e eVar) {
        Object obj2 = obj;
        h1.e(obj2, "mapDefaultEntry");
        a(i10);
        h1.e(field, "field");
        return new s0(field, i10, FieldType.MAP, (Class<?>) null, (Field) null, 0, false, true, (l2) null, (Class<?>) null, obj2, eVar, (Field) null);
    }

    public static s0 j(int i10, FieldType fieldType, l2 l2Var, Class<?> cls, boolean z10, h1.e eVar) {
        FieldType fieldType2 = fieldType;
        a(i10);
        h1.e(fieldType2, "fieldType");
        h1.e(l2Var, "oneof");
        h1.e(cls, "oneofStoredType");
        if (fieldType.isScalar()) {
            return new s0((Field) null, i10, fieldType, (Class<?>) null, (Field) null, 0, false, z10, l2Var, cls, (Object) null, eVar, (Field) null);
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Oneof is only supported for scalar fields. Field ");
        int i11 = i10;
        sb2.append(i10);
        sb2.append(" is of type ");
        sb2.append(fieldType2);
        throw new IllegalArgumentException(sb2.toString());
    }

    public static s0 k(Field field, int i10, FieldType fieldType, Field field2) {
        FieldType fieldType2 = fieldType;
        a(i10);
        Field field3 = field;
        h1.e(field, "field");
        h1.e(fieldType2, "fieldType");
        if (fieldType2 != FieldType.MESSAGE_LIST && fieldType2 != FieldType.GROUP_LIST) {
            return new s0(field, i10, fieldType, (Class<?>) null, (Field) null, 0, false, false, (l2) null, (Class<?>) null, (Object) null, (h1.e) null, field2);
        }
        throw new IllegalStateException("Shouldn't be called for repeated message fields.");
    }

    public static s0 l(Field field, int i10, FieldType fieldType, h1.e eVar, Field field2) {
        a(i10);
        h1.e(field, "field");
        return new s0(field, i10, fieldType, (Class<?>) null, (Field) null, 0, false, false, (l2) null, (Class<?>) null, (Object) null, eVar, field2);
    }

    public static s0 m(Field field, int i10, FieldType fieldType, Field field2, int i11, boolean z10, h1.e eVar) {
        Field field3 = field2;
        a(i10);
        Field field4 = field;
        h1.e(field, "field");
        h1.e(fieldType, "fieldType");
        h1.e(field3, "presenceField");
        if (field3 == null || E(i11)) {
            int i12 = i11;
            return new s0(field, i10, fieldType, (Class<?>) null, field2, i11, false, z10, (l2) null, (Class<?>) null, (Object) null, eVar, (Field) null);
        }
        throw new IllegalArgumentException("presenceMask must have exactly one bit set: " + i11);
    }

    public static s0 p(Field field, int i10, FieldType fieldType, Field field2, int i11, boolean z10, h1.e eVar) {
        Field field3 = field2;
        a(i10);
        Field field4 = field;
        h1.e(field, "field");
        h1.e(fieldType, "fieldType");
        h1.e(field3, "presenceField");
        if (field3 == null || E(i11)) {
            int i12 = i11;
            return new s0(field, i10, fieldType, (Class<?>) null, field2, i11, true, z10, (l2) null, (Class<?>) null, (Object) null, eVar, (Field) null);
        }
        throw new IllegalArgumentException("presenceMask must have exactly one bit set: " + i11);
    }

    public static s0 q(Field field, int i10, FieldType fieldType, Class<?> cls) {
        a(i10);
        h1.e(field, "field");
        FieldType fieldType2 = fieldType;
        h1.e(fieldType2, "fieldType");
        Class<?> cls2 = cls;
        h1.e(cls2, "messageClass");
        return new s0(field, i10, fieldType2, cls2, (Field) null, 0, false, false, (l2) null, (Class<?>) null, (Object) null, (h1.e) null, (Field) null);
    }

    public Field A() {
        return this.f10760e;
    }

    public int B() {
        return this.f10761f;
    }

    public FieldType C() {
        return this.f10757b;
    }

    public boolean D() {
        return this.f10763h;
    }

    public boolean F() {
        return this.f10762g;
    }

    /* renamed from: c */
    public int compareTo(s0 s0Var) {
        return this.f10759d - s0Var.f10759d;
    }

    public Field r() {
        return this.f10765j;
    }

    public h1.e s() {
        return this.f10768m;
    }

    public Field t() {
        return this.f10756a;
    }

    public int u() {
        return this.f10759d;
    }

    public Class<?> v() {
        return this.f10758c;
    }

    public Object w() {
        return this.f10767l;
    }

    public Class<?> x() {
        int i10 = a.f10769a[this.f10757b.ordinal()];
        if (i10 == 1 || i10 == 2) {
            Field field = this.f10756a;
            return field != null ? field.getType() : this.f10766k;
        } else if (i10 == 3 || i10 == 4) {
            return this.f10758c;
        } else {
            return null;
        }
    }

    public l2 y() {
        return this.f10764i;
    }

    public Class<?> z() {
        return this.f10766k;
    }
}
