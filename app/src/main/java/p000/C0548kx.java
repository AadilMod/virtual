package p000;

import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: renamed from: kx */
/* JADX INFO: loaded from: classes.dex */
public class C0548kx {

    /* JADX INFO: renamed from: a */
    public static final Logger f6986a = Logger.getLogger(C0548kx.class.getName());

    /* JADX INFO: renamed from: b */
    public static final C0548kx f6987b = new C0548kx();

    /* JADX INFO: renamed from: b */
    public static C0548kx m4895b() {
        ((kq2) AbstractC0474ix.f5860a).getClass();
        C0548kx c0548kx = (C0548kx) kq2.f6908b.get();
        C0548kx c0548kx2 = f6987b;
        if (c0548kx == null) {
            c0548kx = c0548kx2;
        }
        return c0548kx == null ? c0548kx2 : c0548kx;
    }

    /* JADX INFO: renamed from: a */
    public final C0548kx m4896a() {
        ((kq2) AbstractC0474ix.f5860a).getClass();
        ThreadLocal threadLocal = kq2.f6908b;
        C0548kx c0548kx = (C0548kx) threadLocal.get();
        C0548kx c0548kx2 = f6987b;
        if (c0548kx == null) {
            c0548kx = c0548kx2;
        }
        threadLocal.set(this);
        return c0548kx == null ? c0548kx2 : c0548kx;
    }

    /* JADX INFO: renamed from: c */
    public final void m4897c(C0548kx c0548kx) {
        if (c0548kx == null) {
            C0933v1.m7865l("toAttach");
            return;
        }
        kq2 kq2Var = (kq2) AbstractC0474ix.f5860a;
        ThreadLocal threadLocal = kq2.f6908b;
        kq2Var.getClass();
        C0548kx c0548kx2 = (C0548kx) threadLocal.get();
        C0548kx c0548kx3 = f6987b;
        if (c0548kx2 == null) {
            c0548kx2 = c0548kx3;
        }
        if (c0548kx2 != this) {
            kq2.f6907a.log(Level.SEVERE, "Context was not attached when detaching", new Throwable().fillInStackTrace());
        }
        if (c0548kx != c0548kx3) {
            threadLocal.set(c0548kx);
        } else {
            threadLocal.set(null);
        }
    }
}
