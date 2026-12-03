package p000;

import java.io.File;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class b20 implements j20, g20 {

    /* JADX INFO: renamed from: a */
    public final List f1100a;

    /* JADX INFO: renamed from: b */
    public final i40 f1101b;

    /* JADX INFO: renamed from: c */
    public final i20 f1102c;

    /* JADX INFO: renamed from: d */
    public int f1103d = -1;

    /* JADX INFO: renamed from: e */
    public na1 f1104e;

    /* JADX INFO: renamed from: f */
    public List f1105f;

    /* JADX INFO: renamed from: m */
    public int f1106m;

    /* JADX INFO: renamed from: n */
    public volatile do1 f1107n;

    /* JADX INFO: renamed from: o */
    public File f1108o;

    public b20(List list, i40 i40Var, i20 i20Var) {
        this.f1100a = list;
        this.f1101b = i40Var;
        this.f1102c = i20Var;
    }

    @Override // p000.j20
    /* JADX INFO: renamed from: b */
    public final boolean mo876b() {
        while (true) {
            List list = this.f1105f;
            boolean z = false;
            if (list != null && this.f1106m < list.size()) {
                this.f1107n = null;
                while (!z && this.f1106m < this.f1105f.size()) {
                    List list2 = this.f1105f;
                    int i = this.f1106m;
                    this.f1106m = i + 1;
                    eo1 eo1Var = (eo1) list2.get(i);
                    File file = this.f1108o;
                    i40 i40Var = this.f1101b;
                    this.f1107n = eo1Var.mo2181b(file, i40Var.f5361e, i40Var.f5362f, i40Var.f5365i);
                    if (this.f1107n != null && this.f1101b.m3965c(this.f1107n.f3091c.mo249a()) != null) {
                        this.f1107n.f3091c.mo251e(this.f1101b.f5371o, this);
                        z = true;
                    }
                }
                return z;
            }
            int i2 = this.f1103d + 1;
            this.f1103d = i2;
            if (i2 >= this.f1100a.size()) {
                return false;
            }
            na1 na1Var = (na1) this.f1100a.get(this.f1103d);
            i40 i40Var2 = this.f1101b;
            File fileMo1002g = i40Var2.f5364h.m3943a().mo1002g(new c20(na1Var, i40Var2.f5370n));
            this.f1108o = fileMo1002g;
            if (fileMo1002g != null) {
                this.f1104e = na1Var;
                this.f1105f = this.f1101b.f5359c.m2866a().m5557f(fileMo1002g);
                this.f1106m = 0;
            }
        }
    }

    @Override // p000.g20
    /* JADX INFO: renamed from: c */
    public final void mo877c(Exception exc) {
        this.f1102c.mo3954a(this.f1104e, exc, this.f1107n.f3091c, 3);
    }

    @Override // p000.j20
    public final void cancel() {
        do1 do1Var = this.f1107n;
        if (do1Var != null) {
            do1Var.f3091c.cancel();
        }
    }

    @Override // p000.g20
    /* JADX INFO: renamed from: f */
    public final void mo878f(Object obj) {
        this.f1102c.mo3955c(this.f1104e, obj, this.f1107n.f3091c, 3, this.f1104e);
    }
}
