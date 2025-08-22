package org.apache.commons.codec.language;

import org.apache.commons.codec.EncoderException;
import um.i;

public abstract class a implements i {
    public boolean a(String str, String str2) throws EncoderException {
        return c(str).equals(c(str2));
    }

    public Object encode(Object obj) throws EncoderException {
        if (obj instanceof String) {
            return c((String) obj);
        }
        throw new EncoderException("Parameter supplied to Caverphone encode is not of type java.lang.String");
    }
}
