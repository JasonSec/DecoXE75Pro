package org.apache.commons.net.bsd;

import com.tplink.tpm5.component.more.wan.b;
import java.io.IOException;

public class c extends a {
    public static final int B = 513;

    public c() {
        N(513);
    }

    public void l0(String str, String str2, String str3) throws IOException {
        f0(str, str2, str3, false);
    }

    public void m0(String str, String str2, String str3, int i10) throws IOException {
        f0(str, str2, str3 + b.K + i10, false);
    }
}
