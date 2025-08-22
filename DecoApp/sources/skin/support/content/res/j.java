package skin.support.content.res;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;
import hq.a;
import hq.c;
import hq.d;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.WeakHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class j {

    /* renamed from: i  reason: collision with root package name */
    private static final String f103991i = "SkinCompatUserThemeManager";

    /* renamed from: j  reason: collision with root package name */
    private static final String f103992j = "type";

    /* renamed from: k  reason: collision with root package name */
    private static final String f103993k = "color";

    /* renamed from: l  reason: collision with root package name */
    private static final String f103994l = "drawable";

    /* renamed from: m  reason: collision with root package name */
    private static final String f103995m = "drawableName";

    /* renamed from: n  reason: collision with root package name */
    private static final String f103996n = "drawablePathAndAngle";

    /* renamed from: o  reason: collision with root package name */
    private static final j f103997o = new j();

    /* renamed from: a  reason: collision with root package name */
    private final HashMap<String, a> f103998a = new HashMap<>();

    /* renamed from: b  reason: collision with root package name */
    private final Object f103999b = new Object();

    /* renamed from: c  reason: collision with root package name */
    private final WeakHashMap<Integer, WeakReference<ColorStateList>> f104000c = new WeakHashMap<>();

    /* renamed from: d  reason: collision with root package name */
    private boolean f104001d;

    /* renamed from: e  reason: collision with root package name */
    private final HashMap<String, String> f104002e = new HashMap<>();

    /* renamed from: f  reason: collision with root package name */
    private final Object f104003f = new Object();

    /* renamed from: g  reason: collision with root package name */
    private final WeakHashMap<Integer, WeakReference<Drawable>> f104004g = new WeakHashMap<>();

    /* renamed from: h  reason: collision with root package name */
    private boolean f104005h;

    private j() {
        try {
            E();
        } catch (JSONException e10) {
            this.f103998a.clear();
            this.f104002e.clear();
            if (d.f98779a) {
                d.c(f103991i, "startLoadFromSharedPreferences error: " + e10);
            }
        }
    }

    private void C(@DrawableRes int i10) {
        synchronized (this.f104003f) {
            this.f104004g.remove(Integer.valueOf(i10));
        }
    }

    private void E() throws JSONException {
        String e10 = c.b().e();
        if (!TextUtils.isEmpty(e10)) {
            JSONArray jSONArray = new JSONArray(e10);
            if (d.f98779a) {
                d.c(f103991i, "startLoadFromSharedPreferences: " + jSONArray.toString());
            }
            int length = jSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i10);
                if (jSONObject.has("type")) {
                    String string = jSONObject.getString("type");
                    if ("color".equals(string)) {
                        a b10 = a.b(jSONObject);
                        if (b10 != null) {
                            this.f103998a.put(b10.f103933b, b10);
                        }
                    } else if ("drawable".equals(string)) {
                        String string2 = jSONObject.getString(f103995m);
                        String string3 = jSONObject.getString(f103996n);
                        if (!TextUtils.isEmpty(string2) && !TextUtils.isEmpty(string3)) {
                            this.f104002e.put(string2, string3);
                        }
                    }
                }
            }
        }
        this.f104001d = this.f103998a.isEmpty();
        this.f104005h = this.f104002e.isEmpty();
    }

    private void c(@ColorRes int i10, ColorStateList colorStateList) {
        if (colorStateList != null) {
            synchronized (this.f103999b) {
                this.f104000c.put(Integer.valueOf(i10), new WeakReference(colorStateList));
            }
        }
    }

    private void f(@DrawableRes int i10, Drawable drawable) {
        if (drawable != null) {
            synchronized (this.f104003f) {
                this.f104004g.put(Integer.valueOf(i10), new WeakReference(drawable));
            }
        }
    }

    private static boolean h(String str) {
        boolean z10 = !TextUtils.isEmpty(str) && new File(str).exists();
        if (d.f98779a && !z10) {
            d.c(f103991i, "Invalid drawable path : " + str);
        }
        return z10;
    }

    private void j() {
        synchronized (this.f103999b) {
            this.f104000c.clear();
        }
    }

    private void l() {
        synchronized (this.f104003f) {
            this.f104004g.clear();
        }
    }

    public static j n() {
        return f103997o;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0025, code lost:
        return null;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private android.content.res.ColorStateList o(@androidx.annotation.ColorRes int r4) {
        /*
            r3 = this;
            java.lang.Object r0 = r3.f103999b
            monitor-enter(r0)
            java.util.WeakHashMap<java.lang.Integer, java.lang.ref.WeakReference<android.content.res.ColorStateList>> r1 = r3.f104000c     // Catch:{ all -> 0x0027 }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r4)     // Catch:{ all -> 0x0027 }
            java.lang.Object r1 = r1.get(r2)     // Catch:{ all -> 0x0027 }
            java.lang.ref.WeakReference r1 = (java.lang.ref.WeakReference) r1     // Catch:{ all -> 0x0027 }
            if (r1 == 0) goto L_0x0024
            java.lang.Object r1 = r1.get()     // Catch:{ all -> 0x0027 }
            android.content.res.ColorStateList r1 = (android.content.res.ColorStateList) r1     // Catch:{ all -> 0x0027 }
            if (r1 == 0) goto L_0x001b
            monitor-exit(r0)     // Catch:{ all -> 0x0027 }
            return r1
        L_0x001b:
            java.util.WeakHashMap<java.lang.Integer, java.lang.ref.WeakReference<android.content.res.ColorStateList>> r1 = r3.f104000c     // Catch:{ all -> 0x0027 }
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch:{ all -> 0x0027 }
            r1.remove(r4)     // Catch:{ all -> 0x0027 }
        L_0x0024:
            monitor-exit(r0)     // Catch:{ all -> 0x0027 }
            r4 = 0
            return r4
        L_0x0027:
            r4 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x0027 }
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: skin.support.content.res.j.o(int):android.content.res.ColorStateList");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0025, code lost:
        return null;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private android.graphics.drawable.Drawable p(@androidx.annotation.DrawableRes int r4) {
        /*
            r3 = this;
            java.lang.Object r0 = r3.f104003f
            monitor-enter(r0)
            java.util.WeakHashMap<java.lang.Integer, java.lang.ref.WeakReference<android.graphics.drawable.Drawable>> r1 = r3.f104004g     // Catch:{ all -> 0x0027 }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r4)     // Catch:{ all -> 0x0027 }
            java.lang.Object r1 = r1.get(r2)     // Catch:{ all -> 0x0027 }
            java.lang.ref.WeakReference r1 = (java.lang.ref.WeakReference) r1     // Catch:{ all -> 0x0027 }
            if (r1 == 0) goto L_0x0024
            java.lang.Object r1 = r1.get()     // Catch:{ all -> 0x0027 }
            android.graphics.drawable.Drawable r1 = (android.graphics.drawable.Drawable) r1     // Catch:{ all -> 0x0027 }
            if (r1 == 0) goto L_0x001b
            monitor-exit(r0)     // Catch:{ all -> 0x0027 }
            return r1
        L_0x001b:
            java.util.WeakHashMap<java.lang.Integer, java.lang.ref.WeakReference<android.graphics.drawable.Drawable>> r1 = r3.f104004g     // Catch:{ all -> 0x0027 }
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch:{ all -> 0x0027 }
            r1.remove(r4)     // Catch:{ all -> 0x0027 }
        L_0x0024:
            monitor-exit(r0)     // Catch:{ all -> 0x0027 }
            r4 = 0
            return r4
        L_0x0027:
            r4 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x0027 }
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: skin.support.content.res.j.p(int):android.graphics.drawable.Drawable");
    }

    private String w(int i10, String str) {
        Context j10 = skin.support.c.l().j();
        if (str.equalsIgnoreCase(j10.getResources().getResourceTypeName(i10))) {
            return j10.getResources().getResourceEntryName(i10);
        }
        return null;
    }

    private void z(@ColorRes int i10) {
        synchronized (this.f103999b) {
            this.f104000c.remove(Integer.valueOf(i10));
        }
    }

    public void A(@ColorRes int i10) {
        String w10 = w(i10, "color");
        if (!TextUtils.isEmpty(w10)) {
            this.f103998a.remove(w10);
            z(i10);
            this.f104001d = this.f103998a.isEmpty();
        }
    }

    /* access modifiers changed from: package-private */
    public void B(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f103998a.remove(str);
            this.f104001d = this.f103998a.isEmpty();
        }
    }

    public void D(@DrawableRes int i10) {
        String w10 = w(i10, "drawable");
        if (!TextUtils.isEmpty(w10)) {
            this.f104002e.remove(w10);
            C(i10);
            this.f104005h = this.f104002e.isEmpty();
        }
    }

    public void a(@ColorRes int i10, String str) {
        if (a.a("colorDefault", str)) {
            String w10 = w(i10, "color");
            if (!TextUtils.isEmpty(w10)) {
                this.f103998a.put(w10, new a(w10, str));
                z(i10);
                this.f104001d = false;
            }
        }
    }

    public void b(@ColorRes int i10, a aVar) {
        String w10 = w(i10, "color");
        if (!TextUtils.isEmpty(w10) && aVar != null) {
            aVar.f103933b = w10;
            this.f103998a.put(w10, aVar);
            z(i10);
            this.f104001d = false;
        }
    }

    public void d(@DrawableRes int i10, String str) {
        if (h(str)) {
            String w10 = w(i10, "drawable");
            if (!TextUtils.isEmpty(w10)) {
                int a10 = a.a(str);
                this.f104002e.put(w10, str + ":" + String.valueOf(a10));
                C(i10);
                this.f104005h = false;
            }
        }
    }

    public void e(@DrawableRes int i10, String str, int i11) {
        if (h(str)) {
            String w10 = w(i10, "drawable");
            if (!TextUtils.isEmpty(w10)) {
                this.f104002e.put(w10, str + ":" + String.valueOf(i11));
                C(i10);
                this.f104005h = false;
            }
        }
    }

    public void g() {
        JSONArray jSONArray = new JSONArray();
        for (String str : this.f103998a.keySet()) {
            a aVar = this.f103998a.get(str);
            if (aVar != null) {
                try {
                    jSONArray.put(a.t(aVar).putOpt("type", "color"));
                } catch (JSONException e10) {
                    e10.printStackTrace();
                }
            }
        }
        for (String next : this.f104002e.keySet()) {
            try {
                jSONArray.put(new JSONObject().putOpt("type", "drawable").putOpt(f103995m, next).putOpt(f103996n, this.f104002e.get(next)));
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
        if (d.f98779a) {
            d.c(f103991i, "Apply user theme: " + jSONArray.toString());
        }
        c.b().i(jSONArray.toString()).a();
        skin.support.c.l().t();
    }

    /* access modifiers changed from: package-private */
    public void i() {
        j();
        l();
    }

    public void k() {
        this.f103998a.clear();
        j();
        this.f104001d = true;
        g();
    }

    public void m() {
        this.f104002e.clear();
        l();
        this.f104005h = true;
        g();
    }

    public a q(@ColorRes int i10) {
        String w10 = w(i10, "color");
        if (!TextUtils.isEmpty(w10)) {
            return this.f103998a.get(w10);
        }
        return null;
    }

    public a r(String str) {
        return this.f103998a.get(str);
    }

    public ColorStateList s(@ColorRes int i10) {
        a aVar;
        ColorStateList o10 = o(i10);
        if (o10 == null) {
            String w10 = w(i10, "color");
            if (!(TextUtils.isEmpty(w10) || (aVar = this.f103998a.get(w10)) == null || (o10 = aVar.r()) == null)) {
                c(i10, o10);
            }
        }
        return o10;
    }

    public Drawable t(@DrawableRes int i10) {
        Drawable p10 = p(i10);
        if (p10 == null) {
            String w10 = w(i10, "drawable");
            if (!TextUtils.isEmpty(w10)) {
                String str = this.f104002e.get(w10);
                if (!TextUtils.isEmpty(str)) {
                    String[] split = str.split(":");
                    int i11 = 0;
                    String str2 = split[0];
                    if (split.length == 2) {
                        i11 = Integer.valueOf(split[1]).intValue();
                    }
                    if (h(str2)) {
                        if (i11 == 0) {
                            p10 = Drawable.createFromPath(str2);
                        } else {
                            Matrix matrix = new Matrix();
                            matrix.postRotate((float) i11);
                            Bitmap decodeFile = BitmapFactory.decodeFile(str2);
                            p10 = new BitmapDrawable((Resources) null, Bitmap.createBitmap(decodeFile, 0, 0, decodeFile.getWidth(), decodeFile.getHeight(), matrix, true));
                        }
                        if (p10 != null) {
                            f(i10, p10);
                        }
                    }
                }
            }
        }
        return p10;
    }

    public int u(String str) {
        String str2 = this.f104002e.get(str);
        if (TextUtils.isEmpty(str2)) {
            return 0;
        }
        String[] split = str2.split(":");
        if (split.length == 2) {
            return Integer.valueOf(split[1]).intValue();
        }
        return 0;
    }

    public String v(String str) {
        String str2 = this.f104002e.get(str);
        return !TextUtils.isEmpty(str2) ? str2.split(":")[0] : "";
    }

    /* access modifiers changed from: package-private */
    public boolean x() {
        return this.f104001d;
    }

    /* access modifiers changed from: package-private */
    public boolean y() {
        return this.f104005h;
    }
}
