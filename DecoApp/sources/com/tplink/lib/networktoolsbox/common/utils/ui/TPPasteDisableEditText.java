package com.tplink.lib.networktoolsbox.common.utils.ui;

import android.content.Context;
import android.text.Editable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.appcompat.widget.AppCompatEditText;
import com.tplink.design.util.accessibility.g;
import com.tplink.lib.networktoolsbox.c;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\u0014B\u0011\b\u0016\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eB\u001b\b\u0016\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\r\u0010\u0011B#\b\u0016\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0007¢\u0006\u0004\b\r\u0010\u0013J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0012\u0010\u0006\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¨\u0006\u0015"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/utils/ui/TPPasteDisableEditText;", "Landroidx/appcompat/widget/AppCompatEditText;", "Lkotlin/d1;", "f", "Landroid/view/accessibility/AccessibilityNodeInfo;", "info", "onInitializeAccessibilityNodeInfo", "", "id", "", "onTextContextMenuItem", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "a", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class TPPasteDisableEditText extends AppCompatEditText {

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u001c\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016J\u001c\u0010\b\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016J\u001c\u0010\u000b\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016J\u0012\u0010\r\u001a\u00020\f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\u0010"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/utils/ui/TPPasteDisableEditText$a;", "Landroid/view/ActionMode$Callback;", "Landroid/view/ActionMode;", "mode", "Landroid/view/Menu;", "menu", "", "onCreateActionMode", "onPrepareActionMode", "Landroid/view/MenuItem;", "item", "onActionItemClicked", "Lkotlin/d1;", "onDestroyActionMode", "<init>", "()V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements ActionMode.Callback {
        public boolean onActionItemClicked(@Nullable ActionMode actionMode, @Nullable MenuItem menuItem) {
            return false;
        }

        public boolean onCreateActionMode(@Nullable ActionMode actionMode, @Nullable Menu menu) {
            return false;
        }

        public void onDestroyActionMode(@Nullable ActionMode actionMode) {
        }

        public boolean onPrepareActionMode(@Nullable ActionMode actionMode, @Nullable Menu menu) {
            return false;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TPPasteDisableEditText(@NotNull Context context) {
        super(context);
        f0.p(context, "context");
        f();
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TPPasteDisableEditText(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        f0.p(context, "context");
        f();
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TPPasteDisableEditText(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        f0.p(context, "context");
        f();
    }

    private final void f() {
        setLongClickable(false);
        setTextIsSelectable(false);
        setImeOptions(268435456);
        setCustomSelectionActionModeCallback(new a());
        setCustomInsertionActionModeCallback(new a());
    }

    public void onInitializeAccessibilityNodeInfo(@Nullable AccessibilityNodeInfo accessibilityNodeInfo) {
        String str;
        String obj;
        String obj2;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        Editable text = getText();
        if (accessibilityNodeInfo != null) {
            String str2 = "";
            if (text == null || text.length() == 0) {
                String[] strArr = new String[2];
                CharSequence contentDescription = getContentDescription();
                if (!(contentDescription == null || (obj2 = contentDescription.toString()) == null)) {
                    str2 = obj2;
                }
                strArr[0] = str2;
                String string = getContext().getString(c.r.tpds_textfield_empty);
                f0.o(string, "context.getString(R.string.tpds_textfield_empty)");
                strArr[1] = string;
                str = g.u(strArr, (Boolean) null, 2, (Object) null);
            } else {
                String[] strArr2 = new String[2];
                CharSequence contentDescription2 = getContentDescription();
                if (!(contentDescription2 == null || (obj = contentDescription2.toString()) == null)) {
                    str2 = obj;
                }
                strArr2[0] = str2;
                strArr2[1] = text.toString();
                str = g.u(strArr2, (Boolean) null, 2, (Object) null);
            }
            accessibilityNodeInfo.setText(str);
        }
    }

    public boolean onTextContextMenuItem(int i10) {
        if (i10 == 16908322 || i10 == 16908337) {
            return true;
        }
        return super.onTextContextMenuItem(i10);
    }
}
