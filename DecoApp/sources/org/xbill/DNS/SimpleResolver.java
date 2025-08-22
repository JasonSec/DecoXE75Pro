package org.xbill.DNS;

import java.io.IOException;
import java.io.PrintStream;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.net.UnknownHostException;
import java.util.List;
import kl.a;

public class SimpleResolver implements Resolver {
    public static final int DEFAULT_EDNS_PAYLOADSIZE = 1280;
    public static final int DEFAULT_PORT = 53;
    private static final short DEFAULT_UDPSIZE = 512;
    private static String defaultResolver = "localhost";
    private static int uniqueID;
    private InetSocketAddress address;
    private boolean ignoreTruncation;
    private InetSocketAddress localAddress;
    private OPTRecord queryOPT;
    private long timeoutValue;
    private TSIG tsig;
    private boolean useTCP;

    public SimpleResolver() throws UnknownHostException {
        this((String) null);
    }

    public SimpleResolver(String str) throws UnknownHostException {
        this.timeoutValue = 10000;
        if (str == null && (str = ResolverConfig.getCurrentConfig().server()) == null) {
            str = defaultResolver;
        }
        this.address = new InetSocketAddress(str.equals("0") ? InetAddress.getLocalHost() : InetAddress.getByName(str), 53);
    }

    private void applyEDNS(Message message) {
        if (this.queryOPT != null && message.getOPT() == null) {
            message.addRecord(this.queryOPT, 3);
        }
    }

    private int maxUDPSize(Message message) {
        OPTRecord opt = message.getOPT();
        if (opt == null) {
            return 512;
        }
        return opt.getPayloadSize();
    }

    private Message parseMessage(byte[] bArr) throws WireParseException {
        try {
            return new Message(bArr);
        } catch (IOException e10) {
            e = e10;
            if (Options.check("verbose")) {
                e.printStackTrace();
            }
            if (!(e instanceof WireParseException)) {
                e = new WireParseException("Error parsing message");
            }
            throw ((WireParseException) e);
        }
    }

    private Message sendAXFR(Message message) throws IOException {
        ZoneTransferIn newAXFR = ZoneTransferIn.newAXFR(message.getQuestion().getName(), (SocketAddress) this.address, this.tsig);
        newAXFR.setTimeout((int) (getTimeout() / 1000));
        newAXFR.setLocalAddress(this.localAddress);
        try {
            newAXFR.run();
            List<Record> axfr = newAXFR.getAXFR();
            Message message2 = new Message(message.getHeader().getID());
            message2.getHeader().setFlag(5);
            message2.getHeader().setFlag(0);
            message2.addRecord(message.getQuestion(), 0);
            for (Record addRecord : axfr) {
                message2.addRecord(addRecord, 1);
            }
            return message2;
        } catch (ZoneTransferException e10) {
            throw new WireParseException(e10.getMessage());
        }
    }

    public static void setDefaultResolver(String str) {
        defaultResolver = str;
    }

    private void verifyTSIG(Message message, Message message2, byte[] bArr, TSIG tsig2) {
        if (tsig2 != null) {
            int verify = tsig2.verify(message2, bArr, message.getTSIG());
            if (Options.check("verbose")) {
                PrintStream printStream = System.err;
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append("TSIG verify: ");
                stringBuffer.append(Rcode.TSIGstring(verify));
                printStream.println(stringBuffer.toString());
            }
        }
    }

    public InetSocketAddress getAddress() {
        return this.address;
    }

    /* access modifiers changed from: package-private */
    public TSIG getTSIGKey() {
        return this.tsig;
    }

    /* access modifiers changed from: package-private */
    public long getTimeout() {
        return this.timeoutValue;
    }

    public Message send(Message message) throws IOException {
        Message parseMessage;
        Record question;
        if (Options.check("verbose")) {
            PrintStream printStream = System.err;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("Sending to ");
            stringBuffer.append(this.address.getAddress().getHostAddress());
            stringBuffer.append(":");
            stringBuffer.append(this.address.getPort());
            printStream.println(stringBuffer.toString());
        }
        if (message.getHeader().getOpcode() == 0 && (question = message.getQuestion()) != null && question.getType() == 252) {
            return sendAXFR(message);
        }
        Message message2 = (Message) message.clone();
        applyEDNS(message2);
        TSIG tsig2 = this.tsig;
        if (tsig2 != null) {
            tsig2.apply(message2, (TSIGRecord) null);
        }
        byte[] wire = message2.toWire(65535);
        int maxUDPSize = maxUDPSize(message2);
        long currentTimeMillis = System.currentTimeMillis() + this.timeoutValue;
        boolean z10 = false;
        while (true) {
            boolean z11 = (this.useTCP || wire.length > maxUDPSize) ? true : z10;
            InetSocketAddress inetSocketAddress = this.localAddress;
            InetSocketAddress inetSocketAddress2 = this.address;
            byte[] sendrecv = z11 ? TCPClient.sendrecv(inetSocketAddress, inetSocketAddress2, wire, currentTimeMillis) : UDPClient.sendrecv(inetSocketAddress, inetSocketAddress2, wire, maxUDPSize, currentTimeMillis);
            if (sendrecv.length >= 12) {
                int i10 = ((sendrecv[0] & 255) << 8) + (sendrecv[1] & 255);
                int id2 = message2.getHeader().getID();
                if (i10 != id2) {
                    StringBuffer stringBuffer2 = new StringBuffer();
                    stringBuffer2.append("invalid message id: expected ");
                    stringBuffer2.append(id2);
                    stringBuffer2.append("; got id ");
                    stringBuffer2.append(i10);
                    String stringBuffer3 = stringBuffer2.toString();
                    if (!z11) {
                        if (Options.check("verbose")) {
                            System.err.println(stringBuffer3);
                        }
                        z10 = z11;
                    } else {
                        throw new WireParseException(stringBuffer3);
                    }
                } else {
                    parseMessage = parseMessage(sendrecv);
                    verifyTSIG(message2, parseMessage, sendrecv, this.tsig);
                    if (z11 || this.ignoreTruncation || !parseMessage.getHeader().getFlag(6)) {
                        return parseMessage;
                    }
                    z10 = true;
                }
            } else {
                throw new WireParseException("invalid DNS header - too short");
            }
        }
        return parseMessage;
    }

    public Object sendAsync(Message message, ResolverListener resolverListener) {
        Integer num;
        synchronized (this) {
            int i10 = uniqueID;
            uniqueID = i10 + 1;
            num = new Integer(i10);
        }
        Record question = message.getQuestion();
        String name = question != null ? question.getName().toString() : "(none)";
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(getClass());
        stringBuffer.append(a.f87086c);
        stringBuffer.append(name);
        String stringBuffer2 = stringBuffer.toString();
        ResolveThread resolveThread = new ResolveThread(this, message, num, resolverListener);
        resolveThread.setName(stringBuffer2);
        resolveThread.setDaemon(true);
        resolveThread.start();
        return num;
    }

    public void setAddress(InetAddress inetAddress) {
        this.address = new InetSocketAddress(inetAddress, this.address.getPort());
    }

    public void setAddress(InetSocketAddress inetSocketAddress) {
        this.address = inetSocketAddress;
    }

    public void setEDNS(int i10) {
        setEDNS(i10, 0, 0, (List) null);
    }

    public void setEDNS(int i10, int i11, int i12, List list) {
        if (i10 == 0 || i10 == -1) {
            if (i11 == 0) {
                i11 = 1280;
            }
            this.queryOPT = new OPTRecord(i11, 0, i10, i12, list);
            return;
        }
        throw new IllegalArgumentException("invalid EDNS level - must be 0 or -1");
    }

    public void setIgnoreTruncation(boolean z10) {
        this.ignoreTruncation = z10;
    }

    public void setLocalAddress(InetAddress inetAddress) {
        this.localAddress = new InetSocketAddress(inetAddress, 0);
    }

    public void setLocalAddress(InetSocketAddress inetSocketAddress) {
        this.localAddress = inetSocketAddress;
    }

    public void setPort(int i10) {
        this.address = new InetSocketAddress(this.address.getAddress(), i10);
    }

    public void setTCP(boolean z10) {
        this.useTCP = z10;
    }

    public void setTSIGKey(TSIG tsig2) {
        this.tsig = tsig2;
    }

    public void setTimeout(int i10) {
        setTimeout(i10, 0);
    }

    public void setTimeout(int i10, int i11) {
        this.timeoutValue = (((long) i10) * 1000) + ((long) i11);
    }
}
