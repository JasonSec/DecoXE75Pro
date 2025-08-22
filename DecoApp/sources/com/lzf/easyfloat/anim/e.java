package com.lzf.easyfloat.anim;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import com.lzf.easyfloat.enums.SidePattern;
import com.lzf.easyfloat.interfaces.d;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b!\u0010\"J*\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\n\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\f\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0018\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000eH\u0002J\"\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\"\u0010\u0014\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016R\u0016\u0010\u0017\u001a\u00020\u00158\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0016R\u0016\u0010\u0018\u001a\u00020\u00158\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0016R\u0016\u0010\u0019\u001a\u00020\u00158\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u0016R\u0016\u0010\u001a\u001a\u00020\u00158\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0016R\u0016\u0010\u001b\u001a\u00020\u00158\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0016R\u0016\u0010\u001c\u001a\u00020\u00158\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0016R\u0016\u0010\u001f\u001a\u00020\u001d8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u001eR\u0016\u0010 \u001a\u00020\u001d8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u001e¨\u0006#"}, d2 = {"Lcom/lzf/easyfloat/anim/e;", "Lcom/lzf/easyfloat/interfaces/d;", "Landroid/view/View;", "view", "Lcom/lzf/easyfloat/enums/SidePattern;", "sidePattern", "Lkotlin/Triple;", "", "", "c", "f", "g", "h", "d", "Landroid/view/ViewGroup;", "parentView", "Lkotlin/d1;", "e", "Landroid/animation/Animator;", "b", "a", "", "I", "leftDistance", "rightDistance", "topDistance", "bottomDistance", "minX", "minY", "Landroid/graphics/Rect;", "Landroid/graphics/Rect;", "floatRect", "parentRect", "<init>", "()V", "easyfloat_release"}, k = 1, mv = {1, 4, 0})
public class e implements d {

    /* renamed from: a  reason: collision with root package name */
    private int f27653a;

    /* renamed from: b  reason: collision with root package name */
    private int f27654b;

    /* renamed from: c  reason: collision with root package name */
    private int f27655c;

    /* renamed from: d  reason: collision with root package name */
    private int f27656d;

    /* renamed from: e  reason: collision with root package name */
    private int f27657e;

    /* renamed from: f  reason: collision with root package name */
    private int f27658f;

    /* renamed from: g  reason: collision with root package name */
    private Rect f27659g = new Rect();

    /* renamed from: h  reason: collision with root package name */
    private Rect f27660h = new Rect();

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x002c, code lost:
        if (r3.f27653a < r3.f27654b) goto L_0x003e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0034, code lost:
        r5 = h(r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0039, code lost:
        r5 = g(r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x003e, code lost:
        r5 = f(r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0042, code lost:
        r0 = "translationX";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0048, code lost:
        if (r3.f27655c < r3.f27656d) goto L_0x0034;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x004f, code lost:
        if (kotlin.jvm.internal.f0.g(r0, "translationX") == false) goto L_0x0056;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0051, code lost:
        r4 = r4.getTranslationX();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0056, code lost:
        r4 = r4.getTranslationY();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0067, code lost:
        return new kotlin.Triple<>(r0, java.lang.Float.valueOf(r5), java.lang.Float.valueOf(r4));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0019, code lost:
        if (r3.f27653a < r3.f27654b) goto L_0x003e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0020, code lost:
        if (r3.f27655c < r3.f27656d) goto L_0x0034;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0023, code lost:
        r5 = d(r4);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final kotlin.Triple<java.lang.String, java.lang.Float, java.lang.Float> c(android.view.View r4, com.lzf.easyfloat.enums.SidePattern r5) {
        /*
            r3 = this;
            int[] r0 = com.lzf.easyfloat.anim.d.f27652a
            int r5 = r5.ordinal()
            r5 = r0[r5]
            java.lang.String r0 = "translationY"
            java.lang.String r1 = "translationX"
            switch(r5) {
                case 1: goto L_0x003e;
                case 2: goto L_0x003e;
                case 3: goto L_0x0039;
                case 4: goto L_0x0039;
                case 5: goto L_0x0034;
                case 6: goto L_0x0034;
                case 7: goto L_0x002f;
                case 8: goto L_0x002f;
                case 9: goto L_0x0028;
                case 10: goto L_0x0028;
                case 11: goto L_0x0028;
                case 12: goto L_0x001c;
                case 13: goto L_0x001c;
                default: goto L_0x000f;
            }
        L_0x000f:
            int r5 = r3.f27657e
            int r2 = r3.f27658f
            if (r5 > r2) goto L_0x0044
            int r5 = r3.f27653a
            int r0 = r3.f27654b
            if (r5 >= r0) goto L_0x0039
            goto L_0x003e
        L_0x001c:
            int r5 = r3.f27655c
            int r2 = r3.f27656d
            if (r5 >= r2) goto L_0x0023
            goto L_0x0034
        L_0x0023:
            float r5 = r3.d(r4)
            goto L_0x004b
        L_0x0028:
            int r5 = r3.f27653a
            int r0 = r3.f27654b
            if (r5 >= r0) goto L_0x0039
            goto L_0x003e
        L_0x002f:
            float r5 = r3.g(r4)
            goto L_0x004b
        L_0x0034:
            float r5 = r3.h(r4)
            goto L_0x004b
        L_0x0039:
            float r5 = r3.g(r4)
            goto L_0x0042
        L_0x003e:
            float r5 = r3.f(r4)
        L_0x0042:
            r0 = r1
            goto L_0x004b
        L_0x0044:
            int r5 = r3.f27655c
            int r2 = r3.f27656d
            if (r5 >= r2) goto L_0x0023
            goto L_0x0034
        L_0x004b:
            boolean r1 = kotlin.jvm.internal.f0.g(r0, r1)
            if (r1 == 0) goto L_0x0056
            float r4 = r4.getTranslationX()
            goto L_0x005a
        L_0x0056:
            float r4 = r4.getTranslationY()
        L_0x005a:
            kotlin.Triple r1 = new kotlin.Triple
            java.lang.Float r5 = java.lang.Float.valueOf(r5)
            java.lang.Float r4 = java.lang.Float.valueOf(r4)
            r1.<init>(r0, r5, r4)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lzf.easyfloat.anim.e.c(android.view.View, com.lzf.easyfloat.enums.SidePattern):kotlin.Triple");
    }

    private final float d(View view) {
        return ((float) (this.f27656d + view.getHeight())) + view.getTranslationY();
    }

    private final void e(View view, ViewGroup viewGroup) {
        view.getGlobalVisibleRect(this.f27659g);
        viewGroup.getGlobalVisibleRect(this.f27660h);
        Rect rect = this.f27659g;
        int i10 = rect.left;
        this.f27653a = i10;
        Rect rect2 = this.f27660h;
        int i11 = rect2.right - rect.right;
        this.f27654b = i11;
        this.f27655c = rect.top - rect2.top;
        this.f27656d = rect2.bottom - rect.bottom;
        this.f27657e = Math.min(i10, i11);
        this.f27658f = Math.min(this.f27655c, this.f27656d);
    }

    private final float f(View view) {
        return ((float) (-(this.f27653a + view.getWidth()))) + view.getTranslationX();
    }

    private final float g(View view) {
        return ((float) (this.f27654b + view.getWidth())) + view.getTranslationX();
    }

    private final float h(View view) {
        return ((float) (-(this.f27655c + view.getHeight()))) + view.getTranslationY();
    }

    @Nullable
    public Animator a(@NotNull View view, @NotNull ViewGroup viewGroup, @NotNull SidePattern sidePattern) {
        f0.q(view, "view");
        f0.q(viewGroup, "parentView");
        f0.q(sidePattern, "sidePattern");
        e(view, viewGroup);
        Triple<String, Float, Float> c10 = c(view, sidePattern);
        return ObjectAnimator.ofFloat(view, c10.component1(), new float[]{c10.component3().floatValue(), c10.component2().floatValue()}).setDuration(500);
    }

    @Nullable
    public Animator b(@NotNull View view, @NotNull ViewGroup viewGroup, @NotNull SidePattern sidePattern) {
        f0.q(view, "view");
        f0.q(viewGroup, "parentView");
        f0.q(sidePattern, "sidePattern");
        e(view, viewGroup);
        Triple<String, Float, Float> c10 = c(view, sidePattern);
        return ObjectAnimator.ofFloat(view, c10.component1(), new float[]{c10.component2().floatValue(), c10.component3().floatValue()}).setDuration(500);
    }
}
