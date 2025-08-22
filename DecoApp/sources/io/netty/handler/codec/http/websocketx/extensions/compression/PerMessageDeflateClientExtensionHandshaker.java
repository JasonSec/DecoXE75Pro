package io.netty.handler.codec.http.websocketx.extensions.compression;

import io.netty.handler.codec.compression.ZlibCodecFactory;
import io.netty.handler.codec.http.websocketx.extensions.WebSocketClientExtensionHandshaker;
import io.netty.handler.codec.http.websocketx.extensions.WebSocketExtensionData;
import io.netty.handler.codec.http.websocketx.extensions.WebSocketExtensionDecoder;
import io.netty.handler.codec.http.websocketx.extensions.WebSocketExtensionEncoder;
import io.netty.handler.codec.http.websocketx.extensions.WebSocketExtensionFilterProvider;
import io.netty.handler.codec.http.websocketx.extensions.a;
import io.netty.util.internal.ObjectUtil;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public final class PerMessageDeflateClientExtensionHandshaker implements WebSocketClientExtensionHandshaker {
    private final boolean allowClientNoContext;
    private final boolean allowClientWindowSize;
    /* access modifiers changed from: private */
    public final int compressionLevel;
    private final WebSocketExtensionFilterProvider extensionFilterProvider;
    private final boolean requestedServerNoContext;
    private final int requestedServerWindowSize;

    private final class PermessageDeflateExtension implements a {
        private final boolean clientNoContext;
        private final int clientWindowSize;
        private final WebSocketExtensionFilterProvider extensionFilterProvider;
        private final boolean serverNoContext;
        private final int serverWindowSize;

        PermessageDeflateExtension(boolean z10, int i10, boolean z11, int i11, WebSocketExtensionFilterProvider webSocketExtensionFilterProvider) {
            this.serverNoContext = z10;
            this.serverWindowSize = i10;
            this.clientNoContext = z11;
            this.clientWindowSize = i11;
            this.extensionFilterProvider = webSocketExtensionFilterProvider;
        }

        public WebSocketExtensionDecoder newExtensionDecoder() {
            return new PerMessageDeflateDecoder(this.serverNoContext, this.extensionFilterProvider.decoderFilter());
        }

        public WebSocketExtensionEncoder newExtensionEncoder() {
            return new PerMessageDeflateEncoder(PerMessageDeflateClientExtensionHandshaker.this.compressionLevel, this.clientWindowSize, this.clientNoContext, this.extensionFilterProvider.encoderFilter());
        }

        public int rsv() {
            return 4;
        }
    }

    public PerMessageDeflateClientExtensionHandshaker() {
        this(6, ZlibCodecFactory.isSupportingWindowSizeAndMemLevel(), 15, false, false);
    }

    public PerMessageDeflateClientExtensionHandshaker(int i10, boolean z10, int i11, boolean z11, boolean z12) {
        this(i10, z10, i11, z11, z12, WebSocketExtensionFilterProvider.DEFAULT);
    }

    public PerMessageDeflateClientExtensionHandshaker(int i10, boolean z10, int i11, boolean z11, boolean z12, WebSocketExtensionFilterProvider webSocketExtensionFilterProvider) {
        if (i11 > 15 || i11 < 8) {
            throw new IllegalArgumentException("requestedServerWindowSize: " + i11 + " (expected: 8-15)");
        } else if (i10 < 0 || i10 > 9) {
            throw new IllegalArgumentException("compressionLevel: " + i10 + " (expected: 0-9)");
        } else {
            this.compressionLevel = i10;
            this.allowClientWindowSize = z10;
            this.requestedServerWindowSize = i11;
            this.allowClientNoContext = z11;
            this.requestedServerNoContext = z12;
            this.extensionFilterProvider = (WebSocketExtensionFilterProvider) ObjectUtil.checkNotNull(webSocketExtensionFilterProvider, "extensionFilterProvider");
        }
    }

    public a handshakeExtension(WebSocketExtensionData webSocketExtensionData) {
        if (!"permessage-deflate".equals(webSocketExtensionData.name())) {
            return null;
        }
        Iterator<Map.Entry<String, String>> it2 = webSocketExtensionData.parameters().entrySet().iterator();
        boolean z10 = false;
        boolean z11 = true;
        int i10 = 15;
        int i11 = 15;
        boolean z12 = false;
        boolean z13 = false;
        while (z11 && it2.hasNext()) {
            Map.Entry next = it2.next();
            if ("client_max_window_bits".equalsIgnoreCase((String) next.getKey())) {
                if (this.allowClientWindowSize && (i11 = Integer.parseInt((String) next.getValue())) <= 15 && i11 >= 8) {
                }
            } else if ("server_max_window_bits".equalsIgnoreCase((String) next.getKey())) {
                i10 = Integer.parseInt((String) next.getValue());
                if (i10 <= 15 && i10 >= 8) {
                }
            } else if ("client_no_context_takeover".equalsIgnoreCase((String) next.getKey())) {
                if (this.allowClientNoContext) {
                    z13 = true;
                }
            } else if ("server_no_context_takeover".equalsIgnoreCase((String) next.getKey())) {
                z12 = true;
            }
            z11 = false;
        }
        if ((!this.requestedServerNoContext || z12) && this.requestedServerWindowSize >= i10) {
            z10 = z11;
        }
        if (!z10) {
            return null;
        }
        return new PermessageDeflateExtension(z12, i10, z13, i11, this.extensionFilterProvider);
    }

    public WebSocketExtensionData newRequestData() {
        HashMap hashMap = new HashMap(4);
        if (this.requestedServerNoContext) {
            hashMap.put("server_no_context_takeover", (Object) null);
        }
        if (this.allowClientNoContext) {
            hashMap.put("client_no_context_takeover", (Object) null);
        }
        int i10 = this.requestedServerWindowSize;
        if (i10 != 15) {
            hashMap.put("server_max_window_bits", Integer.toString(i10));
        }
        if (this.allowClientWindowSize) {
            hashMap.put("client_max_window_bits", (Object) null);
        }
        return new WebSocketExtensionData("permessage-deflate", hashMap);
    }
}
