package org.apache.commons.net.ntp;

import java.net.DatagramPacket;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.List;

public class e {

    /* renamed from: a  reason: collision with root package name */
    private final d f95182a;

    /* renamed from: b  reason: collision with root package name */
    private List<String> f95183b;

    /* renamed from: c  reason: collision with root package name */
    private Long f95184c;

    /* renamed from: d  reason: collision with root package name */
    private Long f95185d;

    /* renamed from: e  reason: collision with root package name */
    private final long f95186e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f95187f;

    public e(d dVar, long j10) {
        this(dVar, j10, (List<String>) null, true);
    }

    public e(d dVar, long j10, List<String> list) {
        this(dVar, j10, list, true);
    }

    public e(d dVar, long j10, List<String> list, boolean z10) {
        if (dVar != null) {
            this.f95186e = j10;
            this.f95182a = dVar;
            this.f95183b = list;
            if (z10) {
                b();
                return;
            }
            return;
        }
        throw new IllegalArgumentException("message cannot be null");
    }

    public e(d dVar, long j10, boolean z10) {
        this(dVar, j10, (List<String>) null, z10);
    }

    public void a(String str) {
        if (this.f95183b == null) {
            this.f95183b = new ArrayList();
        }
        this.f95183b.add(str);
    }

    /* JADX WARNING: Removed duplicated region for block: B:33:0x00ad  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void b() {
        /*
            r20 = this;
            r0 = r20
            boolean r1 = r0.f95187f
            if (r1 == 0) goto L_0x0007
            return
        L_0x0007:
            r1 = 1
            r0.f95187f = r1
            java.util.List<java.lang.String> r1 = r0.f95183b
            if (r1 != 0) goto L_0x0015
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r0.f95183b = r1
        L_0x0015:
            org.apache.commons.net.ntp.d r1 = r0.f95182a
            org.apache.commons.net.ntp.TimeStamp r1 = r1.o()
            long r2 = r1.getTime()
            org.apache.commons.net.ntp.d r4 = r0.f95182a
            org.apache.commons.net.ntp.TimeStamp r4 = r4.j()
            long r5 = r4.getTime()
            org.apache.commons.net.ntp.d r7 = r0.f95182a
            org.apache.commons.net.ntp.TimeStamp r7 = r7.z()
            long r8 = r7.getTime()
            long r10 = r1.ntpValue()
            r12 = 0
            int r1 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r1 != 0) goto L_0x005c
            long r1 = r7.ntpValue()
            int r1 = (r1 > r12 ? 1 : (r1 == r12 ? 0 : -1))
            if (r1 == 0) goto L_0x0053
            long r1 = r0.f95186e
            long r8 = r8 - r1
            java.lang.Long r1 = java.lang.Long.valueOf(r8)
            r0.f95185d = r1
            java.util.List<java.lang.String> r1 = r0.f95183b
            java.lang.String r2 = "Error: zero orig time -- cannot compute delay"
            goto L_0x0057
        L_0x0053:
            java.util.List<java.lang.String> r1 = r0.f95183b
            java.lang.String r2 = "Error: zero orig time -- cannot compute delay/offset"
        L_0x0057:
            r1.add(r2)
            goto L_0x00f5
        L_0x005c:
            long r10 = r4.ntpValue()
            int r1 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            java.lang.String r10 = "Error: OrigTime > DestRcvTime"
            if (r1 == 0) goto L_0x00bb
            long r14 = r7.ntpValue()
            int r1 = (r14 > r12 ? 1 : (r14 == r12 ? 0 : -1))
            if (r1 != 0) goto L_0x006f
            goto L_0x00bb
        L_0x006f:
            long r14 = r0.f95186e
            long r14 = r14 - r2
            int r1 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
            if (r1 >= 0) goto L_0x007e
            java.util.List<java.lang.String> r1 = r0.f95183b
            java.lang.String r4 = "Error: xmitTime < rcvTime"
        L_0x007a:
            r1.add(r4)
            goto L_0x00a0
        L_0x007e:
            long r16 = r8 - r5
            int r1 = (r16 > r14 ? 1 : (r16 == r14 ? 0 : -1))
            if (r1 > 0) goto L_0x0087
            long r12 = r14 - r16
            goto L_0x00a1
        L_0x0087:
            long r16 = r16 - r14
            r18 = 1
            int r1 = (r16 > r18 ? 1 : (r16 == r18 ? 0 : -1))
            if (r1 != 0) goto L_0x009b
            int r1 = (r14 > r12 ? 1 : (r14 == r12 ? 0 : -1))
            if (r1 == 0) goto L_0x00a0
            java.util.List<java.lang.String> r1 = r0.f95183b
            java.lang.String r4 = "Info: processing time > total network time by 1 ms -> assume zero delay"
            r1.add(r4)
            goto L_0x00a1
        L_0x009b:
            java.util.List<java.lang.String> r1 = r0.f95183b
            java.lang.String r4 = "Warning: processing time > total network time"
            goto L_0x007a
        L_0x00a0:
            r12 = r14
        L_0x00a1:
            java.lang.Long r1 = java.lang.Long.valueOf(r12)
            r0.f95184c = r1
            long r11 = r0.f95186e
            int r1 = (r2 > r11 ? 1 : (r2 == r11 ? 0 : -1))
            if (r1 <= 0) goto L_0x00b2
            java.util.List<java.lang.String> r1 = r0.f95183b
            r1.add(r10)
        L_0x00b2:
            long r5 = r5 - r2
            long r1 = r0.f95186e
            long r8 = r8 - r1
            long r5 = r5 + r8
            r1 = 2
            long r5 = r5 / r1
            goto L_0x00de
        L_0x00bb:
            java.util.List<java.lang.String> r1 = r0.f95183b
            java.lang.String r11 = "Warning: zero rcvNtpTime or xmitNtpTime"
            r1.add(r11)
            long r14 = r0.f95186e
            int r1 = (r2 > r14 ? 1 : (r2 == r14 ? 0 : -1))
            if (r1 <= 0) goto L_0x00ce
            java.util.List<java.lang.String> r1 = r0.f95183b
            r1.add(r10)
            goto L_0x00d5
        L_0x00ce:
            long r14 = r14 - r2
            java.lang.Long r1 = java.lang.Long.valueOf(r14)
            r0.f95184c = r1
        L_0x00d5:
            long r10 = r4.ntpValue()
            int r1 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r1 == 0) goto L_0x00e5
            long r5 = r5 - r2
        L_0x00de:
            java.lang.Long r1 = java.lang.Long.valueOf(r5)
        L_0x00e2:
            r0.f95185d = r1
            goto L_0x00f5
        L_0x00e5:
            long r1 = r7.ntpValue()
            int r1 = (r1 > r12 ? 1 : (r1 == r12 ? 0 : -1))
            if (r1 == 0) goto L_0x00f5
            long r1 = r0.f95186e
            long r8 = r8 - r1
            java.lang.Long r1 = java.lang.Long.valueOf(r8)
            goto L_0x00e2
        L_0x00f5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.net.ntp.e.b():void");
    }

    public InetAddress c() {
        DatagramPacket h10 = this.f95182a.h();
        if (h10 == null) {
            return null;
        }
        return h10.getAddress();
    }

    public List<String> d() {
        return this.f95183b;
    }

    public Long e() {
        return this.f95184c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        e eVar = (e) obj;
        return this.f95186e == eVar.f95186e && this.f95182a.equals(eVar.f95182a);
    }

    public d f() {
        return this.f95182a;
    }

    public Long g() {
        return this.f95185d;
    }

    public long h() {
        return this.f95186e;
    }

    public int hashCode() {
        return (((int) this.f95186e) * 31) + this.f95182a.hashCode();
    }
}
