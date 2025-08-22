package skin.support.content.res;

import android.content.Context;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.util.StateSet;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.w0;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import skin.support.b;

public class h {
    private h() {
    }

    public static Drawable a(@NonNull Context context, @NonNull XmlPullParser xmlPullParser, @NonNull AttributeSet attributeSet) throws XmlPullParserException, IOException {
        int depth;
        int next;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int depth2 = xmlPullParser.getDepth() + 1;
        b bVar = null;
        SparseArray sparseArray = null;
        while (true) {
            int next2 = xmlPullParser.next();
            if (next2 != 1 && ((depth = xmlPullParser.getDepth()) >= depth2 || next2 != 3)) {
                if (next2 == 2 && depth <= depth2 && xmlPullParser.getName().equals("item")) {
                    Drawable j10 = c.j(context, attributeSet, 16843161);
                    arrayList.add(b(attributeSet));
                    if (j10 == null) {
                        do {
                            next = xmlPullParser.next();
                        } while (next == 4);
                        if (next == 2) {
                            j10 = w0.c().h(context, xmlPullParser, attributeSet);
                        } else {
                            throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <item> tag requires a 'drawable' attribute or child tag defining a drawable");
                        }
                    } else {
                        ColorFilter c10 = c.c(context, attributeSet, b.c.drawableTint, b.c.drawableTintMode);
                        if (c10 != null) {
                            if (sparseArray == null) {
                                sparseArray = new SparseArray();
                            }
                            sparseArray.put(arrayList2.size(), c10);
                        }
                    }
                    arrayList2.add(j10);
                }
            }
        }
        if (!arrayList.isEmpty()) {
            int i10 = 0;
            if (sparseArray != null) {
                b bVar2 = new b();
                while (i10 < arrayList.size()) {
                    bVar2.a((int[]) arrayList.get(i10), (Drawable) arrayList2.get(i10), (ColorFilter) sparseArray.get(i10));
                    i10++;
                }
                bVar = bVar2;
            } else {
                StateListDrawable stateListDrawable = new StateListDrawable();
                while (i10 < arrayList.size()) {
                    stateListDrawable.addState((int[]) arrayList.get(i10), (Drawable) arrayList2.get(i10));
                    i10++;
                }
                bVar = stateListDrawable;
            }
        }
        return bVar;
    }

    private static int[] b(AttributeSet attributeSet) {
        int attributeCount = attributeSet.getAttributeCount();
        int[] iArr = new int[attributeCount];
        int i10 = 0;
        for (int i11 = 0; i11 < attributeCount; i11++) {
            int attributeNameResource = attributeSet.getAttributeNameResource(i11);
            if (attributeNameResource == 0) {
                break;
            }
            if (!(attributeNameResource == 16843161 || attributeNameResource == 16842960 || attributeNameResource == b.c.drawableTint || attributeNameResource == b.c.drawableTintMode)) {
                int i12 = i10 + 1;
                if (!attributeSet.getAttributeBooleanValue(i11, false)) {
                    attributeNameResource = -attributeNameResource;
                }
                iArr[i10] = attributeNameResource;
                i10 = i12;
            }
        }
        return StateSet.trimStateSet(iArr, i10);
    }
}
