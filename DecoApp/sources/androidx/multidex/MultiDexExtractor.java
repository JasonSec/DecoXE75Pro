package androidx.multidex;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileFilter;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipOutputStream;

final class MultiDexExtractor implements Closeable {

    /* renamed from: g  reason: collision with root package name */
    private static final String f12405g = "MultiDex";

    /* renamed from: h  reason: collision with root package name */
    private static final String f12406h = "classes";

    /* renamed from: i  reason: collision with root package name */
    static final String f12407i = ".dex";

    /* renamed from: j  reason: collision with root package name */
    private static final String f12408j = ".classes";

    /* renamed from: k  reason: collision with root package name */
    static final String f12409k = ".zip";

    /* renamed from: l  reason: collision with root package name */
    private static final int f12410l = 3;

    /* renamed from: m  reason: collision with root package name */
    private static final String f12411m = "multidex.version";

    /* renamed from: n  reason: collision with root package name */
    private static final String f12412n = "timestamp";

    /* renamed from: o  reason: collision with root package name */
    private static final String f12413o = "crc";

    /* renamed from: p  reason: collision with root package name */
    private static final String f12414p = "dex.number";

    /* renamed from: q  reason: collision with root package name */
    private static final String f12415q = "dex.crc.";

    /* renamed from: r  reason: collision with root package name */
    private static final String f12416r = "dex.time.";

    /* renamed from: s  reason: collision with root package name */
    private static final int f12417s = 16384;

    /* renamed from: t  reason: collision with root package name */
    private static final long f12418t = -1;

    /* renamed from: u  reason: collision with root package name */
    private static final String f12419u = "MultiDex.lock";

    /* renamed from: a  reason: collision with root package name */
    private final File f12420a;

    /* renamed from: b  reason: collision with root package name */
    private final long f12421b;

    /* renamed from: c  reason: collision with root package name */
    private final File f12422c;

    /* renamed from: d  reason: collision with root package name */
    private final RandomAccessFile f12423d;

    /* renamed from: e  reason: collision with root package name */
    private final FileChannel f12424e;

    /* renamed from: f  reason: collision with root package name */
    private final FileLock f12425f;

    private static class ExtractedDex extends File {
        public long crc = -1;

        public ExtractedDex(File file, String str) {
            super(file, str);
        }
    }

    class a implements FileFilter {
        a() {
        }

        public boolean accept(File file) {
            return !file.getName().equals(MultiDexExtractor.f12419u);
        }
    }

    MultiDexExtractor(File file, File file2) throws IOException {
        Log.i(f12405g, "MultiDexExtractor(" + file.getPath() + ", " + file2.getPath() + ")");
        this.f12420a = file;
        this.f12422c = file2;
        this.f12421b = j(file);
        File file3 = new File(file2, f12419u);
        RandomAccessFile randomAccessFile = new RandomAccessFile(file3, "rw");
        this.f12423d = randomAccessFile;
        try {
            FileChannel channel = randomAccessFile.getChannel();
            this.f12424e = channel;
            try {
                Log.i(f12405g, "Blocking on lock " + file3.getPath());
                this.f12425f = channel.lock();
                Log.i(f12405g, file3.getPath() + " locked");
            } catch (IOException e10) {
                e = e10;
                c(this.f12424e);
                throw e;
            } catch (RuntimeException e11) {
                e = e11;
                c(this.f12424e);
                throw e;
            } catch (Error e12) {
                e = e12;
                c(this.f12424e);
                throw e;
            }
        } catch (IOException | Error | RuntimeException e13) {
            c(this.f12423d);
            throw e13;
        }
    }

    private void a() {
        File[] listFiles = this.f12422c.listFiles(new a());
        if (listFiles == null) {
            Log.w(f12405g, "Failed to list secondary dex dir content (" + this.f12422c.getPath() + ").");
            return;
        }
        for (File file : listFiles) {
            Log.i(f12405g, "Trying to delete old file " + file.getPath() + " of size " + file.length());
            if (!file.delete()) {
                Log.w(f12405g, "Failed to delete old file " + file.getPath());
            } else {
                Log.i(f12405g, "Deleted old file " + file.getPath());
            }
        }
    }

    private static void c(Closeable closeable) {
        try {
            closeable.close();
        } catch (IOException e10) {
            Log.w(f12405g, "Failed to close resource", e10);
        }
    }

    private static void e(ZipFile zipFile, ZipEntry zipEntry, File file, String str) throws IOException, FileNotFoundException {
        ZipOutputStream zipOutputStream;
        InputStream inputStream = zipFile.getInputStream(zipEntry);
        File createTempFile = File.createTempFile("tmp-" + str, f12409k, file.getParentFile());
        Log.i(f12405g, "Extracting " + createTempFile.getPath());
        try {
            zipOutputStream = new ZipOutputStream(new BufferedOutputStream(new FileOutputStream(createTempFile)));
            ZipEntry zipEntry2 = new ZipEntry("classes.dex");
            zipEntry2.setTime(zipEntry.getTime());
            zipOutputStream.putNextEntry(zipEntry2);
            byte[] bArr = new byte[16384];
            while (true) {
                int read = inputStream.read(bArr);
                if (read == -1) {
                    break;
                }
                zipOutputStream.write(bArr, 0, read);
            }
            zipOutputStream.closeEntry();
            zipOutputStream.close();
            if (createTempFile.setReadOnly()) {
                Log.i(f12405g, "Renaming to " + file.getPath());
                if (createTempFile.renameTo(file)) {
                    c(inputStream);
                    createTempFile.delete();
                    return;
                }
                throw new IOException("Failed to rename \"" + createTempFile.getAbsolutePath() + "\" to \"" + file.getAbsolutePath() + "\"");
            }
            throw new IOException("Failed to mark readonly \"" + createTempFile.getAbsolutePath() + "\" (tmp of \"" + file.getAbsolutePath() + "\")");
        } catch (Throwable th2) {
            c(inputStream);
            createTempFile.delete();
            throw th2;
        }
    }

    private static SharedPreferences g(Context context) {
        return context.getSharedPreferences(f12411m, 4);
    }

    private static long h(File file) {
        long lastModified = file.lastModified();
        return lastModified == -1 ? lastModified - 1 : lastModified;
    }

    private static long j(File file) throws IOException {
        long c10 = e.c(file);
        return c10 == -1 ? c10 - 1 : c10;
    }

    private static boolean l(Context context, File file, long j10, String str) {
        SharedPreferences g10 = g(context);
        if (g10.getLong(str + f12412n, -1) == h(file)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str);
            sb2.append(f12413o);
            return g10.getLong(sb2.toString(), -1) != j10;
        }
    }

    private List<ExtractedDex> q(Context context, String str) throws IOException {
        String str2 = str;
        Log.i(f12405g, "loading existing secondary dex files");
        String str3 = this.f12420a.getName() + f12408j;
        SharedPreferences g10 = g(context);
        int i10 = g10.getInt(str2 + f12414p, 1);
        ArrayList arrayList = new ArrayList(i10 + -1);
        int i11 = 2;
        while (i11 <= i10) {
            ExtractedDex extractedDex = new ExtractedDex(this.f12422c, str3 + i11 + f12409k);
            if (extractedDex.isFile()) {
                extractedDex.crc = j(extractedDex);
                long j10 = g10.getLong(str2 + f12415q + i11, -1);
                long j11 = g10.getLong(str2 + f12416r + i11, -1);
                long lastModified = extractedDex.lastModified();
                if (j11 == lastModified) {
                    String str4 = str3;
                    SharedPreferences sharedPreferences = g10;
                    if (j10 == extractedDex.crc) {
                        arrayList.add(extractedDex);
                        i11++;
                        g10 = sharedPreferences;
                        str3 = str4;
                    }
                }
                throw new IOException("Invalid extracted dex: " + extractedDex + " (key \"" + str2 + "\"), expected modification time: " + j11 + ", modification time: " + lastModified + ", expected crc: " + j10 + ", file crc: " + extractedDex.crc);
            }
            throw new IOException("Missing extracted secondary dex file '" + extractedDex.getPath() + "'");
        }
        return arrayList;
    }

    private List<ExtractedDex> r() throws IOException {
        ExtractedDex extractedDex;
        boolean z10;
        String str = this.f12420a.getName() + f12408j;
        a();
        ArrayList arrayList = new ArrayList();
        ZipFile zipFile = new ZipFile(this.f12420a);
        try {
            int i10 = 2;
            ZipEntry entry = zipFile.getEntry(f12406h + 2 + f12407i);
            while (entry != null) {
                extractedDex = new ExtractedDex(this.f12422c, str + i10 + f12409k);
                arrayList.add(extractedDex);
                Log.i(f12405g, "Extraction is needed for file " + extractedDex);
                int i11 = 0;
                boolean z11 = false;
                while (i11 < 3 && !z11) {
                    int i12 = i11 + 1;
                    e(zipFile, entry, extractedDex, str);
                    extractedDex.crc = j(extractedDex);
                    z10 = true;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("Extraction ");
                    sb2.append(z10 ? "succeeded" : "failed");
                    sb2.append(" '");
                    sb2.append(extractedDex.getAbsolutePath());
                    sb2.append("': length ");
                    int i13 = i12;
                    sb2.append(extractedDex.length());
                    sb2.append(" - crc: ");
                    sb2.append(extractedDex.crc);
                    Log.i(f12405g, sb2.toString());
                    if (!z10) {
                        extractedDex.delete();
                        if (extractedDex.exists()) {
                            Log.w(f12405g, "Failed to delete corrupted secondary dex '" + extractedDex.getPath() + "'");
                        }
                    }
                    z11 = z10;
                    i11 = i13;
                }
                if (z11) {
                    i10++;
                    entry = zipFile.getEntry(f12406h + i10 + f12407i);
                } else {
                    throw new IOException("Could not create zip file " + extractedDex.getAbsolutePath() + " for secondary dex (" + i10 + ")");
                }
            }
            try {
                zipFile.close();
            } catch (IOException e10) {
                Log.w(f12405g, "Failed to close resource", e10);
            }
            return arrayList;
        } catch (IOException e11) {
            Log.w(f12405g, "Failed to read crc from " + extractedDex.getAbsolutePath(), e11);
            z10 = false;
        } catch (Throwable th2) {
            Throwable th3 = th2;
            try {
                zipFile.close();
            } catch (IOException e12) {
                Log.w(f12405g, "Failed to close resource", e12);
            }
            throw th3;
        }
    }

    private static void x(Context context, String str, long j10, long j11, List<ExtractedDex> list) {
        SharedPreferences.Editor edit = g(context).edit();
        edit.putLong(str + f12412n, j10);
        edit.putLong(str + f12413o, j11);
        edit.putInt(str + f12414p, list.size() + 1);
        int i10 = 2;
        for (ExtractedDex next : list) {
            edit.putLong(str + f12415q + i10, next.crc);
            edit.putLong(str + f12416r + i10, next.lastModified());
            i10++;
        }
        edit.commit();
    }

    public void close() throws IOException {
        this.f12425f.release();
        this.f12424e.close();
        this.f12423d.close();
    }

    /* access modifiers changed from: package-private */
    public List<? extends File> m(Context context, String str, boolean z10) throws IOException {
        List<ExtractedDex> list;
        Log.i(f12405g, "MultiDexExtractor.load(" + this.f12420a.getPath() + ", " + z10 + ", " + str + ")");
        if (this.f12425f.isValid()) {
            if (z10 || l(context, this.f12420a, this.f12421b, str)) {
                Log.i(f12405g, z10 ? "Forced extraction must be performed." : "Detected that extraction must be performed.");
            } else {
                try {
                    list = q(context, str);
                } catch (IOException e10) {
                    Log.w(f12405g, "Failed to reload existing extracted secondary dex files, falling back to fresh extraction", e10);
                }
                Log.i(f12405g, "load found " + list.size() + " secondary dex files");
                return list;
            }
            List<ExtractedDex> r10 = r();
            x(context, str, h(this.f12420a), this.f12421b, r10);
            list = r10;
            Log.i(f12405g, "load found " + list.size() + " secondary dex files");
            return list;
        }
        throw new IllegalStateException("MultiDexExtractor was closed");
    }
}
