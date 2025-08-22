package androidx.vectordrawable.graphics.drawable;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.content.res.h;
import androidx.core.content.res.q;
import androidx.vectordrawable.graphics.drawable.b;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

public class c extends h implements b {

    /* renamed from: i  reason: collision with root package name */
    private static final String f14839i = "AnimatedVDCompat";

    /* renamed from: j  reason: collision with root package name */
    private static final String f14840j = "animated-vector";

    /* renamed from: k  reason: collision with root package name */
    private static final String f14841k = "target";

    /* renamed from: l  reason: collision with root package name */
    private static final boolean f14842l = false;

    /* renamed from: b  reason: collision with root package name */
    private C0144c f14843b;

    /* renamed from: c  reason: collision with root package name */
    private Context f14844c;

    /* renamed from: d  reason: collision with root package name */
    private ArgbEvaluator f14845d;

    /* renamed from: e  reason: collision with root package name */
    d f14846e;

    /* renamed from: f  reason: collision with root package name */
    private Animator.AnimatorListener f14847f;

    /* renamed from: g  reason: collision with root package name */
    ArrayList<b.a> f14848g;

    /* renamed from: h  reason: collision with root package name */
    final Drawable.Callback f14849h;

    class a implements Drawable.Callback {
        a() {
        }

        public void invalidateDrawable(Drawable drawable) {
            c.this.invalidateSelf();
        }

        public void scheduleDrawable(Drawable drawable, Runnable runnable, long j10) {
            c.this.scheduleSelf(runnable, j10);
        }

        public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
            c.this.unscheduleSelf(runnable);
        }
    }

    class b extends AnimatorListenerAdapter {
        b() {
        }

        public void onAnimationEnd(Animator animator) {
            ArrayList arrayList = new ArrayList(c.this.f14848g);
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((b.a) arrayList.get(i10)).b(c.this);
            }
        }

        public void onAnimationStart(Animator animator) {
            ArrayList arrayList = new ArrayList(c.this.f14848g);
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((b.a) arrayList.get(i10)).c(c.this);
            }
        }
    }

    /* renamed from: androidx.vectordrawable.graphics.drawable.c$c  reason: collision with other inner class name */
    private static class C0144c extends Drawable.ConstantState {

        /* renamed from: a  reason: collision with root package name */
        int f14852a;

        /* renamed from: b  reason: collision with root package name */
        i f14853b;

        /* renamed from: c  reason: collision with root package name */
        AnimatorSet f14854c;

        /* renamed from: d  reason: collision with root package name */
        ArrayList<Animator> f14855d;

        /* renamed from: e  reason: collision with root package name */
        androidx.collection.a<Animator, String> f14856e;

        public C0144c(Context context, C0144c cVar, Drawable.Callback callback, Resources resources) {
            if (cVar != null) {
                this.f14852a = cVar.f14852a;
                i iVar = cVar.f14853b;
                if (iVar != null) {
                    Drawable.ConstantState constantState = iVar.getConstantState();
                    this.f14853b = (i) (resources != null ? constantState.newDrawable(resources) : constantState.newDrawable());
                    i iVar2 = (i) this.f14853b.mutate();
                    this.f14853b = iVar2;
                    iVar2.setCallback(callback);
                    this.f14853b.setBounds(cVar.f14853b.getBounds());
                    this.f14853b.m(false);
                }
                ArrayList<Animator> arrayList = cVar.f14855d;
                if (arrayList != null) {
                    int size = arrayList.size();
                    this.f14855d = new ArrayList<>(size);
                    this.f14856e = new androidx.collection.a<>(size);
                    for (int i10 = 0; i10 < size; i10++) {
                        Animator animator = cVar.f14855d.get(i10);
                        Animator clone = animator.clone();
                        String str = cVar.f14856e.get(animator);
                        clone.setTarget(this.f14853b.h(str));
                        this.f14855d.add(clone);
                        this.f14856e.put(clone, str);
                    }
                    a();
                }
            }
        }

        public void a() {
            if (this.f14854c == null) {
                this.f14854c = new AnimatorSet();
            }
            this.f14854c.playTogether(this.f14855d);
        }

        public int getChangingConfigurations() {
            return this.f14852a;
        }

        public Drawable newDrawable() {
            throw new IllegalStateException("No constant state support for SDK < 24.");
        }

        public Drawable newDrawable(Resources resources) {
            throw new IllegalStateException("No constant state support for SDK < 24.");
        }
    }

    @RequiresApi(24)
    private static class d extends Drawable.ConstantState {

        /* renamed from: a  reason: collision with root package name */
        private final Drawable.ConstantState f14857a;

        public d(Drawable.ConstantState constantState) {
            this.f14857a = constantState;
        }

        public boolean canApplyTheme() {
            return this.f14857a.canApplyTheme();
        }

        public int getChangingConfigurations() {
            return this.f14857a.getChangingConfigurations();
        }

        public Drawable newDrawable() {
            c cVar = new c();
            Drawable newDrawable = this.f14857a.newDrawable();
            cVar.f14874a = newDrawable;
            newDrawable.setCallback(cVar.f14849h);
            return cVar;
        }

        public Drawable newDrawable(Resources resources) {
            c cVar = new c();
            Drawable newDrawable = this.f14857a.newDrawable(resources);
            cVar.f14874a = newDrawable;
            newDrawable.setCallback(cVar.f14849h);
            return cVar;
        }

        public Drawable newDrawable(Resources resources, Resources.Theme theme) {
            c cVar = new c();
            Drawable newDrawable = this.f14857a.newDrawable(resources, theme);
            cVar.f14874a = newDrawable;
            newDrawable.setCallback(cVar.f14849h);
            return cVar;
        }
    }

    c() {
        this((Context) null, (C0144c) null, (Resources) null);
    }

    private c(@Nullable Context context) {
        this(context, (C0144c) null, (Resources) null);
    }

    private c(@Nullable Context context, @Nullable C0144c cVar, @Nullable Resources resources) {
        this.f14845d = null;
        this.f14847f = null;
        this.f14848g = null;
        a aVar = new a();
        this.f14849h = aVar;
        this.f14844c = context;
        if (cVar != null) {
            this.f14843b = cVar;
        } else {
            this.f14843b = new C0144c(context, cVar, aVar, resources);
        }
    }

    public static void a(Drawable drawable) {
        if (drawable instanceof Animatable) {
            ((AnimatedVectorDrawable) drawable).clearAnimationCallbacks();
        }
    }

    @Nullable
    public static c e(@NonNull Context context, @DrawableRes int i10) {
        c cVar = new c(context);
        Drawable g10 = h.g(context.getResources(), i10, context.getTheme());
        cVar.f14874a = g10;
        g10.setCallback(cVar.f14849h);
        cVar.f14846e = new d(cVar.f14874a.getConstantState());
        return cVar;
    }

    public static c f(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        c cVar = new c(context);
        cVar.inflate(resources, xmlPullParser, attributeSet, theme);
        return cVar;
    }

    public static void g(Drawable drawable, b.a aVar) {
        if (drawable != null && aVar != null && (drawable instanceof Animatable)) {
            h((AnimatedVectorDrawable) drawable, aVar);
        }
    }

    @RequiresApi(23)
    private static void h(@NonNull AnimatedVectorDrawable animatedVectorDrawable, @NonNull b.a aVar) {
        animatedVectorDrawable.registerAnimationCallback(aVar.a());
    }

    private void i() {
        Animator.AnimatorListener animatorListener = this.f14847f;
        if (animatorListener != null) {
            this.f14843b.f14854c.removeListener(animatorListener);
            this.f14847f = null;
        }
    }

    private void j(String str, Animator animator) {
        animator.setTarget(this.f14843b.f14853b.h(str));
        C0144c cVar = this.f14843b;
        if (cVar.f14855d == null) {
            cVar.f14855d = new ArrayList<>();
            this.f14843b.f14856e = new androidx.collection.a<>();
        }
        this.f14843b.f14855d.add(animator);
        this.f14843b.f14856e.put(animator, str);
    }

    private void k(Animator animator) {
        ArrayList<Animator> childAnimations;
        if ((animator instanceof AnimatorSet) && (childAnimations = ((AnimatorSet) animator).getChildAnimations()) != null) {
            for (int i10 = 0; i10 < childAnimations.size(); i10++) {
                k(childAnimations.get(i10));
            }
        }
        if (animator instanceof ObjectAnimator) {
            ObjectAnimator objectAnimator = (ObjectAnimator) animator;
            String propertyName = objectAnimator.getPropertyName();
            if ("fillColor".equals(propertyName) || "strokeColor".equals(propertyName)) {
                if (this.f14845d == null) {
                    this.f14845d = new ArgbEvaluator();
                }
                objectAnimator.setEvaluator(this.f14845d);
            }
        }
    }

    public static boolean l(Drawable drawable, b.a aVar) {
        if (drawable == null || aVar == null || !(drawable instanceof Animatable)) {
            return false;
        }
        return m((AnimatedVectorDrawable) drawable, aVar);
    }

    @RequiresApi(23)
    private static boolean m(AnimatedVectorDrawable animatedVectorDrawable, b.a aVar) {
        return animatedVectorDrawable.unregisterAnimationCallback(aVar.a());
    }

    public void applyTheme(Resources.Theme theme) {
        Drawable drawable = this.f14874a;
        if (drawable != null) {
            androidx.core.graphics.drawable.d.a(drawable, theme);
        }
    }

    public void b(@NonNull b.a aVar) {
        Drawable drawable = this.f14874a;
        if (drawable != null) {
            h((AnimatedVectorDrawable) drawable, aVar);
        } else if (aVar != null) {
            if (this.f14848g == null) {
                this.f14848g = new ArrayList<>();
            }
            if (!this.f14848g.contains(aVar)) {
                this.f14848g.add(aVar);
                if (this.f14847f == null) {
                    this.f14847f = new b();
                }
                this.f14843b.f14854c.addListener(this.f14847f);
            }
        }
    }

    public void c() {
        Drawable drawable = this.f14874a;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).clearAnimationCallbacks();
            return;
        }
        i();
        ArrayList<b.a> arrayList = this.f14848g;
        if (arrayList != null) {
            arrayList.clear();
        }
    }

    public boolean canApplyTheme() {
        Drawable drawable = this.f14874a;
        if (drawable != null) {
            return androidx.core.graphics.drawable.d.b(drawable);
        }
        return false;
    }

    public /* bridge */ /* synthetic */ void clearColorFilter() {
        super.clearColorFilter();
    }

    public boolean d(@NonNull b.a aVar) {
        Drawable drawable = this.f14874a;
        if (drawable != null) {
            m((AnimatedVectorDrawable) drawable, aVar);
        }
        ArrayList<b.a> arrayList = this.f14848g;
        if (arrayList == null || aVar == null) {
            return false;
        }
        boolean remove = arrayList.remove(aVar);
        if (this.f14848g.size() == 0) {
            i();
        }
        return remove;
    }

    public void draw(Canvas canvas) {
        Drawable drawable = this.f14874a;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        this.f14843b.f14853b.draw(canvas);
        if (this.f14843b.f14854c.isStarted()) {
            invalidateSelf();
        }
    }

    public int getAlpha() {
        Drawable drawable = this.f14874a;
        return drawable != null ? androidx.core.graphics.drawable.d.d(drawable) : this.f14843b.f14853b.getAlpha();
    }

    public int getChangingConfigurations() {
        Drawable drawable = this.f14874a;
        return drawable != null ? drawable.getChangingConfigurations() : super.getChangingConfigurations() | this.f14843b.f14852a;
    }

    public ColorFilter getColorFilter() {
        Drawable drawable = this.f14874a;
        return drawable != null ? androidx.core.graphics.drawable.d.e(drawable) : this.f14843b.f14853b.getColorFilter();
    }

    public Drawable.ConstantState getConstantState() {
        if (this.f14874a != null) {
            return new d(this.f14874a.getConstantState());
        }
        return null;
    }

    public /* bridge */ /* synthetic */ Drawable getCurrent() {
        return super.getCurrent();
    }

    public int getIntrinsicHeight() {
        Drawable drawable = this.f14874a;
        return drawable != null ? drawable.getIntrinsicHeight() : this.f14843b.f14853b.getIntrinsicHeight();
    }

    public int getIntrinsicWidth() {
        Drawable drawable = this.f14874a;
        return drawable != null ? drawable.getIntrinsicWidth() : this.f14843b.f14853b.getIntrinsicWidth();
    }

    public /* bridge */ /* synthetic */ int getMinimumHeight() {
        return super.getMinimumHeight();
    }

    public /* bridge */ /* synthetic */ int getMinimumWidth() {
        return super.getMinimumWidth();
    }

    public int getOpacity() {
        Drawable drawable = this.f14874a;
        return drawable != null ? drawable.getOpacity() : this.f14843b.f14853b.getOpacity();
    }

    public /* bridge */ /* synthetic */ boolean getPadding(Rect rect) {
        return super.getPadding(rect);
    }

    public /* bridge */ /* synthetic */ int[] getState() {
        return super.getState();
    }

    public /* bridge */ /* synthetic */ Region getTransparentRegion() {
        return super.getTransparentRegion();
    }

    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        inflate(resources, xmlPullParser, attributeSet, (Resources.Theme) null);
    }

    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        TypedArray obtainAttributes;
        Drawable drawable = this.f14874a;
        if (drawable != null) {
            androidx.core.graphics.drawable.d.g(drawable, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        while (eventType != 1 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if (f14840j.equals(name)) {
                    obtainAttributes = q.s(resources, theme, attributeSet, a.M);
                    int resourceId = obtainAttributes.getResourceId(0, 0);
                    if (resourceId != 0) {
                        i e10 = i.e(resources, resourceId, theme);
                        e10.m(false);
                        e10.setCallback(this.f14849h);
                        i iVar = this.f14843b.f14853b;
                        if (iVar != null) {
                            iVar.setCallback((Drawable.Callback) null);
                        }
                        this.f14843b.f14853b = e10;
                    }
                } else if ("target".equals(name)) {
                    obtainAttributes = resources.obtainAttributes(attributeSet, a.O);
                    String string = obtainAttributes.getString(0);
                    int resourceId2 = obtainAttributes.getResourceId(1, 0);
                    if (resourceId2 != 0) {
                        Context context = this.f14844c;
                        if (context != null) {
                            j(string, e.j(context, resourceId2));
                        } else {
                            obtainAttributes.recycle();
                            throw new IllegalStateException("Context can't be null when inflating animators");
                        }
                    }
                } else {
                    continue;
                }
                obtainAttributes.recycle();
            }
            eventType = xmlPullParser.next();
        }
        this.f14843b.a();
    }

    public boolean isAutoMirrored() {
        Drawable drawable = this.f14874a;
        return drawable != null ? androidx.core.graphics.drawable.d.h(drawable) : this.f14843b.f14853b.isAutoMirrored();
    }

    public boolean isRunning() {
        Drawable drawable = this.f14874a;
        return drawable != null ? ((AnimatedVectorDrawable) drawable).isRunning() : this.f14843b.f14854c.isRunning();
    }

    public boolean isStateful() {
        Drawable drawable = this.f14874a;
        return drawable != null ? drawable.isStateful() : this.f14843b.f14853b.isStateful();
    }

    public /* bridge */ /* synthetic */ void jumpToCurrentState() {
        super.jumpToCurrentState();
    }

    public Drawable mutate() {
        Drawable drawable = this.f14874a;
        if (drawable != null) {
            drawable.mutate();
        }
        return this;
    }

    /* access modifiers changed from: protected */
    public void onBoundsChange(Rect rect) {
        Drawable drawable = this.f14874a;
        if (drawable != null) {
            drawable.setBounds(rect);
        } else {
            this.f14843b.f14853b.setBounds(rect);
        }
    }

    /* access modifiers changed from: protected */
    public boolean onLevelChange(int i10) {
        Drawable drawable = this.f14874a;
        return drawable != null ? drawable.setLevel(i10) : this.f14843b.f14853b.setLevel(i10);
    }

    /* access modifiers changed from: protected */
    public boolean onStateChange(int[] iArr) {
        Drawable drawable = this.f14874a;
        return drawable != null ? drawable.setState(iArr) : this.f14843b.f14853b.setState(iArr);
    }

    public void setAlpha(int i10) {
        Drawable drawable = this.f14874a;
        if (drawable != null) {
            drawable.setAlpha(i10);
        } else {
            this.f14843b.f14853b.setAlpha(i10);
        }
    }

    public void setAutoMirrored(boolean z10) {
        Drawable drawable = this.f14874a;
        if (drawable != null) {
            androidx.core.graphics.drawable.d.j(drawable, z10);
        } else {
            this.f14843b.f14853b.setAutoMirrored(z10);
        }
    }

    public /* bridge */ /* synthetic */ void setChangingConfigurations(int i10) {
        super.setChangingConfigurations(i10);
    }

    public /* bridge */ /* synthetic */ void setColorFilter(int i10, PorterDuff.Mode mode) {
        super.setColorFilter(i10, mode);
    }

    public void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f14874a;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f14843b.f14853b.setColorFilter(colorFilter);
        }
    }

    public /* bridge */ /* synthetic */ void setFilterBitmap(boolean z10) {
        super.setFilterBitmap(z10);
    }

    public /* bridge */ /* synthetic */ void setHotspot(float f10, float f11) {
        super.setHotspot(f10, f11);
    }

    public /* bridge */ /* synthetic */ void setHotspotBounds(int i10, int i11, int i12, int i13) {
        super.setHotspotBounds(i10, i11, i12, i13);
    }

    public /* bridge */ /* synthetic */ boolean setState(int[] iArr) {
        return super.setState(iArr);
    }

    public void setTint(int i10) {
        Drawable drawable = this.f14874a;
        if (drawable != null) {
            androidx.core.graphics.drawable.d.n(drawable, i10);
        } else {
            this.f14843b.f14853b.setTint(i10);
        }
    }

    public void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f14874a;
        if (drawable != null) {
            androidx.core.graphics.drawable.d.o(drawable, colorStateList);
        } else {
            this.f14843b.f14853b.setTintList(colorStateList);
        }
    }

    public void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f14874a;
        if (drawable != null) {
            androidx.core.graphics.drawable.d.p(drawable, mode);
        } else {
            this.f14843b.f14853b.setTintMode(mode);
        }
    }

    public boolean setVisible(boolean z10, boolean z11) {
        Drawable drawable = this.f14874a;
        if (drawable != null) {
            return drawable.setVisible(z10, z11);
        }
        this.f14843b.f14853b.setVisible(z10, z11);
        return super.setVisible(z10, z11);
    }

    public void start() {
        Drawable drawable = this.f14874a;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).start();
        } else if (!this.f14843b.f14854c.isStarted()) {
            this.f14843b.f14854c.start();
            invalidateSelf();
        }
    }

    public void stop() {
        Drawable drawable = this.f14874a;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).stop();
        } else {
            this.f14843b.f14854c.end();
        }
    }
}
