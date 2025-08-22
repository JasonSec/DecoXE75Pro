package io.netty.handler.codec.socksx.v5;

import androidx.core.app.NotificationCompat;
import io.netty.handler.codec.DecoderResult;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.StringUtil;

public class DefaultSocks5PasswordAuthResponse extends AbstractSocks5Message implements Socks5PasswordAuthResponse {
    private final Socks5PasswordAuthStatus status;

    public DefaultSocks5PasswordAuthResponse(Socks5PasswordAuthStatus socks5PasswordAuthStatus) {
        this.status = (Socks5PasswordAuthStatus) ObjectUtil.checkNotNull(socks5PasswordAuthStatus, NotificationCompat.F0);
    }

    public Socks5PasswordAuthStatus status() {
        return this.status;
    }

    public String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder(StringUtil.simpleClassName((Object) this));
        DecoderResult decoderResult = decoderResult();
        if (!decoderResult.isSuccess()) {
            sb2.append("(decoderResult: ");
            sb2.append(decoderResult);
            str = ", status: ";
        } else {
            str = "(status: ";
        }
        sb2.append(str);
        sb2.append(status());
        sb2.append(')');
        return sb2.toString();
    }
}
