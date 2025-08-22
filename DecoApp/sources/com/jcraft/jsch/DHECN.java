package com.jcraft.jsch;

import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.io.PrintStream;

public abstract class DHECN extends KeyExchange {
    private static final int SSH_MSG_KEX_ECDH_INIT = 30;
    private static final int SSH_MSG_KEX_ECDH_REPLY = 31;
    byte[] I_C;
    byte[] I_S;
    byte[] Q_C;
    byte[] V_C;
    byte[] V_S;
    private Buffer buf;

    /* renamed from: e  reason: collision with root package name */
    byte[] f27588e;
    private ECDH ecdh;
    protected int key_size;
    private Packet packet;
    protected String sha_name;
    private int state;

    public int getState() {
        return this.state;
    }

    public void init(Session session, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) throws Exception {
        this.session = session;
        this.V_S = bArr;
        this.V_C = bArr2;
        this.I_S = bArr3;
        this.I_C = bArr4;
        try {
            HASH hash = (HASH) Class.forName(session.getConfig(this.sha_name)).newInstance();
            this.sha = hash;
            hash.init();
        } catch (Exception e10) {
            System.err.println(e10);
        }
        this.buf = new Buffer();
        Packet packet2 = new Packet(this.buf);
        this.packet = packet2;
        packet2.reset();
        this.buf.putByte((byte) BinaryMemcacheOpcodes.GATQ);
        try {
            ECDH ecdh2 = (ECDH) Class.forName(session.getConfig("ecdh-sha2-nistp")).newInstance();
            this.ecdh = ecdh2;
            ecdh2.init(this.key_size);
            byte[] q10 = this.ecdh.getQ();
            this.Q_C = q10;
            this.buf.putString(q10);
            if (bArr != null) {
                session.write(this.packet);
                if (JSch.getLogger().isEnabled(1)) {
                    JSch.getLogger().log(1, "SSH_MSG_KEX_ECDH_INIT sent");
                    JSch.getLogger().log(1, "expecting SSH_MSG_KEX_ECDH_REPLY");
                }
                this.state = 31;
            }
        } catch (Exception e11) {
            throw new JSchException(e11.toString(), e11);
        }
    }

    public boolean next(Buffer buffer) throws Exception {
        if (this.state != 31) {
            return false;
        }
        buffer.getInt();
        buffer.getByte();
        int i10 = buffer.getByte();
        if (i10 != 31) {
            PrintStream printStream = System.err;
            printStream.println("type: must be 31 " + i10);
            return false;
        }
        this.K_S = buffer.getString();
        byte[] string = buffer.getString();
        byte[][] fromPoint = KeyPairECDSA.fromPoint(string);
        if (!this.ecdh.validate(fromPoint[0], fromPoint[1])) {
            return false;
        }
        byte[] secret = this.ecdh.getSecret(fromPoint[0], fromPoint[1]);
        this.K = secret;
        this.K = normalize(secret);
        byte[] string2 = buffer.getString();
        this.buf.reset();
        this.buf.putString(this.V_C);
        this.buf.putString(this.V_S);
        this.buf.putString(this.I_C);
        this.buf.putString(this.I_S);
        this.buf.putString(this.K_S);
        this.buf.putString(this.Q_C);
        this.buf.putString(string);
        this.buf.putMPInt(this.K);
        int length = this.buf.getLength();
        byte[] bArr = new byte[length];
        this.buf.getByte(bArr);
        this.sha.update(bArr, 0, length);
        this.H = this.sha.digest();
        byte[] bArr2 = this.K_S;
        byte b10 = ((bArr2[0] << BinaryMemcacheOpcodes.FLUSHQ) & -16777216) | ((bArr2[1] << 16) & 16711680) | ((bArr2[2] << 8) & 65280) | (bArr2[3] & 255);
        boolean verify = verify(Util.byte2str(bArr2, 4, b10), this.K_S, 4 + b10, string2);
        this.state = 0;
        return verify;
    }
}
