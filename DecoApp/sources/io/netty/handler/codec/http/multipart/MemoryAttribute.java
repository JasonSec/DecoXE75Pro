package io.netty.handler.codec.http.multipart;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelException;
import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.http.multipart.InterfaceHttpData;
import io.netty.util.internal.ObjectUtil;
import java.io.IOException;
import java.nio.charset.Charset;

public class MemoryAttribute extends AbstractMemoryHttpData implements Attribute {
    public MemoryAttribute(String str) {
        this(str, HttpConstants.DEFAULT_CHARSET);
    }

    public MemoryAttribute(String str, long j10) {
        this(str, j10, HttpConstants.DEFAULT_CHARSET);
    }

    public MemoryAttribute(String str, long j10, Charset charset) {
        super(str, charset, j10);
    }

    public MemoryAttribute(String str, String str2) throws IOException {
        this(str, str2, HttpConstants.DEFAULT_CHARSET);
    }

    public MemoryAttribute(String str, String str2, Charset charset) throws IOException {
        super(str, charset, 0);
        setValue(str2);
    }

    public MemoryAttribute(String str, Charset charset) {
        super(str, charset, 0);
    }

    public void addContent(ByteBuf byteBuf, boolean z10) throws IOException {
        try {
            long readableBytes = (long) byteBuf.readableBytes();
            checkSize(this.size + readableBytes);
            long j10 = this.definedSize;
            if (j10 > 0) {
                long j11 = this.size;
                if (j10 < j11 + readableBytes) {
                    this.definedSize = j11 + readableBytes;
                }
            }
            super.addContent(byteBuf, z10);
        } catch (IOException e10) {
            byteBuf.release();
            throw e10;
        }
    }

    public int compareTo(Attribute attribute) {
        return getName().compareToIgnoreCase(attribute.getName());
    }

    public int compareTo(InterfaceHttpData interfaceHttpData) {
        if (interfaceHttpData instanceof Attribute) {
            return compareTo((Attribute) interfaceHttpData);
        }
        throw new ClassCastException("Cannot compare " + getHttpDataType() + " with " + interfaceHttpData.getHttpDataType());
    }

    public Attribute copy() {
        ByteBuf content = content();
        return replace(content != null ? content.copy() : null);
    }

    public Attribute duplicate() {
        ByteBuf content = content();
        return replace(content != null ? content.duplicate() : null);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Attribute)) {
            return false;
        }
        return getName().equalsIgnoreCase(((Attribute) obj).getName());
    }

    public InterfaceHttpData.HttpDataType getHttpDataType() {
        return InterfaceHttpData.HttpDataType.Attribute;
    }

    public String getValue() {
        return getByteBuf().toString(getCharset());
    }

    public int hashCode() {
        return getName().hashCode();
    }

    public Attribute replace(ByteBuf byteBuf) {
        MemoryAttribute memoryAttribute = new MemoryAttribute(getName());
        memoryAttribute.setCharset(getCharset());
        if (byteBuf != null) {
            try {
                memoryAttribute.setContent(byteBuf);
            } catch (IOException e10) {
                throw new ChannelException((Throwable) e10);
            }
        }
        memoryAttribute.setCompleted(isCompleted());
        return memoryAttribute;
    }

    public Attribute retain() {
        super.retain();
        return this;
    }

    public Attribute retain(int i10) {
        super.retain(i10);
        return this;
    }

    public Attribute retainedDuplicate() {
        ByteBuf content = content();
        if (content == null) {
            return replace((ByteBuf) null);
        }
        ByteBuf retainedDuplicate = content.retainedDuplicate();
        try {
            return replace(retainedDuplicate);
        } catch (Throwable th2) {
            retainedDuplicate.release();
            throw th2;
        }
    }

    public void setValue(String str) throws IOException {
        ObjectUtil.checkNotNull(str, "value");
        byte[] bytes = str.getBytes(getCharset());
        checkSize((long) bytes.length);
        ByteBuf wrappedBuffer = Unpooled.wrappedBuffer(bytes);
        if (this.definedSize > 0) {
            this.definedSize = (long) wrappedBuffer.readableBytes();
        }
        setContent(wrappedBuffer);
    }

    public String toString() {
        return getName() + '=' + getValue();
    }

    public Attribute touch() {
        super.touch();
        return this;
    }

    public Attribute touch(Object obj) {
        super.touch(obj);
        return this;
    }
}
