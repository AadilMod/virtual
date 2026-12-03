package p000;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class zs0 implements ys0 {

    /* JADX INFO: renamed from: a */
    public final int f15717a;

    /* JADX INFO: renamed from: b */
    public final int f15718b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ at0 f15719c;

    public zs0(at0 at0Var, int i, int i2) {
        this.f15719c = at0Var;
        this.f15717a = i;
        this.f15718b = i2;
    }

    @Override // p000.ys0
    /* JADX INFO: renamed from: a */
    public final boolean mo5613a(ArrayList arrayList, ArrayList arrayList2) {
        at0 at0Var = this.f15719c;
        hs0 hs0Var = at0Var.f1001w;
        int i = this.f15717a;
        if (hs0Var == null || i >= 0 || !hs0Var.m3853n().m682O()) {
            return at0Var.m683P(arrayList, arrayList2, i, this.f15718b);
        }
        return false;
    }
}
