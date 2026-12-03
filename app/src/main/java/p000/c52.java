package p000;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public class c52 extends ViewGroup.MarginLayoutParams {

    /* JADX INFO: renamed from: a */
    public q52 f1572a;

    /* JADX INFO: renamed from: b */
    public final Rect f1573b;

    /* JADX INFO: renamed from: c */
    public boolean f1574c;

    /* JADX INFO: renamed from: d */
    public boolean f1575d;

    public c52(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1573b = new Rect();
        this.f1574c = true;
        this.f1575d = false;
    }

    public c52(int i, int i2) {
        super(i, i2);
        this.f1573b = new Rect();
        this.f1574c = true;
        this.f1575d = false;
    }

    public c52(ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
        this.f1573b = new Rect();
        this.f1574c = true;
        this.f1575d = false;
    }

    public c52(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.f1573b = new Rect();
        this.f1574c = true;
        this.f1575d = false;
    }

    public c52(c52 c52Var) {
        super((ViewGroup.LayoutParams) c52Var);
        this.f1573b = new Rect();
        this.f1574c = true;
        this.f1575d = false;
    }
}
