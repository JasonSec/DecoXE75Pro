package io.netty.channel.unix;

import com.tplink.tpm5.component.more.managers.repository.bo.ManagerPermissionType;
import io.netty.util.internal.ObjectUtil;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

public class FileDescriptor {
    private static final int STATE_ALL_MASK = 7;
    private static final int STATE_CLOSED_MASK = 1;
    private static final int STATE_INPUT_SHUTDOWN_MASK = 2;
    private static final int STATE_OUTPUT_SHUTDOWN_MASK = 4;
    private static final AtomicIntegerFieldUpdater<FileDescriptor> stateUpdater = AtomicIntegerFieldUpdater.newUpdater(FileDescriptor.class, "state");

    /* renamed from: fd  reason: collision with root package name */
    final int f33217fd;
    volatile int state;

    public FileDescriptor(int i10) {
        ObjectUtil.checkPositiveOrZero(i10, "fd");
        this.f33217fd = i10;
    }

    private static native int close(int i10);

    public static FileDescriptor from(File file) throws IOException {
        return from(((File) ObjectUtil.checkNotNull(file, "file")).getPath());
    }

    public static FileDescriptor from(String str) throws IOException {
        int open = open((String) ObjectUtil.checkNotNull(str, "path"));
        if (open >= 0) {
            return new FileDescriptor(open);
        }
        throw Errors.newIOException("open", open);
    }

    static int inputShutdown(int i10) {
        return i10 | 2;
    }

    static boolean isClosed(int i10) {
        return (i10 & 1) != 0;
    }

    static boolean isInputShutdown(int i10) {
        return (i10 & 2) != 0;
    }

    static boolean isOutputShutdown(int i10) {
        return (i10 & 4) != 0;
    }

    private static native long newPipe();

    private static native int open(String str);

    static int outputShutdown(int i10) {
        return i10 | 4;
    }

    public static FileDescriptor[] pipe() throws IOException {
        long newPipe = newPipe();
        if (newPipe >= 0) {
            return new FileDescriptor[]{new FileDescriptor((int) (newPipe >>> 32)), new FileDescriptor((int) newPipe)};
        }
        throw Errors.newIOException("newPipe", (int) newPipe);
    }

    private static native int read(int i10, ByteBuffer byteBuffer, int i11, int i12);

    private static native int readAddress(int i10, long j10, int i11, int i12);

    private static native int write(int i10, ByteBuffer byteBuffer, int i11, int i12);

    private static native int writeAddress(int i10, long j10, int i11, int i12);

    private static native long writev(int i10, ByteBuffer[] byteBufferArr, int i11, int i12, long j10);

    private static native long writevAddresses(int i10, long j10, int i11);

    /* access modifiers changed from: package-private */
    public final boolean casState(int i10, int i11) {
        return stateUpdater.compareAndSet(this, i10, i11);
    }

    public void close() throws IOException {
        int close;
        if (markClosed() && (close = close(this.f33217fd)) < 0) {
            throw Errors.newIOException("close", close);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FileDescriptor)) {
            return false;
        }
        return this.f33217fd == ((FileDescriptor) obj).f33217fd;
    }

    public int hashCode() {
        return this.f33217fd;
    }

    public final int intValue() {
        return this.f33217fd;
    }

    public boolean isOpen() {
        return !isClosed(this.state);
    }

    /* access modifiers changed from: protected */
    public boolean markClosed() {
        int i10;
        do {
            i10 = this.state;
            if (isClosed(i10)) {
                return false;
            }
        } while (!casState(i10, i10 | 7));
        return true;
    }

    public final int read(ByteBuffer byteBuffer, int i10, int i11) throws IOException {
        int read = read(this.f33217fd, byteBuffer, i10, i11);
        if (read > 0) {
            return read;
        }
        if (read == 0) {
            return -1;
        }
        return Errors.ioResult("read", read);
    }

    public final int readAddress(long j10, int i10, int i11) throws IOException {
        int readAddress = readAddress(this.f33217fd, j10, i10, i11);
        if (readAddress > 0) {
            return readAddress;
        }
        if (readAddress == 0) {
            return -1;
        }
        return Errors.ioResult("readAddress", readAddress);
    }

    public String toString() {
        return "FileDescriptor{fd=" + this.f33217fd + '}';
    }

    public final int write(ByteBuffer byteBuffer, int i10, int i11) throws IOException {
        int write = write(this.f33217fd, byteBuffer, i10, i11);
        return write >= 0 ? write : Errors.ioResult(ManagerPermissionType.EDIT, write);
    }

    public final int writeAddress(long j10, int i10, int i11) throws IOException {
        int writeAddress = writeAddress(this.f33217fd, j10, i10, i11);
        return writeAddress >= 0 ? writeAddress : Errors.ioResult("writeAddress", writeAddress);
    }

    public final long writev(ByteBuffer[] byteBufferArr, int i10, int i11, long j10) throws IOException {
        long writev = writev(this.f33217fd, byteBufferArr, i10, Math.min(Limits.IOV_MAX, i11), j10);
        return writev >= 0 ? writev : (long) Errors.ioResult("writev", (int) writev);
    }

    public final long writevAddresses(long j10, int i10) throws IOException {
        long writevAddresses = writevAddresses(this.f33217fd, j10, i10);
        return writevAddresses >= 0 ? writevAddresses : (long) Errors.ioResult("writevAddresses", (int) writevAddresses);
    }
}
