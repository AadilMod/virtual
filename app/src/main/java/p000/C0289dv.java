package p000;

import java.util.ArrayList;
import java.util.Stack;

/* JADX INFO: renamed from: dv */
/* JADX INFO: loaded from: classes.dex */
public final class C0289dv {

    /* JADX INFO: renamed from: d */
    public int f3189d;

    /* JADX INFO: renamed from: h */
    public final C0326ev f3193h;

    /* JADX INFO: renamed from: a */
    public StringBuilder f3186a = null;

    /* JADX INFO: renamed from: b */
    public final Stack f3187b = new Stack();

    /* JADX INFO: renamed from: c */
    public int f3188c = -1;

    /* JADX INFO: renamed from: e */
    public boolean f3190e = true;

    /* JADX INFO: renamed from: f */
    public final ArrayList f3191f = new ArrayList();

    /* JADX INFO: renamed from: g */
    public final ArrayList f3192g = new ArrayList();

    public C0289dv(C0326ev c0326ev) {
        this.f3193h = c0326ev;
    }

    /* JADX INFO: renamed from: a */
    public final iw1 m2396a(int i) {
        C1067yo[] c1067yoArr = new C1067yo[i];
        for (int i2 = 0; i2 < i; i2++) {
            c1067yoArr[i2] = (C1067yo) this.f3187b.get(i2);
        }
        return new iw1(c1067yoArr);
    }

    /* JADX INFO: renamed from: b */
    public final void m2397b() {
        int i = 0;
        mb1.m5310r("Can't end range without starting a range!", this.f3186a != null);
        while (true) {
            int i2 = this.f3189d;
            StringBuilder sb = this.f3186a;
            if (i >= i2) {
                sb.append(")");
                iw1 iw1VarM2396a = m2396a(this.f3188c);
                this.f3192g.add(mb1.m5317y(this.f3186a.toString()));
                this.f3191f.add(iw1VarM2396a);
                this.f3186a = null;
                return;
            }
            sb.append(")");
            i++;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m2398c() {
        if (this.f3186a != null) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        this.f3186a = sb;
        sb.append("(");
        gw1 gw1Var = new gw1(m2396a(this.f3189d));
        while (gw1Var.hasNext()) {
            this.f3186a.append(mb1.m5318z(((C1067yo) gw1Var.next()).f15063a));
            this.f3186a.append(":(");
        }
        this.f3190e = false;
    }
}
