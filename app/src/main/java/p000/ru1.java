package p000;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class ru1 {

    /* JADX INFO: renamed from: b */
    public int f11679b;

    /* JADX INFO: renamed from: c */
    public o51 f11680c;

    /* JADX INFO: renamed from: e */
    public final C0980wb f11682e;

    /* JADX INFO: renamed from: f */
    public final ij1 f11683f;

    /* JADX INFO: renamed from: a */
    public int f11678a = 1;

    /* JADX INFO: renamed from: d */
    public boolean f11681d = true;

    public ru1(C0980wb c0980wb, ij1 ij1Var) {
        this.f11682e = c0980wb;
        this.f11683f = ij1Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m7089a(String str) {
        String strM3742g = hl0.m3742g("Could not reach Cloud Firestore backend. ", str, "\nThis typically indicates that your device does not have a healthy Internet connection at the moment. The client will operate in offline mode until it is able to successfully connect to the backend.");
        if (!this.f11681d) {
            xx0.m8677e(1, "OnlineStateTracker", "%s", strM3742g);
        } else {
            xx0.m8677e(2, "OnlineStateTracker", "%s", strM3742g);
            this.f11681d = false;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m7090b(int i) {
        sy2 sy2Var;
        if (i != this.f11678a) {
            this.f11678a = i;
            pn2 pn2VarM5608b = ((C0640ne) ((ja2) this.f11683f.f5621b).f6097b).m5608b();
            pn2VarM5608b.m6516a("handleOnlineStateChange");
            ArrayList arrayList = new ArrayList();
            Iterator it = pn2VarM5608b.f10401c.entrySet().iterator();
            while (true) {
                int i2 = 0;
                if (!it.hasNext()) {
                    break;
                }
                oy2 oy2Var = ((u22) ((Map.Entry) it.next()).getValue()).f12623c;
                Object obj = null;
                if (oy2Var.f10025c && i == 3) {
                    oy2Var.f10025c = false;
                    sy2Var = oy2Var.m6367a(new y90(oy2Var.f10026d, new xb0(0), oy2Var.f10029g, false), null, false);
                } else {
                    sy2Var = new sy2(i2, obj, Collections.EMPTY_LIST);
                }
                iw2.m4271v(((List) sy2Var.f12165c).isEmpty(), "OnlineState should not affect limbo documents.", new Object[0]);
                g03 g03Var = (g03) sy2Var.f12164b;
                if (g03Var != null) {
                    arrayList.add(g03Var);
                }
            }
            pn2VarM5608b.f10411m.m7064d(arrayList);
            rn1 rn1Var = pn2VarM5608b.f10411m;
            rn1Var.f11606b = i;
            Iterator it2 = ((HashMap) rn1Var.f11608d).values().iterator();
            boolean z = false;
            while (it2.hasNext()) {
                ArrayList arrayList2 = ((fh0) it2.next()).f3949a;
                int size = arrayList2.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj2 = arrayList2.get(i3);
                    i3++;
                    l22 l22Var = (l22) obj2;
                    l22Var.f7040e = i;
                    g03 g03Var2 = l22Var.f7041f;
                    if (g03Var2 != null && !l22Var.f7039d && l22Var.m4952d(g03Var2, i)) {
                        l22Var.m4951c(l22Var.f7041f);
                        z = true;
                    }
                }
            }
            if (z) {
                rn1Var.m7065e();
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m7091c(int i) {
        o51 o51Var = this.f11680c;
        if (o51Var != null) {
            o51Var.m5795q();
            this.f11680c = null;
        }
        this.f11679b = 0;
        if (i == 2) {
            this.f11681d = false;
        }
        m7090b(i);
    }
}
