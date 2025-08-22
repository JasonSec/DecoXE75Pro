package androidx.core.graphics;

import android.graphics.Point;
import android.graphics.PointF;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0010\u001a\r\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u001a\r\u0010\u0003\u001a\u00020\u0001*\u00020\u0000H\n\u001a\r\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\n\u001a\r\u0010\u0007\u001a\u00020\u0005*\u00020\u0004H\n\u001a\u0015\u0010\t\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\b\u001a\u00020\u0000H\n\u001a\u0015\u0010\n\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004H\n\u001a\u0015\u0010\f\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0001H\n\u001a\u0015\u0010\r\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0005H\n\u001a\u0015\u0010\u000e\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\b\u001a\u00020\u0000H\n\u001a\u0015\u0010\u000f\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004H\n\u001a\u0015\u0010\u0010\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0001H\n\u001a\u0015\u0010\u0011\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0005H\n\u001a\r\u0010\u0012\u001a\u00020\u0000*\u00020\u0000H\n\u001a\r\u0010\b\u001a\u00020\u0004*\u00020\u0004H\n\u001a\r\u0010\u0013\u001a\u00020\u0004*\u00020\u0000H\b\u001a\r\u0010\u0014\u001a\u00020\u0000*\u00020\u0004H\b¨\u0006\u0015"}, d2 = {"Landroid/graphics/Point;", "", "b", "d", "Landroid/graphics/PointF;", "", "a", "c", "p", "j", "l", "xy", "i", "k", "f", "h", "e", "g", "o", "n", "m", "core-ktx_release"}, k = 2, mv = {1, 7, 1})
public final class f2 {
    public static final float a(@NotNull PointF pointF) {
        f0.p(pointF, "<this>");
        return pointF.x;
    }

    public static final int b(@NotNull Point point) {
        f0.p(point, "<this>");
        return point.x;
    }

    public static final float c(@NotNull PointF pointF) {
        f0.p(pointF, "<this>");
        return pointF.y;
    }

    public static final int d(@NotNull Point point) {
        f0.p(point, "<this>");
        return point.y;
    }

    @NotNull
    public static final Point e(@NotNull Point point, int i10) {
        f0.p(point, "<this>");
        Point point2 = new Point(point.x, point.y);
        int i11 = -i10;
        point2.offset(i11, i11);
        return point2;
    }

    @NotNull
    public static final Point f(@NotNull Point point, @NotNull Point point2) {
        f0.p(point, "<this>");
        f0.p(point2, "p");
        Point point3 = new Point(point.x, point.y);
        point3.offset(-point2.x, -point2.y);
        return point3;
    }

    @NotNull
    public static final PointF g(@NotNull PointF pointF, float f10) {
        f0.p(pointF, "<this>");
        PointF pointF2 = new PointF(pointF.x, pointF.y);
        float f11 = -f10;
        pointF2.offset(f11, f11);
        return pointF2;
    }

    @NotNull
    public static final PointF h(@NotNull PointF pointF, @NotNull PointF pointF2) {
        f0.p(pointF, "<this>");
        f0.p(pointF2, "p");
        PointF pointF3 = new PointF(pointF.x, pointF.y);
        pointF3.offset(-pointF2.x, -pointF2.y);
        return pointF3;
    }

    @NotNull
    public static final Point i(@NotNull Point point, int i10) {
        f0.p(point, "<this>");
        Point point2 = new Point(point.x, point.y);
        point2.offset(i10, i10);
        return point2;
    }

    @NotNull
    public static final Point j(@NotNull Point point, @NotNull Point point2) {
        f0.p(point, "<this>");
        f0.p(point2, "p");
        Point point3 = new Point(point.x, point.y);
        point3.offset(point2.x, point2.y);
        return point3;
    }

    @NotNull
    public static final PointF k(@NotNull PointF pointF, float f10) {
        f0.p(pointF, "<this>");
        PointF pointF2 = new PointF(pointF.x, pointF.y);
        pointF2.offset(f10, f10);
        return pointF2;
    }

    @NotNull
    public static final PointF l(@NotNull PointF pointF, @NotNull PointF pointF2) {
        f0.p(pointF, "<this>");
        f0.p(pointF2, "p");
        PointF pointF3 = new PointF(pointF.x, pointF.y);
        pointF3.offset(pointF2.x, pointF2.y);
        return pointF3;
    }

    @NotNull
    public static final Point m(@NotNull PointF pointF) {
        f0.p(pointF, "<this>");
        return new Point((int) pointF.x, (int) pointF.y);
    }

    @NotNull
    public static final PointF n(@NotNull Point point) {
        f0.p(point, "<this>");
        return new PointF(point);
    }

    @NotNull
    public static final Point o(@NotNull Point point) {
        f0.p(point, "<this>");
        return new Point(-point.x, -point.y);
    }

    @NotNull
    public static final PointF p(@NotNull PointF pointF) {
        f0.p(pointF, "<this>");
        return new PointF(-pointF.x, -pointF.y);
    }
}
