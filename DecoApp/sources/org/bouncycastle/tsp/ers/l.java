package org.bouncycastle.tsp.ers;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import org.bouncycastle.operator.o;

public class l extends f {

    /* renamed from: b  reason: collision with root package name */
    private final File f102327b;

    public l(File file) throws FileNotFoundException {
        if (file.isDirectory()) {
            throw new IllegalArgumentException("directory not allowed as ERSFileData");
        } else if (!file.exists()) {
            throw new FileNotFoundException(file.getAbsolutePath() + " does not exist");
        } else if (file.canRead()) {
            this.f102327b = file;
        } else {
            throw new FileNotFoundException(file.getAbsolutePath() + " is not readable");
        }
    }

    /* access modifiers changed from: protected */
    public byte[] b(o oVar) {
        try {
            FileInputStream fileInputStream = new FileInputStream(this.f102327b);
            byte[] e10 = o.e(oVar, fileInputStream);
            fileInputStream.close();
            return e10;
        } catch (IOException unused) {
            throw new IllegalStateException("unable to process " + this.f102327b.getAbsolutePath());
        }
    }
}
