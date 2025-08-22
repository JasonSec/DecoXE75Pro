package com.amazon.identity.auth.device.api.authorization.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageButton;
import com.amazon.identity.auth.map.device.utils.a;
import java.util.HashMap;
import java.util.Map;

public class SignInButton extends ImageButton {

    /* renamed from: c  reason: collision with root package name */
    private static final String f17421c = "com.amazon.identity.auth.device.api.authorization.widget.SignInButton";

    /* renamed from: d  reason: collision with root package name */
    private static final String f17422d = "btnlwa";

    /* renamed from: e  reason: collision with root package name */
    private static final String f17423e = "pressed";

    /* renamed from: f  reason: collision with root package name */
    private static final Map<String, Integer> f17424f = new HashMap();

    /* renamed from: a  reason: collision with root package name */
    private Style f17425a = Style.LOGIN_WITH_AMAZON;

    /* renamed from: b  reason: collision with root package name */
    private Color f17426b = Color.GOLD;

    public enum Color {
        GOLD("gold"),
        GRAY("gry"),
        DARK_GRAY("dark_gray");
        
        /* access modifiers changed from: private */
        public final String name;

        private Color(String str) {
            this.name = str;
        }
    }

    public enum Style {
        A_WITH_SMILE("a"),
        LOGIN("login"),
        LOGIN_WITH_AMAZON("loginwithamazon");
        
        /* access modifiers changed from: private */
        public final String name;

        private Style(String str) {
            this.name = str;
        }
    }

    public SignInButton(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        a();
    }

    private void a() {
        setImageResource(getResourceIdForCurrentState());
    }

    private String getButtonDescription() {
        return String.format("Button configuration = { style:%s color:%s pressed:%b }", new Object[]{this.f17425a.toString(), this.f17426b.toString(), Boolean.valueOf(isPressed())});
    }

    private String getButtonNameForCurrentState() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(f17422d);
        sb2.append("_");
        sb2.append(this.f17426b.name);
        sb2.append("_");
        sb2.append(this.f17425a.name);
        if (isPressed()) {
            sb2.append("_");
            sb2.append(f17423e);
        }
        return sb2.toString();
    }

    private int getResourceIdForCurrentState() {
        String buttonNameForCurrentState = getButtonNameForCurrentState();
        Map<String, Integer> map = f17424f;
        Integer num = map.get(buttonNameForCurrentState);
        if (num == null) {
            num = Integer.valueOf(getResources().getIdentifier(String.format("%s:drawable/%s", new Object[]{getContext().getPackageName(), buttonNameForCurrentState}), (String) null, (String) null));
            if (num.intValue() != 0) {
                map.put(buttonNameForCurrentState, num);
            } else {
                String str = f17421c;
                a.c(str, "Could not find the resource ID for the image named \"" + buttonNameForCurrentState + "\". It must be added to the drawables resources  (" + getButtonDescription() + ")");
            }
        }
        return num.intValue();
    }

    public void setColor(Color color) {
        this.f17426b = color;
    }

    public void setPressed(boolean z10) {
        super.setPressed(z10);
        a();
    }

    public void setStyle(Style style) {
        this.f17425a = style;
    }
}
