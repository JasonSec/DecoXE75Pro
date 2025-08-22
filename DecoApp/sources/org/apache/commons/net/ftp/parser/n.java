package org.apache.commons.net.ftp.parser;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.tpm5.component.more.wan.b;
import i.c;
import java.io.File;
import java.text.ParseException;
import org.apache.commons.net.ftp.FTPFile;
import org.apache.commons.net.ftp.d;

public class n extends b {

    /* renamed from: g  reason: collision with root package name */
    private static final String f94973g = "yy/MM/dd HH:mm:ss";

    /* renamed from: h  reason: collision with root package name */
    private static final String f94974h = "(\\S+)\\s+(?:(\\d+)\\s+)?(?:(\\S+)\\s+(\\S+)\\s+)?(\\*STMF|\\*DIR|\\*FILE|\\*MEM)\\s+(?:(\\S+)\\s*)?";

    public n() {
        this((d) null);
    }

    public n(d dVar) {
        super(f94974h);
        d(dVar);
    }

    private boolean n(String str) {
        return str == null || str.length() == 0;
    }

    public FTPFile b(String str) {
        String str2;
        int i10;
        int lastIndexOf;
        FTPFile fTPFile = new FTPFile();
        fTPFile.setRawListing(str);
        if (!i(str)) {
            return null;
        }
        String h10 = h(1);
        String h11 = h(2);
        int i11 = 3;
        if (!n(h(3)) || !n(h(4))) {
            str2 = h(3) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + h(4);
        } else {
            str2 = "";
        }
        String h12 = h(5);
        String h13 = h(6);
        try {
            fTPFile.setTimestamp(super.m(str2));
        } catch (ParseException unused) {
        }
        if (!h12.equalsIgnoreCase("*STMF")) {
            if (!h12.equalsIgnoreCase("*DIR")) {
                if (h12.equalsIgnoreCase("*FILE")) {
                    if (h13 == null || !h13.toUpperCase().endsWith(".SAVF")) {
                        return null;
                    }
                } else if (!h12.equalsIgnoreCase("*MEM")) {
                    i10 = 1;
                } else if (n(h13) || !n(h11) || !n(str2)) {
                    return null;
                } else {
                    h13 = h13.replace(c.f16177b, File.separatorChar);
                }
                i10 = 0;
            } else if (n(h11) || n(h13)) {
                return null;
            } else {
                i10 = 1;
            }
            i11 = i10;
        } else if (n(h11) || n(h13)) {
            return null;
        } else {
            i10 = 1;
            i11 = 0;
        }
        fTPFile.setType(i11);
        fTPFile.setUser(h10);
        try {
            fTPFile.setSize(Long.parseLong(h11));
        } catch (NumberFormatException unused2) {
        }
        if (h13.endsWith(b.K)) {
            h13 = h13.substring(0, h13.length() - 1);
        }
        if (i10 != 0 && (lastIndexOf = h13.lastIndexOf(47)) > -1) {
            h13 = h13.substring(lastIndexOf + 1);
        }
        fTPFile.setName(h13);
        return fTPFile;
    }

    /* access modifiers changed from: protected */
    public d l() {
        return new d(d.f94801n, f94973g, (String) null);
    }
}
