package com.tplink.apps.feature.smart.onboarding.view.step.special;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import com.tplink.apps.design.view.flow.template.e;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingCriteria;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep;
import com.tplink.apps.feature.smart.onboarding.view.step.IoTBaseFragment;
import com.tplink.apps.feature.smart.onboarding.viewmodel.matter.MatterPayloadViewModel;
import com.tplink.apps.network.matter.bean.IotMatterInfoBean;
import com.tplink.design.button.TPIndeterminateProgressButton;
import com.tplink.design.text.TPTextField;
import com.tplink.design.util.accessibility.g;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;
import y8.n0;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u001b2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u001cB\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\u0012\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002J\b\u0010\n\u001a\u00020\u0004H\u0002J$\u0010\u0011\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0014J\b\u0010\u0013\u001a\u00020\u0012H\u0016J\u000e\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\u0014H\u0014J\b\u0010\u0016\u001a\u00020\u0004H\u0014J\b\u0010\u0017\u001a\u00020\u0004H\u0014J\b\u0010\u0018\u001a\u00020\u0004H\u0015¨\u0006\u001d"}, d2 = {"Lcom/tplink/apps/feature/smart/onboarding/view/step/special/MatterPayloadInputFragment;", "Lcom/tplink/apps/feature/smart/onboarding/view/step/IoTBaseFragment;", "Ly8/n0;", "Lcom/tplink/apps/feature/smart/onboarding/viewmodel/matter/MatterPayloadViewModel;", "Lkotlin/d1;", "C1", "E1", "Lcom/tplink/design/text/TPTextField;", "tpTextField", "D1", "K1", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "B1", "", "m", "Ljava/lang/Class;", "p1", "v1", "q1", "r1", "<init>", "()V", "n", "a", "onboarding_release"}, k = 1, mv = {1, 7, 1})
public final class MatterPayloadInputFragment extends IoTBaseFragment<n0, MatterPayloadViewModel> {
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    public static final a f41586n = new a((u) null);

    /* renamed from: o  reason: collision with root package name */
    private static final String f41587o = MatterPayloadInputFragment.class.getSimpleName();

    /* renamed from: p  reason: collision with root package name */
    private static final int f41588p = 11;

    /* renamed from: q  reason: collision with root package name */
    private static final int f41589q = 21;

    /* renamed from: r  reason: collision with root package name */
    private static c f41590r;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001e\u0010\u0007\u001a\u00020\u00062\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002H\u0007R\u001c\u0010\n\u001a\n \t*\u0004\u0018\u00010\b0\b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0002XT¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\f8\u0002XT¢\u0006\u0006\n\u0004\b\u000f\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/tplink/apps/feature/smart/onboarding/view/step/special/MatterPayloadInputFragment$a;", "", "Lcom/tplink/apps/design/view/flow/c;", "Lcom/tplink/apps/feature/smart/onboarding/bean/IoTOnboardingCriteria;", "Lcom/tplink/apps/feature/smart/onboarding/view/flow/base/OnboardingStep;", "onboardingContext", "Lcom/tplink/apps/feature/smart/onboarding/view/step/special/MatterPayloadInputFragment;", "a", "", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "", "VALID_LENGTH_LONG", "I", "VALID_LENGTH_SHORT", "<init>", "()V", "onboarding_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @JvmStatic
        @NotNull
        public final MatterPayloadInputFragment a(@Nullable com.tplink.apps.design.view.flow.c<IoTOnboardingCriteria, OnboardingStep> cVar) {
            Bundle bundle = new Bundle();
            com.tplink.apps.design.view.flow.content.b.g(bundle, cVar);
            MatterPayloadInputFragment matterPayloadInputFragment = new MatterPayloadInputFragment();
            matterPayloadInputFragment.setArguments(bundle);
            return matterPayloadInputFragment;
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/apps/feature/smart/onboarding/view/step/special/MatterPayloadInputFragment$b", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lkotlin/d1;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "onboarding_release"}, k = 1, mv = {1, 7, 1})
    public static final class b implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ MatterPayloadInputFragment f41591a;

        b(MatterPayloadInputFragment matterPayloadInputFragment) {
            this.f41591a = matterPayloadInputFragment;
        }

        public void afterTextChanged(@Nullable Editable editable) {
            String valueOf = String.valueOf(editable);
            boolean z10 = false;
            if (TextUtils.isEmpty(valueOf)) {
                MatterPayloadInputFragment.A1(this.f41591a).f53081e.setError((CharSequence) "");
            } else if (valueOf.length() > 21) {
                MatterPayloadInputFragment.A1(this.f41591a).f53081e.setError((CharSequence) this.f41591a.getString(c.i.mp_iot_matter_invalid_manual_code));
            } else {
                MatterPayloadInputFragment.A1(this.f41591a).f53081e.setError((CharSequence) "");
                TPIndeterminateProgressButton tPIndeterminateProgressButton = MatterPayloadInputFragment.A1(this.f41591a).f53078b;
                if (valueOf.length() == 11 || valueOf.length() == 21) {
                    z10 = true;
                }
                tPIndeterminateProgressButton.setEnabled(z10);
                return;
            }
            MatterPayloadInputFragment.A1(this.f41591a).f53078b.setEnabled(false);
        }

        public void beforeTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    public static final /* synthetic */ n0 A1(MatterPayloadInputFragment matterPayloadInputFragment) {
        return (n0) matterPayloadInputFragment.N0();
    }

    private final void C1() {
        D1(((n0) N0()).f53081e);
        ((n0) N0()).f53081e.clearFocus();
        int length = ((n0) N0()).f53081e.getText().length();
        boolean z10 = length == 11 || length == 21;
        ((n0) N0()).f53078b.setEnabled(z10);
        ((n0) N0()).f53081e.setError((CharSequence) z10 ? "" : getString(c.i.mp_iot_matter_invalid_manual_code));
    }

    private final void D1(TPTextField tPTextField) {
        if (tPTextField != null && getActivity() != null) {
            Object systemService = requireContext().getSystemService("input_method");
            f0.n(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            ((InputMethodManager) systemService).hideSoftInputFromWindow(tPTextField.getWindowToken(), 0);
        }
    }

    private final void E1() {
        ((n0) N0()).f53078b.setEnabled(false);
        ((n0) N0()).f53078b.setOnClickListener(new d(this));
    }

    /* access modifiers changed from: private */
    public static final void F1(MatterPayloadInputFragment matterPayloadInputFragment, View view) {
        if (f41590r == null) {
            f41590r = new sb.c();
        }
        if (!f41590r.b(d.b("com/tplink/apps/feature/smart/onboarding/view/step/special/MatterPayloadInputFragment", "initContinueBtn$lambda$5", new Object[]{view}))) {
            f0.p(matterPayloadInputFragment, "this$0");
            try {
                IotMatterInfoBean r10 = ((MatterPayloadViewModel) matterPayloadInputFragment.f41092j).r(((n0) matterPayloadInputFragment.N0()).f53081e.getText());
                if (r10 == null) {
                    td.a.g(f41587o, "initView:continueButton:null == info");
                    matterPayloadInputFragment.K1();
                } else {
                    td.a.l(f41587o, "initView:continueButton:jump next page");
                    matterPayloadInputFragment.f41094l.b().getMatterOnboardingBean().f(r10);
                    e<IoTOnboardingCriteria, OnboardingStep> eVar = matterPayloadInputFragment.f41095m;
                    if (eVar != null) {
                        eVar.V(matterPayloadInputFragment.f41094l);
                        eVar.l();
                    }
                }
            } catch (Throwable th2) {
                ((n0) matterPayloadInputFragment.N0()).f53078b.setInProgress(false);
                throw th2;
            }
            ((n0) matterPayloadInputFragment.N0()).f53078b.setInProgress(false);
        }
    }

    /* access modifiers changed from: private */
    public static final boolean G1(MatterPayloadInputFragment matterPayloadInputFragment, TextView textView, int i10, KeyEvent keyEvent) {
        f0.p(matterPayloadInputFragment, "this$0");
        if (i10 != 6) {
            return true;
        }
        matterPayloadInputFragment.C1();
        if (((n0) matterPayloadInputFragment.N0()).f53078b.isEnabled()) {
            matterPayloadInputFragment.D1(((n0) matterPayloadInputFragment.N0()).f53081e);
            ((n0) matterPayloadInputFragment.N0()).f53078b.performClick();
        }
        return true;
    }

    /* access modifiers changed from: private */
    public static final boolean H1(MatterPayloadInputFragment matterPayloadInputFragment, View view, MotionEvent motionEvent) {
        f0.p(matterPayloadInputFragment, "this$0");
        view.performClick();
        matterPayloadInputFragment.D1(((n0) matterPayloadInputFragment.N0()).f53081e);
        ((n0) matterPayloadInputFragment.N0()).f53081e.clearFocus();
        int length = ((n0) matterPayloadInputFragment.N0()).f53081e.getText().length();
        boolean z10 = length == 11 || length == 21;
        ((n0) matterPayloadInputFragment.N0()).f53081e.setError((CharSequence) z10 ? "" : matterPayloadInputFragment.getString(c.i.mp_iot_matter_invalid_manual_code));
        ((n0) matterPayloadInputFragment.N0()).f53078b.setEnabled(z10);
        return true;
    }

    /* access modifiers changed from: private */
    public static final void I1(MatterPayloadInputFragment matterPayloadInputFragment, View view) {
        if (f41590r == null) {
            f41590r = new sb.c();
        }
        if (!f41590r.b(d.b("com/tplink/apps/feature/smart/onboarding/view/step/special/MatterPayloadInputFragment", "initView$lambda$2", new Object[]{view}))) {
            f0.p(matterPayloadInputFragment, "this$0");
            matterPayloadInputFragment.m();
        }
    }

    @JvmStatic
    @NotNull
    public static final MatterPayloadInputFragment J1(@Nullable com.tplink.apps.design.view.flow.c<IoTOnboardingCriteria, OnboardingStep> cVar) {
        return f41586n.a(cVar);
    }

    private final void K1() {
        ((n0) N0()).f53081e.setError((CharSequence) getString(c.i.mp_iot_matter_invalid_manual_code));
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: B1 */
    public n0 q0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        n0 d10 = n0.d(layoutInflater, viewGroup, false);
        f0.o(d10, "inflate(inflater, container, false)");
        return d10;
    }

    public boolean m() {
        D1(((n0) N0()).f53081e);
        if (f0.g(MatterPayloadContainerFragment.f41585p, this.f41094l.b().getMatterOnboardingBean().d())) {
            e<IoTOnboardingCriteria, OnboardingStep> eVar = this.f41095m;
            if (eVar != null) {
                eVar.e();
            }
            e<IoTOnboardingCriteria, OnboardingStep> eVar2 = this.f41095m;
            if (eVar2 == null) {
                return true;
            }
            eVar2.t();
            return true;
        }
        e<IoTOnboardingCriteria, OnboardingStep> eVar3 = this.f41095m;
        if (eVar3 == null) {
            return true;
        }
        eVar3.e();
        return true;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public Class<MatterPayloadViewModel> p1() {
        return MatterPayloadViewModel.class;
    }

    /* access modifiers changed from: protected */
    public void q1() {
    }

    /* access modifiers changed from: protected */
    @SuppressLint({"ClickableViewAccessibility"})
    public void r1() {
        TextView textView = ((n0) N0()).f53083g;
        f0.o(textView, "viewBinding.titleTextView");
        g.g(textView).m(true);
        ImageView imageView = ((n0) N0()).f53082f;
        f0.o(imageView, "viewBinding.navigateBackImageView");
        g.g(imageView).g();
        EditText editText = ((n0) N0()).f53081e.getEditText();
        if (editText != null) {
            editText.setImeOptions(6);
        }
        EditText editText2 = ((n0) N0()).f53081e.getEditText();
        if (editText2 != null) {
            editText2.setOnEditorActionListener(new e(this));
        }
        ((n0) N0()).getRoot().setOnTouchListener(new f(this));
        ((n0) N0()).f53082f.setOnClickListener(new g(this));
        EditText editText3 = ((n0) N0()).f53081e.getEditText();
        if (editText3 != null) {
            editText3.clearFocus();
            editText3.requestFocus();
            Object systemService = editText3.getContext().getSystemService("input_method");
            InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
            if (inputMethodManager != null) {
                inputMethodManager.showSoftInput(editText3, 2);
            }
        }
        ((n0) N0()).f53081e.addTextChangedListener(new b(this));
        E1();
    }

    /* access modifiers changed from: protected */
    public void v1() {
    }
}
