package okhttp3.internal.io;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import okio.o;
import okio.x;
import okio.y;

public interface a {

    /* renamed from: a  reason: collision with root package name */
    public static final a f93930a = new C0597a();

    /* renamed from: okhttp3.internal.io.a$a  reason: collision with other inner class name */
    class C0597a implements a {
        C0597a() {
        }

        public void a(File file) throws IOException {
            File[] listFiles = file.listFiles();
            if (listFiles != null) {
                int length = listFiles.length;
                int i10 = 0;
                while (i10 < length) {
                    File file2 = listFiles[i10];
                    if (file2.isDirectory()) {
                        a(file2);
                    }
                    if (file2.delete()) {
                        i10++;
                    } else {
                        throw new IOException("failed to delete " + file2);
                    }
                }
                return;
            }
            throw new IOException("not a readable directory: " + file);
        }

        public boolean b(File file) {
            return file.exists();
        }

        public x c(File file) throws FileNotFoundException {
            try {
                return o.a(file);
            } catch (FileNotFoundException unused) {
                file.getParentFile().mkdirs();
                return o.a(file);
            }
        }

        public long d(File file) {
            return file.length();
        }

        public y e(File file) throws FileNotFoundException {
            return o.k(file);
        }

        public x f(File file) throws FileNotFoundException {
            try {
                return o.f(file);
            } catch (FileNotFoundException unused) {
                file.getParentFile().mkdirs();
                return o.f(file);
            }
        }

        public void g(File file, File file2) throws IOException {
            h(file2);
            if (!file.renameTo(file2)) {
                throw new IOException("failed to rename " + file + " to " + file2);
            }
        }

        public void h(File file) throws IOException {
            if (!file.delete() && file.exists()) {
                throw new IOException("failed to delete " + file);
            }
        }
    }

    void a(File file) throws IOException;

    boolean b(File file);

    x c(File file) throws FileNotFoundException;

    long d(File file);

    y e(File file) throws FileNotFoundException;

    x f(File file) throws FileNotFoundException;

    void g(File file, File file2) throws IOException;

    void h(File file) throws IOException;
}
