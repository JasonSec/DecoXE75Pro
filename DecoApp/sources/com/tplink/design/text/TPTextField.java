package com.tplink.design.text;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.DigitsKeyListener;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.core.view.d0;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import com.tplink.design.util.accessibility.g;
import java.util.ArrayList;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;
import v2.a;

@Metadata(d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001:\u0002\u0001B,\b\u0007\u0012\u0006\u0010G\u001a\u00020F\u0012\f\b\u0002\u0010\u0001\u001a\u0005\u0018\u00010\u0001\u0012\t\b\u0002\u0010\u0001\u001a\u00020(¢\u0006\u0006\b\u0001\u0010\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\u0010\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\b\u001a\u00020\u0002H\u0002J$\u0010\r\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000b\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\tH\u0002J\b\u0010\u000e\u001a\u00020\u0002H\u0002J\b\u0010\u000f\u001a\u00020\u0002H\u0002J\b\u0010\u0010\u001a\u00020\u0002H\u0002J\u0010\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0005H\u0016J\u000e\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013J\u0010\u0010\u0018\u001a\u00020\u00022\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016J\u0010\u0010\u0019\u001a\u00020\u00022\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016J\u0018\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016J\n\u0010\u001f\u001a\u0004\u0018\u00010\tH\u0016J\u0010\u0010 \u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0005H\u0016J\b\u0010!\u001a\u00020\u0002H\u0014J\b\u0010\"\u001a\u00020\u0002H\u0014J\u0012\u0010$\u001a\u00020\u00022\b\u0010#\u001a\u0004\u0018\u00010\tH\u0016J\u000e\u0010&\u001a\u00020\u00022\u0006\u0010%\u001a\u00020\u0005J\u0010\u0010'\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0005H\u0016J\u0012\u0010&\u001a\u00020\u00022\b\u0010\f\u001a\u0004\u0018\u00010\tH\u0016J\u000e\u0010*\u001a\u00020\u00022\u0006\u0010)\u001a\u00020(J\u000e\u0010,\u001a\u00020\u00022\u0006\u0010+\u001a\u00020(J\u0010\u0010/\u001a\u00020\u00022\b\u0010.\u001a\u0004\u0018\u00010-J\u0006\u00100\u001a\u00020-J\u0010\u00103\u001a\u00020\u00022\b\u00102\u001a\u0004\u0018\u000101J\u000e\u00105\u001a\u00020\u00022\u0006\u00104\u001a\u00020\u0005J\u000e\u00107\u001a\u00020\u00022\u0006\u00106\u001a\u00020\u0005J\u0010\u00109\u001a\u00020\u00022\b\u00108\u001a\u0004\u0018\u00010\tJ\u0012\u0010<\u001a\u00020\u00022\b\u0010;\u001a\u0004\u0018\u00010:H\u0016J\u000e\u0010>\u001a\u00020\u00022\u0006\u0010=\u001a\u00020\u0005J\u0010\u0010A\u001a\u00020\u00022\b\u0010@\u001a\u0004\u0018\u00010?J\u0010\u0010B\u001a\u00020\u00022\b\u0010@\u001a\u0004\u0018\u00010?J\u000e\u0010D\u001a\u00020\u00022\u0006\u0010C\u001a\u00020\u0005J\u0006\u0010E\u001a\u00020\u0002R\u0016\u0010G\u001a\u00020F8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0014\u0010J\u001a\u00020I8\u0002X\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u0014\u0010M\u001a\u00020L8\u0002X\u0004¢\u0006\u0006\n\u0004\bM\u0010NR$\u0010O\u001a\u0004\u0018\u00010L8\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\bO\u0010N\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR\u0014\u0010U\u001a\u00020T8\u0002X\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u0018\u0010W\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bW\u0010XR\u0016\u0010Z\u001a\u0004\u0018\u00010Y8\u0002X\u0004¢\u0006\u0006\n\u0004\bZ\u0010[R\u0016\u0010\\\u001a\u00020(8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\u0016\u0010^\u001a\u00020(8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b^\u0010]R\u0016\u0010_\u001a\u00020\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b_\u0010`R\"\u0010a\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\ba\u0010`\u001a\u0004\bb\u0010c\"\u0004\bd\u0010eR\"\u0010f\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bf\u0010`\u001a\u0004\bg\u0010c\"\u0004\bh\u0010eR\"\u0010i\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bi\u0010`\u001a\u0004\bj\u0010c\"\u0004\bk\u0010eR\u0016\u0010l\u001a\u00020\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bl\u0010`R*\u0010o\u001a\u0016\u0012\u0004\u0012\u00020?\u0018\u00010mj\n\u0012\u0004\u0012\u00020?\u0018\u0001`n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bo\u0010pR\u0018\u0010q\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bq\u0010rR\u0018\u0010s\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bs\u0010tR\u0018\u0010u\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bu\u0010tR\u0018\u0010v\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bv\u0010tR\u0014\u0010x\u001a\u00020w8\u0002X\u0004¢\u0006\u0006\n\u0004\bx\u0010yR\u001b\u0010\u001a\u00020z8BX\u0002¢\u0006\f\n\u0004\b{\u0010|\u001a\u0004\b}\u0010~¨\u0006\u0001"}, d2 = {"Lcom/tplink/design/text/TPTextField;", "Lcom/tplink/design/text/TPTextInputLayout;", "Lkotlin/d1;", "updateEditTextCopyEnable", "initTextListeners", "", "hasFocus", "updateClearButtonVisible", "initEndIconAccessibility", "", "oldValue", "newVisible", "errorText", "announceErrorTip", "addLoadingIconLayout", "startLoading", "stopLoading", "enabled", "setPasswordVisibilityToggleEnabled", "Landroid/view/View$OnFocusChangeListener;", "listener", "addFocusChangeListener", "Lcom/google/android/material/textfield/TextInputLayout$e;", "delegate", "setCustomAccessibilityDelegate", "setTextInputAccessibilityDelegate", "Landroid/view/View;", "host", "Landroidx/core/view/accessibility/f0;", "info", "initializeAccessibilityNodeInfo", "getExtrasLabel", "setCounterEnabled", "onAttachedToWindow", "onDetachedFromWindow", "placeholderText", "setPlaceholderText", "error", "setError", "setErrorEnabled", "", "color", "setHintTextColor", "inputType", "setInputType", "", "text", "setText", "getText", "Lwb/a;", "formatter", "setInputTextFormatter", "isForLabel", "setPlaceholderTextForAccessibilityLabel", "important", "setPlaceholderTextImportantForAccessibility", "label", "setPlaceholderTextLabel", "Landroid/graphics/drawable/Drawable;", "icon", "setLoadingIcon", "loading", "setLoading", "Landroid/text/TextWatcher;", "watcher", "addTextChangedListener", "removeTextChangedListener", "enable", "setEditTextCopyEnable", "requestAccessibilityFocus", "Landroid/content/Context;", "context", "Landroid/content/Context;", "Landroid/widget/EditText;", "internalEditText", "Landroid/widget/EditText;", "Landroid/content/res/ColorStateList;", "editTextTextColors", "Landroid/content/res/ColorStateList;", "errorViewTextColor", "getErrorViewTextColor", "()Landroid/content/res/ColorStateList;", "setErrorViewTextColor", "(Landroid/content/res/ColorStateList;)V", "Landroid/widget/ImageView;", "loadingIconView", "Landroid/widget/ImageView;", "loadingDrawable", "Landroid/graphics/drawable/Drawable;", "Lcom/google/android/material/internal/CheckableImageButton;", "endIconView", "Lcom/google/android/material/internal/CheckableImageButton;", "customEndIconDrawableId", "I", "passwordIconDrawableId", "stateLoading", "Z", "loadingEnable", "getLoadingEnable", "()Z", "setLoadingEnable", "(Z)V", "errorHideAuto", "getErrorHideAuto", "setErrorHideAuto", "textColorAutoError", "getTextColorAutoError", "setTextColorAutoError", "editTextCopyEnable", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "internalTextChangeListeners", "Ljava/util/ArrayList;", "internalTextFocusChangeListener", "Landroid/view/View$OnFocusChangeListener;", "lastBeforeChangeValue", "Ljava/lang/String;", "lastOnChangingValue", "lastAfterChangeValue", "Lcom/tplink/design/text/i;", "mTextFieldAccessibilityHelper", "Lcom/tplink/design/text/i;", "Landroid/view/animation/Animation;", "loadingAnimation$delegate", "Lkotlin/p;", "getLoadingAnimation", "()Landroid/view/animation/Animation;", "loadingAnimation", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "a", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public class TPTextField extends TPTextInputLayout {
    /* access modifiers changed from: private */
    @NotNull
    public Context context;
    private int customEndIconDrawableId;
    private boolean editTextCopyEnable;
    @NotNull
    private final ColorStateList editTextTextColors;
    /* access modifiers changed from: private */
    @Nullable
    @SuppressLint({"RestrictedApi"})
    public final CheckableImageButton endIconView;
    private boolean errorHideAuto;
    @Nullable
    private ColorStateList errorViewTextColor;
    /* access modifiers changed from: private */
    @NotNull
    public final EditText internalEditText;
    /* access modifiers changed from: private */
    @Nullable
    public ArrayList<TextWatcher> internalTextChangeListeners;
    @Nullable
    private View.OnFocusChangeListener internalTextFocusChangeListener;
    /* access modifiers changed from: private */
    @Nullable
    public String lastAfterChangeValue;
    /* access modifiers changed from: private */
    @Nullable
    public String lastBeforeChangeValue;
    /* access modifiers changed from: private */
    @Nullable
    public String lastOnChangingValue;
    @NotNull
    private final p loadingAnimation$delegate;
    @Nullable
    private Drawable loadingDrawable;
    private boolean loadingEnable;
    @NotNull
    private final ImageView loadingIconView;
    @NotNull
    private final i mTextFieldAccessibilityHelper;
    private int passwordIconDrawableId;
    private boolean stateLoading;
    private boolean textColorAutoError;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u000b¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\t\u001a\u00020\bH\u0016J\b\u0010\n\u001a\u00020\bH\u0016R\u0017\u0010\u0010\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0013"}, d2 = {"Lcom/tplink/design/text/TPTextField$a;", "Lcom/google/android/material/textfield/TextInputLayout$e;", "Landroid/view/View;", "host", "Landroidx/core/view/accessibility/f0;", "info", "Lkotlin/d1;", "C", "", "K", "L", "Lcom/tplink/design/text/TPTextField;", "e", "Lcom/tplink/design/text/TPTextField;", "J", "()Lcom/tplink/design/text/TPTextField;", "layout", "<init>", "(Lcom/tplink/design/text/TPTextField;)V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    public static class a extends TextInputLayout.e {
        @NotNull

        /* renamed from: e  reason: collision with root package name */
        private final TPTextField f46809e;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(@NotNull TPTextField tPTextField) {
            super(tPTextField);
            f0.p(tPTextField, "layout");
            this.f46809e = tPTextField;
        }

        public void C(@NotNull View view, @NotNull androidx.core.view.accessibility.f0 f0Var) {
            f0.p(view, "host");
            f0.p(f0Var, "info");
            super.C(view, f0Var);
            this.f46809e.getSuffixTextView().setAccessibilityLiveRegion(0);
            this.f46809e.getPrefixTextView().setAccessibilityLiveRegion(0);
            int i10 = 1;
            this.f46809e.getSuffixTextView().setImportantForAccessibility(L() ? 1 : 2);
            TextView prefixTextView = this.f46809e.getPrefixTextView();
            if (!K()) {
                i10 = 2;
            }
            prefixTextView.setImportantForAccessibility(i10);
            this.f46809e.initializeAccessibilityNodeInfo(view, f0Var);
        }

        @NotNull
        public final TPTextField J() {
            return this.f46809e;
        }

        public boolean K() {
            return false;
        }

        public boolean L() {
            return false;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/design/text/TPTextField$b", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lkotlin/d1;", "onClick", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    public static final class b implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TPTextField f46810a;

        /* renamed from: b  reason: collision with root package name */
        private sb.c f46811b;

        b(TPTextField tPTextField) {
            this.f46810a = tPTextField;
        }

        public void onClick(@Nullable View view) {
            if (this.f46811b == null) {
                this.f46811b = new sb.c();
            }
            if (!this.f46811b.b(sb.d.b("com/tplink/design/text/TPTextField$initEndIconAccessibility$2", "onClick", new Object[]{view}))) {
                this.f46810a.internalEditText.setText("");
                this.f46810a.setEndIconVisible(false);
                if (g.q(this.f46810a.context)) {
                    this.f46810a.requestAccessibilityFocus();
                }
            }
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J(\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J(\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/design/text/TPTextField$c", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lkotlin/d1;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    public static final class c implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TPTextField f46812a;

        c(TPTextField tPTextField) {
            this.f46812a = tPTextField;
        }

        public void afterTextChanged(@NotNull Editable editable) {
            f0.p(editable, "s");
            if (!Objects.equals(editable.toString(), this.f46812a.lastAfterChangeValue)) {
                if (this.f46812a.internalTextChangeListeners != null) {
                    ArrayList access$getInternalTextChangeListeners$p = this.f46812a.internalTextChangeListeners;
                    f0.n(access$getInternalTextChangeListeners$p, "null cannot be cast to non-null type java.util.ArrayList<android.text.TextWatcher>{ kotlin.collections.TypeAliasesKt.ArrayList<android.text.TextWatcher> }");
                    int size = access$getInternalTextChangeListeners$p.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        ((TextWatcher) access$getInternalTextChangeListeners$p.get(i10)).afterTextChanged(editable);
                    }
                }
                TPTextField tPTextField = this.f46812a;
                tPTextField.lastAfterChangeValue = tPTextField.getText();
                if (g.q(this.f46812a.context) && this.f46812a.isCounterEnabled() && this.f46812a.internalEditText.isFocused() && editable.toString().length() > this.f46812a.getCounterMaxLength()) {
                    TPTextField tPTextField2 = this.f46812a;
                    tPTextField2.announceForAccessibility(tPTextField2.context.getString(b.o.tpds_textfield_input_counter_label4));
                }
                TPTextField tPTextField3 = this.f46812a;
                tPTextField3.updateClearButtonVisible(tPTextField3.internalEditText.isFocused());
            }
        }

        public void beforeTextChanged(@NotNull CharSequence charSequence, int i10, int i11, int i12) {
            f0.p(charSequence, "s");
            if (!Objects.equals(charSequence.toString(), this.f46812a.lastBeforeChangeValue)) {
                if (this.f46812a.internalTextChangeListeners != null) {
                    ArrayList access$getInternalTextChangeListeners$p = this.f46812a.internalTextChangeListeners;
                    f0.n(access$getInternalTextChangeListeners$p, "null cannot be cast to non-null type java.util.ArrayList<android.text.TextWatcher>{ kotlin.collections.TypeAliasesKt.ArrayList<android.text.TextWatcher> }");
                    int size = access$getInternalTextChangeListeners$p.size();
                    for (int i13 = 0; i13 < size; i13++) {
                        ((TextWatcher) access$getInternalTextChangeListeners$p.get(i13)).beforeTextChanged(charSequence, i10, i11, i12);
                    }
                }
                this.f46812a.lastBeforeChangeValue = charSequence.toString();
            }
        }

        public void onTextChanged(@NotNull CharSequence charSequence, int i10, int i11, int i12) {
            f0.p(charSequence, "s");
            if (!Objects.equals(charSequence.toString(), this.f46812a.lastOnChangingValue)) {
                if (this.f46812a.internalTextChangeListeners != null) {
                    ArrayList access$getInternalTextChangeListeners$p = this.f46812a.internalTextChangeListeners;
                    f0.n(access$getInternalTextChangeListeners$p, "null cannot be cast to non-null type java.util.ArrayList<android.text.TextWatcher>{ kotlin.collections.TypeAliasesKt.ArrayList<android.text.TextWatcher> }");
                    int size = access$getInternalTextChangeListeners$p.size();
                    for (int i13 = 0; i13 < size; i13++) {
                        ((TextWatcher) access$getInternalTextChangeListeners$p.get(i13)).onTextChanged(charSequence, i10, i11, i12);
                    }
                }
                this.f46812a.lastOnChangingValue = charSequence.toString();
            }
        }
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001a\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¨\u0006\b"}, d2 = {"com/tplink/design/text/TPTextField$d", "Landroid/view/View$OnFocusChangeListener;", "Landroid/view/View;", "v", "", "hasFocus", "Lkotlin/d1;", "onFocusChange", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    public static final class d implements View.OnFocusChangeListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TPTextField f46813a;

        d(TPTextField tPTextField) {
            this.f46813a = tPTextField;
        }

        public void onFocusChange(@Nullable View view, boolean z10) {
            this.f46813a.updateClearButtonVisible(z10);
            if (z10) {
                this.f46813a.internalEditText.setSelection(this.f46813a.internalEditText.getText().length());
            }
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPTextField(@NotNull Context context2) {
        this(context2, (AttributeSet) null, 0, 6, (u) null);
        f0.p(context2, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPTextField(@NotNull Context context2, @Nullable AttributeSet attributeSet) {
        this(context2, attributeSet, 0, 4, (u) null);
        f0.p(context2, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPTextField(@NotNull Context context2, @Nullable AttributeSet attributeSet, int i10) {
        super(context2, attributeSet, i10);
        f0.p(context2, "context");
        this.context = context2;
        this.editTextCopyEnable = true;
        this.loadingAnimation$delegate = r.a(TPTextField$loadingAnimation$2.f46815a);
        Context context3 = getContext();
        f0.o(context3, "getContext()");
        this.context = context3;
        Context context4 = getContext();
        int[] iArr = b.q.TPTextField;
        TypedArray obtainStyledAttributes = context4.obtainStyledAttributes(attributeSet, iArr);
        f0.o(obtainStyledAttributes, "getContext().obtainStyle… R.styleable.TPTextField)");
        boolean z10 = obtainStyledAttributes.getBoolean(b.q.TPTextField_exposedDropdownMenu, false);
        obtainStyledAttributes.recycle();
        View findViewById = View.inflate(getContext(), z10 ? b.k.tpds_text_field_auto_complete_view : b.k.tpds_text_field_view, this).findViewById(b.h.text_input_edit_text);
        f0.o(findViewById, "view.findViewById(R.id.text_input_edit_text)");
        EditText editText = (EditText) findViewById;
        this.internalEditText = editText;
        editText.setImeOptions(editText.getImeOptions() | jcifs.ntlmssp.a.f91728w);
        this.loadingIconView = new ImageView(this.context);
        if (getBackground() instanceof ColorDrawable) {
            Drawable background = getBackground();
            f0.n(background, "null cannot be cast to non-null type android.graphics.drawable.ColorDrawable");
            if (((ColorDrawable) background).getAlpha() == 0) {
                editText.setPaddingRelative(getPaddingStart(), editText.getPaddingTop(), editText.getPaddingEnd(), editText.getPaddingBottom());
                setPaddingRelative(0, getPaddingTop(), getPaddingEnd(), getPaddingBottom());
            }
        }
        int i11 = z10 ? b.p.Widget_TPDesign_TextInputLayout_ExposedDropdownMenu : b.p.Widget_TPDesign_TextInputLayout;
        i iVar = new i(this, editText);
        this.mTextFieldAccessibilityHelper = iVar;
        iVar.d(attributeSet, i10, i11);
        TypedArray obtainStyledAttributes2 = getContext().obtainStyledAttributes(attributeSet, iArr, i10, i11);
        f0.o(obtainStyledAttributes2, "getContext().obtainStyle…efStyleAttr, defStyleRes)");
        this.errorViewTextColor = obtainStyledAttributes2.getColorStateList(b.q.TPTextField_errorTextColor);
        this.errorHideAuto = isErrorEnabled() ? false : obtainStyledAttributes2.getBoolean(b.q.TPTextField_errorHideAuto, false);
        this.textColorAutoError = obtainStyledAttributes2.getBoolean(b.q.TPTextField_textColorAutoError, false);
        this.editTextCopyEnable = obtainStyledAttributes2.getBoolean(b.q.TPTextField_editTextCopyEnable, true);
        editText.setText(obtainStyledAttributes2.getText(b.q.TPTextField_android_text));
        editText.setHint(obtainStyledAttributes2.getText(isHintEnabled() ? b.q.TPTextField_editTextHint : b.q.TPTextField_android_hint));
        int i12 = obtainStyledAttributes2.getInt(b.q.TPTextField_android_maxLength, -1);
        if (i12 >= 0) {
            editText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(i12)});
        }
        CharSequence text = obtainStyledAttributes2.getText(b.q.TPTextField_android_digits);
        int i13 = obtainStyledAttributes2.getInt(b.q.TPTextField_android_inputType, 0);
        if (text != null) {
            editText.setKeyListener(DigitsKeyListener.getInstance(text.toString()));
            editText.setRawInputType(i13 == 0 ? 1 : i13);
        } else if (i13 != 0) {
            editText.setInputType(i13);
            editText.setTypeface(Typeface.DEFAULT);
        }
        this.loadingEnable = obtainStyledAttributes2.getBoolean(b.q.TPTextField_loadingEnable, true);
        int resourceId = obtainStyledAttributes2.getResourceId(b.q.TPTextField_loadingIcon, -1);
        if (resourceId != -1) {
            this.loadingDrawable = e.a.b(getContext(), resourceId);
        }
        if (this.loadingDrawable == null) {
            this.loadingDrawable = e.a.b(this.context, b.m.tpds_ic_loading_common);
        }
        this.endIconView = (CheckableImageButton) findViewById(a.h.text_input_end_icon);
        this.customEndIconDrawableId = obtainStyledAttributes2.getResourceId(b.q.TPTextField_endIconDrawable, 0);
        this.passwordIconDrawableId = obtainStyledAttributes2.getResourceId(b.q.TPTextField_passwordToggleDrawable, 0);
        if (obtainStyledAttributes2.getBoolean(b.q.TPTextField_passwordToggleEnabled, false)) {
            setEndIconDrawable(this.passwordIconDrawableId);
        }
        setPrefixTextDescription(obtainStyledAttributes2.getText(b.q.TPTextField_prefixTextDescription));
        setSuffixTextDescription(obtainStyledAttributes2.getText(b.q.TPTextField_suffixTextDescription));
        obtainStyledAttributes2.recycle();
        ColorStateList textColors = editText.getTextColors();
        f0.o(textColors, "internalEditText.textColors");
        this.editTextTextColors = textColors;
        updateEditTextCopyEnable();
        addLoadingIconLayout();
        initTextListeners();
        setTextInputAccessibilityDelegate((TextInputLayout.e) null);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TPTextField(Context context2, AttributeSet attributeSet, int i10, int i11, u uVar) {
        this(context2, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? b.c.textInputStyle : i10);
    }

    /* access modifiers changed from: private */
    public static final void addFocusChangeListener$lambda$0(TPTextField tPTextField, View.OnFocusChangeListener onFocusChangeListener, View view, boolean z10) {
        f0.p(tPTextField, "this$0");
        f0.p(onFocusChangeListener, "$listener");
        View.OnFocusChangeListener onFocusChangeListener2 = tPTextField.internalTextFocusChangeListener;
        if (onFocusChangeListener2 != null) {
            onFocusChangeListener2.onFocusChange(view, z10);
        }
        onFocusChangeListener.onFocusChange(view, z10);
    }

    private final void addLoadingIconLayout() {
        this.loadingIconView.setImageDrawable(this.loadingDrawable);
        ImageView imageView = this.loadingIconView;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -1, d0.f9815c);
        layoutParams.setMarginStart(getResources().getDimensionPixelSize(b.f.mtrl_textinput_end_icon_margin_start));
        imageView.setLayoutParams(layoutParams);
        int i10 = (int) ((((float) 48) * this.context.getResources().getDisplayMetrics().density) + 0.5f);
        this.loadingIconView.setMinimumWidth(i10);
        this.loadingIconView.setMinimumHeight(i10);
        this.loadingIconView.setScaleType(ImageView.ScaleType.CENTER);
        this.loadingIconView.setVisibility(8);
        View childAt = getChildAt(0);
        f0.n(childAt, "null cannot be cast to non-null type android.widget.FrameLayout");
        ViewGroup viewGroup = (FrameLayout) childAt;
        if (viewGroup.getChildCount() > 1) {
            View childAt2 = viewGroup.getChildAt(2);
            f0.n(childAt2, "null cannot be cast to non-null type android.widget.LinearLayout");
            viewGroup = (LinearLayout) childAt2;
        }
        viewGroup.addView(this.loadingIconView);
    }

    private final void announceErrorTip(CharSequence charSequence, boolean z10, CharSequence charSequence2) {
        EditText editText = getEditText();
        if (editText != null) {
            this.mTextFieldAccessibilityHelper.a(editText, charSequence, z10, charSequence2);
        }
    }

    private final Animation getLoadingAnimation() {
        return (Animation) this.loadingAnimation$delegate.getValue();
    }

    private final void initEndIconAccessibility() {
        CheckableImageButton checkableImageButton = this.endIconView;
        if (checkableImageButton != null) {
            int i10 = 1;
            if (1 != getEndIconMode()) {
                i10 = 0;
            }
            checkableImageButton.setAccessibilityLiveRegion(i10);
        }
        CheckableImageButton checkableImageButton2 = this.endIconView;
        if (checkableImageButton2 != null) {
            g.g(checkableImageButton2).g().o(TPTextField$initEndIconAccessibility$1$1.f46814a).r(new TPTextField$initEndIconAccessibility$1$2(this));
        }
        if (2 == getEndIconMode()) {
            setEndIconOnClickListener(new b(this));
        }
    }

    private final void initTextListeners() {
        this.internalEditText.addTextChangedListener(new c(this));
        d dVar = new d(this);
        this.internalTextFocusChangeListener = dVar;
        this.internalEditText.setOnFocusChangeListener(dVar);
    }

    /* access modifiers changed from: private */
    public static final void setPlaceholderText$lambda$3(Ref.ObjectRef objectRef, TPTextField tPTextField) {
        f0.p(objectRef, "$placeholderView");
        f0.p(tPTextField, "this$0");
        T findViewById = tPTextField.findViewById(b.h.textinput_placeholder);
        objectRef.element = findViewById;
        TextView textView = (TextView) findViewById;
        if (textView != null) {
            textView.setMaxLines(1);
        }
        TextView textView2 = (TextView) objectRef.element;
        if (textView2 != null) {
            textView2.setEllipsize(TextUtils.TruncateAt.END);
        }
    }

    private final void startLoading() {
        this.loadingIconView.setVisibility(0);
        this.loadingIconView.startAnimation(getLoadingAnimation());
    }

    private final void stopLoading() {
        this.loadingIconView.setVisibility(8);
        this.loadingIconView.clearAnimation();
        getLoadingAnimation().reset();
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x004e  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x0070  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x0076 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:46:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void updateClearButtonVisible(boolean r7) {
        /*
            r6 = this;
            com.google.android.material.internal.CheckableImageButton r0 = r6.endIconView
            if (r0 == 0) goto L_0x007e
            int r1 = r6.getEndIconMode()
            r2 = 2
            if (r2 != r1) goto L_0x007e
            android.widget.TextView r1 = r6.getSuffixTextView()
            java.lang.String r3 = "suffixTextView"
            kotlin.jvm.internal.f0.o(r1, r3)
            int r1 = r1.getVisibility()
            r3 = 1
            r4 = 0
            if (r1 != 0) goto L_0x001e
            r1 = r3
            goto L_0x001f
        L_0x001e:
            r1 = r4
        L_0x001f:
            if (r1 == 0) goto L_0x0029
            java.lang.CharSequence r1 = r6.getSuffixText()
            if (r1 == 0) goto L_0x0029
            r1 = r3
            goto L_0x002a
        L_0x0029:
            r1 = r4
        L_0x002a:
            int r5 = v2.a.h.text_input_error_icon
            android.view.View r5 = r6.findViewById(r5)
            com.google.android.material.internal.CheckableImageButton r5 = (com.google.android.material.internal.CheckableImageButton) r5
            if (r5 == 0) goto L_0x004b
            int r5 = r5.getVisibility()
            if (r5 != 0) goto L_0x003c
            r5 = r3
            goto L_0x003d
        L_0x003c:
            r5 = r4
        L_0x003d:
            if (r5 == 0) goto L_0x004b
            java.lang.CharSequence r5 = r6.getError()
            boolean r5 = android.text.TextUtils.isEmpty(r5)
            if (r5 != 0) goto L_0x004b
            r5 = r3
            goto L_0x004c
        L_0x004b:
            r5 = r4
        L_0x004c:
            if (r7 == 0) goto L_0x0068
            android.widget.EditText r7 = r6.internalEditText
            android.text.Editable r7 = r7.getText()
            if (r7 == 0) goto L_0x005f
            int r7 = r7.length()
            if (r7 != 0) goto L_0x005d
            goto L_0x005f
        L_0x005d:
            r7 = r4
            goto L_0x0060
        L_0x005f:
            r7 = r3
        L_0x0060:
            if (r7 != 0) goto L_0x0068
            if (r1 != 0) goto L_0x0068
            if (r5 != 0) goto L_0x0068
            r7 = r3
            goto L_0x0069
        L_0x0068:
            r7 = r4
        L_0x0069:
            int r0 = r0.getVisibility()
            if (r0 != 0) goto L_0x0070
            goto L_0x0071
        L_0x0070:
            r3 = r4
        L_0x0071:
            r6.setEndIconVisible(r7)
            if (r7 == 0) goto L_0x007e
            if (r3 != 0) goto L_0x007e
            r6.setEndIconMode(r4)
            r6.setEndIconMode(r2)
        L_0x007e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.design.text.TPTextField.updateClearButtonVisible(boolean):void");
    }

    private final void updateEditTextCopyEnable() {
        if (this.editTextCopyEnable) {
            f.a(this.internalEditText);
        } else {
            f.b(this.internalEditText);
        }
    }

    public final void addFocusChangeListener(@NotNull View.OnFocusChangeListener onFocusChangeListener) {
        f0.p(onFocusChangeListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.internalEditText.setOnFocusChangeListener(new g(this, onFocusChangeListener));
    }

    public final void addTextChangedListener(@Nullable TextWatcher textWatcher) {
        if (textWatcher != null) {
            if (this.internalTextChangeListeners == null) {
                this.internalTextChangeListeners = new ArrayList<>();
            }
            ArrayList<TextWatcher> arrayList = this.internalTextChangeListeners;
            f0.m(arrayList);
            arrayList.add(textWatcher);
        }
    }

    public final boolean getErrorHideAuto() {
        return this.errorHideAuto;
    }

    /* access modifiers changed from: protected */
    @Nullable
    public final ColorStateList getErrorViewTextColor() {
        return this.errorViewTextColor;
    }

    @Nullable
    public CharSequence getExtrasLabel() {
        return null;
    }

    public final boolean getLoadingEnable() {
        return this.loadingEnable;
    }

    @NotNull
    public final String getText() {
        return this.internalEditText.getText().toString();
    }

    public final boolean getTextColorAutoError() {
        return this.textColorAutoError;
    }

    /* JADX WARNING: Removed duplicated region for block: B:33:0x00be  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00d2  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x00dd  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x0110  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x0119 A[ADDED_TO_REGION] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void initializeAccessibilityNodeInfo(@org.jetbrains.annotations.NotNull android.view.View r13, @org.jetbrains.annotations.NotNull androidx.core.view.accessibility.f0 r14) {
        /*
            r12 = this;
            java.lang.String r0 = "host"
            kotlin.jvm.internal.f0.p(r13, r0)
            java.lang.String r13 = "info"
            kotlin.jvm.internal.f0.p(r14, r13)
            r12.initEndIconAccessibility()
            android.widget.EditText r2 = r12.getEditText()
            if (r2 != 0) goto L_0x0014
            return
        L_0x0014:
            int r13 = pb.b.h.textinput_error
            android.view.View r13 = r12.findViewById(r13)
            android.widget.TextView r13 = (android.widget.TextView) r13
            r0 = 0
            if (r13 == 0) goto L_0x0022
            androidx.core.view.ViewCompat.D1(r13, r0)
        L_0x0022:
            int r13 = pb.b.h.textinput_helper_text
            android.view.View r13 = r12.findViewById(r13)
            android.widget.TextView r13 = (android.widget.TextView) r13
            if (r13 == 0) goto L_0x0037
            androidx.core.view.ViewCompat.D1(r13, r0)
            androidx.core.view.a r1 = new androidx.core.view.a
            r1.<init>()
            androidx.core.view.ViewCompat.B1(r13, r1)
        L_0x0037:
            android.text.Editable r3 = r2.getText()
            java.lang.CharSequence r13 = r12.getError()
            java.lang.CharSequence r1 = r12.getHint()
            java.lang.CharSequence r4 = r12.getPlaceholderText()
            boolean r4 = android.text.TextUtils.isEmpty(r4)
            r5 = 0
            if (r4 == 0) goto L_0x005f
            java.lang.CharSequence r4 = r2.getHint()
            boolean r4 = android.text.TextUtils.isEmpty(r4)
            if (r4 == 0) goto L_0x005a
            r4 = r5
            goto L_0x0063
        L_0x005a:
            java.lang.CharSequence r4 = r2.getHint()
            goto L_0x0063
        L_0x005f:
            java.lang.CharSequence r4 = r12.getPlaceholderText()
        L_0x0063:
            boolean r6 = android.text.TextUtils.isEmpty(r13)
            if (r6 != 0) goto L_0x0087
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            android.content.Context r7 = r12.context
            int r8 = pb.b.o.error_icon_content_description
            java.lang.String r7 = r7.getString(r8)
            r6.append(r7)
            java.lang.String r7 = ": "
            r6.append(r7)
            r6.append(r13)
            java.lang.String r13 = r6.toString()
        L_0x0085:
            r6 = r13
            goto L_0x009d
        L_0x0087:
            boolean r13 = r12.isHelperTextEnabled()
            if (r13 == 0) goto L_0x009c
            java.lang.CharSequence r13 = r12.getHelperText()
            boolean r13 = android.text.TextUtils.isEmpty(r13)
            if (r13 != 0) goto L_0x009c
            java.lang.CharSequence r13 = r12.getHelperText()
            goto L_0x0085
        L_0x009c:
            r6 = r5
        L_0x009d:
            boolean r13 = android.text.TextUtils.isEmpty(r3)
            r7 = 1
            r13 = r13 ^ r7
            int r8 = r12.getCounterMaxLength()
            if (r3 == 0) goto L_0x00b0
            int r9 = r3.length()
            if (r9 != r8) goto L_0x00b0
            goto L_0x00b1
        L_0x00b0:
            r8 = -1
        L_0x00b1:
            r14.x1(r8)
            java.lang.CharSequence r8 = r12.getPrefixText()
            boolean r8 = android.text.TextUtils.isEmpty(r8)
            if (r8 != 0) goto L_0x00d2
            java.lang.CharSequence r8 = r12.getPrefixTextDescription()
            boolean r8 = android.text.TextUtils.isEmpty(r8)
            if (r8 == 0) goto L_0x00cd
            java.lang.CharSequence r8 = r12.getPrefixText()
            goto L_0x00d3
        L_0x00cd:
            java.lang.CharSequence r8 = r12.getPrefixTextDescription()
            goto L_0x00d3
        L_0x00d2:
            r8 = r5
        L_0x00d3:
            java.lang.CharSequence r9 = r12.getSuffixText()
            boolean r9 = android.text.TextUtils.isEmpty(r9)
            if (r9 != 0) goto L_0x0102
            java.lang.CharSequence r9 = r12.getSuffixTextDescription()
            boolean r9 = android.text.TextUtils.isEmpty(r9)
            if (r9 == 0) goto L_0x00ec
            java.lang.CharSequence r9 = r12.getSuffixText()
            goto L_0x00f0
        L_0x00ec:
            java.lang.CharSequence r9 = r12.getSuffixTextDescription()
        L_0x00f0:
            android.content.Context r10 = r12.context
            int r11 = pb.b.o.tpds_textfield_input_unit
            java.lang.String r10 = r10.getString(r11)
            java.lang.String r11 = " "
            java.lang.CharSequence r9 = com.tplink.design.extentions.f.a(r10, r9, r11)
            java.lang.CharSequence r8 = com.tplink.design.extentions.f.a(r8, r9, r11)
        L_0x0102:
            com.tplink.design.text.i r9 = r12.mTextFieldAccessibilityHelper
            java.lang.CharSequence r9 = r9.c(r4)
            if (r13 == 0) goto L_0x0119
            boolean r10 = r12.isHintEnabled()
            if (r10 != 0) goto L_0x0119
            boolean r13 = android.text.TextUtils.isEmpty(r9)
            if (r13 != 0) goto L_0x0142
            r10 = r7
            r13 = r9
            goto L_0x0144
        L_0x0119:
            if (r13 == 0) goto L_0x0121
            boolean r10 = r12.isHintEnabled()
            if (r10 != 0) goto L_0x0123
        L_0x0121:
            if (r13 != 0) goto L_0x0142
        L_0x0123:
            boolean r13 = android.text.TextUtils.isEmpty(r1)
            if (r13 != 0) goto L_0x012e
            boolean r0 = android.text.TextUtils.equals(r1, r9)
            goto L_0x012f
        L_0x012e:
            r1 = r5
        L_0x012f:
            boolean r13 = android.text.TextUtils.isEmpty(r9)
            if (r13 != 0) goto L_0x013f
            if (r0 != 0) goto L_0x013f
            java.lang.String r13 = ", "
            java.lang.CharSequence r13 = com.tplink.design.extentions.f.a(r1, r9, r13)
            r10 = r7
            goto L_0x0144
        L_0x013f:
            r10 = r0
            r13 = r1
            goto L_0x0144
        L_0x0142:
            r10 = r0
            r13 = r5
        L_0x0144:
            java.lang.Class<android.widget.EditText> r0 = android.widget.EditText.class
            java.lang.String r0 = r0.getName()
            r14.Z0(r0)
            java.lang.CharSequence r7 = r12.getExtrasLabel()
            com.tplink.design.text.i r0 = r12.mTextFieldAccessibilityHelper
            r1 = r14
            r5 = r8
            r8 = r13
            r0.j(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.design.text.TPTextField.initializeAccessibilityNodeInfo(android.view.View, androidx.core.view.accessibility.f0):void");
    }

    /* access modifiers changed from: protected */
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.stateLoading) {
            startLoading();
        }
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setLoading(false);
    }

    public final void removeTextChangedListener(@Nullable TextWatcher textWatcher) {
        ArrayList<TextWatcher> arrayList;
        if (textWatcher != null && (arrayList = this.internalTextChangeListeners) != null) {
            f0.m(arrayList);
            int indexOf = arrayList.indexOf(textWatcher);
            if (indexOf >= 0) {
                ArrayList<TextWatcher> arrayList2 = this.internalTextChangeListeners;
                f0.m(arrayList2);
                arrayList2.remove(indexOf);
            }
        }
    }

    public final void requestAccessibilityFocus() {
        this.mTextFieldAccessibilityHelper.e();
    }

    public void setCounterEnabled(boolean z10) {
        super.setCounterEnabled(z10);
        TextView textView = (TextView) findViewById(a.h.textinput_counter);
        if (textView != null) {
            g.g(textView).r(new TPTextField$setCounterEnabled$1(this));
        }
    }

    public final void setCustomAccessibilityDelegate(@Nullable TextInputLayout.e eVar) {
        if (getEditText() != null) {
            EditText editText = getEditText();
            f0.m(editText);
            ViewCompat.B1(editText, eVar);
        }
    }

    public final void setEditTextCopyEnable(boolean z10) {
        this.editTextCopyEnable = z10;
        updateEditTextCopyEnable();
    }

    public void setError(@Nullable CharSequence charSequence) {
        EditText editText;
        ColorStateList colorStateList;
        CharSequence error = getError();
        super.setError(charSequence);
        boolean z10 = false;
        if (this.errorHideAuto && charSequence == null && isErrorEnabled()) {
            setErrorEnabled(false);
        }
        if (!TextUtils.isEmpty(charSequence) && isErrorEnabled()) {
            z10 = true;
        }
        announceErrorTip(error, z10, charSequence);
        if (this.textColorAutoError) {
            if (!TextUtils.isEmpty(charSequence)) {
                editText = this.internalEditText;
                colorStateList = this.errorViewTextColor;
            } else {
                editText = this.internalEditText;
                colorStateList = this.editTextTextColors;
            }
            editText.setTextColor(colorStateList);
        }
    }

    public final void setError(boolean z10) {
        EditText editText;
        ColorStateList colorStateList;
        if (!isErrorEnabled()) {
            if (z10) {
                editText = this.internalEditText;
                colorStateList = this.errorViewTextColor;
            } else {
                editText = this.internalEditText;
                colorStateList = this.editTextTextColors;
            }
            editText.setTextColor(colorStateList);
        }
    }

    public void setErrorEnabled(boolean z10) {
        CharSequence error = getError();
        super.setErrorEnabled(z10);
        announceErrorTip(error, z10, (CharSequence) null);
    }

    public final void setErrorHideAuto(boolean z10) {
        this.errorHideAuto = z10;
    }

    /* access modifiers changed from: protected */
    public final void setErrorViewTextColor(@Nullable ColorStateList colorStateList) {
        this.errorViewTextColor = colorStateList;
    }

    public final void setHintTextColor(int i10) {
        this.internalEditText.setHintTextColor(i10);
    }

    public final void setInputTextFormatter(@Nullable wb.a aVar) {
        this.mTextFieldAccessibilityHelper.f(aVar);
    }

    public final void setInputType(int i10) {
        this.internalEditText.setInputType(i10);
        this.internalEditText.setTypeface(Typeface.DEFAULT);
    }

    public final void setLoading(boolean z10) {
        if (this.loadingEnable && this.loadingDrawable != null && this.stateLoading != z10) {
            this.stateLoading = z10;
            if (z10) {
                startLoading();
            } else {
                stopLoading();
            }
            setEnabled(!this.stateLoading);
        }
    }

    public final void setLoadingEnable(boolean z10) {
        this.loadingEnable = z10;
    }

    public void setLoadingIcon(@Nullable Drawable drawable) {
        this.loadingDrawable = drawable;
        this.loadingIconView.setImageDrawable(drawable);
    }

    public void setPasswordVisibilityToggleEnabled(boolean z10) {
        super.setPasswordVisibilityToggleEnabled(z10);
        setEndIconDrawable(z10 ? this.passwordIconDrawableId : this.customEndIconDrawableId);
    }

    public void setPlaceholderText(@Nullable CharSequence charSequence) {
        super.setPlaceholderText(charSequence);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        T findViewById = findViewById(b.h.textinput_placeholder);
        objectRef.element = findViewById;
        if (findViewById == null) {
            post(new h(objectRef, this));
            return;
        }
        TextView textView = (TextView) findViewById;
        if (textView != null) {
            textView.setMaxLines(1);
        }
        TextView textView2 = (TextView) objectRef.element;
        if (textView2 != null) {
            textView2.setEllipsize(TextUtils.TruncateAt.END);
        }
    }

    public final void setPlaceholderTextForAccessibilityLabel(boolean z10) {
        this.mTextFieldAccessibilityHelper.g(z10);
    }

    public final void setPlaceholderTextImportantForAccessibility(boolean z10) {
        this.mTextFieldAccessibilityHelper.h(z10);
    }

    public final void setPlaceholderTextLabel(@Nullable CharSequence charSequence) {
        this.mTextFieldAccessibilityHelper.i(charSequence);
    }

    public final void setText(@Nullable String str) {
        this.internalEditText.setText(str);
    }

    public final void setTextColorAutoError(boolean z10) {
        this.textColorAutoError = z10;
    }

    public final void setTextInputAccessibilityDelegate(@Nullable TextInputLayout.e eVar) {
        setCustomAccessibilityDelegate(new a(this));
    }
}
