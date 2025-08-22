package sa;

import com.tplink.apps.network.kasa.util.io.StringBuilderWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.io.Writer;
import java.nio.charset.Charset;
import org.xbill.DNS.TTL;

public class a {

    /* renamed from: a  reason: collision with root package name */
    public static final int f51910a = -1;

    /* renamed from: b  reason: collision with root package name */
    private static final int f51911b = 4096;

    public static int a(Reader reader, Writer writer) throws IOException {
        long c10 = c(reader, writer);
        if (c10 > TTL.MAX_VALUE) {
            return -1;
        }
        return (int) c10;
    }

    public static void b(InputStream inputStream, Writer writer, Charset charset) throws IOException {
        a(new InputStreamReader(inputStream, e(charset)), writer);
    }

    public static long c(Reader reader, Writer writer) throws IOException {
        return d(reader, writer, new char[4096]);
    }

    public static long d(Reader reader, Writer writer, char[] cArr) throws IOException {
        long j10 = 0;
        while (true) {
            int read = reader.read(cArr);
            if (-1 == read) {
                return j10;
            }
            writer.write(cArr, 0, read);
            j10 += (long) read;
        }
    }

    public static Charset e(Charset charset) {
        return charset == null ? Charset.defaultCharset() : charset;
    }

    public static String f(InputStream inputStream) throws IOException {
        return g(inputStream, Charset.defaultCharset());
    }

    public static String g(InputStream inputStream, Charset charset) throws IOException {
        StringBuilderWriter stringBuilderWriter = new StringBuilderWriter();
        try {
            b(inputStream, stringBuilderWriter, charset);
            String stringBuilderWriter2 = stringBuilderWriter.toString();
            stringBuilderWriter.close();
            return stringBuilderWriter2;
        } catch (Throwable th2) {
            th.addSuppressed(th2);
        }
        throw th;
    }
}
