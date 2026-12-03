package p000;

import android.os.Build;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class ee0 extends dy0 {

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ fe0 f3471r;

    public ee0(fe0 fe0Var) {
        this.f3471r = fe0Var;
    }

    @Override // p000.dy0
    /* JADX INFO: renamed from: q */
    public final void mo2474q(Throwable th) {
        this.f3471r.f3902a.m4469d(th);
    }

    @Override // p000.dy0
    /* JADX INFO: renamed from: r */
    public final void mo2475r(if2 if2Var) {
        fe0 fe0Var = this.f3471r;
        fe0Var.f3904c = if2Var;
        if2 if2Var2 = fe0Var.f3904c;
        je0 je0Var = fe0Var.f3902a;
        fe0Var.f3903b = new o51(if2Var2, je0Var.f6160g, je0Var.f6162i, Build.VERSION.SDK_INT >= 34 ? oe0.m5855a() : v41.m7892l());
        je0 je0Var2 = fe0Var.f3902a;
        ArrayList arrayList = new ArrayList();
        je0Var2.f6154a.writeLock().lock();
        try {
            je0Var2.f6156c = 1;
            arrayList.addAll(je0Var2.f6155b);
            je0Var2.f6155b.clear();
            je0Var2.f6154a.writeLock().unlock();
            je0Var2.f6157d.post(new RunnableC0627n1(arrayList, je0Var2.f6156c, (Throwable) null));
        } catch (Throwable th) {
            je0Var2.f6154a.writeLock().unlock();
            throw th;
        }
    }
}
