package com.tplink.design.text;

import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.EditText;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\n\u0010\u0002\u001a\u00020\u0001*\u00020\u0000\u001a\n\u0010\u0003\u001a\u00020\u0001*\u00020\u0000¨\u0006\u0004"}, d2 = {"Landroid/widget/EditText;", "Lkotlin/d1;", "b", "a", "libtpdesign_release"}, k = 2, mv = {1, 7, 1})
public final class f {

    @Metadata(d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001c\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016J\u001c\u0010\b\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016J\u001c\u0010\u000b\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016J\u0012\u0010\r\u001a\u00020\f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\u000e"}, d2 = {"com/tplink/design/text/f$a", "Landroid/view/ActionMode$Callback;", "Landroid/view/ActionMode;", "mode", "Landroid/view/Menu;", "menu", "", "onCreateActionMode", "onPrepareActionMode", "Landroid/view/MenuItem;", "item", "onActionItemClicked", "Lkotlin/d1;", "onDestroyActionMode", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements ActionMode.Callback {
        a() {
        }

        public boolean onActionItemClicked(@Nullable ActionMode actionMode, @Nullable MenuItem menuItem) {
            return false;
        }

        public boolean onCreateActionMode(@Nullable ActionMode actionMode, @Nullable Menu menu) {
            return true;
        }

        public void onDestroyActionMode(@Nullable ActionMode actionMode) {
        }

        public boolean onPrepareActionMode(@Nullable ActionMode actionMode, @Nullable Menu menu) {
            MenuItem menuItem = null;
            if ((menu != null ? menu.findItem(16908321) : null) == null && menu != null) {
                menu.add(17039361);
            }
            if (menu != null) {
                menuItem = menu.findItem(16908320);
            }
            if (menuItem != null || menu == null) {
                return true;
            }
            menu.add(17039363);
            return true;
        }
    }

    @Metadata(d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001c\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016J\u001c\u0010\b\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016J\u001c\u0010\u000b\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016J\u0012\u0010\r\u001a\u00020\f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\u000e"}, d2 = {"com/tplink/design/text/f$b", "Landroid/view/ActionMode$Callback;", "Landroid/view/ActionMode;", "mode", "Landroid/view/Menu;", "menu", "", "onCreateActionMode", "onPrepareActionMode", "Landroid/view/MenuItem;", "item", "onActionItemClicked", "Lkotlin/d1;", "onDestroyActionMode", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    public static final class b implements ActionMode.Callback {
        b() {
        }

        public boolean onActionItemClicked(@Nullable ActionMode actionMode, @Nullable MenuItem menuItem) {
            return false;
        }

        public boolean onCreateActionMode(@Nullable ActionMode actionMode, @Nullable Menu menu) {
            return true;
        }

        public void onDestroyActionMode(@Nullable ActionMode actionMode) {
        }

        public boolean onPrepareActionMode(@Nullable ActionMode actionMode, @Nullable Menu menu) {
            if (!(menu == null || menu.findItem(16908320) == null)) {
                menu.removeItem(16908320);
            }
            if (!(menu == null || menu.findItem(16908321) == null)) {
                menu.removeItem(16908321);
            }
            if (!(menu == null || menu.findItem(16908323) == null)) {
                menu.removeItem(16908323);
            }
            if (!(menu == null || menu.findItem(16908330) == null)) {
                menu.removeItem(16908330);
            }
            if (menu == null || menu.findItem(16908341) == null) {
                return true;
            }
            menu.removeItem(16908341);
            return true;
        }
    }

    public static final void a(@NotNull EditText editText) {
        f0.p(editText, "<this>");
        editText.setCustomSelectionActionModeCallback(new a());
    }

    public static final void b(@NotNull EditText editText) {
        f0.p(editText, "<this>");
        editText.setCustomSelectionActionModeCallback(new b());
    }
}
