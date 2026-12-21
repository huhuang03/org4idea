package tk.skuro.idea.orgmode;

import com.intellij.DynamicBundle;
import org.jetbrains.annotations.NonNls;
import org.jetbrains.annotations.PropertyKey;

/**
 * @author Carlo Sciolla
 * @since 0.1
 */
public final class OrgBundle extends DynamicBundle {
    @NonNls
    private static final String PATH_TO_BUNDLE = "messages.OrgBundle";
    private static final OrgBundle INSTANCE = new OrgBundle();

    private OrgBundle() {
        super(PATH_TO_BUNDLE);
    }

    public static String message(@PropertyKey(resourceBundle = PATH_TO_BUNDLE) String key, Object... params) {
        return INSTANCE.getMessage(key, params);
    }
}
