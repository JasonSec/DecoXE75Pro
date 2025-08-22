package org.apache.commons.codec.language.bm;

import org.apache.commons.codec.EncoderException;
import um.i;

public class a implements i {

    /* renamed from: a  reason: collision with root package name */
    private d f94549a = new d(NameType.GENERIC, RuleType.APPROX, true);

    public NameType a() {
        return this.f94549a.f();
    }

    public RuleType b() {
        return this.f94549a.g();
    }

    public String c(String str) throws EncoderException {
        if (str == null) {
            return null;
        }
        return this.f94549a.b(str);
    }

    public boolean d() {
        return this.f94549a.h();
    }

    public Object encode(Object obj) throws EncoderException {
        if (obj instanceof String) {
            return c((String) obj);
        }
        throw new EncoderException("BeiderMorseEncoder encode parameter is not of type String");
    }

    public void f(boolean z10) {
        this.f94549a = new d(this.f94549a.f(), this.f94549a.g(), z10, this.f94549a.e());
    }

    public void g(int i10) {
        this.f94549a = new d(this.f94549a.f(), this.f94549a.g(), this.f94549a.h(), i10);
    }

    public void h(NameType nameType) {
        this.f94549a = new d(nameType, this.f94549a.g(), this.f94549a.h(), this.f94549a.e());
    }

    public void i(RuleType ruleType) {
        this.f94549a = new d(this.f94549a.f(), ruleType, this.f94549a.h(), this.f94549a.e());
    }
}
