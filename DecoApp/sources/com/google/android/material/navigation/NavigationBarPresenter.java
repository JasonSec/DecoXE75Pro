package com.google.android.material.navigation;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.appcompat.view.menu.f;
import androidx.appcompat.view.menu.i;
import androidx.appcompat.view.menu.m;
import androidx.appcompat.view.menu.n;
import androidx.appcompat.view.menu.r;
import com.google.android.material.badge.a;
import com.google.android.material.internal.ParcelableSparseArray;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class NavigationBarPresenter implements m {

    /* renamed from: a  reason: collision with root package name */
    private f f24264a;

    /* renamed from: b  reason: collision with root package name */
    private NavigationBarMenuView f24265b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f24266c = false;

    /* renamed from: d  reason: collision with root package name */
    private int f24267d;

    static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* renamed from: a  reason: collision with root package name */
        int f24268a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        ParcelableSparseArray f24269b;

        class a implements Parcelable.Creator<SavedState> {
            a() {
            }

            @NonNull
            /* renamed from: a */
            public SavedState createFromParcel(@NonNull Parcel parcel) {
                return new SavedState(parcel);
            }

            @NonNull
            /* renamed from: b */
            public SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }
        }

        SavedState() {
        }

        SavedState(@NonNull Parcel parcel) {
            this.f24268a = parcel.readInt();
            this.f24269b = (ParcelableSparseArray) parcel.readParcelable(getClass().getClassLoader());
        }

        public int describeContents() {
            return 0;
        }

        public void writeToParcel(@NonNull Parcel parcel, int i10) {
            parcel.writeInt(this.f24268a);
            parcel.writeParcelable(this.f24269b, 0);
        }
    }

    public void a(int i10) {
        this.f24267d = i10;
    }

    public void b(@Nullable f fVar, boolean z10) {
    }

    public boolean c(@Nullable f fVar, @Nullable i iVar) {
        return false;
    }

    public void d(@Nullable m.a aVar) {
    }

    public void e(@NonNull Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            SavedState savedState = (SavedState) parcelable;
            this.f24265b.q(savedState.f24268a);
            this.f24265b.p(a.g(this.f24265b.getContext(), savedState.f24269b));
        }
    }

    public boolean f(@Nullable r rVar) {
        return false;
    }

    @Nullable
    public n g(@Nullable ViewGroup viewGroup) {
        return this.f24265b;
    }

    public int getId() {
        return this.f24267d;
    }

    @NonNull
    public Parcelable h() {
        SavedState savedState = new SavedState();
        savedState.f24268a = this.f24265b.getSelectedItemId();
        savedState.f24269b = a.h(this.f24265b.getBadgeDrawables());
        return savedState;
    }

    public void i(boolean z10) {
        if (!this.f24266c) {
            if (z10) {
                this.f24265b.d();
            } else {
                this.f24265b.r();
            }
        }
    }

    public boolean j() {
        return false;
    }

    public boolean k(@Nullable f fVar, @Nullable i iVar) {
        return false;
    }

    public void l(@NonNull Context context, @NonNull f fVar) {
        this.f24264a = fVar;
        this.f24265b.a(fVar);
    }

    public void m(@NonNull NavigationBarMenuView navigationBarMenuView) {
        this.f24265b = navigationBarMenuView;
    }

    public void n(boolean z10) {
        this.f24266c = z10;
    }
}
