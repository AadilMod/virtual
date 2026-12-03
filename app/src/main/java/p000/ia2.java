package p000;

import android.R;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Build;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public abstract class ia2 {

    /* JADX INFO: renamed from: a */
    public static final int[] f5444a = {R.attr.state_pressed};

    /* JADX INFO: renamed from: b */
    public static final int[] f5445b = {R.attr.state_focused};

    /* JADX INFO: renamed from: c */
    public static final int[] f5446c = {R.attr.state_selected, R.attr.state_pressed};

    /* JADX INFO: renamed from: d */
    public static final int[] f5447d = {R.attr.state_selected};

    /* JADX INFO: renamed from: e */
    public static final int[] f5448e = {R.attr.state_enabled, R.attr.state_pressed};

    /* JADX INFO: renamed from: f */
    public static final String f5449f = ia2.class.getSimpleName();

    /* JADX INFO: renamed from: a */
    public static int m3994a(ColorStateList colorStateList, int[] iArr) {
        int colorForState = colorStateList != null ? colorStateList.getColorForState(iArr, colorStateList.getDefaultColor()) : 0;
        return AbstractC0997ws.m8325d(colorForState, Math.min(Color.alpha(colorForState) * 2, 255));
    }

    /* JADX INFO: renamed from: b */
    public static ColorStateList m3995b(ColorStateList colorStateList) {
        if (colorStateList == null) {
            return ColorStateList.valueOf(0);
        }
        if (Build.VERSION.SDK_INT <= 27 && Color.alpha(colorStateList.getDefaultColor()) == 0 && Color.alpha(colorStateList.getColorForState(f5448e, 0)) != 0) {
            Log.w(f5449f, "Use a non-transparent color for the default color as it will be used to finish ripple animations.");
        }
        return colorStateList;
    }
}
