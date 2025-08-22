package skin.support.content.res;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.util.AttributeSet;
import androidx.appcompat.widget.w0;
import java.io.IOException;
import java.lang.reflect.Array;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import skin.support.b;

public class d {

    /* renamed from: a  reason: collision with root package name */
    private static final int f103961a = 1;

    /* renamed from: b  reason: collision with root package name */
    private static final int[] f103962b = {16843181, 16843182, 16843183, 16843184, 16842960};

    private d() {
    }

    public static Drawable a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws IOException, XmlPullParserException {
        int depth;
        int next;
        Context context2 = context;
        AttributeSet attributeSet2 = attributeSet;
        int depth2 = xmlPullParser.getDepth() + 1;
        int[] iArr = new int[2];
        iArr[1] = f103962b.length;
        iArr[0] = 2;
        int[][] iArr2 = (int[][]) Array.newInstance(Integer.TYPE, iArr);
        Drawable[] drawableArr = new Drawable[2];
        int i10 = 0;
        int i11 = 0;
        while (true) {
            int next2 = xmlPullParser.next();
            if (next2 != 1 && ((depth = xmlPullParser.getDepth()) >= depth2 || next2 != 3)) {
                if (next2 == 2 && depth <= depth2 && xmlPullParser.getName().equals("item")) {
                    if (i10 >= iArr2.length) {
                        int[] iArr3 = new int[2];
                        iArr3[1] = f103962b.length;
                        iArr3[0] = drawableArr.length + 1;
                        int[][] iArr4 = (int[][]) Array.newInstance(Integer.TYPE, iArr3);
                        System.arraycopy(iArr2, 0, iArr4, 0, iArr2.length);
                        iArr2 = iArr4;
                    }
                    d(context2, attributeSet2, iArr2[i10]);
                    i10++;
                    Drawable j10 = c.j(context2, attributeSet2, 16843161);
                    if (j10 == null) {
                        do {
                            next = xmlPullParser.next();
                        } while (next == 4);
                        if (next == 2) {
                            j10 = w0.c().h(context2, xmlPullParser, attributeSet2);
                        } else {
                            XmlPullParser xmlPullParser2 = xmlPullParser;
                            throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <item> tag requires a 'drawable' attribute or child tag defining a drawable");
                        }
                    } else {
                        XmlPullParser xmlPullParser3 = xmlPullParser;
                        c(context2, attributeSet2, j10);
                    }
                    if (j10 != null) {
                        if (i11 >= drawableArr.length) {
                            Drawable[] drawableArr2 = new Drawable[(drawableArr.length + 1)];
                            System.arraycopy(drawableArr, 0, drawableArr2, 0, drawableArr.length);
                            drawableArr = drawableArr2;
                        }
                        drawableArr[i11] = j10;
                        i11++;
                    }
                } else {
                    XmlPullParser xmlPullParser4 = xmlPullParser;
                }
            }
        }
        if (!b(drawableArr) || i11 != i10) {
            return null;
        }
        LayerDrawable layerDrawable = new LayerDrawable(drawableArr);
        for (int i12 = 0; i12 < drawableArr.length; i12++) {
            int[] iArr5 = iArr2[i12];
            int i13 = iArr5[0];
            if (!(i13 == 0 && iArr5[1] == 0 && iArr5[2] == 0 && iArr5[3] == 0)) {
                layerDrawable.setLayerInset(i12, i13, iArr5[1], iArr5[2], iArr5[3]);
            }
            int i14 = iArr5[4];
            if (i14 != 0) {
                layerDrawable.setId(i12, i14);
            }
        }
        return layerDrawable;
    }

    private static boolean b(Drawable[] drawableArr) {
        if (drawableArr == null) {
            return false;
        }
        boolean z10 = Build.VERSION.SDK_INT > 28;
        for (Drawable drawable : drawableArr) {
            if (drawable == null && !z10) {
                return false;
            }
        }
        return true;
    }

    private static void c(Context context, AttributeSet attributeSet, Drawable drawable) {
        ColorStateList o10 = c.o(context, attributeSet, b.c.drawableTint);
        if (o10 != null) {
            androidx.core.graphics.drawable.d.o(androidx.core.graphics.drawable.d.r(drawable.mutate()), o10);
            androidx.core.graphics.drawable.d.p(drawable, c.p(context, attributeSet, b.c.drawableTintMode));
        }
    }

    private static void d(Context context, AttributeSet attributeSet, int[] iArr) {
        int[] iArr2 = f103962b;
        iArr[0] = c.f(context, attributeSet, iArr2[0]);
        iArr[1] = c.f(context, attributeSet, iArr2[1]);
        iArr[2] = c.f(context, attributeSet, iArr2[2]);
        iArr[3] = c.f(context, attributeSet, iArr2[3]);
        iArr[4] = c.n(context, attributeSet, iArr2[4], 0);
    }
}
