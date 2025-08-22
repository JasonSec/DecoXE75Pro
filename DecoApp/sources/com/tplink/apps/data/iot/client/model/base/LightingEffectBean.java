package com.tplink.apps.data.iot.client.model.base;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Objects;
import rd.b;

public class LightingEffectBean implements Serializable, Cloneable {
    private Integer bAdjusted;
    private Integer[][] backgrounds;
    private Integer brightness;
    @SerializedName("brightness_range")
    private Integer[] brightnessRange;
    private Integer custom;
    private Integer direction;
    @SerializedName("display_colors")
    private Integer[][] displayColors;
    private Integer duration;
    private Integer enable;
    @SerializedName("expansion_strategy")
    private Integer expansionStrategy;
    private Integer fadeoff;
    @SerializedName("hue_range")
    private Integer[] hueRange;

    /* renamed from: id  reason: collision with root package name */
    private String f28367id;
    @SerializedName("init_states")
    private Integer[][] initStates;
    private String name;
    @SerializedName("random_seed")
    private Integer randomSeed;
    @SerializedName("repeat_times")
    public Integer repeatTimes;
    @SerializedName("saturation_range")
    private Integer[] saturationRange;
    @SerializedName("segment_length")
    private Integer segmentLength;
    private Integer[] segments;
    private Integer[][] sequence;
    private Integer spread;
    private Integer transition;
    @SerializedName("transition_range")
    private Integer[] transitionRange;
    private String type;

    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private String f28368a;

        /* renamed from: b  reason: collision with root package name */
        private String f28369b;

        /* renamed from: c  reason: collision with root package name */
        private String f28370c;

        /* renamed from: d  reason: collision with root package name */
        private Integer f28371d;

        /* renamed from: e  reason: collision with root package name */
        private Integer f28372e;

        /* renamed from: f  reason: collision with root package name */
        private Integer f28373f;

        /* renamed from: g  reason: collision with root package name */
        private Integer f28374g;

        /* renamed from: h  reason: collision with root package name */
        private Integer f28375h;

        /* renamed from: i  reason: collision with root package name */
        private Integer f28376i;

        /* renamed from: j  reason: collision with root package name */
        private Integer f28377j;

        /* renamed from: k  reason: collision with root package name */
        private Integer f28378k;

        /* renamed from: l  reason: collision with root package name */
        private Integer f28379l;

        /* renamed from: m  reason: collision with root package name */
        private Integer[] f28380m;

        /* renamed from: n  reason: collision with root package name */
        private Integer f28381n;

        /* renamed from: o  reason: collision with root package name */
        private Integer[] f28382o;

        /* renamed from: p  reason: collision with root package name */
        private Integer[] f28383p;

        /* renamed from: q  reason: collision with root package name */
        private Integer[] f28384q;

        /* renamed from: r  reason: collision with root package name */
        private Integer[] f28385r;

        /* renamed from: s  reason: collision with root package name */
        private Integer[][] f28386s;

        /* renamed from: t  reason: collision with root package name */
        private Integer[][] f28387t;

        /* renamed from: u  reason: collision with root package name */
        private Integer[][] f28388u;

        /* renamed from: v  reason: collision with root package name */
        private Integer f28389v;

        /* renamed from: w  reason: collision with root package name */
        private Integer f28390w;

        /* renamed from: x  reason: collision with root package name */
        private Integer f28391x;

        /* renamed from: y  reason: collision with root package name */
        private Integer[][] f28392y;

        public static a q() {
            return new a();
        }

        public a A(String str) {
            this.f28369b = str;
            return this;
        }

        public a a(Integer num) {
            this.f28376i = num;
            return this;
        }

        public a b(Integer[][] numArr) {
            this.f28387t = numArr;
            return this;
        }

        public a c(Integer num) {
            this.f28375h = num;
            return this;
        }

        public a d(Integer[] numArr) {
            this.f28383p = numArr;
            return this;
        }

        public LightingEffectBean e() {
            LightingEffectBean lightingEffectBean = new LightingEffectBean();
            lightingEffectBean.setId(this.f28368a);
            lightingEffectBean.setType(this.f28369b);
            lightingEffectBean.setName(this.f28370c);
            lightingEffectBean.setCustom(this.f28371d);
            lightingEffectBean.setEnable(this.f28372e);
            lightingEffectBean.setTransition(this.f28373f);
            lightingEffectBean.setDuration(this.f28374g);
            lightingEffectBean.setBrightness(this.f28375h);
            lightingEffectBean.setbAdjusted(this.f28376i);
            lightingEffectBean.setSegmentLength(this.f28377j);
            lightingEffectBean.setFadeoff(this.f28378k);
            lightingEffectBean.setExpansionStrategy(this.f28379l);
            lightingEffectBean.setSegments(this.f28380m);
            lightingEffectBean.setRandomSeed(this.f28381n);
            lightingEffectBean.setHueRange(this.f28382o);
            lightingEffectBean.setBrightnessRange(this.f28383p);
            lightingEffectBean.setSaturationRange(this.f28384q);
            lightingEffectBean.setTransitionRange(this.f28385r);
            lightingEffectBean.setInitStates(this.f28386s);
            lightingEffectBean.setBackgrounds(this.f28387t);
            lightingEffectBean.setSequence(this.f28388u);
            lightingEffectBean.setDirection(this.f28389v);
            lightingEffectBean.setSpread(this.f28390w);
            lightingEffectBean.setRepeatTimes(this.f28391x);
            lightingEffectBean.setDisplayColors(this.f28392y);
            return lightingEffectBean;
        }

        public a f(Integer num) {
            this.f28371d = num;
            return this;
        }

        public a g(Integer num) {
            this.f28389v = num;
            return this;
        }

        public a h(Integer[][] numArr) {
            this.f28392y = numArr;
            return this;
        }

        public a i(Integer num) {
            this.f28374g = num;
            return this;
        }

        public a j(Integer num) {
            this.f28372e = num;
            return this;
        }

        public a k(Integer num) {
            this.f28379l = num;
            return this;
        }

        public a l(Integer num) {
            this.f28378k = num;
            return this;
        }

        public a m(Integer[] numArr) {
            this.f28382o = numArr;
            return this;
        }

        public a n(String str) {
            this.f28368a = str;
            return this;
        }

        public a o(Integer[][] numArr) {
            this.f28386s = numArr;
            return this;
        }

        public a p(String str) {
            this.f28370c = str;
            return this;
        }

        public a r(Integer num) {
            this.f28381n = num;
            return this;
        }

        public a s(Integer num) {
            this.f28391x = num;
            return this;
        }

        public a t(Integer[] numArr) {
            this.f28384q = numArr;
            return this;
        }

        public a u(Integer num) {
            this.f28377j = num;
            return this;
        }

        public a v(Integer[] numArr) {
            this.f28380m = numArr;
            return this;
        }

        public a w(Integer[][] numArr) {
            this.f28388u = numArr;
            return this;
        }

        public a x(Integer num) {
            this.f28390w = num;
            return this;
        }

        public a y(Integer num) {
            this.f28373f = num;
            return this;
        }

        public a z(Integer[] numArr) {
            this.f28385r = numArr;
            return this;
        }
    }

    public LightingEffectBean clone() {
        try {
            return (LightingEffectBean) super.clone();
        } catch (CloneNotSupportedException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public boolean equals(@Nullable Object obj) {
        String str;
        String str2;
        Integer num;
        Integer num2;
        Integer num3;
        Integer num4;
        Integer num5;
        Integer num6;
        Integer num7;
        Integer num8;
        Integer num9;
        Integer num10;
        Integer num11;
        Integer num12;
        Integer num13;
        Integer[] numArr;
        Integer[] numArr2;
        Integer[] numArr3;
        Integer[] numArr4;
        Integer[] numArr5;
        Integer[][] numArr6;
        Integer[][] numArr7;
        Integer[][] numArr8;
        Integer[][] numArr9;
        if (obj != null && (obj instanceof LightingEffectBean)) {
            if (obj == this) {
                return true;
            }
            LightingEffectBean lightingEffectBean = (LightingEffectBean) obj;
            String str3 = this.f28367id;
            if ((str3 != null || lightingEffectBean.f28367id == null) && Objects.equals(str3, lightingEffectBean.f28367id) && (((str = this.type) != null || lightingEffectBean.type == null) && Objects.equals(str, lightingEffectBean.type) && (((str2 = this.name) != null || lightingEffectBean.name == null) && Objects.equals(str2, lightingEffectBean.name) && (((num = this.custom) != null || lightingEffectBean.custom == null) && Objects.equals(num, lightingEffectBean.custom) && (((num2 = this.enable) != null || lightingEffectBean.enable == null) && Objects.equals(num2, lightingEffectBean.enable) && (((num3 = this.transition) != null || lightingEffectBean.transition == null) && Objects.equals(num3, lightingEffectBean.transition) && (((num4 = this.duration) != null || lightingEffectBean.duration == null) && Objects.equals(num4, lightingEffectBean.duration) && (((num5 = this.brightness) != null || lightingEffectBean.brightness == null) && Objects.equals(num5, lightingEffectBean.brightness) && (((num6 = this.bAdjusted) != null || lightingEffectBean.bAdjusted == null) && Objects.equals(num6, lightingEffectBean.bAdjusted) && (((num7 = this.fadeoff) != null || lightingEffectBean.fadeoff == null) && Objects.equals(num7, lightingEffectBean.fadeoff) && (((num8 = this.segmentLength) != null || lightingEffectBean.segmentLength == null) && Objects.equals(num8, lightingEffectBean.segmentLength) && (((num9 = this.expansionStrategy) != null || lightingEffectBean.expansionStrategy == null) && Objects.equals(num9, lightingEffectBean.expansionStrategy) && (((num10 = this.randomSeed) != null || lightingEffectBean.randomSeed == null) && Objects.equals(num10, lightingEffectBean.randomSeed) && (((num11 = this.direction) != null || lightingEffectBean.direction == null) && Objects.equals(num11, lightingEffectBean.direction) && (((num12 = this.spread) != null || lightingEffectBean.spread == null) && Objects.equals(num12, lightingEffectBean.spread) && (((num13 = this.repeatTimes) != null || lightingEffectBean.repeatTimes == null) && Objects.equals(num13, lightingEffectBean.repeatTimes) && (((numArr = this.segments) != null || lightingEffectBean.segments == null) && Arrays.equals(numArr, lightingEffectBean.segments) && (((numArr2 = this.hueRange) != null || lightingEffectBean.hueRange == null) && Arrays.equals(numArr2, lightingEffectBean.hueRange) && (((numArr3 = this.brightnessRange) != null || lightingEffectBean.brightnessRange == null) && Arrays.equals(numArr3, lightingEffectBean.brightnessRange) && (((numArr4 = this.saturationRange) != null || lightingEffectBean.saturationRange == null) && Arrays.equals(numArr4, lightingEffectBean.saturationRange) && (((numArr5 = this.transitionRange) != null || lightingEffectBean.transitionRange == null) && Arrays.equals(numArr5, lightingEffectBean.transitionRange) && (((numArr6 = this.initStates) != null || lightingEffectBean.initStates == null) && Arrays.deepEquals(numArr6, lightingEffectBean.initStates) && (((numArr7 = this.backgrounds) != null || lightingEffectBean.backgrounds == null) && Arrays.deepEquals(numArr7, lightingEffectBean.backgrounds) && (((numArr8 = this.sequence) != null || lightingEffectBean.sequence == null) && Arrays.deepEquals(numArr8, lightingEffectBean.sequence) && (((numArr9 = this.displayColors) != null || lightingEffectBean.displayColors == null) && Arrays.deepEquals(numArr9, lightingEffectBean.displayColors)))))))))))))))))))))))))) {
                return true;
            }
        }
        return false;
    }

    public String getId() {
        return this.f28367id;
    }

    public String getName() {
        return this.name;
    }

    public boolean isSameName(LightingEffectBean lightingEffectBean) {
        return lightingEffectBean != null && !TextUtils.isEmpty(this.name) && !TextUtils.isEmpty(lightingEffectBean.getName()) && this.name.equals(lightingEffectBean.getName());
    }

    public void setBackgrounds(Integer[][] numArr) {
        this.backgrounds = numArr;
    }

    public void setBrightness(Integer num) {
        this.brightness = num;
    }

    public void setBrightnessRange(Integer[] numArr) {
        this.brightnessRange = numArr;
    }

    public void setCustom(Integer num) {
        this.custom = num;
    }

    public void setDirection(Integer num) {
        this.direction = num;
    }

    public void setDisplayColors(Integer[][] numArr) {
        this.displayColors = numArr;
    }

    public void setDuration(Integer num) {
        this.duration = num;
    }

    public void setEnable(Integer num) {
        this.enable = num;
    }

    public void setExpansionStrategy(Integer num) {
        this.expansionStrategy = num;
    }

    public void setFadeoff(Integer num) {
        this.fadeoff = num;
    }

    public void setHueRange(Integer[] numArr) {
        this.hueRange = numArr;
    }

    public void setId(String str) {
        this.f28367id = str;
    }

    public void setInitStates(Integer[][] numArr) {
        this.initStates = numArr;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setRandomSeed(Integer num) {
        this.randomSeed = num;
    }

    public void setRepeatTimes(Integer num) {
        this.repeatTimes = num;
    }

    public void setSaturationRange(Integer[] numArr) {
        this.saturationRange = numArr;
    }

    public void setSegmentLength(Integer num) {
        this.segmentLength = num;
    }

    public void setSegments(Integer[] numArr) {
        this.segments = numArr;
    }

    public void setSequence(Integer[][] numArr) {
        this.sequence = numArr;
    }

    public void setSpread(Integer num) {
        this.spread = num;
    }

    public void setTransition(Integer num) {
        this.transition = num;
    }

    public void setTransitionRange(Integer[] numArr) {
        this.transitionRange = numArr;
    }

    public void setType(String str) {
        this.type = str;
    }

    public void setbAdjusted(Integer num) {
        this.bAdjusted = num;
    }

    @NonNull
    public String toString() {
        return b.a().z(this);
    }
}
