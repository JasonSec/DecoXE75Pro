package skin.support.app;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import io.netty.util.internal.StringUtil;
import skin.support.content.res.k;
import skin.support.widget.SkinCompatActionMenuItemView;
import skin.support.widget.SkinCompatAutoCompleteTextView;
import skin.support.widget.SkinCompatButton;
import skin.support.widget.SkinCompatCheckBox;
import skin.support.widget.SkinCompatCheckedTextView;
import skin.support.widget.SkinCompatEditText;
import skin.support.widget.SkinCompatFrameLayout;
import skin.support.widget.SkinCompatImageButton;
import skin.support.widget.SkinCompatImageView;
import skin.support.widget.SkinCompatLinearLayout;
import skin.support.widget.SkinCompatMultiAutoCompleteTextView;
import skin.support.widget.SkinCompatNestedScrollView;
import skin.support.widget.SkinCompatProgressBar;
import skin.support.widget.SkinCompatRadioButton;
import skin.support.widget.SkinCompatRadioGroup;
import skin.support.widget.SkinCompatRatingBar;
import skin.support.widget.SkinCompatRelativeLayout;
import skin.support.widget.SkinCompatScrollView;
import skin.support.widget.SkinCompatSeekBar;
import skin.support.widget.SkinCompatSpinner;
import skin.support.widget.SkinCompatSwitch;
import skin.support.widget.SkinCompatTextView;
import skin.support.widget.SkinCompatToggleButton;
import skin.support.widget.SkinCompatToolbar;
import skin.support.widget.SkinCompatView;

public class b implements d {
    public b() {
        k.b();
    }

    private View b(Context context, String str, AttributeSet attributeSet) {
        if (str.contains(com.alibaba.android.arouter.utils.b.f17338h)) {
            return null;
        }
        char c10 = 65535;
        switch (str.hashCode()) {
            case -1946472170:
                if (str.equals("RatingBar")) {
                    c10 = 0;
                    break;
                }
                break;
            case -1495589242:
                if (str.equals("ProgressBar")) {
                    c10 = 1;
                    break;
                }
                break;
            case -1455429095:
                if (str.equals("CheckedTextView")) {
                    c10 = 2;
                    break;
                }
                break;
            case -1346021293:
                if (str.equals("MultiAutoCompleteTextView")) {
                    c10 = 3;
                    break;
                }
                break;
            case -938935918:
                if (str.equals("TextView")) {
                    c10 = 4;
                    break;
                }
                break;
            case -937446323:
                if (str.equals("ImageButton")) {
                    c10 = 5;
                    break;
                }
                break;
            case -658531749:
                if (str.equals("SeekBar")) {
                    c10 = 6;
                    break;
                }
                break;
            case -443652810:
                if (str.equals("RelativeLayout")) {
                    c10 = 7;
                    break;
                }
                break;
            case -339785223:
                if (str.equals("Spinner")) {
                    c10 = 8;
                    break;
                }
                break;
            case 2666181:
                if (str.equals("View")) {
                    c10 = 9;
                    break;
                }
                break;
            case 776382189:
                if (str.equals("RadioButton")) {
                    c10 = 10;
                    break;
                }
                break;
            case 799298502:
                if (str.equals("ToggleButton")) {
                    c10 = 11;
                    break;
                }
                break;
            case 1125864064:
                if (str.equals("ImageView")) {
                    c10 = 12;
                    break;
                }
                break;
            case 1127291599:
                if (str.equals("LinearLayout")) {
                    c10 = StringUtil.CARRIAGE_RETURN;
                    break;
                }
                break;
            case 1310765783:
                if (str.equals("FrameLayout")) {
                    c10 = 14;
                    break;
                }
                break;
            case 1413872058:
                if (str.equals("AutoCompleteTextView")) {
                    c10 = 15;
                    break;
                }
                break;
            case 1601505219:
                if (str.equals("CheckBox")) {
                    c10 = 16;
                    break;
                }
                break;
            case 1666676343:
                if (str.equals("EditText")) {
                    c10 = 17;
                    break;
                }
                break;
            case 1969230692:
                if (str.equals("RadioGroup")) {
                    c10 = 18;
                    break;
                }
                break;
            case 2001146706:
                if (str.equals("Button")) {
                    c10 = 19;
                    break;
                }
                break;
            case 2059813682:
                if (str.equals("ScrollView")) {
                    c10 = 20;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                return new SkinCompatRatingBar(context, attributeSet);
            case 1:
                return new SkinCompatProgressBar(context, attributeSet);
            case 2:
                return new SkinCompatCheckedTextView(context, attributeSet);
            case 3:
                return new SkinCompatMultiAutoCompleteTextView(context, attributeSet);
            case 4:
                return new SkinCompatTextView(context, attributeSet);
            case 5:
                return new SkinCompatImageButton(context, attributeSet);
            case 6:
                return new SkinCompatSeekBar(context, attributeSet);
            case 7:
                return new SkinCompatRelativeLayout(context, attributeSet);
            case 8:
                return new SkinCompatSpinner(context, attributeSet);
            case 9:
                return new SkinCompatView(context, attributeSet);
            case 10:
                return new SkinCompatRadioButton(context, attributeSet);
            case 11:
                return new SkinCompatToggleButton(context, attributeSet);
            case 12:
                return new SkinCompatImageView(context, attributeSet);
            case 13:
                return new SkinCompatLinearLayout(context, attributeSet);
            case 14:
                return new SkinCompatFrameLayout(context, attributeSet);
            case 15:
                return new SkinCompatAutoCompleteTextView(context, attributeSet);
            case 16:
                return new SkinCompatCheckBox(context, attributeSet);
            case 17:
                return new SkinCompatEditText(context, attributeSet);
            case 18:
                return new SkinCompatRadioGroup(context, attributeSet);
            case 19:
                return new SkinCompatButton(context, attributeSet);
            case 20:
                return new SkinCompatScrollView(context, attributeSet);
            default:
                return null;
        }
    }

    private View c(Context context, String str, AttributeSet attributeSet) {
        View skinCompatActionMenuItemView;
        str.hashCode();
        char c10 = 65535;
        switch (str.hashCode()) {
            case -1338699837:
                if (str.equals("androidx.appcompat.view.menu.ActionMenuItemView")) {
                    c10 = 0;
                    break;
                }
                break;
            case 171496577:
                if (str.equals("androidx.appcompat.widget.Toolbar")) {
                    c10 = 1;
                    break;
                }
                break;
            case 1041003657:
                if (str.equals("androidx.core.widget.NestedScrollView")) {
                    c10 = 2;
                    break;
                }
                break;
            case 1349782160:
                if (str.equals("androidx.appcompat.widget.SwitchCompat")) {
                    c10 = 3;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                skinCompatActionMenuItemView = new SkinCompatActionMenuItemView(context, attributeSet);
                break;
            case 1:
                skinCompatActionMenuItemView = new SkinCompatToolbar(context, attributeSet);
                break;
            case 2:
                skinCompatActionMenuItemView = new SkinCompatNestedScrollView(context, attributeSet);
                break;
            case 3:
                skinCompatActionMenuItemView = new SkinCompatSwitch(context, attributeSet);
                break;
            default:
                return null;
        }
        return skinCompatActionMenuItemView;
    }

    public View a(@NonNull Context context, String str, @NonNull AttributeSet attributeSet) {
        View b10 = b(context, str, attributeSet);
        return b10 == null ? c(context, str, attributeSet) : b10;
    }
}
