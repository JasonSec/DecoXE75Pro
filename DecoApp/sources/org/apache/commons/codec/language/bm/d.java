package org.apache.commons.codec.language.bm;

import java.util.Arrays;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;
import org.apache.commons.codec.language.bm.c;
import org.apache.commons.codec.language.bm.f;

public class d {

    /* renamed from: f  reason: collision with root package name */
    private static final Map<NameType, Set<String>> f94563f;

    /* renamed from: g  reason: collision with root package name */
    private static final int f94564g = 20;

    /* renamed from: a  reason: collision with root package name */
    private final b f94565a;

    /* renamed from: b  reason: collision with root package name */
    private final NameType f94566b;

    /* renamed from: c  reason: collision with root package name */
    private final RuleType f94567c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f94568d;

    /* renamed from: e  reason: collision with root package name */
    private final int f94569e;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f94570a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|(3:5|6|8)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        static {
            /*
                org.apache.commons.codec.language.bm.NameType[] r0 = org.apache.commons.codec.language.bm.NameType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f94570a = r0
                org.apache.commons.codec.language.bm.NameType r1 = org.apache.commons.codec.language.bm.NameType.SEPHARDIC     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f94570a     // Catch:{ NoSuchFieldError -> 0x001d }
                org.apache.commons.codec.language.bm.NameType r1 = org.apache.commons.codec.language.bm.NameType.ASHKENAZI     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f94570a     // Catch:{ NoSuchFieldError -> 0x0028 }
                org.apache.commons.codec.language.bm.NameType r1 = org.apache.commons.codec.language.bm.NameType.GENERIC     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.codec.language.bm.d.a.<clinit>():void");
        }
    }

    static final class b {

        /* renamed from: a  reason: collision with root package name */
        private final Set<f.k> f94571a;

        private b(Set<f.k> set) {
            this.f94571a = set;
        }

        /* synthetic */ b(Set set, a aVar) {
            this((Set<f.k>) set);
        }

        private b(f.k kVar) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            this.f94571a = linkedHashSet;
            linkedHashSet.add(kVar);
        }

        public static b c(c.C0604c cVar) {
            return new b(new f.k((CharSequence) "", cVar));
        }

        public void a(CharSequence charSequence) {
            for (f.k c10 : this.f94571a) {
                c10.c(charSequence);
            }
        }

        public void b(f.l lVar, int i10) {
            LinkedHashSet linkedHashSet = new LinkedHashSet(i10);
            loop0:
            for (f.k next : this.f94571a) {
                Iterator<f.k> it2 = lVar.a().iterator();
                while (true) {
                    if (it2.hasNext()) {
                        f.k next2 = it2.next();
                        c.C0604c g10 = next.d().g(next2.d());
                        if (!g10.d()) {
                            f.k kVar = new f.k(next, next2, g10);
                            if (linkedHashSet.size() < i10) {
                                linkedHashSet.add(kVar);
                                if (linkedHashSet.size() >= i10) {
                                    break loop0;
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                }
            }
            this.f94571a.clear();
            this.f94571a.addAll(linkedHashSet);
        }

        public Set<f.k> d() {
            return this.f94571a;
        }

        public String e() {
            StringBuilder sb2 = new StringBuilder();
            for (f.k next : this.f94571a) {
                if (sb2.length() > 0) {
                    sb2.append(com.amazon.identity.auth.device.datastore.a.f17691i);
                }
                sb2.append(next.e());
            }
            return sb2.toString();
        }
    }

    private static final class c {

        /* renamed from: a  reason: collision with root package name */
        private final Map<String, List<f>> f94572a;

        /* renamed from: b  reason: collision with root package name */
        private final CharSequence f94573b;

        /* renamed from: c  reason: collision with root package name */
        private final b f94574c;

        /* renamed from: d  reason: collision with root package name */
        private int f94575d;

        /* renamed from: e  reason: collision with root package name */
        private final int f94576e;

        /* renamed from: f  reason: collision with root package name */
        private boolean f94577f;

        public c(Map<String, List<f>> map, CharSequence charSequence, b bVar, int i10, int i11) {
            Objects.requireNonNull(map, "finalRules");
            this.f94572a = map;
            this.f94574c = bVar;
            this.f94573b = charSequence;
            this.f94575d = i10;
            this.f94576e = i11;
        }

        public int a() {
            return this.f94575d;
        }

        public b b() {
            return this.f94574c;
        }

        public c c() {
            int i10;
            this.f94577f = false;
            Map<String, List<f>> map = this.f94572a;
            CharSequence charSequence = this.f94573b;
            int i11 = this.f94575d;
            List list = map.get(charSequence.subSequence(i11, i11 + 1));
            int i12 = 1;
            if (list != null) {
                Iterator it2 = list.iterator();
                i10 = 1;
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    f fVar = (f) it2.next();
                    int length = fVar.n().length();
                    if (fVar.u(this.f94573b, this.f94575d)) {
                        this.f94574c.b(fVar.o(), this.f94576e);
                        this.f94577f = true;
                        i10 = length;
                        break;
                    }
                    i10 = length;
                }
            } else {
                i10 = 1;
            }
            if (this.f94577f) {
                i12 = i10;
            }
            this.f94575d += i12;
            return this;
        }

        public boolean d() {
            return this.f94577f;
        }
    }

    static {
        EnumMap enumMap = new EnumMap(NameType.class);
        f94563f = enumMap;
        enumMap.put(NameType.ASHKENAZI, Collections.unmodifiableSet(new HashSet(Arrays.asList(new String[]{"bar", "ben", "da", "de", "van", "von"}))));
        enumMap.put(NameType.SEPHARDIC, Collections.unmodifiableSet(new HashSet(Arrays.asList(new String[]{"al", "el", "da", "dal", "de", "del", "dela", "de la", "della", "des", "di", "do", "dos", "du", "van", "von"}))));
        enumMap.put(NameType.GENERIC, Collections.unmodifiableSet(new HashSet(Arrays.asList(new String[]{"da", "dal", "de", "del", "dela", "de la", "della", "des", "di", "do", "dos", "du", "van", "von"}))));
    }

    public d(NameType nameType, RuleType ruleType, boolean z10) {
        this(nameType, ruleType, z10, 20);
    }

    public d(NameType nameType, RuleType ruleType, boolean z10, int i10) {
        RuleType ruleType2 = RuleType.RULES;
        if (ruleType != ruleType2) {
            this.f94566b = nameType;
            this.f94567c = ruleType;
            this.f94568d = z10;
            this.f94565a = b.c(nameType);
            this.f94569e = i10;
            return;
        }
        throw new IllegalArgumentException("ruleType must not be " + ruleType2);
    }

    private b a(b bVar, Map<String, List<f>> map) {
        Objects.requireNonNull(map, "finalRules");
        if (map.isEmpty()) {
            return bVar;
        }
        TreeMap treeMap = new TreeMap(f.k.f94609c);
        for (f.k next : bVar.d()) {
            b c10 = b.c(next.d());
            String charSequence = next.e().toString();
            b bVar2 = c10;
            int i10 = 0;
            while (i10 < charSequence.length()) {
                c c11 = new c(map, charSequence, bVar2, i10, this.f94569e).c();
                boolean d10 = c11.d();
                bVar2 = c11.b();
                if (!d10) {
                    bVar2.a(charSequence.subSequence(i10, i10 + 1));
                }
                i10 = c11.a();
            }
            for (f.k next2 : bVar2.d()) {
                if (treeMap.containsKey(next2)) {
                    next2 = ((f.k) treeMap.remove(next2)).g(next2.d());
                }
                treeMap.put(next2, next2);
            }
        }
        return new b(treeMap.keySet(), (a) null);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:1:0x000d, code lost:
        if (r2.hasNext() != false) goto L_0x000f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000f, code lost:
        r0.append(r2.next());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:4:0x001c, code lost:
        if (r2.hasNext() == false) goto L_0x0022;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x001e, code lost:
        r0.append(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0026, code lost:
        return r0.toString();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String i(java.lang.Iterable<java.lang.String> r2, java.lang.String r3) {
        /*
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.util.Iterator r2 = r2.iterator()
            boolean r1 = r2.hasNext()
            if (r1 == 0) goto L_0x0018
        L_0x000f:
            java.lang.Object r1 = r2.next()
            java.lang.String r1 = (java.lang.String) r1
            r0.append(r1)
        L_0x0018:
            boolean r1 = r2.hasNext()
            if (r1 == 0) goto L_0x0022
            r0.append(r3)
            goto L_0x000f
        L_0x0022:
            java.lang.String r2 = r0.toString()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.codec.language.bm.d.i(java.lang.Iterable, java.lang.String):java.lang.String");
    }

    public String b(String str) {
        return c(str, this.f94565a.b(str));
    }

    /* JADX WARNING: Removed duplicated region for block: B:31:0x015d  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x0162  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x017e A[LOOP:2: B:36:0x0178->B:38:0x017e, LOOP_END] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String c(java.lang.String r14, org.apache.commons.codec.language.bm.c.C0604c r15) {
        /*
            r13 = this;
            org.apache.commons.codec.language.bm.NameType r0 = r13.f94566b
            org.apache.commons.codec.language.bm.RuleType r1 = org.apache.commons.codec.language.bm.RuleType.RULES
            java.util.Map r0 = org.apache.commons.codec.language.bm.f.l(r0, r1, r15)
            org.apache.commons.codec.language.bm.NameType r1 = r13.f94566b
            org.apache.commons.codec.language.bm.RuleType r2 = r13.f94567c
            java.lang.String r3 = "common"
            java.util.Map r1 = org.apache.commons.codec.language.bm.f.k(r1, r2, r3)
            org.apache.commons.codec.language.bm.NameType r2 = r13.f94566b
            org.apache.commons.codec.language.bm.RuleType r3 = r13.f94567c
            java.util.Map r8 = org.apache.commons.codec.language.bm.f.l(r2, r3, r15)
            java.util.Locale r2 = java.util.Locale.ENGLISH
            java.lang.String r14 = r14.toLowerCase(r2)
            r2 = 45
            r3 = 32
            java.lang.String r14 = r14.replace(r2, r3)
            java.lang.String r14 = r14.trim()
            org.apache.commons.codec.language.bm.NameType r2 = r13.f94566b
            org.apache.commons.codec.language.bm.NameType r3 = org.apache.commons.codec.language.bm.NameType.GENERIC
            java.lang.String r4 = " "
            r5 = 0
            r6 = 2
            r7 = 1
            if (r2 != r3) goto L_0x00ed
            int r2 = r14.length()
            java.lang.String r3 = ")"
            java.lang.String r9 = ")-("
            java.lang.String r10 = "("
            if (r2 < r6) goto L_0x0085
            java.lang.String r2 = r14.substring(r5, r6)
            java.lang.String r11 = "d'"
            boolean r2 = r2.equals(r11)
            if (r2 == 0) goto L_0x0085
            java.lang.String r14 = r14.substring(r6)
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            r15.<init>()
            java.lang.String r0 = "d"
            r15.append(r0)
            r15.append(r14)
            java.lang.String r15 = r15.toString()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r10)
            java.lang.String r14 = r13.b(r14)
            r0.append(r14)
            r0.append(r9)
            java.lang.String r14 = r13.b(r15)
            r0.append(r14)
            r0.append(r3)
            java.lang.String r14 = r0.toString()
            return r14
        L_0x0085:
            java.util.Map<org.apache.commons.codec.language.bm.NameType, java.util.Set<java.lang.String>> r2 = f94563f
            org.apache.commons.codec.language.bm.NameType r11 = r13.f94566b
            java.lang.Object r2 = r2.get(r11)
            java.util.Set r2 = (java.util.Set) r2
            java.util.Iterator r2 = r2.iterator()
        L_0x0093:
            boolean r11 = r2.hasNext()
            if (r11 == 0) goto L_0x00ed
            java.lang.Object r11 = r2.next()
            java.lang.String r11 = (java.lang.String) r11
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            r12.append(r11)
            r12.append(r4)
            java.lang.String r12 = r12.toString()
            boolean r12 = r14.startsWith(r12)
            if (r12 == 0) goto L_0x0093
            int r15 = r11.length()
            int r15 = r15 + r7
            java.lang.String r14 = r14.substring(r15)
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            r15.<init>()
            r15.append(r11)
            r15.append(r14)
            java.lang.String r15 = r15.toString()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r10)
            java.lang.String r14 = r13.b(r14)
            r0.append(r14)
            r0.append(r9)
            java.lang.String r14 = r13.b(r15)
            r0.append(r14)
            r0.append(r3)
            java.lang.String r14 = r0.toString()
            return r14
        L_0x00ed:
            java.lang.String r2 = "\\s+"
            java.lang.String[] r14 = r14.split(r2)
            java.util.List r14 = java.util.Arrays.asList(r14)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            int[] r3 = org.apache.commons.codec.language.bm.d.a.f94570a
            org.apache.commons.codec.language.bm.NameType r9 = r13.f94566b
            int r9 = r9.ordinal()
            r3 = r3[r9]
            if (r3 == r7) goto L_0x013b
            if (r3 == r6) goto L_0x012a
            r6 = 3
            if (r3 != r6) goto L_0x0111
            r2.addAll(r14)
            goto L_0x0159
        L_0x0111:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            r15.<init>()
            java.lang.String r0 = "Unreachable case: "
            r15.append(r0)
            org.apache.commons.codec.language.bm.NameType r0 = r13.f94566b
            r15.append(r0)
            java.lang.String r15 = r15.toString()
            r14.<init>(r15)
            throw r14
        L_0x012a:
            r2.addAll(r14)
        L_0x012d:
            java.util.Map<org.apache.commons.codec.language.bm.NameType, java.util.Set<java.lang.String>> r3 = f94563f
            org.apache.commons.codec.language.bm.NameType r6 = r13.f94566b
            java.lang.Object r3 = r3.get(r6)
            java.util.Collection r3 = (java.util.Collection) r3
            r2.removeAll(r3)
            goto L_0x0159
        L_0x013b:
            java.util.Iterator r3 = r14.iterator()
        L_0x013f:
            boolean r6 = r3.hasNext()
            if (r6 == 0) goto L_0x012d
            java.lang.Object r6 = r3.next()
            java.lang.String r6 = (java.lang.String) r6
            java.lang.String r9 = "'"
            java.lang.String[] r6 = r6.split(r9)
            int r9 = r6.length
            int r9 = r9 - r7
            r6 = r6[r9]
            r2.add(r6)
            goto L_0x013f
        L_0x0159:
            boolean r3 = r13.f94568d
            if (r3 == 0) goto L_0x0162
            java.lang.String r14 = i(r2, r4)
            goto L_0x0172
        L_0x0162:
            int r3 = r2.size()
            if (r3 != r7) goto L_0x01a2
            java.util.Iterator r14 = r14.iterator()
            java.lang.Object r14 = r14.next()
            java.lang.String r14 = (java.lang.String) r14
        L_0x0172:
            org.apache.commons.codec.language.bm.d$b r15 = org.apache.commons.codec.language.bm.d.b.c(r15)
            r6 = r5
            r5 = r15
        L_0x0178:
            int r15 = r14.length()
            if (r6 >= r15) goto L_0x0195
            org.apache.commons.codec.language.bm.d$c r15 = new org.apache.commons.codec.language.bm.d$c
            int r7 = r13.f94569e
            r2 = r15
            r3 = r0
            r4 = r14
            r2.<init>(r3, r4, r5, r6, r7)
            org.apache.commons.codec.language.bm.d$c r15 = r15.c()
            int r6 = r15.a()
            org.apache.commons.codec.language.bm.d$b r5 = r15.b()
            goto L_0x0178
        L_0x0195:
            org.apache.commons.codec.language.bm.d$b r14 = r13.a(r5, r1)
            org.apache.commons.codec.language.bm.d$b r14 = r13.a(r14, r8)
            java.lang.String r14 = r14.e()
            return r14
        L_0x01a2:
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r14.<init>()
            java.util.Iterator r15 = r2.iterator()
        L_0x01ab:
            boolean r0 = r15.hasNext()
            if (r0 == 0) goto L_0x01c4
            java.lang.Object r0 = r15.next()
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = "-"
            r14.append(r1)
            java.lang.String r0 = r13.b(r0)
            r14.append(r0)
            goto L_0x01ab
        L_0x01c4:
            java.lang.String r14 = r14.substring(r7)
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.codec.language.bm.d.c(java.lang.String, org.apache.commons.codec.language.bm.c$c):java.lang.String");
    }

    public b d() {
        return this.f94565a;
    }

    public int e() {
        return this.f94569e;
    }

    public NameType f() {
        return this.f94566b;
    }

    public RuleType g() {
        return this.f94567c;
    }

    public boolean h() {
        return this.f94568d;
    }
}
