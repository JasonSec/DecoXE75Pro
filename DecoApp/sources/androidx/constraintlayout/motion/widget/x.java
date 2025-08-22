package androidx.constraintlayout.motion.widget;

import androidx.constraintlayout.motion.widget.s;
import androidx.constraintlayout.widget.c;

public class x {

    /* renamed from: a  reason: collision with root package name */
    private static final String f7373a = "TransitionBuilder";

    public static s.b a(s sVar, int i10, int i11, c cVar, int i12, c cVar2) {
        s.b bVar = new s.b(i10, sVar, i11, i12);
        b(sVar, bVar, cVar, cVar2);
        return bVar;
    }

    private static void b(s sVar, s.b bVar, c cVar, c cVar2) {
        int I = bVar.I();
        int B = bVar.B();
        sVar.j0(I, cVar);
        sVar.j0(B, cVar2);
    }

    public static void c(MotionLayout motionLayout) {
        s sVar = motionLayout.I;
        if (sVar == null) {
            throw new RuntimeException("Invalid motion layout. Layout missing Motion Scene.");
        } else if (!sVar.s0(motionLayout)) {
            throw new RuntimeException("MotionLayout doesn't have the right motion scene.");
        } else if (sVar.f7262c == null || sVar.s().isEmpty()) {
            throw new RuntimeException("Invalid motion layout. Motion Scene doesn't have any transition.");
        }
    }
}
