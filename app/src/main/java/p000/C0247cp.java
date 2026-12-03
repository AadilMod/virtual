package p000;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: cp */
/* JADX INFO: loaded from: classes.dex */
public class C0247cp implements rr1 {

    /* JADX INFO: renamed from: d */
    public static final kj2 f2517d = new kj2(3);

    /* JADX INFO: renamed from: a */
    public final b41 f2518a;

    /* JADX INFO: renamed from: b */
    public final rr1 f2519b;

    /* JADX INFO: renamed from: c */
    public String f2520c;

    public C0247cp(b41 b41Var, rr1 rr1Var) {
        this.f2520c = null;
        if (b41Var.isEmpty() && !rr1Var.isEmpty()) {
            pt1.m6581o("Can't create empty ChildrenNode with priority!");
            throw null;
        }
        this.f2519b = rr1Var;
        this.f2518a = b41Var;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a */
    public int compareTo(rr1 rr1Var) {
        if (isEmpty()) {
            return rr1Var.isEmpty() ? 0 : -1;
        }
        if (rr1Var.mo1773j() || rr1Var.isEmpty()) {
            return 1;
        }
        return rr1Var == rr1.f11646i ? -1 : 0;
    }

    @Override // p000.rr1
    /* JADX INFO: renamed from: b */
    public rr1 mo1766b(C1067yo c1067yo, rr1 rr1Var) {
        if (c1067yo.equals(C1067yo.f15062d)) {
            return mo1770g(rr1Var);
        }
        b41 b41VarMo915w = this.f2518a;
        if (b41VarMo915w.mo907a(c1067yo)) {
            b41VarMo915w = b41VarMo915w.mo917y(c1067yo);
        }
        if (!rr1Var.isEmpty()) {
            b41VarMo915w = b41VarMo915w.mo915w(c1067yo, rr1Var);
        }
        return b41VarMo915w.isEmpty() ? jf0.f6169e : new C0247cp(b41VarMo915w, this.f2519b);
    }

    /* JADX INFO: renamed from: d */
    public final void m1767d(AbstractC0041ap abstractC0041ap, boolean z) {
        b41 b41Var = this.f2518a;
        if (!z || mo1769f().isEmpty()) {
            b41Var.mo914v(abstractC0041ap);
        } else {
            b41Var.mo914v(new C1104zo(this, abstractC0041ap));
        }
    }

    @Override // p000.rr1
    /* JADX INFO: renamed from: e */
    public rr1 mo1768e(C1067yo c1067yo) {
        if (c1067yo.equals(C1067yo.f15062d)) {
            rr1 rr1Var = this.f2519b;
            if (!rr1Var.isEmpty()) {
                return rr1Var;
            }
        }
        b41 b41Var = this.f2518a;
        return b41Var.mo907a(c1067yo) ? (rr1) b41Var.mo908d(c1067yo) : jf0.f6169e;
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (obj == this) {
                return true;
            }
            if (obj instanceof C0247cp) {
                C0247cp c0247cp = (C0247cp) obj;
                b41 b41Var = c0247cp.f2518a;
                if (mo1769f().equals(c0247cp.mo1769f())) {
                    b41 b41Var2 = this.f2518a;
                    if (b41Var2.size() == b41Var.size()) {
                        Iterator it = b41Var2.iterator();
                        Iterator it2 = b41Var.iterator();
                        while (it.hasNext() && it2.hasNext()) {
                            Map.Entry entry = (Map.Entry) it.next();
                            Map.Entry entry2 = (Map.Entry) it2.next();
                            if (!((C1067yo) entry.getKey()).equals(entry2.getKey()) || !((rr1) entry.getValue()).equals(entry2.getValue())) {
                            }
                        }
                        if (!it.hasNext() && !it2.hasNext()) {
                            return true;
                        }
                        C0933v1.m7860g("Something went wrong internally.");
                        return false;
                    }
                }
            }
        }
        return false;
    }

    @Override // p000.rr1
    /* JADX INFO: renamed from: f */
    public rr1 mo1769f() {
        return this.f2519b;
    }

    @Override // p000.rr1
    /* JADX INFO: renamed from: g */
    public rr1 mo1770g(rr1 rr1Var) {
        b41 b41Var = this.f2518a;
        return b41Var.isEmpty() ? jf0.f6169e : new C0247cp(b41Var, rr1Var);
    }

    @Override // p000.rr1
    public Object getValue() {
        return mo1777n(false);
    }

    @Override // p000.rr1
    /* JADX INFO: renamed from: h */
    public rr1 mo1771h(iw1 iw1Var) {
        C1067yo c1067yoM4226v = iw1Var.m4226v();
        return c1067yoM4226v == null ? this : mo1768e(c1067yoM4226v).mo1771h(iw1Var.m4228y());
    }

    public int hashCode() {
        Iterator it = iterator();
        int iM5063d = 0;
        while (it.hasNext()) {
            zp1 zp1Var = (zp1) it.next();
            iM5063d = li2.m5063d(iM5063d * 31, 17, zp1Var.f15691a.f15063a) + zp1Var.f15692b.hashCode();
        }
        return iM5063d;
    }

    @Override // p000.rr1
    /* JADX INFO: renamed from: i */
    public String mo1772i(int i) {
        boolean z;
        if (i != 1) {
            pt1.m6581o("Hashes on children nodes only supported for V1");
            return null;
        }
        StringBuilder sb = new StringBuilder();
        rr1 rr1Var = this.f2519b;
        if (!rr1Var.isEmpty()) {
            sb.append("priority:");
            sb.append(rr1Var.mo1772i(1));
            sb.append(":");
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = iterator();
        int i2 = 0;
        loop0: while (true) {
            z = false;
            while (true) {
                if (!it.hasNext()) {
                    break loop0;
                }
                zp1 zp1Var = (zp1) it.next();
                arrayList.add(zp1Var);
                if (z || !zp1Var.f15692b.mo1769f().isEmpty()) {
                    z = true;
                }
            }
        }
        if (z) {
            Collections.sort(arrayList, qz1.f11298a);
        }
        int size = arrayList.size();
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            zp1 zp1Var2 = (zp1) obj;
            String strMo1781r = zp1Var2.f15692b.mo1781r();
            if (!strMo1781r.equals("")) {
                sb.append(":");
                sb.append(zp1Var2.f15691a.f15063a);
                sb.append(":");
                sb.append(strMo1781r);
            }
        }
        return sb.toString();
    }

    @Override // p000.rr1
    public boolean isEmpty() {
        return this.f2518a.isEmpty();
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return new C0078bp(this.f2518a.iterator(), 0);
    }

    @Override // p000.rr1
    /* JADX INFO: renamed from: j */
    public boolean mo1773j() {
        return false;
    }

    @Override // p000.rr1
    /* JADX INFO: renamed from: k */
    public int mo1774k() {
        return this.f2518a.size();
    }

    @Override // p000.rr1
    /* JADX INFO: renamed from: l */
    public boolean mo1775l(C1067yo c1067yo) {
        return !mo1768e(c1067yo).isEmpty();
    }

    @Override // p000.rr1
    /* JADX INFO: renamed from: m */
    public C1067yo mo1776m(C1067yo c1067yo) {
        return (C1067yo) this.f2518a.mo913u(c1067yo);
    }

    @Override // p000.rr1
    /* JADX INFO: renamed from: n */
    public Object mo1777n(boolean z) {
        Integer numM5285B;
        if (isEmpty()) {
            return null;
        }
        HashMap map = new HashMap();
        boolean z2 = true;
        int i = 0;
        int iIntValue = 0;
        for (Map.Entry entry : this.f2518a) {
            String str = ((C1067yo) entry.getKey()).f15063a;
            map.put(str, ((rr1) entry.getValue()).mo1777n(z));
            i++;
            if (z2) {
                if ((str.length() > 1 && str.charAt(0) == '0') || (numM5285B = mb1.m5285B(str)) == null || numM5285B.intValue() < 0) {
                    z2 = false;
                } else if (numM5285B.intValue() > iIntValue) {
                    iIntValue = numM5285B.intValue();
                }
            }
        }
        if (z || !z2 || iIntValue >= i * 2) {
            if (z) {
                rr1 rr1Var = this.f2519b;
                if (!rr1Var.isEmpty()) {
                    map.put(".priority", rr1Var.getValue());
                }
            }
            return map;
        }
        ArrayList arrayList = new ArrayList(iIntValue + 1);
        for (int i2 = 0; i2 <= iIntValue; i2++) {
            arrayList.add(map.get("" + i2));
        }
        return arrayList;
    }

    @Override // p000.rr1
    /* JADX INFO: renamed from: o */
    public rr1 mo1778o(iw1 iw1Var, rr1 rr1Var) {
        C1067yo c1067yoM4226v = iw1Var.m4226v();
        if (c1067yoM4226v == null) {
            return rr1Var;
        }
        if (!c1067yoM4226v.equals(C1067yo.f15062d)) {
            return mo1766b(c1067yoM4226v, mo1768e(c1067yoM4226v).mo1778o(iw1Var.m4228y(), rr1Var));
        }
        mb1.m5311s(cy0.m2060A(rr1Var));
        return mo1770g(rr1Var);
    }

    @Override // p000.rr1
    /* JADX INFO: renamed from: p */
    public Iterator mo1779p() {
        return new C0078bp(this.f2518a.mo909p(), 0);
    }

    /* JADX INFO: renamed from: q */
    public final void m1780q(int i, StringBuilder sb) {
        int i2;
        b41 b41Var = this.f2518a;
        boolean zIsEmpty = b41Var.isEmpty();
        rr1 rr1Var = this.f2519b;
        if (zIsEmpty && rr1Var.isEmpty()) {
            sb.append("{ }");
            return;
        }
        sb.append("{\n");
        Iterator it = b41Var.iterator();
        while (true) {
            i2 = 0;
            if (!it.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            int i3 = i + 2;
            while (i2 < i3) {
                sb.append(" ");
                i2++;
            }
            sb.append(((C1067yo) entry.getKey()).f15063a);
            sb.append("=");
            if (entry.getValue() instanceof C0247cp) {
                ((C0247cp) entry.getValue()).m1780q(i3, sb);
            } else {
                sb.append(((rr1) entry.getValue()).toString());
            }
            sb.append("\n");
        }
        if (!rr1Var.isEmpty()) {
            int i4 = i + 2;
            for (int i5 = 0; i5 < i4; i5++) {
                sb.append(" ");
            }
            sb.append(".priority=");
            sb.append(rr1Var.toString());
            sb.append("\n");
        }
        while (i2 < i) {
            sb.append(" ");
            i2++;
        }
        sb.append("}");
    }

    @Override // p000.rr1
    /* JADX INFO: renamed from: r */
    public String mo1781r() {
        if (this.f2520c == null) {
            String strMo1772i = mo1772i(1);
            this.f2520c = strMo1772i.isEmpty() ? "" : mb1.m5317y(strMo1772i);
        }
        return this.f2520c;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        m1780q(0, sb);
        return sb.toString();
    }

    public C0247cp() {
        this.f2520c = null;
        this.f2518a = new C1090za(f2517d);
        this.f2519b = jf0.f6169e;
    }
}
