package io.netty.handler.codec.haproxy;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.handler.codec.haproxy.HAProxyTLV;
import io.netty.util.internal.StringUtil;
import java.util.Collections;
import java.util.List;

public final class HAProxySSLTLV extends HAProxyTLV {
    private final byte clientBitField;
    private final List<HAProxyTLV> tlvs;
    private final int verify;

    public HAProxySSLTLV(int i10, byte b10, List<HAProxyTLV> list) {
        this(i10, b10, list, Unpooled.EMPTY_BUFFER);
    }

    HAProxySSLTLV(int i10, byte b10, List<HAProxyTLV> list, ByteBuf byteBuf) {
        super(HAProxyTLV.Type.PP2_TYPE_SSL, (byte) 32, byteBuf);
        this.verify = i10;
        this.tlvs = Collections.unmodifiableList(list);
        this.clientBitField = b10;
    }

    public byte client() {
        return this.clientBitField;
    }

    /* access modifiers changed from: package-private */
    public int contentNumBytes() {
        int i10 = 0;
        for (int i11 = 0; i11 < this.tlvs.size(); i11++) {
            i10 += this.tlvs.get(i11).totalNumBytes();
        }
        return i10 + 5;
    }

    public List<HAProxyTLV> encapsulatedTLVs() {
        return this.tlvs;
    }

    public boolean isPP2ClientCertConn() {
        return (this.clientBitField & 2) != 0;
    }

    public boolean isPP2ClientCertSess() {
        return (this.clientBitField & 4) != 0;
    }

    public boolean isPP2ClientSSL() {
        return (this.clientBitField & 1) != 0;
    }

    public String toString() {
        return StringUtil.simpleClassName((Object) this) + "(type: " + type() + ", typeByteValue: " + typeByteValue() + ", client: " + client() + ", verify: " + verify() + ", numEncapsulatedTlvs: " + this.tlvs.size() + ')';
    }

    public int verify() {
        return this.verify;
    }
}
