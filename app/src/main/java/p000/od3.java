package p000;

/* JADX INFO: loaded from: classes.dex */
public abstract class od3 implements Cloneable {

    /* JADX INFO: renamed from: a */
    public final qd3 f8955a;

    /* JADX INFO: renamed from: b */
    public qd3 f8956b;

    public od3(qd3 qd3Var) {
        this.f8955a = qd3Var;
        if (qd3Var.m6738m()) {
            pt1.m6581o("Default instance must be immutable.");
            throw null;
        }
        this.f8956b = qd3Var.m6740s();
    }

    /* JADX INFO: renamed from: a */
    public final void m5852a(qd3 qd3Var) {
        qd3 qd3Var2 = this.f8955a;
        if (qd3Var != null && !qd3Var2.getClass().isInstance(qd3Var)) {
            pt1.m6581o("mergeFrom(MessageLite) can only merge messages of the same type.");
        } else {
            if (qd3Var2.equals(qd3Var)) {
                return;
            }
            m5854c();
            qd3 qd3Var3 = this.f8956b;
            be3.f1256b.m1030a(qd3Var3.getClass()).zzg(qd3Var3, qd3Var);
        }
    }

    /* JADX INFO: renamed from: b */
    public final qd3 m5853b() {
        boolean zM6738m = this.f8956b.m6738m();
        qd3 qd3Var = this.f8956b;
        if (zM6738m) {
            qd3Var.getClass();
            be3.f1256b.m1030a(qd3Var.getClass()).zzf(qd3Var);
            qd3Var.m6736j();
            qd3Var = this.f8956b;
        }
        qd3Var.getClass();
        if (qd3.m6733o(qd3Var, true)) {
            return qd3Var;
        }
        throw new je3();
    }

    /* JADX INFO: renamed from: c */
    public final void m5854c() {
        if (this.f8956b.m6738m()) {
            return;
        }
        qd3 qd3VarM6740s = this.f8955a.m6740s();
        be3.f1256b.m1030a(qd3VarM6740s.getClass()).zzg(qd3VarM6740s, this.f8956b);
        this.f8956b = qd3VarM6740s;
    }

    public final Object clone() {
        od3 od3Var = (od3) this.f8955a.mo136p(5);
        boolean zM6738m = this.f8956b.m6738m();
        qd3 qd3Var = this.f8956b;
        if (zM6738m) {
            qd3Var.getClass();
            be3.f1256b.m1030a(qd3Var.getClass()).zzf(qd3Var);
            qd3Var.m6736j();
            qd3Var = this.f8956b;
        }
        od3Var.f8956b = qd3Var;
        return od3Var;
    }
}
