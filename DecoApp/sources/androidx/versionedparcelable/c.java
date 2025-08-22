package androidx.versionedparcelable;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseIntArray;
import androidx.annotation.RestrictTo;
import androidx.collection.a;
import java.lang.reflect.Method;

@RestrictTo({RestrictTo.Scope.LIBRARY})
class c extends VersionedParcel {
    private static final boolean B = false;
    private static final String C = "VersionedParcelParcel";
    private int A;

    /* renamed from: t  reason: collision with root package name */
    private final SparseIntArray f14981t;

    /* renamed from: u  reason: collision with root package name */
    private final Parcel f14982u;

    /* renamed from: v  reason: collision with root package name */
    private final int f14983v;

    /* renamed from: w  reason: collision with root package name */
    private final int f14984w;

    /* renamed from: x  reason: collision with root package name */
    private final String f14985x;

    /* renamed from: y  reason: collision with root package name */
    private int f14986y;

    /* renamed from: z  reason: collision with root package name */
    private int f14987z;

    c(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new a(), new a(), new a());
    }

    private c(Parcel parcel, int i10, int i11, String str, a<String, Method> aVar, a<String, Method> aVar2, a<String, Class> aVar3) {
        super(aVar, aVar2, aVar3);
        this.f14981t = new SparseIntArray();
        this.f14986y = -1;
        this.A = -1;
        this.f14982u = parcel;
        this.f14983v = i10;
        this.f14984w = i11;
        this.f14987z = i10;
        this.f14985x = str;
    }

    public void C0(double d10) {
        this.f14982u.writeDouble(d10);
    }

    public boolean F(int i10) {
        while (this.f14987z < this.f14984w) {
            int i11 = this.A;
            if (i11 == i10) {
                return true;
            }
            if (String.valueOf(i11).compareTo(String.valueOf(i10)) > 0) {
                return false;
            }
            this.f14982u.setDataPosition(this.f14987z);
            int readInt = this.f14982u.readInt();
            this.A = this.f14982u.readInt();
            this.f14987z += readInt;
        }
        return this.A == i10;
    }

    public float G() {
        return this.f14982u.readFloat();
    }

    public void H0(float f10) {
        this.f14982u.writeFloat(f10);
    }

    public int L() {
        return this.f14982u.readInt();
    }

    public void L0(int i10) {
        this.f14982u.writeInt(i10);
    }

    public long Q() {
        return this.f14982u.readLong();
    }

    public void Q0(long j10) {
        this.f14982u.writeLong(j10);
    }

    public <T extends Parcelable> T V() {
        return this.f14982u.readParcelable(getClass().getClassLoader());
    }

    public void W0(Parcelable parcelable) {
        this.f14982u.writeParcelable(parcelable, 0);
    }

    public void a() {
        int i10 = this.f14986y;
        if (i10 >= 0) {
            int i11 = this.f14981t.get(i10);
            int dataPosition = this.f14982u.dataPosition();
            this.f14982u.setDataPosition(i11);
            this.f14982u.writeInt(dataPosition - i11);
            this.f14982u.setDataPosition(dataPosition);
        }
    }

    /* access modifiers changed from: protected */
    public VersionedParcel c() {
        Parcel parcel = this.f14982u;
        int dataPosition = parcel.dataPosition();
        int i10 = this.f14987z;
        if (i10 == this.f14983v) {
            i10 = this.f14984w;
        }
        int i11 = i10;
        return new c(parcel, dataPosition, i11, this.f14985x + "  ", this.f14976a, this.f14977b, this.f14978c);
    }

    public String c0() {
        return this.f14982u.readString();
    }

    public IBinder e0() {
        return this.f14982u.readStrongBinder();
    }

    public void e1(String str) {
        this.f14982u.writeString(str);
    }

    public void g1(IBinder iBinder) {
        this.f14982u.writeStrongBinder(iBinder);
    }

    public void i0(int i10) {
        a();
        this.f14986y = i10;
        this.f14981t.put(i10, this.f14982u.dataPosition());
        L0(0);
        L0(i10);
    }

    public void i1(IInterface iInterface) {
        this.f14982u.writeStrongInterface(iInterface);
    }

    public boolean l() {
        return this.f14982u.readInt() != 0;
    }

    public void m0(boolean z10) {
        this.f14982u.writeInt(z10 ? 1 : 0);
    }

    public Bundle p() {
        return this.f14982u.readBundle(getClass().getClassLoader());
    }

    public void q0(Bundle bundle) {
        this.f14982u.writeBundle(bundle);
    }

    public byte[] s() {
        int readInt = this.f14982u.readInt();
        if (readInt < 0) {
            return null;
        }
        byte[] bArr = new byte[readInt];
        this.f14982u.readByteArray(bArr);
        return bArr;
    }

    public void t0(byte[] bArr) {
        if (bArr != null) {
            this.f14982u.writeInt(bArr.length);
            this.f14982u.writeByteArray(bArr);
            return;
        }
        this.f14982u.writeInt(-1);
    }

    /* access modifiers changed from: protected */
    public CharSequence v() {
        return (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(this.f14982u);
    }

    public void v0(byte[] bArr, int i10, int i11) {
        if (bArr != null) {
            this.f14982u.writeInt(bArr.length);
            this.f14982u.writeByteArray(bArr, i10, i11);
            return;
        }
        this.f14982u.writeInt(-1);
    }

    public double y() {
        return this.f14982u.readDouble();
    }

    /* access modifiers changed from: protected */
    public void y0(CharSequence charSequence) {
        TextUtils.writeToParcel(charSequence, this.f14982u, 0);
    }
}
