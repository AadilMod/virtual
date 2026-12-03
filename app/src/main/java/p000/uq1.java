package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes.dex */
public final class uq1 {

    /* JADX INFO: renamed from: a */
    public final rj2 f12934a = new rj2(vq1.f13519A);

    /* JADX INFO: renamed from: b */
    public final rj2 f12935b;

    /* JADX INFO: renamed from: c */
    public final k42 f12936c;

    /* JADX INFO: renamed from: d */
    public final C0416ha f12937d;

    /* JADX INFO: renamed from: e */
    public final C0416ha f12938e;

    /* JADX INFO: renamed from: f */
    public hu1 f12939f;

    /* JADX INFO: renamed from: g */
    public int f12940g;

    /* JADX INFO: renamed from: h */
    public tq1 f12941h;

    /* JADX INFO: renamed from: i */
    public final LinkedHashSet f12942i;

    /* JADX INFO: renamed from: j */
    public final LinkedHashSet f12943j;

    /* JADX INFO: renamed from: k */
    public final LinkedHashSet f12944k;

    /* JADX INFO: renamed from: l */
    public boolean f12945l;

    /* JADX INFO: renamed from: m */
    public boolean f12946m;

    /* JADX INFO: renamed from: n */
    public boolean f12947n;

    public uq1() {
        rj2 rj2Var = new rj2(new sq1());
        this.f12935b = rj2Var;
        this.f12936c = new k42(rj2Var);
        this.f12937d = new C0416ha();
        this.f12938e = new C0416ha();
        this.f12942i = new LinkedHashSet();
        this.f12943j = new LinkedHashSet();
        this.f12944k = new LinkedHashSet();
    }

    /* JADX INFO: renamed from: a */
    public final void m7790a(if2 if2Var, tq1 tq1Var, int i) {
        LinkedHashSet linkedHashSet;
        boolean z;
        if2Var.getClass();
        if (tq1Var.f12501a != null) {
            StringBuilder sb = new StringBuilder("Input '");
            sb.append(tq1Var);
            if2 if2Var2 = tq1Var.f12501a;
            sb.append("' is already added to dispatcher ");
            sb.append(if2Var2);
            sb.append('.');
            throw new IllegalArgumentException(sb.toString().toString());
        }
        if (i != 0) {
            linkedHashSet = i != 1 ? this.f12942i : this.f12943j;
        } else {
            linkedHashSet = this.f12944k;
        }
        linkedHashSet.add(tq1Var);
        tq1Var.f12501a = if2Var;
        ((sq1) this.f12936c.f6569a.m7037D()).getClass();
        if (i != 0) {
            z = i != 1 ? this.f12947n : this.f12945l;
        } else {
            z = this.f12946m;
        }
        tq1Var.mo3157b(z);
    }

    /* JADX INFO: renamed from: b */
    public final void m7791b() {
        boolean z;
        boolean z2;
        sq1 sq1Var;
        C0416ha c0416ha = this.f12937d;
        if (c0416ha != null && c0416ha.isEmpty()) {
            z = false;
            break;
        }
        Iterator it = c0416ha.iterator();
        while (true) {
            if (!it.hasNext()) {
                z = false;
                break;
            } else if (((hu1) it.next()).f5228b) {
                z = true;
                break;
            }
        }
        C0416ha c0416ha2 = this.f12938e;
        if (c0416ha2 != null && c0416ha2.isEmpty()) {
            z2 = false;
            break;
        }
        Iterator it2 = c0416ha2.iterator();
        while (true) {
            if (!it2.hasNext()) {
                z2 = false;
                break;
            } else if (((hu1) it2.next()).f5228b) {
                z2 = true;
                break;
            }
        }
        boolean z3 = z || z2;
        boolean z4 = this.f12946m != z;
        boolean z5 = this.f12945l != z2;
        boolean z6 = this.f12947n != z3;
        LinkedHashSet linkedHashSet = this.f12944k;
        if (z4) {
            Iterator it3 = linkedHashSet.iterator();
            while (it3.hasNext()) {
                ((tq1) it3.next()).mo3157b(z);
            }
        }
        LinkedHashSet linkedHashSet2 = this.f12943j;
        if (z5) {
            Iterator it4 = linkedHashSet2.iterator();
            while (it4.hasNext()) {
                ((tq1) it4.next()).mo3157b(z2);
            }
        }
        LinkedHashSet linkedHashSet3 = this.f12942i;
        if (z6) {
            Iterator it5 = linkedHashSet3.iterator();
            while (it5.hasNext()) {
                ((tq1) it5.next()).mo3157b(z3);
            }
        }
        this.f12946m = z;
        this.f12945l = z2;
        this.f12947n = z3;
        hu1 hu1VarM7792c = this.f12939f;
        if (hu1VarM7792c == null) {
            hu1VarM7792c = m7792c(0);
        }
        hu1 hu1VarM7792c2 = this.f12939f;
        if (hu1VarM7792c2 == null) {
            hu1VarM7792c2 = m7792c(0);
        }
        if (mb1.m5298b(hu1VarM7792c2, hu1VarM7792c)) {
            if (hu1VarM7792c2 == null) {
                sq1Var = new sq1();
            } else {
                ArrayList arrayList = new ArrayList();
                Iterator<E> it6 = c0416ha.iterator();
                while (it6.hasNext()) {
                    ((hu1) it6.next()).getClass();
                }
                Iterator<E> it7 = c0416ha2.iterator();
                while (it7.hasNext()) {
                    ((hu1) it7.next()).getClass();
                }
                iu1 iu1Var = hu1VarM7792c2.f5227a;
                ld1 ld1Var = new ld1(10);
                AbstractC0886ts.m7591J(arrayList, ld1Var);
                ld1Var.add(iu1Var);
                AbstractC0886ts.m7591J(hf0.f4949a, ld1Var);
                sq1Var = new sq1(arrayList.size(), AbstractC0694on.m6236b(ld1Var));
            }
            rj2 rj2Var = this.f12935b;
            if (mb1.m5298b((sq1) rj2Var.m7037D(), sq1Var)) {
                return;
            }
            rj2Var.m7039F(null, sq1Var);
            Iterator it8 = linkedHashSet.iterator();
            while (it8.hasNext()) {
                ((tq1) it8.next()).getClass();
            }
            Iterator it9 = linkedHashSet2.iterator();
            while (it9.hasNext()) {
                ((tq1) it9.next()).getClass();
            }
            Iterator it10 = linkedHashSet3.iterator();
            while (it10.hasNext()) {
                ((tq1) it10.next()).getClass();
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final hu1 m7792c(int i) {
        Object next;
        Object next2;
        C0416ha c0416ha = this.f12938e;
        C0416ha c0416ha2 = this.f12937d;
        Object obj = null;
        if (i == -1) {
            Iterator it = c0416ha2.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!((hu1) next).f5228b);
            hu1 hu1Var = (hu1) next;
            if (hu1Var != null) {
                return hu1Var;
            }
            for (Object obj2 : c0416ha) {
                if (((hu1) obj2).f5228b) {
                    obj = obj2;
                    break;
                }
            }
            return (hu1) obj;
        }
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException(("Unsupported direction: '" + i + "'.").toString());
            }
            Iterator it2 = c0416ha2.iterator();
            while (it2.hasNext()) {
                ((hu1) it2.next()).getClass();
            }
            Iterator it3 = c0416ha.iterator();
            while (it3.hasNext()) {
                ((hu1) it3.next()).getClass();
            }
            return null;
        }
        Iterator it4 = c0416ha2.iterator();
        do {
            if (!it4.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it4.next();
        } while (!((hu1) next2).f5228b);
        hu1 hu1Var2 = (hu1) next2;
        if (hu1Var2 != null) {
            return hu1Var2;
        }
        for (Object obj3 : c0416ha) {
            if (((hu1) obj3).f5228b) {
                obj = obj3;
                break;
            }
        }
        return (hu1) obj;
    }
}
