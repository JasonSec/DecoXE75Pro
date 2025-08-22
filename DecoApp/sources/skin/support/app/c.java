package skin.support.app;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import skin.support.widget.SkinCompatCardView;

public class c implements d {
    public View a(@NonNull Context context, String str, @NonNull AttributeSet attributeSet) {
        if ("androidx.cardview.widget.CardView".equals(str)) {
            return new SkinCompatCardView(context, attributeSet);
        }
        return null;
    }
}
