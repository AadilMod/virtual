package p000;

import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.WindowInsetsAnimation$Callback;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class a23 extends WindowInsetsAnimation$Callback {

    /* JADX INFO: renamed from: a */
    public final oe3 f39a;

    /* JADX INFO: renamed from: b */
    public List f40b;

    /* JADX INFO: renamed from: c */
    public ArrayList f41c;

    /* JADX INFO: renamed from: d */
    public final HashMap f42d;

    public a23(oe3 oe3Var) {
        super(0);
        this.f42d = new HashMap();
        this.f39a = oe3Var;
    }

    /* JADX INFO: renamed from: a */
    public final d23 m52a(WindowInsetsAnimation windowInsetsAnimation) {
        HashMap map = this.f42d;
        d23 d23Var = (d23) map.get(windowInsetsAnimation);
        if (d23Var != null) {
            return d23Var;
        }
        d23 d23Var2 = new d23(0, null, 0L);
        d23Var2.f2835a = new b23(windowInsetsAnimation);
        map.put(windowInsetsAnimation, d23Var2);
        return d23Var2;
    }

    public final void onEnd(WindowInsetsAnimation windowInsetsAnimation) {
        this.f39a.mo970m(m52a(windowInsetsAnimation));
        this.f42d.remove(windowInsetsAnimation);
    }

    public final void onPrepare(WindowInsetsAnimation windowInsetsAnimation) {
        this.f39a.mo971n(m52a(windowInsetsAnimation));
    }

    public final WindowInsets onProgress(WindowInsets windowInsets, List list) {
        ArrayList arrayList = this.f41c;
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList(list.size());
            this.f41c = arrayList2;
            this.f40b = Collections.unmodifiableList(arrayList2);
        } else {
            arrayList.clear();
        }
        for (int size = list.size() - 1; size >= 0; size--) {
            WindowInsetsAnimation windowInsetsAnimationM9034i = z13.m9034i(list.get(size));
            d23 d23VarM52a = m52a(windowInsetsAnimationM9034i);
            d23VarM52a.f2835a.mo887e(windowInsetsAnimationM9034i.getFraction());
            this.f41c.add(d23VarM52a);
        }
        return this.f39a.mo972o(y23.m8716g(windowInsets, null), this.f40b).m8721f();
    }

    public final WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
        sy2 sy2VarMo973p = this.f39a.mo973p(m52a(windowInsetsAnimation), new sy2(bounds));
        sy2VarMo973p.getClass();
        z13.m9037l();
        return AbstractC0055b2.m857h(((a61) sy2VarMo973p.f12164b).m98e(), ((a61) sy2VarMo973p.f12165c).m98e());
    }
}
