package aq;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import skin.support.app.d;
import skin.support.constraint.widget.SkinCompatConstraintLayout;
import skin.support.constraint.widget.SkinCompatGroup;
import skin.support.constraint.widget.SkinCompatLayer;

public class a implements d {
    public View a(@NonNull Context context, String str, @NonNull AttributeSet attributeSet) {
        if ("androidx.constraintlayout.widget.ConstraintLayout".equals(str)) {
            return new SkinCompatConstraintLayout(context, attributeSet);
        }
        if ("androidx.constraintlayout.widget.Group".equals(str)) {
            return new SkinCompatGroup(context, attributeSet);
        }
        if ("androidx.constraintlayout.helper.widget.Layer".equals(str)) {
            return new SkinCompatLayer(context, attributeSet);
        }
        return null;
    }
}
