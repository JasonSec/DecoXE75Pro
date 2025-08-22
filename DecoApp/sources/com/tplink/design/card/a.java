package com.tplink.design.card;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.annotation.RequiresApi;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.Nullable;
import yb.g;

@RequiresApi(21)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\"\u0010#J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002JH\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000bH\u0016J\u001a\u0010\u0011\u001a\u00020\u000f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0016J\b\u0010\u0012\u001a\u00020\u000fH\u0016J\u001a\u0010\u0013\u001a\u00020\u000f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000e\u001a\u00020\u000bH\u0016J\u0012\u0010\u0014\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u0015\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u0016\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u0017\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u001a\u0010\u0018\u001a\u00020\u000f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\r\u001a\u00020\u000bH\u0016J\u0012\u0010\u0019\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u001a\u001a\u00020\u000f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u001b\u001a\u00020\u000f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u001c\u001a\u00020\u000f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u001c\u0010\u001e\u001a\u00020\u000f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u001d\u001a\u0004\u0018\u00010\bH\u0016J&\u0010 \u001a\u00020\u000f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u001d\u001a\u0004\u0018\u00010\b2\b\u0010\u001f\u001a\u0004\u0018\u00010\bH\u0016J\u0014\u0010!\u001a\u0004\u0018\u00010\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006$"}, d2 = {"Lcom/tplink/design/card/a;", "Lcom/tplink/design/card/c;", "Lcom/tplink/design/card/b;", "cardView", "Lcom/tplink/design/card/f;", "q", "Landroid/content/Context;", "context", "Landroid/content/res/ColorStateList;", "backgroundColor", "backgroundColorHighContrast", "", "radius", "elevation", "maxElevation", "Lkotlin/d1;", "m", "c", "a", "b", "n", "j", "p", "k", "e", "g", "o", "d", "l", "color", "i", "colorHighContrast", "h", "f", "<init>", "()V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public final class a implements c {
    private final f q(b bVar) {
        f0.m(bVar);
        Drawable d10 = bVar.d();
        f0.n(d10, "null cannot be cast to non-null type com.tplink.design.card.RoundRectDrawable");
        return (f) d10;
    }

    public void a() {
    }

    public void b(@Nullable b bVar, float f10) {
        f q10 = q(bVar);
        f0.m(bVar);
        q10.g(f10, bVar.c(), bVar.f());
        o(bVar);
    }

    public void c(@Nullable b bVar, float f10) {
        q(bVar).h(f10);
    }

    public void d(@Nullable b bVar) {
        b(bVar, n(bVar));
    }

    public void e(@Nullable b bVar, float f10) {
        f0.m(bVar);
        bVar.g().setElevation(f10);
    }

    @Nullable
    public ColorStateList f(@Nullable b bVar) {
        return q(bVar).b();
    }

    public float g(@Nullable b bVar) {
        f0.m(bVar);
        return bVar.g().getElevation();
    }

    public void h(@Nullable b bVar, @Nullable ColorStateList colorStateList, @Nullable ColorStateList colorStateList2) {
        if (!g.f53357a.f() || colorStateList2 == null) {
            i(bVar, colorStateList);
        } else {
            i(bVar, colorStateList2);
        }
    }

    public void i(@Nullable b bVar, @Nullable ColorStateList colorStateList) {
        q(bVar).f(colorStateList);
    }

    public float j(@Nullable b bVar) {
        return k(bVar) * ((float) 2);
    }

    public float k(@Nullable b bVar) {
        return q(bVar).d();
    }

    public void l(@Nullable b bVar) {
        b(bVar, n(bVar));
    }

    public void m(@Nullable b bVar, @Nullable Context context, @Nullable ColorStateList colorStateList, @Nullable ColorStateList colorStateList2, float f10, float f11, float f12) {
        f fVar = (!g.f53357a.f() || colorStateList2 == null) ? new f(colorStateList, f10) : new f(colorStateList2, f10);
        f0.m(bVar);
        bVar.b(fVar);
        View g10 = bVar.g();
        g10.setClipToOutline(true);
        g10.setElevation(f11);
        b(bVar, f12);
    }

    public float n(@Nullable b bVar) {
        return q(bVar).c();
    }

    public void o(@Nullable b bVar) {
        f0.m(bVar);
        if (!bVar.c()) {
            bVar.a(0, 0, 0, 0);
            return;
        }
        float n10 = n(bVar);
        float k10 = k(bVar);
        int ceil = (int) Math.ceil((double) g.c(n10, k10, bVar.f()));
        int ceil2 = (int) Math.ceil((double) g.d(n10, k10, bVar.f()));
        bVar.a(ceil, ceil2, ceil, ceil2);
    }

    public float p(@Nullable b bVar) {
        return k(bVar) * ((float) 2);
    }
}
