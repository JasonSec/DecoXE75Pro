package com.amazon.identity.auth.device.api.authorization;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.amazon.identity.auth.device.authorization.api.AuthzConstants;

public final class AuthorizeResult implements Parcelable {
    public static final Parcelable.Creator<AuthorizeResult> CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    private String f17366a;

    /* renamed from: b  reason: collision with root package name */
    private String f17367b;

    /* renamed from: c  reason: collision with root package name */
    private User f17368c;

    /* renamed from: d  reason: collision with root package name */
    private String f17369d;

    /* renamed from: e  reason: collision with root package name */
    private String f17370e;

    static class a implements Parcelable.Creator<AuthorizeResult> {
        a() {
        }

        /* renamed from: a */
        public AuthorizeResult createFromParcel(Parcel parcel) {
            return new AuthorizeResult(parcel, (a) null);
        }

        /* renamed from: b */
        public AuthorizeResult[] newArray(int i10) {
            return new AuthorizeResult[i10];
        }
    }

    AuthorizeResult(Bundle bundle) {
        this(bundle, (User) null);
    }

    AuthorizeResult(Bundle bundle, User user) {
        this.f17366a = bundle.getString(AuthzConstants.BUNDLE_KEY.TOKEN.val);
        this.f17367b = bundle.getString(AuthzConstants.BUNDLE_KEY.AUTHORIZATION_CODE.val);
        this.f17369d = bundle.getString(AuthzConstants.BUNDLE_KEY.CLIENT_ID.val);
        this.f17370e = bundle.getString(AuthzConstants.BUNDLE_KEY.REDIRECT_URI.val);
        this.f17368c = user;
    }

    private AuthorizeResult(Parcel parcel) {
        this.f17366a = parcel.readString();
        this.f17367b = parcel.readString();
        this.f17368c = (User) parcel.readParcelable(User.class.getClassLoader());
        this.f17369d = parcel.readString();
        this.f17370e = parcel.readString();
    }

    /* synthetic */ AuthorizeResult(Parcel parcel, a aVar) {
        this(parcel);
    }

    public String b() {
        return this.f17366a;
    }

    public String c() {
        return this.f17367b;
    }

    public String d() {
        return this.f17369d;
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || AuthorizeResult.class != obj.getClass()) {
            return false;
        }
        AuthorizeResult authorizeResult = (AuthorizeResult) obj;
        String str = this.f17366a;
        if (str == null) {
            if (authorizeResult.f17366a != null) {
                return false;
            }
        } else if (!str.equals(authorizeResult.f17366a)) {
            return false;
        }
        String str2 = this.f17367b;
        if (str2 == null) {
            if (authorizeResult.f17367b != null) {
                return false;
            }
        } else if (!str2.equals(authorizeResult.f17367b)) {
            return false;
        }
        User user = this.f17368c;
        if (user == null) {
            if (authorizeResult.f17368c != null) {
                return false;
            }
        } else if (!user.equals(authorizeResult.f17368c)) {
            return false;
        }
        String str3 = this.f17369d;
        if (str3 == null) {
            if (authorizeResult.f17369d != null) {
                return false;
            }
        } else if (!str3.equals(authorizeResult.f17369d)) {
            return false;
        }
        String str4 = this.f17370e;
        String str5 = authorizeResult.f17370e;
        if (str4 == null) {
            if (str5 != null) {
                return false;
            }
        } else if (!str4.equals(str5)) {
            return false;
        }
        return true;
    }

    public String f() {
        return this.f17370e;
    }

    public int hashCode() {
        String str = this.f17366a;
        int i10 = 0;
        int hashCode = ((str == null ? 0 : str.hashCode()) + 31) * 31;
        String str2 = this.f17367b;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        User user = this.f17368c;
        int hashCode3 = (hashCode2 + (user == null ? 0 : user.hashCode())) * 31;
        String str3 = this.f17369d;
        int hashCode4 = (hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f17370e;
        if (str4 != null) {
            i10 = str4.hashCode();
        }
        return hashCode4 + i10;
    }

    public User i() {
        return this.f17368c;
    }

    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f17366a);
        parcel.writeString(this.f17367b);
        parcel.writeParcelable(this.f17368c, i10);
        parcel.writeString(this.f17369d);
        parcel.writeString(this.f17370e);
    }
}
