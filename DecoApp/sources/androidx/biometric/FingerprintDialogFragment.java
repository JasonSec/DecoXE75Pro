package androidx.biometric;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.appcompat.app.c;
import androidx.biometric.d0;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.g0;
import androidx.lifecycle.w0;

@RestrictTo({RestrictTo.Scope.LIBRARY})
public class FingerprintDialogFragment extends DialogFragment {

    /* renamed from: h  reason: collision with root package name */
    private static final String f2407h = "FingerprintFragment";

    /* renamed from: i  reason: collision with root package name */
    static final int f2408i = 0;

    /* renamed from: j  reason: collision with root package name */
    static final int f2409j = 1;

    /* renamed from: k  reason: collision with root package name */
    static final int f2410k = 2;

    /* renamed from: l  reason: collision with root package name */
    static final int f2411l = 3;

    /* renamed from: m  reason: collision with root package name */
    private static final int f2412m = 2000;

    /* renamed from: a  reason: collision with root package name */
    final Handler f2413a = new Handler(Looper.getMainLooper());

    /* renamed from: b  reason: collision with root package name */
    final Runnable f2414b = new a();

    /* renamed from: c  reason: collision with root package name */
    s f2415c;

    /* renamed from: d  reason: collision with root package name */
    private int f2416d;

    /* renamed from: e  reason: collision with root package name */
    private int f2417e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private ImageView f2418f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    TextView f2419g;

    class a implements Runnable {
        a() {
        }

        public void run() {
            FingerprintDialogFragment.this.s0();
        }
    }

    class b implements DialogInterface.OnClickListener {
        b() {
        }

        public void onClick(DialogInterface dialogInterface, int i10) {
            FingerprintDialogFragment.this.f2415c.W(true);
        }
    }

    class c implements g0<Integer> {
        c() {
        }

        /* renamed from: b */
        public void a(Integer num) {
            FingerprintDialogFragment fingerprintDialogFragment = FingerprintDialogFragment.this;
            fingerprintDialogFragment.f2413a.removeCallbacks(fingerprintDialogFragment.f2414b);
            FingerprintDialogFragment.this.u0(num.intValue());
            FingerprintDialogFragment.this.v0(num.intValue());
            FingerprintDialogFragment fingerprintDialogFragment2 = FingerprintDialogFragment.this;
            fingerprintDialogFragment2.f2413a.postDelayed(fingerprintDialogFragment2.f2414b, 2000);
        }
    }

    class d implements g0<CharSequence> {
        d() {
        }

        /* renamed from: b */
        public void a(CharSequence charSequence) {
            FingerprintDialogFragment fingerprintDialogFragment = FingerprintDialogFragment.this;
            fingerprintDialogFragment.f2413a.removeCallbacks(fingerprintDialogFragment.f2414b);
            FingerprintDialogFragment.this.w0(charSequence);
            FingerprintDialogFragment fingerprintDialogFragment2 = FingerprintDialogFragment.this;
            fingerprintDialogFragment2.f2413a.postDelayed(fingerprintDialogFragment2.f2414b, 2000);
        }
    }

    @RequiresApi(21)
    private static class e {
        private e() {
        }

        static void a(@NonNull Drawable drawable) {
            if (drawable instanceof AnimatedVectorDrawable) {
                ((AnimatedVectorDrawable) drawable).start();
            }
        }
    }

    @RequiresApi(26)
    private static class f {
        private f() {
        }

        static int a() {
            return d0.c.colorError;
        }
    }

    private void o0() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            s sVar = (s) new w0(activity).a(s.class);
            this.f2415c = sVar;
            sVar.o().j(this, new c());
            this.f2415c.m().j(this, new d());
        }
    }

    private Drawable p0(int i10, int i11) {
        int i12;
        Context context = getContext();
        if (context == null) {
            Log.w(f2407h, "Unable to get asset. Context is null.");
            return null;
        }
        if (!(i10 == 0 && i11 == 1)) {
            if (i10 == 1 && i11 == 2) {
                i12 = d0.g.fingerprint_dialog_error;
                return ContextCompat.getDrawable(context, i12);
            } else if (!((i10 == 2 && i11 == 1) || (i10 == 1 && i11 == 3))) {
                return null;
            }
        }
        i12 = d0.g.fingerprint_dialog_fp_icon;
        return ContextCompat.getDrawable(context, i12);
    }

    private int q0(int i10) {
        Context context = getContext();
        FragmentActivity activity = getActivity();
        if (context == null || activity == null) {
            Log.w(f2407h, "Unable to get themed color. Context or activity is null.");
            return 0;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i10, typedValue, true);
        TypedArray obtainStyledAttributes = activity.obtainStyledAttributes(typedValue.data, new int[]{i10});
        int color = obtainStyledAttributes.getColor(0, 0);
        obtainStyledAttributes.recycle();
        return color;
    }

    @NonNull
    static FingerprintDialogFragment r0() {
        return new FingerprintDialogFragment();
    }

    private boolean t0(int i10, int i11) {
        if (i10 == 0 && i11 == 1) {
            return false;
        }
        if (i10 == 1 && i11 == 2) {
            return true;
        }
        return i10 == 2 && i11 == 1;
    }

    public void onCancel(@NonNull DialogInterface dialogInterface) {
        super.onCancel(dialogInterface);
        this.f2415c.Q(true);
    }

    public void onCreate(@Nullable Bundle bundle) {
        int color;
        super.onCreate(bundle);
        o0();
        if (Build.VERSION.SDK_INT >= 26) {
            color = q0(f.a());
        } else {
            Context context = getContext();
            color = context != null ? ContextCompat.getColor(context, d0.e.biometric_error_color) : 0;
        }
        this.f2416d = color;
        this.f2417e = q0(16842808);
    }

    @NonNull
    public Dialog onCreateDialog(@Nullable Bundle bundle) {
        c.a aVar = new c.a(requireContext());
        aVar.K(this.f2415c.t());
        View inflate = LayoutInflater.from(aVar.b()).inflate(d0.k.fingerprint_dialog_layout, (ViewGroup) null);
        TextView textView = (TextView) inflate.findViewById(d0.h.fingerprint_subtitle);
        if (textView != null) {
            CharSequence s10 = this.f2415c.s();
            if (TextUtils.isEmpty(s10)) {
                textView.setVisibility(8);
            } else {
                textView.setVisibility(0);
                textView.setText(s10);
            }
        }
        TextView textView2 = (TextView) inflate.findViewById(d0.h.fingerprint_description);
        if (textView2 != null) {
            CharSequence l10 = this.f2415c.l();
            if (TextUtils.isEmpty(l10)) {
                textView2.setVisibility(8);
            } else {
                textView2.setVisibility(0);
                textView2.setText(l10);
            }
        }
        this.f2418f = (ImageView) inflate.findViewById(d0.h.fingerprint_icon);
        this.f2419g = (TextView) inflate.findViewById(d0.h.fingerprint_error);
        aVar.s(d.c(this.f2415c.b()) ? getString(d0.l.confirm_device_credential_password) : this.f2415c.r(), new b());
        aVar.M(inflate);
        androidx.appcompat.app.c a10 = aVar.a();
        a10.setCanceledOnTouchOutside(false);
        return a10;
    }

    public void onPause() {
        super.onPause();
        this.f2413a.removeCallbacksAndMessages((Object) null);
    }

    public void onResume() {
        super.onResume();
        this.f2415c.T(0);
        this.f2415c.U(1);
        this.f2415c.S(getString(d0.l.fingerprint_dialog_touch_sensor));
    }

    /* access modifiers changed from: package-private */
    public void s0() {
        Context context = getContext();
        if (context == null) {
            Log.w(f2407h, "Not resetting the dialog. Context is null.");
            return;
        }
        this.f2415c.U(1);
        this.f2415c.S(context.getString(d0.l.fingerprint_dialog_touch_sensor));
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0005, code lost:
        r0 = r3.f2415c.n();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void u0(int r4) {
        /*
            r3 = this;
            android.widget.ImageView r0 = r3.f2418f
            if (r0 != 0) goto L_0x0005
            return
        L_0x0005:
            androidx.biometric.s r0 = r3.f2415c
            int r0 = r0.n()
            android.graphics.drawable.Drawable r1 = r3.p0(r0, r4)
            if (r1 != 0) goto L_0x0012
            return
        L_0x0012:
            android.widget.ImageView r2 = r3.f2418f
            r2.setImageDrawable(r1)
            boolean r0 = r3.t0(r0, r4)
            if (r0 == 0) goto L_0x0020
            androidx.biometric.FingerprintDialogFragment.e.a(r1)
        L_0x0020:
            androidx.biometric.s r0 = r3.f2415c
            r0.T(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.biometric.FingerprintDialogFragment.u0(int):void");
    }

    /* access modifiers changed from: package-private */
    public void v0(int i10) {
        TextView textView = this.f2419g;
        if (textView != null) {
            textView.setTextColor(i10 == 2 ? this.f2416d : this.f2417e);
        }
    }

    /* access modifiers changed from: package-private */
    public void w0(@Nullable CharSequence charSequence) {
        TextView textView = this.f2419g;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }
}
