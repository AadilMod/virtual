package p000;

import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes.dex */
public final class d31 implements eo1 {

    /* JADX INFO: renamed from: b */
    public static final uu1 f2839b = uu1.m7813a(2500, "com.bumptech.glide.load.model.stream.HttpGlideUrlLoader.Timeout");

    /* JADX INFO: renamed from: a */
    public final my0 f2840a;

    public d31(my0 my0Var) {
        this.f2840a = my0Var;
    }

    @Override // p000.eo1
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ boolean mo2180a(Object obj) {
        return true;
    }

    @Override // p000.eo1
    /* JADX INFO: renamed from: b */
    public final do1 mo2181b(Object obj, int i, int i2, xu1 xu1Var) {
        ly0 ly0Var = (ly0) obj;
        my0 my0Var = this.f2840a;
        if (my0Var != null) {
            bo1 bo1Var = (bo1) my0Var.f8105b;
            co1 co1VarM1456a = co1.m1456a(ly0Var);
            Object objM6476a = bo1Var.m6476a(co1VarM1456a);
            ArrayDeque arrayDeque = co1.f1778b;
            synchronized (arrayDeque) {
                arrayDeque.offer(co1VarM1456a);
            }
            ly0 ly0Var2 = (ly0) objM6476a;
            if (ly0Var2 == null) {
                bo1Var.m6478d(co1.m1456a(ly0Var), ly0Var);
            } else {
                ly0Var = ly0Var2;
            }
        }
        return new do1(ly0Var, new g31(ly0Var, ((Integer) xu1Var.m8648c(f2839b)).intValue()));
    }
}
