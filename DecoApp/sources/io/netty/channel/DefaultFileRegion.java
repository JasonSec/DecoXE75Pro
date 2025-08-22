package io.netty.channel;

import io.netty.util.AbstractReferenceCounted;
import io.netty.util.IllegalReferenceCountException;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.WritableByteChannel;

public class DefaultFileRegion extends AbstractReferenceCounted implements FileRegion {
    private static final InternalLogger logger = InternalLoggerFactory.getInstance((Class<?>) DefaultFileRegion.class);
    private final long count;

    /* renamed from: f  reason: collision with root package name */
    private final File f33207f;
    private FileChannel file;
    private final long position;
    private long transferred;

    public DefaultFileRegion(File file2, long j10, long j11) {
        this.f33207f = (File) ObjectUtil.checkNotNull(file2, "file");
        this.position = ObjectUtil.checkPositiveOrZero(j10, "position");
        this.count = ObjectUtil.checkPositiveOrZero(j11, "count");
    }

    public DefaultFileRegion(FileChannel fileChannel, long j10, long j11) {
        this.file = (FileChannel) ObjectUtil.checkNotNull(fileChannel, "fileChannel");
        this.position = ObjectUtil.checkPositiveOrZero(j10, "position");
        this.count = ObjectUtil.checkPositiveOrZero(j11, "count");
        this.f33207f = null;
    }

    static void validate(DefaultFileRegion defaultFileRegion, long j10) throws IOException {
        long size = defaultFileRegion.file.size();
        if (defaultFileRegion.position + (defaultFileRegion.count - j10) + j10 > size) {
            throw new IOException("Underlying file size " + size + " smaller then requested count " + defaultFileRegion.count);
        }
    }

    public long count() {
        return this.count;
    }

    /* access modifiers changed from: protected */
    public void deallocate() {
        FileChannel fileChannel = this.file;
        if (fileChannel != null) {
            this.file = null;
            try {
                fileChannel.close();
            } catch (IOException e10) {
                logger.warn("Failed to close a file.", (Throwable) e10);
            }
        }
    }

    public boolean isOpen() {
        return this.file != null;
    }

    public void open() throws IOException {
        if (!isOpen() && refCnt() > 0) {
            this.file = new RandomAccessFile(this.f33207f, "r").getChannel();
        }
    }

    public long position() {
        return this.position;
    }

    public FileRegion retain() {
        super.retain();
        return this;
    }

    public FileRegion retain(int i10) {
        super.retain(i10);
        return this;
    }

    public FileRegion touch() {
        return this;
    }

    public FileRegion touch(Object obj) {
        return this;
    }

    public long transferTo(WritableByteChannel writableByteChannel, long j10) throws IOException {
        long j11 = this.count - j10;
        int i10 = (j11 > 0 ? 1 : (j11 == 0 ? 0 : -1));
        if (i10 < 0 || j10 < 0) {
            throw new IllegalArgumentException("position out of range: " + j10 + " (expected: 0 - " + (this.count - 1) + ')');
        } else if (i10 == 0) {
            return 0;
        } else {
            if (refCnt() != 0) {
                open();
                long transferTo = this.file.transferTo(this.position + j10, j11, writableByteChannel);
                int i11 = (transferTo > 0 ? 1 : (transferTo == 0 ? 0 : -1));
                if (i11 > 0) {
                    this.transferred += transferTo;
                } else if (i11 == 0) {
                    validate(this, j10);
                }
                return transferTo;
            }
            throw new IllegalReferenceCountException(0);
        }
    }

    @Deprecated
    public long transfered() {
        return this.transferred;
    }

    public long transferred() {
        return this.transferred;
    }
}
