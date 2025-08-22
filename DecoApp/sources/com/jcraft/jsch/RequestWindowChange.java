package com.jcraft.jsch;

import org.apache.commons.net.nntp.h;

class RequestWindowChange extends Request {
    int height_pixels = h.G;
    int height_rows = 24;
    int width_columns = 80;
    int width_pixels = 640;

    RequestWindowChange() {
    }

    public void request(Session session, Channel channel) throws Exception {
        super.request(session, channel);
        Buffer buffer = new Buffer();
        Packet packet = new Packet(buffer);
        packet.reset();
        buffer.putByte((byte) 98);
        buffer.putInt(channel.getRecipient());
        buffer.putString(Util.str2byte("window-change"));
        buffer.putByte(waitForReply() ? (byte) 1 : 0);
        buffer.putInt(this.width_columns);
        buffer.putInt(this.height_rows);
        buffer.putInt(this.width_pixels);
        buffer.putInt(this.height_pixels);
        write(packet);
    }

    /* access modifiers changed from: package-private */
    public void setSize(int i10, int i11, int i12, int i13) {
        this.width_columns = i10;
        this.height_rows = i11;
        this.width_pixels = i12;
        this.height_pixels = i13;
    }
}
