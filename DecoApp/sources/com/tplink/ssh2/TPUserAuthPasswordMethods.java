package com.tplink.ssh2;

import com.jcraft.jsch.Buffer;
import com.jcraft.jsch.UserAuth;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Constructor;
import java.util.Arrays;

public class TPUserAuthPasswordMethods extends UserAuth {
    private static final String[] AUTH_METHODS = {"lockedMinute", "remainAttempts", "failedAttempts"};
    private static final String AUTH_METHOD_ERROR_CODE = "errorCode";
    private static final int SSH_MSG_USERAUTH_PASSWD_CHANGEREQ = 60;

    private String byte2str(byte[] bArr) {
        return byte2str(bArr, 0, bArr.length, "UTF-8");
    }

    private String byte2str(byte[] bArr, int i10, int i11, String str) {
        try {
            return new String(bArr, i10, i11, str);
        } catch (UnsupportedEncodingException unused) {
            return new String(bArr, i10, i11);
        }
    }

    private void bzero(byte[] bArr) {
        if (bArr != null) {
            Arrays.fill(bArr, (byte) 0);
        }
    }

    private boolean containAllAuthMethods(String str) {
        if (str == null) {
            return false;
        }
        for (String contains : AUTH_METHODS) {
            if (!str.contains(contains)) {
                return false;
            }
        }
        return true;
    }

    private boolean containsErrorCodeAuthMethod(String str) {
        if (str != null) {
            return str.contains(AUTH_METHOD_ERROR_CODE);
        }
        return false;
    }

    private int getCommand(Buffer buffer) {
        if (buffer == null) {
            return -1;
        }
        buffer.reset();
        byte[] bArr = new byte[6];
        buffer.getByte(bArr);
        buffer.reset();
        return bArr[5] & 255;
    }

    private Exception getJSchAuthCancelException(String str) {
        try {
            Constructor<?> declaredConstructor = Class.forName("com.jcraft.jsch.JSchAuthCancelException").getDeclaredConstructor(new Class[]{String.class});
            declaredConstructor.setAccessible(true);
            return (Exception) declaredConstructor.newInstance(new Object[]{str});
        } catch (Exception unused) {
            return null;
        }
    }

    private Exception getJSchPartialAuthException(String str) {
        try {
            Constructor<?> declaredConstructor = Class.forName("com.jcraft.jsch.JSchPartialAuthException").getDeclaredConstructor(new Class[]{String.class});
            declaredConstructor.setAccessible(true);
            return (Exception) declaredConstructor.newInstance(new Object[]{str});
        } catch (Exception unused) {
            return null;
        }
    }

    private byte[] str2byte(String str) {
        return str2byte(str, "UTF-8");
    }

    private byte[] str2byte(String str, String str2) {
        if (str == null) {
            return null;
        }
        try {
            return str.getBytes(str2);
        } catch (UnsupportedEncodingException unused) {
            return str.getBytes();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:44:0x0117, code lost:
        if (r5 != 60) goto L_0x01ac;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x0119, code lost:
        r1.buf.getInt();
        r1.buf.getByte();
        r1.buf.getByte();
        r5 = r1.buf.getString();
        r1.buf.getString();
        r6 = r1.userinfo;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x0135, code lost:
        if (r6 == null) goto L_0x019f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x0139, code lost:
        if ((r6 instanceof com.jcraft.jsch.UIKeyboardInteractive) != false) goto L_0x013c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x013c, code lost:
        r5 = ((com.jcraft.jsch.UIKeyboardInteractive) r6).promptKeyboardInteractive(r11, "Password Change Required", byte2str(r5), new java.lang.String[]{"New Password: "}, new boolean[]{false});
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x015a, code lost:
        if (r5 == null) goto L_0x019a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x019e, code lost:
        throw getJSchAuthCancelException(com.tplink.tpm5.component.analysis.bean.CaptivePortalAnalysisBean.AuthenticationType.PASSWORD);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x01af, code lost:
        if (r5 != 51) goto L_0x020a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:?, code lost:
        r1.buf.getInt();
        r1.buf.getByte();
        r1.buf.getByte();
        r5 = r1.buf.getString();
        r6 = r1.buf.getByte();
        r5 = byte2str(r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:0x01d0, code lost:
        if (r6 != 0) goto L_0x0205;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x01d6, code lost:
        if (containAllAuthMethods(r5) != false) goto L_0x01ee;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:0x01dc, code lost:
        if (containsErrorCodeAuthMethod(r5) != false) goto L_0x01ee;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:69:0x01de, code lost:
        r3.e(r3.c() + 1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:0x01e6, code lost:
        if (r4 == null) goto L_0x004d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:71:0x01e8, code lost:
        bzero(r4);
        r4 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:73:0x0204, code lost:
        throw new com.jcraft.jsch.JSchException("Auth fail:" + r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:75:0x0209, code lost:
        throw getJSchPartialAuthException(r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:76:0x020a, code lost:
        if (r4 == null) goto L_0x020f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:77:0x020c, code lost:
        bzero(r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:0x020f, code lost:
        return false;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean start(com.jcraft.jsch.Session r19) throws java.lang.Exception {
        /*
            r18 = this;
            r1 = r18
            r0 = r19
            java.lang.String r2 = "ssh-connection"
            super.start(r19)
            com.tplink.ssh2.o0 r3 = new com.tplink.ssh2.o0
            r3.<init>(r0)
            byte[] r4 = r3.getPassword()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = r1.username
            r5.append(r6)
            java.lang.String r6 = "@"
            r5.append(r6)
            java.lang.String r6 = r3.b()
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            int r6 = r3.getPort()
            r7 = 22
            if (r6 == r7) goto L_0x004c
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            r6.append(r5)
            java.lang.String r5 = ":"
            r6.append(r5)
            int r5 = r3.getPort()
            r6.append(r5)
            java.lang.String r5 = r6.toString()
        L_0x004c:
            r11 = r5
        L_0x004d:
            int r5 = r3.c()     // Catch:{ all -> 0x0210 }
            int r6 = r3.a()     // Catch:{ all -> 0x0210 }
            r12 = 0
            if (r5 < r6) goto L_0x005e
            if (r4 == 0) goto L_0x005d
            r1.bzero(r4)
        L_0x005d:
            return r12
        L_0x005e:
            java.lang.String r13 = "password"
            if (r4 != 0) goto L_0x009a
            com.jcraft.jsch.UserInfo r5 = r1.userinfo     // Catch:{ all -> 0x0210 }
            if (r5 != 0) goto L_0x006c
            if (r4 == 0) goto L_0x006b
            r1.bzero(r4)
        L_0x006b:
            return r12
        L_0x006c:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ all -> 0x0210 }
            r6.<init>()     // Catch:{ all -> 0x0210 }
            java.lang.String r7 = "Password for "
            r6.append(r7)     // Catch:{ all -> 0x0210 }
            r6.append(r11)     // Catch:{ all -> 0x0210 }
            java.lang.String r6 = r6.toString()     // Catch:{ all -> 0x0210 }
            boolean r5 = r5.promptPassword(r6)     // Catch:{ all -> 0x0210 }
            if (r5 == 0) goto L_0x0095
            com.jcraft.jsch.UserInfo r5 = r1.userinfo     // Catch:{ all -> 0x0210 }
            java.lang.String r5 = r5.getPassword()     // Catch:{ all -> 0x0210 }
            if (r5 == 0) goto L_0x0090
            byte[] r4 = r1.str2byte(r5)     // Catch:{ all -> 0x0210 }
            goto L_0x009a
        L_0x0090:
            java.lang.Exception r0 = r1.getJSchAuthCancelException(r13)     // Catch:{ all -> 0x0210 }
            throw r0     // Catch:{ all -> 0x0210 }
        L_0x0095:
            java.lang.Exception r0 = r1.getJSchAuthCancelException(r13)     // Catch:{ all -> 0x0210 }
            throw r0     // Catch:{ all -> 0x0210 }
        L_0x009a:
            java.lang.String r5 = r1.username     // Catch:{ all -> 0x0210 }
            byte[] r14 = r1.str2byte(r5)     // Catch:{ all -> 0x0210 }
            com.jcraft.jsch.Packet r5 = r1.packet     // Catch:{ all -> 0x0210 }
            r5.reset()     // Catch:{ all -> 0x0210 }
            com.jcraft.jsch.Buffer r5 = r1.buf     // Catch:{ all -> 0x0210 }
            r15 = 50
            r5.putByte((byte) r15)     // Catch:{ all -> 0x0210 }
            com.jcraft.jsch.Buffer r5 = r1.buf     // Catch:{ all -> 0x0210 }
            r5.putString(r14)     // Catch:{ all -> 0x0210 }
            com.jcraft.jsch.Buffer r5 = r1.buf     // Catch:{ all -> 0x0210 }
            byte[] r6 = r1.str2byte(r2)     // Catch:{ all -> 0x0210 }
            r5.putString(r6)     // Catch:{ all -> 0x0210 }
            com.jcraft.jsch.Buffer r5 = r1.buf     // Catch:{ all -> 0x0210 }
            byte[] r6 = r1.str2byte(r13)     // Catch:{ all -> 0x0210 }
            r5.putString(r6)     // Catch:{ all -> 0x0210 }
            com.jcraft.jsch.Buffer r5 = r1.buf     // Catch:{ all -> 0x0210 }
            r5.putByte((byte) r12)     // Catch:{ all -> 0x0210 }
            com.jcraft.jsch.Buffer r5 = r1.buf     // Catch:{ all -> 0x0210 }
            r5.putString(r4)     // Catch:{ all -> 0x0210 }
            com.jcraft.jsch.Packet r5 = r1.packet     // Catch:{ all -> 0x0210 }
        L_0x00cf:
            r0.write(r5)     // Catch:{ all -> 0x0210 }
        L_0x00d2:
            com.jcraft.jsch.Buffer r5 = r1.buf     // Catch:{ all -> 0x0210 }
            com.jcraft.jsch.Buffer r5 = r0.read(r5)     // Catch:{ all -> 0x0210 }
            r1.buf = r5     // Catch:{ all -> 0x0210 }
            int r5 = r1.getCommand(r5)     // Catch:{ all -> 0x0210 }
            r5 = r5 & 255(0xff, float:3.57E-43)
            r6 = 52
            r10 = 1
            if (r5 != r6) goto L_0x00eb
            if (r4 == 0) goto L_0x00ea
            r1.bzero(r4)
        L_0x00ea:
            return r10
        L_0x00eb:
            r6 = 53
            if (r5 != r6) goto L_0x0115
            com.jcraft.jsch.Buffer r5 = r1.buf     // Catch:{ all -> 0x0210 }
            r5.getInt()     // Catch:{ all -> 0x0210 }
            com.jcraft.jsch.Buffer r5 = r1.buf     // Catch:{ all -> 0x0210 }
            r5.getByte()     // Catch:{ all -> 0x0210 }
            com.jcraft.jsch.Buffer r5 = r1.buf     // Catch:{ all -> 0x0210 }
            r5.getByte()     // Catch:{ all -> 0x0210 }
            com.jcraft.jsch.Buffer r5 = r1.buf     // Catch:{ all -> 0x0210 }
            byte[] r5 = r5.getString()     // Catch:{ all -> 0x0210 }
            com.jcraft.jsch.Buffer r6 = r1.buf     // Catch:{ all -> 0x0210 }
            r6.getString()     // Catch:{ all -> 0x0210 }
            java.lang.String r5 = r1.byte2str(r5)     // Catch:{ all -> 0x0210 }
            com.jcraft.jsch.UserInfo r6 = r1.userinfo     // Catch:{ all -> 0x0210 }
            if (r6 == 0) goto L_0x00d2
            r6.showMessage(r5)     // Catch:{ all -> 0x0210 }
            goto L_0x00d2
        L_0x0115:
            r6 = 60
            if (r5 != r6) goto L_0x01ac
            com.jcraft.jsch.Buffer r5 = r1.buf     // Catch:{ all -> 0x0210 }
            r5.getInt()     // Catch:{ all -> 0x0210 }
            com.jcraft.jsch.Buffer r5 = r1.buf     // Catch:{ all -> 0x0210 }
            r5.getByte()     // Catch:{ all -> 0x0210 }
            com.jcraft.jsch.Buffer r5 = r1.buf     // Catch:{ all -> 0x0210 }
            r5.getByte()     // Catch:{ all -> 0x0210 }
            com.jcraft.jsch.Buffer r5 = r1.buf     // Catch:{ all -> 0x0210 }
            byte[] r5 = r5.getString()     // Catch:{ all -> 0x0210 }
            com.jcraft.jsch.Buffer r6 = r1.buf     // Catch:{ all -> 0x0210 }
            r6.getString()     // Catch:{ all -> 0x0210 }
            com.jcraft.jsch.UserInfo r6 = r1.userinfo     // Catch:{ all -> 0x0210 }
            if (r6 == 0) goto L_0x019f
            boolean r7 = r6 instanceof com.jcraft.jsch.UIKeyboardInteractive     // Catch:{ all -> 0x0210 }
            if (r7 != 0) goto L_0x013c
            goto L_0x019f
        L_0x013c:
            com.jcraft.jsch.UIKeyboardInteractive r6 = (com.jcraft.jsch.UIKeyboardInteractive) r6     // Catch:{ all -> 0x0210 }
            java.lang.String r7 = "Password Change Required"
            java.lang.String r8 = "New Password: "
            java.lang.String[] r9 = new java.lang.String[]{r8}     // Catch:{ all -> 0x0210 }
            boolean[] r8 = new boolean[r10]     // Catch:{ all -> 0x0210 }
            r8[r12] = r12     // Catch:{ all -> 0x0210 }
            java.lang.String r16 = r1.byte2str(r5)     // Catch:{ all -> 0x0210 }
            r5 = r6
            r6 = r11
            r17 = r8
            r8 = r16
            r10 = r17
            java.lang.String[] r5 = r5.promptKeyboardInteractive(r6, r7, r8, r9, r10)     // Catch:{ all -> 0x0210 }
            if (r5 == 0) goto L_0x019a
            r5 = r5[r12]     // Catch:{ all -> 0x0210 }
            byte[] r5 = r1.str2byte(r5)     // Catch:{ all -> 0x0210 }
            com.jcraft.jsch.Packet r6 = r1.packet     // Catch:{ all -> 0x0210 }
            r6.reset()     // Catch:{ all -> 0x0210 }
            com.jcraft.jsch.Buffer r6 = r1.buf     // Catch:{ all -> 0x0210 }
            r6.putByte((byte) r15)     // Catch:{ all -> 0x0210 }
            com.jcraft.jsch.Buffer r6 = r1.buf     // Catch:{ all -> 0x0210 }
            r6.putString(r14)     // Catch:{ all -> 0x0210 }
            com.jcraft.jsch.Buffer r6 = r1.buf     // Catch:{ all -> 0x0210 }
            byte[] r7 = r1.str2byte(r2)     // Catch:{ all -> 0x0210 }
            r6.putString(r7)     // Catch:{ all -> 0x0210 }
            com.jcraft.jsch.Buffer r6 = r1.buf     // Catch:{ all -> 0x0210 }
            byte[] r7 = r1.str2byte(r13)     // Catch:{ all -> 0x0210 }
            r6.putString(r7)     // Catch:{ all -> 0x0210 }
            com.jcraft.jsch.Buffer r6 = r1.buf     // Catch:{ all -> 0x0210 }
            r7 = 1
            r6.putByte((byte) r7)     // Catch:{ all -> 0x0210 }
            com.jcraft.jsch.Buffer r6 = r1.buf     // Catch:{ all -> 0x0210 }
            r6.putString(r4)     // Catch:{ all -> 0x0210 }
            com.jcraft.jsch.Buffer r6 = r1.buf     // Catch:{ all -> 0x0210 }
            r6.putString(r5)     // Catch:{ all -> 0x0210 }
            r1.bzero(r5)     // Catch:{ all -> 0x0210 }
            com.jcraft.jsch.Packet r5 = r1.packet     // Catch:{ all -> 0x0210 }
            goto L_0x00cf
        L_0x019a:
            java.lang.Exception r0 = r1.getJSchAuthCancelException(r13)     // Catch:{ all -> 0x0210 }
            throw r0     // Catch:{ all -> 0x0210 }
        L_0x019f:
            if (r6 == 0) goto L_0x01a6
            java.lang.String r0 = "Password must be changed."
            r6.showMessage(r0)     // Catch:{ all -> 0x0210 }
        L_0x01a6:
            if (r4 == 0) goto L_0x01ab
            r1.bzero(r4)
        L_0x01ab:
            return r12
        L_0x01ac:
            r7 = r10
            r6 = 51
            if (r5 != r6) goto L_0x020a
            com.jcraft.jsch.Buffer r5 = r1.buf     // Catch:{ all -> 0x0210 }
            r5.getInt()     // Catch:{ all -> 0x0210 }
            com.jcraft.jsch.Buffer r5 = r1.buf     // Catch:{ all -> 0x0210 }
            r5.getByte()     // Catch:{ all -> 0x0210 }
            com.jcraft.jsch.Buffer r5 = r1.buf     // Catch:{ all -> 0x0210 }
            r5.getByte()     // Catch:{ all -> 0x0210 }
            com.jcraft.jsch.Buffer r5 = r1.buf     // Catch:{ all -> 0x0210 }
            byte[] r5 = r5.getString()     // Catch:{ all -> 0x0210 }
            com.jcraft.jsch.Buffer r6 = r1.buf     // Catch:{ all -> 0x0210 }
            int r6 = r6.getByte()     // Catch:{ all -> 0x0210 }
            java.lang.String r5 = r1.byte2str(r5)     // Catch:{ all -> 0x0210 }
            if (r6 != 0) goto L_0x0205
            boolean r6 = r1.containAllAuthMethods(r5)     // Catch:{ all -> 0x0210 }
            if (r6 != 0) goto L_0x01ee
            boolean r6 = r1.containsErrorCodeAuthMethod(r5)     // Catch:{ all -> 0x0210 }
            if (r6 != 0) goto L_0x01ee
            int r5 = r3.c()     // Catch:{ all -> 0x0210 }
            int r5 = r5 + r7
            r3.e(r5)     // Catch:{ all -> 0x0210 }
            if (r4 == 0) goto L_0x004d
            r1.bzero(r4)     // Catch:{ all -> 0x0210 }
            r4 = 0
            goto L_0x004d
        L_0x01ee:
            com.jcraft.jsch.JSchException r0 = new com.jcraft.jsch.JSchException     // Catch:{ all -> 0x0210 }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x0210 }
            r2.<init>()     // Catch:{ all -> 0x0210 }
            java.lang.String r3 = "Auth fail:"
            r2.append(r3)     // Catch:{ all -> 0x0210 }
            r2.append(r5)     // Catch:{ all -> 0x0210 }
            java.lang.String r2 = r2.toString()     // Catch:{ all -> 0x0210 }
            r0.<init>(r2)     // Catch:{ all -> 0x0210 }
            throw r0     // Catch:{ all -> 0x0210 }
        L_0x0205:
            java.lang.Exception r0 = r1.getJSchPartialAuthException(r5)     // Catch:{ all -> 0x0210 }
            throw r0     // Catch:{ all -> 0x0210 }
        L_0x020a:
            if (r4 == 0) goto L_0x020f
            r1.bzero(r4)
        L_0x020f:
            return r12
        L_0x0210:
            r0 = move-exception
            if (r4 == 0) goto L_0x0216
            r1.bzero(r4)
        L_0x0216:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.ssh2.TPUserAuthPasswordMethods.start(com.jcraft.jsch.Session):boolean");
    }
}
