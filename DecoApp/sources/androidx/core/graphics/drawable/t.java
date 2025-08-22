package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

final class t extends Drawable.ConstantState {

    /* renamed from: a  reason: collision with root package name */
    int f8912a;

    /* renamed from: b  reason: collision with root package name */
    Drawable.ConstantState f8913b;

    /* renamed from: c  reason: collision with root package name */
    ColorStateList f8914c = null;

    /* renamed from: d  reason: collision with root package name */
    PorterDuff.Mode f8915d = r.f8903g;

    t(@Nullable t tVar) {
        if (tVar != null) {
            this.f8912a = tVar.f8912a;
            this.f8913b = tVar.f8913b;
            this.f8914c = tVar.f8914c;
            this.f8915d = tVar.f8915d;
        }
    }

    /* access modifiers changed from: package-private */
    public boolean a() {
        return this.f8913b != null;
    }

    public int getChangingConfigurations() {
        int i10 = this.f8912a;
        Drawable.ConstantState constantState = this.f8913b;
        return i10 | (constantState != null ? constantState.getChangingConfigurations() : 0);
    }

    @NonNull
    public Drawable newDrawable() {
        return newDrawable((Resources) null);
    }

    @NonNull
    public Drawable newDrawable(@Nullable Resources resources) {
        return new s(this, resources);
    }
}
