package p000;

import java.util.ArrayList;

/* JADX INFO: renamed from: h4 */
/* JADX INFO: loaded from: classes.dex */
public final class C0410h4 extends AbstractC0263d4 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4820a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C0545ku f4821b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f4822c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ cy0 f4823d;

    public /* synthetic */ C0410h4(C0545ku c0545ku, String str, cy0 cy0Var, int i) {
        this.f4820a = i;
        this.f4821b = c0545ku;
        this.f4822c = str;
        this.f4823d = cy0Var;
    }

    @Override // p000.AbstractC0263d4
    /* JADX INFO: renamed from: a */
    public final void mo1190a(Object obj) {
        int i = this.f4820a;
        cy0 cy0Var = this.f4823d;
        String str = this.f4822c;
        C0545ku c0545ku = this.f4821b;
        switch (i) {
            case 0:
                ArrayList arrayList = c0545ku.f6950d;
                Object obj2 = c0545ku.f6948b.get(str);
                if (obj2 == null) {
                    p41.m6409i("Attempting to launch an unregistered ActivityResultLauncher with contract ", cy0Var, " and input ", obj, ". You must ensure the ActivityResultLauncher is registered before calling launch().");
                    return;
                }
                int iIntValue = ((Number) obj2).intValue();
                arrayList.add(str);
                try {
                    c0545ku.m4867b(iIntValue, cy0Var, obj);
                    return;
                } catch (Exception e) {
                    arrayList.remove(str);
                    throw e;
                }
            default:
                ArrayList arrayList2 = c0545ku.f6950d;
                Object obj3 = c0545ku.f6948b.get(str);
                if (obj3 == null) {
                    p41.m6409i("Attempting to launch an unregistered ActivityResultLauncher with contract ", cy0Var, " and input ", obj, ". You must ensure the ActivityResultLauncher is registered before calling launch().");
                    return;
                }
                int iIntValue2 = ((Number) obj3).intValue();
                arrayList2.add(str);
                try {
                    c0545ku.m4867b(iIntValue2, cy0Var, obj);
                    return;
                } catch (Exception e2) {
                    arrayList2.remove(str);
                    throw e2;
                }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m3607b() {
        this.f4821b.m4871f(this.f4822c);
    }
}
