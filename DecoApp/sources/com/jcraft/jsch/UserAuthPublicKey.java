package com.jcraft.jsch;

class UserAuthPublicKey extends UserAuth {
    UserAuthPublicKey() {
    }

    /* JADX WARNING: Code restructure failed: missing block: B:87:0x0244, code lost:
        return false;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean start(com.jcraft.jsch.Session r18) throws java.lang.Exception {
        /*
            r17 = this;
            r1 = r17
            r0 = r18
            super.start(r18)
            com.jcraft.jsch.IdentityRepository r2 = r18.getIdentityRepository()
            java.util.Vector r2 = r2.getIdentities()
            monitor-enter(r2)
            int r3 = r2.size()     // Catch:{ all -> 0x0245 }
            r4 = 0
            if (r3 > 0) goto L_0x0019
            monitor-exit(r2)     // Catch:{ all -> 0x0245 }
            return r4
        L_0x0019:
            java.lang.String r3 = r1.username     // Catch:{ all -> 0x0245 }
            byte[] r3 = com.jcraft.jsch.Util.str2byte(r3)     // Catch:{ all -> 0x0245 }
            r5 = r4
        L_0x0020:
            int r6 = r2.size()     // Catch:{ all -> 0x0245 }
            if (r5 >= r6) goto L_0x0243
            int r6 = r0.auth_failures     // Catch:{ all -> 0x0245 }
            int r7 = r0.max_auth_tries     // Catch:{ all -> 0x0245 }
            if (r6 < r7) goto L_0x002e
            monitor-exit(r2)     // Catch:{ all -> 0x0245 }
            return r4
        L_0x002e:
            java.lang.Object r6 = r2.elementAt(r5)     // Catch:{ all -> 0x0245 }
            com.jcraft.jsch.Identity r6 = (com.jcraft.jsch.Identity) r6     // Catch:{ all -> 0x0245 }
            byte[] r7 = r6.getPublicKeyBlob()     // Catch:{ all -> 0x0245 }
            r8 = 53
            r9 = 51
            r10 = 50
            if (r7 == 0) goto L_0x00c3
            com.jcraft.jsch.Packet r11 = r1.packet     // Catch:{ all -> 0x0245 }
            r11.reset()     // Catch:{ all -> 0x0245 }
            com.jcraft.jsch.Buffer r11 = r1.buf     // Catch:{ all -> 0x0245 }
            r11.putByte((byte) r10)     // Catch:{ all -> 0x0245 }
            com.jcraft.jsch.Buffer r11 = r1.buf     // Catch:{ all -> 0x0245 }
            r11.putString(r3)     // Catch:{ all -> 0x0245 }
            com.jcraft.jsch.Buffer r11 = r1.buf     // Catch:{ all -> 0x0245 }
            java.lang.String r12 = "ssh-connection"
            byte[] r12 = com.jcraft.jsch.Util.str2byte(r12)     // Catch:{ all -> 0x0245 }
            r11.putString(r12)     // Catch:{ all -> 0x0245 }
            com.jcraft.jsch.Buffer r11 = r1.buf     // Catch:{ all -> 0x0245 }
            java.lang.String r12 = "publickey"
            byte[] r12 = com.jcraft.jsch.Util.str2byte(r12)     // Catch:{ all -> 0x0245 }
            r11.putString(r12)     // Catch:{ all -> 0x0245 }
            com.jcraft.jsch.Buffer r11 = r1.buf     // Catch:{ all -> 0x0245 }
            r11.putByte((byte) r4)     // Catch:{ all -> 0x0245 }
            com.jcraft.jsch.Buffer r11 = r1.buf     // Catch:{ all -> 0x0245 }
            java.lang.String r12 = r6.getAlgName()     // Catch:{ all -> 0x0245 }
            byte[] r12 = com.jcraft.jsch.Util.str2byte(r12)     // Catch:{ all -> 0x0245 }
            r11.putString(r12)     // Catch:{ all -> 0x0245 }
            com.jcraft.jsch.Buffer r11 = r1.buf     // Catch:{ all -> 0x0245 }
            r11.putString(r7)     // Catch:{ all -> 0x0245 }
            com.jcraft.jsch.Packet r11 = r1.packet     // Catch:{ all -> 0x0245 }
            r0.write(r11)     // Catch:{ all -> 0x0245 }
        L_0x0081:
            com.jcraft.jsch.Buffer r11 = r1.buf     // Catch:{ all -> 0x0245 }
            com.jcraft.jsch.Buffer r11 = r0.read(r11)     // Catch:{ all -> 0x0245 }
            r1.buf = r11     // Catch:{ all -> 0x0245 }
            byte r11 = r11.getCommand()     // Catch:{ all -> 0x0245 }
            r11 = r11 & 255(0xff, float:3.57E-43)
            r12 = 60
            if (r11 != r12) goto L_0x0094
            goto L_0x00bf
        L_0x0094:
            if (r11 != r9) goto L_0x0097
            goto L_0x00bf
        L_0x0097:
            if (r11 != r8) goto L_0x00bf
            com.jcraft.jsch.Buffer r11 = r1.buf     // Catch:{ all -> 0x0245 }
            r11.getInt()     // Catch:{ all -> 0x0245 }
            com.jcraft.jsch.Buffer r11 = r1.buf     // Catch:{ all -> 0x0245 }
            r11.getByte()     // Catch:{ all -> 0x0245 }
            com.jcraft.jsch.Buffer r11 = r1.buf     // Catch:{ all -> 0x0245 }
            r11.getByte()     // Catch:{ all -> 0x0245 }
            com.jcraft.jsch.Buffer r11 = r1.buf     // Catch:{ all -> 0x0245 }
            byte[] r11 = r11.getString()     // Catch:{ all -> 0x0245 }
            com.jcraft.jsch.Buffer r12 = r1.buf     // Catch:{ all -> 0x0245 }
            r12.getString()     // Catch:{ all -> 0x0245 }
            java.lang.String r11 = com.jcraft.jsch.Util.byte2str(r11)     // Catch:{ all -> 0x0245 }
            com.jcraft.jsch.UserInfo r12 = r1.userinfo     // Catch:{ all -> 0x0245 }
            if (r12 == 0) goto L_0x0081
            r12.showMessage(r11)     // Catch:{ all -> 0x0245 }
            goto L_0x0081
        L_0x00bf:
            if (r11 == r12) goto L_0x00c3
            goto L_0x023f
        L_0x00c3:
            r11 = 5
            r12 = r11
        L_0x00c5:
            boolean r13 = r6.isEncrypted()     // Catch:{ all -> 0x0245 }
            if (r13 == 0) goto L_0x0110
            com.jcraft.jsch.UserInfo r13 = r1.userinfo     // Catch:{ all -> 0x0245 }
            if (r13 == 0) goto L_0x0108
            boolean r13 = r6.isEncrypted()     // Catch:{ all -> 0x0245 }
            if (r13 == 0) goto L_0x00fb
            com.jcraft.jsch.UserInfo r13 = r1.userinfo     // Catch:{ all -> 0x0245 }
            java.lang.StringBuilder r15 = new java.lang.StringBuilder     // Catch:{ all -> 0x0245 }
            r15.<init>()     // Catch:{ all -> 0x0245 }
            java.lang.String r14 = "Passphrase for "
            r15.append(r14)     // Catch:{ all -> 0x0245 }
            java.lang.String r14 = r6.getName()     // Catch:{ all -> 0x0245 }
            r15.append(r14)     // Catch:{ all -> 0x0245 }
            java.lang.String r14 = r15.toString()     // Catch:{ all -> 0x0245 }
            boolean r13 = r13.promptPassphrase(r14)     // Catch:{ all -> 0x0245 }
            if (r13 == 0) goto L_0x00f3
            goto L_0x00fb
        L_0x00f3:
            com.jcraft.jsch.JSchAuthCancelException r0 = new com.jcraft.jsch.JSchAuthCancelException     // Catch:{ all -> 0x0245 }
            java.lang.String r3 = "publickey"
            r0.<init>(r3)     // Catch:{ all -> 0x0245 }
            throw r0     // Catch:{ all -> 0x0245 }
        L_0x00fb:
            com.jcraft.jsch.UserInfo r13 = r1.userinfo     // Catch:{ all -> 0x0245 }
            java.lang.String r13 = r13.getPassphrase()     // Catch:{ all -> 0x0245 }
            if (r13 == 0) goto L_0x0110
            byte[] r13 = com.jcraft.jsch.Util.str2byte(r13)     // Catch:{ all -> 0x0245 }
            goto L_0x0111
        L_0x0108:
            com.jcraft.jsch.JSchException r0 = new com.jcraft.jsch.JSchException     // Catch:{ all -> 0x0245 }
            java.lang.String r3 = "USERAUTH fail"
            r0.<init>(r3)     // Catch:{ all -> 0x0245 }
            throw r0     // Catch:{ all -> 0x0245 }
        L_0x0110:
            r13 = 0
        L_0x0111:
            boolean r14 = r6.isEncrypted()     // Catch:{ all -> 0x0245 }
            if (r14 == 0) goto L_0x0119
            if (r13 == 0) goto L_0x0134
        L_0x0119:
            boolean r14 = r6.setPassphrase(r13)     // Catch:{ all -> 0x0245 }
            if (r14 == 0) goto L_0x0134
            if (r13 == 0) goto L_0x0132
            com.jcraft.jsch.IdentityRepository r12 = r18.getIdentityRepository()     // Catch:{ all -> 0x0245 }
            boolean r12 = r12 instanceof com.jcraft.jsch.IdentityRepository.Wrapper     // Catch:{ all -> 0x0245 }
            if (r12 == 0) goto L_0x0132
            com.jcraft.jsch.IdentityRepository r12 = r18.getIdentityRepository()     // Catch:{ all -> 0x0245 }
            com.jcraft.jsch.IdentityRepository$Wrapper r12 = (com.jcraft.jsch.IdentityRepository.Wrapper) r12     // Catch:{ all -> 0x0245 }
            r12.check()     // Catch:{ all -> 0x0245 }
        L_0x0132:
            r14 = r13
            goto L_0x013c
        L_0x0134:
            com.jcraft.jsch.Util.bzero(r13)     // Catch:{ all -> 0x0245 }
            int r12 = r12 + -1
            if (r12 != 0) goto L_0x00c5
            r14 = 0
        L_0x013c:
            com.jcraft.jsch.Util.bzero(r14)     // Catch:{ all -> 0x0245 }
            boolean r12 = r6.isEncrypted()     // Catch:{ all -> 0x0245 }
            if (r12 == 0) goto L_0x0147
            goto L_0x023f
        L_0x0147:
            if (r7 != 0) goto L_0x014d
            byte[] r7 = r6.getPublicKeyBlob()     // Catch:{ all -> 0x0245 }
        L_0x014d:
            if (r7 != 0) goto L_0x0151
            goto L_0x023f
        L_0x0151:
            com.jcraft.jsch.Packet r12 = r1.packet     // Catch:{ all -> 0x0245 }
            r12.reset()     // Catch:{ all -> 0x0245 }
            com.jcraft.jsch.Buffer r12 = r1.buf     // Catch:{ all -> 0x0245 }
            r12.putByte((byte) r10)     // Catch:{ all -> 0x0245 }
            com.jcraft.jsch.Buffer r10 = r1.buf     // Catch:{ all -> 0x0245 }
            r10.putString(r3)     // Catch:{ all -> 0x0245 }
            com.jcraft.jsch.Buffer r10 = r1.buf     // Catch:{ all -> 0x0245 }
            java.lang.String r12 = "ssh-connection"
            byte[] r12 = com.jcraft.jsch.Util.str2byte(r12)     // Catch:{ all -> 0x0245 }
            r10.putString(r12)     // Catch:{ all -> 0x0245 }
            com.jcraft.jsch.Buffer r10 = r1.buf     // Catch:{ all -> 0x0245 }
            java.lang.String r12 = "publickey"
            byte[] r12 = com.jcraft.jsch.Util.str2byte(r12)     // Catch:{ all -> 0x0245 }
            r10.putString(r12)     // Catch:{ all -> 0x0245 }
            com.jcraft.jsch.Buffer r10 = r1.buf     // Catch:{ all -> 0x0245 }
            r12 = 1
            r10.putByte((byte) r12)     // Catch:{ all -> 0x0245 }
            com.jcraft.jsch.Buffer r10 = r1.buf     // Catch:{ all -> 0x0245 }
            java.lang.String r13 = r6.getAlgName()     // Catch:{ all -> 0x0245 }
            byte[] r13 = com.jcraft.jsch.Util.str2byte(r13)     // Catch:{ all -> 0x0245 }
            r10.putString(r13)     // Catch:{ all -> 0x0245 }
            com.jcraft.jsch.Buffer r10 = r1.buf     // Catch:{ all -> 0x0245 }
            r10.putString(r7)     // Catch:{ all -> 0x0245 }
            byte[] r7 = r18.getSessionId()     // Catch:{ all -> 0x0245 }
            int r10 = r7.length     // Catch:{ all -> 0x0245 }
            int r13 = r10 + 4
            com.jcraft.jsch.Buffer r14 = r1.buf     // Catch:{ all -> 0x0245 }
            int r14 = r14.index     // Catch:{ all -> 0x0245 }
            int r14 = r14 + r13
            int r14 = r14 - r11
            byte[] r14 = new byte[r14]     // Catch:{ all -> 0x0245 }
            int r15 = r10 >>> 24
            byte r15 = (byte) r15     // Catch:{ all -> 0x0245 }
            r14[r4] = r15     // Catch:{ all -> 0x0245 }
            int r15 = r10 >>> 16
            byte r15 = (byte) r15     // Catch:{ all -> 0x0245 }
            r14[r12] = r15     // Catch:{ all -> 0x0245 }
            int r15 = r10 >>> 8
            byte r15 = (byte) r15     // Catch:{ all -> 0x0245 }
            r16 = 2
            r14[r16] = r15     // Catch:{ all -> 0x0245 }
            r15 = 3
            byte r9 = (byte) r10     // Catch:{ all -> 0x0245 }
            r14[r15] = r9     // Catch:{ all -> 0x0245 }
            r9 = 4
            java.lang.System.arraycopy(r7, r4, r14, r9, r10)     // Catch:{ all -> 0x0245 }
            com.jcraft.jsch.Buffer r7 = r1.buf     // Catch:{ all -> 0x0245 }
            byte[] r9 = r7.buffer     // Catch:{ all -> 0x0245 }
            int r7 = r7.index     // Catch:{ all -> 0x0245 }
            int r7 = r7 - r11
            java.lang.System.arraycopy(r9, r11, r14, r13, r7)     // Catch:{ all -> 0x0245 }
            byte[] r6 = r6.getSignature(r14)     // Catch:{ all -> 0x0245 }
            if (r6 != 0) goto L_0x01c8
            goto L_0x0243
        L_0x01c8:
            com.jcraft.jsch.Buffer r7 = r1.buf     // Catch:{ all -> 0x0245 }
            r7.putString(r6)     // Catch:{ all -> 0x0245 }
            com.jcraft.jsch.Packet r6 = r1.packet     // Catch:{ all -> 0x0245 }
            r0.write(r6)     // Catch:{ all -> 0x0245 }
        L_0x01d2:
            com.jcraft.jsch.Buffer r6 = r1.buf     // Catch:{ all -> 0x0245 }
            com.jcraft.jsch.Buffer r6 = r0.read(r6)     // Catch:{ all -> 0x0245 }
            r1.buf = r6     // Catch:{ all -> 0x0245 }
            byte r6 = r6.getCommand()     // Catch:{ all -> 0x0245 }
            r6 = r6 & 255(0xff, float:3.57E-43)
            r7 = 52
            if (r6 != r7) goto L_0x01e6
            monitor-exit(r2)     // Catch:{ all -> 0x0245 }
            return r12
        L_0x01e6:
            if (r6 != r8) goto L_0x020e
            com.jcraft.jsch.Buffer r6 = r1.buf     // Catch:{ all -> 0x0245 }
            r6.getInt()     // Catch:{ all -> 0x0245 }
            com.jcraft.jsch.Buffer r6 = r1.buf     // Catch:{ all -> 0x0245 }
            r6.getByte()     // Catch:{ all -> 0x0245 }
            com.jcraft.jsch.Buffer r6 = r1.buf     // Catch:{ all -> 0x0245 }
            r6.getByte()     // Catch:{ all -> 0x0245 }
            com.jcraft.jsch.Buffer r6 = r1.buf     // Catch:{ all -> 0x0245 }
            byte[] r6 = r6.getString()     // Catch:{ all -> 0x0245 }
            com.jcraft.jsch.Buffer r7 = r1.buf     // Catch:{ all -> 0x0245 }
            r7.getString()     // Catch:{ all -> 0x0245 }
            java.lang.String r6 = com.jcraft.jsch.Util.byte2str(r6)     // Catch:{ all -> 0x0245 }
            com.jcraft.jsch.UserInfo r7 = r1.userinfo     // Catch:{ all -> 0x0245 }
            if (r7 == 0) goto L_0x01d2
            r7.showMessage(r6)     // Catch:{ all -> 0x0245 }
            goto L_0x01d2
        L_0x020e:
            r9 = 51
            if (r6 != r9) goto L_0x023f
            com.jcraft.jsch.Buffer r6 = r1.buf     // Catch:{ all -> 0x0245 }
            r6.getInt()     // Catch:{ all -> 0x0245 }
            com.jcraft.jsch.Buffer r6 = r1.buf     // Catch:{ all -> 0x0245 }
            r6.getByte()     // Catch:{ all -> 0x0245 }
            com.jcraft.jsch.Buffer r6 = r1.buf     // Catch:{ all -> 0x0245 }
            r6.getByte()     // Catch:{ all -> 0x0245 }
            com.jcraft.jsch.Buffer r6 = r1.buf     // Catch:{ all -> 0x0245 }
            byte[] r6 = r6.getString()     // Catch:{ all -> 0x0245 }
            com.jcraft.jsch.Buffer r7 = r1.buf     // Catch:{ all -> 0x0245 }
            int r7 = r7.getByte()     // Catch:{ all -> 0x0245 }
            if (r7 != 0) goto L_0x0235
            int r6 = r0.auth_failures     // Catch:{ all -> 0x0245 }
            int r6 = r6 + r12
            r0.auth_failures = r6     // Catch:{ all -> 0x0245 }
            goto L_0x023f
        L_0x0235:
            com.jcraft.jsch.JSchPartialAuthException r0 = new com.jcraft.jsch.JSchPartialAuthException     // Catch:{ all -> 0x0245 }
            java.lang.String r3 = com.jcraft.jsch.Util.byte2str(r6)     // Catch:{ all -> 0x0245 }
            r0.<init>(r3)     // Catch:{ all -> 0x0245 }
            throw r0     // Catch:{ all -> 0x0245 }
        L_0x023f:
            int r5 = r5 + 1
            goto L_0x0020
        L_0x0243:
            monitor-exit(r2)     // Catch:{ all -> 0x0245 }
            return r4
        L_0x0245:
            r0 = move-exception
            monitor-exit(r2)     // Catch:{ all -> 0x0245 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jcraft.jsch.UserAuthPublicKey.start(com.jcraft.jsch.Session):boolean");
    }
}
