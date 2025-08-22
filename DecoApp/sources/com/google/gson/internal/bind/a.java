package com.google.gson.internal.bind;

import com.google.gson.f;
import com.google.gson.i;
import com.google.gson.j;
import com.google.gson.k;
import com.google.gson.m;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import java.io.Reader;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;

public final class a extends com.google.gson.stream.a {

    /* renamed from: i1  reason: collision with root package name */
    private static final Reader f26227i1 = new C0272a();

    /* renamed from: v1  reason: collision with root package name */
    private static final Object f26228v1 = new Object();
    private Object[] X = new Object[32];
    private int Y = 0;
    private String[] Z = new String[32];

    /* renamed from: b1  reason: collision with root package name */
    private int[] f26229b1 = new int[32];

    /* renamed from: com.google.gson.internal.bind.a$a  reason: collision with other inner class name */
    class C0272a extends Reader {
        C0272a() {
        }

        public void close() throws IOException {
            throw new AssertionError();
        }

        public int read(char[] cArr, int i10, int i11) throws IOException {
            throw new AssertionError();
        }
    }

    public a(i iVar) {
        super(f26227i1);
        L1(iVar);
    }

    private void L1(Object obj) {
        int i10 = this.Y;
        Object[] objArr = this.X;
        if (i10 == objArr.length) {
            int i11 = i10 * 2;
            this.X = Arrays.copyOf(objArr, i11);
            this.f26229b1 = Arrays.copyOf(this.f26229b1, i11);
            this.Z = (String[]) Arrays.copyOf(this.Z, i11);
        }
        Object[] objArr2 = this.X;
        int i12 = this.Y;
        this.Y = i12 + 1;
        objArr2[i12] = obj;
    }

    private void l1(JsonToken jsonToken) throws IOException {
        if (P() != jsonToken) {
            throw new IllegalStateException("Expected " + jsonToken + " but was " + P() + y());
        }
    }

    private Object v1() {
        return this.X[this.Y - 1];
    }

    private Object x1() {
        Object[] objArr = this.X;
        int i10 = this.Y - 1;
        this.Y = i10;
        Object obj = objArr[i10];
        objArr[i10] = null;
        return obj;
    }

    private String y() {
        return " at path " + getPath();
    }

    public double A() throws IOException {
        JsonToken P = P();
        JsonToken jsonToken = JsonToken.NUMBER;
        if (P == jsonToken || P == JsonToken.STRING) {
            double m10 = ((m) v1()).m();
            if (r() || (!Double.isNaN(m10) && !Double.isInfinite(m10))) {
                x1();
                int i10 = this.Y;
                if (i10 > 0) {
                    int[] iArr = this.f26229b1;
                    int i11 = i10 - 1;
                    iArr[i11] = iArr[i11] + 1;
                }
                return m10;
            }
            throw new NumberFormatException("JSON forbids NaN and infinities: " + m10);
        }
        throw new IllegalStateException("Expected " + jsonToken + " but was " + P + y());
    }

    public int B() throws IOException {
        JsonToken P = P();
        JsonToken jsonToken = JsonToken.NUMBER;
        if (P == jsonToken || P == JsonToken.STRING) {
            int o10 = ((m) v1()).o();
            x1();
            int i10 = this.Y;
            if (i10 > 0) {
                int[] iArr = this.f26229b1;
                int i11 = i10 - 1;
                iArr[i11] = iArr[i11] + 1;
            }
            return o10;
        }
        throw new IllegalStateException("Expected " + jsonToken + " but was " + P + y());
    }

    public long C() throws IOException {
        JsonToken P = P();
        JsonToken jsonToken = JsonToken.NUMBER;
        if (P == jsonToken || P == JsonToken.STRING) {
            long v10 = ((m) v1()).v();
            x1();
            int i10 = this.Y;
            if (i10 > 0) {
                int[] iArr = this.f26229b1;
                int i11 = i10 - 1;
                iArr[i11] = iArr[i11] + 1;
            }
            return v10;
        }
        throw new IllegalStateException("Expected " + jsonToken + " but was " + P + y());
    }

    public String D() throws IOException {
        l1(JsonToken.NAME);
        Map.Entry entry = (Map.Entry) ((Iterator) v1()).next();
        String str = (String) entry.getKey();
        this.Z[this.Y - 1] = str;
        L1(entry.getValue());
        return str;
    }

    public void H1() throws IOException {
        l1(JsonToken.NAME);
        Map.Entry entry = (Map.Entry) ((Iterator) v1()).next();
        L1(entry.getValue());
        L1(new m((String) entry.getKey()));
    }

    public void I() throws IOException {
        l1(JsonToken.NULL);
        x1();
        int i10 = this.Y;
        if (i10 > 0) {
            int[] iArr = this.f26229b1;
            int i11 = i10 - 1;
            iArr[i11] = iArr[i11] + 1;
        }
    }

    public String N() throws IOException {
        JsonToken P = P();
        JsonToken jsonToken = JsonToken.STRING;
        if (P == jsonToken || P == JsonToken.NUMBER) {
            String G = ((m) x1()).G();
            int i10 = this.Y;
            if (i10 > 0) {
                int[] iArr = this.f26229b1;
                int i11 = i10 - 1;
                iArr[i11] = iArr[i11] + 1;
            }
            return G;
        }
        throw new IllegalStateException("Expected " + jsonToken + " but was " + P + y());
    }

    public JsonToken P() throws IOException {
        if (this.Y == 0) {
            return JsonToken.END_DOCUMENT;
        }
        Object v12 = v1();
        if (v12 instanceof Iterator) {
            boolean z10 = this.X[this.Y - 2] instanceof k;
            Iterator it2 = (Iterator) v12;
            if (!it2.hasNext()) {
                return z10 ? JsonToken.END_OBJECT : JsonToken.END_ARRAY;
            }
            if (z10) {
                return JsonToken.NAME;
            }
            L1(it2.next());
            return P();
        } else if (v12 instanceof k) {
            return JsonToken.BEGIN_OBJECT;
        } else {
            if (v12 instanceof f) {
                return JsonToken.BEGIN_ARRAY;
            }
            if (v12 instanceof m) {
                m mVar = (m) v12;
                if (mVar.W()) {
                    return JsonToken.STRING;
                }
                if (mVar.S()) {
                    return JsonToken.BOOLEAN;
                }
                if (mVar.V()) {
                    return JsonToken.NUMBER;
                }
                throw new AssertionError();
            } else if (v12 instanceof j) {
                return JsonToken.NULL;
            } else {
                if (v12 == f26228v1) {
                    throw new IllegalStateException("JsonReader is closed");
                }
                throw new AssertionError();
            }
        }
    }

    public void a() throws IOException {
        l1(JsonToken.BEGIN_ARRAY);
        L1(((f) v1()).iterator());
        this.f26229b1[this.Y - 1] = 0;
    }

    public void a1() throws IOException {
        if (P() == JsonToken.NAME) {
            D();
            this.Z[this.Y - 2] = "null";
        } else {
            x1();
            int i10 = this.Y;
            if (i10 > 0) {
                this.Z[i10 - 1] = "null";
            }
        }
        int i11 = this.Y;
        if (i11 > 0) {
            int[] iArr = this.f26229b1;
            int i12 = i11 - 1;
            iArr[i12] = iArr[i12] + 1;
        }
    }

    public void c() throws IOException {
        l1(JsonToken.BEGIN_OBJECT);
        L1(((k) v1()).Y().iterator());
    }

    public void close() throws IOException {
        this.X = new Object[]{f26228v1};
        this.Y = 1;
    }

    public String getPath() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append('$');
        int i10 = 0;
        while (i10 < this.Y) {
            Object[] objArr = this.X;
            Object obj = objArr[i10];
            if (obj instanceof f) {
                i10++;
                if (objArr[i10] instanceof Iterator) {
                    sb2.append('[');
                    sb2.append(this.f26229b1[i10]);
                    sb2.append(']');
                }
            } else if (obj instanceof k) {
                i10++;
                if (objArr[i10] instanceof Iterator) {
                    sb2.append('.');
                    String str = this.Z[i10];
                    if (str != null) {
                        sb2.append(str);
                    }
                }
            }
            i10++;
        }
        return sb2.toString();
    }

    public void j() throws IOException {
        l1(JsonToken.END_ARRAY);
        x1();
        x1();
        int i10 = this.Y;
        if (i10 > 0) {
            int[] iArr = this.f26229b1;
            int i11 = i10 - 1;
            iArr[i11] = iArr[i11] + 1;
        }
    }

    public void l() throws IOException {
        l1(JsonToken.END_OBJECT);
        x1();
        x1();
        int i10 = this.Y;
        if (i10 > 0) {
            int[] iArr = this.f26229b1;
            int i11 = i10 - 1;
            iArr[i11] = iArr[i11] + 1;
        }
    }

    public boolean q() throws IOException {
        JsonToken P = P();
        return (P == JsonToken.END_OBJECT || P == JsonToken.END_ARRAY) ? false : true;
    }

    public String toString() {
        return a.class.getSimpleName();
    }

    public boolean z() throws IOException {
        l1(JsonToken.BOOLEAN);
        boolean f10 = ((m) x1()).f();
        int i10 = this.Y;
        if (i10 > 0) {
            int[] iArr = this.f26229b1;
            int i11 = i10 - 1;
            iArr[i11] = iArr[i11] + 1;
        }
        return f10;
    }
}
