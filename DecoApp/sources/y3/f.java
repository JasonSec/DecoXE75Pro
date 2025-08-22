package y3;

import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import com.tplink.base.util.t;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\b\u0010\u0003\u001a\u00020\u0002H\u0007J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0007J\u0006\u0010\b\u001a\u00020\u0007J\u0006\u0010\n\u001a\u00020\tJ\u0006\u0010\u000b\u001a\u00020\tJ\u0006\u0010\f\u001a\u00020\tJ\u0006\u0010\r\u001a\u00020\tJ\u0006\u0010\u000e\u001a\u00020\tJ\u0006\u0010\u000f\u001a\u00020\tR\u0014\u0010\u0011\u001a\u00020\u00048\u0002XT¢\u0006\u0006\n\u0004\b\r\u0010\u0010¨\u0006\u0014"}, d2 = {"Ly3/f;", "", "", "g", "", "propName", "i", "", "h", "", "b", "d", "c", "a", "e", "f", "Ljava/lang/String;", "TAG", "<init>", "()V", "easyfloat_release"}, k = 1, mv = {1, 4, 0})
public final class f {

    /* renamed from: a  reason: collision with root package name */
    private static final String f35247a = "RomUtils--->";

    /* renamed from: b  reason: collision with root package name */
    public static final f f35248b = new f();

    private f() {
    }

    @JvmStatic
    public static final double g() {
        try {
            String i10 = i("ro.build.version.emui");
            if (i10 == null) {
                f0.L();
            }
            int r32 = StringsKt__StringsKt.r3(i10, "_", 0, false, 6, (Object) null) + 1;
            if (i10 != null) {
                String substring = i10.substring(r32);
                f0.h(substring, "(this as java.lang.String).substring(startIndex)");
                return Double.parseDouble(substring);
            }
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        } catch (Exception e10) {
            e10.printStackTrace();
            return 4.0d;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x0069 A[SYNTHETIC, Splitter:B:17:0x0069] */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0076 A[SYNTHETIC, Splitter:B:25:0x0076] */
    @kotlin.jvm.JvmStatic
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.String i(@org.jetbrains.annotations.NotNull java.lang.String r7) {
        /*
            java.lang.String r0 = "Exception while closing InputStream"
            java.lang.String r1 = "RomUtils--->"
            java.lang.String r2 = "propName"
            kotlin.jvm.internal.f0.q(r7, r2)
            r2 = 0
            java.lang.Runtime r3 = java.lang.Runtime.getRuntime()     // Catch:{ IOException -> 0x0051, all -> 0x004f }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x0051, all -> 0x004f }
            r4.<init>()     // Catch:{ IOException -> 0x0051, all -> 0x004f }
            java.lang.String r5 = "getprop "
            r4.append(r5)     // Catch:{ IOException -> 0x0051, all -> 0x004f }
            r4.append(r7)     // Catch:{ IOException -> 0x0051, all -> 0x004f }
            java.lang.String r4 = r4.toString()     // Catch:{ IOException -> 0x0051, all -> 0x004f }
            java.lang.Process r3 = r3.exec(r4)     // Catch:{ IOException -> 0x0051, all -> 0x004f }
            java.io.BufferedReader r4 = new java.io.BufferedReader     // Catch:{ IOException -> 0x0051, all -> 0x004f }
            java.io.InputStreamReader r5 = new java.io.InputStreamReader     // Catch:{ IOException -> 0x0051, all -> 0x004f }
            java.lang.String r6 = "p"
            kotlin.jvm.internal.f0.h(r3, r6)     // Catch:{ IOException -> 0x0051, all -> 0x004f }
            java.io.InputStream r3 = r3.getInputStream()     // Catch:{ IOException -> 0x0051, all -> 0x004f }
            r5.<init>(r3)     // Catch:{ IOException -> 0x0051, all -> 0x004f }
            r3 = 1024(0x400, float:1.435E-42)
            r4.<init>(r5, r3)     // Catch:{ IOException -> 0x0051, all -> 0x004f }
            java.lang.String r3 = r4.readLine()     // Catch:{ IOException -> 0x004d }
            java.lang.String r5 = "input.readLine()"
            kotlin.jvm.internal.f0.h(r3, r5)     // Catch:{ IOException -> 0x004d }
            r4.close()     // Catch:{ IOException -> 0x004d }
            r4.close()     // Catch:{ IOException -> 0x0048 }
            goto L_0x004c
        L_0x0048:
            r7 = move-exception
            android.util.Log.e(r1, r0, r7)
        L_0x004c:
            return r3
        L_0x004d:
            r3 = move-exception
            goto L_0x0053
        L_0x004f:
            r7 = move-exception
            goto L_0x0074
        L_0x0051:
            r3 = move-exception
            r4 = r2
        L_0x0053:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ all -> 0x0072 }
            r5.<init>()     // Catch:{ all -> 0x0072 }
            java.lang.String r6 = "Unable to read sysprop "
            r5.append(r6)     // Catch:{ all -> 0x0072 }
            r5.append(r7)     // Catch:{ all -> 0x0072 }
            java.lang.String r7 = r5.toString()     // Catch:{ all -> 0x0072 }
            android.util.Log.e(r1, r7, r3)     // Catch:{ all -> 0x0072 }
            if (r4 == 0) goto L_0x0071
            r4.close()     // Catch:{ IOException -> 0x006d }
            goto L_0x0071
        L_0x006d:
            r7 = move-exception
            android.util.Log.e(r1, r0, r7)
        L_0x0071:
            return r2
        L_0x0072:
            r7 = move-exception
            r2 = r4
        L_0x0074:
            if (r2 == 0) goto L_0x007e
            r2.close()     // Catch:{ IOException -> 0x007a }
            goto L_0x007e
        L_0x007a:
            r2 = move-exception
            android.util.Log.e(r1, r0, r2)
        L_0x007e:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: y3.f.i(java.lang.String):java.lang.String");
    }

    public final boolean a() {
        String str = Build.MANUFACTURER;
        f0.h(str, "Build.MANUFACTURER");
        if (!StringsKt__StringsKt.V2(str, "QiKU", false, 2, (Object) null)) {
            f0.h(str, "Build.MANUFACTURER");
            return StringsKt__StringsKt.V2(str, "360", false, 2, (Object) null);
        }
    }

    public final boolean b() {
        String str = Build.MANUFACTURER;
        f0.h(str, "Build.MANUFACTURER");
        return StringsKt__StringsKt.V2(str, "HUAWEI", false, 2, (Object) null);
    }

    public final boolean c() {
        String i10 = i("ro.build.display.id");
        if (TextUtils.isEmpty(i10)) {
            return false;
        }
        if (i10 == null) {
            f0.L();
        }
        if (!StringsKt__StringsKt.V2(i10, "flyme", false, 2, (Object) null)) {
            String lowerCase = i10.toLowerCase();
            f0.h(lowerCase, "(this as java.lang.String).toLowerCase()");
            return StringsKt__StringsKt.V2(lowerCase, "flyme", false, 2, (Object) null);
        }
    }

    public final boolean d() {
        return !TextUtils.isEmpty(i("ro.miui.ui.version.name"));
    }

    public final boolean e() {
        String str = Build.MANUFACTURER;
        f0.h(str, "Build.MANUFACTURER");
        if (!StringsKt__StringsKt.V2(str, t.f45495d, false, 2, (Object) null)) {
            f0.h(str, "Build.MANUFACTURER");
            return StringsKt__StringsKt.V2(str, "oppo", false, 2, (Object) null);
        }
    }

    public final boolean f() {
        String str = Build.MANUFACTURER;
        f0.h(str, "Build.MANUFACTURER");
        if (!StringsKt__StringsKt.V2(str, t.f45497f, false, 2, (Object) null)) {
            f0.h(str, "Build.MANUFACTURER");
            return StringsKt__StringsKt.V2(str, "vivo", false, 2, (Object) null);
        }
    }

    public final int h() {
        String i10 = i("ro.miui.ui.version.name");
        if (i10 == null) {
            return -1;
        }
        try {
            String substring = i10.substring(1);
            f0.h(substring, "(this as java.lang.String).substring(startIndex)");
            return Integer.parseInt(substring);
        } catch (Exception unused) {
            Log.e(f35247a, "get miui version code error, version : " + i10);
            return -1;
        }
    }
}
