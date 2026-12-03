package p000;

import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import com.aadil.virtual.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class ez2 {

    /* JADX INFO: renamed from: d */
    public static final ArrayList f3725d = new ArrayList();

    /* JADX INFO: renamed from: a */
    public WeakHashMap f3726a;

    /* JADX INFO: renamed from: b */
    public SparseArray f3727b;

    /* JADX INFO: renamed from: c */
    public WeakReference f3728c;

    /* JADX INFO: renamed from: a */
    public final View m2872a(View view) {
        int size;
        WeakHashMap weakHashMap = this.f3726a;
        if (weakHashMap != null && weakHashMap.containsKey(view)) {
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                    View viewM2872a = m2872a(viewGroup.getChildAt(childCount));
                    if (viewM2872a != null) {
                        return viewM2872a;
                    }
                }
            }
            ArrayList arrayList = (ArrayList) view.getTag(R.id.tag_unhandled_key_listeners);
            if (arrayList != null && (size = arrayList.size() - 1) >= 0) {
                arrayList.get(size).getClass();
                qm0.m6792b();
            }
        }
        return null;
    }
}
