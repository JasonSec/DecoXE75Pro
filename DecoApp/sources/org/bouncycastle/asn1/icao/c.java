package org.bouncycastle.asn1.icao;

import com.tplink.libtpnetwork.cloud.basic.bean.TerminalMeta;
import org.bouncycastle.asn1.y;

public interface c {
    public static final y N4;
    public static final y O4;
    public static final y P4;
    public static final y Q4;
    public static final y R4;
    public static final y T4;
    public static final y U4;
    public static final y V4;
    public static final y W4;
    public static final y X4;

    static {
        y yVar = new y("2.23.136");
        N4 = yVar;
        y Y = yVar.Y(TerminalMeta.ANDROID);
        O4 = Y;
        y Y2 = Y.Y(TerminalMeta.ANDROID);
        P4 = Y2;
        Q4 = Y2.Y(TerminalMeta.ANDROID);
        R4 = Y2.Y("2");
        T4 = Y2.Y("3");
        U4 = Y2.Y(TerminalMeta.IPAD);
        V4 = Y2.Y(zl.c.f98594b);
        y Y3 = Y2.Y("6");
        W4 = Y3;
        X4 = Y3.Y(TerminalMeta.ANDROID);
    }
}
