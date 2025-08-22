package com.jcraft.jsch;

import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.io.PrintStream;
import jcifs.internal.smb1.c;

public class DHGEX extends KeyExchange {
    private static final int SSH_MSG_KEX_DH_GEX_GROUP = 31;
    private static final int SSH_MSG_KEX_DH_GEX_INIT = 32;
    private static final int SSH_MSG_KEX_DH_GEX_REPLY = 33;
    private static final int SSH_MSG_KEX_DH_GEX_REQUEST = 34;
    static int min = 1024;
    static int preferred = 1024;
    byte[] I_C;
    byte[] I_S;
    byte[] V_C;
    byte[] V_S;
    private Buffer buf;

    /* renamed from: dh  reason: collision with root package name */
    DH f27597dh;

    /* renamed from: e  reason: collision with root package name */
    private byte[] f27598e;

    /* renamed from: g  reason: collision with root package name */
    private byte[] f27599g;
    protected String hash = "sha-1";
    int max = 1024;

    /* renamed from: p  reason: collision with root package name */
    private byte[] f27600p;
    private Packet packet;
    private int state;

    /* access modifiers changed from: protected */
    public int check2048(Class cls, int i10) throws Exception {
        DH dh2 = (DH) cls.newInstance();
        dh2.init();
        byte[] bArr = new byte[257];
        bArr[1] = -35;
        bArr[256] = c.f91094m1;
        dh2.setP(bArr);
        dh2.setG(new byte[]{2});
        try {
            dh2.getE();
            return 2048;
        } catch (Exception unused) {
            return i10;
        }
    }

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
            HASH hash2 = (HASH) Class.forName(session.getConfig(this.hash)).newInstance();
            this.sha = hash2;
            hash2.init();
        } catch (Exception e10) {
            System.err.println(e10);
        }
        this.buf = new Buffer();
        this.packet = new Packet(this.buf);
        try {
            Class<?> cls = Class.forName(session.getConfig("dh"));
            int check2048 = check2048(cls, this.max);
            this.max = check2048;
            preferred = check2048;
            DH dh2 = (DH) cls.newInstance();
            this.f27597dh = dh2;
            dh2.init();
            this.packet.reset();
            this.buf.putByte((byte) 34);
            this.buf.putInt(min);
            this.buf.putInt(preferred);
            this.buf.putInt(this.max);
            session.write(this.packet);
            if (JSch.getLogger().isEnabled(1)) {
                Logger logger = JSch.getLogger();
                logger.log(1, "SSH_MSG_KEX_DH_GEX_REQUEST(" + min + "<" + preferred + "<" + this.max + ") sent");
                JSch.getLogger().log(1, "expecting SSH_MSG_KEX_DH_GEX_GROUP");
            }
            this.state = 31;
        } catch (Exception e11) {
            throw e11;
        }
    }

    public boolean next(Buffer buffer) throws Exception {
        int i10;
        PrintStream printStream;
        StringBuilder sb2;
        String str;
        int i11 = this.state;
        if (i11 == 31) {
            buffer.getInt();
            buffer.getByte();
            i10 = buffer.getByte();
            if (i10 != 31) {
                printStream = System.err;
                sb2 = new StringBuilder();
                str = "type: must be SSH_MSG_KEX_DH_GEX_GROUP ";
            } else {
                this.f27600p = buffer.getMPInt();
                this.f27599g = buffer.getMPInt();
                this.f27597dh.setP(this.f27600p);
                this.f27597dh.setG(this.f27599g);
                this.f27598e = this.f27597dh.getE();
                this.packet.reset();
                this.buf.putByte((byte) 32);
                this.buf.putMPInt(this.f27598e);
                this.session.write(this.packet);
                if (JSch.getLogger().isEnabled(1)) {
                    JSch.getLogger().log(1, "SSH_MSG_KEX_DH_GEX_INIT sent");
                    JSch.getLogger().log(1, "expecting SSH_MSG_KEX_DH_GEX_REPLY");
                }
                this.state = 33;
                return true;
            }
        } else if (i11 != 33) {
            return false;
        } else {
            buffer.getInt();
            buffer.getByte();
            i10 = buffer.getByte();
            if (i10 != 33) {
                printStream = System.err;
                sb2 = new StringBuilder();
                str = "type: must be SSH_MSG_KEX_DH_GEX_REPLY ";
            } else {
                this.K_S = buffer.getString();
                byte[] mPInt = buffer.getMPInt();
                byte[] string = buffer.getString();
                this.f27597dh.setF(mPInt);
                this.f27597dh.checkRange();
                this.K = normalize(this.f27597dh.getK());
                this.buf.reset();
                this.buf.putString(this.V_C);
                this.buf.putString(this.V_S);
                this.buf.putString(this.I_C);
                this.buf.putString(this.I_S);
                this.buf.putString(this.K_S);
                this.buf.putInt(min);
                this.buf.putInt(preferred);
                this.buf.putInt(this.max);
                this.buf.putMPInt(this.f27600p);
                this.buf.putMPInt(this.f27599g);
                this.buf.putMPInt(this.f27598e);
                this.buf.putMPInt(mPInt);
                this.buf.putMPInt(this.K);
                int length = this.buf.getLength();
                byte[] bArr = new byte[length];
                this.buf.getByte(bArr);
                this.sha.update(bArr, 0, length);
                this.H = this.sha.digest();
                byte[] bArr2 = this.K_S;
                byte b10 = ((bArr2[0] << BinaryMemcacheOpcodes.FLUSHQ) & -16777216) | ((bArr2[1] << 16) & 16711680) | ((bArr2[2] << 8) & 65280) | (bArr2[3] & 255);
                boolean verify = verify(Util.byte2str(bArr2, 4, b10), this.K_S, 4 + b10, string);
                this.state = 0;
                return verify;
            }
        }
        sb2.append(str);
        sb2.append(i10);
        printStream.println(sb2.toString());
        return false;
    }
}
