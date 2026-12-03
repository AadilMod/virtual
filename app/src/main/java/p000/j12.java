package p000;

import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public final class j12 {

    /* JADX INFO: renamed from: a */
    public volatile Object f5934a;

    /* JADX INFO: renamed from: a */
    public final void m4330a() {
        Object obj = this.f5934a;
        j12 j12Var = obj instanceof j12 ? (j12) obj : null;
        if (j12Var != null) {
            j12Var.m4330a();
        }
    }

    /* JADX INFO: renamed from: b */
    public final i12 m4331b(ae0 ae0Var) {
        Object obj = this.f5934a;
        if (obj instanceof j12) {
            return ((j12) obj).m4331b(ae0Var);
        }
        i12 i12Var = new i12();
        i12Var.f5332a = new HashSet();
        ((vu1) obj).m8043a(new C0058b5(23, i12Var, ae0Var));
        return i12Var;
    }

    /* JADX INFO: renamed from: c */
    public final void m4332c() {
        Object obj = this.f5934a;
        j12 j12Var = obj instanceof j12 ? (j12) obj : null;
        if (j12Var != null) {
            j12Var.m4332c();
        }
    }
}
