package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@SuppressLint({"BanParcelableUsage"})
class BackStackState implements Parcelable {
    public static final Parcelable.Creator<BackStackState> CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    final List<String> f11439a;

    /* renamed from: b  reason: collision with root package name */
    final List<BackStackRecordState> f11440b;

    class a implements Parcelable.Creator<BackStackState> {
        a() {
        }

        /* renamed from: a */
        public BackStackState createFromParcel(Parcel parcel) {
            return new BackStackState(parcel);
        }

        /* renamed from: b */
        public BackStackState[] newArray(int i10) {
            return new BackStackState[i10];
        }
    }

    BackStackState(@NonNull Parcel parcel) {
        this.f11439a = parcel.createStringArrayList();
        this.f11440b = parcel.createTypedArrayList(BackStackRecordState.CREATOR);
    }

    BackStackState(List<String> list, List<BackStackRecordState> list2) {
        this.f11439a = list;
        this.f11440b = list2;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public List<a> b(@NonNull FragmentManager fragmentManager, Map<String, Fragment> map) {
        HashMap hashMap = new HashMap(this.f11439a.size());
        for (String next : this.f11439a) {
            Fragment fragment = map.get(next);
            if (fragment != null) {
                hashMap.put(fragment.mWho, fragment);
            } else {
                FragmentState C = fragmentManager.H0().C(next, (FragmentState) null);
                if (C != null) {
                    Fragment b10 = C.b(fragmentManager.G0(), fragmentManager.J0().i().getClassLoader());
                    hashMap.put(b10.mWho, b10);
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        for (BackStackRecordState d10 : this.f11440b) {
            arrayList.add(d10.d(fragmentManager, hashMap));
        }
        return arrayList;
    }

    public int describeContents() {
        return 0;
    }

    public void writeToParcel(@NonNull Parcel parcel, int i10) {
        parcel.writeStringList(this.f11439a);
        parcel.writeTypedList(this.f11440b);
    }
}
