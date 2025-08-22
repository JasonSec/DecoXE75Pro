package r8;

import android.text.Editable;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0010\u001a\u00020\n\u0012\u0006\u0010\u0011\u001a\u00020\n¢\u0006\u0004\b\u0012\u0010\u0013J$\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016R\u0014\u0010\r\u001a\u00020\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\f¨\u0006\u0014"}, d2 = {"Lr8/d;", "Landroid/view/View$OnKeyListener;", "Landroid/view/View;", "v", "", "keyCode", "Landroid/view/KeyEvent;", "event", "", "onKey", "Landroid/widget/EditText;", "a", "Landroid/widget/EditText;", "editText", "b", "preEditText", "et", "preEt", "<init>", "(Landroid/widget/EditText;Landroid/widget/EditText;)V", "norton_release"}, k = 1, mv = {1, 7, 1})
public final class d implements View.OnKeyListener {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final EditText f51836a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final EditText f51837b;

    public d(@NotNull EditText editText, @NotNull EditText editText2) {
        f0.p(editText, "et");
        f0.p(editText2, "preEt");
        this.f51836a = editText;
        this.f51837b = editText2;
    }

    public boolean onKey(@Nullable View view, int i10, @Nullable KeyEvent keyEvent) {
        if (i10 == 67) {
            boolean z10 = true;
            if (keyEvent != null && keyEvent.getAction() == 0) {
                Editable text = this.f51836a.getText();
                if (!(text == null || text.length() == 0)) {
                    z10 = false;
                }
                if (z10) {
                    this.f51837b.requestFocus();
                    EditText editText = this.f51837b;
                    editText.setSelection(editText.getText().length());
                }
            }
        }
        return false;
    }
}
