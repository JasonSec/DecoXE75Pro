package androidx.appcompat.app;

import android.content.Context;
import android.content.DialogInterface;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Message;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.annotation.ArrayRes;
import androidx.annotation.AttrRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.StringRes;
import androidx.annotation.StyleRes;
import androidx.appcompat.app.AlertController;
import d.a;

public class c extends k implements DialogInterface {

    /* renamed from: f  reason: collision with root package name */
    static final int f390f = 0;

    /* renamed from: g  reason: collision with root package name */
    static final int f391g = 1;

    /* renamed from: e  reason: collision with root package name */
    final AlertController f392e;

    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private final AlertController.f f393a;

        /* renamed from: b  reason: collision with root package name */
        private final int f394b;

        public a(@NonNull Context context) {
            this(context, c.n(context, 0));
        }

        public a(@NonNull Context context, @StyleRes int i10) {
            this.f393a = new AlertController.f(new ContextThemeWrapper(context, c.n(context, i10)));
            this.f394b = i10;
        }

        public a A(DialogInterface.OnKeyListener onKeyListener) {
            this.f393a.f248u = onKeyListener;
            return this;
        }

        public a B(@StringRes int i10, DialogInterface.OnClickListener onClickListener) {
            AlertController.f fVar = this.f393a;
            fVar.f236i = fVar.f228a.getText(i10);
            this.f393a.f238k = onClickListener;
            return this;
        }

        public a C(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            AlertController.f fVar = this.f393a;
            fVar.f236i = charSequence;
            fVar.f238k = onClickListener;
            return this;
        }

        public a D(Drawable drawable) {
            this.f393a.f237j = drawable;
            return this;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public a E(boolean z10) {
            this.f393a.Q = z10;
            return this;
        }

        public a F(@ArrayRes int i10, int i11, DialogInterface.OnClickListener onClickListener) {
            AlertController.f fVar = this.f393a;
            fVar.f249v = fVar.f228a.getResources().getTextArray(i10);
            AlertController.f fVar2 = this.f393a;
            fVar2.f251x = onClickListener;
            fVar2.I = i11;
            fVar2.H = true;
            return this;
        }

        public a G(Cursor cursor, int i10, String str, DialogInterface.OnClickListener onClickListener) {
            AlertController.f fVar = this.f393a;
            fVar.K = cursor;
            fVar.f251x = onClickListener;
            fVar.I = i10;
            fVar.L = str;
            fVar.H = true;
            return this;
        }

        public a H(ListAdapter listAdapter, int i10, DialogInterface.OnClickListener onClickListener) {
            AlertController.f fVar = this.f393a;
            fVar.f250w = listAdapter;
            fVar.f251x = onClickListener;
            fVar.I = i10;
            fVar.H = true;
            return this;
        }

        public a I(CharSequence[] charSequenceArr, int i10, DialogInterface.OnClickListener onClickListener) {
            AlertController.f fVar = this.f393a;
            fVar.f249v = charSequenceArr;
            fVar.f251x = onClickListener;
            fVar.I = i10;
            fVar.H = true;
            return this;
        }

        public a J(@StringRes int i10) {
            AlertController.f fVar = this.f393a;
            fVar.f233f = fVar.f228a.getText(i10);
            return this;
        }

        public a K(@Nullable CharSequence charSequence) {
            this.f393a.f233f = charSequence;
            return this;
        }

        public a L(int i10) {
            AlertController.f fVar = this.f393a;
            fVar.f253z = null;
            fVar.f252y = i10;
            fVar.E = false;
            return this;
        }

        public a M(View view) {
            AlertController.f fVar = this.f393a;
            fVar.f253z = view;
            fVar.f252y = 0;
            fVar.E = false;
            return this;
        }

        @Deprecated
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public a N(View view, int i10, int i11, int i12, int i13) {
            AlertController.f fVar = this.f393a;
            fVar.f253z = view;
            fVar.f252y = 0;
            fVar.E = true;
            fVar.A = i10;
            fVar.B = i11;
            fVar.C = i12;
            fVar.D = i13;
            return this;
        }

        public c O() {
            c a10 = a();
            a10.show();
            return a10;
        }

        @NonNull
        public c a() {
            c cVar = new c(this.f393a.f228a, this.f394b);
            this.f393a.a(cVar.f392e);
            cVar.setCancelable(this.f393a.f245r);
            if (this.f393a.f245r) {
                cVar.setCanceledOnTouchOutside(true);
            }
            cVar.setOnCancelListener(this.f393a.f246s);
            cVar.setOnDismissListener(this.f393a.f247t);
            DialogInterface.OnKeyListener onKeyListener = this.f393a.f248u;
            if (onKeyListener != null) {
                cVar.setOnKeyListener(onKeyListener);
            }
            return cVar;
        }

        @NonNull
        public Context b() {
            return this.f393a.f228a;
        }

        public a c(ListAdapter listAdapter, DialogInterface.OnClickListener onClickListener) {
            AlertController.f fVar = this.f393a;
            fVar.f250w = listAdapter;
            fVar.f251x = onClickListener;
            return this;
        }

        public a d(boolean z10) {
            this.f393a.f245r = z10;
            return this;
        }

        public a e(Cursor cursor, DialogInterface.OnClickListener onClickListener, String str) {
            AlertController.f fVar = this.f393a;
            fVar.K = cursor;
            fVar.L = str;
            fVar.f251x = onClickListener;
            return this;
        }

        public a f(@Nullable View view) {
            this.f393a.f234g = view;
            return this;
        }

        public a g(@DrawableRes int i10) {
            this.f393a.f230c = i10;
            return this;
        }

        public a h(@Nullable Drawable drawable) {
            this.f393a.f231d = drawable;
            return this;
        }

        public a i(@AttrRes int i10) {
            TypedValue typedValue = new TypedValue();
            this.f393a.f228a.getTheme().resolveAttribute(i10, typedValue, true);
            this.f393a.f230c = typedValue.resourceId;
            return this;
        }

        @Deprecated
        public a j(boolean z10) {
            this.f393a.N = z10;
            return this;
        }

        public a k(@ArrayRes int i10, DialogInterface.OnClickListener onClickListener) {
            AlertController.f fVar = this.f393a;
            fVar.f249v = fVar.f228a.getResources().getTextArray(i10);
            this.f393a.f251x = onClickListener;
            return this;
        }

        public a l(CharSequence[] charSequenceArr, DialogInterface.OnClickListener onClickListener) {
            AlertController.f fVar = this.f393a;
            fVar.f249v = charSequenceArr;
            fVar.f251x = onClickListener;
            return this;
        }

        public a m(@StringRes int i10) {
            AlertController.f fVar = this.f393a;
            fVar.f235h = fVar.f228a.getText(i10);
            return this;
        }

        public a n(@Nullable CharSequence charSequence) {
            this.f393a.f235h = charSequence;
            return this;
        }

        public a o(@ArrayRes int i10, boolean[] zArr, DialogInterface.OnMultiChoiceClickListener onMultiChoiceClickListener) {
            AlertController.f fVar = this.f393a;
            fVar.f249v = fVar.f228a.getResources().getTextArray(i10);
            AlertController.f fVar2 = this.f393a;
            fVar2.J = onMultiChoiceClickListener;
            fVar2.F = zArr;
            fVar2.G = true;
            return this;
        }

        public a p(Cursor cursor, String str, String str2, DialogInterface.OnMultiChoiceClickListener onMultiChoiceClickListener) {
            AlertController.f fVar = this.f393a;
            fVar.K = cursor;
            fVar.J = onMultiChoiceClickListener;
            fVar.M = str;
            fVar.L = str2;
            fVar.G = true;
            return this;
        }

        public a q(CharSequence[] charSequenceArr, boolean[] zArr, DialogInterface.OnMultiChoiceClickListener onMultiChoiceClickListener) {
            AlertController.f fVar = this.f393a;
            fVar.f249v = charSequenceArr;
            fVar.J = onMultiChoiceClickListener;
            fVar.F = zArr;
            fVar.G = true;
            return this;
        }

        public a r(@StringRes int i10, DialogInterface.OnClickListener onClickListener) {
            AlertController.f fVar = this.f393a;
            fVar.f239l = fVar.f228a.getText(i10);
            this.f393a.f241n = onClickListener;
            return this;
        }

        public a s(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            AlertController.f fVar = this.f393a;
            fVar.f239l = charSequence;
            fVar.f241n = onClickListener;
            return this;
        }

        public a t(Drawable drawable) {
            this.f393a.f240m = drawable;
            return this;
        }

        public a u(@StringRes int i10, DialogInterface.OnClickListener onClickListener) {
            AlertController.f fVar = this.f393a;
            fVar.f242o = fVar.f228a.getText(i10);
            this.f393a.f244q = onClickListener;
            return this;
        }

        public a v(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            AlertController.f fVar = this.f393a;
            fVar.f242o = charSequence;
            fVar.f244q = onClickListener;
            return this;
        }

        public a w(Drawable drawable) {
            this.f393a.f243p = drawable;
            return this;
        }

        public a x(DialogInterface.OnCancelListener onCancelListener) {
            this.f393a.f246s = onCancelListener;
            return this;
        }

        public a y(DialogInterface.OnDismissListener onDismissListener) {
            this.f393a.f247t = onDismissListener;
            return this;
        }

        public a z(AdapterView.OnItemSelectedListener onItemSelectedListener) {
            this.f393a.O = onItemSelectedListener;
            return this;
        }
    }

    protected c(@NonNull Context context) {
        this(context, 0);
    }

    protected c(@NonNull Context context, @StyleRes int i10) {
        super(context, n(context, i10));
        this.f392e = new AlertController(getContext(), this, getWindow());
    }

    protected c(@NonNull Context context, boolean z10, @Nullable DialogInterface.OnCancelListener onCancelListener) {
        this(context, 0);
        setCancelable(z10);
        setOnCancelListener(onCancelListener);
    }

    static int n(@NonNull Context context, @StyleRes int i10) {
        if (((i10 >>> 24) & 255) >= 1) {
            return i10;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(a.b.alertDialogTheme, typedValue, true);
        return typedValue.resourceId;
    }

    public Button l(int i10) {
        return this.f392e.c(i10);
    }

    public ListView m() {
        return this.f392e.e();
    }

    public void o(int i10, CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        this.f392e.l(i10, charSequence, onClickListener, (Message) null, (Drawable) null);
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f392e.f();
    }

    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        if (this.f392e.h(i10, keyEvent)) {
            return true;
        }
        return super.onKeyDown(i10, keyEvent);
    }

    public boolean onKeyUp(int i10, KeyEvent keyEvent) {
        if (this.f392e.i(i10, keyEvent)) {
            return true;
        }
        return super.onKeyUp(i10, keyEvent);
    }

    public void p(int i10, CharSequence charSequence, Drawable drawable, DialogInterface.OnClickListener onClickListener) {
        this.f392e.l(i10, charSequence, onClickListener, (Message) null, drawable);
    }

    public void q(int i10, CharSequence charSequence, Message message) {
        this.f392e.l(i10, charSequence, (DialogInterface.OnClickListener) null, message, (Drawable) null);
    }

    /* access modifiers changed from: package-private */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void r(int i10) {
        this.f392e.m(i10);
    }

    public void s(View view) {
        this.f392e.n(view);
    }

    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        this.f392e.s(charSequence);
    }

    public void t(int i10) {
        this.f392e.o(i10);
    }

    public void u(Drawable drawable) {
        this.f392e.p(drawable);
    }

    public void v(int i10) {
        TypedValue typedValue = new TypedValue();
        getContext().getTheme().resolveAttribute(i10, typedValue, true);
        this.f392e.o(typedValue.resourceId);
    }

    public void w(CharSequence charSequence) {
        this.f392e.q(charSequence);
    }

    public void x(View view) {
        this.f392e.u(view);
    }

    public void y(View view, int i10, int i11, int i12, int i13) {
        this.f392e.v(view, i10, i11, i12, i13);
    }
}
