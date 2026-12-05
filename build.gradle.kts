allprojects {
    group = providers.gradleProperty("group").getOrElse("com.jazzkuh.modulemanager")
    version = providers.gradleProperty("version").getOrElse("1.0-SNAPSHOT")
}

subprojects {
    plugins.withType<JavaPlugin> {
        extensions.configure<JavaPluginExtension> {
            toolchain {
                languageVersion = JavaLanguageVersion.of(25)
            }
        }
    }

    tasks.withType<JavaCompile>().configureEach {
        options.encoding = "UTF-8"
    }

    tasks.withType<Test>().configureEach {
        useJUnitPlatform()
    }
}
