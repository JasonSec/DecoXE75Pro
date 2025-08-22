package io.netty.handler.codec.spdy;

import io.netty.util.internal.StringUtil;

public class DefaultSpdyPingFrame implements SpdyPingFrame {

    /* renamed from: id  reason: collision with root package name */
    private int f87899id;

    public DefaultSpdyPingFrame(int i10) {
        setId(i10);
    }

    public int id() {
        return this.f87899id;
    }

    public SpdyPingFrame setId(int i10) {
        this.f87899id = i10;
        return this;
    }

    public String toString() {
        return StringUtil.simpleClassName((Object) this) + StringUtil.NEWLINE + "--> ID = " + id();
    }
}
