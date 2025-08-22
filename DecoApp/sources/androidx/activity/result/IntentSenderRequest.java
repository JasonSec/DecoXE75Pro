package androidx.activity.result;

import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

@SuppressLint({"BanParcelableUsage"})
public final class IntentSenderRequest implements Parcelable {
    @NonNull
    public static final Parcelable.Creator<IntentSenderRequest> CREATOR = new a();
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final IntentSender f153a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final Intent f154b;

    /* renamed from: c  reason: collision with root package name */
    private final int f155c;

    /* renamed from: d  reason: collision with root package name */
    private final int f156d;

    class a implements Parcelable.Creator<IntentSenderRequest> {
        a() {
        }

        /* renamed from: a */
        public IntentSenderRequest createFromParcel(Parcel parcel) {
            return new IntentSenderRequest(parcel);
        }

        /* renamed from: b */
        public IntentSenderRequest[] newArray(int i10) {
            return new IntentSenderRequest[i10];
        }
    }

    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private IntentSender f157a;

        /* renamed from: b  reason: collision with root package name */
        private Intent f158b;

        /* renamed from: c  reason: collision with root package name */
        private int f159c;

        /* renamed from: d  reason: collision with root package name */
        private int f160d;

        public b(@NonNull PendingIntent pendingIntent) {
            this(pendingIntent.getIntentSender());
        }

        public b(@NonNull IntentSender intentSender) {
            this.f157a = intentSender;
        }

        @NonNull
        public IntentSenderRequest a() {
            return new IntentSenderRequest(this.f157a, this.f158b, this.f159c, this.f160d);
        }

        @NonNull
        public b b(@Nullable Intent intent) {
            this.f158b = intent;
            return this;
        }

        @NonNull
        public b c(int i10, int i11) {
            this.f160d = i10;
            this.f159c = i11;
            return this;
        }
    }

    IntentSenderRequest(@NonNull IntentSender intentSender, @Nullable Intent intent, int i10, int i11) {
        this.f153a = intentSender;
        this.f154b = intent;
        this.f155c = i10;
        this.f156d = i11;
    }

    IntentSenderRequest(@NonNull Parcel parcel) {
        this.f153a = (IntentSender) parcel.readParcelable(IntentSender.class.getClassLoader());
        this.f154b = (Intent) parcel.readParcelable(Intent.class.getClassLoader());
        this.f155c = parcel.readInt();
        this.f156d = parcel.readInt();
    }

    @Nullable
    public Intent b() {
        return this.f154b;
    }

    public int c() {
        return this.f155c;
    }

    public int d() {
        return this.f156d;
    }

    public int describeContents() {
        return 0;
    }

    @NonNull
    public IntentSender f() {
        return this.f153a;
    }

    public void writeToParcel(@NonNull Parcel parcel, int i10) {
        parcel.writeParcelable(this.f153a, i10);
        parcel.writeParcelable(this.f154b, i10);
        parcel.writeInt(this.f155c);
        parcel.writeInt(this.f156d);
    }
}
