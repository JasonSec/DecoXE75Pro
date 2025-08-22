package com.tplink.tls.server;

import io.netty.handler.codec.MessageToMessageDecoder;
import ve.a;

public class d extends MessageToMessageDecoder<a> {
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v2, resolved type: com.tplink.tls.codec.tslp.bo.TslpBusinessRequest} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v6, resolved type: com.tplink.tls.codec.tslp.bo.TslpAuthRequest} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v7, resolved type: com.tplink.tls.codec.tslp.bo.TslpBusinessRequest} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v8, resolved type: com.tplink.tls.codec.tslp.bo.TslpBusinessRequest} */
    /* access modifiers changed from: protected */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: a */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void decode(io.netty.channel.ChannelHandlerContext r4, ve.a r5, java.util.List<java.lang.Object> r6) throws java.lang.Exception {
        /*
            r3 = this;
            boolean r4 = r5.l()
            if (r4 == 0) goto L_0x0023
            com.google.gson.Gson r4 = com.tplink.tls.session.e.f57743a
            java.lang.String r0 = new java.lang.String
            byte[] r1 = r5.f()
            java.nio.charset.Charset r2 = java.nio.charset.StandardCharsets.UTF_8
            r0.<init>(r1, r2)
            java.lang.Class<com.tplink.tls.codec.tslp.bo.TslpAuthRequest> r1 = com.tplink.tls.codec.tslp.bo.TslpAuthRequest.class
            java.lang.Object r4 = r4.n(r0, r1)
            com.tplink.tls.codec.tslp.bo.TslpAuthRequest r4 = (com.tplink.tls.codec.tslp.bo.TslpAuthRequest) r4
            int r5 = r5.i()
            r4.setSequence(r5)
            goto L_0x0034
        L_0x0023:
            com.tplink.tls.codec.tslp.bo.TslpBusinessRequest r4 = new com.tplink.tls.codec.tslp.bo.TslpBusinessRequest
            java.lang.String r0 = r5.c()
            int r1 = r5.i()
            byte[] r5 = r5.f()
            r4.<init>((java.lang.String) r0, (int) r1, (byte[]) r5)
        L_0x0034:
            r6.add(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tls.server.d.decode(io.netty.channel.ChannelHandlerContext, ve.a, java.util.List):void");
    }
}
