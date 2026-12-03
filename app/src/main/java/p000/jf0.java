package p000;

import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class jf0 extends C0247cp {

    /* JADX INFO: renamed from: e */
    public static final jf0 f6169e = new jf0();

    @Override // p000.C0247cp, java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(rr1 rr1Var) {
        return rr1Var.isEmpty() ? 0 : -1;
    }

    @Override // p000.C0247cp, p000.rr1
    /* JADX INFO: renamed from: b */
    public final rr1 mo1766b(C1067yo c1067yo, rr1 rr1Var) {
        if (!rr1Var.isEmpty()) {
            C1067yo c1067yo2 = C1067yo.f15062d;
            if (!c1067yo.equals(c1067yo2)) {
                b41 c1090za = new C1090za(C0247cp.f2517d);
                boolean zEquals = c1067yo.equals(c1067yo2);
                jf0 jf0Var = f6169e;
                if (!zEquals) {
                    if (c1090za.mo907a(c1067yo)) {
                        c1090za = c1090za.mo917y(c1067yo);
                    }
                    if (!rr1Var.isEmpty()) {
                        c1090za = c1090za.mo915w(c1067yo, rr1Var);
                    }
                    if (!c1090za.isEmpty()) {
                        return new C0247cp(c1090za, jf0Var);
                    }
                } else if (!c1090za.isEmpty()) {
                    return new C0247cp(c1090za, rr1Var);
                }
                return jf0Var;
            }
        }
        return this;
    }

    @Override // p000.C0247cp
    public final boolean equals(Object obj) {
        if (obj instanceof jf0) {
            return true;
        }
        if (!(obj instanceof rr1)) {
            return false;
        }
        rr1 rr1Var = (rr1) obj;
        return rr1Var.isEmpty() && equals(rr1Var.mo1769f());
    }

    @Override // p000.C0247cp, p000.rr1
    public final Object getValue() {
        return null;
    }

    @Override // p000.C0247cp
    public final int hashCode() {
        return 0;
    }

    @Override // p000.C0247cp, p000.rr1
    /* JADX INFO: renamed from: i */
    public final String mo1772i(int i) {
        return "";
    }

    @Override // p000.C0247cp, p000.rr1
    public final boolean isEmpty() {
        return true;
    }

    @Override // p000.C0247cp, java.lang.Iterable
    public final Iterator iterator() {
        return Collections.EMPTY_LIST.iterator();
    }

    @Override // p000.C0247cp, p000.rr1
    /* JADX INFO: renamed from: k */
    public final int mo1774k() {
        return 0;
    }

    @Override // p000.C0247cp, p000.rr1
    /* JADX INFO: renamed from: l */
    public final boolean mo1775l(C1067yo c1067yo) {
        return false;
    }

    @Override // p000.C0247cp, p000.rr1
    /* JADX INFO: renamed from: m */
    public final C1067yo mo1776m(C1067yo c1067yo) {
        return null;
    }

    @Override // p000.C0247cp, p000.rr1
    /* JADX INFO: renamed from: n */
    public final Object mo1777n(boolean z) {
        return null;
    }

    @Override // p000.C0247cp, p000.rr1
    /* JADX INFO: renamed from: o */
    public final rr1 mo1778o(iw1 iw1Var, rr1 rr1Var) {
        return iw1Var.isEmpty() ? rr1Var : mo1766b(iw1Var.m4226v(), mo1778o(iw1Var.m4228y(), rr1Var));
    }

    @Override // p000.C0247cp, p000.rr1
    /* JADX INFO: renamed from: p */
    public final Iterator mo1779p() {
        return Collections.EMPTY_LIST.iterator();
    }

    @Override // p000.C0247cp, p000.rr1
    /* JADX INFO: renamed from: r */
    public final String mo1781r() {
        return "";
    }

    @Override // p000.C0247cp
    public final String toString() {
        return "<Empty Node>";
    }

    @Override // p000.C0247cp, p000.rr1
    /* JADX INFO: renamed from: f */
    public final rr1 mo1769f() {
        return this;
    }

    @Override // p000.C0247cp, p000.rr1
    /* JADX INFO: renamed from: e */
    public final rr1 mo1768e(C1067yo c1067yo) {
        return this;
    }

    @Override // p000.C0247cp, p000.rr1
    /* JADX INFO: renamed from: g */
    public final rr1 mo1770g(rr1 rr1Var) {
        return this;
    }

    @Override // p000.C0247cp, p000.rr1
    /* JADX INFO: renamed from: h */
    public final rr1 mo1771h(iw1 iw1Var) {
        return this;
    }
}
