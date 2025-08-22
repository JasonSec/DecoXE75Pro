package vb;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import com.google.android.material.tabs.TabLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u000f¢\u0006\u0004\b\u0019\u0010\u001aJ\u0018\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J$\u0010\f\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u0004J\u0006\u0010\u000e\u001a\u00020\rR\u0014\u0010\u0011\u001a\u00020\u000f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0010R\u001c\u0010\u0015\u001a\n \u0013*\u0004\u0018\u00010\u00120\u00128\u0002X\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0014R\u0016\u0010\u0018\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u001b"}, d2 = {"Lvb/a;", "", "Landroid/content/Context;", "context", "", "resId", "a", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "defStyleRes", "Lkotlin/d1;", "b", "", "d", "Lcom/google/android/material/tabs/TabLayout;", "Lcom/google/android/material/tabs/TabLayout;", "mView", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "TAG", "c", "I", "tabTextSizeUnit", "<init>", "(Lcom/google/android/material/tabs/TabLayout;)V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public final class a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final TabLayout f52652a;

    /* renamed from: b  reason: collision with root package name */
    private final String f52653b = a.class.getSimpleName();

    /* renamed from: c  reason: collision with root package name */
    private int f52654c = 2;

    public a(@NotNull TabLayout tabLayout) {
        f0.p(tabLayout, "mView");
        this.f52652a = tabLayout;
    }

    private final int a(Context context, int i10) {
        if (i10 == 0) {
            return 2;
        }
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i10, b.q.TextAppearance);
        f0.o(obtainStyledAttributes, "context.obtainStyledAttr…tAppearance\n            )");
        TypedValue peekValue = obtainStyledAttributes.peekValue(b.q.TextAppearance_android_textSize);
        if (peekValue == null) {
            return 2;
        }
        obtainStyledAttributes.recycle();
        return peekValue.getComplexUnit();
    }

    public static /* synthetic */ void c(a aVar, AttributeSet attributeSet, int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            i11 = 0;
        }
        aVar.b(attributeSet, i10, i11);
    }

    public final void b(@Nullable AttributeSet attributeSet, int i10, int i11) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = this.f52652a.getContext().obtainStyledAttributes(attributeSet, b.q.TPTabLayoutBarHelper, i10, i11);
            f0.o(obtainStyledAttributes, "mView.context.obtainStyl…defStyleRes\n            )");
            int resourceId = obtainStyledAttributes.getResourceId(b.q.TPTabLayoutBarHelper_tabTextAppearance, 0);
            Context context = this.f52652a.getContext();
            f0.o(context, "mView.context");
            this.f52654c = a(context, resourceId);
            obtainStyledAttributes.recycle();
        }
    }

    public final boolean d() {
        int i10 = this.f52654c;
        return i10 == 0 || i10 == 1;
    }
}
