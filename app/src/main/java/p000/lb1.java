package p000;

import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class lb1 implements rr1 {

    /* JADX INFO: renamed from: a */
    public final rr1 f7167a;

    /* JADX INFO: renamed from: b */
    public String f7168b;

    public lb1(rr1 rr1Var) {
        this.f7167a = rr1Var;
    }

    /* JADX INFO: renamed from: a */
    public abstract int mo2640a(lb1 lb1Var);

    @Override // p000.rr1
    /* JADX INFO: renamed from: b */
    public final rr1 mo1766b(C1067yo c1067yo, rr1 rr1Var) {
        if (c1067yo.equals(C1067yo.f15062d)) {
            return mo1770g(rr1Var);
        }
        return rr1Var.isEmpty() ? this : jf0.f6169e.mo1766b(c1067yo, rr1Var).mo1770g(this.f7167a);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        rr1 rr1Var = (rr1) obj;
        if (rr1Var.isEmpty()) {
            return 1;
        }
        if (rr1Var instanceof C0247cp) {
            return -1;
        }
        mb1.m5310r("Node is not leaf node!", rr1Var.mo1773j());
        if ((this instanceof eg1) && (rr1Var instanceof ec0)) {
            return Double.valueOf(((eg1) this).f3490c).compareTo(((ec0) rr1Var).f3408c);
        }
        if ((this instanceof ec0) && (rr1Var instanceof eg1)) {
            return Double.valueOf(((eg1) rr1Var).f3490c).compareTo(((ec0) this).f3408c) * (-1);
        }
        lb1 lb1Var = (lb1) rr1Var;
        int iMo2641d = mo2641d();
        int iMo2641d2 = lb1Var.mo2641d();
        return li2.m5061b(iMo2641d, iMo2641d2) ? mo2640a(lb1Var) : li2.m5060a(iMo2641d, iMo2641d2);
    }

    /* JADX INFO: renamed from: d */
    public abstract int mo2641d();

    @Override // p000.rr1
    /* JADX INFO: renamed from: e */
    public final rr1 mo1768e(C1067yo c1067yo) {
        return c1067yo.equals(C1067yo.f15062d) ? this.f7167a : jf0.f6169e;
    }

    @Override // p000.rr1
    /* JADX INFO: renamed from: f */
    public final rr1 mo1769f() {
        return this.f7167a;
    }

    @Override // p000.rr1
    /* JADX INFO: renamed from: h */
    public final rr1 mo1771h(iw1 iw1Var) {
        if (iw1Var.isEmpty()) {
            return this;
        }
        return iw1Var.m4226v().equals(C1067yo.f15062d) ? this.f7167a : jf0.f6169e;
    }

    @Override // p000.rr1
    public final boolean isEmpty() {
        return false;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return Collections.EMPTY_LIST.iterator();
    }

    @Override // p000.rr1
    /* JADX INFO: renamed from: j */
    public final boolean mo1773j() {
        return true;
    }

    @Override // p000.rr1
    /* JADX INFO: renamed from: k */
    public final int mo1774k() {
        return 0;
    }

    @Override // p000.rr1
    /* JADX INFO: renamed from: l */
    public final boolean mo1775l(C1067yo c1067yo) {
        return false;
    }

    @Override // p000.rr1
    /* JADX INFO: renamed from: m */
    public final C1067yo mo1776m(C1067yo c1067yo) {
        return null;
    }

    @Override // p000.rr1
    /* JADX INFO: renamed from: n */
    public final Object mo1777n(boolean z) {
        if (z) {
            rr1 rr1Var = this.f7167a;
            if (!rr1Var.isEmpty()) {
                HashMap map = new HashMap();
                map.put(".value", getValue());
                map.put(".priority", rr1Var.getValue());
                return map;
            }
        }
        return getValue();
    }

    @Override // p000.rr1
    /* JADX INFO: renamed from: o */
    public final rr1 mo1778o(iw1 iw1Var, rr1 rr1Var) {
        C1067yo c1067yoM4226v = iw1Var.m4226v();
        if (c1067yoM4226v == null) {
            return rr1Var;
        }
        boolean zIsEmpty = rr1Var.isEmpty();
        C1067yo c1067yo = C1067yo.f15062d;
        if (zIsEmpty && !c1067yoM4226v.equals(c1067yo)) {
            return this;
        }
        boolean zEquals = iw1Var.m4226v().equals(c1067yo);
        boolean z = true;
        if (zEquals && iw1Var.size() != 1) {
            z = false;
        }
        mb1.m5311s(z);
        return mo1766b(c1067yoM4226v, jf0.f6169e.mo1778o(iw1Var.m4228y(), rr1Var));
    }

    @Override // p000.rr1
    /* JADX INFO: renamed from: p */
    public final Iterator mo1779p() {
        return Collections.EMPTY_LIST.iterator();
    }

    /* JADX INFO: renamed from: q */
    public final String m5011q(int i) {
        int iM5079t = li2.m5079t(i);
        if (iM5079t != 0 && iM5079t != 1) {
            pt1.m6581o("Unknown hash version: ".concat(hl0.m3748m(i)));
            return null;
        }
        rr1 rr1Var = this.f7167a;
        if (rr1Var.isEmpty()) {
            return "";
        }
        return "priority:" + rr1Var.mo1772i(i) + ":";
    }

    @Override // p000.rr1
    /* JADX INFO: renamed from: r */
    public final String mo1781r() {
        if (this.f7168b == null) {
            this.f7168b = mb1.m5317y(mo1772i(1));
        }
        return this.f7168b;
    }

    public final String toString() {
        String string = mo1777n(true).toString();
        return string.length() <= 100 ? string : string.substring(0, 100).concat("...");
    }
}
