package p000;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: j4 */
/* JADX INFO: loaded from: classes.dex */
public final class C0482j4 {

    /* JADX INFO: renamed from: a */
    public int f5987a;

    /* JADX INFO: renamed from: b */
    public final Object f5988b;

    /* JADX INFO: renamed from: c */
    public final Object f5989c;

    /* JADX INFO: renamed from: d */
    public Object f5990d;

    /* JADX INFO: renamed from: e */
    public Object f5991e;

    /* JADX INFO: renamed from: f */
    public Object f5992f;

    public C0482j4(wz1 wz1Var) {
        this.f5988b = new ny1(30);
        this.f5989c = new ArrayList();
        this.f5990d = new ArrayList();
        this.f5987a = 0;
        this.f5991e = wz1Var;
        this.f5992f = new my0(this, 26);
    }

    /* JADX INFO: renamed from: A */
    public void m4342A() {
        ((ob2) this.f5988b).m5835b("INSERT OR REPLACE INTO mutation_queues (uid, last_acknowledged_batch_id, last_stream_token) VALUES (?, ?, ?)", (String) this.f5991e, -1, ((AbstractC0074bl) this.f5992f).m1087H());
    }

    /* JADX INFO: renamed from: a */
    public void m4343a() {
        View view = (View) this.f5988b;
        Drawable background = view.getBackground();
        if (background != null) {
            if (((C0963vv) this.f5990d) != null) {
                if (((C0963vv) this.f5992f) == null) {
                    this.f5992f = new C0963vv();
                }
                C0963vv c0963vv = (C0963vv) this.f5992f;
                c0963vv.f13555c = null;
                c0963vv.f13554b = false;
                c0963vv.f13556d = null;
                c0963vv.f13553a = false;
                WeakHashMap weakHashMap = fz2.f4305a;
                ColorStateList backgroundTintList = view.getBackgroundTintList();
                if (backgroundTintList != null) {
                    c0963vv.f13554b = true;
                    c0963vv.f13555c = backgroundTintList;
                }
                PorterDuff.Mode backgroundTintMode = view.getBackgroundTintMode();
                if (backgroundTintMode != null) {
                    c0963vv.f13553a = true;
                    c0963vv.f13556d = backgroundTintMode;
                }
                if (c0963vv.f13554b || c0963vv.f13553a) {
                    C0902u7.m7649e(background, c0963vv, view.getDrawableState());
                    return;
                }
            }
            C0963vv c0963vv2 = (C0963vv) this.f5991e;
            if (c0963vv2 != null) {
                C0902u7.m7649e(background, c0963vv2, view.getDrawableState());
                return;
            }
            C0963vv c0963vv3 = (C0963vv) this.f5990d;
            if (c0963vv3 != null) {
                C0902u7.m7649e(background, c0963vv3, view.getDrawableState());
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m4344b(int i) {
        ArrayList arrayList = (ArrayList) this.f5990d;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            C0447i4 c0447i4 = (C0447i4) arrayList.get(i2);
            int i3 = c0447i4.f5353a;
            if (i3 != 8) {
                if (i3 == 1) {
                    int i4 = c0447i4.f5354b;
                    int i5 = c0447i4.f5356d + i4;
                    while (i4 < i5) {
                        if (m4350h(i4, i2 + 1) == i) {
                            return true;
                        }
                        i4++;
                    }
                } else {
                    continue;
                }
            } else {
                if (m4350h(c0447i4.f5356d, i2 + 1) == i) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public void m4345c() {
        ArrayList arrayList = (ArrayList) this.f5990d;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((wz1) this.f5991e).m8415r((C0447i4) arrayList.get(i));
        }
        m4363u(arrayList);
        this.f5987a = 0;
    }

    /* JADX INFO: renamed from: d */
    public void m4346d() {
        wz1 wz1Var = (wz1) this.f5991e;
        m4345c();
        ArrayList arrayList = (ArrayList) this.f5989c;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            C0447i4 c0447i4 = (C0447i4) arrayList.get(i);
            int i2 = c0447i4.f5353a;
            if (i2 == 1) {
                wz1Var.m8415r(c0447i4);
                wz1Var.m8418v(c0447i4.f5354b, c0447i4.f5356d);
            } else if (i2 == 2) {
                wz1Var.m8415r(c0447i4);
                int i3 = c0447i4.f5354b;
                int i4 = c0447i4.f5356d;
                RecyclerView recyclerView = (RecyclerView) wz1Var.f14159b;
                recyclerView.m507M(i3, i4, true);
                recyclerView.f780p0 = true;
                recyclerView.f774m0.f8222c += i4;
            } else if (i2 == 4) {
                wz1Var.m8415r(c0447i4);
                wz1Var.m8417u(c0447i4.f5354b, c0447i4.f5355c, c0447i4.f5356d);
            } else if (i2 == 8) {
                wz1Var.m8415r(c0447i4);
                wz1Var.m8419w(c0447i4.f5354b, c0447i4.f5356d);
            }
        }
        m4363u(arrayList);
        this.f5987a = 0;
    }

    /* JADX INFO: renamed from: e */
    public op1 m4347e(byte[] bArr, int i) {
        C0777qv c0777qv = (C0777qv) this.f5989c;
        try {
            if (bArr.length < 1000000) {
                return c0777qv.m6862C(c43.m1294F(bArr));
            }
            ArrayList arrayList = new ArrayList();
            C1100zk c1100zk = AbstractC0074bl.f1327b;
            arrayList.add(AbstractC0074bl.m1078w(bArr, 0, bArr.length));
            boolean z = true;
            while (z) {
                int size = (arrayList.size() * 1000000) + 1;
                s31 s31VarM5840g = ((ob2) this.f5988b).m5840g("SELECT SUBSTR(mutations, ?, ?) FROM mutations WHERE uid = ? AND batch_id = ?");
                s31VarM5840g.m7203m(Integer.valueOf(size), 1000000, (String) this.f5991e, Integer.valueOf(i));
                Cursor cursorM7194V = s31VarM5840g.m7194V();
                try {
                    if (cursorM7194V.moveToFirst()) {
                        byte[] blob = cursorM7194V.getBlob(0);
                        C1100zk c1100zk2 = AbstractC0074bl.f1327b;
                        arrayList.add(AbstractC0074bl.m1078w(blob, 0, blob.length));
                        if (blob.length < 1000000) {
                            z = false;
                        }
                    }
                    cursorM7194V.close();
                } catch (Throwable th) {
                    if (cursorM7194V != null) {
                        try {
                            cursorM7194V.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            }
            C1100zk c1100zk3 = AbstractC0074bl.f1327b;
            int size2 = arrayList.size();
            return c0777qv.m6862C(c43.m1293E(size2 == 0 ? AbstractC0074bl.f1327b : AbstractC0074bl.m1075q(size2, arrayList.iterator())));
        } catch (f81 e) {
            iw2.m4262l("MutationBatch failed to parse: %s", e);
            throw null;
        }
    }

    /* JADX INFO: renamed from: f */
    public void m4348f(C0447i4 c0447i4) {
        int i;
        ny1 ny1Var = (ny1) this.f5988b;
        int i2 = c0447i4.f5353a;
        if (i2 == 1 || i2 == 8) {
            pt1.m6581o("should not dispatch add or move for pre layout");
            return;
        }
        int iM4368z = m4368z(c0447i4.f5354b, i2);
        int i3 = c0447i4.f5354b;
        int i4 = c0447i4.f5353a;
        if (i4 == 2) {
            i = 0;
        } else {
            if (i4 != 4) {
                p41.m6413m(c0447i4, "op should be remove or update.");
                return;
            }
            i = 1;
        }
        int i5 = 1;
        for (int i6 = 1; i6 < c0447i4.f5356d; i6++) {
            int iM4368z2 = m4368z((i * i6) + c0447i4.f5354b, c0447i4.f5353a);
            int i7 = c0447i4.f5353a;
            if (i7 == 2 ? iM4368z2 != iM4368z : !(i7 == 4 && iM4368z2 == iM4368z + 1)) {
                C0447i4 c0447i4M4356n = m4356n(c0447i4.f5355c, i7, iM4368z, i5);
                m4349g(c0447i4M4356n, i3);
                c0447i4M4356n.f5355c = null;
                ny1Var.mo5507c(c0447i4M4356n);
                if (c0447i4.f5353a == 4) {
                    i3 += i5;
                }
                i5 = 1;
                iM4368z = iM4368z2;
            } else {
                i5++;
            }
        }
        Object obj = c0447i4.f5355c;
        c0447i4.f5355c = null;
        ny1Var.mo5507c(c0447i4);
        if (i5 > 0) {
            C0447i4 c0447i4M4356n2 = m4356n(obj, c0447i4.f5353a, iM4368z, i5);
            m4349g(c0447i4M4356n2, i3);
            c0447i4M4356n2.f5355c = null;
            ny1Var.mo5507c(c0447i4M4356n2);
        }
    }

    /* JADX INFO: renamed from: g */
    public void m4349g(C0447i4 c0447i4, int i) {
        wz1 wz1Var = (wz1) this.f5991e;
        wz1Var.m8415r(c0447i4);
        int i2 = c0447i4.f5353a;
        if (i2 != 2) {
            if (i2 != 4) {
                pt1.m6581o("only remove and update ops can be dispatched in first pass");
                return;
            } else {
                wz1Var.m8417u(i, c0447i4.f5355c, c0447i4.f5356d);
                return;
            }
        }
        int i3 = c0447i4.f5356d;
        RecyclerView recyclerView = (RecyclerView) wz1Var.f14159b;
        recyclerView.m507M(i, i3, true);
        recyclerView.f780p0 = true;
        recyclerView.f774m0.f8222c += i3;
    }

    /* JADX INFO: renamed from: h */
    public int m4350h(int i, int i2) {
        ArrayList arrayList = (ArrayList) this.f5990d;
        int size = arrayList.size();
        while (i2 < size) {
            C0447i4 c0447i4 = (C0447i4) arrayList.get(i2);
            int i3 = c0447i4.f5353a;
            int i4 = c0447i4.f5354b;
            if (i3 == 8) {
                if (i4 == i) {
                    i = c0447i4.f5356d;
                } else {
                    if (i4 < i) {
                        i--;
                    }
                    if (c0447i4.f5356d <= i) {
                        i++;
                    }
                }
            } else if (i4 > i) {
                continue;
            } else if (i3 == 2) {
                int i5 = c0447i4.f5356d;
                if (i < i4 + i5) {
                    return -1;
                }
                i -= i5;
            } else if (i3 == 1) {
                i += c0447i4.f5356d;
            }
            i2++;
        }
        return i;
    }

    /* JADX INFO: renamed from: i */
    public List m4351i() {
        ArrayList arrayList = new ArrayList();
        s31 s31VarM5840g = ((ob2) this.f5988b).m5840g("SELECT batch_id, SUBSTR(mutations, 1, ?) FROM mutations WHERE uid = ? ORDER BY batch_id ASC");
        s31VarM5840g.m7203m(1000000, (String) this.f5991e);
        Cursor cursorM7194V = s31VarM5840g.m7194V();
        while (cursorM7194V.moveToNext()) {
            try {
                arrayList.add(m4347e(cursorM7194V.getBlob(1), cursorM7194V.getInt(0)));
            } catch (Throwable th) {
                if (cursorM7194V != null) {
                    try {
                        cursorM7194V.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }
        cursorM7194V.close();
        return arrayList;
    }

    /* JADX INFO: renamed from: j */
    public ColorStateList m4352j() {
        C0963vv c0963vv = (C0963vv) this.f5991e;
        if (c0963vv != null) {
            return (ColorStateList) c0963vv.f13555c;
        }
        return null;
    }

    /* JADX INFO: renamed from: k */
    public PorterDuff.Mode m4353k() {
        C0963vv c0963vv = (C0963vv) this.f5991e;
        if (c0963vv != null) {
            return (PorterDuff.Mode) c0963vv.f13556d;
        }
        return null;
    }

    /* JADX INFO: renamed from: l */
    public boolean m4354l() {
        return ((ArrayList) this.f5989c).size() > 0;
    }

    /* JADX INFO: renamed from: m */
    public void m4355m(AttributeSet attributeSet, int i) {
        ColorStateList colorStateListM7663g;
        View view = (View) this.f5988b;
        Context context = view.getContext();
        int[] iArr = k32.f6530z;
        s31 s31VarM7171L = s31.m7171L(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) s31VarM7171L.f11802c;
        View view2 = (View) this.f5988b;
        fz2.m3212l(view2, view2.getContext(), iArr, attributeSet, (TypedArray) s31VarM7171L.f11802c, i);
        try {
            if (typedArray.hasValue(0)) {
                this.f5987a = typedArray.getResourceId(0, -1);
                C0902u7 c0902u7 = (C0902u7) this.f5989c;
                Context context2 = view.getContext();
                int i2 = this.f5987a;
                synchronized (c0902u7) {
                    colorStateListM7663g = c0902u7.f12683a.m7663g(context2, i2);
                }
                if (colorStateListM7663g != null) {
                    m4365w(colorStateListM7663g);
                }
            }
            if (typedArray.hasValue(1)) {
                view.setBackgroundTintList(s31VarM7171L.m7211v(1));
            }
            if (typedArray.hasValue(2)) {
                view.setBackgroundTintMode(pc0.m6445c(typedArray.getInt(2, -1), null));
            }
            s31VarM7171L.m7189Q();
        } catch (Throwable th) {
            s31VarM7171L.m7189Q();
            throw th;
        }
    }

    /* JADX INFO: renamed from: n */
    public C0447i4 m4356n(Object obj, int i, int i2, int i3) {
        C0447i4 c0447i4 = (C0447i4) ((ny1) this.f5988b).mo5508f();
        if (c0447i4 != null) {
            c0447i4.f5353a = i;
            c0447i4.f5354b = i2;
            c0447i4.f5356d = i3;
            c0447i4.f5355c = obj;
            return c0447i4;
        }
        C0447i4 c0447i5 = new C0447i4();
        c0447i5.f5353a = i;
        c0447i5.f5354b = i2;
        c0447i5.f5356d = i3;
        c0447i5.f5355c = obj;
        return c0447i5;
    }

    /* JADX INFO: renamed from: o */
    public void m4357o() {
        this.f5987a = -1;
        m4365w(null);
        m4343a();
    }

    /* JADX INFO: renamed from: p */
    public void m4358p(int i) {
        ColorStateList colorStateListM7663g;
        this.f5987a = i;
        C0902u7 c0902u7 = (C0902u7) this.f5989c;
        if (c0902u7 != null) {
            Context context = ((View) this.f5988b).getContext();
            synchronized (c0902u7) {
                colorStateListM7663g = c0902u7.f12683a.m7663g(context, i);
            }
        } else {
            colorStateListM7663g = null;
        }
        m4365w(colorStateListM7663g);
        m4343a();
    }

    /* JADX INFO: renamed from: q */
    public void m4359q() {
        ob2 ob2Var = (ob2) this.f5988b;
        s31 s31VarM5840g = ob2Var.m5840g("SELECT batch_id FROM mutations WHERE uid = ? LIMIT 1");
        String str = (String) this.f5991e;
        s31VarM5840g.m7203m(str);
        Cursor cursorM7194V = s31VarM5840g.m7194V();
        try {
            boolean zMoveToFirst = cursorM7194V.moveToFirst();
            cursorM7194V.close();
            if (zMoveToFirst) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            s31 s31VarM5840g2 = ob2Var.m5840g("SELECT path FROM document_mutations WHERE uid = ?");
            s31VarM5840g2.m7203m(str);
            Cursor cursorM7194V2 = s31VarM5840g2.m7194V();
            while (cursorM7194V2.moveToNext()) {
                try {
                    arrayList.add(mb1.m5302f(cursorM7194V2.getString(0)));
                } catch (Throwable th) {
                    if (cursorM7194V2 != null) {
                        try {
                            cursorM7194V2.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            }
            cursorM7194V2.close();
            iw2.m4271v(arrayList.isEmpty(), "Document leak -- detected dangling mutation references when queue is empty. Dangling keys: %s", arrayList);
        } catch (Throwable th3) {
            if (cursorM7194V != null) {
                try {
                    cursorM7194V.close();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
            }
            throw th3;
        }
    }

    /* JADX INFO: renamed from: r */
    public s31 m4360r() {
        this.f5987a++;
        Iterator it = (Iterator) this.f5992f;
        List list = (List) this.f5991e;
        ArrayList arrayList = new ArrayList(list);
        for (int i = 0; it.hasNext() && i < 900 - list.size(); i++) {
            arrayList.add(it.next());
        }
        Object[] array = arrayList.toArray();
        s31 s31VarM5840g = ((ob2) this.f5988b).m5840g(((String) this.f5989c) + ((Object) jw2.m4609f("?", array.length, ", ")) + ((String) this.f5990d));
        s31VarM5840g.m7203m(array);
        return s31VarM5840g;
    }

    /* JADX INFO: renamed from: s */
    public void m4361s(C0447i4 c0447i4) {
        wz1 wz1Var = (wz1) this.f5991e;
        ((ArrayList) this.f5990d).add(c0447i4);
        int i = c0447i4.f5353a;
        if (i == 1) {
            wz1Var.m8418v(c0447i4.f5354b, c0447i4.f5356d);
            return;
        }
        if (i == 2) {
            int i2 = c0447i4.f5354b;
            int i3 = c0447i4.f5356d;
            RecyclerView recyclerView = (RecyclerView) wz1Var.f14159b;
            recyclerView.m507M(i2, i3, false);
            recyclerView.f780p0 = true;
            return;
        }
        if (i == 4) {
            wz1Var.m8417u(c0447i4.f5354b, c0447i4.f5355c, c0447i4.f5356d);
        } else if (i == 8) {
            wz1Var.m8419w(c0447i4.f5354b, c0447i4.f5356d);
        } else {
            p41.m6413m(c0447i4, "Unknown update op type for ");
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x018c  */
    /* JADX WARN: Code duplicated, block: B:103:0x019a  */
    /* JADX WARN: Code duplicated, block: B:104:0x019e  */
    /* JADX WARN: Code duplicated, block: B:186:0x00b1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:187:0x0132 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:190:0x0125 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:191:0x01a3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:200:0x0015 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:204:0x0015 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x007c  */
    /* JADX WARN: Code duplicated, block: B:30:0x0081  */
    /* JADX WARN: Code duplicated, block: B:32:0x0086  */
    /* JADX WARN: Code duplicated, block: B:36:0x009d  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:75:0x0134  */
    /* JADX WARN: Code duplicated, block: B:76:0x0136  */
    /* JADX WARN: Code duplicated, block: B:78:0x013c  */
    /* JADX WARN: Code duplicated, block: B:81:0x0147  */
    /* JADX WARN: Code duplicated, block: B:84:0x0152  */
    /* JADX WARN: Code duplicated, block: B:87:0x015d  */
    /* JADX WARN: Code duplicated, block: B:88:0x0163  */
    /* JADX WARN: Code duplicated, block: B:89:0x0165  */
    /* JADX WARN: Code duplicated, block: B:91:0x016b  */
    /* JADX WARN: Code duplicated, block: B:94:0x0176  */
    /* JADX WARN: Code duplicated, block: B:97:0x0181  */
    /* JADX INFO: renamed from: t */
    public void m4362t() {
        boolean z;
        byte b;
        C0447i4 c0447i4M4356n;
        int i;
        int i2;
        int i3;
        C0447i4 c0447i4M4356n2;
        boolean z2;
        boolean z3;
        Object obj;
        C0447i4 c0447i4;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        ny1 ny1Var = (ny1) this.f5988b;
        wz1 wz1Var = (wz1) this.f5991e;
        my0 my0Var = (my0) this.f5992f;
        ArrayList arrayList = (ArrayList) this.f5989c;
        my0Var.getClass();
        while (true) {
            int size = arrayList.size() - 1;
            boolean z4 = false;
            while (true) {
                if (size < 0) {
                    size = -1;
                    break;
                }
                if (((C0447i4) arrayList.get(size)).f5353a == 8) {
                    if (z4) {
                        break;
                    }
                } else {
                    z4 = true;
                }
                size--;
            }
            if (size == -1) {
                break;
            }
            int i12 = size + 1;
            C0482j4 c0482j4 = (C0482j4) my0Var.f8105b;
            ny1 ny1Var2 = (ny1) c0482j4.f5988b;
            C0447i4 c0447i5 = (C0447i4) arrayList.get(size);
            C0447i4 c0447i6 = (C0447i4) arrayList.get(i12);
            int i13 = c0447i6.f5353a;
            if (i13 == 1) {
                int i14 = c0447i5.f5356d;
                int i15 = c0447i6.f5354b;
                int i16 = i14 < i15 ? -1 : 0;
                int i17 = c0447i5.f5354b;
                if (i17 < i15) {
                    i16++;
                }
                if (i15 <= i17) {
                    c0447i5.f5354b = i17 + c0447i6.f5356d;
                }
                int i18 = c0447i6.f5354b;
                if (i18 <= i14) {
                    c0447i5.f5356d = i14 + c0447i6.f5356d;
                }
                c0447i6.f5354b = i18 + i16;
                arrayList.set(size, c0447i6);
                arrayList.set(i12, c0447i5);
            } else if (i13 == 2) {
                int i19 = c0447i5.f5354b;
                int i20 = c0447i5.f5356d;
                int i21 = c0447i6.f5354b;
                if (i19 < i20) {
                    if (i21 == i19 && c0447i6.f5356d == i20 - i19) {
                        z2 = false;
                        z3 = true;
                    } else {
                        z2 = false;
                        z3 = false;
                    }
                } else if (i21 == i20 + 1 && c0447i6.f5356d == i19 - i20) {
                    z2 = true;
                    z3 = true;
                } else {
                    z2 = true;
                    z3 = false;
                }
                if (i20 < i21) {
                    c0447i6.f5354b = i21 - 1;
                } else {
                    int i22 = c0447i6.f5356d;
                    if (i20 < i21 + i22) {
                        c0447i6.f5356d = i22 - 1;
                        c0447i5.f5353a = 2;
                        c0447i5.f5356d = 1;
                        if (c0447i6.f5356d == 0) {
                            arrayList.remove(i12);
                            c0447i6.f5355c = null;
                            ny1Var2.mo5507c(c0447i6);
                        }
                    }
                }
                int i23 = c0447i5.f5354b;
                int i24 = c0447i6.f5354b;
                if (i23 <= i24) {
                    c0447i6.f5354b = i24 + 1;
                } else {
                    int i25 = i24 + c0447i6.f5356d;
                    if (i23 < i25) {
                        obj = null;
                        C0447i4 c0447i4M4356n3 = c0482j4.m4356n(null, 2, i23 + 1, i25 - i23);
                        c0447i6.f5356d = c0447i5.f5354b - c0447i6.f5354b;
                        c0447i4 = c0447i4M4356n3;
                    }
                    if (z3) {
                        arrayList.set(size, c0447i6);
                        arrayList.remove(i12);
                        c0447i5.f5355c = obj;
                        ny1Var2.mo5507c(c0447i5);
                    } else {
                        if (z2) {
                            if (c0447i4 != null) {
                                i10 = c0447i5.f5354b;
                                if (i10 > c0447i4.f5354b) {
                                    c0447i5.f5354b = i10 - c0447i4.f5356d;
                                }
                                i11 = c0447i5.f5356d;
                                if (i11 > c0447i4.f5354b) {
                                    c0447i5.f5356d = i11 - c0447i4.f5356d;
                                }
                            }
                            i8 = c0447i5.f5354b;
                            if (i8 > c0447i6.f5354b) {
                                c0447i5.f5354b = i8 - c0447i6.f5356d;
                            }
                            i9 = c0447i5.f5356d;
                            if (i9 > c0447i6.f5354b) {
                                c0447i5.f5356d = i9 - c0447i6.f5356d;
                            }
                        } else {
                            if (c0447i4 != null) {
                                i6 = c0447i5.f5354b;
                                if (i6 >= c0447i4.f5354b) {
                                    c0447i5.f5354b = i6 - c0447i4.f5356d;
                                }
                                i7 = c0447i5.f5356d;
                                if (i7 >= c0447i4.f5354b) {
                                    c0447i5.f5356d = i7 - c0447i4.f5356d;
                                }
                            }
                            i4 = c0447i5.f5354b;
                            if (i4 >= c0447i6.f5354b) {
                                c0447i5.f5354b = i4 - c0447i6.f5356d;
                            }
                            i5 = c0447i5.f5356d;
                            if (i5 >= c0447i6.f5354b) {
                                c0447i5.f5356d = i5 - c0447i6.f5356d;
                            }
                        }
                        arrayList.set(size, c0447i6);
                        if (c0447i5.f5354b != c0447i5.f5356d) {
                            arrayList.set(i12, c0447i5);
                        } else {
                            arrayList.remove(i12);
                        }
                        if (c0447i4 != null) {
                            arrayList.add(size, c0447i4);
                        }
                    }
                }
                obj = null;
                c0447i4 = null;
                if (z3) {
                    arrayList.set(size, c0447i6);
                    arrayList.remove(i12);
                    c0447i5.f5355c = obj;
                    ny1Var2.mo5507c(c0447i5);
                } else {
                    if (z2) {
                        if (c0447i4 != null) {
                            i10 = c0447i5.f5354b;
                            if (i10 > c0447i4.f5354b) {
                                c0447i5.f5354b = i10 - c0447i4.f5356d;
                            }
                            i11 = c0447i5.f5356d;
                            if (i11 > c0447i4.f5354b) {
                                c0447i5.f5356d = i11 - c0447i4.f5356d;
                            }
                        }
                        i8 = c0447i5.f5354b;
                        if (i8 > c0447i6.f5354b) {
                            c0447i5.f5354b = i8 - c0447i6.f5356d;
                        }
                        i9 = c0447i5.f5356d;
                        if (i9 > c0447i6.f5354b) {
                            c0447i5.f5356d = i9 - c0447i6.f5356d;
                        }
                    } else {
                        if (c0447i4 != null) {
                            i6 = c0447i5.f5354b;
                            if (i6 >= c0447i4.f5354b) {
                                c0447i5.f5354b = i6 - c0447i4.f5356d;
                            }
                            i7 = c0447i5.f5356d;
                            if (i7 >= c0447i4.f5354b) {
                                c0447i5.f5356d = i7 - c0447i4.f5356d;
                            }
                        }
                        i4 = c0447i5.f5354b;
                        if (i4 >= c0447i6.f5354b) {
                            c0447i5.f5354b = i4 - c0447i6.f5356d;
                        }
                        i5 = c0447i5.f5356d;
                        if (i5 >= c0447i6.f5354b) {
                            c0447i5.f5356d = i5 - c0447i6.f5356d;
                        }
                    }
                    arrayList.set(size, c0447i6);
                    if (c0447i5.f5354b != c0447i5.f5356d) {
                        arrayList.set(i12, c0447i5);
                    } else {
                        arrayList.remove(i12);
                    }
                    if (c0447i4 != null) {
                        arrayList.add(size, c0447i4);
                    }
                }
            } else if (i13 == 4) {
                int i26 = c0447i5.f5356d;
                int i27 = c0447i6.f5354b;
                if (i26 < i27) {
                    c0447i6.f5354b = i27 - 1;
                } else {
                    int i28 = c0447i6.f5356d;
                    if (i26 < i27 + i28) {
                        c0447i6.f5356d = i28 - 1;
                        c0447i4M4356n = c0482j4.m4356n(c0447i6.f5355c, 4, c0447i5.f5354b, 1);
                    }
                    i = c0447i5.f5354b;
                    i2 = c0447i6.f5354b;
                    if (i <= i2) {
                        c0447i6.f5354b = i2 + 1;
                    } else {
                        i3 = i2 + c0447i6.f5356d;
                        if (i < i3) {
                            int i29 = i3 - i;
                            c0447i4M4356n2 = c0482j4.m4356n(c0447i6.f5355c, 4, i + 1, i29);
                            c0447i6.f5356d -= i29;
                        }
                        arrayList.set(i12, c0447i5);
                        if (c0447i6.f5356d > 0) {
                            arrayList.set(size, c0447i6);
                        } else {
                            arrayList.remove(size);
                            c0447i6.f5355c = null;
                            ny1Var2.mo5507c(c0447i6);
                        }
                        if (c0447i4M4356n != null) {
                            arrayList.add(size, c0447i4M4356n);
                        }
                        if (c0447i4M4356n2 != null) {
                            arrayList.add(size, c0447i4M4356n2);
                        }
                    }
                    c0447i4M4356n2 = null;
                    arrayList.set(i12, c0447i5);
                    if (c0447i6.f5356d > 0) {
                        arrayList.set(size, c0447i6);
                    } else {
                        arrayList.remove(size);
                        c0447i6.f5355c = null;
                        ny1Var2.mo5507c(c0447i6);
                    }
                    if (c0447i4M4356n != null) {
                        arrayList.add(size, c0447i4M4356n);
                    }
                    if (c0447i4M4356n2 != null) {
                        arrayList.add(size, c0447i4M4356n2);
                    }
                }
                c0447i4M4356n = null;
                i = c0447i5.f5354b;
                i2 = c0447i6.f5354b;
                if (i <= i2) {
                    c0447i6.f5354b = i2 + 1;
                } else {
                    i3 = i2 + c0447i6.f5356d;
                    if (i < i3) {
                        int i210 = i3 - i;
                        c0447i4M4356n2 = c0482j4.m4356n(c0447i6.f5355c, 4, i + 1, i210);
                        c0447i6.f5356d -= i210;
                    }
                    arrayList.set(i12, c0447i5);
                    if (c0447i6.f5356d > 0) {
                        arrayList.set(size, c0447i6);
                    } else {
                        arrayList.remove(size);
                        c0447i6.f5355c = null;
                        ny1Var2.mo5507c(c0447i6);
                    }
                    if (c0447i4M4356n != null) {
                        arrayList.add(size, c0447i4M4356n);
                    }
                    if (c0447i4M4356n2 != null) {
                        arrayList.add(size, c0447i4M4356n2);
                    }
                }
                c0447i4M4356n2 = null;
                arrayList.set(i12, c0447i5);
                if (c0447i6.f5356d > 0) {
                    arrayList.set(size, c0447i6);
                } else {
                    arrayList.remove(size);
                    c0447i6.f5355c = null;
                    ny1Var2.mo5507c(c0447i6);
                }
                if (c0447i4M4356n != null) {
                    arrayList.add(size, c0447i4M4356n);
                }
                if (c0447i4M4356n2 != null) {
                    arrayList.add(size, c0447i4M4356n2);
                }
            }
        }
        int size2 = arrayList.size();
        for (int i30 = 0; i30 < size2; i30++) {
            C0447i4 c0447i4M4356n4 = (C0447i4) arrayList.get(i30);
            int i31 = c0447i4M4356n4.f5353a;
            if (i31 == 1) {
                m4361s(c0447i4M4356n4);
            } else if (i31 == 2) {
                int i32 = c0447i4M4356n4.f5354b;
                int i33 = c0447i4M4356n4.f5356d + i32;
                int i34 = i32;
                int i35 = 0;
                byte b2 = -1;
                while (i34 < i33) {
                    if (wz1Var.m8416t(i34) != null || m4344b(i34)) {
                        if (b2 == 0) {
                            m4348f(m4356n(null, 2, i32, i35));
                            z = true;
                        } else {
                            z = false;
                        }
                        b = 1;
                    } else {
                        if (b2 == 1) {
                            m4361s(m4356n(null, 2, i32, i35));
                            z = true;
                        } else {
                            z = false;
                        }
                        b = 0;
                    }
                    if (z) {
                        i34 -= i35;
                        i33 -= i35;
                        i35 = 1;
                    } else {
                        i35++;
                    }
                    i34++;
                    b2 = b;
                }
                if (i35 != c0447i4M4356n4.f5356d) {
                    c0447i4M4356n4.f5355c = null;
                    ny1Var.mo5507c(c0447i4M4356n4);
                    c0447i4M4356n4 = m4356n(null, 2, i32, i35);
                }
                if (b2 == 0) {
                    m4348f(c0447i4M4356n4);
                } else {
                    m4361s(c0447i4M4356n4);
                }
            } else if (i31 == 4) {
                int i36 = c0447i4M4356n4.f5354b;
                int i37 = c0447i4M4356n4.f5356d + i36;
                int i38 = i36;
                int i39 = 0;
                byte b3 = -1;
                while (i36 < i37) {
                    if (wz1Var.m8416t(i36) != null || m4344b(i36)) {
                        if (b3 == 0) {
                            m4348f(m4356n(c0447i4M4356n4.f5355c, 4, i38, i39));
                            i38 = i36;
                            i39 = 0;
                        }
                        b3 = 1;
                    } else {
                        if (b3 == 1) {
                            m4361s(m4356n(c0447i4M4356n4.f5355c, 4, i38, i39));
                            i38 = i36;
                            i39 = 0;
                        }
                        b3 = 0;
                    }
                    i39++;
                    i36++;
                }
                if (i39 != c0447i4M4356n4.f5356d) {
                    Object obj2 = c0447i4M4356n4.f5355c;
                    c0447i4M4356n4.f5355c = null;
                    ny1Var.mo5507c(c0447i4M4356n4);
                    c0447i4M4356n4 = m4356n(obj2, 4, i38, i39);
                }
                if (b3 == 0) {
                    m4348f(c0447i4M4356n4);
                } else {
                    m4361s(c0447i4M4356n4);
                }
            } else if (i31 == 8) {
                m4361s(c0447i4M4356n4);
            }
        }
        arrayList.clear();
    }

    /* JADX INFO: renamed from: u */
    public void m4363u(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            C0447i4 c0447i4 = (C0447i4) arrayList.get(i);
            c0447i4.f5355c = null;
            ((ny1) this.f5988b).mo5507c(c0447i4);
        }
        arrayList.clear();
    }

    /* JADX INFO: renamed from: v */
    public void m4364v(op1 op1Var) {
        ob2 ob2Var = (ob2) this.f5988b;
        SQLiteStatement sQLiteStatementCompileStatement = ob2Var.f8930g.compileStatement("DELETE FROM mutations WHERE uid = ? AND batch_id = ?");
        SQLiteStatement sQLiteStatementCompileStatement2 = ob2Var.f8930g.compileStatement("DELETE FROM document_mutations WHERE uid = ? AND path = ? AND batch_id = ?");
        int i = op1Var.f9901a;
        String str = (String) this.f5991e;
        Object[] objArr = {str, Integer.valueOf(i)};
        sQLiteStatementCompileStatement.clearBindings();
        ob2.m5834a(sQLiteStatementCompileStatement, objArr);
        iw2.m4271v(sQLiteStatementCompileStatement.executeUpdateDelete() != 0, "Mutation batch (%s, %d) did not exist", str, Integer.valueOf(op1Var.f9901a));
        Iterator it = op1Var.f9904d.iterator();
        while (it.hasNext()) {
            jb0 jb0Var = ((np1) it.next()).f8636a;
            Object[] objArr2 = {str, mb1.m5304h(jb0Var.f6106a), Integer.valueOf(i)};
            sQLiteStatementCompileStatement2.clearBindings();
            ob2.m5834a(sQLiteStatementCompileStatement2, objArr2);
            sQLiteStatementCompileStatement2.executeUpdateDelete();
            ob2Var.f8928e.m4444c(jb0Var);
        }
    }

    /* JADX INFO: renamed from: w */
    public void m4365w(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (((C0963vv) this.f5990d) == null) {
                this.f5990d = new C0963vv();
            }
            C0963vv c0963vv = (C0963vv) this.f5990d;
            c0963vv.f13555c = colorStateList;
            c0963vv.f13554b = true;
        } else {
            this.f5990d = null;
        }
        m4343a();
    }

    /* JADX INFO: renamed from: x */
    public void m4366x(ColorStateList colorStateList) {
        if (((C0963vv) this.f5991e) == null) {
            this.f5991e = new C0963vv();
        }
        C0963vv c0963vv = (C0963vv) this.f5991e;
        c0963vv.f13555c = colorStateList;
        c0963vv.f13554b = true;
        m4343a();
    }

    /* JADX INFO: renamed from: y */
    public void m4367y(PorterDuff.Mode mode) {
        if (((C0963vv) this.f5991e) == null) {
            this.f5991e = new C0963vv();
        }
        C0963vv c0963vv = (C0963vv) this.f5991e;
        c0963vv.f13556d = mode;
        c0963vv.f13553a = true;
        m4343a();
    }

    /* JADX INFO: renamed from: z */
    public int m4368z(int i, int i2) {
        int i3;
        int i4;
        ny1 ny1Var = (ny1) this.f5988b;
        ArrayList arrayList = (ArrayList) this.f5990d;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            C0447i4 c0447i4 = (C0447i4) arrayList.get(size);
            int i5 = c0447i4.f5353a;
            int i6 = c0447i4.f5354b;
            if (i5 == 8) {
                int i7 = c0447i4.f5356d;
                if (i6 < i7) {
                    i4 = i7;
                    i3 = i6;
                } else {
                    i3 = i7;
                    i4 = i6;
                }
                if (i < i3 || i > i4) {
                    if (i < i6) {
                        if (i2 == 1) {
                            c0447i4.f5354b = i6 + 1;
                            c0447i4.f5356d = i7 + 1;
                        } else if (i2 == 2) {
                            c0447i4.f5354b = i6 - 1;
                            c0447i4.f5356d = i7 - 1;
                        }
                    }
                } else if (i3 == i6) {
                    if (i2 == 1) {
                        c0447i4.f5356d = i7 + 1;
                    } else if (i2 == 2) {
                        c0447i4.f5356d = i7 - 1;
                    }
                    i++;
                } else {
                    if (i2 == 1) {
                        c0447i4.f5354b = i6 + 1;
                    } else if (i2 == 2) {
                        c0447i4.f5354b = i6 - 1;
                    }
                    i--;
                }
            } else if (i6 <= i) {
                if (i5 == 1) {
                    i -= c0447i4.f5356d;
                } else if (i5 == 2) {
                    i += c0447i4.f5356d;
                }
            } else if (i2 == 1) {
                c0447i4.f5354b = i6 + 1;
            } else if (i2 == 2) {
                c0447i4.f5354b = i6 - 1;
            }
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            C0447i4 c0447i5 = (C0447i4) arrayList.get(size2);
            int i8 = c0447i5.f5353a;
            int i9 = c0447i5.f5356d;
            if (i8 == 8) {
                if (i9 == c0447i5.f5354b || i9 < 0) {
                    arrayList.remove(size2);
                    c0447i5.f5355c = null;
                    ny1Var.mo5507c(c0447i5);
                }
            } else if (i9 <= 0) {
                arrayList.remove(size2);
                c0447i5.f5355c = null;
                ny1Var.mo5507c(c0447i5);
            }
        }
        return i;
    }

    public C0482j4(View view) {
        this.f5987a = -1;
        this.f5988b = view;
        this.f5989c = C0902u7.m7646a();
    }

    public C0482j4(ob2 ob2Var, C0777qv c0777qv, vv2 vv2Var, hb2 hb2Var) {
        this.f5988b = ob2Var;
        this.f5989c = c0777qv;
        String str = vv2Var.f13561a;
        this.f5991e = str == null ? "" : str;
        this.f5992f = i43.f5381p;
        this.f5990d = hb2Var;
    }

    public C0482j4(ob2 ob2Var, ArrayList arrayList) {
        this.f5987a = 0;
        this.f5988b = ob2Var;
        this.f5989c = "SELECT CASE WHEN LENGTH(contents) <= 1048576 THEN contents ELSE NULL END, read_time_seconds, read_time_nanos, document_type, path, LENGTH(contents) FROM remote_documents WHERE path IN (";
        this.f5991e = Collections.EMPTY_LIST;
        this.f5990d = ") ORDER BY path";
        this.f5992f = arrayList.iterator();
    }

    public C0482j4(ob2 ob2Var, String str, List list, ArrayList arrayList, String str2) {
        this.f5987a = 0;
        this.f5988b = ob2Var;
        this.f5989c = str;
        this.f5991e = list;
        this.f5990d = str2;
        this.f5992f = arrayList.iterator();
    }
}
