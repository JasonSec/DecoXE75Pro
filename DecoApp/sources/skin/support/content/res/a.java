package skin.support.content.res;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.text.TextUtils;
import androidx.annotation.ColorRes;
import hq.d;
import org.json.JSONException;
import org.json.JSONObject;
import skin.support.exception.SkinCompatException;

public final class a {

    /* renamed from: o  reason: collision with root package name */
    private static final String f103931o = "ColorState";

    /* renamed from: a  reason: collision with root package name */
    boolean f103932a;

    /* renamed from: b  reason: collision with root package name */
    String f103933b;

    /* renamed from: c  reason: collision with root package name */
    String f103934c;

    /* renamed from: d  reason: collision with root package name */
    String f103935d;

    /* renamed from: e  reason: collision with root package name */
    String f103936e;

    /* renamed from: f  reason: collision with root package name */
    String f103937f;

    /* renamed from: g  reason: collision with root package name */
    String f103938g;

    /* renamed from: h  reason: collision with root package name */
    String f103939h;

    /* renamed from: i  reason: collision with root package name */
    String f103940i;

    /* renamed from: j  reason: collision with root package name */
    String f103941j;

    /* renamed from: k  reason: collision with root package name */
    String f103942k;

    /* renamed from: l  reason: collision with root package name */
    String f103943l;

    /* renamed from: m  reason: collision with root package name */
    String f103944m;

    /* renamed from: n  reason: collision with root package name */
    String f103945n;

    /* renamed from: skin.support.content.res.a$a  reason: collision with other inner class name */
    public static class C0745a {

        /* renamed from: a  reason: collision with root package name */
        String f103946a;

        /* renamed from: b  reason: collision with root package name */
        String f103947b;

        /* renamed from: c  reason: collision with root package name */
        String f103948c;

        /* renamed from: d  reason: collision with root package name */
        String f103949d;

        /* renamed from: e  reason: collision with root package name */
        String f103950e;

        /* renamed from: f  reason: collision with root package name */
        String f103951f;

        /* renamed from: g  reason: collision with root package name */
        String f103952g;

        /* renamed from: h  reason: collision with root package name */
        String f103953h;

        /* renamed from: i  reason: collision with root package name */
        String f103954i;

        /* renamed from: j  reason: collision with root package name */
        String f103955j;

        /* renamed from: k  reason: collision with root package name */
        String f103956k;

        /* renamed from: l  reason: collision with root package name */
        String f103957l;

        public C0745a() {
        }

        public C0745a(a aVar) {
            this.f103946a = aVar.f103934c;
            this.f103947b = aVar.f103935d;
            this.f103948c = aVar.f103936e;
            this.f103949d = aVar.f103937f;
            this.f103950e = aVar.f103938g;
            this.f103951f = aVar.f103939h;
            this.f103952g = aVar.f103940i;
            this.f103953h = aVar.f103941j;
            this.f103954i = aVar.f103942k;
            this.f103955j = aVar.f103943l;
            this.f103956k = aVar.f103944m;
            this.f103957l = aVar.f103945n;
        }

        public a a() {
            if (!TextUtils.isEmpty(this.f103957l)) {
                return new a(this.f103946a, this.f103947b, this.f103948c, this.f103949d, this.f103950e, this.f103951f, this.f103952g, this.f103953h, this.f103954i, this.f103955j, this.f103956k, this.f103957l);
            }
            throw new SkinCompatException("Default color can not empty!");
        }

        public C0745a b(Context context, @ColorRes int i10) {
            this.f103953h = context.getResources().getResourceEntryName(i10);
            return this;
        }

        public C0745a c(String str) {
            if (a.a("colorAccelerated", str)) {
                this.f103953h = str;
            }
            return this;
        }

        public C0745a d(Context context, @ColorRes int i10) {
            this.f103952g = context.getResources().getResourceEntryName(i10);
            return this;
        }

        public C0745a e(String str) {
            if (a.a("colorActivated", str)) {
                this.f103952g = str;
            }
            return this;
        }

        public C0745a f(Context context, @ColorRes int i10) {
            this.f103951f = context.getResources().getResourceEntryName(i10);
            return this;
        }

        public C0745a g(String str) {
            if (a.a("colorChecked", str)) {
                this.f103951f = str;
            }
            return this;
        }

        public C0745a h(Context context, @ColorRes int i10) {
            this.f103957l = context.getResources().getResourceEntryName(i10);
            return this;
        }

        public C0745a i(String str) {
            if (a.a("colorDefault", str)) {
                this.f103957l = str;
            }
            return this;
        }

        public C0745a j(Context context, @ColorRes int i10) {
            this.f103955j = context.getResources().getResourceEntryName(i10);
            return this;
        }

        public C0745a k(String str) {
            if (a.a("colorDragCanAccept", str)) {
                this.f103955j = str;
            }
            return this;
        }

        public C0745a l(Context context, @ColorRes int i10) {
            this.f103956k = context.getResources().getResourceEntryName(i10);
            return this;
        }

        public C0745a m(String str) {
            if (a.a("colorDragHovered", str)) {
                this.f103956k = str;
            }
            return this;
        }

        public C0745a n(Context context, @ColorRes int i10) {
            this.f103949d = context.getResources().getResourceEntryName(i10);
            return this;
        }

        public C0745a o(String str) {
            if (a.a("colorEnabled", str)) {
                this.f103949d = str;
            }
            return this;
        }

        public C0745a p(Context context, @ColorRes int i10) {
            this.f103948c = context.getResources().getResourceEntryName(i10);
            return this;
        }

        public C0745a q(String str) {
            if (a.a("colorFocused", str)) {
                this.f103948c = str;
            }
            return this;
        }

        public C0745a r(Context context, @ColorRes int i10) {
            this.f103954i = context.getResources().getResourceEntryName(i10);
            return this;
        }

        public C0745a s(String str) {
            if (a.a("colorHovered", str)) {
                this.f103954i = str;
            }
            return this;
        }

        public C0745a t(Context context, @ColorRes int i10) {
            this.f103950e = context.getResources().getResourceEntryName(i10);
            return this;
        }

        public C0745a u(String str) {
            if (a.a("colorPressed", str)) {
                this.f103950e = str;
            }
            return this;
        }

        public C0745a v(Context context, @ColorRes int i10) {
            this.f103947b = context.getResources().getResourceEntryName(i10);
            return this;
        }

        public C0745a w(String str) {
            if (a.a("colorSelected", str)) {
                this.f103947b = str;
            }
            return this;
        }

        public C0745a x(Context context, @ColorRes int i10) {
            this.f103946a = context.getResources().getResourceEntryName(i10);
            return this;
        }

        public C0745a y(String str) {
            if (a.a("colorWindowFocused", str)) {
                this.f103946a = str;
            }
            return this;
        }
    }

    a(String str, String str2) {
        this.f103933b = str;
        this.f103945n = str2;
        this.f103932a = true;
        if (!str2.startsWith("#")) {
            throw new SkinCompatException("Default color cannot be a reference, when only default color is available!");
        }
    }

    a(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12) {
        this.f103934c = str;
        this.f103935d = str2;
        this.f103936e = str3;
        this.f103937f = str4;
        this.f103938g = str5;
        this.f103939h = str6;
        this.f103940i = str7;
        this.f103941j = str8;
        this.f103942k = str9;
        this.f103943l = str10;
        this.f103944m = str11;
        this.f103945n = str12;
        boolean z10 = TextUtils.isEmpty(str) && TextUtils.isEmpty(str2) && TextUtils.isEmpty(str3) && TextUtils.isEmpty(str4) && TextUtils.isEmpty(str5) && TextUtils.isEmpty(str6) && TextUtils.isEmpty(str7) && TextUtils.isEmpty(str8) && TextUtils.isEmpty(str9) && TextUtils.isEmpty(str10) && TextUtils.isEmpty(str11);
        this.f103932a = z10;
        if (z10 && !str12.startsWith("#")) {
            throw new SkinCompatException("Default color cannot be a reference, when only default color is available!");
        }
    }

    static boolean a(String str, String str2) {
        boolean z10 = !TextUtils.isEmpty(str2) && (!str2.startsWith("#") || str2.length() == 7 || str2.length() == 9);
        if (d.f98779a && !z10) {
            d.c(f103931o, "Invalid color -> " + str + kl.a.f87086c + str2);
        }
        return z10;
    }

    static a b(JSONObject jSONObject) {
        if (!jSONObject.has("colorName") || !jSONObject.has("colorDefault") || !jSONObject.has("onlyDefaultColor")) {
            return null;
        }
        try {
            boolean z10 = jSONObject.getBoolean("onlyDefaultColor");
            String string = jSONObject.getString("colorName");
            String string2 = jSONObject.getString("colorDefault");
            if (z10) {
                return new a(string, string2);
            }
            C0745a aVar = new C0745a();
            aVar.i(string2);
            if (jSONObject.has("colorWindowFocused")) {
                aVar.y(jSONObject.getString("colorWindowFocused"));
            }
            if (jSONObject.has("colorSelected")) {
                aVar.w(jSONObject.getString("colorSelected"));
            }
            if (jSONObject.has("colorFocused")) {
                aVar.q(jSONObject.getString("colorFocused"));
            }
            if (jSONObject.has("colorEnabled")) {
                aVar.o(jSONObject.getString("colorEnabled"));
            }
            if (jSONObject.has("colorPressed")) {
                aVar.u(jSONObject.getString("colorPressed"));
            }
            if (jSONObject.has("colorChecked")) {
                aVar.g(jSONObject.getString("colorChecked"));
            }
            if (jSONObject.has("colorActivated")) {
                aVar.e(jSONObject.getString("colorActivated"));
            }
            if (jSONObject.has("colorAccelerated")) {
                aVar.c(jSONObject.getString("colorAccelerated"));
            }
            if (jSONObject.has("colorHovered")) {
                aVar.s(jSONObject.getString("colorHovered"));
            }
            if (jSONObject.has("colorDragCanAccept")) {
                aVar.k(jSONObject.getString("colorDragCanAccept"));
            }
            if (jSONObject.has("colorDragHovered")) {
                aVar.m(jSONObject.getString("colorDragHovered"));
            }
            a a10 = aVar.a();
            a10.f103933b = string;
            return a10;
        } catch (JSONException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    private String o(String str) {
        if (str.startsWith("#")) {
            return str;
        }
        a r10 = j.n().r(str);
        if (r10 == null) {
            return null;
        }
        if (r10.q()) {
            return r10.f103945n;
        }
        if (!d.f98779a) {
            return null;
        }
        d.c(f103931o, str + " cannot reference " + r10.f103933b);
        return null;
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(31:0|(3:2|3|(30:5|6|9|(3:11|12|(2:14|15))|16|(3:19|20|(2:22|23))|24|(3:27|28|(2:30|31))|32|(3:35|36|(2:38|39))|40|(3:43|44|(2:46|47))|48|(3:51|52|(2:54|55))|56|(3:59|60|(2:62|63))|64|(3:67|68|(2:70|71))|72|(3:75|76|(2:78|79))|80|(3:83|84|(2:86|87))|88|89|(1:91)|92|(1:94)|103|95|96))|7|9|(0)|16|(0)|24|(0)|32|(0)|40|(0)|48|(0)|56|(0)|64|(0)|72|(0)|80|(0)|88|89|(0)|92|(0)|103|95|96) */
    /* JADX WARNING: Code restructure failed: missing block: B:100:0x01f3, code lost:
        hq.d.c(f103931o, r7.f103933b + " parse failure.");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:101:0x020b, code lost:
        skin.support.content.res.j.n().B(r7.f103933b);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:102:0x0215, code lost:
        return null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:99:0x01f1, code lost:
        if (hq.d.f98779a != false) goto L_0x01f3;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:88:0x01ae */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x003a A[SYNTHETIC, Splitter:B:11:0x003a] */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0060 A[SYNTHETIC, Splitter:B:19:0x0060] */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0086 A[SYNTHETIC, Splitter:B:27:0x0086] */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00ac A[SYNTHETIC, Splitter:B:35:0x00ac] */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x00d2 A[SYNTHETIC, Splitter:B:43:0x00d2] */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x00f8 A[SYNTHETIC, Splitter:B:51:0x00f8] */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x011e A[SYNTHETIC, Splitter:B:59:0x011e] */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x0144 A[SYNTHETIC, Splitter:B:67:0x0144] */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x016a A[SYNTHETIC, Splitter:B:75:0x016a] */
    /* JADX WARNING: Removed duplicated region for block: B:83:0x0190 A[SYNTHETIC, Splitter:B:83:0x0190] */
    /* JADX WARNING: Removed duplicated region for block: B:91:0x01ba A[Catch:{ Exception -> 0x01ef }] */
    /* JADX WARNING: Removed duplicated region for block: B:94:0x01d2 A[Catch:{ Exception -> 0x01ef }, LOOP:0: B:93:0x01d0->B:94:0x01d2, LOOP_END] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private android.content.res.ColorStateList s() {
        /*
            r7 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.lang.String r2 = r7.f103934c
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            r3 = 0
            if (r2 != 0) goto L_0x0031
            java.lang.String r2 = r7.f103934c     // Catch:{ Exception -> 0x0031 }
            java.lang.String r2 = r7.o(r2)     // Catch:{ Exception -> 0x0031 }
            boolean r4 = android.text.TextUtils.isEmpty(r2)     // Catch:{ Exception -> 0x0031 }
            if (r4 != 0) goto L_0x0031
            int r2 = android.graphics.Color.parseColor(r2)     // Catch:{ Exception -> 0x0031 }
            int[] r4 = skin.support.content.res.i.f103978d     // Catch:{ Exception -> 0x0031 }
            r0.add(r4)     // Catch:{ Exception -> 0x0031 }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ Exception -> 0x0031 }
            r1.add(r2)     // Catch:{ Exception -> 0x0031 }
            r2 = 1
            goto L_0x0032
        L_0x0031:
            r2 = r3
        L_0x0032:
            java.lang.String r4 = r7.f103935d
            boolean r4 = android.text.TextUtils.isEmpty(r4)
            if (r4 != 0) goto L_0x0058
            java.lang.String r4 = r7.f103935d     // Catch:{ Exception -> 0x0058 }
            java.lang.String r4 = r7.o(r4)     // Catch:{ Exception -> 0x0058 }
            boolean r5 = android.text.TextUtils.isEmpty(r4)     // Catch:{ Exception -> 0x0058 }
            if (r5 != 0) goto L_0x0058
            int r4 = android.graphics.Color.parseColor(r4)     // Catch:{ Exception -> 0x0058 }
            int[] r5 = skin.support.content.res.i.f103987m     // Catch:{ Exception -> 0x0058 }
            r0.add(r5)     // Catch:{ Exception -> 0x0058 }
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch:{ Exception -> 0x0058 }
            r1.add(r4)     // Catch:{ Exception -> 0x0058 }
            int r2 = r2 + 1
        L_0x0058:
            java.lang.String r4 = r7.f103936e
            boolean r4 = android.text.TextUtils.isEmpty(r4)
            if (r4 != 0) goto L_0x007e
            java.lang.String r4 = r7.f103936e     // Catch:{ Exception -> 0x007e }
            java.lang.String r4 = r7.o(r4)     // Catch:{ Exception -> 0x007e }
            boolean r5 = android.text.TextUtils.isEmpty(r4)     // Catch:{ Exception -> 0x007e }
            if (r5 != 0) goto L_0x007e
            int r4 = android.graphics.Color.parseColor(r4)     // Catch:{ Exception -> 0x007e }
            int[] r5 = skin.support.content.res.i.f103979e     // Catch:{ Exception -> 0x007e }
            r0.add(r5)     // Catch:{ Exception -> 0x007e }
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch:{ Exception -> 0x007e }
            r1.add(r4)     // Catch:{ Exception -> 0x007e }
            int r2 = r2 + 1
        L_0x007e:
            java.lang.String r4 = r7.f103937f
            boolean r4 = android.text.TextUtils.isEmpty(r4)
            if (r4 != 0) goto L_0x00a4
            java.lang.String r4 = r7.f103937f     // Catch:{ Exception -> 0x00a4 }
            java.lang.String r4 = r7.o(r4)     // Catch:{ Exception -> 0x00a4 }
            boolean r5 = android.text.TextUtils.isEmpty(r4)     // Catch:{ Exception -> 0x00a4 }
            if (r5 != 0) goto L_0x00a4
            int r4 = android.graphics.Color.parseColor(r4)     // Catch:{ Exception -> 0x00a4 }
            int[] r5 = skin.support.content.res.i.f103977c     // Catch:{ Exception -> 0x00a4 }
            r0.add(r5)     // Catch:{ Exception -> 0x00a4 }
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch:{ Exception -> 0x00a4 }
            r1.add(r4)     // Catch:{ Exception -> 0x00a4 }
            int r2 = r2 + 1
        L_0x00a4:
            java.lang.String r4 = r7.f103938g
            boolean r4 = android.text.TextUtils.isEmpty(r4)
            if (r4 != 0) goto L_0x00ca
            java.lang.String r4 = r7.f103938g     // Catch:{ Exception -> 0x00ca }
            java.lang.String r4 = r7.o(r4)     // Catch:{ Exception -> 0x00ca }
            boolean r5 = android.text.TextUtils.isEmpty(r4)     // Catch:{ Exception -> 0x00ca }
            if (r5 != 0) goto L_0x00ca
            int r4 = android.graphics.Color.parseColor(r4)     // Catch:{ Exception -> 0x00ca }
            int[] r5 = skin.support.content.res.i.f103985k     // Catch:{ Exception -> 0x00ca }
            r0.add(r5)     // Catch:{ Exception -> 0x00ca }
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch:{ Exception -> 0x00ca }
            r1.add(r4)     // Catch:{ Exception -> 0x00ca }
            int r2 = r2 + 1
        L_0x00ca:
            java.lang.String r4 = r7.f103939h
            boolean r4 = android.text.TextUtils.isEmpty(r4)
            if (r4 != 0) goto L_0x00f0
            java.lang.String r4 = r7.f103939h     // Catch:{ Exception -> 0x00f0 }
            java.lang.String r4 = r7.o(r4)     // Catch:{ Exception -> 0x00f0 }
            boolean r5 = android.text.TextUtils.isEmpty(r4)     // Catch:{ Exception -> 0x00f0 }
            if (r5 != 0) goto L_0x00f0
            int r4 = android.graphics.Color.parseColor(r4)     // Catch:{ Exception -> 0x00f0 }
            int[] r5 = skin.support.content.res.i.f103986l     // Catch:{ Exception -> 0x00f0 }
            r0.add(r5)     // Catch:{ Exception -> 0x00f0 }
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch:{ Exception -> 0x00f0 }
            r1.add(r4)     // Catch:{ Exception -> 0x00f0 }
            int r2 = r2 + 1
        L_0x00f0:
            java.lang.String r4 = r7.f103940i
            boolean r4 = android.text.TextUtils.isEmpty(r4)
            if (r4 != 0) goto L_0x0116
            java.lang.String r4 = r7.f103940i     // Catch:{ Exception -> 0x0116 }
            java.lang.String r4 = r7.o(r4)     // Catch:{ Exception -> 0x0116 }
            boolean r5 = android.text.TextUtils.isEmpty(r4)     // Catch:{ Exception -> 0x0116 }
            if (r5 != 0) goto L_0x0116
            int r4 = android.graphics.Color.parseColor(r4)     // Catch:{ Exception -> 0x0116 }
            int[] r5 = skin.support.content.res.i.f103980f     // Catch:{ Exception -> 0x0116 }
            r0.add(r5)     // Catch:{ Exception -> 0x0116 }
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch:{ Exception -> 0x0116 }
            r1.add(r4)     // Catch:{ Exception -> 0x0116 }
            int r2 = r2 + 1
        L_0x0116:
            java.lang.String r4 = r7.f103941j
            boolean r4 = android.text.TextUtils.isEmpty(r4)
            if (r4 != 0) goto L_0x013c
            java.lang.String r4 = r7.f103941j     // Catch:{ Exception -> 0x013c }
            java.lang.String r4 = r7.o(r4)     // Catch:{ Exception -> 0x013c }
            boolean r5 = android.text.TextUtils.isEmpty(r4)     // Catch:{ Exception -> 0x013c }
            if (r5 != 0) goto L_0x013c
            int r4 = android.graphics.Color.parseColor(r4)     // Catch:{ Exception -> 0x013c }
            int[] r5 = skin.support.content.res.i.f103981g     // Catch:{ Exception -> 0x013c }
            r0.add(r5)     // Catch:{ Exception -> 0x013c }
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch:{ Exception -> 0x013c }
            r1.add(r4)     // Catch:{ Exception -> 0x013c }
            int r2 = r2 + 1
        L_0x013c:
            java.lang.String r4 = r7.f103942k
            boolean r4 = android.text.TextUtils.isEmpty(r4)
            if (r4 != 0) goto L_0x0162
            java.lang.String r4 = r7.f103942k     // Catch:{ Exception -> 0x0162 }
            java.lang.String r4 = r7.o(r4)     // Catch:{ Exception -> 0x0162 }
            boolean r5 = android.text.TextUtils.isEmpty(r4)     // Catch:{ Exception -> 0x0162 }
            if (r5 != 0) goto L_0x0162
            int r4 = android.graphics.Color.parseColor(r4)     // Catch:{ Exception -> 0x0162 }
            int[] r5 = skin.support.content.res.i.f103982h     // Catch:{ Exception -> 0x0162 }
            r0.add(r5)     // Catch:{ Exception -> 0x0162 }
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch:{ Exception -> 0x0162 }
            r1.add(r4)     // Catch:{ Exception -> 0x0162 }
            int r2 = r2 + 1
        L_0x0162:
            java.lang.String r4 = r7.f103943l
            boolean r4 = android.text.TextUtils.isEmpty(r4)
            if (r4 != 0) goto L_0x0188
            java.lang.String r4 = r7.f103943l     // Catch:{ Exception -> 0x0188 }
            java.lang.String r4 = r7.o(r4)     // Catch:{ Exception -> 0x0188 }
            boolean r5 = android.text.TextUtils.isEmpty(r4)     // Catch:{ Exception -> 0x0188 }
            if (r5 != 0) goto L_0x0188
            int r4 = android.graphics.Color.parseColor(r4)     // Catch:{ Exception -> 0x0188 }
            int[] r5 = skin.support.content.res.i.f103983i     // Catch:{ Exception -> 0x0188 }
            r0.add(r5)     // Catch:{ Exception -> 0x0188 }
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch:{ Exception -> 0x0188 }
            r1.add(r4)     // Catch:{ Exception -> 0x0188 }
            int r2 = r2 + 1
        L_0x0188:
            java.lang.String r4 = r7.f103944m
            boolean r4 = android.text.TextUtils.isEmpty(r4)
            if (r4 != 0) goto L_0x01ae
            java.lang.String r4 = r7.f103944m     // Catch:{ Exception -> 0x01ae }
            java.lang.String r4 = r7.o(r4)     // Catch:{ Exception -> 0x01ae }
            boolean r5 = android.text.TextUtils.isEmpty(r4)     // Catch:{ Exception -> 0x01ae }
            if (r5 != 0) goto L_0x01ae
            int r4 = android.graphics.Color.parseColor(r4)     // Catch:{ Exception -> 0x01ae }
            int[] r5 = skin.support.content.res.i.f103984j     // Catch:{ Exception -> 0x01ae }
            r0.add(r5)     // Catch:{ Exception -> 0x01ae }
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch:{ Exception -> 0x01ae }
            r1.add(r4)     // Catch:{ Exception -> 0x01ae }
            int r2 = r2 + 1
        L_0x01ae:
            java.lang.String r4 = r7.f103945n     // Catch:{ Exception -> 0x01ef }
            java.lang.String r4 = r7.o(r4)     // Catch:{ Exception -> 0x01ef }
            boolean r5 = android.text.TextUtils.isEmpty(r4)     // Catch:{ Exception -> 0x01ef }
            if (r5 != 0) goto L_0x01cc
            int r4 = android.graphics.Color.parseColor(r4)     // Catch:{ Exception -> 0x01ef }
            int[] r5 = skin.support.content.res.i.f103989o     // Catch:{ Exception -> 0x01ef }
            r0.add(r5)     // Catch:{ Exception -> 0x01ef }
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch:{ Exception -> 0x01ef }
            r1.add(r4)     // Catch:{ Exception -> 0x01ef }
            int r2 = r2 + 1
        L_0x01cc:
            int[][] r4 = new int[r2][]     // Catch:{ Exception -> 0x01ef }
            int[] r5 = new int[r2]     // Catch:{ Exception -> 0x01ef }
        L_0x01d0:
            if (r3 >= r2) goto L_0x01e9
            java.lang.Object r6 = r0.get(r3)     // Catch:{ Exception -> 0x01ef }
            int[] r6 = (int[]) r6     // Catch:{ Exception -> 0x01ef }
            r4[r3] = r6     // Catch:{ Exception -> 0x01ef }
            java.lang.Object r6 = r1.get(r3)     // Catch:{ Exception -> 0x01ef }
            java.lang.Integer r6 = (java.lang.Integer) r6     // Catch:{ Exception -> 0x01ef }
            int r6 = r6.intValue()     // Catch:{ Exception -> 0x01ef }
            r5[r3] = r6     // Catch:{ Exception -> 0x01ef }
            int r3 = r3 + 1
            goto L_0x01d0
        L_0x01e9:
            android.content.res.ColorStateList r0 = new android.content.res.ColorStateList     // Catch:{ Exception -> 0x01ef }
            r0.<init>(r4, r5)     // Catch:{ Exception -> 0x01ef }
            return r0
        L_0x01ef:
            boolean r0 = hq.d.f98779a
            if (r0 == 0) goto L_0x020b
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r7.f103933b
            r0.append(r1)
            java.lang.String r1 = " parse failure."
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "ColorState"
            hq.d.c(r1, r0)
        L_0x020b:
            skin.support.content.res.j r0 = skin.support.content.res.j.n()
            java.lang.String r1 = r7.f103933b
            r0.B(r1)
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: skin.support.content.res.a.s():android.content.res.ColorStateList");
    }

    static JSONObject t(a aVar) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        (aVar.f103932a ? jSONObject.putOpt("colorName", aVar.f103933b) : jSONObject.putOpt("colorName", aVar.f103933b).putOpt("colorWindowFocused", aVar.f103934c).putOpt("colorSelected", aVar.f103935d).putOpt("colorFocused", aVar.f103936e).putOpt("colorEnabled", aVar.f103937f).putOpt("colorPressed", aVar.f103938g).putOpt("colorChecked", aVar.f103939h).putOpt("colorActivated", aVar.f103940i).putOpt("colorAccelerated", aVar.f103941j).putOpt("colorHovered", aVar.f103942k).putOpt("colorDragCanAccept", aVar.f103943l).putOpt("colorDragHovered", aVar.f103944m)).putOpt("colorDefault", aVar.f103945n).putOpt("onlyDefaultColor", Boolean.valueOf(aVar.f103932a));
        return jSONObject;
    }

    public String c() {
        return this.f103941j;
    }

    public String d() {
        return this.f103940i;
    }

    public String e() {
        return this.f103939h;
    }

    public String f() {
        return this.f103945n;
    }

    public String g() {
        return this.f103943l;
    }

    public String h() {
        return this.f103944m;
    }

    public String i() {
        return this.f103937f;
    }

    public String j() {
        return this.f103936e;
    }

    public String k() {
        return this.f103942k;
    }

    public String l() {
        return this.f103933b;
    }

    public String m() {
        return this.f103938g;
    }

    public String n() {
        return this.f103935d;
    }

    public String p() {
        return this.f103934c;
    }

    public boolean q() {
        return this.f103932a;
    }

    /* access modifiers changed from: package-private */
    public ColorStateList r() {
        return this.f103932a ? ColorStateList.valueOf(Color.parseColor(this.f103945n)) : s();
    }
}
