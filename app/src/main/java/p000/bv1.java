package p000;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public final class bv1 extends ge0 {

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f1467d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bv1(b52 b52Var, int i) {
        super(b52Var);
        this.f1467d = i;
    }

    @Override // p000.ge0
    /* JADX INFO: renamed from: b */
    public final int mo1209b(View view) {
        int right;
        int i;
        int i2 = this.f1467d;
        Object obj = this.f4455b;
        switch (i2) {
            case 0:
                c52 c52Var = (c52) view.getLayoutParams();
                ((b52) obj).getClass();
                right = view.getRight() + ((c52) view.getLayoutParams()).f1573b.right;
                i = ((ViewGroup.MarginLayoutParams) c52Var).rightMargin;
                break;
            default:
                c52 c52Var2 = (c52) view.getLayoutParams();
                ((b52) obj).getClass();
                right = view.getBottom() + ((c52) view.getLayoutParams()).f1573b.bottom;
                i = ((ViewGroup.MarginLayoutParams) c52Var2).bottomMargin;
                break;
        }
        return right + i;
    }

    @Override // p000.ge0
    /* JADX INFO: renamed from: c */
    public final int mo1210c(View view) {
        int iM929A;
        int i;
        int i2 = this.f1467d;
        Object obj = this.f4455b;
        switch (i2) {
            case 0:
                c52 c52Var = (c52) view.getLayoutParams();
                ((b52) obj).getClass();
                iM929A = b52.m929A(view) + ((ViewGroup.MarginLayoutParams) c52Var).leftMargin;
                i = ((ViewGroup.MarginLayoutParams) c52Var).rightMargin;
                break;
            default:
                c52 c52Var2 = (c52) view.getLayoutParams();
                ((b52) obj).getClass();
                iM929A = b52.m936z(view) + ((ViewGroup.MarginLayoutParams) c52Var2).topMargin;
                i = ((ViewGroup.MarginLayoutParams) c52Var2).bottomMargin;
                break;
        }
        return iM929A + i;
    }

    @Override // p000.ge0
    /* JADX INFO: renamed from: d */
    public final int mo1211d(View view) {
        int iM936z;
        int i;
        int i2 = this.f1467d;
        Object obj = this.f4455b;
        switch (i2) {
            case 0:
                c52 c52Var = (c52) view.getLayoutParams();
                ((b52) obj).getClass();
                iM936z = b52.m936z(view) + ((ViewGroup.MarginLayoutParams) c52Var).topMargin;
                i = ((ViewGroup.MarginLayoutParams) c52Var).bottomMargin;
                break;
            default:
                c52 c52Var2 = (c52) view.getLayoutParams();
                ((b52) obj).getClass();
                iM936z = b52.m929A(view) + ((ViewGroup.MarginLayoutParams) c52Var2).leftMargin;
                i = ((ViewGroup.MarginLayoutParams) c52Var2).rightMargin;
                break;
        }
        return iM936z + i;
    }

    @Override // p000.ge0
    /* JADX INFO: renamed from: e */
    public final int mo1212e(View view) {
        int left;
        int i;
        int i2 = this.f1467d;
        Object obj = this.f4455b;
        switch (i2) {
            case 0:
                c52 c52Var = (c52) view.getLayoutParams();
                ((b52) obj).getClass();
                left = view.getLeft() - ((c52) view.getLayoutParams()).f1573b.left;
                i = ((ViewGroup.MarginLayoutParams) c52Var).leftMargin;
                break;
            default:
                c52 c52Var2 = (c52) view.getLayoutParams();
                ((b52) obj).getClass();
                left = view.getTop() - ((c52) view.getLayoutParams()).f1573b.top;
                i = ((ViewGroup.MarginLayoutParams) c52Var2).topMargin;
                break;
        }
        return left - i;
    }

    @Override // p000.ge0
    /* JADX INFO: renamed from: f */
    public final int mo1213f() {
        switch (this.f1467d) {
            case 0:
                return ((b52) this.f4455b).f1167n;
            default:
                return ((b52) this.f4455b).f1168o;
        }
    }

    @Override // p000.ge0
    /* JADX INFO: renamed from: g */
    public final int mo1214g() {
        int i;
        int iM942F;
        int i2 = this.f1467d;
        Object obj = this.f4455b;
        switch (i2) {
            case 0:
                b52 b52Var = (b52) obj;
                i = b52Var.f1167n;
                iM942F = b52Var.m942F();
                break;
            default:
                b52 b52Var2 = (b52) obj;
                i = b52Var2.f1168o;
                iM942F = b52Var2.m940D();
                break;
        }
        return i - iM942F;
    }

    @Override // p000.ge0
    /* JADX INFO: renamed from: h */
    public final int mo1215h() {
        switch (this.f1467d) {
            case 0:
                return ((b52) this.f4455b).m942F();
            default:
                return ((b52) this.f4455b).m940D();
        }
    }

    @Override // p000.ge0
    /* JADX INFO: renamed from: i */
    public final int mo1216i() {
        switch (this.f1467d) {
            case 0:
                return ((b52) this.f4455b).f1165l;
            default:
                return ((b52) this.f4455b).f1166m;
        }
    }

    @Override // p000.ge0
    /* JADX INFO: renamed from: j */
    public final int mo1217j() {
        switch (this.f1467d) {
            case 0:
                return ((b52) this.f4455b).f1166m;
            default:
                return ((b52) this.f4455b).f1165l;
        }
    }

    @Override // p000.ge0
    /* JADX INFO: renamed from: k */
    public final int mo1218k() {
        switch (this.f1467d) {
            case 0:
                return ((b52) this.f4455b).m941E();
            default:
                return ((b52) this.f4455b).m943G();
        }
    }

    @Override // p000.ge0
    /* JADX INFO: renamed from: l */
    public final int mo1219l() {
        int iM941E;
        int iM942F;
        int i = this.f1467d;
        Object obj = this.f4455b;
        switch (i) {
            case 0:
                b52 b52Var = (b52) obj;
                iM941E = b52Var.f1167n - b52Var.m941E();
                iM942F = b52Var.m942F();
                break;
            default:
                b52 b52Var2 = (b52) obj;
                iM941E = b52Var2.f1168o - b52Var2.m943G();
                iM942F = b52Var2.m940D();
                break;
        }
        return iM941E - iM942F;
    }

    @Override // p000.ge0
    /* JADX INFO: renamed from: m */
    public final int mo1220m(View view) {
        int i = this.f1467d;
        Object obj = this.f4456c;
        Object obj2 = this.f4455b;
        switch (i) {
            case 0:
                Rect rect = (Rect) obj;
                ((b52) obj2).m944K(view, rect);
                return rect.right;
            default:
                Rect rect2 = (Rect) obj;
                ((b52) obj2).m944K(view, rect2);
                return rect2.bottom;
        }
    }

    @Override // p000.ge0
    /* JADX INFO: renamed from: n */
    public final int mo1221n(View view) {
        int i = this.f1467d;
        Object obj = this.f4456c;
        Object obj2 = this.f4455b;
        switch (i) {
            case 0:
                Rect rect = (Rect) obj;
                ((b52) obj2).m944K(view, rect);
                return rect.left;
            default:
                Rect rect2 = (Rect) obj;
                ((b52) obj2).m944K(view, rect2);
                return rect2.top;
        }
    }

    @Override // p000.ge0
    /* JADX INFO: renamed from: o */
    public final void mo1222o(int i) {
        switch (this.f1467d) {
            case 0:
                ((b52) this.f4455b).mo557O(i);
                break;
            default:
                ((b52) this.f4455b).mo559P(i);
                break;
        }
    }
}
