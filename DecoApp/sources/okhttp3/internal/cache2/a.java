package okhttp3.internal.cache2;

import java.io.IOException;
import java.nio.channels.FileChannel;
import okio.c;

final class a {

    /* renamed from: a  reason: collision with root package name */
    private final FileChannel f93575a;

    a(FileChannel fileChannel) {
        this.f93575a = fileChannel;
    }

    public void a(long j10, c cVar, long j11) throws IOException {
        if (j11 >= 0) {
            while (j11 > 0) {
                long transferTo = this.f93575a.transferTo(j10, j11, cVar);
                j10 += transferTo;
                j11 -= transferTo;
            }
            return;
        }
        throw new IndexOutOfBoundsException();
    }

    public void b(long j10, c cVar, long j11) throws IOException {
        if (j11 < 0 || j11 > cVar.x1()) {
            throw new IndexOutOfBoundsException();
        }
        while (j11 > 0) {
            long transferFrom = this.f93575a.transferFrom(cVar, j10, j11);
            j10 += transferFrom;
            j11 -= transferFrom;
        }
    }
}
