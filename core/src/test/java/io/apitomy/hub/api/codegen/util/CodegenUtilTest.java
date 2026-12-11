package io.apitomy.hub.api.codegen.util;

import org.junit.Assert;
import org.junit.Test;

import io.apitomy.hub.api.codegen.JaxRsProjectSettings;

/**
 * Unit tests for the class naming rules in {@link CodegenUtil}.
 */
public class CodegenUtilTest {

    /**
     * Without any prefix or suffix, the bean name is only capitalized.
     */
    @Test
    public void testToBeanClassNameDefaults() {
        JaxRsProjectSettings settings = new JaxRsProjectSettings();

        Assert.assertEquals("Beer", CodegenUtil.toBeanClassName(settings, "beer"));
    }

    /**
     * The model prefix/suffix apply to beans only: interface names must not change.
     */
    @Test
    public void testModelPrefixAndSuffixApplyOnlyToBeans() {
        JaxRsProjectSettings settings = new JaxRsProjectSettings();
        settings.setModelNamePrefix("My");
        settings.setModelNameSuffix("Dto");

        Assert.assertEquals("MyBeerDto", CodegenUtil.toBeanClassName(settings, "Beer"));
        Assert.assertEquals("BeersResource", CodegenUtil.toClassName(settings, "BeersResource"));
    }

    /**
     * When the class and model settings are used together, the order is
     * classNamePrefix + modelNamePrefix + name + modelNameSuffix + classNameSuffix.
     */
    @Test
    public void testClassAndModelPrefixAndSuffixAreCombinedInOrder() {
        JaxRsProjectSettings settings = new JaxRsProjectSettings();
        settings.setClassNamePrefix("Acme");
        settings.setModelNamePrefix("My");
        settings.setModelNameSuffix("Dto");
        settings.setClassNameSuffix("Test");

        Assert.assertEquals("AcmeMyBeerDtoTest", CodegenUtil.toBeanClassName(settings, "Beer"));
        Assert.assertEquals("AcmeBeersResourceTest", CodegenUtil.toClassName(settings, "BeersResource"));
    }

    /**
     * A lowercase prefix must still produce a capitalized bean name, so the generated bean and the
     * references to it use the same name.
     */
    @Test
    public void testLowercasePrefixIsCapitalized() {
        JaxRsProjectSettings settings = new JaxRsProjectSettings();
        settings.setModelNamePrefix("my");
        Assert.assertEquals("MyBeer", CodegenUtil.toBeanClassName(settings, "Beer"));

        settings = new JaxRsProjectSettings();
        settings.setClassNamePrefix("my");
        Assert.assertEquals("MyBeer", CodegenUtil.toBeanClassName(settings, "Beer"));
    }

    /**
     * Null prefixes and suffixes are treated as empty, for both the class and the model settings.
     */
    @Test
    public void testNullPrefixAndSuffixAreTreatedAsEmpty() {
        JaxRsProjectSettings settings = new JaxRsProjectSettings();
        settings.setClassNamePrefix(null);
        settings.setClassNameSuffix(null);
        settings.setModelNamePrefix(null);
        settings.setModelNameSuffix(null);

        Assert.assertEquals("Beer", CodegenUtil.toBeanClassName(settings, "Beer"));
        Assert.assertEquals("BeersResource", CodegenUtil.toClassName(settings, "BeersResource"));
    }
}
