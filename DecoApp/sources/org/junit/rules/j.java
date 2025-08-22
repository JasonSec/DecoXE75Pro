package org.junit.rules;

import java.io.File;
import java.io.IOException;

public class j extends e {

    /* renamed from: a  reason: collision with root package name */
    private final File f103378a;

    /* renamed from: b  reason: collision with root package name */
    private File f103379b;

    public j() {
        this((File) null);
    }

    public j(File file) {
        this.f103378a = file;
    }

    private File f(File file) throws IOException {
        File createTempFile = File.createTempFile("junit", "", file);
        createTempFile.delete();
        createTempFile.mkdir();
        return createTempFile;
    }

    private boolean i(int i10, String[] strArr) {
        return i10 == strArr.length - 1;
    }

    private void o(File file) {
        File[] listFiles = file.listFiles();
        if (listFiles != null) {
            for (File o10 : listFiles) {
                o(o10);
            }
        }
        file.delete();
    }

    private void p(String str) throws IOException {
        if (new File(str).getParent() != null) {
            throw new IOException("Folder name cannot consist of multiple path components separated by a file separator. Please use newFolder('MyParentFolder','MyFolder') to create hierarchies of folders");
        }
    }

    /* access modifiers changed from: protected */
    public void b() {
        g();
    }

    /* access modifiers changed from: protected */
    public void c() throws Throwable {
        e();
    }

    public void e() throws IOException {
        this.f103379b = f(this.f103378a);
    }

    public void g() {
        File file = this.f103379b;
        if (file != null) {
            o(file);
        }
    }

    public File h() {
        File file = this.f103379b;
        if (file != null) {
            return file;
        }
        throw new IllegalStateException("the temporary folder has not yet been created");
    }

    public File j() throws IOException {
        return File.createTempFile("junit", (String) null, h());
    }

    public File k(String str) throws IOException {
        File file = new File(h(), str);
        if (file.createNewFile()) {
            return file;
        }
        throw new IOException("a file with the name '" + str + "' already exists in the test folder");
    }

    public File l() throws IOException {
        return f(h());
    }

    public File m(String str) throws IOException {
        return n(str);
    }

    public File n(String... strArr) throws IOException {
        File h10 = h();
        int i10 = 0;
        while (i10 < strArr.length) {
            String str = strArr[i10];
            p(str);
            File file = new File(h10, str);
            if (file.mkdir() || !i(i10, strArr)) {
                i10++;
                h10 = file;
            } else {
                throw new IOException("a folder with the name '" + str + "' already exists");
            }
        }
        return h10;
    }
}
