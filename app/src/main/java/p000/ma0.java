package p000;

import android.util.Log;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ma0 implements InterfaceC1008x2 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7669a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ na0 f7670b;

    public /* synthetic */ ma0(na0 na0Var, C1045y2 c1045y2) {
        this.f7669a = 1;
        this.f7670b = na0Var;
    }

    @Override // p000.InterfaceC1008x2
    public final void run() {
        boolean zM8019b;
        int i = this.f7669a;
        na0 na0Var = this.f7670b;
        boolean z = true;
        char c = 1;
        switch (i) {
            case 0:
                final vn1 vn1Var = (vn1) na0Var.f8325g;
                final l41 l41Var = (l41) na0Var.f8327i;
                vn1Var.getClass();
                if (!l41Var.f7060b.f14484d) {
                    final int i2 = 0;
                    ((ln0) vn1Var.f13470c).m5106c().addOnSuccessListener(vn1Var.f13474g, new OnSuccessListener() { // from class: tn1
                        @Override // com.google.android.gms.tasks.OnSuccessListener
                        public final void onSuccess(Object obj) {
                            int i3 = i2;
                            l41 l41Var2 = l41Var;
                            vn1 vn1Var2 = vn1Var;
                            String str = (String) obj;
                            switch (i3) {
                                case 0:
                                    ij1 ij1Var = vn1Var2.f13468a;
                                    C0729pl c0729plM8020a = vn1Var2.m8020a(l41Var2, str);
                                    c0729plM8020a.m3527d();
                                    C0767ql.m6784u((C0767ql) c0729plM8020a.f4710b, ih0.IMPRESSION_EVENT_TYPE);
                                    ij1Var.m4114e(((C0767ql) c0729plM8020a.m3525b()).m6880d());
                                    break;
                                default:
                                    ij1 ij1Var2 = vn1Var2.f13468a;
                                    C0729pl c0729plM8020a2 = vn1Var2.m8020a(l41Var2, str);
                                    c0729plM8020a2.m3527d();
                                    C0767ql.m6784u((C0767ql) c0729plM8020a2.f4710b, ih0.CLICK_EVENT_TYPE);
                                    ij1Var2.m4114e(((C0767ql) c0729plM8020a2.m3525b()).m6880d());
                                    break;
                            }
                        }
                    });
                    int i3 = un1.f12896a[l41Var.f7059a.ordinal()];
                    if (i3 != 1) {
                        if (i3 == 2) {
                            zM8019b = vn1.m8019b(((ao1) l41Var).f897f);
                        } else if (i3 == 3) {
                            zM8019b = vn1.m8019b(((C0311eg) l41Var).f3487f);
                        } else if (i3 != 4) {
                            Log.e("FIAM.Headless", "Unable to determine if impression should be counted as conversion.");
                            z = false;
                        } else {
                            zM8019b = vn1.m8019b(((r31) l41Var).f11354d);
                        }
                        z = true ^ zM8019b;
                    } else {
                        C0648nm c0648nm = (C0648nm) l41Var;
                        boolean zM8019b2 = vn1.m8019b(c0648nm.f8530f);
                        boolean zM8019b3 = vn1.m8019b(c0648nm.f8531g);
                        if (zM8019b2 || zM8019b3) {
                            z = false;
                        }
                    }
                    vn1Var.m8021c(l41Var, "fiam_impression", z);
                }
                Iterator it = vn1Var.f13473f.f12301e.values().iterator();
                if (it.hasNext()) {
                    throw hl0.m3739d(it);
                }
                return;
            case 1:
                final vn1 vn1Var2 = (vn1) na0Var.f8325g;
                final l41 l41Var2 = (l41) na0Var.f8327i;
                vn1Var2.getClass();
                if (!l41Var2.f7060b.f14484d) {
                    Task taskM5106c = ((ln0) vn1Var2.f13470c).m5106c();
                    Executor executor = vn1Var2.f13474g;
                    final char c2 = c == true ? 1 : 0;
                    taskM5106c.addOnSuccessListener(executor, new OnSuccessListener() { // from class: tn1
                        @Override // com.google.android.gms.tasks.OnSuccessListener
                        public final void onSuccess(Object obj) {
                            int i4 = c2;
                            l41 l41Var3 = l41Var2;
                            vn1 vn1Var3 = vn1Var2;
                            String str = (String) obj;
                            switch (i4) {
                                case 0:
                                    ij1 ij1Var = vn1Var3.f13468a;
                                    C0729pl c0729plM8020a = vn1Var3.m8020a(l41Var3, str);
                                    c0729plM8020a.m3527d();
                                    C0767ql.m6784u((C0767ql) c0729plM8020a.f4710b, ih0.IMPRESSION_EVENT_TYPE);
                                    ij1Var.m4114e(((C0767ql) c0729plM8020a.m3525b()).m6880d());
                                    break;
                                default:
                                    ij1 ij1Var2 = vn1Var3.f13468a;
                                    C0729pl c0729plM8020a2 = vn1Var3.m8020a(l41Var3, str);
                                    c0729plM8020a2.m3527d();
                                    C0767ql.m6784u((C0767ql) c0729plM8020a2.f4710b, ih0.CLICK_EVENT_TYPE);
                                    ij1Var2.m4114e(((C0767ql) c0729plM8020a2.m3525b()).m6880d());
                                    break;
                            }
                        }
                    });
                    vn1Var2.m8021c(l41Var2, "fiam_action", true);
                }
                Iterator it2 = vn1Var2.f13473f.f12298b.values().iterator();
                if (it2.hasNext()) {
                    throw hl0.m3739d(it2);
                }
                return;
            default:
                na0Var.f8319a = true;
                return;
        }
    }

    public /* synthetic */ ma0(na0 na0Var, int i) {
        this.f7669a = i;
        this.f7670b = na0Var;
    }
}
