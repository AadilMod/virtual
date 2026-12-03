package p000;

import android.content.Context;
import android.widget.CompoundButton;
import com.aadil.virtual.ui.activities.mainactivity.MainActivity;

/* JADX INFO: renamed from: oy */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0705oy implements CompoundButton.OnCheckedChangeListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f10018a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f10019b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f10020c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Context f10021d;

    public /* synthetic */ C0705oy(Object obj, Object obj2, Context context, int i) {
        this.f10018a = i;
        this.f10019b = obj;
        this.f10020c = obj2;
        this.f10021d = context;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        int i = this.f10018a;
        int i2 = 0;
        Context context = this.f10021d;
        Object obj = this.f10020c;
        Object obj2 = this.f10019b;
        switch (i) {
            case 0:
                ns0 ns0Var = (ns0) obj;
                compoundButton.getClass();
                if (!((C0257cz) obj2).f2791l0) {
                    new Thread(new RunnableC1077yy(i2, context, z)).start();
                    C0257cz.m2098b0(ns0Var, null);
                    break;
                }
                break;
            case 1:
                C0257cz c0257cz = (C0257cz) obj2;
                ns0 ns0Var2 = (ns0) obj;
                compoundButton.getClass();
                if (!c0257cz.f2791l0) {
                    C0257cz.m2098b0(ns0Var2, Boolean.valueOf(z));
                    new Thread(new RunnableC0854sy(context, z, c0257cz, 2)).start();
                    break;
                }
                break;
            default:
                t52 t52Var = (t52) obj2;
                pf2 pf2Var = (pf2) obj;
                compoundButton.getClass();
                if (!t52Var.f12256a) {
                    if (!z) {
                        kz1.INSTANCE.getClass();
                        context.getApplicationContext().getSharedPreferences("app_prefs", 0).edit().putBoolean("developer_mode", false).apply();
                        ks0 ks0VarM3852m = pf2Var.m3852m();
                        MainActivity mainActivity = ks0VarM3852m instanceof MainActivity ? (MainActivity) ks0VarM3852m : null;
                        if (mainActivity != null) {
                            mainActivity.m1488u();
                        }
                    } else {
                        t52Var.f12256a = true;
                        compoundButton.setChecked(false);
                        t52Var.f12256a = false;
                        ae0.m158j(pf2Var.m3840Q(), "code", "Developer Mode is only for developers", "In Developer Mode, you can launch the offset tester into games or inject your own lib into a game.", "Add any game, give the path of your lib, and that lib is loaded when the game launches. You can also launch our offset tester instead.", new C0829s9("Turn on", new nf2(pf2Var, 10)), null, "Close", null, null, null, 16192);
                    }
                    break;
                }
                break;
        }
    }
}
