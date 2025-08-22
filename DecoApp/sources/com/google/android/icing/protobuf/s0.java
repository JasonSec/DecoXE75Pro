package com.google.android.icing.protobuf;

import com.google.android.icing.protobuf.h1;
import java.lang.reflect.Field;

final class s0 implements Comparable<s0> {

    /* renamed from: a  reason: collision with root package name */
    private final Field f15883a;

    /* renamed from: b  reason: collision with root package name */
    private final FieldType f15884b;

    /* renamed from: c  reason: collision with root package name */
    private final Class<?> f15885c;

    /* renamed from: d  reason: collision with root package name */
    private final int f15886d;

    /* renamed from: e  reason: collision with root package name */
    private final Field f15887e;

    /* renamed from: f  reason: collision with root package name */
    private final int f15888f;

    /* renamed from: g  reason: collision with root package name */
    private final boolean f15889g;

    /* renamed from: h  reason: collision with root package name */
    private final boolean f15890h;

    /* renamed from: i  reason: collision with root package name */
    private final l2 f15891i;

    /* renamed from: j  reason: collision with root package name */
    private final Field f15892j;

    /* renamed from: k  reason: collision with root package name */
    private final Class<?> f15893k;

    /* renamed from: l  reason: collision with root package name */
    private final Object f15894l;

    /* renamed from: m  reason: collision with root package name */
    private final h1.e f15895m;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f15896a;

        /* JADX WARNING: Can't wrap try/catch for region: R(8:0|1|2|3|4|5|6|(3:7|8|10)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        static {
            /*
                com.google.android.icing.protobuf.FieldType[] r0 = com.google.android.icing.protobuf.FieldType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f15896a = r0
                com.google.android.icing.protobuf.FieldType r1 = com.google.android.icing.protobuf.FieldType.MESSAGE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f15896a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.google.android.icing.protobuf.FieldType r1 = com.google.android.icing.protobuf.FieldType.GROUP     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f15896a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.google.android.icing.protobuf.FieldType r1 = com.google.android.icing.protobuf.FieldType.MESSAGE_LIST     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f15896a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.google.android.icing.protobuf.FieldType r1 = com.google.android.icing.protobuf.FieldType.GROUP_LIST     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.icing.protobuf.s0.a.<clinit>():void");
        }
    }

    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private Field f15897a;

        /* renamed from: b  reason: collision with root package name */
        private FieldType f15898b;

        /* renamed from: c  reason: collision with root package name */
        private int f15899c;

        /* renamed from: d  reason: collision with root package name */
        private Field f15900d;

        /* renamed from: e  reason: collision with root package name */
        private int f15901e;

        /* renamed from: f  reason: collision with root package name */
        private boolean f15902f;

        /* renamed from: g  reason: collision with root package name */
        private boolean f15903g;

        /* renamed from: h  reason: collision with root package name */
        private l2 f15904h;

        /* renamed from: i  reason: collision with root package name */
        private Class<?> f15905i;

        /* renamed from: j  reason: collision with root package name */
        private Object f15906j;

        /* renamed from: k  reason: collision with root package name */
        private h1.e f15907k;

        /* renamed from: l  reason: collision with root package name */
        private Field f15908l;

        private b() {
        }

        /* synthetic */ b(a aVar) {
            this();
        }

        public s0 a() {
            l2 l2Var = this.f15904h;
            if (l2Var != null) {
                return s0.j(this.f15899c, this.f15898b, l2Var, this.f15905i, this.f15903g, this.f15907k);
            }
            Object obj = this.f15906j;
            if (obj != null) {
                return s0.h(this.f15897a, this.f15899c, obj, this.f15907k);
            }
            Field field = this.f15900d;
            if (field != null) {
                boolean z10 = this.f15902f;
                Field field2 = this.f15897a;
                int i10 = this.f15899c;
                FieldType fieldType = this.f15898b;
                int i11 = this.f15901e;
                boolean z11 = this.f15903g;
                h1.e eVar = this.f15907k;
                return z10 ? s0.p(field2, i10, fieldType, field, i11, z11, eVar) : s0.m(field2, i10, fieldType, field, i11, z11, eVar);
            }
            h1.e eVar2 = this.f15907k;
            if (eVar2 != null) {
                Field field3 = this.f15908l;
                return field3 == null ? s0.g(this.f15897a, this.f15899c, this.f15898b, eVar2) : s0.l(this.f15897a, this.f15899c, this.f15898b, eVar2, field3);
            }
            Field field4 = this.f15908l;
            return field4 == null ? s0.e(this.f15897a, this.f15899c, this.f15898b, this.f15903g) : s0.k(this.f15897a, this.f15899c, this.f15898b, field4);
        }

        public b b(Field field) {
            this.f15908l = field;
            return this;
        }

        public b c(boolean z10) {
            this.f15903g = z10;
            return this;
        }

        public b d(h1.e eVar) {
            this.f15907k = eVar;
            return this;
        }

        public b e(Field field) {
            if (this.f15904h == null) {
                this.f15897a = field;
                return this;
            }
            throw new IllegalStateException("Cannot set field when building a oneof.");
        }

        public b f(int i10) {
            this.f15899c = i10;
            return this;
        }

        public b g(Object obj) {
            this.f15906j = obj;
            return this;
        }

        public b h(l2 l2Var, Class<?> cls) {
            if (this.f15897a == null && this.f15900d == null) {
                this.f15904h = l2Var;
                this.f15905i = cls;
                return this;
            }
            throw new IllegalStateException("Cannot set oneof when field or presenceField have been provided");
        }

        public b i(Field field, int i10) {
            this.f15900d = (Field) h1.e(field, "presenceField");
            this.f15901e = i10;
            return this;
        }

        public b j(boolean z10) {
            this.f15902f = z10;
            return this;
        }

        public b k(FieldType fieldType) {
            this.f15898b = fieldType;
            return this;
        }
    }

    private s0(Field field, int i10, FieldType fieldType, Class<?> cls, Field field2, int i11, boolean z10, boolean z11, l2 l2Var, Class<?> cls2, Object obj, h1.e eVar, Field field3) {
        this.f15883a = field;
        this.f15884b = fieldType;
        this.f15885c = cls;
        this.f15886d = i10;
        this.f15887e = field2;
        this.f15888f = i11;
        this.f15889g = z10;
        this.f15890h = z11;
        this.f15891i = l2Var;
        this.f15893k = cls2;
        this.f15894l = obj;
        this.f15895m = eVar;
        this.f15892j = field3;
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
        return this.f15887e;
    }

    public int B() {
        return this.f15888f;
    }

    public FieldType C() {
        return this.f15884b;
    }

    public boolean D() {
        return this.f15890h;
    }

    public boolean F() {
        return this.f15889g;
    }

    /* renamed from: c */
    public int compareTo(s0 s0Var) {
        return this.f15886d - s0Var.f15886d;
    }

    public Field r() {
        return this.f15892j;
    }

    public h1.e s() {
        return this.f15895m;
    }

    public Field t() {
        return this.f15883a;
    }

    public int u() {
        return this.f15886d;
    }

    public Class<?> v() {
        return this.f15885c;
    }

    public Object w() {
        return this.f15894l;
    }

    public Class<?> x() {
        int i10 = a.f15896a[this.f15884b.ordinal()];
        if (i10 == 1 || i10 == 2) {
            Field field = this.f15883a;
            return field != null ? field.getType() : this.f15893k;
        } else if (i10 == 3 || i10 == 4) {
            return this.f15885c;
        } else {
            return null;
        }
    }

    public l2 y() {
        return this.f15891i;
    }

    public Class<?> z() {
        return this.f15893k;
    }
}
