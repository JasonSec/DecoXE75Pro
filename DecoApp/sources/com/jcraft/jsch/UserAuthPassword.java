package com.jcraft.jsch;

class UserAuthPassword extends UserAuth {
    private final int SSH_MSG_USERAUTH_PASSWD_CHANGEREQ = 60;

    UserAuthPassword() {
    }

    /* JADX WARNING: Code restructure failed: missing block: B:44:0x0104, code lost:
        if (r2 != 60) goto L_0x0193;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x0106, code lost:
        r14.buf.getInt();
        r14.buf.getByte();
        r14.buf.getByte();
        r2 = r14.buf.getString();
        r14.buf.getString();
        r3 = r14.userinfo;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x0122, code lost:
        if (r3 == null) goto L_0x0186;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x0126, code lost:
        if ((r3 instanceof com.jcraft.jsch.UIKeyboardInteractive) != false) goto L_0x0129;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x0129, code lost:
        r5 = com.jcraft.jsch.Util.byte2str(r2);
        r2 = ((com.jcraft.jsch.UIKeyboardInteractive) r3).promptKeyboardInteractive(r8, "Password Change Required", r5, new java.lang.String[]{"New Password: "}, new boolean[]{false});
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x0141, code lost:
        if (r2 == null) goto L_0x0180;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x0185, code lost:
        throw new com.jcraft.jsch.JSchAuthCancelException(com.tplink.tpm5.component.analysis.bean.CaptivePortalAnalysisBean.AuthenticationType.PASSWORD);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x0195, code lost:
        if (r2 != 51) goto L_0x01cb;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:?, code lost:
        r14.buf.getInt();
        r14.buf.getByte();
        r14.buf.getByte();
        r2 = r14.buf.getString();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:0x01b2, code lost:
        if (r14.buf.getByte() != 0) goto L_0x01c1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x01b4, code lost:
        r15.auth_failures++;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x01b9, code lost:
        if (r1 == null) goto L_0x003c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:0x01bb, code lost:
        com.jcraft.jsch.Util.bzero(r1);
        r1 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:69:0x01ca, code lost:
        throw new com.jcraft.jsch.JSchPartialAuthException(com.jcraft.jsch.Util.byte2str(r2));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:0x01cb, code lost:
        if (r1 == null) goto L_0x01d0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:71:0x01cd, code lost:
        com.jcraft.jsch.Util.bzero(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:0x01d0, code lost:
        return false;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean start(com.jcraft.jsch.Session r15) throws java.lang.Exception {
        /*
            r14 = this;
            java.lang.String r0 = "ssh-connection"
            super.start(r15)
            byte[] r1 = r15.password
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = r14.username
            r2.append(r3)
            java.lang.String r3 = "@"
            r2.append(r3)
            java.lang.String r3 = r15.host
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            int r3 = r15.port
            r4 = 22
            if (r3 == r4) goto L_0x003b
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r2)
            java.lang.String r2 = ":"
            r3.append(r2)
            int r2 = r15.port
            r3.append(r2)
            java.lang.String r2 = r3.toString()
        L_0x003b:
            r8 = r2
        L_0x003c:
            int r2 = r15.auth_failures     // Catch:{ all -> 0x01d1 }
            int r3 = r15.max_auth_tries     // Catch:{ all -> 0x01d1 }
            r9 = 0
            if (r2 < r3) goto L_0x0049
            if (r1 == 0) goto L_0x0048
            com.jcraft.jsch.Util.bzero(r1)
        L_0x0048:
            return r9
        L_0x0049:
            java.lang.String r10 = "password"
            if (r1 != 0) goto L_0x0087
            com.jcraft.jsch.UserInfo r2 = r14.userinfo     // Catch:{ all -> 0x01d1 }
            if (r2 != 0) goto L_0x0057
            if (r1 == 0) goto L_0x0056
            com.jcraft.jsch.Util.bzero(r1)
        L_0x0056:
            return r9
        L_0x0057:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x01d1 }
            r3.<init>()     // Catch:{ all -> 0x01d1 }
            java.lang.String r4 = "Password for "
            r3.append(r4)     // Catch:{ all -> 0x01d1 }
            r3.append(r8)     // Catch:{ all -> 0x01d1 }
            java.lang.String r3 = r3.toString()     // Catch:{ all -> 0x01d1 }
            boolean r2 = r2.promptPassword(r3)     // Catch:{ all -> 0x01d1 }
            if (r2 == 0) goto L_0x0081
            com.jcraft.jsch.UserInfo r2 = r14.userinfo     // Catch:{ all -> 0x01d1 }
            java.lang.String r2 = r2.getPassword()     // Catch:{ all -> 0x01d1 }
            if (r2 == 0) goto L_0x007b
            byte[] r1 = com.jcraft.jsch.Util.str2byte(r2)     // Catch:{ all -> 0x01d1 }
            goto L_0x0087
        L_0x007b:
            com.jcraft.jsch.JSchAuthCancelException r15 = new com.jcraft.jsch.JSchAuthCancelException     // Catch:{ all -> 0x01d1 }
            r15.<init>(r10)     // Catch:{ all -> 0x01d1 }
            throw r15     // Catch:{ all -> 0x01d1 }
        L_0x0081:
            com.jcraft.jsch.JSchAuthCancelException r15 = new com.jcraft.jsch.JSchAuthCancelException     // Catch:{ all -> 0x01d1 }
            r15.<init>(r10)     // Catch:{ all -> 0x01d1 }
            throw r15     // Catch:{ all -> 0x01d1 }
        L_0x0087:
            java.lang.String r2 = r14.username     // Catch:{ all -> 0x01d1 }
            byte[] r11 = com.jcraft.jsch.Util.str2byte(r2)     // Catch:{ all -> 0x01d1 }
            com.jcraft.jsch.Packet r2 = r14.packet     // Catch:{ all -> 0x01d1 }
            r2.reset()     // Catch:{ all -> 0x01d1 }
            com.jcraft.jsch.Buffer r2 = r14.buf     // Catch:{ all -> 0x01d1 }
            r12 = 50
            r2.putByte((byte) r12)     // Catch:{ all -> 0x01d1 }
            com.jcraft.jsch.Buffer r2 = r14.buf     // Catch:{ all -> 0x01d1 }
            r2.putString(r11)     // Catch:{ all -> 0x01d1 }
            com.jcraft.jsch.Buffer r2 = r14.buf     // Catch:{ all -> 0x01d1 }
            byte[] r3 = com.jcraft.jsch.Util.str2byte(r0)     // Catch:{ all -> 0x01d1 }
            r2.putString(r3)     // Catch:{ all -> 0x01d1 }
            com.jcraft.jsch.Buffer r2 = r14.buf     // Catch:{ all -> 0x01d1 }
            byte[] r3 = com.jcraft.jsch.Util.str2byte(r10)     // Catch:{ all -> 0x01d1 }
            r2.putString(r3)     // Catch:{ all -> 0x01d1 }
            com.jcraft.jsch.Buffer r2 = r14.buf     // Catch:{ all -> 0x01d1 }
            r2.putByte((byte) r9)     // Catch:{ all -> 0x01d1 }
            com.jcraft.jsch.Buffer r2 = r14.buf     // Catch:{ all -> 0x01d1 }
            r2.putString(r1)     // Catch:{ all -> 0x01d1 }
            com.jcraft.jsch.Packet r2 = r14.packet     // Catch:{ all -> 0x01d1 }
        L_0x00bc:
            r15.write(r2)     // Catch:{ all -> 0x01d1 }
        L_0x00bf:
            com.jcraft.jsch.Buffer r2 = r14.buf     // Catch:{ all -> 0x01d1 }
            com.jcraft.jsch.Buffer r2 = r15.read(r2)     // Catch:{ all -> 0x01d1 }
            r14.buf = r2     // Catch:{ all -> 0x01d1 }
            byte r2 = r2.getCommand()     // Catch:{ all -> 0x01d1 }
            r2 = r2 & 255(0xff, float:3.57E-43)
            r3 = 52
            r13 = 1
            if (r2 != r3) goto L_0x00d8
            if (r1 == 0) goto L_0x00d7
            com.jcraft.jsch.Util.bzero(r1)
        L_0x00d7:
            return r13
        L_0x00d8:
            r3 = 53
            if (r2 != r3) goto L_0x0102
            com.jcraft.jsch.Buffer r2 = r14.buf     // Catch:{ all -> 0x01d1 }
            r2.getInt()     // Catch:{ all -> 0x01d1 }
            com.jcraft.jsch.Buffer r2 = r14.buf     // Catch:{ all -> 0x01d1 }
            r2.getByte()     // Catch:{ all -> 0x01d1 }
            com.jcraft.jsch.Buffer r2 = r14.buf     // Catch:{ all -> 0x01d1 }
            r2.getByte()     // Catch:{ all -> 0x01d1 }
            com.jcraft.jsch.Buffer r2 = r14.buf     // Catch:{ all -> 0x01d1 }
            byte[] r2 = r2.getString()     // Catch:{ all -> 0x01d1 }
            com.jcraft.jsch.Buffer r3 = r14.buf     // Catch:{ all -> 0x01d1 }
            r3.getString()     // Catch:{ all -> 0x01d1 }
            java.lang.String r2 = com.jcraft.jsch.Util.byte2str(r2)     // Catch:{ all -> 0x01d1 }
            com.jcraft.jsch.UserInfo r3 = r14.userinfo     // Catch:{ all -> 0x01d1 }
            if (r3 == 0) goto L_0x00bf
            r3.showMessage(r2)     // Catch:{ all -> 0x01d1 }
            goto L_0x00bf
        L_0x0102:
            r3 = 60
            if (r2 != r3) goto L_0x0193
            com.jcraft.jsch.Buffer r2 = r14.buf     // Catch:{ all -> 0x01d1 }
            r2.getInt()     // Catch:{ all -> 0x01d1 }
            com.jcraft.jsch.Buffer r2 = r14.buf     // Catch:{ all -> 0x01d1 }
            r2.getByte()     // Catch:{ all -> 0x01d1 }
            com.jcraft.jsch.Buffer r2 = r14.buf     // Catch:{ all -> 0x01d1 }
            r2.getByte()     // Catch:{ all -> 0x01d1 }
            com.jcraft.jsch.Buffer r2 = r14.buf     // Catch:{ all -> 0x01d1 }
            byte[] r2 = r2.getString()     // Catch:{ all -> 0x01d1 }
            com.jcraft.jsch.Buffer r3 = r14.buf     // Catch:{ all -> 0x01d1 }
            r3.getString()     // Catch:{ all -> 0x01d1 }
            com.jcraft.jsch.UserInfo r3 = r14.userinfo     // Catch:{ all -> 0x01d1 }
            if (r3 == 0) goto L_0x0186
            boolean r4 = r3 instanceof com.jcraft.jsch.UIKeyboardInteractive     // Catch:{ all -> 0x01d1 }
            if (r4 != 0) goto L_0x0129
            goto L_0x0186
        L_0x0129:
            com.jcraft.jsch.UIKeyboardInteractive r3 = (com.jcraft.jsch.UIKeyboardInteractive) r3     // Catch:{ all -> 0x01d1 }
            java.lang.String r4 = "Password Change Required"
            java.lang.String r5 = "New Password: "
            java.lang.String[] r6 = new java.lang.String[]{r5}     // Catch:{ all -> 0x01d1 }
            boolean[] r7 = new boolean[r13]     // Catch:{ all -> 0x01d1 }
            r7[r9] = r9     // Catch:{ all -> 0x01d1 }
            java.lang.String r5 = com.jcraft.jsch.Util.byte2str(r2)     // Catch:{ all -> 0x01d1 }
            r2 = r3
            r3 = r8
            java.lang.String[] r2 = r2.promptKeyboardInteractive(r3, r4, r5, r6, r7)     // Catch:{ all -> 0x01d1 }
            if (r2 == 0) goto L_0x0180
            r2 = r2[r9]     // Catch:{ all -> 0x01d1 }
            byte[] r2 = com.jcraft.jsch.Util.str2byte(r2)     // Catch:{ all -> 0x01d1 }
            com.jcraft.jsch.Packet r3 = r14.packet     // Catch:{ all -> 0x01d1 }
            r3.reset()     // Catch:{ all -> 0x01d1 }
            com.jcraft.jsch.Buffer r3 = r14.buf     // Catch:{ all -> 0x01d1 }
            r3.putByte((byte) r12)     // Catch:{ all -> 0x01d1 }
            com.jcraft.jsch.Buffer r3 = r14.buf     // Catch:{ all -> 0x01d1 }
            r3.putString(r11)     // Catch:{ all -> 0x01d1 }
            com.jcraft.jsch.Buffer r3 = r14.buf     // Catch:{ all -> 0x01d1 }
            byte[] r4 = com.jcraft.jsch.Util.str2byte(r0)     // Catch:{ all -> 0x01d1 }
            r3.putString(r4)     // Catch:{ all -> 0x01d1 }
            com.jcraft.jsch.Buffer r3 = r14.buf     // Catch:{ all -> 0x01d1 }
            byte[] r4 = com.jcraft.jsch.Util.str2byte(r10)     // Catch:{ all -> 0x01d1 }
            r3.putString(r4)     // Catch:{ all -> 0x01d1 }
            com.jcraft.jsch.Buffer r3 = r14.buf     // Catch:{ all -> 0x01d1 }
            r3.putByte((byte) r13)     // Catch:{ all -> 0x01d1 }
            com.jcraft.jsch.Buffer r3 = r14.buf     // Catch:{ all -> 0x01d1 }
            r3.putString(r1)     // Catch:{ all -> 0x01d1 }
            com.jcraft.jsch.Buffer r3 = r14.buf     // Catch:{ all -> 0x01d1 }
            r3.putString(r2)     // Catch:{ all -> 0x01d1 }
            com.jcraft.jsch.Util.bzero(r2)     // Catch:{ all -> 0x01d1 }
            com.jcraft.jsch.Packet r2 = r14.packet     // Catch:{ all -> 0x01d1 }
            goto L_0x00bc
        L_0x0180:
            com.jcraft.jsch.JSchAuthCancelException r15 = new com.jcraft.jsch.JSchAuthCancelException     // Catch:{ all -> 0x01d1 }
            r15.<init>(r10)     // Catch:{ all -> 0x01d1 }
            throw r15     // Catch:{ all -> 0x01d1 }
        L_0x0186:
            if (r3 == 0) goto L_0x018d
            java.lang.String r15 = "Password must be changed."
            r3.showMessage(r15)     // Catch:{ all -> 0x01d1 }
        L_0x018d:
            if (r1 == 0) goto L_0x0192
            com.jcraft.jsch.Util.bzero(r1)
        L_0x0192:
            return r9
        L_0x0193:
            r3 = 51
            if (r2 != r3) goto L_0x01cb
            com.jcraft.jsch.Buffer r2 = r14.buf     // Catch:{ all -> 0x01d1 }
            r2.getInt()     // Catch:{ all -> 0x01d1 }
            com.jcraft.jsch.Buffer r2 = r14.buf     // Catch:{ all -> 0x01d1 }
            r2.getByte()     // Catch:{ all -> 0x01d1 }
            com.jcraft.jsch.Buffer r2 = r14.buf     // Catch:{ all -> 0x01d1 }
            r2.getByte()     // Catch:{ all -> 0x01d1 }
            com.jcraft.jsch.Buffer r2 = r14.buf     // Catch:{ all -> 0x01d1 }
            byte[] r2 = r2.getString()     // Catch:{ all -> 0x01d1 }
            com.jcraft.jsch.Buffer r3 = r14.buf     // Catch:{ all -> 0x01d1 }
            int r3 = r3.getByte()     // Catch:{ all -> 0x01d1 }
            if (r3 != 0) goto L_0x01c1
            int r2 = r15.auth_failures     // Catch:{ all -> 0x01d1 }
            int r2 = r2 + r13
            r15.auth_failures = r2     // Catch:{ all -> 0x01d1 }
            if (r1 == 0) goto L_0x003c
            com.jcraft.jsch.Util.bzero(r1)     // Catch:{ all -> 0x01d1 }
            r1 = 0
            goto L_0x003c
        L_0x01c1:
            com.jcraft.jsch.JSchPartialAuthException r15 = new com.jcraft.jsch.JSchPartialAuthException     // Catch:{ all -> 0x01d1 }
            java.lang.String r0 = com.jcraft.jsch.Util.byte2str(r2)     // Catch:{ all -> 0x01d1 }
            r15.<init>(r0)     // Catch:{ all -> 0x01d1 }
            throw r15     // Catch:{ all -> 0x01d1 }
        L_0x01cb:
            if (r1 == 0) goto L_0x01d0
            com.jcraft.jsch.Util.bzero(r1)
        L_0x01d0:
            return r9
        L_0x01d1:
            r15 = move-exception
            if (r1 == 0) goto L_0x01d7
            com.jcraft.jsch.Util.bzero(r1)
        L_0x01d7:
            throw r15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jcraft.jsch.UserAuthPassword.start(com.jcraft.jsch.Session):boolean");
    }
}
