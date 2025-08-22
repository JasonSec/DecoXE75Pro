package com.jcraft.jsch;

import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingDeviceModel;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.Socket;
import java.util.Hashtable;
import java.util.Properties;

public class TPSSession extends Session {
    private final Session sessionProxy;

    public TPSSession(Session session) throws JSchException {
        super(session.jsch, session.username, session.getHost(), session.getPort());
        this.sessionProxy = session;
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(11:290|291|292|293|(0)|296|297|298|300|301|(0)(0)) */
    /* JADX WARNING: Can't wrap try/catch for region: R(3:161|162|(1:164)) */
    /* JADX WARNING: Code restructure failed: missing block: B:163:0x03a0, code lost:
        if (com.jcraft.jsch.JSch.getLogger().isEnabled(2) != false) goto L_0x03a2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:164:0x03a2, code lost:
        com.jcraft.jsch.JSch.getLogger().log(2, "failed to load " + r11 + " method");
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:161:0x0398 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:296:0x0625 */
    /* JADX WARNING: Removed duplicated region for block: B:167:0x03c2 A[SYNTHETIC, Splitter:B:167:0x03c2] */
    /* JADX WARNING: Removed duplicated region for block: B:295:0x05db A[Catch:{ Exception -> 0x0625 }] */
    /* JADX WARNING: Removed duplicated region for block: B:303:0x0630 A[Catch:{ all -> 0x05cb }] */
    /* JADX WARNING: Removed duplicated region for block: B:309:0x064e A[Catch:{ all -> 0x05cb }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void connectWithBannerPrefix(int r19) throws com.jcraft.jsch.JSchException {
        /*
            r18 = this;
            r1 = r18
            r2 = r19
            boolean r3 = r18.isConnected()
            if (r3 != 0) goto L_0x065e
            com.jcraft.jsch.IO r3 = new com.jcraft.jsch.IO
            r3.<init>()
            r1.setIo(r3)
            com.jcraft.jsch.IO r3 = r18.getIO()
            com.jcraft.jsch.Random r4 = com.jcraft.jsch.Session.random
            if (r4 != 0) goto L_0x0039
            java.lang.String r4 = "random"
            java.lang.String r4 = r1.getConfig(r4)     // Catch:{ Exception -> 0x002d }
            java.lang.Class r4 = java.lang.Class.forName(r4)     // Catch:{ Exception -> 0x002d }
            java.lang.Object r4 = r4.newInstance()     // Catch:{ Exception -> 0x002d }
            com.jcraft.jsch.Random r4 = (com.jcraft.jsch.Random) r4     // Catch:{ Exception -> 0x002d }
            com.jcraft.jsch.Session.random = r4     // Catch:{ Exception -> 0x002d }
            goto L_0x0039
        L_0x002d:
            r0 = move-exception
            r2 = r0
            com.jcraft.jsch.JSchException r3 = new com.jcraft.jsch.JSchException
            java.lang.String r4 = r2.toString()
            r3.<init>(r4, r2)
            throw r3
        L_0x0039:
            com.jcraft.jsch.Random r4 = com.jcraft.jsch.Session.random
            com.jcraft.jsch.Packet.setRandom(r4)
            com.jcraft.jsch.Logger r4 = com.jcraft.jsch.JSch.getLogger()
            r5 = 1
            boolean r4 = r4.isEnabled(r5)
            if (r4 == 0) goto L_0x0071
            com.jcraft.jsch.Logger r4 = com.jcraft.jsch.JSch.getLogger()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = "Connecting to "
            r6.append(r7)
            com.jcraft.jsch.Session r7 = r1.sessionProxy
            java.lang.String r7 = r7.host
            r6.append(r7)
            java.lang.String r7 = " port "
            r6.append(r7)
            com.jcraft.jsch.Session r7 = r1.sessionProxy
            int r7 = r7.port
            r6.append(r7)
            java.lang.String r6 = r6.toString()
            r4.log(r5, r6)
        L_0x0071:
            r4 = 13
            r6 = 3
            r8 = 2
            r9 = 0
            com.jcraft.jsch.Proxy r10 = r18.getProxy()     // Catch:{ Exception -> 0x05cf }
            if (r10 != 0) goto L_0x00bb
            com.jcraft.jsch.Session r10 = r1.sessionProxy     // Catch:{ Exception -> 0x05cf }
            com.jcraft.jsch.SocketFactory r11 = r10.socket_factory     // Catch:{ Exception -> 0x05cf }
            if (r11 != 0) goto L_0x0096
            java.lang.String r11 = r10.host     // Catch:{ Exception -> 0x05cf }
            int r10 = r10.port     // Catch:{ Exception -> 0x05cf }
            java.net.Socket r10 = com.jcraft.jsch.Util.createSocket(r11, r10, r2)     // Catch:{ Exception -> 0x05cf }
            r1.setSocket(r10)     // Catch:{ Exception -> 0x05cf }
            java.io.InputStream r11 = r10.getInputStream()     // Catch:{ Exception -> 0x05cf }
            java.io.OutputStream r12 = r10.getOutputStream()     // Catch:{ Exception -> 0x05cf }
            goto L_0x00b1
        L_0x0096:
            java.lang.String r12 = r10.host     // Catch:{ Exception -> 0x05cf }
            int r10 = r10.port     // Catch:{ Exception -> 0x05cf }
            java.net.Socket r10 = r11.createSocket(r12, r10)     // Catch:{ Exception -> 0x05cf }
            r1.setSocket(r10)     // Catch:{ Exception -> 0x05cf }
            com.jcraft.jsch.Session r11 = r1.sessionProxy     // Catch:{ Exception -> 0x05cf }
            com.jcraft.jsch.SocketFactory r11 = r11.socket_factory     // Catch:{ Exception -> 0x05cf }
            java.io.InputStream r11 = r11.getInputStream(r10)     // Catch:{ Exception -> 0x05cf }
            com.jcraft.jsch.Session r12 = r1.sessionProxy     // Catch:{ Exception -> 0x05cf }
            com.jcraft.jsch.SocketFactory r12 = r12.socket_factory     // Catch:{ Exception -> 0x05cf }
            java.io.OutputStream r12 = r12.getOutputStream(r10)     // Catch:{ Exception -> 0x05cf }
        L_0x00b1:
            r10.setTcpNoDelay(r5)     // Catch:{ Exception -> 0x05cf }
            r3.setInputStream(r11)     // Catch:{ Exception -> 0x05cf }
            r3.setOutputStream(r12)     // Catch:{ Exception -> 0x05cf }
            goto L_0x00de
        L_0x00bb:
            monitor-enter(r10)     // Catch:{ Exception -> 0x05cf }
            com.jcraft.jsch.Session r11 = r1.sessionProxy     // Catch:{ all -> 0x05c3 }
            com.jcraft.jsch.SocketFactory r12 = r11.socket_factory     // Catch:{ all -> 0x05c3 }
            java.lang.String r13 = r11.host     // Catch:{ all -> 0x05c3 }
            int r11 = r11.port     // Catch:{ all -> 0x05c3 }
            r10.connect(r12, r13, r11, r2)     // Catch:{ all -> 0x05c3 }
            java.io.InputStream r11 = r10.getInputStream()     // Catch:{ all -> 0x05c3 }
            r3.setInputStream(r11)     // Catch:{ all -> 0x05c3 }
            java.io.OutputStream r11 = r10.getOutputStream()     // Catch:{ all -> 0x05c3 }
            r3.setOutputStream(r11)     // Catch:{ all -> 0x05c3 }
            java.net.Socket r11 = r10.getSocket()     // Catch:{ all -> 0x05c3 }
            r1.setSocket(r11)     // Catch:{ all -> 0x05c3 }
            monitor-exit(r10)     // Catch:{ all -> 0x05c3 }
            r10 = 0
        L_0x00de:
            if (r2 <= 0) goto L_0x00e5
            if (r10 == 0) goto L_0x00e5
            r10.setSoTimeout(r2)     // Catch:{ Exception -> 0x05cf }
        L_0x00e5:
            r1.setConnected(r5)     // Catch:{ Exception -> 0x05cf }
            com.jcraft.jsch.Logger r11 = com.jcraft.jsch.JSch.getLogger()     // Catch:{ Exception -> 0x05cf }
            boolean r11 = r11.isEnabled(r5)     // Catch:{ Exception -> 0x05cf }
            if (r11 == 0) goto L_0x00fb
            com.jcraft.jsch.Logger r11 = com.jcraft.jsch.JSch.getLogger()     // Catch:{ Exception -> 0x05cf }
            java.lang.String r12 = "Connection established"
            r11.log(r5, r12)     // Catch:{ Exception -> 0x05cf }
        L_0x00fb:
            com.jcraft.jsch.Session r11 = r1.sessionProxy     // Catch:{ Exception -> 0x05cf }
            com.jcraft.jsch.JSch r11 = r11.jsch     // Catch:{ Exception -> 0x05cf }
            r11.addSession(r1)     // Catch:{ Exception -> 0x05cf }
            java.lang.String r11 = r18.getClientVersion()     // Catch:{ Exception -> 0x05cf }
            byte[] r11 = com.jcraft.jsch.Util.str2byte(r11)     // Catch:{ Exception -> 0x05cf }
            int r12 = r11.length     // Catch:{ Exception -> 0x05cf }
            int r12 = r12 + r5
            byte[] r13 = new byte[r12]     // Catch:{ Exception -> 0x05cf }
            int r14 = r11.length     // Catch:{ Exception -> 0x05cf }
            java.lang.System.arraycopy(r11, r9, r13, r9, r14)     // Catch:{ Exception -> 0x05cf }
            int r14 = r12 + -1
            r15 = 10
            r13[r14] = r15     // Catch:{ Exception -> 0x05cf }
            r3.put(r13, r9, r12)     // Catch:{ Exception -> 0x05cf }
        L_0x011b:
            r12 = r9
            r13 = r12
        L_0x011d:
            com.jcraft.jsch.Session r14 = r1.sessionProxy     // Catch:{ Exception -> 0x05cf }
            com.jcraft.jsch.Buffer r14 = r14.buf     // Catch:{ Exception -> 0x05cf }
            byte[] r14 = r14.buffer     // Catch:{ Exception -> 0x05cf }
            int r14 = r14.length     // Catch:{ Exception -> 0x05cf }
            if (r12 >= r14) goto L_0x013a
            int r13 = r3.getByte()     // Catch:{ Exception -> 0x05cf }
            if (r13 >= 0) goto L_0x012d
            goto L_0x013a
        L_0x012d:
            com.jcraft.jsch.Session r14 = r1.sessionProxy     // Catch:{ Exception -> 0x05cf }
            com.jcraft.jsch.Buffer r14 = r14.buf     // Catch:{ Exception -> 0x05cf }
            byte[] r14 = r14.buffer     // Catch:{ Exception -> 0x05cf }
            byte r7 = (byte) r13     // Catch:{ Exception -> 0x05cf }
            r14[r12] = r7     // Catch:{ Exception -> 0x05cf }
            int r12 = r12 + 1
            if (r13 != r15) goto L_0x011d
        L_0x013a:
            if (r13 < 0) goto L_0x05bb
            com.jcraft.jsch.Session r7 = r1.sessionProxy     // Catch:{ Exception -> 0x05cf }
            com.jcraft.jsch.Buffer r7 = r7.buf     // Catch:{ Exception -> 0x05cf }
            byte[] r7 = r7.buffer     // Catch:{ Exception -> 0x05cf }
            int r13 = r12 + -1
            byte r13 = r7[r13]     // Catch:{ Exception -> 0x05cf }
            if (r13 != r15) goto L_0x0154
            int r12 = r12 + -1
            if (r12 <= 0) goto L_0x0154
            int r13 = r12 + -1
            byte r13 = r7[r13]     // Catch:{ Exception -> 0x05cf }
            if (r13 != r4) goto L_0x0154
            int r12 = r12 + -1
        L_0x0154:
            if (r12 <= r6) goto L_0x011b
            int r13 = r7.length     // Catch:{ Exception -> 0x05cf }
            if (r12 == r13) goto L_0x0187
            byte r13 = r7[r9]     // Catch:{ Exception -> 0x05cf }
            r14 = 45
            r15 = 83
            if (r13 != r15) goto L_0x016f
            byte r4 = r7[r5]     // Catch:{ Exception -> 0x05cf }
            if (r4 != r15) goto L_0x016f
            byte r4 = r7[r8]     // Catch:{ Exception -> 0x05cf }
            r9 = 72
            if (r4 != r9) goto L_0x016f
            byte r4 = r7[r6]     // Catch:{ Exception -> 0x05c7 }
            if (r4 == r14) goto L_0x0187
        L_0x016f:
            r4 = 84
            if (r13 != r4) goto L_0x0181
            byte r4 = r7[r5]     // Catch:{ Exception -> 0x05c7 }
            r9 = 80
            if (r4 != r9) goto L_0x0181
            byte r4 = r7[r8]     // Catch:{ Exception -> 0x05c7 }
            if (r4 != r15) goto L_0x0181
            byte r4 = r7[r6]     // Catch:{ Exception -> 0x05c7 }
            if (r4 == r14) goto L_0x0187
        L_0x0181:
            r4 = 13
            r9 = 0
            r15 = 10
            goto L_0x011b
        L_0x0187:
            int r3 = r7.length     // Catch:{ Exception -> 0x05c7 }
            if (r12 == r3) goto L_0x05b3
            r3 = 7
            if (r12 < r3) goto L_0x05b3
            r3 = 4
            byte r3 = r7[r3]     // Catch:{ Exception -> 0x05c7 }
            r4 = 49
            if (r3 != r4) goto L_0x019b
            r3 = 6
            byte r3 = r7[r3]     // Catch:{ Exception -> 0x05c7 }
            r4 = 57
            if (r3 != r4) goto L_0x05b3
        L_0x019b:
            byte[] r3 = new byte[r12]     // Catch:{ Exception -> 0x05c7 }
            r4 = 0
            java.lang.System.arraycopy(r7, r4, r3, r4, r12)     // Catch:{ Exception -> 0x05af }
            r1.setServiceVersion(r3)     // Catch:{ Exception -> 0x05c7 }
            com.jcraft.jsch.Logger r4 = com.jcraft.jsch.JSch.getLogger()     // Catch:{ Exception -> 0x05c7 }
            boolean r4 = r4.isEnabled(r5)     // Catch:{ Exception -> 0x05c7 }
            if (r4 == 0) goto L_0x01e6
            com.jcraft.jsch.Logger r4 = com.jcraft.jsch.JSch.getLogger()     // Catch:{ Exception -> 0x05c7 }
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x05c7 }
            r7.<init>()     // Catch:{ Exception -> 0x05c7 }
            java.lang.String r9 = "Remote version string: "
            r7.append(r9)     // Catch:{ Exception -> 0x05c7 }
            java.lang.String r3 = com.jcraft.jsch.Util.byte2str(r3)     // Catch:{ Exception -> 0x05c7 }
            r7.append(r3)     // Catch:{ Exception -> 0x05c7 }
            java.lang.String r3 = r7.toString()     // Catch:{ Exception -> 0x05c7 }
            r4.log(r5, r3)     // Catch:{ Exception -> 0x05c7 }
            com.jcraft.jsch.Logger r3 = com.jcraft.jsch.JSch.getLogger()     // Catch:{ Exception -> 0x05c7 }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x05c7 }
            r4.<init>()     // Catch:{ Exception -> 0x05c7 }
            java.lang.String r7 = "Local version string: "
            r4.append(r7)     // Catch:{ Exception -> 0x05c7 }
            java.lang.String r7 = com.jcraft.jsch.Util.byte2str(r11)     // Catch:{ Exception -> 0x05c7 }
            r4.append(r7)     // Catch:{ Exception -> 0x05c7 }
            java.lang.String r4 = r4.toString()     // Catch:{ Exception -> 0x05c7 }
            r3.log(r5, r4)     // Catch:{ Exception -> 0x05c7 }
        L_0x01e6:
            r18.proxySendKexinit()     // Catch:{ Exception -> 0x05c7 }
            com.jcraft.jsch.Session r3 = r1.sessionProxy     // Catch:{ Exception -> 0x05c7 }
            com.jcraft.jsch.Buffer r4 = r3.buf     // Catch:{ Exception -> 0x05c7 }
            com.jcraft.jsch.Buffer r4 = r1.read(r4)     // Catch:{ Exception -> 0x05c7 }
            r3.buf = r4     // Catch:{ Exception -> 0x05c7 }
            com.jcraft.jsch.Session r3 = r1.sessionProxy     // Catch:{ Exception -> 0x05c7 }
            com.jcraft.jsch.Buffer r3 = r3.buf     // Catch:{ Exception -> 0x05c7 }
            byte r3 = r3.getCommand()     // Catch:{ Exception -> 0x05c7 }
            r4 = 20
            if (r3 != r4) goto L_0x0588
            com.jcraft.jsch.Logger r3 = com.jcraft.jsch.JSch.getLogger()     // Catch:{ Exception -> 0x05c7 }
            boolean r3 = r3.isEnabled(r5)     // Catch:{ Exception -> 0x05c7 }
            if (r3 == 0) goto L_0x0212
            com.jcraft.jsch.Logger r3 = com.jcraft.jsch.JSch.getLogger()     // Catch:{ Exception -> 0x05c7 }
            java.lang.String r4 = "SSH_MSG_KEXINIT received"
            r3.log(r5, r4)     // Catch:{ Exception -> 0x05c7 }
        L_0x0212:
            com.jcraft.jsch.Session r3 = r1.sessionProxy     // Catch:{ Exception -> 0x05c7 }
            com.jcraft.jsch.Buffer r3 = r3.buf     // Catch:{ Exception -> 0x05c7 }
            com.jcraft.jsch.KeyExchange r3 = r1.proxyReceiveKexinit(r3)     // Catch:{ Exception -> 0x05c7 }
        L_0x021a:
            com.jcraft.jsch.Session r4 = r1.sessionProxy     // Catch:{ Exception -> 0x05c7 }
            com.jcraft.jsch.Buffer r7 = r4.buf     // Catch:{ Exception -> 0x05c7 }
            com.jcraft.jsch.Buffer r7 = r1.read(r7)     // Catch:{ Exception -> 0x05c7 }
            r4.buf = r7     // Catch:{ Exception -> 0x05c7 }
            int r4 = r3.getState()     // Catch:{ Exception -> 0x05c7 }
            com.jcraft.jsch.Session r7 = r1.sessionProxy     // Catch:{ Exception -> 0x05c7 }
            com.jcraft.jsch.Buffer r7 = r7.buf     // Catch:{ Exception -> 0x05c7 }
            byte r7 = r7.getCommand()     // Catch:{ Exception -> 0x05c7 }
            if (r4 != r7) goto L_0x0565
            long r11 = java.lang.System.currentTimeMillis()     // Catch:{ Exception -> 0x05c7 }
            r1.setKexStartTime(r11)     // Catch:{ Exception -> 0x05c7 }
            com.jcraft.jsch.Session r4 = r1.sessionProxy     // Catch:{ Exception -> 0x05c7 }
            com.jcraft.jsch.Buffer r4 = r4.buf     // Catch:{ Exception -> 0x05c7 }
            boolean r4 = r3.next(r4)     // Catch:{ Exception -> 0x05c7 }
            if (r4 == 0) goto L_0x054a
            int r4 = r3.getState()     // Catch:{ Exception -> 0x05c7 }
            if (r4 != 0) goto L_0x021a
            long r13 = java.lang.System.currentTimeMillis()     // Catch:{ JSchException -> 0x053e }
            r1.setInPrompt(r5)     // Catch:{ JSchException -> 0x053e }
            com.jcraft.jsch.Session r4 = r1.sessionProxy     // Catch:{ JSchException -> 0x053e }
            java.lang.String r7 = r4.host     // Catch:{ JSchException -> 0x053e }
            int r4 = r4.port     // Catch:{ JSchException -> 0x053e }
            r1.proxyCheckHost(r7, r4, r3)     // Catch:{ JSchException -> 0x053e }
            r4 = 0
            r1.setInPrompt(r4)     // Catch:{ JSchException -> 0x053a }
            long r16 = java.lang.System.currentTimeMillis()     // Catch:{ JSchException -> 0x053e }
            long r16 = r16 - r13
            long r11 = r11 + r16
            r1.setKexStartTime(r11)     // Catch:{ JSchException -> 0x053e }
            r18.proxySendNewkeys()     // Catch:{ Exception -> 0x05c7 }
            com.jcraft.jsch.Session r4 = r1.sessionProxy     // Catch:{ Exception -> 0x05c7 }
            com.jcraft.jsch.Buffer r7 = r4.buf     // Catch:{ Exception -> 0x05c7 }
            com.jcraft.jsch.Buffer r7 = r1.read(r7)     // Catch:{ Exception -> 0x05c7 }
            r4.buf = r7     // Catch:{ Exception -> 0x05c7 }
            com.jcraft.jsch.Session r4 = r1.sessionProxy     // Catch:{ Exception -> 0x05c7 }
            com.jcraft.jsch.Buffer r4 = r4.buf     // Catch:{ Exception -> 0x05c7 }
            byte r4 = r4.getCommand()     // Catch:{ Exception -> 0x05c7 }
            r7 = 21
            if (r4 != r7) goto L_0x0517
            com.jcraft.jsch.Logger r4 = com.jcraft.jsch.JSch.getLogger()     // Catch:{ Exception -> 0x05c7 }
            boolean r4 = r4.isEnabled(r5)     // Catch:{ Exception -> 0x05c7 }
            if (r4 == 0) goto L_0x0294
            com.jcraft.jsch.Logger r4 = com.jcraft.jsch.JSch.getLogger()     // Catch:{ Exception -> 0x05c7 }
            java.lang.String r7 = "SSH_MSG_NEWKEYS received"
            r4.log(r5, r7)     // Catch:{ Exception -> 0x05c7 }
        L_0x0294:
            com.jcraft.jsch.Session r4 = r1.sessionProxy     // Catch:{ Exception -> 0x05c7 }
            com.jcraft.jsch.Buffer r4 = r4.buf     // Catch:{ Exception -> 0x05c7 }
            r1.proxyReceiveNewkeys(r4, r3)     // Catch:{ Exception -> 0x05c7 }
            java.lang.String r3 = "MaxAuthTries"
            java.lang.String r3 = r1.getConfig(r3)     // Catch:{ NumberFormatException -> 0x04f8 }
            if (r3 == 0) goto L_0x02ab
            com.jcraft.jsch.Session r4 = r1.sessionProxy     // Catch:{ NumberFormatException -> 0x04f8 }
            int r3 = java.lang.Integer.parseInt(r3)     // Catch:{ NumberFormatException -> 0x04f8 }
            r4.max_auth_tries = r3     // Catch:{ NumberFormatException -> 0x04f8 }
        L_0x02ab:
            java.lang.String r3 = "userauth.none"
            java.lang.String r3 = r1.getConfig(r3)     // Catch:{ Exception -> 0x04ec }
            java.lang.Class r3 = java.lang.Class.forName(r3)     // Catch:{ Exception -> 0x04ec }
            java.lang.Object r3 = r3.newInstance()     // Catch:{ Exception -> 0x04ec }
            com.jcraft.jsch.UserAuth r3 = (com.jcraft.jsch.UserAuth) r3     // Catch:{ Exception -> 0x04ec }
            com.jcraft.jsch.Session r4 = r1.sessionProxy     // Catch:{ Exception -> 0x05c7 }
            boolean r4 = r3.start(r4)     // Catch:{ Exception -> 0x05c7 }
            java.lang.String r7 = "PreferredAuthentications"
            java.lang.String r7 = r1.getConfig(r7)     // Catch:{ Exception -> 0x05c7 }
            java.lang.String r9 = ","
            java.lang.String[] r9 = com.jcraft.jsch.Util.split(r7, r9)     // Catch:{ Exception -> 0x05c7 }
            if (r4 != 0) goto L_0x02de
            com.jcraft.jsch.UserAuthNone r3 = (com.jcraft.jsch.UserAuthNone) r3     // Catch:{ Exception -> 0x05c7 }
            java.lang.String r3 = r3.getMethods()     // Catch:{ Exception -> 0x05c7 }
            if (r3 == 0) goto L_0x02dc
            java.lang.String r3 = r3.toLowerCase()     // Catch:{ Exception -> 0x05c7 }
            goto L_0x02df
        L_0x02dc:
            r3 = r7
            goto L_0x02df
        L_0x02de:
            r3 = 0
        L_0x02df:
            java.lang.String r7 = ","
            java.lang.String[] r7 = com.jcraft.jsch.Util.split(r3, r7)     // Catch:{ Exception -> 0x05c7 }
            r11 = 0
        L_0x02e6:
            r12 = 0
        L_0x02e7:
            if (r4 != 0) goto L_0x0441
            if (r9 == 0) goto L_0x0441
            int r13 = r9.length     // Catch:{ Exception -> 0x05c7 }
            if (r11 >= r13) goto L_0x0441
            int r13 = r11 + 1
            r11 = r9[r11]     // Catch:{ Exception -> 0x05c7 }
            r14 = 0
        L_0x02f3:
            int r15 = r7.length     // Catch:{ Exception -> 0x05c7 }
            if (r14 >= r15) goto L_0x0303
            r15 = r7[r14]     // Catch:{ Exception -> 0x05c7 }
            boolean r15 = r15.equals(r11)     // Catch:{ Exception -> 0x05c7 }
            if (r15 == 0) goto L_0x0300
            r14 = r5
            goto L_0x0304
        L_0x0300:
            int r14 = r14 + 1
            goto L_0x02f3
        L_0x0303:
            r14 = 0
        L_0x0304:
            if (r14 != 0) goto L_0x0308
            r11 = r13
            goto L_0x02e7
        L_0x0308:
            com.jcraft.jsch.Logger r14 = com.jcraft.jsch.JSch.getLogger()     // Catch:{ Exception -> 0x05c7 }
            boolean r14 = r14.isEnabled(r5)     // Catch:{ Exception -> 0x05c7 }
            if (r14 == 0) goto L_0x0361
            java.lang.String r14 = "Authentications that can continue: "
            int r15 = r13 + -1
        L_0x0316:
            int r6 = r9.length     // Catch:{ Exception -> 0x05c7 }
            if (r15 >= r6) goto L_0x0342
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x05c7 }
            r6.<init>()     // Catch:{ Exception -> 0x05c7 }
            r6.append(r14)     // Catch:{ Exception -> 0x05c7 }
            r14 = r9[r15]     // Catch:{ Exception -> 0x05c7 }
            r6.append(r14)     // Catch:{ Exception -> 0x05c7 }
            java.lang.String r6 = r6.toString()     // Catch:{ Exception -> 0x05c7 }
            int r15 = r15 + 1
            int r14 = r9.length     // Catch:{ Exception -> 0x05c7 }
            if (r15 >= r14) goto L_0x0340
            java.lang.StringBuilder r14 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x05c7 }
            r14.<init>()     // Catch:{ Exception -> 0x05c7 }
            r14.append(r6)     // Catch:{ Exception -> 0x05c7 }
            java.lang.String r6 = ","
            r14.append(r6)     // Catch:{ Exception -> 0x05c7 }
            java.lang.String r6 = r14.toString()     // Catch:{ Exception -> 0x05c7 }
        L_0x0340:
            r14 = r6
            goto L_0x0316
        L_0x0342:
            com.jcraft.jsch.Logger r6 = com.jcraft.jsch.JSch.getLogger()     // Catch:{ Exception -> 0x05c7 }
            r6.log(r5, r14)     // Catch:{ Exception -> 0x05c7 }
            com.jcraft.jsch.Logger r6 = com.jcraft.jsch.JSch.getLogger()     // Catch:{ Exception -> 0x05c7 }
            java.lang.StringBuilder r14 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x05c7 }
            r14.<init>()     // Catch:{ Exception -> 0x05c7 }
            java.lang.String r15 = "Next authentication method: "
            r14.append(r15)     // Catch:{ Exception -> 0x05c7 }
            r14.append(r11)     // Catch:{ Exception -> 0x05c7 }
            java.lang.String r14 = r14.toString()     // Catch:{ Exception -> 0x05c7 }
            r6.log(r5, r14)     // Catch:{ Exception -> 0x05c7 }
        L_0x0361:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0398 }
            r6.<init>()     // Catch:{ Exception -> 0x0398 }
            java.lang.String r14 = "userauth."
            r6.append(r14)     // Catch:{ Exception -> 0x0398 }
            r6.append(r11)     // Catch:{ Exception -> 0x0398 }
            java.lang.String r6 = r6.toString()     // Catch:{ Exception -> 0x0398 }
            java.lang.String r6 = r1.getConfig(r6)     // Catch:{ Exception -> 0x0398 }
            if (r6 == 0) goto L_0x03bf
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0398 }
            r6.<init>()     // Catch:{ Exception -> 0x0398 }
            java.lang.String r14 = "userauth."
            r6.append(r14)     // Catch:{ Exception -> 0x0398 }
            r6.append(r11)     // Catch:{ Exception -> 0x0398 }
            java.lang.String r6 = r6.toString()     // Catch:{ Exception -> 0x0398 }
            java.lang.String r6 = r1.getConfig(r6)     // Catch:{ Exception -> 0x0398 }
            java.lang.Class r6 = java.lang.Class.forName(r6)     // Catch:{ Exception -> 0x0398 }
            java.lang.Object r6 = r6.newInstance()     // Catch:{ Exception -> 0x0398 }
            com.jcraft.jsch.UserAuth r6 = (com.jcraft.jsch.UserAuth) r6     // Catch:{ Exception -> 0x0398 }
            goto L_0x03c0
        L_0x0398:
            com.jcraft.jsch.Logger r6 = com.jcraft.jsch.JSch.getLogger()     // Catch:{ Exception -> 0x05c7 }
            boolean r6 = r6.isEnabled(r8)     // Catch:{ Exception -> 0x05c7 }
            if (r6 == 0) goto L_0x03bf
            com.jcraft.jsch.Logger r6 = com.jcraft.jsch.JSch.getLogger()     // Catch:{ Exception -> 0x05c7 }
            java.lang.StringBuilder r14 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x05c7 }
            r14.<init>()     // Catch:{ Exception -> 0x05c7 }
            java.lang.String r15 = "failed to load "
            r14.append(r15)     // Catch:{ Exception -> 0x05c7 }
            r14.append(r11)     // Catch:{ Exception -> 0x05c7 }
            java.lang.String r15 = " method"
            r14.append(r15)     // Catch:{ Exception -> 0x05c7 }
            java.lang.String r14 = r14.toString()     // Catch:{ Exception -> 0x05c7 }
            r6.log(r8, r14)     // Catch:{ Exception -> 0x05c7 }
        L_0x03bf:
            r6 = 0
        L_0x03c0:
            if (r6 == 0) goto L_0x043d
            com.jcraft.jsch.Session r12 = r1.sessionProxy     // Catch:{ JSchAuthCancelException -> 0x043c, JSchPartialAuthException -> 0x0423, RuntimeException -> 0x0420, JSchException -> 0x041d, Exception -> 0x03f3 }
            boolean r4 = r6.start(r12)     // Catch:{ JSchAuthCancelException -> 0x043c, JSchPartialAuthException -> 0x0423, RuntimeException -> 0x0420, JSchException -> 0x041d, Exception -> 0x03f3 }
            if (r4 == 0) goto L_0x03f1
            com.jcraft.jsch.Logger r6 = com.jcraft.jsch.JSch.getLogger()     // Catch:{ JSchAuthCancelException -> 0x043c, JSchPartialAuthException -> 0x0423, RuntimeException -> 0x0420, JSchException -> 0x041d, Exception -> 0x03f3 }
            boolean r6 = r6.isEnabled(r5)     // Catch:{ JSchAuthCancelException -> 0x043c, JSchPartialAuthException -> 0x0423, RuntimeException -> 0x0420, JSchException -> 0x041d, Exception -> 0x03f3 }
            if (r6 == 0) goto L_0x03f1
            com.jcraft.jsch.Logger r6 = com.jcraft.jsch.JSch.getLogger()     // Catch:{ JSchAuthCancelException -> 0x043c, JSchPartialAuthException -> 0x0423, RuntimeException -> 0x0420, JSchException -> 0x041d, Exception -> 0x03f3 }
            java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch:{ JSchAuthCancelException -> 0x043c, JSchPartialAuthException -> 0x0423, RuntimeException -> 0x0420, JSchException -> 0x041d, Exception -> 0x03f3 }
            r12.<init>()     // Catch:{ JSchAuthCancelException -> 0x043c, JSchPartialAuthException -> 0x0423, RuntimeException -> 0x0420, JSchException -> 0x041d, Exception -> 0x03f3 }
            java.lang.String r14 = "Authentication succeeded ("
            r12.append(r14)     // Catch:{ JSchAuthCancelException -> 0x043c, JSchPartialAuthException -> 0x0423, RuntimeException -> 0x0420, JSchException -> 0x041d, Exception -> 0x03f3 }
            r12.append(r11)     // Catch:{ JSchAuthCancelException -> 0x043c, JSchPartialAuthException -> 0x0423, RuntimeException -> 0x0420, JSchException -> 0x041d, Exception -> 0x03f3 }
            java.lang.String r11 = ")."
            r12.append(r11)     // Catch:{ JSchAuthCancelException -> 0x043c, JSchPartialAuthException -> 0x0423, RuntimeException -> 0x0420, JSchException -> 0x041d, Exception -> 0x03f3 }
            java.lang.String r11 = r12.toString()     // Catch:{ JSchAuthCancelException -> 0x043c, JSchPartialAuthException -> 0x0423, RuntimeException -> 0x0420, JSchException -> 0x041d, Exception -> 0x03f3 }
            r6.log(r5, r11)     // Catch:{ JSchAuthCancelException -> 0x043c, JSchPartialAuthException -> 0x0423, RuntimeException -> 0x0420, JSchException -> 0x041d, Exception -> 0x03f3 }
        L_0x03f1:
            r12 = 0
            goto L_0x043d
        L_0x03f3:
            r0 = move-exception
            r3 = r0
            com.jcraft.jsch.Logger r6 = com.jcraft.jsch.JSch.getLogger()     // Catch:{ Exception -> 0x05c7 }
            boolean r6 = r6.isEnabled(r8)     // Catch:{ Exception -> 0x05c7 }
            if (r6 == 0) goto L_0x041b
            com.jcraft.jsch.Logger r6 = com.jcraft.jsch.JSch.getLogger()     // Catch:{ Exception -> 0x05c7 }
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x05c7 }
            r7.<init>()     // Catch:{ Exception -> 0x05c7 }
            java.lang.String r9 = "an exception during authentication\n"
            r7.append(r9)     // Catch:{ Exception -> 0x05c7 }
            java.lang.String r3 = r3.toString()     // Catch:{ Exception -> 0x05c7 }
            r7.append(r3)     // Catch:{ Exception -> 0x05c7 }
            java.lang.String r3 = r7.toString()     // Catch:{ Exception -> 0x05c7 }
            r6.log(r8, r3)     // Catch:{ Exception -> 0x05c7 }
        L_0x041b:
            r12 = 0
            goto L_0x0441
        L_0x041d:
            r0 = move-exception
            r2 = r0
            throw r2     // Catch:{ Exception -> 0x05c7 }
        L_0x0420:
            r0 = move-exception
            r2 = r0
            throw r2     // Catch:{ Exception -> 0x05c7 }
        L_0x0423:
            r0 = move-exception
            r6 = r0
            java.lang.String r6 = r6.getMethods()     // Catch:{ Exception -> 0x05c7 }
            java.lang.String r7 = ","
            java.lang.String[] r7 = com.jcraft.jsch.Util.split(r6, r7)     // Catch:{ Exception -> 0x05c7 }
            boolean r3 = r3.equals(r6)     // Catch:{ Exception -> 0x05c7 }
            if (r3 != 0) goto L_0x0437
            r11 = 0
            goto L_0x0438
        L_0x0437:
            r11 = r13
        L_0x0438:
            r3 = r6
            r6 = 3
            goto L_0x02e6
        L_0x043c:
            r12 = r5
        L_0x043d:
            r11 = r13
            r6 = 3
            goto L_0x02e7
        L_0x0441:
            if (r4 != 0) goto L_0x0483
            com.jcraft.jsch.Session r2 = r1.sessionProxy     // Catch:{ Exception -> 0x05c7 }
            int r3 = r2.auth_failures     // Catch:{ Exception -> 0x05c7 }
            int r2 = r2.max_auth_tries     // Catch:{ Exception -> 0x05c7 }
            if (r3 < r2) goto L_0x0471
            com.jcraft.jsch.Logger r2 = com.jcraft.jsch.JSch.getLogger()     // Catch:{ Exception -> 0x05c7 }
            boolean r2 = r2.isEnabled(r5)     // Catch:{ Exception -> 0x05c7 }
            if (r2 == 0) goto L_0x0471
            com.jcraft.jsch.Logger r2 = com.jcraft.jsch.JSch.getLogger()     // Catch:{ Exception -> 0x05c7 }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x05c7 }
            r3.<init>()     // Catch:{ Exception -> 0x05c7 }
            java.lang.String r4 = "Login trials exceeds "
            r3.append(r4)     // Catch:{ Exception -> 0x05c7 }
            com.jcraft.jsch.Session r4 = r1.sessionProxy     // Catch:{ Exception -> 0x05c7 }
            int r4 = r4.max_auth_tries     // Catch:{ Exception -> 0x05c7 }
            r3.append(r4)     // Catch:{ Exception -> 0x05c7 }
            java.lang.String r3 = r3.toString()     // Catch:{ Exception -> 0x05c7 }
            r2.log(r5, r3)     // Catch:{ Exception -> 0x05c7 }
        L_0x0471:
            if (r12 == 0) goto L_0x047b
            com.jcraft.jsch.JSchException r2 = new com.jcraft.jsch.JSchException     // Catch:{ Exception -> 0x05c7 }
            java.lang.String r3 = "Auth cancel"
            r2.<init>(r3)     // Catch:{ Exception -> 0x05c7 }
            throw r2     // Catch:{ Exception -> 0x05c7 }
        L_0x047b:
            com.jcraft.jsch.JSchException r2 = new com.jcraft.jsch.JSchException     // Catch:{ Exception -> 0x05c7 }
            java.lang.String r3 = "Auth fail"
            r2.<init>(r3)     // Catch:{ Exception -> 0x05c7 }
            throw r2     // Catch:{ Exception -> 0x05c7 }
        L_0x0483:
            if (r10 == 0) goto L_0x0498
            if (r2 > 0) goto L_0x048f
            com.jcraft.jsch.Session r2 = r1.sessionProxy     // Catch:{ Exception -> 0x05c7 }
            int r2 = r2.getTimeout()     // Catch:{ Exception -> 0x05c7 }
            if (r2 <= 0) goto L_0x0498
        L_0x048f:
            com.jcraft.jsch.Session r2 = r1.sessionProxy     // Catch:{ Exception -> 0x05c7 }
            int r2 = r2.getTimeout()     // Catch:{ Exception -> 0x05c7 }
            r10.setSoTimeout(r2)     // Catch:{ Exception -> 0x05c7 }
        L_0x0498:
            r1.setAuthed(r5)     // Catch:{ Exception -> 0x05c7 }
            java.lang.Object r2 = r18.getLock()     // Catch:{ Exception -> 0x05c7 }
            monitor-enter(r2)     // Catch:{ Exception -> 0x05c7 }
            boolean r3 = r18.isConnected()     // Catch:{ all -> 0x04e8 }
            if (r3 == 0) goto L_0x04da
            java.lang.Thread r3 = new java.lang.Thread     // Catch:{ all -> 0x04e8 }
            r3.<init>(r1)     // Catch:{ all -> 0x04e8 }
            r1.setConnectThread(r3)     // Catch:{ all -> 0x04e8 }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x04e8 }
            r4.<init>()     // Catch:{ all -> 0x04e8 }
            java.lang.String r6 = "Connect thread "
            r4.append(r6)     // Catch:{ all -> 0x04e8 }
            com.jcraft.jsch.Session r6 = r1.sessionProxy     // Catch:{ all -> 0x04e8 }
            java.lang.String r6 = r6.host     // Catch:{ all -> 0x04e8 }
            r4.append(r6)     // Catch:{ all -> 0x04e8 }
            java.lang.String r6 = " session"
            r4.append(r6)     // Catch:{ all -> 0x04e8 }
            java.lang.String r4 = r4.toString()     // Catch:{ all -> 0x04e8 }
            r3.setName(r4)     // Catch:{ all -> 0x04e8 }
            com.jcraft.jsch.Session r4 = r1.sessionProxy     // Catch:{ all -> 0x04e8 }
            boolean r4 = r4.daemon_thread     // Catch:{ all -> 0x04e8 }
            if (r4 == 0) goto L_0x04d4
            r3.setDaemon(r4)     // Catch:{ all -> 0x04e8 }
        L_0x04d4:
            r3.start()     // Catch:{ all -> 0x04e8 }
            r18.proxyRequestPortForwarding()     // Catch:{ all -> 0x04e8 }
        L_0x04da:
            monitor-exit(r2)     // Catch:{ all -> 0x04e8 }
            com.jcraft.jsch.Session r2 = r1.sessionProxy
            byte[] r2 = r2.password
            com.jcraft.jsch.Util.bzero(r2)
            com.jcraft.jsch.Session r2 = r1.sessionProxy
            r3 = 0
            r2.password = r3
            return
        L_0x04e8:
            r0 = move-exception
            r3 = r0
            monitor-exit(r2)     // Catch:{ all -> 0x04e8 }
            throw r3     // Catch:{ Exception -> 0x05c7 }
        L_0x04ec:
            r0 = move-exception
            r2 = r0
            com.jcraft.jsch.JSchException r3 = new com.jcraft.jsch.JSchException     // Catch:{ Exception -> 0x05c7 }
            java.lang.String r4 = r2.toString()     // Catch:{ Exception -> 0x05c7 }
            r3.<init>(r4, r2)     // Catch:{ Exception -> 0x05c7 }
            throw r3     // Catch:{ Exception -> 0x05c7 }
        L_0x04f8:
            r0 = move-exception
            r2 = r0
            com.jcraft.jsch.JSchException r3 = new com.jcraft.jsch.JSchException     // Catch:{ Exception -> 0x05c7 }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x05c7 }
            r4.<init>()     // Catch:{ Exception -> 0x05c7 }
            java.lang.String r6 = "MaxAuthTries: "
            r4.append(r6)     // Catch:{ Exception -> 0x05c7 }
            java.lang.String r6 = "MaxAuthTries"
            java.lang.String r6 = r1.getConfig(r6)     // Catch:{ Exception -> 0x05c7 }
            r4.append(r6)     // Catch:{ Exception -> 0x05c7 }
            java.lang.String r4 = r4.toString()     // Catch:{ Exception -> 0x05c7 }
            r3.<init>(r4, r2)     // Catch:{ Exception -> 0x05c7 }
            throw r3     // Catch:{ Exception -> 0x05c7 }
        L_0x0517:
            r2 = 0
            r1.setInKex(r2)     // Catch:{ Exception -> 0x05ab }
            com.jcraft.jsch.JSchException r2 = new com.jcraft.jsch.JSchException     // Catch:{ Exception -> 0x05c7 }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x05c7 }
            r3.<init>()     // Catch:{ Exception -> 0x05c7 }
            java.lang.String r4 = "invalid protocol(newkyes): "
            r3.append(r4)     // Catch:{ Exception -> 0x05c7 }
            com.jcraft.jsch.Session r4 = r1.sessionProxy     // Catch:{ Exception -> 0x05c7 }
            com.jcraft.jsch.Buffer r4 = r4.buf     // Catch:{ Exception -> 0x05c7 }
            byte r4 = r4.getCommand()     // Catch:{ Exception -> 0x05c7 }
            r3.append(r4)     // Catch:{ Exception -> 0x05c7 }
            java.lang.String r3 = r3.toString()     // Catch:{ Exception -> 0x05c7 }
            r2.<init>(r3)     // Catch:{ Exception -> 0x05c7 }
            throw r2     // Catch:{ Exception -> 0x05c7 }
        L_0x053a:
            r0 = move-exception
            r2 = r0
            r3 = r4
            goto L_0x0541
        L_0x053e:
            r0 = move-exception
            r2 = r0
            r3 = 0
        L_0x0541:
            r1.setInKex(r3)     // Catch:{ Exception -> 0x0548 }
            r1.setInPrompt(r3)     // Catch:{ Exception -> 0x0548 }
            throw r2     // Catch:{ Exception -> 0x05c7 }
        L_0x0548:
            r0 = move-exception
            goto L_0x05ad
        L_0x054a:
            r2 = 0
            r1.setInKex(r2)     // Catch:{ Exception -> 0x05ab }
            com.jcraft.jsch.JSchException r2 = new com.jcraft.jsch.JSchException     // Catch:{ Exception -> 0x05c7 }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x05c7 }
            r3.<init>()     // Catch:{ Exception -> 0x05c7 }
            java.lang.String r6 = "verify: "
            r3.append(r6)     // Catch:{ Exception -> 0x05c7 }
            r3.append(r4)     // Catch:{ Exception -> 0x05c7 }
            java.lang.String r3 = r3.toString()     // Catch:{ Exception -> 0x05c7 }
            r2.<init>(r3)     // Catch:{ Exception -> 0x05c7 }
            throw r2     // Catch:{ Exception -> 0x05c7 }
        L_0x0565:
            r2 = 0
            r1.setInKex(r2)     // Catch:{ Exception -> 0x05ab }
            com.jcraft.jsch.JSchException r2 = new com.jcraft.jsch.JSchException     // Catch:{ Exception -> 0x05c7 }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x05c7 }
            r3.<init>()     // Catch:{ Exception -> 0x05c7 }
            java.lang.String r4 = "invalid protocol(kex): "
            r3.append(r4)     // Catch:{ Exception -> 0x05c7 }
            com.jcraft.jsch.Session r4 = r1.sessionProxy     // Catch:{ Exception -> 0x05c7 }
            com.jcraft.jsch.Buffer r4 = r4.buf     // Catch:{ Exception -> 0x05c7 }
            byte r4 = r4.getCommand()     // Catch:{ Exception -> 0x05c7 }
            r3.append(r4)     // Catch:{ Exception -> 0x05c7 }
            java.lang.String r3 = r3.toString()     // Catch:{ Exception -> 0x05c7 }
            r2.<init>(r3)     // Catch:{ Exception -> 0x05c7 }
            throw r2     // Catch:{ Exception -> 0x05c7 }
        L_0x0588:
            r2 = 0
            r1.setInKex(r2)     // Catch:{ Exception -> 0x05ab }
            com.jcraft.jsch.JSchException r2 = new com.jcraft.jsch.JSchException     // Catch:{ Exception -> 0x05c7 }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x05c7 }
            r3.<init>()     // Catch:{ Exception -> 0x05c7 }
            java.lang.String r4 = "invalid protocol: "
            r3.append(r4)     // Catch:{ Exception -> 0x05c7 }
            com.jcraft.jsch.Session r4 = r1.sessionProxy     // Catch:{ Exception -> 0x05c7 }
            com.jcraft.jsch.Buffer r4 = r4.buf     // Catch:{ Exception -> 0x05c7 }
            byte r4 = r4.getCommand()     // Catch:{ Exception -> 0x05c7 }
            r3.append(r4)     // Catch:{ Exception -> 0x05c7 }
            java.lang.String r3 = r3.toString()     // Catch:{ Exception -> 0x05c7 }
            r2.<init>(r3)     // Catch:{ Exception -> 0x05c7 }
            throw r2     // Catch:{ Exception -> 0x05c7 }
        L_0x05ab:
            r0 = move-exception
            r3 = r2
        L_0x05ad:
            r2 = r0
            goto L_0x05d2
        L_0x05af:
            r0 = move-exception
            r2 = r0
            r3 = r4
            goto L_0x05d2
        L_0x05b3:
            com.jcraft.jsch.JSchException r2 = new com.jcraft.jsch.JSchException     // Catch:{ Exception -> 0x05c7 }
            java.lang.String r3 = "invalid server's version string"
            r2.<init>(r3)     // Catch:{ Exception -> 0x05c7 }
            throw r2     // Catch:{ Exception -> 0x05c7 }
        L_0x05bb:
            com.jcraft.jsch.JSchException r2 = new com.jcraft.jsch.JSchException     // Catch:{ Exception -> 0x05c7 }
            java.lang.String r3 = "connection is closed by foreign host"
            r2.<init>(r3)     // Catch:{ Exception -> 0x05c7 }
            throw r2     // Catch:{ Exception -> 0x05c7 }
        L_0x05c3:
            r0 = move-exception
            r2 = r0
            monitor-exit(r10)     // Catch:{ all -> 0x05c3 }
            throw r2     // Catch:{ Exception -> 0x05c7 }
        L_0x05c7:
            r0 = move-exception
            r2 = r0
            r3 = 0
            goto L_0x05d2
        L_0x05cb:
            r0 = move-exception
            r2 = r0
            goto L_0x0651
        L_0x05cf:
            r0 = move-exception
            r2 = r0
            r3 = r9
        L_0x05d2:
            r1.setInKex(r3)     // Catch:{ all -> 0x05cb }
            boolean r3 = r18.isConnected()     // Catch:{ Exception -> 0x0625 }
            if (r3 == 0) goto L_0x0625
            java.lang.String r3 = r2.toString()     // Catch:{ Exception -> 0x0625 }
            com.jcraft.jsch.Session r4 = r1.sessionProxy     // Catch:{ Exception -> 0x0625 }
            com.jcraft.jsch.Packet r4 = r4.packet     // Catch:{ Exception -> 0x0625 }
            r4.reset()     // Catch:{ Exception -> 0x0625 }
            com.jcraft.jsch.Session r4 = r1.sessionProxy     // Catch:{ Exception -> 0x0625 }
            com.jcraft.jsch.Buffer r4 = r4.buf     // Catch:{ Exception -> 0x0625 }
            int r6 = r3.length()     // Catch:{ Exception -> 0x0625 }
            r7 = 13
            int r6 = r6 + r7
            int r6 = r6 + r8
            int r6 = r6 + 128
            r4.checkFreeSize(r6)     // Catch:{ Exception -> 0x0625 }
            com.jcraft.jsch.Session r4 = r1.sessionProxy     // Catch:{ Exception -> 0x0625 }
            com.jcraft.jsch.Buffer r4 = r4.buf     // Catch:{ Exception -> 0x0625 }
            r4.putByte((byte) r5)     // Catch:{ Exception -> 0x0625 }
            com.jcraft.jsch.Session r4 = r1.sessionProxy     // Catch:{ Exception -> 0x0625 }
            com.jcraft.jsch.Buffer r4 = r4.buf     // Catch:{ Exception -> 0x0625 }
            r5 = 3
            r4.putInt(r5)     // Catch:{ Exception -> 0x0625 }
            com.jcraft.jsch.Session r4 = r1.sessionProxy     // Catch:{ Exception -> 0x0625 }
            com.jcraft.jsch.Buffer r4 = r4.buf     // Catch:{ Exception -> 0x0625 }
            byte[] r3 = com.jcraft.jsch.Util.str2byte(r3)     // Catch:{ Exception -> 0x0625 }
            r4.putString(r3)     // Catch:{ Exception -> 0x0625 }
            com.jcraft.jsch.Session r3 = r1.sessionProxy     // Catch:{ Exception -> 0x0625 }
            com.jcraft.jsch.Buffer r3 = r3.buf     // Catch:{ Exception -> 0x0625 }
            java.lang.String r4 = "en"
            byte[] r4 = com.jcraft.jsch.Util.str2byte(r4)     // Catch:{ Exception -> 0x0625 }
            r3.putString(r4)     // Catch:{ Exception -> 0x0625 }
            com.jcraft.jsch.Session r3 = r1.sessionProxy     // Catch:{ Exception -> 0x0625 }
            com.jcraft.jsch.Packet r3 = r3.packet     // Catch:{ Exception -> 0x0625 }
            r1.write(r3)     // Catch:{ Exception -> 0x0625 }
        L_0x0625:
            r18.disconnect()     // Catch:{ Exception -> 0x0628 }
        L_0x0628:
            r3 = 0
            r1.setConnected(r3)     // Catch:{ all -> 0x05cb }
            boolean r3 = r2 instanceof java.lang.RuntimeException     // Catch:{ all -> 0x05cb }
            if (r3 != 0) goto L_0x064e
            boolean r3 = r2 instanceof com.jcraft.jsch.JSchException     // Catch:{ all -> 0x05cb }
            if (r3 == 0) goto L_0x0637
            com.jcraft.jsch.JSchException r2 = (com.jcraft.jsch.JSchException) r2     // Catch:{ all -> 0x05cb }
            throw r2     // Catch:{ all -> 0x05cb }
        L_0x0637:
            com.jcraft.jsch.JSchException r3 = new com.jcraft.jsch.JSchException     // Catch:{ all -> 0x05cb }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x05cb }
            r4.<init>()     // Catch:{ all -> 0x05cb }
            java.lang.String r5 = "Session.connect: "
            r4.append(r5)     // Catch:{ all -> 0x05cb }
            r4.append(r2)     // Catch:{ all -> 0x05cb }
            java.lang.String r2 = r4.toString()     // Catch:{ all -> 0x05cb }
            r3.<init>(r2)     // Catch:{ all -> 0x05cb }
            throw r3     // Catch:{ all -> 0x05cb }
        L_0x064e:
            java.lang.RuntimeException r2 = (java.lang.RuntimeException) r2     // Catch:{ all -> 0x05cb }
            throw r2     // Catch:{ all -> 0x05cb }
        L_0x0651:
            com.jcraft.jsch.Session r3 = r1.sessionProxy
            byte[] r3 = r3.password
            com.jcraft.jsch.Util.bzero(r3)
            com.jcraft.jsch.Session r3 = r1.sessionProxy
            r4 = 0
            r3.password = r4
            throw r2
        L_0x065e:
            com.jcraft.jsch.JSchException r2 = new com.jcraft.jsch.JSchException
            java.lang.String r3 = "session is already connected"
            r2.<init>(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jcraft.jsch.TPSSession.connectWithBannerPrefix(int):void");
    }

    private IO getIO() {
        return (IO) getProxyParams("io");
    }

    private Object getLock() {
        return getProxyParams(IoTOnboardingDeviceModel.IotCategory.LOCK);
    }

    private Proxy getProxy() {
        return (Proxy) getProxyParams("proxy");
    }

    private Object getProxyParams(String str) {
        try {
            Field declaredField = this.sessionProxy.getClass().getDeclaredField(str);
            declaredField.setAccessible(true);
            return declaredField.get(this.sessionProxy);
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    private void proxyCheckHost(String str, int i10, KeyExchange keyExchange) throws JSchException {
        try {
            Method declaredMethod = this.sessionProxy.getClass().getDeclaredMethod("checkHost", new Class[]{String.class, Integer.TYPE, KeyExchange.class});
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(this.sessionProxy, new Object[]{str, Integer.valueOf(i10), keyExchange});
        } catch (Exception e10) {
            e10.printStackTrace();
            if ((e10 instanceof InvocationTargetException) && (e10.getCause() instanceof JSchException)) {
                throw ((JSchException) e10.getCause());
            }
        }
    }

    private KeyExchange proxyReceiveKexinit(Buffer buffer) {
        try {
            Method declaredMethod = this.sessionProxy.getClass().getDeclaredMethod("receive_kexinit", new Class[]{Buffer.class});
            declaredMethod.setAccessible(true);
            return (KeyExchange) declaredMethod.invoke(this.sessionProxy, new Object[]{buffer});
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    private void proxyReceiveNewkeys(Buffer buffer, KeyExchange keyExchange) {
        try {
            Method declaredMethod = this.sessionProxy.getClass().getDeclaredMethod("receive_newkeys", new Class[]{Buffer.class, KeyExchange.class});
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(this.sessionProxy, new Object[]{buffer, keyExchange});
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    private void proxyRequestPortForwarding() {
        try {
            Method declaredMethod = this.sessionProxy.getClass().getDeclaredMethod("requestPortForwarding", new Class[0]);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(this.sessionProxy, new Object[0]);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    private void proxySendKexinit() {
        try {
            Method declaredMethod = this.sessionProxy.getClass().getDeclaredMethod("send_kexinit", new Class[0]);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(this.sessionProxy, new Object[0]);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    private void proxySendNewkeys() {
        try {
            Method declaredMethod = this.sessionProxy.getClass().getDeclaredMethod("send_newkeys", new Class[0]);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(this.sessionProxy, new Object[0]);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    private void setAuthed(boolean z10) {
        setParam("isAuthed", Boolean.valueOf(z10));
    }

    private void setConnectThread(Thread thread) {
        setParam("connectThread", thread);
    }

    private void setConnected(boolean z10) {
        setParam("isConnected", Boolean.valueOf(z10));
    }

    private void setInKex(boolean z10) {
        setParam("in_kex", Boolean.valueOf(z10));
    }

    private void setInPrompt(boolean z10) {
        setParam("in_prompt", Boolean.valueOf(z10));
    }

    private void setIo(IO io2) {
        setParam("io", io2);
    }

    private void setKexStartTime(long j10) {
        setParam("kex_start_time", Long.valueOf(j10));
    }

    private void setParam(String str, Object obj) {
        try {
            Field declaredField = this.sessionProxy.getClass().getDeclaredField(str);
            declaredField.setAccessible(true);
            declaredField.set(this.sessionProxy, obj);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    private void setServiceVersion(byte[] bArr) {
        setParam("V_S", bArr);
    }

    private void setSocket(Socket socket) {
        setParam("socket", socket);
    }

    /* access modifiers changed from: package-private */
    public void addChannel(Channel channel) {
        this.sessionProxy.addChannel(channel);
    }

    public void connect() throws JSchException {
        connect(getTimeout());
    }

    public void connect(int i10) throws JSchException {
        if (getClientVersion().startsWith("TPS-")) {
            connectWithBannerPrefix(i10);
        } else {
            this.sessionProxy.connect(i10);
        }
    }

    public void delPortForwardingL(int i10) throws JSchException {
        this.sessionProxy.delPortForwardingL(i10);
    }

    public void delPortForwardingL(String str, int i10) throws JSchException {
        this.sessionProxy.delPortForwardingL(str, i10);
    }

    public void delPortForwardingR(int i10) throws JSchException {
        this.sessionProxy.delPortForwardingR(i10);
    }

    public void delPortForwardingR(String str, int i10) throws JSchException {
        this.sessionProxy.delPortForwardingR(str, i10);
    }

    public void disconnect() {
        this.sessionProxy.disconnect();
    }

    public void encode(Packet packet) throws Exception {
        this.sessionProxy.encode(packet);
    }

    public String getClientVersion() {
        return this.sessionProxy.getClientVersion();
    }

    public String getConfig(String str) {
        return this.sessionProxy.getConfig(str);
    }

    public String getHost() {
        return this.sessionProxy.getHost();
    }

    public HostKey getHostKey() {
        return this.sessionProxy.getHostKey();
    }

    public String getHostKeyAlias() {
        return this.sessionProxy.getHostKeyAlias();
    }

    public HostKeyRepository getHostKeyRepository() {
        return this.sessionProxy.getHostKeyRepository();
    }

    /* access modifiers changed from: package-private */
    public IdentityRepository getIdentityRepository() {
        return this.sessionProxy.getIdentityRepository();
    }

    public int getPort() {
        return this.sessionProxy.getPort();
    }

    public String[] getPortForwardingL() throws JSchException {
        return this.sessionProxy.getPortForwardingL();
    }

    public String[] getPortForwardingR() throws JSchException {
        return this.sessionProxy.getPortForwardingR();
    }

    public int getServerAliveCountMax() {
        return this.sessionProxy.getServerAliveCountMax();
    }

    public int getServerAliveInterval() {
        return this.sessionProxy.getServerAliveInterval();
    }

    public String getServerVersion() {
        return this.sessionProxy.getServerVersion();
    }

    /* access modifiers changed from: package-private */
    public byte[] getSessionId() {
        return this.sessionProxy.getSessionId();
    }

    public Channel getStreamForwarder(String str, int i10) throws JSchException {
        return this.sessionProxy.getStreamForwarder(str, i10);
    }

    public int getTimeout() {
        return this.sessionProxy.getTimeout();
    }

    public UserInfo getUserInfo() {
        return this.sessionProxy.getUserInfo();
    }

    public String getUserName() {
        return this.sessionProxy.getUserName();
    }

    public boolean isConnected() {
        return this.sessionProxy.isConnected();
    }

    public void noMoreSessionChannels() throws Exception {
        this.sessionProxy.noMoreSessionChannels();
    }

    public Channel openChannel(String str) throws JSchException {
        return this.sessionProxy.openChannel(str);
    }

    public Buffer read(Buffer buffer) throws Exception {
        return this.sessionProxy.read(buffer);
    }

    public void rekey() throws Exception {
        this.sessionProxy.rekey();
    }

    public void run() {
        this.sessionProxy.run();
    }

    public void sendIgnore() throws Exception {
        this.sessionProxy.sendIgnore();
    }

    public void sendKeepAliveMsg() throws Exception {
        this.sessionProxy.sendKeepAliveMsg();
    }

    public void setClientVersion(String str) {
        this.sessionProxy.setClientVersion(str);
    }

    public void setConfig(String str, String str2) {
        this.sessionProxy.setConfig(str, str2);
    }

    public void setConfig(Hashtable hashtable) {
        this.sessionProxy.setConfig(hashtable);
    }

    public void setConfig(Properties properties) {
        this.sessionProxy.setConfig(properties);
    }

    public void setDaemonThread(boolean z10) {
        this.sessionProxy.setDaemonThread(z10);
    }

    public void setHost(String str) {
        this.sessionProxy.setHost(str);
    }

    public void setHostKeyAlias(String str) {
        this.sessionProxy.setHostKeyAlias(str);
    }

    public void setHostKeyRepository(HostKeyRepository hostKeyRepository) {
        this.sessionProxy.setHostKeyRepository(hostKeyRepository);
    }

    public void setIdentityRepository(IdentityRepository identityRepository) {
        this.sessionProxy.setIdentityRepository(identityRepository);
    }

    public void setInputStream(InputStream inputStream) {
        this.sessionProxy.setInputStream(inputStream);
    }

    public void setOutputStream(OutputStream outputStream) {
        this.sessionProxy.setOutputStream(outputStream);
    }

    public void setPassword(String str) {
        this.sessionProxy.setPassword(str);
    }

    public void setPassword(byte[] bArr) {
        this.sessionProxy.setPassword(bArr);
    }

    public void setPort(int i10) {
        this.sessionProxy.setPort(i10);
    }

    public int setPortForwardingL(int i10, String str, int i11) throws JSchException {
        return this.sessionProxy.setPortForwardingL(i10, str, i11);
    }

    public int setPortForwardingL(String str) throws JSchException {
        return this.sessionProxy.setPortForwardingL(str);
    }

    public int setPortForwardingL(String str, int i10, String str2, int i11) throws JSchException {
        return this.sessionProxy.setPortForwardingL(str, i10, str2, i11);
    }

    public int setPortForwardingL(String str, int i10, String str2, int i11, ServerSocketFactory serverSocketFactory) throws JSchException {
        return this.sessionProxy.setPortForwardingL(str, i10, str2, i11, serverSocketFactory);
    }

    public int setPortForwardingL(String str, int i10, String str2, int i11, ServerSocketFactory serverSocketFactory, int i12) throws JSchException {
        return this.sessionProxy.setPortForwardingL(str, i10, str2, i11, serverSocketFactory, i12);
    }

    public int setPortForwardingR(String str) throws JSchException {
        return this.sessionProxy.setPortForwardingR(str);
    }

    public void setPortForwardingR(int i10, String str) throws JSchException {
        this.sessionProxy.setPortForwardingR(i10, str);
    }

    public void setPortForwardingR(int i10, String str, int i11) throws JSchException {
        this.sessionProxy.setPortForwardingR(i10, str, i11);
    }

    public void setPortForwardingR(int i10, String str, int i11, SocketFactory socketFactory) throws JSchException {
        this.sessionProxy.setPortForwardingR(i10, str, i11, socketFactory);
    }

    public void setPortForwardingR(int i10, String str, Object[] objArr) throws JSchException {
        this.sessionProxy.setPortForwardingR(i10, str, objArr);
    }

    public void setPortForwardingR(String str, int i10, String str2, int i11) throws JSchException {
        this.sessionProxy.setPortForwardingR(str, i10, str2, i11);
    }

    public void setPortForwardingR(String str, int i10, String str2, int i11, SocketFactory socketFactory) throws JSchException {
        this.sessionProxy.setPortForwardingR(str, i10, str2, i11, socketFactory);
    }

    public void setPortForwardingR(String str, int i10, String str2, Object[] objArr) throws JSchException {
        this.sessionProxy.setPortForwardingR(str, i10, str2, objArr);
    }

    public void setProxy(Proxy proxy) {
        this.sessionProxy.setProxy(proxy);
    }

    public void setServerAliveCountMax(int i10) {
        this.sessionProxy.setServerAliveCountMax(i10);
    }

    public void setServerAliveInterval(int i10) throws JSchException {
        this.sessionProxy.setServerAliveInterval(i10);
    }

    public void setSocketFactory(SocketFactory socketFactory) {
        this.sessionProxy.setSocketFactory(socketFactory);
    }

    public void setTimeout(int i10) throws JSchException {
        this.sessionProxy.setTimeout(i10);
    }

    public void setUserInfo(UserInfo userInfo) {
        this.sessionProxy.setUserInfo(userInfo);
    }

    /* access modifiers changed from: package-private */
    public void setUserName(String str) {
        this.sessionProxy.setUserName(str);
    }

    public void setX11Cookie(String str) {
        this.sessionProxy.setX11Cookie(str);
    }

    public void setX11Host(String str) {
        this.sessionProxy.setX11Host(str);
    }

    public void setX11Port(int i10) {
        this.sessionProxy.setX11Port(i10);
    }

    public void write(Packet packet) throws Exception {
        this.sessionProxy.write(packet);
    }

    /* access modifiers changed from: package-private */
    public void write(Packet packet, Channel channel, int i10) throws Exception {
        this.sessionProxy.write(packet, channel, i10);
    }
}
