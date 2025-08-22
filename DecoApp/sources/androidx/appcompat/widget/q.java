package androidx.appcompat.widget;

import android.view.textclassifier.TextClassificationManager;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.util.r;

final class q {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private TextView f1571a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private TextClassifier f1572b;

    @RequiresApi(26)
    private static final class a {
        private a() {
        }

        @DoNotInline
        @NonNull
        static TextClassifier a(@NonNull TextView textView) {
            TextClassificationManager textClassificationManager = (TextClassificationManager) textView.getContext().getSystemService(TextClassificationManager.class);
            return textClassificationManager != null ? textClassificationManager.getTextClassifier() : TextClassifier.NO_OP;
        }
    }

    q(@NonNull TextView textView) {
        this.f1571a = (TextView) r.l(textView);
    }

    @RequiresApi(api = 26)
    @NonNull
    public TextClassifier a() {
        TextClassifier textClassifier = this.f1572b;
        return textClassifier == null ? a.a(this.f1571a) : textClassifier;
    }

    @RequiresApi(api = 26)
    public void b(@Nullable TextClassifier textClassifier) {
        this.f1572b = textClassifier;
    }
}
