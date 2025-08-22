package com.tplink.base.util.operator;

import com.tplink.base.entity.operator.PortScanResult;
import com.tplink.base.entity.operator.PortScanSetting;
import com.tplink.base.entity.ping.PingResult;
import com.tplink.base.entity.ping.PingSetting;
import com.tplink.base.util.v;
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

public class PortScanUtil {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public static AtomicBoolean f45353a = new AtomicBoolean(false);
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public static List<Integer> f45354b = new ArrayList();
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public static String f45355c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public static Integer f45356d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public static b f45357e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public static ExecutorService f45358f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public static AtomicBoolean f45359g = new AtomicBoolean(false);

    public enum PortScanStatus {
        MULTIPLE_SCAN_ERROR("multipleScanError"),
        URL_INVALID("urlInvalid"),
        PORT_RANGES_INVALID("portRangesInvalid"),
        NETWORK_ERROR("networkError"),
        EMPTY_LISTENER("emptyListener"),
        SUCCESS("success");
        
        private final String value;

        private PortScanStatus(String str) {
            this.value = str;
        }

        public String getValue() {
            return this.value;
        }
    }

    class a implements Runnable {
        a() {
        }

        /* JADX WARNING: Removed duplicated region for block: B:0:0x0000 A[LOOP_START, MTH_ENTER_BLOCK] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void run() {
            /*
                r2 = this;
            L_0x0000:
                r0 = 1000(0x3e8, double:4.94E-321)
                java.lang.Thread.sleep(r0)     // Catch:{ Exception -> 0x0006 }
                goto L_0x000a
            L_0x0006:
                r0 = move-exception
                r0.printStackTrace()
            L_0x000a:
                java.util.concurrent.ExecutorService r0 = com.tplink.base.util.operator.PortScanUtil.f45358f
                if (r0 == 0) goto L_0x001a
                java.util.concurrent.ExecutorService r0 = com.tplink.base.util.operator.PortScanUtil.f45358f
                boolean r0 = r0.isTerminated()
                if (r0 == 0) goto L_0x0000
            L_0x001a:
                com.tplink.base.util.operator.PortScanUtil$b r0 = com.tplink.base.util.operator.PortScanUtil.f45357e
                if (r0 == 0) goto L_0x0027
                com.tplink.base.util.operator.PortScanUtil$b r0 = com.tplink.base.util.operator.PortScanUtil.f45357e
                r0.onFinish()
            L_0x0027:
                java.util.concurrent.atomic.AtomicBoolean r0 = com.tplink.base.util.operator.PortScanUtil.f45353a
                r1 = 0
                r0.set(r1)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.base.util.operator.PortScanUtil.a.run():void");
        }
    }

    public interface b {
        void a(PortScanResult portScanResult);

        void onFinish();
    }

    private static class c implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        private int f45360a;

        /* renamed from: b  reason: collision with root package name */
        private int f45361b;

        c(int i10, int i11) {
            this.f45360a = i10;
            this.f45361b = i11;
        }

        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0019 */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private boolean a(java.net.SocketAddress r4, int r5, int r6) {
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
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.base.util.operator.PortScanUtil.c.a(java.net.SocketAddress, int, int):boolean");
        }

        public void run() {
            b b10;
            PortScanResult portScanResult;
            try {
                InetAddress byName = InetAddress.getByName(PortScanUtil.f45355c);
                int i10 = this.f45361b;
                while (i10 < PortScanUtil.f45354b.size() && PortScanUtil.f45353a.get()) {
                    while (PortScanUtil.f45359g.get()) {
                        Thread.sleep(200);
                    }
                    if (!Thread.interrupted()) {
                        int intValue = ((Integer) PortScanUtil.f45354b.get(i10)).intValue();
                        if (a(new InetSocketAddress(byName, intValue), PortScanUtil.f45356d.intValue(), 1)) {
                            if (PortScanUtil.f45357e != null) {
                                b10 = PortScanUtil.f45357e;
                                portScanResult = new PortScanResult(Integer.valueOf(intValue), Boolean.TRUE, "");
                            }
                            i10 += this.f45360a;
                        } else {
                            if (PortScanUtil.f45357e != null) {
                                b10 = PortScanUtil.f45357e;
                                portScanResult = new PortScanResult(Integer.valueOf(intValue), Boolean.FALSE, "");
                            }
                            i10 += this.f45360a;
                        }
                        b10.a(portScanResult);
                        i10 += this.f45360a;
                    } else {
                        return;
                    }
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    private static int h() {
        return 125;
    }

    private static Boolean i(String str) {
        return Boolean.valueOf(Pattern.compile("^(?=^.{3,255}$)(http(s)?:\\/\\/)?(www\\.)?[a-zA-Z0-9][-a-zA-Z0-9]{0,62}(\\.[a-zA-Z0-9][-a-zA-Z0-9]{0,62})+(:\\d+)*(\\/\\w+\\.\\w+)*$").matcher(str).find());
    }

    public static void j() {
        f45359g.set(true);
    }

    public static void k() {
        f45359g.set(false);
    }

    /* JADX WARNING: Removed duplicated region for block: B:28:0x00a0  */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x00d7 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.Boolean l(java.lang.String r9) {
        /*
            java.lang.String r0 = "[^\\d-,]"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            java.util.regex.Matcher r0 = r0.matcher(r9)
            boolean r0 = r0.find()
            if (r0 == 0) goto L_0x0013
            java.lang.Boolean r9 = java.lang.Boolean.FALSE
            return r9
        L_0x0013:
            java.lang.String r0 = ","
            java.lang.String[] r9 = r9.split(r0)
            int r0 = r9.length
            if (r0 != 0) goto L_0x001f
            java.lang.Boolean r9 = java.lang.Boolean.FALSE
            return r9
        L_0x001f:
            java.util.TreeSet r0 = new java.util.TreeSet
            r0.<init>()
            r1 = 0
            r2 = r1
        L_0x0026:
            int r3 = r9.length
            if (r2 >= r3) goto L_0x00de
            r3 = r9[r2]
            boolean r3 = r3.isEmpty()
            if (r3 == 0) goto L_0x0033
            goto L_0x00d7
        L_0x0033:
            r3 = r9[r2]
            java.lang.String r4 = "-"
            boolean r3 = r3.contains(r4)
            r5 = 65535(0xffff, float:9.1834E-41)
            if (r3 == 0) goto L_0x00c5
            r3 = r9[r2]
            java.lang.String[] r3 = r3.split(r4)
            int r4 = r3.length
            r6 = 2
            if (r4 != r6) goto L_0x00c2
            r4 = r3[r1]
            boolean r4 = r4.isEmpty()
            if (r4 != 0) goto L_0x00c2
            r4 = 1
            r6 = r3[r4]
            boolean r6 = r6.isEmpty()
            if (r6 == 0) goto L_0x005c
            goto L_0x00c2
        L_0x005c:
            r6 = r3[r1]     // Catch:{ Exception -> 0x00bf }
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)     // Catch:{ Exception -> 0x00bf }
            r3 = r3[r4]     // Catch:{ Exception -> 0x00bf }
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch:{ Exception -> 0x00bf }
            int r7 = r6.intValue()
            int r8 = r3.intValue()
            if (r7 <= r8) goto L_0x0096
            int r6 = r6.intValue()
            int r7 = r3.intValue()
            r6 = r6 ^ r7
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            int r7 = r6.intValue()
            int r3 = r3.intValue()
            r3 = r3 ^ r7
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            int r6 = r6.intValue()
            int r7 = r3.intValue()
            r6 = r6 ^ r7
            goto L_0x00ba
        L_0x0096:
            int r7 = r6.intValue()
            int r8 = r3.intValue()
            if (r7 > r8) goto L_0x00d7
            int r7 = r6.intValue()
            if (r7 >= 0) goto L_0x00a9
            java.lang.Boolean r9 = java.lang.Boolean.FALSE
            return r9
        L_0x00a9:
            int r7 = r6.intValue()
            if (r7 <= r5) goto L_0x00b2
            java.lang.Boolean r9 = java.lang.Boolean.FALSE
            return r9
        L_0x00b2:
            r0.add(r6)
            int r6 = r6.intValue()
            int r6 = r6 + r4
        L_0x00ba:
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            goto L_0x0096
        L_0x00bf:
            java.lang.Boolean r9 = java.lang.Boolean.FALSE
            return r9
        L_0x00c2:
            java.lang.Boolean r9 = java.lang.Boolean.FALSE
            return r9
        L_0x00c5:
            r3 = r9[r2]     // Catch:{ Exception -> 0x00db }
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch:{ Exception -> 0x00db }
            int r4 = r3.intValue()
            if (r4 <= r5) goto L_0x00d4
            java.lang.Boolean r9 = java.lang.Boolean.FALSE
            return r9
        L_0x00d4:
            r0.add(r3)
        L_0x00d7:
            int r2 = r2 + 1
            goto L_0x0026
        L_0x00db:
            java.lang.Boolean r9 = java.lang.Boolean.FALSE
            return r9
        L_0x00de:
            java.util.List<java.lang.Integer> r9 = f45354b
            r9.clear()
            java.util.Iterator r9 = r0.iterator()
        L_0x00e7:
            boolean r0 = r9.hasNext()
            if (r0 == 0) goto L_0x00f9
            java.lang.Object r0 = r9.next()
            java.lang.Integer r0 = (java.lang.Integer) r0
            java.util.List<java.lang.Integer> r1 = f45354b
            r1.add(r0)
            goto L_0x00e7
        L_0x00f9:
            java.util.List<java.lang.Integer> r9 = f45354b
            java.util.Collections.sort(r9)
            java.lang.Boolean r9 = java.lang.Boolean.TRUE
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.base.util.operator.PortScanUtil.l(java.lang.String):java.lang.Boolean");
    }

    private static Boolean m(String str) {
        PingResult pingResult = null;
        int i10 = 3;
        while (i10 > 0) {
            i10--;
            pingResult = v.d(new PingSetting(str, (Integer) null, (Integer) null, (Float) null, (Integer) null, (Float) null));
            if (pingResult.getSuccess().booleanValue()) {
                break;
            }
        }
        if (!pingResult.getSuccess().booleanValue()) {
            return Boolean.FALSE;
        }
        f45356d = Integer.valueOf(Math.min(1000, Math.max(200, Math.round(pingResult.getRtt().floatValue() * 2.0f))));
        String targetHost = pingResult.getTargetHost();
        f45355c = targetHost;
        return Boolean.valueOf(targetHost != null && !targetHost.isEmpty());
    }

    public static synchronized PortScanStatus n(PortScanSetting portScanSetting, b bVar) {
        synchronized (PortScanUtil.class) {
            if (f45353a.get()) {
                PortScanStatus portScanStatus = PortScanStatus.MULTIPLE_SCAN_ERROR;
                return portScanStatus;
            } else if (!i(portScanSetting.getUrl()).booleanValue()) {
                PortScanStatus portScanStatus2 = PortScanStatus.URL_INVALID;
                return portScanStatus2;
            } else if (!l(portScanSetting.getRanges()).booleanValue()) {
                PortScanStatus portScanStatus3 = PortScanStatus.PORT_RANGES_INVALID;
                return portScanStatus3;
            } else if (!m(portScanSetting.getUrl()).booleanValue()) {
                PortScanStatus portScanStatus4 = PortScanStatus.NETWORK_ERROR;
                return portScanStatus4;
            } else {
                if (portScanSetting.getTimeout() != null) {
                    f45356d = portScanSetting.getTimeout();
                }
                if (bVar == null) {
                    PortScanStatus portScanStatus5 = PortScanStatus.EMPTY_LISTENER;
                    return portScanStatus5;
                }
                f45357e = bVar;
                o();
                PortScanStatus portScanStatus6 = PortScanStatus.SUCCESS;
                return portScanStatus6;
            }
        }
    }

    private static void o() {
        f45353a.set(true);
        int i10 = 0;
        f45359g.set(false);
        int h10 = h();
        f45358f = new ThreadPoolExecutor(h(), h(), (long) (f45356d.intValue() * 5), TimeUnit.MILLISECONDS, new LinkedBlockingQueue(256));
        while (i10 < h10) {
            try {
                f45358f.execute(new c(h10, i10));
                i10++;
            } catch (RejectedExecutionException unused) {
                ExecutorService executorService = f45358f;
                if (executorService != null) {
                    executorService.shutdownNow();
                }
            }
        }
        f45358f.shutdown();
        new Thread(new a()).start();
    }

    public static void p() {
        ExecutorService executorService = f45358f;
        if (executorService != null) {
            executorService.shutdownNow();
        }
        f45357e = null;
        f45353a.set(false);
        f45359g.set(false);
    }
}
