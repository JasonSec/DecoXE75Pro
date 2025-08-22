package org.bouncycastle.cms;

import java.io.IOException;
import java.io.InputStream;
import org.bouncycastle.asn1.y;

interface i0 {
    y getContentType();

    InputStream getInputStream() throws IOException, CMSException;
}
