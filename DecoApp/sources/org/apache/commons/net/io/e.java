package org.apache.commons.net.io;

import java.io.IOException;
import java.io.Writer;

public final class e extends Writer {

    /* renamed from: c  reason: collision with root package name */
    private static final int f95043c = 0;

    /* renamed from: d  reason: collision with root package name */
    private static final int f95044d = 1;

    /* renamed from: e  reason: collision with root package name */
    private static final int f95045e = 2;

    /* renamed from: a  reason: collision with root package name */
    private int f95046a = 0;

    /* renamed from: b  reason: collision with root package name */
    private Writer f95047b;

    public e(Writer writer) {
        super(writer);
        this.f95047b = writer;
    }

    public void close() throws IOException {
        synchronized (this.lock) {
            Writer writer = this.f95047b;
            if (writer != null) {
                int i10 = this.f95046a;
                if (i10 == 1) {
                    writer.write(10);
                } else if (i10 != 2) {
                    writer.write("\r\n");
                }
                this.f95047b.write(".\r\n");
                this.f95047b.flush();
                this.f95047b = null;
            }
        }
    }

    public void flush() throws IOException {
        synchronized (this.lock) {
            this.f95047b.flush();
        }
    }

    public void write(int i10) throws IOException {
        synchronized (this.lock) {
            if (i10 == 10) {
                if (this.f95046a != 1) {
                    this.f95047b.write(13);
                }
                this.f95047b.write(10);
                this.f95046a = 2;
            } else if (i10 != 13) {
                if (i10 == 46) {
                    try {
                        if (this.f95046a == 2) {
                            this.f95047b.write(46);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                this.f95046a = 0;
                this.f95047b.write(i10);
            } else {
                this.f95046a = 1;
                this.f95047b.write(13);
            }
        }
    }

    public void write(String str) throws IOException {
        write(str.toCharArray());
    }

    public void write(String str, int i10, int i11) throws IOException {
        write(str.toCharArray(), i10, i11);
    }

    public void write(char[] cArr) throws IOException {
        write(cArr, 0, cArr.length);
    }

    public void write(char[] cArr, int i10, int i11) throws IOException {
        synchronized (this.lock) {
            while (true) {
                int i12 = i11 - 1;
                if (i11 > 0) {
                    int i13 = i10 + 1;
                    write((int) cArr[i10]);
                    i10 = i13;
                    i11 = i12;
                }
            }
        }
    }
}
