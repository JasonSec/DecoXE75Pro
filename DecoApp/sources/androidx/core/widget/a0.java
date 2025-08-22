package androidx.core.widget;

import android.content.ClipData;
import android.content.Context;
import android.text.Editable;
import android.text.Selection;
import android.text.Spanned;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.view.ContentInfoCompat;
import androidx.core.view.p1;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public final class a0 implements p1 {

    /* renamed from: a  reason: collision with root package name */
    private static final String f10112a = "ReceiveContent";

    @RequiresApi(16)
    private static final class a {
        private a() {
        }

        static CharSequence a(@NonNull Context context, @NonNull ClipData.Item item, int i10) {
            if ((i10 & 1) == 0) {
                return item.coerceToStyledText(context);
            }
            CharSequence coerceToText = item.coerceToText(context);
            return coerceToText instanceof Spanned ? coerceToText.toString() : coerceToText;
        }
    }

    private static final class b {
        private b() {
        }

        static CharSequence a(@NonNull Context context, @NonNull ClipData.Item item, int i10) {
            CharSequence coerceToText = item.coerceToText(context);
            return ((i10 & 1) == 0 || !(coerceToText instanceof Spanned)) ? coerceToText : coerceToText.toString();
        }
    }

    private static CharSequence b(@NonNull Context context, @NonNull ClipData.Item item, int i10) {
        return a.a(context, item, i10);
    }

    private static void c(@NonNull Editable editable, @NonNull CharSequence charSequence) {
        int selectionStart = Selection.getSelectionStart(editable);
        int selectionEnd = Selection.getSelectionEnd(editable);
        int max = Math.max(0, Math.min(selectionStart, selectionEnd));
        int max2 = Math.max(0, Math.max(selectionStart, selectionEnd));
        Selection.setSelection(editable, max2);
        editable.replace(max, max2, charSequence);
    }

    @Nullable
    public ContentInfoCompat a(@NonNull View view, @NonNull ContentInfoCompat contentInfoCompat) {
        if (Log.isLoggable(f10112a, 3)) {
            Log.d(f10112a, "onReceive: " + contentInfoCompat);
        }
        if (contentInfoCompat.g() == 2) {
            return contentInfoCompat;
        }
        ClipData c10 = contentInfoCompat.c();
        int e10 = contentInfoCompat.e();
        TextView textView = (TextView) view;
        Editable editable = (Editable) textView.getText();
        Context context = textView.getContext();
        boolean z10 = false;
        for (int i10 = 0; i10 < c10.getItemCount(); i10++) {
            CharSequence b10 = b(context, c10.getItemAt(i10), e10);
            if (b10 != null) {
                if (!z10) {
                    c(editable, b10);
                    z10 = true;
                } else {
                    editable.insert(Selection.getSelectionEnd(editable), "\n");
                    editable.insert(Selection.getSelectionEnd(editable), b10);
                }
            }
        }
        return null;
    }
}
