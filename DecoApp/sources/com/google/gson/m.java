package com.google.gson;

import com.google.gson.internal.LazilyParsedNumber;
import com.google.gson.internal.a;
import java.math.BigDecimal;
import java.math.BigInteger;

public final class m extends i {

    /* renamed from: a  reason: collision with root package name */
    private final Object f26252a;

    public m(Boolean bool) {
        this.f26252a = a.b(bool);
    }

    public m(Character ch2) {
        this.f26252a = ((Character) a.b(ch2)).toString();
    }

    public m(Number number) {
        this.f26252a = a.b(number);
    }

    public m(String str) {
        this.f26252a = a.b(str);
    }

    private static boolean T(m mVar) {
        Object obj = mVar.f26252a;
        if (!(obj instanceof Number)) {
            return false;
        }
        Number number = (Number) obj;
        return (number instanceof BigInteger) || (number instanceof Long) || (number instanceof Integer) || (number instanceof Short) || (number instanceof Byte);
    }

    public short E() {
        return V() ? w().shortValue() : Short.parseShort(G());
    }

    public String G() {
        return V() ? w().toString() : S() ? ((Boolean) this.f26252a).toString() : (String) this.f26252a;
    }

    /* renamed from: Q */
    public m b() {
        return this;
    }

    public boolean S() {
        return this.f26252a instanceof Boolean;
    }

    public boolean V() {
        return this.f26252a instanceof Number;
    }

    public boolean W() {
        return this.f26252a instanceof String;
    }

    public BigDecimal c() {
        Object obj = this.f26252a;
        return obj instanceof BigDecimal ? (BigDecimal) obj : new BigDecimal(this.f26252a.toString());
    }

    public BigInteger d() {
        Object obj = this.f26252a;
        return obj instanceof BigInteger ? (BigInteger) obj : new BigInteger(this.f26252a.toString());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || m.class != obj.getClass()) {
            return false;
        }
        m mVar = (m) obj;
        if (this.f26252a == null) {
            return mVar.f26252a == null;
        }
        if (T(this) && T(mVar)) {
            return w().longValue() == mVar.w().longValue();
        }
        Object obj2 = this.f26252a;
        if (!(obj2 instanceof Number) || !(mVar.f26252a instanceof Number)) {
            return obj2.equals(mVar.f26252a);
        }
        double doubleValue = w().doubleValue();
        double doubleValue2 = mVar.w().doubleValue();
        if (doubleValue != doubleValue2) {
            return Double.isNaN(doubleValue) && Double.isNaN(doubleValue2);
        }
        return true;
    }

    public boolean f() {
        return S() ? ((Boolean) this.f26252a).booleanValue() : Boolean.parseBoolean(G());
    }

    public int hashCode() {
        long doubleToLongBits;
        if (this.f26252a == null) {
            return 31;
        }
        if (T(this)) {
            doubleToLongBits = w().longValue();
        } else {
            Object obj = this.f26252a;
            if (!(obj instanceof Number)) {
                return obj.hashCode();
            }
            doubleToLongBits = Double.doubleToLongBits(w().doubleValue());
        }
        return (int) ((doubleToLongBits >>> 32) ^ doubleToLongBits);
    }

    public byte i() {
        return V() ? w().byteValue() : Byte.parseByte(G());
    }

    public char k() {
        return G().charAt(0);
    }

    public double m() {
        return V() ? w().doubleValue() : Double.parseDouble(G());
    }

    public float n() {
        return V() ? w().floatValue() : Float.parseFloat(G());
    }

    public int o() {
        return V() ? w().intValue() : Integer.parseInt(G());
    }

    public long v() {
        return V() ? w().longValue() : Long.parseLong(G());
    }

    public Number w() {
        Object obj = this.f26252a;
        return obj instanceof String ? new LazilyParsedNumber((String) obj) : (Number) obj;
    }
}
