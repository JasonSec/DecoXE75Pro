package defpackage;

import com.google.android.gms.actions.SearchIntents;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.more.voip.telephonebook.view.ContactFragment;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.InterruptedIOException;
import java.io.PrintStream;
import java.net.SocketException;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;
import org.xbill.DNS.DClass;
import org.xbill.DNS.Message;
import org.xbill.DNS.Name;
import org.xbill.DNS.Record;
import org.xbill.DNS.Resolver;
import org.xbill.DNS.SimpleResolver;
import org.xbill.DNS.TSIG;
import org.xbill.DNS.TTL;
import org.xbill.DNS.TextParseException;
import org.xbill.DNS.Tokenizer;
import org.xbill.DNS.Type;

/* renamed from: i  reason: default package */
public class i {

    /* renamed from: a  reason: collision with root package name */
    Message f21681a;

    /* renamed from: b  reason: collision with root package name */
    Message f21682b;

    /* renamed from: c  reason: collision with root package name */
    Resolver f21683c;

    /* renamed from: d  reason: collision with root package name */
    String f21684d = null;

    /* renamed from: e  reason: collision with root package name */
    Name f21685e = Name.root;

    /* renamed from: f  reason: collision with root package name */
    long f21686f;

    /* renamed from: g  reason: collision with root package name */
    int f21687g = 1;

    /* renamed from: h  reason: collision with root package name */
    PrintStream f21688h = null;

    public i(InputStream inputStream) throws IOException {
        PrintStream printStream;
        String str;
        Message l10;
        Object obj;
        LinkedList<BufferedReader> linkedList = new LinkedList<>();
        LinkedList linkedList2 = new LinkedList();
        this.f21681a = l();
        linkedList.add(new BufferedReader(new InputStreamReader(inputStream)));
        linkedList2.add(inputStream);
        while (true) {
            try {
                InputStream inputStream2 = (InputStream) linkedList2.get(0);
                BufferedReader bufferedReader = (BufferedReader) linkedList.get(0);
                if (inputStream2 == System.in) {
                    System.out.print("> ");
                }
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    bufferedReader.close();
                    linkedList.remove(0);
                    linkedList2.remove(0);
                    if (linkedList.isEmpty()) {
                        return;
                    }
                }
                if (readLine == null) {
                    continue;
                } else {
                    PrintStream printStream2 = this.f21688h;
                    if (printStream2 != null) {
                        StringBuffer stringBuffer = new StringBuffer();
                        stringBuffer.append("> ");
                        stringBuffer.append(readLine);
                        printStream2.println(stringBuffer.toString());
                    }
                    if (readLine.length() == 0) {
                        continue;
                    } else if (readLine.charAt(0) != '#') {
                        readLine = readLine.charAt(0) == '>' ? readLine.substring(1) : readLine;
                        Tokenizer tokenizer = new Tokenizer(readLine);
                        Tokenizer.Token token = tokenizer.get();
                        if (!token.isEOL()) {
                            String str2 = token.value;
                            if (str2.equals("server")) {
                                this.f21684d = tokenizer.getString();
                                this.f21683c = new SimpleResolver(this.f21684d);
                                Tokenizer.Token token2 = tokenizer.get();
                                if (token2.isString()) {
                                    this.f21683c.setPort(Short.parseShort(token2.value));
                                }
                            } else if (str2.equals("key")) {
                                String string = tokenizer.getString();
                                String string2 = tokenizer.getString();
                                if (this.f21683c == null) {
                                    this.f21683c = new SimpleResolver(this.f21684d);
                                }
                                this.f21683c.setTSIGKey(new TSIG(string, string2));
                            } else if (str2.equals("edns")) {
                                if (this.f21683c == null) {
                                    this.f21683c = new SimpleResolver(this.f21684d);
                                }
                                this.f21683c.setEDNS(tokenizer.getUInt16());
                            } else if (str2.equals("port")) {
                                if (this.f21683c == null) {
                                    this.f21683c = new SimpleResolver(this.f21684d);
                                }
                                this.f21683c.setPort(tokenizer.getUInt16());
                            } else if (str2.equals("tcp")) {
                                if (this.f21683c == null) {
                                    this.f21683c = new SimpleResolver(this.f21684d);
                                }
                                this.f21683c.setTCP(true);
                            } else {
                                if (str2.equals("class")) {
                                    String string3 = tokenizer.getString();
                                    int value = DClass.value(string3);
                                    if (value > 0) {
                                        this.f21687g = value;
                                    } else {
                                        StringBuffer stringBuffer2 = new StringBuffer();
                                        stringBuffer2.append("Invalid class ");
                                        stringBuffer2.append(string3);
                                        obj = stringBuffer2.toString();
                                    }
                                } else if (str2.equals(RtspHeaders.Values.TTL)) {
                                    this.f21686f = tokenizer.getTTL();
                                } else {
                                    if (!str2.equals("origin")) {
                                        if (!str2.equals("zone")) {
                                            if (str2.equals("require")) {
                                                i(tokenizer);
                                            } else if (str2.equals("prohibit")) {
                                                g(tokenizer);
                                            } else if (str2.equals(ContactFragment.f68926y2)) {
                                                a(tokenizer);
                                            } else if (str2.equals("delete")) {
                                                c(tokenizer);
                                            } else if (str2.equals("glue")) {
                                                e(tokenizer);
                                            } else {
                                                if (!str2.equals("help")) {
                                                    if (!str2.equals("?")) {
                                                        if (str2.equals("echo")) {
                                                            obj = readLine.substring(4).trim();
                                                        } else {
                                                            if (str2.equals("send")) {
                                                                o();
                                                                l10 = l();
                                                            } else if (str2.equals(a.C0470a.U5)) {
                                                                obj = this.f21681a;
                                                            } else if (str2.equals("clear")) {
                                                                l10 = l();
                                                            } else if (str2.equals(SearchIntents.EXTRA_QUERY)) {
                                                                h(tokenizer);
                                                            } else {
                                                                if (!str2.equals("quit")) {
                                                                    if (!str2.equals("q")) {
                                                                        if (str2.equals("file")) {
                                                                            d(tokenizer, linkedList, linkedList2);
                                                                        } else if (str2.equals("log")) {
                                                                            f(tokenizer);
                                                                        } else if (str2.equals("assert")) {
                                                                            if (!b(tokenizer)) {
                                                                                return;
                                                                            }
                                                                        } else if (str2.equals("sleep")) {
                                                                            try {
                                                                                Thread.sleep(tokenizer.getUInt32());
                                                                            } catch (InterruptedException unused) {
                                                                            }
                                                                        } else if (str2.equals("date")) {
                                                                            Date date = new Date();
                                                                            Tokenizer.Token token3 = tokenizer.get();
                                                                            obj = date;
                                                                            if (token3.isString()) {
                                                                                obj = date;
                                                                                if (token3.value.equals("-ms")) {
                                                                                    obj = Long.toString(date.getTime());
                                                                                }
                                                                            }
                                                                        } else {
                                                                            StringBuffer stringBuffer3 = new StringBuffer();
                                                                            stringBuffer3.append("invalid keyword: ");
                                                                            stringBuffer3.append(str2);
                                                                            obj = stringBuffer3.toString();
                                                                        }
                                                                    }
                                                                }
                                                                PrintStream printStream3 = this.f21688h;
                                                                if (printStream3 != null) {
                                                                    printStream3.close();
                                                                }
                                                                for (BufferedReader close : linkedList) {
                                                                    close.close();
                                                                }
                                                                System.exit(0);
                                                            }
                                                            this.f21681a = l10;
                                                        }
                                                    }
                                                }
                                                Tokenizer.Token token4 = tokenizer.get();
                                                if (token4.isString()) {
                                                    j(token4.value);
                                                } else {
                                                    j((String) null);
                                                }
                                            }
                                        }
                                    }
                                    this.f21685e = tokenizer.getName(Name.root);
                                }
                                n(obj);
                            }
                        }
                    }
                }
            } catch (TextParseException e10) {
                System.out.println(e10.getMessage());
            } catch (InterruptedIOException unused2) {
                printStream = System.out;
                str = "Operation timed out";
                printStream.println(str);
            } catch (SocketException unused3) {
                printStream = System.out;
                str = "Socket error";
                printStream.println(str);
            } catch (IOException e11) {
                System.out.println(e11);
            }
        }
    }

    static void j(String str) {
        PrintStream printStream;
        String str2;
        System.out.println();
        if (str == null) {
            System.out.println("The following are supported commands:\nadd      assert   class    clear    date     delete\necho     edns     file     glue     help     key\nlog      port     prohibit query    quit     require\nsend     server   show     sleep    tcp      ttl\nzone     #\n");
            return;
        }
        String lowerCase = str.toLowerCase();
        if (lowerCase.equals(ContactFragment.f68926y2)) {
            printStream = System.out;
            str2 = "add <name> [ttl] [class] <type> <data>\n\nspecify a record to be added\n";
        } else if (lowerCase.equals("assert")) {
            printStream = System.out;
            str2 = "assert <field> <value> [msg]\n\nasserts that the value of the field in the last\nresponse matches the value specified.  If not,\nthe message is printed (if present) and the\nprogram exits.  The field may be any of <rcode>,\n<serial>, <tsig>, <qu>, <an>, <au>, or <ad>.\n";
        } else if (lowerCase.equals("class")) {
            printStream = System.out;
            str2 = "class <class>\n\nclass of the zone to be updated (default: IN)\n";
        } else if (lowerCase.equals("clear")) {
            printStream = System.out;
            str2 = "clear\n\nclears the current update packet\n";
        } else if (lowerCase.equals("date")) {
            printStream = System.out;
            str2 = "date [-ms]\n\nprints the current date and time in human readable\nformat or as the number of milliseconds since the\nepoch";
        } else if (lowerCase.equals("delete")) {
            printStream = System.out;
            str2 = "delete <name> [ttl] [class] <type> <data> \ndelete <name> <type> \ndelete <name>\n\nspecify a record or set to be deleted, or that\nall records at a name should be deleted\n";
        } else if (lowerCase.equals("echo")) {
            printStream = System.out;
            str2 = "echo <text>\n\nprints the text\n";
        } else if (lowerCase.equals("edns")) {
            printStream = System.out;
            str2 = "edns <level>\n\nEDNS level specified when sending messages\n";
        } else if (lowerCase.equals("file")) {
            printStream = System.out;
            str2 = "file <file>\n\nopens the specified file as the new input source\n(- represents stdin)\n";
        } else if (lowerCase.equals("glue")) {
            printStream = System.out;
            str2 = "glue <name> [ttl] [class] <type> <data>\n\nspecify an additional record\n";
        } else if (lowerCase.equals("help")) {
            printStream = System.out;
            str2 = "help\nhelp [topic]\n\nprints a list of commands or help about a specific\ncommand\n";
        } else if (lowerCase.equals("key")) {
            printStream = System.out;
            str2 = "key <name> <data>\n\nTSIG key used to sign messages\n";
        } else if (lowerCase.equals("log")) {
            printStream = System.out;
            str2 = "log <file>\n\nopens the specified file and uses it to log output\n";
        } else if (lowerCase.equals("port")) {
            printStream = System.out;
            str2 = "port <port>\n\nUDP/TCP port messages are sent to (default: 53)\n";
        } else if (lowerCase.equals("prohibit")) {
            printStream = System.out;
            str2 = "prohibit <name> <type> \nprohibit <name>\n\nrequire that a set or name is not present\n";
        } else if (lowerCase.equals(SearchIntents.EXTRA_QUERY)) {
            printStream = System.out;
            str2 = "query <name> [type [class]] \n\nissues a query\n";
        } else if (lowerCase.equals("q") || lowerCase.equals("quit")) {
            printStream = System.out;
            str2 = "quit\n\nquits the program\n";
        } else if (lowerCase.equals("require")) {
            printStream = System.out;
            str2 = "require <name> [ttl] [class] <type> <data> \nrequire <name> <type> \nrequire <name>\n\nrequire that a record, set, or name is present\n";
        } else if (lowerCase.equals("send")) {
            printStream = System.out;
            str2 = "send\n\nsends and resets the current update packet\n";
        } else if (lowerCase.equals("server")) {
            printStream = System.out;
            str2 = "server <name> [port]\n\nserver that receives send updates/queries\n";
        } else if (lowerCase.equals(a.C0470a.U5)) {
            printStream = System.out;
            str2 = "show\n\nshows the current update packet\n";
        } else if (lowerCase.equals("sleep")) {
            printStream = System.out;
            str2 = "sleep <milliseconds>\n\npause for interval before next command\n";
        } else if (lowerCase.equals("tcp")) {
            printStream = System.out;
            str2 = "tcp\n\nTCP should be used to send all messages\n";
        } else if (lowerCase.equals(RtspHeaders.Values.TTL)) {
            printStream = System.out;
            str2 = "ttl <ttl>\n\ndefault ttl of added records (default: 0)\n";
        } else if (lowerCase.equals("zone") || lowerCase.equals("origin")) {
            printStream = System.out;
            str2 = "zone <zone>\n\nzone to update (default: .\n";
        } else if (lowerCase.equals("#")) {
            printStream = System.out;
            str2 = "# <text>\n\na comment\n";
        } else {
            PrintStream printStream2 = System.out;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("Topic '");
            stringBuffer.append(lowerCase);
            stringBuffer.append("' unrecognized\n");
            printStream2.println(stringBuffer.toString());
            return;
        }
        printStream.println(str2);
    }

    public static void k(String[] strArr) throws IOException {
        InputStream inputStream;
        if (strArr.length >= 1) {
            try {
                inputStream = new FileInputStream(strArr[0]);
            } catch (FileNotFoundException unused) {
                PrintStream printStream = System.out;
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append(strArr[0]);
                stringBuffer.append(" not found.");
                printStream.println(stringBuffer.toString());
                System.exit(1);
                inputStream = null;
            }
        } else {
            inputStream = System.in;
        }
        new i(inputStream);
    }

    /* access modifiers changed from: package-private */
    public void a(Tokenizer tokenizer) throws IOException {
        Record m10 = m(tokenizer, this.f21687g, this.f21686f);
        this.f21681a.addRecord(m10, 2);
        n(m10);
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0087, code lost:
        if (r5.equalsIgnoreCase(r1) == false) goto L_0x0089;
     */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x00c1  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean b(org.xbill.DNS.Tokenizer r11) throws java.io.IOException {
        /*
            r10 = this;
            java.lang.String r0 = r11.getString()
            java.lang.String r1 = r11.getString()
            org.xbill.DNS.Message r2 = r10.f21682b
            r3 = 1
            if (r2 != 0) goto L_0x0013
            java.lang.String r11 = "No response has been received"
            r10.n(r11)
            return r3
        L_0x0013:
            java.lang.String r2 = "rcode"
            boolean r2 = r0.equalsIgnoreCase(r2)
            r4 = 0
            r5 = 0
            if (r2 == 0) goto L_0x0032
            org.xbill.DNS.Message r2 = r10.f21682b
            org.xbill.DNS.Header r2 = r2.getHeader()
            int r2 = r2.getRcode()
            int r6 = org.xbill.DNS.Rcode.value(r1)
            if (r2 == r6) goto L_0x00bf
            java.lang.String r5 = org.xbill.DNS.Rcode.string(r2)
            goto L_0x0089
        L_0x0032:
            java.lang.String r2 = "serial"
            boolean r2 = r0.equalsIgnoreCase(r2)
            if (r2 == 0) goto L_0x0060
            org.xbill.DNS.Message r2 = r10.f21682b
            org.xbill.DNS.Record[] r2 = r2.getSectionArray(r3)
            int r6 = r2.length
            if (r6 < r3) goto L_0x005d
            r2 = r2[r4]
            boolean r6 = r2 instanceof org.xbill.DNS.SOARecord
            if (r6 != 0) goto L_0x004a
            goto L_0x005d
        L_0x004a:
            org.xbill.DNS.SOARecord r2 = (org.xbill.DNS.SOARecord) r2
            long r6 = r2.getSerial()
            long r8 = java.lang.Long.parseLong(r1)
            int r2 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r2 == 0) goto L_0x00bf
            java.lang.String r5 = java.lang.Long.toString(r6)
            goto L_0x0089
        L_0x005d:
            java.lang.String r2 = "Invalid response (no SOA)"
            goto L_0x00bc
        L_0x0060:
            java.lang.String r2 = "tsig"
            boolean r2 = r0.equalsIgnoreCase(r2)
            if (r2 == 0) goto L_0x008b
            org.xbill.DNS.Message r2 = r10.f21682b
            boolean r2 = r2.isSigned()
            if (r2 == 0) goto L_0x007f
            org.xbill.DNS.Message r2 = r10.f21682b
            boolean r2 = r2.isVerified()
            if (r2 == 0) goto L_0x007c
            java.lang.String r2 = "ok"
            goto L_0x0082
        L_0x007c:
            java.lang.String r2 = "failed"
            goto L_0x0082
        L_0x007f:
            java.lang.String r2 = "unsigned"
        L_0x0082:
            r5 = r2
            boolean r2 = r5.equalsIgnoreCase(r1)
            if (r2 != 0) goto L_0x00bf
        L_0x0089:
            r3 = r4
            goto L_0x00bf
        L_0x008b:
            int r2 = org.xbill.DNS.Section.value(r0)
            if (r2 < 0) goto L_0x00ab
            org.xbill.DNS.Message r6 = r10.f21682b
            org.xbill.DNS.Header r6 = r6.getHeader()
            int r2 = r6.getCount(r2)
            int r6 = java.lang.Integer.parseInt(r1)
            if (r2 == r6) goto L_0x00bf
            java.lang.Integer r3 = new java.lang.Integer
            r3.<init>(r2)
            java.lang.String r5 = r3.toString()
            goto L_0x0089
        L_0x00ab:
            java.lang.StringBuffer r2 = new java.lang.StringBuffer
            r2.<init>()
            java.lang.String r4 = "Invalid assertion keyword: "
            r2.append(r4)
            r2.append(r0)
            java.lang.String r2 = r2.toString()
        L_0x00bc:
            r10.n(r2)
        L_0x00bf:
            if (r3 != 0) goto L_0x00f6
            java.lang.StringBuffer r2 = new java.lang.StringBuffer
            r2.<init>()
            java.lang.String r4 = "Expected "
            r2.append(r4)
            r2.append(r0)
            java.lang.String r0 = " "
            r2.append(r0)
            r2.append(r1)
            java.lang.String r0 = ", received "
            r2.append(r0)
            r2.append(r5)
            java.lang.String r0 = r2.toString()
        L_0x00e2:
            r10.n(r0)
            org.xbill.DNS.Tokenizer$Token r0 = r11.get()
            boolean r1 = r0.isString()
            if (r1 != 0) goto L_0x00f3
            r11.unget()
            goto L_0x00f6
        L_0x00f3:
            java.lang.String r0 = r0.value
            goto L_0x00e2
        L_0x00f6:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i.b(org.xbill.DNS.Tokenizer):boolean");
    }

    /* access modifiers changed from: package-private */
    public void c(Tokenizer tokenizer) throws IOException {
        Record record;
        Name name = tokenizer.getName(this.f21685e);
        Tokenizer.Token token = tokenizer.get();
        if (token.isString()) {
            String str = token.value;
            if (DClass.value(str) >= 0) {
                str = tokenizer.getString();
            }
            int value = Type.value(str);
            if (value >= 0) {
                boolean isEOL = tokenizer.get().isEOL();
                tokenizer.unget();
                if (!isEOL) {
                    record = Record.fromString(name, value, 254, 0, tokenizer, this.f21685e);
                } else {
                    record = Record.newRecord(name, value, 255, 0);
                }
            } else {
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append("Invalid type: ");
                stringBuffer.append(str);
                throw new IOException(stringBuffer.toString());
            }
        } else {
            record = Record.newRecord(name, 255, 255, 0);
        }
        this.f21681a.addRecord(record, 2);
        n(record);
    }

    /* access modifiers changed from: package-private */
    public void d(Tokenizer tokenizer, List list, List list2) throws IOException {
        String string = tokenizer.getString();
        try {
            InputStream fileInputStream = string.equals("-") ? System.in : new FileInputStream(string);
            list2.add(0, fileInputStream);
            list.add(0, new BufferedReader(new InputStreamReader(fileInputStream)));
        } catch (FileNotFoundException unused) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(string);
            stringBuffer.append(" not found");
            n(stringBuffer.toString());
        }
    }

    /* access modifiers changed from: package-private */
    public void e(Tokenizer tokenizer) throws IOException {
        Record m10 = m(tokenizer, this.f21687g, this.f21686f);
        this.f21681a.addRecord(m10, 3);
        n(m10);
    }

    /* access modifiers changed from: package-private */
    public void f(Tokenizer tokenizer) throws IOException {
        String string = tokenizer.getString();
        try {
            this.f21688h = new PrintStream(new FileOutputStream(string));
        } catch (Exception unused) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("Error opening ");
            stringBuffer.append(string);
            n(stringBuffer.toString());
        }
    }

    /* access modifiers changed from: package-private */
    public void g(Tokenizer tokenizer) throws IOException {
        int i10;
        Name name = tokenizer.getName(this.f21685e);
        Tokenizer.Token token = tokenizer.get();
        if (token.isString()) {
            i10 = Type.value(token.value);
            if (i10 < 0) {
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append("Invalid type: ");
                stringBuffer.append(token.value);
                throw new IOException(stringBuffer.toString());
            }
        } else {
            i10 = 255;
        }
        Record newRecord = Record.newRecord(name, i10, 254, 0);
        this.f21681a.addRecord(newRecord, 1);
        n(newRecord);
    }

    /* access modifiers changed from: package-private */
    public void h(Tokenizer tokenizer) throws IOException {
        int i10;
        int i11 = this.f21687g;
        Name name = tokenizer.getName(this.f21685e);
        Tokenizer.Token token = tokenizer.get();
        if (token.isString()) {
            i10 = Type.value(token.value);
            if (i10 >= 0) {
                Tokenizer.Token token2 = tokenizer.get();
                if (token2.isString() && (i11 = DClass.value(token2.value)) < 0) {
                    throw new IOException("Invalid class");
                }
            } else {
                throw new IOException("Invalid type");
            }
        } else {
            i10 = 1;
        }
        Message newQuery = Message.newQuery(Record.newRecord(name, i10, i11));
        if (this.f21683c == null) {
            this.f21683c = new SimpleResolver(this.f21684d);
        }
        Message send = this.f21683c.send(newQuery);
        this.f21682b = send;
        n(send);
    }

    /* access modifiers changed from: package-private */
    public void i(Tokenizer tokenizer) throws IOException {
        Record record;
        Name name = tokenizer.getName(this.f21685e);
        Tokenizer.Token token = tokenizer.get();
        if (token.isString()) {
            int value = Type.value(token.value);
            if (value >= 0) {
                boolean isEOL = tokenizer.get().isEOL();
                tokenizer.unget();
                if (!isEOL) {
                    record = Record.fromString(name, value, this.f21687g, 0, tokenizer, this.f21685e);
                } else {
                    record = Record.newRecord(name, value, 255, 0);
                }
            } else {
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append("Invalid type: ");
                stringBuffer.append(token.value);
                throw new IOException(stringBuffer.toString());
            }
        } else {
            record = Record.newRecord(name, 255, 255, 0);
        }
        this.f21681a.addRecord(record, 1);
        n(record);
    }

    public Message l() {
        Message message = new Message();
        message.getHeader().setOpcode(5);
        return message;
    }

    /* access modifiers changed from: package-private */
    public Record m(Tokenizer tokenizer, int i10, long j10) throws IOException {
        long j11;
        Name name = tokenizer.getName(this.f21685e);
        String string = tokenizer.getString();
        try {
            long parseTTL = TTL.parseTTL(string);
            string = tokenizer.getString();
            j11 = parseTTL;
        } catch (NumberFormatException unused) {
            j11 = j10;
        }
        if (DClass.value(string) >= 0) {
            i10 = DClass.value(string);
            string = tokenizer.getString();
        }
        int i11 = i10;
        int value = Type.value(string);
        if (value >= 0) {
            Record fromString = Record.fromString(name, value, i11, j11, tokenizer, this.f21685e);
            if (fromString != null) {
                return fromString;
            }
            throw new IOException("Parse error");
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("Invalid type: ");
        stringBuffer.append(string);
        throw new IOException(stringBuffer.toString());
    }

    /* access modifiers changed from: package-private */
    public void n(Object obj) {
        System.out.println(obj);
        PrintStream printStream = this.f21688h;
        if (printStream != null) {
            printStream.println(obj);
        }
    }

    /* access modifiers changed from: package-private */
    public void o() throws IOException {
        Object obj;
        if (this.f21681a.getHeader().getCount(2) == 0) {
            obj = "Empty update message.  Ignoring.";
        } else {
            if (this.f21681a.getHeader().getCount(0) == 0) {
                Name name = this.f21685e;
                int i10 = this.f21687g;
                if (name == null) {
                    Record[] sectionArray = this.f21681a.getSectionArray(2);
                    int i11 = 0;
                    while (true) {
                        if (i11 < sectionArray.length) {
                            if (name == null) {
                                name = new Name(sectionArray[i11].getName(), 1);
                            }
                            if (sectionArray[i11].getDClass() != 254 && sectionArray[i11].getDClass() != 255) {
                                i10 = sectionArray[i11].getDClass();
                                break;
                            }
                            i11++;
                        } else {
                            break;
                        }
                    }
                }
                this.f21681a.addRecord(Record.newRecord(name, 6, i10), 0);
            }
            if (this.f21683c == null) {
                this.f21683c = new SimpleResolver(this.f21684d);
            }
            Message send = this.f21683c.send(this.f21681a);
            this.f21682b = send;
            obj = send;
        }
        n(obj);
    }
}
