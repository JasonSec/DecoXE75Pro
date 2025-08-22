package io.netty.handler.codec.http;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.StringUtil;
import java.util.Iterator;
import java.util.Map;
import kl.a;

public class DefaultLastHttpContent extends DefaultHttpContent implements LastHttpContent {
    private final HttpHeaders trailingHeaders;

    public DefaultLastHttpContent() {
        this(Unpooled.buffer(0));
    }

    public DefaultLastHttpContent(ByteBuf byteBuf) {
        this(byteBuf, (HttpHeadersFactory) DefaultHttpHeadersFactory.trailersFactory());
    }

    public DefaultLastHttpContent(ByteBuf byteBuf, HttpHeaders httpHeaders) {
        super(byteBuf);
        this.trailingHeaders = (HttpHeaders) ObjectUtil.checkNotNull(httpHeaders, "trailingHeaders");
    }

    public DefaultLastHttpContent(ByteBuf byteBuf, HttpHeadersFactory httpHeadersFactory) {
        super(byteBuf);
        this.trailingHeaders = httpHeadersFactory.newHeaders();
    }

    @Deprecated
    public DefaultLastHttpContent(ByteBuf byteBuf, boolean z10) {
        this(byteBuf, (HttpHeadersFactory) DefaultHttpHeadersFactory.trailersFactory().withValidation(z10));
    }

    private void appendHeaders(StringBuilder sb2) {
        Iterator<Map.Entry<String, String>> it2 = trailingHeaders().iterator();
        while (it2.hasNext()) {
            Map.Entry next = it2.next();
            sb2.append((String) next.getKey());
            sb2.append(a.f87086c);
            sb2.append((String) next.getValue());
            sb2.append(StringUtil.NEWLINE);
        }
    }

    public LastHttpContent copy() {
        return replace(content().copy());
    }

    public LastHttpContent duplicate() {
        return replace(content().duplicate());
    }

    public LastHttpContent replace(ByteBuf byteBuf) {
        return new DefaultLastHttpContent(byteBuf, trailingHeaders().copy());
    }

    public LastHttpContent retain() {
        super.retain();
        return this;
    }

    public LastHttpContent retain(int i10) {
        super.retain(i10);
        return this;
    }

    public LastHttpContent retainedDuplicate() {
        return replace(content().retainedDuplicate());
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(super.toString());
        String str = StringUtil.NEWLINE;
        sb2.append(str);
        appendHeaders(sb2);
        sb2.setLength(sb2.length() - str.length());
        return sb2.toString();
    }

    public LastHttpContent touch() {
        super.touch();
        return this;
    }

    public LastHttpContent touch(Object obj) {
        super.touch(obj);
        return this;
    }

    public HttpHeaders trailingHeaders() {
        return this.trailingHeaders;
    }
}
