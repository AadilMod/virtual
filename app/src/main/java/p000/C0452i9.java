package p000;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import java.lang.reflect.Constructor;

/* JADX INFO: renamed from: i9 */
/* JADX INFO: loaded from: classes.dex */
public class C0452i9 {

    /* JADX INFO: renamed from: b */
    public static final Class[] f5421b = {Context.class, AttributeSet.class};

    /* JADX INFO: renamed from: c */
    public static final int[] f5422c = {R.attr.onClick};

    /* JADX INFO: renamed from: d */
    public static final int[] f5423d = {R.attr.accessibilityHeading};

    /* JADX INFO: renamed from: e */
    public static final int[] f5424e = {R.attr.accessibilityPaneTitle};

    /* JADX INFO: renamed from: f */
    public static final int[] f5425f = {R.attr.screenReaderFocusable};

    /* JADX INFO: renamed from: g */
    public static final String[] f5426g = {"android.widget.", "android.view.", "android.webkit."};

    /* JADX INFO: renamed from: h */
    public static final ah2 f5427h = new ah2(0);

    /* JADX INFO: renamed from: a */
    public final Object[] f5428a = new Object[2];

    /* JADX INFO: renamed from: a */
    public C1049y6 mo1642a(Context context, AttributeSet attributeSet) {
        return new C1049y6(context, attributeSet, com.aadil.virtual.R.attr.autoCompleteTextViewStyle);
    }

    /* JADX INFO: renamed from: b */
    public C0008a7 mo1643b(Context context, AttributeSet attributeSet) {
        return new C0008a7(context, attributeSet, com.aadil.virtual.R.attr.buttonStyle);
    }

    /* JADX INFO: renamed from: c */
    public C0096c7 mo1644c(Context context, AttributeSet attributeSet) {
        return new C0096c7(context, attributeSet);
    }

    /* JADX INFO: renamed from: d */
    public C0267d8 mo1645d(Context context, AttributeSet attributeSet) {
        return new C0267d8(context, attributeSet);
    }

    /* JADX INFO: renamed from: e */
    public C0098c9 mo1646e(Context context, AttributeSet attributeSet) {
        return new C0098c9(context, attributeSet);
    }

    /* JADX INFO: renamed from: f */
    public final View m3993f(Context context, String str, String str2) {
        String strConcat;
        ah2 ah2Var = f5427h;
        Constructor constructor = (Constructor) ah2Var.get(str);
        if (constructor == null) {
            if (str2 != null) {
                try {
                    strConcat = str2.concat(str);
                } catch (Exception unused) {
                    return null;
                }
            } else {
                strConcat = str;
            }
            constructor = Class.forName(strConcat, false, context.getClassLoader()).asSubclass(View.class).getConstructor(f5421b);
            ah2Var.put(str, constructor);
        }
        constructor.setAccessible(true);
        return (View) constructor.newInstance(this.f5428a);
    }
}
