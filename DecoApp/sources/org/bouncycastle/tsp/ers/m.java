package org.bouncycastle.tsp.ers;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import org.bouncycastle.operator.o;

public class m extends f {

    /* renamed from: b  reason: collision with root package name */
    private final InputStream f102328b;

    public m(File file) throws FileNotFoundException {
        if (!file.isDirectory()) {
            this.f102328b = new FileInputStream(file);
            return;
        }
        throw new IllegalArgumentException("directory not allowed");
    }

    public m(InputStream inputStream) {
        this.f102328b = inputStream;
    }

    /* access modifiers changed from: protected */
    public byte[] b(o oVar) {
        return o.e(oVar, this.f102328b);
    }
}
