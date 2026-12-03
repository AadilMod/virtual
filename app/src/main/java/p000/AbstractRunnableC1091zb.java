package p000;

import java.io.IOException;

/* JADX INFO: renamed from: zb */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractRunnableC1091zb implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f15365a;

    /* JADX INFO: renamed from: b */
    public final Object f15366b;

    public /* synthetic */ AbstractRunnableC1091zb(Object obj, int i) {
        this.f15365a = i;
        this.f15366b = obj;
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo8524a();

    /* JADX INFO: renamed from: b */
    public abstract void mo5254b();

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f15365a;
        Object obj = this.f15366b;
        switch (i) {
            case 0:
                C0013ac c0013ac = (C0013ac) obj;
                try {
                    if (c0013ac.f168o == null) {
                        throw new IOException("Unable to perform write due to unavailable sink.");
                    }
                    mo8524a();
                    return;
                } catch (Exception e) {
                    c0013ac.f163d.m8340o(e);
                    return;
                }
            default:
                C0548kx c0548kx = (C0548kx) obj;
                C0548kx c0548kxM4896a = c0548kx.m4896a();
                try {
                    mo5254b();
                    return;
                } finally {
                    c0548kx.m4897c(c0548kxM4896a);
                }
        }
    }
}
