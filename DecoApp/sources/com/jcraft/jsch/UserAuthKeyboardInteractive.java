package com.jcraft.jsch;

class UserAuthKeyboardInteractive extends UserAuth {
    UserAuthKeyboardInteractive() {
    }

    /* JADX WARNING: Code restructure failed: missing block: B:23:0x00d2, code lost:
        r0.buf.getInt();
        r0.buf.getByte();
        r0.buf.getByte();
        r5 = r0.buf.getString();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x00ed, code lost:
        if (r0.buf.getByte() != 0) goto L_0x0103;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x00ef, code lost:
        if (r4 == false) goto L_0x00f2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x00f1, code lost:
        return false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x00f2, code lost:
        r1.auth_failures++;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x00f7, code lost:
        if (r14 != false) goto L_0x00fd;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x00f9, code lost:
        r4 = r13;
        r5 = r14;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0102, code lost:
        throw new com.jcraft.jsch.JSchAuthCancelException("keyboard-interactive");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x010c, code lost:
        throw new com.jcraft.jsch.JSchPartialAuthException(com.jcraft.jsch.Util.byte2str(r5));
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean start(com.jcraft.jsch.Session r18) throws java.lang.Exception {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            super.start(r18)
            com.jcraft.jsch.UserInfo r2 = r0.userinfo
            r3 = 0
            if (r2 == 0) goto L_0x0011
            boolean r2 = r2 instanceof com.jcraft.jsch.UIKeyboardInteractive
            if (r2 != 0) goto L_0x0011
            return r3
        L_0x0011:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r4 = r0.username
            r2.append(r4)
            java.lang.String r4 = "@"
            r2.append(r4)
            java.lang.String r4 = r1.host
            r2.append(r4)
            java.lang.String r2 = r2.toString()
            int r4 = r1.port
            r5 = 22
            if (r4 == r5) goto L_0x0045
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r2)
            java.lang.String r2 = ":"
            r4.append(r2)
            int r2 = r1.port
            r4.append(r2)
            java.lang.String r2 = r4.toString()
        L_0x0045:
            byte[] r4 = r1.password
            java.lang.String r5 = r0.username
            byte[] r10 = com.jcraft.jsch.Util.str2byte(r5)
            r5 = r3
        L_0x004e:
            int r6 = r1.auth_failures
            int r7 = r1.max_auth_tries
            if (r6 < r7) goto L_0x0055
            return r3
        L_0x0055:
            com.jcraft.jsch.Packet r6 = r0.packet
            r6.reset()
            com.jcraft.jsch.Buffer r6 = r0.buf
            r7 = 50
            r6.putByte((byte) r7)
            com.jcraft.jsch.Buffer r6 = r0.buf
            r6.putString(r10)
            com.jcraft.jsch.Buffer r6 = r0.buf
            java.lang.String r7 = "ssh-connection"
            byte[] r7 = com.jcraft.jsch.Util.str2byte(r7)
            r6.putString(r7)
            com.jcraft.jsch.Buffer r6 = r0.buf
            java.lang.String r11 = "keyboard-interactive"
            byte[] r7 = com.jcraft.jsch.Util.str2byte(r11)
            r6.putString(r7)
            com.jcraft.jsch.Buffer r6 = r0.buf
            byte[] r7 = com.jcraft.jsch.Util.empty
            r6.putString(r7)
            com.jcraft.jsch.Buffer r6 = r0.buf
            r6.putString(r7)
            com.jcraft.jsch.Packet r6 = r0.packet
            r1.write(r6)
            r12 = 1
            r13 = r4
            r14 = r5
            r4 = r12
        L_0x0091:
            com.jcraft.jsch.Buffer r5 = r0.buf
            com.jcraft.jsch.Buffer r5 = r1.read(r5)
            r0.buf = r5
            byte r5 = r5.getCommand()
            r5 = r5 & 255(0xff, float:3.57E-43)
            r6 = 52
            if (r5 != r6) goto L_0x00a4
            return r12
        L_0x00a4:
            r6 = 53
            if (r5 != r6) goto L_0x00ce
            com.jcraft.jsch.Buffer r5 = r0.buf
            r5.getInt()
            com.jcraft.jsch.Buffer r5 = r0.buf
            r5.getByte()
            com.jcraft.jsch.Buffer r5 = r0.buf
            r5.getByte()
            com.jcraft.jsch.Buffer r5 = r0.buf
            byte[] r5 = r5.getString()
            com.jcraft.jsch.Buffer r6 = r0.buf
            r6.getString()
            java.lang.String r5 = com.jcraft.jsch.Util.byte2str(r5)
            com.jcraft.jsch.UserInfo r6 = r0.userinfo
            if (r6 == 0) goto L_0x0091
            r6.showMessage(r5)
            goto L_0x0091
        L_0x00ce:
            r6 = 51
            if (r5 != r6) goto L_0x010d
            com.jcraft.jsch.Buffer r5 = r0.buf
            r5.getInt()
            com.jcraft.jsch.Buffer r5 = r0.buf
            r5.getByte()
            com.jcraft.jsch.Buffer r5 = r0.buf
            r5.getByte()
            com.jcraft.jsch.Buffer r5 = r0.buf
            byte[] r5 = r5.getString()
            com.jcraft.jsch.Buffer r6 = r0.buf
            int r6 = r6.getByte()
            if (r6 != 0) goto L_0x0103
            if (r4 == 0) goto L_0x00f2
            return r3
        L_0x00f2:
            int r4 = r1.auth_failures
            int r4 = r4 + r12
            r1.auth_failures = r4
            if (r14 != 0) goto L_0x00fd
            r4 = r13
            r5 = r14
            goto L_0x004e
        L_0x00fd:
            com.jcraft.jsch.JSchAuthCancelException r1 = new com.jcraft.jsch.JSchAuthCancelException
            r1.<init>(r11)
            throw r1
        L_0x0103:
            com.jcraft.jsch.JSchPartialAuthException r1 = new com.jcraft.jsch.JSchPartialAuthException
            java.lang.String r2 = com.jcraft.jsch.Util.byte2str(r5)
            r1.<init>(r2)
            throw r1
        L_0x010d:
            r4 = 60
            if (r5 != r4) goto L_0x01fe
            com.jcraft.jsch.Buffer r4 = r0.buf
            r4.getInt()
            com.jcraft.jsch.Buffer r4 = r0.buf
            r4.getByte()
            com.jcraft.jsch.Buffer r4 = r0.buf
            r4.getByte()
            com.jcraft.jsch.Buffer r4 = r0.buf
            byte[] r4 = r4.getString()
            java.lang.String r6 = com.jcraft.jsch.Util.byte2str(r4)
            com.jcraft.jsch.Buffer r4 = r0.buf
            byte[] r4 = r4.getString()
            java.lang.String r7 = com.jcraft.jsch.Util.byte2str(r4)
            com.jcraft.jsch.Buffer r4 = r0.buf
            byte[] r4 = r4.getString()
            com.jcraft.jsch.Util.byte2str(r4)
            com.jcraft.jsch.Buffer r4 = r0.buf
            int r15 = r4.getInt()
            java.lang.String[] r8 = new java.lang.String[r15]
            boolean[] r9 = new boolean[r15]
            r4 = r3
        L_0x0148:
            if (r4 >= r15) goto L_0x0166
            com.jcraft.jsch.Buffer r5 = r0.buf
            byte[] r5 = r5.getString()
            java.lang.String r5 = com.jcraft.jsch.Util.byte2str(r5)
            r8[r4] = r5
            com.jcraft.jsch.Buffer r5 = r0.buf
            int r5 = r5.getByte()
            if (r5 == 0) goto L_0x0160
            r5 = r12
            goto L_0x0161
        L_0x0160:
            r5 = r3
        L_0x0161:
            r9[r4] = r5
            int r4 = r4 + 1
            goto L_0x0148
        L_0x0166:
            r16 = 0
            if (r13 == 0) goto L_0x0185
            if (r15 != r12) goto L_0x0185
            boolean r4 = r9[r3]
            if (r4 != 0) goto L_0x0185
            r4 = r8[r3]
            java.lang.String r4 = r4.toLowerCase()
            java.lang.String r5 = "password:"
            int r4 = r4.indexOf(r5)
            if (r4 < 0) goto L_0x0185
            byte[][] r4 = new byte[r12][]
            r4[r3] = r13
            r13 = r16
            goto L_0x01b6
        L_0x0185:
            if (r15 > 0) goto L_0x0193
            int r4 = r6.length()
            if (r4 > 0) goto L_0x0193
            int r4 = r7.length()
            if (r4 <= 0) goto L_0x01b4
        L_0x0193:
            com.jcraft.jsch.UserInfo r4 = r0.userinfo
            if (r4 == 0) goto L_0x01b4
            com.jcraft.jsch.UIKeyboardInteractive r4 = (com.jcraft.jsch.UIKeyboardInteractive) r4
            r5 = r2
            java.lang.String[] r4 = r4.promptKeyboardInteractive(r5, r6, r7, r8, r9)
            if (r4 == 0) goto L_0x01b4
            int r5 = r4.length
            byte[][] r5 = new byte[r5][]
            r6 = r3
        L_0x01a4:
            int r7 = r4.length
            if (r6 >= r7) goto L_0x01b2
            r7 = r4[r6]
            byte[] r7 = com.jcraft.jsch.Util.str2byte(r7)
            r5[r6] = r7
            int r6 = r6 + 1
            goto L_0x01a4
        L_0x01b2:
            r4 = r5
            goto L_0x01b6
        L_0x01b4:
            r4 = r16
        L_0x01b6:
            com.jcraft.jsch.Packet r5 = r0.packet
            r5.reset()
            com.jcraft.jsch.Buffer r5 = r0.buf
            r6 = 61
            r5.putByte((byte) r6)
            if (r15 <= 0) goto L_0x01e4
            if (r4 == 0) goto L_0x01c9
            int r5 = r4.length
            if (r15 == r5) goto L_0x01e4
        L_0x01c9:
            com.jcraft.jsch.Buffer r5 = r0.buf
            if (r4 != 0) goto L_0x01dd
            r5.putInt(r15)
            r5 = r3
        L_0x01d1:
            if (r5 >= r15) goto L_0x01e0
            com.jcraft.jsch.Buffer r6 = r0.buf
            byte[] r7 = com.jcraft.jsch.Util.empty
            r6.putString(r7)
            int r5 = r5 + 1
            goto L_0x01d1
        L_0x01dd:
            r5.putInt(r3)
        L_0x01e0:
            if (r4 != 0) goto L_0x01f6
            r14 = r12
            goto L_0x01f6
        L_0x01e4:
            com.jcraft.jsch.Buffer r5 = r0.buf
            r5.putInt(r15)
            r5 = r3
        L_0x01ea:
            if (r5 >= r15) goto L_0x01f6
            com.jcraft.jsch.Buffer r6 = r0.buf
            r7 = r4[r5]
            r6.putString(r7)
            int r5 = r5 + 1
            goto L_0x01ea
        L_0x01f6:
            com.jcraft.jsch.Packet r4 = r0.packet
            r1.write(r4)
            r4 = r3
            goto L_0x0091
        L_0x01fe:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jcraft.jsch.UserAuthKeyboardInteractive.start(com.jcraft.jsch.Session):boolean");
    }
}
