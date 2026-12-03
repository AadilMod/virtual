package p000;

import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public abstract class kz2 {
    /* JADX INFO: renamed from: a */
    public static int m4909a(ViewGroup viewGroup, int i) {
        return viewGroup.getChildDrawingOrder(i);
    }

    /* JADX INFO: renamed from: b */
    public static void m4910b(ViewGroup viewGroup, boolean z) {
        viewGroup.suppressLayout(z);
    }
}
