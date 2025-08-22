package com.amazon.identity.auth.map.device.utils;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.amazon.identity.auth.device.utils.d;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.security.InvalidParameterException;

public final class MAPVersion implements Parcelable {
    public static final Parcelable.Creator<MAPVersion> CREATOR = new a();

    /* renamed from: b  reason: collision with root package name */
    private static final String f18096b = "\\.";

    /* renamed from: c  reason: collision with root package name */
    private static final String f18097c = "com.amazon.identity.auth.map.device.utils.MAPVersion";

    /* renamed from: d  reason: collision with root package name */
    public static final MAPVersion f18098d = new MAPVersion("0.0.0");

    /* renamed from: a  reason: collision with root package name */
    private final int[] f18099a;

    static class a implements Parcelable.Creator<MAPVersion> {
        a() {
        }

        /* renamed from: a */
        public MAPVersion createFromParcel(Parcel parcel) {
            return new MAPVersion(parcel);
        }

        /* renamed from: b */
        public MAPVersion[] newArray(int i10) {
            return new MAPVersion[i10];
        }
    }

    public MAPVersion(Parcel parcel) {
        int[] iArr = new int[parcel.readInt()];
        this.f18099a = iArr;
        parcel.readIntArray(iArr);
        String str = f18097c;
        a.g(str, "MAPVersion Created from PARCEL: " + toString());
    }

    public MAPVersion(String str) {
        a.g(f18097c, "MAPVersion from String : " + str);
        if (str != null) {
            String[] split = TextUtils.split(str, f18096b);
            this.f18099a = new int[split.length];
            int i10 = 0;
            for (String parseInt : split) {
                try {
                    this.f18099a[i10] = Integer.parseInt(parseInt);
                } catch (NumberFormatException unused) {
                    this.f18099a[i10] = 0;
                }
                i10++;
            }
            return;
        }
        throw new InvalidParameterException("version must not be null");
    }

    public MAPVersion(int[] iArr) {
        if (iArr == null) {
            throw new InvalidParameterException("version must not be null");
        } else if (iArr.length != 0) {
            this.f18099a = iArr;
            String str = f18097c;
            a.g(str, "MAPVersion Created : " + toString());
        } else {
            throw new InvalidParameterException("Version must not be empty");
        }
    }

    public int b(MAPVersion mAPVersion) {
        try {
            int[] c10 = mAPVersion.c();
            int min = Math.min(this.f18099a.length, mAPVersion.c().length) - 1;
            int i10 = 0;
            while (i10 < min && this.f18099a[i10] == c10[i10]) {
                i10++;
            }
            Integer valueOf = Integer.valueOf(this.f18099a[i10]);
            Integer valueOf2 = Integer.valueOf(c10[i10]);
            int[] iArr = this.f18099a;
            if (i10 == iArr.length && iArr.length == mAPVersion.c().length) {
                return 0;
            }
            return (c10.length == this.f18099a.length || !valueOf.equals(valueOf2)) ? valueOf.compareTo(valueOf2) : Integer.valueOf(this.f18099a.length).compareTo(Integer.valueOf(c10.length));
        } catch (ArrayIndexOutOfBoundsException e10) {
            throw new ArrayIndexOutOfBoundsException("1=" + toString() + " vs 2=" + mAPVersion.toString() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + e10.getMessage());
        }
    }

    public int[] c() {
        return this.f18099a;
    }

    public int describeContents() {
        return 0;
    }

    public String toString() {
        return d.a(this.f18099a);
    }

    public void writeToParcel(Parcel parcel, int i10) {
        String str = f18097c;
        a.g(str, "MAPVersion writing " + this.f18099a.length + " ints to parcel");
        parcel.writeInt(this.f18099a.length);
        parcel.writeIntArray(this.f18099a);
    }
}
