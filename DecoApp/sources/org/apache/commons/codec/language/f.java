package org.apache.commons.codec.language;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import org.apache.commons.codec.EncoderException;
import um.i;

public class f implements i {

    /* renamed from: b  reason: collision with root package name */
    private static final String f94631b = "//";

    /* renamed from: c  reason: collision with root package name */
    private static final String f94632c = "\"";

    /* renamed from: d  reason: collision with root package name */
    private static final String f94633d = "*/";

    /* renamed from: e  reason: collision with root package name */
    private static final String f94634e = "/*";

    /* renamed from: f  reason: collision with root package name */
    private static final String f94635f = "org/apache/commons/codec/language/dmrules.txt";

    /* renamed from: g  reason: collision with root package name */
    private static final int f94636g = 6;

    /* renamed from: h  reason: collision with root package name */
    private static final Map<Character, List<c>> f94637h;

    /* renamed from: i  reason: collision with root package name */
    private static final Map<Character, Character> f94638i;

    /* renamed from: a  reason: collision with root package name */
    private final boolean f94639a;

    static class a implements Comparator<c> {
        a() {
        }

        /* renamed from: a */
        public int compare(c cVar, c cVar2) {
            return cVar2.b() - cVar.b();
        }
    }

    private static final class b {

        /* renamed from: a  reason: collision with root package name */
        private final StringBuilder f94640a;

        /* renamed from: b  reason: collision with root package name */
        private String f94641b;

        /* renamed from: c  reason: collision with root package name */
        private String f94642c;

        private b() {
            this.f94640a = new StringBuilder();
            this.f94642c = null;
            this.f94641b = null;
        }

        /* synthetic */ b(a aVar) {
            this();
        }

        public b a() {
            b bVar = new b();
            bVar.f94640a.append(toString());
            bVar.f94642c = this.f94642c;
            return bVar;
        }

        public void b() {
            while (this.f94640a.length() < 6) {
                this.f94640a.append('0');
                this.f94641b = null;
            }
        }

        public void c(String str, boolean z10) {
            String str2 = this.f94642c;
            if ((str2 == null || !str2.endsWith(str) || z10) && this.f94640a.length() < 6) {
                this.f94640a.append(str);
                if (this.f94640a.length() > 6) {
                    StringBuilder sb2 = this.f94640a;
                    sb2.delete(6, sb2.length());
                }
                this.f94641b = null;
            }
            this.f94642c = str;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            return toString().equals(((b) obj).toString());
        }

        public int hashCode() {
            return toString().hashCode();
        }

        public String toString() {
            if (this.f94641b == null) {
                this.f94641b = this.f94640a.toString();
            }
            return this.f94641b;
        }
    }

    private static final class c {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public final String f94643a;

        /* renamed from: b  reason: collision with root package name */
        private final String[] f94644b;

        /* renamed from: c  reason: collision with root package name */
        private final String[] f94645c;

        /* renamed from: d  reason: collision with root package name */
        private final String[] f94646d;

        protected c(String str, String str2, String str3, String str4) {
            this.f94643a = str;
            this.f94644b = str2.split("\\|");
            this.f94645c = str3.split("\\|");
            this.f94646d = str4.split("\\|");
        }

        private boolean d(char c10) {
            return c10 == 'a' || c10 == 'e' || c10 == 'i' || c10 == 'o' || c10 == 'u';
        }

        public int b() {
            return this.f94643a.length();
        }

        public String[] c(String str, boolean z10) {
            if (z10) {
                return this.f94644b;
            }
            int b10 = b();
            return b10 < str.length() ? d(str.charAt(b10)) : false ? this.f94645c : this.f94646d;
        }

        public boolean e(String str) {
            return str.startsWith(this.f94643a);
        }

        public String toString() {
            return String.format("%s=(%s,%s,%s)", new Object[]{this.f94643a, Arrays.asList(this.f94644b), Arrays.asList(this.f94645c), Arrays.asList(this.f94646d)});
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0047, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:?, code lost:
        r2.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x004c, code lost:
        r2 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x004d, code lost:
        r0.addSuppressed(r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0050, code lost:
        throw r1;
     */
    static {
        /*
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            f94637h = r0
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            f94638i = r1
            java.util.Scanner r2 = new java.util.Scanner
            java.lang.String r3 = "org/apache/commons/codec/language/dmrules.txt"
            java.io.InputStream r4 = um.g.a(r3)
            java.lang.String r5 = "UTF-8"
            r2.<init>(r4, r5)
            b(r2, r3, r0, r1)     // Catch:{ all -> 0x0045 }
            r2.close()
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L_0x0029:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x0044
            java.lang.Object r1 = r0.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r1 = r1.getValue()
            java.util.List r1 = (java.util.List) r1
            org.apache.commons.codec.language.f$a r2 = new org.apache.commons.codec.language.f$a
            r2.<init>()
            java.util.Collections.sort(r1, r2)
            goto L_0x0029
        L_0x0044:
            return
        L_0x0045:
            r0 = move-exception
            throw r0     // Catch:{ all -> 0x0047 }
        L_0x0047:
            r1 = move-exception
            r2.close()     // Catch:{ all -> 0x004c }
            goto L_0x0050
        L_0x004c:
            r2 = move-exception
            r0.addSuppressed(r2)
        L_0x0050:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.codec.language.f.<clinit>():void");
    }

    public f() {
        this(true);
    }

    public f(boolean z10) {
        this.f94639a = z10;
    }

    private String a(String str) {
        StringBuilder sb2 = new StringBuilder();
        for (char c10 : str.toCharArray()) {
            if (!Character.isWhitespace(c10)) {
                char lowerCase = Character.toLowerCase(c10);
                if (this.f94639a) {
                    Map<Character, Character> map = f94638i;
                    if (map.containsKey(Character.valueOf(lowerCase))) {
                        lowerCase = map.get(Character.valueOf(lowerCase)).charValue();
                    }
                }
                sb2.append(lowerCase);
            }
        }
        return sb2.toString();
    }

    private static void b(Scanner scanner, String str, Map<Character, List<c>> map, Map<Character, Character> map2) {
        int i10 = 0;
        boolean z10 = false;
        while (scanner.hasNextLine()) {
            i10++;
            String nextLine = scanner.nextLine();
            if (z10) {
                if (nextLine.endsWith(f94633d)) {
                    z10 = false;
                }
            } else if (nextLine.startsWith(f94634e)) {
                z10 = true;
            } else {
                int indexOf = nextLine.indexOf(f94631b);
                String trim = (indexOf >= 0 ? nextLine.substring(0, indexOf) : nextLine).trim();
                if (trim.length() == 0) {
                    continue;
                } else if (trim.contains("=")) {
                    String[] split = trim.split("=");
                    if (split.length == 2) {
                        String str2 = split[0];
                        String str3 = split[1];
                        if (str2.length() == 1 && str3.length() == 1) {
                            map2.put(Character.valueOf(str2.charAt(0)), Character.valueOf(str3.charAt(0)));
                        } else {
                            throw new IllegalArgumentException("Malformed folding statement - patterns are not single characters: " + nextLine + " in " + str);
                        }
                    } else {
                        throw new IllegalArgumentException("Malformed folding statement split into " + split.length + " parts: " + nextLine + " in " + str);
                    }
                } else {
                    String[] split2 = trim.split("\\s+");
                    if (split2.length == 4) {
                        try {
                            c cVar = new c(g(split2[0]), g(split2[1]), g(split2[2]), g(split2[3]));
                            char charAt = cVar.f94643a.charAt(0);
                            List list = map.get(Character.valueOf(charAt));
                            if (list == null) {
                                list = new ArrayList();
                                map.put(Character.valueOf(charAt), list);
                            }
                            list.add(cVar);
                        } catch (IllegalArgumentException e10) {
                            throw new IllegalStateException("Problem parsing line '" + i10 + "' in " + str, e10);
                        }
                    } else {
                        throw new IllegalArgumentException("Malformed rule statement split into " + split2.length + " parts: " + nextLine + " in " + str);
                    }
                }
            }
        }
    }

    private String[] f(String str, boolean z10) {
        String str2;
        int i10;
        String str3;
        if (str == null) {
            return null;
        }
        String a10 = a(str);
        LinkedHashSet<b> linkedHashSet = new LinkedHashSet<>();
        linkedHashSet.add(new b((a) null));
        int i11 = 0;
        char c10 = 0;
        while (i11 < a10.length()) {
            char charAt = a10.charAt(i11);
            if (!Character.isWhitespace(charAt)) {
                String substring = a10.substring(i11);
                List list = f94637h.get(Character.valueOf(charAt));
                if (list != null) {
                    List arrayList = z10 ? new ArrayList() : Collections.emptyList();
                    Iterator it2 = list.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            str2 = a10;
                            i10 = 1;
                            break;
                        }
                        c cVar = (c) it2.next();
                        if (cVar.e(substring)) {
                            if (z10) {
                                arrayList.clear();
                            }
                            String[] c11 = cVar.c(substring, c10 == 0);
                            boolean z11 = c11.length > 1 && z10;
                            for (b bVar : linkedHashSet) {
                                int length = c11.length;
                                int i12 = 0;
                                while (true) {
                                    if (i12 >= length) {
                                        str3 = a10;
                                        break;
                                    }
                                    String str4 = c11[i12];
                                    b a11 = z11 ? bVar.a() : bVar;
                                    str3 = a10;
                                    a11.c(str4, (c10 == 'm' && charAt == 'n') || (c10 == 'n' && charAt == 'm'));
                                    if (!z10) {
                                        break;
                                    }
                                    arrayList.add(a11);
                                    i12++;
                                    a10 = str3;
                                }
                                a10 = str3;
                            }
                            str2 = a10;
                            if (z10) {
                                linkedHashSet.clear();
                                linkedHashSet.addAll(arrayList);
                            }
                            i10 = 1;
                            i11 += cVar.b() - 1;
                        } else {
                            String str5 = a10;
                        }
                    }
                    c10 = charAt;
                    i11 += i10;
                    a10 = str2;
                }
            }
            str2 = a10;
            i10 = 1;
            i11 += i10;
            a10 = str2;
        }
        String[] strArr = new String[linkedHashSet.size()];
        int i13 = 0;
        for (b bVar2 : linkedHashSet) {
            bVar2.b();
            strArr[i13] = bVar2.toString();
            i13++;
        }
        return strArr;
    }

    private static String g(String str) {
        if (str.startsWith(f94632c)) {
            str = str.substring(1);
        }
        return str.endsWith(f94632c) ? str.substring(0, str.length() - 1) : str;
    }

    public String c(String str) {
        if (str == null) {
            return null;
        }
        return f(str, false)[0];
    }

    public String d(String str) {
        String[] f10 = f(str, true);
        StringBuilder sb2 = new StringBuilder();
        int i10 = 0;
        for (String append : f10) {
            sb2.append(append);
            i10++;
            if (i10 < f10.length) {
                sb2.append('|');
            }
        }
        return sb2.toString();
    }

    public Object encode(Object obj) throws EncoderException {
        if (obj instanceof String) {
            return c((String) obj);
        }
        throw new EncoderException("Parameter supplied to DaitchMokotoffSoundex encode is not of type java.lang.String");
    }
}
