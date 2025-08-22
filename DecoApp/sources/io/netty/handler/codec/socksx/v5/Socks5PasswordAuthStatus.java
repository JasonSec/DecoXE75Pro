package io.netty.handler.codec.socksx.v5;

import com.tplink.tpm5.component.antivirus.avira.reposity.bo.AntivirusInfoType;
import io.netty.util.internal.ObjectUtil;

public class Socks5PasswordAuthStatus implements Comparable<Socks5PasswordAuthStatus> {
    public static final Socks5PasswordAuthStatus FAILURE = new Socks5PasswordAuthStatus(255, "FAILURE");
    public static final Socks5PasswordAuthStatus SUCCESS = new Socks5PasswordAuthStatus(0, "SUCCESS");
    private final byte byteValue;
    private final String name;
    private String text;

    public Socks5PasswordAuthStatus(int i10) {
        this(i10, AntivirusInfoType.UNKNOWN);
    }

    public Socks5PasswordAuthStatus(int i10, String str) {
        this.name = (String) ObjectUtil.checkNotNull(str, "name");
        this.byteValue = (byte) i10;
    }

    public static Socks5PasswordAuthStatus valueOf(byte b10) {
        return b10 != -1 ? b10 != 0 ? new Socks5PasswordAuthStatus(b10) : SUCCESS : FAILURE;
    }

    public byte byteValue() {
        return this.byteValue;
    }

    public int compareTo(Socks5PasswordAuthStatus socks5PasswordAuthStatus) {
        return this.byteValue - socks5PasswordAuthStatus.byteValue;
    }

    public boolean equals(Object obj) {
        return (obj instanceof Socks5PasswordAuthStatus) && this.byteValue == ((Socks5PasswordAuthStatus) obj).byteValue;
    }

    public int hashCode() {
        return this.byteValue;
    }

    public boolean isSuccess() {
        return this.byteValue == 0;
    }

    public String toString() {
        String str = this.text;
        if (str != null) {
            return str;
        }
        String str2 = this.name + '(' + (this.byteValue & 255) + ')';
        this.text = str2;
        return str2;
    }
}
