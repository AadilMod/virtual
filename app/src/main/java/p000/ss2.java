package p000;

import android.view.ViewGroup;
import com.aadil.virtual.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class ss2 {

    /* JADX INFO: renamed from: a */
    public static final C0721pd f12102a = new C0721pd();

    /* JADX INFO: renamed from: b */
    public static final ThreadLocal f12103b = new ThreadLocal();

    /* JADX INFO: renamed from: c */
    public static final ArrayList f12104c = new ArrayList();

    /* JADX INFO: renamed from: a */
    public static void m7351a(ViewGroup viewGroup, os2 os2Var) {
        ArrayList arrayList = f12104c;
        if (arrayList.contains(viewGroup) || !viewGroup.isLaidOut()) {
            return;
        }
        arrayList.add(viewGroup);
        if (os2Var == null) {
            os2Var = f12102a;
        }
        os2 os2VarClone = os2Var.clone();
        ArrayList arrayList2 = (ArrayList) m7352b().get(viewGroup);
        if (arrayList2 != null && arrayList2.size() > 0) {
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                ((os2) obj).mo6330x(viewGroup);
            }
        }
        os2VarClone.m6319h(viewGroup, true);
        if (viewGroup.getTag(R.id.transition_current_scene) != null) {
            qm0.m6792b();
            return;
        }
        viewGroup.setTag(R.id.transition_current_scene, null);
        rs2 rs2Var = new rs2();
        rs2Var.f11663a = os2VarClone;
        rs2Var.f11664b = viewGroup;
        viewGroup.addOnAttachStateChangeListener(rs2Var);
        viewGroup.getViewTreeObserver().addOnPreDrawListener(rs2Var);
    }

    /* JADX INFO: renamed from: b */
    public static C0942va m7352b() {
        C0942va c0942va;
        ThreadLocal threadLocal = f12103b;
        WeakReference weakReference = (WeakReference) threadLocal.get();
        if (weakReference != null && (c0942va = (C0942va) weakReference.get()) != null) {
            return c0942va;
        }
        C0942va c0942va2 = new C0942va(0);
        threadLocal.set(new WeakReference(c0942va2));
        return c0942va2;
    }
}
