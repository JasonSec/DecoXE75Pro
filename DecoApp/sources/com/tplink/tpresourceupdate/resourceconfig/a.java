package com.tplink.tpresourceupdate.resourceconfig;

import android.content.Context;
import com.google.gson.i;
import com.google.gson.k;
import com.google.gson.l;
import com.tplink.tpresourceupdate.b;
import com.tplink.tpresourceupdate.utils.d;
import com.tplink.tpresourceupdate.utils.e;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00142\u00020\u0001:\u0001 B\u000f\u0012\u0006\u00107\u001a\u000206¢\u0006\u0004\b8\u00109J\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0002J\u0012\u0010\b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0002J\u0012\u0010\t\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0002J\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0007\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\u0002H\u0002J\u0010\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0002H\u0002J\u0010\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0002J\u0010\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u0002H\u0002J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0012\u001a\u00020\u0002H\u0002J\u0010\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0002H\u0002J\u0018\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0010H\u0002J\u0018\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0010H\u0002J\u0006\u0010\u0019\u001a\u00020\u0002J\u0016\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0002J\u000e\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002J\u000e\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002J\u000e\u0010\u001e\u001a\u00020\u00162\u0006\u0010\u0007\u001a\u00020\u0002J\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00020\u001fJ\u000e\u0010\"\u001a\u00020!2\u0006\u0010\u0007\u001a\u00020\u0002J\u000e\u0010#\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002J\u000e\u0010$\u001a\u00020!2\u0006\u0010\u0007\u001a\u00020\u0002J\u000e\u0010%\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002J\u0016\u0010&\u001a\u00020!2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0002J\u0016\u0010)\u001a\u00020\u00162\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010(\u001a\u00020'J\u0017\u0010*\u001a\u0004\u0018\u00010'2\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b*\u0010+J\u000e\u0010,\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002R\u0016\u0010/\u001a\u00020-8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b \u0010.R\u0016\u00101\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0011\u00100R0\u00105\u001a\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u001002j\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0010`38\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0013\u00104¨\u0006:"}, d2 = {"Lcom/tplink/tpresourceupdate/resourceconfig/a;", "", "", "versionNoteString", "key", "Lcom/google/gson/i;", "p", "packageName", "m", "h", "packageMd5", "r", "name", "", "t", "q", "Lrk/a;", "b", "packageKey", "c", "d", "dm", "Lkotlin/d1;", "u", "v", "i", "md5String", "w", "e", "j", "y", "", "a", "", "f", "g", "k", "l", "s", "", "downloadStartTime", "x", "n", "(Ljava/lang/String;)Ljava/lang/Long;", "o", "Lwd/a;", "Lwd/a;", "preferences", "Ljava/lang/String;", "documentsDirectory", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "Ljava/util/HashMap;", "configMap", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "tpresourceupdate_release"}, k = 1, mv = {1, 6, 0})
public final class a {
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public static final C0527a f80081d = new C0527a((u) null);

    /* renamed from: e  reason: collision with root package name */
    public static final int f80082e = -1;
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private wd.a f80083a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private String f80084b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final HashMap<String, rk.a> f80085c = new HashMap<>();

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/tplink/tpresourceupdate/resourceconfig/a$a;", "", "", "INVALID_SIZE", "I", "<init>", "()V", "tpresourceupdate_release"}, k = 1, mv = {1, 6, 0})
    /* renamed from: com.tplink.tpresourceupdate.resourceconfig.a$a  reason: collision with other inner class name */
    public static final class C0527a {
        private C0527a() {
        }

        public /* synthetic */ C0527a(u uVar) {
            this();
        }
    }

    public a(@NotNull Context context) {
        f0.p(context, "context");
        String absolutePath = new File(context.getFilesDir().getAbsolutePath(), b.f79967d).getAbsolutePath();
        f0.o(absolutePath, "File(\n            contex…ME\n        ).absolutePath");
        this.f80084b = absolutePath;
        this.f80083a = new wd.a(context, b.f79980q);
    }

    private final rk.a b(String str) {
        String q10 = q(str);
        rk.a c10 = c(q10);
        return c10 == null ? d(q10) : c10;
    }

    private final rk.a c(String str) {
        return this.f80085c.get(str);
    }

    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0008 */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0022  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final rk.a d(java.lang.String r8) {
        /*
            r7 = this;
            java.lang.String r0 = ""
            wd.a r1 = r7.f80083a     // Catch:{ ClassCastException -> 0x0008 }
            java.lang.String r0 = r1.i(r8, r0)     // Catch:{ ClassCastException -> 0x0008 }
        L_0x0008:
            com.google.gson.Gson r1 = rd.b.a()     // Catch:{ Exception -> 0x0015 }
            java.lang.Class<rk.a> r2 = rk.a.class
            java.lang.Object r0 = r1.n(r0, r2)     // Catch:{ Exception -> 0x0015 }
            rk.a r0 = (rk.a) r0     // Catch:{ Exception -> 0x0015 }
            goto L_0x0020
        L_0x0015:
            rk.a r0 = new rk.a
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 7
            r6 = 0
            r1 = r0
            r1.<init>(r2, r3, r4, r5, r6)
        L_0x0020:
            if (r0 != 0) goto L_0x002d
            rk.a r0 = new rk.a
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 7
            r6 = 0
            r1 = r0
            r1.<init>(r2, r3, r4, r5, r6)
        L_0x002d:
            r7.v(r8, r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpresourceupdate.resourceconfig.a.d(java.lang.String):rk.a");
    }

    private final String h(String str) {
        return r(str, b(str).f());
    }

    private final String m(String str) {
        return r(str, b(str).g());
    }

    private final i p(String str, String str2) {
        e.a aVar;
        String str3;
        if (str == null || str.length() == 0) {
            aVar = e.f80154a;
            str3 = "TPResourceConfigManager - version_note.json does not exist or it's empty";
        } else {
            try {
                return l.f(str).t().Z(str2);
            } catch (Exception unused) {
                aVar = e.f80154a;
                str3 = "TPResourceConfigManager - failed to transform json to jsonElement or analysis json";
            }
        }
        aVar.a(str3);
        return null;
    }

    private final String q(String str) {
        return str;
    }

    private final String r(String str, String str2) {
        e.a aVar;
        String str3;
        if (str2 == null || str2.length() == 0) {
            aVar = e.f80154a;
            str3 = "TPResourceConfigManager - getPackageVersionNote failed, packageMd5 is empty";
        } else {
            File file = new File(new File(new File(this.f80084b, str), str2), b.f79969f);
            if (file.exists()) {
                return d.f80153a.D(file);
            }
            aVar = e.f80154a;
            str3 = "TPResourceConfigManager - getPackageVersionNote failed, version_note.json does not exist";
        }
        aVar.a(str3);
        return "";
    }

    private final boolean t(String str) {
        return Pattern.matches("^[0-9a-f]{32}$", str);
    }

    private final void u(String str, rk.a aVar) {
        String q10 = q(str);
        this.f80083a.p(q10, rd.b.a().z(aVar));
        v(q10, aVar);
    }

    private final void v(String str, rk.a aVar) {
        this.f80085c.put(str, aVar);
    }

    @NotNull
    public final List<String> a() {
        ArrayList arrayList = new ArrayList();
        Map<String, ?> c10 = this.f80083a.c();
        f0.o(c10, "configs");
        if (!c10.isEmpty()) {
            for (Map.Entry<String, ?> key : c10.entrySet()) {
                String str = (String) key.getKey();
                f0.o(str, "packageKey");
                if (e(str).length() > 0) {
                    arrayList.add(str);
                }
            }
        }
        return arrayList;
    }

    @NotNull
    public final String e(@NotNull String str) {
        f0.p(str, "packageName");
        String f10 = b(str).f();
        if (f10 == null) {
            f10 = "";
        }
        e.a aVar = e.f80154a;
        aVar.a("TPResourceConfigManager - getCurrentPackageMd5 of " + str + " is " + f10);
        return f10;
    }

    public final int f(@NotNull String str) {
        f0.p(str, "packageName");
        i p10 = p(h(str), b.f79970g);
        if (p10 != null) {
            return p10.o();
        }
        return 0;
    }

    @NotNull
    public final String g(@NotNull String str) {
        f0.p(str, "packageName");
        i p10 = p(h(str), b.f79971h);
        String G = p10 != null ? p10.G() : null;
        return G == null ? "" : G;
    }

    @NotNull
    public final String i() {
        return this.f80084b;
    }

    @NotNull
    public final String j(@NotNull String str) {
        f0.p(str, "packageName");
        String g10 = b(str).g();
        if (g10 == null) {
            g10 = "";
        }
        e.a aVar = e.f80154a;
        aVar.a("TPResourceConfigManager - getDownloadPackageMd5 of " + str + " is " + g10);
        return g10;
    }

    public final int k(@NotNull String str) {
        f0.p(str, "packageName");
        i p10 = p(m(str), b.f79970g);
        if (p10 != null) {
            return p10.o();
        }
        return 0;
    }

    @NotNull
    public final String l(@NotNull String str) {
        f0.p(str, "packageName");
        i p10 = p(m(str), b.f79971h);
        String G = p10 != null ? p10.G() : null;
        return G == null ? "" : G;
    }

    @Nullable
    public final Long n(@NotNull String str) {
        f0.p(str, "packageName");
        return d(q(str)).h();
    }

    @NotNull
    public final String o(@NotNull String str) {
        f0.p(str, "packageName");
        rk.a d10 = d(q(str));
        return d10.g() + '_' + d10.h();
    }

    public final int s(@NotNull String str, @NotNull String str2) {
        f0.p(str, "packageName");
        f0.p(str2, "packageMd5");
        File file = new File(new File(new File(this.f80084b, str), str2), b.f79969f);
        if (!file.exists()) {
            return -1;
        }
        k t10 = l.f(d.f80153a.D(file)).t();
        i Z = t10 != null ? t10.Z("size") : null;
        if (Z != null) {
            return Z.o();
        }
        return -1;
    }

    public final void w(@NotNull String str, @NotNull String str2) {
        f0.p(str, "packageName");
        f0.p(str2, "md5String");
        rk.a b10 = b(str);
        b10.j(str2);
        u(str, b10);
        e.a aVar = e.f80154a;
        aVar.a("TPResourceConfigManager - update download md5 of " + str2 + " to " + str);
    }

    public final void x(@NotNull String str, long j10) {
        f0.p(str, "packageName");
        rk.a d10 = d(q(str));
        d10.k(Long.valueOf(j10));
        u(str, d10);
    }

    public final void y(@NotNull String str) {
        f0.p(str, "packageName");
        rk.a b10 = b(str);
        b10.i(b10.g());
        b10.j("");
        u(str, b10);
        e.a aVar = e.f80154a;
        aVar.a("TPResourceConfigManager - update current md5 to " + str);
    }
}
