package androidx.versionedparcelable;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcelable;
import androidx.annotation.RestrictTo;
import androidx.versionedparcelable.VersionedParcel;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.nio.charset.Charset;
import java.util.Set;
import um.c;

@RestrictTo({RestrictTo.Scope.LIBRARY})
class d extends VersionedParcel {
    private static final Charset C = Charset.forName(c.f98361c);
    private static final int D = 0;
    private static final int E = 1;
    private static final int F = 2;
    private static final int G = 3;
    private static final int H = 4;
    private static final int I = 5;
    private static final int J = 6;
    private static final int K = 7;
    private static final int L = 8;
    private static final int M = 9;
    private static final int N = 10;
    private static final int O = 11;
    private static final int P = 12;
    private static final int Q = 13;
    private static final int R = 14;
    private int A;
    int B;

    /* renamed from: t  reason: collision with root package name */
    private final DataInputStream f14988t;

    /* renamed from: u  reason: collision with root package name */
    private final DataOutputStream f14989u;

    /* renamed from: v  reason: collision with root package name */
    private DataInputStream f14990v;

    /* renamed from: w  reason: collision with root package name */
    private DataOutputStream f14991w;

    /* renamed from: x  reason: collision with root package name */
    private b f14992x;

    /* renamed from: y  reason: collision with root package name */
    private boolean f14993y;

    /* renamed from: z  reason: collision with root package name */
    int f14994z;

    class a extends FilterInputStream {
        a(InputStream inputStream) {
            super(inputStream);
        }

        public int read() throws IOException {
            d dVar = d.this;
            int i10 = dVar.B;
            if (i10 == -1 || dVar.f14994z < i10) {
                int read = super.read();
                d.this.f14994z++;
                return read;
            }
            throw new IOException();
        }

        public int read(byte[] bArr, int i10, int i11) throws IOException {
            d dVar = d.this;
            int i12 = dVar.B;
            if (i12 == -1 || dVar.f14994z < i12) {
                int read = super.read(bArr, i10, i11);
                if (read > 0) {
                    d.this.f14994z += read;
                }
                return read;
            }
            throw new IOException();
        }

        public long skip(long j10) throws IOException {
            d dVar = d.this;
            int i10 = dVar.B;
            if (i10 == -1 || dVar.f14994z < i10) {
                long skip = super.skip(j10);
                if (skip > 0) {
                    d.this.f14994z += (int) skip;
                }
                return skip;
            }
            throw new IOException();
        }
    }

    private static class b {

        /* renamed from: a  reason: collision with root package name */
        final ByteArrayOutputStream f14996a;

        /* renamed from: b  reason: collision with root package name */
        final DataOutputStream f14997b;

        /* renamed from: c  reason: collision with root package name */
        private final int f14998c;

        /* renamed from: d  reason: collision with root package name */
        private final DataOutputStream f14999d;

        b(int i10, DataOutputStream dataOutputStream) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            this.f14996a = byteArrayOutputStream;
            this.f14997b = new DataOutputStream(byteArrayOutputStream);
            this.f14998c = i10;
            this.f14999d = dataOutputStream;
        }

        /* access modifiers changed from: package-private */
        public void a() throws IOException {
            this.f14997b.flush();
            int size = this.f14996a.size();
            this.f14999d.writeInt((this.f14998c << 16) | (size >= 65535 ? 65535 : size));
            if (size >= 65535) {
                this.f14999d.writeInt(size);
            }
            this.f14996a.writeTo(this.f14999d);
        }
    }

    public d(InputStream inputStream, OutputStream outputStream) {
        this(inputStream, outputStream, new androidx.collection.a(), new androidx.collection.a(), new androidx.collection.a());
    }

    private d(InputStream inputStream, OutputStream outputStream, androidx.collection.a<String, Method> aVar, androidx.collection.a<String, Method> aVar2, androidx.collection.a<String, Class> aVar3) {
        super(aVar, aVar2, aVar3);
        this.f14994z = 0;
        this.A = -1;
        this.B = -1;
        DataOutputStream dataOutputStream = null;
        DataInputStream dataInputStream = inputStream != null ? new DataInputStream(new a(inputStream)) : null;
        this.f14988t = dataInputStream;
        dataOutputStream = outputStream != null ? new DataOutputStream(outputStream) : dataOutputStream;
        this.f14989u = dataOutputStream;
        this.f14990v = dataInputStream;
        this.f14991w = dataOutputStream;
    }

    private void o1(int i10, String str, Bundle bundle) {
        switch (i10) {
            case 0:
                bundle.putParcelable(str, (Parcelable) null);
                return;
            case 1:
            case 2:
                bundle.putBundle(str, p());
                return;
            case 3:
                bundle.putString(str, c0());
                return;
            case 4:
                bundle.putStringArray(str, (String[]) j(new String[0]));
                return;
            case 5:
                bundle.putBoolean(str, l());
                return;
            case 6:
                bundle.putBooleanArray(str, n());
                return;
            case 7:
                bundle.putDouble(str, y());
                return;
            case 8:
                bundle.putDoubleArray(str, A());
                return;
            case 9:
                bundle.putInt(str, L());
                return;
            case 10:
                bundle.putIntArray(str, N());
                return;
            case 11:
                bundle.putLong(str, Q());
                return;
            case 12:
                bundle.putLongArray(str, S());
                return;
            case 13:
                bundle.putFloat(str, G());
                return;
            case 14:
                bundle.putFloatArray(str, I());
                return;
            default:
                throw new RuntimeException("Unknown type " + i10);
        }
    }

    private void p1(Object obj) {
        int intValue;
        if (obj == null) {
            intValue = 0;
        } else if (obj instanceof Bundle) {
            L0(1);
            q0((Bundle) obj);
            return;
        } else if (obj instanceof String) {
            L0(3);
            e1((String) obj);
            return;
        } else if (obj instanceof String[]) {
            L0(4);
            k0((String[]) obj);
            return;
        } else if (obj instanceof Boolean) {
            L0(5);
            m0(((Boolean) obj).booleanValue());
            return;
        } else if (obj instanceof boolean[]) {
            L0(6);
            o0((boolean[]) obj);
            return;
        } else if (obj instanceof Double) {
            L0(7);
            C0(((Double) obj).doubleValue());
            return;
        } else if (obj instanceof double[]) {
            L0(8);
            E0((double[]) obj);
            return;
        } else if (obj instanceof Integer) {
            L0(9);
            intValue = ((Integer) obj).intValue();
        } else if (obj instanceof int[]) {
            L0(10);
            N0((int[]) obj);
            return;
        } else if (obj instanceof Long) {
            L0(11);
            Q0(((Long) obj).longValue());
            return;
        } else if (obj instanceof long[]) {
            L0(12);
            S0((long[]) obj);
            return;
        } else if (obj instanceof Float) {
            L0(13);
            H0(((Float) obj).floatValue());
            return;
        } else if (obj instanceof float[]) {
            L0(14);
            J0((float[]) obj);
            return;
        } else {
            throw new IllegalArgumentException("Unsupported type " + obj.getClass());
        }
        L0(intValue);
    }

    public void C0(double d10) {
        try {
            this.f14991w.writeDouble(d10);
        } catch (IOException e10) {
            throw new VersionedParcel.ParcelException(e10);
        }
    }

    public boolean F(int i10) {
        while (true) {
            try {
                int i11 = this.A;
                if (i11 == i10) {
                    return true;
                }
                if (String.valueOf(i11).compareTo(String.valueOf(i10)) > 0) {
                    return false;
                }
                int i12 = this.f14994z;
                int i13 = this.B;
                if (i12 < i13) {
                    this.f14988t.skip((long) (i13 - i12));
                }
                this.B = -1;
                int readInt = this.f14988t.readInt();
                this.f14994z = 0;
                int i14 = readInt & 65535;
                if (i14 == 65535) {
                    i14 = this.f14988t.readInt();
                }
                this.A = (readInt >> 16) & 65535;
                this.B = i14;
            } catch (IOException unused) {
                return false;
            }
        }
    }

    public float G() {
        try {
            return this.f14990v.readFloat();
        } catch (IOException e10) {
            throw new VersionedParcel.ParcelException(e10);
        }
    }

    public void H0(float f10) {
        try {
            this.f14991w.writeFloat(f10);
        } catch (IOException e10) {
            throw new VersionedParcel.ParcelException(e10);
        }
    }

    public int L() {
        try {
            return this.f14990v.readInt();
        } catch (IOException e10) {
            throw new VersionedParcel.ParcelException(e10);
        }
    }

    public void L0(int i10) {
        try {
            this.f14991w.writeInt(i10);
        } catch (IOException e10) {
            throw new VersionedParcel.ParcelException(e10);
        }
    }

    public long Q() {
        try {
            return this.f14990v.readLong();
        } catch (IOException e10) {
            throw new VersionedParcel.ParcelException(e10);
        }
    }

    public void Q0(long j10) {
        try {
            this.f14991w.writeLong(j10);
        } catch (IOException e10) {
            throw new VersionedParcel.ParcelException(e10);
        }
    }

    public <T extends Parcelable> T V() {
        return null;
    }

    public void W0(Parcelable parcelable) {
        if (!this.f14993y) {
            throw new RuntimeException("Parcelables cannot be written to an OutputStream");
        }
    }

    public void a() {
        b bVar = this.f14992x;
        if (bVar != null) {
            try {
                if (bVar.f14996a.size() != 0) {
                    this.f14992x.a();
                }
                this.f14992x = null;
            } catch (IOException e10) {
                throw new VersionedParcel.ParcelException(e10);
            }
        }
    }

    /* access modifiers changed from: protected */
    public VersionedParcel c() {
        return new d(this.f14990v, this.f14991w, this.f14976a, this.f14977b, this.f14978c);
    }

    public String c0() {
        try {
            int readInt = this.f14990v.readInt();
            if (readInt <= 0) {
                return null;
            }
            byte[] bArr = new byte[readInt];
            this.f14990v.readFully(bArr);
            return new String(bArr, C);
        } catch (IOException e10) {
            throw new VersionedParcel.ParcelException(e10);
        }
    }

    public IBinder e0() {
        return null;
    }

    public void e1(String str) {
        if (str != null) {
            try {
                byte[] bytes = str.getBytes(C);
                this.f14991w.writeInt(bytes.length);
                this.f14991w.write(bytes);
            } catch (IOException e10) {
                throw new VersionedParcel.ParcelException(e10);
            }
        } else {
            this.f14991w.writeInt(-1);
        }
    }

    public void g1(IBinder iBinder) {
        if (!this.f14993y) {
            throw new RuntimeException("Binders cannot be written to an OutputStream");
        }
    }

    public boolean i() {
        return true;
    }

    public void i0(int i10) {
        a();
        b bVar = new b(i10, this.f14989u);
        this.f14992x = bVar;
        this.f14991w = bVar.f14997b;
    }

    public void i1(IInterface iInterface) {
        if (!this.f14993y) {
            throw new RuntimeException("Binders cannot be written to an OutputStream");
        }
    }

    public void j0(boolean z10, boolean z11) {
        if (z10) {
            this.f14993y = z11;
            return;
        }
        throw new RuntimeException("Serialization of this object is not allowed");
    }

    public boolean l() {
        try {
            return this.f14990v.readBoolean();
        } catch (IOException e10) {
            throw new VersionedParcel.ParcelException(e10);
        }
    }

    public void m0(boolean z10) {
        try {
            this.f14991w.writeBoolean(z10);
        } catch (IOException e10) {
            throw new VersionedParcel.ParcelException(e10);
        }
    }

    public Bundle p() {
        int L2 = L();
        if (L2 < 0) {
            return null;
        }
        Bundle bundle = new Bundle();
        for (int i10 = 0; i10 < L2; i10++) {
            o1(L(), c0(), bundle);
        }
        return bundle;
    }

    public void q0(Bundle bundle) {
        if (bundle != null) {
            try {
                Set<String> keySet = bundle.keySet();
                this.f14991w.writeInt(keySet.size());
                for (String next : keySet) {
                    e1(next);
                    p1(bundle.get(next));
                }
            } catch (IOException e10) {
                throw new VersionedParcel.ParcelException(e10);
            }
        } else {
            this.f14991w.writeInt(-1);
        }
    }

    public byte[] s() {
        try {
            int readInt = this.f14990v.readInt();
            if (readInt <= 0) {
                return null;
            }
            byte[] bArr = new byte[readInt];
            this.f14990v.readFully(bArr);
            return bArr;
        } catch (IOException e10) {
            throw new VersionedParcel.ParcelException(e10);
        }
    }

    public void t0(byte[] bArr) {
        if (bArr != null) {
            try {
                this.f14991w.writeInt(bArr.length);
                this.f14991w.write(bArr);
            } catch (IOException e10) {
                throw new VersionedParcel.ParcelException(e10);
            }
        } else {
            this.f14991w.writeInt(-1);
        }
    }

    /* access modifiers changed from: protected */
    public CharSequence v() {
        return null;
    }

    public void v0(byte[] bArr, int i10, int i11) {
        if (bArr != null) {
            try {
                this.f14991w.writeInt(i11);
                this.f14991w.write(bArr, i10, i11);
            } catch (IOException e10) {
                throw new VersionedParcel.ParcelException(e10);
            }
        } else {
            this.f14991w.writeInt(-1);
        }
    }

    public double y() {
        try {
            return this.f14990v.readDouble();
        } catch (IOException e10) {
            throw new VersionedParcel.ParcelException(e10);
        }
    }

    /* access modifiers changed from: protected */
    public void y0(CharSequence charSequence) {
        if (!this.f14993y) {
            throw new RuntimeException("CharSequence cannot be written to an OutputStream");
        }
    }
}
