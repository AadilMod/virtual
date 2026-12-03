package p000;

import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class j02 {

    /* JADX INFO: renamed from: a */
    public final ArrayList f5924a = new ArrayList();

    /* JADX INFO: renamed from: b */
    public final lo2 f5925b;

    /* JADX INFO: renamed from: c */
    public a61 f5926c;

    /* JADX INFO: renamed from: d */
    public a61 f5927d;

    /* JADX INFO: renamed from: e */
    public int f5928e;

    /* JADX INFO: renamed from: f */
    public boolean f5929f;

    public j02(lo2 lo2Var, ArrayList arrayList) {
        a61 a61Var = a61.f75e;
        this.f5926c = a61Var;
        this.f5927d = a61Var;
        m4327a(arrayList, false);
        m4327a(arrayList, true);
        ArrayList arrayList2 = lo2Var.f7375b;
        if (!arrayList2.contains(this)) {
            arrayList2.add(this);
            a61 a61Var2 = lo2Var.f7376c;
            a61 a61Var3 = lo2Var.f7377d;
            this.f5926c = a61Var2;
            this.f5927d = a61Var3;
            m4329c();
            m4328b(lo2Var.f7378e);
        }
        this.f5925b = lo2Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m4327a(List list, boolean z) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            C0923us c0923us = (C0923us) list.get(i);
            c0923us.getClass();
            if (true == z) {
                j02 j02Var = c0923us.f12976e;
                if (j02Var != null) {
                    throw new IllegalStateException(c0923us + " (" + (i + 1) + "/" + size + ") is already controlled by " + j02Var + " but is still added to " + this);
                }
                c0923us.f12976e = this;
                this.f5924a.add(c0923us);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m4328b(int i) {
        ArrayList arrayList = this.f5924a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            C0923us c0923us = (C0923us) arrayList.get(size);
            if (!c0923us.f12978g) {
                ColorDrawable colorDrawable = c0923us.f12977f;
                if (c0923us.f12979h != i) {
                    c0923us.f12979h = i;
                    colorDrawable.setColor(i);
                    i02 i02Var = c0923us.f12973b;
                    i02Var.f5317e = colorDrawable;
                    ev1 ev1Var = i02Var.f5321i;
                    if (ev1Var != null) {
                        ((View) ev1Var.f3683c).setBackground(colorDrawable);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m4329c() {
        int i;
        a61 a61VarM96c;
        ArrayList arrayList = this.f5924a;
        a61 a61Var = a61.f75e;
        a61 a61VarM94a = a61Var;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            C0923us c0923us = (C0923us) arrayList.get(size);
            a61 a61Var2 = this.f5926c;
            a61 a61Var3 = this.f5927d;
            c0923us.f12974c = a61Var2;
            i02 i02Var = c0923us.f12973b;
            c0923us.f12975d = a61Var3;
            if (!i02Var.f5315c.equals(a61VarM94a)) {
                i02Var.f5315c = a61VarM94a;
                ev1 ev1Var = i02Var.f5321i;
                if (ev1Var != null) {
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ev1Var.f3682b;
                    layoutParams.leftMargin = a61VarM94a.f76a;
                    layoutParams.topMargin = a61VarM94a.f77b;
                    layoutParams.rightMargin = a61VarM94a.f78c;
                    layoutParams.bottomMargin = a61VarM94a.f79d;
                    ((View) ev1Var.f3683c).setLayoutParams(layoutParams);
                }
            }
            int i2 = c0923us.f12972a;
            if (i2 == 1) {
                i = c0923us.f12974c.f76a;
                int i3 = c0923us.f12975d.f76a;
                if (i02Var.f5313a != i3) {
                    i02Var.f5313a = i3;
                    ev1 ev1Var2 = i02Var.f5321i;
                    if (ev1Var2 != null) {
                        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ev1Var2.f3682b;
                        layoutParams2.width = i3;
                        ((View) ev1Var2.f3683c).setLayoutParams(layoutParams2);
                    }
                }
                a61VarM96c = a61.m96c(i, 0, 0, 0);
            } else if (i2 == 2) {
                i = c0923us.f12974c.f77b;
                int i4 = c0923us.f12975d.f77b;
                if (i02Var.f5314b != i4) {
                    i02Var.f5314b = i4;
                    ev1 ev1Var3 = i02Var.f5321i;
                    if (ev1Var3 != null) {
                        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) ev1Var3.f3682b;
                        layoutParams3.height = i4;
                        ((View) ev1Var3.f3683c).setLayoutParams(layoutParams3);
                    }
                }
                a61VarM96c = a61.m96c(0, i, 0, 0);
            } else if (i2 == 4) {
                i = c0923us.f12974c.f78c;
                int i5 = c0923us.f12975d.f78c;
                if (i02Var.f5313a != i5) {
                    i02Var.f5313a = i5;
                    ev1 ev1Var4 = i02Var.f5321i;
                    if (ev1Var4 != null) {
                        FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) ev1Var4.f3682b;
                        layoutParams4.width = i5;
                        ((View) ev1Var4.f3683c).setLayoutParams(layoutParams4);
                    }
                }
                a61VarM96c = a61.m96c(0, 0, i, 0);
            } else if (i2 != 8) {
                a61VarM96c = a61Var;
                i = 0;
            } else {
                i = c0923us.f12974c.f79d;
                int i6 = c0923us.f12975d.f79d;
                if (i02Var.f5314b != i6) {
                    i02Var.f5314b = i6;
                    ev1 ev1Var5 = i02Var.f5321i;
                    if (ev1Var5 != null) {
                        FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) ev1Var5.f3682b;
                        layoutParams5.height = i6;
                        ((View) ev1Var5.f3683c).setLayoutParams(layoutParams5);
                    }
                }
                a61VarM96c = a61.m96c(0, 0, 0, i);
            }
            boolean z = i > 0;
            if (i02Var.f5316d != z) {
                i02Var.f5316d = z;
                ev1 ev1Var6 = i02Var.f5321i;
                if (ev1Var6 != null) {
                    ((View) ev1Var6.f3683c).setVisibility(z ? 0 : 8);
                }
            }
            float f = 0.0f;
            c0923us.m7801a(i > 0 ? 1.0f : 0.0f);
            if (i > 0) {
                f = 1.0f;
            }
            c0923us.m7802b(f);
            a61VarM94a = a61.m94a(a61VarM94a, a61VarM96c);
        }
    }
}
