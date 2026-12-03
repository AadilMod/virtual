package p000;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public abstract class l03 {

    /* JADX INFO: renamed from: a */
    public static final r03 f7010a;

    /* JADX INFO: renamed from: b */
    public static final C0282dn f7011b;

    static {
        if (Build.VERSION.SDK_INT >= 29) {
            f7010a = new s03();
        } else {
            f7010a = new r03();
        }
        f7011b = new C0282dn(13, Float.class, "translationAlpha");
        new C0282dn(14, Rect.class, "clipBounds");
    }

    /* JADX INFO: renamed from: a */
    public static void m4911a(View view, int i, int i2, int i3, int i4) {
        f7010a.mo6881I(view, i, i2, i3, i4);
    }

    /* JADX INFO: renamed from: b */
    public static void m4912b(View view, int i) {
        f7010a.mo6882J(view, i);
    }
}
