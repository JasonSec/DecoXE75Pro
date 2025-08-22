package kotlin.jvm.internal;

import androidx.constraintlayout.core.motion.utils.v;
import gm.b;
import gm.c;
import gm.e;
import gm.f;
import gm.g;
import gm.h;
import gm.i;
import gm.j;
import gm.l;
import gm.m;
import gm.n;
import gm.o;
import gm.p;
import gm.q;
import gm.r;
import gm.t;
import gm.u;
import gm.v;
import gm.w;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.SinceKotlin;
import kotlin.j0;
import kotlin.jvm.KotlinReflectionNotSupportedError;
import kotlin.k;
import kotlin.reflect.KVisibility;
import kotlin.reflect.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b!\u0018\u0000 W2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u0010B\u0013\u0012\n\u0010\u0014\u001a\u0006\u0012\u0002\b\u00030\u000f¢\u0006\u0004\bU\u0010VJ\b\u0010\u0005\u001a\u00020\u0004H\u0002J\u0012\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0017J\u0013\u0010\n\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0002H\u0002J\b\u0010\f\u001a\u00020\u000bH\u0016J\b\u0010\u000e\u001a\u00020\rH\u0016R\u001e\u0010\u0014\u001a\u0006\u0012\u0002\b\u00030\u000f8\u0016X\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0017\u001a\u0004\u0018\u00010\r8VX\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0019\u001a\u0004\u0018\u00010\r8VX\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0016R\u001e\u0010\u001d\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001b0\u001a8VX\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u001cR \u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u001e0\u001a8VX\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u001cR\u001e\u0010\"\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u001a8VX\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\u001cR\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020$0#8VX\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&R\u0016\u0010*\u001a\u0004\u0018\u00010\u00028VX\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)R \u0010/\u001a\b\u0012\u0004\u0012\u00020+0#8VX\u0004¢\u0006\f\u0012\u0004\b-\u0010.\u001a\u0004\b,\u0010&R \u00103\u001a\b\u0012\u0004\u0012\u0002000#8VX\u0004¢\u0006\f\u0012\u0004\b2\u0010.\u001a\u0004\b1\u0010&R(\u00106\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u00010#8VX\u0004¢\u0006\f\u0012\u0004\b5\u0010.\u001a\u0004\b4\u0010&R\u001c\u0010;\u001a\u0004\u0018\u0001078VX\u0004¢\u0006\f\u0012\u0004\b:\u0010.\u001a\u0004\b8\u00109R\u001a\u0010<\u001a\u00020\u00078VX\u0004¢\u0006\f\u0012\u0004\b>\u0010.\u001a\u0004\b<\u0010=R\u001a\u0010?\u001a\u00020\u00078VX\u0004¢\u0006\f\u0012\u0004\b@\u0010.\u001a\u0004\b?\u0010=R\u001a\u0010A\u001a\u00020\u00078VX\u0004¢\u0006\f\u0012\u0004\bB\u0010.\u001a\u0004\bA\u0010=R\u001a\u0010E\u001a\u00020\u00078VX\u0004¢\u0006\f\u0012\u0004\bD\u0010.\u001a\u0004\bC\u0010=R\u001a\u0010H\u001a\u00020\u00078VX\u0004¢\u0006\f\u0012\u0004\bG\u0010.\u001a\u0004\bF\u0010=R\u001a\u0010K\u001a\u00020\u00078VX\u0004¢\u0006\f\u0012\u0004\bJ\u0010.\u001a\u0004\bI\u0010=R\u001a\u0010N\u001a\u00020\u00078VX\u0004¢\u0006\f\u0012\u0004\bM\u0010.\u001a\u0004\bL\u0010=R\u001a\u0010Q\u001a\u00020\u00078VX\u0004¢\u0006\f\u0012\u0004\bP\u0010.\u001a\u0004\bO\u0010=R\u001a\u0010T\u001a\u00020\u00078VX\u0004¢\u0006\f\u0012\u0004\bS\u0010.\u001a\u0004\bR\u0010=¨\u0006X"}, d2 = {"Lkotlin/jvm/internal/s;", "Lkotlin/reflect/d;", "", "Lkotlin/jvm/internal/r;", "", "C", "value", "", "o", "other", "equals", "", "hashCode", "", "toString", "Ljava/lang/Class;", "a", "Ljava/lang/Class;", "p", "()Ljava/lang/Class;", "jClass", "t", "()Ljava/lang/String;", "simpleName", "q", "qualifiedName", "", "Lkotlin/reflect/c;", "()Ljava/util/Collection;", "members", "Lkotlin/reflect/i;", "d", "constructors", "c", "nestedClasses", "", "", "getAnnotations", "()Ljava/util/List;", "annotations", "j", "()Ljava/lang/Object;", "objectInstance", "Lkotlin/reflect/s;", "getTypeParameters", "getTypeParameters$annotations", "()V", "typeParameters", "Lkotlin/reflect/r;", "u", "getSupertypes$annotations", "supertypes", "g", "getSealedSubclasses$annotations", "sealedSubclasses", "Lkotlin/reflect/KVisibility;", "getVisibility", "()Lkotlin/reflect/KVisibility;", "getVisibility$annotations", "visibility", "isFinal", "()Z", "isFinal$annotations", "isOpen", "isOpen$annotations", "isAbstract", "isAbstract$annotations", "m", "isSealed$annotations", "isSealed", "x", "isData$annotations", "isData", "h", "isInner$annotations", "isInner", "l", "isCompanion$annotations", "isCompanion", "r", "isFun$annotations", "isFun", "s", "isValue$annotations", "isValue", "<init>", "(Ljava/lang/Class;)V", "b", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
public final class s implements d<Object>, r {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final a f92564b = new a((u) null);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final Map<Class<? extends k<?>>, Integer> f92565c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private static final HashMap<String, String> f92566d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private static final HashMap<String, String> f92567e;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public static final HashMap<String, String> f92568f;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public static final Map<String, String> f92569g;
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Class<?> f92570a;

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0014\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002J\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002J\u001c\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002R,\u0010\r\u001a\u001a\u0012\u0010\u0012\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u000b0\u0002\u0012\u0004\u0012\u00020\f0\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR0\u0010\u0011\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u000fj\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004`\u00108\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R0\u0010\u0013\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u000fj\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004`\u00108\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012R0\u0010\u0014\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u000fj\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004`\u00108\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0012R \u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u000e¨\u0006\u0018"}, d2 = {"Lkotlin/jvm/internal/s$a;", "", "Ljava/lang/Class;", "jClass", "", "b", "a", "value", "", "c", "", "Lkotlin/k;", "", "FUNCTION_CLASSES", "Ljava/util/Map;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "classFqNames", "Ljava/util/HashMap;", "primitiveFqNames", "primitiveWrapperFqNames", "simpleNames", "<init>", "()V", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @Nullable
        public final String a(@NotNull Class<?> cls) {
            String str;
            f0.p(cls, "jClass");
            String str2 = null;
            if (cls.isAnonymousClass() || cls.isLocalClass()) {
                return null;
            }
            if (cls.isArray()) {
                Class<?> componentType = cls.getComponentType();
                if (componentType.isPrimitive() && (str = (String) s.f92568f.get(componentType.getName())) != null) {
                    str2 = str + "Array";
                }
                return str2 == null ? "kotlin.Array" : str2;
            }
            String str3 = (String) s.f92568f.get(cls.getName());
            return str3 == null ? cls.getCanonicalName() : str3;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:7:0x003d, code lost:
            if (r2 == null) goto L_0x0043;
         */
        @org.jetbrains.annotations.Nullable
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.String b(@org.jetbrains.annotations.NotNull java.lang.Class<?> r8) {
            /*
                r7 = this;
                java.lang.String r0 = "jClass"
                kotlin.jvm.internal.f0.p(r8, r0)
                boolean r0 = r8.isAnonymousClass()
                r1 = 0
                if (r0 == 0) goto L_0x000e
                goto L_0x00b3
            L_0x000e:
                boolean r0 = r8.isLocalClass()
                if (r0 == 0) goto L_0x0069
                java.lang.String r0 = r8.getSimpleName()
                java.lang.reflect.Method r2 = r8.getEnclosingMethod()
                r3 = 2
                r4 = 36
                java.lang.String r5 = "name"
                if (r2 == 0) goto L_0x0043
                kotlin.jvm.internal.f0.o(r0, r5)
                java.lang.StringBuilder r6 = new java.lang.StringBuilder
                r6.<init>()
                java.lang.String r2 = r2.getName()
                r6.append(r2)
                r6.append(r4)
                java.lang.String r2 = r6.toString()
                java.lang.String r2 = kotlin.text.StringsKt__StringsKt.p5(r0, r2, r1, r3, r1)
                if (r2 != 0) goto L_0x0040
                goto L_0x0043
            L_0x0040:
                r1 = r2
                goto L_0x00b3
            L_0x0043:
                java.lang.reflect.Constructor r8 = r8.getEnclosingConstructor()
                kotlin.jvm.internal.f0.o(r0, r5)
                if (r8 == 0) goto L_0x0064
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                r2.<init>()
                java.lang.String r8 = r8.getName()
                r2.append(r8)
                r2.append(r4)
                java.lang.String r8 = r2.toString()
                java.lang.String r1 = kotlin.text.StringsKt__StringsKt.p5(r0, r8, r1, r3, r1)
                goto L_0x00b3
            L_0x0064:
                java.lang.String r1 = kotlin.text.StringsKt__StringsKt.o5(r0, r4, r1, r3, r1)
                goto L_0x00b3
            L_0x0069:
                boolean r0 = r8.isArray()
                if (r0 == 0) goto L_0x009e
                java.lang.Class r8 = r8.getComponentType()
                boolean r0 = r8.isPrimitive()
                java.lang.String r2 = "Array"
                if (r0 == 0) goto L_0x009b
                java.util.Map r0 = kotlin.jvm.internal.s.f92569g
                java.lang.String r8 = r8.getName()
                java.lang.Object r8 = r0.get(r8)
                java.lang.String r8 = (java.lang.String) r8
                if (r8 == 0) goto L_0x009b
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                r0.append(r8)
                r0.append(r2)
                java.lang.String r8 = r0.toString()
                r1 = r8
            L_0x009b:
                if (r1 != 0) goto L_0x00b3
                goto L_0x0040
            L_0x009e:
                java.util.Map r0 = kotlin.jvm.internal.s.f92569g
                java.lang.String r1 = r8.getName()
                java.lang.Object r0 = r0.get(r1)
                r1 = r0
                java.lang.String r1 = (java.lang.String) r1
                if (r1 != 0) goto L_0x00b3
                java.lang.String r1 = r8.getSimpleName()
            L_0x00b3:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.s.a.b(java.lang.Class):java.lang.String");
        }

        public final boolean c(@Nullable Object obj, @NotNull Class<?> cls) {
            f0.p(cls, "jClass");
            Map z10 = s.f92565c;
            f0.n(z10, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.get, V of kotlin.collections.MapsKt__MapsKt.get>");
            Integer num = (Integer) z10.get(cls);
            if (num != null) {
                return t0.B(obj, num.intValue());
            }
            if (cls.isPrimitive()) {
                cls = fm.a.g(fm.a.i(cls));
            }
            return cls.isInstance(obj);
        }
    }

    static {
        int i10 = 0;
        Iterable M = CollectionsKt__CollectionsKt.M(gm.a.class, l.class, p.class, q.class, r.class, gm.s.class, t.class, u.class, v.class, w.class, b.class, c.class, gm.d.class, e.class, f.class, g.class, h.class, i.class, j.class, gm.k.class, m.class, n.class, o.class);
        ArrayList arrayList = new ArrayList(v.Z(M, 10));
        for (Object next : M) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt__CollectionsKt.X();
            }
            arrayList.add(j0.a((Class) next, Integer.valueOf(i10)));
            i10 = i11;
        }
        f92565c = u0.B0(arrayList);
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put(v.b.f6154f, "kotlin.Boolean");
        hashMap.put("char", "kotlin.Char");
        hashMap.put("byte", "kotlin.Byte");
        hashMap.put("short", "kotlin.Short");
        hashMap.put("int", "kotlin.Int");
        hashMap.put(v.b.f6151c, "kotlin.Float");
        hashMap.put("long", "kotlin.Long");
        hashMap.put("double", "kotlin.Double");
        f92566d = hashMap;
        HashMap<String, String> hashMap2 = new HashMap<>();
        hashMap2.put("java.lang.Boolean", "kotlin.Boolean");
        hashMap2.put("java.lang.Character", "kotlin.Char");
        hashMap2.put("java.lang.Byte", "kotlin.Byte");
        hashMap2.put("java.lang.Short", "kotlin.Short");
        hashMap2.put("java.lang.Integer", "kotlin.Int");
        hashMap2.put("java.lang.Float", "kotlin.Float");
        hashMap2.put("java.lang.Long", "kotlin.Long");
        hashMap2.put("java.lang.Double", "kotlin.Double");
        f92567e = hashMap2;
        HashMap<String, String> hashMap3 = new HashMap<>();
        hashMap3.put("java.lang.Object", "kotlin.Any");
        hashMap3.put("java.lang.String", "kotlin.String");
        hashMap3.put("java.lang.CharSequence", "kotlin.CharSequence");
        hashMap3.put("java.lang.Throwable", "kotlin.Throwable");
        hashMap3.put("java.lang.Cloneable", "kotlin.Cloneable");
        hashMap3.put("java.lang.Number", "kotlin.Number");
        hashMap3.put("java.lang.Comparable", "kotlin.Comparable");
        hashMap3.put("java.lang.Enum", "kotlin.Enum");
        hashMap3.put("java.lang.annotation.Annotation", "kotlin.Annotation");
        hashMap3.put("java.lang.Iterable", "kotlin.collections.Iterable");
        hashMap3.put("java.util.Iterator", "kotlin.collections.Iterator");
        hashMap3.put("java.util.Collection", "kotlin.collections.Collection");
        hashMap3.put("java.util.List", "kotlin.collections.List");
        hashMap3.put("java.util.Set", "kotlin.collections.Set");
        hashMap3.put("java.util.ListIterator", "kotlin.collections.ListIterator");
        hashMap3.put("java.util.Map", "kotlin.collections.Map");
        hashMap3.put("java.util.Map$Entry", "kotlin.collections.Map.Entry");
        hashMap3.put("kotlin.jvm.internal.StringCompanionObject", "kotlin.String.Companion");
        hashMap3.put("kotlin.jvm.internal.EnumCompanionObject", "kotlin.Enum.Companion");
        hashMap3.putAll(hashMap);
        hashMap3.putAll(hashMap2);
        Collection<String> values = hashMap.values();
        f0.o(values, "primitiveFqNames.values");
        for (String str : values) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("kotlin.jvm.internal.");
            f0.o(str, "kotlinName");
            sb2.append(StringsKt__StringsKt.s5(str, '.', (String) null, 2, (Object) null));
            sb2.append("CompanionObject");
            String sb3 = sb2.toString();
            Pair a10 = j0.a(sb3, str + ".Companion");
            hashMap3.put(a10.getFirst(), a10.getSecond());
        }
        for (Map.Entry next2 : f92565c.entrySet()) {
            int intValue = ((Number) next2.getValue()).intValue();
            String name = ((Class) next2.getKey()).getName();
            hashMap3.put(name, "kotlin.Function" + intValue);
        }
        f92568f = hashMap3;
        LinkedHashMap linkedHashMap = new LinkedHashMap(t0.j(hashMap3.size()));
        for (Map.Entry entry : hashMap3.entrySet()) {
            linkedHashMap.put(entry.getKey(), StringsKt__StringsKt.s5((String) entry.getValue(), '.', (String) null, 2, (Object) null));
        }
        f92569g = linkedHashMap;
    }

    public s(@NotNull Class<?> cls) {
        f0.p(cls, "jClass");
        this.f92570a = cls;
    }

    private final Void C() {
        throw new KotlinReflectionNotSupportedError();
    }

    @SinceKotlin(version = "1.3")
    public static /* synthetic */ void D() {
    }

    @SinceKotlin(version = "1.1")
    public static /* synthetic */ void E() {
    }

    @SinceKotlin(version = "1.1")
    public static /* synthetic */ void F() {
    }

    @SinceKotlin(version = "1.1")
    public static /* synthetic */ void G() {
    }

    @SinceKotlin(version = "1.1")
    public static /* synthetic */ void H() {
    }

    @SinceKotlin(version = "1.1")
    public static /* synthetic */ void I() {
    }

    @SinceKotlin(version = "1.1")
    public static /* synthetic */ void J() {
    }

    @SinceKotlin(version = "1.1")
    public static /* synthetic */ void K() {
    }

    @SinceKotlin(version = "1.4")
    public static /* synthetic */ void L() {
    }

    @SinceKotlin(version = "1.1")
    public static /* synthetic */ void M() {
    }

    @SinceKotlin(version = "1.1")
    public static /* synthetic */ void N() {
    }

    @SinceKotlin(version = "1.1")
    public static /* synthetic */ void O() {
    }

    @SinceKotlin(version = "1.5")
    public static /* synthetic */ void P() {
    }

    @NotNull
    public Collection<kotlin.reflect.c<?>> a() {
        C();
        throw new KotlinNothingValueException();
    }

    @NotNull
    public Collection<d<?>> c() {
        C();
        throw new KotlinNothingValueException();
    }

    @NotNull
    public Collection<kotlin.reflect.i<Object>> d() {
        C();
        throw new KotlinNothingValueException();
    }

    public boolean equals(@Nullable Object obj) {
        return (obj instanceof s) && f0.g(fm.a.g(this), fm.a.g((d) obj));
    }

    @NotNull
    public List<d<? extends Object>> g() {
        C();
        throw new KotlinNothingValueException();
    }

    @NotNull
    public List<Annotation> getAnnotations() {
        C();
        throw new KotlinNothingValueException();
    }

    @NotNull
    public List<kotlin.reflect.s> getTypeParameters() {
        C();
        throw new KotlinNothingValueException();
    }

    @Nullable
    public KVisibility getVisibility() {
        C();
        throw new KotlinNothingValueException();
    }

    public boolean h() {
        C();
        throw new KotlinNothingValueException();
    }

    public int hashCode() {
        return fm.a.g(this).hashCode();
    }

    public boolean isAbstract() {
        C();
        throw new KotlinNothingValueException();
    }

    public boolean isFinal() {
        C();
        throw new KotlinNothingValueException();
    }

    public boolean isOpen() {
        C();
        throw new KotlinNothingValueException();
    }

    @Nullable
    public Object j() {
        C();
        throw new KotlinNothingValueException();
    }

    public boolean l() {
        C();
        throw new KotlinNothingValueException();
    }

    public boolean m() {
        C();
        throw new KotlinNothingValueException();
    }

    @SinceKotlin(version = "1.1")
    public boolean o(@Nullable Object obj) {
        return f92564b.c(obj, p());
    }

    @NotNull
    public Class<?> p() {
        return this.f92570a;
    }

    @Nullable
    public String q() {
        return f92564b.a(p());
    }

    public boolean r() {
        C();
        throw new KotlinNothingValueException();
    }

    public boolean s() {
        C();
        throw new KotlinNothingValueException();
    }

    @Nullable
    public String t() {
        return f92564b.b(p());
    }

    @NotNull
    public String toString() {
        return p().toString() + " (Kotlin reflection is not available)";
    }

    @NotNull
    public List<kotlin.reflect.r> u() {
        C();
        throw new KotlinNothingValueException();
    }

    public boolean x() {
        C();
        throw new KotlinNothingValueException();
    }
}
