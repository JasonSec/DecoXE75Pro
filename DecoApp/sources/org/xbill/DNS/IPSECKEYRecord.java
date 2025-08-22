package org.xbill.DNS;

import com.alibaba.android.arouter.utils.b;
import java.io.IOException;
import java.net.Inet6Address;
import java.net.InetAddress;

public class IPSECKEYRecord extends Record {
    private static final long serialVersionUID = 3050449702765909687L;
    private int algorithmType;
    private Object gateway;
    private int gatewayType;
    private byte[] key;
    private int precedence;

    public static class Algorithm {
        public static final int DSA = 1;
        public static final int RSA = 2;

        private Algorithm() {
        }
    }

    public static class Gateway {
        public static final int IPv4 = 1;
        public static final int IPv6 = 2;
        public static final int Name = 3;
        public static final int None = 0;

        private Gateway() {
        }
    }

    IPSECKEYRecord() {
    }

    public IPSECKEYRecord(Name name, int i10, long j10, int i11, int i12, int i13, Object obj, byte[] bArr) {
        super(name, 45, i10, j10);
        Name name2;
        this.precedence = Record.checkU8("precedence", i11);
        this.gatewayType = Record.checkU8("gatewayType", i12);
        this.algorithmType = Record.checkU8("algorithmType", i13);
        if (i12 != 0) {
            if (i12 != 1) {
                if (i12 != 2) {
                    if (i12 != 3) {
                        throw new IllegalArgumentException("\"gatewayType\" must be between 0 and 3");
                    } else if (obj instanceof Name) {
                        name2 = Record.checkName("gateway", (Name) obj);
                    } else {
                        throw new IllegalArgumentException("\"gateway\" must be a DNS name");
                    }
                } else if (!(obj instanceof Inet6Address)) {
                    throw new IllegalArgumentException("\"gateway\" must be an IPv6 address");
                }
            } else if (!(obj instanceof InetAddress)) {
                throw new IllegalArgumentException("\"gateway\" must be an IPv4 address");
            }
            this.gateway = obj;
            this.key = bArr;
        }
        name2 = null;
        this.gateway = name2;
        this.key = bArr;
    }

    public int getAlgorithmType() {
        return this.algorithmType;
    }

    public Object getGateway() {
        return this.gateway;
    }

    public int getGatewayType() {
        return this.gatewayType;
    }

    public byte[] getKey() {
        return this.key;
    }

    /* access modifiers changed from: package-private */
    public Record getObject() {
        return new IPSECKEYRecord();
    }

    public int getPrecedence() {
        return this.precedence;
    }

    /* access modifiers changed from: package-private */
    public void rdataFromString(Tokenizer tokenizer, Name name) throws IOException {
        Object obj;
        this.precedence = tokenizer.getUInt8();
        this.gatewayType = tokenizer.getUInt8();
        this.algorithmType = tokenizer.getUInt8();
        int i10 = this.gatewayType;
        if (i10 != 0) {
            int i11 = 1;
            if (i10 != 1) {
                i11 = 2;
                if (i10 != 2) {
                    if (i10 == 3) {
                        obj = tokenizer.getName(name);
                    } else {
                        throw new WireParseException("invalid gateway type");
                    }
                }
            }
            obj = tokenizer.getAddress(i11);
        } else if (tokenizer.getString().equals(b.f17338h)) {
            obj = null;
        } else {
            throw new TextParseException("invalid gateway format");
        }
        this.gateway = obj;
        this.key = tokenizer.getBase64(false);
    }

    /* access modifiers changed from: package-private */
    public void rrFromWire(DNSInput dNSInput) throws IOException {
        Object obj;
        this.precedence = dNSInput.readU8();
        this.gatewayType = dNSInput.readU8();
        this.algorithmType = dNSInput.readU8();
        int i10 = this.gatewayType;
        if (i10 == 0) {
            obj = null;
        } else if (i10 == 1) {
            obj = InetAddress.getByAddress(dNSInput.readByteArray(4));
        } else if (i10 == 2) {
            obj = InetAddress.getByAddress(dNSInput.readByteArray(16));
        } else if (i10 == 3) {
            obj = new Name(dNSInput);
        } else {
            throw new WireParseException("invalid gateway type");
        }
        this.gateway = obj;
        if (dNSInput.remaining() > 0) {
            this.key = dNSInput.readByteArray();
        }
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0045  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String rrToString() {
        /*
            r4 = this;
            java.lang.StringBuffer r0 = new java.lang.StringBuffer
            r0.<init>()
            int r1 = r4.precedence
            r0.append(r1)
            java.lang.String r1 = " "
            r0.append(r1)
            int r2 = r4.gatewayType
            r0.append(r2)
            r0.append(r1)
            int r2 = r4.algorithmType
            r0.append(r2)
            r0.append(r1)
            int r2 = r4.gatewayType
            if (r2 == 0) goto L_0x003c
            r3 = 1
            if (r2 == r3) goto L_0x0033
            r3 = 2
            if (r2 == r3) goto L_0x0033
            r3 = 3
            if (r2 == r3) goto L_0x002d
            goto L_0x0041
        L_0x002d:
            java.lang.Object r2 = r4.gateway
            r0.append(r2)
            goto L_0x0041
        L_0x0033:
            java.lang.Object r2 = r4.gateway
            java.net.InetAddress r2 = (java.net.InetAddress) r2
            java.lang.String r2 = r2.getHostAddress()
            goto L_0x003e
        L_0x003c:
            java.lang.String r2 = "."
        L_0x003e:
            r0.append(r2)
        L_0x0041:
            byte[] r2 = r4.key
            if (r2 == 0) goto L_0x0051
            r0.append(r1)
            byte[] r1 = r4.key
            java.lang.String r1 = org.xbill.DNS.utils.base64.toString(r1)
            r0.append(r1)
        L_0x0051:
            java.lang.String r0 = r0.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.xbill.DNS.IPSECKEYRecord.rrToString():java.lang.String");
    }

    /* access modifiers changed from: package-private */
    public void rrToWire(DNSOutput dNSOutput, Compression compression, boolean z10) {
        dNSOutput.writeU8(this.precedence);
        dNSOutput.writeU8(this.gatewayType);
        dNSOutput.writeU8(this.algorithmType);
        int i10 = this.gatewayType;
        if (i10 == 1 || i10 == 2) {
            dNSOutput.writeByteArray(((InetAddress) this.gateway).getAddress());
        } else if (i10 == 3) {
            ((Name) this.gateway).toWire(dNSOutput, (Compression) null, z10);
        }
        byte[] bArr = this.key;
        if (bArr != null) {
            dNSOutput.writeByteArray(bArr);
        }
    }
}
