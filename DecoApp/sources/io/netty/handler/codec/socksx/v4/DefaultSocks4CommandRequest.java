package io.netty.handler.codec.socksx.v4;

import io.netty.handler.codec.DecoderResult;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.StringUtil;
import java.net.IDN;

public class DefaultSocks4CommandRequest extends AbstractSocks4Message implements Socks4CommandRequest {
    private final String dstAddr;
    private final int dstPort;
    private final Socks4CommandType type;
    private final String userId;

    public DefaultSocks4CommandRequest(Socks4CommandType socks4CommandType, String str, int i10) {
        this(socks4CommandType, str, i10, "");
    }

    public DefaultSocks4CommandRequest(Socks4CommandType socks4CommandType, String str, int i10, String str2) {
        if (i10 <= 0 || i10 >= 65536) {
            throw new IllegalArgumentException("dstPort: " + i10 + " (expected: 1~65535)");
        }
        this.type = (Socks4CommandType) ObjectUtil.checkNotNull(socks4CommandType, "type");
        this.dstAddr = IDN.toASCII((String) ObjectUtil.checkNotNull(str, "dstAddr"));
        this.userId = (String) ObjectUtil.checkNotNull(str2, "userId");
        this.dstPort = i10;
    }

    public String dstAddr() {
        return this.dstAddr;
    }

    public int dstPort() {
        return this.dstPort;
    }

    public String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append(StringUtil.simpleClassName((Object) this));
        DecoderResult decoderResult = decoderResult();
        if (!decoderResult.isSuccess()) {
            sb2.append("(decoderResult: ");
            sb2.append(decoderResult);
            str = ", type: ";
        } else {
            str = "(type: ";
        }
        sb2.append(str);
        sb2.append(type());
        sb2.append(", dstAddr: ");
        sb2.append(dstAddr());
        sb2.append(", dstPort: ");
        sb2.append(dstPort());
        sb2.append(", userId: ");
        sb2.append(userId());
        sb2.append(')');
        return sb2.toString();
    }

    public Socks4CommandType type() {
        return this.type;
    }

    public String userId() {
        return this.userId;
    }
}
