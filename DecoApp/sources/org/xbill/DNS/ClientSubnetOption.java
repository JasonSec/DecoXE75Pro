package org.xbill.DNS;

import com.tplink.tpm5.component.more.wan.b;
import java.net.InetAddress;
import java.net.UnknownHostException;

public class ClientSubnetOption extends EDNSOption {
    private static final long serialVersionUID = -3868158449890266347L;
    private InetAddress address;
    private int family;
    private int scopeNetmask;
    private int sourceNetmask;

    ClientSubnetOption() {
        super(8);
    }

    public ClientSubnetOption(int i10, int i11, InetAddress inetAddress) {
        super(8);
        int familyOf = Address.familyOf(inetAddress);
        this.family = familyOf;
        this.sourceNetmask = checkMaskLength("source netmask", familyOf, i10);
        this.scopeNetmask = checkMaskLength("scope netmask", this.family, i11);
        InetAddress truncate = Address.truncate(inetAddress, i10);
        this.address = truncate;
        if (!inetAddress.equals(truncate)) {
            throw new IllegalArgumentException("source netmask is not valid for address");
        }
    }

    public ClientSubnetOption(int i10, InetAddress inetAddress) {
        this(i10, 0, inetAddress);
    }

    private static int checkMaskLength(String str, int i10, int i11) {
        int addressLength = Address.addressLength(i10) * 8;
        if (i11 >= 0 && i11 <= addressLength) {
            return i11;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("\"");
        stringBuffer.append(str);
        stringBuffer.append("\" ");
        stringBuffer.append(i11);
        stringBuffer.append(" must be in the range [0..");
        stringBuffer.append(addressLength);
        stringBuffer.append("]");
        throw new IllegalArgumentException(stringBuffer.toString());
    }

    public InetAddress getAddress() {
        return this.address;
    }

    public int getFamily() {
        return this.family;
    }

    public int getScopeNetmask() {
        return this.scopeNetmask;
    }

    public int getSourceNetmask() {
        return this.sourceNetmask;
    }

    /* access modifiers changed from: package-private */
    public void optionFromWire(DNSInput dNSInput) throws WireParseException {
        int readU16 = dNSInput.readU16();
        this.family = readU16;
        if (readU16 == 1 || readU16 == 2) {
            int readU8 = dNSInput.readU8();
            this.sourceNetmask = readU8;
            if (readU8 <= Address.addressLength(this.family) * 8) {
                int readU82 = dNSInput.readU8();
                this.scopeNetmask = readU82;
                if (readU82 <= Address.addressLength(this.family) * 8) {
                    byte[] readByteArray = dNSInput.readByteArray();
                    if (readByteArray.length == (this.sourceNetmask + 7) / 8) {
                        byte[] bArr = new byte[Address.addressLength(this.family)];
                        System.arraycopy(readByteArray, 0, bArr, 0, readByteArray.length);
                        try {
                            InetAddress byAddress = InetAddress.getByAddress(bArr);
                            this.address = byAddress;
                            if (!Address.truncate(byAddress, this.sourceNetmask).equals(this.address)) {
                                throw new WireParseException("invalid padding");
                            }
                        } catch (UnknownHostException e10) {
                            throw new WireParseException("invalid address", e10);
                        }
                    } else {
                        throw new WireParseException("invalid address");
                    }
                } else {
                    throw new WireParseException("invalid scope netmask");
                }
            } else {
                throw new WireParseException("invalid source netmask");
            }
        } else {
            throw new WireParseException("unknown address family");
        }
    }

    /* access modifiers changed from: package-private */
    public String optionToString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.address.getHostAddress());
        stringBuffer.append(b.K);
        stringBuffer.append(this.sourceNetmask);
        stringBuffer.append(", scope netmask ");
        stringBuffer.append(this.scopeNetmask);
        return stringBuffer.toString();
    }

    /* access modifiers changed from: package-private */
    public void optionToWire(DNSOutput dNSOutput) {
        dNSOutput.writeU16(this.family);
        dNSOutput.writeU8(this.sourceNetmask);
        dNSOutput.writeU8(this.scopeNetmask);
        dNSOutput.writeByteArray(this.address.getAddress(), 0, (this.sourceNetmask + 7) / 8);
    }
}
