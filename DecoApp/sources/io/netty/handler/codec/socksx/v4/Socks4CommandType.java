package io.netty.handler.codec.socksx.v4;

import com.tplink.nbu.bean.provider.DeviceBindStatusResult;
import com.tplink.tpm5.component.antivirus.avira.reposity.bo.AntivirusInfoType;
import io.netty.util.internal.ObjectUtil;

public class Socks4CommandType implements Comparable<Socks4CommandType> {
    public static final Socks4CommandType BIND = new Socks4CommandType(2, DeviceBindStatusResult.DeviceBindStatus.BIND);
    public static final Socks4CommandType CONNECT = new Socks4CommandType(1, "CONNECT");
    private final byte byteValue;
    private final String name;
    private String text;

    public Socks4CommandType(int i10) {
        this(i10, AntivirusInfoType.UNKNOWN);
    }

    public Socks4CommandType(int i10, String str) {
        this.name = (String) ObjectUtil.checkNotNull(str, "name");
        this.byteValue = (byte) i10;
    }

    public static Socks4CommandType valueOf(byte b10) {
        return b10 != 1 ? b10 != 2 ? new Socks4CommandType(b10) : BIND : CONNECT;
    }

    public byte byteValue() {
        return this.byteValue;
    }

    public int compareTo(Socks4CommandType socks4CommandType) {
        return this.byteValue - socks4CommandType.byteValue;
    }

    public boolean equals(Object obj) {
        return (obj instanceof Socks4CommandType) && this.byteValue == ((Socks4CommandType) obj).byteValue;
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
