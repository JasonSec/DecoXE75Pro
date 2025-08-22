package com.jcraft.jsch;

import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;

class ChannelAgentForwarding extends Channel {
    private static final int LOCAL_MAXIMUM_PACKET_SIZE = 16384;
    private static final int LOCAL_WINDOW_SIZE_MAX = 131072;
    private final byte SSH2_AGENTC_ADD_IDENTITY = 17;
    private final byte SSH2_AGENTC_REMOVE_ALL_IDENTITIES = BinaryMemcacheOpcodes.REPLACEQ;
    private final byte SSH2_AGENTC_REMOVE_IDENTITY = 18;
    private final byte SSH2_AGENTC_REQUEST_IDENTITIES = 11;
    private final byte SSH2_AGENTC_SIGN_REQUEST = 13;
    private final byte SSH2_AGENT_FAILURE = BinaryMemcacheOpcodes.GATQ;
    private final byte SSH2_AGENT_IDENTITIES_ANSWER = 12;
    private final byte SSH2_AGENT_SIGN_RESPONSE = BinaryMemcacheOpcodes.APPEND;
    private final byte SSH_AGENTC_ADD_RSA_IDENTITY = 7;
    private final byte SSH_AGENTC_REMOVE_ALL_RSA_IDENTITIES = 9;
    private final byte SSH_AGENTC_REMOVE_RSA_IDENTITY = 8;
    private final byte SSH_AGENTC_REQUEST_RSA_IDENTITIES = 1;
    private final byte SSH_AGENTC_RSA_CHALLENGE = 3;
    private final byte SSH_AGENT_FAILURE = 5;
    private final byte SSH_AGENT_RSA_IDENTITIES_ANSWER = 2;
    private final byte SSH_AGENT_RSA_RESPONSE = 4;
    private final byte SSH_AGENT_SUCCESS = 6;
    boolean init = true;
    private Buffer mbuf = null;
    private Packet packet = null;
    private Buffer rbuf = null;
    private Buffer wbuf = null;

    ChannelAgentForwarding() {
        setLocalWindowSizeMax(131072);
        setLocalWindowSize(131072);
        setLocalPacketSize(16384);
        this.type = Util.str2byte("auth-agent@openssh.com");
        Buffer buffer = new Buffer();
        this.rbuf = buffer;
        buffer.reset();
        this.mbuf = new Buffer();
        this.connected = true;
    }

    private void send(byte[] bArr) {
        this.packet.reset();
        this.wbuf.putByte((byte) 94);
        this.wbuf.putInt(this.recipient);
        this.wbuf.putInt(bArr.length + 4);
        this.wbuf.putString(bArr);
        try {
            getSession().write(this.packet, this, bArr.length + 4);
        } catch (Exception unused) {
        }
    }

    /* access modifiers changed from: package-private */
    public void eof_remote() {
        super.eof_remote();
        eof();
    }

    public void run() {
        try {
            sendOpenConfirmation();
        } catch (Exception unused) {
            this.close = true;
            disconnect();
        }
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Can't wrap try/catch for region: R(5:54|(1:(2:57|118)(1:(3:58|(2:60|(2:121|62)(2:63|(2:120|65)(3:66|67|68)))(0)|69)))(0)|70|71|(2:114|73)(1:119)) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:70:0x0141 */
    /* JADX WARNING: Removed duplicated region for block: B:114:0x0147 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:119:0x0148 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void write(byte[] r7, int r8, int r9) throws java.io.IOException {
        /*
            r6 = this;
            com.jcraft.jsch.Packet r0 = r6.packet
            if (r0 != 0) goto L_0x0016
            com.jcraft.jsch.Buffer r0 = new com.jcraft.jsch.Buffer
            int r1 = r6.rmpsize
            r0.<init>((int) r1)
            r6.wbuf = r0
            com.jcraft.jsch.Packet r0 = new com.jcraft.jsch.Packet
            com.jcraft.jsch.Buffer r1 = r6.wbuf
            r0.<init>(r1)
            r6.packet = r0
        L_0x0016:
            com.jcraft.jsch.Buffer r0 = r6.rbuf
            r0.shift()
            com.jcraft.jsch.Buffer r0 = r6.rbuf
            byte[] r1 = r0.buffer
            int r2 = r1.length
            int r3 = r0.index
            int r3 = r3 + r9
            r4 = 0
            if (r2 >= r3) goto L_0x0033
            int r0 = r0.f27583s
            int r0 = r0 + r9
            byte[] r0 = new byte[r0]
            int r2 = r1.length
            java.lang.System.arraycopy(r1, r4, r0, r4, r2)
            com.jcraft.jsch.Buffer r1 = r6.rbuf
            r1.buffer = r0
        L_0x0033:
            com.jcraft.jsch.Buffer r0 = r6.rbuf
            r0.putByte(r7, r8, r9)
            com.jcraft.jsch.Buffer r7 = r6.rbuf
            int r7 = r7.getInt()
            com.jcraft.jsch.Buffer r8 = r6.rbuf
            int r8 = r8.getLength()
            if (r7 <= r8) goto L_0x004f
            com.jcraft.jsch.Buffer r7 = r6.rbuf
            int r8 = r7.f27583s
            int r8 = r8 + -4
            r7.f27583s = r8
            return
        L_0x004f:
            com.jcraft.jsch.Buffer r7 = r6.rbuf
            int r7 = r7.getByte()
            com.jcraft.jsch.Session r8 = r6.getSession()     // Catch:{ JSchException -> 0x01cc }
            com.jcraft.jsch.IdentityRepository r9 = r8.getIdentityRepository()
            com.jcraft.jsch.UserInfo r8 = r8.getUserInfo()
            com.jcraft.jsch.Buffer r0 = r6.mbuf
            r0.reset()
            r0 = 11
            if (r7 != r0) goto L_0x00bc
            com.jcraft.jsch.Buffer r7 = r6.mbuf
            r8 = 12
            r7.putByte((byte) r8)
            java.util.Vector r0 = r9.getIdentities()
            monitor-enter(r0)
            r7 = r4
            r8 = r7
        L_0x0078:
            int r9 = r0.size()     // Catch:{ all -> 0x00b9 }
            if (r7 >= r9) goto L_0x008f
            java.lang.Object r9 = r0.elementAt(r7)     // Catch:{ all -> 0x00b9 }
            com.jcraft.jsch.Identity r9 = (com.jcraft.jsch.Identity) r9     // Catch:{ all -> 0x00b9 }
            byte[] r9 = r9.getPublicKeyBlob()     // Catch:{ all -> 0x00b9 }
            if (r9 == 0) goto L_0x008c
            int r8 = r8 + 1
        L_0x008c:
            int r7 = r7 + 1
            goto L_0x0078
        L_0x008f:
            com.jcraft.jsch.Buffer r7 = r6.mbuf     // Catch:{ all -> 0x00b9 }
            r7.putInt(r8)     // Catch:{ all -> 0x00b9 }
        L_0x0094:
            int r7 = r0.size()     // Catch:{ all -> 0x00b9 }
            if (r4 >= r7) goto L_0x00b6
            java.lang.Object r7 = r0.elementAt(r4)     // Catch:{ all -> 0x00b9 }
            com.jcraft.jsch.Identity r7 = (com.jcraft.jsch.Identity) r7     // Catch:{ all -> 0x00b9 }
            byte[] r7 = r7.getPublicKeyBlob()     // Catch:{ all -> 0x00b9 }
            if (r7 != 0) goto L_0x00a7
            goto L_0x00b3
        L_0x00a7:
            com.jcraft.jsch.Buffer r8 = r6.mbuf     // Catch:{ all -> 0x00b9 }
            r8.putString(r7)     // Catch:{ all -> 0x00b9 }
            com.jcraft.jsch.Buffer r7 = r6.mbuf     // Catch:{ all -> 0x00b9 }
            byte[] r8 = com.jcraft.jsch.Util.empty     // Catch:{ all -> 0x00b9 }
            r7.putString(r8)     // Catch:{ all -> 0x00b9 }
        L_0x00b3:
            int r4 = r4 + 1
            goto L_0x0094
        L_0x00b6:
            monitor-exit(r0)     // Catch:{ all -> 0x00b9 }
            goto L_0x01bb
        L_0x00b9:
            r7 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x00b9 }
            throw r7
        L_0x00bc:
            r0 = 1
            if (r7 != r0) goto L_0x00cc
            com.jcraft.jsch.Buffer r7 = r6.mbuf
            r8 = 2
            r7.putByte((byte) r8)
            com.jcraft.jsch.Buffer r7 = r6.mbuf
            r7.putInt(r4)
            goto L_0x01bb
        L_0x00cc:
            r1 = 13
            if (r7 != r1) goto L_0x016b
            com.jcraft.jsch.Buffer r7 = r6.rbuf
            byte[] r7 = r7.getString()
            com.jcraft.jsch.Buffer r0 = r6.rbuf
            byte[] r0 = r0.getString()
            com.jcraft.jsch.Buffer r1 = r6.rbuf
            r1.getInt()
            java.util.Vector r1 = r9.getIdentities()
            monitor-enter(r1)
        L_0x00e6:
            int r9 = r1.size()     // Catch:{ all -> 0x0168 }
            r2 = 0
            if (r4 >= r9) goto L_0x014b
            java.lang.Object r9 = r1.elementAt(r4)     // Catch:{ all -> 0x0168 }
            com.jcraft.jsch.Identity r9 = (com.jcraft.jsch.Identity) r9     // Catch:{ all -> 0x0168 }
            byte[] r3 = r9.getPublicKeyBlob()     // Catch:{ all -> 0x0168 }
            if (r3 != 0) goto L_0x00fa
            goto L_0x0148
        L_0x00fa:
            byte[] r3 = r9.getPublicKeyBlob()     // Catch:{ all -> 0x0168 }
            boolean r3 = com.jcraft.jsch.Util.array_equals(r7, r3)     // Catch:{ all -> 0x0168 }
            if (r3 != 0) goto L_0x0105
            goto L_0x0148
        L_0x0105:
            boolean r3 = r9.isEncrypted()     // Catch:{ all -> 0x0168 }
            if (r3 == 0) goto L_0x0141
            if (r8 != 0) goto L_0x010e
            goto L_0x0148
        L_0x010e:
            boolean r3 = r9.isEncrypted()     // Catch:{ all -> 0x0168 }
            if (r3 == 0) goto L_0x0141
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x0168 }
            r3.<init>()     // Catch:{ all -> 0x0168 }
            java.lang.String r5 = "Passphrase for "
            r3.append(r5)     // Catch:{ all -> 0x0168 }
            java.lang.String r5 = r9.getName()     // Catch:{ all -> 0x0168 }
            r3.append(r5)     // Catch:{ all -> 0x0168 }
            java.lang.String r3 = r3.toString()     // Catch:{ all -> 0x0168 }
            boolean r3 = r8.promptPassphrase(r3)     // Catch:{ all -> 0x0168 }
            if (r3 != 0) goto L_0x0130
            goto L_0x0141
        L_0x0130:
            java.lang.String r3 = r8.getPassphrase()     // Catch:{ all -> 0x0168 }
            if (r3 != 0) goto L_0x0137
            goto L_0x0141
        L_0x0137:
            byte[] r3 = com.jcraft.jsch.Util.str2byte(r3)     // Catch:{ all -> 0x0168 }
            boolean r3 = r9.setPassphrase(r3)     // Catch:{ JSchException -> 0x0141 }
            if (r3 == 0) goto L_0x010e
        L_0x0141:
            boolean r3 = r9.isEncrypted()     // Catch:{ all -> 0x0168 }
            if (r3 != 0) goto L_0x0148
            goto L_0x014c
        L_0x0148:
            int r4 = r4 + 1
            goto L_0x00e6
        L_0x014b:
            r9 = r2
        L_0x014c:
            monitor-exit(r1)     // Catch:{ all -> 0x0168 }
            if (r9 == 0) goto L_0x0153
            byte[] r2 = r9.getSignature(r0)
        L_0x0153:
            com.jcraft.jsch.Buffer r7 = r6.mbuf
            if (r2 != 0) goto L_0x015d
            r8 = 30
            r7.putByte((byte) r8)
            goto L_0x01bb
        L_0x015d:
            r8 = 14
            r7.putByte((byte) r8)
            com.jcraft.jsch.Buffer r7 = r6.mbuf
            r7.putString(r2)
            goto L_0x01bb
        L_0x0168:
            r7 = move-exception
            monitor-exit(r1)     // Catch:{ all -> 0x0168 }
            throw r7
        L_0x016b:
            r8 = 18
            r1 = 6
            if (r7 != r8) goto L_0x017f
            com.jcraft.jsch.Buffer r7 = r6.rbuf
            byte[] r7 = r7.getString()
            r9.remove(r7)
        L_0x0179:
            com.jcraft.jsch.Buffer r7 = r6.mbuf
            r7.putByte((byte) r1)
            goto L_0x01bb
        L_0x017f:
            r8 = 9
            if (r7 != r8) goto L_0x0184
            goto L_0x0179
        L_0x0184:
            r8 = 19
            if (r7 != r8) goto L_0x018c
            r9.removeAll()
            goto L_0x0179
        L_0x018c:
            r8 = 17
            r2 = 5
            if (r7 != r8) goto L_0x01ac
            com.jcraft.jsch.Buffer r7 = r6.rbuf
            int r7 = r7.getLength()
            byte[] r7 = new byte[r7]
            com.jcraft.jsch.Buffer r8 = r6.rbuf
            r8.getByte((byte[]) r7)
            boolean r7 = r9.add(r7)
            com.jcraft.jsch.Buffer r8 = r6.mbuf
            if (r7 == 0) goto L_0x01a7
            goto L_0x01a8
        L_0x01a7:
            r1 = r2
        L_0x01a8:
            r8.putByte((byte) r1)
            goto L_0x01bb
        L_0x01ac:
            com.jcraft.jsch.Buffer r7 = r6.rbuf
            int r8 = r7.getLength()
            int r8 = r8 - r0
            r7.skip(r8)
            com.jcraft.jsch.Buffer r7 = r6.mbuf
            r7.putByte((byte) r2)
        L_0x01bb:
            com.jcraft.jsch.Buffer r7 = r6.mbuf
            int r7 = r7.getLength()
            byte[] r7 = new byte[r7]
            com.jcraft.jsch.Buffer r8 = r6.mbuf
            r8.getByte((byte[]) r7)
            r6.send(r7)
            return
        L_0x01cc:
            r7 = move-exception
            java.io.IOException r8 = new java.io.IOException
            java.lang.String r7 = r7.toString()
            r8.<init>(r7)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jcraft.jsch.ChannelAgentForwarding.write(byte[], int, int):void");
    }
}
