package p000;

import android.view.View;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class b61 extends oe3 {

    /* JADX INFO: renamed from: b */
    public final View f1175b;

    /* JADX INFO: renamed from: c */
    public int f1176c;

    /* JADX INFO: renamed from: d */
    public int f1177d;

    /* JADX INFO: renamed from: e */
    public final int[] f1178e = new int[2];

    public b61(View view) {
        this.f1175b = view;
    }

    @Override // p000.oe3
    /* JADX INFO: renamed from: m */
    public final void mo970m(d23 d23Var) {
        this.f1175b.setTranslationY(0.0f);
    }

    @Override // p000.oe3
    /* JADX INFO: renamed from: n */
    public final void mo971n(d23 d23Var) {
        View view = this.f1175b;
        int[] iArr = this.f1178e;
        view.getLocationOnScreen(iArr);
        this.f1176c = iArr[1];
    }

    @Override // p000.oe3
    /* JADX INFO: renamed from: o */
    public final y23 mo972o(y23 y23Var, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            d23 d23Var = (d23) it.next();
            if ((d23Var.f2835a.mo886d() & 8) != 0) {
                this.f1175b.setTranslationY(AbstractC0301e6.m2599c(this.f1177d, d23Var.f2835a.mo885c(), 0));
                break;
            }
        }
        return y23Var;
    }

    @Override // p000.oe3
    /* JADX INFO: renamed from: p */
    public final sy2 mo973p(d23 d23Var, sy2 sy2Var) {
        View view = this.f1175b;
        int[] iArr = this.f1178e;
        view.getLocationOnScreen(iArr);
        int i = this.f1176c - iArr[1];
        this.f1177d = i;
        view.setTranslationY(i);
        return sy2Var;
    }
}
