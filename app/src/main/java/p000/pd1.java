package p000;

import com.aadil.virtual.ui.fragments.mods.AppData;

/* JADX INFO: loaded from: classes.dex */
public final class pd1 extends rd1 {

    /* JADX INFO: renamed from: a */
    public final AppData f10283a;

    public pd1(AppData appData) {
        appData.getClass();
        this.f10283a = appData;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof pd1) && mb1.m5298b(this.f10283a, ((pd1) obj).f10283a);
    }

    public final int hashCode() {
        return this.f10283a.hashCode();
    }

    public final String toString() {
        return "Game(app=" + this.f10283a + ")";
    }
}
