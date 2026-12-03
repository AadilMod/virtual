package p000;

import android.database.Observable;

/* JADX INFO: loaded from: classes.dex */
public final class t42 extends Observable {
    /* JADX INFO: renamed from: a */
    public final void m7417a() {
        for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
            ((u42) ((Observable) this).mObservers.get(size)).mo4380a();
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m7418b(int i, int i2) {
        for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
            ((u42) ((Observable) this).mObservers.get(size)).mo4383d(i, i2);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m7419c(int i, Object obj, int i2) {
        for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
            ((u42) ((Observable) this).mObservers.get(size)).mo4381b(i, obj, i2);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m7420d(int i, int i2) {
        for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
            ((u42) ((Observable) this).mObservers.get(size)).mo4382c(i, i2);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m7421e(int i, int i2) {
        for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
            ((u42) ((Observable) this).mObservers.get(size)).mo4384e(i, i2);
        }
    }
}
