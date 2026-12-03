package p000;

import androidx.viewpager2.widget.ViewPager2;
import java.util.ArrayList;
import java.util.ConcurrentModificationException;

/* JADX INFO: loaded from: classes.dex */
public final class wz2 extends zz2 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f14160a;

    /* JADX INFO: renamed from: b */
    public final Object f14161b;

    public wz2() {
        this.f14160a = 2;
        this.f14161b = new ArrayList(3);
    }

    @Override // p000.zz2
    /* JADX INFO: renamed from: a */
    public void mo7816a(int i) {
        int i2 = this.f14160a;
        Object obj = this.f14161b;
        switch (i2) {
            case 0:
                if (i == 0) {
                    ((ViewPager2) obj).m588d();
                    return;
                }
                return;
            case 1:
            default:
                return;
            case 2:
                try {
                    ArrayList arrayList = (ArrayList) obj;
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj2 = arrayList.get(i3);
                        i3++;
                        ((zz2) obj2).mo7816a(i);
                    }
                    return;
                } catch (ConcurrentModificationException e) {
                    throw new IllegalStateException("Adding and removing callbacks during dispatch to callbacks is not supported", e);
                }
        }
    }

    @Override // p000.zz2
    /* JADX INFO: renamed from: b */
    public void mo7817b(int i, float f, int i2) {
        switch (this.f14160a) {
            case 2:
                try {
                    ArrayList arrayList = (ArrayList) this.f14161b;
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj = arrayList.get(i3);
                        i3++;
                        ((zz2) obj).mo7817b(i, f, i2);
                    }
                    return;
                } catch (ConcurrentModificationException e) {
                    throw new IllegalStateException("Adding and removing callbacks during dispatch to callbacks is not supported", e);
                }
            default:
                return;
        }
    }

    @Override // p000.zz2
    /* JADX INFO: renamed from: c */
    public final void mo7621c(int i) {
        int i2 = this.f14160a;
        Object obj = this.f14161b;
        switch (i2) {
            case 0:
                ViewPager2 viewPager2 = (ViewPager2) obj;
                if (viewPager2.f864d != i) {
                    viewPager2.f864d = i;
                    viewPager2.f880z.m4076o0();
                    return;
                }
                return;
            case 1:
                ViewPager2 viewPager3 = (ViewPager2) obj;
                viewPager3.clearFocus();
                if (viewPager3.hasFocus()) {
                    viewPager3.f870p.requestFocus(2);
                    return;
                }
                return;
            default:
                try {
                    ArrayList arrayList = (ArrayList) obj;
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj2 = arrayList.get(i3);
                        i3++;
                        ((zz2) obj2).mo7621c(i);
                    }
                    return;
                } catch (ConcurrentModificationException e) {
                    throw new IllegalStateException("Adding and removing callbacks during dispatch to callbacks is not supported", e);
                }
        }
    }

    public /* synthetic */ wz2(ViewPager2 viewPager2, int i) {
        this.f14160a = i;
        this.f14161b = viewPager2;
    }
}
