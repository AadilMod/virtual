package p000;

import android.os.Bundle;
import android.text.Spanned;
import android.text.style.ClickableSpan;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeProvider;
import com.aadil.virtual.R;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: y1 */
/* JADX INFO: loaded from: classes.dex */
public class C1044y1 {

    /* JADX INFO: renamed from: c */
    public static final View.AccessibilityDelegate f14656c = new View.AccessibilityDelegate();

    /* JADX INFO: renamed from: a */
    public final View.AccessibilityDelegate f14657a;

    /* JADX INFO: renamed from: b */
    public final C1007x1 f14658b;

    public C1044y1(View.AccessibilityDelegate accessibilityDelegate) {
        this.f14657a = accessibilityDelegate;
        this.f14658b = new C1007x1(this);
    }

    /* JADX INFO: renamed from: a */
    public boolean mo6912a(View view, AccessibilityEvent accessibilityEvent) {
        return this.f14657a.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    /* JADX INFO: renamed from: b */
    public C0777qv mo6913b(View view) {
        AccessibilityNodeProvider accessibilityNodeProvider = this.f14657a.getAccessibilityNodeProvider(view);
        if (accessibilityNodeProvider != null) {
            return new C0777qv(accessibilityNodeProvider, 4);
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public void mo2701c(View view, AccessibilityEvent accessibilityEvent) {
        this.f14657a.onInitializeAccessibilityEvent(view, accessibilityEvent);
    }

    /* JADX INFO: renamed from: d */
    public void mo1798d(View view, C0517k2 c0517k2) {
        this.f14657a.onInitializeAccessibilityNodeInfo(view, c0517k2.f6481a);
    }

    /* JADX INFO: renamed from: e */
    public void mo1799e(View view, AccessibilityEvent accessibilityEvent) {
        this.f14657a.onPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    /* JADX INFO: renamed from: f */
    public boolean mo6914f(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        return this.f14657a.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }

    /* JADX INFO: renamed from: g */
    public boolean mo2702g(View view, int i, Bundle bundle) {
        boolean zPerformAccessibilityAction;
        WeakReference weakReference;
        ClickableSpan clickableSpan;
        List list = (List) view.getTag(R.id.tag_accessibility_actions);
        if (list == null) {
            list = Collections.EMPTY_LIST;
        }
        boolean z = false;
        int i2 = 0;
        while (true) {
            if (i2 < list.size()) {
                C0297e2 c0297e2 = (C0297e2) list.get(i2);
                if (c0297e2.m2507a() == i) {
                    Class cls = c0297e2.f3292c;
                    InterfaceC0822s2 interfaceC0822s2 = c0297e2.f3293d;
                    if (interfaceC0822s2 != null) {
                        if (cls != null) {
                            try {
                                if (cls.getDeclaredConstructor(null).newInstance(null) == null) {
                                    throw null;
                                }
                                throw new ClassCastException();
                            } catch (Exception e) {
                                Log.e("A11yActionCompat", "Failed to execute command with argument class ViewCommandArgument: ".concat(cls.getName()), e);
                            }
                        }
                        zPerformAccessibilityAction = interfaceC0822s2.mo819f(view);
                        break;
                    }
                } else {
                    i2++;
                }
            }
            zPerformAccessibilityAction = false;
            break;
        }
        if (!zPerformAccessibilityAction) {
            zPerformAccessibilityAction = this.f14657a.performAccessibilityAction(view, i, bundle);
        }
        if (zPerformAccessibilityAction || i != R.id.accessibility_action_clickable_span || bundle == null) {
            return zPerformAccessibilityAction;
        }
        int i3 = bundle.getInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", -1);
        SparseArray sparseArray = (SparseArray) view.getTag(R.id.tag_accessibility_clickable_spans);
        if (sparseArray != null && (weakReference = (WeakReference) sparseArray.get(i3)) != null && (clickableSpan = (ClickableSpan) weakReference.get()) != null) {
            CharSequence text = view.createAccessibilityNodeInfo().getText();
            ClickableSpan[] clickableSpanArr = text instanceof Spanned ? (ClickableSpan[]) ((Spanned) text).getSpans(0, text.length(), ClickableSpan.class) : null;
            for (int i4 = 0; clickableSpanArr != null && i4 < clickableSpanArr.length; i4++) {
                if (clickableSpan.equals(clickableSpanArr[i4])) {
                    clickableSpan.onClick(view);
                    z = true;
                    break;
                }
            }
        }
        return z;
    }

    /* JADX INFO: renamed from: h */
    public void mo6915h(View view, int i) {
        this.f14657a.sendAccessibilityEvent(view, i);
    }

    /* JADX INFO: renamed from: i */
    public void mo6916i(View view, AccessibilityEvent accessibilityEvent) {
        this.f14657a.sendAccessibilityEventUnchecked(view, accessibilityEvent);
    }

    public C1044y1() {
        this(f14656c);
    }
}
