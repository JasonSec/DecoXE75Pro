package androidx.navigation.ui;

import android.graphics.drawable.Drawable;
import androidx.annotation.StringRes;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.a;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u000e\u001a\u00020\u000b\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0014J\u001c\u0010\n\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0001\u0010\t\u001a\u00020\bH\u0014R\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u0013"}, d2 = {"Landroidx/navigation/ui/b;", "Landroidx/navigation/ui/a;", "", "title", "Lkotlin/d1;", "d", "Landroid/graphics/drawable/Drawable;", "icon", "", "contentDescription", "c", "Landroidx/appcompat/app/AppCompatActivity;", "f", "Landroidx/appcompat/app/AppCompatActivity;", "activity", "Landroidx/navigation/ui/d;", "configuration", "<init>", "(Landroidx/appcompat/app/AppCompatActivity;Landroidx/navigation/ui/d;)V", "navigation-ui_release"}, k = 1, mv = {1, 6, 0})
public final class b extends a {
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final AppCompatActivity f12752f;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public b(@org.jetbrains.annotations.NotNull androidx.appcompat.app.AppCompatActivity r3, @org.jetbrains.annotations.NotNull androidx.navigation.ui.d r4) {
        /*
            r2 = this;
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.f0.p(r3, r0)
            java.lang.String r0 = "configuration"
            kotlin.jvm.internal.f0.p(r4, r0)
            androidx.appcompat.app.a$b r0 = r3.a()
            if (r0 == 0) goto L_0x001f
            android.content.Context r0 = r0.d()
            java.lang.String r1 = "checkNotNull(activity.dr… }.actionBarThemedContext"
            kotlin.jvm.internal.f0.o(r0, r1)
            r2.<init>(r0, r4)
            r2.f12752f = r3
            return
        L_0x001f:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r0 = "Activity "
            r4.append(r0)
            r4.append(r3)
            java.lang.String r3 = " does not have an DrawerToggleDelegate set"
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r3 = r3.toString()
            r4.<init>(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.navigation.ui.b.<init>(androidx.appcompat.app.AppCompatActivity, androidx.navigation.ui.d):void");
    }

    /* access modifiers changed from: protected */
    public void c(@Nullable Drawable drawable, @StringRes int i10) {
        ActionBar W0 = this.f12752f.W0();
        if (W0 != null) {
            f0.o(W0, "checkNotNull(activity.su…ortActionBar()\"\n        }");
            W0.Y(drawable != null);
            a.b a10 = this.f12752f.a();
            if (a10 != null) {
                f0.o(a10, "checkNotNull(activity.dr…leDelegate set\"\n        }");
                a10.a(drawable, i10);
                return;
            }
            throw new IllegalStateException(("Activity " + this.f12752f + " does not have an DrawerToggleDelegate set").toString());
        }
        throw new IllegalStateException(("Activity " + this.f12752f + " does not have an ActionBar set via setSupportActionBar()").toString());
    }

    /* access modifiers changed from: protected */
    public void d(@Nullable CharSequence charSequence) {
        ActionBar W0 = this.f12752f.W0();
        if (W0 != null) {
            f0.o(W0, "checkNotNull(activity.su…ortActionBar()\"\n        }");
            W0.A0(charSequence);
            return;
        }
        throw new IllegalStateException(("Activity " + this.f12752f + " does not have an ActionBar set via setSupportActionBar()").toString());
    }
}
