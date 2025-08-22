package org.apache.commons.net.ftp.parser;

import org.apache.commons.net.ftp.FTPFile;
import org.apache.commons.net.ftp.f;
import org.apache.commons.net.ftp.g;

public class a extends g {

    /* renamed from: c  reason: collision with root package name */
    private final f[] f94928c;

    /* renamed from: d  reason: collision with root package name */
    private f f94929d = null;

    public a(f[] fVarArr) {
        this.f94928c = fVarArr;
    }

    public FTPFile b(String str) {
        f fVar = this.f94929d;
        if (fVar != null) {
            FTPFile b10 = fVar.b(str);
            if (b10 != null) {
                return b10;
            }
            return null;
        }
        for (f fVar2 : this.f94928c) {
            FTPFile b11 = fVar2.b(str);
            if (b11 != null) {
                this.f94929d = fVar2;
                return b11;
            }
        }
        return null;
    }
}
