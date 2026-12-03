package p000;

import androidx.appcompat.widget.ActionBarContextView;
import java.net.Inet4Address;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: j */
/* JADX INFO: loaded from: classes.dex */
public final class C0477j implements f03 {

    /* JADX INFO: renamed from: a */
    public int f5902a;

    /* JADX INFO: renamed from: b */
    public boolean f5903b;

    /* JADX INFO: renamed from: c */
    public Object f5904c;

    /* JADX INFO: renamed from: e */
    public static int m4316e(int i, int i2) {
        if (i2 < 0) {
            pt1.m6581o("cannot store more than Integer.MAX_VALUE elements");
            return 0;
        }
        if (i2 <= i) {
            return i;
        }
        int iHighestOneBit = i + (i >> 1) + 1;
        if (iHighestOneBit < i2) {
            iHighestOneBit = Integer.highestOneBit(i2 - 1) << 1;
        }
        if (iHighestOneBit < 0) {
            return Integer.MAX_VALUE;
        }
        return iHighestOneBit;
    }

    /* JADX INFO: renamed from: h */
    public static List m4317h(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList.isEmpty()) {
            return arrayList2;
        }
        if (arrayList2.isEmpty()) {
            return arrayList;
        }
        ArrayList arrayList3 = new ArrayList(arrayList2.size() + arrayList.size());
        for (int i = 0; i < Math.max(arrayList.size(), arrayList2.size()); i++) {
            if (i < arrayList.size()) {
                arrayList3.add((kx1) arrayList.get(i));
            }
            if (i < arrayList2.size()) {
                arrayList3.add((kx1) arrayList2.get(i));
            }
        }
        return arrayList3;
    }

    @Override // p000.f03
    /* JADX INFO: renamed from: a */
    public void mo2874a() {
        if (this.f5903b) {
            return;
        }
        ActionBarContextView actionBarContextView = (ActionBarContextView) this.f5904c;
        actionBarContextView.f472f = null;
        super/*android.view.View*/.setVisibility(this.f5902a);
    }

    @Override // p000.f03
    /* JADX INFO: renamed from: b */
    public void mo2096b() {
        this.f5903b = true;
    }

    @Override // p000.f03
    /* JADX INFO: renamed from: c */
    public void mo2097c() {
        super/*android.view.View*/.setVisibility(0);
        this.f5903b = false;
    }

    /* JADX INFO: renamed from: d */
    public void m4318d(Object obj) {
        obj.getClass();
        Object[] objArr = (Object[]) this.f5904c;
        int iM4316e = m4316e(objArr.length, this.f5902a + 1);
        if (iM4316e > objArr.length || this.f5903b) {
            this.f5904c = Arrays.copyOf((Object[]) this.f5904c, iM4316e);
            this.f5903b = false;
        }
        Object[] objArr2 = (Object[]) this.f5904c;
        int i = this.f5902a;
        this.f5902a = i + 1;
        objArr2[i] = obj;
    }

    /* JADX INFO: renamed from: f */
    public SocketAddress m4319f() {
        if (m4321i()) {
            return ((kx1) ((List) this.f5904c).get(this.f5902a)).f6991b;
        }
        C0933v1.m7860g("Index is past the end of the address group list");
        return null;
    }

    /* JADX INFO: renamed from: g */
    public boolean m4320g() {
        if (!m4321i()) {
            return false;
        }
        this.f5902a++;
        return m4321i();
    }

    /* JADX INFO: renamed from: i */
    public boolean m4321i() {
        return this.f5902a < ((List) this.f5904c).size();
    }

    /* JADX INFO: renamed from: j */
    public boolean m4322j(SocketAddress socketAddress) {
        wx0.m8388l(socketAddress, "needle");
        for (int i = 0; i < ((List) this.f5904c).size(); i++) {
            if (((kx1) ((List) this.f5904c).get(i)).f6991b.equals(socketAddress)) {
                this.f5902a = i;
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: k */
    public void m4323k(y31 y31Var) {
        List listM4317h;
        wx0.m8388l(y31Var, "newGroups");
        if (this.f5903b) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            Boolean bool = null;
            for (int i = 0; i < y31Var.size(); i++) {
                lg0 lg0Var = (lg0) y31Var.get(i);
                int i2 = 0;
                while (true) {
                    List list = lg0Var.f7227a;
                    C0490jc c0490jc = lg0Var.f7228b;
                    if (i2 < list.size()) {
                        SocketAddress socketAddress = (SocketAddress) lg0Var.f7227a.get(i2);
                        if ((socketAddress instanceof InetSocketAddress) && (((InetSocketAddress) socketAddress).getAddress() instanceof Inet4Address)) {
                            if (bool == null) {
                                bool = Boolean.FALSE;
                            }
                            arrayList.add(new kx1(c0490jc, socketAddress));
                        } else {
                            if (bool == null) {
                                bool = Boolean.TRUE;
                            }
                            arrayList2.add(new kx1(c0490jc, socketAddress));
                        }
                        i2++;
                    }
                }
            }
            listM4317h = (bool == null || !bool.booleanValue()) ? m4317h(arrayList, arrayList2) : m4317h(arrayList2, arrayList);
        } else {
            ArrayList arrayList3 = new ArrayList();
            for (int i3 = 0; i3 < y31Var.size(); i3++) {
                lg0 lg0Var2 = (lg0) y31Var.get(i3);
                for (int i4 = 0; i4 < lg0Var2.f7227a.size(); i4++) {
                    arrayList3.add(new kx1(lg0Var2.f7228b, (SocketAddress) lg0Var2.f7227a.get(i4)));
                }
            }
            listM4317h = arrayList3;
        }
        this.f5904c = listM4317h;
        this.f5902a = 0;
    }
}
