package org.apache.commons.net.ftp.parser;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.text.ParseException;
import org.apache.commons.net.ftp.FTPFile;
import org.apache.commons.net.ftp.d;

public class m extends b {

    /* renamed from: g  reason: collision with root package name */
    private static final String f94971g = "MM-dd-yy HH:mm";

    /* renamed from: h  reason: collision with root package name */
    private static final String f94972h = "\\s*([0-9]+)\\s*(\\s+|[A-Z]+)\\s*(DIR|\\s+)\\s*(\\S+)\\s+(\\S+)\\s+(\\S.*)";

    public m() {
        this((d) null);
    }

    public m(d dVar) {
        super(f94972h);
        d(dVar);
    }

    public FTPFile b(String str) {
        FTPFile fTPFile = new FTPFile();
        if (!i(str)) {
            return null;
        }
        int i10 = 1;
        String h10 = h(1);
        String h11 = h(2);
        String h12 = h(3);
        String str2 = h(4) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + h(5);
        String h13 = h(6);
        try {
            fTPFile.setTimestamp(super.m(str2));
        } catch (ParseException unused) {
        }
        if (!h12.trim().equals("DIR") && !h11.trim().equals("DIR")) {
            i10 = 0;
        }
        fTPFile.setType(i10);
        fTPFile.setName(h13.trim());
        fTPFile.setSize(Long.parseLong(h10.trim()));
        return fTPFile;
    }

    /* access modifiers changed from: protected */
    public d l() {
        return new d(d.f94800m, f94971g, (String) null);
    }
}
