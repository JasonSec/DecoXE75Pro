package com.airbnb.lottie;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.DrawableRes;
import androidx.annotation.FloatRange;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RawRes;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.view.ViewCompat;
import com.airbnb.lottie.q;
import com.airbnb.lottie.utils.f;
import com.airbnb.lottie.utils.j;
import com.airbnb.lottie.value.l;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class LottieAnimationView extends AppCompatImageView {

    /* renamed from: v  reason: collision with root package name */
    private static final String f16488v = "LottieAnimationView";
    /* access modifiers changed from: private */

    /* renamed from: w  reason: collision with root package name */
    public static final i<Throwable> f16489w = new a();

    /* renamed from: d  reason: collision with root package name */
    private final i<f> f16490d = new b();

    /* renamed from: e  reason: collision with root package name */
    private final i<Throwable> f16491e = new c();
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    public i<Throwable> f16492f;
    /* access modifiers changed from: private */
    @DrawableRes

    /* renamed from: g  reason: collision with root package name */
    public int f16493g = 0;

    /* renamed from: h  reason: collision with root package name */
    private final LottieDrawable f16494h = new LottieDrawable();

    /* renamed from: i  reason: collision with root package name */
    private boolean f16495i;

    /* renamed from: j  reason: collision with root package name */
    private String f16496j;
    @RawRes

    /* renamed from: k  reason: collision with root package name */
    private int f16497k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f16498l = false;

    /* renamed from: m  reason: collision with root package name */
    private boolean f16499m = false;

    /* renamed from: n  reason: collision with root package name */
    private boolean f16500n = false;

    /* renamed from: o  reason: collision with root package name */
    private boolean f16501o = false;

    /* renamed from: p  reason: collision with root package name */
    private boolean f16502p = true;

    /* renamed from: q  reason: collision with root package name */
    private RenderMode f16503q = RenderMode.AUTOMATIC;

    /* renamed from: r  reason: collision with root package name */
    private Set<k> f16504r = new HashSet();

    /* renamed from: s  reason: collision with root package name */
    private int f16505s = 0;
    @Nullable

    /* renamed from: t  reason: collision with root package name */
    private n<f> f16506t;
    @Nullable

    /* renamed from: u  reason: collision with root package name */
    private f f16507u;

    private static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* renamed from: a  reason: collision with root package name */
        String f16508a;

        /* renamed from: b  reason: collision with root package name */
        int f16509b;

        /* renamed from: c  reason: collision with root package name */
        float f16510c;

        /* renamed from: d  reason: collision with root package name */
        boolean f16511d;

        /* renamed from: e  reason: collision with root package name */
        String f16512e;

        /* renamed from: f  reason: collision with root package name */
        int f16513f;

        /* renamed from: g  reason: collision with root package name */
        int f16514g;

        class a implements Parcelable.Creator<SavedState> {
            a() {
            }

            /* renamed from: a */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, (a) null);
            }

            /* renamed from: b */
            public SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }
        }

        private SavedState(Parcel parcel) {
            super(parcel);
            this.f16508a = parcel.readString();
            this.f16510c = parcel.readFloat();
            this.f16511d = parcel.readInt() != 1 ? false : true;
            this.f16512e = parcel.readString();
            this.f16513f = parcel.readInt();
            this.f16514g = parcel.readInt();
        }

        /* synthetic */ SavedState(Parcel parcel, a aVar) {
            this(parcel);
        }

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeString(this.f16508a);
            parcel.writeFloat(this.f16510c);
            parcel.writeInt(this.f16511d ? 1 : 0);
            parcel.writeString(this.f16512e);
            parcel.writeInt(this.f16513f);
            parcel.writeInt(this.f16514g);
        }
    }

    class a implements i<Throwable> {
        a() {
        }

        /* renamed from: a */
        public void onResult(Throwable th2) {
            if (j.k(th2)) {
                f.f("Unable to load composition.", th2);
                return;
            }
            throw new IllegalStateException("Unable to parse composition", th2);
        }
    }

    class b implements i<f> {
        b() {
        }

        /* renamed from: a */
        public void onResult(f fVar) {
            LottieAnimationView.this.setComposition(fVar);
        }
    }

    class c implements i<Throwable> {
        c() {
        }

        /* renamed from: a */
        public void onResult(Throwable th2) {
            if (LottieAnimationView.this.f16493g != 0) {
                LottieAnimationView lottieAnimationView = LottieAnimationView.this;
                lottieAnimationView.setImageResource(lottieAnimationView.f16493g);
            }
            (LottieAnimationView.this.f16492f == null ? LottieAnimationView.f16489w : LottieAnimationView.this.f16492f).onResult(th2);
        }
    }

    class d extends com.airbnb.lottie.value.j<T> {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ l f16517d;

        d(l lVar) {
            this.f16517d = lVar;
        }

        public T a(com.airbnb.lottie.value.b<T> bVar) {
            return this.f16517d.a(bVar);
        }
    }

    static /* synthetic */ class e {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f16519a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|(3:5|6|8)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        static {
            /*
                com.airbnb.lottie.RenderMode[] r0 = com.airbnb.lottie.RenderMode.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f16519a = r0
                com.airbnb.lottie.RenderMode r1 = com.airbnb.lottie.RenderMode.HARDWARE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f16519a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.airbnb.lottie.RenderMode r1 = com.airbnb.lottie.RenderMode.SOFTWARE     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f16519a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.airbnb.lottie.RenderMode r1 = com.airbnb.lottie.RenderMode.AUTOMATIC     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.LottieAnimationView.e.<clinit>():void");
        }
    }

    public LottieAnimationView(Context context) {
        super(context);
        v((AttributeSet) null);
    }

    public LottieAnimationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        v(attributeSet);
    }

    public LottieAnimationView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        v(attributeSet);
    }

    private void o() {
        n<f> nVar = this.f16506t;
        if (nVar != null) {
            nVar.k(this.f16490d);
            this.f16506t.j(this.f16491e);
        }
    }

    private void p() {
        this.f16507u = null;
        this.f16494h.l();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0034, code lost:
        if (r3 != false) goto L_0x0036;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void s() {
        /*
            r5 = this;
            int[] r0 = com.airbnb.lottie.LottieAnimationView.e.f16519a
            com.airbnb.lottie.RenderMode r1 = r5.f16503q
            int r1 = r1.ordinal()
            r0 = r0[r1]
            r1 = 2
            r2 = 1
            if (r0 == r2) goto L_0x0036
            if (r0 == r1) goto L_0x0013
            r3 = 3
            if (r0 == r3) goto L_0x0015
        L_0x0013:
            r1 = r2
            goto L_0x0036
        L_0x0015:
            com.airbnb.lottie.f r0 = r5.f16507u
            r3 = 0
            if (r0 == 0) goto L_0x0027
            boolean r0 = r0.r()
            if (r0 == 0) goto L_0x0027
            int r0 = android.os.Build.VERSION.SDK_INT
            r4 = 28
            if (r0 >= r4) goto L_0x0027
            goto L_0x0034
        L_0x0027:
            com.airbnb.lottie.f r0 = r5.f16507u
            if (r0 == 0) goto L_0x0033
            int r0 = r0.m()
            r4 = 4
            if (r0 <= r4) goto L_0x0033
            goto L_0x0034
        L_0x0033:
            r3 = r2
        L_0x0034:
            if (r3 == 0) goto L_0x0013
        L_0x0036:
            int r0 = r5.getLayerType()
            if (r1 == r0) goto L_0x0040
            r0 = 0
            r5.setLayerType(r1, r0)
        L_0x0040:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.LottieAnimationView.s():void");
    }

    private void setCompositionTask(n<f> nVar) {
        p();
        o();
        this.f16506t = nVar.f(this.f16490d).e(this.f16491e);
    }

    private void v(@Nullable AttributeSet attributeSet) {
        String string;
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, q.l.LottieAnimationView);
        boolean z10 = false;
        if (!isInEditMode()) {
            this.f16502p = obtainStyledAttributes.getBoolean(q.l.LottieAnimationView_lottie_cacheComposition, true);
            int i10 = q.l.LottieAnimationView_lottie_rawRes;
            boolean hasValue = obtainStyledAttributes.hasValue(i10);
            int i11 = q.l.LottieAnimationView_lottie_fileName;
            boolean hasValue2 = obtainStyledAttributes.hasValue(i11);
            int i12 = q.l.LottieAnimationView_lottie_url;
            boolean hasValue3 = obtainStyledAttributes.hasValue(i12);
            if (!hasValue || !hasValue2) {
                if (hasValue) {
                    int resourceId = obtainStyledAttributes.getResourceId(i10, 0);
                    if (resourceId != 0) {
                        setAnimation(resourceId);
                    }
                } else if (hasValue2) {
                    String string2 = obtainStyledAttributes.getString(i11);
                    if (string2 != null) {
                        setAnimation(string2);
                    }
                } else if (hasValue3 && (string = obtainStyledAttributes.getString(i12)) != null) {
                    setAnimationFromUrl(string);
                }
                setFallbackResource(obtainStyledAttributes.getResourceId(q.l.LottieAnimationView_lottie_fallbackRes, 0));
            } else {
                throw new IllegalArgumentException("lottie_rawRes and lottie_fileName cannot be used at the same time. Please use only one at once.");
            }
        }
        if (obtainStyledAttributes.getBoolean(q.l.LottieAnimationView_lottie_autoPlay, false)) {
            this.f16500n = true;
            this.f16501o = true;
        }
        if (obtainStyledAttributes.getBoolean(q.l.LottieAnimationView_lottie_loop, false)) {
            this.f16494h.t0(-1);
        }
        int i13 = q.l.LottieAnimationView_lottie_repeatMode;
        if (obtainStyledAttributes.hasValue(i13)) {
            setRepeatMode(obtainStyledAttributes.getInt(i13, 1));
        }
        int i14 = q.l.LottieAnimationView_lottie_repeatCount;
        if (obtainStyledAttributes.hasValue(i14)) {
            setRepeatCount(obtainStyledAttributes.getInt(i14, -1));
        }
        int i15 = q.l.LottieAnimationView_lottie_speed;
        if (obtainStyledAttributes.hasValue(i15)) {
            setSpeed(obtainStyledAttributes.getFloat(i15, 1.0f));
        }
        setImageAssetsFolder(obtainStyledAttributes.getString(q.l.LottieAnimationView_lottie_imageAssetsFolder));
        setProgress(obtainStyledAttributes.getFloat(q.l.LottieAnimationView_lottie_progress, 0.0f));
        r(obtainStyledAttributes.getBoolean(q.l.LottieAnimationView_lottie_enableMergePathsForKitKatAndAbove, false));
        int i16 = q.l.LottieAnimationView_lottie_colorFilter;
        if (obtainStyledAttributes.hasValue(i16)) {
            l(new com.airbnb.lottie.model.d("**"), l.C, new com.airbnb.lottie.value.j(new r(obtainStyledAttributes.getColor(i16, 0))));
        }
        int i17 = q.l.LottieAnimationView_lottie_scale;
        if (obtainStyledAttributes.hasValue(i17)) {
            this.f16494h.w0(obtainStyledAttributes.getFloat(i17, 1.0f));
        }
        int i18 = q.l.LottieAnimationView_lottie_renderMode;
        if (obtainStyledAttributes.hasValue(i18)) {
            RenderMode renderMode = RenderMode.AUTOMATIC;
            int i19 = obtainStyledAttributes.getInt(i18, renderMode.ordinal());
            if (i19 >= RenderMode.values().length) {
                i19 = renderMode.ordinal();
            }
            setRenderMode(RenderMode.values()[i19]);
        }
        if (getScaleType() != null) {
            this.f16494h.x0(getScaleType());
        }
        obtainStyledAttributes.recycle();
        LottieDrawable lottieDrawable = this.f16494h;
        if (j.f(getContext()) != 0.0f) {
            z10 = true;
        }
        lottieDrawable.z0(Boolean.valueOf(z10));
        s();
        this.f16495i = true;
    }

    @MainThread
    public void A() {
        if (isShown()) {
            this.f16494h.T();
            s();
            return;
        }
        this.f16498l = true;
    }

    public void B() {
        this.f16494h.U();
    }

    public void C() {
        this.f16504r.clear();
    }

    public void D() {
        this.f16494h.V();
    }

    public void E(Animator.AnimatorListener animatorListener) {
        this.f16494h.W(animatorListener);
    }

    public boolean F(@NonNull k kVar) {
        return this.f16504r.remove(kVar);
    }

    public void G(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.f16494h.X(animatorUpdateListener);
    }

    public List<com.airbnb.lottie.model.d> H(com.airbnb.lottie.model.d dVar) {
        return this.f16494h.Y(dVar);
    }

    @MainThread
    public void I() {
        if (isShown()) {
            this.f16494h.Z();
            s();
            return;
        }
        this.f16498l = false;
        this.f16499m = true;
    }

    public void J() {
        this.f16494h.a0();
    }

    @Nullable
    public Bitmap K(String str, @Nullable Bitmap bitmap) {
        return this.f16494h.B0(str, bitmap);
    }

    public void buildDrawingCache(boolean z10) {
        e.a("buildDrawingCache");
        this.f16505s++;
        super.buildDrawingCache(z10);
        if (this.f16505s == 1 && getWidth() > 0 && getHeight() > 0 && getLayerType() == 1 && getDrawingCache(z10) == null) {
            setRenderMode(RenderMode.HARDWARE);
        }
        this.f16505s--;
        e.b("buildDrawingCache");
    }

    @Nullable
    public f getComposition() {
        return this.f16507u;
    }

    public long getDuration() {
        f fVar = this.f16507u;
        if (fVar != null) {
            return (long) fVar.d();
        }
        return 0;
    }

    public int getFrame() {
        return this.f16494h.w();
    }

    @Nullable
    public String getImageAssetsFolder() {
        return this.f16494h.z();
    }

    public float getMaxFrame() {
        return this.f16494h.A();
    }

    public float getMinFrame() {
        return this.f16494h.C();
    }

    @Nullable
    public p getPerformanceTracker() {
        return this.f16494h.D();
    }

    @FloatRange(from = 0.0d, to = 1.0d)
    public float getProgress() {
        return this.f16494h.E();
    }

    public int getRepeatCount() {
        return this.f16494h.F();
    }

    public int getRepeatMode() {
        return this.f16494h.G();
    }

    public float getScale() {
        return this.f16494h.H();
    }

    public float getSpeed() {
        return this.f16494h.I();
    }

    public void i(Animator.AnimatorListener animatorListener) {
        this.f16494h.f(animatorListener);
    }

    public void invalidateDrawable(@NonNull Drawable drawable) {
        Drawable drawable2 = getDrawable();
        LottieDrawable lottieDrawable = this.f16494h;
        if (drawable2 == lottieDrawable) {
            super.invalidateDrawable(lottieDrawable);
        } else {
            super.invalidateDrawable(drawable);
        }
    }

    public void j(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.f16494h.g(animatorUpdateListener);
    }

    public boolean k(@NonNull k kVar) {
        f fVar = this.f16507u;
        if (fVar != null) {
            kVar.a(fVar);
        }
        return this.f16504r.add(kVar);
    }

    public <T> void l(com.airbnb.lottie.model.d dVar, T t10, com.airbnb.lottie.value.j<T> jVar) {
        this.f16494h.h(dVar, t10, jVar);
    }

    public <T> void m(com.airbnb.lottie.model.d dVar, T t10, l<T> lVar) {
        this.f16494h.h(dVar, t10, new d(lVar));
    }

    @MainThread
    public void n() {
        this.f16500n = false;
        this.f16499m = false;
        this.f16498l = false;
        this.f16494h.k();
        s();
    }

    /* access modifiers changed from: protected */
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f16501o || this.f16500n) {
            A();
            this.f16501o = false;
            this.f16500n = false;
        }
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        if (w()) {
            n();
            this.f16500n = true;
        }
        super.onDetachedFromWindow();
    }

    /* access modifiers changed from: protected */
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        String str = savedState.f16508a;
        this.f16496j = str;
        if (!TextUtils.isEmpty(str)) {
            setAnimation(this.f16496j);
        }
        int i10 = savedState.f16509b;
        this.f16497k = i10;
        if (i10 != 0) {
            setAnimation(i10);
        }
        setProgress(savedState.f16510c);
        if (savedState.f16511d) {
            A();
        }
        this.f16494h.g0(savedState.f16512e);
        setRepeatMode(savedState.f16513f);
        setRepeatCount(savedState.f16514g);
    }

    /* access modifiers changed from: protected */
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f16508a = this.f16496j;
        savedState.f16509b = this.f16497k;
        savedState.f16510c = this.f16494h.E();
        savedState.f16511d = this.f16494h.N() || (!ViewCompat.O0(this) && this.f16500n);
        savedState.f16512e = this.f16494h.z();
        savedState.f16513f = this.f16494h.G();
        savedState.f16514g = this.f16494h.F();
        return savedState;
    }

    /* access modifiers changed from: protected */
    public void onVisibilityChanged(@NonNull View view, int i10) {
        if (this.f16495i) {
            if (isShown()) {
                if (this.f16499m) {
                    I();
                } else if (this.f16498l) {
                    A();
                }
                this.f16499m = false;
                this.f16498l = false;
            } else if (w()) {
                z();
                this.f16499m = true;
            }
        }
    }

    public void q() {
        this.f16494h.m();
    }

    public void r(boolean z10) {
        this.f16494h.q(z10);
    }

    public void setAnimation(@RawRes int i10) {
        this.f16497k = i10;
        this.f16496j = null;
        setCompositionTask(this.f16502p ? g.s(getContext(), i10) : g.t(getContext(), i10, (String) null));
    }

    public void setAnimation(InputStream inputStream, @Nullable String str) {
        setCompositionTask(g.j(inputStream, str));
    }

    public void setAnimation(String str) {
        this.f16496j = str;
        this.f16497k = 0;
        setCompositionTask(this.f16502p ? g.e(getContext(), str) : g.f(getContext(), str, (String) null));
    }

    @Deprecated
    public void setAnimationFromJson(String str) {
        setAnimationFromJson(str, (String) null);
    }

    public void setAnimationFromJson(String str, @Nullable String str2) {
        setAnimation(new ByteArrayInputStream(str.getBytes()), str2);
    }

    public void setAnimationFromUrl(String str) {
        setCompositionTask(this.f16502p ? g.w(getContext(), str) : g.x(getContext(), str, (String) null));
    }

    public void setAnimationFromUrl(String str, @Nullable String str2) {
        setCompositionTask(g.x(getContext(), str, str2));
    }

    public void setApplyingOpacityToLayersEnabled(boolean z10) {
        this.f16494h.b0(z10);
    }

    public void setCacheComposition(boolean z10) {
        this.f16502p = z10;
    }

    public void setComposition(@NonNull f fVar) {
        if (e.f16781a) {
            String str = f16488v;
            Log.v(str, "Set Composition \n" + fVar);
        }
        this.f16494h.setCallback(this);
        this.f16507u = fVar;
        boolean c02 = this.f16494h.c0(fVar);
        s();
        if (getDrawable() != this.f16494h || c02) {
            onVisibilityChanged(this, getVisibility());
            requestLayout();
            for (k a10 : this.f16504r) {
                a10.a(fVar);
            }
        }
    }

    public void setFailureListener(@Nullable i<Throwable> iVar) {
        this.f16492f = iVar;
    }

    public void setFallbackResource(@DrawableRes int i10) {
        this.f16493g = i10;
    }

    public void setFontAssetDelegate(c cVar) {
        this.f16494h.d0(cVar);
    }

    public void setFrame(int i10) {
        this.f16494h.e0(i10);
    }

    public void setImageAssetDelegate(d dVar) {
        this.f16494h.f0(dVar);
    }

    public void setImageAssetsFolder(String str) {
        this.f16494h.g0(str);
    }

    public void setImageBitmap(Bitmap bitmap) {
        o();
        super.setImageBitmap(bitmap);
    }

    public void setImageDrawable(Drawable drawable) {
        o();
        super.setImageDrawable(drawable);
    }

    public void setImageResource(int i10) {
        o();
        super.setImageResource(i10);
    }

    public void setMaxFrame(int i10) {
        this.f16494h.h0(i10);
    }

    public void setMaxFrame(String str) {
        this.f16494h.i0(str);
    }

    public void setMaxProgress(@FloatRange(from = 0.0d, to = 1.0d) float f10) {
        this.f16494h.j0(f10);
    }

    public void setMinAndMaxFrame(int i10, int i11) {
        this.f16494h.k0(i10, i11);
    }

    public void setMinAndMaxFrame(String str) {
        this.f16494h.l0(str);
    }

    public void setMinAndMaxFrame(String str, String str2, boolean z10) {
        this.f16494h.m0(str, str2, z10);
    }

    public void setMinAndMaxProgress(@FloatRange(from = 0.0d, to = 1.0d) float f10, @FloatRange(from = 0.0d, to = 1.0d) float f11) {
        this.f16494h.n0(f10, f11);
    }

    public void setMinFrame(int i10) {
        this.f16494h.o0(i10);
    }

    public void setMinFrame(String str) {
        this.f16494h.p0(str);
    }

    public void setMinProgress(float f10) {
        this.f16494h.q0(f10);
    }

    public void setPerformanceTrackingEnabled(boolean z10) {
        this.f16494h.r0(z10);
    }

    public void setProgress(@FloatRange(from = 0.0d, to = 1.0d) float f10) {
        this.f16494h.s0(f10);
    }

    public void setRenderMode(RenderMode renderMode) {
        this.f16503q = renderMode;
        s();
    }

    public void setRepeatCount(int i10) {
        this.f16494h.t0(i10);
    }

    public void setRepeatMode(int i10) {
        this.f16494h.u0(i10);
    }

    public void setSafeMode(boolean z10) {
        this.f16494h.v0(z10);
    }

    public void setScale(float f10) {
        this.f16494h.w0(f10);
        if (getDrawable() == this.f16494h) {
            setImageDrawable((Drawable) null);
            setImageDrawable(this.f16494h);
        }
    }

    public void setScaleType(ImageView.ScaleType scaleType) {
        super.setScaleType(scaleType);
        LottieDrawable lottieDrawable = this.f16494h;
        if (lottieDrawable != null) {
            lottieDrawable.x0(scaleType);
        }
    }

    public void setSpeed(float f10) {
        this.f16494h.y0(f10);
    }

    public void setTextDelegate(s sVar) {
        this.f16494h.A0(sVar);
    }

    public boolean t() {
        return this.f16494h.L();
    }

    public boolean u() {
        return this.f16494h.M();
    }

    public boolean w() {
        return this.f16494h.N();
    }

    public boolean x() {
        return this.f16494h.Q();
    }

    @Deprecated
    public void y(boolean z10) {
        this.f16494h.t0(z10 ? -1 : 0);
    }

    @MainThread
    public void z() {
        this.f16501o = false;
        this.f16500n = false;
        this.f16499m = false;
        this.f16498l = false;
        this.f16494h.S();
        s();
    }
}
