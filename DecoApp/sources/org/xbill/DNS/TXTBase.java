package org.xbill.DNS;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.xbill.DNS.Tokenizer;

abstract class TXTBase extends Record {
    private static final long serialVersionUID = -4319510507246305931L;
    protected List strings;

    protected TXTBase() {
    }

    protected TXTBase(Name name, int i10, int i11, long j10) {
        super(name, i10, i11, j10);
    }

    protected TXTBase(Name name, int i10, int i11, long j10, String str) {
        this(name, i10, i11, j10, Collections.singletonList(str));
    }

    protected TXTBase(Name name, int i10, int i11, long j10, List list) {
        super(name, i10, i11, j10);
        if (list != null) {
            this.strings = new ArrayList(list.size());
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                try {
                    this.strings.add(Record.byteArrayFromString((String) it2.next()));
                } catch (TextParseException e10) {
                    throw new IllegalArgumentException(e10.getMessage());
                }
            }
            return;
        }
        throw new IllegalArgumentException("strings must not be null");
    }

    public List getStrings() {
        ArrayList arrayList = new ArrayList(this.strings.size());
        for (int i10 = 0; i10 < this.strings.size(); i10++) {
            arrayList.add(Record.byteArrayToString((byte[]) this.strings.get(i10), false));
        }
        return arrayList;
    }

    public List getStringsAsByteArrays() {
        return this.strings;
    }

    /* access modifiers changed from: package-private */
    public void rdataFromString(Tokenizer tokenizer, Name name) throws IOException {
        this.strings = new ArrayList(2);
        while (true) {
            Tokenizer.Token token = tokenizer.get();
            if (!token.isString()) {
                tokenizer.unget();
                return;
            }
            try {
                this.strings.add(Record.byteArrayFromString(token.value));
            } catch (TextParseException e10) {
                throw tokenizer.exception(e10.getMessage());
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void rrFromWire(DNSInput dNSInput) throws IOException {
        this.strings = new ArrayList(2);
        while (dNSInput.remaining() > 0) {
            this.strings.add(dNSInput.readCountedString());
        }
    }

    /* access modifiers changed from: package-private */
    public String rrToString() {
        StringBuffer stringBuffer = new StringBuffer();
        Iterator it2 = this.strings.iterator();
        while (it2.hasNext()) {
            stringBuffer.append(Record.byteArrayToString((byte[]) it2.next(), true));
            if (it2.hasNext()) {
                stringBuffer.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            }
        }
        return stringBuffer.toString();
    }

    /* access modifiers changed from: package-private */
    public void rrToWire(DNSOutput dNSOutput, Compression compression, boolean z10) {
        for (byte[] writeCountedString : this.strings) {
            dNSOutput.writeCountedString(writeCountedString);
        }
    }
}
