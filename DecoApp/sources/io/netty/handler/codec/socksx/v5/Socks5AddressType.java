package io.netty.handler.codec.socksx.v5;

import com.tplink.tpm5.component.antivirus.avira.reposity.bo.AntivirusInfoType;
import io.netty.util.internal.ObjectUtil;

public class Socks5AddressType implements Comparable<Socks5AddressType> {
    public static final Socks5AddressType DOMAIN = new Socks5AddressType(3, "DOMAIN");
    public static final Socks5AddressType IPv4 = new Socks5AddressType(1, "IPv4");
    public static final Socks5AddressType IPv6 = new Socks5AddressType(4, "IPv6");
    private final byte byteValue;
    private final String name;
    private String text;

    public Socks5AddressType(int i10) {
        this(i10, AntivirusInfoType.UNKNOWN);
    }

    public Socks5AddressType(int i10, String str) {
        this.name = (String) ObjectUtil.checkNotNull(str, "name");
        this.byteValue = (byte) i10;
    }

    public static Socks5AddressType valueOf(byte b10) {
        return b10 != 1 ? b10 != 3 ? b10 != 4 ? new Socks5AddressType(b10) : IPv6 : DOMAIN : IPv4;
    }

    public byte byteValue() {
        return this.byteValue;
    }

    public int compareTo(Socks5AddressType socks5AddressType) {
        return this.byteValue - socks5AddressType.byteValue;
    }

    public boolean equals(Object obj) {
        return (obj instanceof Socks5AddressType) && this.byteValue == ((Socks5AddressType) obj).byteValue;
    }

    public int hashCode() {
        return this.byteValue;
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
