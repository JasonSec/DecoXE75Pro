package io.netty.handler.codec.http.multipart;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelException;
import io.netty.handler.codec.http.HttpHeaderNames;
import io.netty.handler.codec.http.HttpHeaderValues;
import io.netty.handler.codec.http.multipart.InterfaceHttpData;
import io.netty.util.internal.ObjectUtil;
import java.io.IOException;
import java.nio.charset.Charset;
import kl.a;
import org.bouncycastle.cms.d;

public class MemoryFileUpload extends AbstractMemoryHttpData implements FileUpload {
    private String contentTransferEncoding;
    private String contentType;
    private String filename;

    public MemoryFileUpload(String str, String str2, String str3, String str4, Charset charset, long j10) {
        super(str, charset, j10);
        setFilename(str2);
        setContentType(str3);
        setContentTransferEncoding(str4);
    }

    public int compareTo(FileUpload fileUpload) {
        return FileUploadUtil.compareTo(this, fileUpload);
    }

    public int compareTo(InterfaceHttpData interfaceHttpData) {
        if (interfaceHttpData instanceof FileUpload) {
            return compareTo((FileUpload) interfaceHttpData);
        }
        throw new ClassCastException("Cannot compare " + getHttpDataType() + " with " + interfaceHttpData.getHttpDataType());
    }

    public FileUpload copy() {
        ByteBuf content = content();
        if (content != null) {
            content = content.copy();
        }
        return replace(content);
    }

    public FileUpload duplicate() {
        ByteBuf content = content();
        if (content != null) {
            content = content.duplicate();
        }
        return replace(content);
    }

    public boolean equals(Object obj) {
        return (obj instanceof FileUpload) && FileUploadUtil.equals(this, (FileUpload) obj);
    }

    public String getContentTransferEncoding() {
        return this.contentTransferEncoding;
    }

    public String getContentType() {
        return this.contentType;
    }

    public String getFilename() {
        return this.filename;
    }

    public InterfaceHttpData.HttpDataType getHttpDataType() {
        return InterfaceHttpData.HttpDataType.FileUpload;
    }

    public int hashCode() {
        return FileUploadUtil.hashCode(this);
    }

    public FileUpload replace(ByteBuf byteBuf) {
        MemoryFileUpload memoryFileUpload = new MemoryFileUpload(getName(), getFilename(), getContentType(), getContentTransferEncoding(), getCharset(), this.size);
        if (byteBuf != null) {
            try {
                memoryFileUpload.setContent(byteBuf);
            } catch (IOException e10) {
                throw new ChannelException((Throwable) e10);
            }
        }
        memoryFileUpload.setCompleted(isCompleted());
        return memoryFileUpload;
    }

    public FileUpload retain() {
        super.retain();
        return this;
    }

    public FileUpload retain(int i10) {
        super.retain(i10);
        return this;
    }

    public FileUpload retainedDuplicate() {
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

    public void setContentTransferEncoding(String str) {
        this.contentTransferEncoding = str;
    }

    public void setContentType(String str) {
        this.contentType = (String) ObjectUtil.checkNotNull(str, d.f21842a);
    }

    public void setFilename(String str) {
        this.filename = (String) ObjectUtil.checkNotNull(str, "filename");
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(HttpHeaderNames.CONTENT_DISPOSITION);
        sb2.append(a.f87086c);
        sb2.append(HttpHeaderValues.FORM_DATA);
        sb2.append("; ");
        sb2.append(HttpHeaderValues.NAME);
        sb2.append("=\"");
        sb2.append(getName());
        sb2.append("\"; ");
        sb2.append(HttpHeaderValues.FILENAME);
        sb2.append("=\"");
        sb2.append(this.filename);
        sb2.append("\"\r\n");
        sb2.append(HttpHeaderNames.CONTENT_TYPE);
        sb2.append(a.f87086c);
        sb2.append(this.contentType);
        String str = "\r\n";
        if (getCharset() != null) {
            str = "; " + HttpHeaderValues.CHARSET + '=' + getCharset().name() + str;
        }
        sb2.append(str);
        sb2.append(HttpHeaderNames.CONTENT_LENGTH);
        sb2.append(a.f87086c);
        sb2.append(length());
        sb2.append("\r\nCompleted: ");
        sb2.append(isCompleted());
        sb2.append("\r\nIsInMemory: ");
        sb2.append(isInMemory());
        return sb2.toString();
    }

    public FileUpload touch() {
        super.touch();
        return this;
    }

    public FileUpload touch(Object obj) {
        super.touch(obj);
        return this;
    }
}
