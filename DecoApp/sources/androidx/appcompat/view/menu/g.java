package androidx.appcompat.view.menu;

import android.content.DialogInterface;
import android.os.IBinder;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import androidx.appcompat.app.c;
import androidx.appcompat.view.menu.m;
import d.a;

class g implements DialogInterface.OnKeyListener, DialogInterface.OnClickListener, DialogInterface.OnDismissListener, m.a {

    /* renamed from: a  reason: collision with root package name */
    private f f831a;

    /* renamed from: b  reason: collision with root package name */
    private c f832b;

    /* renamed from: c  reason: collision with root package name */
    d f833c;

    /* renamed from: d  reason: collision with root package name */
    private m.a f834d;

    public g(f fVar) {
        this.f831a = fVar;
    }

    public void a() {
        c cVar = this.f832b;
        if (cVar != null) {
            cVar.dismiss();
        }
    }

    public void b(@NonNull f fVar, boolean z10) {
        if (z10 || fVar == this.f831a) {
            a();
        }
        m.a aVar = this.f834d;
        if (aVar != null) {
            aVar.b(fVar, z10);
        }
    }

    public boolean c(@NonNull f fVar) {
        m.a aVar = this.f834d;
        if (aVar != null) {
            return aVar.c(fVar);
        }
        return false;
    }

    public void d(m.a aVar) {
        this.f834d = aVar;
    }

    public void e(IBinder iBinder) {
        f fVar = this.f831a;
        c.a aVar = new c.a(fVar.x());
        d dVar = new d(aVar.b(), a.j.abc_list_menu_item_layout);
        this.f833c = dVar;
        dVar.d(this);
        this.f831a.b(this.f833c);
        aVar.c(this.f833c.a(), this);
        View B = fVar.B();
        if (B != null) {
            aVar.f(B);
        } else {
            aVar.h(fVar.z()).K(fVar.A());
        }
        aVar.A(this);
        c a10 = aVar.a();
        this.f832b = a10;
        a10.setOnDismissListener(this);
        WindowManager.LayoutParams attributes = this.f832b.getWindow().getAttributes();
        attributes.type = 1003;
        if (iBinder != null) {
            attributes.token = iBinder;
        }
        attributes.flags |= 131072;
        this.f832b.show();
    }

    public void onClick(DialogInterface dialogInterface, int i10) {
        this.f831a.O((i) this.f833c.a().getItem(i10), 0);
    }

    public void onDismiss(DialogInterface dialogInterface) {
        this.f833c.b(this.f831a, true);
    }

    public boolean onKey(DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
        Window window;
        View decorView;
        KeyEvent.DispatcherState keyDispatcherState;
        View decorView2;
        KeyEvent.DispatcherState keyDispatcherState2;
        if (i10 == 82 || i10 == 4) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                Window window2 = this.f832b.getWindow();
                if (!(window2 == null || (decorView2 = window2.getDecorView()) == null || (keyDispatcherState2 = decorView2.getKeyDispatcherState()) == null)) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.f832b.getWindow()) != null && (decorView = window.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                this.f831a.f(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return this.f831a.performShortcut(i10, keyEvent, 0);
    }
}
