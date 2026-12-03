package p000;

import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class k72 implements co2 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ l72 f6657a;

    public /* synthetic */ k72(l72 l72Var) {
        this.f6657a = l72Var;
    }

    @Override // p000.co2
    /* JADX INFO: renamed from: a */
    public void mo816a(t22 t22Var) {
        fx1 fx1Var = this.f6657a.f7099c;
        ArrayList arrayListM4220a = t22Var.f12212a.m4220a();
        HashMap mapM6392a = t22Var.f12213b.m6392a();
        fx1Var.getClass();
        ex1 ex1Var = new ex1(arrayListM4220a, mapM6392a);
        s31 s31Var = fx1Var.f4282y;
        if (s31Var.m7184K()) {
            s31Var.m7205p("unlistening on " + ex1Var, null, new Object[0]);
        }
        cx1 cx1VarM3180f = fx1Var.m3180f(ex1Var);
        if (cx1VarM3180f != null) {
            ex1 ex1Var2 = cx1VarM3180f.f2746b;
            if (fx1Var.m3175a()) {
                HashMap map = new HashMap();
                map.put("p", xx0.m8684n(ex1Var2.f3690a));
                Long l = cx1VarM3180f.f2748d;
                if (l != null) {
                    map.put("q", ex1Var2.f3691b);
                    map.put("t", l);
                }
                fx1Var.m3188n("n", false, map, null);
            }
        }
        fx1Var.m3176b();
    }

    @Override // p000.co2
    /* JADX INFO: renamed from: c */
    public void mo818c(t22 t22Var, qo2 qo2Var, s31 s31Var, s31 s31Var2) {
        fx1 fx1Var = this.f6657a.f7099c;
        ArrayList arrayListM4220a = t22Var.f12212a.m4220a();
        HashMap mapM6392a = t22Var.f12213b.m6392a();
        Long lValueOf = qo2Var != null ? Long.valueOf(qo2Var.f11087a) : null;
        ev1 ev1Var = new ev1(7, this, s31Var2, false);
        HashMap map = fx1Var.f4273p;
        ex1 ex1Var = new ex1(arrayListM4220a, mapM6392a);
        s31 s31Var3 = fx1Var.f4282y;
        if (s31Var3.m7184K()) {
            s31Var3.m7205p("Listening on " + ex1Var, null, new Object[0]);
        }
        xx0.m8679h(!map.containsKey(ex1Var), "listen() called twice for same QuerySpec.", new Object[0]);
        if (s31Var3.m7184K()) {
            s31Var3.m7205p("Adding listen query: " + ex1Var, null, new Object[0]);
        }
        cx1 cx1Var = new cx1(ev1Var, ex1Var, lValueOf, s31Var);
        map.put(ex1Var, cx1Var);
        if (fx1Var.m3175a()) {
            fx1Var.m3186l(cx1Var);
        }
        fx1Var.m3176b();
    }
}
