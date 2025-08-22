package io.netty.buffer;

import io.netty.util.ByteProcessor;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.nio.channels.GatheringByteChannel;
import java.nio.channels.ScatteringByteChannel;
import java.nio.charset.Charset;

@Deprecated
public class SlicedByteBuf extends AbstractUnpooledSlicedByteBuf {
    private int length;

    public SlicedByteBuf(ByteBuf byteBuf, int i10, int i11) {
        super(byteBuf, i10, i11);
    }

    public /* bridge */ /* synthetic */ ByteBufAllocator alloc() {
        return super.alloc();
    }

    public /* bridge */ /* synthetic */ byte[] array() {
        return super.array();
    }

    public /* bridge */ /* synthetic */ int arrayOffset() {
        return super.arrayOffset();
    }

    public int capacity() {
        return this.length;
    }

    public /* bridge */ /* synthetic */ ByteBuf capacity(int i10) {
        return super.capacity(i10);
    }

    public /* bridge */ /* synthetic */ ByteBuf copy(int i10, int i11) {
        return super.copy(i10, i11);
    }

    public /* bridge */ /* synthetic */ ByteBuf duplicate() {
        return super.duplicate();
    }

    public /* bridge */ /* synthetic */ int forEachByte(int i10, int i11, ByteProcessor byteProcessor) {
        return super.forEachByte(i10, i11, byteProcessor);
    }

    public /* bridge */ /* synthetic */ int forEachByteDesc(int i10, int i11, ByteProcessor byteProcessor) {
        return super.forEachByteDesc(i10, i11, byteProcessor);
    }

    public /* bridge */ /* synthetic */ byte getByte(int i10) {
        return super.getByte(i10);
    }

    public /* bridge */ /* synthetic */ int getBytes(int i10, FileChannel fileChannel, long j10, int i11) throws IOException {
        return super.getBytes(i10, fileChannel, j10, i11);
    }

    public /* bridge */ /* synthetic */ int getBytes(int i10, GatheringByteChannel gatheringByteChannel, int i11) throws IOException {
        return super.getBytes(i10, gatheringByteChannel, i11);
    }

    public /* bridge */ /* synthetic */ ByteBuf getBytes(int i10, ByteBuf byteBuf, int i11, int i12) {
        return super.getBytes(i10, byteBuf, i11, i12);
    }

    public /* bridge */ /* synthetic */ ByteBuf getBytes(int i10, OutputStream outputStream, int i11) throws IOException {
        return super.getBytes(i10, outputStream, i11);
    }

    public /* bridge */ /* synthetic */ ByteBuf getBytes(int i10, ByteBuffer byteBuffer) {
        return super.getBytes(i10, byteBuffer);
    }

    public /* bridge */ /* synthetic */ ByteBuf getBytes(int i10, byte[] bArr, int i11, int i12) {
        return super.getBytes(i10, bArr, i11, i12);
    }

    public /* bridge */ /* synthetic */ CharSequence getCharSequence(int i10, int i11, Charset charset) {
        return super.getCharSequence(i10, i11, charset);
    }

    public /* bridge */ /* synthetic */ int getInt(int i10) {
        return super.getInt(i10);
    }

    public /* bridge */ /* synthetic */ int getIntLE(int i10) {
        return super.getIntLE(i10);
    }

    public /* bridge */ /* synthetic */ long getLong(int i10) {
        return super.getLong(i10);
    }

    public /* bridge */ /* synthetic */ long getLongLE(int i10) {
        return super.getLongLE(i10);
    }

    public /* bridge */ /* synthetic */ short getShort(int i10) {
        return super.getShort(i10);
    }

    public /* bridge */ /* synthetic */ short getShortLE(int i10) {
        return super.getShortLE(i10);
    }

    public /* bridge */ /* synthetic */ int getUnsignedMedium(int i10) {
        return super.getUnsignedMedium(i10);
    }

    public /* bridge */ /* synthetic */ int getUnsignedMediumLE(int i10) {
        return super.getUnsignedMediumLE(i10);
    }

    public /* bridge */ /* synthetic */ boolean hasArray() {
        return super.hasArray();
    }

    public /* bridge */ /* synthetic */ boolean hasMemoryAddress() {
        return super.hasMemoryAddress();
    }

    /* access modifiers changed from: package-private */
    public final void initLength(int i10) {
        this.length = i10;
    }

    public /* bridge */ /* synthetic */ boolean isDirect() {
        return super.isDirect();
    }

    /* access modifiers changed from: package-private */
    public final int length() {
        return this.length;
    }

    public /* bridge */ /* synthetic */ long memoryAddress() {
        return super.memoryAddress();
    }

    public /* bridge */ /* synthetic */ ByteBuffer nioBuffer(int i10, int i11) {
        return super.nioBuffer(i10, i11);
    }

    public /* bridge */ /* synthetic */ int nioBufferCount() {
        return super.nioBufferCount();
    }

    public /* bridge */ /* synthetic */ ByteBuffer[] nioBuffers(int i10, int i11) {
        return super.nioBuffers(i10, i11);
    }

    @Deprecated
    public /* bridge */ /* synthetic */ ByteOrder order() {
        return super.order();
    }

    public /* bridge */ /* synthetic */ ByteBuf retainedDuplicate() {
        return super.retainedDuplicate();
    }

    public /* bridge */ /* synthetic */ ByteBuf setByte(int i10, int i11) {
        return super.setByte(i10, i11);
    }

    public /* bridge */ /* synthetic */ int setBytes(int i10, InputStream inputStream, int i11) throws IOException {
        return super.setBytes(i10, inputStream, i11);
    }

    public /* bridge */ /* synthetic */ int setBytes(int i10, FileChannel fileChannel, long j10, int i11) throws IOException {
        return super.setBytes(i10, fileChannel, j10, i11);
    }

    public /* bridge */ /* synthetic */ int setBytes(int i10, ScatteringByteChannel scatteringByteChannel, int i11) throws IOException {
        return super.setBytes(i10, scatteringByteChannel, i11);
    }

    public /* bridge */ /* synthetic */ ByteBuf setBytes(int i10, ByteBuf byteBuf, int i11, int i12) {
        return super.setBytes(i10, byteBuf, i11, i12);
    }

    public /* bridge */ /* synthetic */ ByteBuf setBytes(int i10, ByteBuffer byteBuffer) {
        return super.setBytes(i10, byteBuffer);
    }

    public /* bridge */ /* synthetic */ ByteBuf setBytes(int i10, byte[] bArr, int i11, int i12) {
        return super.setBytes(i10, bArr, i11, i12);
    }

    public /* bridge */ /* synthetic */ ByteBuf setInt(int i10, int i11) {
        return super.setInt(i10, i11);
    }

    public /* bridge */ /* synthetic */ ByteBuf setIntLE(int i10, int i11) {
        return super.setIntLE(i10, i11);
    }

    public /* bridge */ /* synthetic */ ByteBuf setLong(int i10, long j10) {
        return super.setLong(i10, j10);
    }

    public /* bridge */ /* synthetic */ ByteBuf setLongLE(int i10, long j10) {
        return super.setLongLE(i10, j10);
    }

    public /* bridge */ /* synthetic */ ByteBuf setMedium(int i10, int i11) {
        return super.setMedium(i10, i11);
    }

    public /* bridge */ /* synthetic */ ByteBuf setMediumLE(int i10, int i11) {
        return super.setMediumLE(i10, i11);
    }

    public /* bridge */ /* synthetic */ ByteBuf setShort(int i10, int i11) {
        return super.setShort(i10, i11);
    }

    public /* bridge */ /* synthetic */ ByteBuf setShortLE(int i10, int i11) {
        return super.setShortLE(i10, i11);
    }

    public /* bridge */ /* synthetic */ ByteBuf slice(int i10, int i11) {
        return super.slice(i10, i11);
    }

    public /* bridge */ /* synthetic */ ByteBuf unwrap() {
        return super.unwrap();
    }
}
