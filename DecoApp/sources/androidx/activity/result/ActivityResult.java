package androidx.activity.result;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

@SuppressLint({"BanParcelableUsage"})
public final class ActivityResult implements Parcelable {
    @NonNull
    public static final Parcelable.Creator<ActivityResult> CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    private final int f117a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final Intent f118b;

    class a implements Parcelable.Creator<ActivityResult> {
        a() {
        }

        /* renamed from: a */
        public ActivityResult createFromParcel(@NonNull Parcel parcel) {
            return new ActivityResult(parcel);
        }

        /* renamed from: b */
        public ActivityResult[] newArray(int i10) {
            return new ActivityResult[i10];
        }
    }

    public ActivityResult(int i10, @Nullable Intent intent) {
        this.f117a = i10;
        this.f118b = intent;
    }

    ActivityResult(Parcel parcel) {
        this.f117a = parcel.readInt();
        this.f118b = parcel.readInt() == 0 ? null : (Intent) Intent.CREATOR.createFromParcel(parcel);
    }

    @NonNull
    public static String d(int i10) {
        return i10 != -1 ? i10 != 0 ? String.valueOf(i10) : "RESULT_CANCELED" : "RESULT_OK";
    }

    @Nullable
    public Intent b() {
        return this.f118b;
    }

    public int c() {
        return this.f117a;
    }

    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "ActivityResult{resultCode=" + d(this.f117a) + ", data=" + this.f118b + '}';
    }

    public void writeToParcel(@NonNull Parcel parcel, int i10) {
        parcel.writeInt(this.f117a);
        parcel.writeInt(this.f118b == null ? 0 : 1);
        Intent intent = this.f118b;
        if (intent != null) {
            intent.writeToParcel(parcel, i10);
        }
    }
}
