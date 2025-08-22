package org.apache.commons.net.io;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.Reader;

public final class d extends BufferedReader {

    /* renamed from: d  reason: collision with root package name */
    private static final char f95037d = '\n';

    /* renamed from: e  reason: collision with root package name */
    private static final char f95038e = '\r';

    /* renamed from: f  reason: collision with root package name */
    private static final int f95039f = 46;

    /* renamed from: a  reason: collision with root package name */
    private boolean f95040a = true;

    /* renamed from: b  reason: collision with root package name */
    private boolean f95041b = false;

    /* renamed from: c  reason: collision with root package name */
    private boolean f95042c;

    public d(Reader reader) {
        super(reader);
    }

    public void close() throws IOException {
        synchronized (this.lock) {
            if (!this.f95041b) {
                while (read() != -1) {
                }
            }
            this.f95041b = true;
            this.f95040a = false;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:45:0x005f, code lost:
        return r1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int read() throws java.io.IOException {
        /*
            r8 = this;
            java.lang.Object r0 = r8.lock
            monitor-enter(r0)
            boolean r1 = r8.f95041b     // Catch:{ all -> 0x0060 }
            r2 = -1
            if (r1 == 0) goto L_0x000a
            monitor-exit(r0)     // Catch:{ all -> 0x0060 }
            return r2
        L_0x000a:
            int r1 = super.read()     // Catch:{ all -> 0x0060 }
            r3 = 1
            if (r1 != r2) goto L_0x0015
            r8.f95041b = r3     // Catch:{ all -> 0x0060 }
            monitor-exit(r0)     // Catch:{ all -> 0x0060 }
            return r2
        L_0x0015:
            boolean r4 = r8.f95040a     // Catch:{ all -> 0x0060 }
            r5 = 10
            r6 = 13
            r7 = 0
            if (r4 == 0) goto L_0x0050
            r8.f95040a = r7     // Catch:{ all -> 0x0060 }
            r4 = 46
            if (r1 != r4) goto L_0x0050
            r1 = 2
            r8.mark(r1)     // Catch:{ all -> 0x0060 }
            int r1 = super.read()     // Catch:{ all -> 0x0060 }
            if (r1 != r2) goto L_0x0032
            r8.f95041b = r3     // Catch:{ all -> 0x0060 }
            monitor-exit(r0)     // Catch:{ all -> 0x0060 }
            return r4
        L_0x0032:
            if (r1 != r4) goto L_0x0036
            monitor-exit(r0)     // Catch:{ all -> 0x0060 }
            return r1
        L_0x0036:
            if (r1 != r6) goto L_0x004b
            int r1 = super.read()     // Catch:{ all -> 0x0060 }
            if (r1 != r2) goto L_0x0043
            r8.reset()     // Catch:{ all -> 0x0060 }
            monitor-exit(r0)     // Catch:{ all -> 0x0060 }
            return r4
        L_0x0043:
            if (r1 != r5) goto L_0x004b
            r8.f95040a = r3     // Catch:{ all -> 0x0060 }
            r8.f95041b = r3     // Catch:{ all -> 0x0060 }
            monitor-exit(r0)     // Catch:{ all -> 0x0060 }
            return r2
        L_0x004b:
            r8.reset()     // Catch:{ all -> 0x0060 }
            monitor-exit(r0)     // Catch:{ all -> 0x0060 }
            return r4
        L_0x0050:
            boolean r2 = r8.f95042c     // Catch:{ all -> 0x0060 }
            if (r2 == 0) goto L_0x005a
            r8.f95042c = r7     // Catch:{ all -> 0x0060 }
            if (r1 != r5) goto L_0x005a
            r8.f95040a = r3     // Catch:{ all -> 0x0060 }
        L_0x005a:
            if (r1 != r6) goto L_0x005e
            r8.f95042c = r3     // Catch:{ all -> 0x0060 }
        L_0x005e:
            monitor-exit(r0)     // Catch:{ all -> 0x0060 }
            return r1
        L_0x0060:
            r1 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x0060 }
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.net.io.d.read():int");
    }

    public int read(char[] cArr) throws IOException {
        return read(cArr, 0, cArr.length);
    }

    public int read(char[] cArr, int i10, int i11) throws IOException {
        int i12;
        if (i11 < 1) {
            return 0;
        }
        synchronized (this.lock) {
            int read = read();
            if (read == -1) {
                return -1;
            }
            int i13 = i10;
            while (true) {
                i12 = i13 + 1;
                cArr[i13] = (char) read;
                i11--;
                if (i11 <= 0) {
                    break;
                }
                read = read();
                if (read == -1) {
                    break;
                }
                i13 = i12;
            }
            int i14 = i12 - i10;
            return i14;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x002a, code lost:
        r0 = r0.toString();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0032, code lost:
        if (r0.length() != 0) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0034, code lost:
        return null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:?, code lost:
        return r0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String readLine() throws java.io.IOException {
        /*
            r4 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.Object r1 = r4.lock
            monitor-enter(r1)
        L_0x0008:
            int r2 = r4.read()     // Catch:{ all -> 0x0036 }
            r3 = -1
            if (r2 == r3) goto L_0x0029
            r3 = 10
            if (r2 != r3) goto L_0x0024
            boolean r3 = r4.f95040a     // Catch:{ all -> 0x0036 }
            if (r3 == 0) goto L_0x0024
            int r2 = r0.length()     // Catch:{ all -> 0x0036 }
            int r2 = r2 + -1
            r3 = 0
            java.lang.String r0 = r0.substring(r3, r2)     // Catch:{ all -> 0x0036 }
            monitor-exit(r1)     // Catch:{ all -> 0x0036 }
            return r0
        L_0x0024:
            char r2 = (char) r2     // Catch:{ all -> 0x0036 }
            r0.append(r2)     // Catch:{ all -> 0x0036 }
            goto L_0x0008
        L_0x0029:
            monitor-exit(r1)     // Catch:{ all -> 0x0036 }
            java.lang.String r0 = r0.toString()
            int r1 = r0.length()
            if (r1 != 0) goto L_0x0035
            r0 = 0
        L_0x0035:
            return r0
        L_0x0036:
            r0 = move-exception
            monitor-exit(r1)     // Catch:{ all -> 0x0036 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.net.io.d.readLine():java.lang.String");
    }
}
