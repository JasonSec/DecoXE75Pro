package io.netty.buffer;

import io.netty.util.internal.PlatformDependent;
import java.nio.ByteOrder;
import kotlin.z0;

abstract class AbstractUnsafeSwappedByteBuf extends SwappedByteBuf {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private final boolean nativeByteOrder;
    private final AbstractByteBuf wrapped;

    AbstractUnsafeSwappedByteBuf(AbstractByteBuf abstractByteBuf) {
        super(abstractByteBuf);
        this.wrapped = abstractByteBuf;
        this.nativeByteOrder = PlatformDependent.BIG_ENDIAN_NATIVE_ORDER != (order() == ByteOrder.BIG_ENDIAN) ? false : true;
    }

    /* access modifiers changed from: protected */
    public abstract int _getInt(AbstractByteBuf abstractByteBuf, int i10);

    /* access modifiers changed from: protected */
    public abstract long _getLong(AbstractByteBuf abstractByteBuf, int i10);

    /* access modifiers changed from: protected */
    public abstract short _getShort(AbstractByteBuf abstractByteBuf, int i10);

    /* access modifiers changed from: protected */
    public abstract void _setInt(AbstractByteBuf abstractByteBuf, int i10, int i11);

    /* access modifiers changed from: protected */
    public abstract void _setLong(AbstractByteBuf abstractByteBuf, int i10, long j10);

    /* access modifiers changed from: protected */
    public abstract void _setShort(AbstractByteBuf abstractByteBuf, int i10, short s10);

    public final char getChar(int i10) {
        return (char) getShort(i10);
    }

    public final double getDouble(int i10) {
        return Double.longBitsToDouble(getLong(i10));
    }

    public final float getFloat(int i10) {
        return Float.intBitsToFloat(getInt(i10));
    }

    public final int getInt(int i10) {
        this.wrapped.checkIndex(i10, 4);
        int _getInt = _getInt(this.wrapped, i10);
        return this.nativeByteOrder ? _getInt : Integer.reverseBytes(_getInt);
    }

    public final long getLong(int i10) {
        this.wrapped.checkIndex(i10, 8);
        long _getLong = _getLong(this.wrapped, i10);
        return this.nativeByteOrder ? _getLong : Long.reverseBytes(_getLong);
    }

    public final short getShort(int i10) {
        this.wrapped.checkIndex(i10, 2);
        short _getShort = _getShort(this.wrapped, i10);
        return this.nativeByteOrder ? _getShort : Short.reverseBytes(_getShort);
    }

    public final long getUnsignedInt(int i10) {
        return ((long) getInt(i10)) & 4294967295L;
    }

    public final int getUnsignedShort(int i10) {
        return getShort(i10) & z0.f92958d;
    }

    public final ByteBuf setChar(int i10, int i11) {
        setShort(i10, i11);
        return this;
    }

    public final ByteBuf setDouble(int i10, double d10) {
        setLong(i10, Double.doubleToRawLongBits(d10));
        return this;
    }

    public final ByteBuf setFloat(int i10, float f10) {
        setInt(i10, Float.floatToRawIntBits(f10));
        return this;
    }

    public final ByteBuf setInt(int i10, int i11) {
        this.wrapped.checkIndex(i10, 4);
        AbstractByteBuf abstractByteBuf = this.wrapped;
        if (!this.nativeByteOrder) {
            i11 = Integer.reverseBytes(i11);
        }
        _setInt(abstractByteBuf, i10, i11);
        return this;
    }

    public final ByteBuf setLong(int i10, long j10) {
        this.wrapped.checkIndex(i10, 8);
        AbstractByteBuf abstractByteBuf = this.wrapped;
        if (!this.nativeByteOrder) {
            j10 = Long.reverseBytes(j10);
        }
        _setLong(abstractByteBuf, i10, j10);
        return this;
    }

    public final ByteBuf setShort(int i10, int i11) {
        this.wrapped.checkIndex(i10, 2);
        AbstractByteBuf abstractByteBuf = this.wrapped;
        short s10 = (short) i11;
        if (!this.nativeByteOrder) {
            s10 = Short.reverseBytes(s10);
        }
        _setShort(abstractByteBuf, i10, s10);
        return this;
    }

    public final ByteBuf writeChar(int i10) {
        writeShort(i10);
        return this;
    }

    public final ByteBuf writeDouble(double d10) {
        writeLong(Double.doubleToRawLongBits(d10));
        return this;
    }

    public final ByteBuf writeFloat(float f10) {
        writeInt(Float.floatToRawIntBits(f10));
        return this;
    }

    public final ByteBuf writeInt(int i10) {
        this.wrapped.ensureWritable0(4);
        AbstractByteBuf abstractByteBuf = this.wrapped;
        int i11 = abstractByteBuf.writerIndex;
        if (!this.nativeByteOrder) {
            i10 = Integer.reverseBytes(i10);
        }
        _setInt(abstractByteBuf, i11, i10);
        this.wrapped.writerIndex += 4;
        return this;
    }

    public final ByteBuf writeLong(long j10) {
        this.wrapped.ensureWritable0(8);
        AbstractByteBuf abstractByteBuf = this.wrapped;
        int i10 = abstractByteBuf.writerIndex;
        if (!this.nativeByteOrder) {
            j10 = Long.reverseBytes(j10);
        }
        _setLong(abstractByteBuf, i10, j10);
        this.wrapped.writerIndex += 8;
        return this;
    }

    public final ByteBuf writeShort(int i10) {
        this.wrapped.ensureWritable0(2);
        AbstractByteBuf abstractByteBuf = this.wrapped;
        int i11 = abstractByteBuf.writerIndex;
        short s10 = (short) i10;
        if (!this.nativeByteOrder) {
            s10 = Short.reverseBytes(s10);
        }
        _setShort(abstractByteBuf, i11, s10);
        this.wrapped.writerIndex += 2;
        return this;
    }
}
