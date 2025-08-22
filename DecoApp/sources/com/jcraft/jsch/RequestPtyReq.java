package com.jcraft.jsch;

import org.apache.commons.net.nntp.h;

class RequestPtyReq extends Request {
    private int tcol = 80;
    private byte[] terminal_mode = Util.empty;
    private int thp = h.G;
    private int trow = 24;
    private String ttype = "vt100";
    private int twp = 640;

    RequestPtyReq() {
    }

    public void request(Session session, Channel channel) throws Exception {
        super.request(session, channel);
        Buffer buffer = new Buffer();
        Packet packet = new Packet(buffer);
        packet.reset();
        buffer.putByte((byte) 98);
        buffer.putInt(channel.getRecipient());
        buffer.putString(Util.str2byte("pty-req"));
        buffer.putByte(waitForReply() ? (byte) 1 : 0);
        buffer.putString(Util.str2byte(this.ttype));
        buffer.putInt(this.tcol);
        buffer.putInt(this.trow);
        buffer.putInt(this.twp);
        buffer.putInt(this.thp);
        buffer.putString(this.terminal_mode);
        write(packet);
    }

    /* access modifiers changed from: package-private */
    public void setCode(String str) {
    }

    /* access modifiers changed from: package-private */
    public void setTSize(int i10, int i11, int i12, int i13) {
        this.tcol = i10;
        this.trow = i11;
        this.twp = i12;
        this.thp = i13;
    }

    /* access modifiers changed from: package-private */
    public void setTType(String str) {
        this.ttype = str;
    }

    /* access modifiers changed from: package-private */
    public void setTerminalMode(byte[] bArr) {
        this.terminal_mode = bArr;
    }
}
