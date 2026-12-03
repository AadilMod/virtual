package p000;

import android.os.Trace;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import androidx.recyclerview.widget.RecyclerView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class h52 {

    /* JADX INFO: renamed from: a */
    public final ArrayList f4841a;

    /* JADX INFO: renamed from: b */
    public ArrayList f4842b;

    /* JADX INFO: renamed from: c */
    public final ArrayList f4843c;

    /* JADX INFO: renamed from: d */
    public final List f4844d;

    /* JADX INFO: renamed from: e */
    public int f4845e;

    /* JADX INFO: renamed from: f */
    public int f4846f;

    /* JADX INFO: renamed from: g */
    public g52 f4847g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ RecyclerView f4848h;

    public h52(RecyclerView recyclerView) {
        this.f4848h = recyclerView;
        ArrayList arrayList = new ArrayList();
        this.f4841a = arrayList;
        this.f4842b = null;
        this.f4843c = new ArrayList();
        this.f4844d = Collections.unmodifiableList(arrayList);
        this.f4845e = 2;
        this.f4846f = 2;
    }

    /* JADX INFO: renamed from: a */
    public final void m3614a(q52 q52Var, boolean z) {
        RecyclerView.m496h(q52Var);
        View view = q52Var.f10702a;
        RecyclerView recyclerView = this.f4848h;
        s52 s52Var = recyclerView.f788t0;
        if (s52Var != null) {
            r52 r52Var = s52Var.f11835e;
            fz2.m3213m(view, r52Var != null ? (C1044y1) r52Var.f11374e.remove(view) : null);
        }
        if (z) {
            ArrayList arrayList = recyclerView.f787t;
            if (arrayList.size() > 0) {
                arrayList.get(0).getClass();
                qm0.m6792b();
                return;
            } else if (recyclerView.f774m0 != null) {
                recyclerView.f765f.m7390p(q52Var);
            }
        }
        q52Var.f10719r = null;
        q52Var.f10718q = null;
        g52 g52VarM3616c = m3616c();
        g52VarM3616c.getClass();
        int i = q52Var.f10706e;
        ArrayList arrayList2 = g52VarM3616c.m3274a(i).f3794a;
        if (((f52) g52VarM3616c.f4372a.get(i)).f3795b <= arrayList2.size()) {
            return;
        }
        q52Var.m6651m();
        arrayList2.add(q52Var);
    }

    /* JADX INFO: renamed from: b */
    public final int m3615b(int i) {
        RecyclerView recyclerView = this.f4848h;
        n52 n52Var = recyclerView.f774m0;
        if (i >= 0 && i < n52Var.m5546b()) {
            return !n52Var.f8226g ? i : recyclerView.f761d.m4350h(i, 0);
        }
        StringBuilder sbM5072m = li2.m5072m("invalid position ", i, ". State item count is ");
        sbM5072m.append(n52Var.m5546b());
        sbM5072m.append(recyclerView.m542x());
        throw new IndexOutOfBoundsException(sbM5072m.toString());
    }

    /* JADX INFO: renamed from: c */
    public final g52 m3616c() {
        if (this.f4847g == null) {
            g52 g52Var = new g52();
            g52Var.f4372a = new SparseArray();
            g52Var.f4373b = 0;
            this.f4847g = g52Var;
        }
        return this.f4847g;
    }

    /* JADX INFO: renamed from: d */
    public final View m3617d(int i) {
        return m3623j(i, Long.MAX_VALUE).f10702a;
    }

    /* JADX INFO: renamed from: e */
    public final void m3618e() {
        ArrayList arrayList = this.f4843c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            m3619f(size);
        }
        arrayList.clear();
        int[] iArr = RecyclerView.f724F0;
        C0250cs c0250cs = this.f4848h.f772l0;
        int[] iArr2 = (int[]) c0250cs.f2552e;
        if (iArr2 != null) {
            Arrays.fill(iArr2, -1);
        }
        c0250cs.f2551d = 0;
    }

    /* JADX INFO: renamed from: f */
    public final void m3619f(int i) {
        ArrayList arrayList = this.f4843c;
        m3614a((q52) arrayList.get(i), true);
        arrayList.remove(i);
    }

    /* JADX INFO: renamed from: g */
    public final void m3620g(View view) {
        q52 q52VarM491G = RecyclerView.m491G(view);
        boolean zM6648j = q52VarM491G.m6648j();
        RecyclerView recyclerView = this.f4848h;
        if (zM6648j) {
            recyclerView.removeDetachedView(view, false);
        }
        if (q52VarM491G.m6647i()) {
            q52VarM491G.f10714m.m3624k(q52VarM491G);
        } else if (q52VarM491G.m6654p()) {
            q52VarM491G.f10710i &= -33;
        }
        m3621h(q52VarM491G);
        if (recyclerView.f749R == null || q52VarM491G.m6645g()) {
            return;
        }
        recyclerView.f749R.mo4372d(q52VarM491G);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0032  */
    /* JADX WARN: Code duplicated, block: B:40:0x0078  */
    /* JADX WARN: Code duplicated, block: B:42:0x0086  */
    /* JADX WARN: Code duplicated, block: B:44:0x008d  */
    /* JADX WARN: Code duplicated, block: B:47:0x0098 A[LOOP:2: B:43:0x008b->B:47:0x0098, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:74:0x009b A[EDGE_INSN: B:74:0x009b->B:48:0x009b BREAK  A[LOOP:1: B:39:0x0076->B:46:0x0095], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x009b A[EDGE_INSN: B:75:0x009b->B:48:0x009b BREAK  A[LOOP:1: B:39:0x0076->B:46:0x0095, LOOP_LABEL: LOOP:1: B:39:0x0076->B:46:0x0095], SYNTHETIC] */
    /* JADX INFO: renamed from: h */
    public final void m3621h(q52 q52Var) {
        boolean z;
        boolean z2;
        int i;
        int i2;
        int i3;
        int i4;
        RecyclerView recyclerView = this.f4848h;
        C0250cs c0250cs = recyclerView.f772l0;
        boolean zM6647i = q52Var.m6647i();
        View view = q52Var.f10702a;
        boolean z3 = false;
        boolean z4 = true;
        if (zM6647i || view.getParent() != null) {
            StringBuilder sb = new StringBuilder("Scrapped or attached views may not be recycled. isScrap:");
            sb.append(q52Var.m6647i());
            sb.append(" isAttached:");
            sb.append(view.getParent() != null);
            sb.append(recyclerView.m542x());
            throw new IllegalArgumentException(sb.toString());
        }
        if (q52Var.m6648j()) {
            throw new IllegalArgumentException("Tmp detached view should be removed from RecyclerView before it can be recycled: " + q52Var + recyclerView.m542x());
        }
        if (q52Var.m6653o()) {
            pt1.m6581o("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle.".concat(recyclerView.m542x()));
            return;
        }
        if ((q52Var.f10710i & 16) == 0) {
            WeakHashMap weakHashMap = fz2.f4305a;
            if (view.hasTransientState()) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        if (q52Var.m6645g()) {
            if (this.f4846f <= 0 || (q52Var.f10710i & 526) != 0) {
                z2 = false;
            } else {
                ArrayList arrayList = this.f4843c;
                int size = arrayList.size();
                if (size >= this.f4846f && size > 0) {
                    m3619f(0);
                    size--;
                }
                int[] iArr = RecyclerView.f724F0;
                if (size > 0) {
                    int i5 = q52Var.f10704c;
                    if (((int[]) c0250cs.f2552e) != null) {
                        int i6 = c0250cs.f2551d * 2;
                        int i7 = 0;
                        while (true) {
                            if (i7 >= i6) {
                                i = size - 1;
                                loop1: while (i >= 0) {
                                    i2 = ((q52) arrayList.get(i)).f10704c;
                                    if (((int[]) c0250cs.f2552e) != null) {
                                        break;
                                    }
                                    i3 = c0250cs.f2551d * 2;
                                    i4 = 0;
                                    while (true) {
                                        if (i4 < i3) {
                                            break loop1;
                                        } else if (((int[]) c0250cs.f2552e)[i4] == i2) {
                                            break;
                                        } else {
                                            i4 += 2;
                                        }
                                    }
                                    i--;
                                }
                                size = i + 1;
                            } else if (((int[]) c0250cs.f2552e)[i7] != i5) {
                                i7 += 2;
                            }
                        }
                    } else {
                        i = size - 1;
                        loop1: while (i >= 0) {
                            i2 = ((q52) arrayList.get(i)).f10704c;
                            if (((int[]) c0250cs.f2552e) != null) {
                                break;
                                break;
                            }
                            i3 = c0250cs.f2551d * 2;
                            i4 = 0;
                            while (true) {
                                if (i4 < i3) {
                                    break loop1;
                                    break loop1;
                                } else if (((int[]) c0250cs.f2552e)[i4] == i2) {
                                    break;
                                } else {
                                    i4 += 2;
                                }
                            }
                            i--;
                        }
                        size = i + 1;
                    }
                }
                arrayList.add(size, q52Var);
                z2 = true;
            }
            if (z2) {
                z4 = false;
            } else {
                m3614a(q52Var, true);
            }
            z3 = z2;
        } else {
            z4 = false;
        }
        recyclerView.f765f.m7390p(q52Var);
        if (z3 || z4 || !z) {
            return;
        }
        q52Var.f10719r = null;
        q52Var.f10718q = null;
    }

    /* JADX INFO: renamed from: i */
    public final void m3622i(View view) {
        x42 x42Var;
        q52 q52VarM491G = RecyclerView.m491G(view);
        int i = q52VarM491G.f10710i & 12;
        RecyclerView recyclerView = this.f4848h;
        if (i == 0 && q52VarM491G.m6649k() && (x42Var = recyclerView.f749R) != null) {
            j50 j50Var = (j50) x42Var;
            if (q52VarM491G.m6642d().isEmpty() && j50Var.f6006g && !q52VarM491G.m6644f()) {
                if (this.f4842b == null) {
                    this.f4842b = new ArrayList();
                }
                q52VarM491G.f10714m = this;
                q52VarM491G.f10715n = true;
                this.f4842b.add(q52VarM491G);
                return;
            }
        }
        if (q52VarM491G.m6644f() && !q52VarM491G.m6646h()) {
            recyclerView.f783r.getClass();
            pt1.m6581o("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool.".concat(recyclerView.m542x()));
        } else {
            q52VarM491G.f10714m = this;
            q52VarM491G.f10715n = false;
            this.f4841a.add(q52VarM491G);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:104:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:105:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:107:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:109:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:114:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:132:0x0252  */
    /* JADX WARN: Code duplicated, block: B:165:0x0308  */
    /* JADX WARN: Code duplicated, block: B:168:0x030f  */
    /* JADX WARN: Code duplicated, block: B:172:0x0319  */
    /* JADX WARN: Code duplicated, block: B:174:0x0321  */
    /* JADX WARN: Code duplicated, block: B:177:0x033b  */
    /* JADX WARN: Code duplicated, block: B:180:0x0344  */
    /* JADX WARN: Code duplicated, block: B:182:0x034a  */
    /* JADX WARN: Code duplicated, block: B:191:0x036f  */
    /* JADX WARN: Code duplicated, block: B:193:0x037d  */
    /* JADX WARN: Code duplicated, block: B:197:0x0388  */
    /* JADX WARN: Code duplicated, block: B:200:0x0393  */
    /* JADX WARN: Code duplicated, block: B:201:0x0396  */
    /* JADX WARN: Code duplicated, block: B:203:0x0399  */
    /* JADX WARN: Code duplicated, block: B:206:0x03b5  */
    /* JADX WARN: Code duplicated, block: B:208:0x03b9  */
    /* JADX WARN: Code duplicated, block: B:211:0x03ca  */
    /* JADX WARN: Code duplicated, block: B:216:0x03e9  */
    /* JADX WARN: Code duplicated, block: B:219:0x03f6  */
    /* JADX WARN: Code duplicated, block: B:240:0x0435  */
    /* JADX WARN: Code duplicated, block: B:243:0x043a  */
    /* JADX WARN: Code duplicated, block: B:247:0x0443  */
    /* JADX WARN: Code duplicated, block: B:248:0x044d  */
    /* JADX WARN: Code duplicated, block: B:250:0x0453  */
    /* JADX WARN: Code duplicated, block: B:251:0x045d  */
    /* JADX WARN: Code duplicated, block: B:254:0x0463 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:256:0x0466  */
    /* JADX WARN: Code duplicated, block: B:268:0x0084 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:274:0x00b1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:280:0x0175 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:28:0x0050  */
    /* JADX WARN: Code duplicated, block: B:30:0x0059  */
    /* JADX WARN: Code duplicated, block: B:44:0x0091  */
    /* JADX WARN: Code duplicated, block: B:54:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:56:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:58:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:66:0x00fd A[EDGE_INSN: B:66:0x00fd->B:87:0x0176 BREAK  A[LOOP:1: B:29:0x0057->B:41:0x0081]] */
    /* JADX WARN: Code duplicated, block: B:67:0x010c  */
    /* JADX WARN: Code duplicated, block: B:69:0x0127  */
    /* JADX WARN: Code duplicated, block: B:71:0x013b  */
    /* JADX WARN: Code duplicated, block: B:73:0x0141  */
    /* JADX WARN: Code duplicated, block: B:75:0x014a  */
    /* JADX WARN: Code duplicated, block: B:88:0x0178  */
    /* JADX WARN: Code duplicated, block: B:90:0x017e  */
    /* JADX WARN: Code duplicated, block: B:91:0x0181  */
    /* JADX WARN: Instruction removed from duplicated block: B:67:0x010c, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:69:0x0127, please report this as an issue */
    /* JADX INFO: renamed from: j */
    public final q52 m3623j(int i, long j) {
        q52 q52Var;
        boolean z;
        long j2;
        long j3;
        View view;
        int iM4350h;
        int i2;
        boolean z2;
        boolean z3;
        long nanoTime;
        long j4;
        AccessibilityManager accessibilityManager;
        boolean z4;
        C1044y1 c1044y1;
        ArrayList arrayList;
        ViewGroup.LayoutParams layoutParams;
        long j5;
        ViewGroup.LayoutParams layoutParams2;
        c52 c52Var;
        int i3;
        int iM4350h2;
        ArrayList arrayList2;
        int size;
        int i4;
        ArrayList arrayList3;
        int size2;
        int i5;
        View view2;
        ArrayList arrayList4;
        int size3;
        int i6;
        q52 q52Var2;
        q52 q52VarM491G;
        o51 o51Var;
        C0444i1 c0444i1;
        int iIndexOfChild;
        C0444i1 c0444i2;
        int iIndexOfChild2;
        int iM3935b;
        q52 q52VarM491G2;
        int i7;
        boolean z5;
        q52 q52Var3;
        int size4;
        RecyclerView recyclerView = this.f4848h;
        n52 n52Var = recyclerView.f774m0;
        if (i < 0 || i >= n52Var.m5546b()) {
            throw new IndexOutOfBoundsException("Invalid item position " + i + "(" + i + "). Item count:" + n52Var.m5546b() + recyclerView.m542x());
        }
        boolean z6 = true;
        if (n52Var.f8226g) {
            ArrayList arrayList5 = this.f4842b;
            if (arrayList5 != null && (size4 = arrayList5.size()) != 0) {
                int i8 = 0;
                while (true) {
                    if (i8 >= size4) {
                        recyclerView.f783r.getClass();
                        q52Var = null;
                        break;
                    }
                    q52Var = (q52) this.f4842b.get(i8);
                    if (!q52Var.m6654p() && q52Var.m6641c() == i) {
                        q52Var.m6639a(32);
                        break;
                    }
                    i8++;
                }
            } else {
                q52Var = null;
                break;
            }
            if (q52Var != null) {
                z = true;
            }
            if (q52Var == null) {
                arrayList2 = this.f4841a;
                size = arrayList2.size();
                i4 = 0;
                while (true) {
                    if (i4 < size) {
                        arrayList3 = (ArrayList) recyclerView.f763e.f8861d;
                        size2 = arrayList3.size();
                        i5 = 0;
                        while (true) {
                            if (i5 < size2) {
                                view2 = null;
                                break;
                            }
                            view2 = (View) arrayList3.get(i5);
                            q52VarM491G2 = RecyclerView.m491G(view2);
                            if (q52VarM491G2.m6641c() != i && !q52VarM491G2.m6644f() && !q52VarM491G2.m6646h()) {
                                break;
                            }
                            i5++;
                        }
                        if (view2 != null) {
                            arrayList4 = this.f4843c;
                            size3 = arrayList4.size();
                            i6 = 0;
                            while (true) {
                                if (i6 < size3) {
                                    q52Var = null;
                                    break;
                                }
                                q52Var2 = (q52) arrayList4.get(i6);
                                if (q52Var2.m6644f() && q52Var2.m6641c() == i) {
                                    View view3 = q52Var2.f10702a;
                                    if (view3.getParent() == null || view3.getParent() == q52Var2.f10718q) {
                                        arrayList4.remove(i6);
                                        q52Var = q52Var2;
                                        break;
                                    }
                                }
                                i6++;
                            }
                        } else {
                            q52VarM491G = RecyclerView.m491G(view2);
                            o51Var = recyclerView.f763e;
                            c0444i1 = (C0444i1) o51Var.f8860c;
                            iIndexOfChild = ((RecyclerView) ((w73) o51Var.f8859b).f13766a).indexOfChild(view2);
                            if (iIndexOfChild >= 0) {
                                p41.m6413m(view2, "view is not a child, cannot hide ");
                                return null;
                            }
                            if (c0444i1.m3937d(iIndexOfChild)) {
                                throw new RuntimeException("trying to unhide a view that was not hidden" + view2);
                            }
                            c0444i1.m3934a(iIndexOfChild);
                            o51Var.m5784Q(view2);
                            o51 o51Var2 = recyclerView.f763e;
                            c0444i2 = (C0444i1) o51Var2.f8860c;
                            iIndexOfChild2 = ((RecyclerView) ((w73) o51Var2.f8859b).f13766a).indexOfChild(view2);
                            if (iIndexOfChild2 == -1 && !c0444i2.m3937d(iIndexOfChild2)) {
                                iM3935b = iIndexOfChild2 - c0444i2.m3935b(iIndexOfChild2);
                            } else {
                                iM3935b = -1;
                            }
                            if (iM3935b != -1) {
                                throw new IllegalStateException("layout index should not be -1 after unhiding a view:" + q52VarM491G + recyclerView.m542x());
                            }
                            recyclerView.f763e.m5798u(iM3935b);
                            m3622i(view2);
                            q52VarM491G.m6639a(8224);
                            q52Var = q52VarM491G;
                            break;
                        }
                    } else {
                        q52Var3 = (q52) arrayList2.get(i4);
                        if (q52Var3.m6654p() && q52Var3.m6641c() == i && !q52Var3.m6644f() && (n52Var.f8226g || !q52Var3.m6646h())) {
                            q52Var3.m6639a(32);
                            q52Var = q52Var3;
                            break;
                        }
                        i4++;
                    }
                }
                if (q52Var != null) {
                    if (!q52Var.m6646h()) {
                        z5 = n52Var.f8226g;
                    } else {
                        i7 = q52Var.f10704c;
                        if (i7 >= 0 || i7 >= recyclerView.f783r.mo3434a()) {
                            throw new IndexOutOfBoundsException("Inconsistency detected. Invalid view holder adapter position" + q52Var + recyclerView.m542x());
                        }
                        if (n52Var.f8226g || recyclerView.f783r.mo3435b(q52Var.f10704c) == q52Var.f10706e) {
                            recyclerView.f783r.getClass();
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                    }
                    if (z5) {
                        z = true;
                    } else {
                        q52Var.m6639a(4);
                        if (q52Var.m6647i()) {
                            recyclerView.removeDetachedView(q52Var.f10702a, false);
                            q52Var.f10714m.m3624k(q52Var);
                        } else if (q52Var.m6654p()) {
                            q52Var.f10710i &= -33;
                        }
                        m3621h(q52Var);
                        q52Var = null;
                    }
                }
            }
            if (q52Var == null) {
                iM4350h2 = recyclerView.f761d.m4350h(i, 0);
                if (iM4350h2 >= 0 || iM4350h2 >= recyclerView.f783r.mo3434a()) {
                    throw new IndexOutOfBoundsException("Inconsistency detected. Invalid item position " + i + "(offset:" + iM4350h2 + ").state:" + n52Var.m5546b() + recyclerView.m542x());
                }
                int iMo3435b = recyclerView.f783r.mo3435b(iM4350h2);
                recyclerView.f783r.getClass();
                if (q52Var == null) {
                    f52 f52Var = (f52) m3616c().f4372a.get(iMo3435b);
                    if (f52Var != null) {
                        ArrayList arrayList6 = f52Var.f3794a;
                        if (arrayList6.isEmpty()) {
                            j2 = 3;
                            q52Var = null;
                        } else {
                            int size5 = arrayList6.size() - 1;
                            while (true) {
                                if (size5 >= 0) {
                                    j2 = 3;
                                    q52 q52Var4 = (q52) arrayList6.get(size5);
                                    View view4 = q52Var4.f10702a;
                                    if (view4.getParent() == null || view4.getParent() == q52Var4.f10718q) {
                                        q52Var = (q52) arrayList6.remove(size5);
                                    } else {
                                        size5--;
                                    }
                                } else {
                                    j2 = 3;
                                    q52Var = null;
                                }
                            }
                        }
                    } else {
                        j2 = 3;
                        q52Var = null;
                    }
                    if (q52Var != null) {
                        q52Var.m6651m();
                        int[] iArr = RecyclerView.f724F0;
                    }
                } else {
                    j2 = 3;
                }
                if (q52Var == null) {
                    long nanoTime2 = recyclerView.getNanoTime();
                    if (j != Long.MAX_VALUE) {
                        long j6 = this.f4847g.m3274a(iMo3435b).f3796c;
                        if (j6 != 0 && j6 + nanoTime2 >= j) {
                            return null;
                        }
                    }
                    s42 s42Var = recyclerView.f783r;
                    s42Var.getClass();
                    try {
                        int i9 = ds2.f3165a;
                        Trace.beginSection("RV CreateView");
                        q52 q52VarMo3437e = s42Var.mo3437e(recyclerView, iMo3435b);
                        View view5 = q52VarMo3437e.f10702a;
                        if (view5.getParent() != null) {
                            throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
                        }
                        q52VarMo3437e.f10706e = iMo3435b;
                        Trace.endSection();
                        int[] iArr2 = RecyclerView.f724F0;
                        RecyclerView recyclerViewM490C = RecyclerView.m490C(view5);
                        j3 = 4;
                        if (recyclerViewM490C != null) {
                            q52VarMo3437e.f10703b = new WeakReference(recyclerViewM490C);
                        }
                        long nanoTime3 = recyclerView.getNanoTime() - nanoTime2;
                        f52 f52VarM3274a = this.f4847g.m3274a(iMo3435b);
                        long j7 = f52VarM3274a.f3796c;
                        if (j7 != 0) {
                            nanoTime3 = (nanoTime3 / 4) + ((j7 / 4) * j2);
                        }
                        f52VarM3274a.f3796c = nanoTime3;
                        q52Var = q52VarMo3437e;
                    } catch (Throwable th) {
                        int i10 = ds2.f3165a;
                        Trace.endSection();
                        throw th;
                    }
                }
                view = q52Var.f10702a;
                if (z && !n52Var.f8226g) {
                    i3 = q52Var.f10710i;
                    if ((i3 & 8192) != 0) {
                        q52Var.f10710i = i3 & (-8193);
                        if (n52Var.f8229j) {
                            x42.m8474b(q52Var);
                            x42 x42Var = recyclerView.f749R;
                            q52Var.m6642d();
                            x42Var.getClass();
                            C0361ft c0361ft = new C0361ft();
                            c0361ft.m3148a(q52Var);
                            recyclerView.m514T(q52Var, c0361ft);
                        }
                    }
                }
                if (n52Var.f8226g || !q52Var.m6643e()) {
                    if (q52Var.m6643e() || (q52Var.f10710i & 2) != 0 || q52Var.m6644f()) {
                        iM4350h = recyclerView.f761d.m4350h(i, 0);
                        q52Var.f10719r = null;
                        q52Var.f10718q = recyclerView;
                        i2 = q52Var.f10706e;
                        long nanoTime4 = recyclerView.getNanoTime();
                        if (j != Long.MAX_VALUE) {
                            z2 = true;
                            j5 = this.f4847g.m3274a(i2).f3797d;
                            if (j5 == 0 && j5 + nanoTime4 >= j) {
                                z4 = false;
                                z6 = true;
                            }
                        } else {
                            z2 = true;
                        }
                        s42 s42Var2 = recyclerView.f783r;
                        s42Var2.getClass();
                        if (q52Var.f10719r == null) {
                            z3 = z2;
                        } else {
                            z3 = false;
                        }
                        if (z3) {
                            q52Var.f10704c = iM4350h;
                            q52Var.f10710i = (q52Var.f10710i & (-520)) | 1;
                            int i11 = ds2.f3165a;
                            Trace.beginSection("RV OnBindView");
                        }
                        q52Var.f10719r = s42Var2;
                        s42Var2.mo7217d(q52Var, iM4350h, q52Var.m6642d());
                        if (z3) {
                            arrayList = q52Var.f10711j;
                            if (arrayList != null) {
                                arrayList.clear();
                            }
                            q52Var.f10710i &= -1025;
                            layoutParams = view.getLayoutParams();
                            if (layoutParams instanceof c52) {
                                ((c52) layoutParams).f1574c = z2;
                            }
                            int i12 = ds2.f3165a;
                            Trace.endSection();
                        }
                        nanoTime = recyclerView.getNanoTime() - nanoTime4;
                        f52 f52VarM3274a2 = this.f4847g.m3274a(q52Var.f10706e);
                        j4 = f52VarM3274a2.f3797d;
                        if (j4 != 0) {
                            nanoTime = (nanoTime / j3) + ((j4 / j3) * j2);
                        }
                        f52VarM3274a2.f3797d = nanoTime;
                        accessibilityManager = recyclerView.f738G;
                        if (accessibilityManager == null && accessibilityManager.isEnabled()) {
                            WeakHashMap weakHashMap = fz2.f4305a;
                            z6 = true;
                            if (view.getImportantForAccessibility() == 0) {
                                view.setImportantForAccessibility(1);
                            }
                            s52 s52Var = recyclerView.f788t0;
                            if (s52Var != null) {
                                r52 r52Var = s52Var.f11835e;
                                if (r52Var != null) {
                                    View.AccessibilityDelegate accessibilityDelegateM3204d = fz2.m3204d(view);
                                    if (accessibilityDelegateM3204d == null) {
                                        c1044y1 = null;
                                    } else {
                                        c1044y1 = accessibilityDelegateM3204d instanceof C1007x1 ? ((C1007x1) accessibilityDelegateM3204d).f14191a : new C1044y1(accessibilityDelegateM3204d);
                                    }
                                    if (c1044y1 != null && c1044y1 != r52Var) {
                                        r52Var.f11374e.put(view, c1044y1);
                                    }
                                }
                                fz2.m3213m(view, r52Var);
                            }
                        } else {
                            z6 = true;
                        }
                        if (n52Var.f8226g) {
                            q52Var.f10707f = i;
                        }
                        z4 = z6;
                    }
                    layoutParams2 = view.getLayoutParams();
                    if (layoutParams2 == null) {
                        c52Var = (c52) recyclerView.generateDefaultLayoutParams();
                        view.setLayoutParams(c52Var);
                    } else if (recyclerView.checkLayoutParams(layoutParams2)) {
                        c52Var = (c52) layoutParams2;
                    } else {
                        c52Var = (c52) recyclerView.generateLayoutParams(layoutParams2);
                        view.setLayoutParams(c52Var);
                    }
                    c52Var.f1572a = q52Var;
                    if (z || !z4) {
                        z6 = false;
                    }
                    c52Var.f1575d = z6;
                    return q52Var;
                }
                q52Var.f10707f = i;
                z4 = false;
                layoutParams2 = view.getLayoutParams();
                if (layoutParams2 == null) {
                    c52Var = (c52) recyclerView.generateDefaultLayoutParams();
                    view.setLayoutParams(c52Var);
                } else if (recyclerView.checkLayoutParams(layoutParams2)) {
                    c52Var = (c52) recyclerView.generateLayoutParams(layoutParams2);
                    view.setLayoutParams(c52Var);
                } else {
                    c52Var = (c52) layoutParams2;
                }
                c52Var.f1572a = q52Var;
                if (z) {
                    z6 = false;
                } else {
                    z6 = false;
                }
                c52Var.f1575d = z6;
                return q52Var;
            }
            j2 = 3;
            j3 = 4;
            view = q52Var.f10702a;
            if (z) {
                i3 = q52Var.f10710i;
                if ((i3 & 8192) != 0) {
                    q52Var.f10710i = i3 & (-8193);
                    if (n52Var.f8229j) {
                        x42.m8474b(q52Var);
                        x42 x42Var2 = recyclerView.f749R;
                        q52Var.m6642d();
                        x42Var2.getClass();
                        C0361ft c0361ft2 = new C0361ft();
                        c0361ft2.m3148a(q52Var);
                        recyclerView.m514T(q52Var, c0361ft2);
                    }
                }
            }
            if (n52Var.f8226g) {
                if (q52Var.m6643e()) {
                }
                iM4350h = recyclerView.f761d.m4350h(i, 0);
                q52Var.f10719r = null;
                q52Var.f10718q = recyclerView;
                i2 = q52Var.f10706e;
                long nanoTime5 = recyclerView.getNanoTime();
                if (j != Long.MAX_VALUE) {
                    z2 = true;
                    j5 = this.f4847g.m3274a(i2).f3797d;
                    if (j5 == 0) {
                    }
                } else {
                    z2 = true;
                }
                s42 s42Var3 = recyclerView.f783r;
                s42Var3.getClass();
                if (q52Var.f10719r == null) {
                    z3 = z2;
                } else {
                    z3 = false;
                }
                if (z3) {
                    q52Var.f10704c = iM4350h;
                    q52Var.f10710i = (q52Var.f10710i & (-520)) | 1;
                    int i13 = ds2.f3165a;
                    Trace.beginSection("RV OnBindView");
                }
                q52Var.f10719r = s42Var3;
                s42Var3.mo7217d(q52Var, iM4350h, q52Var.m6642d());
                if (z3) {
                    arrayList = q52Var.f10711j;
                    if (arrayList != null) {
                        arrayList.clear();
                    }
                    q52Var.f10710i &= -1025;
                    layoutParams = view.getLayoutParams();
                    if (layoutParams instanceof c52) {
                        ((c52) layoutParams).f1574c = z2;
                    }
                    int i14 = ds2.f3165a;
                    Trace.endSection();
                }
                nanoTime = recyclerView.getNanoTime() - nanoTime5;
                f52 f52VarM3274a3 = this.f4847g.m3274a(q52Var.f10706e);
                j4 = f52VarM3274a3.f3797d;
                if (j4 != 0) {
                    nanoTime = (nanoTime / j3) + ((j4 / j3) * j2);
                }
                f52VarM3274a3.f3797d = nanoTime;
                accessibilityManager = recyclerView.f738G;
                if (accessibilityManager == null) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                if (n52Var.f8226g) {
                    q52Var.f10707f = i;
                }
                z4 = z6;
            } else {
                if (q52Var.m6643e()) {
                }
                iM4350h = recyclerView.f761d.m4350h(i, 0);
                q52Var.f10719r = null;
                q52Var.f10718q = recyclerView;
                i2 = q52Var.f10706e;
                long nanoTime6 = recyclerView.getNanoTime();
                if (j != Long.MAX_VALUE) {
                    z2 = true;
                    j5 = this.f4847g.m3274a(i2).f3797d;
                    if (j5 == 0) {
                    }
                } else {
                    z2 = true;
                }
                s42 s42Var4 = recyclerView.f783r;
                s42Var4.getClass();
                if (q52Var.f10719r == null) {
                    z3 = z2;
                } else {
                    z3 = false;
                }
                if (z3) {
                    q52Var.f10704c = iM4350h;
                    q52Var.f10710i = (q52Var.f10710i & (-520)) | 1;
                    int i15 = ds2.f3165a;
                    Trace.beginSection("RV OnBindView");
                }
                q52Var.f10719r = s42Var4;
                s42Var4.mo7217d(q52Var, iM4350h, q52Var.m6642d());
                if (z3) {
                    arrayList = q52Var.f10711j;
                    if (arrayList != null) {
                        arrayList.clear();
                    }
                    q52Var.f10710i &= -1025;
                    layoutParams = view.getLayoutParams();
                    if (layoutParams instanceof c52) {
                        ((c52) layoutParams).f1574c = z2;
                    }
                    int i16 = ds2.f3165a;
                    Trace.endSection();
                }
                nanoTime = recyclerView.getNanoTime() - nanoTime6;
                f52 f52VarM3274a4 = this.f4847g.m3274a(q52Var.f10706e);
                j4 = f52VarM3274a4.f3797d;
                if (j4 != 0) {
                    nanoTime = (nanoTime / j3) + ((j4 / j3) * j2);
                }
                f52VarM3274a4.f3797d = nanoTime;
                accessibilityManager = recyclerView.f738G;
                if (accessibilityManager == null) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                if (n52Var.f8226g) {
                    q52Var.f10707f = i;
                }
                z4 = z6;
            }
            layoutParams2 = view.getLayoutParams();
            if (layoutParams2 == null) {
                c52Var = (c52) recyclerView.generateDefaultLayoutParams();
                view.setLayoutParams(c52Var);
            } else if (recyclerView.checkLayoutParams(layoutParams2)) {
                c52Var = (c52) recyclerView.generateLayoutParams(layoutParams2);
                view.setLayoutParams(c52Var);
            } else {
                c52Var = (c52) layoutParams2;
            }
            c52Var.f1572a = q52Var;
            if (z) {
                z6 = false;
            } else {
                z6 = false;
            }
            c52Var.f1575d = z6;
            return q52Var;
        }
        q52Var = null;
        z = false;
        if (q52Var == null) {
            arrayList2 = this.f4841a;
            size = arrayList2.size();
            i4 = 0;
            while (true) {
                if (i4 < size) {
                    arrayList3 = (ArrayList) recyclerView.f763e.f8861d;
                    size2 = arrayList3.size();
                    i5 = 0;
                    while (true) {
                        if (i5 < size2) {
                            view2 = null;
                            break;
                        }
                        view2 = (View) arrayList3.get(i5);
                        q52VarM491G2 = RecyclerView.m491G(view2);
                        if (q52VarM491G2.m6641c() != i) {
                        }
                        i5++;
                    }
                    if (view2 != null) {
                        arrayList4 = this.f4843c;
                        size3 = arrayList4.size();
                        i6 = 0;
                        while (true) {
                            if (i6 < size3) {
                                q52Var = null;
                                break;
                            }
                            q52Var2 = (q52) arrayList4.get(i6);
                            if (q52Var2.m6644f()) {
                            }
                            i6++;
                        }
                    } else {
                        q52VarM491G = RecyclerView.m491G(view2);
                        o51Var = recyclerView.f763e;
                        c0444i1 = (C0444i1) o51Var.f8860c;
                        iIndexOfChild = ((RecyclerView) ((w73) o51Var.f8859b).f13766a).indexOfChild(view2);
                        if (iIndexOfChild >= 0) {
                            p41.m6413m(view2, "view is not a child, cannot hide ");
                            return null;
                        }
                        if (c0444i1.m3937d(iIndexOfChild)) {
                            throw new RuntimeException("trying to unhide a view that was not hidden" + view2);
                        }
                        c0444i1.m3934a(iIndexOfChild);
                        o51Var.m5784Q(view2);
                        o51 o51Var3 = recyclerView.f763e;
                        c0444i2 = (C0444i1) o51Var3.f8860c;
                        iIndexOfChild2 = ((RecyclerView) ((w73) o51Var3.f8859b).f13766a).indexOfChild(view2);
                        if (iIndexOfChild2 == -1) {
                            iM3935b = -1;
                        } else {
                            iM3935b = iIndexOfChild2 - c0444i2.m3935b(iIndexOfChild2);
                        }
                        if (iM3935b != -1) {
                            throw new IllegalStateException("layout index should not be -1 after unhiding a view:" + q52VarM491G + recyclerView.m542x());
                        }
                        recyclerView.f763e.m5798u(iM3935b);
                        m3622i(view2);
                        q52VarM491G.m6639a(8224);
                        q52Var = q52VarM491G;
                        break;
                    }
                } else {
                    q52Var3 = (q52) arrayList2.get(i4);
                    if (q52Var3.m6654p()) {
                    }
                    i4++;
                }
            }
            if (q52Var != null) {
                if (!q52Var.m6646h()) {
                    i7 = q52Var.f10704c;
                    if (i7 >= 0) {
                    }
                    throw new IndexOutOfBoundsException("Inconsistency detected. Invalid view holder adapter position" + q52Var + recyclerView.m542x());
                }
                z5 = n52Var.f8226g;
                if (z5) {
                    q52Var.m6639a(4);
                    if (q52Var.m6647i()) {
                        recyclerView.removeDetachedView(q52Var.f10702a, false);
                        q52Var.f10714m.m3624k(q52Var);
                    } else if (q52Var.m6654p()) {
                        q52Var.f10710i &= -33;
                    }
                    m3621h(q52Var);
                    q52Var = null;
                } else {
                    z = true;
                }
            }
        }
        if (q52Var == null) {
            iM4350h2 = recyclerView.f761d.m4350h(i, 0);
            if (iM4350h2 >= 0) {
            }
            throw new IndexOutOfBoundsException("Inconsistency detected. Invalid item position " + i + "(offset:" + iM4350h2 + ").state:" + n52Var.m5546b() + recyclerView.m542x());
        }
        j2 = 3;
        j3 = 4;
        view = q52Var.f10702a;
        if (z) {
            i3 = q52Var.f10710i;
            if ((i3 & 8192) != 0) {
                q52Var.f10710i = i3 & (-8193);
                if (n52Var.f8229j) {
                    x42.m8474b(q52Var);
                    x42 x42Var3 = recyclerView.f749R;
                    q52Var.m6642d();
                    x42Var3.getClass();
                    C0361ft c0361ft3 = new C0361ft();
                    c0361ft3.m3148a(q52Var);
                    recyclerView.m514T(q52Var, c0361ft3);
                }
            }
        }
        if (n52Var.f8226g) {
            if (q52Var.m6643e()) {
            }
            iM4350h = recyclerView.f761d.m4350h(i, 0);
            q52Var.f10719r = null;
            q52Var.f10718q = recyclerView;
            i2 = q52Var.f10706e;
            long nanoTime7 = recyclerView.getNanoTime();
            if (j != Long.MAX_VALUE) {
                z2 = true;
                j5 = this.f4847g.m3274a(i2).f3797d;
                if (j5 == 0) {
                }
            } else {
                z2 = true;
            }
            s42 s42Var5 = recyclerView.f783r;
            s42Var5.getClass();
            if (q52Var.f10719r == null) {
                z3 = z2;
            } else {
                z3 = false;
            }
            if (z3) {
                q52Var.f10704c = iM4350h;
                q52Var.f10710i = (q52Var.f10710i & (-520)) | 1;
                int i17 = ds2.f3165a;
                Trace.beginSection("RV OnBindView");
            }
            q52Var.f10719r = s42Var5;
            s42Var5.mo7217d(q52Var, iM4350h, q52Var.m6642d());
            if (z3) {
                arrayList = q52Var.f10711j;
                if (arrayList != null) {
                    arrayList.clear();
                }
                q52Var.f10710i &= -1025;
                layoutParams = view.getLayoutParams();
                if (layoutParams instanceof c52) {
                    ((c52) layoutParams).f1574c = z2;
                }
                int i18 = ds2.f3165a;
                Trace.endSection();
            }
            nanoTime = recyclerView.getNanoTime() - nanoTime7;
            f52 f52VarM3274a5 = this.f4847g.m3274a(q52Var.f10706e);
            j4 = f52VarM3274a5.f3797d;
            if (j4 != 0) {
                nanoTime = (nanoTime / j3) + ((j4 / j3) * j2);
            }
            f52VarM3274a5.f3797d = nanoTime;
            accessibilityManager = recyclerView.f738G;
            if (accessibilityManager == null) {
                z6 = true;
            } else {
                z6 = true;
            }
            if (n52Var.f8226g) {
                q52Var.f10707f = i;
            }
            z4 = z6;
        } else {
            if (q52Var.m6643e()) {
            }
            iM4350h = recyclerView.f761d.m4350h(i, 0);
            q52Var.f10719r = null;
            q52Var.f10718q = recyclerView;
            i2 = q52Var.f10706e;
            long nanoTime8 = recyclerView.getNanoTime();
            if (j != Long.MAX_VALUE) {
                z2 = true;
                j5 = this.f4847g.m3274a(i2).f3797d;
                if (j5 == 0) {
                }
            } else {
                z2 = true;
            }
            s42 s42Var6 = recyclerView.f783r;
            s42Var6.getClass();
            if (q52Var.f10719r == null) {
                z3 = z2;
            } else {
                z3 = false;
            }
            if (z3) {
                q52Var.f10704c = iM4350h;
                q52Var.f10710i = (q52Var.f10710i & (-520)) | 1;
                int i19 = ds2.f3165a;
                Trace.beginSection("RV OnBindView");
            }
            q52Var.f10719r = s42Var6;
            s42Var6.mo7217d(q52Var, iM4350h, q52Var.m6642d());
            if (z3) {
                arrayList = q52Var.f10711j;
                if (arrayList != null) {
                    arrayList.clear();
                }
                q52Var.f10710i &= -1025;
                layoutParams = view.getLayoutParams();
                if (layoutParams instanceof c52) {
                    ((c52) layoutParams).f1574c = z2;
                }
                int i110 = ds2.f3165a;
                Trace.endSection();
            }
            nanoTime = recyclerView.getNanoTime() - nanoTime8;
            f52 f52VarM3274a6 = this.f4847g.m3274a(q52Var.f10706e);
            j4 = f52VarM3274a6.f3797d;
            if (j4 != 0) {
                nanoTime = (nanoTime / j3) + ((j4 / j3) * j2);
            }
            f52VarM3274a6.f3797d = nanoTime;
            accessibilityManager = recyclerView.f738G;
            if (accessibilityManager == null) {
                z6 = true;
            } else {
                z6 = true;
            }
            if (n52Var.f8226g) {
                q52Var.f10707f = i;
            }
            z4 = z6;
        }
        layoutParams2 = view.getLayoutParams();
        if (layoutParams2 == null) {
            c52Var = (c52) recyclerView.generateDefaultLayoutParams();
            view.setLayoutParams(c52Var);
        } else if (recyclerView.checkLayoutParams(layoutParams2)) {
            c52Var = (c52) recyclerView.generateLayoutParams(layoutParams2);
            view.setLayoutParams(c52Var);
        } else {
            c52Var = (c52) layoutParams2;
        }
        c52Var.f1572a = q52Var;
        if (z) {
            z6 = false;
        } else {
            z6 = false;
        }
        c52Var.f1575d = z6;
        return q52Var;
    }

    /* JADX INFO: renamed from: k */
    public final void m3624k(q52 q52Var) {
        if (q52Var.f10715n) {
            this.f4842b.remove(q52Var);
        } else {
            this.f4841a.remove(q52Var);
        }
        q52Var.f10714m = null;
        q52Var.f10715n = false;
        q52Var.f10710i &= -33;
    }

    /* JADX INFO: renamed from: l */
    public final void m3625l() {
        b52 b52Var = this.f4848h.f785s;
        this.f4846f = this.f4845e + (b52Var != null ? b52Var.f1163j : 0);
        ArrayList arrayList = this.f4843c;
        for (int size = arrayList.size() - 1; size >= 0 && arrayList.size() > this.f4846f; size--) {
            m3619f(size);
        }
    }
}
