package com.tplink.tls.codec.tslp;

import com.tplink.tls.codec.tslp.bo.TslpRequest;
import com.tplink.tls.session.e;
import com.tplink.tls.session.g;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToMessageEncoder;
import java.util.List;

public class d extends MessageToMessageEncoder<TslpRequest> {
    /* access modifiers changed from: protected */
    /* renamed from: a */
    public void encode(ChannelHandlerContext channelHandlerContext, TslpRequest tslpRequest, List<Object> list) throws Exception {
        if (g.a(0)) {
            g.b(0, "TslpSessionEncoder", e.f57743a.z(tslpRequest));
        }
        list.add(tslpRequest.buildPacket());
    }
}
