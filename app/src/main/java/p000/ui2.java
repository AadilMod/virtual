package p000;

import android.view.View;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class ui2 {

    /* JADX INFO: renamed from: a */
    public int f12812a;

    /* JADX INFO: renamed from: b */
    public int f12813b;

    /* JADX INFO: renamed from: c */
    public final hs0 f12814c;

    /* JADX INFO: renamed from: d */
    public final ArrayList f12815d;

    /* JADX INFO: renamed from: e */
    public final LinkedHashSet f12816e;

    /* JADX INFO: renamed from: f */
    public boolean f12817f;

    /* JADX INFO: renamed from: g */
    public boolean f12818g;

    /* JADX INFO: renamed from: h */
    public final ht0 f12819h;

    public ui2(int i, int i2, ht0 ht0Var, C0537km c0537km) {
        if (i == 0 || i2 == 0) {
            throw null;
        }
        hs0 hs0Var = ht0Var.f5218c;
        hs0Var.getClass();
        if (i == 0 || i2 == 0) {
            throw null;
        }
        hs0Var.getClass();
        this.f12812a = i;
        this.f12813b = i2;
        this.f12814c = hs0Var;
        this.f12815d = new ArrayList();
        this.f12816e = new LinkedHashSet();
        c0537km.m4800a(new ij1(this, 10));
        this.f12819h = ht0Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m7726a() {
        LinkedHashSet linkedHashSet = this.f12816e;
        if (this.f12817f) {
            return;
        }
        this.f12817f = true;
        if (linkedHashSet.isEmpty()) {
            m7727b();
            return;
        }
        for (C0537km c0537km : new LinkedHashSet(linkedHashSet)) {
            synchronized (c0537km) {
                try {
                    if (!c0537km.f6841a) {
                        c0537km.f6841a = true;
                        c0537km.f6843c = true;
                        InterfaceC0500jm interfaceC0500jm = c0537km.f6842b;
                        if (interfaceC0500jm != null) {
                            try {
                                interfaceC0500jm.onCancel();
                            } catch (Throwable th) {
                                synchronized (c0537km) {
                                    c0537km.f6843c = false;
                                    c0537km.notifyAll();
                                    throw th;
                                }
                            }
                        }
                        synchronized (c0537km) {
                            c0537km.f6843c = false;
                            c0537km.notifyAll();
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m7727b() {
        if (!this.f12818g) {
            if (at0.m668F(2)) {
                toString();
            }
            this.f12818g = true;
            ArrayList arrayList = this.f12815d;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((Runnable) obj).run();
            }
        }
        this.f12819h.m3875k();
    }

    /* JADX INFO: renamed from: c */
    public final void m7728c(int i, int i2) {
        if (i == 0 || i2 == 0) {
            throw null;
        }
        int iM5079t = li2.m5079t(i2);
        hs0 hs0Var = this.f12814c;
        if (iM5079t == 0) {
            if (this.f12812a != 1) {
                if (at0.m668F(2)) {
                    Objects.toString(hs0Var);
                    if (i != 1 && i != 2 && i != 3 && i != 4) {
                        throw null;
                    }
                }
                this.f12812a = i;
                return;
            }
            return;
        }
        if (iM5079t != 1) {
            if (iM5079t != 2) {
                return;
            }
            if (at0.m668F(2)) {
                Objects.toString(hs0Var);
            }
            this.f12812a = 1;
            this.f12813b = 3;
            return;
        }
        if (this.f12812a == 1) {
            if (at0.m668F(2)) {
                Objects.toString(hs0Var);
            }
            this.f12812a = 2;
            this.f12813b = 2;
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m7729d() {
        int i = this.f12813b;
        ht0 ht0Var = this.f12819h;
        if (i != 2) {
            if (i == 3) {
                hs0 hs0Var = ht0Var.f5218c;
                hs0Var.getClass();
                View viewM3842S = hs0Var.m3842S();
                if (at0.m668F(2)) {
                    Objects.toString(viewM3842S.findFocus());
                    viewM3842S.toString();
                    hs0Var.toString();
                }
                viewM3842S.clearFocus();
                return;
            }
            return;
        }
        hs0 hs0Var2 = ht0Var.f5218c;
        hs0Var2.getClass();
        View viewFindFocus = hs0Var2.f5168N.findFocus();
        if (viewFindFocus != null) {
            hs0Var2.m3851l().f4200k = viewFindFocus;
            if (at0.m668F(2)) {
                viewFindFocus.toString();
                hs0Var2.toString();
            }
        }
        View viewM3842S2 = this.f12814c.m3842S();
        if (viewM3842S2.getParent() == null) {
            ht0Var.m3866b();
            viewM3842S2.setAlpha(0.0f);
        }
        if (viewM3842S2.getAlpha() == 0.0f && viewM3842S2.getVisibility() == 0) {
            viewM3842S2.setVisibility(4);
        }
        fs0 fs0Var = hs0Var2.f5171Q;
        viewM3842S2.setAlpha(fs0Var == null ? 1.0f : fs0Var.f4199j);
    }

    public final String toString() {
        String str;
        StringBuilder sbM5073n = li2.m5073n("Operation {", Integer.toHexString(System.identityHashCode(this)), "} {finalState = ");
        int i = this.f12812a;
        String str2 = "null";
        if (i == 1) {
            str = "REMOVED";
        } else if (i == 2) {
            str = "VISIBLE";
        } else if (i != 3) {
            str = i != 4 ? "null" : "INVISIBLE";
        } else {
            str = "GONE";
        }
        sbM5073n.append(str);
        sbM5073n.append(" lifecycleImpact = ");
        int i2 = this.f12813b;
        if (i2 == 1) {
            str2 = "NONE";
        } else if (i2 == 2) {
            str2 = "ADDING";
        } else if (i2 == 3) {
            str2 = "REMOVING";
        }
        sbM5073n.append(str2);
        sbM5073n.append(" fragment = ");
        sbM5073n.append(this.f12814c);
        sbM5073n.append('}');
        return sbM5073n.toString();
    }
}
