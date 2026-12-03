package p000;

import android.content.Context;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class yz0 implements tt0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f15177a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ i01 f15178b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ cx2 f15179c;

    public /* synthetic */ yz0(i01 i01Var, cx2 cx2Var, int i) {
        this.f15177a = i;
        this.f15178b = i01Var;
        this.f15179c = cx2Var;
    }

    @Override // p000.tt0
    public final Object invoke() {
        int i = this.f15177a;
        int i2 = 4;
        fu2 fu2Var = fu2.f4218a;
        cx2 cx2Var = this.f15179c;
        final i01 i01Var = this.f15178b;
        switch (i) {
            case 0:
                final int i3 = cx2Var.f2749a;
                final boolean z = false;
                i01Var.m3918W("Installing Google services...\nThis can take a while", new tt0() { // from class: a01
                    @Override // p000.tt0
                    public final Object invoke() {
                        String strM2419c;
                        i01 i01Var2 = i01Var;
                        e01 e01Var = new e01(1, i01Var2);
                        boolean z2 = z;
                        int i4 = i3;
                        if (z2) {
                            dx2 dx2Var = dx2.f3223a;
                            Context context = i01Var2.f5309f0;
                            if (context == null) {
                                mb1.m5284A("appCtx");
                                throw null;
                            }
                            strM2419c = dx2.m2428m(context, i4, e01Var);
                        } else {
                            dx2 dx2Var2 = dx2.f3223a;
                            Context context2 = i01Var2.f5309f0;
                            if (context2 == null) {
                                mb1.m5284A("appCtx");
                                throw null;
                            }
                            strM2419c = dx2.m2419c(context2, i4, e01Var);
                        }
                        i01Var2.m3931j0(i01Var2.m3930i0(strM2419c, "Google services installed"));
                        i01Var2.m3928g0(true);
                        return fu2.f4218a;
                    }
                });
                break;
            case 1:
                i01Var.m3918W("Opening Google services…", new zz0(i01Var, cx2Var.f2749a, 4));
                break;
            case 2:
                i01Var.m3918W("Restarting Google services...", new yz0(i01Var, cx2Var, i2));
                break;
            case 3:
                final int i4 = cx2Var.f2749a;
                final boolean z2 = true;
                i01Var.m3918W("Installing Google services...\nThis can take a while", new tt0() { // from class: a01
                    @Override // p000.tt0
                    public final Object invoke() {
                        String strM2419c;
                        i01 i01Var2 = i01Var;
                        e01 e01Var = new e01(1, i01Var2);
                        boolean z3 = z2;
                        int i5 = i4;
                        if (z3) {
                            dx2 dx2Var = dx2.f3223a;
                            Context context = i01Var2.f5309f0;
                            if (context == null) {
                                mb1.m5284A("appCtx");
                                throw null;
                            }
                            strM2419c = dx2.m2428m(context, i5, e01Var);
                        } else {
                            dx2 dx2Var2 = dx2.f3223a;
                            Context context2 = i01Var2.f5309f0;
                            if (context2 == null) {
                                mb1.m5284A("appCtx");
                                throw null;
                            }
                            strM2419c = dx2.m2419c(context2, i5, e01Var);
                        }
                        i01Var2.m3931j0(i01Var2.m3930i0(strM2419c, "Google services installed"));
                        i01Var2.m3928g0(true);
                        return fu2.f4218a;
                    }
                });
                break;
            default:
                dx2 dx2Var = dx2.f3223a;
                int i5 = cx2Var.f2749a;
                Iterator it = AbstractC0654ns.m5682E("com.google.android.gms", "com.google.android.gsf", "com.android.vending").iterator();
                while (it.hasNext()) {
                    dx2.m2431p(i5, (String) it.next());
                }
                i01Var.m3931j0("Google processes restarted");
                break;
        }
        return fu2Var;
    }
}
