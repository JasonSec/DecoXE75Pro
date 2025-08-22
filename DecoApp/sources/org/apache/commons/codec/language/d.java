package org.apache.commons.codec.language;

import org.apache.commons.codec.EncoderException;
import um.i;

@Deprecated
public class d implements i {

    /* renamed from: a  reason: collision with root package name */
    private final c f94614a = new c();

    public String a(String str) {
        return this.f94614a.c(str);
    }

    public boolean b(String str, String str2) {
        return a(str).equals(a(str2));
    }

    public String c(String str) {
        return a(str);
    }

    public Object encode(Object obj) throws EncoderException {
        if (obj instanceof String) {
            return a((String) obj);
        }
        throw new EncoderException("Parameter supplied to Caverphone encode is not of type java.lang.String");
    }
}
