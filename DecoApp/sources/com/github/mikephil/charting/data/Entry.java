package com.github.mikephil.charting.data;

import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.ParcelFormatException;
import android.os.Parcelable;
import com.github.mikephil.charting.utils.k;

public class Entry extends f implements Parcelable {
    public static final Parcelable.Creator<Entry> CREATOR = new a();

    /* renamed from: d  reason: collision with root package name */
    private float f20567d;

    static class a implements Parcelable.Creator<Entry> {
        a() {
        }

        /* renamed from: a */
        public Entry createFromParcel(Parcel parcel) {
            return new Entry(parcel);
        }

        /* renamed from: b */
        public Entry[] newArray(int i10) {
            return new Entry[i10];
        }
    }

    public Entry() {
        this.f20567d = 0.0f;
    }

    public Entry(float f10, float f11) {
        super(f11);
        this.f20567d = f10;
    }

    public Entry(float f10, float f11, Drawable drawable) {
        super(f11, drawable);
        this.f20567d = f10;
    }

    public Entry(float f10, float f11, Drawable drawable, Object obj) {
        super(f11, drawable, obj);
        this.f20567d = f10;
    }

    public Entry(float f10, float f11, Object obj) {
        super(f11, obj);
        this.f20567d = f10;
    }

    protected Entry(Parcel parcel) {
        this.f20567d = 0.0f;
        this.f20567d = parcel.readFloat();
        k(parcel.readFloat());
        if (parcel.readInt() == 1) {
            f(parcel.readParcelable(Object.class.getClassLoader()));
        }
    }

    public int describeContents() {
        return 0;
    }

    public Entry m() {
        return new Entry(this.f20567d, d(), b());
    }

    public boolean n(Entry entry) {
        if (entry == null || entry.b() != b()) {
            return false;
        }
        float abs = Math.abs(entry.f20567d - this.f20567d);
        float f10 = k.f20875g;
        return abs <= f10 && Math.abs(entry.d() - d()) <= f10;
    }

    public float o() {
        return this.f20567d;
    }

    public void p(float f10) {
        this.f20567d = f10;
    }

    public String toString() {
        return "Entry, x: " + this.f20567d + " y: " + d();
    }

    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeFloat(this.f20567d);
        parcel.writeFloat(d());
        if (b() == null) {
            parcel.writeInt(0);
        } else if (b() instanceof Parcelable) {
            parcel.writeInt(1);
            parcel.writeParcelable((Parcelable) b(), i10);
        } else {
            throw new ParcelFormatException("Cannot parcel an Entry with non-parcelable data");
        }
    }
}
