package p000;

import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class qh3 extends hs0 implements dc1 {

    /* JADX INFO: renamed from: f0 */
    public static final WeakHashMap f10986f0 = new WeakHashMap();

    /* JADX INFO: renamed from: e0 */
    public final d10 f10987e0 = new d10(8, (byte) 0);

    @Override // p000.hs0
    /* JADX INFO: renamed from: A */
    public final void mo3837A(int i, int i2, Intent intent) {
        super.mo3837A(i, i2, intent);
        Iterator it = ((Map) this.f10987e0.f2810c).values().iterator();
        while (it.hasNext()) {
            ((zb1) it.next()).onActivityResult(i, i2, intent);
        }
    }

    @Override // p000.hs0
    /* JADX INFO: renamed from: C */
    public final void mo985C(Bundle bundle) {
        super.mo985C(bundle);
        this.f10987e0.m2150h(bundle);
    }

    @Override // p000.hs0
    /* JADX INFO: renamed from: E */
    public final void mo3838E() {
        this.f5166L = true;
        d10 d10Var = this.f10987e0;
        d10Var.f2809b = 5;
        Iterator it = ((Map) d10Var.f2810c).values().iterator();
        while (it.hasNext()) {
            ((zb1) it.next()).onDestroy();
        }
    }

    @Override // p000.hs0
    /* JADX INFO: renamed from: J */
    public final void mo2101J() {
        this.f5166L = true;
        d10 d10Var = this.f10987e0;
        d10Var.f2809b = 3;
        Iterator it = ((Map) d10Var.f2810c).values().iterator();
        while (it.hasNext()) {
            ((zb1) it.next()).onResume();
        }
    }

    @Override // p000.hs0
    /* JADX INFO: renamed from: K */
    public final void mo989K(Bundle bundle) {
        this.f10987e0.m2151i(bundle);
    }

    @Override // p000.hs0
    /* JADX INFO: renamed from: L */
    public final void mo990L() {
        this.f5166L = true;
        d10 d10Var = this.f10987e0;
        d10Var.f2809b = 2;
        Iterator it = ((Map) d10Var.f2810c).values().iterator();
        while (it.hasNext()) {
            ((zb1) it.next()).onStart();
        }
    }

    @Override // p000.hs0
    /* JADX INFO: renamed from: M */
    public final void mo991M() {
        this.f5166L = true;
        d10 d10Var = this.f10987e0;
        d10Var.f2809b = 4;
        Iterator it = ((Map) d10Var.f2810c).values().iterator();
        while (it.hasNext()) {
            ((zb1) it.next()).onStop();
        }
    }

    @Override // p000.dc1
    /* JADX INFO: renamed from: c */
    public final void mo2198c(String str, zb1 zb1Var) {
        this.f10987e0.m2149g(str, zb1Var);
    }

    @Override // p000.dc1
    /* JADX INFO: renamed from: d */
    public final zb1 mo2199d(Class cls, String str) {
        return (zb1) cls.cast(((Map) this.f10987e0.f2810c).get(str));
    }

    @Override // p000.hs0
    /* JADX INFO: renamed from: k */
    public final void mo3850k(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.mo3850k(str, fileDescriptor, printWriter, strArr);
        Iterator it = ((Map) this.f10987e0.f2810c).values().iterator();
        while (it.hasNext()) {
            ((zb1) it.next()).dump(str, fileDescriptor, printWriter, strArr);
        }
    }
}
