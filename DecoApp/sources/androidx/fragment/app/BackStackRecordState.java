package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.fragment.app.f0;
import androidx.lifecycle.Lifecycle;
import java.util.ArrayList;
import java.util.Map;

@SuppressLint({"BanParcelableUsage"})
final class BackStackRecordState implements Parcelable {
    public static final Parcelable.Creator<BackStackRecordState> CREATOR = new a();

    /* renamed from: o  reason: collision with root package name */
    private static final String f11424o = "FragmentManager";

    /* renamed from: a  reason: collision with root package name */
    final int[] f11425a;

    /* renamed from: b  reason: collision with root package name */
    final ArrayList<String> f11426b;

    /* renamed from: c  reason: collision with root package name */
    final int[] f11427c;

    /* renamed from: d  reason: collision with root package name */
    final int[] f11428d;

    /* renamed from: e  reason: collision with root package name */
    final int f11429e;

    /* renamed from: f  reason: collision with root package name */
    final String f11430f;

    /* renamed from: g  reason: collision with root package name */
    final int f11431g;

    /* renamed from: h  reason: collision with root package name */
    final int f11432h;

    /* renamed from: i  reason: collision with root package name */
    final CharSequence f11433i;

    /* renamed from: j  reason: collision with root package name */
    final int f11434j;

    /* renamed from: k  reason: collision with root package name */
    final CharSequence f11435k;

    /* renamed from: l  reason: collision with root package name */
    final ArrayList<String> f11436l;

    /* renamed from: m  reason: collision with root package name */
    final ArrayList<String> f11437m;

    /* renamed from: n  reason: collision with root package name */
    final boolean f11438n;

    class a implements Parcelable.Creator<BackStackRecordState> {
        a() {
        }

        /* renamed from: a */
        public BackStackRecordState createFromParcel(Parcel parcel) {
            return new BackStackRecordState(parcel);
        }

        /* renamed from: b */
        public BackStackRecordState[] newArray(int i10) {
            return new BackStackRecordState[i10];
        }
    }

    BackStackRecordState(Parcel parcel) {
        this.f11425a = parcel.createIntArray();
        this.f11426b = parcel.createStringArrayList();
        this.f11427c = parcel.createIntArray();
        this.f11428d = parcel.createIntArray();
        this.f11429e = parcel.readInt();
        this.f11430f = parcel.readString();
        this.f11431g = parcel.readInt();
        this.f11432h = parcel.readInt();
        this.f11433i = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f11434j = parcel.readInt();
        this.f11435k = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f11436l = parcel.createStringArrayList();
        this.f11437m = parcel.createStringArrayList();
        this.f11438n = parcel.readInt() != 0;
    }

    BackStackRecordState(a aVar) {
        int size = aVar.f11716c.size();
        this.f11425a = new int[(size * 6)];
        if (aVar.f11722i) {
            this.f11426b = new ArrayList<>(size);
            this.f11427c = new int[size];
            this.f11428d = new int[size];
            int i10 = 0;
            int i11 = 0;
            while (i10 < size) {
                f0.a aVar2 = aVar.f11716c.get(i10);
                int i12 = i11 + 1;
                this.f11425a[i11] = aVar2.f11733a;
                ArrayList<String> arrayList = this.f11426b;
                Fragment fragment = aVar2.f11734b;
                arrayList.add(fragment != null ? fragment.mWho : null);
                int[] iArr = this.f11425a;
                int i13 = i12 + 1;
                iArr[i12] = aVar2.f11735c;
                int i14 = i13 + 1;
                iArr[i13] = aVar2.f11736d;
                int i15 = i14 + 1;
                iArr[i14] = aVar2.f11737e;
                int i16 = i15 + 1;
                iArr[i15] = aVar2.f11738f;
                iArr[i16] = aVar2.f11739g;
                this.f11427c[i10] = aVar2.f11740h.ordinal();
                this.f11428d[i10] = aVar2.f11741i.ordinal();
                i10++;
                i11 = i16 + 1;
            }
            this.f11429e = aVar.f11721h;
            this.f11430f = aVar.f11724k;
            this.f11431g = aVar.P;
            this.f11432h = aVar.f11725l;
            this.f11433i = aVar.f11726m;
            this.f11434j = aVar.f11727n;
            this.f11435k = aVar.f11728o;
            this.f11436l = aVar.f11729p;
            this.f11437m = aVar.f11730q;
            this.f11438n = aVar.f11731r;
            return;
        }
        throw new IllegalStateException("Not on back stack");
    }

    private void b(@NonNull a aVar) {
        int i10 = 0;
        int i11 = 0;
        while (true) {
            boolean z10 = true;
            if (i10 < this.f11425a.length) {
                f0.a aVar2 = new f0.a();
                int i12 = i10 + 1;
                aVar2.f11733a = this.f11425a[i10];
                if (FragmentManager.W0(2)) {
                    Log.v("FragmentManager", "Instantiate " + aVar + " op #" + i11 + " base fragment #" + this.f11425a[i12]);
                }
                aVar2.f11740h = Lifecycle.State.values()[this.f11427c[i11]];
                aVar2.f11741i = Lifecycle.State.values()[this.f11428d[i11]];
                int[] iArr = this.f11425a;
                int i13 = i12 + 1;
                if (iArr[i12] == 0) {
                    z10 = false;
                }
                aVar2.f11735c = z10;
                int i14 = i13 + 1;
                int i15 = iArr[i13];
                aVar2.f11736d = i15;
                int i16 = i14 + 1;
                int i17 = iArr[i14];
                aVar2.f11737e = i17;
                int i18 = i16 + 1;
                int i19 = iArr[i16];
                aVar2.f11738f = i19;
                int i20 = iArr[i18];
                aVar2.f11739g = i20;
                aVar.f11717d = i15;
                aVar.f11718e = i17;
                aVar.f11719f = i19;
                aVar.f11720g = i20;
                aVar.m(aVar2);
                i11++;
                i10 = i18 + 1;
            } else {
                aVar.f11721h = this.f11429e;
                aVar.f11724k = this.f11430f;
                aVar.f11722i = true;
                aVar.f11725l = this.f11432h;
                aVar.f11726m = this.f11433i;
                aVar.f11727n = this.f11434j;
                aVar.f11728o = this.f11435k;
                aVar.f11729p = this.f11436l;
                aVar.f11730q = this.f11437m;
                aVar.f11731r = this.f11438n;
                return;
            }
        }
    }

    @NonNull
    public a c(@NonNull FragmentManager fragmentManager) {
        a aVar = new a(fragmentManager);
        b(aVar);
        aVar.P = this.f11431g;
        for (int i10 = 0; i10 < this.f11426b.size(); i10++) {
            String str = this.f11426b.get(i10);
            if (str != null) {
                aVar.f11716c.get(i10).f11734b = fragmentManager.o0(str);
            }
        }
        aVar.U(1);
        return aVar;
    }

    @NonNull
    public a d(@NonNull FragmentManager fragmentManager, @NonNull Map<String, Fragment> map) {
        a aVar = new a(fragmentManager);
        b(aVar);
        for (int i10 = 0; i10 < this.f11426b.size(); i10++) {
            String str = this.f11426b.get(i10);
            if (str != null) {
                Fragment fragment = map.get(str);
                if (fragment != null) {
                    aVar.f11716c.get(i10).f11734b = fragment;
                } else {
                    throw new IllegalStateException("Restoring FragmentTransaction " + this.f11430f + " failed due to missing saved state for Fragment (" + str + ")");
                }
            }
        }
        return aVar;
    }

    public int describeContents() {
        return 0;
    }

    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeIntArray(this.f11425a);
        parcel.writeStringList(this.f11426b);
        parcel.writeIntArray(this.f11427c);
        parcel.writeIntArray(this.f11428d);
        parcel.writeInt(this.f11429e);
        parcel.writeString(this.f11430f);
        parcel.writeInt(this.f11431g);
        parcel.writeInt(this.f11432h);
        TextUtils.writeToParcel(this.f11433i, parcel, 0);
        parcel.writeInt(this.f11434j);
        TextUtils.writeToParcel(this.f11435k, parcel, 0);
        parcel.writeStringList(this.f11436l);
        parcel.writeStringList(this.f11437m);
        parcel.writeInt(this.f11438n ? 1 : 0);
    }
}
