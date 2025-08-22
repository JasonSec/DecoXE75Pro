package com.google.android.material.internal;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.widget.Checkable;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.f0;
import androidx.customview.view.AbsSavedState;
import d.a;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class CheckableImageButton extends AppCompatImageButton implements Checkable {

    /* renamed from: g  reason: collision with root package name */
    private static final int[] f23973g = {16842912};

    /* renamed from: d  reason: collision with root package name */
    private boolean f23974d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f23975e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f23976f;

    static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* renamed from: c  reason: collision with root package name */
        boolean f23977c;

        class a implements Parcelable.ClassLoaderCreator<SavedState> {
            a() {
            }

            @NonNull
            /* renamed from: a */
            public SavedState createFromParcel(@NonNull Parcel parcel) {
                return new SavedState(parcel, (ClassLoader) null);
            }

            @NonNull
            /* renamed from: b */
            public SavedState createFromParcel(@NonNull Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @NonNull
            /* renamed from: c */
            public SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }
        }

        public SavedState(@NonNull Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            c(parcel);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        private void c(@NonNull Parcel parcel) {
            boolean z10 = true;
            if (parcel.readInt() != 1) {
                z10 = false;
            }
            this.f23977c = z10;
        }

        public void writeToParcel(@NonNull Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f23977c ? 1 : 0);
        }
    }

    class a extends androidx.core.view.a {
        a() {
        }

        public void B(View view, @NonNull AccessibilityEvent accessibilityEvent) {
            super.B(view, accessibilityEvent);
            accessibilityEvent.setChecked(CheckableImageButton.this.isChecked());
        }

        public void C(View view, @NonNull f0 f0Var) {
            super.C(view, f0Var);
            f0Var.X0(CheckableImageButton.this.a());
            f0Var.Y0(CheckableImageButton.this.isChecked());
        }
    }

    public CheckableImageButton(Context context) {
        this(context, (AttributeSet) null);
    }

    public CheckableImageButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, a.b.imageButtonStyle);
    }

    public CheckableImageButton(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f23975e = true;
        this.f23976f = true;
        ViewCompat.B1(this, new a());
    }

    public boolean a() {
        return this.f23975e;
    }

    public boolean b() {
        return this.f23976f;
    }

    public boolean isChecked() {
        return this.f23974d;
    }

    public int[] onCreateDrawableState(int i10) {
        if (!this.f23974d) {
            return super.onCreateDrawableState(i10);
        }
        int[] iArr = f23973g;
        return View.mergeDrawableStates(super.onCreateDrawableState(i10 + iArr.length), iArr);
    }

    /* access modifiers changed from: protected */
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.b());
        setChecked(savedState.f23977c);
    }

    /* access modifiers changed from: protected */
    @NonNull
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f23977c = this.f23974d;
        return savedState;
    }

    public void setCheckable(boolean z10) {
        if (this.f23975e != z10) {
            this.f23975e = z10;
            sendAccessibilityEvent(0);
        }
    }

    public void setChecked(boolean z10) {
        if (this.f23975e && this.f23974d != z10) {
            this.f23974d = z10;
            refreshDrawableState();
            sendAccessibilityEvent(2048);
        }
    }

    public void setPressable(boolean z10) {
        this.f23976f = z10;
    }

    public void setPressed(boolean z10) {
        if (this.f23976f) {
            super.setPressed(z10);
        }
    }

    public void toggle() {
        setChecked(!this.f23974d);
    }
}
