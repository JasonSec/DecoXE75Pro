package org.bouncycastle.cms;

import java.io.IOException;
import java.io.InputStream;
import org.bouncycastle.asn1.cms.o;
import org.bouncycastle.asn1.g0;
import org.bouncycastle.asn1.j0;

public class r {

    /* renamed from: a  reason: collision with root package name */
    protected o f22172a;

    /* renamed from: b  reason: collision with root package name */
    protected InputStream f22173b;

    protected r(InputStream inputStream) throws CMSException {
        this.f22173b = inputStream;
        try {
            g0 g0Var = (g0) new j0(inputStream).j();
            if (g0Var != null) {
                this.f22172a = new o(g0Var);
                return;
            }
            throw new CMSException("No content found.");
        } catch (IOException e10) {
            throw new CMSException("IOException reading content.", e10);
        } catch (ClassCastException e11) {
            throw new CMSException("Unexpected object reading content.", e11);
        }
    }

    public void a() throws IOException {
        this.f22173b.close();
    }
}
