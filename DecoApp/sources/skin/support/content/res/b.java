package skin.support.content.res;

import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.util.SparseArray;

public final class b extends StateListDrawable {

    /* renamed from: a  reason: collision with root package name */
    private int f103958a = -1;

    /* renamed from: b  reason: collision with root package name */
    private int f103959b = 0;

    /* renamed from: c  reason: collision with root package name */
    private SparseArray<ColorFilter> f103960c = new SparseArray<>();

    private ColorFilter b(int i10) {
        SparseArray<ColorFilter> sparseArray = this.f103960c;
        if (sparseArray != null) {
            return sparseArray.get(i10);
        }
        return null;
    }

    public void a(int[] iArr, Drawable drawable, ColorFilter colorFilter) {
        if (colorFilter == null) {
            addState(iArr, drawable);
            return;
        }
        int i10 = this.f103959b;
        addState(iArr, drawable);
        this.f103960c.put(i10, colorFilter);
    }

    public void addState(int[] iArr, Drawable drawable) {
        super.addState(iArr, drawable);
        this.f103959b++;
    }

    public Drawable.ConstantState getConstantState() {
        return super.getConstantState();
    }

    public boolean selectDrawable(int i10) {
        ColorFilter colorFilter;
        boolean selectDrawable = super.selectDrawable(i10);
        if (getCurrent() != null) {
            if (!selectDrawable) {
                i10 = this.f103958a;
            }
            this.f103958a = i10;
            colorFilter = b(i10);
        } else {
            this.f103958a = -1;
            colorFilter = null;
        }
        setColorFilter(colorFilter);
        return selectDrawable;
    }
}
