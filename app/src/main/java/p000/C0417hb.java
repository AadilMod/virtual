package p000;

import java.util.Iterator;

/* JADX INFO: renamed from: hb */
/* JADX INFO: loaded from: classes.dex */
public final class C0417hb implements qe2 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4897a;

    /* JADX INFO: renamed from: b */
    public final Object f4898b;

    public /* synthetic */ C0417hb(Object obj, int i) {
        this.f4897a = i;
        this.f4898b = obj;
    }

    @Override // p000.qe2
    public final Iterator iterator() {
        int i = this.f4897a;
        Object obj = this.f4898b;
        switch (i) {
            case 0:
                Object[] objArr = (Object[]) obj;
                objArr.getClass();
                return new C0589m0(objArr);
            case 1:
                return ((Iterable) obj).iterator();
            case 2:
                return new gd1(this);
            case 3:
                re2 re2Var = new re2();
                re2Var.f11491c = xx0.m8676d(re2Var, re2Var, (m91) obj);
                return re2Var;
            default:
                return (Iterator) obj;
        }
    }
}
