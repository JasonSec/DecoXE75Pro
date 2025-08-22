package org.apache.commons.codec.net;

import com.tplink.tpm5.component.analysis.bean.NotificationTestAnalysisBean;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import org.apache.commons.codec.CodecPolicy;
import org.apache.commons.codec.DecoderException;
import org.apache.commons.codec.EncoderException;
import org.apache.commons.codec.binary.g;
import org.apache.commons.codec.binary.j;
import um.h;
import um.i;

public class a extends e implements i, h {

    /* renamed from: f  reason: collision with root package name */
    private static final CodecPolicy f94707f = CodecPolicy.LENIENT;

    /* renamed from: d  reason: collision with root package name */
    private final Charset f94708d;

    /* renamed from: e  reason: collision with root package name */
    private final CodecPolicy f94709e;

    public a() {
        this(StandardCharsets.UTF_8);
    }

    public a(String str) {
        this(Charset.forName(str));
    }

    public a(Charset charset) {
        this(charset, f94707f);
    }

    public a(Charset charset, CodecPolicy codecPolicy) {
        this.f94708d = charset;
        this.f94709e = codecPolicy;
    }

    public String b(String str) throws DecoderException {
        if (str == null) {
            return null;
        }
        try {
            return f(str);
        } catch (UnsupportedEncodingException | IllegalArgumentException e10) {
            throw new DecoderException(e10.getMessage(), e10);
        }
    }

    public String c(String str) throws EncoderException {
        if (str == null) {
            return null;
        }
        return m(str, n());
    }

    public Object d(Object obj) throws DecoderException {
        if (obj == null) {
            return null;
        }
        if (obj instanceof String) {
            return b((String) obj);
        }
        throw new DecoderException("Objects of type " + obj.getClass().getName() + " cannot be decoded using BCodec");
    }

    public Object encode(Object obj) throws EncoderException {
        if (obj == null) {
            return null;
        }
        if (obj instanceof String) {
            return c((String) obj);
        }
        throw new EncoderException("Objects of type " + obj.getClass().getName() + " cannot be encoded using BCodec");
    }

    /* access modifiers changed from: protected */
    public byte[] g(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        return new g(0, j.q(), false, this.f94709e).a(bArr);
    }

    /* access modifiers changed from: protected */
    public byte[] h(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        return g.F(bArr);
    }

    /* access modifiers changed from: protected */
    public String k() {
        return NotificationTestAnalysisBean.PLAN_B;
    }

    public String l(String str, String str2) throws EncoderException {
        if (str == null) {
            return null;
        }
        try {
            return i(str, str2);
        } catch (UnsupportedEncodingException e10) {
            throw new EncoderException(e10.getMessage(), e10);
        }
    }

    public String m(String str, Charset charset) throws EncoderException {
        if (str == null) {
            return null;
        }
        return j(str, charset);
    }

    public Charset n() {
        return this.f94708d;
    }

    public String o() {
        return this.f94708d.name();
    }

    public boolean p() {
        return this.f94709e == CodecPolicy.STRICT;
    }
}
