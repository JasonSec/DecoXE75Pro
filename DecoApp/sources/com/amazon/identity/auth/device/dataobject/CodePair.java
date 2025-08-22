package com.amazon.identity.auth.device.dataobject;

import android.content.ContentValues;
import android.content.Context;
import android.text.TextUtils;
import com.amazon.identity.auth.device.datastore.EncryptionException;
import com.amazon.identity.auth.device.datastore.a;
import com.amazon.identity.auth.device.datastore.f;
import com.amazon.identity.auth.device.datastore.h;
import com.amazon.identity.auth.device.utils.g;
import java.net.URI;
import java.text.SimpleDateFormat;
import java.util.Date;

public class CodePair extends a {

    /* renamed from: l  reason: collision with root package name */
    private static final String f17658l = "com.amazon.identity.auth.device.dataobject.CodePair";

    /* renamed from: m  reason: collision with root package name */
    public static final String[] f17659m = {"Id", "AppId", h.f17765x1, h.f17768y1, h.V1, h.f17737b2, "CreationTime", "ExpirationTime", h.f17766x2};

    /* renamed from: d  reason: collision with root package name */
    private final String f17660d;

    /* renamed from: e  reason: collision with root package name */
    private final String f17661e;

    /* renamed from: f  reason: collision with root package name */
    private final URI f17662f;

    /* renamed from: g  reason: collision with root package name */
    private final int f17663g;

    /* renamed from: h  reason: collision with root package name */
    private final Date f17664h;

    /* renamed from: i  reason: collision with root package name */
    private final Date f17665i;

    /* renamed from: j  reason: collision with root package name */
    private final String f17666j;

    /* renamed from: k  reason: collision with root package name */
    private final String[] f17667k;

    public enum COL_INDEX {
        ID(0),
        APP_ID(1),
        USER_CODE(2),
        DEVICE_CODE(3),
        VERIFICATION_URI(4),
        INTERVAL(5),
        CREATION_TIME(6),
        EXPIRATION_TIME(7),
        SCOPES(8);
        
        public final int colId;

        private COL_INDEX(int i10) {
            this.colId = i10;
        }
    }

    public CodePair(String str, String str2, String str3, URI uri, int i10, Date date, Date date2, String[] strArr) {
        this.f17666j = str;
        this.f17660d = str2;
        this.f17661e = str3;
        this.f17662f = uri;
        this.f17663g = i10;
        this.f17664h = h.r(date);
        this.f17665i = h.r(date2);
        this.f17667k = strArr;
    }

    public String[] E() {
        return this.f17667k;
    }

    public String G() {
        return this.f17660d;
    }

    public URI H() {
        return this.f17662f;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof CodePair)) {
            return false;
        }
        CodePair codePair = (CodePair) obj;
        return TextUtils.equals(this.f17666j, codePair.p()) && TextUtils.equals(this.f17660d, codePair.G()) && TextUtils.equals(this.f17661e, codePair.u()) && b(this.f17662f, codePair.H()) && b(Integer.valueOf(this.f17663g), Integer.valueOf(codePair.w())) && b(this.f17664h, codePair.s()) && b(this.f17665i, codePair.v()) && b(this.f17667k, codePair.E());
    }

    public ContentValues i(Context context) throws EncryptionException {
        ContentValues contentValues = new ContentValues();
        SimpleDateFormat l10 = h.l();
        String[] strArr = f17659m;
        contentValues.put(strArr[COL_INDEX.APP_ID.colId], this.f17666j);
        contentValues.put(strArr[COL_INDEX.USER_CODE.colId], this.f17660d);
        contentValues.put(strArr[COL_INDEX.DEVICE_CODE.colId], a.k(this.f17661e, context));
        contentValues.put(strArr[COL_INDEX.VERIFICATION_URI.colId], this.f17662f.toString());
        contentValues.put(strArr[COL_INDEX.INTERVAL.colId], Integer.valueOf(this.f17663g));
        contentValues.put(strArr[COL_INDEX.CREATION_TIME.colId], l10.format(this.f17664h));
        contentValues.put(strArr[COL_INDEX.EXPIRATION_TIME.colId], l10.format(this.f17665i));
        contentValues.put(strArr[COL_INDEX.SCOPES.colId], g.a(this.f17667k));
        return contentValues;
    }

    public String p() {
        return this.f17666j;
    }

    public Date s() {
        return this.f17664h;
    }

    /* renamed from: t */
    public f d(Context context) {
        return f.u(context);
    }

    public String u() {
        return this.f17661e;
    }

    public Date v() {
        return this.f17665i;
    }

    public int w() {
        return this.f17663g;
    }
}
