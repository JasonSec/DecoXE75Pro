package io.netty.handler.codec.socksx.v5;

import com.tplink.nbu.bean.provider.DeviceBindStatusResult;
import com.tplink.tpm5.component.antivirus.avira.reposity.bo.AntivirusInfoType;
import io.netty.util.internal.ObjectUtil;

public class Socks5CommandType implements Comparable<Socks5CommandType> {
    public static final Socks5CommandType BIND = new Socks5CommandType(2, DeviceBindStatusResult.DeviceBindStatus.BIND);
    public static final Socks5CommandType CONNECT = new Socks5CommandType(1, "CONNECT");
    public static final Socks5CommandType UDP_ASSOCIATE = new Socks5CommandType(3, "UDP_ASSOCIATE");
    private final byte byteValue;
    private final String name;
    private String text;

    public Socks5CommandType(int i10) {
        this(i10, AntivirusInfoType.UNKNOWN);
    }

    public Socks5CommandType(int i10, String str) {
        this.name = (String) ObjectUtil.checkNotNull(str, "name");
        this.byteValue = (byte) i10;
    }

    public static Socks5CommandType valueOf(byte b10) {
        return b10 != 1 ? b10 != 2 ? b10 != 3 ? new Socks5CommandType(b10) : UDP_ASSOCIATE : BIND : CONNECT;
    }

    public byte byteValue() {
        return this.byteValue;
    }

    public int compareTo(Socks5CommandType socks5CommandType) {
        return this.byteValue - socks5CommandType.byteValue;
    }

    public boolean equals(Object obj) {
        return (obj instanceof Socks5CommandType) && this.byteValue == ((Socks5CommandType) obj).byteValue;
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
