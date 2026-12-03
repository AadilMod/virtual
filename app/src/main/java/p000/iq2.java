package p000;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public abstract class iq2 {

    /* JADX INFO: renamed from: a */
    public static final ThreadLocal f5732a = new ThreadLocal();

    /* JADX INFO: renamed from: b */
    public static final int[] f5733b = {-16842910};

    /* JADX INFO: renamed from: c */
    public static final int[] f5734c = {R.attr.state_focused};

    /* JADX INFO: renamed from: d */
    public static final int[] f5735d = {R.attr.state_pressed};

    /* JADX INFO: renamed from: e */
    public static final int[] f5736e = {R.attr.state_checked};

    /* JADX INFO: renamed from: f */
    public static final int[] f5737f = new int[0];

    /* JADX INFO: renamed from: g */
    public static final int[] f5738g = new int[1];

    /* JADX INFO: renamed from: a */
    public static void m4192a(View view, Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(k32.f6514j);
        try {
            if (!typedArrayObtainStyledAttributes.hasValue(117)) {
                Log.e("ThemeUtils", "View " + view.getClass() + " is an AppCompat widget that can only be used with a Theme.AppCompat theme (or descendant).");
            }
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: renamed from: b */
    public static int m4193b(Context context, int i) {
        ColorStateList colorStateListM4195d = m4195d(context, i);
        if (colorStateListM4195d != null && colorStateListM4195d.isStateful()) {
            return colorStateListM4195d.getColorForState(f5733b, colorStateListM4195d.getDefaultColor());
        }
        ThreadLocal threadLocal = f5732a;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        context.getTheme().resolveAttribute(R.attr.disabledAlpha, typedValue, true);
        float f = typedValue.getFloat();
        int iM4194c = m4194c(context, i);
        return AbstractC0997ws.m8325d(iM4194c, Math.round(Color.alpha(iM4194c) * f));
    }

    /* JADX INFO: renamed from: c */
    public static int m4194c(Context context, int i) {
        int[] iArr = f5738g;
        iArr[0] = i;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, iArr);
        try {
            return typedArrayObtainStyledAttributes.getColor(0, 0);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: renamed from: d */
    public static ColorStateList m4195d(Context context, int i) {
        ColorStateList colorStateList;
        int resourceId;
        int[] iArr = f5738g;
        iArr[0] = i;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, iArr);
        try {
            if (!typedArrayObtainStyledAttributes.hasValue(0) || (resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0)) == 0 || (colorStateList = by0.m1248m(context, resourceId)) == null) {
                colorStateList = typedArrayObtainStyledAttributes.getColorStateList(0);
            }
            return colorStateList;
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }
}
