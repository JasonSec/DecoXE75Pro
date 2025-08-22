package defpackage;

import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.StringTokenizer;
import org.xbill.DNS.Address;
import org.xbill.DNS.CNAMERecord;
import org.xbill.DNS.Cache;
import org.xbill.DNS.DNAMERecord;
import org.xbill.DNS.Header;
import org.xbill.DNS.Message;
import org.xbill.DNS.Name;
import org.xbill.DNS.NameTooLongException;
import org.xbill.DNS.OPTRecord;
import org.xbill.DNS.RRset;
import org.xbill.DNS.Record;
import org.xbill.DNS.SetResponse;
import org.xbill.DNS.TSIG;
import org.xbill.DNS.TSIGRecord;
import org.xbill.DNS.Type;
import org.xbill.DNS.Zone;
import org.xbill.DNS.ZoneTransferException;

/* renamed from: g  reason: default package */
public class g {

    /* renamed from: d  reason: collision with root package name */
    static final int f21674d = 1;

    /* renamed from: e  reason: collision with root package name */
    static final int f21675e = 2;

    /* renamed from: a  reason: collision with root package name */
    Map f21676a;

    /* renamed from: b  reason: collision with root package name */
    Map f21677b;

    /* renamed from: c  reason: collision with root package name */
    Map f21678c;

    public g(String str) throws IOException, ZoneTransferException {
        ArrayList<Integer> arrayList = new ArrayList<>();
        ArrayList<InetAddress> arrayList2 = new ArrayList<>();
        try {
            FileInputStream fileInputStream = new FileInputStream(str);
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream));
            try {
                this.f21676a = new HashMap();
                this.f21677b = new HashMap();
                this.f21678c = new HashMap();
                while (true) {
                    String readLine = bufferedReader.readLine();
                    if (readLine == null) {
                        break;
                    }
                    StringTokenizer stringTokenizer = new StringTokenizer(readLine);
                    if (stringTokenizer.hasMoreTokens()) {
                        String nextToken = stringTokenizer.nextToken();
                        if (!stringTokenizer.hasMoreTokens()) {
                            PrintStream printStream = System.out;
                            StringBuffer stringBuffer = new StringBuffer();
                            stringBuffer.append("Invalid line: ");
                            stringBuffer.append(readLine);
                            printStream.println(stringBuffer.toString());
                        } else if (nextToken.charAt(0) != '#') {
                            if (nextToken.equals("primary")) {
                                h(stringTokenizer.nextToken(), stringTokenizer.nextToken());
                            } else if (nextToken.equals("secondary")) {
                                k(stringTokenizer.nextToken(), stringTokenizer.nextToken());
                            } else if (nextToken.equals("cache")) {
                                this.f21676a.put(new Integer(1), new Cache(stringTokenizer.nextToken()));
                            } else if (nextToken.equals("key")) {
                                String nextToken2 = stringTokenizer.nextToken();
                                String nextToken3 = stringTokenizer.nextToken();
                                if (stringTokenizer.hasMoreTokens()) {
                                    m(nextToken2, nextToken3, stringTokenizer.nextToken());
                                } else {
                                    m("hmac-md5", nextToken2, nextToken3);
                                }
                            } else if (nextToken.equals("port")) {
                                arrayList.add(Integer.valueOf(stringTokenizer.nextToken()));
                            } else if (nextToken.equals("address")) {
                                arrayList2.add(Address.getByAddress(stringTokenizer.nextToken()));
                            } else {
                                PrintStream printStream2 = System.out;
                                StringBuffer stringBuffer2 = new StringBuffer();
                                stringBuffer2.append("unknown keyword: ");
                                stringBuffer2.append(nextToken);
                                printStream2.println(stringBuffer2.toString());
                            }
                        }
                    }
                }
                if (arrayList.size() == 0) {
                    arrayList.add(new Integer(53));
                }
                if (arrayList2.size() == 0) {
                    arrayList2.add(Address.getByAddress("0.0.0.0"));
                }
                for (InetAddress inetAddress : arrayList2) {
                    for (Integer intValue : arrayList) {
                        int intValue2 = intValue.intValue();
                        n(inetAddress, intValue2);
                        l(inetAddress, intValue2);
                        PrintStream printStream3 = System.out;
                        StringBuffer stringBuffer3 = new StringBuffer();
                        stringBuffer3.append("jnamed: listening on ");
                        stringBuffer3.append(o(inetAddress, intValue2));
                        printStream3.println(stringBuffer3.toString());
                    }
                }
                System.out.println("jnamed: running");
            } finally {
                fileInputStream.close();
            }
        } catch (Exception unused) {
            PrintStream printStream4 = System.out;
            StringBuffer stringBuffer4 = new StringBuffer();
            stringBuffer4.append("Cannot open ");
            stringBuffer4.append(str);
            printStream4.println(stringBuffer4.toString());
        }
    }

    private final void b(Message message, int i10) {
        c(message, 1, i10);
        c(message, 2, i10);
    }

    private void c(Message message, int i10, int i11) {
        Record[] sectionArray = message.getSectionArray(i10);
        for (Record additionalName : sectionArray) {
            Name additionalName2 = additionalName.getAdditionalName();
            if (additionalName2 != null) {
                f(message, additionalName2, i11);
            }
        }
    }

    private final void e(Message message, Cache cache, Name name) {
        SetResponse lookupRecords = cache.lookupRecords(name, 2, 0);
        if (lookupRecords.isDelegation()) {
            Iterator rrs = lookupRecords.getNS().rrs();
            while (rrs.hasNext()) {
                message.addRecord((Record) rrs.next(), 2);
            }
        }
    }

    private void f(Message message, Name name, int i10) {
        RRset t10 = t(name, 1, 1, true);
        if (t10 != null) {
            i(name, message, t10, 3, i10);
        }
    }

    private final void g(Message message, Zone zone, int i10) {
        RRset ns = zone.getNS();
        i(ns.getName(), message, ns, 2, i10);
    }

    private final void j(Message message, Zone zone) {
        message.addRecord(zone.getSOA(), 2);
    }

    private static String o(InetAddress inetAddress, int i10) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(inetAddress.getHostAddress());
        stringBuffer.append("#");
        stringBuffer.append(i10);
        return stringBuffer.toString();
    }

    public static void x(String[] strArr) {
        if (strArr.length > 1) {
            System.out.println("usage: jnamed [conf]");
            System.exit(0);
        }
        try {
            new g(strArr.length == 1 ? strArr[0] : "jnamed.conf");
        } catch (IOException | ZoneTransferException e10) {
            System.out.println(e10);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:9:?, code lost:
        r0 = u(r2);
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:8:0x0021 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a(java.net.Socket r6) {
        /*
            r5 = this;
            java.io.InputStream r0 = r6.getInputStream()     // Catch:{ IOException -> 0x003b }
            java.io.DataInputStream r1 = new java.io.DataInputStream     // Catch:{ IOException -> 0x003b }
            r1.<init>(r0)     // Catch:{ IOException -> 0x003b }
            int r0 = r1.readUnsignedShort()     // Catch:{ IOException -> 0x003b }
            byte[] r2 = new byte[r0]     // Catch:{ IOException -> 0x003b }
            r1.readFully(r2)     // Catch:{ IOException -> 0x003b }
            org.xbill.DNS.Message r1 = new org.xbill.DNS.Message     // Catch:{ IOException -> 0x0021 }
            r1.<init>((byte[]) r2)     // Catch:{ IOException -> 0x0021 }
            byte[] r0 = r5.v(r1, r2, r0, r6)     // Catch:{ IOException -> 0x0021 }
            if (r0 != 0) goto L_0x0025
            r6.close()     // Catch:{ IOException -> 0x0020 }
        L_0x0020:
            return
        L_0x0021:
            byte[] r0 = r5.u(r2)     // Catch:{ IOException -> 0x003b }
        L_0x0025:
            java.io.DataOutputStream r1 = new java.io.DataOutputStream     // Catch:{ IOException -> 0x003b }
            java.io.OutputStream r2 = r6.getOutputStream()     // Catch:{ IOException -> 0x003b }
            r1.<init>(r2)     // Catch:{ IOException -> 0x003b }
            int r2 = r0.length     // Catch:{ IOException -> 0x003b }
            r1.writeShort(r2)     // Catch:{ IOException -> 0x003b }
            r1.write(r0)     // Catch:{ IOException -> 0x003b }
        L_0x0035:
            r6.close()     // Catch:{ IOException -> 0x0067 }
            goto L_0x0067
        L_0x0039:
            r0 = move-exception
            goto L_0x0068
        L_0x003b:
            r0 = move-exception
            java.io.PrintStream r1 = java.lang.System.out     // Catch:{ all -> 0x0039 }
            java.lang.StringBuffer r2 = new java.lang.StringBuffer     // Catch:{ all -> 0x0039 }
            r2.<init>()     // Catch:{ all -> 0x0039 }
            java.lang.String r3 = "TCPclient("
            r2.append(r3)     // Catch:{ all -> 0x0039 }
            java.net.InetAddress r3 = r6.getLocalAddress()     // Catch:{ all -> 0x0039 }
            int r4 = r6.getLocalPort()     // Catch:{ all -> 0x0039 }
            java.lang.String r3 = o(r3, r4)     // Catch:{ all -> 0x0039 }
            r2.append(r3)     // Catch:{ all -> 0x0039 }
            java.lang.String r3 = "): "
            r2.append(r3)     // Catch:{ all -> 0x0039 }
            r2.append(r0)     // Catch:{ all -> 0x0039 }
            java.lang.String r0 = r2.toString()     // Catch:{ all -> 0x0039 }
            r1.println(r0)     // Catch:{ all -> 0x0039 }
            goto L_0x0035
        L_0x0067:
            return
        L_0x0068:
            r6.close()     // Catch:{ IOException -> 0x006b }
        L_0x006b:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g.a(java.net.Socket):void");
    }

    /* access modifiers changed from: package-private */
    public byte d(Message message, Name name, int i10, int i11, int i12, int i13) {
        int i14;
        int i15;
        int i16;
        g gVar;
        Message message2;
        Name name2;
        Message message3 = message;
        Name name3 = name;
        int i17 = i10;
        int i18 = i11;
        int i19 = i12;
        if (i19 > 6) {
            return 0;
        }
        if (i17 == 24 || i17 == 46) {
            i14 = i13 | 2;
            i15 = 255;
        } else {
            i14 = i13;
            i15 = i17;
        }
        Zone s10 = s(name3);
        SetResponse findRecords = s10 != null ? s10.findRecords(name3, i15) : w(i18).lookupRecords(name3, i15, 3);
        if (findRecords.isUnknown()) {
            e(message3, w(i18), name3);
        }
        if (findRecords.isNXDOMAIN()) {
            message.getHeader().setRcode(3);
            if (s10 != null) {
                j(message3, s10);
                if (i19 == 0) {
                    message.getHeader().setFlag(5);
                }
            }
            return 3;
        } else if (findRecords.isNXRRSET()) {
            if (s10 == null) {
                return 0;
            }
            j(message3, s10);
            if (i19 != 0) {
                return 0;
            }
            message.getHeader().setFlag(5);
            return 0;
        } else if (findRecords.isDelegation()) {
            RRset ns = findRecords.getNS();
            i(ns.getName(), message, ns, 2, i14);
            return 0;
        } else {
            if (findRecords.isCNAME()) {
                CNAMERecord cname = findRecords.getCNAME();
                i(name, message, new RRset((Record) cname), 1, i14);
                if (s10 != null && i19 == 0) {
                    message.getHeader().setFlag(5);
                }
                name2 = cname.getTarget();
                i16 = i19 + 1;
                gVar = this;
                message2 = message;
            } else if (findRecords.isDNAME()) {
                DNAMERecord dname = findRecords.getDNAME();
                i(name, message, new RRset((Record) dname), 1, i14);
                try {
                    Name fromDNAME = name3.fromDNAME(dname);
                    Name name4 = name;
                    CNAMERecord cNAMERecord = r0;
                    CNAMERecord cNAMERecord2 = new CNAMERecord(name4, i11, 0, fromDNAME);
                    i(name4, message, new RRset((Record) cNAMERecord), 1, i14);
                    if (s10 != null && i19 == 0) {
                        message.getHeader().setFlag(5);
                    }
                    i16 = i19 + 1;
                    gVar = this;
                    message2 = message;
                    name2 = fromDNAME;
                } catch (NameTooLongException unused) {
                    return 6;
                }
            } else if (!findRecords.isSuccessful()) {
                return 0;
            } else {
                RRset[] answers = findRecords.answers();
                for (RRset i20 : answers) {
                    i(name, message, i20, 1, i14);
                }
                if (s10 != null) {
                    g(message3, s10, i14);
                    if (i19 != 0) {
                        return 0;
                    }
                    message.getHeader().setFlag(5);
                    return 0;
                }
                e(message3, w(i18), name);
                return 0;
            }
            return gVar.d(message2, name2, i15, i11, i16, i14);
        }
    }

    public void h(String str, String str2) throws IOException {
        Zone zone = new Zone(str != null ? Name.fromString(str, Name.root) : null, str2);
        this.f21677b.put(zone.getOrigin(), zone);
    }

    /* access modifiers changed from: package-private */
    public void i(Name name, Message message, RRset rRset, int i10, int i11) {
        int i12 = 1;
        while (i12 <= i10) {
            if (!message.findRRset(name, rRset.getType(), i12)) {
                i12++;
            } else {
                return;
            }
        }
        if ((i11 & 2) == 0) {
            Iterator rrs = rRset.rrs();
            while (rrs.hasNext()) {
                Record record = (Record) rrs.next();
                if (record.getName().isWild() && !name.isWild()) {
                    record = record.withName(name);
                }
                message.addRecord(record, i10);
            }
        }
        if ((i11 & 3) != 0) {
            Iterator sigs = rRset.sigs();
            while (sigs.hasNext()) {
                Record record2 = (Record) sigs.next();
                if (record2.getName().isWild() && !name.isWild()) {
                    record2 = record2.withName(name);
                }
                message.addRecord(record2, i10);
            }
        }
    }

    public void k(String str, String str2) throws IOException, ZoneTransferException {
        Name fromString = Name.fromString(str, Name.root);
        this.f21677b.put(fromString, new Zone(fromString, 1, str2));
    }

    public void l(InetAddress inetAddress, int i10) {
        new Thread(new e(this, inetAddress, i10)).start();
    }

    public void m(String str, String str2, String str3) throws IOException {
        this.f21678c.put(Name.fromString(str2, Name.root), new TSIG(str, str2, str3));
    }

    public void n(InetAddress inetAddress, int i10) {
        new Thread(new f(this, inetAddress, i10)).start();
    }

    /* access modifiers changed from: package-private */
    public byte[] p(Header header, int i10, Record record) {
        Message message = new Message();
        message.setHeader(header);
        for (int i11 = 0; i11 < 4; i11++) {
            message.removeAllRecords(i11);
        }
        if (i10 == 2) {
            message.addRecord(record, 0);
        }
        header.setRcode(i10);
        return message.toWire();
    }

    /* access modifiers changed from: package-private */
    public byte[] q(Name name, Message message, TSIG tsig, TSIGRecord tSIGRecord, Socket socket) {
        TSIG tsig2 = tsig;
        Zone zone = (Zone) this.f21677b.get(name);
        Message message2 = message;
        if (zone == null) {
            return r(message2, 5);
        }
        Iterator AXFR = zone.AXFR();
        try {
            DataOutputStream dataOutputStream = new DataOutputStream(socket.getOutputStream());
            int id2 = message.getHeader().getID();
            TSIGRecord tSIGRecord2 = tSIGRecord;
            boolean z10 = true;
            while (AXFR.hasNext()) {
                RRset rRset = (RRset) AXFR.next();
                Message message3 = new Message(id2);
                Header header = message3.getHeader();
                header.setFlag(0);
                header.setFlag(5);
                i(rRset.getName(), message3, rRset, 1, 1);
                if (tsig2 != null) {
                    tsig2.applyStream(message3, tSIGRecord2, z10);
                    tSIGRecord2 = message3.getTSIG();
                }
                byte[] wire = message3.toWire();
                dataOutputStream.writeShort(wire.length);
                dataOutputStream.write(wire);
                z10 = false;
            }
        } catch (IOException unused) {
            System.out.println("AXFR failed");
        }
        try {
            socket.close();
            return null;
        } catch (IOException unused2) {
            return null;
        }
    }

    public byte[] r(Message message, int i10) {
        return p(message.getHeader(), i10, message.getQuestion());
    }

    public Zone s(Name name) {
        Zone zone = (Zone) this.f21677b.get(name);
        if (zone != null) {
            return zone;
        }
        int labels = name.labels();
        for (int i10 = 1; i10 < labels; i10++) {
            Zone zone2 = (Zone) this.f21677b.get(new Name(name, i10));
            if (zone2 != null) {
                return zone2;
            }
        }
        return null;
    }

    public RRset t(Name name, int i10, int i11, boolean z10) {
        Zone s10 = s(name);
        if (s10 != null) {
            return s10.findExactMatch(name, i10);
        }
        Cache w10 = w(i11);
        RRset[] findAnyRecords = z10 ? w10.findAnyRecords(name, i10) : w10.findRecords(name, i10);
        if (findAnyRecords == null) {
            return null;
        }
        return findAnyRecords[0];
    }

    public byte[] u(byte[] bArr) {
        try {
            return p(new Header(bArr), 1, (Record) null);
        } catch (IOException unused) {
            return null;
        }
    }

    /* access modifiers changed from: package-private */
    public byte[] v(Message message, byte[] bArr, int i10, Socket socket) throws IOException {
        TSIG tsig;
        int i11;
        Message message2 = message;
        byte[] bArr2 = bArr;
        Header header = message.getHeader();
        if (header.getFlag(0)) {
            return null;
        }
        if (header.getRcode() != 0) {
            return r(message2, 1);
        }
        if (header.getOpcode() != 0) {
            return r(message2, 4);
        }
        Record question = message.getQuestion();
        TSIGRecord tsig2 = message.getTSIG();
        if (tsig2 != null) {
            TSIG tsig3 = (TSIG) this.f21678c.get(tsig2.getName());
            if (tsig3 == null || tsig3.verify(message2, bArr2, i10, (TSIGRecord) null) != 0) {
                return u(bArr2);
            }
            tsig = tsig3;
        } else {
            tsig = null;
        }
        OPTRecord opt = message.getOPT();
        if (opt != null) {
            opt.getVersion();
        }
        if (socket != null) {
            i11 = 65535;
        } else {
            i11 = 512;
            if (opt != null) {
                i11 = Math.max(opt.getPayloadSize(), 512);
            }
        }
        int i12 = i11;
        int i13 = (opt == null || (opt.getFlags() & 32768) == 0) ? 0 : 1;
        Message message3 = new Message(message.getHeader().getID());
        message3.getHeader().setFlag(0);
        if (message.getHeader().getFlag(7)) {
            message3.getHeader().setFlag(7);
        }
        message3.addRecord(question, 0);
        Name name = question.getName();
        int type = question.getType();
        int dClass = question.getDClass();
        if (type == 252 && socket != null) {
            return q(name, message, tsig, tsig2, socket);
        }
        if (!Type.isRR(type) && type != 255) {
            return r(message2, 4);
        }
        int i14 = i13;
        Message message4 = message3;
        byte d10 = d(message3, name, type, dClass, 0, i14);
        if (d10 != 0 && d10 != 3) {
            return r(message2, d10);
        }
        int i15 = i14;
        b(message4, i15);
        if (opt != null) {
            message4.addRecord(new OPTRecord(4096, d10, 0, i15 == 1 ? 32768 : 0), 3);
        }
        message4.setTSIG(tsig, 0, tsig2);
        return message4.toWire(i12);
    }

    public Cache w(int i10) {
        Cache cache = (Cache) this.f21676a.get(new Integer(i10));
        if (cache != null) {
            return cache;
        }
        Cache cache2 = new Cache(i10);
        this.f21676a.put(new Integer(i10), cache2);
        return cache2;
    }

    public void y(InetAddress inetAddress, int i10) {
        try {
            while (true) {
                new Thread(new d(this, new ServerSocket(i10, 128, inetAddress).accept())).start();
            }
        } catch (IOException e10) {
            PrintStream printStream = System.out;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("serveTCP(");
            stringBuffer.append(o(inetAddress, i10));
            stringBuffer.append("): ");
            stringBuffer.append(e10);
            printStream.println(stringBuffer.toString());
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:?, code lost:
        r6 = u(r2);
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0026 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void z(java.net.InetAddress r11, int r12) {
        /*
            r10 = this;
            java.net.DatagramSocket r0 = new java.net.DatagramSocket     // Catch:{ IOException -> 0x0054 }
            r0.<init>(r12, r11)     // Catch:{ IOException -> 0x0054 }
            r1 = 512(0x200, float:7.175E-43)
            byte[] r2 = new byte[r1]     // Catch:{ IOException -> 0x0054 }
            java.net.DatagramPacket r3 = new java.net.DatagramPacket     // Catch:{ IOException -> 0x0054 }
            r3.<init>(r2, r1)     // Catch:{ IOException -> 0x0054 }
            r4 = 0
            r5 = r4
        L_0x0010:
            r3.setLength(r1)     // Catch:{ IOException -> 0x0054 }
            r0.receive(r3)     // Catch:{ InterruptedIOException -> 0x0010 }
            org.xbill.DNS.Message r6 = new org.xbill.DNS.Message     // Catch:{ IOException -> 0x0026 }
            r6.<init>((byte[]) r2)     // Catch:{ IOException -> 0x0026 }
            int r7 = r3.getLength()     // Catch:{ IOException -> 0x0026 }
            byte[] r6 = r10.v(r6, r2, r7, r4)     // Catch:{ IOException -> 0x0026 }
            if (r6 != 0) goto L_0x002a
            goto L_0x0010
        L_0x0026:
            byte[] r6 = r10.u(r2)     // Catch:{ IOException -> 0x0054 }
        L_0x002a:
            if (r5 != 0) goto L_0x003b
            java.net.DatagramPacket r5 = new java.net.DatagramPacket     // Catch:{ IOException -> 0x0054 }
            int r7 = r6.length     // Catch:{ IOException -> 0x0054 }
            java.net.InetAddress r8 = r3.getAddress()     // Catch:{ IOException -> 0x0054 }
            int r9 = r3.getPort()     // Catch:{ IOException -> 0x0054 }
            r5.<init>(r6, r7, r8, r9)     // Catch:{ IOException -> 0x0054 }
            goto L_0x0050
        L_0x003b:
            r5.setData(r6)     // Catch:{ IOException -> 0x0054 }
            int r6 = r6.length     // Catch:{ IOException -> 0x0054 }
            r5.setLength(r6)     // Catch:{ IOException -> 0x0054 }
            java.net.InetAddress r6 = r3.getAddress()     // Catch:{ IOException -> 0x0054 }
            r5.setAddress(r6)     // Catch:{ IOException -> 0x0054 }
            int r6 = r3.getPort()     // Catch:{ IOException -> 0x0054 }
            r5.setPort(r6)     // Catch:{ IOException -> 0x0054 }
        L_0x0050:
            r0.send(r5)     // Catch:{ IOException -> 0x0054 }
            goto L_0x0010
        L_0x0054:
            r0 = move-exception
            java.io.PrintStream r1 = java.lang.System.out
            java.lang.StringBuffer r2 = new java.lang.StringBuffer
            r2.<init>()
            java.lang.String r3 = "serveUDP("
            r2.append(r3)
            java.lang.String r11 = o(r11, r12)
            r2.append(r11)
            java.lang.String r11 = "): "
            r2.append(r11)
            r2.append(r0)
            java.lang.String r11 = r2.toString()
            r1.println(r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g.z(java.net.InetAddress, int):void");
    }
}
