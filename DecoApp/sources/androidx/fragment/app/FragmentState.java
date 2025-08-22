package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;

@SuppressLint({"BanParcelableUsage"})
final class FragmentState implements Parcelable {
    public static final Parcelable.Creator<FragmentState> CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    final String f11564a;

    /* renamed from: b  reason: collision with root package name */
    final String f11565b;

    /* renamed from: c  reason: collision with root package name */
    final boolean f11566c;

    /* renamed from: d  reason: collision with root package name */
    final int f11567d;

    /* renamed from: e  reason: collision with root package name */
    final int f11568e;

    /* renamed from: f  reason: collision with root package name */
    final String f11569f;

    /* renamed from: g  reason: collision with root package name */
    final boolean f11570g;

    /* renamed from: h  reason: collision with root package name */
    final boolean f11571h;

    /* renamed from: i  reason: collision with root package name */
    final boolean f11572i;

    /* renamed from: j  reason: collision with root package name */
    final Bundle f11573j;

    /* renamed from: k  reason: collision with root package name */
    final boolean f11574k;

    /* renamed from: l  reason: collision with root package name */
    final int f11575l;

    /* renamed from: m  reason: collision with root package name */
    Bundle f11576m;

    class a implements Parcelable.Creator<FragmentState> {
        a() {
        }

        /* renamed from: a */
        public FragmentState createFromParcel(Parcel parcel) {
            return new FragmentState(parcel);
        }

        /* renamed from: b */
        public FragmentState[] newArray(int i10) {
            return new FragmentState[i10];
        }
    }

    FragmentState(Parcel parcel) {
        this.f11564a = parcel.readString();
        this.f11565b = parcel.readString();
        boolean z10 = true;
        this.f11566c = parcel.readInt() != 0;
        this.f11567d = parcel.readInt();
        this.f11568e = parcel.readInt();
        this.f11569f = parcel.readString();
        this.f11570g = parcel.readInt() != 0;
        this.f11571h = parcel.readInt() != 0;
        this.f11572i = parcel.readInt() != 0;
        this.f11573j = parcel.readBundle();
        this.f11574k = parcel.readInt() == 0 ? false : z10;
        this.f11576m = parcel.readBundle();
        this.f11575l = parcel.readInt();
    }

    FragmentState(Fragment fragment) {
        this.f11564a = fragment.getClass().getName();
        this.f11565b = fragment.mWho;
        this.f11566c = fragment.mFromLayout;
        this.f11567d = fragment.mFragmentId;
        this.f11568e = fragment.mContainerId;
        this.f11569f = fragment.mTag;
        this.f11570g = fragment.mRetainInstance;
        this.f11571h = fragment.mRemoving;
        this.f11572i = fragment.mDetached;
        this.f11573j = fragment.mArguments;
        this.f11574k = fragment.mHidden;
        this.f11575l = fragment.mMaxState.ordinal();
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public Fragment b(@NonNull j jVar, @NonNull ClassLoader classLoader) {
        Fragment a10 = jVar.a(classLoader, this.f11564a);
        Bundle bundle = this.f11573j;
        if (bundle != null) {
            bundle.setClassLoader(classLoader);
        }
        a10.setArguments(this.f11573j);
        a10.mWho = this.f11565b;
        a10.mFromLayout = this.f11566c;
        a10.mRestored = true;
        a10.mFragmentId = this.f11567d;
        a10.mContainerId = this.f11568e;
        a10.mTag = this.f11569f;
        a10.mRetainInstance = this.f11570g;
        a10.mRemoving = this.f11571h;
        a10.mDetached = this.f11572i;
        a10.mHidden = this.f11574k;
        a10.mMaxState = Lifecycle.State.values()[this.f11575l];
        Bundle bundle2 = this.f11576m;
        if (bundle2 == null) {
            bundle2 = new Bundle();
        }
        a10.mSavedFragmentState = bundle2;
        return a10;
    }

    public int describeContents() {
        return 0;
    }

    @NonNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("FragmentState{");
        sb2.append(this.f11564a);
        sb2.append(" (");
        sb2.append(this.f11565b);
        sb2.append(")}:");
        if (this.f11566c) {
            sb2.append(" fromLayout");
        }
        if (this.f11568e != 0) {
            sb2.append(" id=0x");
            sb2.append(Integer.toHexString(this.f11568e));
        }
        String str = this.f11569f;
        if (str != null && !str.isEmpty()) {
            sb2.append(" tag=");
            sb2.append(this.f11569f);
        }
        if (this.f11570g) {
            sb2.append(" retainInstance");
        }
        if (this.f11571h) {
            sb2.append(" removing");
        }
        if (this.f11572i) {
            sb2.append(" detached");
        }
        if (this.f11574k) {
            sb2.append(" hidden");
        }
        return sb2.toString();
    }

    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f11564a);
        parcel.writeString(this.f11565b);
        parcel.writeInt(this.f11566c ? 1 : 0);
        parcel.writeInt(this.f11567d);
        parcel.writeInt(this.f11568e);
        parcel.writeString(this.f11569f);
        parcel.writeInt(this.f11570g ? 1 : 0);
        parcel.writeInt(this.f11571h ? 1 : 0);
        parcel.writeInt(this.f11572i ? 1 : 0);
        parcel.writeBundle(this.f11573j);
        parcel.writeInt(this.f11574k ? 1 : 0);
        parcel.writeBundle(this.f11576m);
        parcel.writeInt(this.f11575l);
    }
}
