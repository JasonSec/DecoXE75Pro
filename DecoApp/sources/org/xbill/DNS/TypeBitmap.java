package org.xbill.DNS;

import java.io.IOException;
import java.io.Serializable;
import java.util.Iterator;
import java.util.TreeSet;
import org.xbill.DNS.Tokenizer;

final class TypeBitmap implements Serializable {
    private static final long serialVersionUID = -125354057735389003L;
    private TreeSet types;

    private TypeBitmap() {
        this.types = new TreeSet();
    }

    public TypeBitmap(DNSInput dNSInput) throws WireParseException {
        this();
        while (dNSInput.remaining() > 0) {
            if (dNSInput.remaining() >= 2) {
                int readU8 = dNSInput.readU8();
                if (readU8 >= -1) {
                    int readU82 = dNSInput.readU8();
                    if (readU82 <= dNSInput.remaining()) {
                        for (int i10 = 0; i10 < readU82; i10++) {
                            int readU83 = dNSInput.readU8();
                            if (readU83 != 0) {
                                for (int i11 = 0; i11 < 8; i11++) {
                                    if (((1 << (7 - i11)) & readU83) != 0) {
                                        this.types.add(Mnemonic.toInteger((readU8 * 256) + (i10 * 8) + i11));
                                    }
                                }
                            }
                        }
                    } else {
                        throw new WireParseException("invalid bitmap");
                    }
                } else {
                    throw new WireParseException("invalid ordering");
                }
            } else {
                throw new WireParseException("invalid bitmap descriptor");
            }
        }
    }

    public TypeBitmap(Tokenizer tokenizer) throws IOException {
        this();
        while (true) {
            Tokenizer.Token token = tokenizer.get();
            if (!token.isString()) {
                tokenizer.unget();
                return;
            }
            int value = Type.value(token.value);
            if (value >= 0) {
                this.types.add(Mnemonic.toInteger(value));
            } else {
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append("Invalid type: ");
                stringBuffer.append(token.value);
                throw tokenizer.exception(stringBuffer.toString());
            }
        }
    }

    public TypeBitmap(int[] iArr) {
        this();
        for (int i10 = 0; i10 < iArr.length; i10++) {
            Type.check(iArr[i10]);
            this.types.add(new Integer(iArr[i10]));
        }
    }

    private static void mapToWire(DNSOutput dNSOutput, TreeSet treeSet, int i10) {
        int intValue = ((((Integer) treeSet.last()).intValue() & 255) / 8) + 1;
        int[] iArr = new int[intValue];
        dNSOutput.writeU8(i10);
        dNSOutput.writeU8(intValue);
        Iterator it2 = treeSet.iterator();
        while (it2.hasNext()) {
            int intValue2 = ((Integer) it2.next()).intValue();
            int i11 = (intValue2 & 255) / 8;
            iArr[i11] = (1 << (7 - (intValue2 % 8))) | iArr[i11];
        }
        for (int i12 = 0; i12 < intValue; i12++) {
            dNSOutput.writeU8(iArr[i12]);
        }
    }

    public boolean contains(int i10) {
        return this.types.contains(Mnemonic.toInteger(i10));
    }

    public boolean empty() {
        return this.types.isEmpty();
    }

    public int[] toArray() {
        int[] iArr = new int[this.types.size()];
        Iterator it2 = this.types.iterator();
        int i10 = 0;
        while (it2.hasNext()) {
            iArr[i10] = ((Integer) it2.next()).intValue();
            i10++;
        }
        return iArr;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        Iterator it2 = this.types.iterator();
        while (it2.hasNext()) {
            stringBuffer.append(Type.string(((Integer) it2.next()).intValue()));
            if (it2.hasNext()) {
                stringBuffer.append(' ');
            }
        }
        return stringBuffer.toString();
    }

    public void toWire(DNSOutput dNSOutput) {
        if (this.types.size() != 0) {
            TreeSet treeSet = new TreeSet();
            Iterator it2 = this.types.iterator();
            int i10 = -1;
            while (it2.hasNext()) {
                int intValue = ((Integer) it2.next()).intValue();
                int i11 = intValue >> 8;
                if (i11 != i10) {
                    if (treeSet.size() > 0) {
                        mapToWire(dNSOutput, treeSet, i10);
                        treeSet.clear();
                    }
                    i10 = i11;
                }
                treeSet.add(new Integer(intValue));
            }
            mapToWire(dNSOutput, treeSet, i10);
        }
    }
}
