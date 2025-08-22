package androidx.core.content.pm;

import android.annotation.SuppressLint;
import android.app.Person;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ShortcutInfo;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.PersistableBundle;
import android.os.UserHandle;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.core.app.u3;
import androidx.core.content.i0;
import androidx.core.graphics.drawable.IconCompat;
import androidx.core.net.d;
import androidx.core.util.r;
import com.tplink.tpm5.component.more.wan.b;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class ShortcutInfoCompat {
    private static final String C = "extraPersonCount";
    private static final String D = "extraPerson_";
    private static final String E = "extraLocusId";
    private static final String F = "extraLongLived";
    private static final String G = "extraSliceUri";
    public static final int H = 1;
    int A;
    int B;

    /* renamed from: a  reason: collision with root package name */
    Context f8700a;

    /* renamed from: b  reason: collision with root package name */
    String f8701b;

    /* renamed from: c  reason: collision with root package name */
    String f8702c;

    /* renamed from: d  reason: collision with root package name */
    Intent[] f8703d;

    /* renamed from: e  reason: collision with root package name */
    ComponentName f8704e;

    /* renamed from: f  reason: collision with root package name */
    CharSequence f8705f;

    /* renamed from: g  reason: collision with root package name */
    CharSequence f8706g;

    /* renamed from: h  reason: collision with root package name */
    CharSequence f8707h;

    /* renamed from: i  reason: collision with root package name */
    IconCompat f8708i;

    /* renamed from: j  reason: collision with root package name */
    boolean f8709j;

    /* renamed from: k  reason: collision with root package name */
    u3[] f8710k;

    /* renamed from: l  reason: collision with root package name */
    Set<String> f8711l;
    @Nullable

    /* renamed from: m  reason: collision with root package name */
    i0 f8712m;

    /* renamed from: n  reason: collision with root package name */
    boolean f8713n;

    /* renamed from: o  reason: collision with root package name */
    int f8714o;

    /* renamed from: p  reason: collision with root package name */
    PersistableBundle f8715p;

    /* renamed from: q  reason: collision with root package name */
    Bundle f8716q;

    /* renamed from: r  reason: collision with root package name */
    long f8717r;

    /* renamed from: s  reason: collision with root package name */
    UserHandle f8718s;

    /* renamed from: t  reason: collision with root package name */
    boolean f8719t;

    /* renamed from: u  reason: collision with root package name */
    boolean f8720u;

    /* renamed from: v  reason: collision with root package name */
    boolean f8721v;

    /* renamed from: w  reason: collision with root package name */
    boolean f8722w;

    /* renamed from: x  reason: collision with root package name */
    boolean f8723x;

    /* renamed from: y  reason: collision with root package name */
    boolean f8724y = true;

    /* renamed from: z  reason: collision with root package name */
    boolean f8725z;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface Surface {
    }

    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private final ShortcutInfoCompat f8726a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f8727b;

        /* renamed from: c  reason: collision with root package name */
        private Set<String> f8728c;

        /* renamed from: d  reason: collision with root package name */
        private Map<String, Map<String, List<String>>> f8729d;

        /* renamed from: e  reason: collision with root package name */
        private Uri f8730e;

        @RequiresApi(25)
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public a(@NonNull Context context, @NonNull ShortcutInfo shortcutInfo) {
            ShortcutInfoCompat shortcutInfoCompat = new ShortcutInfoCompat();
            this.f8726a = shortcutInfoCompat;
            shortcutInfoCompat.f8700a = context;
            shortcutInfoCompat.f8701b = shortcutInfo.getId();
            shortcutInfoCompat.f8702c = shortcutInfo.getPackage();
            Intent[] a10 = shortcutInfo.getIntents();
            shortcutInfoCompat.f8703d = (Intent[]) Arrays.copyOf(a10, a10.length);
            shortcutInfoCompat.f8704e = shortcutInfo.getActivity();
            shortcutInfoCompat.f8705f = shortcutInfo.getShortLabel();
            shortcutInfoCompat.f8706g = shortcutInfo.getLongLabel();
            shortcutInfoCompat.f8707h = shortcutInfo.getDisabledMessage();
            int i10 = Build.VERSION.SDK_INT;
            shortcutInfoCompat.A = i10 >= 28 ? shortcutInfo.getDisabledReason() : shortcutInfo.isEnabled() ? 0 : 3;
            shortcutInfoCompat.f8711l = shortcutInfo.getCategories();
            shortcutInfoCompat.f8710k = ShortcutInfoCompat.u(shortcutInfo.getExtras());
            shortcutInfoCompat.f8718s = shortcutInfo.getUserHandle();
            shortcutInfoCompat.f8717r = shortcutInfo.getLastChangedTimestamp();
            if (i10 >= 30) {
                shortcutInfoCompat.f8719t = shortcutInfo.isCached();
            }
            shortcutInfoCompat.f8720u = shortcutInfo.isDynamic();
            shortcutInfoCompat.f8721v = shortcutInfo.isPinned();
            shortcutInfoCompat.f8722w = shortcutInfo.isDeclaredInManifest();
            shortcutInfoCompat.f8723x = shortcutInfo.isImmutable();
            shortcutInfoCompat.f8724y = shortcutInfo.isEnabled();
            shortcutInfoCompat.f8725z = shortcutInfo.hasKeyFieldsOnly();
            shortcutInfoCompat.f8712m = ShortcutInfoCompat.p(shortcutInfo);
            shortcutInfoCompat.f8714o = shortcutInfo.getRank();
            shortcutInfoCompat.f8715p = shortcutInfo.getExtras();
        }

        public a(@NonNull Context context, @NonNull String str) {
            ShortcutInfoCompat shortcutInfoCompat = new ShortcutInfoCompat();
            this.f8726a = shortcutInfoCompat;
            shortcutInfoCompat.f8700a = context;
            shortcutInfoCompat.f8701b = str;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public a(@NonNull ShortcutInfoCompat shortcutInfoCompat) {
            ShortcutInfoCompat shortcutInfoCompat2 = new ShortcutInfoCompat();
            this.f8726a = shortcutInfoCompat2;
            shortcutInfoCompat2.f8700a = shortcutInfoCompat.f8700a;
            shortcutInfoCompat2.f8701b = shortcutInfoCompat.f8701b;
            shortcutInfoCompat2.f8702c = shortcutInfoCompat.f8702c;
            Intent[] intentArr = shortcutInfoCompat.f8703d;
            shortcutInfoCompat2.f8703d = (Intent[]) Arrays.copyOf(intentArr, intentArr.length);
            shortcutInfoCompat2.f8704e = shortcutInfoCompat.f8704e;
            shortcutInfoCompat2.f8705f = shortcutInfoCompat.f8705f;
            shortcutInfoCompat2.f8706g = shortcutInfoCompat.f8706g;
            shortcutInfoCompat2.f8707h = shortcutInfoCompat.f8707h;
            shortcutInfoCompat2.A = shortcutInfoCompat.A;
            shortcutInfoCompat2.f8708i = shortcutInfoCompat.f8708i;
            shortcutInfoCompat2.f8709j = shortcutInfoCompat.f8709j;
            shortcutInfoCompat2.f8718s = shortcutInfoCompat.f8718s;
            shortcutInfoCompat2.f8717r = shortcutInfoCompat.f8717r;
            shortcutInfoCompat2.f8719t = shortcutInfoCompat.f8719t;
            shortcutInfoCompat2.f8720u = shortcutInfoCompat.f8720u;
            shortcutInfoCompat2.f8721v = shortcutInfoCompat.f8721v;
            shortcutInfoCompat2.f8722w = shortcutInfoCompat.f8722w;
            shortcutInfoCompat2.f8723x = shortcutInfoCompat.f8723x;
            shortcutInfoCompat2.f8724y = shortcutInfoCompat.f8724y;
            shortcutInfoCompat2.f8712m = shortcutInfoCompat.f8712m;
            shortcutInfoCompat2.f8713n = shortcutInfoCompat.f8713n;
            shortcutInfoCompat2.f8725z = shortcutInfoCompat.f8725z;
            shortcutInfoCompat2.f8714o = shortcutInfoCompat.f8714o;
            u3[] u3VarArr = shortcutInfoCompat.f8710k;
            if (u3VarArr != null) {
                shortcutInfoCompat2.f8710k = (u3[]) Arrays.copyOf(u3VarArr, u3VarArr.length);
            }
            if (shortcutInfoCompat.f8711l != null) {
                shortcutInfoCompat2.f8711l = new HashSet(shortcutInfoCompat.f8711l);
            }
            PersistableBundle persistableBundle = shortcutInfoCompat.f8715p;
            if (persistableBundle != null) {
                shortcutInfoCompat2.f8715p = persistableBundle;
            }
            shortcutInfoCompat2.B = shortcutInfoCompat.B;
        }

        @SuppressLint({"MissingGetterMatchingBuilder"})
        @NonNull
        public a a(@NonNull String str) {
            if (this.f8728c == null) {
                this.f8728c = new HashSet();
            }
            this.f8728c.add(str);
            return this;
        }

        @SuppressLint({"MissingGetterMatchingBuilder"})
        @NonNull
        public a b(@NonNull String str, @NonNull String str2, @NonNull List<String> list) {
            a(str);
            if (!list.isEmpty()) {
                if (this.f8729d == null) {
                    this.f8729d = new HashMap();
                }
                if (this.f8729d.get(str) == null) {
                    this.f8729d.put(str, new HashMap());
                }
                this.f8729d.get(str).put(str2, list);
            }
            return this;
        }

        @NonNull
        public ShortcutInfoCompat c() {
            if (!TextUtils.isEmpty(this.f8726a.f8705f)) {
                ShortcutInfoCompat shortcutInfoCompat = this.f8726a;
                Intent[] intentArr = shortcutInfoCompat.f8703d;
                if (intentArr == null || intentArr.length == 0) {
                    throw new IllegalArgumentException("Shortcut must have an intent");
                }
                if (this.f8727b) {
                    if (shortcutInfoCompat.f8712m == null) {
                        shortcutInfoCompat.f8712m = new i0(shortcutInfoCompat.f8701b);
                    }
                    this.f8726a.f8713n = true;
                }
                if (this.f8728c != null) {
                    ShortcutInfoCompat shortcutInfoCompat2 = this.f8726a;
                    if (shortcutInfoCompat2.f8711l == null) {
                        shortcutInfoCompat2.f8711l = new HashSet();
                    }
                    this.f8726a.f8711l.addAll(this.f8728c);
                }
                if (this.f8729d != null) {
                    ShortcutInfoCompat shortcutInfoCompat3 = this.f8726a;
                    if (shortcutInfoCompat3.f8715p == null) {
                        shortcutInfoCompat3.f8715p = new PersistableBundle();
                    }
                    for (String next : this.f8729d.keySet()) {
                        Map map = this.f8729d.get(next);
                        this.f8726a.f8715p.putStringArray(next, (String[]) map.keySet().toArray(new String[0]));
                        for (String str : map.keySet()) {
                            List list = (List) map.get(str);
                            PersistableBundle persistableBundle = this.f8726a.f8715p;
                            persistableBundle.putStringArray(next + b.K + str, list == null ? new String[0] : (String[]) list.toArray(new String[0]));
                        }
                    }
                }
                if (this.f8730e != null) {
                    ShortcutInfoCompat shortcutInfoCompat4 = this.f8726a;
                    if (shortcutInfoCompat4.f8715p == null) {
                        shortcutInfoCompat4.f8715p = new PersistableBundle();
                    }
                    this.f8726a.f8715p.putString(ShortcutInfoCompat.G, d.a(this.f8730e));
                }
                return this.f8726a;
            }
            throw new IllegalArgumentException("Shortcut must have a non-empty label");
        }

        @NonNull
        public a d(@NonNull ComponentName componentName) {
            this.f8726a.f8704e = componentName;
            return this;
        }

        @NonNull
        public a e() {
            this.f8726a.f8709j = true;
            return this;
        }

        @NonNull
        public a f(@NonNull Set<String> set) {
            this.f8726a.f8711l = set;
            return this;
        }

        @NonNull
        public a g(@NonNull CharSequence charSequence) {
            this.f8726a.f8707h = charSequence;
            return this;
        }

        @NonNull
        public a h(int i10) {
            this.f8726a.B = i10;
            return this;
        }

        @NonNull
        public a i(@NonNull PersistableBundle persistableBundle) {
            this.f8726a.f8715p = persistableBundle;
            return this;
        }

        @NonNull
        public a j(IconCompat iconCompat) {
            this.f8726a.f8708i = iconCompat;
            return this;
        }

        @NonNull
        public a k(@NonNull Intent intent) {
            return l(new Intent[]{intent});
        }

        @NonNull
        public a l(@NonNull Intent[] intentArr) {
            this.f8726a.f8703d = intentArr;
            return this;
        }

        @NonNull
        public a m() {
            this.f8727b = true;
            return this;
        }

        @NonNull
        public a n(@Nullable i0 i0Var) {
            this.f8726a.f8712m = i0Var;
            return this;
        }

        @NonNull
        public a o(@NonNull CharSequence charSequence) {
            this.f8726a.f8706g = charSequence;
            return this;
        }

        @NonNull
        @Deprecated
        public a p() {
            this.f8726a.f8713n = true;
            return this;
        }

        @NonNull
        public a q(boolean z10) {
            this.f8726a.f8713n = z10;
            return this;
        }

        @NonNull
        public a r(@NonNull u3 u3Var) {
            return s(new u3[]{u3Var});
        }

        @NonNull
        public a s(@NonNull u3[] u3VarArr) {
            this.f8726a.f8710k = u3VarArr;
            return this;
        }

        @NonNull
        public a t(int i10) {
            this.f8726a.f8714o = i10;
            return this;
        }

        @NonNull
        public a u(@NonNull CharSequence charSequence) {
            this.f8726a.f8705f = charSequence;
            return this;
        }

        @SuppressLint({"MissingGetterMatchingBuilder"})
        @NonNull
        public a v(@NonNull Uri uri) {
            this.f8730e = uri;
            return this;
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public a w(@NonNull Bundle bundle) {
            this.f8726a.f8716q = (Bundle) r.l(bundle);
            return this;
        }
    }

    ShortcutInfoCompat() {
    }

    @RequiresApi(22)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    private PersistableBundle b() {
        if (this.f8715p == null) {
            this.f8715p = new PersistableBundle();
        }
        u3[] u3VarArr = this.f8710k;
        if (u3VarArr != null && u3VarArr.length > 0) {
            this.f8715p.putInt(C, u3VarArr.length);
            int i10 = 0;
            while (i10 < this.f8710k.length) {
                PersistableBundle persistableBundle = this.f8715p;
                StringBuilder sb2 = new StringBuilder();
                sb2.append(D);
                int i11 = i10 + 1;
                sb2.append(i11);
                persistableBundle.putPersistableBundle(sb2.toString(), this.f8710k[i10].n());
                i10 = i11;
            }
        }
        i0 i0Var = this.f8712m;
        if (i0Var != null) {
            this.f8715p.putString(E, i0Var.a());
        }
        this.f8715p.putBoolean(F, this.f8713n);
        return this.f8715p;
    }

    @RequiresApi(25)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    static List<ShortcutInfoCompat> c(@NonNull Context context, @NonNull List<ShortcutInfo> list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (ShortcutInfo aVar : list) {
            arrayList.add(new a(context, aVar).c());
        }
        return arrayList;
    }

    @RequiresApi(25)
    @Nullable
    static i0 p(@NonNull ShortcutInfo shortcutInfo) {
        if (Build.VERSION.SDK_INT < 29) {
            return q(shortcutInfo.getExtras());
        }
        if (shortcutInfo.getLocusId() == null) {
            return null;
        }
        return i0.d(shortcutInfo.getLocusId());
    }

    @RequiresApi(25)
    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    private static i0 q(@Nullable PersistableBundle persistableBundle) {
        String string;
        if (persistableBundle == null || (string = persistableBundle.getString(E)) == null) {
            return null;
        }
        return new i0(string);
    }

    @RequiresApi(25)
    @VisibleForTesting
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    static boolean s(@Nullable PersistableBundle persistableBundle) {
        if (persistableBundle == null || !persistableBundle.containsKey(F)) {
            return false;
        }
        return persistableBundle.getBoolean(F);
    }

    @RequiresApi(25)
    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @VisibleForTesting
    static u3[] u(@NonNull PersistableBundle persistableBundle) {
        if (persistableBundle == null || !persistableBundle.containsKey(C)) {
            return null;
        }
        int i10 = persistableBundle.getInt(C);
        u3[] u3VarArr = new u3[i10];
        int i11 = 0;
        while (i11 < i10) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(D);
            int i12 = i11 + 1;
            sb2.append(i12);
            u3VarArr[i11] = u3.c(persistableBundle.getPersistableBundle(sb2.toString()));
            i11 = i12;
        }
        return u3VarArr;
    }

    public boolean A() {
        return this.f8719t;
    }

    public boolean B() {
        return this.f8722w;
    }

    public boolean C() {
        return this.f8720u;
    }

    public boolean D() {
        return this.f8724y;
    }

    public boolean E(int i10) {
        return (i10 & this.B) != 0;
    }

    public boolean F() {
        return this.f8723x;
    }

    public boolean G() {
        return this.f8721v;
    }

    @RequiresApi(25)
    public ShortcutInfo H() {
        ShortcutInfo.Builder a10 = new ShortcutInfo.Builder(this.f8700a, this.f8701b).setShortLabel(this.f8705f).setIntents(this.f8703d);
        IconCompat iconCompat = this.f8708i;
        if (iconCompat != null) {
            ShortcutInfo.Builder unused = a10.setIcon(iconCompat.K(this.f8700a));
        }
        if (!TextUtils.isEmpty(this.f8706g)) {
            ShortcutInfo.Builder unused2 = a10.setLongLabel(this.f8706g);
        }
        if (!TextUtils.isEmpty(this.f8707h)) {
            ShortcutInfo.Builder unused3 = a10.setDisabledMessage(this.f8707h);
        }
        ComponentName componentName = this.f8704e;
        if (componentName != null) {
            ShortcutInfo.Builder unused4 = a10.setActivity(componentName);
        }
        Set<String> set = this.f8711l;
        if (set != null) {
            ShortcutInfo.Builder unused5 = a10.setCategories(set);
        }
        ShortcutInfo.Builder unused6 = a10.setRank(this.f8714o);
        PersistableBundle persistableBundle = this.f8715p;
        if (persistableBundle != null) {
            ShortcutInfo.Builder unused7 = a10.setExtras(persistableBundle);
        }
        if (Build.VERSION.SDK_INT >= 29) {
            u3[] u3VarArr = this.f8710k;
            if (u3VarArr != null && u3VarArr.length > 0) {
                int length = u3VarArr.length;
                Person[] personArr = new Person[length];
                for (int i10 = 0; i10 < length; i10++) {
                    personArr[i10] = this.f8710k[i10].k();
                }
                ShortcutInfo.Builder unused8 = a10.setPersons(personArr);
            }
            i0 i0Var = this.f8712m;
            if (i0Var != null) {
                ShortcutInfo.Builder unused9 = a10.setLocusId(i0Var.c());
            }
            ShortcutInfo.Builder unused10 = a10.setLongLived(this.f8713n);
        } else {
            ShortcutInfo.Builder unused11 = a10.setExtras(b());
        }
        return a10.build();
    }

    /* access modifiers changed from: package-private */
    public Intent a(Intent intent) {
        Intent[] intentArr = this.f8703d;
        intent.putExtra("android.intent.extra.shortcut.INTENT", intentArr[intentArr.length - 1]).putExtra("android.intent.extra.shortcut.NAME", this.f8705f.toString());
        if (this.f8708i != null) {
            Drawable drawable = null;
            if (this.f8709j) {
                PackageManager packageManager = this.f8700a.getPackageManager();
                ComponentName componentName = this.f8704e;
                if (componentName != null) {
                    try {
                        drawable = packageManager.getActivityIcon(componentName);
                    } catch (PackageManager.NameNotFoundException unused) {
                    }
                }
                if (drawable == null) {
                    drawable = this.f8700a.getApplicationInfo().loadIcon(packageManager);
                }
            }
            this.f8708i.h(intent, drawable, this.f8700a);
        }
        return intent;
    }

    @Nullable
    public ComponentName d() {
        return this.f8704e;
    }

    @Nullable
    public Set<String> e() {
        return this.f8711l;
    }

    @Nullable
    public CharSequence f() {
        return this.f8707h;
    }

    public int g() {
        return this.A;
    }

    public int h() {
        return this.B;
    }

    @Nullable
    public PersistableBundle i() {
        return this.f8715p;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public IconCompat j() {
        return this.f8708i;
    }

    @NonNull
    public String k() {
        return this.f8701b;
    }

    @NonNull
    public Intent l() {
        Intent[] intentArr = this.f8703d;
        return intentArr[intentArr.length - 1];
    }

    @NonNull
    public Intent[] m() {
        Intent[] intentArr = this.f8703d;
        return (Intent[]) Arrays.copyOf(intentArr, intentArr.length);
    }

    public long n() {
        return this.f8717r;
    }

    @Nullable
    public i0 o() {
        return this.f8712m;
    }

    @Nullable
    public CharSequence r() {
        return this.f8706g;
    }

    @NonNull
    public String t() {
        return this.f8702c;
    }

    public int v() {
        return this.f8714o;
    }

    @NonNull
    public CharSequence w() {
        return this.f8705f;
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public Bundle x() {
        return this.f8716q;
    }

    @Nullable
    public UserHandle y() {
        return this.f8718s;
    }

    public boolean z() {
        return this.f8725z;
    }
}
