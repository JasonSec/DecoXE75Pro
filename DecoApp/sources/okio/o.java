package okio;

import io.netty.handler.codec.rtsp.RtspHeaders;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.util.logging.Logger;
import javax.annotation.Nullable;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;

public final class o {

    /* renamed from: a  reason: collision with root package name */
    static final Logger f94319a = Logger.getLogger(o.class.getName());

    class a implements x {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ z f94320a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ OutputStream f94321b;

        a(z zVar, OutputStream outputStream) {
            this.f94320a = zVar;
            this.f94321b = outputStream;
        }

        public void R0(c cVar, long j10) throws IOException {
            b0.b(cVar.f94277b, 0, j10);
            while (j10 > 0) {
                this.f94320a.h();
                v vVar = cVar.f94276a;
                int min = (int) Math.min(j10, (long) (vVar.f94360c - vVar.f94359b));
                this.f94321b.write(vVar.f94358a, vVar.f94359b, min);
                int i10 = vVar.f94359b + min;
                vVar.f94359b = i10;
                long j11 = (long) min;
                j10 -= j11;
                cVar.f94277b -= j11;
                if (i10 == vVar.f94360c) {
                    cVar.f94276a = vVar.b();
                    w.a(vVar);
                }
            }
        }

        public void close() throws IOException {
            this.f94321b.close();
        }

        public void flush() throws IOException {
            this.f94321b.flush();
        }

        public z timeout() {
            return this.f94320a;
        }

        public String toString() {
            return "sink(" + this.f94321b + ")";
        }
    }

    class b implements y {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ z f94322a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ InputStream f94323b;

        b(z zVar, InputStream inputStream) {
            this.f94322a = zVar;
            this.f94323b = inputStream;
        }

        public long J3(c cVar, long j10) throws IOException {
            int i10 = (j10 > 0 ? 1 : (j10 == 0 ? 0 : -1));
            if (i10 < 0) {
                throw new IllegalArgumentException("byteCount < 0: " + j10);
            } else if (i10 == 0) {
                return 0;
            } else {
                try {
                    this.f94322a.h();
                    v o22 = cVar.o2(1);
                    int read = this.f94323b.read(o22.f94358a, o22.f94360c, (int) Math.min(j10, (long) (8192 - o22.f94360c)));
                    if (read == -1) {
                        return -1;
                    }
                    o22.f94360c += read;
                    long j11 = (long) read;
                    cVar.f94277b += j11;
                    return j11;
                } catch (AssertionError e10) {
                    if (o.e(e10)) {
                        throw new IOException(e10);
                    }
                    throw e10;
                }
            }
        }

        public void close() throws IOException {
            this.f94323b.close();
        }

        public z timeout() {
            return this.f94322a;
        }

        public String toString() {
            return "source(" + this.f94323b + ")";
        }
    }

    class c implements x {
        c() {
        }

        public void R0(c cVar, long j10) throws IOException {
            cVar.skip(j10);
        }

        public void close() throws IOException {
        }

        public void flush() throws IOException {
        }

        public z timeout() {
            return z.f94368d;
        }
    }

    class d extends a {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ Socket f94324l;

        d(Socket socket) {
            this.f94324l = socket;
        }

        /* access modifiers changed from: protected */
        public IOException r(@Nullable IOException iOException) {
            SocketTimeoutException socketTimeoutException = new SocketTimeoutException(RtspHeaders.Values.TIMEOUT);
            if (iOException != null) {
                socketTimeoutException.initCause(iOException);
            }
            return socketTimeoutException;
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v0, resolved type: java.lang.Exception} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v2, resolved type: java.lang.AssertionError} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v4, resolved type: java.lang.Exception} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v5, resolved type: java.lang.Exception} */
        /* access modifiers changed from: protected */
        /* JADX WARNING: Multi-variable type inference failed */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void w() {
            /*
                r5 = this;
                java.lang.String r0 = "Failed to close timed out socket "
                java.net.Socket r1 = r5.f94324l     // Catch:{ Exception -> 0x001a, AssertionError -> 0x0008 }
                r1.close()     // Catch:{ Exception -> 0x001a, AssertionError -> 0x0008 }
                goto L_0x0033
            L_0x0008:
                r1 = move-exception
                boolean r2 = okio.o.e(r1)
                if (r2 == 0) goto L_0x0019
                java.util.logging.Logger r2 = okio.o.f94319a
                java.util.logging.Level r3 = java.util.logging.Level.WARNING
                java.lang.StringBuilder r4 = new java.lang.StringBuilder
                r4.<init>()
                goto L_0x0024
            L_0x0019:
                throw r1
            L_0x001a:
                r1 = move-exception
                java.util.logging.Logger r2 = okio.o.f94319a
                java.util.logging.Level r3 = java.util.logging.Level.WARNING
                java.lang.StringBuilder r4 = new java.lang.StringBuilder
                r4.<init>()
            L_0x0024:
                r4.append(r0)
                java.net.Socket r0 = r5.f94324l
                r4.append(r0)
                java.lang.String r0 = r4.toString()
                r2.log(r3, r0, r1)
            L_0x0033:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: okio.o.d.w():void");
        }
    }

    private o() {
    }

    public static x a(File file) throws FileNotFoundException {
        if (file != null) {
            return g(new FileOutputStream(file, true));
        }
        throw new IllegalArgumentException("file == null");
    }

    public static x b() {
        return new c();
    }

    public static d c(x xVar) {
        return new t(xVar);
    }

    public static e d(y yVar) {
        return new u(yVar);
    }

    static boolean e(AssertionError assertionError) {
        return (assertionError.getCause() == null || assertionError.getMessage() == null || !assertionError.getMessage().contains("getsockname failed")) ? false : true;
    }

    public static x f(File file) throws FileNotFoundException {
        if (file != null) {
            return g(new FileOutputStream(file));
        }
        throw new IllegalArgumentException("file == null");
    }

    public static x g(OutputStream outputStream) {
        return h(outputStream, new z());
    }

    private static x h(OutputStream outputStream, z zVar) {
        if (outputStream == null) {
            throw new IllegalArgumentException("out == null");
        } else if (zVar != null) {
            return new a(zVar, outputStream);
        } else {
            throw new IllegalArgumentException("timeout == null");
        }
    }

    public static x i(Socket socket) throws IOException {
        if (socket == null) {
            throw new IllegalArgumentException("socket == null");
        } else if (socket.getOutputStream() != null) {
            a p10 = p(socket);
            return p10.u(h(socket.getOutputStream(), p10));
        } else {
            throw new IOException("socket's output stream == null");
        }
    }

    @IgnoreJRERequirement
    public static x j(Path path, OpenOption... openOptionArr) throws IOException {
        if (path != null) {
            return g(Files.newOutputStream(path, openOptionArr));
        }
        throw new IllegalArgumentException("path == null");
    }

    public static y k(File file) throws FileNotFoundException {
        if (file != null) {
            return l(new FileInputStream(file));
        }
        throw new IllegalArgumentException("file == null");
    }

    public static y l(InputStream inputStream) {
        return m(inputStream, new z());
    }

    private static y m(InputStream inputStream, z zVar) {
        if (inputStream == null) {
            throw new IllegalArgumentException("in == null");
        } else if (zVar != null) {
            return new b(zVar, inputStream);
        } else {
            throw new IllegalArgumentException("timeout == null");
        }
    }

    public static y n(Socket socket) throws IOException {
        if (socket == null) {
            throw new IllegalArgumentException("socket == null");
        } else if (socket.getInputStream() != null) {
            a p10 = p(socket);
            return p10.v(m(socket.getInputStream(), p10));
        } else {
            throw new IOException("socket's input stream == null");
        }
    }

    @IgnoreJRERequirement
    public static y o(Path path, OpenOption... openOptionArr) throws IOException {
        if (path != null) {
            return l(Files.newInputStream(path, openOptionArr));
        }
        throw new IllegalArgumentException("path == null");
    }

    private static a p(Socket socket) {
        return new d(socket);
    }
}
