package com.google.android.material.animation;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.Log;
import android.util.Property;
import androidx.annotation.AnimatorRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StyleableRes;
import androidx.collection.l;
import java.util.ArrayList;
import java.util.List;

public class i {

    /* renamed from: c  reason: collision with root package name */
    private static final String f22524c = "MotionSpec";

    /* renamed from: a  reason: collision with root package name */
    private final l<String, j> f22525a = new l<>();

    /* renamed from: b  reason: collision with root package name */
    private final l<String, PropertyValuesHolder[]> f22526b = new l<>();

    private static void a(@NonNull i iVar, Animator animator) {
        if (animator instanceof ObjectAnimator) {
            ObjectAnimator objectAnimator = (ObjectAnimator) animator;
            iVar.l(objectAnimator.getPropertyName(), objectAnimator.getValues());
            iVar.m(objectAnimator.getPropertyName(), j.b(objectAnimator));
            return;
        }
        throw new IllegalArgumentException("Animator must be an ObjectAnimator: " + animator);
    }

    @NonNull
    private PropertyValuesHolder[] b(@NonNull PropertyValuesHolder[] propertyValuesHolderArr) {
        PropertyValuesHolder[] propertyValuesHolderArr2 = new PropertyValuesHolder[propertyValuesHolderArr.length];
        for (int i10 = 0; i10 < propertyValuesHolderArr.length; i10++) {
            propertyValuesHolderArr2[i10] = propertyValuesHolderArr[i10].clone();
        }
        return propertyValuesHolderArr2;
    }

    @Nullable
    public static i c(@NonNull Context context, @NonNull TypedArray typedArray, @StyleableRes int i10) {
        int resourceId;
        if (!typedArray.hasValue(i10) || (resourceId = typedArray.getResourceId(i10, 0)) == 0) {
            return null;
        }
        return d(context, resourceId);
    }

    @Nullable
    public static i d(@NonNull Context context, @AnimatorRes int i10) {
        try {
            Animator loadAnimator = AnimatorInflater.loadAnimator(context, i10);
            if (loadAnimator instanceof AnimatorSet) {
                return e(((AnimatorSet) loadAnimator).getChildAnimations());
            }
            if (loadAnimator == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(loadAnimator);
            return e(arrayList);
        } catch (Exception e10) {
            Log.w(f22524c, "Can't load animation resource ID #0x" + Integer.toHexString(i10), e10);
            return null;
        }
    }

    @NonNull
    private static i e(@NonNull List<Animator> list) {
        i iVar = new i();
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            a(iVar, list.get(i10));
        }
        return iVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        return this.f22525a.equals(((i) obj).f22525a);
    }

    @NonNull
    public <T> ObjectAnimator f(@NonNull String str, @NonNull T t10, @NonNull Property<T, ?> property) {
        ObjectAnimator ofPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(t10, g(str));
        ofPropertyValuesHolder.setProperty(property);
        h(str).a(ofPropertyValuesHolder);
        return ofPropertyValuesHolder;
    }

    @NonNull
    public PropertyValuesHolder[] g(String str) {
        if (j(str)) {
            return b(this.f22526b.get(str));
        }
        throw new IllegalArgumentException();
    }

    public j h(String str) {
        if (k(str)) {
            return this.f22525a.get(str);
        }
        throw new IllegalArgumentException();
    }

    public int hashCode() {
        return this.f22525a.hashCode();
    }

    public long i() {
        int size = this.f22525a.size();
        long j10 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            j p10 = this.f22525a.p(i10);
            j10 = Math.max(j10, p10.c() + p10.d());
        }
        return j10;
    }

    public boolean j(String str) {
        return this.f22526b.get(str) != null;
    }

    public boolean k(String str) {
        return this.f22525a.get(str) != null;
    }

    public void l(String str, PropertyValuesHolder[] propertyValuesHolderArr) {
        this.f22526b.put(str, propertyValuesHolderArr);
    }

    public void m(String str, @Nullable j jVar) {
        this.f22525a.put(str, jVar);
    }

    @NonNull
    public String toString() {
        return 10 + getClass().getName() + '{' + Integer.toHexString(System.identityHashCode(this)) + " timings: " + this.f22525a + "}\n";
    }
}
