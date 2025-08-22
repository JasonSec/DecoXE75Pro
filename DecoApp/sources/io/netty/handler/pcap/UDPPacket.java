package io.netty.handler.pcap;

import io.netty.buffer.ByteBuf;

final class UDPPacket {
    private static final short UDP_HEADER_SIZE = 8;

    private UDPPacket() {
    }

    static void writePacket(ByteBuf byteBuf, ByteBuf byteBuf2, int i10, int i11) {
        byteBuf.writeShort(i10);
        byteBuf.writeShort(i11);
        byteBuf.writeShort(byteBuf2.readableBytes() + 8);
        byteBuf.writeShort(1);
        byteBuf.writeBytes(byteBuf2);
    }
}
