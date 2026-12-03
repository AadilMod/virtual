package p000;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowId;
import android.widget.ListView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class os2 implements Cloneable {

    /* JADX INFO: renamed from: D */
    public static final Animator[] f9931D = new Animator[0];

    /* JADX INFO: renamed from: E */
    public static final int[] f9932E = {2, 1, 3, 4};

    /* JADX INFO: renamed from: F */
    public static final sg1 f9933F = new sg1(13);

    /* JADX INFO: renamed from: G */
    public static final ThreadLocal f9934G = new ThreadLocal();

    /* JADX INFO: renamed from: r */
    public ArrayList f9949r;

    /* JADX INFO: renamed from: s */
    public ArrayList f9950s;

    /* JADX INFO: renamed from: t */
    public ns2[] f9951t;

    /* JADX INFO: renamed from: a */
    public final String f9938a = getClass().getName();

    /* JADX INFO: renamed from: b */
    public long f9939b = -1;

    /* JADX INFO: renamed from: c */
    public long f9940c = -1;

    /* JADX INFO: renamed from: d */
    public TimeInterpolator f9941d = null;

    /* JADX INFO: renamed from: e */
    public final ArrayList f9942e = new ArrayList();

    /* JADX INFO: renamed from: f */
    public final ArrayList f9943f = new ArrayList();

    /* JADX INFO: renamed from: m */
    public ArrayList f9944m = null;

    /* JADX INFO: renamed from: n */
    public if2 f9945n = new if2(26);

    /* JADX INFO: renamed from: o */
    public if2 f9946o = new if2(26);

    /* JADX INFO: renamed from: p */
    public C0721pd f9947p = null;

    /* JADX INFO: renamed from: q */
    public final int[] f9948q = f9932E;

    /* JADX INFO: renamed from: u */
    public final ArrayList f9952u = new ArrayList();

    /* JADX INFO: renamed from: v */
    public Animator[] f9953v = f9931D;

    /* JADX INFO: renamed from: w */
    public int f9954w = 0;

    /* JADX INFO: renamed from: x */
    public boolean f9955x = false;

    /* JADX INFO: renamed from: y */
    public boolean f9956y = false;

    /* JADX INFO: renamed from: z */
    public os2 f9957z = null;

    /* JADX INFO: renamed from: A */
    public ArrayList f9935A = null;

    /* JADX INFO: renamed from: B */
    public ArrayList f9936B = new ArrayList();

    /* JADX INFO: renamed from: C */
    public sg1 f9937C = f9933F;

    /* JADX INFO: renamed from: b */
    public static void m6303b(if2 if2Var, View view, ws2 ws2Var) {
        C0942va c0942va = (C0942va) if2Var.f5506b;
        C0942va c0942va2 = (C0942va) if2Var.f5509e;
        SparseArray sparseArray = (SparseArray) if2Var.f5507c;
        ig1 ig1Var = (ig1) if2Var.f5508d;
        c0942va.put(view, ws2Var);
        int id = view.getId();
        if (id >= 0) {
            if (sparseArray.indexOfKey(id) >= 0) {
                sparseArray.put(id, null);
            } else {
                sparseArray.put(id, view);
            }
        }
        WeakHashMap weakHashMap = fz2.f4305a;
        String transitionName = view.getTransitionName();
        if (transitionName != null) {
            if (c0942va2.containsKey(transitionName)) {
                c0942va2.put(transitionName, null);
            } else {
                c0942va2.put(transitionName, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                if (ig1Var.f5521a) {
                    int i = ig1Var.f5524d;
                    long[] jArr = ig1Var.f5522b;
                    Object[] objArr = ig1Var.f5523c;
                    int i2 = 0;
                    for (int i3 = 0; i3 < i; i3++) {
                        Object obj = objArr[i3];
                        if (obj != mb1.f7699d) {
                            if (i3 != i2) {
                                jArr[i2] = jArr[i3];
                                objArr[i2] = obj;
                                objArr[i3] = null;
                            }
                            i2++;
                        }
                    }
                    ig1Var.f5521a = false;
                    ig1Var.f5524d = i2;
                }
                if (v41.m7886e(ig1Var.f5522b, ig1Var.f5524d, itemIdAtPosition) < 0) {
                    view.setHasTransientState(true);
                    ig1Var.m4091d(view, itemIdAtPosition);
                    return;
                }
                View view2 = (View) ig1Var.m4089b(itemIdAtPosition);
                if (view2 != null) {
                    view2.setHasTransientState(false);
                    ig1Var.m4091d(null, itemIdAtPosition);
                }
            }
        }
    }

    /* JADX INFO: renamed from: q */
    public static C0942va m6304q() {
        ThreadLocal threadLocal = f9934G;
        C0942va c0942va = (C0942va) threadLocal.get();
        if (c0942va != null) {
            return c0942va;
        }
        C0942va c0942va2 = new C0942va(0);
        threadLocal.set(c0942va2);
        return c0942va2;
    }

    /* JADX INFO: renamed from: v */
    public static boolean m6305v(ws2 ws2Var, ws2 ws2Var2, String str) {
        Object obj = ws2Var.f14034a.get(str);
        Object obj2 = ws2Var2.f14034a.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return !obj.equals(obj2);
    }

    /* JADX INFO: renamed from: A */
    public void mo6306A() {
        m6313H();
        C0942va c0942vaM6304q = m6304q();
        ArrayList arrayList = this.f9936B;
        int size = arrayList.size();
        boolean z = false;
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            Animator animator = (Animator) obj;
            if (c0942vaM6304q.containsKey(animator)) {
                m6313H();
                if (animator != null) {
                    animator.addListener(new ak0(3, this, c0942vaM6304q, z));
                    long j = this.f9940c;
                    if (j >= 0) {
                        animator.setDuration(j);
                    }
                    long j2 = this.f9939b;
                    if (j2 >= 0) {
                        animator.setStartDelay(animator.getStartDelay() + j2);
                    }
                    TimeInterpolator timeInterpolator = this.f9941d;
                    if (timeInterpolator != null) {
                        animator.setInterpolator(timeInterpolator);
                    }
                    animator.addListener(new C0056b3(this, 9));
                    animator.start();
                }
            }
        }
        this.f9936B.clear();
        m6323m();
    }

    /* JADX INFO: renamed from: B */
    public void mo6307B(long j) {
        this.f9940c = j;
    }

    /* JADX INFO: renamed from: D */
    public void mo6309D(TimeInterpolator timeInterpolator) {
        this.f9941d = timeInterpolator;
    }

    /* JADX INFO: renamed from: E */
    public void mo6310E(sg1 sg1Var) {
        if (sg1Var == null) {
            this.f9937C = f9933F;
        } else {
            this.f9937C = sg1Var;
        }
    }

    /* JADX INFO: renamed from: G */
    public void mo6312G(long j) {
        this.f9939b = j;
    }

    /* JADX INFO: renamed from: H */
    public final void m6313H() {
        if (this.f9954w == 0) {
            m6329w(this, pt1.f10496b);
            this.f9956y = false;
        }
        this.f9954w++;
    }

    /* JADX INFO: renamed from: I */
    public String mo6314I(String str) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(getClass().getSimpleName());
        sb.append("@");
        sb.append(Integer.toHexString(hashCode()));
        sb.append(": ");
        if (this.f9940c != -1) {
            sb.append("dur(");
            sb.append(this.f9940c);
            sb.append(") ");
        }
        if (this.f9939b != -1) {
            sb.append("dly(");
            sb.append(this.f9939b);
            sb.append(") ");
        }
        if (this.f9941d != null) {
            sb.append("interp(");
            sb.append(this.f9941d);
            sb.append(") ");
        }
        ArrayList arrayList = this.f9942e;
        int size = arrayList.size();
        ArrayList arrayList2 = this.f9943f;
        if (size > 0 || arrayList2.size() > 0) {
            sb.append("tgts(");
            if (arrayList.size() > 0) {
                for (int i = 0; i < arrayList.size(); i++) {
                    if (i > 0) {
                        sb.append(", ");
                    }
                    sb.append(arrayList.get(i));
                }
            }
            if (arrayList2.size() > 0) {
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    if (i2 > 0) {
                        sb.append(", ");
                    }
                    sb.append(arrayList2.get(i2));
                }
            }
            sb.append(")");
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    public void m6315a(ns2 ns2Var) {
        if (this.f9935A == null) {
            this.f9935A = new ArrayList();
        }
        this.f9935A.add(ns2Var);
    }

    /* JADX INFO: renamed from: c */
    public void mo6316c() {
        ArrayList arrayList = this.f9952u;
        int size = arrayList.size();
        Animator[] animatorArr = (Animator[]) arrayList.toArray(this.f9953v);
        this.f9953v = f9931D;
        for (int i = size - 1; i >= 0; i--) {
            Animator animator = animatorArr[i];
            animatorArr[i] = null;
            animator.cancel();
        }
        this.f9953v = animatorArr;
        m6329w(this, pt1.f10498d);
    }

    /* JADX INFO: renamed from: d */
    public abstract void mo2266d(ws2 ws2Var);

    /* JADX INFO: renamed from: e */
    public final void m6317e(View view, boolean z) {
        if (view == null) {
            return;
        }
        view.getId();
        ArrayList arrayList = this.f9944m;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((Class) this.f9944m.get(i)).isInstance(view)) {
                    return;
                }
            }
        }
        if (view.getParent() instanceof ViewGroup) {
            ws2 ws2Var = new ws2(view);
            if (z) {
                mo2267g(ws2Var);
            } else {
                mo2266d(ws2Var);
            }
            ws2Var.f14036c.add(this);
            mo6318f(ws2Var);
            if (z) {
                m6303b(this.f9945n, view, ws2Var);
            } else {
                m6303b(this.f9946o, view, ws2Var);
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                m6317e(viewGroup.getChildAt(i2), z);
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public abstract void mo2267g(ws2 ws2Var);

    /* JADX INFO: renamed from: h */
    public final void m6319h(ViewGroup viewGroup, boolean z) {
        m6320i(z);
        ArrayList arrayList = this.f9942e;
        int size = arrayList.size();
        ArrayList arrayList2 = this.f9943f;
        if (size <= 0 && arrayList2.size() <= 0) {
            m6317e(viewGroup, z);
            return;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            View viewFindViewById = viewGroup.findViewById(((Integer) arrayList.get(i)).intValue());
            if (viewFindViewById != null) {
                ws2 ws2Var = new ws2(viewFindViewById);
                if (z) {
                    mo2267g(ws2Var);
                } else {
                    mo2266d(ws2Var);
                }
                ws2Var.f14036c.add(this);
                mo6318f(ws2Var);
                if (z) {
                    m6303b(this.f9945n, viewFindViewById, ws2Var);
                } else {
                    m6303b(this.f9946o, viewFindViewById, ws2Var);
                }
            }
        }
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            View view = (View) arrayList2.get(i2);
            ws2 ws2Var2 = new ws2(view);
            if (z) {
                mo2267g(ws2Var2);
            } else {
                mo2266d(ws2Var2);
            }
            ws2Var2.f14036c.add(this);
            mo6318f(ws2Var2);
            if (z) {
                m6303b(this.f9945n, view, ws2Var2);
            } else {
                m6303b(this.f9946o, view, ws2Var2);
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m6320i(boolean z) {
        if (z) {
            ((C0942va) this.f9945n.f5506b).clear();
            ((SparseArray) this.f9945n.f5507c).clear();
            ((ig1) this.f9945n.f5508d).m4088a();
        } else {
            ((C0942va) this.f9946o.f5506b).clear();
            ((SparseArray) this.f9946o.f5507c).clear();
            ((ig1) this.f9946o.f5508d).m4088a();
        }
    }

    @Override // 
    /* JADX INFO: renamed from: j */
    public os2 clone() {
        try {
            os2 os2Var = (os2) super.clone();
            os2Var.f9936B = new ArrayList();
            os2Var.f9945n = new if2(26);
            os2Var.f9946o = new if2(26);
            os2Var.f9949r = null;
            os2Var.f9950s = null;
            os2Var.f9957z = this;
            os2Var.f9935A = null;
            return os2Var;
        } catch (CloneNotSupportedException e) {
            qm0.m6797h(e);
            return null;
        }
    }

    /* JADX INFO: renamed from: k */
    public Animator mo2268k(ViewGroup viewGroup, ws2 ws2Var, ws2 ws2Var2) {
        return null;
    }

    /* JADX INFO: renamed from: l */
    public void mo6322l(ViewGroup viewGroup, if2 if2Var, if2 if2Var2, ArrayList arrayList, ArrayList arrayList2) {
        int i;
        int i2;
        View view;
        ws2 ws2Var;
        Animator animator;
        ws2 ws2Var2;
        C0942va c0942vaM6304q = m6304q();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        m6326p().getClass();
        int i3 = 0;
        while (i3 < size) {
            ws2 ws2Var3 = (ws2) arrayList.get(i3);
            ws2 ws2Var4 = (ws2) arrayList2.get(i3);
            if (ws2Var3 != null && !ws2Var3.f14036c.contains(this)) {
                ws2Var3 = null;
            }
            if (ws2Var4 != null && !ws2Var4.f14036c.contains(this)) {
                ws2Var4 = null;
            }
            if ((ws2Var3 != null || ws2Var4 != null) && (ws2Var3 == null || ws2Var4 == null || mo2270t(ws2Var3, ws2Var4))) {
                Animator animatorMo2268k = mo2268k(viewGroup, ws2Var3, ws2Var4);
                if (animatorMo2268k != null) {
                    String str = this.f9938a;
                    if (ws2Var4 != null) {
                        view = ws2Var4.f14035b;
                        String[] strArrMo2269r = mo2269r();
                        if (strArrMo2269r != null && strArrMo2269r.length > 0) {
                            ws2Var2 = new ws2(view);
                            ws2 ws2Var5 = (ws2) ((C0942va) if2Var2.f5506b).get(view);
                            i = size;
                            if (ws2Var5 != null) {
                                int i4 = 0;
                                while (i4 < strArrMo2269r.length) {
                                    String str2 = strArrMo2269r[i4];
                                    int i5 = i3;
                                    ws2Var2.f14034a.put(str2, ws2Var5.f14034a.get(str2));
                                    i4++;
                                    i3 = i5;
                                    ws2Var5 = ws2Var5;
                                }
                            }
                            i2 = i3;
                            int i6 = c0942vaM6304q.f277c;
                            int i7 = 0;
                            while (true) {
                                if (i7 >= i6) {
                                    animator = animatorMo2268k;
                                    break;
                                }
                                ms2 ms2Var = (ms2) c0942vaM6304q.get((Animator) c0942vaM6304q.m213g(i7));
                                if (ms2Var.f8009c != null && ms2Var.f8007a == view && ms2Var.f8008b.equals(str) && ms2Var.f8009c.equals(ws2Var2)) {
                                    animator = null;
                                    break;
                                }
                                i7++;
                            }
                        } else {
                            i = size;
                            i2 = i3;
                            animator = animatorMo2268k;
                            ws2Var2 = null;
                        }
                        animatorMo2268k = animator;
                        ws2Var = ws2Var2;
                    } else {
                        i = size;
                        i2 = i3;
                        view = ws2Var3.f14035b;
                        ws2Var = null;
                    }
                    if (animatorMo2268k != null) {
                        WindowId windowId = viewGroup.getWindowId();
                        ms2 ms2Var2 = new ms2();
                        ms2Var2.f8007a = view;
                        ms2Var2.f8008b = str;
                        ms2Var2.f8009c = ws2Var;
                        ms2Var2.f8010d = windowId;
                        ms2Var2.f8011e = this;
                        ms2Var2.f8012f = animatorMo2268k;
                        c0942vaM6304q.put(animatorMo2268k, ms2Var2);
                        this.f9936B.add(animatorMo2268k);
                    }
                }
                i3 = i2 + 1;
                size = i;
            }
            i = size;
            i2 = i3;
            i3 = i2 + 1;
            size = i;
        }
        if (sparseIntArray.size() != 0) {
            for (int i8 = 0; i8 < sparseIntArray.size(); i8++) {
                ms2 ms2Var3 = (ms2) c0942vaM6304q.get((Animator) this.f9936B.get(sparseIntArray.keyAt(i8)));
                ms2Var3.f8012f.setStartDelay(ms2Var3.f8012f.getStartDelay() + (((long) sparseIntArray.valueAt(i8)) - Long.MAX_VALUE));
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m6323m() {
        int i = this.f9954w - 1;
        this.f9954w = i;
        if (i == 0) {
            m6329w(this, pt1.f10497c);
            for (int i2 = 0; i2 < ((ig1) this.f9945n.f5508d).m4092e(); i2++) {
                View view = (View) ((ig1) this.f9945n.f5508d).m4093f(i2);
                if (view != null) {
                    view.setHasTransientState(false);
                }
            }
            for (int i3 = 0; i3 < ((ig1) this.f9946o.f5508d).m4092e(); i3++) {
                View view2 = (View) ((ig1) this.f9946o.f5508d).m4093f(i3);
                if (view2 != null) {
                    view2.setHasTransientState(false);
                }
            }
            this.f9956y = true;
        }
    }

    /* JADX INFO: renamed from: n */
    public void mo6324n() {
        ArrayList arrayList = this.f9944m;
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        if (!arrayList.contains(TextView.class)) {
            arrayList.add(TextView.class);
        }
        this.f9944m = arrayList;
    }

    /* JADX INFO: renamed from: o */
    public final ws2 m6325o(View view, boolean z) {
        C0721pd c0721pd = this.f9947p;
        if (c0721pd != null) {
            return c0721pd.m6325o(view, z);
        }
        ArrayList arrayList = z ? this.f9949r : this.f9950s;
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            }
            ws2 ws2Var = (ws2) arrayList.get(i);
            if (ws2Var == null) {
                return null;
            }
            if (ws2Var.f14035b == view) {
                break;
            }
            i++;
        }
        if (i >= 0) {
            return (ws2) (z ? this.f9950s : this.f9949r).get(i);
        }
        return null;
    }

    /* JADX INFO: renamed from: p */
    public final os2 m6326p() {
        C0721pd c0721pd = this.f9947p;
        return c0721pd != null ? c0721pd.m6326p() : this;
    }

    /* JADX INFO: renamed from: r */
    public String[] mo2269r() {
        return null;
    }

    /* JADX INFO: renamed from: s */
    public final ws2 m6327s(View view, boolean z) {
        C0721pd c0721pd = this.f9947p;
        if (c0721pd != null) {
            return c0721pd.m6327s(view, z);
        }
        return (ws2) ((C0942va) (z ? this.f9945n : this.f9946o).f5506b).get(view);
    }

    /* JADX INFO: renamed from: t */
    public boolean mo2270t(ws2 ws2Var, ws2 ws2Var2) {
        if (ws2Var != null && ws2Var2 != null) {
            String[] strArrMo2269r = mo2269r();
            if (strArrMo2269r != null) {
                for (String str : strArrMo2269r) {
                    if (m6305v(ws2Var, ws2Var2, str)) {
                        return true;
                    }
                }
            } else {
                Iterator it = ws2Var.f14034a.keySet().iterator();
                while (it.hasNext()) {
                    if (m6305v(ws2Var, ws2Var2, (String) it.next())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final String toString() {
        return mo6314I("");
    }

    /* JADX INFO: renamed from: u */
    public final boolean m6328u(View view) {
        int id = view.getId();
        ArrayList arrayList = this.f9944m;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((Class) this.f9944m.get(i)).isInstance(view)) {
                    return false;
                }
            }
        }
        ArrayList arrayList2 = this.f9942e;
        int size2 = arrayList2.size();
        ArrayList arrayList3 = this.f9943f;
        return (size2 == 0 && arrayList3.size() == 0) || arrayList2.contains(Integer.valueOf(id)) || arrayList3.contains(view);
    }

    /* JADX INFO: renamed from: w */
    public final void m6329w(os2 os2Var, pt1 pt1Var) {
        os2 os2Var2 = this.f9957z;
        if (os2Var2 != null) {
            os2Var2.m6329w(os2Var, pt1Var);
        }
        ArrayList arrayList = this.f9935A;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        int size = this.f9935A.size();
        ns2[] ns2VarArr = this.f9951t;
        if (ns2VarArr == null) {
            ns2VarArr = new ns2[size];
        }
        this.f9951t = null;
        ns2[] ns2VarArr2 = (ns2[]) this.f9935A.toArray(ns2VarArr);
        for (int i = 0; i < size; i++) {
            ns2 ns2Var = ns2VarArr2[i];
            switch (pt1Var.f10501a) {
                case gx2.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                    ns2Var.mo1407e(os2Var);
                    break;
                case gx2.FIELD_REFERENCE_VALUE_FIELD_NUMBER /* 19 */:
                    ns2Var.mo1406d(os2Var);
                    break;
                case gx2.FUNCTION_VALUE_FIELD_NUMBER /* 20 */:
                    ns2Var.mo1408f(os2Var);
                    break;
                case gx2.PIPELINE_VALUE_FIELD_NUMBER /* 21 */:
                    ns2Var.mo1404b();
                    break;
                default:
                    ns2Var.mo1405c();
                    break;
            }
            ns2VarArr2[i] = null;
        }
        this.f9951t = ns2VarArr2;
    }

    /* JADX INFO: renamed from: x */
    public void mo6330x(View view) {
        if (this.f9956y) {
            return;
        }
        ArrayList arrayList = this.f9952u;
        int size = arrayList.size();
        Animator[] animatorArr = (Animator[]) arrayList.toArray(this.f9953v);
        this.f9953v = f9931D;
        for (int i = size - 1; i >= 0; i--) {
            Animator animator = animatorArr[i];
            animatorArr[i] = null;
            animator.pause();
        }
        this.f9953v = animatorArr;
        m6329w(this, pt1.f10499e);
        this.f9955x = true;
    }

    /* JADX INFO: renamed from: y */
    public os2 mo6331y(ns2 ns2Var) {
        os2 os2Var;
        ArrayList arrayList = this.f9935A;
        if (arrayList != null) {
            if (!arrayList.remove(ns2Var) && (os2Var = this.f9957z) != null) {
                os2Var.mo6331y(ns2Var);
            }
            if (this.f9935A.size() == 0) {
                this.f9935A = null;
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: z */
    public void mo6332z(View view) {
        if (this.f9955x) {
            if (!this.f9956y) {
                ArrayList arrayList = this.f9952u;
                int size = arrayList.size();
                Animator[] animatorArr = (Animator[]) arrayList.toArray(this.f9953v);
                this.f9953v = f9931D;
                for (int i = size - 1; i >= 0; i--) {
                    Animator animator = animatorArr[i];
                    animatorArr[i] = null;
                    animator.resume();
                }
                this.f9953v = animatorArr;
                m6329w(this, pt1.f10500f);
            }
            this.f9955x = false;
        }
    }

    /* JADX INFO: renamed from: F */
    public void mo6311F() {
    }

    /* JADX INFO: renamed from: C */
    public void mo6308C(k61 k61Var) {
    }

    /* JADX INFO: renamed from: f */
    public void mo6318f(ws2 ws2Var) {
    }
}
