package io.netty.handler.codec.memcache.binary;

import io.netty.buffer.ByteBuf;
import io.netty.handler.codec.memcache.AbstractMemcacheObject;

public abstract class AbstractBinaryMemcacheMessage extends AbstractMemcacheObject implements BinaryMemcacheMessage {
    private long cas;
    private byte dataType;
    private ByteBuf extras;
    private byte extrasLength;
    private ByteBuf key;
    private short keyLength;
    private byte magic;
    private int opaque;
    private byte opcode;
    private int totalBodyLength;

    protected AbstractBinaryMemcacheMessage(ByteBuf byteBuf, ByteBuf byteBuf2) {
        this.key = byteBuf;
        byte b10 = 0;
        this.keyLength = byteBuf == null ? 0 : (short) byteBuf.readableBytes();
        this.extras = byteBuf2;
        b10 = byteBuf2 != null ? (byte) byteBuf2.readableBytes() : b10;
        this.extrasLength = b10;
        this.totalBodyLength = this.keyLength + b10;
    }

    public long cas() {
        return this.cas;
    }

    /* access modifiers changed from: package-private */
    public void copyMeta(AbstractBinaryMemcacheMessage abstractBinaryMemcacheMessage) {
        abstractBinaryMemcacheMessage.magic = this.magic;
        abstractBinaryMemcacheMessage.opcode = this.opcode;
        abstractBinaryMemcacheMessage.keyLength = this.keyLength;
        abstractBinaryMemcacheMessage.extrasLength = this.extrasLength;
        abstractBinaryMemcacheMessage.dataType = this.dataType;
        abstractBinaryMemcacheMessage.totalBodyLength = this.totalBodyLength;
        abstractBinaryMemcacheMessage.opaque = this.opaque;
        abstractBinaryMemcacheMessage.cas = this.cas;
    }

    public byte dataType() {
        return this.dataType;
    }

    /* access modifiers changed from: protected */
    public void deallocate() {
        ByteBuf byteBuf = this.key;
        if (byteBuf != null) {
            byteBuf.release();
        }
        ByteBuf byteBuf2 = this.extras;
        if (byteBuf2 != null) {
            byteBuf2.release();
        }
    }

    public ByteBuf extras() {
        return this.extras;
    }

    public byte extrasLength() {
        return this.extrasLength;
    }

    public ByteBuf key() {
        return this.key;
    }

    public short keyLength() {
        return this.keyLength;
    }

    public byte magic() {
        return this.magic;
    }

    public int opaque() {
        return this.opaque;
    }

    public byte opcode() {
        return this.opcode;
    }

    public BinaryMemcacheMessage retain() {
        super.retain();
        return this;
    }

    public BinaryMemcacheMessage retain(int i10) {
        super.retain(i10);
        return this;
    }

    public BinaryMemcacheMessage setCas(long j10) {
        this.cas = j10;
        return this;
    }

    public BinaryMemcacheMessage setDataType(byte b10) {
        this.dataType = b10;
        return this;
    }

    public BinaryMemcacheMessage setExtras(ByteBuf byteBuf) {
        ByteBuf byteBuf2 = this.extras;
        if (byteBuf2 != null) {
            byteBuf2.release();
        }
        this.extras = byteBuf;
        short s10 = (short) this.extrasLength;
        byte readableBytes = byteBuf == null ? 0 : (byte) byteBuf.readableBytes();
        this.extrasLength = readableBytes;
        this.totalBodyLength = (this.totalBodyLength + readableBytes) - s10;
        return this;
    }

    /* access modifiers changed from: package-private */
    public BinaryMemcacheMessage setExtrasLength(byte b10) {
        this.extrasLength = b10;
        return this;
    }

    public BinaryMemcacheMessage setKey(ByteBuf byteBuf) {
        ByteBuf byteBuf2 = this.key;
        if (byteBuf2 != null) {
            byteBuf2.release();
        }
        this.key = byteBuf;
        short s10 = this.keyLength;
        short readableBytes = byteBuf == null ? 0 : (short) byteBuf.readableBytes();
        this.keyLength = readableBytes;
        this.totalBodyLength = (this.totalBodyLength + readableBytes) - s10;
        return this;
    }

    /* access modifiers changed from: package-private */
    public BinaryMemcacheMessage setKeyLength(short s10) {
        this.keyLength = s10;
        return this;
    }

    public BinaryMemcacheMessage setMagic(byte b10) {
        this.magic = b10;
        return this;
    }

    public BinaryMemcacheMessage setOpaque(int i10) {
        this.opaque = i10;
        return this;
    }

    public BinaryMemcacheMessage setOpcode(byte b10) {
        this.opcode = b10;
        return this;
    }

    public BinaryMemcacheMessage setTotalBodyLength(int i10) {
        this.totalBodyLength = i10;
        return this;
    }

    public int totalBodyLength() {
        return this.totalBodyLength;
    }

    public BinaryMemcacheMessage touch() {
        super.touch();
        return this;
    }

    public BinaryMemcacheMessage touch(Object obj) {
        ByteBuf byteBuf = this.key;
        if (byteBuf != null) {
            byteBuf.touch(obj);
        }
        ByteBuf byteBuf2 = this.extras;
        if (byteBuf2 != null) {
            byteBuf2.touch(obj);
        }
        return this;
    }
}
