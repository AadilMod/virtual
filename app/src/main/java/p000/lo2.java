package p000;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class lo2 {

    /* JADX INFO: renamed from: a */
    public final jo2 f7374a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f7375b = new ArrayList();

    /* JADX INFO: renamed from: c */
    public a61 f7376c;

    /* JADX INFO: renamed from: d */
    public a61 f7377d;

    /* JADX INFO: renamed from: e */
    public int f7378e;

    public lo2(ViewGroup viewGroup) {
        View childAt;
        a61 a61Var = a61.f75e;
        this.f7376c = a61Var;
        this.f7377d = a61Var;
        Drawable background = viewGroup.getBackground();
        this.f7378e = background instanceof ColorDrawable ? ((ColorDrawable) background).getColor() : 0;
        jo2 jo2Var = new jo2(this, viewGroup.getContext(), viewGroup);
        this.f7374a = jo2Var;
        jo2Var.setVisibility(8);
        jo2Var.setWillNotDraw(true);
        ij1 ij1Var = new ij1(this, 12);
        WeakHashMap weakHashMap = fz2.f4305a;
        xy2.m8701c(jo2Var, ij1Var);
        fz2.m3215o(jo2Var, new ko2(this));
        int childCount = viewGroup.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                childAt = null;
                break;
            }
            childAt = viewGroup.getChildAt(childCount);
            if (childAt.isAttachedToWindow() != viewGroup.isAttachedToWindow()) {
                break;
            } else {
                childCount--;
            }
        }
        if (childAt == null) {
            viewGroup.addView(jo2Var, 0);
        } else {
            childAt.addOnAttachStateChangeListener(new qs0(viewGroup, jo2Var));
        }
    }
}
