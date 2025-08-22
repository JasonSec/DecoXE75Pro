package com.amazon.identity.auth.device.dataobject;

import android.content.ContentValues;
import android.content.Context;
import android.text.TextUtils;
import android.text.format.Time;
import com.amazon.identity.auth.device.datastore.EncryptionException;
import com.amazon.identity.auth.device.datastore.e;
import com.amazon.identity.auth.device.datastore.h;
import com.amazon.identity.auth.map.device.AccountManagerConstants;
import com.amazon.identity.auth.map.device.token.a;
import com.amazon.identity.auth.map.device.token.b;
import java.io.UnsupportedEncodingException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public abstract class AuthorizationToken extends a implements b {

    /* renamed from: k  reason: collision with root package name */
    private static final String f17648k = "com.amazon.identity.auth.device.dataobject.AuthorizationToken";

    /* renamed from: l  reason: collision with root package name */
    private static final int f17649l = 300;

    /* renamed from: m  reason: collision with root package name */
    public static final String[] f17650m = {"Id", "AppId", h.F, "CreationTime", "ExpirationTime", h.J, "type", h.K};

    /* renamed from: d  reason: collision with root package name */
    protected String f17651d;

    /* renamed from: e  reason: collision with root package name */
    protected String f17652e;

    /* renamed from: f  reason: collision with root package name */
    protected Date f17653f;

    /* renamed from: g  reason: collision with root package name */
    protected Date f17654g;

    /* renamed from: h  reason: collision with root package name */
    protected byte[] f17655h;

    /* renamed from: i  reason: collision with root package name */
    protected AUTHZ_TOKEN_TYPE f17656i;

    /* renamed from: j  reason: collision with root package name */
    private String f17657j;

    public enum AUTHZ_TOKEN_TYPE {
        ACCESS(AccountManagerConstants.f18037g),
        REFRESH(AccountManagerConstants.f18038h);
        
        private final String mType;

        private AUTHZ_TOKEN_TYPE(String str) {
            this.mType = str;
        }

        public String toString() {
            return this.mType;
        }
    }

    public enum COL_INDEX {
        ID(0),
        APP_FAMILY_ID(1),
        TOKEN(2),
        CREATION_TIME(3),
        EXPIRATION_TIME(4),
        MISC_DATA(5),
        TYPE(6),
        DIRECTED_ID(7);
        
        public final int colId;

        private COL_INDEX(int i10) {
            this.colId = i10;
        }
    }

    public AuthorizationToken() {
    }

    public AuthorizationToken(String str, String str2, String str3, Date date, Date date2, byte[] bArr, AUTHZ_TOKEN_TYPE authz_token_type) {
        this.f17651d = str;
        this.f17652e = str3;
        this.f17653f = h.r(date);
        this.f17654g = h.r(date2);
        this.f17655h = bArr;
        this.f17656i = authz_token_type;
        this.f17657j = str2;
    }

    public String E() {
        return this.f17652e;
    }

    public AUTHZ_TOKEN_TYPE G() {
        return this.f17656i;
    }

    public boolean H() {
        return J(300);
    }

    public boolean J(int i10) {
        return this.f17654g.getTime() - Calendar.getInstance().getTimeInMillis() >= a.e((long) i10);
    }

    public void K(String str) {
        this.f17651d = str;
    }

    public void L(Date date) {
        this.f17653f = h.r(date);
    }

    public void Q(String str) {
        this.f17657j = str;
    }

    public void S(Date date) {
        this.f17654g = h.r(date);
    }

    public void T(long j10) {
        n(j10);
    }

    public void V(byte[] bArr) {
        this.f17655h = bArr;
    }

    public void W(String str) {
        this.f17652e = str;
    }

    public String X() {
        SimpleDateFormat l10 = h.l();
        return "{ rowid=" + v() + ", appId=" + this.f17651d + ", token=" + this.f17652e + ", creationTime=" + l10.format(this.f17653f) + ", expirationTime=" + l10.format(this.f17654g) + ", type=" + this.f17656i.toString() + ", directedId=<obscured> }";
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof AuthorizationToken)) {
            try {
                AuthorizationToken authorizationToken = (AuthorizationToken) obj;
                return TextUtils.equals(this.f17651d, authorizationToken.p()) && TextUtils.equals(this.f17652e, authorizationToken.E()) && b(this.f17653f, authorizationToken.s()) && b(this.f17654g, authorizationToken.u()) && TextUtils.equals(getType(), authorizationToken.getType()) && TextUtils.equals(this.f17657j, authorizationToken.getDirectedId());
            } catch (NullPointerException e10) {
                String str = f17648k;
                com.amazon.identity.auth.map.device.utils.a.c(str, "" + e10.toString());
            }
        }
        return false;
    }

    public Map<String, String> getData() {
        String str;
        HashMap hashMap = new HashMap();
        try {
            str = new String(this.f17655h, "UTF8");
        } catch (UnsupportedEncodingException unused) {
            com.amazon.identity.auth.map.device.utils.a.g(f17648k, "unable to parse misc data");
            str = null;
        }
        if (str != null) {
            String[] split = str.split(AppInfo.f17638o);
            int length = split.length;
            if (length % 2 == 0) {
                for (int i10 = 0; i10 < length; i10 += 2) {
                    hashMap.put(split[i10], split[i10 + 1]);
                }
            } else {
                com.amazon.identity.auth.map.device.utils.a.g(f17648k, "unable to parse misc data, key/value pairs do not match");
            }
        }
        return hashMap;
    }

    public String getDirectedId() {
        return this.f17657j;
    }

    public Time getLocalTimestamp() {
        Time time = new Time();
        time.set(this.f17653f.getTime());
        return time;
    }

    public String getType() {
        return this.f17656i.toString();
    }

    public ContentValues i(Context context) throws EncryptionException {
        ContentValues contentValues = new ContentValues();
        SimpleDateFormat l10 = h.l();
        String[] strArr = f17650m;
        contentValues.put(strArr[COL_INDEX.APP_FAMILY_ID.colId], this.f17651d);
        contentValues.put(strArr[COL_INDEX.TOKEN.colId], com.amazon.identity.auth.device.datastore.a.k(this.f17652e, context));
        contentValues.put(strArr[COL_INDEX.CREATION_TIME.colId], l10.format(this.f17653f));
        contentValues.put(strArr[COL_INDEX.EXPIRATION_TIME.colId], l10.format(this.f17654g));
        contentValues.put(strArr[COL_INDEX.MISC_DATA.colId], this.f17655h);
        contentValues.put(strArr[COL_INDEX.TYPE.colId], Integer.valueOf(this.f17656i.ordinal()));
        contentValues.put(strArr[COL_INDEX.DIRECTED_ID.colId], this.f17657j);
        return contentValues;
    }

    public String p() {
        return this.f17651d;
    }

    public Date s() {
        return this.f17653f;
    }

    /* renamed from: t */
    public e d(Context context) {
        return e.A(context);
    }

    public String toString() {
        return this.f17652e;
    }

    public Date u() {
        return this.f17654g;
    }

    public long v() {
        return f();
    }

    public byte[] w() {
        return this.f17655h;
    }
}
