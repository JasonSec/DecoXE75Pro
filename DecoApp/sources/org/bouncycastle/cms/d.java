package org.bouncycastle.cms;

import java.util.Map;
import org.bouncycastle.asn1.cms.b;

public interface d {

    /* renamed from: a  reason: collision with root package name */
    public static final String f21842a = "contentType";

    /* renamed from: b  reason: collision with root package name */
    public static final String f21843b = "digest";

    /* renamed from: c  reason: collision with root package name */
    public static final String f21844c = "encryptedDigest";

    /* renamed from: d  reason: collision with root package name */
    public static final String f21845d = "digestAlgID";

    /* renamed from: e  reason: collision with root package name */
    public static final String f21846e = "macAlgID";

    /* renamed from: f  reason: collision with root package name */
    public static final String f21847f = "signatureAlgID";

    b a(Map map) throws CMSAttributeTableGenerationException;
}
