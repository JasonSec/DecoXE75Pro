package org.apache.commons.codec.language.bm;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.regex.Pattern;
import org.apache.commons.codec.language.bm.c;

public class f {

    /* renamed from: e  reason: collision with root package name */
    public static final n f94582e = new b();

    /* renamed from: f  reason: collision with root package name */
    public static final String f94583f = "ALL";

    /* renamed from: g  reason: collision with root package name */
    private static final String f94584g = "\"";

    /* renamed from: h  reason: collision with root package name */
    private static final String f94585h = "#include";

    /* renamed from: i  reason: collision with root package name */
    private static final Map<NameType, Map<RuleType, Map<String, Map<String, List<f>>>>> f94586i = new EnumMap(NameType.class);

    /* renamed from: a  reason: collision with root package name */
    private final n f94587a;

    /* renamed from: b  reason: collision with root package name */
    private final String f94588b;

    /* renamed from: c  reason: collision with root package name */
    private final l f94589c;

    /* renamed from: d  reason: collision with root package name */
    private final n f94590d;

    static class a implements n {

        /* renamed from: a  reason: collision with root package name */
        Pattern f94591a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f94592b;

        a(String str) {
            this.f94592b = str;
            this.f94591a = Pattern.compile(str);
        }

        public boolean a(CharSequence charSequence) {
            return this.f94591a.matcher(charSequence).find();
        }
    }

    static class b implements n {
        b() {
        }

        public boolean a(CharSequence charSequence) {
            return true;
        }
    }

    static class c extends f {

        /* renamed from: j  reason: collision with root package name */
        private final int f94593j;

        /* renamed from: k  reason: collision with root package name */
        private final String f94594k;

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ int f94595l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ String f94596m;

        /* renamed from: n  reason: collision with root package name */
        final /* synthetic */ String f94597n;

        /* renamed from: o  reason: collision with root package name */
        final /* synthetic */ String f94598o;

        /* renamed from: p  reason: collision with root package name */
        final /* synthetic */ String f94599p;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(String str, String str2, String str3, l lVar, int i10, String str4, String str5, String str6, String str7) {
            super(str, str2, str3, lVar);
            this.f94595l = i10;
            this.f94596m = str4;
            this.f94597n = str5;
            this.f94598o = str6;
            this.f94599p = str7;
            this.f94593j = i10;
            this.f94594k = str4;
        }

        public String toString() {
            return "Rule" + "{line=" + this.f94593j + ", loc='" + this.f94594k + '\'' + ", pat='" + this.f94597n + '\'' + ", lcon='" + this.f94598o + '\'' + ", rcon='" + this.f94599p + '\'' + '}';
        }
    }

    static class d implements n {
        d() {
        }

        public boolean a(CharSequence charSequence) {
            return charSequence.length() == 0;
        }
    }

    static class e implements n {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f94600a;

        e(String str) {
            this.f94600a = str;
        }

        public boolean a(CharSequence charSequence) {
            return charSequence.equals(this.f94600a);
        }
    }

    /* renamed from: org.apache.commons.codec.language.bm.f$f  reason: collision with other inner class name */
    static class C0605f implements n {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f94601a;

        C0605f(String str) {
            this.f94601a = str;
        }

        public boolean a(CharSequence charSequence) {
            return f.v(charSequence, this.f94601a);
        }
    }

    static class g implements n {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f94602a;

        g(String str) {
            this.f94602a = str;
        }

        public boolean a(CharSequence charSequence) {
            return f.h(charSequence, this.f94602a);
        }
    }

    static class h implements n {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f94603a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ boolean f94604b;

        h(String str, boolean z10) {
            this.f94603a = str;
            this.f94604b = z10;
        }

        public boolean a(CharSequence charSequence) {
            return charSequence.length() == 1 && f.d(this.f94603a, charSequence.charAt(0)) == this.f94604b;
        }
    }

    static class i implements n {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f94605a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ boolean f94606b;

        i(String str, boolean z10) {
            this.f94605a = str;
            this.f94606b = z10;
        }

        public boolean a(CharSequence charSequence) {
            return charSequence.length() > 0 && f.d(this.f94605a, charSequence.charAt(0)) == this.f94606b;
        }
    }

    static class j implements n {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f94607a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ boolean f94608b;

        j(String str, boolean z10) {
            this.f94607a = str;
            this.f94608b = z10;
        }

        public boolean a(CharSequence charSequence) {
            return charSequence.length() > 0 && f.d(this.f94607a, charSequence.charAt(charSequence.length() - 1)) == this.f94608b;
        }
    }

    public static final class k implements l {

        /* renamed from: c  reason: collision with root package name */
        public static final Comparator<k> f94609c = new a();
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public final StringBuilder f94610a;

        /* renamed from: b  reason: collision with root package name */
        private final c.C0604c f94611b;

        static class a implements Comparator<k> {
            a() {
            }

            /* renamed from: a */
            public int compare(k kVar, k kVar2) {
                for (int i10 = 0; i10 < kVar.f94610a.length(); i10++) {
                    if (i10 >= kVar2.f94610a.length()) {
                        return 1;
                    }
                    int charAt = kVar.f94610a.charAt(i10) - kVar2.f94610a.charAt(i10);
                    if (charAt != 0) {
                        return charAt;
                    }
                }
                return kVar.f94610a.length() < kVar2.f94610a.length() ? -1 : 0;
            }
        }

        public k(CharSequence charSequence, c.C0604c cVar) {
            this.f94610a = new StringBuilder(charSequence);
            this.f94611b = cVar;
        }

        public k(k kVar, k kVar2) {
            this((CharSequence) kVar.f94610a, kVar.f94611b);
            this.f94610a.append(kVar2.f94610a);
        }

        public k(k kVar, k kVar2, c.C0604c cVar) {
            this((CharSequence) kVar.f94610a, cVar);
            this.f94610a.append(kVar2.f94610a);
        }

        public Iterable<k> a() {
            return Collections.singleton(this);
        }

        public k c(CharSequence charSequence) {
            this.f94610a.append(charSequence);
            return this;
        }

        public c.C0604c d() {
            return this.f94611b;
        }

        public CharSequence e() {
            return this.f94610a;
        }

        @Deprecated
        public k f(k kVar) {
            return new k((CharSequence) this.f94610a.toString() + kVar.f94610a.toString(), this.f94611b.g(kVar.f94611b));
        }

        public k g(c.C0604c cVar) {
            return new k((CharSequence) this.f94610a.toString(), this.f94611b.f(cVar));
        }

        public String toString() {
            return this.f94610a.toString() + "[" + this.f94611b + "]";
        }
    }

    public interface l {
        Iterable<k> a();
    }

    public static final class m implements l {

        /* renamed from: a  reason: collision with root package name */
        private final List<k> f94612a;

        public m(List<k> list) {
            this.f94612a = list;
        }

        /* renamed from: b */
        public List<k> a() {
            return this.f94612a;
        }
    }

    public interface n {
        boolean a(CharSequence charSequence);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0060, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0061, code lost:
        if (r13 != null) goto L_0x0063;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:?, code lost:
        r13.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x006b, code lost:
        throw r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x00a9, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x00aa, code lost:
        if (r12 != null) goto L_0x00ac;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:?, code lost:
        r12.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x00b0, code lost:
        r2 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x00b1, code lost:
        r0.addSuppressed(r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x00b4, code lost:
        throw r1;
     */
    static {
        /*
            org.apache.commons.codec.language.bm.f$b r0 = new org.apache.commons.codec.language.bm.f$b
            r0.<init>()
            f94582e = r0
            java.util.EnumMap r0 = new java.util.EnumMap
            java.lang.Class<org.apache.commons.codec.language.bm.NameType> r1 = org.apache.commons.codec.language.bm.NameType.class
            r0.<init>(r1)
            f94586i = r0
            org.apache.commons.codec.language.bm.NameType[] r0 = org.apache.commons.codec.language.bm.NameType.values()
            int r1 = r0.length
            r2 = 0
            r3 = r2
        L_0x0017:
            if (r3 >= r1) goto L_0x00cd
            r4 = r0[r3]
            java.util.EnumMap r5 = new java.util.EnumMap
            java.lang.Class<org.apache.commons.codec.language.bm.RuleType> r6 = org.apache.commons.codec.language.bm.RuleType.class
            r5.<init>(r6)
            org.apache.commons.codec.language.bm.RuleType[] r6 = org.apache.commons.codec.language.bm.RuleType.values()
            int r7 = r6.length
            r8 = r2
        L_0x0028:
            if (r8 >= r7) goto L_0x00c0
            r9 = r6[r8]
            java.util.HashMap r10 = new java.util.HashMap
            r10.<init>()
            org.apache.commons.codec.language.bm.c r11 = org.apache.commons.codec.language.bm.c.b(r4)
            java.util.Set r11 = r11.c()
            java.util.Iterator r11 = r11.iterator()
        L_0x003d:
            boolean r12 = r11.hasNext()
            if (r12 == 0) goto L_0x0088
            java.lang.Object r12 = r11.next()
            java.lang.String r12 = (java.lang.String) r12
            java.util.Scanner r13 = g(r4, r9, r12)     // Catch:{ IllegalStateException -> 0x006c }
            java.lang.String r14 = e(r4, r9, r12)     // Catch:{ all -> 0x005e }
            java.util.Map r14 = s(r13, r14)     // Catch:{ all -> 0x005e }
            r10.put(r12, r14)     // Catch:{ all -> 0x005e }
            if (r13 == 0) goto L_0x003d
            r13.close()     // Catch:{ IllegalStateException -> 0x006c }
            goto L_0x003d
        L_0x005e:
            r0 = move-exception
            throw r0     // Catch:{ all -> 0x0060 }
        L_0x0060:
            r1 = move-exception
            if (r13 == 0) goto L_0x006b
            r13.close()     // Catch:{ all -> 0x0067 }
            goto L_0x006b
        L_0x0067:
            r2 = move-exception
            r0.addSuppressed(r2)     // Catch:{ IllegalStateException -> 0x006c }
        L_0x006b:
            throw r1     // Catch:{ IllegalStateException -> 0x006c }
        L_0x006c:
            r0 = move-exception
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Problem processing "
            r2.append(r3)
            java.lang.String r3 = e(r4, r9, r12)
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2, r0)
            throw r1
        L_0x0088:
            org.apache.commons.codec.language.bm.RuleType r11 = org.apache.commons.codec.language.bm.RuleType.RULES
            boolean r11 = r9.equals(r11)
            if (r11 != 0) goto L_0x00b5
            java.lang.String r11 = "common"
            java.util.Scanner r12 = g(r4, r9, r11)
            java.lang.String r13 = e(r4, r9, r11)     // Catch:{ all -> 0x00a7 }
            java.util.Map r13 = s(r12, r13)     // Catch:{ all -> 0x00a7 }
            r10.put(r11, r13)     // Catch:{ all -> 0x00a7 }
            if (r12 == 0) goto L_0x00b5
            r12.close()
            goto L_0x00b5
        L_0x00a7:
            r0 = move-exception
            throw r0     // Catch:{ all -> 0x00a9 }
        L_0x00a9:
            r1 = move-exception
            if (r12 == 0) goto L_0x00b4
            r12.close()     // Catch:{ all -> 0x00b0 }
            goto L_0x00b4
        L_0x00b0:
            r2 = move-exception
            r0.addSuppressed(r2)
        L_0x00b4:
            throw r1
        L_0x00b5:
            java.util.Map r10 = java.util.Collections.unmodifiableMap(r10)
            r5.put(r9, r10)
            int r8 = r8 + 1
            goto L_0x0028
        L_0x00c0:
            java.util.Map<org.apache.commons.codec.language.bm.NameType, java.util.Map<org.apache.commons.codec.language.bm.RuleType, java.util.Map<java.lang.String, java.util.Map<java.lang.String, java.util.List<org.apache.commons.codec.language.bm.f>>>>> r6 = f94586i
            java.util.Map r5 = java.util.Collections.unmodifiableMap(r5)
            r6.put(r4, r5)
            int r3 = r3 + 1
            goto L_0x0017
        L_0x00cd:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.codec.language.bm.f.<clinit>():void");
    }

    public f(String str, String str2, String str3, l lVar) {
        this.f94588b = str;
        this.f94587a = t(str2 + "$");
        this.f94590d = t("^" + str3);
        this.f94589c = lVar;
    }

    /* access modifiers changed from: private */
    public static boolean d(CharSequence charSequence, char c10) {
        for (int i10 = 0; i10 < charSequence.length(); i10++) {
            if (charSequence.charAt(i10) == c10) {
                return true;
            }
        }
        return false;
    }

    private static String e(NameType nameType, RuleType ruleType, String str) {
        return String.format("org/apache/commons/codec/language/bm/%s_%s_%s.txt", new Object[]{nameType.getName(), ruleType.getName(), str});
    }

    private static Scanner f(String str) {
        return new Scanner(um.g.a(String.format("org/apache/commons/codec/language/bm/%s.txt", new Object[]{str})), "UTF-8");
    }

    private static Scanner g(NameType nameType, RuleType ruleType, String str) {
        return new Scanner(um.g.a(e(nameType, ruleType, str)), "UTF-8");
    }

    /* access modifiers changed from: private */
    public static boolean h(CharSequence charSequence, CharSequence charSequence2) {
        if (charSequence2.length() > charSequence.length()) {
            return false;
        }
        int length = charSequence.length() - 1;
        for (int length2 = charSequence2.length() - 1; length2 >= 0; length2--) {
            if (charSequence.charAt(length) != charSequence2.charAt(length2)) {
                return false;
            }
            length--;
        }
        return true;
    }

    public static List<f> i(NameType nameType, RuleType ruleType, String str) {
        return j(nameType, ruleType, c.C0604c.b(new HashSet(Arrays.asList(new String[]{str}))));
    }

    public static List<f> j(NameType nameType, RuleType ruleType, c.C0604c cVar) {
        Map<String, List<f>> l10 = l(nameType, ruleType, cVar);
        ArrayList arrayList = new ArrayList();
        for (List<f> addAll : l10.values()) {
            arrayList.addAll(addAll);
        }
        return arrayList;
    }

    public static Map<String, List<f>> k(NameType nameType, RuleType ruleType, String str) {
        Map<String, List<f>> map = (Map) ((Map) f94586i.get(nameType).get(ruleType)).get(str);
        if (map != null) {
            return map;
        }
        throw new IllegalArgumentException(String.format("No rules found for %s, %s, %s.", new Object[]{nameType.getName(), ruleType.getName(), str}));
    }

    public static Map<String, List<f>> l(NameType nameType, RuleType ruleType, c.C0604c cVar) {
        return k(nameType, ruleType, cVar.e() ? cVar.c() : c.f94557b);
    }

    private static k q(String str) {
        int indexOf = str.indexOf("[");
        if (indexOf < 0) {
            return new k((CharSequence) str, c.f94560e);
        }
        if (str.endsWith("]")) {
            return new k((CharSequence) str.substring(0, indexOf), c.C0604c.b(new HashSet(Arrays.asList(str.substring(indexOf + 1, str.length() - 1).split("[+]")))));
        }
        throw new IllegalArgumentException("Phoneme expression contains a '[' but does not end in ']'");
    }

    private static l r(String str) {
        if (!str.startsWith("(")) {
            return q(str);
        }
        if (str.endsWith(")")) {
            ArrayList arrayList = new ArrayList();
            String substring = str.substring(1, str.length() - 1);
            for (String q10 : substring.split("[|]")) {
                arrayList.add(q(q10));
            }
            if (substring.startsWith(com.amazon.identity.auth.device.datastore.a.f17691i) || substring.endsWith(com.amazon.identity.auth.device.datastore.a.f17691i)) {
                arrayList.add(new k((CharSequence) "", c.f94560e));
            }
            return new m(arrayList);
        }
        throw new IllegalArgumentException("Phoneme starts with '(' so must end with ')'");
    }

    private static Map<String, List<f>> s(Scanner scanner, String str) {
        int i10;
        String str2;
        Throwable th2;
        String str3 = str;
        HashMap hashMap = new HashMap();
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (scanner.hasNextLine()) {
            int i14 = i12 + 1;
            String nextLine = scanner.nextLine();
            if (i13 == 0) {
                if (nextLine.startsWith("/*")) {
                    i10 = i11;
                    i13 = 1;
                } else {
                    int indexOf = nextLine.indexOf("//");
                    String trim = (indexOf >= 0 ? nextLine.substring(i11, indexOf) : nextLine).trim();
                    if (trim.length() == 0) {
                        continue;
                        i12 = i14;
                    } else if (trim.startsWith(f94585h)) {
                        String trim2 = trim.substring(8).trim();
                        if (!trim2.contains(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR)) {
                            Scanner f10 = f(trim2);
                            try {
                                hashMap.putAll(s(f10, str3 + "->" + trim2));
                                if (f10 != null) {
                                    f10.close();
                                }
                            } catch (Throwable th3) {
                                Throwable th4 = th3;
                                if (f10 != null) {
                                    try {
                                        f10.close();
                                    } catch (Throwable th5) {
                                        th2.addSuppressed(th5);
                                    }
                                }
                                throw th4;
                            }
                        } else {
                            throw new IllegalArgumentException("Malformed import statement '" + nextLine + "' in " + str3);
                        }
                    } else {
                        String[] split = trim.split("\\s+");
                        if (split.length == 4) {
                            try {
                                String w10 = w(split[i11]);
                                String w11 = w(split[1]);
                                String w12 = w(split[2]);
                                c cVar = r1;
                                str2 = "' in ";
                                try {
                                    c cVar2 = new c(w10, w11, w12, r(w(split[3])), i14, str, w10, w11, w12);
                                    i10 = 0;
                                    String substring = cVar.f94588b.substring(0, 1);
                                    List list = (List) hashMap.get(substring);
                                    if (list == null) {
                                        list = new ArrayList();
                                        hashMap.put(substring, list);
                                    }
                                    list.add(cVar);
                                } catch (IllegalArgumentException e10) {
                                    e = e10;
                                    throw new IllegalStateException("Problem parsing line '" + i14 + str2 + str3, e);
                                }
                            } catch (IllegalArgumentException e11) {
                                e = e11;
                                str2 = "' in ";
                                throw new IllegalStateException("Problem parsing line '" + i14 + str2 + str3, e);
                            }
                        } else {
                            throw new IllegalArgumentException("Malformed rule statement split into " + split.length + " parts: " + nextLine + " in " + str3);
                        }
                    }
                }
                i11 = i10;
                i12 = i14;
            } else if (nextLine.endsWith("*/")) {
                i10 = i11;
                i13 = i10;
                i11 = i10;
                i12 = i14;
            }
            i10 = i11;
            i11 = i10;
            i12 = i14;
        }
        return hashMap;
    }

    private static n t(String str) {
        boolean startsWith = str.startsWith("^");
        boolean endsWith = str.endsWith("$");
        int length = str.length();
        if (endsWith) {
            length--;
        }
        String substring = str.substring(startsWith ? 1 : 0, length);
        if (substring.contains("[")) {
            boolean startsWith2 = substring.startsWith("[");
            boolean endsWith2 = substring.endsWith("]");
            if (startsWith2 && endsWith2) {
                String substring2 = substring.substring(1, substring.length() - 1);
                if (!substring2.contains("[")) {
                    boolean startsWith3 = substring2.startsWith("^");
                    if (startsWith3) {
                        substring2 = substring2.substring(1);
                    }
                    boolean z10 = !startsWith3;
                    if (startsWith && endsWith) {
                        return new h(substring2, z10);
                    }
                    if (startsWith) {
                        return new i(substring2, z10);
                    }
                    if (endsWith) {
                        return new j(substring2, z10);
                    }
                }
            }
        } else if (startsWith && endsWith) {
            return substring.length() == 0 ? new d() : new e(substring);
        } else {
            if ((startsWith || endsWith) && substring.length() == 0) {
                return f94582e;
            }
            if (startsWith) {
                return new C0605f(substring);
            }
            if (endsWith) {
                return new g(substring);
            }
        }
        return new a(str);
    }

    /* access modifiers changed from: private */
    public static boolean v(CharSequence charSequence, CharSequence charSequence2) {
        if (charSequence2.length() > charSequence.length()) {
            return false;
        }
        for (int i10 = 0; i10 < charSequence2.length(); i10++) {
            if (charSequence.charAt(i10) != charSequence2.charAt(i10)) {
                return false;
            }
        }
        return true;
    }

    private static String w(String str) {
        if (str.startsWith(f94584g)) {
            str = str.substring(1);
        }
        return str.endsWith(f94584g) ? str.substring(0, str.length() - 1) : str;
    }

    public n m() {
        return this.f94587a;
    }

    public String n() {
        return this.f94588b;
    }

    public l o() {
        return this.f94589c;
    }

    public n p() {
        return this.f94590d;
    }

    public boolean u(CharSequence charSequence, int i10) {
        if (i10 >= 0) {
            int length = this.f94588b.length() + i10;
            if (length <= charSequence.length() && charSequence.subSequence(i10, length).equals(this.f94588b) && this.f94590d.a(charSequence.subSequence(length, charSequence.length()))) {
                return this.f94587a.a(charSequence.subSequence(0, i10));
            }
            return false;
        }
        throw new IndexOutOfBoundsException("Can not match pattern at negative indexes");
    }
}
