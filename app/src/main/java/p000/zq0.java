package p000;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class zq0 extends AbstractC0515k0 {

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f15705d = 0;

    /* JADX INFO: renamed from: e */
    public final Serializable f15706e;

    public zq0(y31 y31Var, int i) {
        super(y31Var.size(), i);
        this.f15706e = y31Var;
    }

    @Override // p000.AbstractC0515k0
    /* JADX INFO: renamed from: b */
    public final Object mo4615b(int i) {
        int i2 = this.f15705d;
        Object obj = this.f15706e;
        switch (i2) {
            case 0:
                return ((Iterable[]) obj)[i].iterator();
            default:
                return ((y31) obj).get(i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public zq0(int i, Iterable[] iterableArr) {
        super(i, 0);
        this.f15706e = iterableArr;
    }
}
