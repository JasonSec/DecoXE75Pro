package org.apache.commons.net.telnet;

import java.io.IOException;
import java.io.OutputStream;

final class l extends OutputStream {

    /* renamed from: a  reason: collision with root package name */
    private final e f95373a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f95374b = true;

    /* renamed from: c  reason: collision with root package name */
    private boolean f95375c = false;

    l(e eVar) {
        this.f95373a = eVar;
    }

    public void close() throws IOException {
        this.f95373a.R0();
    }

    public void flush() throws IOException {
        this.f95373a.S0();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0066, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void write(int r6) throws java.io.IOException {
        /*
            r5 = this;
            org.apache.commons.net.telnet.e r0 = r5.f95373a
            monitor-enter(r0)
            r1 = 255(0xff, float:3.57E-43)
            r6 = r6 & r1
            org.apache.commons.net.telnet.e r2 = r5.f95373a     // Catch:{ all -> 0x0067 }
            r3 = 0
            boolean r2 = r2.o0(r3)     // Catch:{ all -> 0x0067 }
            if (r2 == 0) goto L_0x0053
            boolean r2 = r5.f95375c     // Catch:{ all -> 0x0067 }
            r4 = 10
            if (r2 == 0) goto L_0x0020
            org.apache.commons.net.telnet.e r2 = r5.f95373a     // Catch:{ all -> 0x0067 }
            r2.q0(r4)     // Catch:{ all -> 0x0067 }
            if (r6 != r4) goto L_0x0020
            r5.f95375c = r3     // Catch:{ all -> 0x0067 }
            monitor-exit(r0)     // Catch:{ all -> 0x0067 }
            return
        L_0x0020:
            r2 = 13
            if (r6 == r4) goto L_0x0044
            if (r6 == r2) goto L_0x003b
            if (r6 == r1) goto L_0x0030
            org.apache.commons.net.telnet.e r1 = r5.f95373a     // Catch:{ all -> 0x0067 }
            r1.q0(r6)     // Catch:{ all -> 0x0067 }
        L_0x002d:
            r5.f95375c = r3     // Catch:{ all -> 0x0067 }
            goto L_0x0065
        L_0x0030:
            org.apache.commons.net.telnet.e r6 = r5.f95373a     // Catch:{ all -> 0x0067 }
            r6.q0(r1)     // Catch:{ all -> 0x0067 }
            org.apache.commons.net.telnet.e r6 = r5.f95373a     // Catch:{ all -> 0x0067 }
            r6.q0(r1)     // Catch:{ all -> 0x0067 }
            goto L_0x002d
        L_0x003b:
            org.apache.commons.net.telnet.e r6 = r5.f95373a     // Catch:{ all -> 0x0067 }
            r6.q0(r2)     // Catch:{ all -> 0x0067 }
            r6 = 1
            r5.f95375c = r6     // Catch:{ all -> 0x0067 }
            goto L_0x0065
        L_0x0044:
            boolean r1 = r5.f95375c     // Catch:{ all -> 0x0067 }
            if (r1 != 0) goto L_0x004d
            org.apache.commons.net.telnet.e r1 = r5.f95373a     // Catch:{ all -> 0x0067 }
            r1.q0(r2)     // Catch:{ all -> 0x0067 }
        L_0x004d:
            org.apache.commons.net.telnet.e r1 = r5.f95373a     // Catch:{ all -> 0x0067 }
            r1.q0(r6)     // Catch:{ all -> 0x0067 }
            goto L_0x002d
        L_0x0053:
            if (r6 != r1) goto L_0x0060
            org.apache.commons.net.telnet.e r2 = r5.f95373a     // Catch:{ all -> 0x0067 }
            r2.q0(r6)     // Catch:{ all -> 0x0067 }
            org.apache.commons.net.telnet.e r6 = r5.f95373a     // Catch:{ all -> 0x0067 }
            r6.q0(r1)     // Catch:{ all -> 0x0067 }
            goto L_0x0065
        L_0x0060:
            org.apache.commons.net.telnet.e r1 = r5.f95373a     // Catch:{ all -> 0x0067 }
            r1.q0(r6)     // Catch:{ all -> 0x0067 }
        L_0x0065:
            monitor-exit(r0)     // Catch:{ all -> 0x0067 }
            return
        L_0x0067:
            r6 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x0067 }
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.net.telnet.l.write(int):void");
    }

    public void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    public void write(byte[] bArr, int i10, int i11) throws IOException {
        synchronized (this.f95373a) {
            while (true) {
                int i12 = i11 - 1;
                if (i11 > 0) {
                    int i13 = i10 + 1;
                    write((int) bArr[i10]);
                    i10 = i13;
                    i11 = i12;
                }
            }
        }
    }
}
