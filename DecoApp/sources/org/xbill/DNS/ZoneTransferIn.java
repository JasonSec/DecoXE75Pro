package org.xbill.DNS;

import java.io.IOException;
import java.io.PrintStream;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.List;
import kl.a;
import org.xbill.DNS.TSIG;

public class ZoneTransferIn {
    private static final int AXFR = 6;
    private static final int END = 7;
    private static final int FIRSTDATA = 1;
    private static final int INITIALSOA = 0;
    private static final int IXFR_ADD = 5;
    private static final int IXFR_ADDSOA = 4;
    private static final int IXFR_DEL = 3;
    private static final int IXFR_DELSOA = 2;
    private SocketAddress address;
    private TCPClient client;
    private long current_serial;
    private int dclass;
    private long end_serial;
    private ZoneTransferHandler handler;
    private Record initialsoa;
    private long ixfr_serial;
    private SocketAddress localAddress;
    private int qtype;
    private int rtype;
    private int state;
    private long timeout = 900000;
    private TSIG tsig;
    private TSIG.StreamVerifier verifier;
    private boolean want_fallback;
    private Name zname;

    private static class BasicHandler implements ZoneTransferHandler {
        /* access modifiers changed from: private */
        public List axfr;
        /* access modifiers changed from: private */
        public List ixfr;

        private BasicHandler() {
        }

        public void handleRecord(Record record) {
            List list;
            List list2 = this.ixfr;
            if (list2 != null) {
                Delta delta = (Delta) list2.get(list2.size() - 1);
                list = delta.adds.size() > 0 ? delta.adds : delta.deletes;
            } else {
                list = this.axfr;
            }
            list.add(record);
        }

        public void startAXFR() {
            this.axfr = new ArrayList();
        }

        public void startIXFR() {
            this.ixfr = new ArrayList();
        }

        public void startIXFRAdds(Record record) {
            List list = this.ixfr;
            Delta delta = (Delta) list.get(list.size() - 1);
            delta.adds.add(record);
            delta.end = ZoneTransferIn.getSOASerial(record);
        }

        public void startIXFRDeletes(Record record) {
            Delta delta = new Delta();
            delta.deletes.add(record);
            delta.start = ZoneTransferIn.getSOASerial(record);
            this.ixfr.add(delta);
        }
    }

    public static class Delta {
        public List adds;
        public List deletes;
        public long end;
        public long start;

        private Delta() {
            this.adds = new ArrayList();
            this.deletes = new ArrayList();
        }
    }

    public interface ZoneTransferHandler {
        void handleRecord(Record record) throws ZoneTransferException;

        void startAXFR() throws ZoneTransferException;

        void startIXFR() throws ZoneTransferException;

        void startIXFRAdds(Record record) throws ZoneTransferException;

        void startIXFRDeletes(Record record) throws ZoneTransferException;
    }

    private ZoneTransferIn() {
    }

    private ZoneTransferIn(Name name, int i10, long j10, boolean z10, SocketAddress socketAddress, TSIG tsig2) {
        this.address = socketAddress;
        this.tsig = tsig2;
        if (name.isAbsolute()) {
            this.zname = name;
        } else {
            try {
                this.zname = Name.concatenate(name, Name.root);
            } catch (NameTooLongException unused) {
                throw new IllegalArgumentException("ZoneTransferIn: name too long");
            }
        }
        this.qtype = i10;
        this.dclass = 1;
        this.ixfr_serial = j10;
        this.want_fallback = z10;
        this.state = 0;
    }

    private void closeConnection() {
        try {
            TCPClient tCPClient = this.client;
            if (tCPClient != null) {
                tCPClient.cleanup();
            }
        } catch (IOException unused) {
        }
    }

    private void doxfr() throws IOException, ZoneTransferException {
        sendQuery();
        while (this.state != 7) {
            byte[] recv = this.client.recv();
            Message parseMessage = parseMessage(recv);
            if (parseMessage.getHeader().getRcode() == 0 && this.verifier != null) {
                parseMessage.getTSIG();
                if (this.verifier.verify(parseMessage, recv) != 0) {
                    fail("TSIG failure");
                }
            }
            Record[] sectionArray = parseMessage.getSectionArray(1);
            if (this.state == 0) {
                int rcode = parseMessage.getRcode();
                if (rcode != 0) {
                    if (this.qtype == 251 && rcode == 4) {
                        fallback();
                        doxfr();
                        return;
                    }
                    fail(Rcode.string(rcode));
                }
                Record question = parseMessage.getQuestion();
                if (!(question == null || question.getType() == this.qtype)) {
                    fail("invalid question section");
                }
                if (sectionArray.length == 0 && this.qtype == 251) {
                    fallback();
                    doxfr();
                    return;
                }
            }
            for (Record parseRR : sectionArray) {
                parseRR(parseRR);
            }
            if (this.state == 7 && this.verifier != null && !parseMessage.isVerified()) {
                fail("last message must be signed");
            }
        }
    }

    private void fail(String str) throws ZoneTransferException {
        throw new ZoneTransferException(str);
    }

    private void fallback() throws ZoneTransferException {
        if (!this.want_fallback) {
            fail("server doesn't support IXFR");
        }
        logxfr("falling back to AXFR");
        this.qtype = 252;
        this.state = 0;
    }

    private BasicHandler getBasicHandler() throws IllegalArgumentException {
        ZoneTransferHandler zoneTransferHandler = this.handler;
        if (zoneTransferHandler instanceof BasicHandler) {
            return (BasicHandler) zoneTransferHandler;
        }
        throw new IllegalArgumentException("ZoneTransferIn used callback interface");
    }

    /* access modifiers changed from: private */
    public static long getSOASerial(Record record) {
        return ((SOARecord) record).getSerial();
    }

    private void logxfr(String str) {
        if (Options.check("verbose")) {
            PrintStream printStream = System.out;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(this.zname);
            stringBuffer.append(a.f87086c);
            stringBuffer.append(str);
            printStream.println(stringBuffer.toString());
        }
    }

    public static ZoneTransferIn newAXFR(Name name, String str, int i10, TSIG tsig2) throws UnknownHostException {
        if (i10 == 0) {
            i10 = 53;
        }
        return newAXFR(name, (SocketAddress) new InetSocketAddress(str, i10), tsig2);
    }

    public static ZoneTransferIn newAXFR(Name name, String str, TSIG tsig2) throws UnknownHostException {
        return newAXFR(name, str, 0, tsig2);
    }

    public static ZoneTransferIn newAXFR(Name name, SocketAddress socketAddress, TSIG tsig2) {
        return new ZoneTransferIn(name, 252, 0, false, socketAddress, tsig2);
    }

    public static ZoneTransferIn newIXFR(Name name, long j10, boolean z10, String str, int i10, TSIG tsig2) throws UnknownHostException {
        if (i10 == 0) {
            i10 = 53;
        }
        return newIXFR(name, j10, z10, (SocketAddress) new InetSocketAddress(str, i10), tsig2);
    }

    public static ZoneTransferIn newIXFR(Name name, long j10, boolean z10, String str, TSIG tsig2) throws UnknownHostException {
        return newIXFR(name, j10, z10, str, 0, tsig2);
    }

    public static ZoneTransferIn newIXFR(Name name, long j10, boolean z10, SocketAddress socketAddress, TSIG tsig2) {
        return new ZoneTransferIn(name, 251, j10, z10, socketAddress, tsig2);
    }

    private void openConnection() throws IOException {
        TCPClient tCPClient = new TCPClient(System.currentTimeMillis() + this.timeout);
        this.client = tCPClient;
        SocketAddress socketAddress = this.localAddress;
        if (socketAddress != null) {
            tCPClient.bind(socketAddress);
        }
        this.client.connect(this.address);
    }

    private Message parseMessage(byte[] bArr) throws WireParseException {
        try {
            return new Message(bArr);
        } catch (IOException e10) {
            if (e10 instanceof WireParseException) {
                throw ((WireParseException) e10);
            }
            throw new WireParseException("Error parsing message");
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0039, code lost:
        r7.state = 7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0064, code lost:
        parseRR(r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0067, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x007b, code lost:
        r7.handler.handleRecord(r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0087, code lost:
        r7.state = r8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0014, code lost:
        fail(r8);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void parseRR(org.xbill.DNS.Record r8) throws org.xbill.DNS.ZoneTransferException {
        /*
            r7 = this;
            int r0 = r8.getType()
            int r1 = r7.state
            r2 = 2
            r3 = 1
            r4 = 7
            r5 = 251(0xfb, float:3.52E-43)
            r6 = 6
            switch(r1) {
                case 0: goto L_0x00c4;
                case 1: goto L_0x008a;
                case 2: goto L_0x0081;
                case 3: goto L_0x006f;
                case 4: goto L_0x0068;
                case 5: goto L_0x002d;
                case 6: goto L_0x0019;
                case 7: goto L_0x0012;
                default: goto L_0x000f;
            }
        L_0x000f:
            java.lang.String r8 = "invalid state"
            goto L_0x0014
        L_0x0012:
            java.lang.String r8 = "extra data"
        L_0x0014:
            r7.fail(r8)
            goto L_0x00e8
        L_0x0019:
            if (r0 != r3) goto L_0x0025
            int r1 = r8.getDClass()
            int r2 = r7.dclass
            if (r1 == r2) goto L_0x0025
            goto L_0x00e8
        L_0x0025:
            org.xbill.DNS.ZoneTransferIn$ZoneTransferHandler r1 = r7.handler
            r1.handleRecord(r8)
            if (r0 != r6) goto L_0x00e8
            goto L_0x0039
        L_0x002d:
            if (r0 != r6) goto L_0x007b
            long r0 = getSOASerial(r8)
            long r5 = r7.end_serial
            int r3 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r3 != 0) goto L_0x003d
        L_0x0039:
            r7.state = r4
            goto L_0x00e8
        L_0x003d:
            long r3 = r7.current_serial
            int r3 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r3 == 0) goto L_0x0062
            java.lang.StringBuffer r2 = new java.lang.StringBuffer
            r2.<init>()
            java.lang.String r3 = "IXFR out of sync: expected serial "
            r2.append(r3)
            long r3 = r7.current_serial
            r2.append(r3)
            java.lang.String r3 = " , got "
            r2.append(r3)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r7.fail(r0)
            goto L_0x007b
        L_0x0062:
            r7.state = r2
        L_0x0064:
            r7.parseRR(r8)
            return
        L_0x0068:
            org.xbill.DNS.ZoneTransferIn$ZoneTransferHandler r0 = r7.handler
            r0.startIXFRAdds(r8)
            r8 = 5
            goto L_0x0087
        L_0x006f:
            if (r0 != r6) goto L_0x007b
            long r0 = getSOASerial(r8)
            r7.current_serial = r0
            r0 = 4
            r7.state = r0
            goto L_0x0064
        L_0x007b:
            org.xbill.DNS.ZoneTransferIn$ZoneTransferHandler r0 = r7.handler
            r0.handleRecord(r8)
            goto L_0x00e8
        L_0x0081:
            org.xbill.DNS.ZoneTransferIn$ZoneTransferHandler r0 = r7.handler
            r0.startIXFRDeletes(r8)
            r8 = 3
        L_0x0087:
            r7.state = r8
            goto L_0x00e8
        L_0x008a:
            int r1 = r7.qtype
            if (r1 != r5) goto L_0x00a9
            if (r0 != r6) goto L_0x00a9
            long r0 = getSOASerial(r8)
            long r3 = r7.ixfr_serial
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 != 0) goto L_0x00a9
            r7.rtype = r5
            org.xbill.DNS.ZoneTransferIn$ZoneTransferHandler r0 = r7.handler
            r0.startIXFR()
            java.lang.String r0 = "got incremental response"
            r7.logxfr(r0)
            r7.state = r2
            goto L_0x00c0
        L_0x00a9:
            r0 = 252(0xfc, float:3.53E-43)
            r7.rtype = r0
            org.xbill.DNS.ZoneTransferIn$ZoneTransferHandler r0 = r7.handler
            r0.startAXFR()
            org.xbill.DNS.ZoneTransferIn$ZoneTransferHandler r0 = r7.handler
            org.xbill.DNS.Record r1 = r7.initialsoa
            r0.handleRecord(r1)
            java.lang.String r0 = "got nonincremental response"
            r7.logxfr(r0)
            r7.state = r6
        L_0x00c0:
            r7.parseRR(r8)
            return
        L_0x00c4:
            if (r0 == r6) goto L_0x00cb
            java.lang.String r0 = "missing initial SOA"
            r7.fail(r0)
        L_0x00cb:
            r7.initialsoa = r8
            long r0 = getSOASerial(r8)
            r7.end_serial = r0
            int r8 = r7.qtype
            if (r8 != r5) goto L_0x00e6
            long r5 = r7.ixfr_serial
            int r8 = org.xbill.DNS.Serial.compare(r0, r5)
            if (r8 > 0) goto L_0x00e6
            java.lang.String r8 = "up to date"
            r7.logxfr(r8)
            goto L_0x0039
        L_0x00e6:
            r7.state = r3
        L_0x00e8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.xbill.DNS.ZoneTransferIn.parseRR(org.xbill.DNS.Record):void");
    }

    private void sendQuery() throws IOException {
        Record newRecord = Record.newRecord(this.zname, this.qtype, this.dclass);
        Message message = new Message();
        message.getHeader().setOpcode(0);
        message.addRecord(newRecord, 0);
        if (this.qtype == 251) {
            Name name = this.zname;
            int i10 = this.dclass;
            Name name2 = Name.root;
            message.addRecord(new SOARecord(name, i10, 0, name2, name2, this.ixfr_serial, 0, 0, 0, 0), 2);
        }
        TSIG tsig2 = this.tsig;
        if (tsig2 != null) {
            tsig2.apply(message, (TSIGRecord) null);
            this.verifier = new TSIG.StreamVerifier(this.tsig, message.getTSIG());
        }
        this.client.send(message.toWire(65535));
    }

    public List getAXFR() {
        return getBasicHandler().axfr;
    }

    public List getIXFR() {
        return getBasicHandler().ixfr;
    }

    public Name getName() {
        return this.zname;
    }

    public int getType() {
        return this.qtype;
    }

    public boolean isAXFR() {
        return this.rtype == 252;
    }

    public boolean isCurrent() {
        BasicHandler basicHandler = getBasicHandler();
        return basicHandler.axfr == null && basicHandler.ixfr == null;
    }

    public boolean isIXFR() {
        return this.rtype == 251;
    }

    public List run() throws IOException, ZoneTransferException {
        BasicHandler basicHandler = new BasicHandler();
        run(basicHandler);
        return basicHandler.axfr != null ? basicHandler.axfr : basicHandler.ixfr;
    }

    public void run(ZoneTransferHandler zoneTransferHandler) throws IOException, ZoneTransferException {
        this.handler = zoneTransferHandler;
        try {
            openConnection();
            doxfr();
        } finally {
            closeConnection();
        }
    }

    public void setDClass(int i10) {
        DClass.check(i10);
        this.dclass = i10;
    }

    public void setLocalAddress(SocketAddress socketAddress) {
        this.localAddress = socketAddress;
    }

    public void setTimeout(int i10) {
        if (i10 >= 0) {
            this.timeout = ((long) i10) * 1000;
            return;
        }
        throw new IllegalArgumentException("timeout cannot be negative");
    }
}
