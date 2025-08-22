package org.xbill.DNS;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.tpm5.component.more.wan.b;
import java.io.IOException;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.xbill.DNS.Tokenizer;
import org.xbill.DNS.utils.base16;

public class APLRecord extends Record {
    private static final long serialVersionUID = -1348173791712935864L;
    private List elements;

    public static class Element {
        public final Object address;
        public final int family;
        public final boolean negative;
        public final int prefixLength;

        private Element(int i10, boolean z10, Object obj, int i11) {
            this.family = i10;
            this.negative = z10;
            this.address = obj;
            this.prefixLength = i11;
            if (!APLRecord.validatePrefixLength(i10, i11)) {
                throw new IllegalArgumentException("invalid prefix length");
            }
        }

        public Element(boolean z10, InetAddress inetAddress, int i10) {
            this(Address.familyOf(inetAddress), z10, inetAddress, i10);
        }

        public boolean equals(Object obj) {
            if (obj == null || !(obj instanceof Element)) {
                return false;
            }
            Element element = (Element) obj;
            return this.family == element.family && this.negative == element.negative && this.prefixLength == element.prefixLength && this.address.equals(element.address);
        }

        public int hashCode() {
            return this.address.hashCode() + this.prefixLength + (this.negative ? 1 : 0);
        }

        public String toString() {
            StringBuffer stringBuffer = new StringBuffer();
            if (this.negative) {
                stringBuffer.append("!");
            }
            stringBuffer.append(this.family);
            stringBuffer.append(":");
            int i10 = this.family;
            stringBuffer.append((i10 == 1 || i10 == 2) ? ((InetAddress) this.address).getHostAddress() : base16.toString((byte[]) this.address));
            stringBuffer.append(b.K);
            stringBuffer.append(this.prefixLength);
            return stringBuffer.toString();
        }
    }

    APLRecord() {
    }

    public APLRecord(Name name, int i10, long j10, List list) {
        super(name, 42, i10, j10);
        this.elements = new ArrayList(list.size());
        for (Object next : list) {
            if (next instanceof Element) {
                Element element = (Element) next;
                int i11 = element.family;
                if (i11 == 1 || i11 == 2) {
                    this.elements.add(element);
                } else {
                    throw new IllegalArgumentException("unknown family");
                }
            } else {
                throw new IllegalArgumentException("illegal element");
            }
        }
    }

    private static int addressLength(byte[] bArr) {
        for (int length = bArr.length - 1; length >= 0; length--) {
            if (bArr[length] != 0) {
                return length + 1;
            }
        }
        return 0;
    }

    private static byte[] parseAddress(byte[] bArr, int i10) throws WireParseException {
        if (bArr.length > i10) {
            throw new WireParseException("invalid address length");
        } else if (bArr.length == i10) {
            return bArr;
        } else {
            byte[] bArr2 = new byte[i10];
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            return bArr2;
        }
    }

    /* access modifiers changed from: private */
    public static boolean validatePrefixLength(int i10, int i11) {
        if (i11 < 0 || i11 >= 256) {
            return false;
        }
        return (i10 != 1 || i11 <= 32) && (i10 != 2 || i11 <= 128);
    }

    public List getElements() {
        return this.elements;
    }

    /* access modifiers changed from: package-private */
    public Record getObject() {
        return new APLRecord();
    }

    /* access modifiers changed from: package-private */
    public void rdataFromString(Tokenizer tokenizer, Name name) throws IOException {
        this.elements = new ArrayList(1);
        while (true) {
            Tokenizer.Token token = tokenizer.get();
            if (!token.isString()) {
                tokenizer.unget();
                return;
            }
            String str = token.value;
            boolean startsWith = str.startsWith("!");
            int indexOf = str.indexOf(58, startsWith ? 1 : 0);
            if (indexOf >= 0) {
                int indexOf2 = str.indexOf(47, indexOf);
                if (indexOf2 >= 0) {
                    String substring = str.substring(startsWith, indexOf);
                    String substring2 = str.substring(indexOf + 1, indexOf2);
                    String substring3 = str.substring(indexOf2 + 1);
                    try {
                        int parseInt = Integer.parseInt(substring);
                        if (parseInt == 1 || parseInt == 2) {
                            try {
                                int parseInt2 = Integer.parseInt(substring3);
                                if (validatePrefixLength(parseInt, parseInt2)) {
                                    byte[] byteArray = Address.toByteArray(substring2, parseInt);
                                    if (byteArray != null) {
                                        this.elements.add(new Element(startsWith, InetAddress.getByAddress(byteArray), parseInt2));
                                    } else {
                                        StringBuffer stringBuffer = new StringBuffer();
                                        stringBuffer.append("invalid IP address ");
                                        stringBuffer.append(substring2);
                                        throw tokenizer.exception(stringBuffer.toString());
                                    }
                                } else {
                                    throw tokenizer.exception("invalid prefix length");
                                }
                            } catch (NumberFormatException unused) {
                                throw tokenizer.exception("invalid prefix length");
                            }
                        } else {
                            throw tokenizer.exception("unknown family");
                        }
                    } catch (NumberFormatException unused2) {
                        throw tokenizer.exception("invalid family");
                    }
                } else {
                    throw tokenizer.exception("invalid address prefix element");
                }
            } else {
                throw tokenizer.exception("invalid address prefix element");
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void rrFromWire(DNSInput dNSInput) throws IOException {
        this.elements = new ArrayList(1);
        while (dNSInput.remaining() != 0) {
            int readU16 = dNSInput.readU16();
            int readU8 = dNSInput.readU8();
            int readU82 = dNSInput.readU8();
            boolean z10 = (readU82 & 128) != 0;
            byte[] readByteArray = dNSInput.readByteArray(readU82 & -129);
            if (validatePrefixLength(readU16, readU8)) {
                this.elements.add((readU16 == 1 || readU16 == 2) ? new Element(z10, InetAddress.getByAddress(parseAddress(readByteArray, Address.addressLength(readU16))), readU8) : new Element(readU16, z10, readByteArray, readU8));
            } else {
                throw new WireParseException("invalid prefix length");
            }
        }
    }

    /* access modifiers changed from: package-private */
    public String rrToString() {
        StringBuffer stringBuffer = new StringBuffer();
        Iterator it2 = this.elements.iterator();
        while (it2.hasNext()) {
            stringBuffer.append((Element) it2.next());
            if (it2.hasNext()) {
                stringBuffer.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            }
        }
        return stringBuffer.toString();
    }

    /* access modifiers changed from: package-private */
    public void rrToWire(DNSOutput dNSOutput, Compression compression, boolean z10) {
        int i10;
        byte[] bArr;
        for (Element element : this.elements) {
            int i11 = element.family;
            if (i11 == 1 || i11 == 2) {
                bArr = ((InetAddress) element.address).getAddress();
                i10 = addressLength(bArr);
            } else {
                bArr = (byte[]) element.address;
                i10 = bArr.length;
            }
            int i12 = element.negative ? i10 | 128 : i10;
            dNSOutput.writeU16(element.family);
            dNSOutput.writeU8(element.prefixLength);
            dNSOutput.writeU8(i12);
            dNSOutput.writeByteArray(bArr, 0, i10);
        }
    }
}
