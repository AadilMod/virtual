package p000;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class q71 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f10791a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ak2 f10792b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ w71 f10793c;

    public /* synthetic */ q71(w71 w71Var, ak2 ak2Var, int i) {
        this.f10791a = i;
        this.f10793c = w71Var;
        this.f10792b = ak2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f10791a) {
            case 0:
                EnumC0254cw enumC0254cw = this.f10793c.f13758y.f3204a;
                EnumC0254cw enumC0254cw2 = EnumC0254cw.f2729e;
                if (enumC0254cw != enumC0254cw2) {
                    w71 w71Var = this.f10793c;
                    w71Var.f13759z = this.f10792b;
                    t71 t71Var = w71Var.f13757x;
                    w71 w71Var2 = this.f10793c;
                    t71 t71Var2 = w71Var2.f13756w;
                    w71Var2.f13757x = null;
                    w71 w71Var3 = this.f10793c;
                    w71Var3.f13756w = null;
                    w71.m8149f(w71Var3, enumC0254cw2);
                    this.f10793c.f13747n.m5377b();
                    if (this.f10793c.f13754u.isEmpty()) {
                        w71 w71Var4 = this.f10793c;
                        w71Var4.f13746m.execute(new p71(w71Var4, 2));
                    }
                    w71 w71Var5 = this.f10793c;
                    w71Var5.f13746m.m3115d();
                    ev1 ev1Var = w71Var5.f13751r;
                    if (ev1Var != null) {
                        ev1Var.m2834g();
                        w71Var5.f13751r = null;
                        w71Var5.f13749p = null;
                    }
                    ev1 ev1Var2 = this.f10793c.f13752s;
                    if (ev1Var2 != null) {
                        ev1Var2.m2834g();
                        this.f10793c.f13753t.mo1059d(this.f10792b);
                        w71 w71Var6 = this.f10793c;
                        w71Var6.f13752s = null;
                        w71Var6.f13753t = null;
                    }
                    if (t71Var != null) {
                        t71Var.mo1059d(this.f10792b);
                    }
                    if (t71Var2 != null) {
                        t71Var2.mo1059d(this.f10792b);
                    }
                    break;
                }
                break;
            default:
                ArrayList arrayList = new ArrayList(this.f10793c.f13754u);
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((bi1) obj).mo1057a(this.f10792b);
                }
                break;
        }
    }
}
