package com.tplink.design.text;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.DigitsKeyListener;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.widget.EditText;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewCompat;
import androidx.core.widget.TextViewCompat;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.design.divider.MaterialDivider;
import com.tplink.design.util.accessibility.g;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;
import v2.a;

@Metadata(d1 = {"\u0000¼\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\r\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b:\n\u0002\u0010!\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u0000 ç\u00012\u00020\u0001:\u0004è\u0001é\u0001B.\b\u0007\u0012\b\u0010\u0001\u001a\u00030\u0001\u0012\f\b\u0002\u0010ã\u0001\u001a\u0005\u0018\u00010â\u0001\u0012\t\b\u0002\u0010ä\u0001\u001a\u00020\u0011¢\u0006\u0006\bå\u0001\u0010æ\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u001a\u0010\b\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002J\b\u0010\t\u001a\u00020\u0002H\u0002J\b\u0010\n\u001a\u00020\u0002H\u0002J\b\u0010\u000b\u001a\u00020\u0002H\u0002J\b\u0010\f\u001a\u00020\u0002H\u0002J\b\u0010\r\u001a\u00020\u0002H\u0002J \u0010\u0012\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0011H\u0002J\b\u0010\u0013\u001a\u00020\u0002H\u0002J\u0018\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0004H\u0002J\u0010\u0010\u001a\u001a\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018J\u0018\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0014J\b\u0010\u001f\u001a\u00020\u0002H\u0016J\u0006\u0010 \u001a\u00020\u0011J\n\u0010!\u001a\u0004\u0018\u00010\u0006H\u0016J\u0012\u0010$\u001a\u00020\u00042\b\u0010#\u001a\u0004\u0018\u00010\"H\u0016J\u0010\u0010%\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0004H\u0016J\u0010\u0010&\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0004H\u0016J\u0012\u0010'\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016J\u000e\u0010)\u001a\u00020\u00022\u0006\u0010(\u001a\u00020\u0004J\u0012\u0010,\u001a\u00020\u00022\b\u0010+\u001a\u0004\u0018\u00010*H\u0016J\b\u0010-\u001a\u00020\u0011H\u0016J\u0010\u0010/\u001a\u00020\u00022\u0006\u0010.\u001a\u00020\u0011H\u0016J\b\u0010/\u001a\u00020\u0002H\u0016J\u0010\u00101\u001a\u00020\u00022\u0006\u00100\u001a\u00020\u0011H\u0016J\u0006\u00102\u001a\u00020\u0002J\u000e\u00103\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0004J\u0012\u00105\u001a\u00020\u00022\b\u00104\u001a\u0004\u0018\u00010\u0006H\u0016J\u0010\u00107\u001a\u00020\u00022\b\u00106\u001a\u0004\u0018\u00010*J\u0010\u00109\u001a\u00020\u00022\u0006\u00108\u001a\u00020\u0011H\u0016J\u0010\u00109\u001a\u00020\u00022\b\u0010:\u001a\u0004\u0018\u00010*J\u0006\u0010;\u001a\u00020\u0004J\b\u0010<\u001a\u0004\u0018\u00010\u0006J\u0010\u0010>\u001a\u00020\u00022\b\u0010=\u001a\u0004\u0018\u00010\u0006J\u000e\u0010>\u001a\u00020\u00022\u0006\u0010?\u001a\u00020\u0011J\u0010\u0010B\u001a\u00020\u00022\b\u0010A\u001a\u0004\u0018\u00010@J\u000e\u0010D\u001a\u00020\u00022\u0006\u0010C\u001a\u00020\u0004J\u000e\u0010F\u001a\u00020\u00022\u0006\u0010E\u001a\u00020\u0004J\u0010\u0010H\u001a\u00020\u00022\b\u0010G\u001a\u0004\u0018\u00010\u0006J\u0010\u0010J\u001a\u00020\u00022\u0006\u0010I\u001a\u00020\u0011H\u0016J\u0012\u0010J\u001a\u00020\u00022\b\u0010L\u001a\u0004\u0018\u00010KH\u0016J\u0010\u0010N\u001a\u00020\u00022\b\u0010M\u001a\u0004\u0018\u00010*J\u0010\u0010O\u001a\u00020\u00022\u0006\u0010I\u001a\u00020\u0011H\u0016J\u0012\u0010O\u001a\u00020\u00022\b\u0010L\u001a\u0004\u0018\u00010KH\u0016J\u0010\u0010P\u001a\u00020\u00022\b\u0010M\u001a\u0004\u0018\u00010*J\u0010\u0010Q\u001a\u00020\u00022\u0006\u0010I\u001a\u00020\u0011H\u0016J\u0012\u0010Q\u001a\u00020\u00022\b\u0010L\u001a\u0004\u0018\u00010KH\u0016J\u0010\u0010R\u001a\u00020\u00022\b\u0010M\u001a\u0004\u0018\u00010*J\u000e\u0010T\u001a\u00020\u00022\u0006\u0010S\u001a\u00020\u0011J\u0010\u0010W\u001a\u00020\u00022\b\u0010V\u001a\u0004\u0018\u00010UJ\u0006\u0010X\u001a\u00020UJ\u0010\u0010[\u001a\u00020\u00022\b\u0010Z\u001a\u0004\u0018\u00010YJ\u0010\u0010\\\u001a\u00020\u00022\b\u0010Z\u001a\u0004\u0018\u00010YJ\u000e\u0010_\u001a\u00020\u00022\u0006\u0010^\u001a\u00020]J\u0006\u0010`\u001a\u00020\u0002J\u000e\u0010b\u001a\u00020\u00022\u0006\u0010a\u001a\u00020\u0004J\u000e\u0010d\u001a\u00020\u00022\u0006\u0010c\u001a\u00020\u0011J\u000e\u0010f\u001a\u00020\u00022\u0006\u0010e\u001a\u00020\u0004J\u000e\u0010g\u001a\u00020\u00022\u0006\u0010e\u001a\u00020\u0004J\u000e\u0010h\u001a\u00020\u00022\u0006\u0010e\u001a\u00020\u0004J\u000e\u0010j\u001a\u00020\u00022\u0006\u0010i\u001a\u00020\u0004J\u000e\u0010k\u001a\u00020\u00022\u0006\u0010i\u001a\u00020\u0004J\u000e\u0010l\u001a\u00020\u00022\u0006\u0010i\u001a\u00020\u0004J\u000e\u0010n\u001a\u00020\u00022\u0006\u0010m\u001a\u00020\u0004J\u0006\u0010o\u001a\u00020\u0002R\u0014\u0010s\u001a\u00020p8\u0002X\u0004¢\u0006\u0006\n\u0004\bq\u0010rR\u0014\u0010w\u001a\u00020t8\u0002X\u0004¢\u0006\u0006\n\u0004\bu\u0010vR\u0014\u0010{\u001a\u00020x8\u0002X\u0004¢\u0006\u0006\n\u0004\by\u0010zR\u0014\u0010\u001a\u00020|8\u0002X\u0004¢\u0006\u0006\n\u0004\b}\u0010~R\u0016\u0010\u0001\u001a\u00020|8\u0002X\u0004¢\u0006\u0007\n\u0005\b\u0001\u0010~R\u001e\u0010\u0001\u001a\u00020|8\u0004X\u0004¢\u0006\u000f\n\u0005\b\u0001\u0010~\u001a\u0006\b\u0001\u0010\u0001R\u0018\u0010\u0001\u001a\u00030\u00018\u0002X\u0004¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001b\u0010\u0001\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001a\u0010\u0001\u001a\u0004\u0018\u00010]8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\b\u0010\u0001R\u001b\u0010\u0001\u001a\u0004\u0018\u00010Y8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0018\u0010\u0001\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010\u000bR+\u0010\u0001\u001a\u0004\u0018\u00010*8\u0004@\u0004X\u000e¢\u0006\u0018\n\u0006\b\u0001\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001\"\u0006\b\u0001\u0010\u0001R\u001b\u0010\u0001\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0018\u0010\u0001\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010\u000bR\u0018\u0010 \u0001\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010\u000bR\u0018\u0010¢\u0001\u001a\u00020\u00118\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b¡\u0001\u0010qR\u0018\u0010¤\u0001\u001a\u00020\u00118\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b£\u0001\u0010qR\u0018\u0010¦\u0001\u001a\u00020\u00118\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b¥\u0001\u0010qR\u0018\u0010¨\u0001\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b§\u0001\u0010\u000bR\u0018\u0010ª\u0001\u001a\u00020\u00118\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b©\u0001\u0010qR\u0018\u0010¬\u0001\u001a\u00020\u00118\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b«\u0001\u0010qR\u0018\u0010®\u0001\u001a\u00020\u00118\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b­\u0001\u0010qR\u0018\u0010°\u0001\u001a\u00020\u00118\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b¯\u0001\u0010qR\u0018\u0010²\u0001\u001a\u00020\u00118\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b±\u0001\u0010qR\u0018\u0010´\u0001\u001a\u00020\u00118\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b³\u0001\u0010qR\u0018\u0010¶\u0001\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\bµ\u0001\u0010\u000bR\u0018\u0010¸\u0001\u001a\u00020\u00118\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b·\u0001\u0010qR\u0018\u0010º\u0001\u001a\u00020\u00118\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b¹\u0001\u0010qR\u001b\u0010¼\u0001\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b»\u0001\u0010\u0001R\u001b\u0010¾\u0001\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b½\u0001\u0010\u0001R\u0018\u0010À\u0001\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b¿\u0001\u0010\u000bR\"\u0010Ä\u0001\u001a\u000b\u0012\u0004\u0012\u00020Y\u0018\u00010Á\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÂ\u0001\u0010Ã\u0001R\u001b\u0010Ç\u0001\u001a\u0004\u0018\u00010U8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÅ\u0001\u0010Æ\u0001R\u001b\u0010É\u0001\u001a\u0004\u0018\u00010U8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÈ\u0001\u0010Æ\u0001R\u001b\u0010Ë\u0001\u001a\u0004\u0018\u00010U8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÊ\u0001\u0010Æ\u0001R\u0018\u0010Ï\u0001\u001a\u00030Ì\u00018\u0002X\u0004¢\u0006\b\n\u0006\bÍ\u0001\u0010Î\u0001R\u0019\u0010Ò\u0001\u001a\u0004\u0018\u00010p8VX\u0004¢\u0006\b\u001a\u0006\bÐ\u0001\u0010Ñ\u0001R*\u0010Ø\u0001\u001a\u00020\u00042\u0007\u0010Ó\u0001\u001a\u00020\u00048V@VX\u000e¢\u0006\u0010\u001a\u0006\bÔ\u0001\u0010Õ\u0001\"\u0006\bÖ\u0001\u0010×\u0001R,\u0010(\u001a\u0004\u0018\u00010\u00062\t\u0010Ó\u0001\u001a\u0004\u0018\u00010\u00068V@VX\u000e¢\u0006\u000f\u001a\u0006\bÙ\u0001\u0010Ú\u0001\"\u0005\b)\u0010Û\u0001R*\u0010Þ\u0001\u001a\u00020\u00042\u0007\u0010Ó\u0001\u001a\u00020\u00048V@VX\u000e¢\u0006\u0010\u001a\u0006\bÜ\u0001\u0010Õ\u0001\"\u0006\bÝ\u0001\u0010×\u0001R.\u0010á\u0001\u001a\u0004\u0018\u00010\u00062\t\u0010Ó\u0001\u001a\u0004\u0018\u00010\u00068V@VX\u000e¢\u0006\u0010\u001a\u0006\bß\u0001\u0010Ú\u0001\"\u0006\bà\u0001\u0010Û\u0001¨\u0006ê\u0001"}, d2 = {"Lcom/tplink/design/text/TPInnerErrorTextField;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lkotlin/d1;", "Y", "", "newVisible", "", "errorText", "W", "g0", "d0", "Z", "h0", "c0", "Landroid/view/View;", "view", "showAnim", "", "s0", "u0", "Landroid/view/ViewGroup;", "vg", "enabled", "m0", "Landroidx/core/view/a;", "delegate", "setCustomAccessibilityDelegate", "host", "Landroidx/core/view/accessibility/f0;", "info", "i0", "X", "getAccessibilityTraversalLastId", "getExtrasLabel", "Landroid/view/MotionEvent;", "event", "onTouchEvent", "setEnabled", "setInnerErrorEnabled", "setInnerError", "error", "setError", "Landroid/content/res/ColorStateList;", "errorTextColorState", "setErrorTextColor", "getErrorCurrentTextColors", "errorTextAppearance", "setErrorTextAppearance", "helperTextAppearance", "setHelperTextAppearance", "setHelperTextTextAppearance", "setInnerHelperTextEnabled", "warningText", "setInnerHelperText", "colorStateListState", "setHelperTextColor", "color", "setHintTextColor", "colorStateList", "l0", "getHint", "hint", "setHint", "textHintId", "Lwb/a;", "formatter", "setInputTextFormatter", "isForLabel", "setPlaceholderTextForAccessibilityLabel", "important", "setPlaceholderTextImportantForAccessibility", "label", "setPlaceholderTextLabel", "drawableResId", "setStartIconDrawable", "Landroid/graphics/drawable/Drawable;", "drawable", "list", "setStartIconTintList", "setEndIconDrawable", "setEndIconTintList", "setPasswordIconDrawable", "setPasswordIconTintList", "inputType", "setInputType", "", "text", "setText", "getText", "Landroid/text/TextWatcher;", "watcher", "V", "n0", "Landroid/view/View$OnFocusChangeListener;", "listener", "T", "setSelectionEnd", "show", "t0", "maxLength", "setCounterMaxLength", "endIconActivated", "setEndIconActivated", "setClearIconActivated", "setPasswordIconActivated", "endIconCheckable", "setEndIconCheckable", "setClearIconCheckable", "setPasswordIconCheckable", "enable", "setEditTextCopyEnable", "p0", "Landroid/widget/EditText;", "I", "Landroid/widget/EditText;", "internalEditText", "Landroid/widget/TextView;", "J", "Landroid/widget/TextView;", "innerErrorText", "Lcom/tplink/design/divider/MaterialDivider;", "K", "Lcom/tplink/design/divider/MaterialDivider;", "divider", "Lcom/tplink/design/text/TPCheckableImageButton;", "L", "Lcom/tplink/design/text/TPCheckableImageButton;", "startIcon", "M", "passwordIcon", "P", "getClearIcon", "()Lcom/tplink/design/text/TPCheckableImageButton;", "clearIcon", "Landroid/content/Context;", "Q", "Landroid/content/Context;", "context", "S", "Landroid/content/res/ColorStateList;", "editTextTextColors", "Landroid/view/View$OnFocusChangeListener;", "focusChangeListener", "b1", "Landroid/text/TextWatcher;", "textChangeWatcher", "i1", "textColorAutoError", "v1", "getErrorViewTextColor", "()Landroid/content/res/ColorStateList;", "setErrorViewTextColor", "(Landroid/content/res/ColorStateList;)V", "errorViewTextColor", "x1", "Ljava/lang/Integer;", "internalEditTextHeight", "y1", "innerPasswordToggleEnabled", "V1", "innerClearTextEnabled", "b2", "innerErrorStartIconDesc", "i2", "innerErrorStartIcon", "v2", "startIconTintId", "w2", "innerErrorDivider", "x2", "innerErrorPasswordIconDesc", "y2", "innerErrorPasswordIcon", "O2", "passwordIconTintId", "V2", "innerErrorClearIconDesc", "w3", "innerErrorClearIcon", "E3", "endIconTintId", "M3", "editTextCopyEnable", "E4", "errorTextViewAppearance", "M4", "helperTextViewAppearance", "S4", "errorTextViewColor", "G5", "helperTextViewColor", "M5", "errorStatusWarning", "", "G6", "Ljava/util/List;", "mTextChangeListeners", "P7", "Ljava/lang/String;", "lastBeforeChangeValue", "S7", "lastOnChangingValue", "P9", "lastAfterChangeValue", "Lcom/tplink/design/text/i;", "sa", "Lcom/tplink/design/text/i;", "mTextFieldAccessibilityHelper", "getEditText", "()Landroid/widget/EditText;", "editText", "value", "j0", "()Z", "setErrorEnabled", "(Z)V", "isErrorEnabled", "getError", "()Ljava/lang/CharSequence;", "(Ljava/lang/CharSequence;)V", "k0", "setHelperTextEnabled", "isHelperTextEnabled", "getHelperText", "setHelperText", "helperText", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "cc", "a", "b", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public class TPInnerErrorTextField extends ConstraintLayout {
    @NotNull

    /* renamed from: cc  reason: collision with root package name */
    public static final a f46790cc = new a((u) null);

    /* renamed from: dc  reason: collision with root package name */
    private static final int f46791dc = b.p.Widget_TPDesign_TextInputLayout_InnerError;

    /* renamed from: pc  reason: collision with root package name */
    private static sb.c f46792pc;
    private int E3;
    private int E4;
    @Nullable
    private ColorStateList G5;
    /* access modifiers changed from: private */
    @Nullable
    public List<TextWatcher> G6;
    /* access modifiers changed from: private */
    @NotNull
    public final EditText I;
    @NotNull
    private final TextView J;
    @NotNull
    private final MaterialDivider K;
    @NotNull
    private final TPCheckableImageButton L;
    @NotNull
    private final TPCheckableImageButton M;
    private boolean M3;
    private int M4;
    private boolean M5;
    private int O2;
    @NotNull
    private final TPCheckableImageButton P;
    /* access modifiers changed from: private */
    @Nullable
    public String P7;
    /* access modifiers changed from: private */
    @Nullable
    public String P9;
    @NotNull
    private final Context Q;
    @Nullable
    private ColorStateList S;
    @Nullable
    private ColorStateList S4;
    /* access modifiers changed from: private */
    @Nullable
    public String S7;
    private boolean V1;
    private int V2;
    @Nullable
    private View.OnFocusChangeListener W;
    @Nullable

    /* renamed from: b1  reason: collision with root package name */
    private TextWatcher f46793b1;

    /* renamed from: b2  reason: collision with root package name */
    private int f46794b2;

    /* renamed from: i1  reason: collision with root package name */
    private boolean f46795i1;

    /* renamed from: i2  reason: collision with root package name */
    private int f46796i2;
    @NotNull

    /* renamed from: sa  reason: collision with root package name */
    private final i f46797sa;
    @Nullable

    /* renamed from: v1  reason: collision with root package name */
    private ColorStateList f46798v1;

    /* renamed from: v2  reason: collision with root package name */
    private int f46799v2;

    /* renamed from: w2  reason: collision with root package name */
    private boolean f46800w2;

    /* renamed from: w3  reason: collision with root package name */
    private int f46801w3;
    @Nullable

    /* renamed from: x1  reason: collision with root package name */
    private Integer f46802x1;

    /* renamed from: x2  reason: collision with root package name */
    private int f46803x2;

    /* renamed from: y1  reason: collision with root package name */
    private boolean f46804y1;

    /* renamed from: y2  reason: collision with root package name */
    private int f46805y2;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/tplink/design/text/TPInnerErrorTextField$a;", "", "", "DEF_STYLE_RES", "I", "<init>", "()V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\r\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016R\u0017\u0010\r\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\u0010"}, d2 = {"Lcom/tplink/design/text/TPInnerErrorTextField$b;", "Landroidx/core/view/a;", "Landroid/view/View;", "host", "Landroidx/core/view/accessibility/f0;", "info", "Lkotlin/d1;", "C", "Lcom/tplink/design/text/TPInnerErrorTextField;", "d", "Lcom/tplink/design/text/TPInnerErrorTextField;", "J", "()Lcom/tplink/design/text/TPInnerErrorTextField;", "layout", "<init>", "(Lcom/tplink/design/text/TPInnerErrorTextField;)V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    public static class b extends androidx.core.view.a {
        @NotNull

        /* renamed from: d  reason: collision with root package name */
        private final TPInnerErrorTextField f46806d;

        public b(@NotNull TPInnerErrorTextField tPInnerErrorTextField) {
            f0.p(tPInnerErrorTextField, "layout");
            this.f46806d = tPInnerErrorTextField;
        }

        public void C(@NotNull View view, @NotNull androidx.core.view.accessibility.f0 f0Var) {
            f0.p(view, "host");
            f0.p(f0Var, "info");
            super.C(view, f0Var);
            this.f46806d.i0(view, f0Var);
        }

        @NotNull
        public final TPInnerErrorTextField J() {
            return this.f46806d;
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J(\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J(\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/design/text/TPInnerErrorTextField$c", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lkotlin/d1;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    public static final class c implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TPInnerErrorTextField f46807a;

        c(TPInnerErrorTextField tPInnerErrorTextField) {
            this.f46807a = tPInnerErrorTextField;
        }

        public void afterTextChanged(@NotNull Editable editable) {
            f0.p(editable, "s");
            this.f46807a.getClearIcon().setVisibility((TextUtils.isEmpty(editable.toString()) || !this.f46807a.I.isFocused()) ? 8 : 0);
            this.f46807a.c0();
        }

        public void beforeTextChanged(@NotNull CharSequence charSequence, int i10, int i11, int i12) {
            f0.p(charSequence, "s");
        }

        public void onTextChanged(@NotNull CharSequence charSequence, int i10, int i11, int i12) {
            f0.p(charSequence, "s");
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J(\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J(\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/design/text/TPInnerErrorTextField$d", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lkotlin/d1;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    public static final class d implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TPInnerErrorTextField f46808a;

        d(TPInnerErrorTextField tPInnerErrorTextField) {
            this.f46808a = tPInnerErrorTextField;
        }

        public void afterTextChanged(@NotNull Editable editable) {
            f0.p(editable, "s");
            if (!f0.g(editable.toString(), this.f46808a.P9)) {
                if (this.f46808a.G6 != null) {
                    List O = this.f46808a.G6;
                    f0.n(O, "null cannot be cast to non-null type java.util.ArrayList<android.text.TextWatcher>{ kotlin.collections.TypeAliasesKt.ArrayList<android.text.TextWatcher> }");
                    for (TextWatcher afterTextChanged : (ArrayList) O) {
                        afterTextChanged.afterTextChanged(editable);
                    }
                }
                TPInnerErrorTextField tPInnerErrorTextField = this.f46808a;
                tPInnerErrorTextField.P9 = tPInnerErrorTextField.getText();
            }
        }

        public void beforeTextChanged(@NotNull CharSequence charSequence, int i10, int i11, int i12) {
            f0.p(charSequence, "s");
            if (!f0.g(charSequence.toString(), this.f46808a.P7)) {
                if (this.f46808a.G6 != null) {
                    List O = this.f46808a.G6;
                    f0.n(O, "null cannot be cast to non-null type java.util.ArrayList<android.text.TextWatcher>{ kotlin.collections.TypeAliasesKt.ArrayList<android.text.TextWatcher> }");
                    for (TextWatcher beforeTextChanged : (ArrayList) O) {
                        beforeTextChanged.beforeTextChanged(charSequence, i10, i11, i12);
                    }
                }
                this.f46808a.P7 = charSequence.toString();
            }
        }

        public void onTextChanged(@NotNull CharSequence charSequence, int i10, int i11, int i12) {
            f0.p(charSequence, "s");
            if (!f0.g(charSequence.toString(), this.f46808a.S7)) {
                if (this.f46808a.G6 != null) {
                    List O = this.f46808a.G6;
                    f0.n(O, "null cannot be cast to non-null type java.util.ArrayList<android.text.TextWatcher>{ kotlin.collections.TypeAliasesKt.ArrayList<android.text.TextWatcher> }");
                    for (TextWatcher onTextChanged : (ArrayList) O) {
                        onTextChanged.onTextChanged(charSequence, i10, i11, i12);
                    }
                }
                this.f46808a.S7 = charSequence.toString();
            }
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPInnerErrorTextField(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 6, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPInnerErrorTextField(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPInnerErrorTextField(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(yb.b.a(context, attributeSet, i10, f46791dc), attributeSet, i10);
        f0.p(context, "context");
        Context context2 = getContext();
        f0.o(context2, "getContext()");
        this.Q = context2;
        this.M3 = true;
        this.E4 = b.p.Widget_TPDesign_TextView_Error;
        this.M4 = b.p.Widget_TPDesign_TextView_Secondary_Body1;
        Context context3 = getContext();
        int[] iArr = b.q.TPInnerErrorTextField;
        TypedArray obtainStyledAttributes = context3.obtainStyledAttributes(attributeSet, iArr);
        f0.o(obtainStyledAttributes, "getContext().obtainStyle…le.TPInnerErrorTextField)");
        int i11 = 0;
        boolean z10 = obtainStyledAttributes.getBoolean(b.q.TPInnerErrorTextField_exposedDropdownMenu, false);
        obtainStyledAttributes.recycle();
        View inflate = View.inflate(getContext(), z10 ? b.k.tpds_text_field_inner_error_auto_complete_view : b.k.tpds_text_field_inner_error_view, this);
        View findViewById = inflate.findViewById(b.h.text_input_edit_text);
        f0.o(findViewById, "view.findViewById(R.id.text_input_edit_text)");
        EditText editText = (EditText) findViewById;
        this.I = editText;
        View findViewById2 = inflate.findViewById(b.h.text_input_error);
        f0.o(findViewById2, "view.findViewById(R.id.text_input_error)");
        this.J = (TextView) findViewById2;
        View findViewById3 = inflate.findViewById(b.h.text_start_icon);
        f0.o(findViewById3, "view.findViewById(R.id.text_start_icon)");
        this.L = (TPCheckableImageButton) findViewById3;
        View findViewById4 = inflate.findViewById(b.h.end_icon_password);
        f0.o(findViewById4, "view.findViewById(R.id.end_icon_password)");
        this.M = (TPCheckableImageButton) findViewById4;
        View findViewById5 = inflate.findViewById(b.h.text_end_icon_clear);
        f0.o(findViewById5, "view.findViewById(R.id.text_end_icon_clear)");
        this.P = (TPCheckableImageButton) findViewById5;
        View findViewById6 = inflate.findViewById(b.h.text_input_divider);
        f0.o(findViewById6, "view.findViewById(R.id.text_input_divider)");
        MaterialDivider materialDivider = (MaterialDivider) findViewById6;
        this.K = materialDivider;
        int i12 = z10 ? b.p.Widget_TPDesign_TextInputLayout_InnerError_ExposedDropdownMenu : b.p.Widget_TPDesign_TextInputLayout_InnerError;
        i iVar = new i(this, editText);
        this.f46797sa = iVar;
        iVar.d(attributeSet, i10, i12);
        TypedArray obtainStyledAttributes2 = getContext().obtainStyledAttributes(attributeSet, iArr, i10, i12);
        f0.o(obtainStyledAttributes2, "getContext().obtainStyle…efStyleAttr, defStyleRes)");
        this.f46798v1 = obtainStyledAttributes2.getColorStateList(b.q.TPInnerErrorTextField_errorTextColor);
        this.S = editText.getTextColors();
        this.f46795i1 = obtainStyledAttributes2.getBoolean(b.q.TPInnerErrorTextField_textColorAutoError, false);
        editText.setImeOptions(editText.getImeOptions() | jcifs.ntlmssp.a.f91728w);
        editText.setText(obtainStyledAttributes2.getText(b.q.TPInnerErrorTextField_android_text));
        editText.setHint(obtainStyledAttributes2.getText(b.q.TPInnerErrorTextField_android_hint));
        int i13 = obtainStyledAttributes2.getInt(b.q.TPInnerErrorTextField_android_maxLength, -1);
        if (i13 >= 0) {
            editText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(i13)});
        }
        CharSequence text = obtainStyledAttributes2.getText(b.q.TPInnerErrorTextField_android_digits);
        int i14 = obtainStyledAttributes2.getInt(b.q.TPInnerErrorTextField_android_inputType, 0);
        if (text != null) {
            editText.setKeyListener(DigitsKeyListener.getInstance(text.toString()));
            editText.setRawInputType(i14 == 0 ? 1 : i14);
        } else if (i14 != 0) {
            editText.setInputType(i14);
            editText.setTypeface(Typeface.DEFAULT);
        }
        this.M3 = obtainStyledAttributes2.getBoolean(b.q.TPInnerErrorTextField_editTextCopyEnable, true);
        setPaddingRelative(0, 0, 0, 0);
        this.f46804y1 = obtainStyledAttributes2.getBoolean(b.q.TPInnerErrorTextField_innerPasswordToggleEnabled, false);
        this.V1 = obtainStyledAttributes2.getBoolean(b.q.TPInnerErrorTextField_innerClearTextEnabled, false);
        this.f46800w2 = obtainStyledAttributes2.getBoolean(b.q.TPInnerErrorTextField_innerErrorDivider, false);
        this.f46794b2 = obtainStyledAttributes2.getResourceId(b.q.TPInnerErrorTextField_startIconContentDescription, 0);
        this.f46796i2 = obtainStyledAttributes2.getResourceId(b.q.TPInnerErrorTextField_startIconDrawable, 0);
        this.f46799v2 = obtainStyledAttributes2.getResourceId(b.q.TPInnerErrorTextField_startIconTint, 0);
        this.f46803x2 = obtainStyledAttributes2.getResourceId(b.q.TPInnerErrorTextField_passwordToggleContentDescription, 0);
        this.f46805y2 = obtainStyledAttributes2.getResourceId(b.q.TPInnerErrorTextField_passwordToggleDrawable, 0);
        this.O2 = obtainStyledAttributes2.getResourceId(b.q.TPInnerErrorTextField_passwordToggleTint, 0);
        this.V2 = obtainStyledAttributes2.getResourceId(b.q.TPInnerErrorTextField_endIconContentDescription, 0);
        this.f46801w3 = obtainStyledAttributes2.getResourceId(b.q.TPInnerErrorTextField_endIconDrawable, 0);
        this.E3 = obtainStyledAttributes2.getResourceId(b.q.TPInnerErrorTextField_endIconTint, 0);
        setEnabled(obtainStyledAttributes2.getBoolean(b.q.TPInnerErrorTextField_android_enabled, true));
        u0();
        g0();
        d0();
        Z();
        h0();
        Y();
        materialDivider.setVisibility(!this.f46800w2 ? 4 : i11);
        obtainStyledAttributes2.recycle();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TPInnerErrorTextField(Context context, AttributeSet attributeSet, int i10, int i11, u uVar) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? b.c.textInputStyle : i10);
    }

    /* access modifiers changed from: private */
    public static final void U(TPInnerErrorTextField tPInnerErrorTextField, View.OnFocusChangeListener onFocusChangeListener, View view, boolean z10) {
        f0.p(tPInnerErrorTextField, "this$0");
        f0.p(onFocusChangeListener, "$listener");
        View.OnFocusChangeListener onFocusChangeListener2 = tPInnerErrorTextField.W;
        f0.m(onFocusChangeListener2);
        onFocusChangeListener2.onFocusChange(view, z10);
        onFocusChangeListener.onFocusChange(view, z10);
    }

    private final void W(boolean z10, CharSequence charSequence) {
        CharSequence text = this.J.getText();
        if (!(this.J.getVisibility() == 0)) {
            text = null;
        }
        this.f46797sa.a(this.I, text, z10, charSequence);
    }

    private final void Y() {
        setCustomAccessibilityDelegate(new b(this));
    }

    private final void Z() {
        if (!this.V1) {
            this.P.setVisibility(8);
            return;
        }
        if (this.f46801w3 != 0) {
            this.P.setVisibility(8);
            this.P.setImageResource(this.f46801w3);
            this.P.setOnClickListener(new c(this));
        }
        int i10 = this.E3;
        if (!(i10 == 0 || e.a.a(this.Q, i10) == null)) {
            this.P.setImageTintList(e.a.a(this.Q, this.E3));
        }
        int i11 = this.V2;
        if (i11 != 0) {
            this.P.setContentDescription(this.Q.getString(i11));
        }
        this.W = new d(this);
        this.f46793b1 = new c(this);
    }

    /* access modifiers changed from: private */
    public static final void a0(TPInnerErrorTextField tPInnerErrorTextField, View view) {
        if (f46792pc == null) {
            f46792pc = new sb.c();
        }
        if (!f46792pc.b(sb.d.b("com/tplink/design/text/TPInnerErrorTextField", "initClearIconView$lambda$2", new Object[]{view}))) {
            f0.p(tPInnerErrorTextField, "this$0");
            if (tPInnerErrorTextField.I.isEnabled()) {
                tPInnerErrorTextField.I.setText("");
                tPInnerErrorTextField.P.setVisibility(8);
                if (g.q(tPInnerErrorTextField.Q)) {
                    tPInnerErrorTextField.p0();
                }
                tPInnerErrorTextField.c0();
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void b0(TPInnerErrorTextField tPInnerErrorTextField, View view, boolean z10) {
        f0.p(tPInnerErrorTextField, "this$0");
        tPInnerErrorTextField.P.setVisibility((!z10 || TextUtils.isEmpty(tPInnerErrorTextField.getText())) ? 8 : 0);
        tPInnerErrorTextField.setImportantForAccessibility(2);
        tPInnerErrorTextField.I.setImportantForAccessibility(1);
        if (z10) {
            tPInnerErrorTextField.setSelectionEnd();
        }
        tPInnerErrorTextField.c0();
    }

    /* access modifiers changed from: private */
    public final void c0() {
        TPCheckableImageButton tPCheckableImageButton;
        int i10;
        int i11;
        int i12;
        TPCheckableImageButton tPCheckableImageButton2;
        int i13;
        if (this.P.getVisibility() == 0 && this.M.getVisibility() == 0) {
            TPCheckableImageButton tPCheckableImageButton3 = this.M;
            Resources resources = getResources();
            i13 = b.f.tpds_all_dp_4;
            int dimensionPixelSize = resources.getDimensionPixelSize(i13);
            int paddingTop = this.P.getPaddingTop();
            Resources resources2 = getResources();
            int i14 = b.f.tpds_all_dp_12;
            tPCheckableImageButton3.setPaddingRelative(dimensionPixelSize, paddingTop, resources2.getDimensionPixelSize(i14), this.P.getPaddingBottom());
            tPCheckableImageButton2 = this.P;
            i12 = getResources().getDimensionPixelSize(i14);
        } else if (this.P.getVisibility() == 0) {
            tPCheckableImageButton2 = this.P;
            Resources resources3 = getResources();
            int i15 = b.f.tpds_all_dp_12;
            i12 = resources3.getDimensionPixelSize(i15);
            i10 = this.P.getPaddingTop();
            i11 = getResources().getDimensionPixelSize(i15);
            tPCheckableImageButton = this.P;
            tPCheckableImageButton2.setPaddingRelative(i12, i10, i11, tPCheckableImageButton.getPaddingBottom());
        } else if (this.M.getVisibility() == 0) {
            tPCheckableImageButton2 = this.M;
            Resources resources4 = getResources();
            i13 = b.f.tpds_all_dp_12;
            i12 = resources4.getDimensionPixelSize(i13);
        } else {
            return;
        }
        i10 = this.M.getPaddingTop();
        i11 = getResources().getDimensionPixelSize(i13);
        tPCheckableImageButton = this.M;
        tPCheckableImageButton2.setPaddingRelative(i12, i10, i11, tPCheckableImageButton.getPaddingBottom());
    }

    private final void d0() {
        if (!this.f46804y1) {
            this.M.setVisibility(8);
            return;
        }
        this.I.post(new a(this));
        if (this.f46805y2 != 0) {
            this.M.setVisibility(0);
            this.M.setAccessibilityLiveRegion(1);
            c0();
            this.M.setImageResource(this.f46805y2);
            this.M.setOnClickListener(new b(this));
        }
        int i10 = this.f46803x2;
        if (i10 != 0) {
            this.M.setContentDescription(this.Q.getString(i10));
        } else {
            this.M.setContentDescription(this.Q.getString(a.m.password_toggle_content_description));
        }
        int i11 = this.O2;
        if (i11 != 0 && e.a.a(this.Q, i11) != null) {
            this.M.setImageTintList(e.a.a(this.Q, this.O2));
        }
    }

    /* access modifiers changed from: private */
    public static final void e0(TPInnerErrorTextField tPInnerErrorTextField) {
        f0.p(tPInnerErrorTextField, "this$0");
        tPInnerErrorTextField.I.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        tPInnerErrorTextField.f46802x1 = Integer.valueOf(tPInnerErrorTextField.I.getMeasuredHeight());
        tPInnerErrorTextField.M.setChecked(false);
        tPInnerErrorTextField.M.setContentDescription(tPInnerErrorTextField.Q.getString(b.o.tpds_textfield_passwd_show));
        tPInnerErrorTextField.I.setTransformationMethod(PasswordTransformationMethod.getInstance());
        EditText editText = tPInnerErrorTextField.I;
        Integer num = tPInnerErrorTextField.f46802x1;
        f0.m(num);
        editText.setHeight(num.intValue());
    }

    /* access modifiers changed from: private */
    public static final void f0(TPInnerErrorTextField tPInnerErrorTextField, View view) {
        if (f46792pc == null) {
            f46792pc = new sb.c();
        }
        if (!f46792pc.b(sb.d.b("com/tplink/design/text/TPInnerErrorTextField", "initPasswordIconView$lambda$1", new Object[]{view}))) {
            f0.p(tPInnerErrorTextField, "this$0");
            if (!tPInnerErrorTextField.M.isChecked()) {
                tPInnerErrorTextField.M.setChecked(true);
                tPInnerErrorTextField.M.setContentDescription(tPInnerErrorTextField.Q.getString(b.o.tpds_textfield_passwd_hide));
                tPInnerErrorTextField.I.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
            } else {
                tPInnerErrorTextField.M.setChecked(false);
                tPInnerErrorTextField.M.setContentDescription(tPInnerErrorTextField.Q.getString(b.o.tpds_textfield_passwd_show));
                tPInnerErrorTextField.I.setTransformationMethod(PasswordTransformationMethod.getInstance());
                Integer num = tPInnerErrorTextField.f46802x1;
                if (num != null) {
                    EditText editText = tPInnerErrorTextField.I;
                    f0.m(num);
                    editText.setHeight(num.intValue());
                }
            }
            tPInnerErrorTextField.setSelectionEnd();
        }
    }

    private final void g0() {
        ColorStateList a10;
        int i10 = this.f46794b2;
        if (i10 != 0) {
            this.L.setContentDescription(this.Q.getString(i10));
        }
        int i11 = this.f46796i2;
        if (i11 != 0) {
            this.L.setImageResource(i11);
            this.L.setVisibility(0);
            int i12 = this.f46799v2;
            if (i12 != 0 && (a10 = e.a.a(this.Q, i12)) != null) {
                this.L.setImageTintList(a10);
                return;
            }
            return;
        }
        this.L.setVisibility(8);
    }

    private final void h0() {
        List<TextWatcher> list;
        if (this.G6 == null) {
            this.G6 = new ArrayList();
        }
        TextWatcher textWatcher = this.f46793b1;
        if (!(textWatcher == null || (list = this.G6) == null)) {
            f0.m(textWatcher);
            list.add(textWatcher);
        }
        View.OnFocusChangeListener onFocusChangeListener = this.W;
        if (onFocusChangeListener != null) {
            this.I.setOnFocusChangeListener(onFocusChangeListener);
        }
        this.I.addTextChangedListener(new d(this));
    }

    private final void m0(ViewGroup viewGroup, boolean z10) {
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = viewGroup.getChildAt(i10);
            childAt.setEnabled(z10);
            if (childAt instanceof ViewGroup) {
                m0((ViewGroup) childAt, z10);
            }
        }
    }

    private final void s0(View view, boolean z10, int i10) {
        if (z10) {
            AnimatorSet animatorSet = new AnimatorSet();
            if (i10 == 0) {
                view.setVisibility(0);
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "alpha", new float[]{0.0f, 1.0f});
                if (ofFloat != null) {
                    ofFloat.setDuration(300);
                    ofFloat.setInterpolator(new AccelerateInterpolator());
                }
                animatorSet.play(ofFloat);
                animatorSet.start();
            } else if (i10 == 8) {
                view.setVisibility(i10);
            }
        }
    }

    private final void u0() {
        if (this.M3) {
            f.a(this.I);
        } else {
            f.b(this.I);
        }
    }

    public final void T(@NotNull View.OnFocusChangeListener onFocusChangeListener) {
        f0.p(onFocusChangeListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.I.setOnFocusChangeListener(new e(this, onFocusChangeListener));
    }

    public final void V(@Nullable TextWatcher textWatcher) {
        if (textWatcher != null) {
            if (this.G6 == null) {
                this.G6 = new ArrayList();
            }
            List<TextWatcher> list = this.G6;
            f0.m(list);
            list.add(textWatcher);
        }
    }

    public void X() {
        TextView textView;
        int i10;
        boolean z10 = true;
        if (this.J.getVisibility() == 0) {
            if (this.M.getVisibility() == 0) {
                textView = this.J;
                i10 = b.h.end_icon_password;
            } else {
                if (this.P.getVisibility() != 0) {
                    z10 = false;
                }
                textView = this.J;
                i10 = z10 ? b.h.text_end_icon_clear : b.h.text_input_edit_text;
            }
            g.B(textView, i10);
        }
    }

    public final int getAccessibilityTraversalLastId() {
        View view;
        boolean z10 = true;
        if (this.J.getVisibility() == 0) {
            view = this.J;
        } else {
            if (this.M.getVisibility() == 0) {
                view = this.M;
            } else {
                if (this.P.getVisibility() != 0) {
                    z10 = false;
                }
                view = z10 ? this.P : this.I;
            }
        }
        return view.getId();
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final TPCheckableImageButton getClearIcon() {
        return this.P;
    }

    @Nullable
    public EditText getEditText() {
        return this.I;
    }

    @Nullable
    public CharSequence getError() {
        if (j0()) {
            return this.J.getText();
        }
        return null;
    }

    public int getErrorCurrentTextColors() {
        return this.J.getCurrentTextColor();
    }

    /* access modifiers changed from: protected */
    @Nullable
    public final ColorStateList getErrorViewTextColor() {
        return this.f46798v1;
    }

    @Nullable
    public CharSequence getExtrasLabel() {
        return null;
    }

    @Nullable
    public CharSequence getHelperText() {
        if (k0()) {
            return this.J.getText();
        }
        return null;
    }

    @Nullable
    public final CharSequence getHint() {
        return this.I.getHint();
    }

    @NotNull
    public final String getText() {
        return this.I.getText().toString();
    }

    /* access modifiers changed from: protected */
    public void i0(@NotNull View view, @NotNull androidx.core.view.accessibility.f0 f0Var) {
        f0.p(view, "host");
        f0.p(f0Var, "info");
        setImportantForAccessibility(2);
        boolean z10 = true;
        this.I.setImportantForAccessibility(1);
        X();
        String text = getText();
        CharSequence hint = getHint();
        if (this.J.getVisibility() != 0) {
            z10 = false;
        }
        String text2 = z10 ? this.J.getText() : "";
        if (TextUtils.isEmpty(text2)) {
            text2 = null;
        } else if (!this.M5) {
            text2 = this.Q.getString(b.o.error_icon_content_description) + kl.a.f87086c + text2;
        }
        CharSequence c10 = this.f46797sa.c(hint);
        f0Var.Z0(EditText.class.getName());
        this.f46797sa.j(f0Var, this.I, text, hint, (CharSequence) null, text2, getExtrasLabel(), c10, c10, true);
    }

    public boolean j0() {
        return this.J.getVisibility() == 0;
    }

    public boolean k0() {
        return j0() && this.M5;
    }

    public final boolean l0() {
        return true;
    }

    public final void n0(@Nullable TextWatcher textWatcher) {
        List<TextWatcher> list;
        if (textWatcher != null && (list = this.G6) != null) {
            f0.m(list);
            int indexOf = list.indexOf(textWatcher);
            if (indexOf >= 0) {
                List<TextWatcher> list2 = this.G6;
                f0.m(list2);
                list2.remove(indexOf);
            }
        }
    }

    public boolean onTouchEvent(@Nullable MotionEvent motionEvent) {
        boolean onTouchEvent = super.onTouchEvent(motionEvent);
        if (!onTouchEvent && !this.I.isFocused()) {
            this.I.requestFocus();
            setSelectionEnd();
        }
        return onTouchEvent;
    }

    public final void p0() {
        this.f46797sa.e();
    }

    public final void setClearIconActivated(boolean z10) {
        this.P.setActivated(z10);
    }

    public final void setClearIconCheckable(boolean z10) {
        this.P.setCheckable(z10);
    }

    public final void setCounterMaxLength(int i10) {
    }

    public final void setCustomAccessibilityDelegate(@Nullable androidx.core.view.a aVar) {
        ViewCompat.B1(this.I, aVar);
    }

    public final void setEditTextCopyEnable(boolean z10) {
        this.M3 = z10;
        u0();
    }

    public void setEnabled(boolean z10) {
        m0(this, z10);
        super.setEnabled(z10);
    }

    public final void setEndIconActivated(boolean z10) {
        setClearIconActivated(z10);
        setPasswordIconActivated(z10);
    }

    public final void setEndIconCheckable(boolean z10) {
        setClearIconCheckable(z10);
        setPasswordIconCheckable(z10);
    }

    public void setEndIconDrawable(int i10) {
        this.P.setImageDrawable(i10 != 0 ? e.a.b(this.Q, i10) : null);
    }

    public void setEndIconDrawable(@Nullable Drawable drawable) {
        this.P.setImageDrawable(drawable);
    }

    public final void setEndIconTintList(@Nullable ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.P.setImageTintList(colorStateList);
        }
    }

    public void setError(@Nullable CharSequence charSequence) {
        setInnerError(charSequence);
    }

    public final void setError(boolean z10) {
        if (j0() || !this.f46795i1) {
            return;
        }
        if (z10) {
            ColorStateList colorStateList = this.f46798v1;
            if (colorStateList != null) {
                this.I.setTextColor(colorStateList);
                return;
            }
            return;
        }
        this.I.setTextColor(this.S);
    }

    public void setErrorEnabled(boolean z10) {
        setInnerErrorEnabled(z10);
    }

    public void setErrorTextAppearance() {
        TextViewCompat.E(this.J, this.E4);
        ColorStateList colorStateList = this.S4;
        if (colorStateList != null) {
            this.J.setTextColor(colorStateList);
        }
    }

    public void setErrorTextAppearance(int i10) {
        this.E4 = i10;
        setErrorTextAppearance();
    }

    public void setErrorTextColor(@Nullable ColorStateList colorStateList) {
        this.S4 = colorStateList;
    }

    /* access modifiers changed from: protected */
    public final void setErrorViewTextColor(@Nullable ColorStateList colorStateList) {
        this.f46798v1 = colorStateList;
    }

    public void setHelperText(@Nullable CharSequence charSequence) {
        setInnerHelperText(charSequence);
    }

    public void setHelperTextAppearance(int i10) {
        this.M4 = i10;
        setHelperTextTextAppearance();
    }

    public final void setHelperTextColor(@Nullable ColorStateList colorStateList) {
        this.G5 = colorStateList;
    }

    public void setHelperTextEnabled(boolean z10) {
        setInnerHelperTextEnabled(z10);
    }

    public final void setHelperTextTextAppearance() {
        TextViewCompat.E(this.J, this.M4);
        ColorStateList colorStateList = this.G5;
        if (colorStateList != null) {
            this.J.setTextColor(colorStateList);
        }
    }

    public final void setHint(int i10) {
        this.I.setHint(i10);
    }

    public final void setHint(@Nullable CharSequence charSequence) {
        this.I.setHint(charSequence);
    }

    public void setHintTextColor(int i10) {
        this.I.setHintTextColor(i10);
    }

    public final void setHintTextColor(@Nullable ColorStateList colorStateList) {
        this.I.setHintTextColor(colorStateList);
    }

    public void setInnerError(@Nullable CharSequence charSequence) {
        int i10 = TextUtils.isEmpty(charSequence) ? 8 : 0;
        boolean z10 = true;
        W(i10 == 0, charSequence);
        if (i10 == this.J.getVisibility()) {
            z10 = false;
        }
        s0(this.J, z10, i10);
        setErrorTextAppearance();
        if (!TextUtils.isEmpty(charSequence)) {
            this.J.setText(charSequence);
            this.M5 = false;
        }
        if (!TextUtils.isEmpty(charSequence) && !j0() && this.f46795i1) {
            if (!TextUtils.isEmpty(charSequence)) {
                ColorStateList colorStateList = this.f46798v1;
                if (colorStateList != null) {
                    this.I.setTextColor(colorStateList);
                    return;
                }
                return;
            }
            this.I.setTextColor(this.S);
        }
    }

    public void setInnerErrorEnabled(boolean z10) {
        W(z10, (CharSequence) null);
        this.J.setVisibility(z10 ? 0 : 8);
    }

    public void setInnerHelperText(@Nullable CharSequence charSequence) {
        boolean z10 = false;
        int i10 = TextUtils.isEmpty(charSequence) ? 8 : 0;
        W(i10 == 0, charSequence);
        if (i10 != this.J.getVisibility()) {
            z10 = true;
        }
        s0(this.J, z10, i10);
        setHelperTextTextAppearance();
        if (!TextUtils.isEmpty(charSequence)) {
            this.J.setText(charSequence);
            this.M5 = true;
        }
    }

    public final void setInnerHelperTextEnabled(boolean z10) {
    }

    public final void setInputTextFormatter(@Nullable wb.a aVar) {
        this.f46797sa.f(aVar);
    }

    public final void setInputType(int i10) {
        this.I.setInputType(i10);
        this.I.setTypeface(Typeface.DEFAULT);
    }

    public final void setPasswordIconActivated(boolean z10) {
        this.M.setActivated(z10);
    }

    public final void setPasswordIconCheckable(boolean z10) {
        this.M.setCheckable(z10);
    }

    public void setPasswordIconDrawable(int i10) {
        this.M.setImageDrawable(i10 != 0 ? e.a.b(this.Q, i10) : null);
    }

    public void setPasswordIconDrawable(@Nullable Drawable drawable) {
        this.M.setImageDrawable(drawable);
    }

    public final void setPasswordIconTintList(@Nullable ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.M.setImageTintList(colorStateList);
        }
    }

    public final void setPlaceholderTextForAccessibilityLabel(boolean z10) {
        this.f46797sa.g(z10);
    }

    public final void setPlaceholderTextImportantForAccessibility(boolean z10) {
        this.f46797sa.h(z10);
    }

    public final void setPlaceholderTextLabel(@Nullable CharSequence charSequence) {
        this.f46797sa.i(charSequence);
    }

    public final void setSelectionEnd() {
        this.I.setSelection(getText().length());
    }

    public void setStartIconDrawable(int i10) {
        this.L.setImageDrawable(i10 != 0 ? e.a.b(this.Q, i10) : null);
    }

    public void setStartIconDrawable(@Nullable Drawable drawable) {
        this.L.setImageDrawable(drawable);
    }

    public final void setStartIconTintList(@Nullable ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.L.setImageTintList(colorStateList);
        }
    }

    public final void setText(@Nullable String str) {
        this.I.setText(str);
    }

    public final void t0(boolean z10) {
        this.f46800w2 = z10;
        this.K.setVisibility(z10 ? 0 : 4);
    }
}
