package org.bouncycastle.asn1.util;

import java.io.FileInputStream;
import java.io.InputStream;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.s;

public class c {
    public static void a(String[] strArr) throws Exception {
        FileInputStream fileInputStream = new FileInputStream(strArr[0]);
        s sVar = new s((InputStream) fileInputStream);
        while (true) {
            c0 r10 = sVar.r();
            if (r10 != null) {
                System.out.println(a.c(r10));
            } else {
                fileInputStream.close();
                return;
            }
        }
    }
}
