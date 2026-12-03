package p000;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class k70 implements h70 {

    /* JADX INFO: renamed from: d */
    public final s13 f6648d;

    /* JADX INFO: renamed from: f */
    public int f6650f;

    /* JADX INFO: renamed from: g */
    public int f6651g;

    /* JADX INFO: renamed from: a */
    public s13 f6645a = null;

    /* JADX INFO: renamed from: b */
    public boolean f6646b = false;

    /* JADX INFO: renamed from: c */
    public boolean f6647c = false;

    /* JADX INFO: renamed from: e */
    public int f6649e = 1;

    /* JADX INFO: renamed from: h */
    public int f6652h = 1;

    /* JADX INFO: renamed from: i */
    public k90 f6653i = null;

    /* JADX INFO: renamed from: j */
    public boolean f6654j = false;

    /* JADX INFO: renamed from: k */
    public final ArrayList f6655k = new ArrayList();

    /* JADX INFO: renamed from: l */
    public final ArrayList f6656l = new ArrayList();

    public k70(s13 s13Var) {
        this.f6648d = s13Var;
    }

    @Override // p000.h70
    /* JADX INFO: renamed from: a */
    public final void mo7a(h70 h70Var) {
        ArrayList arrayList = this.f6656l;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (!((k70) obj).f6654j) {
                return;
            }
        }
        this.f6647c = true;
        s13 s13Var = this.f6645a;
        if (s13Var != null) {
            s13Var.mo7a(this);
        }
        if (this.f6646b) {
            this.f6648d.mo7a(this);
            return;
        }
        int size2 = arrayList.size();
        k70 k70Var = null;
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList.get(i3);
            i3++;
            k70 k70Var2 = (k70) obj2;
            if (!(k70Var2 instanceof k90)) {
                i++;
                k70Var = k70Var2;
            }
        }
        if (k70Var != null && i == 1 && k70Var.f6654j) {
            k90 k90Var = this.f6653i;
            if (k90Var != null) {
                if (!k90Var.f6654j) {
                    return;
                } else {
                    this.f6650f = this.f6652h * k90Var.f6651g;
                }
            }
            mo4699d(k70Var.f6651g + this.f6650f);
        }
        s13 s13Var2 = this.f6645a;
        if (s13Var2 != null) {
            s13Var2.mo7a(this);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m4697b(s13 s13Var) {
        this.f6655k.add(s13Var);
        if (this.f6654j) {
            s13Var.mo7a(s13Var);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m4698c() {
        this.f6656l.clear();
        this.f6655k.clear();
        this.f6654j = false;
        this.f6651g = 0;
        this.f6647c = false;
        this.f6646b = false;
    }

    /* JADX INFO: renamed from: d */
    public void mo4699d(int i) {
        if (this.f6654j) {
            return;
        }
        this.f6654j = true;
        this.f6651g = i;
        ArrayList arrayList = this.f6655k;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            h70 h70Var = (h70) obj;
            h70Var.mo7a(h70Var);
        }
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(this.f6648d.f11766b.f13601g0);
        sb.append(":");
        switch (this.f6649e) {
            case 1:
                str = "UNKNOWN";
                break;
            case 2:
                str = "HORIZONTAL_DIMENSION";
                break;
            case 3:
                str = "VERTICAL_DIMENSION";
                break;
            case 4:
                str = "LEFT";
                break;
            case 5:
                str = "RIGHT";
                break;
            case 6:
                str = "TOP";
                break;
            case 7:
                str = "BOTTOM";
                break;
            case 8:
                str = "BASELINE";
                break;
            default:
                str = "null";
                break;
        }
        sb.append(str);
        sb.append("(");
        sb.append(this.f6654j ? Integer.valueOf(this.f6651g) : "unresolved");
        sb.append(") <t=");
        sb.append(this.f6656l.size());
        sb.append(":d=");
        sb.append(this.f6655k.size());
        sb.append(">");
        return sb.toString();
    }
}
