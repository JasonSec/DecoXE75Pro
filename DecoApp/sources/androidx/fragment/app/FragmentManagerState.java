package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.fragment.app.FragmentManager;
import java.util.ArrayList;

@SuppressLint({"BanParcelableUsage"})
final class FragmentManagerState implements Parcelable {
    public static final Parcelable.Creator<FragmentManagerState> CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    ArrayList<String> f11556a;

    /* renamed from: b  reason: collision with root package name */
    ArrayList<String> f11557b;

    /* renamed from: c  reason: collision with root package name */
    BackStackRecordState[] f11558c;

    /* renamed from: d  reason: collision with root package name */
    int f11559d;

    /* renamed from: e  reason: collision with root package name */
    String f11560e = null;

    /* renamed from: f  reason: collision with root package name */
    ArrayList<String> f11561f = new ArrayList<>();

    /* renamed from: g  reason: collision with root package name */
    ArrayList<BackStackState> f11562g = new ArrayList<>();

    /* renamed from: h  reason: collision with root package name */
    ArrayList<FragmentManager.LaunchedFragmentInfo> f11563h;

    class a implements Parcelable.Creator<FragmentManagerState> {
        a() {
        }

        /* renamed from: a */
        public FragmentManagerState createFromParcel(Parcel parcel) {
            return new FragmentManagerState(parcel);
        }

        /* renamed from: b */
        public FragmentManagerState[] newArray(int i10) {
            return new FragmentManagerState[i10];
        }
    }

    public FragmentManagerState() {
    }

    public FragmentManagerState(Parcel parcel) {
        this.f11556a = parcel.createStringArrayList();
        this.f11557b = parcel.createStringArrayList();
        this.f11558c = (BackStackRecordState[]) parcel.createTypedArray(BackStackRecordState.CREATOR);
        this.f11559d = parcel.readInt();
        this.f11560e = parcel.readString();
        this.f11561f = parcel.createStringArrayList();
        this.f11562g = parcel.createTypedArrayList(BackStackState.CREATOR);
        this.f11563h = parcel.createTypedArrayList(FragmentManager.LaunchedFragmentInfo.CREATOR);
    }

    public int describeContents() {
        return 0;
    }

    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeStringList(this.f11556a);
        parcel.writeStringList(this.f11557b);
        parcel.writeTypedArray(this.f11558c, i10);
        parcel.writeInt(this.f11559d);
        parcel.writeString(this.f11560e);
        parcel.writeStringList(this.f11561f);
        parcel.writeTypedList(this.f11562g);
        parcel.writeTypedList(this.f11563h);
    }
}
