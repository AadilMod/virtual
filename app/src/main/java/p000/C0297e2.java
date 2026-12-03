package p000;

import android.R;
import android.os.Build;
import android.view.accessibility.AccessibilityNodeInfo;

/* JADX INFO: renamed from: e2 */
/* JADX INFO: loaded from: classes.dex */
public final class C0297e2 {

    /* JADX INFO: renamed from: e */
    public static final C0297e2 f3283e;

    /* JADX INFO: renamed from: f */
    public static final C0297e2 f3284f;

    /* JADX INFO: renamed from: g */
    public static final C0297e2 f3285g;

    /* JADX INFO: renamed from: h */
    public static final C0297e2 f3286h;

    /* JADX INFO: renamed from: i */
    public static final C0297e2 f3287i;

    /* JADX INFO: renamed from: j */
    public static final C0297e2 f3288j;

    /* JADX INFO: renamed from: k */
    public static final C0297e2 f3289k;

    /* JADX INFO: renamed from: a */
    public final Object f3290a;

    /* JADX INFO: renamed from: b */
    public final int f3291b;

    /* JADX INFO: renamed from: c */
    public final Class f3292c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC0822s2 f3293d;

    static {
        new C0297e2(1);
        new C0297e2(2);
        new C0297e2(4);
        new C0297e2(8);
        f3283e = new C0297e2(16);
        new C0297e2(32);
        new C0297e2(64);
        new C0297e2(128);
        new C0297e2(256, AbstractC0554l2.class);
        new C0297e2(512, AbstractC0554l2.class);
        new C0297e2(1024, AbstractC0591m2.class);
        new C0297e2(2048, AbstractC0591m2.class);
        f3284f = new C0297e2(4096);
        f3285g = new C0297e2(8192);
        new C0297e2(16384);
        new C0297e2(32768);
        new C0297e2(65536);
        new C0297e2(131072, AbstractC0747q2.class);
        f3286h = new C0297e2(262144);
        new C0297e2(524288);
        f3287i = new C0297e2(1048576);
        new C0297e2(2097152, AbstractC0785r2.class);
        new C0297e2(AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_ON_SCREEN, R.id.accessibilityActionShowOnScreen, null, null, null);
        new C0297e2(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_TO_POSITION, R.id.accessibilityActionScrollToPosition, null, null, AbstractC0665o2.class);
        f3288j = new C0297e2(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP, R.id.accessibilityActionScrollUp, null, null, null);
        new C0297e2(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_LEFT, R.id.accessibilityActionScrollLeft, null, null, null);
        f3289k = new C0297e2(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_DOWN, R.id.accessibilityActionScrollDown, null, null, null);
        new C0297e2(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_RIGHT, R.id.accessibilityActionScrollRight, null, null, null);
        int i = Build.VERSION.SDK_INT;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction = null;
        new C0297e2(i >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_UP : null, R.id.accessibilityActionPageUp, null, null, null);
        new C0297e2(i >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_DOWN : null, R.id.accessibilityActionPageDown, null, null, null);
        new C0297e2(i >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_LEFT : null, R.id.accessibilityActionPageLeft, null, null, null);
        new C0297e2(i >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_RIGHT : null, R.id.accessibilityActionPageRight, null, null, null);
        new C0297e2(AccessibilityNodeInfo.AccessibilityAction.ACTION_CONTEXT_CLICK, R.id.accessibilityActionContextClick, null, null, null);
        new C0297e2(AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS, R.id.accessibilityActionSetProgress, null, null, AbstractC0710p2.class);
        new C0297e2(i >= 26 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_MOVE_WINDOW : null, R.id.accessibilityActionMoveWindow, null, null, AbstractC0628n2.class);
        new C0297e2(i >= 28 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TOOLTIP : null, R.id.accessibilityActionShowTooltip, null, null, null);
        new C0297e2(i >= 28 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_HIDE_TOOLTIP : null, R.id.accessibilityActionHideTooltip, null, null, null);
        new C0297e2(i >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PRESS_AND_HOLD : null, R.id.accessibilityActionPressAndHold, null, null, null);
        new C0297e2(i >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_IME_ENTER : null, R.id.accessibilityActionImeEnter, null, null, null);
        new C0297e2(i >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_START : null, R.id.accessibilityActionDragStart, null, null, null);
        new C0297e2(i >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_DROP : null, R.id.accessibilityActionDragDrop, null, null, null);
        new C0297e2(i >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_CANCEL : null, R.id.accessibilityActionDragCancel, null, null, null);
        new C0297e2(i >= 33 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TEXT_SUGGESTIONS : null, R.id.accessibilityActionShowTextSuggestions, null, null, null);
        new C0297e2(i >= 34 ? AbstractC0408h2.m3595c() : null, R.id.accessibilityActionScrollInDirection, null, null, null);
        int i2 = AbstractC0021ak.f293a;
        if (i >= 36) {
            if ((i < 36 ? i * 100000 : Build.VERSION.SDK_INT_FULL) >= 3600001) {
                accessibilityAction = AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_EXTENDED_SELECTION;
            }
        }
        new C0297e2(accessibilityAction, R.id.ALT, null, null, null);
    }

    public C0297e2(Object obj, int i, String str, InterfaceC0822s2 interfaceC0822s2, Class cls) {
        this.f3291b = i;
        this.f3293d = interfaceC0822s2;
        if (obj == null) {
            this.f3290a = new AccessibilityNodeInfo.AccessibilityAction(i, str);
        } else {
            this.f3290a = obj;
        }
        this.f3292c = cls;
    }

    /* JADX INFO: renamed from: a */
    public final int m2507a() {
        return ((AccessibilityNodeInfo.AccessibilityAction) this.f3290a).getId();
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof C0297e2)) {
            return false;
        }
        Object obj2 = ((C0297e2) obj).f3290a;
        Object obj3 = this.f3290a;
        if (obj3 == null) {
            return obj2 == null;
        }
        return obj3.equals(obj2);
    }

    public final int hashCode() {
        Object obj = this.f3290a;
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AccessibilityActionCompat: ");
        String strM4619b = C0517k2.m4619b(this.f3291b);
        if (strM4619b.equals("ACTION_UNKNOWN")) {
            Object obj = this.f3290a;
            if (((AccessibilityNodeInfo.AccessibilityAction) obj).getLabel() != null) {
                strM4619b = ((AccessibilityNodeInfo.AccessibilityAction) obj).getLabel().toString();
            }
        }
        sb.append(strM4619b);
        return sb.toString();
    }

    public C0297e2(int i, Class cls) {
        this(null, i, null, null, cls);
    }

    public C0297e2(int i) {
        this(null, i, null, null, null);
    }
}
