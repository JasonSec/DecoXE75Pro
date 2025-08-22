package org.apache.commons.codec.language.bm;

import java.util.Collections;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

public class c {

    /* renamed from: b  reason: collision with root package name */
    public static final String f94557b = "any";

    /* renamed from: c  reason: collision with root package name */
    private static final Map<NameType, c> f94558c = new EnumMap(NameType.class);

    /* renamed from: d  reason: collision with root package name */
    public static final C0604c f94559d = new a();

    /* renamed from: e  reason: collision with root package name */
    public static final C0604c f94560e = new b();

    /* renamed from: a  reason: collision with root package name */
    private final Set<String> f94561a;

    static class a extends C0604c {
        a() {
        }

        public boolean a(String str) {
            return false;
        }

        public String c() {
            throw new NoSuchElementException("Can't fetch any language from the empty language set.");
        }

        public boolean d() {
            return true;
        }

        public boolean e() {
            return false;
        }

        public C0604c f(C0604c cVar) {
            return cVar;
        }

        public C0604c g(C0604c cVar) {
            return this;
        }

        public String toString() {
            return "NO_LANGUAGES";
        }
    }

    static class b extends C0604c {
        b() {
        }

        public boolean a(String str) {
            return true;
        }

        public String c() {
            throw new NoSuchElementException("Can't fetch any language from the any language set.");
        }

        public boolean d() {
            return false;
        }

        public boolean e() {
            return false;
        }

        public C0604c f(C0604c cVar) {
            return cVar;
        }

        public C0604c g(C0604c cVar) {
            return cVar;
        }

        public String toString() {
            return "ANY_LANGUAGE";
        }
    }

    /* renamed from: org.apache.commons.codec.language.bm.c$c  reason: collision with other inner class name */
    public static abstract class C0604c {
        public static C0604c b(Set<String> set) {
            return set.isEmpty() ? c.f94559d : new d(set, (a) null);
        }

        public abstract boolean a(String str);

        public abstract String c();

        public abstract boolean d();

        public abstract boolean e();

        /* access modifiers changed from: package-private */
        public abstract C0604c f(C0604c cVar);

        public abstract C0604c g(C0604c cVar);
    }

    public static final class d extends C0604c {

        /* renamed from: a  reason: collision with root package name */
        private final Set<String> f94562a;

        private d(Set<String> set) {
            this.f94562a = Collections.unmodifiableSet(set);
        }

        /* synthetic */ d(Set set, a aVar) {
            this(set);
        }

        public boolean a(String str) {
            return this.f94562a.contains(str);
        }

        public String c() {
            return this.f94562a.iterator().next();
        }

        public boolean d() {
            return this.f94562a.isEmpty();
        }

        public boolean e() {
            return this.f94562a.size() == 1;
        }

        public C0604c f(C0604c cVar) {
            if (cVar == c.f94559d) {
                return this;
            }
            if (cVar == c.f94560e) {
                return cVar;
            }
            HashSet hashSet = new HashSet(this.f94562a);
            for (String add : ((d) cVar).f94562a) {
                hashSet.add(add);
            }
            return C0604c.b(hashSet);
        }

        public C0604c g(C0604c cVar) {
            if (cVar == c.f94559d) {
                return cVar;
            }
            if (cVar == c.f94560e) {
                return this;
            }
            d dVar = (d) cVar;
            HashSet hashSet = new HashSet(Math.min(this.f94562a.size(), dVar.f94562a.size()));
            for (String next : this.f94562a) {
                if (dVar.f94562a.contains(next)) {
                    hashSet.add(next);
                }
            }
            return C0604c.b(hashSet);
        }

        public Set<String> h() {
            return this.f94562a;
        }

        public String toString() {
            return "Languages(" + this.f94562a.toString() + ")";
        }
    }

    static {
        for (NameType nameType : NameType.values()) {
            f94558c.put(nameType, a(d(nameType)));
        }
    }

    private c(Set<String> set) {
        this.f94561a = set;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:22:0x004e, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:?, code lost:
        r1.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0053, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0054, code lost:
        r5.addSuppressed(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0057, code lost:
        throw r0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static org.apache.commons.codec.language.bm.c a(java.lang.String r5) {
        /*
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            java.util.Scanner r1 = new java.util.Scanner
            java.io.InputStream r5 = um.g.a(r5)
            java.lang.String r2 = "UTF-8"
            r1.<init>(r5, r2)
            r5 = 0
        L_0x0011:
            r2 = r5
        L_0x0012:
            boolean r3 = r1.hasNextLine()     // Catch:{ all -> 0x004c }
            if (r3 == 0) goto L_0x003f
            java.lang.String r3 = r1.nextLine()     // Catch:{ all -> 0x004c }
            java.lang.String r3 = r3.trim()     // Catch:{ all -> 0x004c }
            if (r2 == 0) goto L_0x002b
            java.lang.String r4 = "*/"
            boolean r3 = r3.endsWith(r4)     // Catch:{ all -> 0x004c }
            if (r3 == 0) goto L_0x0012
            goto L_0x0011
        L_0x002b:
            java.lang.String r4 = "/*"
            boolean r4 = r3.startsWith(r4)     // Catch:{ all -> 0x004c }
            if (r4 == 0) goto L_0x0035
            r2 = 1
            goto L_0x0012
        L_0x0035:
            int r4 = r3.length()     // Catch:{ all -> 0x004c }
            if (r4 <= 0) goto L_0x0012
            r0.add(r3)     // Catch:{ all -> 0x004c }
            goto L_0x0012
        L_0x003f:
            org.apache.commons.codec.language.bm.c r5 = new org.apache.commons.codec.language.bm.c     // Catch:{ all -> 0x004c }
            java.util.Set r0 = java.util.Collections.unmodifiableSet(r0)     // Catch:{ all -> 0x004c }
            r5.<init>(r0)     // Catch:{ all -> 0x004c }
            r1.close()
            return r5
        L_0x004c:
            r5 = move-exception
            throw r5     // Catch:{ all -> 0x004e }
        L_0x004e:
            r0 = move-exception
            r1.close()     // Catch:{ all -> 0x0053 }
            goto L_0x0057
        L_0x0053:
            r1 = move-exception
            r5.addSuppressed(r1)
        L_0x0057:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.codec.language.bm.c.a(java.lang.String):org.apache.commons.codec.language.bm.c");
    }

    public static c b(NameType nameType) {
        return f94558c.get(nameType);
    }

    private static String d(NameType nameType) {
        return String.format("org/apache/commons/codec/language/bm/%s_languages.txt", new Object[]{nameType.getName()});
    }

    public Set<String> c() {
        return this.f94561a;
    }
}
