package com.google.mlkit.vision.text.pipeline;

import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.annotation.Nullable;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbabc;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbpd;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

final class h {
    static Rect a(List list, @Nullable Matrix matrix) {
        Iterator it2 = list.iterator();
        int i10 = Integer.MIN_VALUE;
        int i11 = Integer.MAX_VALUE;
        int i12 = Integer.MAX_VALUE;
        int i13 = Integer.MIN_VALUE;
        while (it2.hasNext()) {
            Point point = (Point) it2.next();
            i11 = Math.min(i11, point.x);
            i10 = Math.max(i10, point.x);
            i12 = Math.min(i12, point.y);
            i13 = Math.max(i13, point.y);
        }
        RectF rectF = new RectF((float) i11, (float) i12, (float) i10, (float) i13);
        if (matrix != null) {
            matrix.mapRect(rectF);
        }
        Rect rect = new Rect();
        rectF.round(rect);
        return rect;
    }

    static zbpd b(zbabc zbabc) {
        return zbabc.zbi() ? zbabc.zbc().zbd() : zbabc.zbH() ? zbabc.zbf().zbc() : zbabc.zbe();
    }

    static List c(zbpd zbpd) {
        Point[] pointArr = new Point[4];
        double sin = Math.sin(Math.toRadians((double) zbpd.zba()));
        double cos = Math.cos(Math.toRadians((double) zbpd.zba()));
        pointArr[0] = new Point(zbpd.zbd(), zbpd.zbe());
        Point point = new Point((int) (((double) zbpd.zbd()) + (((double) zbpd.zbf()) * cos)), (int) (((double) zbpd.zbe()) + (((double) zbpd.zbf()) * sin)));
        pointArr[1] = point;
        pointArr[2] = new Point((int) (((double) point.x) - (((double) zbpd.zbc()) * sin)), (int) (((double) pointArr[1].y) + (((double) zbpd.zbc()) * cos)));
        Point point2 = pointArr[0];
        int i10 = point2.x;
        Point point3 = pointArr[2];
        int i11 = point3.x;
        Point point4 = pointArr[1];
        pointArr[3] = new Point(i10 + (i11 - point4.x), point2.y + (point3.y - point4.y));
        return Arrays.asList(pointArr);
    }
}
