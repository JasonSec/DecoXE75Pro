package com.jcraft.jsch;

import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import io.netty.handler.codec.memcache.binary.DefaultBinaryMemcacheResponse;
import java.io.PrintStream;
import jcifs.internal.smb1.c;
import jcifs.internal.smb1.trans.a;

public class DHG1 extends KeyExchange {
    private static final int SSH_MSG_KEXDH_INIT = 30;
    private static final int SSH_MSG_KEXDH_REPLY = 31;

    /* renamed from: g  reason: collision with root package name */
    static final byte[] f27589g = {2};

    /* renamed from: p  reason: collision with root package name */
    static final byte[] f27590p = {0, -1, -1, -1, -1, -1, -1, -1, -1, -55, BinaryMemcacheOpcodes.PREPEND, -38, c.f91100s1, BinaryMemcacheOpcodes.SASL_AUTH, a.f91198h2, -62, c.f91091j1, -60, -58, 98, -117, Byte.MIN_VALUE, -36, BinaryMemcacheOpcodes.TOUCH, -47, 41, 2, 78, 8, -118, 103, -52, c.f91095n1, 2, 11, -66, -90, HttpConstants.SEMICOLON, BinaryMemcacheOpcodes.REPLACEQ, -101, 34, 81, 74, 8, 121, -114, c.f91091j1, 4, -35, -17, -107, BinaryMemcacheOpcodes.APPENDQ, -77, -51, HttpConstants.COLON, 67, 27, 48, c.f91086e1, 10, 109, -14, 95, 20, 55, 79, -31, 53, 109, 109, 81, -62, 69, -28, -123, -75, 118, 98, 94, 126, -58, -12, 76, 66, -23, -90, 55, -19, 107, 11, -1, 92, -74, -12, 6, -73, -19, -18, 56, 107, -5, 90, -119, -97, -91, -82, -97, 36, 17, 124, 75, 31, -26, 73, 40, 102, 81, -20, -26, a.f91201k2, DefaultBinaryMemcacheResponse.RESPONSE_MAGIC_BYTE, -1, -1, -1, -1, -1, -1, -1, -1};
    byte[] I_C;
    byte[] I_S;
    byte[] V_C;
    byte[] V_S;
    private Buffer buf;

    /* renamed from: dh  reason: collision with root package name */
    DH f27591dh;

    /* renamed from: e  reason: collision with root package name */
    byte[] f27592e;
    private Packet packet;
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
            HASH hash = (HASH) Class.forName(session.getConfig("sha-1")).newInstance();
            this.sha = hash;
            hash.init();
        } catch (Exception e10) {
            System.err.println(e10);
        }
        this.buf = new Buffer();
        this.packet = new Packet(this.buf);
        try {
            DH dh2 = (DH) Class.forName(session.getConfig("dh")).newInstance();
            this.f27591dh = dh2;
            dh2.init();
            this.f27591dh.setP(f27590p);
            this.f27591dh.setG(f27589g);
            this.f27592e = this.f27591dh.getE();
            this.packet.reset();
            this.buf.putByte((byte) BinaryMemcacheOpcodes.GATQ);
            this.buf.putMPInt(this.f27592e);
            session.write(this.packet);
            if (JSch.getLogger().isEnabled(1)) {
                JSch.getLogger().log(1, "SSH_MSG_KEXDH_INIT sent");
                JSch.getLogger().log(1, "expecting SSH_MSG_KEXDH_REPLY");
            }
            this.state = 31;
        } catch (Exception e11) {
            throw e11;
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
        byte[] mPInt = buffer.getMPInt();
        byte[] string = buffer.getString();
        this.f27591dh.setF(mPInt);
        this.f27591dh.checkRange();
        this.K = normalize(this.f27591dh.getK());
        this.buf.reset();
        this.buf.putString(this.V_C);
        this.buf.putString(this.V_S);
        this.buf.putString(this.I_C);
        this.buf.putString(this.I_S);
        this.buf.putString(this.K_S);
        this.buf.putMPInt(this.f27592e);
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
