package org.apache.commons.codec.language.bm;

import java.util.Collections;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import org.apache.commons.codec.language.bm.c;

public class b {

    /* renamed from: c  reason: collision with root package name */
    private static final Map<NameType, b> f94550c = new EnumMap(NameType.class);

    /* renamed from: d  reason: collision with root package name */
    private static final String f94551d = "org/apache/commons/codec/language/bm/%s_lang.txt";

    /* renamed from: a  reason: collision with root package name */
    private final c f94552a;

    /* renamed from: b  reason: collision with root package name */
    private final List<C0603b> f94553b;

    /* renamed from: org.apache.commons.codec.language.bm.b$b  reason: collision with other inner class name */
    private static final class C0603b {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public final boolean f94554a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public final Set<String> f94555b;

        /* renamed from: c  reason: collision with root package name */
        private final Pattern f94556c;

        private C0603b(Pattern pattern, Set<String> set, boolean z10) {
            this.f94556c = pattern;
            this.f94555b = set;
            this.f94554a = z10;
        }

        public boolean c(String str) {
            return this.f94556c.matcher(str).find();
        }
    }

    static {
        for (NameType nameType : NameType.values()) {
            f94550c.put(nameType, d(String.format(f94551d, new Object[]{nameType.getName()}), c.b(nameType)));
        }
    }

    private b(List<C0603b> list, c cVar) {
        this.f94553b = Collections.unmodifiableList(list);
        this.f94552a = cVar;
    }

    public static b c(NameType nameType) {
        return f94550c.get(nameType);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:30:0x00ae, code lost:
        r10 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:?, code lost:
        r1.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x00b3, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x00b4, code lost:
        r9.addSuppressed(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x00b7, code lost:
        throw r10;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static org.apache.commons.codec.language.bm.b d(java.lang.String r9, org.apache.commons.codec.language.bm.c r10) {
        /*
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Scanner r1 = new java.util.Scanner
            java.io.InputStream r2 = um.g.a(r9)
            java.lang.String r3 = "UTF-8"
            r1.<init>(r2, r3)
            r2 = 0
        L_0x0011:
            r3 = r2
        L_0x0012:
            boolean r4 = r1.hasNextLine()     // Catch:{ all -> 0x00ac }
            if (r4 == 0) goto L_0x00a3
            java.lang.String r4 = r1.nextLine()     // Catch:{ all -> 0x00ac }
            if (r3 == 0) goto L_0x0027
            java.lang.String r5 = "*/"
            boolean r4 = r4.endsWith(r5)     // Catch:{ all -> 0x00ac }
            if (r4 == 0) goto L_0x0012
            goto L_0x0011
        L_0x0027:
            java.lang.String r5 = "/*"
            boolean r5 = r4.startsWith(r5)     // Catch:{ all -> 0x00ac }
            r6 = 1
            if (r5 == 0) goto L_0x0032
            r3 = r6
            goto L_0x0012
        L_0x0032:
            java.lang.String r5 = "//"
            int r5 = r4.indexOf(r5)     // Catch:{ all -> 0x00ac }
            if (r5 < 0) goto L_0x003f
            java.lang.String r5 = r4.substring(r2, r5)     // Catch:{ all -> 0x00ac }
            goto L_0x0040
        L_0x003f:
            r5 = r4
        L_0x0040:
            java.lang.String r5 = r5.trim()     // Catch:{ all -> 0x00ac }
            int r7 = r5.length()     // Catch:{ all -> 0x00ac }
            if (r7 != 0) goto L_0x004b
            goto L_0x0012
        L_0x004b:
            java.lang.String r7 = "\\s+"
            java.lang.String[] r5 = r5.split(r7)     // Catch:{ all -> 0x00ac }
            int r7 = r5.length     // Catch:{ all -> 0x00ac }
            r8 = 3
            if (r7 != r8) goto L_0x007f
            r4 = r5[r2]     // Catch:{ all -> 0x00ac }
            java.util.regex.Pattern r4 = java.util.regex.Pattern.compile(r4)     // Catch:{ all -> 0x00ac }
            r6 = r5[r6]     // Catch:{ all -> 0x00ac }
            java.lang.String r7 = "\\+"
            java.lang.String[] r6 = r6.split(r7)     // Catch:{ all -> 0x00ac }
            r7 = 2
            r5 = r5[r7]     // Catch:{ all -> 0x00ac }
            java.lang.String r7 = "true"
            boolean r5 = r5.equals(r7)     // Catch:{ all -> 0x00ac }
            org.apache.commons.codec.language.bm.b$b r7 = new org.apache.commons.codec.language.bm.b$b     // Catch:{ all -> 0x00ac }
            java.util.HashSet r8 = new java.util.HashSet     // Catch:{ all -> 0x00ac }
            java.util.List r6 = java.util.Arrays.asList(r6)     // Catch:{ all -> 0x00ac }
            r8.<init>(r6)     // Catch:{ all -> 0x00ac }
            r6 = 0
            r7.<init>(r4, r8, r5)     // Catch:{ all -> 0x00ac }
            r0.add(r7)     // Catch:{ all -> 0x00ac }
            goto L_0x0012
        L_0x007f:
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException     // Catch:{ all -> 0x00ac }
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ all -> 0x00ac }
            r0.<init>()     // Catch:{ all -> 0x00ac }
            java.lang.String r2 = "Malformed line '"
            r0.append(r2)     // Catch:{ all -> 0x00ac }
            r0.append(r4)     // Catch:{ all -> 0x00ac }
            java.lang.String r2 = "' in language resource '"
            r0.append(r2)     // Catch:{ all -> 0x00ac }
            r0.append(r9)     // Catch:{ all -> 0x00ac }
            java.lang.String r9 = "'"
            r0.append(r9)     // Catch:{ all -> 0x00ac }
            java.lang.String r9 = r0.toString()     // Catch:{ all -> 0x00ac }
            r10.<init>(r9)     // Catch:{ all -> 0x00ac }
            throw r10     // Catch:{ all -> 0x00ac }
        L_0x00a3:
            r1.close()
            org.apache.commons.codec.language.bm.b r9 = new org.apache.commons.codec.language.bm.b
            r9.<init>(r0, r10)
            return r9
        L_0x00ac:
            r9 = move-exception
            throw r9     // Catch:{ all -> 0x00ae }
        L_0x00ae:
            r10 = move-exception
            r1.close()     // Catch:{ all -> 0x00b3 }
            goto L_0x00b7
        L_0x00b3:
            r0 = move-exception
            r9.addSuppressed(r0)
        L_0x00b7:
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.codec.language.bm.b.d(java.lang.String, org.apache.commons.codec.language.bm.c):org.apache.commons.codec.language.bm.b");
    }

    public String a(String str) {
        c.C0604c b10 = b(str);
        return b10.e() ? b10.c() : c.f94557b;
    }

    public c.C0604c b(String str) {
        String lowerCase = str.toLowerCase(Locale.ENGLISH);
        HashSet hashSet = new HashSet(this.f94552a.c());
        for (C0603b next : this.f94553b) {
            if (next.c(lowerCase)) {
                boolean a10 = next.f94554a;
                Set b10 = next.f94555b;
                if (a10) {
                    hashSet.retainAll(b10);
                } else {
                    hashSet.removeAll(b10);
                }
            }
        }
        c.C0604c b11 = c.C0604c.b(hashSet);
        return b11.equals(c.f94559d) ? c.f94560e : b11;
    }
}
