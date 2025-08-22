package org.junit;

public class ComparisonFailure extends AssertionError {
    private static final int MAX_CONTEXT_LENGTH = 20;
    private static final long serialVersionUID = 1;
    private String fActual;
    private String fExpected;

    private static class b {

        /* renamed from: d  reason: collision with root package name */
        private static final String f103231d = "...";

        /* renamed from: e  reason: collision with root package name */
        private static final String f103232e = "]";

        /* renamed from: f  reason: collision with root package name */
        private static final String f103233f = "[";
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public final int f103234a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public final String f103235b;
        /* access modifiers changed from: private */

        /* renamed from: c  reason: collision with root package name */
        public final String f103236c;

        private class a {

            /* renamed from: a  reason: collision with root package name */
            private final String f103237a;

            /* renamed from: b  reason: collision with root package name */
            private final String f103238b;

            private a() {
                String a10 = b.this.g();
                this.f103237a = a10;
                this.f103238b = b.this.h(a10);
            }

            private String e(String str) {
                return b.f103233f + str.substring(this.f103237a.length(), str.length() - this.f103238b.length()) + b.f103232e;
            }

            public String a() {
                return e(b.this.f103236c);
            }

            public String b() {
                if (this.f103237a.length() <= b.this.f103234a) {
                    return this.f103237a;
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append(b.f103231d);
                String str = this.f103237a;
                sb2.append(str.substring(str.length() - b.this.f103234a));
                return sb2.toString();
            }

            public String c() {
                if (this.f103238b.length() <= b.this.f103234a) {
                    return this.f103238b;
                }
                return this.f103238b.substring(0, b.this.f103234a) + b.f103231d;
            }

            public String d() {
                return e(b.this.f103235b);
            }
        }

        public b(int i10, String str, String str2) {
            this.f103234a = i10;
            this.f103235b = str;
            this.f103236c = str2;
        }

        /* access modifiers changed from: private */
        public String g() {
            int min = Math.min(this.f103235b.length(), this.f103236c.length());
            for (int i10 = 0; i10 < min; i10++) {
                if (this.f103235b.charAt(i10) != this.f103236c.charAt(i10)) {
                    return this.f103235b.substring(0, i10);
                }
            }
            return this.f103235b.substring(0, min);
        }

        /* access modifiers changed from: private */
        public String h(String str) {
            int min = Math.min(this.f103235b.length() - str.length(), this.f103236c.length() - str.length()) - 1;
            int i10 = 0;
            while (i10 <= min) {
                String str2 = this.f103235b;
                char charAt = str2.charAt((str2.length() - 1) - i10);
                String str3 = this.f103236c;
                if (charAt != str3.charAt((str3.length() - 1) - i10)) {
                    break;
                }
                i10++;
            }
            String str4 = this.f103235b;
            return str4.substring(str4.length() - i10);
        }

        public String f(String str) {
            String str2;
            String str3 = this.f103235b;
            if (str3 == null || (str2 = this.f103236c) == null || str3.equals(str2)) {
                return a.k0(str, this.f103235b, this.f103236c);
            }
            a aVar = new a();
            String b10 = aVar.b();
            String c10 = aVar.c();
            return a.k0(str, b10 + aVar.d() + c10, b10 + aVar.a() + c10);
        }
    }

    public ComparisonFailure(String str, String str2, String str3) {
        super(str);
        this.fExpected = str2;
        this.fActual = str3;
    }

    public String getActual() {
        return this.fActual;
    }

    public String getExpected() {
        return this.fExpected;
    }

    public String getMessage() {
        return new b(20, this.fExpected, this.fActual).f(super.getMessage());
    }
}
