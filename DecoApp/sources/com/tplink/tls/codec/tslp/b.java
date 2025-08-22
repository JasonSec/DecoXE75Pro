package com.tplink.tls.codec.tslp;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToByteEncoder;
import ve.a;

public class b extends MessageToByteEncoder<a> {
    /* access modifiers changed from: protected */
    /* renamed from: a */
    public void encode(ChannelHandlerContext channelHandlerContext, a aVar, ByteBuf byteBuf) throws Exception {
        byteBuf.writeBytes(aVar.a());
    }
}
