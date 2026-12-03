package p000;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class ww1 implements zw1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Long f14136a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ bx1 f14137b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ fx1 f14138c;

    public ww1(fx1 fx1Var, Long l, bx1 bx1Var) {
        this.f14138c = fx1Var;
        this.f14136a = l;
        this.f14137b = bx1Var;
    }

    @Override // p000.zw1
    /* JADX INFO: renamed from: a */
    public final void mo7097a(Map map) {
        fx1 fx1Var = this.f14138c;
        s31 s31Var = fx1Var.f4282y;
        ConcurrentHashMap concurrentHashMap = fx1Var.f4272o;
        Long l = this.f14136a;
        bx1 bx1Var = (bx1) concurrentHashMap.get(l);
        bx1 bx1Var2 = this.f14137b;
        if (bx1Var == bx1Var2) {
            concurrentHashMap.remove(l);
            bx1Var2.f1478b.mo7097a(map);
        } else if (s31Var.m7184K()) {
            s31Var.m7205p("Ignoring on complete for get " + l + " because it was removed already.", null, new Object[0]);
        }
    }
}
