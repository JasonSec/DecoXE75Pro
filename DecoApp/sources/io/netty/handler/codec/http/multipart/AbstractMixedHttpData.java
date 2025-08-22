package io.netty.handler.codec.http.multipart;

import io.netty.buffer.ByteBuf;
import io.netty.handler.codec.http.multipart.HttpData;
import io.netty.handler.codec.http.multipart.InterfaceHttpData;
import io.netty.util.AbstractReferenceCounted;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;

abstract class AbstractMixedHttpData<D extends HttpData> extends AbstractReferenceCounted implements HttpData {
    final String baseDir;
    final boolean deleteOnExit;
    private final long limitSize;
    D wrapped;

    AbstractMixedHttpData(long j10, String str, boolean z10, D d10) {
        this.limitSize = j10;
        this.wrapped = d10;
        this.baseDir = str;
        this.deleteOnExit = z10;
    }

    public void addContent(ByteBuf byteBuf, boolean z10) throws IOException {
        D d10 = this.wrapped;
        if (d10 instanceof AbstractMemoryHttpData) {
            try {
                checkSize(d10.length() + ((long) byteBuf.readableBytes()));
                if (this.wrapped.length() + ((long) byteBuf.readableBytes()) > this.limitSize) {
                    D makeDiskData = makeDiskData();
                    ByteBuf byteBuf2 = ((AbstractMemoryHttpData) this.wrapped).getByteBuf();
                    if (byteBuf2 != null && byteBuf2.isReadable()) {
                        makeDiskData.addContent(byteBuf2.retain(), false);
                    }
                    this.wrapped.release();
                    this.wrapped = makeDiskData;
                }
            } catch (IOException e10) {
                byteBuf.release();
                throw e10;
            }
        }
        this.wrapped.addContent(byteBuf, z10);
    }

    public void checkSize(long j10) throws IOException {
        this.wrapped.checkSize(j10);
    }

    public int compareTo(InterfaceHttpData interfaceHttpData) {
        return this.wrapped.compareTo(interfaceHttpData);
    }

    public ByteBuf content() {
        return this.wrapped.content();
    }

    public D copy() {
        return this.wrapped.copy();
    }

    /* access modifiers changed from: protected */
    public void deallocate() {
        delete();
    }

    public long definedLength() {
        return this.wrapped.definedLength();
    }

    public void delete() {
        this.wrapped.delete();
    }

    public D duplicate() {
        return this.wrapped.duplicate();
    }

    public boolean equals(Object obj) {
        return this.wrapped.equals(obj);
    }

    public byte[] get() throws IOException {
        return this.wrapped.get();
    }

    public ByteBuf getByteBuf() throws IOException {
        return this.wrapped.getByteBuf();
    }

    public Charset getCharset() {
        return this.wrapped.getCharset();
    }

    public ByteBuf getChunk(int i10) throws IOException {
        return this.wrapped.getChunk(i10);
    }

    public File getFile() throws IOException {
        return this.wrapped.getFile();
    }

    public InterfaceHttpData.HttpDataType getHttpDataType() {
        return this.wrapped.getHttpDataType();
    }

    public long getMaxSize() {
        return this.wrapped.getMaxSize();
    }

    public String getName() {
        return this.wrapped.getName();
    }

    public String getString() throws IOException {
        return this.wrapped.getString();
    }

    public String getString(Charset charset) throws IOException {
        return this.wrapped.getString(charset);
    }

    public int hashCode() {
        return this.wrapped.hashCode();
    }

    public boolean isCompleted() {
        return this.wrapped.isCompleted();
    }

    public boolean isInMemory() {
        return this.wrapped.isInMemory();
    }

    public long length() {
        return this.wrapped.length();
    }

    /* access modifiers changed from: package-private */
    public abstract D makeDiskData();

    public boolean renameTo(File file) throws IOException {
        return this.wrapped.renameTo(file);
    }

    public D replace(ByteBuf byteBuf) {
        return this.wrapped.replace(byteBuf);
    }

    public D retain() {
        return (HttpData) super.retain();
    }

    public D retain(int i10) {
        return (HttpData) super.retain(i10);
    }

    public D retainedDuplicate() {
        return this.wrapped.retainedDuplicate();
    }

    public void setCharset(Charset charset) {
        this.wrapped.setCharset(charset);
    }

    public void setContent(ByteBuf byteBuf) throws IOException {
        try {
            checkSize((long) byteBuf.readableBytes());
            if (((long) byteBuf.readableBytes()) > this.limitSize) {
                D d10 = this.wrapped;
                if (d10 instanceof AbstractMemoryHttpData) {
                    d10.release();
                    this.wrapped = makeDiskData();
                }
            }
            this.wrapped.setContent(byteBuf);
        } catch (IOException e10) {
            byteBuf.release();
            throw e10;
        }
    }

    public void setContent(File file) throws IOException {
        checkSize(file.length());
        if (file.length() > this.limitSize) {
            D d10 = this.wrapped;
            if (d10 instanceof AbstractMemoryHttpData) {
                d10.release();
                this.wrapped = makeDiskData();
            }
        }
        this.wrapped.setContent(file);
    }

    public void setContent(InputStream inputStream) throws IOException {
        D d10 = this.wrapped;
        if (d10 instanceof AbstractMemoryHttpData) {
            d10.release();
            this.wrapped = makeDiskData();
        }
        this.wrapped.setContent(inputStream);
    }

    public void setMaxSize(long j10) {
        this.wrapped.setMaxSize(j10);
    }

    public String toString() {
        return "Mixed: " + this.wrapped;
    }

    public D touch() {
        this.wrapped.touch();
        return this;
    }

    public D touch(Object obj) {
        this.wrapped.touch(obj);
        return this;
    }
}
