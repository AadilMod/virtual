package p000;

import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class o22 {
    /* JADX INFO: renamed from: a */
    public final Comparator m5758a() {
        cj2 cj2Var;
        if (!(this instanceof m22)) {
            if (this instanceof n22) {
                return new xg0(((n22) this).f8147a.m3958c());
            }
            p41.m6402a();
            return null;
        }
        n42 n42Var = ((m22) this).f7595a;
        List listM5542b = n42Var.m5542b();
        listM5542b.getClass();
        Iterator it = new yi1(listM5542b).iterator();
        do {
            ListIterator listIterator = ((fa2) it).f3856a;
            if (!listIterator.hasPrevious()) {
                iw2.m4262l("RealtimePipeline must contain at least one Sort stage (ensured by RewriteStages).", new Object[0]);
                throw null;
            }
            cj2Var = (cj2) listIterator.previous();
        } while (!(cj2Var instanceof ni2));
        return new dj2(((ni2) cj2Var).f8488c, new po2(n42Var));
    }

    /* JADX INFO: renamed from: b */
    public final boolean m5759b(kp1 kp1Var) {
        kp1Var.getClass();
        if (this instanceof m22) {
            return !((m22) this).f7595a.m5541a(AbstractC0694on.m6243i(kp1Var)).isEmpty();
        }
        if (this instanceof n22) {
            return ((n22) this).f8147a.m3959d(kp1Var);
        }
        p41.m6402a();
        return false;
    }

    /* JADX INFO: renamed from: c */
    public final iw2 m5760c() {
        if (this instanceof m22) {
            return new jp2(((m22) this).f7595a);
        }
        if (!(this instanceof n22)) {
            p41.m6402a();
            return null;
        }
        ap2 ap2VarM3961f = ((n22) this).f8147a.m3961f();
        ap2VarM3961f.getClass();
        return new kp2(ap2VarM3961f);
    }

    public abstract String toString();
}
