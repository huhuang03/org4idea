package tk.skuro.idea.orgmode;

import com.intellij.codeInsight.template.impl.TemplateSettings;
import com.intellij.openapi.fileTypes.FileTypeManager;
import com.intellij.testFramework.fixtures.BasePlatformTestCase;

public class OrgRegistrationTest extends BasePlatformTestCase {
    public void testOrgFileTypeAndResources() {
        var type = FileTypeManager.getInstance().getFileTypeByExtension("org");
        assertSame(OrgFileType.INSTANCE, type);
        assertEquals("OrgMode file", type.getDescription());
        assertNotNull(type.getIcon());
    }

    public void testSourceBlockTemplateIsRegistered() {
        assertNotNull(TemplateSettings.getInstance().getTemplate("<s", "Org"));
    }
}
