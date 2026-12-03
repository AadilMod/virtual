package p000;

import android.content.Context;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class nv2 implements yi0 {

    /* JADX INFO: renamed from: a */
    public final f12 f8703a;

    /* JADX INFO: renamed from: b */
    public final f12 f8704b;

    /* JADX INFO: renamed from: c */
    public final f12 f8705c;

    /* JADX INFO: renamed from: d */
    public final md2 f8706d;

    /* JADX INFO: renamed from: e */
    public final f12 f8707e;

    /* JADX INFO: renamed from: f */
    public final f12 f8708f;

    /* JADX INFO: renamed from: g */
    public final f12 f8709g;

    public nv2(f12 f12Var, f12 f12Var2, f12 f12Var3, md2 md2Var, f12 f12Var4, f12 f12Var5, f12 f12Var6) {
        this.f8703a = f12Var;
        this.f8704b = f12Var2;
        this.f8705c = f12Var3;
        this.f8706d = md2Var;
        this.f8707e = f12Var4;
        this.f8708f = f12Var5;
        this.f8709g = f12Var6;
    }

    @Override // p000.e12
    public final Object get() {
        Context context = (Context) this.f8703a.get();
        hn1 hn1Var = (hn1) this.f8704b.get();
        fb2 fb2Var = (fb2) this.f8705c.get();
        s31 s31Var = (s31) this.f8706d.get();
        Executor executor = (Executor) this.f8707e.get();
        fb2 fb2Var2 = (fb2) this.f8708f.get();
        vh1 vh1Var = new vh1(16);
        vh1 vh1Var2 = new vh1(13);
        fb2 fb2Var3 = (fb2) this.f8709g.get();
        C0640ne c0640ne = new C0640ne();
        c0640ne.f8397b = context;
        c0640ne.f8398c = hn1Var;
        c0640ne.f8399d = fb2Var;
        c0640ne.f8396a = s31Var;
        c0640ne.f8400e = executor;
        c0640ne.f8401f = fb2Var2;
        c0640ne.f8402g = vh1Var;
        c0640ne.f8403h = vh1Var2;
        c0640ne.f8404i = fb2Var3;
        return c0640ne;
    }
}
