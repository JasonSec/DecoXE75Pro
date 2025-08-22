package com.amazon.identity.auth.device.api.authorization;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.amazon.identity.auth.device.AuthError;
import com.amazon.identity.auth.device.authorization.api.AuthzConstants;
import com.amazon.identity.auth.device.authorization.k;
import com.amazon.identity.auth.device.utils.LWAConstants;
import java.util.HashMap;
import java.util.Map;

public final class User implements Parcelable {
    public static final Parcelable.Creator<User> CREATOR = new a();

    /* renamed from: b  reason: collision with root package name */
    private static final String f17371b = "com.amazon.identity.auth.device.api.authorization.User";

    /* renamed from: a  reason: collision with root package name */
    private final Map<String, String> f17372a;

    static class a implements Parcelable.Creator<User> {
        a() {
        }

        /* renamed from: a */
        public User createFromParcel(Parcel parcel) {
            return new User(parcel, (a) null);
        }

        /* renamed from: b */
        public User[] newArray(int i10) {
            return new User[i10];
        }
    }

    static class b implements c2.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ z1.b f17373a;

        b(z1.b bVar) {
            this.f17373a = bVar;
        }

        /* renamed from: b */
        public void a(AuthError authError) {
            this.f17373a.a(authError);
        }

        /* renamed from: c */
        public void onSuccess(Bundle bundle) {
            this.f17373a.onSuccess(User.n(bundle.getBundle(AuthzConstants.BUNDLE_KEY.PROFILE.val)));
        }
    }

    private User(Parcel parcel) {
        this.f17372a = new HashMap();
        int readInt = parcel.readInt();
        for (int i10 = 0; i10 < readInt; i10++) {
            this.f17372a.put(parcel.readString(), parcel.readString());
        }
    }

    /* synthetic */ User(Parcel parcel, a aVar) {
        this(parcel);
    }

    User(Map<String, String> map) {
        this.f17372a = map;
    }

    static void b(Context context, k kVar, z1.b<User, AuthError> bVar) {
        String str = f17371b;
        com.amazon.identity.auth.map.device.utils.a.g(str, context.getPackageName() + " calling fetch");
        Bundle bundle = new Bundle();
        bundle.putBoolean(LWAConstants.PROFILE_BUNDLE_KEY.FAIL_ON_INSUFFICIENT_SCOPE.val, true);
        kVar.k(context, bundle, new b(bVar));
    }

    public static void c(Context context, z1.b<User, AuthError> bVar) {
        b(context, k.j(context), bVar);
    }

    static User n(Bundle bundle) {
        HashMap hashMap = new HashMap(bundle.size());
        for (String next : bundle.keySet()) {
            hashMap.put(next, bundle.getString(next));
        }
        return new User((Map<String, String>) hashMap);
    }

    public String d() {
        return this.f17372a.get(AuthzConstants.PROFILE_KEY.EMAIL.val);
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || User.class != obj.getClass()) {
            return false;
        }
        Map<String, String> map = this.f17372a;
        Map<String, String> map2 = ((User) obj).f17372a;
        if (map == null) {
            if (map2 != null) {
                return false;
            }
        } else if (!map.equals(map2)) {
            return false;
        }
        return true;
    }

    public String f() {
        return this.f17372a.get(AuthzConstants.PROFILE_KEY.USER_ID.val);
    }

    public int hashCode() {
        Map<String, String> map = this.f17372a;
        return 31 + (map == null ? 0 : map.hashCode());
    }

    public Map<String, String> i() {
        return this.f17372a;
    }

    public String k() {
        return this.f17372a.get(AuthzConstants.PROFILE_KEY.NAME.val);
    }

    public String m() {
        return this.f17372a.get(AuthzConstants.PROFILE_KEY.POSTAL_CODE.val);
    }

    public String toString() {
        return String.format("%s={userInfo=%s}", new Object[]{super.toString(), this.f17372a});
    }

    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f17372a.size());
        for (Map.Entry next : this.f17372a.entrySet()) {
            parcel.writeString((String) next.getKey());
            parcel.writeString((String) next.getValue());
        }
    }
}
