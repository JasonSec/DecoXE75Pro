package com.tplink.tmp.business.v2.transaction;

import com.tplink.tmp.business.v2.AppBusinessV2LayerException;
import com.tplink.tmp.business.v2.EnumAppV2PacketType;
import com.tplink.tmp.business.v2.u;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.zip.CRC32;

public final class a {

    /* renamed from: k  reason: collision with root package name */
    private static final short f57837k = 8156;

    /* renamed from: a  reason: collision with root package name */
    private final byte f57838a;

    /* renamed from: b  reason: collision with root package name */
    private final short f57839b;

    /* renamed from: c  reason: collision with root package name */
    private final short f57840c;

    /* renamed from: d  reason: collision with root package name */
    private final LinkedBlockingQueue<ze.b> f57841d;

    /* renamed from: e  reason: collision with root package name */
    private LinkedBlockingQueue<ze.b> f57842e = null;

    /* renamed from: f  reason: collision with root package name */
    private final List<c<ze.b, ze.b>> f57843f = new ArrayList();

    /* renamed from: g  reason: collision with root package name */
    private final List<ze.b> f57844g = new ArrayList();

    /* renamed from: h  reason: collision with root package name */
    private boolean f57845h = false;

    /* renamed from: i  reason: collision with root package name */
    private b f57846i = null;

    /* renamed from: j  reason: collision with root package name */
    private boolean f57847j = false;

    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private byte[] f57848a;

        /* renamed from: b  reason: collision with root package name */
        private Throwable f57849b;

        private b(int i10) {
            this.f57849b = new AppBusinessV2LayerException(i10);
        }

        public b(Throwable th2) {
            this.f57849b = th2;
        }

        private b(byte[] bArr) {
            this.f57848a = bArr;
        }

        public byte[] a() {
            return this.f57848a;
        }

        public Throwable b() {
            return this.f57849b;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("AppTransactionHandleResult{dataReceived=");
            sb2.append(this.f57848a != null);
            sb2.append(", throwable=");
            sb2.append(this.f57849b);
            sb2.append('}');
            return sb2.toString();
        }
    }

    private static class c<F, S> {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public final F f57850a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public S f57851b;

        c(F f10, S s10) {
            this.f57850a = f10;
            this.f57851b = s10;
        }
    }

    public a(byte b10, short s10, short s11, byte[] bArr) {
        this.f57838a = b10;
        this.f57840c = s10;
        this.f57839b = s11;
        this.f57841d = new LinkedBlockingQueue<>();
        a(bArr);
    }

    private void a(byte[] bArr) {
        boolean z10;
        if (bArr == null || bArr.length <= 0) {
            z10 = this.f57841d.offer(n(0, 0, 0, (byte[]) null));
        } else {
            CRC32 crc32 = new CRC32();
            crc32.update(bArr);
            int value = (int) crc32.getValue();
            z10 = true;
            int length = (bArr.length / 8156) + 1;
            int i10 = 0;
            while (i10 < length) {
                int i11 = i10 * 8156;
                byte[] bArr2 = i10 == length + -1 ? new byte[(bArr.length - i11)] : new byte[8156];
                System.arraycopy(bArr, i11, bArr2, 0, bArr2.length);
                boolean offer = this.f57841d.offer(n(value, bArr.length, i11, bArr2));
                if (z10) {
                    z10 = offer;
                }
                i10++;
            }
        }
        if (!z10) {
            throw new AppBusinessV2LayerException(-3201);
        }
    }

    private void c() {
        b d10;
        Iterator<c<ze.b, ze.b>> it2 = this.f57843f.iterator();
        byte[] bArr = null;
        int i10 = 0;
        int i11 = 0;
        while (true) {
            if (!it2.hasNext()) {
                d10 = d(bArr, i10);
                break;
            }
            c next = it2.next();
            ze.b bVar = (ze.b) next.f57850a;
            ze.b bVar2 = (ze.b) next.f57851b;
            if (!(bVar2 == null || bVar == null)) {
                u uVar = (u) bVar2.a();
                if (EnumAppV2PacketType.TYPE_DATA_PULL_ACK == uVar.j()) {
                    if (bArr == null) {
                        bArr = new byte[uVar.k()];
                        i10 = uVar.f();
                    }
                    byte[] b10 = bVar2.b();
                    int length = (b10 == null ? 0 : b10.length) + i11;
                    u uVar2 = (u) bVar.a();
                    if (length > bArr.length || (EnumAppV2PacketType.TYPE_DATA_PULL == uVar2.j() && uVar2.l() != uVar.l())) {
                        d10 = new b((int) AppBusinessV2LayerException.ERR_INVALID_TOTAL_PAYLOAD_LENGTH);
                    } else {
                        if (b10 != null) {
                            System.arraycopy(b10, 0, bArr, i11, b10.length);
                        }
                        i11 = length;
                    }
                } else {
                    continue;
                }
            }
        }
        d10 = new b((int) AppBusinessV2LayerException.ERR_INVALID_TOTAL_PAYLOAD_LENGTH);
        this.f57846i = d10;
        this.f57845h = true;
    }

    private b d(byte[] bArr, int i10) {
        if (bArr == null) {
            return new b(new byte[0]);
        }
        CRC32 crc32 = new CRC32();
        crc32.update(bArr);
        return i10 != ((int) crc32.getValue()) ? new b((int) AppBusinessV2LayerException.ERR_TRANSACTION_ALL_PAYLOAD_CHECKSUM) : new b(bArr);
    }

    private boolean e(ze.b bVar) {
        int i10 = 0;
        this.f57847j = false;
        u uVar = (u) bVar.a();
        int k10 = uVar.k() / 8156;
        if (k10 == 0) {
            byte[] b10 = bVar.b();
            if (b10 != null) {
                i10 = b10.length;
            }
            this.f57846i = i10 != uVar.k() ? new b((int) AppBusinessV2LayerException.ERR_INVALID_TOTAL_PAYLOAD_LENGTH) : d(b10, uVar.f());
            this.f57845h = true;
            return true;
        }
        int i11 = 0;
        while (i11 < k10) {
            i11++;
            if (!this.f57842e.offer(m(i11 * 8156))) {
                throw new AppBusinessV2LayerException(AppBusinessV2LayerException.ERR_TRANSACTION_DATA_PULL_ENQUEUE);
            }
        }
        return false;
    }

    private boolean i(EnumAppV2PacketType enumAppV2PacketType) {
        for (c next : this.f57843f) {
            if (enumAppV2PacketType == ((u) ((ze.b) next.f57850a).a()).j() && next.f57851b == null) {
                return false;
            }
        }
        return true;
    }

    private boolean k(ze.b bVar) {
        u uVar = (u) bVar.a();
        EnumAppV2PacketType j10 = uVar.j();
        int k10 = uVar.k();
        byte[] b10 = bVar.b();
        if (EnumAppV2PacketType.TYPE_DATA_PULL_ACK == j10 && this.f57844g.size() == 1) {
            if (k10 != 0) {
                return b10 != null && b10.length == k10;
            }
            return true;
        }
    }

    private ze.b m(int i10) {
        u uVar = new u(this.f57840c, (byte) 4, (byte) 0, this.f57839b, 0, 0, i10);
        uVar.e(this.f57838a);
        return new ze.b(uVar, (byte[]) null);
    }

    private ze.b n(int i10, int i11, int i12, byte[] bArr) {
        u uVar = new u(this.f57840c, (byte) 2, (byte) 0, this.f57839b, i10, i11, i12);
        uVar.e(this.f57838a);
        return new ze.b(uVar, bArr);
    }

    public b b() {
        return this.f57846i;
    }

    public void f(Throwable th2) {
        synchronized (this) {
            this.f57846i = new b(th2);
            this.f57845h = true;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:43:0x0093, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void g(ze.b r4, ze.b r5) {
        /*
            r3 = this;
            monitor-enter(r3)
            java.util.List<com.tplink.tmp.business.v2.transaction.a$c<ze.b, ze.b>> r0 = r3.f57843f     // Catch:{ all -> 0x0094 }
            java.util.Iterator r0 = r0.iterator()     // Catch:{ all -> 0x0094 }
        L_0x0007:
            boolean r1 = r0.hasNext()     // Catch:{ all -> 0x0094 }
            if (r1 == 0) goto L_0x001c
            java.lang.Object r1 = r0.next()     // Catch:{ all -> 0x0094 }
            com.tplink.tmp.business.v2.transaction.a$c r1 = (com.tplink.tmp.business.v2.transaction.a.c) r1     // Catch:{ all -> 0x0094 }
            java.lang.Object r2 = r1.f57850a     // Catch:{ all -> 0x0094 }
            if (r4 != r2) goto L_0x0007
            java.lang.Object unused = r1.f57851b = r5     // Catch:{ all -> 0x0094 }
        L_0x001c:
            ze.a r4 = r5.a()     // Catch:{ all -> 0x0094 }
            com.tplink.tmp.business.v2.u r4 = (com.tplink.tmp.business.v2.u) r4     // Catch:{ all -> 0x0094 }
            boolean r0 = r3.k(r5)     // Catch:{ all -> 0x0094 }
            if (r0 == 0) goto L_0x002c
        L_0x0028:
            r3.c()     // Catch:{ all -> 0x0094 }
            goto L_0x0092
        L_0x002c:
            com.tplink.tmp.business.v2.EnumAppV2PacketType r0 = com.tplink.tmp.business.v2.EnumAppV2PacketType.TYPE_DATA_PULL_ACK     // Catch:{ all -> 0x0094 }
            com.tplink.tmp.business.v2.EnumAppV2PacketType r4 = r4.j()     // Catch:{ all -> 0x0094 }
            if (r0 != r4) goto L_0x0060
            java.util.concurrent.LinkedBlockingQueue<ze.b> r4 = r3.f57842e     // Catch:{ all -> 0x0094 }
            if (r4 != 0) goto L_0x0043
            java.util.concurrent.LinkedBlockingQueue r4 = new java.util.concurrent.LinkedBlockingQueue     // Catch:{ all -> 0x0094 }
            r4.<init>()     // Catch:{ all -> 0x0094 }
            r3.f57842e = r4     // Catch:{ all -> 0x0094 }
            r3.e(r5)     // Catch:{ all -> 0x0094 }
            goto L_0x0092
        L_0x0043:
            boolean r4 = r3.f57847j     // Catch:{ all -> 0x0094 }
            if (r4 == 0) goto L_0x004f
            boolean r4 = r3.e(r5)     // Catch:{ all -> 0x0094 }
            if (r4 == 0) goto L_0x004f
            monitor-exit(r3)     // Catch:{ all -> 0x0094 }
            return
        L_0x004f:
            boolean r4 = r3.h()     // Catch:{ all -> 0x0094 }
            if (r4 == 0) goto L_0x0057
            monitor-exit(r3)     // Catch:{ all -> 0x0094 }
            return
        L_0x0057:
            com.tplink.tmp.business.v2.EnumAppV2PacketType r4 = com.tplink.tmp.business.v2.EnumAppV2PacketType.TYPE_DATA_PULL     // Catch:{ all -> 0x0094 }
            boolean r4 = r3.i(r4)     // Catch:{ all -> 0x0094 }
            if (r4 == 0) goto L_0x0092
            goto L_0x0028
        L_0x0060:
            boolean r4 = r3.h()     // Catch:{ all -> 0x0094 }
            if (r4 == 0) goto L_0x0068
            monitor-exit(r3)     // Catch:{ all -> 0x0094 }
            return
        L_0x0068:
            com.tplink.tmp.business.v2.EnumAppV2PacketType r4 = com.tplink.tmp.business.v2.EnumAppV2PacketType.TYPE_DATA_PUSH     // Catch:{ all -> 0x0094 }
            boolean r4 = r3.i(r4)     // Catch:{ all -> 0x0094 }
            if (r4 == 0) goto L_0x0092
            java.util.concurrent.LinkedBlockingQueue<ze.b> r4 = r3.f57842e     // Catch:{ all -> 0x0094 }
            if (r4 != 0) goto L_0x0092
            java.util.concurrent.LinkedBlockingQueue r4 = new java.util.concurrent.LinkedBlockingQueue     // Catch:{ all -> 0x0094 }
            r4.<init>()     // Catch:{ all -> 0x0094 }
            r3.f57842e = r4     // Catch:{ all -> 0x0094 }
            r5 = 0
            ze.b r5 = r3.m(r5)     // Catch:{ all -> 0x0094 }
            boolean r4 = r4.offer(r5)     // Catch:{ all -> 0x0094 }
            if (r4 == 0) goto L_0x008a
            r4 = 1
            r3.f57847j = r4     // Catch:{ all -> 0x0094 }
            goto L_0x0092
        L_0x008a:
            com.tplink.tmp.business.v2.AppBusinessV2LayerException r4 = new com.tplink.tmp.business.v2.AppBusinessV2LayerException     // Catch:{ all -> 0x0094 }
            r5 = -3202(0xfffffffffffff37e, float:NaN)
            r4.<init>(r5)     // Catch:{ all -> 0x0094 }
            throw r4     // Catch:{ all -> 0x0094 }
        L_0x0092:
            monitor-exit(r3)     // Catch:{ all -> 0x0094 }
            return
        L_0x0094:
            r4 = move-exception
            monitor-exit(r3)     // Catch:{ all -> 0x0094 }
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tmp.business.v2.transaction.a.g(ze.b, ze.b):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0008, code lost:
        r0 = r1.f57842e;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean h() {
        /*
            r1 = this;
            java.util.concurrent.LinkedBlockingQueue<ze.b> r0 = r1.f57841d
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L_0x0015
            java.util.concurrent.LinkedBlockingQueue<ze.b> r0 = r1.f57842e
            if (r0 == 0) goto L_0x0013
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L_0x0013
            goto L_0x0015
        L_0x0013:
            r0 = 0
            goto L_0x0016
        L_0x0015:
            r0 = 1
        L_0x0016:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tmp.business.v2.transaction.a.h():boolean");
    }

    public boolean j() {
        return this.f57845h;
    }

    public ze.b l() {
        ze.b bVar;
        ze.b poll;
        c cVar;
        List<c<ze.b, ze.b>> list;
        synchronized (this) {
            bVar = null;
            if (!this.f57841d.isEmpty()) {
                poll = this.f57841d.poll();
                if (poll != null) {
                    this.f57844g.add(poll);
                    cVar = new c(poll, null);
                    list = this.f57843f;
                }
                bVar = poll;
            } else {
                LinkedBlockingQueue<ze.b> linkedBlockingQueue = this.f57842e;
                if (linkedBlockingQueue != null && !linkedBlockingQueue.isEmpty()) {
                    poll = this.f57842e.poll();
                    if (poll != null) {
                        cVar = new c(poll, null);
                        list = this.f57843f;
                    }
                    bVar = poll;
                }
            }
            list.add(cVar);
            bVar = poll;
        }
        return bVar;
    }

    public String toString() {
        return "AppTransaction{transactionId=" + this.f57839b + ", opCode=" + Integer.toHexString(this.f57840c) + ", isComplete=" + this.f57845h + ", handleResult=" + this.f57846i + '}';
    }
}
