package p000;

import android.view.View;
import android.widget.ScrollView;

/* JADX INFO: loaded from: classes.dex */
public final class nz2 {

    /* JADX INFO: renamed from: a */
    public View f8780a;

    /* JADX INFO: renamed from: b */
    public boolean f8781b;

    /* JADX INFO: renamed from: c */
    public int f8782c;

    /* JADX INFO: renamed from: a */
    public final int m5750a() {
        View view = this.f8780a;
        if (view.getVisibility() == 8) {
            return 0;
        }
        if (!(view instanceof ScrollView)) {
            return view.getMeasuredHeight();
        }
        ScrollView scrollView = (ScrollView) view;
        return scrollView.getChildAt(0).getMeasuredHeight() + scrollView.getPaddingTop() + scrollView.getPaddingBottom();
    }
}
