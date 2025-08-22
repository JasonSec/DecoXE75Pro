package com.amazon.identity.auth.device.dataobject;

import android.content.ContentValues;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.amazon.identity.auth.device.AuthError;
import com.amazon.identity.auth.device.datastore.EncryptionException;
import com.amazon.identity.auth.device.datastore.h;
import com.amazon.identity.auth.device.datastore.i;
import com.amazon.identity.auth.map.device.utils.a;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

public class Profile extends a {

    /* renamed from: g  reason: collision with root package name */
    private static final String f17668g = "com.amazon.identity.auth.device.dataobject.Profile";

    /* renamed from: h  reason: collision with root package name */
    private static final int f17669h = 3600000;

    /* renamed from: i  reason: collision with root package name */
    public static final String[] f17670i = {"Id", "ExpirationTime", "AppId", h.f17736b1};

    /* renamed from: d  reason: collision with root package name */
    protected String f17671d;

    /* renamed from: e  reason: collision with root package name */
    protected String f17672e;

    /* renamed from: f  reason: collision with root package name */
    protected Date f17673f;

    public enum COL_INDEX {
        ID(0),
        EXPIRATION_TIME(1),
        APP_ID(2),
        DATA(3);
        
        public final int colId;

        private COL_INDEX(int i10) {
            this.colId = i10;
        }
    }

    public Profile() {
    }

    public Profile(String str, String str2) {
        this(str, str2, new Date(Calendar.getInstance().getTime().getTime() + 3600000));
    }

    Profile(String str, String str2, Date date) {
        this.f17671d = str;
        this.f17672e = str2;
        this.f17673f = date;
    }

    private boolean p(Profile profile) {
        try {
            JSONObject jSONObject = new JSONObject(this.f17672e);
            JSONObject jSONObject2 = new JSONObject(profile.t());
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                if (!jSONObject.getString(next).equals(jSONObject2.getString(next))) {
                    return false;
                }
            }
            return true;
        } catch (Exception unused) {
            return TextUtils.equals(this.f17672e, profile.t());
        }
    }

    private Bundle v() throws AuthError {
        Bundle bundle = new Bundle();
        if (this.f17672e != null) {
            try {
                JSONObject jSONObject = new JSONObject(this.f17672e);
                try {
                    Iterator<String> keys = jSONObject.keys();
                    while (keys.hasNext()) {
                        String next = keys.next();
                        bundle.putString(next, jSONObject.getString(next));
                    }
                } catch (JSONException e10) {
                    String str = f17668g;
                    a.c(str, "Unable to parse profile data in database " + e10.getMessage());
                }
            } catch (JSONException e11) {
                a.d(f17668g, "JSONException while parsing profile information in database", e11);
                throw new AuthError("JSONException while parsing profile information in database", e11, AuthError.ERROR_TYPE.ERROR_JSON);
            }
        }
        return bundle;
    }

    public Date E() {
        return this.f17673f;
    }

    public long G() {
        return f();
    }

    public boolean H() {
        Date date = this.f17673f;
        if (date != null) {
            return date.before(Calendar.getInstance().getTime());
        }
        return true;
    }

    public void J(String str) {
        this.f17671d = str;
    }

    public void K(String str) {
        this.f17672e = str;
    }

    public void L(Date date) {
        this.f17673f = h.r(date);
    }

    public void Q(long j10) {
        n(j10);
    }

    public String S() {
        return "{ rowid=" + G() + ", appId=" + this.f17671d + ", expirationTime=" + h.l().format(this.f17673f) + ", data=" + this.f17672e + " }";
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof Profile)) {
            try {
                Profile profile = (Profile) obj;
                return TextUtils.equals(this.f17671d, profile.s()) && b(this.f17673f, profile.E()) && p(profile);
            } catch (NullPointerException e10) {
                String str = f17668g;
                a.c(str, "" + e10.toString());
            }
        }
        return false;
    }

    public ContentValues i(Context context) throws EncryptionException {
        String str;
        String str2;
        ContentValues contentValues = new ContentValues();
        String[] strArr = f17670i;
        contentValues.put(strArr[COL_INDEX.APP_ID.colId], this.f17671d);
        if (this.f17673f != null) {
            str2 = strArr[COL_INDEX.EXPIRATION_TIME.colId];
            str = h.l().format(this.f17673f);
        } else {
            str2 = strArr[COL_INDEX.EXPIRATION_TIME.colId];
            str = null;
        }
        contentValues.put(str2, str);
        contentValues.put(strArr[COL_INDEX.DATA.colId], com.amazon.identity.auth.device.datastore.a.k(this.f17672e, context));
        return contentValues;
    }

    public String s() {
        return this.f17671d;
    }

    public String t() {
        return this.f17672e;
    }

    public String toString() {
        return S();
    }

    public Bundle u() throws AuthError {
        return v();
    }

    /* renamed from: w */
    public i d(Context context) {
        return i.u(context);
    }
}
