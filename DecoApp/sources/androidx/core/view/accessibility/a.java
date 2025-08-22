package androidx.core.view.accessibility;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;

public final class a extends ClickableSpan {
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})

    /* renamed from: d  reason: collision with root package name */
    public static final String f9676d = "ACCESSIBILITY_CLICKABLE_SPAN_ID";

    /* renamed from: a  reason: collision with root package name */
    private final int f9677a;

    /* renamed from: b  reason: collision with root package name */
    private final f0 f9678b;

    /* renamed from: c  reason: collision with root package name */
    private final int f9679c;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public a(int i10, @NonNull f0 f0Var, int i11) {
        this.f9677a = i10;
        this.f9678b = f0Var;
        this.f9679c = i11;
    }

    public void onClick(@NonNull View view) {
        Bundle bundle = new Bundle();
        bundle.putInt(f9676d, this.f9677a);
        this.f9678b.K0(this.f9679c, bundle);
    }
}
