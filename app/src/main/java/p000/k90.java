package p000;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class k90 extends k70 {

    /* JADX INFO: renamed from: m */
    public int f6688m;

    public k90(s13 s13Var) {
        super(s13Var);
        if (s13Var instanceof n21) {
            this.f6649e = 2;
        } else {
            this.f6649e = 3;
        }
    }

    @Override // p000.k70
    /* JADX INFO: renamed from: d */
    public final void mo4699d(int i) {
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
}
