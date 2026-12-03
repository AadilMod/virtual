package p000;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class vd2 extends e52 {

    /* JADX INFO: renamed from: a */
    public wz2 f13314a;

    /* JADX INFO: renamed from: b */
    public final ViewPager2 f13315b;

    /* JADX INFO: renamed from: c */
    public final c03 f13316c;

    /* JADX INFO: renamed from: d */
    public final LinearLayoutManager f13317d;

    /* JADX INFO: renamed from: e */
    public int f13318e;

    /* JADX INFO: renamed from: f */
    public int f13319f;

    /* JADX INFO: renamed from: g */
    public final ud2 f13320g;

    /* JADX INFO: renamed from: h */
    public int f13321h;

    /* JADX INFO: renamed from: i */
    public int f13322i;

    /* JADX INFO: renamed from: j */
    public boolean f13323j;

    /* JADX INFO: renamed from: k */
    public boolean f13324k;

    /* JADX INFO: renamed from: l */
    public boolean f13325l;

    public vd2(ViewPager2 viewPager2) {
        this.f13315b = viewPager2;
        c03 c03Var = viewPager2.f870p;
        this.f13316c = c03Var;
        this.f13317d = (LinearLayoutManager) c03Var.getLayoutManager();
        this.f13320g = new ud2();
        m7976d();
    }

    @Override // p000.e52
    /* JADX INFO: renamed from: a */
    public final void mo2593a(int i) {
        wz2 wz2Var;
        wz2 wz2Var2;
        int i2 = this.f13318e;
        if (!(i2 == 1 && this.f13319f == 1) && i == 1) {
            this.f13318e = 1;
            int i3 = this.f13322i;
            if (i3 != -1) {
                this.f13321h = i3;
                this.f13322i = -1;
            } else if (this.f13321h == -1) {
                LinearLayoutManager linearLayoutManager = this.f13317d;
                View viewM461O0 = linearLayoutManager.m461O0(0, linearLayoutManager.m960v(), false);
                this.f13321h = viewM461O0 != null ? b52.m930H(viewM461O0) : -1;
            }
            m7975c(1);
            return;
        }
        if ((i2 == 1 || i2 == 4) && i == 2) {
            if (this.f13324k) {
                m7975c(2);
                this.f13323j = true;
                return;
            }
            return;
        }
        ud2 ud2Var = this.f13320g;
        if ((i2 == 1 || i2 == 4) && i == 0) {
            m7977e();
            if (!this.f13324k) {
                int i4 = ud2Var.f12749a;
                if (i4 != -1 && (wz2Var2 = this.f13314a) != null) {
                    wz2Var2.mo7817b(i4, 0.0f, 0);
                }
            } else if (ud2Var.f12751c == 0) {
                int i5 = this.f13321h;
                int i6 = ud2Var.f12749a;
                if (i5 != i6 && (wz2Var = this.f13314a) != null) {
                    wz2Var.mo7621c(i6);
                }
            }
            m7975c(0);
            m7976d();
        }
        if (this.f13318e == 2 && i == 0 && this.f13325l) {
            m7977e();
            if (ud2Var.f12751c == 0) {
                int i7 = this.f13322i;
                int i8 = ud2Var.f12749a;
                if (i7 != i8) {
                    if (i8 == -1) {
                        i8 = 0;
                    }
                    wz2 wz2Var3 = this.f13314a;
                    if (wz2Var3 != null) {
                        wz2Var3.mo7621c(i8);
                    }
                }
                m7975c(0);
                m7976d();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0028  */
    /* JADX WARN: Code duplicated, block: B:17:0x002c  */
    @Override // p000.e52
    /* JADX INFO: renamed from: b */
    public final void mo2594b(RecyclerView recyclerView, int i, int i2) {
        int i3;
        wz2 wz2Var;
        this.f13324k = true;
        m7977e();
        boolean z = this.f13323j;
        ud2 ud2Var = this.f13320g;
        if (z) {
            this.f13323j = false;
            if (i2 <= 0) {
                if (i2 == 0) {
                    if ((i < 0) == (this.f13315b.f867m.m939C() == 1)) {
                        if (ud2Var.f12751c != 0) {
                            i3 = ud2Var.f12749a + 1;
                        }
                    }
                }
                i3 = ud2Var.f12749a;
            } else if (ud2Var.f12751c != 0) {
                i3 = ud2Var.f12749a + 1;
            } else {
                i3 = ud2Var.f12749a;
            }
            this.f13322i = i3;
            if (this.f13321h != i3 && (wz2Var = this.f13314a) != null) {
                wz2Var.mo7621c(i3);
            }
        } else if (this.f13318e == 0) {
            int i4 = ud2Var.f12749a;
            if (i4 == -1) {
                i4 = 0;
            }
            wz2 wz2Var2 = this.f13314a;
            if (wz2Var2 != null) {
                wz2Var2.mo7621c(i4);
            }
        }
        int i5 = ud2Var.f12749a;
        if (i5 == -1) {
            i5 = 0;
        }
        float f = ud2Var.f12750b;
        int i6 = ud2Var.f12751c;
        wz2 wz2Var3 = this.f13314a;
        if (wz2Var3 != null) {
            wz2Var3.mo7817b(i5, f, i6);
        }
        int i7 = ud2Var.f12749a;
        int i8 = this.f13322i;
        if ((i7 == i8 || i8 == -1) && ud2Var.f12751c == 0 && this.f13319f != 1) {
            m7975c(0);
            m7976d();
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m7975c(int i) {
        if ((this.f13318e == 3 && this.f13319f == 0) || this.f13319f == i) {
            return;
        }
        this.f13319f = i;
        wz2 wz2Var = this.f13314a;
        if (wz2Var != null) {
            wz2Var.mo7816a(i);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m7976d() {
        this.f13318e = 0;
        this.f13319f = 0;
        ud2 ud2Var = this.f13320g;
        ud2Var.f12749a = -1;
        ud2Var.f12750b = 0.0f;
        ud2Var.f12751c = 0;
        this.f13321h = -1;
        this.f13322i = -1;
        this.f13323j = false;
        this.f13324k = false;
        this.f13325l = false;
    }

    /* JADX WARN: Code duplicated, block: B:65:0x013c  */
    /* JADX WARN: Code duplicated, block: B:69:0x0148  */
    /* JADX WARN: Code duplicated, block: B:71:0x0152 A[LOOP:2: B:68:0x0146->B:71:0x0152, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:86:0x0155 A[SYNTHETIC] */
    /* JADX INFO: renamed from: e */
    public final void m7977e() {
        int top;
        int iM960v;
        int top2;
        int i;
        int bottom;
        int i2;
        LinearLayoutManager linearLayoutManager = this.f13317d;
        View viewM461O0 = linearLayoutManager.m461O0(0, linearLayoutManager.m960v(), false);
        int iM930H = viewM461O0 == null ? -1 : b52.m930H(viewM461O0);
        ud2 ud2Var = this.f13320g;
        ud2Var.f12749a = iM930H;
        if (iM930H == -1) {
            ud2Var.f12749a = -1;
            ud2Var.f12750b = 0.0f;
            ud2Var.f12751c = 0;
            return;
        }
        View viewMo487q = linearLayoutManager.mo487q(iM930H);
        if (viewMo487q == null) {
            ud2Var.f12749a = -1;
            ud2Var.f12750b = 0.0f;
            ud2Var.f12751c = 0;
            return;
        }
        int i3 = ((c52) viewMo487q.getLayoutParams()).f1573b.left;
        int i4 = ((c52) viewMo487q.getLayoutParams()).f1573b.right;
        int i5 = ((c52) viewMo487q.getLayoutParams()).f1573b.top;
        int i6 = ((c52) viewMo487q.getLayoutParams()).f1573b.bottom;
        ViewGroup.LayoutParams layoutParams = viewMo487q.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            i3 += marginLayoutParams.leftMargin;
            i4 += marginLayoutParams.rightMargin;
            i5 += marginLayoutParams.topMargin;
            i6 += marginLayoutParams.bottomMargin;
        }
        int height = viewMo487q.getHeight() + i5 + i6;
        int width = viewMo487q.getWidth() + i3 + i4;
        int i7 = linearLayoutManager.f713p;
        c03 c03Var = this.f13316c;
        if (i7 == 0) {
            top = (viewMo487q.getLeft() - i3) - c03Var.getPaddingLeft();
            if (this.f13315b.f867m.m939C() == 1) {
                top = -top;
            }
            height = width;
        } else {
            top = (viewMo487q.getTop() - i5) - c03Var.getPaddingTop();
        }
        int i8 = -top;
        ud2Var.f12751c = i8;
        if (i8 >= 0) {
            ud2Var.f12750b = height != 0 ? i8 / height : 0.0f;
            return;
        }
        int iM960v2 = linearLayoutManager.m960v();
        if (iM960v2 != 0) {
            boolean z = linearLayoutManager.f713p == 0;
            int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, iM960v2, 2);
            for (int i9 = 0; i9 < iM960v2; i9++) {
                View viewM959u = linearLayoutManager.m959u(i9);
                if (viewM959u == null) {
                    C0933v1.m7860g("null view contained in the view hierarchy");
                    return;
                }
                ViewGroup.LayoutParams layoutParams2 = viewM959u.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : C0900u5.f12648a;
                int[] iArr2 = iArr[i9];
                if (z) {
                    top2 = viewM959u.getLeft();
                    i = marginLayoutParams2.leftMargin;
                } else {
                    top2 = viewM959u.getTop();
                    i = marginLayoutParams2.topMargin;
                }
                iArr2[0] = top2 - i;
                int[] iArr3 = iArr[i9];
                if (z) {
                    bottom = viewM959u.getRight();
                    i2 = marginLayoutParams2.rightMargin;
                } else {
                    bottom = viewM959u.getBottom();
                    i2 = marginLayoutParams2.bottomMargin;
                }
                iArr3[1] = bottom + i2;
            }
            Arrays.sort(iArr, new kj2(1));
            int i10 = 1;
            while (true) {
                if (i10 >= iM960v2) {
                    int[] iArr4 = iArr[0];
                    int i11 = iArr4[1];
                    int i12 = iArr4[0];
                    int i13 = i11 - i12;
                    if (i12 <= 0 && iArr[iM960v2 - 1][1] >= i13) {
                        if (linearLayoutManager.m960v() <= 1) {
                        }
                    }
                } else if (iArr[i10 - 1][1] == iArr[i10][0]) {
                    i10++;
                }
                iM960v = linearLayoutManager.m960v();
                for (int i14 = 0; i14 < iM960v; i14++) {
                    if (!C0900u5.m7641a(linearLayoutManager.m959u(i14))) {
                        C0933v1.m7860g("Page(s) contain a ViewGroup with a LayoutTransition (or animateLayoutChanges=\"true\"), which interferes with the scrolling animation. Make sure to call getLayoutTransition().setAnimateParentHierarchy(false) on all ViewGroups with a LayoutTransition before an animation is started.");
                        return;
                    }
                }
            }
        } else if (linearLayoutManager.m960v() <= 1) {
            iM960v = linearLayoutManager.m960v();
            while (i14 < iM960v) {
                if (!C0900u5.m7641a(linearLayoutManager.m959u(i14))) {
                    C0933v1.m7860g("Page(s) contain a ViewGroup with a LayoutTransition (or animateLayoutChanges=\"true\"), which interferes with the scrolling animation. Make sure to call getLayoutTransition().setAnimateParentHierarchy(false) on all ViewGroups with a LayoutTransition before an animation is started.");
                    return;
                }
            }
        }
        Locale locale = Locale.US;
        C0933v1.m7860g(hl0.m3740e(ud2Var.f12751c, "Page can only be offset by a positive amount, not by "));
    }
}
