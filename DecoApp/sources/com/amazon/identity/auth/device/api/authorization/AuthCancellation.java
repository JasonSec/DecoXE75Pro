package com.amazon.identity.auth.device.api.authorization;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.amazon.identity.auth.device.authorization.api.AuthzConstants;

public final class AuthCancellation implements Parcelable {
    public static final Parcelable.Creator<AuthCancellation> CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    private final Cause f17353a;

    /* renamed from: b  reason: collision with root package name */
    private final String f17354b;

    public enum Cause {
        FAILED_AUTHENTICATION;

        static Cause fromCode(int i10) {
            return FAILED_AUTHENTICATION;
        }
    }

    static class a implements Parcelable.Creator<AuthCancellation> {
        a() {
        }

        /* renamed from: a */
        public AuthCancellation createFromParcel(Parcel parcel) {
            return new AuthCancellation(parcel, (a) null);
        }

        /* renamed from: b */
        public AuthCancellation[] newArray(int i10) {
            return new AuthCancellation[i10];
        }
    }

    AuthCancellation(Bundle bundle) {
        this(Cause.fromCode(bundle.getInt(AuthzConstants.BUNDLE_KEY.CAUSE_ID.val)), bundle.getString(AuthzConstants.BUNDLE_KEY.ON_CANCEL_DESCRIPTION.val));
    }

    private AuthCancellation(Parcel parcel) {
        this.f17353a = Cause.valueOf(parcel.readString());
        this.f17354b = parcel.readString();
    }

    /* synthetic */ AuthCancellation(Parcel parcel, a aVar) {
        this(parcel);
    }

    public AuthCancellation(Cause cause, String str) {
        this.f17353a = cause;
        this.f17354b = str;
    }

    public Cause b() {
        return this.f17353a;
    }

    public String c() {
        return this.f17354b;
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || AuthCancellation.class != obj.getClass()) {
            return false;
        }
        AuthCancellation authCancellation = (AuthCancellation) obj;
        if (this.f17353a != authCancellation.f17353a) {
            return false;
        }
        String str = this.f17354b;
        String str2 = authCancellation.f17354b;
        if (str == null) {
            if (str2 != null) {
                return false;
            }
        } else if (!str.equals(str2)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        Cause cause = this.f17353a;
        int i10 = 0;
        int hashCode = ((cause == null ? 0 : cause.hashCode()) + 31) * 31;
        String str = this.f17354b;
        if (str != null) {
            i10 = str.hashCode();
        }
        return hashCode + i10;
    }

    public String toString() {
        return String.format("%s {cause='%s', description='%s'}", new Object[]{super.toString(), this.f17353a.toString(), this.f17354b});
    }

    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f17353a.name());
        parcel.writeString(this.f17354b);
    }
}
