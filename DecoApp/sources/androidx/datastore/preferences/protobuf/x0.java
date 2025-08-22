package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.WireFormat;
import androidx.datastore.preferences.protobuf.h1;
import androidx.datastore.preferences.protobuf.j1;
import androidx.datastore.preferences.protobuf.x0.c;
import androidx.datastore.preferences.protobuf.y1;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

final class x0<T extends c<T>> {

    /* renamed from: d  reason: collision with root package name */
    private static final int f10872d = 16;

    /* renamed from: e  reason: collision with root package name */
    private static final x0 f10873e = new x0(true);
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final z2<T, Object> f10874a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f10875b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public boolean f10876c;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f10877a;

        /* renamed from: b  reason: collision with root package name */
        static final /* synthetic */ int[] f10878b;

        /* JADX WARNING: Can't wrap try/catch for region: R(55:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|(2:13|14)|15|(2:17|18)|19|21|22|23|(2:25|26)|27|(2:29|30)|31|33|34|35|36|37|38|39|40|41|42|43|44|45|46|47|48|49|50|(2:51|52)|53|55|56|57|58|59|60|61|62|63|64|65|66|67|68|69|70|(3:71|72|74)) */
        /* JADX WARNING: Can't wrap try/catch for region: R(56:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|(2:13|14)|15|17|18|19|21|22|23|(2:25|26)|27|(2:29|30)|31|33|34|35|36|37|38|39|40|41|42|43|44|45|46|47|48|49|50|(2:51|52)|53|55|56|57|58|59|60|61|62|63|64|65|66|67|68|69|70|(3:71|72|74)) */
        /* JADX WARNING: Can't wrap try/catch for region: R(58:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|(2:13|14)|15|17|18|19|21|22|23|(2:25|26)|27|(2:29|30)|31|33|34|35|36|37|38|39|40|41|42|43|44|45|46|47|48|49|50|(2:51|52)|53|55|56|57|58|59|60|61|62|63|64|65|66|67|68|69|70|71|72|74) */
        /* JADX WARNING: Can't wrap try/catch for region: R(59:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|13|14|15|17|18|19|21|22|23|(2:25|26)|27|(2:29|30)|31|33|34|35|36|37|38|39|40|41|42|43|44|45|46|47|48|49|50|(2:51|52)|53|55|56|57|58|59|60|61|62|63|64|65|66|67|68|69|70|71|72|74) */
        /* JADX WARNING: Can't wrap try/catch for region: R(60:0|(2:1|2)|3|(2:5|6)|7|9|10|11|13|14|15|17|18|19|21|22|23|(2:25|26)|27|(2:29|30)|31|33|34|35|36|37|38|39|40|41|42|43|44|45|46|47|48|49|50|(2:51|52)|53|55|56|57|58|59|60|61|62|63|64|65|66|67|68|69|70|71|72|74) */
        /* JADX WARNING: Can't wrap try/catch for region: R(62:0|(2:1|2)|3|5|6|7|9|10|11|13|14|15|17|18|19|21|22|23|(2:25|26)|27|29|30|31|33|34|35|36|37|38|39|40|41|42|43|44|45|46|47|48|49|50|(2:51|52)|53|55|56|57|58|59|60|61|62|63|64|65|66|67|68|69|70|71|72|74) */
        /* JADX WARNING: Can't wrap try/catch for region: R(65:0|1|2|3|5|6|7|9|10|11|13|14|15|17|18|19|21|22|23|25|26|27|29|30|31|33|34|35|36|37|38|39|40|41|42|43|44|45|46|47|48|49|50|51|52|53|55|56|57|58|59|60|61|62|63|64|65|66|67|68|69|70|71|72|74) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:35:0x006c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:37:0x0078 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:39:0x0084 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:41:0x0090 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:43:0x009c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:45:0x00a8 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:47:0x00b4 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:49:0x00c0 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:51:0x00cc */
        /* JADX WARNING: Missing exception handler attribute for start block: B:57:0x00e9 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:59:0x00f3 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:61:0x00fd */
        /* JADX WARNING: Missing exception handler attribute for start block: B:63:0x0107 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:65:0x0111 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:67:0x011b */
        /* JADX WARNING: Missing exception handler attribute for start block: B:69:0x0125 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:71:0x012f */
        static {
            /*
                androidx.datastore.preferences.protobuf.WireFormat$FieldType[] r0 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f10878b = r0
                r1 = 1
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r2 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.DOUBLE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                r0 = 2
                int[] r2 = f10878b     // Catch:{ NoSuchFieldError -> 0x001d }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r3 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.FLOAT     // Catch:{ NoSuchFieldError -> 0x001d }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2[r3] = r0     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                r2 = 3
                int[] r3 = f10878b     // Catch:{ NoSuchFieldError -> 0x0028 }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r4 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.INT64     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r3[r4] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                r3 = 4
                int[] r4 = f10878b     // Catch:{ NoSuchFieldError -> 0x0033 }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r5 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.UINT64     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r4[r5] = r3     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                r4 = 5
                int[] r5 = f10878b     // Catch:{ NoSuchFieldError -> 0x003e }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r6 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.INT32     // Catch:{ NoSuchFieldError -> 0x003e }
                int r6 = r6.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r5[r6] = r4     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                r5 = 6
                int[] r6 = f10878b     // Catch:{ NoSuchFieldError -> 0x0049 }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r7 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.FIXED64     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r7 = r7.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r6[r7] = r5     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                r6 = 7
                int[] r7 = f10878b     // Catch:{ NoSuchFieldError -> 0x0054 }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r8 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.FIXED32     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r8 = r8.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r7[r8] = r6     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                r7 = 8
                int[] r8 = f10878b     // Catch:{ NoSuchFieldError -> 0x0060 }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r9 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.BOOL     // Catch:{ NoSuchFieldError -> 0x0060 }
                int r9 = r9.ordinal()     // Catch:{ NoSuchFieldError -> 0x0060 }
                r8[r9] = r7     // Catch:{ NoSuchFieldError -> 0x0060 }
            L_0x0060:
                r8 = 9
                int[] r9 = f10878b     // Catch:{ NoSuchFieldError -> 0x006c }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r10 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.GROUP     // Catch:{ NoSuchFieldError -> 0x006c }
                int r10 = r10.ordinal()     // Catch:{ NoSuchFieldError -> 0x006c }
                r9[r10] = r8     // Catch:{ NoSuchFieldError -> 0x006c }
            L_0x006c:
                int[] r9 = f10878b     // Catch:{ NoSuchFieldError -> 0x0078 }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r10 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.MESSAGE     // Catch:{ NoSuchFieldError -> 0x0078 }
                int r10 = r10.ordinal()     // Catch:{ NoSuchFieldError -> 0x0078 }
                r11 = 10
                r9[r10] = r11     // Catch:{ NoSuchFieldError -> 0x0078 }
            L_0x0078:
                int[] r9 = f10878b     // Catch:{ NoSuchFieldError -> 0x0084 }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r10 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.STRING     // Catch:{ NoSuchFieldError -> 0x0084 }
                int r10 = r10.ordinal()     // Catch:{ NoSuchFieldError -> 0x0084 }
                r11 = 11
                r9[r10] = r11     // Catch:{ NoSuchFieldError -> 0x0084 }
            L_0x0084:
                int[] r9 = f10878b     // Catch:{ NoSuchFieldError -> 0x0090 }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r10 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.BYTES     // Catch:{ NoSuchFieldError -> 0x0090 }
                int r10 = r10.ordinal()     // Catch:{ NoSuchFieldError -> 0x0090 }
                r11 = 12
                r9[r10] = r11     // Catch:{ NoSuchFieldError -> 0x0090 }
            L_0x0090:
                int[] r9 = f10878b     // Catch:{ NoSuchFieldError -> 0x009c }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r10 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.UINT32     // Catch:{ NoSuchFieldError -> 0x009c }
                int r10 = r10.ordinal()     // Catch:{ NoSuchFieldError -> 0x009c }
                r11 = 13
                r9[r10] = r11     // Catch:{ NoSuchFieldError -> 0x009c }
            L_0x009c:
                int[] r9 = f10878b     // Catch:{ NoSuchFieldError -> 0x00a8 }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r10 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.SFIXED32     // Catch:{ NoSuchFieldError -> 0x00a8 }
                int r10 = r10.ordinal()     // Catch:{ NoSuchFieldError -> 0x00a8 }
                r11 = 14
                r9[r10] = r11     // Catch:{ NoSuchFieldError -> 0x00a8 }
            L_0x00a8:
                int[] r9 = f10878b     // Catch:{ NoSuchFieldError -> 0x00b4 }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r10 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.SFIXED64     // Catch:{ NoSuchFieldError -> 0x00b4 }
                int r10 = r10.ordinal()     // Catch:{ NoSuchFieldError -> 0x00b4 }
                r11 = 15
                r9[r10] = r11     // Catch:{ NoSuchFieldError -> 0x00b4 }
            L_0x00b4:
                int[] r9 = f10878b     // Catch:{ NoSuchFieldError -> 0x00c0 }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r10 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.SINT32     // Catch:{ NoSuchFieldError -> 0x00c0 }
                int r10 = r10.ordinal()     // Catch:{ NoSuchFieldError -> 0x00c0 }
                r11 = 16
                r9[r10] = r11     // Catch:{ NoSuchFieldError -> 0x00c0 }
            L_0x00c0:
                int[] r9 = f10878b     // Catch:{ NoSuchFieldError -> 0x00cc }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r10 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.SINT64     // Catch:{ NoSuchFieldError -> 0x00cc }
                int r10 = r10.ordinal()     // Catch:{ NoSuchFieldError -> 0x00cc }
                r11 = 17
                r9[r10] = r11     // Catch:{ NoSuchFieldError -> 0x00cc }
            L_0x00cc:
                int[] r9 = f10878b     // Catch:{ NoSuchFieldError -> 0x00d8 }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r10 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.ENUM     // Catch:{ NoSuchFieldError -> 0x00d8 }
                int r10 = r10.ordinal()     // Catch:{ NoSuchFieldError -> 0x00d8 }
                r11 = 18
                r9[r10] = r11     // Catch:{ NoSuchFieldError -> 0x00d8 }
            L_0x00d8:
                androidx.datastore.preferences.protobuf.WireFormat$JavaType[] r9 = androidx.datastore.preferences.protobuf.WireFormat.JavaType.values()
                int r9 = r9.length
                int[] r9 = new int[r9]
                f10877a = r9
                androidx.datastore.preferences.protobuf.WireFormat$JavaType r10 = androidx.datastore.preferences.protobuf.WireFormat.JavaType.INT     // Catch:{ NoSuchFieldError -> 0x00e9 }
                int r10 = r10.ordinal()     // Catch:{ NoSuchFieldError -> 0x00e9 }
                r9[r10] = r1     // Catch:{ NoSuchFieldError -> 0x00e9 }
            L_0x00e9:
                int[] r1 = f10877a     // Catch:{ NoSuchFieldError -> 0x00f3 }
                androidx.datastore.preferences.protobuf.WireFormat$JavaType r9 = androidx.datastore.preferences.protobuf.WireFormat.JavaType.LONG     // Catch:{ NoSuchFieldError -> 0x00f3 }
                int r9 = r9.ordinal()     // Catch:{ NoSuchFieldError -> 0x00f3 }
                r1[r9] = r0     // Catch:{ NoSuchFieldError -> 0x00f3 }
            L_0x00f3:
                int[] r0 = f10877a     // Catch:{ NoSuchFieldError -> 0x00fd }
                androidx.datastore.preferences.protobuf.WireFormat$JavaType r1 = androidx.datastore.preferences.protobuf.WireFormat.JavaType.FLOAT     // Catch:{ NoSuchFieldError -> 0x00fd }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00fd }
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00fd }
            L_0x00fd:
                int[] r0 = f10877a     // Catch:{ NoSuchFieldError -> 0x0107 }
                androidx.datastore.preferences.protobuf.WireFormat$JavaType r1 = androidx.datastore.preferences.protobuf.WireFormat.JavaType.DOUBLE     // Catch:{ NoSuchFieldError -> 0x0107 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0107 }
                r0[r1] = r3     // Catch:{ NoSuchFieldError -> 0x0107 }
            L_0x0107:
                int[] r0 = f10877a     // Catch:{ NoSuchFieldError -> 0x0111 }
                androidx.datastore.preferences.protobuf.WireFormat$JavaType r1 = androidx.datastore.preferences.protobuf.WireFormat.JavaType.BOOLEAN     // Catch:{ NoSuchFieldError -> 0x0111 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0111 }
                r0[r1] = r4     // Catch:{ NoSuchFieldError -> 0x0111 }
            L_0x0111:
                int[] r0 = f10877a     // Catch:{ NoSuchFieldError -> 0x011b }
                androidx.datastore.preferences.protobuf.WireFormat$JavaType r1 = androidx.datastore.preferences.protobuf.WireFormat.JavaType.STRING     // Catch:{ NoSuchFieldError -> 0x011b }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x011b }
                r0[r1] = r5     // Catch:{ NoSuchFieldError -> 0x011b }
            L_0x011b:
                int[] r0 = f10877a     // Catch:{ NoSuchFieldError -> 0x0125 }
                androidx.datastore.preferences.protobuf.WireFormat$JavaType r1 = androidx.datastore.preferences.protobuf.WireFormat.JavaType.BYTE_STRING     // Catch:{ NoSuchFieldError -> 0x0125 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0125 }
                r0[r1] = r6     // Catch:{ NoSuchFieldError -> 0x0125 }
            L_0x0125:
                int[] r0 = f10877a     // Catch:{ NoSuchFieldError -> 0x012f }
                androidx.datastore.preferences.protobuf.WireFormat$JavaType r1 = androidx.datastore.preferences.protobuf.WireFormat.JavaType.ENUM     // Catch:{ NoSuchFieldError -> 0x012f }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x012f }
                r0[r1] = r7     // Catch:{ NoSuchFieldError -> 0x012f }
            L_0x012f:
                int[] r0 = f10877a     // Catch:{ NoSuchFieldError -> 0x0139 }
                androidx.datastore.preferences.protobuf.WireFormat$JavaType r1 = androidx.datastore.preferences.protobuf.WireFormat.JavaType.MESSAGE     // Catch:{ NoSuchFieldError -> 0x0139 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0139 }
                r0[r1] = r8     // Catch:{ NoSuchFieldError -> 0x0139 }
            L_0x0139:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.x0.a.<clinit>():void");
        }
    }

    static final class b<T extends c<T>> {

        /* renamed from: a  reason: collision with root package name */
        private z2<T, Object> f10879a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f10880b;

        /* renamed from: c  reason: collision with root package name */
        private boolean f10881c;

        /* renamed from: d  reason: collision with root package name */
        private boolean f10882d;

        private b() {
            this(z2.u(16));
        }

        /* synthetic */ b(a aVar) {
            this();
        }

        private b(z2<T, Object> z2Var) {
            this.f10879a = z2Var;
            this.f10881c = true;
        }

        private void d() {
            if (!this.f10881c) {
                this.f10879a = x0.l(this.f10879a, true);
                this.f10881c = true;
            }
        }

        public static <T extends c<T>> b<T> e(x0<T> x0Var) {
            b<T> bVar = new b<>(x0.l(x0Var.f10874a, true));
            bVar.f10880b = x0Var.f10876c;
            return bVar;
        }

        private void o(Map.Entry<T, Object> entry) {
            Object obj;
            z2<T, Object> z2Var;
            Object g10;
            c cVar = (c) entry.getKey();
            Object value = entry.getValue();
            if (value instanceof j1) {
                value = ((j1) value).p();
            }
            if (cVar.d()) {
                Object g11 = g(cVar);
                if (g11 == null) {
                    g11 = new ArrayList();
                }
                for (Object g12 : (List) value) {
                    ((List) g11).add(x0.n(g12));
                }
                this.f10879a.put(cVar, g11);
                return;
            }
            if (cVar.i() != WireFormat.JavaType.MESSAGE || (g10 = g(cVar)) == null) {
                z2Var = this.f10879a;
                obj = x0.n(value);
            } else if (g10 instanceof y1.a) {
                cVar.n((y1.a) g10, (y1) value);
                return;
            } else {
                obj = cVar.n(((y1) g10).O(), (y1) value).c();
                z2Var = this.f10879a;
            }
            z2Var.put(cVar, obj);
        }

        private static Object p(Object obj) {
            return obj instanceof y1.a ? ((y1.a) obj).c() : obj;
        }

        private static <T extends c<T>> Object q(T t10, Object obj) {
            if (obj == null || t10.i() != WireFormat.JavaType.MESSAGE) {
                return obj;
            }
            if (!t10.d()) {
                return p(obj);
            }
            if (obj instanceof List) {
                List list = (List) obj;
                for (int i10 = 0; i10 < list.size(); i10++) {
                    Object obj2 = list.get(i10);
                    Object p10 = p(obj2);
                    if (p10 != obj2) {
                        if (list == obj) {
                            list = new ArrayList(list);
                        }
                        list.set(i10, p10);
                    }
                }
                return list;
            }
            throw new IllegalStateException("Repeated field should contains a List but actually contains type: " + obj.getClass());
        }

        private static <T extends c<T>> void r(z2<T, Object> z2Var) {
            for (int i10 = 0; i10 < z2Var.n(); i10++) {
                s(z2Var.m(i10));
            }
            for (Map.Entry<T, Object> s10 : z2Var.p()) {
                s(s10);
            }
        }

        private static <T extends c<T>> void s(Map.Entry<T, Object> entry) {
            entry.setValue(q((c) entry.getKey(), entry.getValue()));
        }

        private static void v(WireFormat.FieldType fieldType, Object obj) {
            if (x0.G(fieldType, obj)) {
                return;
            }
            if (fieldType.getJavaType() != WireFormat.JavaType.MESSAGE || !(obj instanceof y1.a)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
        }

        public void a(T t10, Object obj) {
            List list;
            d();
            if (t10.d()) {
                this.f10882d = this.f10882d || (obj instanceof y1.a);
                v(t10.f(), obj);
                Object g10 = g(t10);
                if (g10 == null) {
                    list = new ArrayList();
                    this.f10879a.put(t10, list);
                } else {
                    list = (List) g10;
                }
                list.add(obj);
                return;
            }
            throw new IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
        }

        public x0<T> b() {
            if (this.f10879a.isEmpty()) {
                return x0.s();
            }
            this.f10881c = false;
            z2<T, Object> z2Var = this.f10879a;
            if (this.f10882d) {
                z2Var = x0.l(z2Var, false);
                r(z2Var);
            }
            x0<T> x0Var = new x0<>(z2Var, (a) null);
            boolean unused = x0Var.f10876c = this.f10880b;
            return x0Var;
        }

        public void c(T t10) {
            d();
            this.f10879a.remove(t10);
            if (this.f10879a.isEmpty()) {
                this.f10880b = false;
            }
        }

        public Map<T, Object> f() {
            if (!this.f10880b) {
                return this.f10879a.s() ? this.f10879a : Collections.unmodifiableMap(this.f10879a);
            }
            z2 a10 = x0.l(this.f10879a, false);
            if (this.f10879a.s()) {
                a10.t();
            } else {
                r(a10);
            }
            return a10;
        }

        public Object g(T t10) {
            return q(t10, h(t10));
        }

        /* access modifiers changed from: package-private */
        public Object h(T t10) {
            Object obj = this.f10879a.get(t10);
            return obj instanceof j1 ? ((j1) obj).p() : obj;
        }

        public Object i(T t10, int i10) {
            if (this.f10882d) {
                d();
            }
            return p(j(t10, i10));
        }

        /* access modifiers changed from: package-private */
        public Object j(T t10, int i10) {
            if (t10.d()) {
                Object h10 = h(t10);
                if (h10 != null) {
                    return ((List) h10).get(i10);
                }
                throw new IndexOutOfBoundsException();
            }
            throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
        }

        public int k(T t10) {
            if (t10.d()) {
                Object g10 = g(t10);
                if (g10 == null) {
                    return 0;
                }
                return ((List) g10).size();
            }
            throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
        }

        public boolean l(T t10) {
            if (!t10.d()) {
                return this.f10879a.get(t10) != null;
            }
            throw new IllegalArgumentException("hasField() can only be called on non-repeated fields.");
        }

        public boolean m() {
            for (int i10 = 0; i10 < this.f10879a.n(); i10++) {
                if (!x0.F(this.f10879a.m(i10))) {
                    return false;
                }
            }
            for (Map.Entry<T, Object> f10 : this.f10879a.p()) {
                if (!x0.F(f10)) {
                    return false;
                }
            }
            return true;
        }

        public void n(x0<T> x0Var) {
            d();
            for (int i10 = 0; i10 < x0Var.f10874a.n(); i10++) {
                o(x0Var.f10874a.m(i10));
            }
            for (Map.Entry o10 : x0Var.f10874a.p()) {
                o(o10);
            }
        }

        public void t(T t10, Object obj) {
            d();
            boolean z10 = false;
            if (!t10.d()) {
                v(t10.f(), obj);
            } else if (obj instanceof List) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll((List) obj);
                for (Object next : arrayList) {
                    v(t10.f(), next);
                    this.f10882d = this.f10882d || (next instanceof y1.a);
                }
                obj = arrayList;
            } else {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            if (obj instanceof j1) {
                this.f10880b = true;
            }
            if (this.f10882d || (obj instanceof y1.a)) {
                z10 = true;
            }
            this.f10882d = z10;
            this.f10879a.put(t10, obj);
        }

        public void u(T t10, int i10, Object obj) {
            d();
            if (t10.d()) {
                this.f10882d = this.f10882d || (obj instanceof y1.a);
                Object g10 = g(t10);
                if (g10 != null) {
                    v(t10.f(), obj);
                    ((List) g10).set(i10, obj);
                    return;
                }
                throw new IndexOutOfBoundsException();
            }
            throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
        }
    }

    public interface c<T extends c<T>> extends Comparable<T> {
        h1.d<?> b();

        boolean d();

        WireFormat.FieldType f();

        int getNumber();

        WireFormat.JavaType i();

        boolean isPacked();

        y1.a n(y1.a aVar, y1 y1Var);
    }

    private x0() {
        this.f10874a = z2.u(16);
    }

    private x0(z2<T, Object> z2Var) {
        this.f10874a = z2Var;
        I();
    }

    /* synthetic */ x0(z2 z2Var, a aVar) {
        this(z2Var);
    }

    private x0(boolean z10) {
        this(z2.u(0));
        I();
    }

    static int A(WireFormat.FieldType fieldType, boolean z10) {
        if (z10) {
            return 2;
        }
        return fieldType.getWireType();
    }

    /* access modifiers changed from: private */
    public static <T extends c<T>> boolean F(Map.Entry<T, Object> entry) {
        c cVar = (c) entry.getKey();
        if (cVar.i() == WireFormat.JavaType.MESSAGE) {
            boolean d10 = cVar.d();
            Object value = entry.getValue();
            if (d10) {
                for (y1 isInitialized : (List) value) {
                    if (!isInitialized.isInitialized()) {
                        return false;
                    }
                }
            } else if (value instanceof y1) {
                if (!((y1) value).isInitialized()) {
                    return false;
                }
            } else if (value instanceof j1) {
                return true;
            } else {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
        }
        return true;
    }

    /* access modifiers changed from: private */
    public static boolean G(WireFormat.FieldType fieldType, Object obj) {
        h1.d(obj);
        switch (a.f10877a[fieldType.getJavaType().ordinal()]) {
            case 1:
                return obj instanceof Integer;
            case 2:
                return obj instanceof Long;
            case 3:
                return obj instanceof Float;
            case 4:
                return obj instanceof Double;
            case 5:
                return obj instanceof Boolean;
            case 6:
                return obj instanceof String;
            case 7:
                return (obj instanceof ByteString) || (obj instanceof byte[]);
            case 8:
                return (obj instanceof Integer) || (obj instanceof h1.c);
            case 9:
                return (obj instanceof y1) || (obj instanceof j1);
            default:
                return false;
        }
    }

    private void K(Map.Entry<T, Object> entry) {
        Object obj;
        z2<T, Object> z2Var;
        Object u10;
        c cVar = (c) entry.getKey();
        Object value = entry.getValue();
        if (value instanceof j1) {
            value = ((j1) value).p();
        }
        if (cVar.d()) {
            Object u11 = u(cVar);
            if (u11 == null) {
                u11 = new ArrayList();
            }
            for (Object n10 : (List) value) {
                ((List) u11).add(n(n10));
            }
            this.f10874a.put(cVar, u11);
            return;
        }
        if (cVar.i() != WireFormat.JavaType.MESSAGE || (u10 = u(cVar)) == null) {
            z2Var = this.f10874a;
            obj = n(value);
        } else {
            obj = cVar.n(((y1) u10).O(), (y1) value).c();
            z2Var = this.f10874a;
        }
        z2Var.put(cVar, obj);
    }

    public static <T extends c<T>> b<T> L() {
        return new b<>((a) null);
    }

    public static <T extends c<T>> x0<T> M() {
        return new x0<>();
    }

    public static Object N(w wVar, WireFormat.FieldType fieldType, boolean z10) throws IOException {
        return WireFormat.d(wVar, fieldType, z10 ? WireFormat.Utf8Validation.STRICT : WireFormat.Utf8Validation.LOOSE);
    }

    private void Q(WireFormat.FieldType fieldType, Object obj) {
        if (!G(fieldType, obj)) {
            throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
        }
    }

    static void R(CodedOutputStream codedOutputStream, WireFormat.FieldType fieldType, int i10, Object obj) throws IOException {
        if (fieldType == WireFormat.FieldType.GROUP) {
            codedOutputStream.F1(i10, (y1) obj);
            return;
        }
        codedOutputStream.g2(i10, A(fieldType, false));
        S(codedOutputStream, fieldType, obj);
    }

    static void S(CodedOutputStream codedOutputStream, WireFormat.FieldType fieldType, Object obj) throws IOException {
        switch (a.f10878b[fieldType.ordinal()]) {
            case 1:
                codedOutputStream.A1(((Double) obj).doubleValue());
                return;
            case 2:
                codedOutputStream.E1(((Float) obj).floatValue());
                return;
            case 3:
                codedOutputStream.K1(((Long) obj).longValue());
                return;
            case 4:
                codedOutputStream.i2(((Long) obj).longValue());
                return;
            case 5:
                codedOutputStream.J1(((Integer) obj).intValue());
                return;
            case 6:
                codedOutputStream.D1(((Long) obj).longValue());
                return;
            case 7:
                codedOutputStream.C1(((Integer) obj).intValue());
                return;
            case 8:
                codedOutputStream.t1(((Boolean) obj).booleanValue());
                return;
            case 9:
                codedOutputStream.H1((y1) obj);
                return;
            case 10:
                codedOutputStream.N1((y1) obj);
                return;
            case 11:
                if (!(obj instanceof ByteString)) {
                    codedOutputStream.f2((String) obj);
                    return;
                }
                break;
            case 12:
                if (!(obj instanceof ByteString)) {
                    codedOutputStream.w1((byte[]) obj);
                    return;
                }
                break;
            case 13:
                codedOutputStream.h2(((Integer) obj).intValue());
                return;
            case 14:
                codedOutputStream.b2(((Integer) obj).intValue());
                return;
            case 15:
                codedOutputStream.c2(((Long) obj).longValue());
                return;
            case 16:
                codedOutputStream.d2(((Integer) obj).intValue());
                return;
            case 17:
                codedOutputStream.e2(((Long) obj).longValue());
                return;
            case 18:
                codedOutputStream.B1(obj instanceof h1.c ? ((h1.c) obj).getNumber() : ((Integer) obj).intValue());
                return;
            default:
                return;
        }
        codedOutputStream.z1((ByteString) obj);
    }

    public static void T(c<?> cVar, Object obj, CodedOutputStream codedOutputStream) throws IOException {
        WireFormat.FieldType f10 = cVar.f();
        int number = cVar.getNumber();
        if (cVar.d()) {
            List<Object> list = (List) obj;
            if (cVar.isPacked()) {
                codedOutputStream.g2(number, 2);
                int i10 = 0;
                for (Object p10 : list) {
                    i10 += p(f10, p10);
                }
                codedOutputStream.Z1(i10);
                for (Object S : list) {
                    S(codedOutputStream, f10, S);
                }
                return;
            }
            for (Object R : list) {
                R(codedOutputStream, f10, number, R);
            }
        } else if (obj instanceof j1) {
            R(codedOutputStream, f10, number, ((j1) obj).p());
        } else {
            R(codedOutputStream, f10, number, obj);
        }
    }

    private void V(Map.Entry<T, Object> entry, CodedOutputStream codedOutputStream) throws IOException {
        c cVar = (c) entry.getKey();
        if (cVar.i() != WireFormat.JavaType.MESSAGE || cVar.d() || cVar.isPacked()) {
            T(cVar, entry.getValue(), codedOutputStream);
            return;
        }
        Object value = entry.getValue();
        if (value instanceof j1) {
            value = ((j1) value).p();
        }
        codedOutputStream.P1(((c) entry.getKey()).getNumber(), (y1) value);
    }

    /* access modifiers changed from: private */
    public static <T extends c<T>> z2<T, Object> l(z2<T, Object> z2Var, boolean z10) {
        z2<T, Object> u10 = z2.u(16);
        for (int i10 = 0; i10 < z2Var.n(); i10++) {
            m(u10, z2Var.m(i10), z10);
        }
        for (Map.Entry<T, Object> m10 : z2Var.p()) {
            m(u10, m10, z10);
        }
        return u10;
    }

    private static <T extends c<T>> void m(Map<T, Object> map, Map.Entry<T, Object> entry, boolean z10) {
        c cVar = (c) entry.getKey();
        Object value = entry.getValue();
        if (value instanceof j1) {
            value = ((j1) value).p();
        } else if (z10 && (value instanceof List)) {
            map.put(cVar, new ArrayList((List) value));
            return;
        }
        map.put(cVar, value);
    }

    /* access modifiers changed from: private */
    public static Object n(Object obj) {
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    static int o(WireFormat.FieldType fieldType, int i10, Object obj) {
        int X0 = CodedOutputStream.X0(i10);
        if (fieldType == WireFormat.FieldType.GROUP) {
            X0 *= 2;
        }
        return X0 + p(fieldType, obj);
    }

    static int p(WireFormat.FieldType fieldType, Object obj) {
        switch (a.f10878b[fieldType.ordinal()]) {
            case 1:
                return CodedOutputStream.j0(((Double) obj).doubleValue());
            case 2:
                return CodedOutputStream.r0(((Float) obj).floatValue());
            case 3:
                return CodedOutputStream.z0(((Long) obj).longValue());
            case 4:
                return CodedOutputStream.b1(((Long) obj).longValue());
            case 5:
                return CodedOutputStream.x0(((Integer) obj).intValue());
            case 6:
                return CodedOutputStream.p0(((Long) obj).longValue());
            case 7:
                return CodedOutputStream.n0(((Integer) obj).intValue());
            case 8:
                return CodedOutputStream.b0(((Boolean) obj).booleanValue());
            case 9:
                return CodedOutputStream.u0((y1) obj);
            case 10:
                return obj instanceof j1 ? CodedOutputStream.C0((j1) obj) : CodedOutputStream.H0((y1) obj);
            case 11:
                return obj instanceof ByteString ? CodedOutputStream.h0((ByteString) obj) : CodedOutputStream.W0((String) obj);
            case 12:
                return obj instanceof ByteString ? CodedOutputStream.h0((ByteString) obj) : CodedOutputStream.d0((byte[]) obj);
            case 13:
                return CodedOutputStream.Z0(((Integer) obj).intValue());
            case 14:
                return CodedOutputStream.O0(((Integer) obj).intValue());
            case 15:
                return CodedOutputStream.Q0(((Long) obj).longValue());
            case 16:
                return CodedOutputStream.S0(((Integer) obj).intValue());
            case 17:
                return CodedOutputStream.U0(((Long) obj).longValue());
            case 18:
                return obj instanceof h1.c ? CodedOutputStream.l0(((h1.c) obj).getNumber()) : CodedOutputStream.l0(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    public static int q(c<?> cVar, Object obj) {
        WireFormat.FieldType f10 = cVar.f();
        int number = cVar.getNumber();
        if (!cVar.d()) {
            return o(f10, number, obj);
        }
        int i10 = 0;
        List<Object> list = (List) obj;
        if (cVar.isPacked()) {
            for (Object p10 : list) {
                i10 += p(f10, p10);
            }
            return CodedOutputStream.X0(number) + i10 + CodedOutputStream.L0(i10);
        }
        for (Object o10 : list) {
            i10 += o(f10, number, o10);
        }
        return i10;
    }

    public static <T extends c<T>> x0<T> s() {
        return f10873e;
    }

    private int w(Map.Entry<T, Object> entry) {
        c cVar = (c) entry.getKey();
        Object value = entry.getValue();
        if (cVar.i() != WireFormat.JavaType.MESSAGE || cVar.d() || cVar.isPacked()) {
            return q(cVar, value);
        }
        boolean z10 = value instanceof j1;
        int number = ((c) entry.getKey()).getNumber();
        return z10 ? CodedOutputStream.A0(number, (j1) value) : CodedOutputStream.E0(number, (y1) value);
    }

    public boolean B(T t10) {
        if (!t10.d()) {
            return this.f10874a.get(t10) != null;
        }
        throw new IllegalArgumentException("hasField() can only be called on non-repeated fields.");
    }

    /* access modifiers changed from: package-private */
    public boolean C() {
        return this.f10874a.isEmpty();
    }

    public boolean D() {
        return this.f10875b;
    }

    public boolean E() {
        for (int i10 = 0; i10 < this.f10874a.n(); i10++) {
            if (!F(this.f10874a.m(i10))) {
                return false;
            }
        }
        for (Map.Entry<T, Object> F : this.f10874a.p()) {
            if (!F(F)) {
                return false;
            }
        }
        return true;
    }

    public Iterator<Map.Entry<T, Object>> H() {
        return this.f10876c ? new j1.c(this.f10874a.entrySet().iterator()) : this.f10874a.entrySet().iterator();
    }

    public void I() {
        if (!this.f10875b) {
            this.f10874a.t();
            this.f10875b = true;
        }
    }

    public void J(x0<T> x0Var) {
        for (int i10 = 0; i10 < x0Var.f10874a.n(); i10++) {
            K(x0Var.f10874a.m(i10));
        }
        for (Map.Entry<T, Object> K : x0Var.f10874a.p()) {
            K(K);
        }
    }

    public void O(T t10, Object obj) {
        if (!t10.d()) {
            Q(t10.f(), obj);
        } else if (obj instanceof List) {
            ArrayList<Object> arrayList = new ArrayList<>();
            arrayList.addAll((List) obj);
            for (Object Q : arrayList) {
                Q(t10.f(), Q);
            }
            obj = arrayList;
        } else {
            throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
        }
        if (obj instanceof j1) {
            this.f10876c = true;
        }
        this.f10874a.put(t10, obj);
    }

    public void P(T t10, int i10, Object obj) {
        if (t10.d()) {
            Object u10 = u(t10);
            if (u10 != null) {
                Q(t10.f(), obj);
                ((List) u10).set(i10, obj);
                return;
            }
            throw new IndexOutOfBoundsException();
        }
        throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
    }

    public void U(CodedOutputStream codedOutputStream) throws IOException {
        for (int i10 = 0; i10 < this.f10874a.n(); i10++) {
            V(this.f10874a.m(i10), codedOutputStream);
        }
        for (Map.Entry<T, Object> V : this.f10874a.p()) {
            V(V, codedOutputStream);
        }
    }

    public void W(CodedOutputStream codedOutputStream) throws IOException {
        for (int i10 = 0; i10 < this.f10874a.n(); i10++) {
            Map.Entry<T, Object> m10 = this.f10874a.m(i10);
            T((c) m10.getKey(), m10.getValue(), codedOutputStream);
        }
        for (Map.Entry next : this.f10874a.p()) {
            T((c) next.getKey(), next.getValue(), codedOutputStream);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x0)) {
            return false;
        }
        return this.f10874a.equals(((x0) obj).f10874a);
    }

    public void h(T t10, Object obj) {
        List list;
        if (t10.d()) {
            Q(t10.f(), obj);
            Object u10 = u(t10);
            if (u10 == null) {
                list = new ArrayList();
                this.f10874a.put(t10, list);
            } else {
                list = (List) u10;
            }
            list.add(obj);
            return;
        }
        throw new IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
    }

    public int hashCode() {
        return this.f10874a.hashCode();
    }

    public void i() {
        this.f10874a.clear();
        this.f10876c = false;
    }

    public void j(T t10) {
        this.f10874a.remove(t10);
        if (this.f10874a.isEmpty()) {
            this.f10876c = false;
        }
    }

    /* renamed from: k */
    public x0<T> clone() {
        x0<T> M = M();
        for (int i10 = 0; i10 < this.f10874a.n(); i10++) {
            Map.Entry<T, Object> m10 = this.f10874a.m(i10);
            M.O((c) m10.getKey(), m10.getValue());
        }
        for (Map.Entry next : this.f10874a.p()) {
            M.O((c) next.getKey(), next.getValue());
        }
        M.f10876c = this.f10876c;
        return M;
    }

    /* access modifiers changed from: package-private */
    public Iterator<Map.Entry<T, Object>> r() {
        return this.f10876c ? new j1.c(this.f10874a.k().iterator()) : this.f10874a.k().iterator();
    }

    public Map<T, Object> t() {
        if (!this.f10876c) {
            return this.f10874a.s() ? this.f10874a : Collections.unmodifiableMap(this.f10874a);
        }
        z2<T, Object> l10 = l(this.f10874a, false);
        if (this.f10874a.s()) {
            l10.t();
        }
        return l10;
    }

    public Object u(T t10) {
        Object obj = this.f10874a.get(t10);
        return obj instanceof j1 ? ((j1) obj).p() : obj;
    }

    public int v() {
        int i10 = 0;
        for (int i11 = 0; i11 < this.f10874a.n(); i11++) {
            i10 += w(this.f10874a.m(i11));
        }
        for (Map.Entry<T, Object> w10 : this.f10874a.p()) {
            i10 += w(w10);
        }
        return i10;
    }

    public Object x(T t10, int i10) {
        if (t10.d()) {
            Object u10 = u(t10);
            if (u10 != null) {
                return ((List) u10).get(i10);
            }
            throw new IndexOutOfBoundsException();
        }
        throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
    }

    public int y(T t10) {
        if (t10.d()) {
            Object u10 = u(t10);
            if (u10 == null) {
                return 0;
            }
            return ((List) u10).size();
        }
        throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
    }

    public int z() {
        int i10 = 0;
        for (int i11 = 0; i11 < this.f10874a.n(); i11++) {
            Map.Entry<T, Object> m10 = this.f10874a.m(i11);
            i10 += q((c) m10.getKey(), m10.getValue());
        }
        for (Map.Entry next : this.f10874a.p()) {
            i10 += q((c) next.getKey(), next.getValue());
        }
        return i10;
    }
}
