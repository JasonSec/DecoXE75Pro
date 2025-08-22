package org.bouncycastle.est;

import io.netty.util.internal.StringUtil;
import java.io.StringWriter;
import java.util.HashMap;
import java.util.Map;

class HttpUtil {

    static class Headers extends HashMap<String, String[]> {
        private String d(String str) {
            if (containsKey(str)) {
                return str;
            }
            for (String str2 : keySet()) {
                if (str.equalsIgnoreCase(str2)) {
                    return str2;
                }
            }
            return null;
        }

        private String[] f(String[] strArr) {
            int length = strArr.length;
            String[] strArr2 = new String[length];
            System.arraycopy(strArr, 0, strArr2, 0, length);
            return strArr2;
        }

        private boolean k(String str) {
            return d(str) != null;
        }

        public Object clone() {
            Headers headers = new Headers();
            for (Map.Entry entry : entrySet()) {
                headers.put((String) entry.getKey(), f((String[]) entry.getValue()));
            }
            return headers;
        }

        public void e(String str, String str2) {
            put(str, HttpUtil.a((String[]) get(str), str2));
        }

        public void g(String str, String str2) {
            if (!containsKey(str)) {
                l(str, str2);
            }
        }

        public String h(String str) {
            String[] j10 = j(str);
            if (j10 == null || j10.length <= 0) {
                return null;
            }
            return j10[0];
        }

        public String[] j(String str) {
            String d10 = d(str);
            if (d10 == null) {
                return null;
            }
            return (String[]) get(d10);
        }

        public void l(String str, String str2) {
            put(str, new String[]{str2});
        }
    }

    static class a {

        /* renamed from: a  reason: collision with root package name */
        private final String f98096a;

        /* renamed from: b  reason: collision with root package name */
        int f98097b = 0;

        /* renamed from: c  reason: collision with root package name */
        int f98098c = 0;

        a(String str) {
            this.f98096a = str;
        }

        private String b() {
            char charAt = this.f98096a.charAt(this.f98098c);
            while (this.f98098c < this.f98096a.length() && ((charAt >= 'a' && charAt <= 'z') || (charAt >= 'A' && charAt <= 'Z'))) {
                int i10 = this.f98098c + 1;
                this.f98098c = i10;
                charAt = this.f98096a.charAt(i10);
            }
            String substring = this.f98096a.substring(this.f98097b, this.f98098c);
            this.f98097b = this.f98098c;
            return substring;
        }

        private boolean c(char c10) {
            if (this.f98098c >= this.f98096a.length() || this.f98096a.charAt(this.f98098c) != c10) {
                return false;
            }
            this.f98098c++;
            return true;
        }

        private String d(char c10) {
            while (this.f98098c < this.f98096a.length() && this.f98096a.charAt(this.f98098c) != c10) {
                this.f98098c++;
            }
            String substring = this.f98096a.substring(this.f98097b, this.f98098c);
            this.f98097b = this.f98098c;
            return substring;
        }

        private void e() {
            this.f98097b = this.f98098c;
        }

        private void f(int i10) {
            int i11 = this.f98098c + i10;
            this.f98098c = i11;
            this.f98097b = i11;
        }

        private void g() {
            while (this.f98098c < this.f98096a.length() && this.f98096a.charAt(this.f98098c) < '!') {
                this.f98098c++;
            }
            this.f98097b = this.f98098c;
        }

        /* access modifiers changed from: package-private */
        public Map<String, String> a() {
            HashMap hashMap = new HashMap();
            while (this.f98098c < this.f98096a.length()) {
                g();
                String b10 = b();
                if (b10.length() != 0) {
                    g();
                    if (c('=')) {
                        g();
                        if (c('\"')) {
                            e();
                            String d10 = d('\"');
                            f(1);
                            hashMap.put(b10, d10);
                            g();
                            if (!c(StringUtil.COMMA)) {
                                break;
                            }
                            e();
                        } else {
                            throw new IllegalArgumentException("Expecting start quote: '\"'");
                        }
                    } else {
                        throw new IllegalArgumentException("Expecting assign: '='");
                    }
                } else {
                    throw new IllegalArgumentException("Expecting alpha label.");
                }
            }
            return hashMap;
        }
    }

    HttpUtil() {
    }

    public static String[] a(String[] strArr, String str) {
        if (strArr == null) {
            return new String[]{str};
        }
        int length = strArr.length;
        String[] strArr2 = new String[(length + 1)];
        System.arraycopy(strArr, 0, strArr2, 0, length);
        strArr2[length] = str;
        return strArr2;
    }

    static String b(String str, Map<String, String> map) {
        StringWriter stringWriter = new StringWriter();
        stringWriter.write(str);
        stringWriter.write(32);
        boolean z10 = false;
        for (Map.Entry next : map.entrySet()) {
            if (!z10) {
                z10 = true;
            } else {
                stringWriter.write(44);
            }
            stringWriter.write((String) next.getKey());
            stringWriter.write("=\"");
            stringWriter.write((String) next.getValue());
            stringWriter.write(34);
        }
        return stringWriter.toString();
    }

    static Map<String, String> c(String str, String str2) {
        String trim = str2.trim();
        if (trim.startsWith(str)) {
            trim = trim.substring(str.length());
        }
        return new a(trim).a();
    }
}
