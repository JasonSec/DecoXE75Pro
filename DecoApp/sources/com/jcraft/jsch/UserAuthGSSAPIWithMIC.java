package com.jcraft.jsch;

import jcifs.internal.smb1.c;

public class UserAuthGSSAPIWithMIC extends UserAuth {
    private static final int SSH_MSG_USERAUTH_GSSAPI_ERROR = 64;
    private static final int SSH_MSG_USERAUTH_GSSAPI_ERRTOK = 65;
    private static final int SSH_MSG_USERAUTH_GSSAPI_EXCHANGE_COMPLETE = 63;
    private static final int SSH_MSG_USERAUTH_GSSAPI_MIC = 66;
    private static final int SSH_MSG_USERAUTH_GSSAPI_RESPONSE = 60;
    private static final int SSH_MSG_USERAUTH_GSSAPI_TOKEN = 61;
    private static final String[] supported_method = {"gssapi-with-mic.krb5"};
    private static final byte[][] supported_oid = {new byte[]{6, 9, c.f91085d1, -122, 72, -122, -9, 18, 1, 2, 2}};

    /* JADX WARNING: No exception handlers in catch block: Catch:{  } */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean start(com.jcraft.jsch.Session r11) throws java.lang.Exception {
        /*
            r10 = this;
            super.start(r11)
            java.lang.String r0 = r10.username
            byte[] r0 = com.jcraft.jsch.Util.str2byte(r0)
            com.jcraft.jsch.Packet r1 = r10.packet
            r1.reset()
            com.jcraft.jsch.Buffer r1 = r10.buf
            r2 = 50
            r1.putByte((byte) r2)
            com.jcraft.jsch.Buffer r1 = r10.buf
            r1.putString(r0)
            com.jcraft.jsch.Buffer r1 = r10.buf
            java.lang.String r3 = "ssh-connection"
            byte[] r4 = com.jcraft.jsch.Util.str2byte(r3)
            r1.putString(r4)
            com.jcraft.jsch.Buffer r1 = r10.buf
            java.lang.String r4 = "gssapi-with-mic"
            byte[] r5 = com.jcraft.jsch.Util.str2byte(r4)
            r1.putString(r5)
            com.jcraft.jsch.Buffer r1 = r10.buf
            byte[][] r5 = supported_oid
            int r5 = r5.length
            r1.putInt(r5)
            r1 = 0
            r5 = r1
        L_0x003a:
            byte[][] r6 = supported_oid
            int r7 = r6.length
            if (r5 >= r7) goto L_0x0049
            com.jcraft.jsch.Buffer r7 = r10.buf
            r6 = r6[r5]
            r7.putString(r6)
            int r5 = r5 + 1
            goto L_0x003a
        L_0x0049:
            com.jcraft.jsch.Packet r5 = r10.packet
            r11.write(r5)
        L_0x004e:
            com.jcraft.jsch.Buffer r5 = r10.buf
            com.jcraft.jsch.Buffer r5 = r11.read(r5)
            r10.buf = r5
            byte r5 = r5.getCommand()
            r5 = r5 & 255(0xff, float:3.57E-43)
            r6 = 51
            if (r5 != r6) goto L_0x0061
            return r1
        L_0x0061:
            r7 = 60
            if (r5 != r7) goto L_0x0199
            com.jcraft.jsch.Buffer r5 = r10.buf
            r5.getInt()
            com.jcraft.jsch.Buffer r5 = r10.buf
            r5.getByte()
            com.jcraft.jsch.Buffer r5 = r10.buf
            r5.getByte()
            com.jcraft.jsch.Buffer r5 = r10.buf
            byte[] r5 = r5.getString()
            r7 = r1
        L_0x007b:
            byte[][] r8 = supported_oid
            int r9 = r8.length
            if (r7 >= r9) goto L_0x0090
            r8 = r8[r7]
            boolean r8 = com.jcraft.jsch.Util.array_equals(r5, r8)
            if (r8 == 0) goto L_0x008d
            java.lang.String[] r5 = supported_method
            r5 = r5[r7]
            goto L_0x0091
        L_0x008d:
            int r7 = r7 + 1
            goto L_0x007b
        L_0x0090:
            r5 = 0
        L_0x0091:
            if (r5 != 0) goto L_0x0094
            return r1
        L_0x0094:
            java.lang.String r5 = r11.getConfig(r5)     // Catch:{ Exception -> 0x0198 }
            java.lang.Class r5 = java.lang.Class.forName(r5)     // Catch:{ Exception -> 0x0198 }
            java.lang.Object r5 = r5.newInstance()     // Catch:{ Exception -> 0x0198 }
            com.jcraft.jsch.GSSContext r5 = (com.jcraft.jsch.GSSContext) r5     // Catch:{ Exception -> 0x0198 }
            java.lang.String r7 = r10.username     // Catch:{  }
            java.lang.String r8 = r11.host     // Catch:{  }
            r5.create(r7, r8)     // Catch:{  }
            byte[] r7 = new byte[r1]
        L_0x00ab:
            boolean r8 = r5.isEstablished()
            if (r8 != 0) goto L_0x0114
            int r8 = r7.length     // Catch:{ JSchException -> 0x0113 }
            byte[] r7 = r5.init(r7, r1, r8)     // Catch:{ JSchException -> 0x0113 }
            if (r7 == 0) goto L_0x00ce
            com.jcraft.jsch.Packet r8 = r10.packet
            r8.reset()
            com.jcraft.jsch.Buffer r8 = r10.buf
            r9 = 61
            r8.putByte((byte) r9)
            com.jcraft.jsch.Buffer r8 = r10.buf
            r8.putString(r7)
            com.jcraft.jsch.Packet r8 = r10.packet
            r11.write(r8)
        L_0x00ce:
            boolean r8 = r5.isEstablished()
            if (r8 != 0) goto L_0x00ab
            com.jcraft.jsch.Buffer r7 = r10.buf
            com.jcraft.jsch.Buffer r7 = r11.read(r7)
            r10.buf = r7
            byte r7 = r7.getCommand()
            r7 = r7 & 255(0xff, float:3.57E-43)
            r8 = 64
            if (r7 != r8) goto L_0x00f5
        L_0x00e6:
            com.jcraft.jsch.Buffer r7 = r10.buf
            com.jcraft.jsch.Buffer r7 = r11.read(r7)
            r10.buf = r7
            byte r7 = r7.getCommand()
            r7 = r7 & 255(0xff, float:3.57E-43)
            goto L_0x00fa
        L_0x00f5:
            r8 = 65
            if (r7 != r8) goto L_0x00fa
            goto L_0x00e6
        L_0x00fa:
            if (r7 != r6) goto L_0x00fd
            return r1
        L_0x00fd:
            com.jcraft.jsch.Buffer r7 = r10.buf
            r7.getInt()
            com.jcraft.jsch.Buffer r7 = r10.buf
            r7.getByte()
            com.jcraft.jsch.Buffer r7 = r10.buf
            r7.getByte()
            com.jcraft.jsch.Buffer r7 = r10.buf
            byte[] r7 = r7.getString()
            goto L_0x00ab
        L_0x0113:
            return r1
        L_0x0114:
            com.jcraft.jsch.Buffer r7 = new com.jcraft.jsch.Buffer
            r7.<init>()
            byte[] r8 = r11.getSessionId()
            r7.putString(r8)
            r7.putByte((byte) r2)
            r7.putString(r0)
            byte[] r0 = com.jcraft.jsch.Util.str2byte(r3)
            r7.putString(r0)
            byte[] r0 = com.jcraft.jsch.Util.str2byte(r4)
            r7.putString(r0)
            byte[] r0 = r7.buffer
            int r2 = r7.getLength()
            byte[] r0 = r5.getMIC(r0, r1, r2)
            if (r0 != 0) goto L_0x0141
            return r1
        L_0x0141:
            com.jcraft.jsch.Packet r2 = r10.packet
            r2.reset()
            com.jcraft.jsch.Buffer r2 = r10.buf
            r3 = 66
            r2.putByte((byte) r3)
            com.jcraft.jsch.Buffer r2 = r10.buf
            r2.putString(r0)
            com.jcraft.jsch.Packet r0 = r10.packet
            r11.write(r0)
            r5.dispose()
            com.jcraft.jsch.Buffer r0 = r10.buf
            com.jcraft.jsch.Buffer r11 = r11.read(r0)
            r10.buf = r11
            byte r11 = r11.getCommand()
            r11 = r11 & 255(0xff, float:3.57E-43)
            r0 = 52
            if (r11 != r0) goto L_0x016e
            r11 = 1
            return r11
        L_0x016e:
            if (r11 != r6) goto L_0x0198
            com.jcraft.jsch.Buffer r11 = r10.buf
            r11.getInt()
            com.jcraft.jsch.Buffer r11 = r10.buf
            r11.getByte()
            com.jcraft.jsch.Buffer r11 = r10.buf
            r11.getByte()
            com.jcraft.jsch.Buffer r11 = r10.buf
            byte[] r11 = r11.getString()
            com.jcraft.jsch.Buffer r0 = r10.buf
            int r0 = r0.getByte()
            if (r0 != 0) goto L_0x018e
            goto L_0x0198
        L_0x018e:
            com.jcraft.jsch.JSchPartialAuthException r0 = new com.jcraft.jsch.JSchPartialAuthException
            java.lang.String r11 = com.jcraft.jsch.Util.byte2str(r11)
            r0.<init>(r11)
            throw r0
        L_0x0198:
            return r1
        L_0x0199:
            r6 = 53
            if (r5 != r6) goto L_0x01c4
            com.jcraft.jsch.Buffer r5 = r10.buf
            r5.getInt()
            com.jcraft.jsch.Buffer r5 = r10.buf
            r5.getByte()
            com.jcraft.jsch.Buffer r5 = r10.buf
            r5.getByte()
            com.jcraft.jsch.Buffer r5 = r10.buf
            byte[] r5 = r5.getString()
            com.jcraft.jsch.Buffer r6 = r10.buf
            r6.getString()
            java.lang.String r5 = com.jcraft.jsch.Util.byte2str(r5)
            com.jcraft.jsch.UserInfo r6 = r10.userinfo
            if (r6 == 0) goto L_0x004e
            r6.showMessage(r5)
            goto L_0x004e
        L_0x01c4:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jcraft.jsch.UserAuthGSSAPIWithMIC.start(com.jcraft.jsch.Session):boolean");
    }
}
