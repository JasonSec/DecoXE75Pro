package org.xbill.DNS;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.Serializable;
import java.text.DecimalFormat;
import java.util.Arrays;
import org.xbill.DNS.Tokenizer;
import org.xbill.DNS.utils.base16;

public abstract class Record implements Cloneable, Comparable, Serializable {
    private static final DecimalFormat byteFormat;
    private static final long serialVersionUID = 2694906050116005466L;
    protected int dclass;
    protected Name name;
    protected long ttl;
    protected int type;

    static {
        DecimalFormat decimalFormat = new DecimalFormat();
        byteFormat = decimalFormat;
        decimalFormat.setMinimumIntegerDigits(3);
    }

    protected Record() {
    }

    Record(Name name2, int i10, int i11, long j10) {
        if (name2.isAbsolute()) {
            Type.check(i10);
            DClass.check(i11);
            TTL.check(j10);
            this.name = name2;
            this.type = i10;
            this.dclass = i11;
            this.ttl = j10;
            return;
        }
        throw new RelativeNameException(name2);
    }

    protected static byte[] byteArrayFromString(String str) throws TextParseException {
        boolean z10;
        byte[] bytes = str.getBytes();
        int i10 = 0;
        while (true) {
            if (i10 >= bytes.length) {
                z10 = false;
                break;
            } else if (bytes[i10] == 92) {
                z10 = true;
                break;
            } else {
                i10++;
            }
        }
        if (z10) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            int i11 = 0;
            boolean z11 = false;
            int i12 = 0;
            for (byte b10 : bytes) {
                if (z11) {
                    if (b10 >= 48 && b10 <= 57 && i11 < 3) {
                        i11++;
                        i12 = (i12 * 10) + (b10 - 48);
                        if (i12 > 255) {
                            throw new TextParseException("bad escape");
                        } else if (i11 >= 3) {
                            b10 = (byte) i12;
                        }
                    } else if (i11 > 0 && i11 < 3) {
                        throw new TextParseException("bad escape");
                    }
                    byteArrayOutputStream.write(b10);
                    z11 = false;
                } else if (b10 == 92) {
                    i11 = 0;
                    i12 = 0;
                    z11 = true;
                } else {
                    byteArrayOutputStream.write(b10);
                }
            }
            if (i11 > 0 && i11 < 3) {
                throw new TextParseException("bad escape");
            } else if (byteArrayOutputStream.toByteArray().length <= 255) {
                return byteArrayOutputStream.toByteArray();
            } else {
                throw new TextParseException("text string too long");
            }
        } else if (bytes.length <= 255) {
            return bytes;
        } else {
            throw new TextParseException("text string too long");
        }
    }

    protected static String byteArrayToString(byte[] bArr, boolean z10) {
        StringBuffer stringBuffer = new StringBuffer();
        if (z10) {
            stringBuffer.append('\"');
        }
        for (byte b10 : bArr) {
            byte b11 = b10 & 255;
            if (b11 < 32 || b11 >= Byte.MAX_VALUE) {
                stringBuffer.append('\\');
                stringBuffer.append(byteFormat.format((long) b11));
            } else {
                if (b11 == 34 || b11 == 92) {
                    stringBuffer.append('\\');
                }
                stringBuffer.append((char) b11);
            }
        }
        if (z10) {
            stringBuffer.append('\"');
        }
        return stringBuffer.toString();
    }

    static byte[] checkByteArrayLength(String str, byte[] bArr, int i10) {
        if (bArr.length <= 65535) {
            byte[] bArr2 = new byte[bArr.length];
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            return bArr2;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("\"");
        stringBuffer.append(str);
        stringBuffer.append("\" array must have no more than ");
        stringBuffer.append(i10);
        stringBuffer.append(" elements");
        throw new IllegalArgumentException(stringBuffer.toString());
    }

    static Name checkName(String str, Name name2) {
        if (name2.isAbsolute()) {
            return name2;
        }
        throw new RelativeNameException(name2);
    }

    static int checkU16(String str, int i10) {
        if (i10 >= 0 && i10 <= 65535) {
            return i10;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("\"");
        stringBuffer.append(str);
        stringBuffer.append("\" ");
        stringBuffer.append(i10);
        stringBuffer.append(" must be an unsigned 16 bit value");
        throw new IllegalArgumentException(stringBuffer.toString());
    }

    static long checkU32(String str, long j10) {
        if (j10 >= 0 && j10 <= 4294967295L) {
            return j10;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("\"");
        stringBuffer.append(str);
        stringBuffer.append("\" ");
        stringBuffer.append(j10);
        stringBuffer.append(" must be an unsigned 32 bit value");
        throw new IllegalArgumentException(stringBuffer.toString());
    }

    static int checkU8(String str, int i10) {
        if (i10 >= 0 && i10 <= 255) {
            return i10;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("\"");
        stringBuffer.append(str);
        stringBuffer.append("\" ");
        stringBuffer.append(i10);
        stringBuffer.append(" must be an unsigned 8 bit value");
        throw new IllegalArgumentException(stringBuffer.toString());
    }

    public static Record fromString(Name name2, int i10, int i11, long j10, String str, Name name3) throws IOException {
        return fromString(name2, i10, i11, j10, new Tokenizer(str), name3);
    }

    public static Record fromString(Name name2, int i10, int i11, long j10, Tokenizer tokenizer, Name name3) throws IOException {
        if (name2.isAbsolute()) {
            Type.check(i10);
            DClass.check(i11);
            TTL.check(j10);
            Tokenizer.Token token = tokenizer.get();
            if (token.type != 3 || !token.value.equals("\\#")) {
                tokenizer.unget();
                Record emptyRecord = getEmptyRecord(name2, i10, i11, j10, true);
                emptyRecord.rdataFromString(tokenizer, name3);
                int i12 = tokenizer.get().type;
                if (i12 == 1 || i12 == 0) {
                    return emptyRecord;
                }
                throw tokenizer.exception("unexpected tokens at end of record");
            }
            int uInt16 = tokenizer.getUInt16();
            byte[] hex = tokenizer.getHex();
            if (hex == null) {
                hex = new byte[0];
            }
            if (uInt16 == hex.length) {
                return newRecord(name2, i10, i11, j10, uInt16, new DNSInput(hex));
            }
            throw tokenizer.exception("invalid unknown RR encoding: length mismatch");
        }
        throw new RelativeNameException(name2);
    }

    static Record fromWire(DNSInput dNSInput, int i10) throws IOException {
        return fromWire(dNSInput, i10, false);
    }

    static Record fromWire(DNSInput dNSInput, int i10, boolean z10) throws IOException {
        Name name2 = new Name(dNSInput);
        int readU16 = dNSInput.readU16();
        int readU162 = dNSInput.readU16();
        if (i10 == 0) {
            return newRecord(name2, readU16, readU162);
        }
        long readU32 = dNSInput.readU32();
        int readU163 = dNSInput.readU16();
        return (readU163 == 0 && z10 && (i10 == 1 || i10 == 2)) ? newRecord(name2, readU16, readU162, readU32) : newRecord(name2, readU16, readU162, readU32, readU163, dNSInput);
    }

    public static Record fromWire(byte[] bArr, int i10) throws IOException {
        return fromWire(new DNSInput(bArr), i10, false);
    }

    private static final Record getEmptyRecord(Name name2, int i10, int i11, long j10, boolean z10) {
        Record record;
        if (z10) {
            Record proto = Type.getProto(i10);
            record = proto != null ? proto.getObject() : new UNKRecord();
        } else {
            record = new EmptyRecord();
        }
        record.name = name2;
        record.type = i10;
        record.dclass = i11;
        record.ttl = j10;
        return record;
    }

    public static Record newRecord(Name name2, int i10, int i11) {
        return newRecord(name2, i10, i11, 0);
    }

    public static Record newRecord(Name name2, int i10, int i11, long j10) {
        if (name2.isAbsolute()) {
            Type.check(i10);
            DClass.check(i11);
            TTL.check(j10);
            return getEmptyRecord(name2, i10, i11, j10, false);
        }
        throw new RelativeNameException(name2);
    }

    private static Record newRecord(Name name2, int i10, int i11, long j10, int i12, DNSInput dNSInput) throws IOException {
        Record emptyRecord = getEmptyRecord(name2, i10, i11, j10, dNSInput != null);
        if (dNSInput != null) {
            if (dNSInput.remaining() >= i12) {
                dNSInput.setActive(i12);
                emptyRecord.rrFromWire(dNSInput);
                if (dNSInput.remaining() <= 0) {
                    dNSInput.clearActive();
                } else {
                    throw new WireParseException("invalid record length");
                }
            } else {
                throw new WireParseException("truncated record");
            }
        }
        return emptyRecord;
    }

    public static Record newRecord(Name name2, int i10, int i11, long j10, int i12, byte[] bArr) {
        if (name2.isAbsolute()) {
            Type.check(i10);
            DClass.check(i11);
            TTL.check(j10);
            try {
                return newRecord(name2, i10, i11, j10, i12, bArr != null ? new DNSInput(bArr) : null);
            } catch (IOException unused) {
                return null;
            }
        } else {
            throw new RelativeNameException(name2);
        }
    }

    public static Record newRecord(Name name2, int i10, int i11, long j10, byte[] bArr) {
        return newRecord(name2, i10, i11, j10, bArr.length, bArr);
    }

    private void toWireCanonical(DNSOutput dNSOutput, boolean z10) {
        this.name.toWireCanonical(dNSOutput);
        dNSOutput.writeU16(this.type);
        dNSOutput.writeU16(this.dclass);
        dNSOutput.writeU32(z10 ? 0 : this.ttl);
        int current = dNSOutput.current();
        dNSOutput.writeU16(0);
        rrToWire(dNSOutput, (Compression) null, true);
        dNSOutput.writeU16At((dNSOutput.current() - current) - 2, current);
    }

    private byte[] toWireCanonical(boolean z10) {
        DNSOutput dNSOutput = new DNSOutput();
        toWireCanonical(dNSOutput, z10);
        return dNSOutput.toByteArray();
    }

    protected static String unknownToString(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("\\# ");
        stringBuffer.append(bArr.length);
        stringBuffer.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
        stringBuffer.append(base16.toString(bArr));
        return stringBuffer.toString();
    }

    /* access modifiers changed from: package-private */
    public Record cloneRecord() {
        try {
            return (Record) clone();
        } catch (CloneNotSupportedException unused) {
            throw new IllegalStateException();
        }
    }

    public int compareTo(Object obj) {
        Record record = (Record) obj;
        int i10 = 0;
        if (this == record) {
            return 0;
        }
        int compareTo = this.name.compareTo(record.name);
        if (compareTo != 0) {
            return compareTo;
        }
        int i11 = this.dclass - record.dclass;
        if (i11 != 0) {
            return i11;
        }
        int i12 = this.type - record.type;
        if (i12 != 0) {
            return i12;
        }
        byte[] rdataToWireCanonical = rdataToWireCanonical();
        byte[] rdataToWireCanonical2 = record.rdataToWireCanonical();
        while (i10 < rdataToWireCanonical.length && i10 < rdataToWireCanonical2.length) {
            int i13 = (rdataToWireCanonical[i10] & 255) - (rdataToWireCanonical2[i10] & 255);
            if (i13 != 0) {
                return i13;
            }
            i10++;
        }
        return rdataToWireCanonical.length - rdataToWireCanonical2.length;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof Record)) {
            Record record = (Record) obj;
            if (this.type == record.type && this.dclass == record.dclass && this.name.equals(record.name)) {
                return Arrays.equals(rdataToWireCanonical(), record.rdataToWireCanonical());
            }
        }
        return false;
    }

    public Name getAdditionalName() {
        return null;
    }

    public int getDClass() {
        return this.dclass;
    }

    public Name getName() {
        return this.name;
    }

    /* access modifiers changed from: package-private */
    public abstract Record getObject();

    public int getRRsetType() {
        int i10 = this.type;
        return i10 == 46 ? ((RRSIGRecord) this).getTypeCovered() : i10;
    }

    public long getTTL() {
        return this.ttl;
    }

    public int getType() {
        return this.type;
    }

    public int hashCode() {
        int i10 = 0;
        for (byte b10 : toWireCanonical(true)) {
            i10 += (i10 << 3) + (b10 & 255);
        }
        return i10;
    }

    /* access modifiers changed from: package-private */
    public abstract void rdataFromString(Tokenizer tokenizer, Name name2) throws IOException;

    public String rdataToString() {
        return rrToString();
    }

    public byte[] rdataToWireCanonical() {
        DNSOutput dNSOutput = new DNSOutput();
        rrToWire(dNSOutput, (Compression) null, true);
        return dNSOutput.toByteArray();
    }

    /* access modifiers changed from: package-private */
    public abstract void rrFromWire(DNSInput dNSInput) throws IOException;

    /* access modifiers changed from: package-private */
    public abstract String rrToString();

    /* access modifiers changed from: package-private */
    public abstract void rrToWire(DNSOutput dNSOutput, Compression compression, boolean z10);

    public boolean sameRRset(Record record) {
        return getRRsetType() == record.getRRsetType() && this.dclass == record.dclass && this.name.equals(record.name);
    }

    /* access modifiers changed from: package-private */
    public void setTTL(long j10) {
        this.ttl = j10;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.name);
        if (stringBuffer.length() < 8) {
            stringBuffer.append("\t");
        }
        if (stringBuffer.length() < 16) {
            stringBuffer.append("\t");
        }
        stringBuffer.append("\t");
        if (Options.check("BINDTTL")) {
            stringBuffer.append(TTL.format(this.ttl));
        } else {
            stringBuffer.append(this.ttl);
        }
        stringBuffer.append("\t");
        if (this.dclass != 1 || !Options.check("noPrintIN")) {
            stringBuffer.append(DClass.string(this.dclass));
            stringBuffer.append("\t");
        }
        stringBuffer.append(Type.string(this.type));
        String rrToString = rrToString();
        if (!rrToString.equals("")) {
            stringBuffer.append("\t");
            stringBuffer.append(rrToString);
        }
        return stringBuffer.toString();
    }

    /* access modifiers changed from: package-private */
    public void toWire(DNSOutput dNSOutput, int i10, Compression compression) {
        this.name.toWire(dNSOutput, compression);
        dNSOutput.writeU16(this.type);
        dNSOutput.writeU16(this.dclass);
        if (i10 != 0) {
            dNSOutput.writeU32(this.ttl);
            int current = dNSOutput.current();
            dNSOutput.writeU16(0);
            rrToWire(dNSOutput, compression, false);
            dNSOutput.writeU16At((dNSOutput.current() - current) - 2, current);
        }
    }

    public byte[] toWire(int i10) {
        DNSOutput dNSOutput = new DNSOutput();
        toWire(dNSOutput, i10, (Compression) null);
        return dNSOutput.toByteArray();
    }

    public byte[] toWireCanonical() {
        return toWireCanonical(false);
    }

    /* access modifiers changed from: package-private */
    public Record withDClass(int i10, long j10) {
        Record cloneRecord = cloneRecord();
        cloneRecord.dclass = i10;
        cloneRecord.ttl = j10;
        return cloneRecord;
    }

    public Record withName(Name name2) {
        if (name2.isAbsolute()) {
            Record cloneRecord = cloneRecord();
            cloneRecord.name = name2;
            return cloneRecord;
        }
        throw new RelativeNameException(name2);
    }
}
