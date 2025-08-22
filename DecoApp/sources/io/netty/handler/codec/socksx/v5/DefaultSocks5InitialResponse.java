package io.netty.handler.codec.socksx.v5;

import io.netty.handler.codec.DecoderResult;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.StringUtil;

public class DefaultSocks5InitialResponse extends AbstractSocks5Message implements Socks5InitialResponse {
    private final Socks5AuthMethod authMethod;

    public DefaultSocks5InitialResponse(Socks5AuthMethod socks5AuthMethod) {
        this.authMethod = (Socks5AuthMethod) ObjectUtil.checkNotNull(socks5AuthMethod, "authMethod");
    }

    public Socks5AuthMethod authMethod() {
        return this.authMethod;
    }

    public String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder(StringUtil.simpleClassName((Object) this));
        DecoderResult decoderResult = decoderResult();
        if (!decoderResult.isSuccess()) {
            sb2.append("(decoderResult: ");
            sb2.append(decoderResult);
            str = ", authMethod: ";
        } else {
            str = "(authMethod: ";
        }
        sb2.append(str);
        sb2.append(authMethod());
        sb2.append(')');
        return sb2.toString();
    }
}
