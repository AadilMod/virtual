package p000;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class i51 implements Iterable {

    /* JADX INFO: renamed from: d */
    public static final d41 f5390d = new d41(Collections.EMPTY_LIST, null);

    /* JADX INFO: renamed from: a */
    public final rr1 f5391a;

    /* JADX INFO: renamed from: b */
    public d41 f5392b;

    /* JADX INFO: renamed from: c */
    public final e51 f5393c;

    public i51(rr1 rr1Var, e51 e51Var) {
        this.f5393c = e51Var;
        this.f5391a = rr1Var;
        this.f5392b = null;
    }

    /* JADX INFO: renamed from: d */
    public static i51 m3971d(rr1 rr1Var) {
        return new i51(rr1Var, qz1.f11298a);
    }

    /* JADX INFO: renamed from: a */
    public final void m3972a() {
        if (this.f5392b == null) {
            qa1 qa1Var = qa1.f10821a;
            e51 e51Var = this.f5393c;
            boolean zEquals = e51Var.equals(qa1Var);
            d41 d41Var = f5390d;
            if (zEquals) {
                this.f5392b = d41Var;
                return;
            }
            ArrayList arrayList = new ArrayList();
            boolean z = false;
            for (zp1 zp1Var : this.f5391a) {
                z = z || e51Var.mo2590b(zp1Var.f15692b);
                arrayList.add(new zp1(zp1Var.f15691a, zp1Var.f15692b));
            }
            if (z) {
                this.f5392b = new d41(arrayList, e51Var);
            } else {
                this.f5392b = d41Var;
            }
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        m3972a();
        return Objects.equals(this.f5392b, f5390d) ? this.f5391a.iterator() : this.f5392b.iterator();
    }

    /* JADX INFO: renamed from: q */
    public final i51 m3973q(C1067yo c1067yo, rr1 rr1Var) {
        rr1 rr1Var2 = this.f5391a;
        rr1 rr1VarMo1766b = rr1Var2.mo1766b(c1067yo, rr1Var);
        d41 d41Var = this.f5392b;
        d41 d41Var2 = f5390d;
        boolean zEquals = Objects.equals(d41Var, d41Var2);
        e51 e51Var = this.f5393c;
        if (zEquals && !e51Var.mo2590b(rr1Var)) {
            return new i51(rr1VarMo1766b, e51Var, d41Var2);
        }
        d41 d41Var3 = this.f5392b;
        if (d41Var3 == null || d41Var3.equals(d41Var2)) {
            return new i51(rr1VarMo1766b, e51Var, null);
        }
        d41 d41VarM2185q = this.f5392b.m2185q(new zp1(c1067yo, rr1Var2.mo1768e(c1067yo)));
        if (!rr1Var.isEmpty()) {
            d41VarM2185q = d41VarM2185q.m2183a(new zp1(c1067yo, rr1Var));
        }
        return new i51(rr1VarMo1766b, e51Var, d41VarM2185q);
    }

    public i51(rr1 rr1Var, e51 e51Var, d41 d41Var) {
        this.f5393c = e51Var;
        this.f5391a = rr1Var;
        this.f5392b = d41Var;
    }
}
