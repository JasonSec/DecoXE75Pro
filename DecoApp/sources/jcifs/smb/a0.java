package jcifs.smb;

import jcifs.CIFSException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

final class a0 {

    /* renamed from: a  reason: collision with root package name */
    private static final Logger f91737a = LoggerFactory.getLogger((Class<?>) a0.class);

    private a0() {
    }

    /* JADX WARNING: Removed duplicated region for block: B:23:0x0077  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x008e  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x00a2 A[Catch:{ all -> 0x010e, all -> 0x0118 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    static void a(jcifs.smb.c0 r27, jcifs.smb.c0 r28, byte[][] r29, int r30, jcifs.smb.f1 r31, jcifs.smb.y0 r32, jcifs.smb.y0 r33) throws jcifs.CIFSException {
        /*
            tl.b0 r0 = r28.D2()
            java.lang.String r1 = r0.p()
            int r0 = r1.length()
            r2 = 1
            if (r0 <= r2) goto L_0x008f
            r28.Y1()     // Catch:{ SmbUnsupportedOperationException -> 0x0066, SmbException -> 0x0048 }
            r0 = 16
            r9 = r33
            boolean r0 = r9.w(r0)     // Catch:{ SmbUnsupportedOperationException -> 0x0046, SmbException -> 0x0044 }
            if (r0 == 0) goto L_0x0032
            int r11 = r27.d()     // Catch:{ SmbUnsupportedOperationException -> 0x0046, SmbException -> 0x0044 }
            long r12 = r27.v()     // Catch:{ SmbUnsupportedOperationException -> 0x0046, SmbException -> 0x0044 }
            long r14 = r27.S()     // Catch:{ SmbUnsupportedOperationException -> 0x0046, SmbException -> 0x0044 }
            long r16 = r27.Q()     // Catch:{ SmbUnsupportedOperationException -> 0x0046, SmbException -> 0x0044 }
            r10 = r28
            r10.K2(r11, r12, r14, r16)     // Catch:{ SmbUnsupportedOperationException -> 0x0046, SmbException -> 0x0044 }
            goto L_0x0091
        L_0x0032:
            int r19 = r27.d()     // Catch:{ SmbUnsupportedOperationException -> 0x0046, SmbException -> 0x0044 }
            r20 = 0
            long r22 = r27.S()     // Catch:{ SmbUnsupportedOperationException -> 0x0046, SmbException -> 0x0044 }
            r24 = 0
            r18 = r28
            r18.K2(r19, r20, r22, r24)     // Catch:{ SmbUnsupportedOperationException -> 0x0046, SmbException -> 0x0044 }
            goto L_0x0091
        L_0x0044:
            r0 = move-exception
            goto L_0x004b
        L_0x0046:
            r0 = move-exception
            goto L_0x0069
        L_0x0048:
            r0 = move-exception
            r9 = r33
        L_0x004b:
            org.slf4j.Logger r1 = f91737a
            java.lang.String r2 = "copyTo0"
            r1.trace((java.lang.String) r2, (java.lang.Throwable) r0)
            int r1 = r0.getNtStatus()
            r2 = -1073741790(0xffffffffc0000022, float:-2.000008)
            if (r1 == r2) goto L_0x0091
            int r1 = r0.getNtStatus()
            r2 = -1073741771(0xffffffffc0000035, float:-2.0000126)
            if (r1 != r2) goto L_0x0065
            goto L_0x0091
        L_0x0065:
            throw r0
        L_0x0066:
            r0 = move-exception
            r9 = r33
        L_0x0069:
            tl.d r2 = r27.getContext()
            tl.g r2 = r2.b()
            boolean r2 = r2.U()
            if (r2 == 0) goto L_0x008e
            org.slf4j.Logger r2 = f91737a
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "Failed to set file attributes on "
            r3.append(r4)
            r3.append(r1)
            java.lang.String r1 = r3.toString()
            r2.warn((java.lang.String) r1, (java.lang.Throwable) r0)
            goto L_0x0091
        L_0x008e:
            throw r0
        L_0x008f:
            r9 = r33
        L_0x0091:
            java.lang.String r0 = "*"
            r1 = 22
            r2 = 0
            r10 = r27
            tl.e r1 = jcifs.smb.b0.b(r10, r0, r1, r2, r2)     // Catch:{ MalformedURLException -> 0x0129 }
        L_0x009c:
            boolean r0 = r1.hasNext()     // Catch:{ all -> 0x0118 }
            if (r0 == 0) goto L_0x0114
            java.lang.Object r0 = r1.next()     // Catch:{ all -> 0x0118 }
            r11 = r0
            tl.a0 r11 = (tl.a0) r11     // Catch:{ all -> 0x0118 }
            jcifs.smb.c0 r26 = new jcifs.smb.c0     // Catch:{ all -> 0x0103 }
            tl.b0 r0 = r11.D2()     // Catch:{ all -> 0x0103 }
            java.lang.String r14 = r0.getName()     // Catch:{ all -> 0x0103 }
            r15 = 1
            tl.b0 r0 = r11.D2()     // Catch:{ all -> 0x0103 }
            int r16 = r0.getType()     // Catch:{ all -> 0x0103 }
            int r17 = r11.d()     // Catch:{ all -> 0x0103 }
            long r18 = r11.v()     // Catch:{ all -> 0x0103 }
            long r20 = r11.S()     // Catch:{ all -> 0x0103 }
            long r22 = r11.Q()     // Catch:{ all -> 0x0103 }
            long r24 = r11.length()     // Catch:{ all -> 0x0103 }
            r12 = r26
            r13 = r28
            r12.<init>(r13, r14, r15, r16, r17, r18, r20, r22, r24)     // Catch:{ all -> 0x0103 }
            boolean r0 = r11 instanceof jcifs.smb.c0     // Catch:{ all -> 0x00f4 }
            if (r0 == 0) goto L_0x00ed
            r2 = r11
            jcifs.smb.c0 r2 = (jcifs.smb.c0) r2     // Catch:{ all -> 0x00f4 }
            r3 = r26
            r4 = r29
            r5 = r30
            r6 = r31
            r7 = r32
            r8 = r33
            r2.e(r3, r4, r5, r6, r7, r8)     // Catch:{ all -> 0x00f4 }
        L_0x00ed:
            r26.close()     // Catch:{ all -> 0x0103 }
            r11.close()     // Catch:{ all -> 0x0118 }
            goto L_0x009c
        L_0x00f4:
            r0 = move-exception
            r2 = r0
            throw r2     // Catch:{ all -> 0x00f7 }
        L_0x00f7:
            r0 = move-exception
            r3 = r0
            r26.close()     // Catch:{ all -> 0x00fd }
            goto L_0x0102
        L_0x00fd:
            r0 = move-exception
            r4 = r0
            r2.addSuppressed(r4)     // Catch:{ all -> 0x0103 }
        L_0x0102:
            throw r3     // Catch:{ all -> 0x0103 }
        L_0x0103:
            r0 = move-exception
            r2 = r0
            throw r2     // Catch:{ all -> 0x0106 }
        L_0x0106:
            r0 = move-exception
            r3 = r0
            if (r11 == 0) goto L_0x0113
            r11.close()     // Catch:{ all -> 0x010e }
            goto L_0x0113
        L_0x010e:
            r0 = move-exception
            r4 = r0
            r2.addSuppressed(r4)     // Catch:{ all -> 0x0118 }
        L_0x0113:
            throw r3     // Catch:{ all -> 0x0118 }
        L_0x0114:
            r1.close()     // Catch:{ MalformedURLException -> 0x0129 }
            return
        L_0x0118:
            r0 = move-exception
            r2 = r0
            throw r2     // Catch:{ all -> 0x011b }
        L_0x011b:
            r0 = move-exception
            r3 = r0
            if (r1 == 0) goto L_0x0128
            r1.close()     // Catch:{ all -> 0x0123 }
            goto L_0x0128
        L_0x0123:
            r0 = move-exception
            r1 = r0
            r2.addSuppressed(r1)     // Catch:{ MalformedURLException -> 0x0129 }
        L_0x0128:
            throw r3     // Catch:{ MalformedURLException -> 0x0129 }
        L_0x0129:
            r0 = move-exception
            goto L_0x012e
        L_0x012b:
            r0 = move-exception
            r10 = r27
        L_0x012e:
            jcifs.smb.SmbException r1 = new jcifs.smb.SmbException
            java.net.URL r2 = r27.getURL()
            java.lang.String r2 = r2.toString()
            r1.<init>((java.lang.String) r2, (java.lang.Throwable) r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.a0.a(jcifs.smb.c0, jcifs.smb.c0, byte[][], int, jcifs.smb.f1, jcifs.smb.y0, jcifs.smb.y0):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:139:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:140:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:?, code lost:
        r6 = f91737a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x009f, code lost:
        if (r6.isDebugEnabled() == false) goto L_0x00b4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x00a1, code lost:
        r11 = 0;
        r6.debug(java.lang.String.format("Copied a total of %d bytes", new java.lang.Object[]{java.lang.Long.valueOf(r10)}));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x00b4, code lost:
        r11 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x00b9, code lost:
        if (r32.t() == false) goto L_0x00e4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x00bb, code lost:
        r6 = new jcifs.internal.smb2.info.e(r32.b(), r3.g());
        r6.o1(new vl.b(r20, r24, r8, 0, r0));
        r5.V2(r6, new jcifs.smb.RequestParam[r11]);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x00ea, code lost:
        if (r5.w(16) == false) goto L_0x010e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x00ec, code lost:
        r5.h(new jcifs.internal.smb1.trans2.j(r32.b(), r3.e(), r0, r20, r8, r24), new jcifs.internal.smb1.trans2.k(r32.b()), new jcifs.smb.RequestParam[r11]);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x010e, code lost:
        r5.h(new jcifs.internal.smb1.com.z(r32.b(), r27.R(), r0, r8), new jcifs.internal.smb1.com.a0(r32.b()), new jcifs.smb.RequestParam[r11]);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:?, code lost:
        r8.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x0132, code lost:
        if (r3 == null) goto L_0x0137;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:?, code lost:
        r3.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:?, code lost:
        r2.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x013a, code lost:
        if (r1 == null) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:?, code lost:
        r1.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x014a, code lost:
        if (r12 != 1) goto L_0x014f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:0x014c, code lost:
        r12 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:0x014f, code lost:
        r12 = 1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    static void b(jcifs.smb.c0 r26, jcifs.smb.c0 r27, byte[][] r28, int r29, jcifs.smb.f1 r30, jcifs.smb.y0 r31, jcifs.smb.y0 r32) throws jcifs.smb.SmbException {
        /*
            r7 = r26
            r15 = r27
            r14 = r30
            r0 = r31
            r13 = r32
            boolean r1 = r31.t()
            r12 = 0
            if (r1 == 0) goto L_0x002f
            boolean r1 = r32.t()
            if (r1 == 0) goto L_0x002f
            boolean r1 = r31.p0(r32)
            if (r1 == 0) goto L_0x002f
            d(r7, r15, r0, r13, r12)     // Catch:{ CIFSException -> 0x0021 }
            return
        L_0x0021:
            r0 = move-exception
            r1 = r0
            org.slf4j.Logger r0 = f91737a
            java.lang.String r2 = "Server side copy failed"
            r0.warn((java.lang.String) r2, (java.lang.Throwable) r1)
            jcifs.smb.SmbException r0 = jcifs.smb.SmbException.wrap(r1)
            throw r0
        L_0x002f:
            r2 = 0
            r3 = 1
            r4 = 1
            r5 = 128(0x80, float:1.794E-43)
            r6 = 0
            r1 = r26
            jcifs.smb.e0 r1 = r1.X1(r2, r3, r4, r5, r6)     // Catch:{ IOException -> 0x0197 }
            jcifs.smb.f0 r2 = new jcifs.smb.f0     // Catch:{ all -> 0x0186 }
            r2.<init>(r7, r0, r1)     // Catch:{ all -> 0x0186 }
            int r0 = r26.d()     // Catch:{ all -> 0x0177 }
            jcifs.smb.e0 r3 = c(r15, r0, r12)     // Catch:{ all -> 0x0177 }
            jcifs.smb.g0 r4 = new jcifs.smb.g0     // Catch:{ all -> 0x0166 }
            r5 = 82
            r6 = 258(0x102, float:3.62E-43)
            r16 = 0
            r8 = r4
            r9 = r27
            r10 = r32
            r11 = r3
            r12 = r5
            r5 = r13
            r13 = r6
            r6 = r14
            r14 = r16
            r8.<init>(r9, r10, r11, r12, r13, r14)     // Catch:{ all -> 0x0166 }
            long r8 = r26.S()     // Catch:{ all -> 0x0157 }
            long r20 = r26.v()     // Catch:{ all -> 0x0157 }
            long r24 = r26.Q()     // Catch:{ all -> 0x0157 }
            r10 = 0
            r12 = 0
        L_0x006e:
            r13 = r28[r12]     // Catch:{ all -> 0x0157 }
            int r13 = r2.read(r13)     // Catch:{ all -> 0x0157 }
            monitor-enter(r30)     // Catch:{ all -> 0x0157 }
            r30.a()     // Catch:{ all -> 0x0154 }
        L_0x0078:
            boolean r14 = r30.b()     // Catch:{ all -> 0x0154 }
            if (r14 != 0) goto L_0x0092
            r30.wait()     // Catch:{ InterruptedException -> 0x0082 }
            goto L_0x0078
        L_0x0082:
            r0 = move-exception
            r5 = r0
            jcifs.smb.SmbException r0 = new jcifs.smb.SmbException     // Catch:{ all -> 0x0154 }
            java.net.URL r8 = r27.getURL()     // Catch:{ all -> 0x0154 }
            java.lang.String r8 = r8.toString()     // Catch:{ all -> 0x0154 }
            r0.<init>((java.lang.String) r8, (java.lang.Throwable) r5)     // Catch:{ all -> 0x0154 }
            throw r0     // Catch:{ all -> 0x0154 }
        L_0x0092:
            r30.a()     // Catch:{ all -> 0x0154 }
            r14 = 1
            if (r13 > 0) goto L_0x0141
            monitor-exit(r30)     // Catch:{ all -> 0x0154 }
            org.slf4j.Logger r6 = f91737a     // Catch:{ all -> 0x0157 }
            boolean r12 = r6.isDebugEnabled()     // Catch:{ all -> 0x0157 }
            if (r12 == 0) goto L_0x00b4
            java.lang.String r12 = "Copied a total of %d bytes"
            java.lang.Object[] r13 = new java.lang.Object[r14]     // Catch:{ all -> 0x0157 }
            java.lang.Long r10 = java.lang.Long.valueOf(r10)     // Catch:{ all -> 0x0157 }
            r11 = 0
            r13[r11] = r10     // Catch:{ all -> 0x0157 }
            java.lang.String r10 = java.lang.String.format(r12, r13)     // Catch:{ all -> 0x0157 }
            r6.debug(r10)     // Catch:{ all -> 0x0157 }
            goto L_0x00b5
        L_0x00b4:
            r11 = 0
        L_0x00b5:
            boolean r6 = r32.t()     // Catch:{ all -> 0x0157 }
            if (r6 == 0) goto L_0x00e4
            jcifs.internal.smb2.info.e r6 = new jcifs.internal.smb2.info.e     // Catch:{ all -> 0x0157 }
            tl.g r10 = r32.b()     // Catch:{ all -> 0x0157 }
            byte[] r12 = r3.g()     // Catch:{ all -> 0x0157 }
            r6.<init>(r10, r12)     // Catch:{ all -> 0x0157 }
            vl.b r10 = new vl.b     // Catch:{ all -> 0x0157 }
            r12 = 0
            r16 = r10
            r17 = r20
            r19 = r24
            r21 = r8
            r23 = r12
            r25 = r0
            r16.<init>(r17, r19, r21, r23, r25)     // Catch:{ all -> 0x0157 }
            r6.o1(r10)     // Catch:{ all -> 0x0157 }
            jcifs.smb.RequestParam[] r0 = new jcifs.smb.RequestParam[r11]     // Catch:{ all -> 0x0157 }
            r5.V2(r6, r0)     // Catch:{ all -> 0x0157 }
            goto L_0x012f
        L_0x00e4:
            r6 = 16
            boolean r6 = r5.w(r6)     // Catch:{ all -> 0x0157 }
            if (r6 == 0) goto L_0x010e
            jcifs.internal.smb1.trans2.j r6 = new jcifs.internal.smb1.trans2.j     // Catch:{ all -> 0x0157 }
            tl.g r17 = r32.b()     // Catch:{ all -> 0x0157 }
            int r18 = r3.e()     // Catch:{ all -> 0x0157 }
            r16 = r6
            r19 = r0
            r22 = r8
            r16.<init>(r17, r18, r19, r20, r22, r24)     // Catch:{ all -> 0x0157 }
            jcifs.internal.smb1.trans2.k r0 = new jcifs.internal.smb1.trans2.k     // Catch:{ all -> 0x0157 }
            tl.g r8 = r32.b()     // Catch:{ all -> 0x0157 }
            r0.<init>(r8)     // Catch:{ all -> 0x0157 }
            jcifs.smb.RequestParam[] r8 = new jcifs.smb.RequestParam[r11]     // Catch:{ all -> 0x0157 }
            r5.h(r6, r0, r8)     // Catch:{ all -> 0x0157 }
            goto L_0x012f
        L_0x010e:
            jcifs.internal.smb1.com.z r6 = new jcifs.internal.smb1.com.z     // Catch:{ all -> 0x0157 }
            tl.g r17 = r32.b()     // Catch:{ all -> 0x0157 }
            java.lang.String r18 = r27.R()     // Catch:{ all -> 0x0157 }
            r16 = r6
            r19 = r0
            r20 = r8
            r16.<init>(r17, r18, r19, r20)     // Catch:{ all -> 0x0157 }
            jcifs.internal.smb1.com.a0 r0 = new jcifs.internal.smb1.com.a0     // Catch:{ all -> 0x0157 }
            tl.g r8 = r32.b()     // Catch:{ all -> 0x0157 }
            r0.<init>(r8)     // Catch:{ all -> 0x0157 }
            jcifs.smb.RequestParam[] r8 = new jcifs.smb.RequestParam[r11]     // Catch:{ all -> 0x0157 }
            r5.h(r6, r0, r8)     // Catch:{ all -> 0x0157 }
        L_0x012f:
            r4.close()     // Catch:{ all -> 0x0166 }
            if (r3 == 0) goto L_0x0137
            r3.close()     // Catch:{ all -> 0x0177 }
        L_0x0137:
            r2.close()     // Catch:{ all -> 0x0186 }
            if (r1 == 0) goto L_0x01ad
            r1.close()     // Catch:{ IOException -> 0x0197 }
            goto L_0x01ad
        L_0x0141:
            r16 = 0
            r14 = r28[r12]     // Catch:{ all -> 0x0154 }
            r6.c(r14, r13, r4)     // Catch:{ all -> 0x0154 }
            monitor-exit(r30)     // Catch:{ all -> 0x0154 }
            r14 = 1
            if (r12 != r14) goto L_0x014f
            r12 = r16
            goto L_0x0150
        L_0x014f:
            r12 = r14
        L_0x0150:
            long r13 = (long) r13     // Catch:{ all -> 0x0154 }
            long r10 = r10 + r13
            goto L_0x006e
        L_0x0154:
            r0 = move-exception
            monitor-exit(r30)     // Catch:{ all -> 0x0154 }
            throw r0     // Catch:{ all -> 0x0157 }
        L_0x0157:
            r0 = move-exception
            r5 = r0
            throw r5     // Catch:{ all -> 0x015a }
        L_0x015a:
            r0 = move-exception
            r6 = r0
            r4.close()     // Catch:{ all -> 0x0160 }
            goto L_0x0165
        L_0x0160:
            r0 = move-exception
            r4 = r0
            r5.addSuppressed(r4)     // Catch:{ all -> 0x0166 }
        L_0x0165:
            throw r6     // Catch:{ all -> 0x0166 }
        L_0x0166:
            r0 = move-exception
            r4 = r0
            throw r4     // Catch:{ all -> 0x0169 }
        L_0x0169:
            r0 = move-exception
            r5 = r0
            if (r3 == 0) goto L_0x0176
            r3.close()     // Catch:{ all -> 0x0171 }
            goto L_0x0176
        L_0x0171:
            r0 = move-exception
            r3 = r0
            r4.addSuppressed(r3)     // Catch:{ all -> 0x0177 }
        L_0x0176:
            throw r5     // Catch:{ all -> 0x0177 }
        L_0x0177:
            r0 = move-exception
            r3 = r0
            throw r3     // Catch:{ all -> 0x017a }
        L_0x017a:
            r0 = move-exception
            r4 = r0
            r2.close()     // Catch:{ all -> 0x0180 }
            goto L_0x0185
        L_0x0180:
            r0 = move-exception
            r2 = r0
            r3.addSuppressed(r2)     // Catch:{ all -> 0x0186 }
        L_0x0185:
            throw r4     // Catch:{ all -> 0x0186 }
        L_0x0186:
            r0 = move-exception
            r2 = r0
            throw r2     // Catch:{ all -> 0x0189 }
        L_0x0189:
            r0 = move-exception
            r3 = r0
            if (r1 == 0) goto L_0x0196
            r1.close()     // Catch:{ all -> 0x0191 }
            goto L_0x0196
        L_0x0191:
            r0 = move-exception
            r1 = r0
            r2.addSuppressed(r1)     // Catch:{ IOException -> 0x0197 }
        L_0x0196:
            throw r3     // Catch:{ IOException -> 0x0197 }
        L_0x0197:
            r0 = move-exception
            tl.d r1 = r26.getContext()
            tl.g r1 = r1.b()
            boolean r1 = r1.U()
            if (r1 == 0) goto L_0x01ae
            org.slf4j.Logger r1 = f91737a
            java.lang.String r2 = "Copy failed"
            r1.warn((java.lang.String) r2, (java.lang.Throwable) r0)
        L_0x01ad:
            return
        L_0x01ae:
            jcifs.smb.SmbException r1 = new jcifs.smb.SmbException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Failed to copy file from ["
            r2.append(r3)
            java.lang.String r3 = r26.toString()
            r2.append(r3)
            java.lang.String r3 = "] to ["
            r2.append(r3)
            java.lang.String r3 = r27.toString()
            r2.append(r3)
            java.lang.String r3 = "]"
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1.<init>((java.lang.String) r2, (java.lang.Throwable) r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.a0.b(jcifs.smb.c0, jcifs.smb.c0, byte[][], int, jcifs.smb.f1, jcifs.smb.y0, jcifs.smb.y0):void");
    }

    static e0 c(c0 c0Var, int i10, boolean z10) throws CIFSException {
        boolean z11 = z10;
        try {
            return c0Var.X1(82, 258 | (z11 ? 1 : 0), 0, i10, 0);
        } catch (SmbAuthException e10) {
            SmbAuthException smbAuthException = e10;
            f91737a.trace("copyTo0", (Throwable) smbAuthException);
            int d10 = c0Var.d();
            if ((d10 & 1) != 0) {
                c0Var.K2(d10 & -2, 0, 0, 0);
                return c0Var.X1(82, z11 | true ? 1 : 0, 0, i10, 0);
            }
            throw smbAuthException;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:92:0x0193 A[Catch:{ all -> 0x01b9, all -> 0x01bc }] */
    /* JADX WARNING: Removed duplicated region for block: B:93:0x01af A[Catch:{ all -> 0x01b9, all -> 0x01bc }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void d(jcifs.smb.c0 r30, jcifs.smb.c0 r31, jcifs.smb.y0 r32, jcifs.smb.y0 r33, boolean r34) throws jcifs.CIFSException {
        /*
            r1 = r31
            java.lang.Class<jcifs.internal.smb2.ioctl.c> r2 = jcifs.internal.smb2.ioctl.c.class
            org.slf4j.Logger r0 = f91737a
            java.lang.String r3 = "Trying server side copy"
            r0.debug(r3)
            r5 = 0
            r6 = 1
            r7 = 1
            r8 = 128(0x80, float:1.794E-43)
            r9 = 0
            r3 = 0
            r4 = r30
            jcifs.smb.e0 r4 = r4.X1(r5, r6, r7, r8, r9)     // Catch:{ IOException -> 0x01cc }
            long r5 = r4.N0()     // Catch:{ all -> 0x01b9 }
            r7 = 0
            int r0 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            r5 = 0
            r6 = 1
            if (r0 != 0) goto L_0x0038
            int r0 = r30.d()     // Catch:{ all -> 0x01b9 }
            if (r34 != 0) goto L_0x002b
            r5 = r6
        L_0x002b:
            jcifs.smb.e0 r0 = c(r1, r0, r5)     // Catch:{ all -> 0x01b9 }
            if (r0 == 0) goto L_0x0034
            r0.close()     // Catch:{ all -> 0x01b9 }
        L_0x0034:
            r4.close()     // Catch:{ IOException -> 0x01cc }
            return
        L_0x0038:
            jcifs.internal.smb2.ioctl.a r0 = new jcifs.internal.smb2.ioctl.a     // Catch:{ all -> 0x01b9 }
            tl.g r9 = r32.b()     // Catch:{ all -> 0x01b9 }
            byte[] r10 = r4.g()     // Catch:{ all -> 0x01b9 }
            r11 = 1310840(0x140078, float:1.836878E-39)
            r0.<init>(r9, r11, r10)     // Catch:{ all -> 0x01b9 }
            r0.m1(r6)     // Catch:{ all -> 0x01b9 }
            jcifs.smb.RequestParam[] r9 = new jcifs.smb.RequestParam[r5]     // Catch:{ all -> 0x01b9 }
            r10 = r32
            ul.d r0 = r10.V2(r0, r9)     // Catch:{ all -> 0x01b9 }
            jcifs.internal.smb2.ioctl.b r0 = (jcifs.internal.smb2.ioctl.b) r0     // Catch:{ all -> 0x01b9 }
            java.lang.Class<jcifs.internal.smb2.ioctl.g> r9 = jcifs.internal.smb2.ioctl.g.class
            tl.i r0 = r0.p1(r9)     // Catch:{ all -> 0x01b9 }
            jcifs.internal.smb2.ioctl.g r0 = (jcifs.internal.smb2.ioctl.g) r0     // Catch:{ all -> 0x01b9 }
            long r11 = r4.N0()     // Catch:{ all -> 0x01b9 }
            byte[] r9 = r0.a()     // Catch:{ all -> 0x01b9 }
            r0 = 256(0x100, float:3.59E-43)
            r13 = 1048576(0x100000, float:1.469368E-39)
            r14 = 16777216(0x1000000, float:2.3509887E-38)
            r17 = r5
            r15 = r7
        L_0x006e:
            int r18 = (r15 > r11 ? 1 : (r15 == r11 ? 0 : -1))
            if (r18 >= 0) goto L_0x01b0
            long r18 = r11 - r15
            long r7 = (long) r14     // Catch:{ all -> 0x01b9 }
            int r20 = (r18 > r7 ? 1 : (r18 == r7 ? 0 : -1))
            if (r20 <= 0) goto L_0x007b
            r18 = r7
        L_0x007b:
            long r7 = (long) r13     // Catch:{ all -> 0x01b9 }
            long r5 = r18 / r7
            int r5 = (int) r5     // Catch:{ all -> 0x01b9 }
            int r6 = r5 + 1
            if (r6 <= r0) goto L_0x0088
            r5 = r0
            r18 = r5
            r6 = r13
            goto L_0x009a
        L_0x0088:
            r22 = r5
            r23 = r6
            long r5 = r18 % r7
            int r5 = (int) r5     // Catch:{ all -> 0x01b9 }
            r18 = r0
            if (r5 == 0) goto L_0x0097
            r6 = r5
            r5 = r23
            goto L_0x009a
        L_0x0097:
            r6 = r13
            r5 = r22
        L_0x009a:
            jcifs.internal.smb2.ioctl.d[] r0 = new jcifs.internal.smb2.ioctl.d[r5]     // Catch:{ all -> 0x01b9 }
            r19 = r6
            r6 = 0
            r22 = 0
        L_0x00a1:
            if (r6 >= r5) goto L_0x00c0
            long r27 = r15 + r22
            int r10 = r5 + -1
            if (r6 != r10) goto L_0x00ac
            r29 = r19
            goto L_0x00ae
        L_0x00ac:
            r29 = r13
        L_0x00ae:
            jcifs.internal.smb2.ioctl.d r10 = new jcifs.internal.smb2.ioctl.d     // Catch:{ all -> 0x01b9 }
            r24 = r10
            r25 = r27
            r24.<init>(r25, r27, r29)     // Catch:{ all -> 0x01b9 }
            r0[r6] = r10     // Catch:{ all -> 0x01b9 }
            long r22 = r22 + r7
            int r6 = r6 + 1
            r10 = r32
            goto L_0x00a1
        L_0x00c0:
            if (r3 == 0) goto L_0x00c8
            boolean r5 = r3.isValid()     // Catch:{ all -> 0x01b9 }
            if (r5 != 0) goto L_0x00d5
        L_0x00c8:
            int r5 = r30.d()     // Catch:{ all -> 0x01b9 }
            if (r34 != 0) goto L_0x00d0
            r6 = 1
            goto L_0x00d1
        L_0x00d0:
            r6 = 0
        L_0x00d1:
            jcifs.smb.e0 r3 = c(r1, r5, r6)     // Catch:{ all -> 0x01b9 }
        L_0x00d5:
            jcifs.internal.smb2.ioctl.a r5 = new jcifs.internal.smb2.ioctl.a     // Catch:{ all -> 0x01b9 }
            tl.g r6 = r32.b()     // Catch:{ all -> 0x01b9 }
            if (r34 == 0) goto L_0x00e1
            r7 = 1343730(0x1480f2, float:1.882967E-39)
            goto L_0x00e4
        L_0x00e1:
            r7 = 1327346(0x1440f2, float:1.860008E-39)
        L_0x00e4:
            byte[] r8 = r3.g()     // Catch:{ all -> 0x01b9 }
            r5.<init>(r6, r7, r8)     // Catch:{ all -> 0x01b9 }
            r6 = 1
            r5.m1(r6)     // Catch:{ all -> 0x01b9 }
            jcifs.internal.smb2.ioctl.e r7 = new jcifs.internal.smb2.ioctl.e     // Catch:{ all -> 0x01b9 }
            r7.<init>(r9, r0)     // Catch:{ all -> 0x01b9 }
            r5.n1(r7)     // Catch:{ all -> 0x01b9 }
            jcifs.smb.RequestParam[] r0 = new jcifs.smb.RequestParam[r6]     // Catch:{ SmbException -> 0x016f }
            jcifs.smb.RequestParam r6 = jcifs.smb.RequestParam.NO_RETRY     // Catch:{ SmbException -> 0x0167 }
            r7 = 0
            r0[r7] = r6     // Catch:{ SmbException -> 0x0161 }
            r6 = r33
            ul.d r0 = r6.V2(r5, r0)     // Catch:{ SmbException -> 0x015f }
            jcifs.internal.smb2.ioctl.b r0 = (jcifs.internal.smb2.ioctl.b) r0     // Catch:{ SmbException -> 0x015f }
            tl.i r0 = r0.p1(r2)     // Catch:{ SmbException -> 0x015f }
            jcifs.internal.smb2.ioctl.c r0 = (jcifs.internal.smb2.ioctl.c) r0     // Catch:{ SmbException -> 0x015f }
            org.slf4j.Logger r7 = f91737a     // Catch:{ SmbException -> 0x015f }
            boolean r8 = r7.isDebugEnabled()     // Catch:{ SmbException -> 0x015f }
            if (r8 == 0) goto L_0x0147
            java.lang.String r8 = "Wrote %d bytes (%d chunks, last partial write %d)"
            r10 = 3
            java.lang.Object[] r10 = new java.lang.Object[r10]     // Catch:{ SmbException -> 0x015f }
            int r19 = r0.g()     // Catch:{ SmbException -> 0x015f }
            java.lang.Integer r19 = java.lang.Integer.valueOf(r19)     // Catch:{ SmbException -> 0x015f }
            r20 = 0
            r10[r20] = r19     // Catch:{ SmbException -> 0x0145 }
            int r19 = r0.d()     // Catch:{ SmbException -> 0x0145 }
            java.lang.Integer r19 = java.lang.Integer.valueOf(r19)     // Catch:{ SmbException -> 0x0145 }
            r21 = 1
            r10[r21] = r19     // Catch:{ SmbException -> 0x015d }
            int r19 = r0.a()     // Catch:{ SmbException -> 0x015d }
            java.lang.Integer r19 = java.lang.Integer.valueOf(r19)     // Catch:{ SmbException -> 0x015d }
            r22 = 2
            r10[r22] = r19     // Catch:{ SmbException -> 0x015d }
            java.lang.String r8 = java.lang.String.format(r8, r10)     // Catch:{ SmbException -> 0x015d }
            r7.debug(r8)     // Catch:{ SmbException -> 0x015d }
            goto L_0x014b
        L_0x0145:
            r0 = move-exception
            goto L_0x016c
        L_0x0147:
            r20 = 0
            r21 = 1
        L_0x014b:
            int r0 = r0.g()     // Catch:{ SmbException -> 0x015d }
            long r7 = (long) r0
            long r15 = r15 + r7
            r10 = r32
            r0 = r18
            r5 = r20
            r6 = r21
        L_0x0159:
            r7 = 0
            goto L_0x006e
        L_0x015d:
            r0 = move-exception
            goto L_0x0176
        L_0x015f:
            r0 = move-exception
            goto L_0x016a
        L_0x0161:
            r0 = move-exception
            r6 = r33
            r20 = r7
            goto L_0x016c
        L_0x0167:
            r0 = move-exception
            r6 = r33
        L_0x016a:
            r20 = 0
        L_0x016c:
            r21 = 1
            goto L_0x0176
        L_0x016f:
            r0 = move-exception
            r21 = r6
            r20 = 0
            r6 = r33
        L_0x0176:
            jcifs.internal.smb2.d r5 = r5.f()     // Catch:{ all -> 0x01b9 }
            jcifs.internal.smb2.ioctl.b r5 = (jcifs.internal.smb2.ioctl.b) r5     // Catch:{ all -> 0x01b9 }
            if (r17 != 0) goto L_0x01af
            boolean r7 = r5.u0()     // Catch:{ all -> 0x01b9 }
            if (r7 == 0) goto L_0x01af
            boolean r7 = r5.L()     // Catch:{ all -> 0x01b9 }
            if (r7 != 0) goto L_0x01af
            int r7 = r5.N0()     // Catch:{ all -> 0x01b9 }
            r8 = -1073741811(0xffffffffc000000d, float:-2.000003)
            if (r7 != r8) goto L_0x01af
            tl.i r0 = r5.p1(r2)     // Catch:{ all -> 0x01b9 }
            jcifs.internal.smb2.ioctl.c r0 = (jcifs.internal.smb2.ioctl.c) r0     // Catch:{ all -> 0x01b9 }
            int r5 = r0.d()     // Catch:{ all -> 0x01b9 }
            int r13 = r0.a()     // Catch:{ all -> 0x01b9 }
            int r14 = r0.g()     // Catch:{ all -> 0x01b9 }
            r10 = r32
            r0 = r5
            r5 = r20
            r6 = r21
            r17 = r6
            goto L_0x0159
        L_0x01af:
            throw r0     // Catch:{ all -> 0x01b9 }
        L_0x01b0:
            r4.close()     // Catch:{ IOException -> 0x01cc }
            if (r3 == 0) goto L_0x01b8
            r3.close()
        L_0x01b8:
            return
        L_0x01b9:
            r0 = move-exception
            r1 = r0
            throw r1     // Catch:{ all -> 0x01bc }
        L_0x01bc:
            r0 = move-exception
            r2 = r0
            if (r4 == 0) goto L_0x01c9
            r4.close()     // Catch:{ all -> 0x01c4 }
            goto L_0x01c9
        L_0x01c4:
            r0 = move-exception
            r4 = r0
            r1.addSuppressed(r4)     // Catch:{ IOException -> 0x01cc }
        L_0x01c9:
            throw r2     // Catch:{ IOException -> 0x01cc }
        L_0x01ca:
            r0 = move-exception
            goto L_0x01d5
        L_0x01cc:
            r0 = move-exception
            jcifs.CIFSException r1 = new jcifs.CIFSException     // Catch:{ all -> 0x01ca }
            java.lang.String r2 = "Server side copy failed"
            r1.<init>(r2, r0)     // Catch:{ all -> 0x01ca }
            throw r1     // Catch:{ all -> 0x01ca }
        L_0x01d5:
            if (r3 == 0) goto L_0x01da
            r3.close()
        L_0x01da:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.a0.d(jcifs.smb.c0, jcifs.smb.c0, jcifs.smb.y0, jcifs.smb.y0, boolean):void");
    }
}
