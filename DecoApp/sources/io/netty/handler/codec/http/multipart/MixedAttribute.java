package io.netty.handler.codec.http.multipart;

import io.netty.buffer.ByteBuf;
import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.http.multipart.InterfaceHttpData;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;

public class MixedAttribute extends AbstractMixedHttpData<Attribute> implements Attribute {
    public MixedAttribute(String str, long j10) {
        this(str, j10, HttpConstants.DEFAULT_CHARSET);
    }

    public MixedAttribute(String str, long j10, long j11) {
        this(str, j10, j11, HttpConstants.DEFAULT_CHARSET);
    }

    public MixedAttribute(String str, long j10, long j11, Charset charset) {
        this(str, j10, j11, charset, DiskAttribute.baseDirectory, DiskAttribute.deleteOnExitTemporaryFile);
    }

    public MixedAttribute(String str, long j10, long j11, Charset charset, String str2, boolean z10) {
        super(j11, str2, z10, new MemoryAttribute(str, j10, charset));
    }

    public MixedAttribute(String str, long j10, Charset charset) {
        this(str, j10, charset, DiskAttribute.baseDirectory, DiskAttribute.deleteOnExitTemporaryFile);
    }

    public MixedAttribute(String str, long j10, Charset charset, String str2, boolean z10) {
        this(str, 0, j10, charset, str2, z10);
    }

    public MixedAttribute(String str, String str2, long j10) {
        this(str, str2, j10, HttpConstants.DEFAULT_CHARSET, DiskAttribute.baseDirectory, DiskFileUpload.deleteOnExitTemporaryFile);
    }

    public MixedAttribute(String str, String str2, long j10, Charset charset) {
        this(str, str2, j10, charset, DiskAttribute.baseDirectory, DiskFileUpload.deleteOnExitTemporaryFile);
    }

    public MixedAttribute(String str, String str2, long j10, Charset charset, String str3, boolean z10) {
        super(j10, str3, z10, makeInitialAttributeFromValue(str, str2, j10, charset, str3, z10));
    }

    private static Attribute makeInitialAttributeFromValue(String str, String str2, long j10, Charset charset, String str3, boolean z10) {
        if (((long) str2.length()) > j10) {
            try {
                return new DiskAttribute(str, str2, charset, str3, z10);
            } catch (IOException e10) {
                try {
                    return new MemoryAttribute(str, str2, charset);
                } catch (IOException unused) {
                    throw new IllegalArgumentException(e10);
                }
            }
        } else {
            try {
                return new MemoryAttribute(str, str2, charset);
            } catch (IOException e11) {
                throw new IllegalArgumentException(e11);
            }
        }
    }

    public /* bridge */ /* synthetic */ void addContent(ByteBuf byteBuf, boolean z10) throws IOException {
        super.addContent(byteBuf, z10);
    }

    public /* bridge */ /* synthetic */ void checkSize(long j10) throws IOException {
        super.checkSize(j10);
    }

    public /* bridge */ /* synthetic */ int compareTo(InterfaceHttpData interfaceHttpData) {
        return super.compareTo(interfaceHttpData);
    }

    public /* bridge */ /* synthetic */ ByteBuf content() {
        return super.content();
    }

    public Attribute copy() {
        return (Attribute) super.copy();
    }

    public /* bridge */ /* synthetic */ long definedLength() {
        return super.definedLength();
    }

    public /* bridge */ /* synthetic */ void delete() {
        super.delete();
    }

    public Attribute duplicate() {
        return (Attribute) super.duplicate();
    }

    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    public /* bridge */ /* synthetic */ byte[] get() throws IOException {
        return super.get();
    }

    public /* bridge */ /* synthetic */ ByteBuf getByteBuf() throws IOException {
        return super.getByteBuf();
    }

    public /* bridge */ /* synthetic */ Charset getCharset() {
        return super.getCharset();
    }

    public /* bridge */ /* synthetic */ ByteBuf getChunk(int i10) throws IOException {
        return super.getChunk(i10);
    }

    public /* bridge */ /* synthetic */ File getFile() throws IOException {
        return super.getFile();
    }

    public /* bridge */ /* synthetic */ InterfaceHttpData.HttpDataType getHttpDataType() {
        return super.getHttpDataType();
    }

    public /* bridge */ /* synthetic */ long getMaxSize() {
        return super.getMaxSize();
    }

    public /* bridge */ /* synthetic */ String getName() {
        return super.getName();
    }

    public /* bridge */ /* synthetic */ String getString() throws IOException {
        return super.getString();
    }

    public /* bridge */ /* synthetic */ String getString(Charset charset) throws IOException {
        return super.getString(charset);
    }

    public String getValue() throws IOException {
        return ((Attribute) this.wrapped).getValue();
    }

    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    public /* bridge */ /* synthetic */ boolean isCompleted() {
        return super.isCompleted();
    }

    public /* bridge */ /* synthetic */ boolean isInMemory() {
        return super.isInMemory();
    }

    public /* bridge */ /* synthetic */ long length() {
        return super.length();
    }

    /* access modifiers changed from: package-private */
    public Attribute makeDiskData() {
        DiskAttribute diskAttribute = new DiskAttribute(getName(), definedLength(), this.baseDir, this.deleteOnExit);
        diskAttribute.setMaxSize(getMaxSize());
        return diskAttribute;
    }

    public /* bridge */ /* synthetic */ boolean renameTo(File file) throws IOException {
        return super.renameTo(file);
    }

    public Attribute replace(ByteBuf byteBuf) {
        return (Attribute) super.replace(byteBuf);
    }

    public Attribute retain() {
        return (Attribute) super.retain();
    }

    public Attribute retain(int i10) {
        return (Attribute) super.retain(i10);
    }

    public Attribute retainedDuplicate() {
        return (Attribute) super.retainedDuplicate();
    }

    public /* bridge */ /* synthetic */ void setCharset(Charset charset) {
        super.setCharset(charset);
    }

    public /* bridge */ /* synthetic */ void setContent(ByteBuf byteBuf) throws IOException {
        super.setContent(byteBuf);
    }

    public /* bridge */ /* synthetic */ void setContent(File file) throws IOException {
        super.setContent(file);
    }

    public /* bridge */ /* synthetic */ void setContent(InputStream inputStream) throws IOException {
        super.setContent(inputStream);
    }

    public /* bridge */ /* synthetic */ void setMaxSize(long j10) {
        super.setMaxSize(j10);
    }

    public void setValue(String str) throws IOException {
        ((Attribute) this.wrapped).setValue(str);
    }

    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    public Attribute touch() {
        return (Attribute) super.touch();
    }

    public Attribute touch(Object obj) {
        return (Attribute) super.touch(obj);
    }
}
