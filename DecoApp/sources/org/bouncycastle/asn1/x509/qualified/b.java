package org.bouncycastle.asn1.x509.qualified;

import com.tplink.libtpnetwork.cloud.basic.bean.TerminalMeta;
import org.bouncycastle.asn1.y;

public interface b {
    public static final y A8 = new y("0.4.0.1862.1.2");
    public static final y B8 = new y("0.4.0.1862.1.3");
    public static final y C8 = new y("0.4.0.1862.1.4");
    public static final y D8 = new y("0.4.0.1862.1.5");
    public static final y E8;
    public static final y F8;
    public static final y G8;
    public static final y H8;

    /* renamed from: z8  reason: collision with root package name */
    public static final y f97485z8 = new y("0.4.0.1862.1.1");

    static {
        y yVar = new y("0.4.0.1862.1.6");
        E8 = yVar;
        F8 = yVar.Y(TerminalMeta.ANDROID);
        G8 = yVar.Y("2");
        H8 = yVar.Y("3");
    }
}
