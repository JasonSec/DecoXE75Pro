package com.amazon.identity.auth.device.dataobject;

import android.content.ContentValues;
import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import com.amazon.identity.auth.device.datastore.h;
import com.amazon.identity.auth.device.datastore.j;

public class RequestedScope extends a implements Parcelable {
    public static final Parcelable.Creator<RequestedScope> CREATOR = new a();

    /* renamed from: i  reason: collision with root package name */
    private static final String f17674i = "com.amazon.identity.auth.device.dataobject.RequestedScope";

    /* renamed from: j  reason: collision with root package name */
    public static final String[] f17675j = {"rowid", h.f17764x, "AppId", "DirectedId", h.A, h.B};

    /* renamed from: d  reason: collision with root package name */
    private String f17676d;

    /* renamed from: e  reason: collision with root package name */
    private String f17677e;

    /* renamed from: f  reason: collision with root package name */
    private String f17678f;

    /* renamed from: g  reason: collision with root package name */
    private long f17679g;

    /* renamed from: h  reason: collision with root package name */
    private long f17680h;

    public enum COL_INDEX {
        ROW_ID(0),
        SCOPE(1),
        APP_FAMILY_ID(2),
        DIRECTED_ID(3),
        AUTHORIZATION_ACCESS_TOKEN_ID(4),
        AUTHORIZATION_REFRESH_TOKEN_ID(5);
        
        public final int colId;

        private COL_INDEX(int i10) {
            this.colId = i10;
        }
    }

    public enum OUTCOME {
        UNKNOWN(-2),
        REJECTED(-1),
        GRANTED_LOCALLY(0);
        
        public final long longVal;

        private OUTCOME(long j10) {
            this.longVal = j10;
        }
    }

    static class a implements Parcelable.Creator<RequestedScope> {
        a() {
        }

        /* renamed from: a */
        public RequestedScope createFromParcel(Parcel parcel) {
            return new RequestedScope(parcel);
        }

        /* renamed from: b */
        public RequestedScope[] newArray(int i10) {
            return new RequestedScope[i10];
        }
    }

    public RequestedScope() {
        long j10 = OUTCOME.REJECTED.longVal;
        this.f17679g = j10;
        this.f17680h = j10;
    }

    private RequestedScope(long j10, String str, String str2, String str3, long j11, long j12) {
        this(str, str2, str3, j11, j12);
        n(j10);
    }

    public RequestedScope(Parcel parcel) {
        long j10 = OUTCOME.REJECTED.longVal;
        this.f17679g = j10;
        this.f17680h = j10;
        n(parcel.readLong());
        this.f17676d = parcel.readString();
        this.f17677e = parcel.readString();
        this.f17678f = parcel.readString();
        this.f17679g = parcel.readLong();
        this.f17680h = parcel.readLong();
    }

    public RequestedScope(String str, String str2, String str3) {
        long j10 = OUTCOME.REJECTED.longVal;
        this.f17679g = j10;
        this.f17680h = j10;
        this.f17676d = str;
        this.f17677e = str2;
        this.f17678f = str3;
    }

    public RequestedScope(String str, String str2, String str3, long j10, long j11) {
        this(str, str2, str3);
        this.f17679g = j10;
        this.f17680h = j11;
    }

    public String E() {
        return this.f17676d;
    }

    public Boolean G() {
        long j10 = this.f17679g;
        if (j10 == OUTCOME.UNKNOWN.longVal) {
            return null;
        }
        return j10 == OUTCOME.REJECTED.longVal ? Boolean.FALSE : Boolean.TRUE;
    }

    public void H(String str) {
        this.f17677e = str;
    }

    public void J(long j10) {
        this.f17679g = j10;
    }

    public void K(long j10) {
        this.f17680h = j10;
    }

    public void L(String str) {
        this.f17678f = str;
    }

    public void Q(Boolean bool) {
        if (bool != G()) {
            OUTCOME outcome = bool == null ? OUTCOME.UNKNOWN : bool == Boolean.FALSE ? OUTCOME.REJECTED : OUTCOME.GRANTED_LOCALLY;
            J(outcome.longVal);
            K(outcome.longVal);
        }
    }

    public void S(String str) {
        this.f17676d = str;
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (obj instanceof RequestedScope) {
            try {
                RequestedScope requestedScope = (RequestedScope) obj;
                return this.f17676d.equals(requestedScope.E()) && this.f17677e.equals(requestedScope.s()) && this.f17678f.equals(requestedScope.getDirectedId()) && this.f17679g == requestedScope.t() && this.f17680h == requestedScope.u();
            } catch (NullPointerException e10) {
                String str = f17674i;
                com.amazon.identity.auth.map.device.utils.a.c(str, "" + e10.toString());
            }
        }
        return false;
    }

    public String getDirectedId() {
        return this.f17678f;
    }

    public ContentValues i(Context context) {
        ContentValues contentValues = new ContentValues();
        String[] strArr = f17675j;
        contentValues.put(strArr[COL_INDEX.SCOPE.colId], this.f17676d);
        contentValues.put(strArr[COL_INDEX.APP_FAMILY_ID.colId], this.f17677e);
        contentValues.put(strArr[COL_INDEX.DIRECTED_ID.colId], this.f17678f);
        contentValues.put(strArr[COL_INDEX.AUTHORIZATION_ACCESS_TOKEN_ID.colId], Long.valueOf(this.f17679g));
        contentValues.put(strArr[COL_INDEX.AUTHORIZATION_REFRESH_TOKEN_ID.colId], Long.valueOf(this.f17680h));
        return contentValues;
    }

    /* renamed from: p */
    public RequestedScope clone() {
        return new RequestedScope(f(), this.f17676d, this.f17677e, this.f17678f, this.f17679g, this.f17680h);
    }

    public String s() {
        return this.f17677e;
    }

    public long t() {
        return this.f17679g;
    }

    public String toString() {
        return "{ rowid=" + f() + ", scope=" + this.f17676d + ", appFamilyId=" + this.f17677e + ", directedId=<obscured>, atzAccessTokenId=" + this.f17679g + ", atzRefreshTokenId=" + this.f17680h + " }";
    }

    public long u() {
        return this.f17680h;
    }

    /* renamed from: v */
    public j d(Context context) {
        return j.D(context);
    }

    public c w() {
        return new c(this.f17676d);
    }

    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeLong(f());
        parcel.writeString(this.f17676d);
        parcel.writeString(this.f17677e);
        parcel.writeString(this.f17678f);
        parcel.writeLong(this.f17679g);
        parcel.writeLong(this.f17680h);
    }
}
