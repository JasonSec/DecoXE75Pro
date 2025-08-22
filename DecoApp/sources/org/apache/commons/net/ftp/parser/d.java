package org.apache.commons.net.ftp.parser;

import java.util.Calendar;
import org.apache.commons.net.ftp.FTPFile;

public class d extends o {

    /* renamed from: f  reason: collision with root package name */
    private static final String f94934f = "(Jan|Feb|Mar|Apr|May|Jun|Jul|Aug|Sep|Oct|Nov|Dec)";

    /* renamed from: g  reason: collision with root package name */
    private static final String f94935g = "(([\\-]|[A-Z])([\\-]|[A-Z])([\\-]|[A-Z])([\\-]|[A-Z])([\\-]|[A-Z])([\\-]|[A-Z])([\\-]|[A-Z])([\\-]|[A-Z])([\\-]|[A-Z])([\\-]|[A-Z]))(\\S*)\\s*(\\S+)\\s*(\\S*)\\s*(\\d*)\\s*(\\d*)\\s*(Jan|Feb|Mar|Apr|May|Jun|Jul|Aug|Sep|Oct|Nov|Dec)\\s*((?:[012]\\d*)|(?:3[01]))\\s*((\\d\\d\\d\\d)|((?:[01]\\d)|(?:2[0123])):([012345]\\d))\\s(\\S*)(\\s*.*)";

    public d() {
        super(f94935g);
    }

    public FTPFile b(String str) {
        FTPFile fTPFile = new FTPFile();
        fTPFile.setRawListing(str);
        if (!i(str)) {
            return null;
        }
        String h10 = h(14);
        String h11 = h(15);
        String h12 = h(16);
        String h13 = h(17);
        String h14 = h(18);
        String h15 = h(20);
        String h16 = h(21);
        String h17 = h(22);
        String h18 = h(23);
        fTPFile.setType(0);
        fTPFile.setUser(h10);
        fTPFile.setGroup(h11);
        try {
            fTPFile.setSize(Long.parseLong(h12));
        } catch (NumberFormatException unused) {
        }
        Calendar instance = Calendar.getInstance();
        instance.set(14, 0);
        int i10 = 13;
        instance.set(13, 0);
        instance.set(12, 0);
        instance.set(11, 0);
        int indexOf = f94934f.indexOf(h13) / 4;
        if (h15 != null) {
            try {
                instance.set(1, Integer.parseInt(h15));
                i10 = 11;
            } catch (NumberFormatException unused2) {
            }
        } else {
            int i11 = instance.get(1);
            if (instance.get(2) < indexOf) {
                i11--;
            }
            instance.set(1, i11);
            instance.set(11, Integer.parseInt(h16));
            instance.set(12, Integer.parseInt(h17));
        }
        instance.set(2, indexOf);
        instance.set(5, Integer.parseInt(h14));
        instance.clear(i10);
        fTPFile.setTimestamp(instance);
        fTPFile.setName(h18);
        return fTPFile;
    }
}
