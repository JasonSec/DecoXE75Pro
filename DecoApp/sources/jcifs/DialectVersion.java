package jcifs;

import java.util.EnumSet;
import java.util.Set;
import jcifs.internal.smb2.f;

public enum DialectVersion {
    SMB1,
    SMB202(514),
    SMB210(f.f91367e),
    SMB300(768),
    SMB302(f.f91369g),
    SMB311(f.f91370h);
    
    private final int dialect;
    private final boolean smb2;

    private DialectVersion(int i10) {
        this.smb2 = true;
        this.dialect = i10;
    }

    public static DialectVersion max(DialectVersion dialectVersion, DialectVersion dialectVersion2) {
        return dialectVersion.atLeast(dialectVersion2) ? dialectVersion : dialectVersion2;
    }

    public static DialectVersion min(DialectVersion dialectVersion, DialectVersion dialectVersion2) {
        return dialectVersion.atMost(dialectVersion2) ? dialectVersion : dialectVersion2;
    }

    public static Set<DialectVersion> range(DialectVersion dialectVersion, DialectVersion dialectVersion2) {
        EnumSet<E> noneOf = EnumSet.noneOf(DialectVersion.class);
        for (DialectVersion dialectVersion3 : values()) {
            if ((dialectVersion == null || dialectVersion3.atLeast(dialectVersion)) && (dialectVersion2 == null || dialectVersion3.atMost(dialectVersion2))) {
                noneOf.add(dialectVersion3);
            }
        }
        return noneOf;
    }

    public boolean atLeast(DialectVersion dialectVersion) {
        return ordinal() >= dialectVersion.ordinal();
    }

    public boolean atMost(DialectVersion dialectVersion) {
        return ordinal() <= dialectVersion.ordinal();
    }

    public final int getDialect() {
        if (this.smb2) {
            return this.dialect;
        }
        throw new UnsupportedOperationException();
    }

    public final boolean isSMB2() {
        return this.smb2;
    }
}
