package p000;

import java.util.ArrayList;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class yn2 implements Callable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f15051a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f15052b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ iw1 f15053c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ long f15054d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ do2 f15055e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Iterable f15056f;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Iterable f15057m;

    public /* synthetic */ yn2(do2 do2Var, boolean z, iw1 iw1Var, Iterable iterable, long j, Iterable iterable2, int i) {
        this.f15051a = i;
        this.f15055e = do2Var;
        this.f15052b = z;
        this.f15053c = iw1Var;
        this.f15056f = iterable;
        this.f15054d = j;
        this.f15057m = iterable2;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i = this.f15051a;
        boolean z = this.f15052b;
        do2 do2Var = this.f15055e;
        iw1 iw1Var = this.f15053c;
        long j = this.f15054d;
        Iterable iterable = this.f15057m;
        switch (i) {
            case 0:
                rr1 rr1Var = (rr1) iterable;
                if (z) {
                    do2Var.f3098g.m8928g();
                }
                o51 o51Var = do2Var.f3093b;
                Long lValueOf = Long.valueOf(j);
                o51Var.getClass();
                mb1.m5311s(j > ((Long) o51Var.f8861d).longValue());
                ((ArrayList) o51Var.f8860c).add(new zv2(j, iw1Var, rr1Var));
                o51Var.f8859b = ((C0363fv) o51Var.f8859b).m3160a(iw1Var, rr1Var);
                o51Var.f8861d = lValueOf;
                return do2.m2328a(do2Var, new sv1(su1.f12112d, iw1Var, rr1Var));
            default:
                C0363fv c0363fv = (C0363fv) iterable;
                if (z) {
                    do2Var.f3098g.m8928g();
                }
                o51 o51Var2 = do2Var.f3093b;
                Long lValueOf2 = Long.valueOf(j);
                o51Var2.getClass();
                mb1.m5311s(j > ((Long) o51Var2.f8861d).longValue());
                ((ArrayList) o51Var2.f8860c).add(new zv2(j, iw1Var, c0363fv));
                o51Var2.f8859b = ((C0363fv) o51Var2.f8859b).m3161d(iw1Var, c0363fv);
                o51Var2.f8861d = lValueOf2;
                return do2.m2328a(do2Var, new wl1(su1.f12112d, iw1Var, c0363fv));
        }
    }
}
