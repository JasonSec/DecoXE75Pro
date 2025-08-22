package com.tplink.apps.feature.security.norton.utils;

import com.tplink.apps.data.security.norton.model.e;
import com.tplink.apps.data.security.norton.model.f;
import com.tplink.apps.data.security.norton.model.i;
import com.tplink.apps.data.security.norton.model.j;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import r8.c;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001:\u00039:\u0018B\t\b\u0002¢\u0006\u0004\b7\u00108J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002H\u0002J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\n\u001a\u00020\tH\u0002J\b\u0010\f\u001a\u00020\u000bH\u0002J!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u0006\u0010\u0014\u001a\u00020\tJ\u0006\u0010\u0015\u001a\u00020\tJ\u0006\u0010\u0016\u001a\u00020\tR\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010!\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010$\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010'\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010+\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010,\u001a\u00020\u00178\u0002X\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0019R\u0014\u0010.\u001a\u00020\u000b8\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010-R\u0014\u0010/\u001a\u00020\u000b8\u0002XT¢\u0006\u0006\n\u0004\b\u0014\u0010-R\u0014\u00100\u001a\u00020\u000b8\u0002XT¢\u0006\u0006\n\u0004\b\u0015\u0010-R\u0014\u00101\u001a\u00020\u000b8\u0002XT¢\u0006\u0006\n\u0004\b\u0007\u0010-R\u0014\u00102\u001a\u00020\u000b8\u0002XT¢\u0006\u0006\n\u0004\b\b\u0010-R\u0014\u00103\u001a\u00020\u000b8\u0002XT¢\u0006\u0006\n\u0004\b\u0012\u0010-R\u0014\u00106\u001a\u0002048\u0002XT¢\u0006\u0006\n\u0004\b\n\u00105¨\u0006;"}, d2 = {"Lcom/tplink/apps/feature/security/norton/utils/PortScanUtil;", "", "", "url", "", "i", "rangesString", "l", "m", "Lkotlin/d1;", "o", "", "h", "Lcom/tplink/apps/data/security/norton/model/j;", "portScanSetting", "Lcom/tplink/apps/feature/security/norton/utils/PortScanUtil$a;", "mPortScanListener", "Lcom/tplink/apps/feature/security/norton/utils/PortScanUtil$PortScanStatus;", "n", "(Lcom/tplink/apps/data/security/norton/model/j;Lcom/tplink/apps/feature/security/norton/utils/PortScanUtil$a;)Lcom/tplink/apps/feature/security/norton/utils/PortScanUtil$PortScanStatus;", "j", "k", "q", "Ljava/util/concurrent/atomic/AtomicBoolean;", "b", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isScanning", "", "c", "Ljava/util/List;", "portNumbers", "d", "Ljava/lang/String;", "targetHost", "e", "Ljava/lang/Integer;", "timeout", "f", "Lcom/tplink/apps/feature/security/norton/utils/PortScanUtil$a;", "portScanListener", "Ljava/util/concurrent/ExecutorService;", "g", "Ljava/util/concurrent/ExecutorService;", "executorService", "isPausing", "I", "MAX_NUM", "NUM_256", "NUM_5", "NUM_3", "NUM_125", "NUM_200", "", "J", "NUM_1000", "<init>", "()V", "a", "PortScanStatus", "norton_release"}, k = 1, mv = {1, 7, 1})
public final class PortScanUtil {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final PortScanUtil f39734a = new PortScanUtil();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final AtomicBoolean f39735b = new AtomicBoolean(false);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final List<Integer> f39736c = new ArrayList();
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    public static String f39737d = null;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    public static Integer f39738e = null;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    public static a f39739f = null;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private static ExecutorService f39740g = null;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public static final AtomicBoolean f39741h = new AtomicBoolean(false);

    /* renamed from: i  reason: collision with root package name */
    private static final int f39742i = 65535;

    /* renamed from: j  reason: collision with root package name */
    private static final int f39743j = 256;

    /* renamed from: k  reason: collision with root package name */
    private static final int f39744k = 5;

    /* renamed from: l  reason: collision with root package name */
    private static final int f39745l = 3;

    /* renamed from: m  reason: collision with root package name */
    private static final int f39746m = 125;

    /* renamed from: n  reason: collision with root package name */
    private static final int f39747n = 200;

    /* renamed from: o  reason: collision with root package name */
    private static final long f39748o = 1000;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/tplink/apps/feature/security/norton/utils/PortScanUtil$PortScanStatus;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "MULTIPLE_SCAN_ERROR", "URL_INVALID", "PORT_RANGES_INVALID", "NETWORK_ERROR", "EMPTY_LISTENER", "SUCCESS", "norton_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public enum PortScanStatus {
        MULTIPLE_SCAN_ERROR("multipleScanError"),
        URL_INVALID("urlInvalid"),
        PORT_RANGES_INVALID("portRangesInvalid"),
        NETWORK_ERROR("networkError"),
        EMPTY_LISTENER("emptyListener"),
        SUCCESS("success");
        
        @NotNull
        private final String value;

        private PortScanStatus(String str) {
            this.value = str;
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&J\b\u0010\u0006\u001a\u00020\u0004H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/tplink/apps/feature/security/norton/utils/PortScanUtil$a;", "", "Lcom/tplink/apps/data/security/norton/model/i;", "portScanResult", "Lkotlin/d1;", "a", "onFinish", "norton_release"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void a(@Nullable i iVar);

        void onFinish();
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u000f\u0010\u0010B\u0019\b\u0016\u0012\u0006\u0010\f\u001a\u00020\u0004\u0012\u0006\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0011J \u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\n\u001a\u00020\tH\u0016R\u0016\u0010\f\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u000bR\u0016\u0010\u000e\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000b¨\u0006\u0012"}, d2 = {"Lcom/tplink/apps/feature/security/norton/utils/PortScanUtil$b;", "Ljava/lang/Runnable;", "Ljava/net/SocketAddress;", "socketAddress", "", "timeout", "count", "", "a", "Lkotlin/d1;", "run", "I", "threadNumber", "b", "idNumber", "<init>", "()V", "(II)V", "norton_release"}, k = 1, mv = {1, 7, 1})
    public static final class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        private int f39749a;

        /* renamed from: b  reason: collision with root package name */
        private int f39750b;

        public b() {
        }

        public b(int i10, int i11) {
            this();
            this.f39749a = i10;
            this.f39750b = i11;
        }

        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0019 */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private final boolean a(java.net.SocketAddress r4, int r5, int r6) {
            /*
                r3 = this;
                r0 = 0
                r1 = r0
            L_0x0002:
                if (r1 >= r6) goto L_0x001f
                java.net.Socket r2 = new java.net.Socket
                r2.<init>()
                r2.connect(r4, r5)     // Catch:{ Exception -> 0x0019, all -> 0x0014 }
                r2.close()     // Catch:{ Exception -> 0x0019, all -> 0x0014 }
                r2.close()     // Catch:{ IOException -> 0x0012 }
            L_0x0012:
                r4 = 1
                return r4
            L_0x0014:
                r4 = move-exception
                r2.close()     // Catch:{ IOException -> 0x0018 }
            L_0x0018:
                throw r4
            L_0x0019:
                r2.close()     // Catch:{ IOException -> 0x001c }
            L_0x001c:
                int r1 = r1 + 1
                goto L_0x0002
            L_0x001f:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.security.norton.utils.PortScanUtil.b.a(java.net.SocketAddress, int, int):boolean");
        }

        public void run() {
            a c10;
            i iVar;
            try {
                InetAddress byName = InetAddress.getByName(PortScanUtil.f39737d);
                int i10 = this.f39750b;
                while (i10 < PortScanUtil.f39736c.size() && PortScanUtil.f39735b.get()) {
                    while (PortScanUtil.f39741h.get()) {
                        Thread.sleep(200);
                    }
                    if (!Thread.interrupted()) {
                        int intValue = ((Number) PortScanUtil.f39736c.get(i10)).intValue();
                        InetSocketAddress inetSocketAddress = new InetSocketAddress(byName, intValue);
                        Integer e10 = PortScanUtil.f39738e;
                        boolean z10 = false;
                        if (e10 != null && a(inetSocketAddress, e10.intValue(), 1)) {
                            z10 = true;
                        }
                        if (z10) {
                            c10 = PortScanUtil.f39739f;
                            if (c10 != null) {
                                iVar = new i(Integer.valueOf(intValue), Boolean.TRUE, "");
                            }
                            i10 += this.f39749a;
                        } else {
                            c10 = PortScanUtil.f39739f;
                            if (c10 != null) {
                                iVar = new i(Integer.valueOf(intValue), Boolean.FALSE, "");
                            }
                            i10 += this.f39749a;
                        }
                        c10.a(iVar);
                        i10 += this.f39749a;
                    } else {
                        return;
                    }
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    private PortScanUtil() {
    }

    private final int h() {
        return 125;
    }

    private final boolean i(String str) {
        return Pattern.compile("^(?=^.{3,255}$)(http(s)?:\\/\\/)?(www\\.)?[a-zA-Z0-9][-a-zA-Z0-9]{0,62}(\\.[a-zA-Z0-9][-a-zA-Z0-9]{0,62})+(:\\d+)*(\\/\\w+\\.\\w+)*$").matcher(str).find();
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x0065  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0067  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x006a A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x006b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final boolean l(java.lang.String r12) {
        /*
            r11 = this;
            java.lang.String r0 = "[^\\d-,]"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            java.util.regex.Matcher r0 = r0.matcher(r12)
            boolean r0 = r0.find()
            r1 = 0
            if (r0 == 0) goto L_0x0012
            return r1
        L_0x0012:
            kotlin.text.Regex r0 = new kotlin.text.Regex
            java.lang.String r2 = ","
            r0.<init>((java.lang.String) r2)
            java.util.List r12 = r0.split(r12, r1)
            boolean r0 = r12.isEmpty()
            r2 = 1
            if (r0 != 0) goto L_0x004f
            int r0 = r12.size()
            java.util.ListIterator r0 = r12.listIterator(r0)
        L_0x002c:
            boolean r3 = r0.hasPrevious()
            if (r3 == 0) goto L_0x004f
            java.lang.Object r3 = r0.previous()
            java.lang.String r3 = (java.lang.String) r3
            int r3 = r3.length()
            if (r3 != 0) goto L_0x0040
            r3 = r2
            goto L_0x0041
        L_0x0040:
            r3 = r1
        L_0x0041:
            if (r3 != 0) goto L_0x002c
            java.lang.Iterable r12 = (java.lang.Iterable) r12
            int r0 = r0.nextIndex()
            int r0 = r0 + r2
            java.util.List r12 = kotlin.collections.CollectionsKt___CollectionsKt.E5(r12, r0)
            goto L_0x0053
        L_0x004f:
            java.util.List r12 = kotlin.collections.CollectionsKt__CollectionsKt.F()
        L_0x0053:
            java.util.Collection r12 = (java.util.Collection) r12
            java.lang.String[] r0 = new java.lang.String[r1]
            java.lang.Object[] r12 = r12.toArray(r0)
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>"
            kotlin.jvm.internal.f0.n(r12, r0)
            java.lang.String[] r12 = (java.lang.String[]) r12
            int r3 = r12.length
            if (r3 != 0) goto L_0x0067
            r3 = r2
            goto L_0x0068
        L_0x0067:
            r3 = r1
        L_0x0068:
            if (r3 == 0) goto L_0x006b
            return r1
        L_0x006b:
            java.util.TreeSet r3 = new java.util.TreeSet
            r3.<init>()
            int r4 = r12.length
            r5 = r1
        L_0x0072:
            if (r5 >= r4) goto L_0x0153
            r6 = r12[r5]
            int r6 = r6.length()
            if (r6 != 0) goto L_0x007e
            r6 = r2
            goto L_0x007f
        L_0x007e:
            r6 = r1
        L_0x007f:
            if (r6 == 0) goto L_0x0083
            goto L_0x014e
        L_0x0083:
            r6 = r12[r5]
            r7 = 0
            java.lang.String r8 = "-"
            r9 = 2
            boolean r6 = kotlin.text.StringsKt__StringsKt.V2(r6, r8, r1, r9, r7)
            r7 = 65535(0xffff, float:9.1834E-41)
            if (r6 == 0) goto L_0x0135
            r6 = r12[r5]
            kotlin.text.Regex r10 = new kotlin.text.Regex
            r10.<init>((java.lang.String) r8)
            java.util.List r6 = r10.split(r6, r1)
            boolean r8 = r6.isEmpty()
            if (r8 != 0) goto L_0x00ce
            int r8 = r6.size()
            java.util.ListIterator r8 = r6.listIterator(r8)
        L_0x00ab:
            boolean r10 = r8.hasPrevious()
            if (r10 == 0) goto L_0x00ce
            java.lang.Object r10 = r8.previous()
            java.lang.String r10 = (java.lang.String) r10
            int r10 = r10.length()
            if (r10 != 0) goto L_0x00bf
            r10 = r2
            goto L_0x00c0
        L_0x00bf:
            r10 = r1
        L_0x00c0:
            if (r10 != 0) goto L_0x00ab
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            int r8 = r8.nextIndex()
            int r8 = r8 + r2
            java.util.List r6 = kotlin.collections.CollectionsKt___CollectionsKt.E5(r6, r8)
            goto L_0x00d2
        L_0x00ce:
            java.util.List r6 = kotlin.collections.CollectionsKt__CollectionsKt.F()
        L_0x00d2:
            java.util.Collection r6 = (java.util.Collection) r6
            java.lang.String[] r8 = new java.lang.String[r1]
            java.lang.Object[] r6 = r6.toArray(r8)
            kotlin.jvm.internal.f0.n(r6, r0)
            java.lang.String[] r6 = (java.lang.String[]) r6
            int r8 = r6.length
            if (r8 != r9) goto L_0x0134
            r8 = r6[r1]
            int r8 = r8.length()
            if (r8 != 0) goto L_0x00ec
            r8 = r2
            goto L_0x00ed
        L_0x00ec:
            r8 = r1
        L_0x00ed:
            if (r8 != 0) goto L_0x0134
            r8 = r6[r2]
            int r8 = r8.length()
            if (r8 != 0) goto L_0x00f9
            r8 = r2
            goto L_0x00fa
        L_0x00f9:
            r8 = r1
        L_0x00fa:
            if (r8 == 0) goto L_0x00fd
            goto L_0x0134
        L_0x00fd:
            r8 = r6[r1]     // Catch:{ Exception -> 0x0134 }
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)     // Catch:{ Exception -> 0x0134 }
            java.lang.String r9 = "valueOf(ranges[0])"
            kotlin.jvm.internal.f0.o(r8, r9)     // Catch:{ Exception -> 0x0134 }
            int r8 = r8.intValue()     // Catch:{ Exception -> 0x0134 }
            r6 = r6[r2]     // Catch:{ Exception -> 0x0134 }
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)     // Catch:{ Exception -> 0x0134 }
            java.lang.String r9 = "valueOf(ranges[1])"
            kotlin.jvm.internal.f0.o(r6, r9)     // Catch:{ Exception -> 0x0134 }
            int r6 = r6.intValue()     // Catch:{ Exception -> 0x0134 }
            if (r8 <= r6) goto L_0x0120
            r8 = r8 ^ r6
            r6 = r6 ^ r8
            r8 = r8 ^ r6
        L_0x0120:
            if (r8 > r6) goto L_0x014e
        L_0x0122:
            if (r8 >= 0) goto L_0x0125
            return r1
        L_0x0125:
            if (r8 <= r7) goto L_0x0128
            return r1
        L_0x0128:
            java.lang.Integer r9 = java.lang.Integer.valueOf(r8)
            r3.add(r9)
            if (r8 == r6) goto L_0x014e
            int r8 = r8 + 1
            goto L_0x0122
        L_0x0134:
            return r1
        L_0x0135:
            r6 = r12[r5]     // Catch:{ Exception -> 0x0152 }
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)     // Catch:{ Exception -> 0x0152 }
            java.lang.String r8 = "{\n                    In…index])\n                }"
            kotlin.jvm.internal.f0.o(r6, r8)     // Catch:{ Exception -> 0x0152 }
            int r6 = r6.intValue()     // Catch:{ Exception -> 0x0152 }
            if (r6 <= r7) goto L_0x0147
            return r1
        L_0x0147:
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r3.add(r6)
        L_0x014e:
            int r5 = r5 + 1
            goto L_0x0072
        L_0x0152:
            return r1
        L_0x0153:
            java.util.List<java.lang.Integer> r12 = f39736c
            r12.clear()
            java.util.Iterator r12 = r3.iterator()
        L_0x015c:
            boolean r0 = r12.hasNext()
            if (r0 == 0) goto L_0x0176
            java.lang.Object r0 = r12.next()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            java.util.List<java.lang.Integer> r1 = f39736c
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1.add(r0)
            goto L_0x015c
        L_0x0176:
            java.util.List<java.lang.Integer> r12 = f39736c
            kotlin.collections.y.k0(r12)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.security.norton.utils.PortScanUtil.l(java.lang.String):boolean");
    }

    private final boolean m(String str) {
        e eVar = null;
        int i10 = 3;
        while (i10 > 0) {
            i10--;
            eVar = com.tplink.apps.feature.security.norton.tools.portchecker.utils.a.f39722a.d(new f(str, (String) null, (Integer) null, (Integer) null, (Float) null, (Integer) null, (Float) null, (String) null));
            if (f0.g(eVar.m(), Boolean.TRUE)) {
                break;
            }
        }
        if (!(eVar != null ? f0.g(eVar.m(), Boolean.TRUE) : false)) {
            return false;
        }
        f39738e = Integer.valueOf(u.B(1000, u.u(200, d.L0(eVar.l() * ((float) 2)))));
        String n10 = eVar.n();
        f39737d = n10;
        if (n10 == null) {
            return false;
        }
        f0.m(n10);
        return !(n10.length() == 0);
    }

    private final void o() {
        f39735b.set(true);
        int i10 = 0;
        f39741h.set(false);
        int h10 = h();
        int h11 = h();
        int h12 = h();
        Integer num = f39738e;
        f39740g = new ThreadPoolExecutor(h11, h12, (long) ((num != null ? num.intValue() : 1000) * 5), TimeUnit.MILLISECONDS, new LinkedBlockingQueue(256));
        while (i10 < h10) {
            try {
                ExecutorService executorService = f39740g;
                if (executorService != null) {
                    executorService.execute(new b(h10, i10));
                }
                i10++;
            } catch (RejectedExecutionException unused) {
                ExecutorService executorService2 = f39740g;
                if (!(executorService2 == null || executorService2 == null)) {
                    executorService2.shutdownNow();
                }
            }
        }
        ExecutorService executorService3 = f39740g;
        if (executorService3 != null) {
            executorService3.shutdown();
        }
        new Thread(new c()).start();
    }

    /* access modifiers changed from: private */
    public static final void p() {
        boolean z10;
        do {
            try {
                Thread.sleep(1000);
            } catch (Exception e10) {
                e10.printStackTrace();
            }
            ExecutorService executorService = f39740g;
            if (executorService == null) {
                break;
            }
            if (executorService != null) {
                z10 = true;
                if (executorService.isTerminated()) {
                    continue;
                }
            }
            z10 = false;
            continue;
        } while (!z10);
        a aVar = f39739f;
        if (aVar != null) {
            f0.m(aVar);
            aVar.onFinish();
        }
        f39735b.set(false);
    }

    public final void j() {
        f39741h.set(true);
    }

    public final void k() {
        f39741h.set(false);
    }

    @NotNull
    public final synchronized PortScanStatus n(@NotNull j jVar, @Nullable a aVar) {
        f0.p(jVar, "portScanSetting");
        if (f39735b.get()) {
            return PortScanStatus.MULTIPLE_SCAN_ERROR;
        } else if (!i(String.valueOf(jVar.h()))) {
            return PortScanStatus.URL_INVALID;
        } else if (!l(String.valueOf(jVar.f()))) {
            return PortScanStatus.PORT_RANGES_INVALID;
        } else if (!m(String.valueOf(jVar.h()))) {
            return PortScanStatus.NETWORK_ERROR;
        } else {
            int g10 = jVar.g();
            if (g10 == null) {
                g10 = 1000;
            }
            f39738e = g10;
            if (aVar == null) {
                return PortScanStatus.EMPTY_LISTENER;
            }
            f39739f = aVar;
            o();
            return PortScanStatus.SUCCESS;
        }
    }

    public final void q() {
        ExecutorService executorService = f39740g;
        if (executorService != null) {
            f0.m(executorService);
            executorService.shutdownNow();
        }
        f39739f = null;
        f39735b.set(false);
        f39741h.set(false);
    }
}
