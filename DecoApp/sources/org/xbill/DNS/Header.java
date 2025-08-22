package org.xbill.DNS;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.io.IOException;
import java.util.Random;
import kl.a;

public class Header implements Cloneable {
    public static final int LENGTH = 12;
    private static Random random = new Random();
    private int[] counts;
    private int flags;

    /* renamed from: id  reason: collision with root package name */
    private int f103651id;

    public Header() {
        init();
    }

    public Header(int i10) {
        init();
        setID(i10);
    }

    Header(DNSInput dNSInput) throws IOException {
        this(dNSInput.readU16());
        this.flags = dNSInput.readU16();
        int i10 = 0;
        while (true) {
            int[] iArr = this.counts;
            if (i10 < iArr.length) {
                iArr[i10] = dNSInput.readU16();
                i10++;
            } else {
                return;
            }
        }
    }

    public Header(byte[] bArr) throws IOException {
        this(new DNSInput(bArr));
    }

    private static void checkFlag(int i10) {
        if (!validFlag(i10)) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("invalid flag bit ");
            stringBuffer.append(i10);
            throw new IllegalArgumentException(stringBuffer.toString());
        }
    }

    private void init() {
        this.counts = new int[4];
        this.flags = 0;
        this.f103651id = -1;
    }

    static int setFlag(int i10, int i11, boolean z10) {
        checkFlag(i11);
        int i12 = 1 << (15 - i11);
        return z10 ? i10 | i12 : i10 & (~i12);
    }

    private static boolean validFlag(int i10) {
        return i10 >= 0 && i10 <= 15 && Flags.isFlag(i10);
    }

    public Object clone() {
        Header header = new Header();
        header.f103651id = this.f103651id;
        header.flags = this.flags;
        int[] iArr = this.counts;
        System.arraycopy(iArr, 0, header.counts, 0, iArr.length);
        return header;
    }

    /* access modifiers changed from: package-private */
    public void decCount(int i10) {
        int[] iArr = this.counts;
        int i11 = iArr[i10];
        if (i11 != 0) {
            iArr[i10] = i11 - 1;
            return;
        }
        throw new IllegalStateException("DNS section count cannot be decremented");
    }

    public int getCount(int i10) {
        return this.counts[i10];
    }

    public boolean getFlag(int i10) {
        checkFlag(i10);
        return ((1 << (15 - i10)) & this.flags) != 0;
    }

    /* access modifiers changed from: package-private */
    public boolean[] getFlags() {
        boolean[] zArr = new boolean[16];
        for (int i10 = 0; i10 < 16; i10++) {
            if (validFlag(i10)) {
                zArr[i10] = getFlag(i10);
            }
        }
        return zArr;
    }

    /* access modifiers changed from: package-private */
    public int getFlagsByte() {
        return this.flags;
    }

    public int getID() {
        int i10;
        int i11 = this.f103651id;
        if (i11 >= 0) {
            return i11;
        }
        synchronized (this) {
            if (this.f103651id < 0) {
                this.f103651id = random.nextInt(65535);
            }
            i10 = this.f103651id;
        }
        return i10;
    }

    public int getOpcode() {
        return (this.flags >> 11) & 15;
    }

    public int getRcode() {
        return this.flags & 15;
    }

    /* access modifiers changed from: package-private */
    public void incCount(int i10) {
        int[] iArr = this.counts;
        int i11 = iArr[i10];
        if (i11 != 65535) {
            iArr[i10] = i11 + 1;
            return;
        }
        throw new IllegalStateException("DNS section count cannot be incremented");
    }

    public String printFlags() {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i10 = 0; i10 < 16; i10++) {
            if (validFlag(i10) && getFlag(i10)) {
                stringBuffer.append(Flags.string(i10));
                stringBuffer.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            }
        }
        return stringBuffer.toString();
    }

    /* access modifiers changed from: package-private */
    public void setCount(int i10, int i11) {
        if (i11 < 0 || i11 > 65535) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("DNS section count ");
            stringBuffer.append(i11);
            stringBuffer.append(" is out of range");
            throw new IllegalArgumentException(stringBuffer.toString());
        }
        this.counts[i10] = i11;
    }

    public void setFlag(int i10) {
        checkFlag(i10);
        this.flags = setFlag(this.flags, i10, true);
    }

    public void setID(int i10) {
        if (i10 < 0 || i10 > 65535) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("DNS message ID ");
            stringBuffer.append(i10);
            stringBuffer.append(" is out of range");
            throw new IllegalArgumentException(stringBuffer.toString());
        }
        this.f103651id = i10;
    }

    public void setOpcode(int i10) {
        if (i10 < 0 || i10 > 15) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("DNS Opcode ");
            stringBuffer.append(i10);
            stringBuffer.append("is out of range");
            throw new IllegalArgumentException(stringBuffer.toString());
        }
        this.flags = (i10 << 11) | (this.flags & 34815);
    }

    public void setRcode(int i10) {
        if (i10 < 0 || i10 > 15) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("DNS Rcode ");
            stringBuffer.append(i10);
            stringBuffer.append(" is out of range");
            throw new IllegalArgumentException(stringBuffer.toString());
        }
        this.flags = i10 | (this.flags & -16);
    }

    public String toString() {
        return toStringWithRcode(getRcode());
    }

    /* access modifiers changed from: package-private */
    public String toStringWithRcode(int i10) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(";; ->>HEADER<<- ");
        StringBuffer stringBuffer2 = new StringBuffer();
        stringBuffer2.append("opcode: ");
        stringBuffer2.append(Opcode.string(getOpcode()));
        stringBuffer.append(stringBuffer2.toString());
        StringBuffer stringBuffer3 = new StringBuffer();
        stringBuffer3.append(", status: ");
        stringBuffer3.append(Rcode.string(i10));
        stringBuffer.append(stringBuffer3.toString());
        StringBuffer stringBuffer4 = new StringBuffer();
        stringBuffer4.append(", id: ");
        stringBuffer4.append(getID());
        stringBuffer.append(stringBuffer4.toString());
        stringBuffer.append("\n");
        StringBuffer stringBuffer5 = new StringBuffer();
        stringBuffer5.append(";; flags: ");
        stringBuffer5.append(printFlags());
        stringBuffer.append(stringBuffer5.toString());
        stringBuffer.append("; ");
        for (int i11 = 0; i11 < 4; i11++) {
            StringBuffer stringBuffer6 = new StringBuffer();
            stringBuffer6.append(Section.string(i11));
            stringBuffer6.append(a.f87086c);
            stringBuffer6.append(getCount(i11));
            stringBuffer6.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            stringBuffer.append(stringBuffer6.toString());
        }
        return stringBuffer.toString();
    }

    /* access modifiers changed from: package-private */
    public void toWire(DNSOutput dNSOutput) {
        dNSOutput.writeU16(getID());
        dNSOutput.writeU16(this.flags);
        int i10 = 0;
        while (true) {
            int[] iArr = this.counts;
            if (i10 < iArr.length) {
                dNSOutput.writeU16(iArr[i10]);
                i10++;
            } else {
                return;
            }
        }
    }

    public byte[] toWire() {
        DNSOutput dNSOutput = new DNSOutput();
        toWire(dNSOutput);
        return dNSOutput.toByteArray();
    }

    public void unsetFlag(int i10) {
        checkFlag(i10);
        this.flags = setFlag(this.flags, i10, false);
    }
}
