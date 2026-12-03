package p000;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class j50 extends x42 {

    /* JADX INFO: renamed from: s */
    public static TimeInterpolator f6005s;

    /* JADX INFO: renamed from: g */
    public boolean f6006g;

    /* JADX INFO: renamed from: h */
    public ArrayList f6007h;

    /* JADX INFO: renamed from: i */
    public ArrayList f6008i;

    /* JADX INFO: renamed from: j */
    public ArrayList f6009j;

    /* JADX INFO: renamed from: k */
    public ArrayList f6010k;

    /* JADX INFO: renamed from: l */
    public ArrayList f6011l;

    /* JADX INFO: renamed from: m */
    public ArrayList f6012m;

    /* JADX INFO: renamed from: n */
    public ArrayList f6013n;

    /* JADX INFO: renamed from: o */
    public ArrayList f6014o;

    /* JADX INFO: renamed from: p */
    public ArrayList f6015p;

    /* JADX INFO: renamed from: q */
    public ArrayList f6016q;

    /* JADX INFO: renamed from: r */
    public ArrayList f6017r;

    /* JADX INFO: renamed from: h */
    public static void m4370h(ArrayList arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((q52) arrayList.get(size)).f10702a.animate().cancel();
        }
    }

    @Override // p000.x42
    /* JADX INFO: renamed from: a */
    public final boolean mo4371a(q52 q52Var, q52 q52Var2, C0361ft c0361ft, C0361ft c0361ft2) {
        int i;
        int i2;
        int i3 = c0361ft.f4204a;
        int i4 = c0361ft.f4205b;
        if (q52Var2.m6653o()) {
            int i5 = c0361ft.f4204a;
            i2 = c0361ft.f4205b;
            i = i5;
        } else {
            i = c0361ft2.f4204a;
            i2 = c0361ft2.f4205b;
        }
        if (q52Var == q52Var2) {
            return m4375g(q52Var, i3, i4, i, i2);
        }
        View view = q52Var.f10702a;
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        float alpha = view.getAlpha();
        m4379l(q52Var);
        view.setTranslationX(translationX);
        view.setTranslationY(translationY);
        view.setAlpha(alpha);
        View view2 = q52Var2.f10702a;
        m4379l(q52Var2);
        view2.setTranslationX(-((int) ((i - i3) - translationX)));
        view2.setTranslationY(-((int) ((i2 - i4) - translationY)));
        view2.setAlpha(0.0f);
        ArrayList arrayList = this.f6010k;
        h50 h50Var = new h50();
        h50Var.f4832a = q52Var;
        h50Var.f4833b = q52Var2;
        h50Var.f4834c = i3;
        h50Var.f4835d = i4;
        h50Var.f4836e = i;
        h50Var.f4837f = i2;
        arrayList.add(h50Var);
        return true;
    }

    @Override // p000.x42
    /* JADX INFO: renamed from: d */
    public final void mo4372d(q52 q52Var) {
        ArrayList arrayList = this.f6011l;
        ArrayList arrayList2 = this.f6012m;
        ArrayList arrayList3 = this.f6013n;
        View view = q52Var.f10702a;
        view.animate().cancel();
        ArrayList arrayList4 = this.f6009j;
        int size = arrayList4.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (((i50) arrayList4.get(size)).f5385a == q52Var) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                m8475c(q52Var);
                arrayList4.remove(size);
            }
        }
        m4377j(this.f6010k, q52Var);
        if (this.f6007h.remove(q52Var)) {
            view.setAlpha(1.0f);
            m8475c(q52Var);
        }
        if (this.f6008i.remove(q52Var)) {
            view.setAlpha(1.0f);
            m8475c(q52Var);
        }
        for (int size2 = arrayList3.size() - 1; size2 >= 0; size2--) {
            ArrayList arrayList5 = (ArrayList) arrayList3.get(size2);
            m4377j(arrayList5, q52Var);
            if (arrayList5.isEmpty()) {
                arrayList3.remove(size2);
            }
        }
        for (int size3 = arrayList2.size() - 1; size3 >= 0; size3--) {
            ArrayList arrayList6 = (ArrayList) arrayList2.get(size3);
            for (int size4 = arrayList6.size() - 1; size4 >= 0; size4--) {
                if (((i50) arrayList6.get(size4)).f5385a == q52Var) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    m8475c(q52Var);
                    arrayList6.remove(size4);
                    if (!arrayList6.isEmpty()) {
                        break;
                    }
                    arrayList2.remove(size3);
                    break;
                }
            }
        }
        for (int size5 = arrayList.size() - 1; size5 >= 0; size5--) {
            ArrayList arrayList7 = (ArrayList) arrayList.get(size5);
            if (arrayList7.remove(q52Var)) {
                view.setAlpha(1.0f);
                m8475c(q52Var);
                if (arrayList7.isEmpty()) {
                    arrayList.remove(size5);
                }
            }
        }
        this.f6016q.remove(q52Var);
        this.f6014o.remove(q52Var);
        this.f6017r.remove(q52Var);
        this.f6015p.remove(q52Var);
        m4376i();
    }

    @Override // p000.x42
    /* JADX INFO: renamed from: e */
    public final void mo4373e() {
        ArrayList arrayList = this.f6010k;
        ArrayList arrayList2 = this.f6013n;
        ArrayList arrayList3 = this.f6011l;
        ArrayList arrayList4 = this.f6012m;
        ArrayList arrayList5 = this.f6008i;
        ArrayList arrayList6 = this.f6007h;
        ArrayList arrayList7 = this.f6009j;
        int size = arrayList7.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            i50 i50Var = (i50) arrayList7.get(size);
            View view = i50Var.f5385a.f10702a;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            m8475c(i50Var.f5385a);
            arrayList7.remove(size);
        }
        for (int size2 = arrayList6.size() - 1; size2 >= 0; size2--) {
            m8475c((q52) arrayList6.get(size2));
            arrayList6.remove(size2);
        }
        int size3 = arrayList5.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            q52 q52Var = (q52) arrayList5.get(size3);
            q52Var.f10702a.setAlpha(1.0f);
            m8475c(q52Var);
            arrayList5.remove(size3);
        }
        for (int size4 = arrayList.size() - 1; size4 >= 0; size4--) {
            h50 h50Var = (h50) arrayList.get(size4);
            q52 q52Var2 = h50Var.f4832a;
            if (q52Var2 != null) {
                m4378k(h50Var, q52Var2);
            }
            q52 q52Var3 = h50Var.f4833b;
            if (q52Var3 != null) {
                m4378k(h50Var, q52Var3);
            }
        }
        arrayList.clear();
        if (mo4374f()) {
            for (int size5 = arrayList4.size() - 1; size5 >= 0; size5--) {
                ArrayList arrayList8 = (ArrayList) arrayList4.get(size5);
                for (int size6 = arrayList8.size() - 1; size6 >= 0; size6--) {
                    i50 i50Var2 = (i50) arrayList8.get(size6);
                    View view2 = i50Var2.f5385a.f10702a;
                    view2.setTranslationY(0.0f);
                    view2.setTranslationX(0.0f);
                    m8475c(i50Var2.f5385a);
                    arrayList8.remove(size6);
                    if (arrayList8.isEmpty()) {
                        arrayList4.remove(arrayList8);
                    }
                }
            }
            for (int size7 = arrayList3.size() - 1; size7 >= 0; size7--) {
                ArrayList arrayList9 = (ArrayList) arrayList3.get(size7);
                for (int size8 = arrayList9.size() - 1; size8 >= 0; size8--) {
                    q52 q52Var4 = (q52) arrayList9.get(size8);
                    q52Var4.f10702a.setAlpha(1.0f);
                    m8475c(q52Var4);
                    arrayList9.remove(size8);
                    if (arrayList9.isEmpty()) {
                        arrayList3.remove(arrayList9);
                    }
                }
            }
            for (int size9 = arrayList2.size() - 1; size9 >= 0; size9--) {
                ArrayList arrayList10 = (ArrayList) arrayList2.get(size9);
                for (int size10 = arrayList10.size() - 1; size10 >= 0; size10--) {
                    h50 h50Var2 = (h50) arrayList10.get(size10);
                    q52 q52Var5 = h50Var2.f4832a;
                    if (q52Var5 != null) {
                        m4378k(h50Var2, q52Var5);
                    }
                    q52 q52Var6 = h50Var2.f4833b;
                    if (q52Var6 != null) {
                        m4378k(h50Var2, q52Var6);
                    }
                    if (arrayList10.isEmpty()) {
                        arrayList2.remove(arrayList10);
                    }
                }
            }
            m4370h(this.f6016q);
            m4370h(this.f6015p);
            m4370h(this.f6014o);
            m4370h(this.f6017r);
            ArrayList arrayList11 = this.f14236b;
            if (arrayList11.size() <= 0) {
                arrayList11.clear();
            } else {
                arrayList11.get(0).getClass();
                qm0.m6792b();
            }
        }
    }

    @Override // p000.x42
    /* JADX INFO: renamed from: f */
    public final boolean mo4374f() {
        return (this.f6008i.isEmpty() && this.f6010k.isEmpty() && this.f6009j.isEmpty() && this.f6007h.isEmpty() && this.f6015p.isEmpty() && this.f6016q.isEmpty() && this.f6014o.isEmpty() && this.f6017r.isEmpty() && this.f6012m.isEmpty() && this.f6011l.isEmpty() && this.f6013n.isEmpty()) ? false : true;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m4375g(q52 q52Var, int i, int i2, int i3, int i4) {
        View view = q52Var.f10702a;
        int translationX = i + ((int) view.getTranslationX());
        int translationY = i2 + ((int) q52Var.f10702a.getTranslationY());
        m4379l(q52Var);
        int i5 = i3 - translationX;
        int i6 = i4 - translationY;
        if (i5 == 0 && i6 == 0) {
            m8475c(q52Var);
            return false;
        }
        if (i5 != 0) {
            view.setTranslationX(-i5);
        }
        if (i6 != 0) {
            view.setTranslationY(-i6);
        }
        ArrayList arrayList = this.f6009j;
        i50 i50Var = new i50();
        i50Var.f5385a = q52Var;
        i50Var.f5386b = translationX;
        i50Var.f5387c = translationY;
        i50Var.f5388d = i3;
        i50Var.f5389e = i4;
        arrayList.add(i50Var);
        return true;
    }

    /* JADX INFO: renamed from: i */
    public final void m4376i() {
        if (mo4374f()) {
            return;
        }
        ArrayList arrayList = this.f14236b;
        if (arrayList.size() <= 0) {
            arrayList.clear();
        } else {
            arrayList.get(0).getClass();
            qm0.m6792b();
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m4377j(ArrayList arrayList, q52 q52Var) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            h50 h50Var = (h50) arrayList.get(size);
            if (m4378k(h50Var, q52Var) && h50Var.f4832a == null && h50Var.f4833b == null) {
                arrayList.remove(h50Var);
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public final boolean m4378k(h50 h50Var, q52 q52Var) {
        if (h50Var.f4833b == q52Var) {
            h50Var.f4833b = null;
        } else {
            if (h50Var.f4832a != q52Var) {
                return false;
            }
            h50Var.f4832a = null;
        }
        View view = q52Var.f10702a;
        View view2 = q52Var.f10702a;
        view.setAlpha(1.0f);
        view2.setTranslationX(0.0f);
        view2.setTranslationY(0.0f);
        m8475c(q52Var);
        return true;
    }

    /* JADX INFO: renamed from: l */
    public final void m4379l(q52 q52Var) {
        if (f6005s == null) {
            f6005s = new ValueAnimator().getInterpolator();
        }
        q52Var.f10702a.animate().setInterpolator(f6005s);
        mo4372d(q52Var);
    }
}
