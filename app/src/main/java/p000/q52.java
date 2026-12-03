package p000;

import android.util.Log;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class q52 {

    /* JADX INFO: renamed from: s */
    public static final List f10701s = Collections.EMPTY_LIST;

    /* JADX INFO: renamed from: a */
    public final View f10702a;

    /* JADX INFO: renamed from: b */
    public WeakReference f10703b;

    /* JADX INFO: renamed from: i */
    public int f10710i;

    /* JADX INFO: renamed from: q */
    public RecyclerView f10718q;

    /* JADX INFO: renamed from: r */
    public s42 f10719r;

    /* JADX INFO: renamed from: c */
    public int f10704c = -1;

    /* JADX INFO: renamed from: d */
    public int f10705d = -1;

    /* JADX INFO: renamed from: e */
    public int f10706e = -1;

    /* JADX INFO: renamed from: f */
    public int f10707f = -1;

    /* JADX INFO: renamed from: g */
    public q52 f10708g = null;

    /* JADX INFO: renamed from: h */
    public q52 f10709h = null;

    /* JADX INFO: renamed from: j */
    public ArrayList f10711j = null;

    /* JADX INFO: renamed from: k */
    public List f10712k = null;

    /* JADX INFO: renamed from: l */
    public int f10713l = 0;

    /* JADX INFO: renamed from: m */
    public h52 f10714m = null;

    /* JADX INFO: renamed from: n */
    public boolean f10715n = false;

    /* JADX INFO: renamed from: o */
    public int f10716o = 0;

    /* JADX INFO: renamed from: p */
    public int f10717p = -1;

    public q52(View view) {
        if (view != null) {
            this.f10702a = view;
        } else {
            pt1.m6581o("itemView may not be null");
            throw null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m6639a(int i) {
        this.f10710i = i | this.f10710i;
    }

    /* JADX INFO: renamed from: b */
    public final int m6640b() {
        RecyclerView recyclerView;
        s42 adapter;
        int iM500E;
        if (this.f10719r == null || (recyclerView = this.f10718q) == null || (adapter = recyclerView.getAdapter()) == null || (iM500E = this.f10718q.m500E(this)) == -1 || this.f10719r != adapter) {
            return -1;
        }
        return iM500E;
    }

    /* JADX INFO: renamed from: c */
    public final int m6641c() {
        int i = this.f10707f;
        return i == -1 ? this.f10704c : i;
    }

    /* JADX INFO: renamed from: d */
    public final List m6642d() {
        ArrayList arrayList;
        return ((this.f10710i & 1024) != 0 || (arrayList = this.f10711j) == null || arrayList.size() == 0) ? f10701s : this.f10712k;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m6643e() {
        return (this.f10710i & 1) != 0;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m6644f() {
        return (this.f10710i & 4) != 0;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m6645g() {
        if ((this.f10710i & 16) != 0) {
            return false;
        }
        WeakHashMap weakHashMap = fz2.f4305a;
        return !this.f10702a.hasTransientState();
    }

    /* JADX INFO: renamed from: h */
    public final boolean m6646h() {
        return (this.f10710i & 8) != 0;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m6647i() {
        return this.f10714m != null;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m6648j() {
        return (this.f10710i & 256) != 0;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m6649k() {
        return (this.f10710i & 2) != 0;
    }

    /* JADX INFO: renamed from: l */
    public final void m6650l(int i, boolean z) {
        if (this.f10705d == -1) {
            this.f10705d = this.f10704c;
        }
        if (this.f10707f == -1) {
            this.f10707f = this.f10704c;
        }
        if (z) {
            this.f10707f += i;
        }
        this.f10704c += i;
        View view = this.f10702a;
        if (view.getLayoutParams() != null) {
            ((c52) view.getLayoutParams()).f1574c = true;
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m6651m() {
        this.f10710i = 0;
        this.f10704c = -1;
        this.f10705d = -1;
        this.f10707f = -1;
        this.f10713l = 0;
        this.f10708g = null;
        this.f10709h = null;
        ArrayList arrayList = this.f10711j;
        if (arrayList != null) {
            arrayList.clear();
        }
        this.f10710i &= -1025;
        this.f10716o = 0;
        this.f10717p = -1;
        RecyclerView.m496h(this);
    }

    /* JADX INFO: renamed from: n */
    public final void m6652n(boolean z) {
        int i = this.f10713l;
        int i2 = z ? i - 1 : i + 1;
        this.f10713l = i2;
        if (i2 < 0) {
            this.f10713l = 0;
            Log.e("View", "isRecyclable decremented below 0: unmatched pair of setIsRecyable() calls for " + this);
            return;
        }
        if (!z && i2 == 1) {
            this.f10710i |= 16;
        } else if (z && i2 == 0) {
            this.f10710i &= -17;
        }
    }

    /* JADX INFO: renamed from: o */
    public final boolean m6653o() {
        return (this.f10710i & 128) != 0;
    }

    /* JADX INFO: renamed from: p */
    public final boolean m6654p() {
        return (this.f10710i & 32) != 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder((getClass().isAnonymousClass() ? "ViewHolder" : getClass().getSimpleName()) + "{" + Integer.toHexString(hashCode()) + " position=" + this.f10704c + " id=-1, oldPos=" + this.f10705d + ", pLpos:" + this.f10707f);
        if (m6647i()) {
            sb.append(" scrap ");
            sb.append(this.f10715n ? "[changeScrap]" : "[attachedScrap]");
        }
        if (m6644f()) {
            sb.append(" invalid");
        }
        if (!m6643e()) {
            sb.append(" unbound");
        }
        if ((this.f10710i & 2) != 0) {
            sb.append(" update");
        }
        if (m6646h()) {
            sb.append(" removed");
        }
        if (m6653o()) {
            sb.append(" ignored");
        }
        if (m6648j()) {
            sb.append(" tmpDetached");
        }
        if (!m6645g()) {
            sb.append(" not recyclable(" + this.f10713l + ")");
        }
        if ((this.f10710i & 512) != 0 || m6644f()) {
            sb.append(" undefined adapter position");
        }
        if (this.f10702a.getParent() == null) {
            sb.append(" no parent");
        }
        sb.append("}");
        return sb.toString();
    }
}
