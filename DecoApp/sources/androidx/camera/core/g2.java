package androidx.camera.core;

import android.util.Size;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.y1;

public final /* synthetic */ class g2 implements SessionConfig.c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ i2 f3971a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f3972b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ y1 f3973c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Size f3974d;

    public /* synthetic */ g2(i2 i2Var, String str, y1 y1Var, Size size) {
        this.f3971a = i2Var;
        this.f3972b = str;
        this.f3973c = y1Var;
        this.f3974d = size;
    }

    public final void a(SessionConfig sessionConfig, SessionConfig.SessionError sessionError) {
        this.f3971a.X(this.f3972b, this.f3973c, this.f3974d, sessionConfig, sessionError);
    }
}
