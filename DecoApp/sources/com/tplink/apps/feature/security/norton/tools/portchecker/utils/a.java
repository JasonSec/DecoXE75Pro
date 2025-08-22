package com.tplink.apps.feature.security.norton.tools.portchecker.utils;

import androidx.webkit.ProxyConfig;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.apps.data.security.norton.model.e;
import com.tplink.apps.data.security.norton.model.f;
import java.net.URI;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Timer;
import java.util.TimerTask;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002-\u001aB\t\b\u0002¢\u0006\u0004\b+\u0010,J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0002J\u001a\u0010\u000b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0002J\u0012\u0010\r\u001a\u0004\u0018\u00010\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u0002J\u0018\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002J\u0016\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0002J\u000e\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002J\u0016\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0002J\u000e\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u0017J\u0018\u0010\u001a\u001a\u00020\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0018\u001a\u00020\u0017J\u001a\u0010\u001d\u001a\u00020\u00132\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bJ\u000e\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u001bR0\u0010#\u001a\u001e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020 0\u001fj\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020 `!8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\"R\u0014\u0010&\u001a\u00020$8\u0002XT¢\u0006\u0006\n\u0004\b\u0004\u0010%R\u0014\u0010'\u001a\u00020$8\u0002XT¢\u0006\u0006\n\u0004\b\u0019\u0010%R\u0014\u0010(\u001a\u00020$8\u0002XT¢\u0006\u0006\n\u0004\b\r\u0010%R\u0014\u0010)\u001a\u00020$8\u0002XT¢\u0006\u0006\n\u0004\b\u0015\u0010%R\u0014\u0010*\u001a\u00020$8\u0002XT¢\u0006\u0006\n\u0004\b\u0010\u0010%¨\u0006."}, d2 = {"Lcom/tplink/apps/feature/security/norton/tools/portchecker/utils/a;", "", "", "url", "c", "pingString", "", "h", "command", "", "timeout", "i", "pingAddress", "e", "rttType", "", "g", "Lcom/tplink/apps/data/security/norton/model/e;", "pingResult", "Lkotlin/d1;", "k", "f", "j", "Lcom/tplink/apps/data/security/norton/model/f;", "pingSetting", "d", "b", "Lcom/tplink/apps/feature/security/norton/tools/portchecker/utils/a$b;", "listener", "l", "m", "Ljava/util/HashMap;", "Lcom/tplink/apps/feature/security/norton/tools/portchecker/utils/a$a;", "Lkotlin/collections/HashMap;", "Ljava/util/HashMap;", "pingExecutorHashMap", "", "I", "NUM_3", "NUM_4", "NUM_5", "NUM_1000", "NUM_1464", "<init>", "()V", "a", "norton_release"}, k = 1, mv = {1, 7, 1})
public final class a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a f39722a = new a();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final HashMap<b, C0343a> f39723b = new HashMap<>();

    /* renamed from: c  reason: collision with root package name */
    private static final int f39724c = 3;

    /* renamed from: d  reason: collision with root package name */
    private static final int f39725d = 4;

    /* renamed from: e  reason: collision with root package name */
    private static final int f39726e = 5;

    /* renamed from: f  reason: collision with root package name */
    private static final int f39727f = 1000;

    /* renamed from: g  reason: collision with root package name */
    private static final int f39728g = 1464;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\u0010\u001a\u00020\n\u0012\u000e\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0011¢\u0006\u0004\b\u0018\u0010\u0019R\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\u0010\u001a\u00020\n8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR*\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00118\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0013\u001a\u0004\b\u0003\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u001a"}, d2 = {"Lcom/tplink/apps/feature/security/norton/tools/portchecker/utils/a$a;", "", "Lcom/tplink/apps/data/security/norton/model/f;", "a", "Lcom/tplink/apps/data/security/norton/model/f;", "b", "()Lcom/tplink/apps/data/security/norton/model/f;", "e", "(Lcom/tplink/apps/data/security/norton/model/f;)V", "pingSetting", "Ljava/util/Timer;", "Ljava/util/Timer;", "c", "()Ljava/util/Timer;", "f", "(Ljava/util/Timer;)V", "timer", "", "Lcom/tplink/apps/data/security/norton/model/e;", "Ljava/util/List;", "()Ljava/util/List;", "d", "(Ljava/util/List;)V", "pingResults", "<init>", "(Lcom/tplink/apps/data/security/norton/model/f;Ljava/util/Timer;Ljava/util/List;)V", "norton_release"}, k = 1, mv = {1, 7, 1})
    /* renamed from: com.tplink.apps.feature.security.norton.tools.portchecker.utils.a$a  reason: collision with other inner class name */
    private static final class C0343a {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private f f39729a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private Timer f39730b;
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        private List<e> f39731c;

        public C0343a(@NotNull f fVar, @NotNull Timer timer, @NotNull List<e> list) {
            f0.p(fVar, "pingSetting");
            f0.p(timer, com.tplink.libtpanalytics.core.f.f55188t);
            f0.p(list, "pingResults");
            this.f39729a = fVar;
            this.f39730b = timer;
            this.f39731c = list;
        }

        @NotNull
        public final List<e> a() {
            return this.f39731c;
        }

        @NotNull
        public final f b() {
            return this.f39729a;
        }

        @NotNull
        public final Timer c() {
            return this.f39730b;
        }

        public final void d(@NotNull List<e> list) {
            f0.p(list, "<set-?>");
            this.f39731c = list;
        }

        public final void e(@NotNull f fVar) {
            f0.p(fVar, "<set-?>");
            this.f39729a = fVar;
        }

        public final void f(@NotNull Timer timer) {
            f0.p(timer, "<set-?>");
            this.f39730b = timer;
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&J!\u0010\b\u001a\u00020\u00042\u0010\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u0006H&¢\u0006\u0004\b\b\u0010\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/tplink/apps/feature/security/norton/tools/portchecker/utils/a$b;", "", "Lcom/tplink/apps/data/security/norton/model/e;", "pingResult", "Lkotlin/d1;", "b", "", "pingResults", "a", "([Lcom/tplink/apps/data/security/norton/model/e;)V", "norton_release"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void a(@Nullable e[] eVarArr);

        void b(@Nullable e eVar);
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0004"}, d2 = {"com/tplink/apps/feature/security/norton/tools/portchecker/utils/a$c", "Ljava/util/TimerTask;", "Lkotlin/d1;", "run", "norton_release"}, k = 1, mv = {1, 7, 1})
    public static final class c extends TimerTask {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ b f39732a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ f f39733b;

        c(b bVar, f fVar) {
            this.f39732a = bVar;
            this.f39733b = fVar;
        }

        public void run() {
            C0343a aVar = (C0343a) a.f39723b.get(this.f39732a);
            if (aVar != null) {
                e d10 = a.f39722a.d(aVar.b());
                Class<a> cls = a.class;
                b bVar = this.f39732a;
                f fVar = this.f39733b;
                synchronized (cls) {
                    C0343a aVar2 = (C0343a) a.f39723b.get(bVar);
                    if (aVar2 != null) {
                        f0.o(aVar2, "pingExecutorHashMap[listener] ?: return");
                        d10.q(fVar.l());
                        bVar.b(d10);
                        aVar2.a().add(d10);
                        int size = aVar2.a().size();
                        Integer k10 = fVar.k();
                        if (size >= (k10 != null ? k10.intValue() : 0)) {
                            a.f39723b.remove(bVar);
                            aVar2.c().cancel();
                            Object[] array = aVar2.a().toArray(new e[0]);
                            f0.n(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                            bVar.a((e[]) array);
                        }
                        d1 d1Var = d1.f92397a;
                    }
                }
            }
        }
    }

    private a() {
    }

    private final String c(String str) {
        try {
            return URI.create(str).getHost();
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    private final boolean h(String str) {
        if (!StringsKt__StringsKt.V2(str, "---", false, 2, (Object) null) || !StringsKt__StringsKt.V2(str, "packet loss", false, 2, (Object) null)) {
            return false;
        }
        String str2 = str;
        String substring = str.substring(StringsKt__StringsKt.r3(str2, "---", 0, false, 6, (Object) null), StringsKt__StringsKt.r3(str2, "packet loss", 0, false, 6, (Object) null));
        f0.o(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        Matcher matcher = Pattern.compile("([0-9]*)\\spackets\\stransmitted,\\s([0-9]*)\\sreceived,\\s([0-9]*)%\\s").matcher(substring);
        if (!matcher.find() || matcher.group(2) == null) {
            return false;
        }
        String group = matcher.group(2);
        f0.m(group);
        Integer valueOf = Integer.valueOf(group);
        f0.o(valueOf, "valueOf(matcher.group(2)!!)");
        return valueOf.intValue() > 0;
    }

    /* JADX WARNING: Removed duplicated region for block: B:25:0x0063  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x006b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final java.lang.String i(java.lang.String r9, long r10) {
        /*
            r8 = this;
            r0 = 0
            java.lang.Runtime r1 = java.lang.Runtime.getRuntime()     // Catch:{ IOException -> 0x005c, all -> 0x005a }
            java.lang.Process r9 = r1.exec(r9)     // Catch:{ IOException -> 0x005c, all -> 0x005a }
            java.io.InputStream r1 = r9.getInputStream()     // Catch:{ IOException -> 0x0058 }
            java.io.BufferedReader r2 = new java.io.BufferedReader     // Catch:{ IOException -> 0x0058 }
            java.io.InputStreamReader r3 = new java.io.InputStreamReader     // Catch:{ IOException -> 0x0058 }
            r3.<init>(r1)     // Catch:{ IOException -> 0x0058 }
            r2.<init>(r3)     // Catch:{ IOException -> 0x0058 }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x0058 }
            r3.<init>()     // Catch:{ IOException -> 0x0058 }
        L_0x001c:
            long r4 = java.lang.System.currentTimeMillis()     // Catch:{ IOException -> 0x0058 }
            int r4 = (r4 > r10 ? 1 : (r4 == r10 ? 0 : -1))
            if (r4 > 0) goto L_0x004a
            boolean r4 = r2.ready()     // Catch:{ IOException -> 0x0058 }
            if (r4 == 0) goto L_0x001c
            java.lang.String r4 = r2.readLine()     // Catch:{ IOException -> 0x0058 }
            r3.append(r4)     // Catch:{ IOException -> 0x0058 }
            java.lang.String r5 = "\n"
            r3.append(r5)     // Catch:{ IOException -> 0x0058 }
            if (r4 == 0) goto L_0x001c
            java.lang.String r5 = "rtt"
            r6 = 2
            r7 = 0
            boolean r5 = kotlin.text.StringsKt__StringsKt.V2(r4, r5, r7, r6, r0)     // Catch:{ IOException -> 0x0058 }
            if (r5 == 0) goto L_0x001c
            java.lang.String r5 = "min/avg/max/mdev"
            boolean r4 = kotlin.text.StringsKt__StringsKt.V2(r4, r5, r7, r6, r0)     // Catch:{ IOException -> 0x0058 }
            if (r4 == 0) goto L_0x001c
        L_0x004a:
            r2.close()     // Catch:{ IOException -> 0x0058 }
            r1.close()     // Catch:{ IOException -> 0x0058 }
            java.lang.String r10 = r3.toString()     // Catch:{ IOException -> 0x0058 }
            r9.destroy()
            return r10
        L_0x0058:
            r10 = move-exception
            goto L_0x005e
        L_0x005a:
            r10 = move-exception
            goto L_0x0069
        L_0x005c:
            r10 = move-exception
            r9 = r0
        L_0x005e:
            r10.printStackTrace()     // Catch:{ all -> 0x0067 }
            if (r9 == 0) goto L_0x0066
            r9.destroy()
        L_0x0066:
            return r0
        L_0x0067:
            r10 = move-exception
            r0 = r9
        L_0x0069:
            if (r0 == 0) goto L_0x006e
            r0.destroy()
        L_0x006e:
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.security.norton.tools.portchecker.utils.a.i(java.lang.String, long):java.lang.String");
    }

    @NotNull
    public final String b(@Nullable String str, @NotNull f fVar) {
        String str2;
        int intValue;
        f0.p(fVar, "pingSetting");
        String str3 = (!vd.b.l(fVar.r()) || fVar.m() == null) ? "/system/bin/ping -c 1" : "/system/bin/ping6 -c 1";
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str3);
        if (fVar.p() != null) {
            str2 = " -i " + fVar.p() + " -w " + fVar.p();
        } else {
            str2 = " -i 1 -w 1";
        }
        sb2.append(str2);
        String sb3 = sb2.toString();
        Integer n10 = fVar.n();
        if (n10 != null && (intValue = n10.intValue()) > 0) {
            if (intValue > f39728g) {
                intValue = f39728g;
            }
            sb3 = sb3 + " -s " + intValue;
        }
        Integer q10 = fVar.q();
        if (q10 != null) {
            q10.intValue();
            sb3 = sb3 + " -t " + fVar.q();
        }
        return sb3 + ' ' + str;
    }

    @NotNull
    public final e d(@NotNull f fVar) {
        f0.p(fVar, "pingSetting");
        String e10 = e(fVar.r());
        Float p10 = fVar.p();
        String i10 = i(b(e10, fVar), System.currentTimeMillis() + (p10 != null ? d.N0(p10.floatValue() * ((float) 1000)) : 1000));
        Boolean bool = Boolean.FALSE;
        e eVar = new e(e10, "", "", "", bool, -1.0f, "");
        if (i10 == null || (StringsKt__StringsKt.V2(i10, "Empty", false, 2, (Object) null) && StringsKt__StringsKt.V2(i10, "NULL", false, 2, (Object) null))) {
            eVar.t(bool);
            return eVar;
        }
        eVar.w(e10);
        j(eVar, i10);
        return eVar;
    }

    @Nullable
    public final String e(@Nullable String str) {
        if (str == null) {
            return "";
        }
        int length = str.length() - 1;
        int i10 = 0;
        boolean z10 = false;
        while (i10 <= length) {
            boolean z11 = f0.t(str.charAt(!z10 ? i10 : length), 32) <= 0;
            if (!z10) {
                if (!z11) {
                    z10 = true;
                } else {
                    i10++;
                }
            } else if (!z11) {
                break;
            } else {
                length--;
            }
        }
        String obj = str.subSequence(i10, length + 1).toString();
        Locale locale = Locale.getDefault();
        f0.o(locale, "getDefault()");
        String lowerCase = obj.toLowerCase(locale);
        f0.o(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        return u.u2(lowerCase, ProxyConfig.f15134c, false, 2, (Object) null) ? c(str) : str;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0045, code lost:
        r12 = r12.group(1);
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String f(@org.jetbrains.annotations.NotNull java.lang.String r12) {
        /*
            r11 = this;
            java.lang.String r0 = "pingString"
            kotlin.jvm.internal.f0.p(r12, r0)
            java.lang.String r0 = "data."
            r1 = 0
            r2 = 2
            r3 = 0
            boolean r0 = kotlin.text.StringsKt__StringsKt.V2(r12, r0, r1, r2, r3)
            java.lang.String r4 = ""
            if (r0 == 0) goto L_0x004e
            java.lang.String r0 = "icmp_seq="
            boolean r0 = kotlin.text.StringsKt__StringsKt.V2(r12, r0, r1, r2, r3)
            if (r0 != 0) goto L_0x001b
            goto L_0x004e
        L_0x001b:
            java.lang.String r6 = "data."
            r7 = 0
            r8 = 0
            r9 = 6
            r10 = 0
            r5 = r12
            int r0 = kotlin.text.StringsKt__StringsKt.r3(r5, r6, r7, r8, r9, r10)
            java.lang.String r6 = "icmp_seq="
            int r1 = kotlin.text.StringsKt__StringsKt.r3(r5, r6, r7, r8, r9, r10)
            java.lang.String r12 = r12.substring(r0, r1)
            java.lang.String r0 = "this as java.lang.String…ing(startIndex, endIndex)"
            kotlin.jvm.internal.f0.o(r12, r0)
            java.lang.String r0 = "rom\\s(.*):"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            java.util.regex.Matcher r12 = r0.matcher(r12)
            boolean r0 = r12.find()
            if (r0 == 0) goto L_0x004e
            r0 = 1
            java.lang.String r12 = r12.group(r0)
            if (r12 != 0) goto L_0x004d
            goto L_0x004e
        L_0x004d:
            r4 = r12
        L_0x004e:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.security.norton.tools.portchecker.utils.a.f(java.lang.String):java.lang.String");
    }

    /* JADX WARNING: Removed duplicated region for block: B:121:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:123:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:125:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:127:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final float g(@org.jetbrains.annotations.NotNull java.lang.String r11, @org.jetbrains.annotations.Nullable java.lang.String r12) {
        /*
            r10 = this;
            java.lang.String r0 = "pingString"
            kotlin.jvm.internal.f0.p(r11, r0)
            r0 = 0
            java.lang.String r1 = "rtt"
            r2 = 0
            r3 = 2
            boolean r0 = kotlin.text.StringsKt__StringsKt.V2(r11, r1, r2, r3, r0)
            r1 = -1082130432(0xffffffffbf800000, float:-1.0)
            if (r0 != 0) goto L_0x0013
            return r1
        L_0x0013:
            java.lang.String r5 = "rtt"
            r6 = 0
            r7 = 0
            r8 = 6
            r9 = 0
            r4 = r11
            int r0 = kotlin.text.StringsKt__StringsKt.r3(r4, r5, r6, r7, r8, r9)
            java.lang.String r11 = r11.substring(r0)
            java.lang.String r0 = "this as java.lang.String).substring(startIndex)"
            kotlin.jvm.internal.f0.o(r11, r0)
            java.lang.String r0 = "^rtt\\smin/avg/max/mdev\\s=\\s(\\d+(?:\\.\\d+)?)/(\\d+(?:\\.\\d+)?)/(\\d+(?:\\.\\d+)?)/(\\d+(?:\\.\\d+)?)\\sms$"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            java.util.regex.Matcher r11 = r0.matcher(r11)
            boolean r0 = r11.find()
            if (r0 == 0) goto L_0x0163
            if (r12 == 0) goto L_0x0163
            int r0 = r12.hashCode()
            r4 = 32
            r5 = 1
            switch(r0) {
                case 96978: goto L_0x011b;
                case 107876: goto L_0x00d4;
                case 108114: goto L_0x008d;
                case 3346568: goto L_0x0045;
                default: goto L_0x0043;
            }
        L_0x0043:
            goto L_0x0163
        L_0x0045:
            java.lang.String r0 = "mdev"
            boolean r12 = r12.equals(r0)
            if (r12 != 0) goto L_0x004f
            goto L_0x0163
        L_0x004f:
            r12 = 4
            java.lang.String r11 = r11.group(r12)
            if (r11 == 0) goto L_0x0163
            int r12 = r11.length()
            int r12 = r12 - r5
            r0 = r2
            r3 = r0
        L_0x005d:
            if (r0 > r12) goto L_0x0080
            if (r3 != 0) goto L_0x0063
            r6 = r0
            goto L_0x0064
        L_0x0063:
            r6 = r12
        L_0x0064:
            char r6 = r11.charAt(r6)
            int r6 = kotlin.jvm.internal.f0.t(r6, r4)
            if (r6 > 0) goto L_0x0070
            r6 = r5
            goto L_0x0071
        L_0x0070:
            r6 = r2
        L_0x0071:
            if (r3 != 0) goto L_0x007a
            if (r6 != 0) goto L_0x0077
            r3 = r5
            goto L_0x005d
        L_0x0077:
            int r0 = r0 + 1
            goto L_0x005d
        L_0x007a:
            if (r6 != 0) goto L_0x007d
            goto L_0x0080
        L_0x007d:
            int r12 = r12 + -1
            goto L_0x005d
        L_0x0080:
            int r12 = r12 + r5
            java.lang.CharSequence r11 = r11.subSequence(r0, r12)
            java.lang.String r11 = r11.toString()
            if (r11 == 0) goto L_0x0163
            goto L_0x015f
        L_0x008d:
            java.lang.String r0 = "min"
            boolean r12 = r12.equals(r0)
            if (r12 != 0) goto L_0x0097
            goto L_0x0163
        L_0x0097:
            java.lang.String r11 = r11.group(r5)
            if (r11 == 0) goto L_0x0163
            int r12 = r11.length()
            int r12 = r12 - r5
            r0 = r2
            r3 = r0
        L_0x00a4:
            if (r0 > r12) goto L_0x00c7
            if (r3 != 0) goto L_0x00aa
            r6 = r0
            goto L_0x00ab
        L_0x00aa:
            r6 = r12
        L_0x00ab:
            char r6 = r11.charAt(r6)
            int r6 = kotlin.jvm.internal.f0.t(r6, r4)
            if (r6 > 0) goto L_0x00b7
            r6 = r5
            goto L_0x00b8
        L_0x00b7:
            r6 = r2
        L_0x00b8:
            if (r3 != 0) goto L_0x00c1
            if (r6 != 0) goto L_0x00be
            r3 = r5
            goto L_0x00a4
        L_0x00be:
            int r0 = r0 + 1
            goto L_0x00a4
        L_0x00c1:
            if (r6 != 0) goto L_0x00c4
            goto L_0x00c7
        L_0x00c4:
            int r12 = r12 + -1
            goto L_0x00a4
        L_0x00c7:
            int r12 = r12 + r5
            java.lang.CharSequence r11 = r11.subSequence(r0, r12)
            java.lang.String r11 = r11.toString()
            if (r11 == 0) goto L_0x0163
            goto L_0x015f
        L_0x00d4:
            java.lang.String r0 = "max"
            boolean r12 = r12.equals(r0)
            if (r12 != 0) goto L_0x00de
            goto L_0x0163
        L_0x00de:
            r12 = 3
            java.lang.String r11 = r11.group(r12)
            if (r11 == 0) goto L_0x0163
            int r12 = r11.length()
            int r12 = r12 - r5
            r0 = r2
            r3 = r0
        L_0x00ec:
            if (r0 > r12) goto L_0x010f
            if (r3 != 0) goto L_0x00f2
            r6 = r0
            goto L_0x00f3
        L_0x00f2:
            r6 = r12
        L_0x00f3:
            char r6 = r11.charAt(r6)
            int r6 = kotlin.jvm.internal.f0.t(r6, r4)
            if (r6 > 0) goto L_0x00ff
            r6 = r5
            goto L_0x0100
        L_0x00ff:
            r6 = r2
        L_0x0100:
            if (r3 != 0) goto L_0x0109
            if (r6 != 0) goto L_0x0106
            r3 = r5
            goto L_0x00ec
        L_0x0106:
            int r0 = r0 + 1
            goto L_0x00ec
        L_0x0109:
            if (r6 != 0) goto L_0x010c
            goto L_0x010f
        L_0x010c:
            int r12 = r12 + -1
            goto L_0x00ec
        L_0x010f:
            int r12 = r12 + r5
            java.lang.CharSequence r11 = r11.subSequence(r0, r12)
            java.lang.String r11 = r11.toString()
            if (r11 == 0) goto L_0x0163
            goto L_0x015f
        L_0x011b:
            java.lang.String r0 = "avg"
            boolean r12 = r12.equals(r0)
            if (r12 != 0) goto L_0x0124
            goto L_0x0163
        L_0x0124:
            java.lang.String r11 = r11.group(r3)
            if (r11 == 0) goto L_0x0163
            int r12 = r11.length()
            int r12 = r12 - r5
            r0 = r2
            r3 = r0
        L_0x0131:
            if (r0 > r12) goto L_0x0154
            if (r3 != 0) goto L_0x0137
            r6 = r0
            goto L_0x0138
        L_0x0137:
            r6 = r12
        L_0x0138:
            char r6 = r11.charAt(r6)
            int r6 = kotlin.jvm.internal.f0.t(r6, r4)
            if (r6 > 0) goto L_0x0144
            r6 = r5
            goto L_0x0145
        L_0x0144:
            r6 = r2
        L_0x0145:
            if (r3 != 0) goto L_0x014e
            if (r6 != 0) goto L_0x014b
            r3 = r5
            goto L_0x0131
        L_0x014b:
            int r0 = r0 + 1
            goto L_0x0131
        L_0x014e:
            if (r6 != 0) goto L_0x0151
            goto L_0x0154
        L_0x0151:
            int r12 = r12 + -1
            goto L_0x0131
        L_0x0154:
            int r12 = r12 + r5
            java.lang.CharSequence r11 = r11.subSequence(r0, r12)
            java.lang.String r11 = r11.toString()
            if (r11 == 0) goto L_0x0163
        L_0x015f:
            float r1 = java.lang.Float.parseFloat(r11)
        L_0x0163:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.security.norton.tools.portchecker.utils.a.g(java.lang.String, java.lang.String):float");
    }

    public final void j(@NotNull e eVar, @NotNull String str) {
        f0.p(eVar, "pingResult");
        f0.p(str, "pingString");
        k(eVar, str);
        eVar.t(Boolean.valueOf(h(str)));
        eVar.r(f(str));
        eVar.s(g(str, "avg"));
    }

    public final void k(@NotNull e eVar, @NotNull String str) {
        f0.p(eVar, "pingResult");
        f0.p(str, "pingString");
        String str2 = "";
        if (!StringsKt__StringsKt.V2(str, "PING", false, 2, (Object) null) || !StringsKt__StringsKt.V2(str, "data.", false, 2, (Object) null)) {
            eVar.v(str2);
            eVar.u(str2);
            return;
        }
        String str3 = str;
        String substring = str.substring(StringsKt__StringsKt.r3(str3, "PING", 0, false, 6, (Object) null), StringsKt__StringsKt.r3(str3, "data.", 0, false, 6, (Object) null));
        f0.o(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        Matcher matcher = Pattern.compile("PING\\s(.*)\\s\\(([0-9]*)\\.([0-9]*)\\.([0-9]*)\\.([0-9]*)\\)").matcher(substring);
        if (matcher.find()) {
            eVar.v(matcher.group(1));
            String group = matcher.group(2);
            if (group != null) {
                str2 = group;
            }
            eVar.u(str2 + '.' + matcher.group(3) + '.' + matcher.group(4) + '.' + matcher.group(5));
            return;
        }
        eVar.v(str2);
        eVar.u(str2);
    }

    public final void l(@Nullable f fVar, @Nullable b bVar) {
        if (fVar != null && bVar != null && fVar.k() != null) {
            HashMap<b, C0343a> hashMap = f39723b;
            if (!hashMap.containsKey(bVar)) {
                float f10 = (float) 1000;
                Float o10 = fVar.o();
                int L0 = d.L0(f10 * (o10 != null ? o10.floatValue() : 1000.0f));
                C0343a aVar = new C0343a(fVar, new Timer(), new ArrayList());
                hashMap.put(bVar, aVar);
                aVar.c().schedule(new c(bVar, fVar), 0, (long) L0);
            }
        }
    }

    public final void m(@NotNull b bVar) {
        f0.p(bVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        HashMap<b, C0343a> hashMap = f39723b;
        if (hashMap.containsKey(bVar)) {
            C0343a aVar = hashMap.get(bVar);
            f0.m(aVar);
            aVar.c().cancel();
            hashMap.remove(bVar);
        }
    }
}
