package org.xbill.DNS;

import com.tplink.tpm5.component.more.wan.b;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.xbill.DNS.Tokenizer;

public class Master {
    private int currentDClass;
    private long currentTTL;
    private int currentType;
    private long defaultTTL;
    private File file;
    private Generator generator;
    private List generators;
    private Master included;
    private Record last;
    private boolean needSOATTL;
    private boolean noExpandGenerate;
    private Name origin;
    private Tokenizer st;

    Master(File file2, Name name, long j10) throws IOException {
        this.last = null;
        this.included = null;
        if (name == null || name.isAbsolute()) {
            this.file = file2;
            this.st = new Tokenizer(file2);
            this.origin = name;
            this.defaultTTL = j10;
            return;
        }
        throw new RelativeNameException(name);
    }

    public Master(InputStream inputStream) {
        this(inputStream, (Name) null, -1);
    }

    public Master(InputStream inputStream, Name name) {
        this(inputStream, name, -1);
    }

    public Master(InputStream inputStream, Name name, long j10) {
        this.last = null;
        this.included = null;
        if (name == null || name.isAbsolute()) {
            this.st = new Tokenizer(inputStream);
            this.origin = name;
            this.defaultTTL = j10;
            return;
        }
        throw new RelativeNameException(name);
    }

    public Master(String str) throws IOException {
        this(new File(str), (Name) null, -1);
    }

    public Master(String str, Name name) throws IOException {
        this(new File(str), name, -1);
    }

    public Master(String str, Name name, long j10) throws IOException {
        this(new File(str), name, j10);
    }

    private void endGenerate() throws IOException {
        this.st.getEOL();
        this.generator = null;
    }

    private Record nextGenerated() throws IOException {
        try {
            return this.generator.nextRecord();
        } catch (Tokenizer.TokenizerException e10) {
            Tokenizer tokenizer = this.st;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("Parsing $GENERATE: ");
            stringBuffer.append(e10.getBaseMessage());
            throw tokenizer.exception(stringBuffer.toString());
        } catch (TextParseException e11) {
            Tokenizer tokenizer2 = this.st;
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append("Parsing $GENERATE: ");
            stringBuffer2.append(e11.getMessage());
            throw tokenizer2.exception(stringBuffer2.toString());
        }
    }

    private Name parseName(String str, Name name) throws TextParseException {
        try {
            return Name.fromString(str, name);
        } catch (TextParseException e10) {
            throw this.st.exception(e10.getMessage());
        }
    }

    private void parseTTLClassAndType() throws IOException {
        boolean z10;
        String string = this.st.getString();
        int value = DClass.value(string);
        this.currentDClass = value;
        if (value >= 0) {
            string = this.st.getString();
            z10 = true;
        } else {
            z10 = false;
        }
        this.currentTTL = -1;
        try {
            this.currentTTL = TTL.parseTTL(string);
            string = this.st.getString();
        } catch (NumberFormatException unused) {
            long j10 = this.defaultTTL;
            if (j10 < 0) {
                Record record = this.last;
                if (record != null) {
                    j10 = record.getTTL();
                }
            }
            this.currentTTL = j10;
        }
        if (!z10) {
            int value2 = DClass.value(string);
            this.currentDClass = value2;
            if (value2 >= 0) {
                string = this.st.getString();
            } else {
                this.currentDClass = 1;
            }
        }
        int value3 = Type.value(string);
        this.currentType = value3;
        if (value3 < 0) {
            Tokenizer tokenizer = this.st;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("Invalid type '");
            stringBuffer.append(string);
            stringBuffer.append("'");
            throw tokenizer.exception(stringBuffer.toString());
        } else if (this.currentTTL >= 0) {
        } else {
            if (value3 == 6) {
                this.needSOATTL = true;
                this.currentTTL = 0;
                return;
            }
            throw this.st.exception("missing TTL");
        }
    }

    private long parseUInt32(String str) {
        if (!Character.isDigit(str.charAt(0))) {
            return -1;
        }
        try {
            long parseLong = Long.parseLong(str);
            if (parseLong < 0 || parseLong > 4294967295L) {
                return -1;
            }
            return parseLong;
        } catch (NumberFormatException unused) {
        }
    }

    private void startGenerate() throws IOException {
        String str;
        String identifier = this.st.getIdentifier();
        int indexOf = identifier.indexOf("-");
        if (indexOf >= 0) {
            String substring = identifier.substring(0, indexOf);
            String substring2 = identifier.substring(indexOf + 1);
            int indexOf2 = substring2.indexOf(b.K);
            if (indexOf2 >= 0) {
                str = substring2.substring(indexOf2 + 1);
                substring2 = substring2.substring(0, indexOf2);
            } else {
                str = null;
            }
            long parseUInt32 = parseUInt32(substring);
            long parseUInt322 = parseUInt32(substring2);
            long parseUInt323 = str != null ? parseUInt32(str) : 1;
            if (parseUInt32 < 0 || parseUInt322 < 0 || parseUInt32 > parseUInt322 || parseUInt323 <= 0) {
                Tokenizer tokenizer = this.st;
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append("Invalid $GENERATE range specifier: ");
                stringBuffer.append(identifier);
                throw tokenizer.exception(stringBuffer.toString());
            }
            String identifier2 = this.st.getIdentifier();
            parseTTLClassAndType();
            if (Generator.supportedType(this.currentType)) {
                String identifier3 = this.st.getIdentifier();
                this.st.getEOL();
                this.st.unget();
                this.generator = new Generator(parseUInt32, parseUInt322, parseUInt323, identifier2, this.currentType, this.currentDClass, this.currentTTL, identifier3, this.origin);
                if (this.generators == null) {
                    this.generators = new ArrayList(1);
                }
                this.generators.add(this.generator);
                return;
            }
            Tokenizer tokenizer2 = this.st;
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append("$GENERATE does not support ");
            stringBuffer2.append(Type.string(this.currentType));
            stringBuffer2.append(" records");
            throw tokenizer2.exception(stringBuffer2.toString());
        }
        Tokenizer tokenizer3 = this.st;
        StringBuffer stringBuffer3 = new StringBuffer();
        stringBuffer3.append("Invalid $GENERATE range specifier: ");
        stringBuffer3.append(identifier);
        throw tokenizer3.exception(stringBuffer3.toString());
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:47)
        	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:81)
        */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0029  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x004f  */
    public org.xbill.DNS.Record _nextRecord() throws java.io.IOException {
        /*
            r11 = this;
            org.xbill.DNS.Master r0 = r11.included
            r1 = 0
            if (r0 == 0) goto L_0x000e
            org.xbill.DNS.Record r0 = r0.nextRecord()
            if (r0 == 0) goto L_0x000c
            return r0
        L_0x000c:
            r11.included = r1
        L_0x000e:
            org.xbill.DNS.Generator r0 = r11.generator
            if (r0 == 0) goto L_0x001c
            org.xbill.DNS.Record r0 = r11.nextGenerated()
            if (r0 == 0) goto L_0x0019
            return r0
        L_0x0019:
            r11.endGenerate()
        L_0x001c:
            org.xbill.DNS.Tokenizer r0 = r11.st
            r2 = 1
            r3 = 0
            org.xbill.DNS.Tokenizer$Token r0 = r0.get(r2, r3)
            int r4 = r0.type
            r5 = 2
            if (r4 != r5) goto L_0x004f
            org.xbill.DNS.Tokenizer r0 = r11.st
            org.xbill.DNS.Tokenizer$Token r0 = r0.get()
            int r0 = r0.type
            if (r0 != r2) goto L_0x0034
            goto L_0x001c
        L_0x0034:
            if (r0 != 0) goto L_0x0037
            return r1
        L_0x0037:
            org.xbill.DNS.Tokenizer r0 = r11.st
            r0.unget()
            org.xbill.DNS.Record r0 = r11.last
            if (r0 == 0) goto L_0x0046
        L_0x0040:
            org.xbill.DNS.Name r0 = r0.getName()
            goto L_0x0126
        L_0x0046:
            org.xbill.DNS.Tokenizer r0 = r11.st
            java.lang.String r1 = "no owner"
            org.xbill.DNS.TextParseException r0 = r0.exception(r1)
            throw r0
        L_0x004f:
            if (r4 != r2) goto L_0x0052
            goto L_0x001c
        L_0x0052:
            if (r4 != 0) goto L_0x0055
            return r1
        L_0x0055:
            java.lang.String r2 = r0.value
            char r2 = r2.charAt(r3)
            r4 = 36
            java.lang.String r0 = r0.value
            if (r2 != r4) goto L_0x010e
            java.lang.String r2 = "$ORIGIN"
            boolean r2 = r0.equalsIgnoreCase(r2)
            if (r2 == 0) goto L_0x0079
            org.xbill.DNS.Tokenizer r0 = r11.st
            org.xbill.DNS.Name r2 = org.xbill.DNS.Name.root
            org.xbill.DNS.Name r0 = r0.getName(r2)
            r11.origin = r0
        L_0x0073:
            org.xbill.DNS.Tokenizer r0 = r11.st
            r0.getEOL()
            goto L_0x001c
        L_0x0079:
            java.lang.String r2 = "$TTL"
            boolean r2 = r0.equalsIgnoreCase(r2)
            if (r2 == 0) goto L_0x008a
            org.xbill.DNS.Tokenizer r0 = r11.st
            long r2 = r0.getTTL()
            r11.defaultTTL = r2
            goto L_0x0073
        L_0x008a:
            java.lang.String r2 = "$INCLUDE"
            boolean r2 = r0.equalsIgnoreCase(r2)
            if (r2 == 0) goto L_0x00d4
            org.xbill.DNS.Tokenizer r0 = r11.st
            java.lang.String r0 = r0.getString()
            java.io.File r1 = r11.file
            if (r1 == 0) goto L_0x00a6
            java.lang.String r1 = r1.getParent()
            java.io.File r2 = new java.io.File
            r2.<init>(r1, r0)
            goto L_0x00ab
        L_0x00a6:
            java.io.File r2 = new java.io.File
            r2.<init>(r0)
        L_0x00ab:
            org.xbill.DNS.Name r0 = r11.origin
            org.xbill.DNS.Tokenizer r1 = r11.st
            org.xbill.DNS.Tokenizer$Token r1 = r1.get()
            boolean r3 = r1.isString()
            if (r3 == 0) goto L_0x00c6
            java.lang.String r0 = r1.value
            org.xbill.DNS.Name r1 = org.xbill.DNS.Name.root
            org.xbill.DNS.Name r0 = r11.parseName(r0, r1)
            org.xbill.DNS.Tokenizer r1 = r11.st
            r1.getEOL()
        L_0x00c6:
            org.xbill.DNS.Master r1 = new org.xbill.DNS.Master
            long r3 = r11.defaultTTL
            r1.<init>((java.io.File) r2, (org.xbill.DNS.Name) r0, (long) r3)
            r11.included = r1
            org.xbill.DNS.Record r0 = r11.nextRecord()
            return r0
        L_0x00d4:
            java.lang.String r2 = "$GENERATE"
            boolean r2 = r0.equalsIgnoreCase(r2)
            if (r2 == 0) goto L_0x00f6
            org.xbill.DNS.Generator r0 = r11.generator
            if (r0 != 0) goto L_0x00ee
            r11.startGenerate()
            boolean r0 = r11.noExpandGenerate
            if (r0 == 0) goto L_0x00e9
            goto L_0x0019
        L_0x00e9:
            org.xbill.DNS.Record r0 = r11.nextGenerated()
            return r0
        L_0x00ee:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "cannot nest $GENERATE"
            r0.<init>(r1)
            throw r0
        L_0x00f6:
            org.xbill.DNS.Tokenizer r1 = r11.st
            java.lang.StringBuffer r2 = new java.lang.StringBuffer
            r2.<init>()
            java.lang.String r3 = "Invalid directive: "
            r2.append(r3)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            org.xbill.DNS.TextParseException r0 = r1.exception(r0)
            throw r0
        L_0x010e:
            org.xbill.DNS.Name r1 = r11.origin
            org.xbill.DNS.Name r0 = r11.parseName(r0, r1)
            org.xbill.DNS.Record r1 = r11.last
            if (r1 == 0) goto L_0x0126
            org.xbill.DNS.Name r1 = r1.getName()
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L_0x0126
            org.xbill.DNS.Record r0 = r11.last
            goto L_0x0040
        L_0x0126:
            r4 = r0
            r11.parseTTLClassAndType()
            int r5 = r11.currentType
            int r6 = r11.currentDClass
            long r7 = r11.currentTTL
            org.xbill.DNS.Tokenizer r9 = r11.st
            org.xbill.DNS.Name r10 = r11.origin
            org.xbill.DNS.Record r0 = org.xbill.DNS.Record.fromString((org.xbill.DNS.Name) r4, (int) r5, (int) r6, (long) r7, (org.xbill.DNS.Tokenizer) r9, (org.xbill.DNS.Name) r10)
            r11.last = r0
            boolean r1 = r11.needSOATTL
            if (r1 == 0) goto L_0x014d
            org.xbill.DNS.SOARecord r0 = (org.xbill.DNS.SOARecord) r0
            long r0 = r0.getMinimum()
            org.xbill.DNS.Record r2 = r11.last
            r2.setTTL(r0)
            r11.defaultTTL = r0
            r11.needSOATTL = r3
        L_0x014d:
            org.xbill.DNS.Record r0 = r11.last
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.xbill.DNS.Master._nextRecord():org.xbill.DNS.Record");
    }

    public void expandGenerate(boolean z10) {
        this.noExpandGenerate = !z10;
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        Tokenizer tokenizer = this.st;
        if (tokenizer != null) {
            tokenizer.close();
        }
    }

    public Iterator generators() {
        List list = this.generators;
        return (list != null ? Collections.unmodifiableList(list) : Collections.EMPTY_LIST).iterator();
    }

    public Record nextRecord() throws IOException {
        try {
            Record _nextRecord = _nextRecord();
            if (_nextRecord == null) {
            }
            return _nextRecord;
        } finally {
            this.st.close();
        }
    }
}
