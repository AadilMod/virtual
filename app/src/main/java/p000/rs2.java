package p000;

import android.animation.Animator;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowId;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class rs2 implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a */
    public os2 f11663a;

    /* JADX INFO: renamed from: b */
    public ViewGroup f11664b;

    /* JADX WARN: Code duplicated, block: B:101:0x0216  */
    /* JADX WARN: Code duplicated, block: B:102:0x0222  */
    /* JADX WARN: Code duplicated, block: B:106:0x0234  */
    /* JADX WARN: Code duplicated, block: B:133:0x01e0 A[EDGE_INSN: B:133:0x01e0->B:89:0x01e0 BREAK  A[LOOP:1: B:18:0x0084->B:88:0x01d9], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:14:0x004c  */
    /* JADX WARN: Code duplicated, block: B:163:0x0200 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:16:0x0053 A[LOOP:0: B:15:0x0051->B:16:0x0053, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:20:0x0089  */
    /* JADX WARN: Code duplicated, block: B:22:0x008d  */
    /* JADX WARN: Code duplicated, block: B:24:0x0090  */
    /* JADX WARN: Code duplicated, block: B:26:0x0093  */
    /* JADX WARN: Code duplicated, block: B:29:0x009a  */
    /* JADX WARN: Code duplicated, block: B:31:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:44:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:46:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:48:0x010b  */
    /* JADX WARN: Code duplicated, block: B:61:0x014e  */
    /* JADX WARN: Code duplicated, block: B:63:0x015d  */
    /* JADX WARN: Code duplicated, block: B:76:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:78:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:92:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:94:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:99:0x0208  */
    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        ArrayList arrayList;
        int i;
        if2 if2Var;
        if2 if2Var2;
        C0942va c0942va;
        C0942va c0942va2;
        int i2;
        int[] iArr;
        boolean z;
        int i3;
        int i4;
        C0942va c0942vaM6304q;
        int i5;
        Animator animator;
        ms2 ms2Var;
        ws2 ws2Var;
        ws2 ws2Var2;
        int i6;
        boolean z2;
        int i7;
        View view;
        ws2 ws2Var3;
        C0942va c0942va3;
        int i8;
        int i9;
        View view2;
        View view3;
        SparseArray sparseArray;
        int size;
        int i10;
        View view4;
        View view5;
        ig1 ig1Var;
        int iM4092e;
        int i11;
        View view6;
        boolean z3;
        int size2;
        int i12;
        os2 os2Var = this.f11663a;
        ViewGroup viewGroup = this.f11664b;
        viewGroup.getViewTreeObserver().removeOnPreDrawListener(this);
        viewGroup.removeOnAttachStateChangeListener(this);
        boolean z4 = true;
        if (!ss2.f12104c.remove(viewGroup)) {
            return true;
        }
        C0942va c0942vaM7352b = ss2.m7352b();
        ArrayList arrayList2 = (ArrayList) c0942vaM7352b.get(viewGroup);
        if (arrayList2 != null) {
            arrayList = arrayList2.size() > 0 ? new ArrayList(arrayList2) : null;
            arrayList2.add(os2Var);
            os2Var.m6315a(new qs2(this, c0942vaM7352b));
            i = 0;
            os2Var.m6319h(viewGroup, false);
            if (arrayList != null) {
                size2 = arrayList.size();
                i12 = 0;
                while (i12 < size2) {
                    Object obj = arrayList.get(i12);
                    i12++;
                    ((os2) obj).mo6332z(viewGroup);
                }
            }
            os2Var.f9949r = new ArrayList();
            os2Var.f9950s = new ArrayList();
            if2Var = os2Var.f9945n;
            if2Var2 = os2Var.f9946o;
            c0942va = new C0942va((C0942va) if2Var.f5506b);
            c0942va2 = new C0942va((C0942va) if2Var2.f5506b);
            i2 = 0;
            while (true) {
                iArr = os2Var.f9948q;
                if (i2 < iArr.length) {
                    break;
                }
                i6 = iArr[i2];
                if (i6 != z4) {
                    z2 = z4;
                    for (i7 = c0942va.f277c - 1; i7 >= 0; i7--) {
                        view = (View) c0942va.m213g(i7);
                        if (view == null && os2Var.m6328u(view) && (ws2Var3 = (ws2) c0942va2.remove(view)) != null && os2Var.m6328u(ws2Var3.f14035b)) {
                            os2Var.f9949r.add((ws2) c0942va.mo215i(i7));
                            os2Var.f9950s.add(ws2Var3);
                        }
                    }
                } else if (i6 != 2) {
                    z2 = z4;
                    c0942va3 = (C0942va) if2Var.f5509e;
                    C0942va c0942va4 = (C0942va) if2Var2.f5509e;
                    i8 = c0942va3.f277c;
                    for (i9 = 0; i9 < i8; i9++) {
                        view2 = (View) c0942va3.m217k(i9);
                        if (view2 == null && os2Var.m6328u(view2) && (view3 = (View) c0942va4.get(c0942va3.m213g(i9))) != null && os2Var.m6328u(view3)) {
                            ws2 ws2Var4 = (ws2) c0942va.get(view2);
                            ws2 ws2Var5 = (ws2) c0942va2.get(view3);
                            if (ws2Var4 != null && ws2Var5 != null) {
                                os2Var.f9949r.add(ws2Var4);
                                os2Var.f9950s.add(ws2Var5);
                                c0942va.remove(view2);
                                c0942va2.remove(view3);
                            }
                        }
                    }
                } else if (i6 != 3) {
                    if (i6 == 4) {
                        ig1Var = (ig1) if2Var.f5508d;
                        ig1 ig1Var2 = (ig1) if2Var2.f5508d;
                        iM4092e = ig1Var.m4092e();
                        i11 = i;
                        while (i11 < iM4092e) {
                            view6 = (View) ig1Var.m4093f(i11);
                            if (view6 == null && os2Var.m6328u(view6)) {
                                boolean z5 = z4;
                                View view7 = (View) ig1Var2.m4089b(ig1Var.m4090c(i11));
                                if (view7 == null || !os2Var.m6328u(view7)) {
                                    z3 = z5;
                                } else {
                                    ws2 ws2Var6 = (ws2) c0942va.get(view6);
                                    ws2 ws2Var7 = (ws2) c0942va2.get(view7);
                                    if (ws2Var6 == null || ws2Var7 == null) {
                                        z3 = z5;
                                    } else {
                                        z3 = z5;
                                        os2Var.f9949r.add(ws2Var6);
                                        os2Var.f9950s.add(ws2Var7);
                                        c0942va.remove(view6);
                                        c0942va2.remove(view7);
                                    }
                                }
                            } else {
                                z3 = z4;
                            }
                            i11++;
                            z4 = z3;
                        }
                    }
                    z2 = z4;
                } else {
                    z2 = z4;
                    sparseArray = (SparseArray) if2Var.f5507c;
                    SparseArray sparseArray2 = (SparseArray) if2Var2.f5507c;
                    size = sparseArray.size();
                    for (i10 = 0; i10 < size; i10++) {
                        view4 = (View) sparseArray.valueAt(i10);
                        if (view4 == null && os2Var.m6328u(view4) && (view5 = (View) sparseArray2.get(sparseArray.keyAt(i10))) != null && os2Var.m6328u(view5)) {
                            ws2 ws2Var8 = (ws2) c0942va.get(view4);
                            ws2 ws2Var9 = (ws2) c0942va2.get(view5);
                            if (ws2Var8 != null && ws2Var9 != null) {
                                os2Var.f9949r.add(ws2Var8);
                                os2Var.f9950s.add(ws2Var9);
                                c0942va.remove(view4);
                                c0942va2.remove(view5);
                            }
                        }
                    }
                }
                i2++;
                z4 = z2;
                i = 0;
            }
            z = z4;
            for (i3 = 0; i3 < c0942va.f277c; i3++) {
                ws2Var2 = (ws2) c0942va.m217k(i3);
                if (os2Var.m6328u(ws2Var2.f14035b)) {
                    os2Var.f9949r.add(ws2Var2);
                    os2Var.f9950s.add(null);
                }
            }
            for (i4 = 0; i4 < c0942va2.f277c; i4++) {
                ws2Var = (ws2) c0942va2.m217k(i4);
                if (os2Var.m6328u(ws2Var.f14035b)) {
                    os2Var.f9950s.add(ws2Var);
                    os2Var.f9949r.add(null);
                }
            }
            c0942vaM6304q = os2.m6304q();
            int i13 = c0942vaM6304q.f277c;
            WindowId windowId = viewGroup.getWindowId();
            i5 = i13 - 1;
            while (i5 >= 0) {
                animator = (Animator) c0942vaM6304q.m213g(i5);
                if (animator == null && (ms2Var = (ms2) c0942vaM6304q.get(animator)) != null) {
                    os2 os2Var2 = ms2Var.f8011e;
                    View view8 = ms2Var.f8007a;
                    if (view8 != null && windowId.equals(ms2Var.f8010d)) {
                        ws2 ws2Var10 = ms2Var.f8009c;
                        boolean z6 = z;
                        ws2 ws2VarM6327s = os2Var.m6327s(view8, z6);
                        ws2 ws2VarM6325o = os2Var.m6325o(view8, z6);
                        if (ws2VarM6327s == null && ws2VarM6325o == null) {
                            ws2VarM6325o = (ws2) ((C0942va) os2Var.f9946o.f5506b).get(view8);
                        }
                        if ((ws2VarM6327s != null || ws2VarM6325o != null) && os2Var2.mo2270t(ws2Var10, ws2VarM6325o)) {
                            os2Var2.m6326p().getClass();
                            if (animator.isRunning() || animator.isStarted()) {
                                animator.cancel();
                            } else {
                                c0942vaM6304q.remove(animator);
                            }
                        }
                    }
                }
                i5--;
                z = true;
            }
            os2Var.mo6322l(viewGroup, os2Var.f9945n, os2Var.f9946o, os2Var.f9949r, os2Var.f9950s);
            os2Var.mo6306A();
            return true;
        }
        arrayList2 = new ArrayList();
        c0942vaM7352b.put(viewGroup, arrayList2);
        arrayList2.add(os2Var);
        os2Var.m6315a(new qs2(this, c0942vaM7352b));
        i = 0;
        os2Var.m6319h(viewGroup, false);
        if (arrayList != null) {
            size2 = arrayList.size();
            i12 = 0;
            while (i12 < size2) {
                Object obj2 = arrayList.get(i12);
                i12++;
                ((os2) obj2).mo6332z(viewGroup);
            }
        }
        os2Var.f9949r = new ArrayList();
        os2Var.f9950s = new ArrayList();
        if2Var = os2Var.f9945n;
        if2Var2 = os2Var.f9946o;
        c0942va = new C0942va((C0942va) if2Var.f5506b);
        c0942va2 = new C0942va((C0942va) if2Var2.f5506b);
        i2 = 0;
        while (true) {
            iArr = os2Var.f9948q;
            if (i2 < iArr.length) {
                break;
                break;
            }
            i6 = iArr[i2];
            if (i6 != z4) {
                z2 = z4;
                while (i7 >= 0) {
                    view = (View) c0942va.m213g(i7);
                    if (view == null) {
                    }
                }
            } else if (i6 != 2) {
                z2 = z4;
                c0942va3 = (C0942va) if2Var.f5509e;
                C0942va c0942va5 = (C0942va) if2Var2.f5509e;
                i8 = c0942va3.f277c;
                while (i9 < i8) {
                    view2 = (View) c0942va3.m217k(i9);
                    if (view2 == null) {
                    }
                }
            } else if (i6 != 3) {
                if (i6 == 4) {
                    ig1Var = (ig1) if2Var.f5508d;
                    ig1 ig1Var3 = (ig1) if2Var2.f5508d;
                    iM4092e = ig1Var.m4092e();
                    i11 = i;
                    while (i11 < iM4092e) {
                        view6 = (View) ig1Var.m4093f(i11);
                        if (view6 == null) {
                            z3 = z4;
                        } else {
                            z3 = z4;
                        }
                        i11++;
                        z4 = z3;
                    }
                }
                z2 = z4;
            } else {
                z2 = z4;
                sparseArray = (SparseArray) if2Var.f5507c;
                SparseArray sparseArray3 = (SparseArray) if2Var2.f5507c;
                size = sparseArray.size();
                while (i10 < size) {
                    view4 = (View) sparseArray.valueAt(i10);
                    if (view4 == null) {
                    }
                }
            }
            i2++;
            z4 = z2;
            i = 0;
        }
        z = z4;
        while (i3 < c0942va.f277c) {
            ws2Var2 = (ws2) c0942va.m217k(i3);
            if (os2Var.m6328u(ws2Var2.f14035b)) {
                os2Var.f9949r.add(ws2Var2);
                os2Var.f9950s.add(null);
            }
        }
        while (i4 < c0942va2.f277c) {
            ws2Var = (ws2) c0942va2.m217k(i4);
            if (os2Var.m6328u(ws2Var.f14035b)) {
                os2Var.f9950s.add(ws2Var);
                os2Var.f9949r.add(null);
            }
        }
        c0942vaM6304q = os2.m6304q();
        int i14 = c0942vaM6304q.f277c;
        WindowId windowId2 = viewGroup.getWindowId();
        i5 = i14 - 1;
        while (i5 >= 0) {
            animator = (Animator) c0942vaM6304q.m213g(i5);
            if (animator == null) {
            }
            i5--;
            z = true;
        }
        os2Var.mo6322l(viewGroup, os2Var.f9945n, os2Var.f9946o, os2Var.f9949r, os2Var.f9950s);
        os2Var.mo6306A();
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        ViewGroup viewGroup = this.f11664b;
        viewGroup.getViewTreeObserver().removeOnPreDrawListener(this);
        viewGroup.removeOnAttachStateChangeListener(this);
        ss2.f12104c.remove(viewGroup);
        ArrayList arrayList = (ArrayList) ss2.m7352b().get(viewGroup);
        if (arrayList != null && arrayList.size() > 0) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((os2) obj).mo6332z(viewGroup);
            }
        }
        this.f11663a.m6320i(true);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }
}
