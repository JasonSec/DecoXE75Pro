package io.netty.handler.codec.http.multipart;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelException;
import io.netty.handler.codec.http.HttpConstants;
import io.netty.util.AbstractReferenceCounted;
import io.netty.util.internal.ObjectUtil;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.regex.Pattern;

public abstract class AbstractHttpData extends AbstractReferenceCounted implements HttpData {
    private static final Pattern REPLACE_PATTERN = Pattern.compile("[\\r\\t]");
    private static final Pattern STRIP_PATTERN = Pattern.compile("(?:^\\s+|\\s+$|\\n)");
    private Charset charset = HttpConstants.DEFAULT_CHARSET;
    private boolean completed;
    protected long definedSize;
    private long maxSize = -1;
    private final String name;
    protected long size;

    protected AbstractHttpData(String str, Charset charset2, long j10) {
        ObjectUtil.checkNotNull(str, "name");
        this.name = ObjectUtil.checkNonEmpty(STRIP_PATTERN.matcher(REPLACE_PATTERN.matcher(str).replaceAll(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR)).replaceAll(""), "name");
        if (charset2 != null) {
            setCharset(charset2);
        }
        this.definedSize = j10;
    }

    public void checkSize(long j10) throws IOException {
        long j11 = this.maxSize;
        if (j11 >= 0 && j10 > j11) {
            throw new IOException("Size exceed allowed maximum capacity");
        }
    }

    public ByteBuf content() {
        try {
            return getByteBuf();
        } catch (IOException e10) {
            throw new ChannelException((Throwable) e10);
        }
    }

    /* access modifiers changed from: protected */
    public void deallocate() {
        delete();
    }

    public long definedLength() {
        return this.definedSize;
    }

    public Charset getCharset() {
        return this.charset;
    }

    public long getMaxSize() {
        return this.maxSize;
    }

    public String getName() {
        return this.name;
    }

    public boolean isCompleted() {
        return this.completed;
    }

    public long length() {
        return this.size;
    }

    public HttpData retain() {
        super.retain();
        return this;
    }

    public HttpData retain(int i10) {
        super.retain(i10);
        return this;
    }

    public void setCharset(Charset charset2) {
        this.charset = (Charset) ObjectUtil.checkNotNull(charset2, "charset");
    }

    /* access modifiers changed from: protected */
    public void setCompleted() {
        setCompleted(true);
    }

    /* access modifiers changed from: protected */
    public void setCompleted(boolean z10) {
        this.completed = z10;
    }

    public void setMaxSize(long j10) {
        this.maxSize = j10;
    }

    public abstract HttpData touch();

    public abstract HttpData touch(Object obj);
}
