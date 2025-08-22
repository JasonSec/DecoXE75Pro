package com.tplink.tpm5.util.extensions;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.tpm5.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.text.y;

public class PwdLUDSScoreUtil {

    /* renamed from: a  reason: collision with root package name */
    private static final String f79443a = "PwdLUDSScoreUtil";

    public enum Level {
        POOR(0),
        WEAK(20),
        MEDIUM(40),
        STRONG(60),
        VERY_STRONG(80);
        
        private final int minValue;

        private Level(int i10) {
            this.minValue = i10;
        }

        public int getMinValue() {
            return this.minValue;
        }
    }

    class a extends o {
        a(String str) {
            super(str);
            this.f79464e = Pattern.compile("^[a-z]");
        }
    }

    class b extends r {
        b(String str) {
            super(str);
            this.f79468d = Pattern.compile("^[A-Za-z]");
        }
    }

    class c extends r {

        /* renamed from: h  reason: collision with root package name */
        private final Map<Character, Integer> f79444h;

        c(String str) {
            super(str);
            HashMap hashMap = new HashMap();
            this.f79444h = hashMap;
            this.f79468d = Pattern.compile("^[)!@#$%^&*(]");
            hashMap.put(')', 0);
            hashMap.put('!', 1);
            hashMap.put('@', 2);
            hashMap.put('#', 3);
            hashMap.put('$', 4);
            hashMap.put('%', 5);
            hashMap.put('^', 6);
            hashMap.put(Character.valueOf(y.f92897d), 7);
            hashMap.put('*', 8);
            hashMap.put('(', 9);
        }

        /* access modifiers changed from: protected */
        public int f() {
            int intValue;
            Map<Character, Integer> map;
            StringBuilder sb2;
            int i10;
            int i11 = this.f79469e;
            int i12 = this.f79470f;
            if (i11 != i12 && this.f79444h.get(Character.valueOf(this.f79460a.charAt(i12))).intValue() - this.f79444h.get(Character.valueOf(this.f79460a.charAt(this.f79469e))).intValue() <= 0) {
                intValue = this.f79444h.get(Character.valueOf(this.f79460a.charAt(this.f79470f))).intValue();
                map = this.f79444h;
                sb2 = this.f79460a;
                i10 = this.f79471g;
            } else {
                intValue = this.f79444h.get(Character.valueOf(this.f79460a.charAt(this.f79471g))).intValue();
                map = this.f79444h;
                sb2 = this.f79460a;
                i10 = this.f79470f;
            }
            return intValue - map.get(Character.valueOf(sb2.charAt(i10))).intValue();
        }
    }

    static /* synthetic */ class d {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f79445a;

        /* JADX WARNING: Can't wrap try/catch for region: R(12:0|1|2|3|4|5|6|7|8|9|10|12) */
        /* JADX WARNING: Code restructure failed: missing block: B:13:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                com.tplink.tpm5.util.extensions.PwdLUDSScoreUtil$Level[] r0 = com.tplink.tpm5.util.extensions.PwdLUDSScoreUtil.Level.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f79445a = r0
                com.tplink.tpm5.util.extensions.PwdLUDSScoreUtil$Level r1 = com.tplink.tpm5.util.extensions.PwdLUDSScoreUtil.Level.POOR     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f79445a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.tpm5.util.extensions.PwdLUDSScoreUtil$Level r1 = com.tplink.tpm5.util.extensions.PwdLUDSScoreUtil.Level.WEAK     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f79445a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.tpm5.util.extensions.PwdLUDSScoreUtil$Level r1 = com.tplink.tpm5.util.extensions.PwdLUDSScoreUtil.Level.MEDIUM     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f79445a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.tplink.tpm5.util.extensions.PwdLUDSScoreUtil$Level r1 = com.tplink.tpm5.util.extensions.PwdLUDSScoreUtil.Level.STRONG     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f79445a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.tplink.tpm5.util.extensions.PwdLUDSScoreUtil$Level r1 = com.tplink.tpm5.util.extensions.PwdLUDSScoreUtil.Level.VERY_STRONG     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.util.extensions.PwdLUDSScoreUtil.d.<clinit>():void");
        }
    }

    class e extends n {
        e(String str) {
            super(str);
        }

        public void b(String str) {
            this.f79461b++;
        }

        public int d() {
            return this.f79461b * 4;
        }
    }

    class f extends p {
        f(String str) {
            super(str);
            this.f79465d = Pattern.compile("^[a-z]");
        }
    }

    class g extends n {

        /* renamed from: d  reason: collision with root package name */
        private final Pattern f79446d = Pattern.compile("^[0-9]");

        /* renamed from: e  reason: collision with root package name */
        private boolean f79447e = true;

        g(String str) {
            super(str);
        }

        public void b(String str) {
            if (this.f79446d.matcher(str).matches()) {
                this.f79461b++;
            } else {
                this.f79447e = false;
            }
        }

        public int d() {
            if (this.f79447e) {
                return 0;
            }
            return this.f79461b * 4;
        }

        public void e() {
            super.e();
            this.f79447e = true;
        }
    }

    class h extends n {

        /* renamed from: d  reason: collision with root package name */
        private final Pattern f79448d = Pattern.compile("^[~!#$<>%^<>()'{}=*+\\[\\]\\\\;,./|:?@&\"]");

        h(String str) {
            super(str);
        }

        public void b(String str) {
            if (this.f79448d.matcher(str).matches()) {
                this.f79461b++;
            }
        }

        public int d() {
            return this.f79461b * 6;
        }
    }

    class i extends n {

        /* renamed from: d  reason: collision with root package name */
        private final Pattern f79449d = Pattern.compile("([0-9~!#$<>%^()'{}=*+\\[\\]\\\\;,./|:?@&\"])");

        i(String str) {
            super(str);
        }

        public void b(String str) {
        }

        public int d() {
            if (this.f79460a.length() < 3) {
                return 0;
            }
            String replace = this.f79460a.toString().replace(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR, "");
            if (replace.length() < 3) {
                return 0;
            }
            Matcher matcher = this.f79449d.matcher(replace.substring(1, replace.length() - 1).replace("_", ""));
            for (int i10 = 0; matcher.find(i10); i10 = matcher.end()) {
                this.f79461b++;
            }
            return this.f79461b * 2;
        }
    }

    class j extends n {

        /* renamed from: d  reason: collision with root package name */
        private final Pattern f79450d = Pattern.compile("^[A-Z]");

        /* renamed from: e  reason: collision with root package name */
        private final Pattern f79451e = Pattern.compile("^[a-z]");

        /* renamed from: f  reason: collision with root package name */
        private final Pattern f79452f = Pattern.compile("^[0-9]");

        /* renamed from: g  reason: collision with root package name */
        private final Pattern f79453g = Pattern.compile("^[~!#$<>%^()'{}\\-=*+\\[\\]\\\\;,./|:?@&\"]");

        /* renamed from: h  reason: collision with root package name */
        private boolean f79454h = false;

        /* renamed from: i  reason: collision with root package name */
        private boolean f79455i = false;

        /* renamed from: j  reason: collision with root package name */
        private boolean f79456j = false;

        /* renamed from: k  reason: collision with root package name */
        private boolean f79457k = false;

        /* renamed from: l  reason: collision with root package name */
        private boolean f79458l = false;

        /* renamed from: m  reason: collision with root package name */
        private final int f79459m = 8;

        j(String str) {
            super(str);
        }

        public void b(String str) {
            if (this.f79460a.length() >= 8 && !this.f79454h) {
                this.f79454h = true;
                this.f79461b++;
            }
            if (this.f79450d.matcher(str).matches() && !this.f79455i) {
                this.f79455i = true;
                this.f79461b++;
            }
            if (this.f79451e.matcher(str).matches() && !this.f79456j) {
                this.f79456j = true;
                this.f79461b++;
            }
            if (this.f79452f.matcher(str).matches() && !this.f79457k) {
                this.f79457k = true;
                this.f79461b++;
            }
            if (this.f79453g.matcher(str).matches() && !this.f79458l) {
                this.f79458l = true;
                this.f79461b++;
            }
        }

        public int d() {
            int i10;
            if (this.f79454h && (i10 = this.f79461b) >= 4) {
                return i10 * 2;
            }
            return 0;
        }

        public void e() {
            super.e();
            this.f79454h = false;
            this.f79455i = false;
            this.f79456j = false;
            this.f79457k = false;
            this.f79458l = false;
        }
    }

    class k extends q {
        k(String str) {
            super(str);
            this.f79467e = Pattern.compile("^[A-Za-z _]");
        }
    }

    class l extends n {
        l(String str) {
            super(str);
        }

        public void a(String str) {
            this.f79460a.append(str.toLowerCase());
            b(str);
        }

        public void b(String str) {
        }

        public int d() {
            char[] charArray = this.f79460a.toString().replace(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR, "").toCharArray();
            int length = charArray.length;
            double d10 = 0.0d;
            int i10 = 0;
            for (int i11 = 0; i11 < length; i11++) {
                boolean z10 = false;
                for (int i12 = 0; i12 < length; i12++) {
                    if (charArray[i11] == charArray[i12] && i11 != i12) {
                        d10 += Math.abs(((double) length) / (((double) i12) - ((double) i11)));
                        z10 = true;
                    }
                }
                if (z10) {
                    i10++;
                    int i13 = length - i10;
                    if (i13 != 0) {
                        d10 /= (double) i13;
                    }
                    d10 = Math.ceil(d10);
                }
            }
            int ceil = (int) Math.ceil(d10);
            this.f79461b = ceil;
            return ceil * -1;
        }
    }

    class m extends o {
        m(String str) {
            super(str);
            this.f79464e = Pattern.compile("^[A-Z]");
        }
    }

    private static abstract class n {

        /* renamed from: a  reason: collision with root package name */
        protected StringBuilder f79460a = new StringBuilder();

        /* renamed from: b  reason: collision with root package name */
        protected int f79461b = 0;

        /* renamed from: c  reason: collision with root package name */
        private String f79462c;

        public n(String str) {
            this.f79462c = str;
        }

        public void a(String str) {
            this.f79460a.append(str);
            b(str);
        }

        /* access modifiers changed from: protected */
        public abstract void b(String str);

        public String c() {
            return this.f79462c;
        }

        public abstract int d();

        public void e() {
            this.f79460a = new StringBuilder();
            this.f79461b = 0;
        }
    }

    private static class o extends n {

        /* renamed from: d  reason: collision with root package name */
        private boolean f79463d = false;

        /* renamed from: e  reason: collision with root package name */
        protected Pattern f79464e = Pattern.compile("^[0-9]");

        public o(String str) {
            super(str);
        }

        public void a(String str) {
            if (!MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR.equals(str)) {
                super.a(str);
            }
        }

        public void b(String str) {
            if (!this.f79464e.matcher(str).matches()) {
                this.f79463d = false;
            } else if (this.f79463d) {
                this.f79461b++;
            } else {
                this.f79463d = true;
            }
        }

        public int d() {
            return this.f79461b * 2 * -1;
        }

        public void e() {
            super.e();
            this.f79463d = false;
        }
    }

    private static class p extends n {

        /* renamed from: d  reason: collision with root package name */
        protected Pattern f79465d = Pattern.compile("^[A-Z]");

        public p(String str) {
            super(str);
        }

        public void b(String str) {
            if (this.f79465d.matcher(str).matches()) {
                this.f79461b++;
            }
        }

        public int d() {
            if (this.f79461b == 0) {
                return 0;
            }
            return (this.f79460a.length() - this.f79461b) * 2;
        }
    }

    private static class q extends n {

        /* renamed from: d  reason: collision with root package name */
        private boolean f79466d = true;

        /* renamed from: e  reason: collision with root package name */
        protected Pattern f79467e = Pattern.compile("^[0-9 _]");

        public q(String str) {
            super(str);
        }

        public void b(String str) {
            if (this.f79467e.matcher(str).matches()) {
                this.f79461b++;
            } else {
                this.f79466d = false;
            }
        }

        public int d() {
            if (!this.f79466d) {
                return 0;
            }
            return this.f79461b * -1;
        }

        public void e() {
            super.e();
            this.f79466d = true;
        }
    }

    private static class r extends n {

        /* renamed from: d  reason: collision with root package name */
        protected Pattern f79468d = Pattern.compile("^[0-9]");

        /* renamed from: e  reason: collision with root package name */
        protected int f79469e = -1;

        /* renamed from: f  reason: collision with root package name */
        protected int f79470f = -1;

        /* renamed from: g  reason: collision with root package name */
        protected int f79471g = -1;

        public r(String str) {
            super(str);
        }

        /* JADX WARNING: Code restructure failed: missing block: B:11:0x0032, code lost:
            if (r6 != -1) goto L_0x0035;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void b(java.lang.String r6) {
            /*
                r5 = this;
                java.lang.StringBuilder r0 = r5.f79460a
                int r0 = r0.length()
                r1 = 1
                int r0 = r0 - r1
                r5.f79471g = r0
                java.util.regex.Pattern r0 = r5.f79468d
                java.util.regex.Matcher r6 = r0.matcher(r6)
                boolean r6 = r6.matches()
                if (r6 == 0) goto L_0x0051
                int r6 = r5.f79469e
                r0 = -1
                if (r6 != r0) goto L_0x0022
                int r6 = r5.f79471g
                r5.f79469e = r6
                r5.f79470f = r6
                return
            L_0x0022:
                int r2 = r5.f79470f
                int r3 = r5.f79471g
                int r4 = r3 + -1
                if (r2 != r4) goto L_0x004d
                if (r6 != r2) goto L_0x003f
                int r6 = r5.f()
                if (r6 == r1) goto L_0x003a
                if (r6 != r0) goto L_0x0035
                goto L_0x003a
            L_0x0035:
                int r6 = r5.f79471g
                r5.f79469e = r6
                goto L_0x003c
            L_0x003a:
                int r6 = r5.f79471g
            L_0x003c:
                r5.f79470f = r6
                goto L_0x0051
            L_0x003f:
                int r6 = r5.f()
                if (r6 != r1) goto L_0x0046
                goto L_0x003a
            L_0x0046:
                if (r6 != r0) goto L_0x0035
                int r6 = r5.f79470f
                r5.f79469e = r6
                goto L_0x003a
            L_0x004d:
                r5.f79469e = r3
                r5.f79470f = r3
            L_0x0051:
                int r6 = r5.f79470f
                int r0 = r5.f79469e
                int r6 = r6 - r0
                int r6 = r6 + r1
                r0 = 3
                if (r6 < r0) goto L_0x0062
                int r6 = r6 + -2
                int r0 = r5.f79461b
                if (r6 <= r0) goto L_0x0062
                r5.f79461b = r6
            L_0x0062:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.util.extensions.PwdLUDSScoreUtil.r.b(java.lang.String):void");
        }

        public int d() {
            return this.f79461b * 3 * -1;
        }

        public void e() {
            super.e();
            this.f79469e = -1;
            this.f79470f = -1;
            this.f79471g = -1;
        }

        /* access modifiers changed from: protected */
        public int f() {
            char charAt;
            StringBuilder sb2;
            int i10;
            int i11 = this.f79469e;
            int i12 = this.f79470f;
            if (i11 != i12 && this.f79460a.charAt(i12) - this.f79460a.charAt(this.f79469e) <= 0) {
                charAt = this.f79460a.charAt(this.f79470f);
                sb2 = this.f79460a;
                i10 = this.f79471g;
            } else {
                charAt = this.f79460a.charAt(this.f79471g);
                sb2 = this.f79460a;
                i10 = this.f79470f;
            }
            return charAt - sb2.charAt(i10);
        }
    }

    private PwdLUDSScoreUtil() {
    }

    private static void a(List<n> list) {
        list.add(new a("consecutive_lowercase_letter"));
    }

    private static void b(List<n> list) {
        list.add(new o("consecutive_digit_number"));
    }

    private static void c(List<n> list) {
        list.add(new m("consecutive_uppercase_letter_number"));
    }

    private static void d(List<n> list) {
        list.add(new g("digit_number"));
    }

    private static void e(List<n> list) {
        list.add(new f("lowercase_letter_number"));
    }

    private static void f(List<n> list) {
        list.add(new j("lowest_condition_score"));
    }

    private static void g(List<n> list) {
        list.add(new i("mid_digit_symbol_number"));
    }

    private static void h(List<n> list) {
        list.add(new q("only_has_digit"));
    }

    private static void i(List<n> list) {
        list.add(new k("only_has_letter"));
    }

    private static void j(List<n> list) {
        list.add(new e("password_length"));
    }

    private static void k(List<n> list) {
        list.add(new l("repeat_letter"));
    }

    private static void l(List<n> list) {
        list.add(new b("sequential_letter"));
    }

    private static void m(List<n> list) {
        list.add(new r("sequential_number"));
    }

    private static void n(List<n> list) {
        list.add(new c("sequential_symbol"));
    }

    private static void o(List<n> list) {
        list.add(new h("symbol_number"));
    }

    private static void p(List<n> list) {
        list.add(new p("uppercase_letter_number"));
    }

    private static List<n> q() {
        ArrayList arrayList = new ArrayList();
        j(arrayList);
        p(arrayList);
        e(arrayList);
        d(arrayList);
        o(arrayList);
        g(arrayList);
        f(arrayList);
        i(arrayList);
        h(arrayList);
        k(arrayList);
        c(arrayList);
        a(arrayList);
        b(arrayList);
        l(arrayList);
        m(arrayList);
        n(arrayList);
        return arrayList;
    }

    public static Level r(String str) {
        return u(q(), str);
    }

    public static int s(Level level) {
        int i10 = d.f79445a[level.ordinal()];
        return i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? R.string.password_strength_very_strong : R.string.homecare_scan_pwd_strength_result_high : R.string.security_scan_pwd_strength_result_medium : R.string.network_client_signal_weak : R.string.password_strength_poor;
    }

    private static Level t(int i10) {
        Level level = Level.VERY_STRONG;
        if (i10 >= level.getMinValue()) {
            return level;
        }
        Level level2 = Level.STRONG;
        if (i10 >= level2.getMinValue()) {
            return level2;
        }
        Level level3 = Level.MEDIUM;
        if (i10 >= level3.getMinValue()) {
            return level3;
        }
        Level level4 = Level.WEAK;
        return i10 >= level4.getMinValue() ? level4 : Level.POOR;
    }

    private static Level u(List<n> list, String str) {
        for (n e10 : list) {
            e10.e();
        }
        int i10 = 0;
        for (int i11 = 0; i11 < str.length(); i11++) {
            for (n a10 : list) {
                a10.a(String.valueOf(str.charAt(i11)));
            }
        }
        for (n d10 : list) {
            i10 += d10.d();
        }
        return t(i10);
    }
}
