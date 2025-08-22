package io.netty.buffer;

class UnpooledDuplicatedByteBuf extends DuplicatedByteBuf {
    UnpooledDuplicatedByteBuf(AbstractByteBuf abstractByteBuf) {
        super(abstractByteBuf);
    }

    /* access modifiers changed from: protected */
    public byte _getByte(int i10) {
        return unwrap()._getByte(i10);
    }

    /* access modifiers changed from: protected */
    public int _getInt(int i10) {
        return unwrap()._getInt(i10);
    }

    /* access modifiers changed from: protected */
    public int _getIntLE(int i10) {
        return unwrap()._getIntLE(i10);
    }

    /* access modifiers changed from: protected */
    public long _getLong(int i10) {
        return unwrap()._getLong(i10);
    }

    /* access modifiers changed from: protected */
    public long _getLongLE(int i10) {
        return unwrap()._getLongLE(i10);
    }

    /* access modifiers changed from: protected */
    public short _getShort(int i10) {
        return unwrap()._getShort(i10);
    }

    /* access modifiers changed from: protected */
    public short _getShortLE(int i10) {
        return unwrap()._getShortLE(i10);
    }

    /* access modifiers changed from: protected */
    public int _getUnsignedMedium(int i10) {
        return unwrap()._getUnsignedMedium(i10);
    }

    /* access modifiers changed from: protected */
    public int _getUnsignedMediumLE(int i10) {
        return unwrap()._getUnsignedMediumLE(i10);
    }

    /* access modifiers changed from: protected */
    public void _setByte(int i10, int i11) {
        unwrap()._setByte(i10, i11);
    }

    /* access modifiers changed from: protected */
    public void _setInt(int i10, int i11) {
        unwrap()._setInt(i10, i11);
    }

    /* access modifiers changed from: protected */
    public void _setIntLE(int i10, int i11) {
        unwrap()._setIntLE(i10, i11);
    }

    /* access modifiers changed from: protected */
    public void _setLong(int i10, long j10) {
        unwrap()._setLong(i10, j10);
    }

    /* access modifiers changed from: protected */
    public void _setLongLE(int i10, long j10) {
        unwrap()._setLongLE(i10, j10);
    }

    /* access modifiers changed from: protected */
    public void _setMedium(int i10, int i11) {
        unwrap()._setMedium(i10, i11);
    }

    /* access modifiers changed from: protected */
    public void _setMediumLE(int i10, int i11) {
        unwrap()._setMediumLE(i10, i11);
    }

    /* access modifiers changed from: protected */
    public void _setShort(int i10, int i11) {
        unwrap()._setShort(i10, i11);
    }

    /* access modifiers changed from: protected */
    public void _setShortLE(int i10, int i11) {
        unwrap()._setShortLE(i10, i11);
    }

    public AbstractByteBuf unwrap() {
        return (AbstractByteBuf) super.unwrap();
    }
}
