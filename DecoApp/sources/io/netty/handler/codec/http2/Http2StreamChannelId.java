package io.netty.handler.codec.http2;

import i.c;
import io.netty.channel.ChannelId;

final class Http2StreamChannelId implements ChannelId {
    private static final long serialVersionUID = -6642338822166867585L;

    /* renamed from: id  reason: collision with root package name */
    private final int f87887id;
    private final ChannelId parentId;

    Http2StreamChannelId(ChannelId channelId, int i10) {
        this.parentId = channelId;
        this.f87887id = i10;
    }

    public String asLongText() {
        return this.parentId.asLongText() + c.f16177b + this.f87887id;
    }

    public String asShortText() {
        return this.parentId.asShortText() + c.f16177b + this.f87887id;
    }

    public int compareTo(ChannelId channelId) {
        if (!(channelId instanceof Http2StreamChannelId)) {
            return this.parentId.compareTo(channelId);
        }
        Http2StreamChannelId http2StreamChannelId = (Http2StreamChannelId) channelId;
        int compareTo = this.parentId.compareTo(http2StreamChannelId.parentId);
        return compareTo == 0 ? this.f87887id - http2StreamChannelId.f87887id : compareTo;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Http2StreamChannelId)) {
            return false;
        }
        Http2StreamChannelId http2StreamChannelId = (Http2StreamChannelId) obj;
        return this.f87887id == http2StreamChannelId.f87887id && this.parentId.equals(http2StreamChannelId.parentId);
    }

    public int hashCode() {
        return (this.f87887id * 31) + this.parentId.hashCode();
    }

    public String toString() {
        return asShortText();
    }
}
