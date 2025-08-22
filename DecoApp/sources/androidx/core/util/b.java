package androidx.core.util;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class b {

    /* renamed from: d  reason: collision with root package name */
    private static final String f9420d = "AtomicFile";

    /* renamed from: a  reason: collision with root package name */
    private final File f9421a;

    /* renamed from: b  reason: collision with root package name */
    private final File f9422b;

    /* renamed from: c  reason: collision with root package name */
    private final File f9423c;

    public b(@NonNull File file) {
        this.f9421a = file;
        this.f9422b = new File(file.getPath() + ".new");
        this.f9423c = new File(file.getPath() + ".bak");
    }

    private static void g(@NonNull File file, @NonNull File file2) {
        if (file2.isDirectory() && !file2.delete()) {
            Log.e(f9420d, "Failed to delete file which is a directory " + file2);
        }
        if (!file.renameTo(file2)) {
            Log.e(f9420d, "Failed to rename " + file + " to " + file2);
        }
    }

    private static boolean i(@NonNull FileOutputStream fileOutputStream) {
        try {
            fileOutputStream.getFD().sync();
            return true;
        } catch (IOException unused) {
            return false;
        }
    }

    public void a() {
        this.f9421a.delete();
        this.f9422b.delete();
        this.f9423c.delete();
    }

    public void b(@Nullable FileOutputStream fileOutputStream) {
        if (fileOutputStream != null) {
            if (!i(fileOutputStream)) {
                Log.e(f9420d, "Failed to sync file output stream");
            }
            try {
                fileOutputStream.close();
            } catch (IOException e10) {
                Log.e(f9420d, "Failed to close file output stream", e10);
            }
            if (!this.f9422b.delete()) {
                Log.e(f9420d, "Failed to delete new file " + this.f9422b);
            }
        }
    }

    public void c(@Nullable FileOutputStream fileOutputStream) {
        if (fileOutputStream != null) {
            if (!i(fileOutputStream)) {
                Log.e(f9420d, "Failed to sync file output stream");
            }
            try {
                fileOutputStream.close();
            } catch (IOException e10) {
                Log.e(f9420d, "Failed to close file output stream", e10);
            }
            g(this.f9422b, this.f9421a);
        }
    }

    @NonNull
    public File d() {
        return this.f9421a;
    }

    @NonNull
    public FileInputStream e() throws FileNotFoundException {
        if (this.f9423c.exists()) {
            g(this.f9423c, this.f9421a);
        }
        if (this.f9422b.exists() && this.f9421a.exists() && !this.f9422b.delete()) {
            Log.e(f9420d, "Failed to delete outdated new file " + this.f9422b);
        }
        return new FileInputStream(this.f9421a);
    }

    @NonNull
    public byte[] f() throws IOException {
        FileInputStream e10 = e();
        try {
            byte[] bArr = new byte[e10.available()];
            int i10 = 0;
            while (true) {
                int read = e10.read(bArr, i10, bArr.length - i10);
                if (read <= 0) {
                    return bArr;
                }
                i10 += read;
                int available = e10.available();
                if (available > bArr.length - i10) {
                    byte[] bArr2 = new byte[(available + i10)];
                    System.arraycopy(bArr, 0, bArr2, 0, i10);
                    bArr = bArr2;
                }
            }
        } finally {
            e10.close();
        }
    }

    @NonNull
    public FileOutputStream h() throws IOException {
        if (this.f9423c.exists()) {
            g(this.f9423c, this.f9421a);
        }
        try {
            return new FileOutputStream(this.f9422b);
        } catch (FileNotFoundException unused) {
            if (this.f9422b.getParentFile().mkdirs()) {
                try {
                    return new FileOutputStream(this.f9422b);
                } catch (FileNotFoundException e10) {
                    throw new IOException("Failed to create new file " + this.f9422b, e10);
                }
            } else {
                throw new IOException("Failed to create directory for " + this.f9422b);
            }
        }
    }
}
