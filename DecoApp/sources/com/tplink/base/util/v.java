package com.tplink.base.util;

import androidx.webkit.ProxyConfig;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.base.entity.ping.PingResult;
import com.tplink.base.entity.ping.PingSetting;
import java.net.URI;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class v {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public static HashMap<c, b> f45511a = new HashMap<>();

    class a extends TimerTask {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c f45512a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ PingSetting f45513b;

        a(c cVar, PingSetting pingSetting) {
            this.f45512a = cVar;
            this.f45513b = pingSetting;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:14:0x006f, code lost:
            return;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void run() {
            /*
                r4 = this;
                java.util.HashMap r0 = com.tplink.base.util.v.f45511a
                com.tplink.base.util.v$c r1 = r4.f45512a
                java.lang.Object r0 = r0.get(r1)
                com.tplink.base.util.v$b r0 = (com.tplink.base.util.v.b) r0
                if (r0 != 0) goto L_0x000f
                return
            L_0x000f:
                com.tplink.base.entity.ping.PingSetting r0 = r0.f45514a
                com.tplink.base.entity.ping.PingResult r0 = com.tplink.base.util.v.d(r0)
                java.lang.Class<com.tplink.base.util.v> r1 = com.tplink.base.util.v.class
                monitor-enter(r1)
                java.util.HashMap r2 = com.tplink.base.util.v.f45511a     // Catch:{ all -> 0x0070 }
                com.tplink.base.util.v$c r3 = r4.f45512a     // Catch:{ all -> 0x0070 }
                java.lang.Object r2 = r2.get(r3)     // Catch:{ all -> 0x0070 }
                com.tplink.base.util.v$b r2 = (com.tplink.base.util.v.b) r2     // Catch:{ all -> 0x0070 }
                if (r2 != 0) goto L_0x0028
                monitor-exit(r1)     // Catch:{ all -> 0x0070 }
                return
            L_0x0028:
                com.tplink.base.entity.ping.PingSetting r3 = r4.f45513b     // Catch:{ all -> 0x0070 }
                java.lang.String r3 = r3.getId()     // Catch:{ all -> 0x0070 }
                r0.setId(r3)     // Catch:{ all -> 0x0070 }
                com.tplink.base.util.v$c r3 = r4.f45512a     // Catch:{ all -> 0x0070 }
                r3.a(r0)     // Catch:{ all -> 0x0070 }
                java.util.List<com.tplink.base.entity.ping.PingResult> r3 = r2.f45516c     // Catch:{ all -> 0x0070 }
                r3.add(r0)     // Catch:{ all -> 0x0070 }
                java.util.List<com.tplink.base.entity.ping.PingResult> r0 = r2.f45516c     // Catch:{ all -> 0x0070 }
                int r0 = r0.size()     // Catch:{ all -> 0x0070 }
                com.tplink.base.entity.ping.PingSetting r3 = r4.f45513b     // Catch:{ all -> 0x0070 }
                java.lang.Integer r3 = r3.getCount()     // Catch:{ all -> 0x0070 }
                int r3 = r3.intValue()     // Catch:{ all -> 0x0070 }
                if (r0 < r3) goto L_0x006e
                java.util.HashMap r0 = com.tplink.base.util.v.f45511a     // Catch:{ all -> 0x0070 }
                com.tplink.base.util.v$c r3 = r4.f45512a     // Catch:{ all -> 0x0070 }
                r0.remove(r3)     // Catch:{ all -> 0x0070 }
                java.util.Timer r0 = r2.f45515b     // Catch:{ all -> 0x0070 }
                r0.cancel()     // Catch:{ all -> 0x0070 }
                com.tplink.base.util.v$c r0 = r4.f45512a     // Catch:{ all -> 0x0070 }
                java.util.List<com.tplink.base.entity.ping.PingResult> r2 = r2.f45516c     // Catch:{ all -> 0x0070 }
                int r3 = r2.size()     // Catch:{ all -> 0x0070 }
                com.tplink.base.entity.ping.PingResult[] r3 = new com.tplink.base.entity.ping.PingResult[r3]     // Catch:{ all -> 0x0070 }
                java.lang.Object[] r2 = r2.toArray(r3)     // Catch:{ all -> 0x0070 }
                com.tplink.base.entity.ping.PingResult[] r2 = (com.tplink.base.entity.ping.PingResult[]) r2     // Catch:{ all -> 0x0070 }
                r0.b(r2)     // Catch:{ all -> 0x0070 }
            L_0x006e:
                monitor-exit(r1)     // Catch:{ all -> 0x0070 }
                return
            L_0x0070:
                r0 = move-exception
                monitor-exit(r1)     // Catch:{ all -> 0x0070 }
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.base.util.v.a.run():void");
        }
    }

    private static class b {

        /* renamed from: a  reason: collision with root package name */
        public PingSetting f45514a;

        /* renamed from: b  reason: collision with root package name */
        public Timer f45515b;

        /* renamed from: c  reason: collision with root package name */
        public List<PingResult> f45516c;

        public b(PingSetting pingSetting, Timer timer, List<PingResult> list) {
            this.f45514a = pingSetting;
            this.f45515b = timer;
            this.f45516c = list;
        }
    }

    public interface c {
        void a(PingResult pingResult);

        void b(PingResult[] pingResultArr);
    }

    public static String b(String str, PingSetting pingSetting) {
        StringBuilder sb2;
        String str2 = (!vd.b.l(pingSetting.getUrl()) || pingSetting.getIpv6() == null) ? "/system/bin/ping -c 1" : "/system/bin/ping6 -c 1";
        if (pingSetting.getTimeout() != null) {
            sb2 = new StringBuilder();
            sb2.append(str2);
            sb2.append(" -i ");
            sb2.append(pingSetting.getTimeout());
            sb2.append(" -w ");
            sb2.append(pingSetting.getTimeout());
        } else {
            sb2 = new StringBuilder();
            sb2.append(str2);
            sb2.append(" -i 1 -w 1");
        }
        String sb3 = sb2.toString();
        if (pingSetting.getPayloadSize() != null && pingSetting.getPayloadSize().intValue() > 0) {
            int i10 = 1464;
            if (pingSetting.getPayloadSize().intValue() <= 1464) {
                i10 = pingSetting.getPayloadSize().intValue();
            }
            sb3 = sb3 + " -s " + i10;
        }
        if (pingSetting.getTtl() != null) {
            sb3 = sb3 + " -t " + pingSetting.getTtl();
        }
        return sb3 + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + str;
    }

    private static String c(String str) {
        try {
            return URI.create(str).getHost();
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public static PingResult d(PingSetting pingSetting) {
        String e10 = e(pingSetting.getUrl());
        String i10 = i(b(e10, pingSetting), System.currentTimeMillis() + (pingSetting.getTimeout() != null ? (long) Math.round(pingSetting.getTimeout().floatValue() * 1000.0f) : 1000));
        Boolean bool = Boolean.FALSE;
        PingResult pingResult = new PingResult(e10, "", "", "", bool, Float.valueOf(-1.0f), "");
        if (i10 == null || (i10.contains("Empty") && i10.contains("NULL"))) {
            pingResult.setSuccess(bool);
            return pingResult;
        }
        pingResult.setUrl(e10);
        j(pingResult, i10);
        return pingResult;
    }

    public static String e(String str) {
        return str == null ? "" : str.trim().toLowerCase().startsWith(ProxyConfig.f15134c) ? c(str) : str;
    }

    public static String f(String str) {
        if (str.contains("data.") && str.contains("icmp_seq=")) {
            Matcher matcher = Pattern.compile("rom\\s(.*):").matcher(str.substring(str.indexOf("data."), str.indexOf("icmp_seq=")));
            if (matcher.find()) {
                return matcher.group(1);
            }
        }
        return "";
    }

    public static Float g(String str, String str2) {
        String group;
        boolean contains = str.contains("rtt");
        Float valueOf = Float.valueOf(-1.0f);
        if (!contains) {
            return valueOf;
        }
        Matcher matcher = Pattern.compile("^rtt\\smin/avg/max/mdev\\s=\\s(\\d+(?:\\.\\d+)?)/(\\d+(?:\\.\\d+)?)/(\\d+(?:\\.\\d+)?)/(\\d+(?:\\.\\d+)?)\\sms$").matcher(str.substring(str.indexOf("rtt")));
        if (!matcher.find()) {
            return valueOf;
        }
        str2.hashCode();
        char c10 = 65535;
        switch (str2.hashCode()) {
            case 96978:
                if (str2.equals("avg")) {
                    c10 = 0;
                    break;
                }
                break;
            case 107876:
                if (str2.equals("max")) {
                    c10 = 1;
                    break;
                }
                break;
            case 108114:
                if (str2.equals("min")) {
                    c10 = 2;
                    break;
                }
                break;
            case 3346568:
                if (str2.equals("mdev")) {
                    c10 = 3;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                group = matcher.group(2);
                break;
            case 1:
                group = matcher.group(3);
                break;
            case 2:
                group = matcher.group(1);
                break;
            case 3:
                group = matcher.group(4);
                break;
            default:
                return valueOf;
        }
        return Float.valueOf(Float.parseFloat(group.trim()));
    }

    private static Boolean h(String str) {
        if (!str.contains("---") || !str.contains("packet loss")) {
            return Boolean.FALSE;
        }
        Matcher matcher = Pattern.compile("([0-9]*)\\spackets\\stransmitted,\\s([0-9]*)\\sreceived,\\s([0-9]*)%\\s").matcher(str.substring(str.indexOf("---"), str.indexOf("packet loss")));
        if (!matcher.find()) {
            return Boolean.FALSE;
        }
        return Boolean.valueOf(Integer.valueOf(matcher.group(2)).intValue() > 0);
    }

    /* JADX WARNING: Removed duplicated region for block: B:25:0x0061  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0069  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String i(java.lang.String r6, long r7) {
        /*
            r0 = 0
            java.lang.Runtime r1 = java.lang.Runtime.getRuntime()     // Catch:{ IOException -> 0x005a, all -> 0x0058 }
            java.lang.Process r6 = r1.exec(r6)     // Catch:{ IOException -> 0x005a, all -> 0x0058 }
            java.io.InputStream r1 = r6.getInputStream()     // Catch:{ IOException -> 0x0056 }
            java.io.BufferedReader r2 = new java.io.BufferedReader     // Catch:{ IOException -> 0x0056 }
            java.io.InputStreamReader r3 = new java.io.InputStreamReader     // Catch:{ IOException -> 0x0056 }
            r3.<init>(r1)     // Catch:{ IOException -> 0x0056 }
            r2.<init>(r3)     // Catch:{ IOException -> 0x0056 }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x0056 }
            r3.<init>()     // Catch:{ IOException -> 0x0056 }
        L_0x001c:
            long r4 = java.lang.System.currentTimeMillis()     // Catch:{ IOException -> 0x0056 }
            int r4 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r4 > 0) goto L_0x0048
            boolean r4 = r2.ready()     // Catch:{ IOException -> 0x0056 }
            if (r4 == 0) goto L_0x001c
            java.lang.String r4 = r2.readLine()     // Catch:{ IOException -> 0x0056 }
            r3.append(r4)     // Catch:{ IOException -> 0x0056 }
            java.lang.String r5 = "\n"
            r3.append(r5)     // Catch:{ IOException -> 0x0056 }
            if (r4 == 0) goto L_0x001c
            java.lang.String r5 = "rtt"
            boolean r5 = r4.contains(r5)     // Catch:{ IOException -> 0x0056 }
            if (r5 == 0) goto L_0x001c
            java.lang.String r5 = "min/avg/max/mdev"
            boolean r4 = r4.contains(r5)     // Catch:{ IOException -> 0x0056 }
            if (r4 == 0) goto L_0x001c
        L_0x0048:
            r2.close()     // Catch:{ IOException -> 0x0056 }
            r1.close()     // Catch:{ IOException -> 0x0056 }
            java.lang.String r7 = r3.toString()     // Catch:{ IOException -> 0x0056 }
            r6.destroy()
            return r7
        L_0x0056:
            r7 = move-exception
            goto L_0x005c
        L_0x0058:
            r7 = move-exception
            goto L_0x0067
        L_0x005a:
            r7 = move-exception
            r6 = r0
        L_0x005c:
            r7.printStackTrace()     // Catch:{ all -> 0x0065 }
            if (r6 == 0) goto L_0x0064
            r6.destroy()
        L_0x0064:
            return r0
        L_0x0065:
            r7 = move-exception
            r0 = r6
        L_0x0067:
            if (r0 == 0) goto L_0x006c
            r0.destroy()
        L_0x006c:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.base.util.v.i(java.lang.String, long):java.lang.String");
    }

    public static void j(PingResult pingResult, String str) {
        k(pingResult, str);
        pingResult.setSuccess(h(str));
        pingResult.setRespondHost(f(str));
        pingResult.setRtt(g(str, "avg"));
    }

    public static void k(PingResult pingResult, String str) {
        if (!str.contains("PING") || !str.contains("data.")) {
            pingResult.setTargetHostName("");
            pingResult.setTargetHost("");
            return;
        }
        Matcher matcher = Pattern.compile("PING\\s(.*)\\s\\(([0-9]*)\\.([0-9]*)\\.([0-9]*)\\.([0-9]*)\\)").matcher(str.substring(str.indexOf("PING"), str.indexOf("data.")));
        if (matcher.find()) {
            pingResult.setTargetHostName(matcher.group(1));
            pingResult.setTargetHost(matcher.group(2) + com.alibaba.android.arouter.utils.b.f17338h + matcher.group(3) + com.alibaba.android.arouter.utils.b.f17338h + matcher.group(4) + com.alibaba.android.arouter.utils.b.f17338h + matcher.group(5));
            return;
        }
        pingResult.setTargetHostName("");
        pingResult.setTargetHost("");
    }

    public static void l(PingSetting pingSetting, c cVar) {
        if (pingSetting != null && cVar != null && pingSetting.getCount() != null && !f45511a.containsKey(cVar)) {
            int round = pingSetting.getPeriod() == null ? 1000 : Math.round(pingSetting.getPeriod().floatValue() * 1000.0f);
            b bVar = new b(pingSetting, new Timer(), new ArrayList());
            f45511a.put(cVar, bVar);
            bVar.f45515b.schedule(new a(cVar, pingSetting), 0, (long) round);
        }
    }

    public static void m(c cVar) {
        if (f45511a.containsKey(cVar)) {
            f45511a.get(cVar).f45515b.cancel();
            f45511a.remove(cVar);
        }
    }
}
