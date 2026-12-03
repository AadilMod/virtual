package p000;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class co0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1775a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C0463il f1776b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ l22 f1777c;

    public /* synthetic */ co0(C0463il c0463il, l22 l22Var, int i) {
        this.f1775a = i;
        this.f1776b = c0463il;
        this.f1777c = l22Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        int i = this.f1775a;
        int i2 = 3;
        l22 l22Var = this.f1777c;
        C0463il c0463il = this.f1776b;
        switch (i) {
            case 0:
                rn1 rn1Var = (rn1) c0463il.f5649g;
                pn2 pn2Var = (pn2) rn1Var.f11607c;
                o22 o22Var = l22Var.f7036a;
                HashMap map = (HashMap) rn1Var.f11608d;
                fh0 fh0Var = (fh0) map.get(o22Var);
                if (fh0Var != null) {
                    ArrayList arrayList = fh0Var.f3949a;
                    arrayList.remove(l22Var);
                    if (arrayList.isEmpty()) {
                        i2 = l22Var.m4949a() ? 1 : 2;
                    } else {
                        int size = arrayList.size();
                        int i3 = 0;
                        while (true) {
                            if (i3 < size) {
                                Object obj = arrayList.get(i3);
                                i3++;
                                if (((l22) obj).m4949a()) {
                                }
                            } else if (!l22Var.m4949a()) {
                            }
                            i2 = 4;
                        }
                    }
                    int iM5079t = li2.m5079t(i2);
                    if (iM5079t == 0) {
                        map.remove(o22Var);
                        pn2Var.m6525k(o22Var, true);
                        break;
                    } else if (iM5079t == 1) {
                        map.remove(o22Var);
                        pn2Var.m6525k(o22Var, false);
                        break;
                    } else if (iM5079t == 2) {
                        pn2Var.m6516a("stopListeningToRemoteStore");
                        u22 u22Var = (u22) pn2Var.f10401c.get(o22Var);
                        iw2.m4271v(u22Var != null, "Trying to stop listening to a query not found", new Object[0]);
                        int i4 = u22Var.f12622b;
                        List list = (List) pn2Var.f10402d.get(Integer.valueOf(i4));
                        list.remove(o22Var);
                        if (list.isEmpty()) {
                            pn2Var.f10400b.m5599p(i4);
                        }
                        break;
                    }
                }
                break;
            default:
                rn1 rn1Var2 = (rn1) c0463il.f5649g;
                pn2 pn2Var2 = (pn2) rn1Var2.f11607c;
                o22 o22Var2 = l22Var.f7036a;
                HashMap map2 = (HashMap) rn1Var2.f11608d;
                fh0 fh0Var2 = (fh0) map2.get(o22Var2);
                if (fh0Var2 == null) {
                    fh0Var2 = new fh0();
                    map2.put(o22Var2, fh0Var2);
                    i2 = l22Var.m4949a() ? 1 : 2;
                } else {
                    ArrayList arrayList2 = fh0Var2.f3949a;
                    int size2 = arrayList2.size();
                    int i5 = 0;
                    while (true) {
                        if (i5 < size2) {
                            Object obj2 = arrayList2.get(i5);
                            i5++;
                            if (((l22) obj2).m4949a()) {
                            }
                        } else if (!l22Var.m4949a()) {
                        }
                        i2 = 4;
                    }
                }
                fh0Var2.f3949a.add(l22Var);
                int i6 = rn1Var2.f11606b;
                l22Var.f7040e = i6;
                g03 g03Var = l22Var.f7041f;
                if (g03Var == null || l22Var.f7039d || !l22Var.m4952d(g03Var, i6)) {
                    z = false;
                } else {
                    l22Var.m4951c(l22Var.f7041f);
                    z = true;
                }
                iw2.m4271v(!z, "onOnlineStateChanged() shouldn't raise an event for brand-new listeners.", new Object[0]);
                g03 g03Var2 = fh0Var2.f3950b;
                if (g03Var2 != null && l22Var.m4950b(g03Var2)) {
                    rn1Var2.m7065e();
                }
                int iM5079t2 = li2.m5079t(i2);
                if (iM5079t2 == 0) {
                    pn2Var2.m6519d(o22Var2, true);
                    break;
                } else if (iM5079t2 == 1) {
                    pn2Var2.m6519d(o22Var2, false);
                    break;
                } else if (iM5079t2 == 2) {
                    pn2Var2.m6516a("listenToRemoteStore");
                    iw2.m4271v(pn2Var2.f10401c.containsKey(o22Var2), "This is the first listen to query: %s", o22Var2);
                    pn2Var2.f10400b.m5589e(pn2Var2.f10399a.m8532b(o22Var2.m5760c()));
                    break;
                }
                break;
        }
    }
}
