package androidx.transition;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.TypeEvaluator;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.transition.o0;
import java.util.Map;

public class i extends Transition {
    private static final Property<ImageView, Matrix> V1 = new b(Matrix.class, "animatedTransform");

    /* renamed from: i1  reason: collision with root package name */
    private static final String f14607i1 = "android:changeImageTransform:matrix";

    /* renamed from: v1  reason: collision with root package name */
    private static final String f14608v1 = "android:changeImageTransform:bounds";

    /* renamed from: x1  reason: collision with root package name */
    private static final String[] f14609x1 = {f14607i1, f14608v1};

    /* renamed from: y1  reason: collision with root package name */
    private static final TypeEvaluator<Matrix> f14610y1 = new a();

    class a implements TypeEvaluator<Matrix> {
        a() {
        }

        /* renamed from: a */
        public Matrix evaluate(float f10, Matrix matrix, Matrix matrix2) {
            return null;
        }
    }

    class b extends Property<ImageView, Matrix> {
        b(Class cls, String str) {
            super(cls, str);
        }

        /* renamed from: a */
        public Matrix get(ImageView imageView) {
            return null;
        }

        /* renamed from: b */
        public void set(ImageView imageView, Matrix matrix) {
            w.a(imageView, matrix);
        }
    }

    static /* synthetic */ class c {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f14611a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|6) */
        /* JADX WARNING: Code restructure failed: missing block: B:7:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        static {
            /*
                android.widget.ImageView$ScaleType[] r0 = android.widget.ImageView.ScaleType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f14611a = r0
                android.widget.ImageView$ScaleType r1 = android.widget.ImageView.ScaleType.FIT_XY     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f14611a     // Catch:{ NoSuchFieldError -> 0x001d }
                android.widget.ImageView$ScaleType r1 = android.widget.ImageView.ScaleType.CENTER_CROP     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.transition.i.c.<clinit>():void");
        }
    }

    public i() {
    }

    public i(@NonNull Context context, @NonNull AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    private void E0(p0 p0Var) {
        View view = p0Var.f14719b;
        if ((view instanceof ImageView) && view.getVisibility() == 0) {
            ImageView imageView = (ImageView) view;
            if (imageView.getDrawable() != null) {
                Map<String, Object> map = p0Var.f14718a;
                map.put(f14608v1, new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
                map.put(f14607i1, G0(imageView));
            }
        }
    }

    private static Matrix F0(ImageView imageView) {
        Drawable drawable = imageView.getDrawable();
        int intrinsicWidth = drawable.getIntrinsicWidth();
        float width = (float) imageView.getWidth();
        float f10 = (float) intrinsicWidth;
        int intrinsicHeight = drawable.getIntrinsicHeight();
        float height = (float) imageView.getHeight();
        float f11 = (float) intrinsicHeight;
        float max = Math.max(width / f10, height / f11);
        int round = Math.round((width - (f10 * max)) / 2.0f);
        int round2 = Math.round((height - (f11 * max)) / 2.0f);
        Matrix matrix = new Matrix();
        matrix.postScale(max, max);
        matrix.postTranslate((float) round, (float) round2);
        return matrix;
    }

    @NonNull
    private static Matrix G0(@NonNull ImageView imageView) {
        Drawable drawable = imageView.getDrawable();
        if (drawable.getIntrinsicWidth() <= 0 || drawable.getIntrinsicHeight() <= 0) {
            return new Matrix(imageView.getImageMatrix());
        }
        int i10 = c.f14611a[imageView.getScaleType().ordinal()];
        return i10 != 1 ? i10 != 2 ? new Matrix(imageView.getImageMatrix()) : F0(imageView) : J0(imageView);
    }

    private ObjectAnimator H0(ImageView imageView, Matrix matrix, Matrix matrix2) {
        return ObjectAnimator.ofObject(imageView, V1, new o0.a(), new Matrix[]{matrix, matrix2});
    }

    @NonNull
    private ObjectAnimator I0(@NonNull ImageView imageView) {
        Property<ImageView, Matrix> property = V1;
        TypeEvaluator<Matrix> typeEvaluator = f14610y1;
        Matrix matrix = x.f14767a;
        return ObjectAnimator.ofObject(imageView, property, typeEvaluator, new Matrix[]{matrix, matrix});
    }

    private static Matrix J0(ImageView imageView) {
        Drawable drawable = imageView.getDrawable();
        Matrix matrix = new Matrix();
        matrix.postScale(((float) imageView.getWidth()) / ((float) drawable.getIntrinsicWidth()), ((float) imageView.getHeight()) / ((float) drawable.getIntrinsicHeight()));
        return matrix;
    }

    @NonNull
    public String[] V() {
        return f14609x1;
    }

    public void k(@NonNull p0 p0Var) {
        E0(p0Var);
    }

    public void o(@NonNull p0 p0Var) {
        E0(p0Var);
    }

    @Nullable
    public Animator s(@NonNull ViewGroup viewGroup, @Nullable p0 p0Var, @Nullable p0 p0Var2) {
        if (p0Var == null || p0Var2 == null) {
            return null;
        }
        Rect rect = (Rect) p0Var.f14718a.get(f14608v1);
        Rect rect2 = (Rect) p0Var2.f14718a.get(f14608v1);
        if (rect == null || rect2 == null) {
            return null;
        }
        Matrix matrix = (Matrix) p0Var.f14718a.get(f14607i1);
        Matrix matrix2 = (Matrix) p0Var2.f14718a.get(f14607i1);
        boolean z10 = (matrix == null && matrix2 == null) || (matrix != null && matrix.equals(matrix2));
        if (rect.equals(rect2) && z10) {
            return null;
        }
        ImageView imageView = (ImageView) p0Var2.f14719b;
        Drawable drawable = imageView.getDrawable();
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth <= 0 || intrinsicHeight <= 0) {
            return I0(imageView);
        }
        if (matrix == null) {
            matrix = x.f14767a;
        }
        if (matrix2 == null) {
            matrix2 = x.f14767a;
        }
        V1.set(imageView, matrix);
        return H0(imageView, matrix, matrix2);
    }
}
