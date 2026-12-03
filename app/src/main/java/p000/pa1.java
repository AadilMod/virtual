package p000;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class pa1 extends lk0 {

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f10236d;

    /* JADX INFO: renamed from: e */
    public final Object f10237e;

    /* JADX WARN: Illegal instructions before constructor call */
    public pa1(nk0 nk0Var, gx2 gx2Var, int i) {
        this.f10236d = i;
        switch (i) {
            case 1:
                kk0 kk0Var = kk0.NOT_IN;
                super(nk0Var, kk0Var, gx2Var);
                ArrayList arrayList = new ArrayList();
                this.f10237e = arrayList;
                arrayList.addAll(m6439h(kk0Var, gx2Var));
                break;
            default:
                kk0 kk0Var2 = kk0.IN;
                super(nk0Var, kk0Var2, gx2Var);
                ArrayList arrayList2 = new ArrayList();
                this.f10237e = arrayList2;
                arrayList2.addAll(m6439h(kk0Var2, gx2Var));
                break;
        }
    }

    /* JADX INFO: renamed from: h */
    public static ArrayList m6439h(kk0 kk0Var, gx2 gx2Var) {
        iw2.m4271v(kk0Var == kk0.IN || kk0Var == kk0.NOT_IN, "extractDocumentKeysFromArrayValue requires IN or NOT_IN operators", new Object[0]);
        iw2.m4271v(rx2.m7139y(gx2Var), "KeyFieldInFilter/KeyFieldNotInFilter expects an ArrayValue", new Object[0]);
        ArrayList arrayList = new ArrayList();
        for (gx2 gx2Var2 : gx2Var.m3547G().mo2206a()) {
            iw2.m4271v(gx2Var2 != null && gx2Var2.m3565Z(), li2.m5071l(new StringBuilder("Comparing on key with "), kk0Var.f6824a, ", but an array value was not a ReferenceValue"), new Object[0]);
            arrayList.add(jb0.m4436d(gx2Var2.m3556Q()));
        }
        return arrayList;
    }

    @Override // p000.lk0, p000.zl0
    /* JADX INFO: renamed from: d */
    public final boolean mo3011d(kp1 kp1Var) {
        switch (this.f10236d) {
            case 0:
                return ((ArrayList) this.f10237e).contains(kp1Var.f6890a);
            case 1:
                return !((ArrayList) this.f10237e).contains(kp1Var.f6890a);
            default:
                return m5096g(kp1Var.f6890a.compareTo((jb0) this.f10237e));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pa1(nk0 nk0Var, kk0 kk0Var, gx2 gx2Var) {
        super(nk0Var, kk0Var, gx2Var);
        this.f10236d = 2;
        rx2 rx2Var = rx2.f11715a;
        iw2.m4271v(gx2Var != null && gx2Var.m3565Z(), "KeyFieldFilter expects a ReferenceValue", new Object[0]);
        this.f10237e = jb0.m4436d(gx2Var.m3556Q());
    }
}
