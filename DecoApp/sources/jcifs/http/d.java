package jcifs.http;

import java.io.IOException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import jcifs.ntlmssp.a;
import jcifs.ntlmssp.e;
import jcifs.smb.NtlmPasswordAuthentication;
import org.bouncycastle.util.encoders.c;

@Deprecated
public class d implements a {
    public static NtlmPasswordAuthentication a(tl.d dVar, HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse, byte[] bArr) throws IOException {
        String str;
        String header = httpServletRequest.getHeader("Authorization");
        if (header == null || !header.startsWith("NTLM ")) {
            str = "NTLM";
        } else {
            byte[] c10 = c.c(header.substring(5));
            byte b10 = c10[8];
            if (b10 == 1) {
                str = "NTLM " + new String(c.g(new jcifs.ntlmssp.d(dVar, new jcifs.ntlmssp.c(c10), bArr, (String) null).i()), um.c.f98360b);
            } else {
                if (b10 == 3) {
                    e eVar = new e(c10);
                    byte[] r10 = eVar.r();
                    if (r10 == null) {
                        r10 = new byte[0];
                    }
                    byte[] bArr2 = r10;
                    byte[] x10 = eVar.x();
                    if (x10 == null) {
                        x10 = new byte[0];
                    }
                    return new NtlmPasswordAuthentication(eVar.p(), eVar.z(), bArr, bArr2, x10);
                }
                httpServletResponse.setStatus(401);
                httpServletResponse.setContentLength(0);
                httpServletResponse.flushBuffer();
                return null;
            }
        }
        httpServletResponse.setHeader("WWW-Authenticate", str);
        httpServletResponse.setStatus(401);
        httpServletResponse.setContentLength(0);
        httpServletResponse.flushBuffer();
        return null;
    }

    public NtlmPasswordAuthentication b(tl.d dVar, HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse, byte[] bArr) throws IOException {
        return a(dVar, httpServletRequest, httpServletResponse, bArr);
    }
}
