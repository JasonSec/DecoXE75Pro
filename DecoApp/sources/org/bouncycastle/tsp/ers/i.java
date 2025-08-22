package org.bouncycastle.tsp.ers;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;

public class i extends h {
    public i(File file) throws FileNotFoundException {
        super(e(file));
    }

    private static List<g> e(File file) throws FileNotFoundException {
        Object obj;
        if (file.isDirectory()) {
            File[] listFiles = file.listFiles();
            ArrayList arrayList = new ArrayList(listFiles.length);
            for (int i10 = 0; i10 != listFiles.length; i10++) {
                if (!listFiles[i10].isDirectory()) {
                    obj = new l(listFiles[i10]);
                } else if (listFiles[i10].listFiles().length != 0) {
                    obj = new i(listFiles[i10]);
                }
                arrayList.add(obj);
            }
            return arrayList;
        }
        throw new IllegalArgumentException("file reference does not refer to directory");
    }

    public List<l> f() {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 != this.f102322b.size(); i10++) {
            if (this.f102322b.get(i10) instanceof l) {
                arrayList.add((l) this.f102322b.get(i10));
            }
        }
        return arrayList;
    }

    public List<i> g() {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 != this.f102322b.size(); i10++) {
            if (this.f102322b.get(i10) instanceof i) {
                arrayList.add((i) this.f102322b.get(i10));
            }
        }
        return arrayList;
    }
}
